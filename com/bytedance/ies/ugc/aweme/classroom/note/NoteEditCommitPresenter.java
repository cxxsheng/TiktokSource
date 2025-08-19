package com.bytedance.ies.ugc.aweme.classroom.note;

import X.AbstractC1831780xev;
import X.C0M03;
import X.C0UQN;
import X.C0UQP;
import X.InterfaceC21425518mI;
import Y.ACListenerS33S0200000_20;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note.NoteImageViewItem;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.CreateNoteMonitorEvent;
import com.bytedance.ies.ugc.aweme.classroom.outline.OutlineOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.uploader.image.UploadException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Job;

/* loaded from: classes14.dex */
public final class NoteEditCommitPresenter extends NoteEditBasePresenter {
    public final ViewModelLazy r;
    public AbstractC1831780xev<?> s;

    /* renamed from: t, reason: collision with root package name */
    public Job f7634t;
    public final ViewModelLazy u;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 170));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 171));

    public final CreateNoteMonitorEvent z0() {
        return (CreateNoteMonitorEvent) this.w.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        AbstractC1831780xev<?> abstractC1831780xev = this.s;
        if (abstractC1831780xev != null) {
            abstractC1831780xev.LIZIZ();
        }
        Job job = this.f7634t;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.s = null;
        this.f7634t = null;
        ((NoteCommitDialogHelper) this.v.getValue()).LIZ();
        super.onUnBind();
    }

    public NoteEditCommitPresenter() {
        int i = 0;
        this.r = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C0M03.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), i);
        this.u = new ViewModelLazy(Reflection.getOrCreateKotlinClass(OutlineOperationViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), AFLambdaS318S0000000_20.get$arr$(82), i);
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.note.NoteEditBasePresenter, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        super.s0(qModel);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.bmt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS33S0200000_20(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 21));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object y0(kotlin.coroutines.Continuation<? super com.bytedance.ies.ugc.aweme.classroom.bean.CreateNoteResponse> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter$commitNote$1
            if (r0 == 0) goto L3f
            r5 = r7
            com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter$commitNote$1 r5 = (com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter$commitNote$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3f
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 != r3) goto L45
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse r1 = (com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse) r1
            java.lang.Object r0 = r1.getData()
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter$commitNote$response$1 r1 = new com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter$commitNote$response$1
            r0 = 0
            r1.<init>(r6, r0)
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L22
            return r4
        L3f:
            com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter$commitNote$1 r5 = new com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter$commitNote$1
            r5.<init>(r6, r7)
            goto L12
        L45:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter.y0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object B0(final List<String> list, Continuation<? super Unit> continuation) {
        this.s = C0UQP.LIZ(new C0UQN(list));
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        AbstractC1831780xev<?> abstractC1831780xev = this.s;
        if (abstractC1831780xev != null) {
            abstractC1831780xev.LIZJ(new InterfaceC21425518mI() { // from class: X.0WyI
                @Override // X.InterfaceC21425518mI
                public final void LIZ() {
                }

                @Override // X.InterfaceC21425518mI
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC21425518mI
                public final void onUploadSuccess(String response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    cancellableContinuation.resumeWith(unit);
                }

                @Override // X.InterfaceC21425518mI
                public final void LIZJ(UploadException exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                    Object objCreateFailure = ResultKt.createFailure(exception);
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                }

                @Override // X.InterfaceC21425518mI
                public final void LIZIZ(int i, String str) {
                    Object next;
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
                    if (orNull == null) {
                        return;
                    }
                    Iterator it = ((EzListViewModel) this.r.getValue()).getData().getData().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((NoteImageViewItem) next).LIZLLL, orNull)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NoteImageViewItem noteImageViewItem = (NoteImageViewItem) next;
                    if (noteImageViewItem != null) {
                        noteImageViewItem.LIZJ = str;
                    }
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
        }
        return Unit.INSTANCE;
    }
}
