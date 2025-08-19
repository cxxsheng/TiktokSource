package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home;

import X.C047S;
import X.C1018870cVm;
import X.C550980LcT;
import Y.ACListenerS24S0300000_23;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController$initToolbar$2", f = "HomeController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HomeController$initToolbar$2 extends SuspendLambda implements Function2<C550980LcT, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LinearLayout $toolBarView;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ HomeController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeController$initToolbar$2(LinearLayout linearLayout, HomeController homeController, Continuation<? super HomeController$initToolbar$2> continuation) {
        super(2, continuation);
        this.$toolBarView = linearLayout;
        this.this$0 = homeController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomeController$initToolbar$2 homeController$initToolbar$2 = new HomeController$initToolbar$2(this.$toolBarView, this.this$0, continuation);
        homeController$initToolbar$2.L$0 = obj;
        return homeController$initToolbar$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C550980LcT c550980LcT, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c550980LcT, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C550980LcT c550980LcT = (C550980LcT) this.L$0;
            if (c550980LcT != null) {
                List<C1018870cVm> list = c550980LcT.LIZ;
                int i = 0;
                if (list != null && !list.isEmpty()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.$toolBarView);
                    this.$toolBarView.setVisibility(0);
                    List listReversed = CollectionsKt___CollectionsKt.reversed(list);
                    LinearLayout linearLayout = this.$toolBarView;
                    HomeController homeController = this.this$0;
                    for (Object obj2 : listReversed) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1018870cVm c1018870cVm = (C1018870cVm) obj2;
                        String strLIZJ = c1018870cVm.LIZJ();
                        if (strLIZJ != null) {
                            ECSmartImageView eCSmartImageView = new ECSmartImageView(linearLayout.getContext());
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C047S.LIZ(Boxing.boxInt(24)), C047S.LIZ(Boxing.boxInt(24)));
                            if (i != list.size() - 1) {
                                layoutParams.setMarginEnd(C047S.LIZ(Boxing.boxInt(16)));
                            }
                            linearLayout.addView(eCSmartImageView, layoutParams);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZJ);
                            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                            lightenImageRequestBuilderLoad.into(eCSmartImageView);
                            lightenImageRequestBuilderLoad.display();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCSmartImageView, new ACListenerS24S0300000_23(eCSmartImageView, c1018870cVm, homeController, 3));
                        }
                        i = i2;
                    }
                    return Unit.INSTANCE;
                }
            }
            this.$toolBarView.setVisibility(8);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
