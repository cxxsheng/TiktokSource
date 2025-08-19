package com.minigame.merge.miniapp.game.announcement.ui;

import X.C1808570x3U;
import X.C1808600x3X;
import X.C1808650x3c;
import X.C482310Ip0;
import X.C492840JEh;
import X.C496360JRv;
import X.InterfaceC1808640x3b;
import Y.ACListenerS47S0200000_35;
import Y.ACListenerS72S0100000_35;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.ScrollingMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.announcement.p018enum.AncDialogStyle;
import com.minigame.merge.miniapp.game.announcement.p018enum.AncProtocolStyle;
import com.minigame.merge.miniapp.game.announcement.p018enum.AncType;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AncDialog extends AbsDialog {
    public static final C1808650x3c Companion = new Object() { // from class: X.0x3c
    };
    public final C1808600x3X anc;
    public final InterfaceC1808640x3b ancItemClickCallBack;
    public final BdpAppContext appContext;
    public final FragmentActivity mActivity;
    public View mView;
    public final AncDialogStyle style;

    private final int getThemeResId() {
        return R.style.__res_0x7f12074c;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        this.ancItemClickCallBack.LJ();
        onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && getView() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
        }
    }

    private final int getLayoutResId() {
        int i = C1808570x3U.LIZ[this.style.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return R.layout.__res_0x7f0d252b;
                }
                throw new NoWhenBranchMatchedException();
            }
            return R.layout.__res_0x7f0d252c;
        }
        return R.layout.__res_0x7f0d252d;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.style == AncDialogStyle.INTERCEPT) {
            View view = this.mView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view = null;
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9c);
            if (textView != null) {
                if (textView.getLineCount() == 1) {
                    textView.setGravity(1);
                } else {
                    textView.setGravity(8388611);
                }
            }
        }
    }

    public final void showToast() throws Resources.NotFoundException {
        CharSequence text = this.appContext.getApplicationContext().getResources().getText(R.string.__res_0x7f1157e1);
        Intrinsics.checkNotNullExpressionValue(text, "appContext.applicationCo…cy_please_read_and_agree)");
        DuxToast.showText(this.appContext.getApplicationContext(), text, 17, 0, 0, 0, 0);
    }

    private final void initInterceptView() {
        View view = this.mView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9g);
        View view3 = this.mView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view3 = null;
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.q9c);
        textView2.setMovementMethod(new ScrollingMovementMethod());
        if (this.appContext.getAppInfo().isLandScape()) {
            textView2.setMaxHeight(C492840JEh.LIZ(getContext(), 200.0f));
        } else {
            textView2.setMaxHeight(C492840JEh.LIZ(getContext(), 284.0f));
        }
        View view4 = this.mView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view4 = null;
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.q9d);
        View view5 = this.mView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view5 = null;
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.q9b);
        View view6 = this.mView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
        } else {
            view2 = view6;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.q9f);
        textView.setText(this.anc.LIZLLL);
        textView2.setText(this.anc.LJ);
        textView4.setText(this.anc.LJFF);
        if (TextUtils.isEmpty(this.anc.LJI)) {
            textView3.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        } else {
            textView3.setText(this.anc.LJI);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS72S0100000_35(this, 15));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS72S0100000_35(this, 16));
    }

    private final void initNormalView() {
        View view = this.mView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9a);
        View view3 = this.mView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view3 = null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.q9m);
        View view4 = this.mView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view4 = null;
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.q9i);
        textView2.setMovementMethod(new ScrollingMovementMethod());
        if (this.appContext.getAppInfo().isLandScape()) {
            textView2.setMaxHeight(C492840JEh.LIZ(getContext(), 200.0f));
        } else {
            textView2.setMaxHeight(C492840JEh.LIZ(getContext(), 284.0f));
        }
        View view5 = this.mView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view5 = null;
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.q9j);
        View view6 = this.mView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view6 = null;
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.q9h);
        View view7 = this.mView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
        } else {
            view2 = view7;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.q9l);
        roundedImageView.setCornerRadius((int) C496360JRv.LIZJ(12.0f));
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.appContext.getAppInfo().getIcon());
        bdpLoadImageOptions.into(roundedImageView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
        textView.setText(this.anc.LIZLLL);
        textView2.setText(this.anc.LJ);
        textView4.setText(this.anc.LJFF);
        if (TextUtils.isEmpty(this.anc.LJI)) {
            textView3.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        } else {
            textView3.setText(this.anc.LJI);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS72S0100000_35(this, 17));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS72S0100000_35(this, 18));
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, getThemeResId());
    }

    @Override // com.minigame.merge.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = this.mView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -1;
        }
        View view3 = this.mView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view3 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = -1;
        }
        View view4 = this.mView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
        } else {
            view2 = view4;
        }
        view2.requestLayout();
    }

    private final void initPrivacyView(ViewGroup viewGroup) {
        View view = this.mView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9r);
        View view3 = this.mView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.q9o);
        View view4 = this.mView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view4 = null;
        }
        final Button button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.q9q);
        View view5 = this.mView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view5 = null;
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.q9p);
        View view6 = this.mView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view6 = null;
        }
        TextView privacyTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.q9s);
        View view7 = this.mView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
        } else {
            view2 = view7;
        }
        CheckBox checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.q9n);
        textView2.setMovementMethod(new ScrollingMovementMethod());
        if (this.appContext.getAppInfo().isLandScape()) {
            textView2.setMaxHeight(C492840JEh.LIZ(getContext(), 130.0f));
        } else {
            textView2.setMaxHeight(C492840JEh.LIZ(getContext(), 284.0f));
        }
        button.setText(this.anc.LJFF);
        textView2.setText(this.anc.LJ);
        textView.setText(this.anc.LIZLLL);
        int type = AncType.SKIP_REAL_NAME_AUTH.getType();
        C1808600x3X c1808600x3X = this.anc;
        if (type == c1808600x3X.LIZIZ) {
            Intrinsics.checkNotNullExpressionValue(privacyTv, "privacyTv");
            initSkipRealNameAuthTv(privacyTv, this.mActivity);
        } else if (!TextUtils.isEmpty(c1808600x3X.LJIIIZ) && !TextUtils.isEmpty(this.anc.LJIIJ)) {
            Intrinsics.checkNotNullExpressionValue(privacyTv, "privacyTv");
            initPrivacyTvCustom(privacyTv, this.mActivity);
        } else {
            Intrinsics.checkNotNullExpressionValue(privacyTv, "privacyTv");
            initPrivacyTv(privacyTv, this.mActivity);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(privacyTv, new View.OnLongClickListener() { // from class: X.050b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view8) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view8);
                }
                OperateMonitor.onLongClick(view8, ViewOnLongClickListenerC13242050b.class.getName());
                return LIZ(this, view8);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13242050b viewOnLongClickListenerC13242050b, View view8) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13242050b.toString());
                        sb.append(',');
                        if (view8 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view8.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.ann3.ui.AncDialog$initPrivacyView$1", "com_minigame_merge_miniapp_game_announcement_ui_AncDialog$initPrivacyView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC13242050b.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        privacyTv.setLongClickable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS47S0200000_35(checkBox, this, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.0x3a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    button.setBackground(this.mActivity.getDrawable(R.drawable.__res_0x7f0845d8));
                } else {
                    button.setBackground(this.mActivity.getDrawable(R.drawable.__res_0x7f0845d9));
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS72S0100000_35(this, 19));
    }

    public final float sp2px(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f;
    }

    private final void initPrivacyTv(TextView textView, Context context) {
        String string = context.getString(R.string.__res_0x7f1157e3);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…g_privacy_protocol_agree)");
        String string2 = context.getString(R.string.__res_0x7f1157e4);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…og_privacy_protocol_cert)");
        String string3 = context.getString(R.string.__res_0x7f1157e6);
        Intrinsics.checkNotNullExpressionValue(string3, "context.getString(R.stri…og_privacy_protocol_user)");
        String string4 = context.getString(R.string.__res_0x7f1157e5);
        Intrinsics.checkNotNullExpressionValue(string4, "context.getString(R.stri…privacy_protocol_privacy)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(string2);
        sb.append(string3);
        sb.append(string4);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) sp2px(context, 15.0f), false), 0, string.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new BackgroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060e6c)), 0, string.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context, R.color.__res_0x7f0612eb)), 0, string.length(), 33);
        setSpan(context, spannableString, AncProtocolStyle.CERT_PROTOCOL, string.length(), string.length() + string2.length(), R.color.__res_0x7f0612f1);
        setSpan(context, spannableString, AncProtocolStyle.USER_PROTOCOL, string.length() + string2.length(), string.length() + string2.length() + string3.length(), R.color.__res_0x7f0612f1);
        setSpan(context, spannableString, AncProtocolStyle.PRIVACY_PROTOCOL, string.length() + string2.length() + string3.length(), string.length() + string2.length() + string3.length() + string4.length(), R.color.__res_0x7f0612f1);
        textView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context, R.color.__res_0x7f0612eb));
        textView.append(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private final void initPrivacyTvCustom(TextView textView, Context context) {
        String string = context.getString(R.string.__res_0x7f1157e3);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…g_privacy_protocol_agree)");
        C1808600x3X c1808600x3X = this.anc;
        String str = c1808600x3X.LJIIIZ;
        AncProtocolStyle ancProtocolStyle = AncProtocolStyle.SERVICE_PROTOCOL;
        ancProtocolStyle.setProtocol(c1808600x3X.LJIIJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(" ");
        sb.append(str);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) sp2px(context, 15.0f), false), 0, string.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new BackgroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060e6c)), 0, string.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context, R.color.__res_0x7f0612eb)), 0, string.length(), 33);
        setSpan(context, spannableString, ancProtocolStyle, string.length() + 1, string.length() + 1 + str.length(), R.color.__res_0x7f0612f1);
        textView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context, R.color.__res_0x7f0612eb));
        textView.append(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private final void initSkipRealNameAuthTv(TextView textView, Context context) {
        String string = context.getString(R.string.__res_0x7f1157e3);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…g_privacy_protocol_agree)");
        String string2 = context.getString(R.string.__res_0x7f1157e7);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…y_protocol_user_new_line)");
        String string3 = context.getString(R.string.__res_0x7f1157e5);
        Intrinsics.checkNotNullExpressionValue(string3, "context.getString(R.stri…privacy_protocol_privacy)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(string2);
        sb.append(string3);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) sp2px(context, 15.0f), false), 0, string.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new BackgroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060e6c)), 0, string.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context, R.color.__res_0x7f0612eb)), 0, string.length(), 33);
        setSpan(context, spannableString, AncProtocolStyle.USER_PROTOCOL, string.length(), string.length() + string2.length(), R.color.__res_0x7f0612f1);
        setSpan(context, spannableString, AncProtocolStyle.PRIVACY_PROTOCOL, string.length() + string2.length(), string.length() + string2.length() + string3.length(), R.color.__res_0x7f0612f1);
        textView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context, R.color.__res_0x7f0612eb));
        textView.append(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutResId(), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflater.inflate(getLayo…esId(), container, false)");
        this.mView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        int i = C1808570x3U.LIZ[this.style.ordinal()];
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    initInterceptView();
                    BdpAppContext bdpAppContext = this.appContext;
                    if (((AnnouncementService) bdpAppContext.getService(AnnouncementService.class)).isFirstFrameReady()) {
                        i2 = 1;
                    }
                    C482310Ip0.LJIIL(bdpAppContext, i2, "intercept");
                }
            } else {
                initNormalView();
                BdpAppContext bdpAppContext2 = this.appContext;
                if (((AnnouncementService) bdpAppContext2.getService(AnnouncementService.class)).isFirstFrameReady()) {
                    i2 = 1;
                }
                C482310Ip0.LJIIL(bdpAppContext2, i2, LiveAudienceAvatarConfig.DEFAULT);
            }
        } else {
            initPrivacyView(viewGroup);
            BdpAppContext bdpAppContext3 = this.appContext;
            if (((AnnouncementService) bdpAppContext3.getService(AnnouncementService.class)).isFirstFrameReady()) {
                i2 = 1;
            }
            C482310Ip0.LJIIL(bdpAppContext3, i2, "privacy");
        }
        View view = this.mView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            return null;
        }
        return view;
    }

    public AncDialog(BdpAppContext appContext, FragmentActivity mActivity, AncDialogStyle style, C1808600x3X anc, InterfaceC1808640x3b ancItemClickCallBack) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(anc, "anc");
        Intrinsics.checkNotNullParameter(ancItemClickCallBack, "ancItemClickCallBack");
        this.appContext = appContext;
        this.mActivity = mActivity;
        this.style = style;
        this.anc = anc;
        this.ancItemClickCallBack = ancItemClickCallBack;
    }

    private final void setSpan(final Context context, SpannableString spannableString, final AncProtocolStyle ancProtocolStyle, int i, int i2, final int i3) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0x3Z
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                this.ancItemClickCallBack.LIZJ(ancProtocolStyle);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context, i3));
                ds.setTextSize(this.sp2px(context, 15.0f));
            }
        }, i, i2, 33);
    }
}
