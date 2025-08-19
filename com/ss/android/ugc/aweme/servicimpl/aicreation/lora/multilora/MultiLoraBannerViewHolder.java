package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.multilora;

import X.C0GRX;
import X.C2227308hI;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class MultiLoraBannerViewHolder extends BannerViewHolder {
    public static Job i;
    public final SmartImageView h;

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onSelect() {
        super.onSelect();
        i = BuildersKt__Builders_commonKt.launch$default(getSelectScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLoraBannerViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bn6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.multilora.MultiLoraBannerViewHolder$onSelect$1", f = "MultiLoraBannerViewHolder.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.multilora.MultiLoraBannerViewHolder$onSelect$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MultiLoraBannerViewHolder.this.new AnonymousClass1(continuation);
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
                if (DelayKt.delay(3500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MultiLoraBannerViewHolder.this.playDone();
            return Unit.INSTANCE;
        }
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof C0GRX) {
            UrlModel urlModel = new UrlModel();
            C0GRX c0grx = (C0GRX) data;
            urlModel.setUri(c0grx.b.uri);
            urlModel.setUrlList(c0grx.b.urlList);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.callerId("multi_lora_banner");
            lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.IMMEDIATE;
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(this.h);
            lightenImageRequestBuilderLoad.display();
        }
    }
}
