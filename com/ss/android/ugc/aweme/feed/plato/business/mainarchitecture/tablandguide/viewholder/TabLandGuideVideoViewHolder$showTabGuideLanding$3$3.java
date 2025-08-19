package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder;

import X.C1022180cb7;
import X.C1D5G;
import X.InterfaceC1005100c9Z;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder$reallyShowBackRecommendBubbleInternal$1;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder$showTabGuideLanding$3$3", f = "TabLandGuideVideoViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class TabLandGuideVideoViewHolder$showTabGuideLanding$3$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ TabLandGuideVideoViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLandGuideVideoViewHolder$showTabGuideLanding$3$3(TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder, Continuation<? super TabLandGuideVideoViewHolder$showTabGuideLanding$3$3> continuation) {
        super(2, continuation);
        this.this$0 = tabLandGuideVideoViewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLandGuideVideoViewHolder$showTabGuideLanding$3$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1D5G mPFHomeTabBubbleAbility;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = this.this$0;
            tabLandGuideVideoViewHolder.LJLLI("showBackRecommentBubbble");
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity != null && (mainActivity instanceof FragmentActivity) && !mainActivity.isFinishing() && (mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility()) != null) {
                mPFHomeTabBubbleAbility.Cb0(new C1022180cb7("homepage_hot", "点这里回到推荐", 5), new InterfaceC1005100c9Z() { // from class: X.13Jy
                    @Override // X.InterfaceC1005100c9Z
                    public final void onDismiss() {
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onFail(String failMessage) {
                        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void LIZ() {
                        tabLandGuideVideoViewHolder.LJLJL();
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onShow() {
                        String strLJFF;
                        TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder2 = tabLandGuideVideoViewHolder;
                        tabLandGuideVideoViewHolder2.LJLLI("reallyShowBackRecommendBubbleInternal");
                        Lazy lazy = TabLandGuideStrategy.LIZ;
                        C20035813Kv c20035813Kv = tabLandGuideVideoViewHolder2.m4;
                        if (c20035813Kv != null && (strLJFF = c20035813Kv.LJFF()) != null) {
                            ((HashMap) TabLandGuideStrategy.LJ.getValue()).put(strLJFF, Boolean.TRUE);
                        }
                        BuildersKt__Builders_commonKt.async$default(tabLandGuideVideoViewHolder2.M4, null, null, new TabLandGuideVideoViewHolder$reallyShowBackRecommendBubbleInternal$1(tabLandGuideVideoViewHolder2, null), 3, null);
                        tabLandGuideVideoViewHolder2.J4 = true;
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
