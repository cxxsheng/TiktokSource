package com.bytedance.android.livesdk.livecommerce.room.widgets.floatwindow;

import X.C2346411GmK;
import X.C624760OVr;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.ec.model.response.ECFloatWindowColumnLayout;
import com.bytedance.android.ec.model.response.ECFloatWindowInfo;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FloatWindowPanelViewManager {
    public static Boolean LJIIIIZZ;
    public final Context LIZ;
    public final C2346411GmK LIZIZ;
    public View LIZJ;
    public ECNetImageView LIZLLL;
    public ECNetImageView LJ;
    public ImageButton LJFF;
    public LinearLayout LJI;
    public C624760OVr LJII;

    public final void LIZLLL() {
        boolean zBooleanValue;
        Boolean bool = LJIIIIZZ;
        final boolean zBooleanValue2 = true;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        LJIIIIZZ = Boolean.valueOf(!zBooleanValue);
        LJ();
        final C624760OVr c624760OVr = this.LJII;
        Boolean bool2 = LJIIIIZZ;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        }
        if (c624760OVr != null) {
            AsyncTaskKt.asyncEvent("recordSizeInfoClickEvent", new Runnable() { // from class: X.0OVp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    String infoType;
                    ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.0OVs
                    };
                    eCEventV3.LIZLLL("anchor_id", this.a.LIZIZ.Zk1().getValue());
                    eCEventV3.LIZLLL("product_id", c624760OVr.LIZIZ);
                    eCEventV3.LIZLLL("commodity_id", c624760OVr.LIZJ);
                    eCEventV3.LIZLLL("commodity_type", c624760OVr.LIZLLL);
                    eCEventV3.LIZLLL("room_id", this.a.LIZIZ.pl1().getValue());
                    if (zBooleanValue2) {
                        str = "expand";
                    } else {
                        str = "close";
                    }
                    eCEventV3.LIZLLL("click_type", str);
                    ECFloatWindowInfo eCFloatWindowInfo = c624760OVr.LIZ;
                    if (eCFloatWindowInfo == null || (infoType = eCFloatWindowInfo.getInfoType()) == null) {
                        infoType = "";
                    }
                    eCEventV3.LIZLLL("info_type", infoType);
                    eCEventV3.LJII();
                }
            });
        }
        UtilityKotlinExtentionsKt.LJFF(new ALambdaS845S0100000_14(this, CameraPositionSearchWaitTime.DEFAULT));
    }

    public final void LJ() {
        boolean zBooleanValue;
        Boolean bool = LJIIIIZZ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        LinearLayout linearLayout = null;
        if (zBooleanValue) {
            ImageButton imageButton = this.LJFF;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivArrow");
                imageButton = null;
            }
            imageButton.setRotation(180.0f);
            LinearLayout linearLayout2 = this.LJI;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutContent");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setVisibility(0);
            return;
        }
        ImageButton imageButton2 = this.LJFF;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivArrow");
            imageButton2 = null;
        }
        imageButton2.setRotation(0.0f);
        LinearLayout linearLayout3 = this.LJI;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutContent");
        } else {
            linearLayout = linearLayout3;
        }
        linearLayout.setVisibility(8);
    }

    public final void LIZJ(ECFloatWindowColumnLayout eCFloatWindowColumnLayout) {
        ECFloatWindowInfo eCFloatWindowInfo;
        Integer status;
        if (this.LIZJ != null) {
            return;
        }
        View view = null;
        boolean z = false;
        View viewInflate = PluginResourcesKt.inflate(this.LIZ, R.layout.__res_0x7f0d0ea6, null, false);
        this.LIZJ = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewInflate = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j_4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = (ECNetImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.LIZJ;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kgt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJ = (ECNetImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.LIZJ;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.jb1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJFF = (ImageButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view4 = this.LIZJ;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.kzj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJI = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view5 = this.LIZJ;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.lc2), new ACListenerS40S0100000_2(this, 817));
        ImageButton imageButton = this.LJFF;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivArrow");
            imageButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton, new ACListenerS40S0100000_2(this, 818));
        if (eCFloatWindowColumnLayout != null) {
            View view6 = this.LIZJ;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view6 = null;
            }
            int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(eCFloatWindowColumnLayout.getLeftMargin()));
            View view7 = this.LIZJ;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view7 = null;
            }
            int paddingTop = view7.getPaddingTop();
            int iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(eCFloatWindowColumnLayout.getRightMargin()));
            View view8 = this.LIZJ;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view = view8;
            }
            view6.setPadding(iLIZJ, paddingTop, iLIZJ2, view.getPaddingBottom());
        }
        if (LJIIIIZZ == null) {
            C624760OVr c624760OVr = this.LJII;
            if (c624760OVr == null || (eCFloatWindowInfo = c624760OVr.LIZ) == null || (status = eCFloatWindowInfo.getStatus()) == null || status.intValue() == 1) {
                z = true;
            }
            LJIIIIZZ = Boolean.valueOf(ECSPService.INSTANCE.getBoolean("ecom_live_float_window_panel_open", z));
        }
        LJ();
    }

    public FloatWindowPanelViewManager(Context context, C2346411GmK ecContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        this.LIZ = context;
        this.LIZIZ = ecContext;
    }

    public final View LIZIZ(int i, String str, String str2, boolean z, boolean z2) {
        FrameLayout frameLayout = new FrameLayout(this.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(frameLayout.getContext(), 20.0f)));
        float fCeil = (float) Math.ceil(str.length() * 11.25f);
        frameLayout.addView(LIZ(z, str, fCeil, false, z2, i));
        frameLayout.addView(LIZ(z, str2, fCeil, true, z2, i));
        frameLayout.setTag(Boolean.valueOf(z));
        return frameLayout;
    }

    public final TextView LIZ(boolean z, String str, float f, boolean z2, boolean z3, int i) {
        float f2;
        int i2;
        TextView textView = new TextView(this.LIZ);
        if (z) {
            textView.setTextColor(-1073741825);
            f2 = 10.0f;
        } else {
            textView.setTextColor(-1);
            f2 = 11.0f;
        }
        textView.setTextSize(1, f2);
        textView.setText(str);
        textView.setSingleLine();
        if (z2) {
            i2 = 21;
        } else {
            i2 = 16;
        }
        textView.setGravity(i2);
        if (z2) {
            if (z3) {
                f = (96.0f - f) - i;
            } else {
                f = 52.0f;
            }
        } else if (!z3) {
            f = 34.0f;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(textView.getContext(), f), -1);
        if (z2) {
            layoutParams.gravity = 5;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return textView;
    }
}
