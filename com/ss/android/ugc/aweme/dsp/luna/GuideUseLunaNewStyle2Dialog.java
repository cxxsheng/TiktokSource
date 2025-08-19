package com.ss.android.ugc.aweme.dsp.luna;

import X.C1077100e1h;
import X.C1345790l14;
import X.C1900440zRf;
import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2196331Aqq;
import X.C2196351Aqs;
import X.C2196501Ar7;
import X.C2197541Asn;
import X.C2197871AtK;
import X.C5622020z;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogUserRelation;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogElement;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class GuideUseLunaNewStyle2Dialog extends BaseGuideUseLunaNewStyleDialog<GuideUseLunaDialogInfoResponse> {
    public static final C2197871AtK Companion = new Object() { // from class: X.1AtK
    };
    public final DebounceOnClickListener clickListener;
    public View icCoverPlay;
    public View ivMainTitleArrow;
    public ConstraintLayout lyDownloadArea;
    public LinearLayout lyPlaylistArea;
    public View mainTitleContainer;
    public ViewTreeObserver.OnPreDrawListener titlePreDrawListener;
    public TextView tvPlaylistSubTitle;
    public TextView tvPlaylistTitle;
    public TextView tvRelationTag;
    public TextView tvSubTitle;

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public DebounceOnClickListener getClickListener() {
        return this.clickListener;
    }

    public final void onDownloadButtonClickInPlaylistStyle() {
        C5622020z.LJ.LJ(Long.valueOf(System.currentTimeMillis()));
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void onGuideUseDialogInfoLoadFail() {
        TextView textView = this.tvRelationTag;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private final void adaptForLargeFont() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.pl0);
        if (viewGroup != null) {
            Lazy lazy = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZ(viewGroup, getMComplianceView());
        }
        View ivClose = getIvClose();
        if (ivClose != null) {
            Lazy lazy2 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(ivClose, null);
        }
        View view = this.ivMainTitleArrow;
        if (view != null) {
            Lazy lazy3 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(view, null);
        }
        ImageView ivDirectlyGuide = getIvDirectlyGuide();
        if (ivDirectlyGuide != null) {
            Lazy lazy4 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(ivDirectlyGuide, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public int getLayoutId() {
        C2196351Aqs c2196351Aqs = getConfig().LIZ;
        if (c2196351Aqs != null && c2196351Aqs.LJFF) {
            C2196351Aqs c2196351Aqs2 = getConfig().LIZ;
            if (c2196351Aqs2 == null || c2196351Aqs2.LJIIJ == null) {
                return R.layout.__res_0x7f0d23e9;
            }
            return R.layout.__res_0x7f0d23e8;
        }
        return R.layout.__res_0x7f0d23e8;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void onDismiss() {
        Unit unit;
        ViewTreeObserver viewTreeObserver;
        super.onDismiss();
        if (this.titlePreDrawListener != null) {
            try {
                TextView textView = this.tvPlaylistTitle;
                if (textView != null && (viewTreeObserver = textView.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this.titlePreDrawListener);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.gui6", "odis", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.titlePreDrawListener = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void initView() {
        super.initView();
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
        SmartImageView ivTrackCover = getIvTrackCover();
        if (ivTrackCover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ivTrackCover, getClickListener());
        }
        this.lyPlaylistArea = (LinearLayout) findViewById(R.id.p_t_res_0x7f0a6c51);
        this.tvPlaylistTitle = (TextView) findViewById(R.id._2xv_res_0x7f0abbcc);
        this.tvPlaylistSubTitle = (TextView) findViewById(R.id._2xu_res_0x7f0abbcb);
        this.lyDownloadArea = (ConstraintLayout) findViewById(R.id.p_7_res_0x7f0a6c37);
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getGuideUseLunaData();
        C2196351Aqs c2196351Aqs = getConfig().LIZ;
        if (c2196351Aqs == null || c2196351Aqs.LJIIJ == null) {
            adaptForLargeFont();
        }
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

    private final void initPlaylistStyle(C1345790l14 c1345790l14) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String strLJFF;
        LinearLayout linearLayout = this.lyPlaylistArea;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        View ivClose = getIvClose();
        if (ivClose != null) {
            ivClose.setVisibility(8);
        }
        TextView textView = this.tvSubTitle;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.tvPlaylistTitle;
        if (textView2 != null) {
            if (c1345790l14.LJ) {
                strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f11572b);
            } else {
                strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f11572a);
            }
            if (StringExtKt.isNotNullOrEmpty(c1345790l14.LIZIZ) && (strLJFF = c1345790l14.LIZIZ) == null) {
                strLJFF = "";
            }
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context = textView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
            if (fontSync == null) {
                fontSync = Typeface.DEFAULT;
            }
            textView2.setTypeface(fontSync);
            if (this.titlePreDrawListener != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(textView2.getViewTreeObserver(), this.titlePreDrawListener);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.gui6", "inpla5sty", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            this.titlePreDrawListener = C1077100e1h.LIZ(textView2, strLJFF, c1345790l14.LIZ, 26, 24, 32);
        }
        TextView textView3 = this.tvPlaylistSubTitle;
        if (textView3 != null) {
            textView3.setText(c1345790l14.LIZJ);
        }
        ConstraintLayout constraintLayout = this.lyDownloadArea;
        if (constraintLayout != null) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams != null) {
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = C1900440zRf.LIZLLL(R.dimen.__res_0x7f07075e);
                }
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void initData(C2197541Asn config) {
        MainTitleTagStyle mainTitleTagStyle;
        boolean z;
        C1345790l14 c1345790l14;
        View view;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        C2196331Aqq c2196331Aqq;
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
        C2196351Aqs c2196351Aqs = config.LIZ;
        if (c2196351Aqs != null) {
            mainTitleTagStyle = c2196351Aqs.LJIIIZ;
        } else {
            mainTitleTagStyle = null;
        }
        C2196331Aqq c2196331Aqq2 = config.LJIILJJIL;
        if (c2196331Aqq2 != null && c2196331Aqq2.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if ((z && (c2196331Aqq = config.LJIILJJIL) != null && c2196331Aqq.LJIIIZ == 1) || (mainTitleTagStyle != null && mainTitleTagStyle != MainTitleTagStyle.DEFAULT)) {
            View view2 = this.ivMainTitleArrow;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            if (mainTitleTagStyle != null) {
                int i = C2196501Ar7.LIZ[mainTitleTagStyle.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        View view3 = this.ivMainTitleArrow;
                        if ((view3 instanceof ImageView) && (imageView4 = (ImageView) view3) != null) {
                            imageView4.setImageResource(R.drawable.__res_0x7f084542);
                        }
                        View view4 = this.ivMainTitleArrow;
                        if (view4 != null) {
                            ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            } else {
                                layoutParams = null;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
                        }
                        View view5 = this.ivMainTitleArrow;
                        if ((view5 instanceof ImageView) && (imageView3 = (ImageView) view5) != null) {
                            imageView3.setImageTintList(null);
                        }
                    }
                } else {
                    View view6 = this.ivMainTitleArrow;
                    if ((view6 instanceof ImageView) && (imageView2 = (ImageView) view6) != null) {
                        imageView2.setImageResource(R.drawable.__res_0x7f084526);
                    }
                    View view7 = this.ivMainTitleArrow;
                    if (view7 != null) {
                        ViewGroup.LayoutParams layoutParams2 = view7.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            layoutParams2 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, layoutParams2);
                    }
                    View view8 = this.ivMainTitleArrow;
                    if ((view8 instanceof ImageView) && (imageView = (ImageView) view8) != null) {
                        imageView.setImageTintList(null);
                    }
                }
            }
        }
        C2196331Aqq c2196331Aqq3 = config.LJIILJJIL;
        if (c2196331Aqq3 != null && c2196331Aqq3.LJIIIIZZ && c2196331Aqq3.LJIIIZ == 2 && (view = this.icCoverPlay) != null) {
            view.setVisibility(0);
        }
        C2196351Aqs c2196351Aqs2 = config.LIZ;
        if (c2196351Aqs2 != null && (c1345790l14 = c2196351Aqs2.LJIIJ) != null) {
            initPlaylistStyle(c1345790l14);
        }
        super.initData(config);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideUseLunaNewStyle2Dialog(Context context, final C2197541Asn config) {
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.clickListener = new DebounceOnClickListener() { // from class: X.1Ass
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
                    C2196351Aqs c2196351Aqs = config.LIZ;
                    if (c2196351Aqs != null && c2196351Aqs.LJIIJ != null) {
                        this.a.onDownloadButtonClickInPlaylistStyle();
                    }
                }
                DialogTouchArea dialogTouchAreaOnTouchAreaClick = this.a.onTouchAreaClick(view);
                if (dialogTouchAreaOnTouchAreaClick != null) {
                    BaseGuideUseLunaNewStyleDialog.updateTouchAreaThenLog$default(this.a, config.LJIJJ, dialogTouchAreaOnTouchAreaClick, null, 2, null);
                }
            }
        };
    }
}
