package com.ss.android.ugc.aweme.commerce.sdk.aiassistant;

import X.C0DOK;
import X.C1894460zI1;
import X.C550160Lb9;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.fragment.ECShoppingGuideFragmentParams;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.aiassistant.ShoppingAIGuideFragment$initBg$2", f = "ShoppingAIGuideFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class ShoppingAIGuideFragment$initBg$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    public final /* synthetic */ View $rootView;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ShoppingAIGuideFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingAIGuideFragment$initBg$2(ShoppingAIGuideFragment shoppingAIGuideFragment, View view, Continuation<? super ShoppingAIGuideFragment$initBg$2> continuation) {
        super(2, continuation);
        this.this$0 = shoppingAIGuideFragment;
        this.$rootView = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShoppingAIGuideFragment$initBg$2 shoppingAIGuideFragment$initBg$2 = new ShoppingAIGuideFragment$initBg$2(this.this$0, this.$rootView, continuation);
        shoppingAIGuideFragment$initBg$2.L$0 = obj;
        return shoppingAIGuideFragment$initBg$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams;
        String backgroundImage;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            if ((str == null || (backgroundImage = C550160Lb9.LIZ(str)) == null) && ((eCShoppingGuideFragmentParams = this.this$0.k) == null || (backgroundImage = eCShoppingGuideFragmentParams.getBackgroundImage()) == null)) {
                return Unit.INSTANCE;
            }
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.$rootView, R.id.wzw);
            IECHostFrescoService iECHostFrescoServiceLIZ = C0DOK.LIZ(C1894460zI1.LIZ);
            Intrinsics.checkNotNull(simpleDraweeView);
            ECUrlModel eCUrlModel = new ECUrlModel();
            eCUrlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(backgroundImage));
            iECHostFrescoServiceLIZ.bindImage(simpleDraweeView, eCUrlModel);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
