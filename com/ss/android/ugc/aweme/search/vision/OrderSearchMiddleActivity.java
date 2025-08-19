package com.ss.android.ugc.aweme.search.vision;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C338280D7v;
import android.os.Bundle;
import android.transition.Fade;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.service.SearchOrderServiceImpl;
import com.ss.android.ugc.aweme.commerce.service.ISearchOrderService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes53.dex */
public final class OrderSearchMiddleActivity extends AbsActivity {
    public boolean a = true;
    public final CoroutineScope b = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.a) {
            super.onBackPressed();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.ord29", "com_ss_android_ugc_aweme_search_vision_OrderSearchMiddleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.vis.ord29", "com_ss_android_ugc_aweme_search_vision_OrderSearchMiddleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.vision.OrderSearchMiddleActivity$onCreate$4", f = "OrderSearchMiddleActivity.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.vision.OrderSearchMiddleActivity$onCreate$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $params;
        public int label;
        public final /* synthetic */ OrderSearchMiddleActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str, OrderSearchMiddleActivity orderSearchMiddleActivity, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$params = str;
            this.this$0 = orderSearchMiddleActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$params, this.this$0, continuation);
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
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    String str = this.$params;
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        this.this$0.a = false;
                        ECSearchHybridService.LIZ.getClass();
                        Object orNull = ServiceManagerExt.getOrNull((Class<Object>) ECSearchHybridService.class);
                        Intrinsics.checkNotNull(orNull);
                        OrderSearchMiddleActivity orderSearchMiddleActivity = this.this$0;
                        String str2 = this.$params;
                        this.label = 1;
                        if (((ECSearchHybridService) orNull).LJJIJIL(orderSearchMiddleActivity, str2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new NullPointerException();
                    }
                }
            } finally {
                try {
                    OrderSearchMiddleActivity orderSearchMiddleActivity2 = this.this$0;
                    orderSearchMiddleActivity2.a = true;
                    orderSearchMiddleActivity2.finish();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                }
            }
            OrderSearchMiddleActivity orderSearchMiddleActivity22 = this.this$0;
            orderSearchMiddleActivity22.a = true;
            orderSearchMiddleActivity22.finish();
            return Unit.INSTANCE;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String strLIZ;
        ISearchOrderService iSearchOrderServiceLIZIZ;
        C338280D7v c338280D7vLIZ;
        String name = OrderSearchMiddleActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        getWindow().requestFeature(12);
        Window window = getWindow();
        Fade fade = new Fade();
        fade.setDuration(100L);
        window.setEnterTransition(fade);
        Window window2 = getWindow();
        Fade fade2 = new Fade();
        fade2.setDuration(100L);
        window2.setExitTransition(fade2);
        FrameLayout frameLayout = new FrameLayout(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
        try {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchOrderService.class, false);
            if (serviceFromMap != null) {
                iSearchOrderServiceLIZIZ = (ISearchOrderService) serviceFromMap;
            } else {
                iSearchOrderServiceLIZIZ = SearchOrderServiceImpl.LIZIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.ord29", "com_ss_android_ugc_aweme_search_vision_OrderSearchMiddleActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (iSearchOrderServiceLIZIZ == null || (c338280D7vLIZ = iSearchOrderServiceLIZIZ.LIZ()) == null) {
            strLIZ = null;
        } else {
            strLIZ = c338280D7vLIZ.LIZ(getIntent().getStringExtra("key"));
        }
        BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new AnonymousClass4(strLIZ, this, null), 3, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OrderSearchMiddleActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
