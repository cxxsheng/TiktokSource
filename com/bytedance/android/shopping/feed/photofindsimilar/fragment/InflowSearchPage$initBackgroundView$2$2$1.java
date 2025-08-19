package com.bytedance.android.shopping.feed.photofindsimilar.fragment;

import X.C2399541Ipp;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService;
import com.bytedance.mt.protector.impl.CastProtectorUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.feed.photofindsimilar.fragment.InflowSearchPage$initBackgroundView$2$2$1", f = "InflowSearchPage.kt", i = {}, l = {360}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InflowSearchPage$initBackgroundView$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $it;
    public final /* synthetic */ Ref.IntRef $resId;
    public int label;
    public final /* synthetic */ InflowSearchPage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InflowSearchPage$initBackgroundView$2$2$1(InflowSearchPage inflowSearchPage, Bitmap bitmap, Ref.IntRef intRef, Continuation<? super InflowSearchPage$initBackgroundView$2$2$1> continuation) {
        super(2, continuation);
        this.this$0 = inflowSearchPage;
        this.$it = bitmap;
        this.$resId = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InflowSearchPage$initBackgroundView$2$2$1(this.this$0, this.$it, this.$resId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.shopping.feed.photofindsimilar.fragment.InflowSearchPage$initBackgroundView$2$2$1$1", f = "InflowSearchPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.shopping.feed.photofindsimilar.fragment.InflowSearchPage$initBackgroundView$2$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Bitmap $it;
        public final /* synthetic */ Ref.IntRef $resId;
        public int label;
        public final /* synthetic */ InflowSearchPage this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Bitmap bitmap, Ref.IntRef intRef, InflowSearchPage inflowSearchPage, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$it = bitmap;
            this.$resId = intRef;
            this.this$0 = inflowSearchPage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$it, this.$resId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer mainColorByPalette;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                IECAnchorV3HostService iECAnchorV3HostService = C2399541Ipp.LIZIZ.getIECAnchorV3HostService();
                if (iECAnchorV3HostService != null && (mainColorByPalette = iECAnchorV3HostService.getMainColorByPalette(this.$it)) != null) {
                    Ref.IntRef intRef = this.$resId;
                    InflowSearchPage inflowSearchPage = this.this$0;
                    int iIntValue = mainColorByPalette.intValue();
                    float[] fArr = new float[3];
                    CastProtectorUtils.RGBToHSV(Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue), fArr);
                    intRef.element = inflowSearchPage.getFullBackgroundRes(fArr[0]);
                    return Unit.INSTANCE;
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$it, this.$resId, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        InflowSearchPage inflowSearchPage = this.this$0;
        ImageView imageView = inflowSearchPage.topCardBgTwo;
        if (imageView != null) {
            imageView.setImageResource(this.$resId.element);
            FrameLayout frameLayout = inflowSearchPage.topCardBgContainer;
            if (frameLayout != null) {
                frameLayout.setAlpha(1.0f);
            }
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        return Unit.INSTANCE;
    }
}
