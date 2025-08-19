package kotlin.jvm.internal;

import X.C0TF3;
import X.C2317371Fga;
import X.C427300GiT;
import X.C428040Gjf;
import X.C429110GlO;
import X.C430040Gmt;
import X.InterfaceC429150GlS;
import X.InterfaceC679930Qey;
import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.ui.BlankDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.repository.task.RestoreDraftTask;
import io.reactivex.SingleEmitter;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes2.dex */
public class ALambdaS330S0300000_9 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a A[PHI: r6
      0x003a: PHI (r6v2 java.lang.Object) = (r6v1 java.lang.Object), (r6v4 java.lang.Object) binds: [B:5:0x000d, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS330S0300000_9 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r6 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r0 = r5.l0
            X.0Qey r0 = (X.InterfaceC679930Qey) r0
            if (r0 == 0) goto Ld
            r0.dismiss()
        Ld:
            if (r6 != 0) goto L3a
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance r0 = (com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance) r0
            r2 = 0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r0.LIZIZ     // Catch: java.lang.Throwable -> L20
            java.lang.String r0 = "publish_default"
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r6 = com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt.LIZLLL(r2, r1, r0)     // Catch: java.lang.Throwable -> L20
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L20
            goto L33
        L20:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.pu.ent.inf.InfiniBasePublishEntrance$saveDraftBeforePublish$4"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r6)
        L33:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r6)
            if (r0 == 0) goto L3a
            goto L43
        L3a:
            if (r6 == 0) goto L43
            java.lang.Object r0 = r5.l1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r6)
        L43:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS330S0300000_9.invoke$0(kotlin.jvm.internal.ALambdaS330S0300000_9, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS330S0300000_9 aLambdaS330S0300000_9, Object obj, Object obj2) {
        String str = (String) obj2;
        ((InterfaceC679930Qey) aLambdaS330S0300000_9.l1).dismiss();
        DraftAndPublishComponent draftAndPublishComponent = (DraftAndPublishComponent) aLambdaS330S0300000_9.l2;
        DraftAndPublishApi.SaveDraftFrom saveDraftFrom = (DraftAndPublishApi.SaveDraftFrom) aLambdaS330S0300000_9.l0;
        draftAndPublishComponent.getClass();
        int i = C430040Gmt.LIZ[saveDraftFrom.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Application application = C2317371Fga.LIZ;
                CreativeStyleToastFactory.LIZLLL(application, application.getString(R.string.__res_0x7f110dea), CreativeStyleToastFactory.ToastScene.PUBLISH);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            DraftCopyException.Companion.getClass();
            if (C427300GiT.LIZIZ(str)) {
                Application application2 = C2317371Fga.LIZ;
                CreativeStyleToastFactory.LIZLLL(application2, application2.getString(R.string.__res_0x7f112673), CreativeStyleToastFactory.ToastScene.PUBLISH);
            } else {
                Application application3 = C2317371Fga.LIZ;
                CreativeStyleToastFactory.LIZLLL(application3, application3.getString(R.string.__res_0x7f112674), CreativeStyleToastFactory.ToastScene.PUBLISH);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS330S0300000_9 aLambdaS330S0300000_9, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String path = (String) obj2;
        Intrinsics.checkNotNullParameter(path, "path");
        C0TF3 c0tf3 = ((C428040Gjf) aLambdaS330S0300000_9.l2).d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download single image success ");
        sb.append(iIntValue);
        sb.append(' ');
        sb.append(path);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS330S0300000_9.l0;
        Pair pair = new Pair(path, 1);
        Result.m1866constructorimpl(pair);
        cancellableContinuation.resumeWith(pair);
        Function2 function2 = (Function2) aLambdaS330S0300000_9.l1;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(iIntValue), path);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022 A[PHI: r6
      0x0022: PHI (r6v2 java.lang.Object) = (r6v1 java.lang.Object), (r6v4 java.lang.Object) binds: [B:5:0x0011, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS330S0300000_9 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r6 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.shortvideo.ui.BlankDialog r0 = (com.ss.android.ugc.aweme.shortvideo.ui.BlankDialog) r0
            if (r0 == 0) goto L11
            java.lang.Object r0 = X.C758960Tj9.LIZ(r0)
            kotlin.Result.m1865boximpl(r0)
        L11:
            if (r6 != 0) goto L22
            java.lang.Object r2 = r5.l1
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.CreationData) r2
            r1 = 0
            java.lang.String r0 = "publish_default"
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r6 = com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt.LIZLLL(r1, r2, r0)     // Catch: java.lang.Throwable -> L31
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L31
            goto L44
        L22:
            if (r6 == 0) goto L4a
            java.lang.Object r0 = r5.l0
            io.reactivex.SingleEmitter r0 = (io.reactivex.SingleEmitter) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.C0GEE.LIZIZ(r0, r6)
        L2e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L31:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.ui.com.ut.PublishHelper$createSaveDraftSingle$1$1$4"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r6)
        L44:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r6)
            if (r0 == 0) goto L22
        L4a:
            java.lang.Object r1 = r5.l0
            io.reactivex.SingleEmitter r1 = (io.reactivex.SingleEmitter) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishTaskError$SaveDraftError r0 = com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishTaskError.SaveDraftError.INSTANCE
            X.C0GEE.LIZ(r1, r0)
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS330S0300000_9.invoke$3(kotlin.jvm.internal.ALambdaS330S0300000_9, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS330S0300000_9 r16, java.lang.Object r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS330S0300000_9.invoke$4(kotlin.jvm.internal.ALambdaS330S0300000_9, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS330S0300000_9(C428040Gjf c428040Gjf, C428040Gjf c428040Gjf2, CancellableContinuation<? super Pair<String, Integer>> cancellableContinuation, Function2<? super Integer, ? super String, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l2 = c428040Gjf;
        this.l0 = c428040Gjf2;
        this.l1 = cancellableContinuation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS330S0300000_9(InterfaceC679930Qey interfaceC679930Qey, InterfaceC679930Qey interfaceC679930Qey2, Function1<? super AwemeDraft, Unit> function1, InfiniBasePublishEntrance infiniBasePublishEntrance) {
        super(2);
        this.$t = infiniBasePublishEntrance;
        this.l0 = interfaceC679930Qey;
        this.l1 = interfaceC679930Qey2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS330S0300000_9(RestoreDraftTask restoreDraftTask, C429110GlO c429110GlO, InterfaceC429150GlS interfaceC429150GlS, int i) {
        super(2);
        this.$t = i;
        this.l2 = restoreDraftTask;
        this.l1 = c429110GlO;
        this.l0 = interfaceC429150GlS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS330S0300000_9(BlankDialog blankDialog, BlankDialog blankDialog2, SingleEmitter<AwemeDraft> singleEmitter, CreationData creationData) {
        super(2);
        this.$t = creationData;
        this.l2 = blankDialog;
        this.l0 = blankDialog2;
        this.l1 = singleEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS330S0300000_9(InterfaceC679930Qey interfaceC679930Qey, DraftAndPublishComponent draftAndPublishComponent, DraftAndPublishApi.SaveDraftFrom saveDraftFrom, int i) {
        super(2);
        this.$t = i;
        this.l1 = interfaceC679930Qey;
        this.l2 = draftAndPublishComponent;
        this.l0 = saveDraftFrom;
    }
}
