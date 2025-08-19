package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.ailike;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AIMsgSugLoadingView extends ExViewStub {
    public LottieAnimationView a;
    public final Lazy b;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1a78;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        String str;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.abu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        setVisibility(0);
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animView");
            lottieAnimationView = null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getApplication().isNightMode()) {
            str = "ai_response_loading_night.json";
        } else {
            str = "ai_response_loading.json";
        }
        lottieAnimationView.setAnimation(str);
        if (platformAbility.getApplication().isNightMode()) {
            parentView.setBackground(parentView.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_dark));
        } else {
            parentView.setBackground(parentView.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIMsgSugLoadingView(ViewStub viewStub, Context context) {
        Context context2;
        super(viewStub);
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewStub != null && (context2 = viewStub.getContext()) != null) {
            RipsDslKt.getRipsValue(context2, SessionInfo.class, null, RipsScene.ChatRoom);
        }
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(208));
    }
}
