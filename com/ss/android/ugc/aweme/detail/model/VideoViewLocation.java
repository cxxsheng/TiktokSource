package com.ss.android.ugc.aweme.detail.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.Serializable;

/* loaded from: classes15.dex */
public class VideoViewLocation implements Serializable {
    public static transient Aweme aweme;
    public String aid;
    public int bottomSpaceHeight;
    public int height;
    public boolean optSurfaceSize;
    public long token;
    public int topSpaceHeight;
    public int width;
    public int x;
    public int y;
    public boolean oneOff = true;
    public int transitionDuration = CameraPositionSearchWaitTime.DEFAULT;
}
