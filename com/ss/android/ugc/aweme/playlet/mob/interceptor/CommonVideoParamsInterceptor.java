package com.ss.android.ugc.aweme.playlet.mob.interceptor;

import X.C1692520u2J;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1697760uAl;
import X.C8202032f;
import X.InterfaceC1697150u9m;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CommonVideoParamsInterceptor implements IMobInterceptor {
    public static volatile CommonVideoParamsInterceptor LIZ;

    public static CommonVideoParamsInterceptor LJ() {
        if (LIZ == null) {
            synchronized (CommonVideoParamsInterceptor.class) {
                if (LIZ == null) {
                    LIZ = new CommonVideoParamsInterceptor();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final void LIZJ(InterfaceC1697150u9m currentContext, String currentKey) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZLLL(InterfaceC1697150u9m interfaceC1697150u9m, String str, String str2, Object obj) {
        C8202032f.LIZ(interfaceC1697150u9m, str);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final Map<String, Object> LIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj, Map<String, String> tempMap) {
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        boolean z5;
        long j2;
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        Intrinsics.checkNotNullParameter(tempMap, "tempMap");
        if (obj instanceof Aweme) {
            C1692520u2J c1692520u2J = C1692520u2J.LIZIZ;
            Aweme aweme = (Aweme) obj;
            if (c1692520u2J.LIZLLL(aweme)) {
                PreviewConfig previewConfigLJIJI = C1693080u3D.LJIJI(aweme);
                boolean z6 = false;
                if (previewConfigLJIJI != null && previewConfigLJIJI.isPreview) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || (C1697760uAl.LIZIZ.LJI(aweme) && C1693090u3E.LJII(aweme))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!c1692520u2J.LJII(aweme)) {
                    if (z2) {
                        try {
                            String str2 = tempMap.get("try_starttime");
                            String str3 = str2;
                            if (str3 != null && str3.length() != 0) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (!(!z3)) {
                                str2 = null;
                            }
                            String str4 = str2;
                            long j3 = -1;
                            if (str4 != null) {
                                j = Long.parseLong(str4) * 1000;
                            } else {
                                j = -1;
                            }
                            String str5 = tempMap.get("try_endtime");
                            String str6 = str5;
                            if (str6 != null && str6.length() != 0) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (!(!z4)) {
                                str5 = null;
                            }
                            String str7 = str5;
                            if (str7 != null) {
                                j3 = Long.parseLong(str7) * 1000;
                            }
                            String str8 = tempMap.get("play_video_duration");
                            String str9 = str8;
                            if (str9 != null && str9.length() != 0) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            if (!(!z5)) {
                                str8 = null;
                            }
                            String str10 = str8;
                            if (str10 != null) {
                                j2 = Long.parseLong(str10);
                            } else {
                                j2 = 0;
                            }
                            if (j <= j2 && j2 <= j3) {
                                z6 = true;
                            }
                            if (z6) {
                                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("user_pay_video_play_status", "user_nopay_in_try"));
                            }
                            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("user_pay_video_play_status", "user_nopay_out_try"));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.mob.int2.CommonVideoParamsInterceptor", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    } else {
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("user_pay_video_play_status", "user_nopay_out_try"));
                    }
                } else {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("user_pay_video_play_status", "user_paid"));
                }
            }
        }
        return null;
    }
}
