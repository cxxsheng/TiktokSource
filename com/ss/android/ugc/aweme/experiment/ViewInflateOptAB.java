package com.ss.android.ugc.aweme.experiment;

import X.C01BW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("view_inflate_opt")
/* loaded from: classes.dex */
public final class ViewInflateOptAB {

    @Group("default")
    public static final C01BW LIZ = new Object() { // from class: X.01BW

        @SerializedName("promote_thread")
        public boolean LIZ;

        @SerializedName("preload_user_head_layout")
        public boolean LIZIZ;

        public final boolean LIZ() {
            return this.LIZ;
        }
    };
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.01BW] */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((ViewInflateOptAB$config$2) new Function0<C01BW>() { // from class: com.ss.android.ugc.aweme.experiment.ViewInflateOptAB$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C01BW invoke() {
                try {
                    ABManager aBManager = ABManager.getInstance();
                    C01BW c01bw = ViewInflateOptAB.LIZ;
                    C01BW c01bw2 = (C01BW) aBManager.getValueSafely(true, "view_inflate_opt", 31744, C01BW.class, c01bw);
                    if (c01bw2 == null) {
                        C01BW c01bw3 = ViewInflateOptAB.LIZ;
                        return c01bw;
                    }
                    return c01bw2;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.ViewInflateOptAB$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    C01BW c01bw4 = ViewInflateOptAB.LIZ;
                    return ViewInflateOptAB.LIZ;
                }
            }
        });
        LIZIZ = lazy;
        LIZJ = ((C01BW) lazy.getValue()).LIZ();
        lazy.getValue().getClass();
    }
}
