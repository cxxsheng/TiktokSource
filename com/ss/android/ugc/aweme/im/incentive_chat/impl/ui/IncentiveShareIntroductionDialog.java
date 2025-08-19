package com.ss.android.ugc.aweme.im.incentive_chat.impl.ui;

import X.C1844750xzq;
import X.C1844760xzr;
import X.C1844770xzs;
import X.C1845720y1P;
import X.C1849320y7D;
import X.InterfaceC1866720yZH;
import Y.AConsumerS123S0100000_36;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes31.dex */
public final class IncentiveShareIntroductionDialog extends AppCompatDialog implements ActivityStack.OnAppBackGroundListener {
    public static final C1845720y1P Companion = new C1845720y1P();
    public static Boolean shouldShowDialog;
    public View closeBtn;
    public View confirmBtn;
    public ViewGroup container;
    public final int dialogType;
    public boolean isConfirmed;
    public SmartImageView shareBtnIcon;
    public DuxTextView shareBtnText;
    public DuxTextView shareContentStepFirst;
    public DuxTextView shareContentStepSecond;
    public DuxTextView shareContentStepThird;
    public final int shareType;

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public void onAppForeground() {
    }

    public final int getDialogType() {
        return this.dialogType;
    }

    public final int getShareType() {
        return this.shareType;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public void onAppBackground() {
        dismiss();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_incentive_chat_impl_ui_IncentiveShareIntroductionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }

    private final void initView() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String str;
        String string;
        String string2;
        String string3;
        String str2;
        Observable<Unit> observableThrottleClick;
        Observable<Unit> observableThrottleClick2;
        CharSequence text;
        String string4;
        String string5;
        String string6;
        this.container = (ViewGroup) findViewById(R.id.x3y);
        this.confirmBtn = findViewById(R.id.x3v);
        this.shareContentStepFirst = (DuxTextView) findViewById(R.id.x31);
        this.shareContentStepSecond = (DuxTextView) findViewById(R.id.x32);
        this.shareContentStepThird = (DuxTextView) findViewById(R.id.x33);
        this.shareBtnIcon = (SmartImageView) findViewById(R.id.x3w);
        this.shareBtnText = (DuxTextView) findViewById(R.id.x3x);
        this.closeBtn = findViewById(R.id.c_x_res_0x7f0a19ab);
        ViewGroup viewGroup = this.container;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = StatusBarUtils.getStatusBarHeight(getContext()) / 2;
            ViewGroup viewGroup2 = this.container;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
            }
        }
        int i = this.shareType;
        boolean z = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    str = "";
                } else {
                    View view = this.confirmBtn;
                    if (view != null) {
                        view.setBackgroundResource(R.drawable.__res_0x7f082352);
                    }
                    SmartImageView smartImageView = this.shareBtnIcon;
                    if (smartImageView != null) {
                        smartImageView.setActualImageResource(R.drawable.__res_0x7f08238e);
                    }
                    DuxTextView duxTextView = this.shareBtnText;
                    if (duxTextView != null) {
                        duxTextView.setText(getContext().getString(R.string.__res_0x7f113711));
                    }
                    str = "微博";
                }
            } else {
                View view2 = this.confirmBtn;
                if (view2 != null) {
                    view2.setBackgroundResource(R.drawable.__res_0x7f082350);
                }
                SmartImageView smartImageView2 = this.shareBtnIcon;
                if (smartImageView2 != null) {
                    smartImageView2.setActualImageResource(R.drawable.__res_0x7f08238c);
                }
                DuxTextView duxTextView2 = this.shareBtnText;
                if (duxTextView2 != null) {
                    duxTextView2.setText(getContext().getString(R.string.__res_0x7f11370f));
                }
                str = "QQ";
            }
        } else {
            View view3 = this.confirmBtn;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.__res_0x7f082351);
            }
            SmartImageView smartImageView3 = this.shareBtnIcon;
            if (smartImageView3 != null) {
                smartImageView3.setActualImageResource(R.drawable.__res_0x7f08238d);
            }
            DuxTextView duxTextView3 = this.shareBtnText;
            if (duxTextView3 != null) {
                duxTextView3.setText(getContext().getString(R.string.__res_0x7f113710));
            }
            str = "微信";
        }
        int i2 = this.dialogType;
        ShareScene shareScene = ShareScene.PRIVATE;
        if (i2 == shareScene.getValue()) {
            C1844770xzs c1844770xzsLJIILL = C1844750xzq.LIZ().LJIILL();
            if (c1844770xzsLJIILL == null || (string4 = c1844770xzsLJIILL.LIZ()) == null) {
                string4 = getContext().getString(R.string.__res_0x7f113713);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            }
            String strReplace = new Regex("#share_channel#").replace(string4, str);
            DuxTextView duxTextView4 = this.shareContentStepFirst;
            if (duxTextView4 != null) {
                duxTextView4.setText(strReplace);
            }
            DuxTextView duxTextView5 = this.shareContentStepSecond;
            if (duxTextView5 != null) {
                C1844770xzs c1844770xzsLJIILL2 = C1844750xzq.LIZ().LJIILL();
                if (c1844770xzsLJIILL2 == null || (string6 = c1844770xzsLJIILL2.LIZIZ()) == null) {
                    string6 = getContext().getString(R.string.__res_0x7f113717);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                }
                duxTextView5.setText(string6);
            }
            DuxTextView duxTextView6 = this.shareContentStepThird;
            if (duxTextView6 != null) {
                C1844770xzs c1844770xzsLJIILL3 = C1844750xzq.LIZ().LJIILL();
                if (c1844770xzsLJIILL3 == null || (string5 = c1844770xzsLJIILL3.LIZJ()) == null) {
                    string5 = getContext().getString(R.string.__res_0x7f113719);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                }
                duxTextView6.setText(string5);
            }
        } else if (this.dialogType == ShareScene.GROUP.getValue()) {
            C1844770xzs c1844770xzsLJIILL4 = C1844750xzq.LIZ().LJIILL();
            if (c1844770xzsLJIILL4 == null || (string = c1844770xzsLJIILL4.LIZ()) == null) {
                string = getContext().getString(R.string.__res_0x7f113713);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            String strReplace2 = new Regex("#share_channel#").replace(string, str);
            DuxTextView duxTextView7 = this.shareContentStepFirst;
            if (duxTextView7 != null) {
                duxTextView7.setText(strReplace2);
            }
            DuxTextView duxTextView8 = this.shareContentStepSecond;
            if (duxTextView8 != null) {
                C1844760xzr c1844760xzrLJII = C1844750xzq.LIZ().LJII();
                if (c1844760xzrLJII == null || (string3 = c1844760xzrLJII.LIZ()) == null) {
                    string3 = getContext().getString(R.string.__res_0x7f113717);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                }
                duxTextView8.setText(string3);
            }
            DuxTextView duxTextView9 = this.shareContentStepThird;
            if (duxTextView9 != null) {
                C1844760xzr c1844760xzrLJII2 = C1844750xzq.LIZ().LJII();
                if (c1844760xzrLJII2 == null || (string2 = c1844760xzrLJII2.LIZIZ()) == null) {
                    string2 = getContext().getString(R.string.__res_0x7f113718);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                duxTextView9.setText(string2);
            }
        }
        DuxTextView duxTextView10 = this.shareContentStepFirst;
        if (duxTextView10 != null && (text = duxTextView10.getText()) != null) {
            new Regex("#share_channel#").replace(text, str);
        }
        this.isConfirmed = false;
        View view4 = this.closeBtn;
        if (view4 != null && (observableThrottleClick2 = ViewKt.throttleClick(view4, 1024L)) != null) {
            observableThrottleClick2.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 219), 31), new AConsumerS123S0100000_36((Function1) AFLambdaS381S0000000_23.get$arr$(234), 31));
        }
        View view5 = this.confirmBtn;
        if (view5 != null && (observableThrottleClick = ViewKt.throttleClick(view5, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 220), 31), new AConsumerS123S0100000_36((Function1) AFLambdaS381S0000000_23.get$arr$(235), 31));
        }
        if (this.dialogType != shareScene.getValue()) {
            z = false;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", "invite_friends_panel");
        if (z) {
            str2 = "private";
        } else {
            str2 = "group";
        }
        c1849320y7DLJI.LJJIFFI("invite_type", str2);
        mobEvent.onEventV3("password_copy_show", c1849320y7DLJI.builder());
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_incentive_chat_impl_ui_IncentiveShareIntroductionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AppCompatDialog appCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(appCompatDialog);
        }
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d14a8);
        ActivityStack.addAppBackGroundListener(this);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveShareIntroductionDialog(Context context, int i, int i2) {
        super(context, R.style.__res_0x7f120832);
        Intrinsics.checkNotNullParameter(context, "context");
        this.shareType = i;
        this.dialogType = i2;
    }
}
