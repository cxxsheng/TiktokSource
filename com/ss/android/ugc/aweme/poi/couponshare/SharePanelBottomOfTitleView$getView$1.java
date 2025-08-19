package com.ss.android.ugc.aweme.poi.couponshare;

import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.poi.share.business.CouponShareInfoManager;
import com.ss.android.ugc.aweme.poi.share.business.CouponShareInfoModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.couponshare.SharePanelBottomOfTitleView$getView$1", f = "SharePanelBottomOfTitleView.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class SharePanelBottomOfTitleView$getView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FrameLayout $container;
    public final /* synthetic */ String $data;
    public final /* synthetic */ LifeServiceShareTemplateView $lynxView;
    public final /* synthetic */ SharePackage $sharePackage;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePanelBottomOfTitleView$getView$1(String str, LifeServiceShareTemplateView lifeServiceShareTemplateView, SharePackage sharePackage, FrameLayout frameLayout, Continuation<? super SharePanelBottomOfTitleView$getView$1> continuation) {
        super(2, continuation);
        this.$data = str;
        this.$lynxView = lifeServiceShareTemplateView;
        this.$sharePackage = sharePackage;
        this.$container = frameLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharePanelBottomOfTitleView$getView$1(this.$data, this.$lynxView, this.$sharePackage, this.$container, continuation);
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
            CouponShareInfoModel couponShareInfoModel = CouponShareInfoManager.LIZ;
            String str = this.$data;
            this.label = 1;
            obj = CouponShareInfoManager.LIZ(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj == null) {
            return Unit.INSTANCE;
        }
        this.$lynxView.LJJ(this.$sharePackage, FormatExtensionKtKt.toJSONString(obj));
        this.$container.addView(this.$lynxView);
        return Unit.INSTANCE;
    }
}
