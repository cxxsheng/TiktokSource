package com.ss.android.ugc.aweme.dsp.luna;

import X.C2196331Aqq;
import X.C2196351Aqs;
import X.C2197541Asn;
import X.C2198111Ati;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.core.widget.ImageViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogUserRelation;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GuideUseLunaNewStyle12Dialog extends BaseGuideUseLunaNewStyleDialog<GuideUseLunaDialogInfoResponse> {
    public DuxImageView cancelButtonIcon;
    public final DebounceOnClickListener clickListener;
    public View dialogBg;
    public final ILunaDownloadButton.GuideSceneStyle downLoadBtnType;
    public View icCoverPlay;
    public SmartImageView ivDialogBlurBg;
    public View ivMainTitleArrow;
    public View ivTrackBg;
    public View lyCover;
    public View lyMainTitle;
    public Double mainTitleTopMargin;
    public Double trackBgSize;
    public Double trackInfoTopMargin;
    public LunaGuideUseDialogTrackInfoView trackInfoView;
    public View trackMask;
    public Double trackSize;
    public TextView tvArtistName;
    public TextView tvRelationTag;
    public TextView tvSubTitle;

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public DebounceOnClickListener getClickListener() {
        return this.clickListener;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public ILunaDownloadButton.GuideSceneStyle getDownLoadBtnType() {
        return this.downLoadBtnType;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public int getLayoutId() {
        C2196351Aqs c2196351Aqs = getConfig().LIZ;
        if (c2196351Aqs != null && c2196351Aqs.LJIIIIZZ) {
            return R.layout.__res_0x7f0d23eb;
        }
        return R.layout.__res_0x7f0d23ec;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void onGuideUseDialogInfoLoadFail() {
        LunaGuideUseDialogTrackInfoView lunaGuideUseDialogTrackInfoView = this.trackInfoView;
        if (lunaGuideUseDialogTrackInfoView != null) {
            lunaGuideUseDialogTrackInfoView.LIZ(null);
        }
        TextView textView = this.tvRelationTag;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        C2196351Aqs c2196351Aqs;
        super.initView();
        this.tvArtistName = (TextView) findViewById(R.id._1pd_res_0x7f0ab42e);
        TextView textView = (TextView) findViewById(R.id.yb6);
        this.tvSubTitle = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, getClickListener());
        }
        this.ivDialogBlurBg = (SmartImageView) findViewById(R.id.nrm);
        this.ivTrackBg = findViewById(R.id.nrj);
        this.icCoverPlay = findViewById(R.id.mtp);
        this.trackMask = findViewById(R.id._031_res_0x7f0ab031);
        this.dialogBg = findViewById(R.id.ix6);
        this.lyCover = findViewById(R.id.p_2_res_0x7f0a6c5a);
        View viewFindViewById = findViewById(R.id.p_m_res_0x7f0a6c4a);
        this.lyMainTitle = viewFindViewById;
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, getClickListener());
        }
        this.ivMainTitleArrow = findViewById(R.id.m_g_res_0x7f0a58ec);
        TextView musicNameView = getMusicNameView();
        if (musicNameView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicNameView, getClickListener());
        }
        this.trackInfoView = (LunaGuideUseDialogTrackInfoView) findViewById(R.id._03z_res_0x7f0ab02f);
        this.tvRelationTag = (TextView) findViewById(R.id._25i_res_0x7f0abd03);
        DuxImageView duxImageView = (DuxImageView) findViewById(R.id.m_u_res_0x7f0a58fa);
        this.cancelButtonIcon = duxImageView;
        if (duxImageView != null && (c2196351Aqs = getConfig().LIZ) != null && c2196351Aqs.LJIIIIZZ) {
            ImageViewCompat.setImageTintList(duxImageView, ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.ConstTextInverse)));
        }
        double screenHeight = DeviceUtils.getScreenHeight(getContext());
        this.trackSize = Double.valueOf(0.24d * screenHeight);
        this.trackBgSize = Double.valueOf(0.236d * screenHeight);
        this.mainTitleTopMargin = Double.valueOf(0.02d * screenHeight);
        this.trackInfoTopMargin = Double.valueOf(0.019d * screenHeight);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams();
            layoutParams.height = (int) (screenHeight * 0.68d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getGuideUseLunaData();
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void onGuideUseDialogInfoLoadSuccess(GuideUseLunaDialogInfoResponse info) {
        String friendUsedInfo;
        C2196351Aqs c2196351Aqs;
        Intrinsics.checkNotNullParameter(info, "info");
        LunaGuideUseDialogTrackInfoView lunaGuideUseDialogTrackInfoView = this.trackInfoView;
        if (lunaGuideUseDialogTrackInfoView != null) {
            lunaGuideUseDialogTrackInfoView.LIZ(info);
        }
        GuideUseLunaDialogUserRelation userRelationInfo = info.getUserRelationInfo();
        if (userRelationInfo != null && (friendUsedInfo = userRelationInfo.getFriendUsedInfo()) != null && (c2196351Aqs = getConfig().LIZ) != null && c2196351Aqs.LIZLLL) {
            TextView textView = this.tvRelationTag;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.tvRelationTag;
            if (textView2 != null) {
                textView2.setText(friendUsedInfo);
            }
            TextView textView3 = this.tvRelationTag;
            if (textView3 != null) {
                textView3.setContentDescription(friendUsedInfo);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public DialogTouchArea onTouchAreaClick(View view) {
        C2196331Aqq c2196331Aqq;
        DialogTouchArea dialogTouchAreaOnTouchAreaClick = super.onTouchAreaClick(view);
        if (dialogTouchAreaOnTouchAreaClick == null) {
            if (Intrinsics.areEqual(view, this.tvSubTitle)) {
                return DialogTouchArea.SubTitle;
            }
            if (Intrinsics.areEqual(view, this.lyMainTitle)) {
                C2196331Aqq c2196331Aqq2 = getConfig().LJIILJJIL;
                if (c2196331Aqq2 != null && c2196331Aqq2.LJIIIIZZ && (c2196331Aqq = getConfig().LJIILJJIL) != null && c2196331Aqq.LJIIIZ == 1) {
                    return DialogTouchArea.ListenInAwemeTitle;
                }
                return DialogTouchArea.Title;
            }
            return null;
        }
        return dialogTouchAreaOnTouchAreaClick;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void initData(C2197541Asn config) {
        View view;
        View view2;
        String str;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(config, "config");
        C2196351Aqs c2196351Aqs = config.LIZ;
        if (c2196351Aqs != null && c2196351Aqs.LJIIIIZZ) {
            C2198111Ati.LIZIZ(config, this.dialogBg, this.trackMask, getIvTrackCover(), this.ivDialogBlurBg);
        }
        Double d = this.trackSize;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            SmartImageView ivTrackCover = getIvTrackCover();
            if (ivTrackCover != null) {
                layoutParams = ivTrackCover.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) dDoubleValue;
                    layoutParams.height = (int) dDoubleValue;
                }
            } else {
                layoutParams = null;
            }
            SmartImageView ivTrackCover2 = getIvTrackCover();
            if (ivTrackCover2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ivTrackCover2, layoutParams);
            }
        }
        Double d2 = this.trackBgSize;
        if (d2 != null) {
            double dDoubleValue2 = d2.doubleValue();
            View view3 = this.ivTrackBg;
            if (view3 != null && (layoutParams2 = view3.getLayoutParams()) != null) {
                layoutParams2.width = (int) dDoubleValue2;
                layoutParams2.height = (int) dDoubleValue2;
            }
            View view4 = this.ivTrackBg;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams2);
            }
        }
        Double d3 = this.mainTitleTopMargin;
        if (d3 != null) {
            double dDoubleValue3 = d3.doubleValue();
            View view5 = this.lyMainTitle;
            if (view5 != null) {
                LayoutParamExtensionsKt.LJII((int) dDoubleValue3, view5);
            }
        }
        Double d4 = this.trackInfoTopMargin;
        if (d4 != null) {
            double dDoubleValue4 = d4.doubleValue();
            LunaGuideUseDialogTrackInfoView lunaGuideUseDialogTrackInfoView = this.trackInfoView;
            if (lunaGuideUseDialogTrackInfoView != null) {
                LayoutParamExtensionsKt.LJII((int) dDoubleValue4, lunaGuideUseDialogTrackInfoView);
            }
        }
        String str2 = config.LIZIZ;
        TextView musicNameView = getMusicNameView();
        if (musicNameView != null) {
            musicNameView.setText(str2);
        }
        TextView musicNameView2 = getMusicNameView();
        if (musicNameView2 != null) {
            musicNameView2.setContentDescription(str2);
        }
        C2196331Aqq c2196331Aqq = config.LJIILJJIL;
        if (c2196331Aqq != null && (str = c2196331Aqq.LIZIZ) != null) {
            TextView textView = this.tvArtistName;
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = this.tvArtistName;
            if (textView2 != null) {
                textView2.setContentDescription(str);
            }
        }
        String str3 = config.LIZJ;
        TextView textView3 = this.tvSubTitle;
        if (textView3 != null) {
            textView3.setText(str3);
        }
        TextView textView4 = this.tvSubTitle;
        if (textView4 != null) {
            textView4.setContentDescription(str3);
        }
        C2196331Aqq c2196331Aqq2 = config.LJIILJJIL;
        if (c2196331Aqq2 != null && c2196331Aqq2.LJIIIIZZ && c2196331Aqq2.LJIIIZ == 1 && (view2 = this.ivMainTitleArrow) != null) {
            view2.setVisibility(0);
        }
        C2196331Aqq c2196331Aqq3 = config.LJIILJJIL;
        if (c2196331Aqq3 != null && c2196331Aqq3.LJIIIIZZ && c2196331Aqq3.LJIIIZ == 2 && (view = this.icCoverPlay) != null) {
            view.setVisibility(0);
        }
        super.initData(config);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideUseLunaNewStyle12Dialog(Context context, final C2197541Asn config) {
        ILunaDownloadButton.GuideSceneStyle guideSceneStyle;
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        C2196351Aqs c2196351Aqs = config.LIZ;
        if (c2196351Aqs != null && c2196351Aqs.LJIIIIZZ) {
            guideSceneStyle = ILunaDownloadButton.GuideSceneStyle.MINI_BOTTOM_BAR;
        } else {
            guideSceneStyle = ILunaDownloadButton.GuideSceneStyle.DIALOG_V2;
        }
        this.downLoadBtnType = guideSceneStyle;
        this.clickListener = new DebounceOnClickListener() { // from class: X.1Asw
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                C2196331Aqq c2196331Aqq;
                if (Intrinsics.areEqual(view, this.a.getMDownloadButton())) {
                    this.a.onDownloadButtonClick(view);
                } else if (Intrinsics.areEqual(view, this.a.lyMainTitle)) {
                    C2196331Aqq c2196331Aqq2 = config.LJIILJJIL;
                    if (c2196331Aqq2 != null && c2196331Aqq2.LJIIIZ == 1) {
                        this.a.onMiniLunaEntranceClick();
                    }
                } else if (Intrinsics.areEqual(view, this.a.getIvTrackCover()) && (c2196331Aqq = config.LJIILJJIL) != null && c2196331Aqq.LJIIIZ == 2) {
                    this.a.onMiniLunaEntranceClick();
                }
                DialogTouchArea dialogTouchAreaOnTouchAreaClick = this.a.onTouchAreaClick(view);
                if (dialogTouchAreaOnTouchAreaClick != null) {
                    BaseGuideUseLunaNewStyleDialog.updateTouchAreaThenLog$default(this.a, config.LJIJJ, dialogTouchAreaOnTouchAreaClick, null, 2, null);
                }
            }
        };
    }
}
