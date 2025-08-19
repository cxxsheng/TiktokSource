package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.AbstractC1879070ytC;
import X.AbstractC1879160ytL;
import X.C1879060ytB;
import X.C1G59;
import X.C2268221DjV;
import X.C428640Gkd;
import X.C731830SgU;
import X.InterfaceC1879140ytJ;
import com.bytedance.creationkit.jni.NPPreprocessParams;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes32.dex */
public final class OptimizeApplyGenericTemplateActionWithProcess extends AbstractC1879070ytC {
    public final C1879060ytB LIZ;
    public final InterfaceC1879140ytJ LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public Job LJ;
    public boolean LJFF;
    public NPPreprocessParams LJI;
    public final Lazy LJII;
    public long LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.AbstractC1879070ytC
    public final C1879060ytB LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC1879070ytC
    public final NPPreprocessParams LIZJ() {
        C428640Gkd c428640Gkd = C428640Gkd.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMusicBeat getPreprocessParams：");
        sb.append(this.LJI);
        C1G59.LIZJ(c428640Gkd, StringBuilderCache.release(sb));
        return this.LJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b4  */
    @Override // X.AbstractC1879070ytC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcess.LIZLLL():void");
    }

    public final void LJFF(GenericTemplate genericTemplate, AbstractC1879160ytL abstractC1879160ytL) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS311S0300000_37(abstractC1879160ytL, genericTemplate, this, 43));
    }

    @Override // X.AbstractC1879070ytC
    public final ArrayList<TrackChangeInfo> LJ(GenericTemplate genericTemplate, GenericTemplate genericTemplate2) {
        Status status;
        Job job = this.LJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        TaskStatus task = this.LIZ.LIZIZ.getTask();
        if (task != null && (status = task.getStatus()) != null && status.compareTo(Status.PREPROCESS_START) < 0) {
            C731830SgU c731830SgU = C731830SgU.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ApplyGenericTemplate status=");
            sb.append(status);
            sb.append(", return");
            c731830SgU.LJIIJ(StringBuilderCache.release(sb));
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS311S0300000_37(Status.REMOVE_SUCCESS, genericTemplate2, this, 41));
            return null;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS311S0300000_37(Status.REMOVE_START, genericTemplate2, this, 41));
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        if (genericTemplate == null) {
            genericTemplate = this.LIZ.LIZIZ;
        }
        ArrayList<TrackChangeInfo> arrayListLJJIZ = appGenericTemplateService.LJJIZ(genericTemplate, genericTemplate2, this.LIZ.LIZJ);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS311S0300000_37(Status.REMOVE_SUCCESS, genericTemplate2, this, 41));
        return arrayListLJJIZ;
    }

    public OptimizeApplyGenericTemplateActionWithProcess(C1879060ytB params, InterfaceC1879140ytJ interfaceC1879140ytJ, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LIZIZ = interfaceC1879140ytJ;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(684));
    }
}
