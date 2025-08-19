package com.ss.android.ugc.aweme.search.activity;

import X.C02Q0;
import X.C677230Qac;
import X.C777820UWj;
import Y.ACallableS412S0100000_25;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.activity.SearchResultActivity$onBackPressedInner$3", f = "SearchResultActivity.kt", i = {}, l = {1424}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class SearchResultActivity$onBackPressedInner$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $fromPage;
    public final /* synthetic */ boolean $fromSwipeBackGesture;
    public final /* synthetic */ boolean $fromSystem;
    public int label;
    public final /* synthetic */ SearchResultActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultActivity$onBackPressedInner$3(boolean z, SearchResultActivity searchResultActivity, boolean z2, String str, Continuation<? super SearchResultActivity$onBackPressedInner$3> continuation) {
        super(2, continuation);
        this.$fromSwipeBackGesture = z;
        this.this$0 = searchResultActivity;
        this.$fromSystem = z2;
        this.$fromPage = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchResultActivity$onBackPressedInner$3(this.$fromSwipeBackGesture, this.this$0, this.$fromSystem, this.$fromPage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    if (!this.$fromSwipeBackGesture) {
                        z = true;
                    } else {
                        z = false;
                    }
                    WeakReference weakReference = new WeakReference(this.this$0);
                    this.label = 1;
                    obj = SearchPageSlideTool.LJ(z, weakReference, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                C777820UWj c777820UWj = (C777820UWj) obj;
                if (!this.this$0.isFinishing() && !this.this$0.isDestroyed()) {
                    this.this$0.c4(this.$fromPage, C677230Qac.LIZ(), c777820UWj.LIZIZ, this.$fromSystem, this.$fromSwipeBackGesture);
                    if (!C02Q0.LIZ(this.this$0.getSupportFragmentManager())) {
                        super/*androidx.activity.ComponentActivity*/.onBackPressed();
                    } else {
                        Task.call(new ACallableS412S0100000_25(this.this$0, 15), Task.UI_THREAD_EXECUTOR);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.act.SearchResultActivity$onBackPressedInner$3", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
            this.this$0.C = false;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.C = false;
            throw th;
        }
    }
}
