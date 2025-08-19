package com.bytedance.gamecp.cloudgame_impl.dialog;

import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CloudGameForbiddenDialog extends DialogFragment {
    public TextView actionButton;
    public Builder builder;
    public View contentView;
    public TextView linkView;
    public TextView messageView;
    public TextView titleView;

    public static final class Builder {
        public CharSequence LIZ;
        public CharSequence LIZIZ;
        public CharSequence LIZJ;
        public CharSequence LIZLLL;
        public Function1<? super WeakReference<DialogFragment>, Unit> LJ = AFLambdaS354S0000000_2.get$arr$(89);
        public Function1<? super WeakReference<DialogFragment>, Unit> LJFF = AFLambdaS354S0000000_2.get$arr$(90);
    }

    private final void adjustLinkViewMargin() {
        CharSequence charSequence;
        TextView textView = this.linkView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkView");
            textView = null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        Builder builder = this.builder;
        if (builder != null && (charSequence = builder.LIZIZ) != null && charSequence.length() != 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C826900WPd.LIZIZ(12.0f);
        }
        TextView textView3 = this.linkView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkView");
        } else {
            textView2 = textView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams);
    }

    public final void setBuilder$gamecp_cloudgame_impl_release(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1207f4);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        CharSequence charSequence5;
        CharSequence charSequence6;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.titleView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.messageView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2kv_res_0x7f0ab9c1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.linkView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._15a_res_0x7f0ab6ad);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.actionButton = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionButton");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 1062));
        TextView textView2 = this.titleView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView2 = null;
        }
        Builder builder = this.builder;
        if (builder != null) {
            charSequence = builder.LIZ;
        } else {
            charSequence = null;
        }
        textView2.setText(charSequence);
        TextView textView3 = this.messageView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageView");
            textView3 = null;
        }
        Builder builder2 = this.builder;
        if (builder2 != null) {
            charSequence2 = builder2.LIZIZ;
        } else {
            charSequence2 = null;
        }
        textView3.setText(charSequence2);
        TextView textView4 = this.linkView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkView");
            textView4 = null;
        }
        Builder builder3 = this.builder;
        if (builder3 != null) {
            charSequence3 = builder3.LIZJ;
        } else {
            charSequence3 = null;
        }
        textView4.setText(charSequence3);
        TextView textView5 = this.actionButton;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionButton");
            textView5 = null;
        }
        Builder builder4 = this.builder;
        if (builder4 != null) {
            charSequence4 = builder4.LIZLLL;
        } else {
            charSequence4 = null;
        }
        textView5.setText(charSequence4);
        Builder builder5 = this.builder;
        if (builder5 != null) {
            charSequence5 = builder5.LIZJ;
        } else {
            charSequence5 = null;
        }
        if (charSequence5 != null && charSequence5.length() != 0) {
            TextView textView6 = this.linkView;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkView");
                textView6 = null;
            }
            UtilityKotlinExtentionsKt.LJIIJ(textView6);
            TextView textView7 = this.linkView;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkView");
                textView7 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS40S0100000_2(this, 1063));
        } else {
            TextView textView8 = this.linkView;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkView");
                textView8 = null;
            }
            UtilityKotlinExtentionsKt.LJIIIIZZ(textView8);
        }
        Builder builder6 = this.builder;
        if (builder6 != null && (charSequence6 = builder6.LIZIZ) != null && charSequence6.length() != 0) {
            TextView textView9 = this.messageView;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageView");
                textView9 = null;
            }
            UtilityKotlinExtentionsKt.LJIIJ(textView9);
        } else {
            TextView textView10 = this.messageView;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageView");
                textView10 = null;
            }
            UtilityKotlinExtentionsKt.LJIIIIZZ(textView10);
        }
        adjustLinkViewMargin();
        View view2 = this.contentView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View viewInflate = inflater.inflate(R.layout.__res_0x7f0d1373, viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.contentView = viewInflate;
        return viewInflate;
    }
}
