package com.ss.android.ugc.aweme.video;

import X.C20084313bS;
import X.InterfaceC20089313cG;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes36.dex */
public class PrepareConfig implements InterfaceC20089313cG {
    public static final PrepareConfig Normal = new PrepareConfig(true, "prepare_time", "first_frame_time");
    public static Map<String, String> sKeysBitRatedMap;
    public String mFirstFrameKey;
    public boolean mLoop;
    public String mPrepareKey;
    public String mTag;
    public String subTag;
    public boolean mIsLoop = true;
    public boolean useSuperResolution = PlayerSettingCenter.INSTANCE.getOpenSrForAllScene();

    @Override // X.InterfaceC20089313cG
    public /* bridge */ /* synthetic */ boolean isConfigEquals(InterfaceC20089313cG interfaceC20089313cG) {
        return C20084313bS.LIZ(this, interfaceC20089313cG);
    }

    public String getSubTag() {
        return this.subTag;
    }

    public String getTag() {
        return this.mTag;
    }

    @Override // X.InterfaceC20089313cG
    public boolean isLoop() {
        return this.mLoop;
    }

    @Override // X.InterfaceC20089313cG
    public boolean isPlayLoop() {
        return this.mIsLoop;
    }

    public boolean isUseSuperResolution() {
        return this.useSuperResolution;
    }

    public static PrepareConfig getNormalConfig() {
        return new PrepareConfig(true, "prepare_time", "first_frame_time");
    }

    @Override // X.InterfaceC20089313cG
    public String getFirstFrameKey() {
        if (SimPlayerConfigCenter.instance().LIZ().videoBitRateEnabled()) {
            return sKeysBitRatedMap.get(this.mFirstFrameKey);
        }
        return this.mFirstFrameKey;
    }

    @Override // X.InterfaceC20089313cG
    public String getPrepareKey() {
        if (SimPlayerConfigCenter.instance().LIZ().videoBitRateEnabled()) {
            return sKeysBitRatedMap.get(this.mPrepareKey);
        }
        return this.mPrepareKey;
    }

    static {
        HashMap map = new HashMap();
        sKeysBitRatedMap = map;
        map.put("prepare_time", "video_bitrate_prepare_time");
        sKeysBitRatedMap.put("story_prepare_time", "story_video_bitrate_prepare_time");
        sKeysBitRatedMap.put("first_frame_time", "aweme_video_bitrate_first_frame_log");
        sKeysBitRatedMap.put("story_first_frame_time", "story_video_bitrate_first_frame_time");
    }

    public void setLoop(boolean z) {
        this.mIsLoop = z;
    }

    public void setSubTag(String str) {
        this.subTag = str;
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    public void setUseSuperResolution(boolean z) {
        this.useSuperResolution = z;
    }

    public PrepareConfig(boolean z, String str, String str2) {
        this.mLoop = z;
        this.mPrepareKey = str;
        this.mFirstFrameKey = str2;
    }
}
