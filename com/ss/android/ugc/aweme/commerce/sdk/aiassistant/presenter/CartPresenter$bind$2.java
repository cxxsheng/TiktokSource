package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.presenter;

import X.C1018870cVm;
import android.view.View;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.aiassistant.presenter.CartPresenter$bind$2", f = "CartPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class CartPresenter$bind$2 extends SuspendLambda implements Function2<C1018870cVm, Continuation<? super Unit>, Object> {
    public final /* synthetic */ View $rootView;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CartPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartPresenter$bind$2(CartPresenter cartPresenter, View view, Continuation<? super CartPresenter$bind$2> continuation) {
        super(2, continuation);
        this.this$0 = cartPresenter;
        this.$rootView = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CartPresenter$bind$2 cartPresenter$bind$2 = new CartPresenter$bind$2(this.this$0, this.$rootView, continuation);
        cartPresenter$bind$2.L$0 = obj;
        return cartPresenter$bind$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1018870cVm c1018870cVm, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1018870cVm, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            if (r0 != 0) goto Lb9
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r7 = r8.L$0
            X.0cVm r7 = (X.C1018870cVm) r7
            r6 = 0
            if (r7 == 0) goto La0
            com.ss.android.ugc.aweme.commerce.sdk.aiassistant.presenter.CartPresenter r3 = r8.this$0
            android.view.View r0 = r8.$rootView
            android.content.Context r5 = r0.getContext()
            boolean r0 = r3.LIZ
            if (r0 != 0) goto L4c
            java.lang.String r4 = r7.LIZIZ()
            if (r4 == 0) goto L9b
            java.lang.String r2 = r7.LIZ()
            r0 = 1
            r3.LIZ = r0
            com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView r0 = r3.LIZJ
            if (r0 == 0) goto L31
            r0.setVisibility(r6)
        L31:
            com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView r1 = r3.LIZJ
            if (r1 == 0) goto L3d
            X.0cVt r0 = new X.0cVt
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
        L3d:
            boolean r0 = r3.LJ
            if (r0 == 0) goto L4c
            boolean r0 = r3.LIZ
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel r0 = r3.LIZIZ
            if (r0 == 0) goto L4c
            r0.bl1()
        L4c:
            java.lang.String r2 = r7.LIZJ()
            if (r2 != 0) goto L73
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "res://"
            r1.append(r0)
            if (r5 == 0) goto L9e
            java.lang.String r0 = r5.getPackageName()
        L61:
            r1.append(r0)
            r0 = 47
            r1.append(r0)
            r0 = 2131235319(0x7f0811f7, float:1.8086829E38)
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L73:
            com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView r1 = r3.LIZJ
            if (r1 == 0) goto L7c
            r0 = 33
            r1.setAdjustMode(r0)
        L7c:
            com.bytedance.lighten.core.converter.BaseImageUrlModel r1 = new com.bytedance.lighten.core.converter.BaseImageUrlModel
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
            r1.<init>(r0)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
            com.bytedance.lighten.core.ScaleType r0 = com.bytedance.lighten.core.ScaleType.CENTER_CROP
            r1.actualImageScaleType(r0)
            com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView r0 = r3.LIZJ
            r1.into(r0)
            X.0cVs r0 = new X.0cVs
            r0.<init>()
            r1.display(r0)
        L9b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9e:
            r0 = 0
            goto L61
        La0:
            com.ss.android.ugc.aweme.commerce.sdk.aiassistant.presenter.CartPresenter r2 = r8.this$0
            boolean r0 = r2.LIZ
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView r0 = r2.LIZJ
            r1 = 8
            if (r0 == 0) goto Laf
            r0.setVisibility(r1)
        Laf:
            android.widget.TextView r0 = r2.LIZLLL
            if (r0 == 0) goto Lb6
            r0.setVisibility(r1)
        Lb6:
            r2.LIZ = r6
            goto L9b
        Lb9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.presenter.CartPresenter$bind$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
