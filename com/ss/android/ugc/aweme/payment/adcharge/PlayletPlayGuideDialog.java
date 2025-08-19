package com.ss.android.ugc.aweme.payment.adcharge;

import X.C05DD;
import X.C2227308hI;
import X.InterfaceC1236004ln;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PlayletPlayGuideDialog extends BottomSheetDialogFragment {
    public static final C05DD Companion = new Object() { // from class: X.05DD
    };
    public ImageView backgroundIv;
    public InterfaceC1236004ln callback;
    public ImageView closeIv;
    public TextView descTv;
    public ImageView foregroundIv;
    public TextView leftBtn;
    public TextView rightBtn;
    public PlayletDetailGuideUIConfig uiConfig;

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.callback = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1209f5);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC1236004ln interfaceC1236004ln = this.callback;
        if (interfaceC1236004ln != null) {
            interfaceC1236004ln.onDismiss();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, UnitExtKt.getDp2px(260.0f));
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window3 = dialogOnCreateDialog.getWindow();
        if (window3 != null) {
            window3.setDimAmount(0.5f);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        UrlModel background;
        UrlModel cover;
        ArrayList<PlayletDetailGuideButton> buttons;
        PlayletDetailGuideButton playletDetailGuideButton;
        String name;
        String name2;
        ArrayList<PlayletDetailGuideButton> buttons2;
        PlayletDetailGuideButton playletDetailGuideButton2;
        ArrayList<PlayletDetailGuideButton> buttons3;
        PlayletDetailGuideButton playletDetailGuideButton3;
        String name3;
        ArrayList<PlayletDetailGuideButton> buttons4;
        String subTitle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.backgroundIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m6p);
        this.foregroundIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m6s);
        this.closeIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        this.descTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
        this.leftBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjz);
        this.rightBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cnd);
        TextView textView = this.descTv;
        String str = "";
        if (textView != null) {
            PlayletDetailGuideUIConfig playletDetailGuideUIConfig = this.uiConfig;
            if (playletDetailGuideUIConfig == null || (subTitle = playletDetailGuideUIConfig.getSubTitle()) == null) {
                subTitle = "";
            }
            textView.setText(subTitle);
        }
        ImageView imageView = this.closeIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 852));
        }
        PlayletDetailGuideUIConfig playletDetailGuideUIConfig2 = this.uiConfig;
        Integer numValueOf = null;
        if (playletDetailGuideUIConfig2 != null) {
            background = playletDetailGuideUIConfig2.getBackground();
        } else {
            background = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(background));
        lightenImageRequestBuilderLoad.intoImageView(this.backgroundIv);
        lightenImageRequestBuilderLoad.display();
        PlayletDetailGuideUIConfig playletDetailGuideUIConfig3 = this.uiConfig;
        if (playletDetailGuideUIConfig3 != null) {
            cover = playletDetailGuideUIConfig3.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad2.intoImageView(this.foregroundIv);
        lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_INSIDE);
        lightenImageRequestBuilderLoad2.display();
        TextView textView2 = this.leftBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(textView2, this, 853));
        }
        TextView textView3 = this.rightBtn;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS16S0200000_2(textView3, this, 854));
        }
        PlayletDetailGuideUIConfig playletDetailGuideUIConfig4 = this.uiConfig;
        if (playletDetailGuideUIConfig4 != null && (buttons4 = playletDetailGuideUIConfig4.getButtons()) != null) {
            numValueOf = Integer.valueOf(buttons4.size());
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                TextView textView4 = this.leftBtn;
                if (textView4 != null) {
                    UtilityKotlinExtentionsKt.LJ(textView4, false);
                }
                TextView textView5 = this.rightBtn;
                if (textView5 != null) {
                    UtilityKotlinExtentionsKt.LJ(textView5, true);
                }
                TextView textView6 = this.rightBtn;
                if (textView6 != null) {
                    PlayletDetailGuideUIConfig playletDetailGuideUIConfig5 = this.uiConfig;
                    if (playletDetailGuideUIConfig5 != null && (buttons3 = playletDetailGuideUIConfig5.getButtons()) != null && (playletDetailGuideButton3 = (PlayletDetailGuideButton) CollectionsKt___CollectionsKt.firstOrNull((List) buttons3)) != null && (name3 = playletDetailGuideButton3.getName()) != null) {
                        str = name3;
                    }
                    textView6.setText(str);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 2) {
                TextView textView7 = this.rightBtn;
                if (textView7 != null) {
                    UtilityKotlinExtentionsKt.LJ(textView7, true);
                }
                TextView textView8 = this.leftBtn;
                if (textView8 != null) {
                    UtilityKotlinExtentionsKt.LJ(textView8, true);
                }
                TextView textView9 = this.rightBtn;
                if (textView9 != null) {
                    PlayletDetailGuideUIConfig playletDetailGuideUIConfig6 = this.uiConfig;
                    if (playletDetailGuideUIConfig6 == null || (buttons2 = playletDetailGuideUIConfig6.getButtons()) == null || (playletDetailGuideButton2 = (PlayletDetailGuideButton) CollectionsKt___CollectionsKt.firstOrNull((List) buttons2)) == null || (name2 = playletDetailGuideButton2.getName()) == null) {
                        name2 = "";
                    }
                    textView9.setText(name2);
                }
                TextView textView10 = this.leftBtn;
                if (textView10 == null) {
                    return;
                }
                PlayletDetailGuideUIConfig playletDetailGuideUIConfig7 = this.uiConfig;
                if (playletDetailGuideUIConfig7 != null && (buttons = playletDetailGuideUIConfig7.getButtons()) != null && (playletDetailGuideButton = buttons.get(1)) != null && (name = playletDetailGuideButton.getName()) != null) {
                    str = name;
                }
                textView10.setText(str);
                return;
            }
        }
        TextView textView11 = this.leftBtn;
        if (textView11 != null) {
            UtilityKotlinExtentionsKt.LJ(textView11, false);
        }
        TextView textView12 = this.rightBtn;
        if (textView12 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJ(textView12, false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2837, viewGroup, false);
    }
}
