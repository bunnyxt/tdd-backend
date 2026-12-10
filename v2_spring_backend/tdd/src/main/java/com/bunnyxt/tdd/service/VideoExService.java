package com.bunnyxt.tdd.service;

import com.bunnyxt.tdd.model.VideoEx;

import java.util.List;

public interface VideoExService {

    VideoEx queryVideoByAid(Long aid);

    List<VideoEx> queryVideos(Integer vc, Long start_ts, Long end_ts, Integer activity, Integer recent, Integer tracked,
                              String title, String up, String order_by, Integer desc,
                              Integer pn, Integer ps);

    Long queryVideosCount(Integer vc, Long start_ts, Long end_ts, Integer activity, Integer recent, Integer tracked,
                             String title, String up);

    List<VideoEx> queryVideosByMid(Long mid,
                                   String order_by, Integer desc, Integer pn, Integer ps);

    Long queryVideosByMidCount(Long mid);
}
