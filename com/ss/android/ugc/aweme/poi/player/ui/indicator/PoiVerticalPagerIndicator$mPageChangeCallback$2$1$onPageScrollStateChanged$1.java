package com.ss.android.ugc.aweme.poi.player.ui.indicator;

import androidx.viewpager2.widget.ViewPager2;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.player.ui.indicator.PoiVerticalPagerIndicator$mPageChangeCallback$2$1$onPageScrollStateChanged$1", f = "PoiVerticalPagerIndicator.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PoiVerticalPagerIndicator$mPageChangeCallback$2$1$onPageScrollStateChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PoiVerticalPagerIndicator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiVerticalPagerIndicator$mPageChangeCallback$2$1$onPageScrollStateChanged$1(PoiVerticalPagerIndicator poiVerticalPagerIndicator, Continuation<? super PoiVerticalPagerIndicator$mPageChangeCallback$2$1$onPageScrollStateChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = poiVerticalPagerIndicator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiVerticalPagerIndicator$mPageChangeCallback$2$1$onPageScrollStateChanged$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            this.label = 1;
            if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ViewPager2 viewPager2 = this.this$0.f;
        if (viewPager2 != null && viewPager2.getScrollState() == 0) {
            this.this$0.c.setVisibility(8);
            this.this$0.d.setVisibility(8);
            this.this$0.e.setVisibility(8);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
