package com.ss.android.ugc.gamora.editor.nle;

import X.C19865612hH;
import X.C2311261FSf;
import X.C3171014s;
import X.C530480KkV;
import X.InterfaceC2311281FSh;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes47.dex */
public final class CloudCompilerTask {
    public C19865612hH LIZ;
    public C2311261FSf LIZIZ;
    public Job LIZJ;

    public final void LIZIZ(NLEModel nleModel, String str, String str2) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (C3171014s.LIZ() && !TextUtils.isEmpty(str)) {
            this.LIZJ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CloudCompilerTask$shareToStoryCloudCompiler$2(this, nleModel, str, str2, null), 2, null);
            return;
        }
        Lazy<NLECloudCompilerHelper> lazy = NLECloudCompilerHelper.LJ;
        NLECloudCompilerHelper nLECloudCompilerHelperLIZ = C530480KkV.LIZ();
        Intrinsics.checkNotNull(str);
        List<InterfaceC2311281FSh> listLJ = nLECloudCompilerHelperLIZ.LJ(str);
        if (listLJ != null) {
            for (InterfaceC2311281FSh interfaceC2311281FSh : listLJ) {
                if (interfaceC2311281FSh != null) {
                    interfaceC2311281FSh.LIZ(-1, "");
                }
            }
        }
        Lazy<NLECloudCompilerHelper> lazy2 = NLECloudCompilerHelper.LJ;
        C530480KkV.LIZ().LIZJ(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0166  */
    /* JADX WARN: Type inference failed for: r0v42, types: [X.12hH] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.bytedance.ies.nle.editor_jni.NLEModel] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r9v6, types: [X.1FSf] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.bytedance.ies.nle.editor_jni.NLEModel r24, java.lang.String r25, java.lang.String r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.nle.CloudCompilerTask.LIZ(com.bytedance.ies.nle.editor_jni.NLEModel, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
