package com.minigame.merge.miniapp.dialog;

import X.C13454058f;
import X.InterfaceC13453058e;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.minigame.merge.miniapp.eum.AdDialogStyle;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class VideoInspireDialogFragment extends AbsDialog {
    public final int delayDismiss;
    public AdDialogStyle mDialogStyle;
    public int mDismissDelay;
    public View mView;
    public final InterfaceC13453058e shareCallback;
    public final AdDialogStyle style;

    public final int getThemeResId() {
        return R.style.mgl_i_no_ad_dialog;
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

    public final int getLayoutResId() {
        int i = C13454058f.LIZ[this.mDialogStyle.ordinal()];
        if (i == 1 || i == 2) {
            return R.layout.__res_0x7f0d24d1;
        }
        if (i != 3) {
            if (i == 4) {
                return R.layout.__res_0x7f0d24d0;
            }
            throw new NoWhenBranchMatchedException();
        }
        return R.layout.__res_0x7f0d24cf;
    }

    public final void initView() throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        String string;
        View view = this.mView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q5u);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view2 = this.mView;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.q5w);
        }
        View view3 = this.mView;
        if (view3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.q5x)) != null) {
            int i = C13454058f.LIZ[this.style.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        string = getResources().getString(R.string.__res_0x7f115a35);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    string = getResources().getString(R.string.__res_0x7f115a33);
                }
            } else {
                string = getResources().getString(R.string.__res_0x7f115a36);
            }
            textView.setText(string);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1203));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 1204));
        }
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, getThemeResId());
        this.mDismissDelay = this.delayDismiss;
        this.mDialogStyle = this.style;
    }

    @Override // com.minigame.merge.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        AdDialogStyle adDialogStyle = this.mDialogStyle;
        if (adDialogStyle == AdDialogStyle.TOAST_STYLE_VIDEO) {
            this.shareCallback.LIZ(adDialogStyle);
        } else {
            if (adDialogStyle != AdDialogStyle.TOAST_STYLE_SHARE_FRIEND) {
                return;
            }
            this.shareCallback.LIZ(adDialogStyle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Context context;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        Context context2;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        Context context3;
        ViewGroup.LayoutParams layoutParams7;
        ViewGroup.LayoutParams layoutParams8;
        Context context4;
        super.onActivityCreated(bundle);
        int i = C13454058f.LIZ[this.style.ordinal()];
        Context context5 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        View view = this.mView;
                        if (view != null && (layoutParams8 = view.getLayoutParams()) != null) {
                            View view2 = this.mView;
                            if (view2 != null) {
                                context4 = view2.getContext();
                            } else {
                                context4 = null;
                            }
                            layoutParams8.width = (int) UIUtils.dip2Px(context4, 276.0f);
                        }
                        View view3 = this.mView;
                        if (view3 != null && (layoutParams7 = view3.getLayoutParams()) != null) {
                            View view4 = this.mView;
                            if (view4 != null) {
                                context5 = view4.getContext();
                            }
                            layoutParams7.height = (int) UIUtils.dip2Px(context5, 32.0f);
                        }
                    }
                } else {
                    View view5 = this.mView;
                    if (view5 != null && (layoutParams6 = view5.getLayoutParams()) != null) {
                        View view6 = this.mView;
                        if (view6 != null) {
                            context3 = view6.getContext();
                        } else {
                            context3 = null;
                        }
                        layoutParams6.width = (int) UIUtils.dip2Px(context3, 290.0f);
                    }
                    View view7 = this.mView;
                    if (view7 != null && (layoutParams5 = view7.getLayoutParams()) != null) {
                        View view8 = this.mView;
                        if (view8 != null) {
                            context5 = view8.getContext();
                        }
                        layoutParams5.height = (int) UIUtils.dip2Px(context5, 140.0f);
                    }
                }
            } else {
                View view9 = this.mView;
                if (view9 != null && (layoutParams4 = view9.getLayoutParams()) != null) {
                    View view10 = this.mView;
                    if (view10 != null) {
                        context2 = view10.getContext();
                    } else {
                        context2 = null;
                    }
                    layoutParams4.width = (int) UIUtils.dip2Px(context2, 235.0f);
                }
                View view11 = this.mView;
                if (view11 != null && (layoutParams3 = view11.getLayoutParams()) != null) {
                    View view12 = this.mView;
                    if (view12 != null) {
                        context5 = view12.getContext();
                    }
                    layoutParams3.height = (int) UIUtils.dip2Px(context5, 40.0f);
                }
            }
        } else {
            View view13 = this.mView;
            if (view13 != null && (layoutParams2 = view13.getLayoutParams()) != null) {
                View view14 = this.mView;
                if (view14 != null) {
                    context = view14.getContext();
                } else {
                    context = null;
                }
                layoutParams2.width = (int) UIUtils.dip2Px(context, 235.0f);
            }
            View view15 = this.mView;
            if (view15 != null && (layoutParams = view15.getLayoutParams()) != null) {
                View view16 = this.mView;
                if (view16 != null) {
                    context5 = view16.getContext();
                }
                layoutParams.height = (int) UIUtils.dip2Px(context5, 40.0f);
            }
        }
        View view17 = this.mView;
        if (view17 != null) {
            view17.requestLayout();
        }
    }

    public VideoInspireDialogFragment(AdDialogStyle style, int i, InterfaceC13453058e shareCallback) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(shareCallback, "shareCallback");
        this.style = style;
        this.delayDismiss = i;
        this.shareCallback = shareCallback;
        this.mDialogStyle = AdDialogStyle.DEFAULT;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutResId(), viewGroup, false);
        initView();
        return this.mView;
    }
}
