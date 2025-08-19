package com.ss.android.ugc.aweme.wavepublish.infini.compile;

import X.C2268221DjV;
import X.InterfaceC698680RLz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class VideoVqscoreNLEListener implements INLEListenerCommon {
    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
    public final void LLIIIL(int i, long j, final float f, String str) {
        if (i == 4601 && j == Long.MAX_VALUE) {
            final boolean z = true;
            try {
                JSONObject jSONObject = new JSONObject(str);
                final String strOptString = jSONObject.optString("id");
                final int iOptInt = jSONObject.optInt("type");
                ExecutorService executorService = VideoQualityWatchDog.LIZ;
                VideoQualityWatchDog.LJIILL(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.infini.compile.VideoVqscoreNLEListener$onCallback$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        InterfaceC698680RLz interfaceC698680RLzLJLIIL = C2268221DjV.LIZ().LJLIIL();
                        String str2 = strOptString;
                        Intrinsics.checkNotNull(str2);
                        Float fValueOf = Float.valueOf(f);
                        boolean z2 = z;
                        boolean z3 = true;
                        if (iOptInt != 1) {
                            z3 = false;
                        }
                        interfaceC698680RLzLJLIIL.LJIIIIZZ(str2, fValueOf, z2, z3);
                        return Unit.INSTANCE;
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.com27.VideoVqscoreNLEListener", "ocal1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
