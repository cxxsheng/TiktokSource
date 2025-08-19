package com.ss.android.ugc.aweme.account.business.ui;

import X.AbstractC797110V8o;
import X.C0V8N;
import X.C0XNL;
import X.C1061003yf;
import X.C1111104Gc;
import X.C797120V8p;
import X.C797130V8q;
import X.C797200V8x;
import X.C797210V8y;
import X.C799130VGi;
import X.InterfaceC799830VJa;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginLimitLargeFontExp;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountOverseaOtherLoginSectionView extends ConstraintLayout implements InterfaceC799830VJa<C0V8N, AbstractC797110V8o> {
    public final TextView a;
    public final TextView b;
    public final LinearLayout c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoginItemConfig {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoginItemConfig[] $VALUES;
        public static final LoginItemConfig Email;
        public static final LoginItemConfig Google;
        public final AbstractC797110V8o actionIntent;
        public final int iconRes;
        public final String text;

        public static EnumEntries<LoginItemConfig> getEntries() {
            return $ENTRIES;
        }

        public final AbstractC797110V8o getActionIntent() {
            return this.actionIntent;
        }

        public final int getIconRes() {
            return this.iconRes;
        }

        public final String getText() {
            return this.text;
        }

        public static LoginItemConfig[] values() {
            return (LoginItemConfig[]) $VALUES.clone();
        }

        static {
            LoginItemConfig loginItemConfig = new LoginItemConfig("Google", 0, R.drawable.__res_0x7f0807aa, "Google 登录", C797130V8q.LIZ);
            Google = loginItemConfig;
            LoginItemConfig loginItemConfig2 = new LoginItemConfig("Email", 1, R.drawable.__res_0x7f080782, "邮箱登录", C797120V8p.LIZ);
            Email = loginItemConfig2;
            LoginItemConfig[] loginItemConfigArr = {loginItemConfig, loginItemConfig2};
            $VALUES = loginItemConfigArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loginItemConfigArr);
        }

        public static LoginItemConfig valueOf(String str) {
            return (LoginItemConfig) Enum.valueOf(LoginItemConfig.class, str);
        }

        public LoginItemConfig(String str, int i, int i2, String str2, AbstractC797110V8o abstractC797110V8o) {
            this.iconRes = i2;
            this.text = str2;
            this.actionIntent = abstractC797110V8o;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOverseaOtherLoginSectionView", "com_ss_android_ugc_aweme_account_business_ui_AccountOverseaOtherLoginSectionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountOverseaOtherLoginSectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountOverseaOtherLoginSectionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup.inflate(context, R.layout.__res_0x7f0d03cf, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.so3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.stk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p1j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final void D1(Fragment fragment, C0V8N uiState, Function1<? super AbstractC797110V8o, Unit> intentHandler) {
        LoginItemConfig loginItemConfig;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        if (AccountLoginLimitLargeFontExp.LIZ()) {
            C1111104Gc.LIZJ(this.a, 15.0f);
            C1111104Gc.LIZJ(this.b, 15.0f);
        }
        for (Object obj : uiState.LIZ) {
            if (Intrinsics.areEqual(obj, "google") && C797210V8y.LIZIZ.isReady()) {
                loginItemConfig = LoginItemConfig.Google;
            } else if (Intrinsics.areEqual(obj, "email") && C799130VGi.LIZ()) {
                loginItemConfig = LoginItemConfig.Email;
            }
            if (loginItemConfig != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1061003yf c1061003yf = new C1061003yf(context);
                C797200V8x c797200V8x = new C797200V8x(loginItemConfig.getIconRes(), loginItemConfig.getText());
                Intrinsics.checkNotNullParameter(AFLambdaS377S0000000_19.get$arr$(241), "intentHandler");
                c1061003yf.a.setImageResource(c797200V8x.LIZ);
                c1061003yf.b.setText(c797200V8x.LIZIZ);
                if (AccountLoginLimitLargeFontExp.LIZ()) {
                    ImageView imageView = c1061003yf.a;
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = C1111104Gc.LIZIZ(24);
                        layoutParams.height = C1111104Gc.LIZIZ(24);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                        C1111104Gc.LIZJ(c1061003yf.b, 15.0f);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                LinearLayout linearLayout = this.c;
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, (int) UIUtils.dip2Px(getContext(), 44.0f));
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) UIUtils.dip2Px(getContext(), 6.0f);
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) UIUtils.dip2Px(getContext(), 6.0f);
                linearLayout.addView(c1061003yf, layoutParams2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1061003yf, new ACListenerS16S0200000_2(intentHandler, loginItemConfig, 280));
            } else {
                continue;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS40S0100000_2(intentHandler, (Function1<? super View, Unit>) MediaPlayer.MEDIA_PLAYER_OPTION_CODECPOOL_RESPONSE));
    }
}
