package com.ss.android.ugc.aweme.dsp.luna;

import X.C12OC;
import X.C12X8;
import X.C12XE;
import X.C1350360l8R;
import X.C2196101AqT;
import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2197531Asm;
import X.C2197551Aso;
import X.C2197561Asp;
import X.C2197661Asz;
import X.C2197771AtA;
import X.C2197841AtH;
import X.C2199171AvQ;
import X.C564520LyJ;
import X.InterfaceC19814112Xo;
import X.InterfaceC2197941AtR;
import Y.ADListenerS439S0200000_46;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.DiversionSongInfo;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.dsp.IDspLargeFontHelper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaArtistDialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class GuideUseLunaArtistDialog extends BottomSheetDialog implements LifecycleOwner {
    public static final C2197841AtH Companion = new Object() { // from class: X.1AtH
    };
    public final Lazy backgroundListener$delegate;
    public final GuideUseLunaArtistDialog$clickListener$1 clickListener;
    public String clickType;
    public final C2197551Aso config;
    public final List<String> confirmTypes;
    public Lifecycle dialogLifecycle;
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public final C2197531Asm guideExecutor;
    public SmartImageView ivArtistCover;
    public View ivClose;
    public ImageView ivGuideIcon;
    public ImageView ivMaskArrow;
    public ImageView ivSongListError;
    public LifecycleRegistry lifecycleRegistry;
    public LinearLayout lyArtisHint;
    public LinearLayout lyConfirmBtn;
    public LunaComplianceView mComplianceView;
    public final C2196101AqT mDiversionDialogSongData;
    public LunaDownloadButton mDownloadButton;
    public ProgressLayout mProgressLayout;
    public final C1350360l8R rcAdapter;
    public RecyclerView rvArtistSongList;
    public TextView tvArtisHint;
    public TextView tvArtistDesc;
    public TextView tvArtistName;
    public TextView tvConfirmBtn;

    public final C2197551Aso getConfig() {
        return this.config;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.dialogLifecycle;
    }

    private final void initData() {
        updateView(this.config);
        updateViewContentDescription(this.config);
    }

    public final C2197661Asz getBackgroundListener() {
        return (C2197661Asz) this.backgroundListener$delegate.getValue();
    }

    private final void adaptForLargeFont() {
        ViewTreeObserver viewTreeObserver;
        final ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.dpl);
        if (constraintLayout != null && (viewTreeObserver = constraintLayout.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.1Ask
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(constraintLayout.getViewTreeObserver(), this);
                    Lazy lazy = DspLargeFontUtils.LIZ;
                    IDspLargeFontHelper iDspLargeFontHelper = (IDspLargeFontHelper) DspLargeFontUtils.LIZ.getValue();
                    if (iDspLargeFontHelper != null && iDspLargeFontHelper.isLargeFontMode()) {
                        constraintLayout.getLayoutParams().height = constraintLayout.getHeight();
                        GuideUseLunaArtistDialog guideUseLunaArtistDialog = this;
                        guideUseLunaArtistDialog.rcAdapter.y = true;
                        RecyclerView recyclerView = guideUseLunaArtistDialog.rvArtistSongList;
                        if (recyclerView != null) {
                            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = 0;
                                IMExtKt.LJIILLIIL(1.0f, recyclerView);
                            } else {
                                layoutParams = null;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
                        }
                        View view = this.ivClose;
                        if (view != null) {
                            DspLargeFontUtils.LIZIZ(view, null);
                        }
                        SmartImageView smartImageView = this.ivArtistCover;
                        if (smartImageView != null) {
                            DspLargeFontUtils.LIZIZ(smartImageView, null);
                        }
                        ImageView imageView = this.ivMaskArrow;
                        if (imageView != null) {
                            DspLargeFontUtils.LIZIZ(imageView, null);
                        }
                        ImageView imageView2 = this.ivGuideIcon;
                        if (imageView2 != null) {
                            DspLargeFontUtils.LIZIZ(imageView2, null);
                        }
                        TextView textView = this.tvArtistName;
                        if (textView != null) {
                            DspLargeFontUtils.LIZJ(textView);
                        }
                        TextView textView2 = this.tvArtistDesc;
                        if (textView2 != null) {
                            DspLargeFontUtils.LIZJ(textView2);
                        }
                        TextView textView3 = this.tvArtisHint;
                        if (textView3 != null) {
                            DspLargeFontUtils.LIZJ(textView3);
                        }
                        TextView textView4 = this.tvConfirmBtn;
                        if (textView4 != null) {
                            DspLargeFontUtils.LIZJ(textView4);
                        }
                        DspLargeFontUtils.LIZ(constraintLayout, this.mComplianceView);
                        this.rcAdapter.notifyDataSetChanged();
                        constraintLayout.requestLayout();
                        String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC2197511Ask.class.getName());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("predraw false ");
                        sb.append(strCheckClassName);
                        Trace.beginSection(StringBuilderCache.release(sb));
                        OnPreDrawLancet.cancelCount++;
                        C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("predraw false ");
                        sb2.append(strCheckClassName);
                        ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                        if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                            OnPreDrawLancet.cancelCount = 0;
                            int i = OnPreDrawLancet.reportCount;
                            OnPreDrawLancet.reportCount = i + 1;
                            if (i % ReportExperiment.MASK_REPORT == 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("OnPreDrawLancet ");
                                sb3.append(strCheckClassName);
                                Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                            }
                        }
                        Trace.endSection();
                        return false;
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
    }

    public final void clearGlobalLayoutListener() {
        ViewTreeObserver viewTreeObserver;
        TextView textView = this.tvConfirmBtn;
        if (textView != null && (viewTreeObserver = textView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.globalLayoutListener);
        }
        this.globalLayoutListener = null;
    }

    private final void setDialogStyle() {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setHideable(false);
        }
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.iv_close);
        this.ivClose = viewFindViewById;
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this.clickListener);
        }
        this.ivArtistCover = (SmartImageView) findViewById(R.id.mku);
        this.tvArtistName = (TextView) findViewById(R.id._1pd_res_0x7f0ab42e);
        this.tvArtistDesc = (TextView) findViewById(R.id._1pc_res_0x7f0ab42d);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.wma);
        this.rvArtistSongList = recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.rcAdapter);
        }
        RecyclerView recyclerView2 = this.rvArtistSongList;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaArtistDialog.initView.1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }
            });
        }
        this.ivMaskArrow = (ImageView) findViewById(R.id.qjk);
        this.ivSongListError = (ImageView) findViewById(R.id.qj3);
        this.tvArtisHint = (TextView) findViewById(R.id.j1w);
        this.lyArtisHint = (LinearLayout) findViewById(R.id.kn7);
        this.lyConfirmBtn = (LinearLayout) findViewById(R.id.p_i_res_0x7f0a6c46);
        this.tvConfirmBtn = (TextView) findViewById(R.id._2ej_res_0x7f0ab8c0);
        this.ivGuideIcon = (ImageView) findViewById(R.id.m4y);
    }

    private final void setupDownloadViews() {
        LunaComplianceView lunaComplianceView;
        LunaDownloadButton lunaDownloadButton;
        LunaDownloadUtils.LJII().LIZIZ = Integer.valueOf(GuideUseLunaUtils.LJIL(false) ? 1 : 0);
        if (!GuideUseLunaUtils.LJIL(false) && MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMusicGuideLunaAfterInstallAbTestValue() != 0) {
            View viewFindViewById = findViewById(R.id.p_i_res_0x7f0a6c46);
            View viewFindViewById2 = findViewById(R.id.dp__res_0x7f0a1c61);
            this.mProgressLayout = (ProgressLayout) findViewById(R.id.i15);
            this.mDownloadButton = (LunaDownloadButton) findViewById(R.id.pl2);
            this.mComplianceView = (LunaComplianceView) findViewById(R.id.pl1);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            C564520LyJ.LIZ(this.mDownloadButton);
            ProgressLayout progressLayout = this.mProgressLayout;
            if (progressLayout != null) {
                progressLayout.setLifecycleOwner(this);
            }
            LunaDownloadButton lunaDownloadButton2 = this.mDownloadButton;
            if (lunaDownloadButton2 != null) {
                lunaDownloadButton2.setLifecycleOwner(this);
            }
            LunaComplianceView lunaComplianceView2 = this.mComplianceView;
            if (lunaComplianceView2 != null) {
                lunaComplianceView2.setLifecycleOwner(this);
            }
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.i12);
            LunaDownloadButton lunaDownloadButton3 = this.mDownloadButton;
            if (lunaDownloadButton3 != null) {
                lunaDownloadButton3.LIZIZ(viewGroup, new ALambdaS930S0100000_46(this, 244));
            }
            C2196311Aqo c2196311Aqo = this.config.LJIIL;
            if (c2196311Aqo != null && (lunaDownloadButton = this.mDownloadButton) != null) {
                lunaDownloadButton.setLogParams(c2196311Aqo);
            }
            LunaDownloadButton lunaDownloadButton4 = this.mDownloadButton;
            if (lunaDownloadButton4 != null) {
                lunaDownloadButton4.LJII(ILunaDownloadButton.GuideSceneStyle.ARTIST_DIALOG, this.config.LJII, null, null);
            }
            LunaDownloadButton lunaDownloadButton5 = this.mDownloadButton;
            C12X8 c12x8LIZLLL = null;
            if (lunaDownloadButton5 != null) {
                lunaDownloadButton5.LJ(ILunaDownloadButton.DownloadState.DISABLE_READY, null);
            }
            LunaDownloadButton lunaDownloadButton6 = this.mDownloadButton;
            if (lunaDownloadButton6 != null) {
                lunaDownloadButton6.setLunaGuideExecutor(this.guideExecutor);
            }
            LunaDownloadButton lunaDownloadButton7 = this.mDownloadButton;
            if (lunaDownloadButton7 != null) {
                GuideUseLunaScene guideUseLunaScene = this.config.LJIIJJI;
                if (guideUseLunaScene != null) {
                    c12x8LIZLLL = C12XE.LIZLLL(guideUseLunaScene);
                }
                lunaDownloadButton7.setGuideZlinkParams(c12x8LIZLLL);
            }
            LunaDownloadButton lunaDownloadButton8 = this.mDownloadButton;
            if (lunaDownloadButton8 != null) {
                lunaDownloadButton8.setLunaGuideAction(new ALambdaS877S0100000_46(this, 360));
            }
            LunaDownloadButton lunaDownloadButton9 = this.mDownloadButton;
            if (lunaDownloadButton9 != null) {
                lunaDownloadButton9.setArtistName(this.config.LIZIZ);
            }
            ProgressLayout progressLayout2 = this.mProgressLayout;
            if (progressLayout2 != null) {
                progressLayout2.setupGuideSceneStyle(ILunaDownloadButton.GuideSceneStyle.ARTIST_DIALOG);
            }
            ProgressLayout progressLayout3 = this.mProgressLayout;
            if (progressLayout3 != null) {
                progressLayout3.LIZLLL();
            }
            ProgressLayout progressLayout4 = this.mProgressLayout;
            if (progressLayout4 != null) {
                progressLayout4.LJFF(this.mDownloadButton);
            }
            LunaDownloadButton lunaDownloadButton10 = this.mDownloadButton;
            if (lunaDownloadButton10 != null && (lunaComplianceView = this.mComplianceView) != null) {
                GuideUseLunaScene guideUseLunaSceneLIZ = this.config.LJIIJJI;
                if (guideUseLunaSceneLIZ == null) {
                    guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.PROFILE_BUTTON_GUIDE_DIALOG);
                }
                lunaComplianceView.LIZIZ(lunaDownloadButton10, guideUseLunaSceneLIZ, AFLambdaS405S0000000_46.get$arr$(119));
            }
        }
    }

    private final void bindCover(String str) {
        SmartImageView smartImageView;
        SmartImageView smartImageView2 = this.ivArtistCover;
        if (smartImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, this.clickListener);
        }
        if (str != null && (smartImageView = this.ivArtistCover) != null) {
            smartImageView.setImageURI(str);
        }
    }

    public final void updateLogDownloadParams(String str) {
        C2196321Aqp c2196321Aqp;
        this.clickType = str;
        C2196311Aqo c2196311Aqo = this.config.LJIIL;
        if (c2196311Aqo != null && (c2196321Aqp = c2196311Aqo.LIZ) != null) {
            c2196321Aqp.LJIIJ = MusicLoggerUtil.LJIIIZ(str);
        }
    }

    private final void updateViewContentDescription(C2197551Aso c2197551Aso) {
        CharSequence text;
        SmartImageView smartImageView = this.ivArtistCover;
        if (smartImageView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2197551Aso.LIZIZ);
            sb.append("的头像不可点击");
            smartImageView.setContentDescription(StringBuilderCache.release(sb));
        }
        LinearLayout linearLayout = this.lyConfirmBtn;
        if (linearLayout != null) {
            C564520LyJ.LIZ(linearLayout);
        }
        LinearLayout linearLayout2 = this.lyArtisHint;
        if (linearLayout2 != null) {
            if (c2197551Aso.LJIIIIZZ != null) {
                C564520LyJ.LIZ(linearLayout2);
            }
            TextView textView = this.tvArtisHint;
            if (textView != null) {
                text = textView.getText();
            } else {
                text = null;
            }
            linearLayout2.setContentDescription(text);
        }
    }

    public final void logDownloadCancelButtonClick(String str) {
        C2196311Aqo c2196311Aqo = this.config.LJIIL;
        C2196311Aqo c2196311Aqo2 = null;
        String str2 = null;
        if (c2196311Aqo != null) {
            C2196311Aqo c2196311AqoLIZ = C2196311Aqo.LIZ(c2196311Aqo);
            C2196321Aqp c2196321Aqp = c2196311AqoLIZ.LIZ;
            if (c2196321Aqp != null) {
                C2196311Aqo c2196311Aqo3 = this.config.LJIIL;
                if (c2196311Aqo3 != null) {
                    str2 = c2196311Aqo3.LJIIIIZZ;
                }
                c2196321Aqp.LJIIJ = str2;
            }
            C12OC.LIZIZ(c2196311AqoLIZ, str);
            c2196311Aqo2 = c2196311AqoLIZ;
        }
        MusicLoggerUtil.LJJLIIIJLLLLLLLZ(c2196311Aqo2, "confirm_cancel_download", 0, null, null, this.config.LJIILIIL);
        updateTouchAreaThenLog$default(this, this.config.LJIILIIL, DialogTouchArea.DownloadCancel, null, 2, null);
    }

    public final DialogTouchArea onTouchAreaClick(View view) {
        if (Intrinsics.areEqual(view, this.ivClose)) {
            return DialogTouchArea.CloseBtn;
        }
        if (Intrinsics.areEqual(view, this.lyConfirmBtn)) {
            return DialogTouchArea.ConfirmBtn;
        }
        if (Intrinsics.areEqual(view, this.ivArtistCover)) {
            return DialogTouchArea.Cover;
        }
        if (Intrinsics.areEqual(view, this.tvArtistName)) {
            return DialogTouchArea.ArtistName;
        }
        if (Intrinsics.areEqual(view, this.tvArtistDesc)) {
            return DialogTouchArea.ArtistDescription;
        }
        if (Intrinsics.areEqual(view, this.lyArtisHint)) {
            return DialogTouchArea.Arrow;
        }
        return null;
    }

    private final void updateView(final C2197551Aso c2197551Aso) {
        ViewTreeObserver viewTreeObserver;
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        bindCover(c2197551Aso.LIZ);
        TextView textView = this.tvArtistName;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this.clickListener);
        }
        TextView textView2 = this.tvArtistDesc;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this.clickListener);
        }
        TextView textView3 = this.tvArtistName;
        if (textView3 != null) {
            textView3.setText(c2197551Aso.LIZIZ);
        }
        String str = c2197551Aso.LIZJ;
        if (str != null) {
            TextView textView4 = this.tvArtistDesc;
            if (textView4 != null) {
                textView4.setText(str);
            }
            TextView textView5 = this.tvArtistDesc;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
        }
        List<DiversionSongInfo> list = c2197551Aso.LJ;
        if (list != null && !list.isEmpty()) {
            this.rcAdapter.setData(c2197551Aso.LJ);
            List<DiversionSongInfo> list2 = c2197551Aso.LJ;
            Intrinsics.checkNotNull(list2);
            if (list2.size() < 4 && (recyclerView = this.rvArtistSongList) != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                recyclerView.setPadding(0, 0, 0, (int) UIUtils.dip2Px(context, 57.0f));
            }
        } else {
            ImageView imageView = this.ivMaskArrow;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.ivSongListError;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            RecyclerView recyclerView2 = this.rvArtistSongList;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(8);
            }
        }
        TextView textView6 = this.tvArtisHint;
        if (textView6 != null) {
            String strRelease = c2197551Aso.LJFF;
            if (strRelease == null) {
                if (c2197551Aso.LIZLLL > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("在汽水音乐 App 听全部 ");
                    sb.append(c2197551Aso.LIZLLL);
                    sb.append(" 首完整歌曲");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "在汽水音乐 App 听全部完整歌曲";
                }
            }
            textView6.setText(strRelease);
        }
        if (c2197551Aso.LJIIIIZZ != null && (linearLayout = this.lyArtisHint) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this.clickListener);
        }
        final C2197771AtA c2197771AtA = c2197551Aso.LJI;
        this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.12ZB
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int lastIndex;
                String strLJIIL;
                String strRelease2;
                String strLJIIL2;
                TextView textView7 = this.a.tvConfirmBtn;
                if (textView7 != null) {
                    C2197771AtA c2197771AtA2 = c2197771AtA;
                    C2197551Aso c2197551Aso2 = c2197551Aso;
                    if (textView7.getMeasuredWidth() >= textView7.getPaint().measureText(c2197771AtA2.LIZ)) {
                        strRelease2 = c2197771AtA2.LIZ;
                    } else {
                        C2196061AqP c2196061AqPLJFF = DspMusicSettings.LJIIJ().LJFF();
                        String str2 = c2197551Aso2.LIZIZ;
                        if (str2 != null) {
                            lastIndex = StringsKt__StringsKt.getLastIndex(str2);
                        } else {
                            lastIndex = 0;
                        }
                        String strSubstring = "";
                        if (lastIndex < 6) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            String str3 = c2197551Aso2.LIZIZ;
                            if (str3 != null) {
                                strSubstring = str3.substring(0, lastIndex);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            }
                            sb2.append(strSubstring);
                            if (GuideUseLunaUtils.LJIL(false)) {
                                strLJIIL2 = c2196061AqPLJFF.LJIILIIL();
                            } else {
                                strLJIIL2 = c2196061AqPLJFF.LJIIL();
                            }
                            sb2.append(strLJIIL2);
                            strRelease2 = StringBuilderCache.release(sb2);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            String str4 = c2197551Aso2.LIZIZ;
                            if (str4 != null) {
                                strSubstring = str4.substring(0, 6);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            }
                            sb3.append(strSubstring);
                            sb3.append("...");
                            if (GuideUseLunaUtils.LJIL(false)) {
                                strLJIIL = c2196061AqPLJFF.LJIILIIL();
                            } else {
                                strLJIIL = c2196061AqPLJFF.LJIIL();
                            }
                            sb3.append(strLJIIL);
                            strRelease2 = StringBuilderCache.release(sb3);
                        }
                    }
                    textView7.setText(strRelease2);
                }
                this.a.clearGlobalLayoutListener();
            }
        };
        TextView textView7 = this.tvConfirmBtn;
        if (textView7 != null && (viewTreeObserver = textView7.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.globalLayoutListener);
        }
        TextView textView8 = this.tvConfirmBtn;
        if (textView8 != null) {
            textView8.setText(c2197771AtA.LIZ);
        }
        LinearLayout linearLayout2 = this.lyConfirmBtn;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, this.clickListener);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS439S0200000_46(this, c2197551Aso, 3));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            attributes = window2.getAttributes();
        } else {
            attributes = null;
        }
        int screenWidth = DeviceUtils.getScreenWidth(getContext());
        if (attributes != null) {
            attributes.width = PadCommonServiceImpl.LIZJ().LJIL(screenWidth, getContext());
            attributes.height = -1;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        setContentView(R.layout.__res_0x7f0d23e6);
        setDialogStyle();
        initView();
        initData();
        setupDownloadViews();
        GuideUseLunaUtils.LIZJ = System.currentTimeMillis();
        C2197551Aso c2197551Aso = this.config;
        MusicLoggerUtil.LJJIZ(c2197551Aso.LJIIL, c2197551Aso.LJIILIIL);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2197561Asp.LIZ(context, this.lifecycleRegistry, getLifecycle());
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        adaptForLargeFont();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.1Asm] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaArtistDialog$clickListener$1] */
    public GuideUseLunaArtistDialog(Context context, C2197551Aso config) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        C1350360l8R c1350360l8R = new C1350360l8R(new ALambdaS930S0100000_46(this, 243));
        c1350360l8R.setShowFooter(false);
        this.rcAdapter = c1350360l8R;
        this.clickType = "blank";
        this.mDiversionDialogSongData = new C2196101AqT(null, null, null, null, null, null, config, 63);
        this.confirmTypes = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"confirm_toast", "confirm_button"});
        this.lifecycleRegistry = new LifecycleRegistry(this);
        this.dialogLifecycle = new Lifecycle() { // from class: X.1At9
            @Override // androidx.lifecycle.Lifecycle
            public final Lifecycle.State getCurrentState() {
                return this.a.lifecycleRegistry.getCurrentState();
            }

            @Override // androidx.lifecycle.Lifecycle
            public final void addObserver(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.lifecycleRegistry.addObserver(observer);
            }

            @Override // androidx.lifecycle.Lifecycle
            public final void removeObserver(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.lifecycleRegistry.removeObserver(observer);
            }
        };
        this.backgroundListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 359));
        this.guideExecutor = new InterfaceC19814112Xo() { // from class: X.1Asm
            public final WeakReference<GuideUseLunaArtistDialog> LIZ;

            @Override // X.InterfaceC19814112Xo
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC19814112Xo
            public final void LJ() {
                Function3<Boolean, String, C2196101AqT, Unit> function3 = this.LIZIZ.getConfig().LJIILJJIL;
                if (function3 != null) {
                    Boolean bool = Boolean.TRUE;
                    GuideUseLunaArtistDialog guideUseLunaArtistDialog = this.LIZIZ;
                    function3.invoke(bool, guideUseLunaArtistDialog.clickType, guideUseLunaArtistDialog.mDiversionDialogSongData);
                }
            }

            @Override // X.InterfaceC19814112Xo
            public final void LIZJ() throws JSONException {
                GuideUseLunaArtistDialog guideUseLunaArtistDialog = this.LIZIZ;
                if (!guideUseLunaArtistDialog.confirmTypes.contains(guideUseLunaArtistDialog.clickType)) {
                    this.LIZIZ.updateLogDownloadParams("confirm_button");
                }
                C2196311Aqo c2196311Aqo = this.LIZIZ.getConfig().LJIIL;
                GuideUseLunaArtistDialog guideUseLunaArtistDialog2 = this.LIZIZ;
                MusicLoggerUtil.LJJLIIIJLLLLLLLZ(c2196311Aqo, guideUseLunaArtistDialog2.clickType, 0, null, null, guideUseLunaArtistDialog2.getConfig().LJIILIIL);
                GuideUseLunaArtistDialog guideUseLunaArtistDialog3 = this.LIZ.get();
                if (guideUseLunaArtistDialog3 != null) {
                    Activity activity = ViewUtils.getActivity(guideUseLunaArtistDialog3.getContext());
                    if (activity != null) {
                        if (!activity.isFinishing()) {
                            try {
                                guideUseLunaArtistDialog3.dismiss();
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.gui12", "safdis", "java/lang/Exception", ProfileManager.VERSION);
                                C21693219oN c21693219oN = C21693219oN.LIZIZ;
                                String name = GuideUseLunaArtistDialog.class.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                String name2 = activity.getClass().getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                c21693219oN.LJ(name, name2, e);
                                return;
                            }
                        }
                        return;
                    }
                    C21693219oN c21693219oN2 = C21693219oN.LIZIZ;
                    String name3 = GuideUseLunaArtistDialog.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    c21693219oN2.LJ(name3, "no activity", null);
                }
            }

            {
                this.LIZ = new WeakReference<>(this.LIZIZ);
            }

            @Override // X.InterfaceC19814112Xo
            public final void LIZ(Function0<Unit> function0) {
                GuideUseLunaArtistDialog guideUseLunaArtistDialog = this.LIZIZ;
                if (!guideUseLunaArtistDialog.confirmTypes.contains(guideUseLunaArtistDialog.clickType)) {
                    this.LIZIZ.updateLogDownloadParams("right_button");
                }
                function0.invoke();
                MusicLoggerUtil.LJJLIIIJLLLLLLLZ(this.LIZIZ.getConfig().LJIIL, "install", 0, null, null, this.LIZIZ.getConfig().LJIILIIL);
                this.LIZIZ.updateLogDownloadParams("blank");
            }

            @Override // X.InterfaceC19814112Xo
            public final void LIZIZ(ILunaDownloadButton.DownloadState curState) {
                C2196311Aqo c2196311Aqo;
                Intrinsics.checkNotNullParameter(curState, "curState");
                if (C12Y3.LIZ(curState) && (c2196311Aqo = this.LIZIZ.getConfig().LJIIL) != null) {
                    String strLJIIIZ = MusicLoggerUtil.LJIIIZ(this.LIZIZ.clickType);
                    if (strLJIIIZ == null) {
                        strLJIIIZ = "btn";
                    }
                    c2196311Aqo.LJIIIIZZ = strLJIIIZ;
                }
            }

            @Override // X.InterfaceC19814112Xo
            public final void LJFF(Function0 function0, boolean z) {
                GuideUseLunaArtistDialog guideUseLunaArtistDialog = this.LIZIZ;
                if (!guideUseLunaArtistDialog.confirmTypes.contains(guideUseLunaArtistDialog.clickType)) {
                    this.LIZIZ.updateLogDownloadParams("confirm_button");
                }
                if (z) {
                    LunaDownloadUtils.LJII().LIZJ = MusicLoggerUtil.LJIIIZ(this.LIZIZ.clickType);
                }
                function0.invoke();
                MusicLoggerUtil.LJJLIIIJLLLLLLLZ(this.LIZIZ.getConfig().LJIIL, "download", 0, null, null, this.LIZIZ.getConfig().LJIILIIL);
                this.LIZIZ.updateLogDownloadParams("blank");
            }
        };
        this.clickListener = new DebounceOnClickListener() { // from class: com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaArtistDialog$clickListener$1
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                InterfaceC2197941AtR interfaceC2197941AtR;
                if (Intrinsics.areEqual(view, this.a.ivClose)) {
                    this.a.updateLogDownloadParams("close_button");
                    C2196311Aqo c2196311Aqo = this.a.getConfig().LJIIL;
                    GuideUseLunaArtistDialog guideUseLunaArtistDialog = this.a;
                    MusicLoggerUtil.LJJLIIIJLLLLLLLZ(c2196311Aqo, guideUseLunaArtistDialog.clickType, 0, null, null, guideUseLunaArtistDialog.getConfig().LJIILIIL);
                    View.OnClickListener onClickListener = this.a.getConfig().LJIIIZ;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    this.a.dismiss();
                } else if (Intrinsics.areEqual(view, this.a.lyConfirmBtn)) {
                    this.a.updateLogDownloadParams("confirm_button");
                    C2196311Aqo c2196311Aqo2 = this.a.getConfig().LJIIL;
                    GuideUseLunaArtistDialog guideUseLunaArtistDialog2 = this.a;
                    MusicLoggerUtil.LJJLIIIJLLLLLLLZ(c2196311Aqo2, guideUseLunaArtistDialog2.clickType, 0, null, null, guideUseLunaArtistDialog2.getConfig().LJIILIIL);
                    this.a.getConfig().LJI.LIZIZ.LIZ(this.a.mDiversionDialogSongData);
                    this.a.dismiss();
                } else if (Intrinsics.areEqual(view, this.a.lyArtisHint)) {
                    if (GuideUseLunaUtils.LJIL(false)) {
                        this.a.updateLogDownloadParams("confirm_toast");
                        C2196311Aqo c2196311Aqo3 = this.a.getConfig().LJIIL;
                        GuideUseLunaArtistDialog guideUseLunaArtistDialog3 = this.a;
                        MusicLoggerUtil.LJJLIIIJLLLLLLLZ(c2196311Aqo3, guideUseLunaArtistDialog3.clickType, 0, null, null, guideUseLunaArtistDialog3.getConfig().LJIILIIL);
                        C2197771AtA c2197771AtA = this.a.getConfig().LJIIIIZZ;
                        if (c2197771AtA != null && (interfaceC2197941AtR = c2197771AtA.LIZIZ) != null) {
                            interfaceC2197941AtR.LIZ(this.a.mDiversionDialogSongData);
                        }
                        this.a.dismiss();
                    } else {
                        GuideUseLunaArtistDialog guideUseLunaArtistDialog4 = this.a;
                        LunaDownloadButton lunaDownloadButton = guideUseLunaArtistDialog4.mDownloadButton;
                        if (lunaDownloadButton != null) {
                            lunaDownloadButton.LIZJ(new ALambdaS930S0100000_46(guideUseLunaArtistDialog4, 242));
                        }
                    }
                }
                DialogTouchArea dialogTouchAreaOnTouchAreaClick = this.a.onTouchAreaClick(view);
                if (dialogTouchAreaOnTouchAreaClick != null) {
                    GuideUseLunaArtistDialog guideUseLunaArtistDialog5 = this.a;
                    GuideUseLunaArtistDialog.updateTouchAreaThenLog$default(guideUseLunaArtistDialog5, guideUseLunaArtistDialog5.getConfig().LJIILIIL, dialogTouchAreaOnTouchAreaClick, null, 2, null);
                }
            }
        };
    }

    private final void updateTouchAreaThenLog(DiversionDialogTechData diversionDialogTechData, DialogTouchArea dialogTouchArea, HashMap<String, String> map) {
        String value;
        if (diversionDialogTechData != null) {
            if (dialogTouchArea != null) {
                value = dialogTouchArea.getValue();
            } else {
                value = null;
            }
            diversionDialogTechData.b = value;
        }
        MusicLoggerUtil.LJJJ(this.config.LJIIL, diversionDialogTechData, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateTouchAreaThenLog$default(GuideUseLunaArtistDialog guideUseLunaArtistDialog, DiversionDialogTechData diversionDialogTechData, DialogTouchArea dialogTouchArea, HashMap map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        guideUseLunaArtistDialog.updateTouchAreaThenLog(diversionDialogTechData, dialogTouchArea, map);
    }
}
