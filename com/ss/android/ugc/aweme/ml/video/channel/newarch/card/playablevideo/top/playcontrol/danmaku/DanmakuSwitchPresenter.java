package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.danmaku;

import X.AbstractC2204171B8i;
import X.InterfaceC831630Wd4;
import Y.ACListenerS45S0200000_33;
import Y.AObjectS170S0100000_33;
import Y.AObserverS397S0200000_33;
import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.danmaku.PlayableCardDanmakuModuleKt;
import com.ss.ugc.aweme.DanmakuControlStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DanmakuSwitchPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 674));
    public final AObjectS170S0100000_33 b = new AObjectS170S0100000_33(this, 308);

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        super.onViewRecycled();
        InterfaceC831630Wd4 interfaceC831630Wd4LIZ = PlayableCardDanmakuModuleKt.LIZ();
        if (interfaceC831630Wd4LIZ != null) {
            interfaceC831630Wd4LIZ.LJIIIIZZ(this.b);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        View rootView = getRootView();
        if (rootView != null) {
            rootView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0YXK
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setSelected(false);
                }
            });
        }
    }

    public final void LIZ(boolean z) {
        DanmakuControlStruct danmakuControlStruct;
        Aweme aweme = getAweme();
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.enableDanmaku) {
            View rootView = getRootView();
            if (rootView != null) {
                rootView.setVisibility(0);
            }
            View rootView2 = getRootView();
            if (rootView2 != null) {
                rootView2.setSelected(z);
            }
            if (z) {
                View rootView3 = getRootView();
                if (rootView3 != null) {
                    rootView3.setContentDescription("关闭弹幕");
                    return;
                }
                return;
            }
            View rootView4 = getRootView();
            if (rootView4 == null) {
                return;
            }
            rootView4.setContentDescription("开启弹幕");
            return;
        }
        View rootView5 = getRootView();
        if (rootView5 != null) {
            rootView5.setVisibility(8);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Drawable drawable;
        Drawable drawable2;
        AppCompatImageView appCompatImageView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        String aid = null;
        if (iDanmakuServiceLIZ.n0()) {
            IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
            int iO0 = iDanmakuServiceLIZ2.o0(true);
            IDanmakuService iDanmakuServiceLIZ3 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ3, "getService(...)");
            int iO02 = iDanmakuServiceLIZ3.o0(false);
            StateListDrawable stateListDrawable = new StateListDrawable();
            int[] iArr = {R.attr.state_selected};
            Context context = getPageContext().getContext();
            if (context != null) {
                drawable = context.getDrawable(iO0);
            } else {
                drawable = null;
            }
            stateListDrawable.addState(iArr, drawable);
            int[] iArr2 = new int[0];
            Context context2 = getPageContext().getContext();
            if (context2 != null) {
                drawable2 = context2.getDrawable(iO02);
            } else {
                drawable2 = null;
            }
            stateListDrawable.addState(iArr2, drawable2);
            View rootView = getRootView();
            if ((rootView instanceof DuxImageView) && (appCompatImageView = (AppCompatImageView) rootView) != null) {
                appCompatImageView.setImageDrawable(stateListDrawable);
            }
        }
        IDanmakuService iDanmakuServiceLIZ4 = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ4, "getService(...)");
        if (iDanmakuServiceLIZ4.v0(aweme)) {
            InterfaceC831630Wd4 interfaceC831630Wd4LIZ = PlayableCardDanmakuModuleKt.LIZ();
            if (interfaceC831630Wd4LIZ != null) {
                C2CardContext cardContext = getCardContext();
                cardContext.getClass();
                interfaceC831630Wd4LIZ.LJIIIZ(cardContext, new AObserverS397S0200000_33(aweme, this, 10), false);
            }
            IDanmakuService iDanmakuServiceLIZ5 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ5, "getService(...)");
            String strLIZIZ = PlayableCardDanmakuModuleKt.LIZIZ();
            Aweme aweme2 = getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            LIZ(iDanmakuServiceLIZ5.T(strLIZIZ, aid));
            View rootView2 = getRootView();
            if (rootView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView2, new ACListenerS45S0200000_33(rootView2, this, 13));
                return;
            }
            return;
        }
        View rootView3 = getRootView();
        if (rootView3 == null) {
            return;
        }
        rootView3.setVisibility(8);
    }
}
