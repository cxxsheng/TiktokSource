package com.ss.android.ugc.aweme.lancet.refact;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes22.dex */
public class MobClickFilter {
    public static final Map<String, Set<String>> FILTER;

    static {
        HashMap map = new HashMap(70);
        FILTER = map;
        addEntry(map, "video_play", "homepage_follow");
        addEntry(map, "video_play", "finish");
        addEntry(map, "click", UGCMonitor.EVENT_COMMENT);
        addEntry(map, UGCMonitor.EVENT_COMMENT, "homepage_follow");
        addEntry(map, "like", "homepage_follow");
        addEntry(map, "challenge_click", "homepage_follow");
        addEntry(map, "song_cover", "homepage_follow");
        addEntry(map, "head", "homepage_follow");
        addEntry(map, "name", "homepage_follow");
        addEntry(map, "play_time", "homepage_follow");
        addEntry(map, "share_video", "chat");
        addEntry(map, "share_video", "copy");
        addEntry(map, "share_video", "weixin_moments");
        addEntry(map, "client_show", "homepage_fresh");
        addEntry(map, "video_play", "homepage_fresh");
        addEntry(map, "video_play", "finish");
        addEntry(map, "click", UGCMonitor.EVENT_COMMENT);
        addEntry(map, UGCMonitor.EVENT_COMMENT, "homepage_fresh");
        addEntry(map, "like", "homepage_fresh");
        addEntry(map, "challenge_click", "homepage_fresh");
        addEntry(map, "song_cover", "homepage_fresh");
        addEntry(map, "follow", "homepage_fresh");
        addEntry(map, "head", "homepage_fresh");
        addEntry(map, "name", "homepage_fresh");
        addEntry(map, "slide_left", "left");
        addEntry(map, "play_time", "homepage_fresh");
        addEntry(map, "share_video", "chat");
        addEntry(map, "share_video", "copy");
        addEntry(map, "share_video", "qq");
        addEntry(map, "video_play", "homepage_hot");
        addEntry(map, "video_play", "finish");
        addEntry(map, "click", UGCMonitor.EVENT_COMMENT);
        addEntry(map, UGCMonitor.EVENT_COMMENT, "homepage_hot");
        addEntry(map, "like", "homepage_hot");
        addEntry(map, "challenge_click", "homepage_hot");
        addEntry(map, "song_cover", "homepage_hot");
        addEntry(map, "follow", "homepage_hot");
        addEntry(map, "head", "homepage_hot");
        addEntry(map, "name", "homepage_hot");
        addEntry(map, "slide_left", "left");
        addEntry(map, "play_time", "homepage_hot");
        addEntry(map, "follow", "others_homepage");
        addEntry(map, "share_video", "chat");
        addEntry(map, "share_video", "copy");
        addEntry(map, "share_video", "qq");
        addEntry(map, "share_video", "qzone");
        addEntry(map, "share_video", "weibo");
        addEntry(map, "share_video", "weixin");
        addEntry(map, "share_video", "weixin_moments");
        addEntry(map, "dislike", "long_press");
        addEntry(map, "dislike", "tap");
        addEntry(map, "shoot", "direct_shoot");
        addEntry(map, "shoot", "single_song");
        addEntry(map, "shoot", "challenge");
        addEntry(map, "publish", "start");
        addEntry(map, "search", "general_search");
        addEntry(map, "follow", "general_search");
        addEntry(map, "enter_detail", "personal_homapage");
        addEntry(map, "challenge_click", "general_search");
        addEntry(map, "song_cover", "general_search");
        addEntry(map, "search", UGCMonitor.TYPE_VIDEO);
        addEntry(map, "feed_enter", "search_result");
        addEntry(map, "search", "user");
        addEntry(map, "follow", "discovery");
        addEntry(map, "enter_detail", "personal_homepage");
        addEntry(map, "search", "music");
        addEntry(map, "song_cover", "search_result");
        addEntry(map, "search", "challenge");
        addEntry(map, "challenge_click", "search_result");
    }

    public static void addEntry(Map<String, Set<String>> map, String str, String str2) {
        Set<String> set = map.get(str);
        if (set == null) {
            HashSet hashSet = new HashSet();
            hashSet.add(str2);
            map.put(str, hashSet);
            return;
        }
        set.add(str2);
    }
}
