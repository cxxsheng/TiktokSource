package com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback;

import X.C01OT;
import X.C1374160lkp;
import X.C757880ThP;
import X.InterfaceC1900860zSL;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback.DraftFeedbackHelper;
import com.ss.android.ugc.aweme.upload.UploadScene;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback.DraftFeedbackHelper$realUpload$1$1$3", f = "DraftFeedbackHelper.kt", i = {}, l = {139, 148}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftFeedbackHelper$realUpload$1$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ Function1<String, Unit> $callback;
    public final /* synthetic */ List<AwemeDraft> $draftsData;
    public final /* synthetic */ AtomicBoolean $userClickCancel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftFeedbackHelper$realUpload$1$1$3(List<? extends AwemeDraft> list, AtomicBoolean atomicBoolean, Function1<? super String, Unit> function1, FragmentActivity fragmentActivity, Continuation<? super DraftFeedbackHelper$realUpload$1$1$3> continuation) {
        super(2, continuation);
        this.$draftsData = list;
        this.$userClickCancel = atomicBoolean;
        this.$callback = function1;
        this.$activity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftFeedbackHelper$realUpload$1$1$3(this.$draftsData, this.$userClickCancel, this.$callback, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    C01OT c01ot = (C01OT) obj;
                    strLIZIZ = c01ot.LIZIZ();
                    if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                        z = false;
                    }
                    if (z && c01ot.LIZ() == 0) {
                        FragmentActivity fragmentActivity = this.$activity;
                        Intent intent = new Intent();
                        intent.setData(Uri.parse(DraftFeedbackHelper.LIZ).buildUpon().appendQueryParameter("draft_im_url", c01ot.LIZIZ()).build());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivity, intent);
                        DraftFeedbackHelper.LIZ(null);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("http resp error");
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            DraftMonitorLog.LIZIZ("[Feedback] package...");
            try {
                File file = C757880ThP.LIZ;
                String strLIZIZ2 = C757880ThP.LIZIZ(this.$draftsData);
                Intrinsics.checkNotNull(strLIZIZ2);
                DraftMonitorLog.LIZIZ("[Feedback] upload...");
                String str = DraftFeedbackHelper.LIZ;
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                C1374160lkp.LIZ(new InterfaceC1900860zSL() { // from class: X.0GjF
                    @Override // X.InterfaceC1900860zSL
                    public final void onSuccess(String tokenKey) {
                        Intrinsics.checkNotNullParameter(tokenKey, "tokenKey");
                        CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(tokenKey);
                        cancellableContinuation.resumeWith(tokenKey);
                    }

                    @Override // X.InterfaceC1900860zSL
                    public final void LIZ(Throwable th) {
                        DraftMonitorLog.LIZIZ("[Feedback] upload error!");
                        DraftFeedbackHelper.LIZ(th);
                        CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl;
                        if (th == null) {
                            th = new NullPointerException();
                        }
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        cancellableContinuation.resumeWith(objCreateFailure);
                    }
                }, UploadScene.SmartStickPoint, strLIZIZ2, AFLambdaS362S0000000_9.get$arr$(569));
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.fee2.DraftFeedbackHelper$realUpload$1$1$3", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                throw new DraftFeedbackHelper.PackageException(e);
            }
        }
        String str2 = (String) obj;
        if (!this.$userClickCancel.get()) {
            Lazy lazy = DraftFeedbackHelper.LIZJ;
            ((Keva) lazy.getValue()).clear();
            Keva keva = (Keva) lazy.getValue();
            List<AwemeDraft> list = this.$draftsData;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((AwemeDraft) it.next()).LJJIII());
            }
            keva.storeString("creation_id", arrayList.toString());
            Function1<String, Unit> function1 = this.$callback;
            if (function1 != null) {
                function1.invoke(str2);
            }
            StringBuilder sb = new StringBuilder("[Feedback] upload success: tokenKey = ");
            sb.append(str2);
            sb.append(", draft-ids: ");
            List<AwemeDraft> list2 = this.$draftsData;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((AwemeDraft) it2.next()).LJJIII());
            }
            sb.append(arrayList2);
            DraftMonitorLog.LIZIZ(sb.toString());
            if (this.$callback == null) {
                IFeedbackRequest iFeedbackRequest = (IFeedbackRequest) DraftFeedbackHelper.LIZLLL.getValue();
                this.label = 2;
                obj = iFeedbackRequest.getFeedbackUrl(str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                C01OT c01ot2 = (C01OT) obj;
                strLIZIZ = c01ot2.LIZIZ();
                if (strLIZIZ != null) {
                    z = false;
                }
                if (z) {
                }
                throw new IllegalStateException("http resp error");
            }
            DraftFeedbackHelper.LIZ(null);
            return Unit.INSTANCE;
        }
        throw new CancellationException();
    }
}
