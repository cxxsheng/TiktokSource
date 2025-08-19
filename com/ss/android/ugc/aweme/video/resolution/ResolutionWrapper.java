package com.ss.android.ugc.aweme.video.resolution;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;

/* loaded from: classes36.dex */
public enum ResolutionWrapper {
    Undefine(0),
    Standard(1),
    High(2),
    SuperHigh(3),
    ExtremelyHigh(4),
    FourK(5),
    HDR(6),
    Auto(7),
    L_Standard(8),
    H_High(9),
    TwoK(10),
    ExtremelyHigh_50F(11),
    TwoK_50F(12),
    FourK_50F(13),
    ExtremelyHigh_60F(14),
    TwoK_60F(15),
    FourK_60F(16),
    ExtremelyHigh_120F(17),
    TwoK_120F(18),
    FourK_120F(19),
    QuadHigh(20),
    UltraHigh(21);

    public final IResolution resolution;
    public static int TYPE_VIDEO = 0;
    public static int TYPE_AUDIO = 1;

    public IResolution getResolution() {
        return this.resolution;
    }

    public int getIndex() {
        return ordinal();
    }

    public static ResolutionWrapper[] getAllResolution() {
        try {
            return new ResolutionWrapper[]{Undefine, L_Standard, Standard, High, H_High, SuperHigh, ExtremelyHigh, ExtremelyHigh_50F, ExtremelyHigh_60F, ExtremelyHigh_120F, HDR, TwoK, TwoK_50F, TwoK_60F, TwoK_120F, FourK, FourK_50F, FourK_60F, FourK_120F, QuadHigh, UltraHigh};
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.res11.res59", "galres10", "java/lang/Exception", ProfileManager.VERSION);
            return new ResolutionWrapper[0];
        }
    }

    public static ResolutionWrapper valueOf(int i) {
        ResolutionWrapper resolutionWrapper = Undefine;
        if (i >= resolutionWrapper.ordinal() && i <= UltraHigh.ordinal()) {
            return values()[i];
        }
        return resolutionWrapper;
    }

    ResolutionWrapper(int i) {
        this.resolution = iResolution;
    }
}
