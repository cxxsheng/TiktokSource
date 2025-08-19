package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodsPosterHelper;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityPosterPresenter$initGoodsPoster$1$1$2$2", f = "EcomActivityPosterPresenter.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class EcomActivityPosterPresenter$initGoodsPoster$1$1$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ShareQrcodeConfig $config;
    public final /* synthetic */ EcomActivityPosterTemplateView $goodsQrPoster;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcomActivityPosterPresenter$initGoodsPoster$1$1$2$2(ShareQrcodeConfig shareQrcodeConfig, EcomActivityPosterTemplateView ecomActivityPosterTemplateView, Continuation<? super EcomActivityPosterPresenter$initGoodsPoster$1$1$2$2> continuation) {
        super(2, continuation);
        this.$config = shareQrcodeConfig;
        this.$goodsQrPoster = ecomActivityPosterTemplateView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcomActivityPosterPresenter$initGoodsPoster$1$1$2$2(this.$config, this.$goodsQrPoster, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        List<String> urlList;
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
            ShareQrcodeConfig shareQrcodeConfig = this.$config;
            this.label = 1;
            obj = GoodsPosterHelper.LIZLLL(shareQrcodeConfig, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        EcomActivityPosterTemplateView ecomActivityPosterTemplateView = this.$goodsQrPoster;
        UrlModel urlModelLJJLJ = ((QRCodeInfo) obj).LJJLJ();
        if (urlModelLJJLJ != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        } else {
            str = null;
        }
        EcomActivityPosterTemplateView.LJJI(ecomActivityPosterTemplateView, str);
        return Unit.INSTANCE;
    }
}
