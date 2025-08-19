package com.minigame.merge.miniapp.business.gamegift;

import X.C1365340lWb;
import X.C484670Iso;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS41S0200000_29;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.minigame.merge.miniapp.business.gamegift.FloatBallLayout;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FloatBallShowHelper extends AbsFloatViewDelegate<FloatBallLayout> {
    public final BdpAppContext LIZ;
    public final C1365340lWb LIZIZ;
    public final Function1<FloatBallEvent, Unit> LIZJ;
    public boolean LIZLLL;
    public final View LJ;

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate
    public final boolean canOutOfSafeAreaY() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate
    public final boolean isAttachedToEdge() {
        return getFloatView().o;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate
    public final boolean isDraggable() {
        return getFloatView().n;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate
    public final void show() {
        getFloatView().LIZJ(this.LIZIZ, new ALambdaS860S0100000_29(this, 91));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate, com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public final void informEventUp(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getRawX() < event.getX() || (getFloatView().getWidth() - event.getX()) + event.getRawX() > ScreenUtils.INSTANCE.getScreenWidth(this.LIZ.getApplicationContext())) {
            this.LIZLLL = true;
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate, com.bytedance.minigame.merge.app.minigame.basic.floatview.FloatViewEventListener
    public final void informFallEnd(int i) {
        Function1<FloatBallEvent, Unit> function1;
        if (!getFloatView().o && (function1 = this.LIZJ) != null) {
            function1.invoke(FloatBallEvent.MOVE_END);
        }
        if (i != 0) {
            if (i == 1) {
                getFloatView().LJII(FloatBallLayout.FloatBallStatus.RIGHT);
            }
        } else {
            getFloatView().LJII(FloatBallLayout.FloatBallStatus.LEFT);
        }
        if (this.LIZLLL && !getFloatView().o) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FloatBallShowHelper_informFallEnd");
            transmitHandler.post(new Runnable() { // from class: com.minigame.merge.miniapp.business.gamegift.FloatBallShowHelper.informFallEnd.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FloatBallShowHelper.this.getFloatView().LIZ(new ALambdaS860S0100000_29(FloatBallShowHelper.this, 90));
                    FloatBallShowHelper.this.LIZLLL = false;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallShowHelper(FrameLayout rootView, FloatBallLayout floatView, C484670Iso context, AbsFloatViewDelegate.Property property, C1365340lWb initInfo, Function1 function1) {
        AbsFloatViewDelegate.AttachArea attachArea;
        int screenHeight;
        super(rootView, floatView, property);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(floatView, "floatView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(initInfo, "initInfo");
        this.LIZ = context;
        this.LIZIZ = initInfo;
        this.LIZJ = function1;
        if (context.e.isSCGame() && ((IUnityGameManagerService) context.getService(IUnityGameManagerService.class)).isNativeGame()) {
            View view = new View(rootView.getContext());
            this.LJ = view;
            rootView.addView(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            view.requestLayout();
            view.setVisibility(0);
        }
        ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 87);
        floatView.getClass();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.qui);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.mgl_float_ball_container)");
        floatView.b = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.quf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.mgl_float_ball_background)");
        floatView.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.quo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.mgl_float_ball_title_container)");
        floatView.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.quk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.mgl_float_ball_main_title)");
        floatView.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.qul);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.mgl_float_ball_sub_title)");
        floatView.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.qum);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.mgl_float_ball_tip)");
        floatView.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.qun);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(R.id.mgl_float_ball_tip_background)");
        floatView.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.qug);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(R.id.mgl_float_ball_close_btn)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        floatView.i = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtnIcon");
            imageView = null;
        }
        imageView.setEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.quh), new ACListenerS16S0200000_2(floatView, aLambdaS860S0100000_29, 252));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.quj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(R.id.mgl_float_ball_gift_widget_icon)");
        floatView.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatView, R.id.que);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(R.id.mgl_float_ball_arrow_back_icon)");
        floatView.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        bindMoveWithChildView(floatView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(floatView, new ACListenerS41S0200000_29(floatView, this, 6));
        float viewParentHeight = getViewParentHeight();
        if (((FeedDirectPlayCardService) context.getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            if (context.e.isLandScape()) {
                screenHeight = ScreenUtils.INSTANCE.getScreenWidth(context.a);
            } else {
                screenHeight = ScreenUtils.INSTANCE.getScreenHeight(context.a);
            }
            viewParentHeight = screenHeight;
        }
        if (context.e.isLandScape()) {
            float f = 8;
            float f2 = 70.0f + f;
            float f3 = f + 60.0f;
            attachArea = new AbsFloatViewDelegate.AttachArea(DuxUnitExtensionKt.dp2px(f2), viewParentHeight - DuxUnitExtensionKt.dp2px(f3), DuxUnitExtensionKt.dp2px(f2), viewParentHeight - DuxUnitExtensionKt.dp2px(f3));
        } else {
            float f4 = 8;
            float f5 = 81.0f + f4;
            float f6 = f4 + 80.0f;
            attachArea = new AbsFloatViewDelegate.AttachArea(DuxUnitExtensionKt.dp2px(f5), viewParentHeight - DuxUnitExtensionKt.dp2px(f6), DuxUnitExtensionKt.dp2px(f5), viewParentHeight - DuxUnitExtensionKt.dp2px(f6));
        }
        setAttachArea(attachArea);
    }
}
