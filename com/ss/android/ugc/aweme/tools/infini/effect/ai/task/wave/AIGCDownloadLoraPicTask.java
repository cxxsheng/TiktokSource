package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C409120FuF;
import X.C417920GKd;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCDownloadLoraPicTask extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C409120FuF b;
    public final String c;

    /* JADX WARN: Multi-variable type inference failed */
    public AIGCDownloadLoraPicTask(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C409120FuF output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = output;
        this.c = "[download lora pic]";
    }

    public final void LIZLLL(String str, C0R93 c0r93) {
        this.b.LIZ.invoke(0, str, null);
        c0r93.LIZIZ(null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0T42 r12, X.C0R93 r13) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.AIGCDownloadLoraPicTask.LIZJ(X.0T42, X.0R93):void");
    }

    public static String LJ(String str, String str2, String str3) {
        C417920GKd.LJII("[download lora pic] tryGetLoraPicFromPath");
        AICreationLoraPreDownloader.LIZ.getClass();
        String strLJI = AICreationLoraPreDownloader.LJI(str);
        if (strLJI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str3);
            boolean zLJFF = FileUtils.LJFF(strLJI, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[lora pic] getSuccess from cache: ");
            sb2.append(strLJI);
            sb2.append(" copyResult: ");
            sb2.append(zLJFF);
            sb2.append(' ');
            sb2.append(str2);
            sb2.append(str3);
            C417920GKd.LJII(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str2);
            sb3.append(str3);
            return StringBuilderCache.release(sb3);
        }
        return null;
    }
}
