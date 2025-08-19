package com.ss.android.ugc.aweme.dsp.luna;

import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2196331Aqq;
import X.C2196351Aqs;
import X.C2197541Asn;
import X.C2197851AtI;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogUserRelation;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogElement;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GuideUseLunaNewStyle13Dialog extends BaseGuideUseLunaNewStyleDialog<GuideUseLunaDialogInfoResponse> {
    public static final C2197851AtI Companion = new Object() { // from class: X.1AtI
    };
    public final DebounceOnClickListener clickListener;
    public View icCoverPlay;
    public View ivMainTitleArrow;
    public View mainTitleContainer;
    public TextView tvRelationTag;
    public TextView tvSubTitle;

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d23ed;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public DebounceOnClickListener getClickListener() {
        return this.clickListener;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void onGuideUseDialogInfoLoadFail() {
        TextView textView = this.tvRelationTag;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void initView() {
        super.initView();
        SmartImageView ivTrackCover = getIvTrackCover();
        if (ivTrackCover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ivTrackCover, getClickListener());
        }
        View viewFindViewById = findViewById(R.id.p_m_res_0x7f0a6c4a);
        this.mainTitleContainer = viewFindViewById;
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, getClickListener());
        }
        this.ivMainTitleArrow = findViewById(R.id.m_g_res_0x7f0a58ec);
        this.icCoverPlay = findViewById(R.id.mtp);
        TextView textView = (TextView) findViewById(R.id.yb6);
        this.tvSubTitle = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, getClickListener());
        }
        this.tvRelationTag = (TextView) findViewById(R.id._25i_res_0x7f0abd03);
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getGuideUseLunaData();
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void initData(C2197541Asn config) {
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(config, "config");
        String str = config.LIZIZ;
        TextView musicNameView = getMusicNameView();
        if (musicNameView != null) {
            musicNameView.setText(str);
        }
        TextView musicNameView2 = getMusicNameView();
        if (musicNameView2 != null) {
            musicNameView2.setContentDescription(str);
        }
        String str2 = config.LIZJ;
        TextView textView = this.tvSubTitle;
        if (textView != null) {
            textView.setText(str2);
        }
        TextView textView2 = this.tvSubTitle;
        if (textView2 != null) {
            textView2.setContentDescription(str2);
        }
        C2196331Aqq c2196331Aqq = config.LJIILJJIL;
        if (c2196331Aqq != null && c2196331Aqq.LJIIIIZZ && c2196331Aqq.LJIIIZ == 1 && (view2 = this.ivMainTitleArrow) != null) {
            view2.setVisibility(0);
        }
        C2196331Aqq c2196331Aqq2 = config.LJIILJJIL;
        if (c2196331Aqq2 != null && c2196331Aqq2.LJIIIIZZ && c2196331Aqq2.LJIIIZ == 2 && (view = this.icCoverPlay) != null) {
            view.setVisibility(0);
        }
        super.initData(config);
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void onGuideUseDialogInfoLoadSuccess(GuideUseLunaDialogInfoResponse info) {
        String friendUsedInfo;
        C2196351Aqs c2196351Aqs;
        C2196321Aqp c2196321Aqp;
        Intrinsics.checkNotNullParameter(info, "info");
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
            MusicLoggerUtil.LJJIL(DialogElement.SocialInfo, getConfig().LJIIIZ, getConfig().LJIJJ);
            C2196311Aqo c2196311Aqo = getConfig().LJIIIZ;
            if (c2196311Aqo != null && (c2196321Aqp = c2196311Aqo.LIZ) != null) {
                c2196321Aqp.LJIIL = ProfileManager.VERSION;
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
            if (Intrinsics.areEqual(view, getIvTrackCover())) {
                return DialogTouchArea.Cover;
            }
            if (Intrinsics.areEqual(view, this.mainTitleContainer)) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideUseLunaNewStyle13Dialog(Context context, final C2197541Asn config) {
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.clickListener = new DebounceOnClickListener() { // from class: X.1Asu
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                if (Intrinsics.areEqual(view, this.a.getIvClose())) {
                    this.a.onCloseButtonClick(view);
                } else if (Intrinsics.areEqual(view, this.a.mainTitleContainer)) {
                    C2196331Aqq c2196331Aqq = config.LJIILJJIL;
                    if (c2196331Aqq != null && c2196331Aqq.LJIIIZ == 1) {
                        this.a.onMiniLunaEntranceClick();
                    }
                } else if (Intrinsics.areEqual(view, this.a.getIvTrackCover())) {
                    C2196331Aqq c2196331Aqq2 = config.LJIILJJIL;
                    if (c2196331Aqq2 != null && c2196331Aqq2.LJIIIZ == 2) {
                        this.a.onMiniLunaEntranceClick();
                    }
                } else if (Intrinsics.areEqual(view, this.a.getMDownloadButton())) {
                    this.a.onDownloadButtonClick(view);
                }
                DialogTouchArea dialogTouchAreaOnTouchAreaClick = this.a.onTouchAreaClick(view);
                if (dialogTouchAreaOnTouchAreaClick != null) {
                    BaseGuideUseLunaNewStyleDialog.updateTouchAreaThenLog$default(this.a, config.LJIJJ, dialogTouchAreaOnTouchAreaClick, null, 2, null);
                }
            }
        };
    }
}
