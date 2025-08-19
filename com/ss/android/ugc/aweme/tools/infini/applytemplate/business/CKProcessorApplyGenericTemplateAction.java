package com.ss.android.ugc.aweme.tools.infini.applytemplate.business;

import X.AbstractC1879160ytL;
import X.AbstractC771430U7u;
import X.C0U6Y;
import X.C1879050ytA;
import X.C2268221DjV;
import X.C771410U7s;
import X.InterfaceC1879230ytS;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creationkit.jni.NPPreprocessParams;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes32.dex */
public final class CKProcessorApplyGenericTemplateAction extends AbstractC771430U7u {
    public final C1879050ytA LIZ;
    public final InterfaceC1879230ytS LIZIZ;
    public final LifecycleOwner LIZJ;
    public final Function1<String, Unit> LIZLLL;
    public final CreationData LJ;
    public final C771410U7s LJFF;
    public final Lazy LJI;
    public Job LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public NPPreprocessParams LJIIJ;
    public final C0U6Y LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;

    @Override // X.AbstractC771430U7u
    public final NPPreprocessParams LIZIZ() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC771430U7u
    public final ArrayList<TrackChangeInfo> LIZJ() {
        Status status;
        Job job = this.LJII;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        TaskStatus task = this.LIZ.LIZ.getTask();
        if (task != null && (status = task.getStatus()) != null && status.compareTo(Status.PREPROCESS_START) < 0) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(this, Status.REMOVE_SUCCESS, 107));
            return null;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(this, Status.REMOVE_START, 107));
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        C1879050ytA c1879050ytA = this.LIZ;
        ArrayList<TrackChangeInfo> arrayListLJJIZ = appGenericTemplateService.LJJIZ(c1879050ytA.LIZ, null, c1879050ytA.LIZIZ);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS562S0200000_37(this, Status.REMOVE_SUCCESS, 107));
        return arrayListLJJIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0284  */
    @Override // X.AbstractC771430U7u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 699
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.business.CKProcessorApplyGenericTemplateAction.LIZ():void");
    }

    public final void LIZLLL(GenericTemplate genericTemplate, AbstractC1879160ytL abstractC1879160ytL) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS311S0300000_37(abstractC1879160ytL, genericTemplate, this, 36));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CKProcessorApplyGenericTemplateAction(C1879050ytA params, InterfaceC1879230ytS callback, LifecycleOwner lifeOwner, Function1<? super String, Unit> toastFun, CreationData creationData, C771410U7s config) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        Intrinsics.checkNotNullParameter(toastFun, "toastFun");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = params;
        this.LIZIZ = callback;
        this.LIZJ = lifeOwner;
        this.LIZLLL = toastFun;
        this.LJ = creationData;
        this.LJFF = config;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(681));
        this.LJIIJJI = config.LIZLLL.LIZJ;
        this.LJIIL = ((Boolean) config.LJII.getValue()).booleanValue();
        this.LJIILIIL = ((Boolean) config.LJIIIZ.getValue()).booleanValue();
    }
}
