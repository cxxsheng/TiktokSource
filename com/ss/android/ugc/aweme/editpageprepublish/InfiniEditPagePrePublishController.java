package com.ss.android.ugc.aweme.editpageprepublish;

import X.C0T4E;
import X.C0TF3;
import X.C1G59;
import X.C749650TMa;
import X.C751810TUi;
import X.InterfaceC1881810yxc;
import Y.AConsumerS105S0100000_18;
import Y.AFunctionS451S0100000_18;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.StartEditPagePrePublishParams;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniEditPagePrePublishController implements InterfaceC1881810yxc {
    public final CreationData LIZ;
    public volatile Disposable LIZIZ;
    public volatile Disposable LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public volatile C0T4E LJFF;
    public final C751810TUi LJI;

    @Override // X.InterfaceC1881810yxc
    public final boolean LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1881810yxc
    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public InfiniEditPagePrePublishController(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
        this.LJI = new C751810TUi("PrePublishTAG");
    }

    @Override // X.InterfaceC1881810yxc
    public final void cancelPrePublish(String reason) {
        boolean z;
        Intrinsics.checkNotNullParameter(reason, "reason");
        ToolsLogBusiness.EditPrePublish editPrePublish = ToolsLogBusiness.EditPrePublish.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniEditPagePrePublishController:cancelPrePublish] reason: ");
        sb.append(reason);
        StringBuilderCache.release(sb);
        C1G59.LJ(editPrePublish);
        C0TF3 c0tf3 = PrePublishHelper.LIZ;
        C0T4E c0t4e = this.LJFF;
        if (PublishScheduler.getPrestartPublishTask() != null) {
            z = true;
        } else {
            z = false;
        }
        PrePublishHelper.LJFF(reason, true, c0t4e, z);
        this.LIZLLL = false;
        this.LJ = false;
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = null;
        Disposable disposable2 = this.LIZJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LIZJ = null;
        C749650TMa.LIZ.getClass();
        C749650TMa.LIZ("InfiniEditPagePrePublishController", null, false, false);
        C751810TUi c751810TUi = this.LJI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cancel pre publish (");
        sb2.append(reason);
        sb2.append(')');
        c751810TUi.LIZIZ(StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1881810yxc
    public final void LIZIZ(StartEditPagePrePublishParams params, Function1<? super Function1<? super Boolean, Unit>, Unit> blockStartAction) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(blockStartAction, "blockStartAction");
        this.LIZLLL = true;
        this.LJ = true;
        this.LIZIZ = Single.timer(params.getStartDelay(), TimeUnit.MILLISECONDS).flatMap(new AFunctionS451S0100000_18(new ALambdaS491S0200000_18(this, (InfiniEditPagePrePublishController) blockStartAction, (Function1<? super Function1<? super Boolean, Unit>, Unit>) 7), 2)).map(new AFunctionS451S0100000_18(new ALambdaS902S0100000_18(this, 35), 2)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 36), 5)).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, params, 8), 5), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 37), 5));
    }
}
