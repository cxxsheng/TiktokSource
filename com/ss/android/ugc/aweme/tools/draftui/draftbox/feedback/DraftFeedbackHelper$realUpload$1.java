package com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback;

import X.C739390Ssg;
import X.InterfaceC679930Qey;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback.DraftFeedbackHelper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback.DraftFeedbackHelper$realUpload$1", f = "DraftFeedbackHelper.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftFeedbackHelper$realUpload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ Function1<String, Unit> $callback;
    public final /* synthetic */ Set<BriefAwemeDraft> $drafts;
    public final /* synthetic */ Ref.ObjectRef<Disposable> $mockProgressDisposable;
    public final /* synthetic */ InterfaceC679930Qey $progressDialog;
    public final /* synthetic */ AtomicBoolean $userClickCancel;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftFeedbackHelper$realUpload$1(FragmentActivity fragmentActivity, Ref.ObjectRef<Disposable> objectRef, Set<? extends BriefAwemeDraft> set, InterfaceC679930Qey interfaceC679930Qey, AtomicBoolean atomicBoolean, Function1<? super String, Unit> function1, Continuation<? super DraftFeedbackHelper$realUpload$1> continuation) {
        super(2, continuation);
        this.$activity = fragmentActivity;
        this.$mockProgressDisposable = objectRef;
        this.$drafts = set;
        this.$progressDialog = interfaceC679930Qey;
        this.$userClickCancel = atomicBoolean;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraftFeedbackHelper$realUpload$1 draftFeedbackHelper$realUpload$1 = new DraftFeedbackHelper$realUpload$1(this.$activity, this.$mockProgressDisposable, this.$drafts, this.$progressDialog, this.$userClickCancel, this.$callback, continuation);
        draftFeedbackHelper$realUpload$1.L$0 = obj;
        return draftFeedbackHelper$realUpload$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, io.reactivex.disposables.Disposable] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        AwemeDraft awemeDraftQueryDraft;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                FragmentActivity fragmentActivity = this.$activity;
                Ref.ObjectRef<Disposable> objectRef = this.$mockProgressDisposable;
                Set<BriefAwemeDraft> set = this.$drafts;
                InterfaceC679930Qey interfaceC679930Qey = this.$progressDialog;
                AtomicBoolean atomicBoolean = this.$userClickCancel;
                Function1<String, Unit> function1 = this.$callback;
                if (NetworkUtils.isNetworkAvailable(fragmentActivity)) {
                    objectRef.element = DraftRepositoryUtilsKt.LJ(new ALambdaS893S0100000_9(interfaceC679930Qey, 748), 360L, 0.75d, AFLambdaS305S0000000_9.get$arr$(697));
                    ArrayList arrayList = new ArrayList();
                    for (BriefAwemeDraft briefAwemeDraft : set) {
                        if (briefAwemeDraft instanceof AwemeDraft) {
                            awemeDraftQueryDraft = (AwemeDraft) briefAwemeDraft;
                        } else {
                            awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(briefAwemeDraft.LIZIZ());
                        }
                        if (awemeDraftQueryDraft != null) {
                            arrayList.add(awemeDraftQueryDraft);
                        }
                    }
                    List list = CollectionsKt___CollectionsKt.toList(arrayList);
                    CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
                    DraftFeedbackHelper$realUpload$1$1$3 draftFeedbackHelper$realUpload$1$1$3 = new DraftFeedbackHelper$realUpload$1$1$3(list, atomicBoolean, function1, fragmentActivity, null);
                    this.label = 1;
                    if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, draftFeedbackHelper$realUpload$1$1$3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw new DraftFeedbackHelper.NetworkNotAvailableException();
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dra.dra4.fee2.DraftFeedbackHelper$realUpload$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        InterfaceC679930Qey interfaceC679930Qey2 = this.$progressDialog;
        Ref.ObjectRef<Disposable> objectRef2 = this.$mockProgressDisposable;
        FragmentActivity fragmentActivity2 = this.$activity;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            interfaceC679930Qey2.dismiss();
            Disposable disposable = objectRef2.element;
            if (disposable != null) {
                disposable.dispose();
            }
            CreativeStyleToastFactory.LIZJ(fragmentActivity2, C739390Ssg.LIZJ(R.string.__res_0x7f11b557));
            DraftFeedbackHelper.LIZ(thM1869exceptionOrNullimpl);
        }
        InterfaceC679930Qey interfaceC679930Qey3 = this.$progressDialog;
        Ref.ObjectRef<Disposable> objectRef3 = this.$mockProgressDisposable;
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            interfaceC679930Qey3.dismiss();
            Disposable disposable2 = objectRef3.element;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
        return Unit.INSTANCE;
    }
}
