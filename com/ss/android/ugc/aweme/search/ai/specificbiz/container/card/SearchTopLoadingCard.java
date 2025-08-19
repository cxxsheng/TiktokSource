package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card;

import X.C1200500hEj;
import X.InterfaceC1202680hIF;
import X.InterfaceC1203970hKK;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class SearchTopLoadingCard extends AbstractCachalotCard<String> {
    public final Lazy e;
    public final LottieAnimationView f;
    public final View g;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return this.g;
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        C1200500hEj.LIZ("TopLoadingCard onDetachedFromWindow");
        super.onDetachedFromWindow();
        this.f.pauseAnimation();
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        C1200500hEj.LIZ("TopLoadingCard onAttachedToWindow");
        super.onAttachedToWindow();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
        this.f.resumeAnimation();
        this.f.playAnimation();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.SearchTopLoadingCard$onAttachedToWindow$1", f = "SearchTopLoadingCard.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.SearchTopLoadingCard$onAttachedToWindow$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchTopLoadingCard.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC1202680hIF interfaceC1202680hIFYk1;
            InterfaceC1203970hKK interfaceC1203970hKKLIZLLL;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                SearchAiViewModel searchAiViewModel = (SearchAiViewModel) SearchTopLoadingCard.this.e.getValue();
                if (searchAiViewModel != null && (interfaceC1202680hIFYk1 = searchAiViewModel.Yk1()) != null && (interfaceC1203970hKKLIZLLL = interfaceC1202680hIFYk1.LIZLLL()) != null) {
                    this.label = 1;
                    if (interfaceC1203970hKKLIZLLL.o0(false, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchTopLoadingCard(CachalotContext cachalotContext) {
        super(cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(cachalotContext, 291));
        LottieAnimationView lottieAnimationView = new LottieAnimationView(cachalotContext.LIZJ);
        float f = 15;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, layoutParams);
        lottieAnimationView.setAnimation("lottie/search_ai_top_loading.json");
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.setVisibility(0);
        this.f = lottieAnimationView;
        FrameLayout frameLayout = new FrameLayout(cachalotContext.LIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        frameLayout.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        frameLayout.addView(lottieAnimationView);
        this.g = frameLayout;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final /* bridge */ /* synthetic */ void onBindData(Object obj, JSONObject jSONObject) {
    }
}
