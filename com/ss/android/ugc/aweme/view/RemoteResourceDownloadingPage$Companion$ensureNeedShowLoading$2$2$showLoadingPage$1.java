package com.ss.android.ugc.aweme.view;

import X.C500380Jd3;
import X.C761090Tma;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$showLoadingPage$1", f = "RemoteResourceDownloadingPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$showLoadingPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$showLoadingPage$1(Activity activity, Continuation<? super RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$showLoadingPage$1> continuation) {
        super(2, continuation);
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$showLoadingPage$1(this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FragmentActivity fragmentActivity;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            RemoteResourceDownloadingPage.Companion companion = RemoteResourceDownloadingPage.Companion;
            Activity activity = this.$activity;
            companion.getClass();
            String strLIZ = C500380Jd3.LIZ();
            strLIZ.toString();
            if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
                Activity[] activityStack = ActivityStack.getActivityStack();
                Intrinsics.checkNotNull(activityStack);
                int length = activityStack.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Activity activity2 = activityStack[i];
                    if (activity2 instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) activity2;
                        if (fragmentActivity != null) {
                        }
                    } else {
                        i++;
                    }
                }
            } else {
                RemoteResourceDownloadingPage remoteResourceDownloadingPage = new RemoteResourceDownloadingPage();
                Bundle bundle = new Bundle();
                bundle.putString("RemoteResourceDownloadPage", strLIZ);
                remoteResourceDownloadingPage.setArguments(bundle);
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                remoteResourceDownloadingPage.show(supportFragmentManager, "RemoteResourceDownloadPage");
                C761090Tma.LIZJ.LJIIJ("[showLoadingPage] start show loading page.");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
