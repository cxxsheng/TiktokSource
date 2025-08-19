package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo;

import X.C0O2I;
import X.InterfaceC586820MtB;
import X.InterfaceC591770N2u;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECVideoPreloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECVideoPreloadManager implements InterfaceC591770N2u {
    public static final ECVideoPreloadManager LIZ = new ECVideoPreloadManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(517));

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0O2I] */
    @Override // X.InterfaceC591770N2u
    public final C0O2I LIZ() {
        return new InterfaceC586820MtB() { // from class: X.0O2I
            @Override // X.InterfaceC586820MtB
            public final void LIZ(List<String> list) {
                Video video;
                VideoUrlModel playAddr;
                try {
                    for (String str : list) {
                        C13T1.LIZ.getClass();
                        Aweme awemeLIZJ = C13T1.LIZJ(str);
                        if (awemeLIZJ != null && (video = awemeLIZJ.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
                            ECVideoPreloadManager eCVideoPreloadManager = ECVideoPreloadManager.LIZ;
                            Object value = ECVideoPreloadManager.LIZIZ.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            ((IVideoPreloadManager) value).LJJIFFI(C20055213Sh.LJIIJJI(playAddr));
                        } else {
                            return;
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.sim16.ECVideoPreloadManager$getSimPreLoader$1", "cancelPreload", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            @Override // X.InterfaceC586820MtB
            public final void LIZIZ(long j, List list) {
                VideoUrlModel playAddr;
                Video video;
                if (!list.isEmpty() && j > 0) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            C13T1.LIZ.getClass();
                            Aweme awemeLIZJ = C13T1.LIZJ(str);
                            if (awemeLIZJ != null && (video = awemeLIZJ.getVideo()) != null) {
                                playAddr = video.getPlayAddr();
                            } else {
                                playAddr = null;
                            }
                            SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(playAddr);
                            if (simVideoUrlModelLJIIJJI != null) {
                                arrayList.add(simVideoUrlModelLJIIJJI);
                            }
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            SimVideoUrlModel simVideoUrlModel = (SimVideoUrlModel) it2.next();
                            ECVideoPreloadManager eCVideoPreloadManager = ECVideoPreloadManager.LIZ;
                            Object value = ECVideoPreloadManager.LIZIZ.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            ((IVideoPreloadManager) value).LJJJLL(simVideoUrlModel, 1024 * j);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.sim16.ECVideoPreloadManager$getSimPreLoader$1", "pre", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        };
    }
}
