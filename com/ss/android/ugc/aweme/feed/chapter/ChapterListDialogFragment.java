package com.ss.android.ugc.aweme.feed.chapter;

import X.C09AM;
import X.C1044620dBJ;
import X.C1075280dyl;
import X.C14HE;
import X.C1679790thm;
import X.C1681480tkV;
import X.C19U2;
import X.C19UD;
import X.C19UQ;
import X.C19UR;
import X.C19UV;
import X.C19V3;
import X.C1EDE;
import X.C1EDQ;
import X.C1IUN;
import X.C20288614Kb;
import X.C2039407s5;
import X.C21588019Tv;
import X.C21588119Tw;
import X.C21588519Ua;
import X.C21588619Ub;
import X.C21588719Uc;
import X.C21588919Ue;
import X.C21589719Um;
import X.C21590019Up;
import X.C21590619Uv;
import X.C21620319cc;
import X.C21629419e5;
import X.C2219761BnX;
import X.C23573095k;
import X.C400320Fg3;
import X.C412620Fzt;
import X.C553640Lgl;
import X.C829940WaL;
import X.C831970Wdc;
import X.C855730Xaq;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC1659530tB6;
import X.InterfaceC21589019Uf;
import X.InterfaceC2209508eQ;
import X.InterfaceC2238708j8;
import X.InterpolatorC836940Wld;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS35S0200000_22;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS564S0100000_44;
import Y.AConsumerS131S0100000_44;
import Y.ADListenerS724S0100000_44;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.panel.pad.Location;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common_interaction_bar.BottomActionBarModule;
import com.ss.android.ugc.aweme.common_interaction_bar.BottomActionUserInfoModule;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.ChapterCoCreatorCompatPadExp;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.chapter.experiment.ChapterAIAutoApplyEnable;
import com.ss.android.ugc.aweme.feed.chapter.experiment.CreateLongEditChapterEnable;
import com.ss.android.ugc.aweme.feed.experiment.ChapterAiRecommendExperimentV2;
import com.ss.android.ugc.aweme.feed.experiment.ChapterDeleteBtnExperiment;
import com.ss.android.ugc.aweme.feed.experiment.ChapterPanelPresentOptExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.VideoScaleType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ChapterBarColorInfo;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.RecommendChapterInfo;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class ChapterListDialogFragment extends DuxBasicPanelFragment {
    public static final C19U2 Companion = new C19U2();
    public Aweme aweme;
    public C21588919Ue bottomActionBar;
    public View bottomAutoApplyContainer;
    public DuxRadio bottomAutoApplyRadio;
    public DuxButton btnDeleteChapters;
    public View btnDirectUse;
    public DuxButton btnGoEdit;
    public View chapterBottomBar;
    public boolean chapterHeightSetByOutSide;
    public C21588119Tw chapterListDialogParams;
    public InterfaceC21589019Uf chapterListFragment;
    public View chapterOuterContainer;
    public View clRecommendChapter;
    public boolean closeForSlide;
    public final Lazy dialogShowingManager$delegate;
    public long enterTime;
    public boolean fromComment;
    public DuxImageView ivClose;
    public InterfaceC2209508eQ onCommentTransYStartListener;
    public InterfaceC1058130dX6 onPanelHeightChangeListener;
    public InterfaceC1058140dX7 onPanelTransYStartListener;
    public OnShowHeightChangeListener onShowHeightChangeListener;
    public List<C19UQ> originChapterList;
    public Context realContext;
    public List<C19UQ> recommendChapterList;
    public DuxTextView tvChapterHeaderLabel;
    public DuxTextView tvHeaderAIGenerated;
    public DuxTextView tvHeaderTitle;
    public VideoItemParams videoItemParams;
    public final C21588719Uc videoScalingConfig;
    public final C1075280dyl chapterDialogDismissBean = new C1075280dyl(-2);
    public int finalHeight = -1;
    public int currentHeightType = 1;
    public String dialogShowStatus = "3";

    @JvmStatic
    public static final ChapterListDialogFragment show(FragmentManager fragmentManager, C21588119Tw c21588119Tw, VideoItemParams videoItemParams, OnShowHeightChangeListener onShowHeightChangeListener, InterfaceC2209508eQ interfaceC2209508eQ, InterfaceC1058130dX6 interfaceC1058130dX6, InterfaceC1058140dX7 interfaceC1058140dX7) {
        Companion.getClass();
        return C19U2.LIZ(fragmentManager, c21588119Tw, videoItemParams, onShowHeightChangeListener, interfaceC2209508eQ, interfaceC1058130dX6, interfaceC1058140dX7);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/chapter/ChapterListDialogFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChapterListDialogFragment";
    }

    public final int getCurrentHeightType() {
        return this.currentHeightType;
    }

    private final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        markPanelAnimStart(0.0f, getMaxPanelHeight());
        super.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        updateDialogShowStatus(this.dialogShowStatus);
    }

    private final List<C19UQ> getRecommendChapterData() {
        List<ChapterInfo> list;
        RecommendChapterInfo recommendChapterInfo;
        Disposable disposable = ChapterUtil.LIZ;
        Aweme aweme = this.aweme;
        if (aweme != null && (recommendChapterInfo = aweme.recommendChapterInfo) != null) {
            list = recommendChapterInfo.recommendChapterList;
        } else {
            list = null;
        }
        return ChapterUtil.LIZ(aweme, list);
    }

    public final int getChapterSize() {
        if (canShowDirectUseBtn()) {
            List<C19UQ> list = this.recommendChapterList;
            if (list == null) {
                return 0;
            }
            return list.size();
        }
        List<C19UQ> list2 = this.originChapterList;
        if (list2 == null) {
            return 0;
        }
        return list2.size();
    }

    public final String getChapterType() {
        RecommendChapterInfo recommendChapterInfo;
        RecommendChapterInfo recommendChapterInfo2;
        Aweme aweme = this.aweme;
        if (aweme != null && (recommendChapterInfo = aweme.recommendChapterInfo) != null && recommendChapterInfo.chapterRecommendSource == 1 && (recommendChapterInfo2 = aweme.recommendChapterInfo) != null && recommendChapterInfo2.generationStatus == 1) {
            return ProfileManager.VERSION;
        }
        return "2";
    }

    public final void hideBottomAutoApplyContainer() {
        DuxRadio duxRadio = this.bottomAutoApplyRadio;
        if (duxRadio != null) {
            C19UD c19ud = C19UD.LIZ;
            Intrinsics.checkNotNull(duxRadio);
            boolean zIsChecked = duxRadio.isChecked();
            c19ud.getClass();
            C855730Xaq.LIZJ.LIZLLL(zIsChecked ? 1 : 0, "chapter_auto_apply");
            View view = this.bottomAutoApplyContainer;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        QUIManager qUIManager;
        super.onDestroy();
        C21588919Ue c21588919Ue = this.bottomActionBar;
        if (c21588919Ue != null && c21588919Ue.LIZJ != null && (qUIManager = c21588919Ue.LIZIZ) != null) {
            qUIManager.unbind(BottomActionBarModule.class);
        }
    }

    private final void fitLightStatusBar() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Integer numValueOf;
        Dialog dialog;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView))) != null) {
            int iIntValue = numValueOf.intValue();
            if ((iIntValue & 8192) != 8192 && (dialog = getDialog()) != null && (window2 = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, iIntValue | 8192);
            }
        }
    }

    private final List<C19UQ> getOriginChapterData() {
        RecommendChapterInfo recommendChapterInfo;
        C19UD c19ud = C19UD.LIZ;
        Aweme aweme = this.aweme;
        c19ud.getClass();
        List<ChapterInfo> list = null;
        if (C19UD.LJI(aweme)) {
            Disposable disposable = ChapterUtil.LIZ;
            Aweme aweme2 = this.aweme;
            if (aweme2 != null && (recommendChapterInfo = aweme2.recommendChapterInfo) != null) {
                list = recommendChapterInfo.recommendChapterList;
            }
            return ChapterUtil.LIZ(aweme2, list);
        }
        Disposable disposable2 = ChapterUtil.LIZ;
        Aweme aweme3 = this.aweme;
        if (aweme3 != null) {
            list = aweme3.chapterList;
        }
        return ChapterUtil.LIZ(aweme3, list);
    }

    private final Context getRealContext() {
        if (this.realContext == null) {
            this.realContext = getContext();
            C21588119Tw c21588119Tw = this.chapterListDialogParams;
            if (c21588119Tw != null && !c21588119Tw.LJIIIZ) {
                boolean z = c21588119Tw.LJIIJ;
                Context contextLIZ = null;
                if (z) {
                    Context context = getContext();
                    if (context != null) {
                        contextLIZ = ThemeHelperKt.LIZIZ(context);
                    }
                } else {
                    Context context2 = getContext();
                    if (context2 != null) {
                        contextLIZ = ThemeHelperKt.LIZ(context2);
                    }
                }
                this.realContext = new ContextThemeWrapper(contextLIZ, R.style.AppTheme);
            }
        }
        return this.realContext;
    }

    private final void hideHeaderLabel() {
        DuxTextView duxTextView;
        RecommendChapterInfo recommendChapterInfo;
        DuxTextView duxTextView2 = this.tvChapterHeaderLabel;
        if (duxTextView2 != null && ViewExtensionsKt.isVisibile(duxTextView2) && !isChapterReviewRejected(this.aweme)) {
            Aweme aweme = this.aweme;
            if ((aweme != null && aweme.recommendChapterApplyStatus == 1 && (recommendChapterInfo = aweme.recommendChapterInfo) != null && recommendChapterInfo.chapterRecommendType == 1) || (duxTextView = this.tvChapterHeaderLabel) == null) {
                return;
            }
            ViewExtensionsKt.makeGone(duxTextView);
        }
    }

    public ChapterListDialogFragment() {
        C21588519Ua c21588519Ua = new C21588519Ua(0.0f, 0.0f, PanelType.CHAPTER);
        c21588519Ua.LIZ.LJ = true;
        c21588519Ua.LIZJ(VideoScaleType.BOTTOM);
        int i = C14HE.LJIJ;
        C21588719Uc c21588719Uc = c21588519Ua.LIZ;
        c21588719Uc.LIZLLL = i;
        c21588719Uc.LJIIJ = 120L;
        c21588719Uc.LJIIJJI = 160L;
        c21588519Ua.LIZIZ(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
        c21588519Ua.LIZ(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
        this.videoScalingConfig = c21588519Ua.LIZ;
        this.dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 228));
    }

    private final boolean canShowDirectUseBtn() {
        List<C19UQ> list;
        Aweme aweme;
        RecommendChapterInfo recommendChapterInfo;
        RecommendChapterInfo recommendChapterInfo2;
        Disposable disposable = ChapterUtil.LIZ;
        if (!ChapterUtil.LJFF(this.aweme)) {
            return false;
        }
        List<C19UQ> list2 = this.originChapterList;
        if ((list2 != null && !list2.isEmpty()) || (list = this.recommendChapterList) == null || list.isEmpty() || (aweme = this.aweme) == null || aweme.recommendChapterApplyStatus == 1) {
            return false;
        }
        RecommendChapterInfo recommendChapterInfo3 = aweme.recommendChapterInfo;
        if ((recommendChapterInfo3 == null || recommendChapterInfo3.chapterRecommendSource != 1 || (recommendChapterInfo2 = aweme.recommendChapterInfo) == null || recommendChapterInfo2.generationStatus != 1) && ((recommendChapterInfo = aweme.recommendChapterInfo) == null || recommendChapterInfo.chapterRecommendSource != 2)) {
            return false;
        }
        return true;
    }

    private final boolean canShowRecommendChapterEnter() {
        List<C19UQ> list;
        List<C19UQ> list2;
        Aweme aweme;
        RecommendChapterInfo recommendChapterInfo;
        RecommendChapterInfo recommendChapterInfo2;
        List<Integer> list3;
        Disposable disposable = ChapterUtil.LIZ;
        if (!ChapterUtil.LJFF(this.aweme) || (list = this.originChapterList) == null || list.isEmpty() || (list2 = this.recommendChapterList) == null || list2.isEmpty() || (aweme = this.aweme) == null || (recommendChapterInfo = aweme.recommendChapterInfo) == null || recommendChapterInfo.chapterRecommendSource != 3 || (recommendChapterInfo2 = aweme.recommendChapterInfo) == null || (list3 = recommendChapterInfo2.pushScene) == null || !list3.contains(2)) {
            return false;
        }
        return true;
    }

    private final void initChapterData() {
        Aweme aweme;
        RecommendChapterInfo recommendChapterInfo;
        List<C19UQ> list = this.originChapterList;
        if (list != null) {
            list.clear();
        }
        this.originChapterList = getOriginChapterData();
        Disposable disposable = ChapterUtil.LIZ;
        if (ChapterUtil.LJFF(this.aweme)) {
            List<C19UQ> recommendChapterData = getRecommendChapterData();
            this.recommendChapterList = recommendChapterData;
            Aweme aweme2 = this.aweme;
            if (aweme2 != null && (recommendChapterInfo = aweme2.recommendChapterInfo) != null && recommendChapterInfo.generationStatus == 2) {
                this.chapterDialogDismissBean.LIZ = -1;
            } else if (recommendChapterData != null && !recommendChapterData.isEmpty()) {
                this.chapterDialogDismissBean.LIZ = 3;
            }
        }
        C19UD c19ud = C19UD.LIZ;
        Aweme aweme3 = this.aweme;
        c19ud.getClass();
        if (C19UD.LJI(aweme3) && (aweme = this.aweme) != null) {
            aweme.chapterType = 1;
        }
    }

    private final void initDialogView() {
        Dialog dialog;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        DuxBasePanelDialog duxBasePanelDialog;
        RadiusLayout contentContainer;
        BottomSheetDialog bottomSheetDialog;
        C21588119Tw c21588119Tw = this.chapterListDialogParams;
        if (c21588119Tw != null && c21588119Tw.LJI && c21588119Tw.LJFF == 1) {
            fitLightStatusBar();
        }
        Dialog dialog2 = getDialog();
        if ((dialog2 instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog2) != null) {
            C1EDE c1ede = new C1EDE() { // from class: X.19Ud
                @Override // X.C1EDE
                public final void LIZLLL(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // X.C1EDE
                public final void LIZ(float f) {
                    this.a.doVideoScalingAnim(f * r1.getMaxPanelHeight());
                }

                @Override // X.C1EDE
                public final void LIZIZ(float f) {
                    ChapterListDialogFragment chapterListDialogFragment = this.a;
                    if (chapterListDialogFragment.closeForSlide) {
                        return;
                    }
                    chapterListDialogFragment.doVideoScalingAnim((1 - f) * chapterListDialogFragment.getMaxPanelHeight());
                }

                @Override // X.C1EDE
                public final void LIZJ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    boolean z = true;
                    if (!Float.isNaN(f)) {
                        this.a.doVideoScalingAnim(r2.getMaxPanelHeight() * (1 + f));
                    }
                    ChapterListDialogFragment chapterListDialogFragment = this.a;
                    if (f != -1.0f) {
                        z = false;
                    }
                    chapterListDialogFragment.closeForSlide = z;
                }
            };
            setBottomSheetCallbacks(CollectionsKt__CollectionsJVMKt.listOf(c1ede));
            BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
            Intrinsics.checkNotNullExpressionValue(behavior, "getBehavior(...)");
            behavior.M = BalanceExecutionNormalLow.ID;
            behavior.LJFF(c1ede);
            behavior.N = true;
        }
        Dialog dialog3 = getDialog();
        if ((dialog3 instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) dialog3) != null && (contentContainer = duxBasePanelDialog.getContentContainer()) != null) {
            ViewExKt.updateLayout(contentContainer, -100, -1);
        }
        if ((!ChapterCoCreatorCompatPadExp.LIZ() || !C2219761BnX.LIZ()) && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTranslationY(getMaxPanelHeight());
        }
    }

    public final void deleteAllChapters() {
        String aid;
        Disposable disposable = ChapterUtil.LIZ;
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44(this, 290);
        ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(this, 256);
        C19UD c19ud = C19UD.LIZ;
        Aweme aweme2 = this.aweme;
        c19ud.getClass();
        boolean zLJI = C19UD.LJI(aweme2);
        ChapterRetrofitApi.LIZ.getClass();
        C412620Fzt.LIZ().deleteAllChapters(aid, zLJI).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS482S0200000_9(aLambdaS875S0100000_44, (Function0<Unit>) aLambdaS833S0100000_2, (Function0<Unit>) 31), 42), new AConsumerS131S0100000_44((Function1) new ALambdaS888S0100000_4(aLambdaS833S0100000_2, (Function0<Unit>) 198), 42));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        FragmentActivity activity;
        String string;
        DialogShowingManager dialogShowingManager;
        super.onStart();
        if (FollowUpPlaybackSequenceExperiment.LIZIZ() && (dialogShowingManager = getDialogShowingManager()) != null) {
            dialogShowingManager.setChapterPanelShowing(true);
        }
        if (isChapterReviewRejected(this.aweme) && (activity = getActivity()) != null) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f1111a6);
            } else {
                string = null;
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, activity, string, null, null, 0, false, null, false, 252, null);
        }
        this.closeForSlide = false;
        updateDialogBackground();
    }

    public final void showDoubleBackDialog() {
        if (!Intrinsics.areEqual(this.dialogShowStatus, "0")) {
            dismiss();
            return;
        }
        Context context = getContext();
        if (context != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title(R.string.__res_0x7f11119f);
            duxAlertDialogBuilder.message(R.string.__res_0x7f11119e);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f1111a3, new DialogInterface.OnClickListener() { // from class: X.19Ug
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f1111a4, new ACListenerS564S0100000_44(this, 0), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[PHI: r6
      0x0070: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:18:0x0056, B:16:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void useRecommendChapterDirectly() {
        /*
            r10 = this;
            java.util.List<X.19UQ> r1 = r10.recommendChapterList
            r2 = 0
            if (r1 == 0) goto L79
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r5.<init>(r0)
            java.util.Iterator r4 = r1.iterator()
        L14:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r3 = r4.next()
            X.19UQ r3 = (X.C19UQ) r3
            com.ss.ugc.aweme.ChapterInfo r1 = new com.ss.ugc.aweme.ChapterInfo
            r1.<init>()
            java.lang.String r0 = r3.LJ
            r1.desc = r0
            int r0 = r3.LJFF
            r1.timestamp = r0
            java.lang.String r0 = r3.LJII
            r1.url = r0
            java.lang.String r0 = r3.LJIIIIZZ
            r1.detail = r0
            java.util.List<com.ss.ugc.aweme.ChapterPoint> r0 = r3.LJIIIZ
            r1.points = r0
            r5.add(r1)
            goto L14
        L3d:
            io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.aweme
            if (r0 == 0) goto L77
            java.lang.String r4 = r0.getAid()
        L47:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r10.aweme
            java.lang.String r8 = ""
            if (r1 == 0) goto L55
            com.ss.ugc.aweme.RecommendChapterInfo r0 = r1.recommendChapterInfo
            if (r0 == 0) goto L55
            java.lang.String r6 = r0.chapterAbstract
            if (r6 != 0) goto L70
        L55:
            r6 = r8
            if (r1 != 0) goto L70
            r7 = r2
        L59:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.aweme
            if (r0 == 0) goto L5f
            java.util.List<com.ss.ugc.aweme.ChapterBarColorInfo> r2 = r0.chapterBarColor
        L5f:
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r2)
            if (r0 == 0) goto L66
            r8 = r0
        L66:
            kotlin.jvm.internal.ALambdaS620S0200000_44 r9 = new kotlin.jvm.internal.ALambdaS620S0200000_44
            r0 = 6
            r9.<init>(r10, r5, r0)
            com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LJIIIIZZ(r4, r5, r6, r7, r8, r9)
            return
        L70:
            int r0 = r1.chapterType
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            goto L59
        L77:
            r4 = r2
            goto L47
        L79:
            r0 = -1
            r10.updateServerChapterDirectlyFail(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment.useRecommendChapterDirectly():void");
    }

    private final List<C19UR> getShowChapterContentData() {
        Aweme aweme;
        RecommendChapterInfo recommendChapterInfo;
        String str;
        RecommendChapterInfo recommendChapterInfo2;
        String str2;
        Aweme aweme2;
        RecommendChapterInfo recommendChapterInfo3;
        String str3;
        RecommendChapterInfo recommendChapterInfo4;
        String str4 = null;
        if (canShowDirectUseBtn()) {
            ArrayList arrayList = new ArrayList();
            Disposable disposable = ChapterUtil.LIZ;
            if (ChapterUtil.LJII(this.aweme) && (aweme2 = this.aweme) != null && (recommendChapterInfo3 = aweme2.recommendChapterInfo) != null && (str3 = recommendChapterInfo3.chapterAbstract) != null && str3.length() != 0) {
                C19UV c19uv = new C19UV();
                Aweme aweme3 = this.aweme;
                if (aweme3 != null && (recommendChapterInfo4 = aweme3.recommendChapterInfo) != null) {
                    str4 = recommendChapterInfo4.chapterAbstract;
                }
                c19uv.LIZJ = str4;
                c19uv.LIZ = aweme3;
                arrayList.add(c19uv);
            }
            List<C19UQ> list = this.recommendChapterList;
            if (list != null) {
                arrayList.addAll(list);
            }
            return arrayList;
        }
        Disposable disposable2 = ChapterUtil.LIZ;
        ChapterUtil.LIZLLL = false;
        ArrayList arrayList2 = new ArrayList();
        if (ChapterUtil.LJII(this.aweme)) {
            Aweme aweme4 = this.aweme;
            if (aweme4 != null && (str2 = aweme4.chapterAbstract) != null && str2.length() != 0) {
                C19UV c19uv2 = new C19UV();
                ChapterUtil.LIZLLL = true;
                Aweme aweme5 = this.aweme;
                if (aweme5 != null) {
                    str4 = aweme5.chapterAbstract;
                }
                c19uv2.LIZJ = str4;
                c19uv2.LIZ = aweme5;
                arrayList2.add(c19uv2);
            } else {
                C19UD c19ud = C19UD.LIZ;
                Aweme aweme6 = this.aweme;
                c19ud.getClass();
                if (C19UD.LJI(aweme6) && (aweme = this.aweme) != null && (recommendChapterInfo = aweme.recommendChapterInfo) != null && (str = recommendChapterInfo.chapterAbstract) != null && str.length() != 0) {
                    C19UV c19uv3 = new C19UV();
                    ChapterUtil.LIZLLL = true;
                    Aweme aweme7 = this.aweme;
                    if (aweme7 != null && (recommendChapterInfo2 = aweme7.recommendChapterInfo) != null) {
                        str4 = recommendChapterInfo2.chapterAbstract;
                    }
                    c19uv3.LIZJ = str4;
                    c19uv3.LIZ = aweme7;
                    arrayList2.add(c19uv3);
                }
            }
        }
        List<C19UQ> list2 = this.originChapterList;
        if (list2 != null) {
            arrayList2.addAll(list2);
        }
        return arrayList2;
    }

    private final void initBottomActionBar() {
        Context context;
        ViewGroup viewGroup;
        Disposable disposable = ChapterUtil.LIZ;
        if (!ChapterUtil.LJFF(this.aweme)) {
            if (ChapterCoCreatorCompatPadExp.LIZ()) {
                if (!((Boolean) ChapterAiRecommendExperimentV2.LIZJ.getValue()).booleanValue() || C2219761BnX.LIZ()) {
                    return;
                }
            } else if (!((Boolean) ChapterAiRecommendExperimentV2.LIZJ.getValue()).booleanValue()) {
                return;
            }
            C21588119Tw c21588119Tw = this.chapterListDialogParams;
            if ((c21588119Tw != null && !c21588119Tw.LIZIZ) || (context = getContext()) == null) {
                return;
            }
            C20288614Kb c20288614Kb = new C20288614Kb();
            c20288614Kb.LJIIIZ = "chapter_content_pg";
            c20288614Kb.LJIILIIL = CollectionsKt__CollectionsJVMKt.listOf(new BottomActionUserInfoModule());
            c20288614Kb.LJIILJJIL = CollectionsKt__CollectionsJVMKt.listOf(new BaseCommentPresenter(this) { // from class: X.19Ui
                public final C21589419Uj j;

                @Override // com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter
                public final InterfaceC20290214Kr LJJIJ() {
                    return this.j;
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [X.19Uj] */
                {
                    this.j = new InterfaceC20290214Kr() { // from class: X.19Uj
                        @Override // X.InterfaceC20290214Kr
                        public final boolean LIZJ(QModel qModel, C14C6 commentParam) {
                            Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                            return true;
                        }

                        @Override // X.InterfaceC20290214Kr
                        public final void LIZLLL(QModel qModel, C14C6 commentParam) {
                            Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                            ChapterListDialogFragment chapterListDialogFragment = this;
                            chapterListDialogFragment.chapterDialogDismissBean.LIZIZ = true;
                            chapterListDialogFragment.dismiss();
                        }

                        @Override // X.InterfaceC20290214Kr
                        public final void LIZ(QModel qModel, C14C6 commentParam, InterfaceC1056080dTn interfaceC1056080dTn) {
                            Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                        }

                        @Override // X.InterfaceC20290214Kr
                        public final void LIZIZ(QModel qModel, C14C6 commentParam, VideoCommentPageParam commentDialogParam) {
                            Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                            Intrinsics.checkNotNullParameter(commentDialogParam, "commentDialogParam");
                        }
                    };
                }
            });
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            if (c21620319cc.LIZIZ() == FeedFontMode.SCALE_115 || c21620319cc.LIZIZ() == FeedFontMode.SCALE_130) {
                DuxTextView.TextSpec textSpec = DuxTextView.TextSpec.P3S;
                Intrinsics.checkNotNullParameter(textSpec, "<set-?>");
                c20288614Kb.LJIIJ = textSpec;
                c20288614Kb.LJIIJJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            C21588919Ue c21588919Ue = new C21588919Ue(c20288614Kb);
            this.bottomActionBar = c21588919Ue;
            View view = getView();
            if (view != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.elg);
            } else {
                viewGroup = null;
            }
            VideoItemParams videoItemParams = this.videoItemParams;
            if (viewGroup != null) {
                QUIManager qUIManager = new QUIManager();
                BottomActionBarModule bottomActionBarModule = new BottomActionBarModule(c21588919Ue.LIZ);
                qUIManager.init(bottomActionBarModule, context);
                viewGroup.addView(qUIManager.rootView());
                qUIManager.bind(BottomActionBarModule.class, videoItemParams);
                c21588919Ue.LIZJ = bottomActionBarModule;
                c21588919Ue.LIZIZ = qUIManager;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0aVx] */
    private final void initBottomChapterAIAutoApplyAdd() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxRadio duxRadio;
        TextView textView;
        String string;
        if (getContext() != null && ChapterAIAutoApplyEnable.LIZ()) {
            C19UD.LIZ.getClass();
            if (ChapterAIAutoApplyEnable.LIZ() && C855730Xaq.LIZJ.LIZ(-1, "chapter_auto_apply") == 0 && this.bottomActionBar == null && canShowDirectUseBtn()) {
                View view = getView();
                String string2 = null;
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b4h);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                this.bottomAutoApplyContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view2 = getView();
                if (view2 != null) {
                    duxRadio = (DuxRadio) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.b4i);
                } else {
                    duxRadio = null;
                }
                this.bottomAutoApplyRadio = duxRadio;
                View view3 = getView();
                if (view3 != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.b4j);
                } else {
                    textView = null;
                }
                updateBottomConstraint();
                View view4 = this.bottomAutoApplyContainer;
                if (view4 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view4);
                }
                DuxRadio duxRadio2 = this.bottomAutoApplyRadio;
                if (duxRadio2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxRadio2, new ACListenerS16S0200000_2(duxRadio2, this, 498));
                }
                final Context context = getContext();
                Context context2 = getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.__res_0x7f11116e);
                } else {
                    string = null;
                }
                Context context3 = getContext();
                if (context3 != null) {
                    string2 = context3.getString(R.string.__res_0x7f11116f);
                }
                final ?? r6 = new Runnable() { // from class: X.0aVx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String eventType;
                        C19UD c19ud = C19UD.LIZ;
                        Context context4 = this.a.getContext();
                        ChapterListDialogFragment chapterListDialogFragment = this.a;
                        Aweme aweme = chapterListDialogFragment.aweme;
                        VideoItemParams videoItemParams = chapterListDialogFragment.videoItemParams;
                        if (videoItemParams != null) {
                            eventType = videoItemParams.getEventType();
                        } else {
                            eventType = null;
                        }
                        final ChapterListDialogFragment chapterListDialogFragment2 = this.a;
                        Runnable runnable = new Runnable() { // from class: X.0aVy
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                View view5;
                                C19UD.LIZ.getClass();
                                if (C19UD.LIZ() && (view5 = chapterListDialogFragment2.bottomAutoApplyContainer) != null) {
                                    ViewExtensionsKt.makeGone(view5);
                                }
                            }
                        };
                        c19ud.getClass();
                        C19UD.LJIIIIZZ(context4, aweme, eventType, true, runnable);
                    }
                };
                if (textView != null && context != null && string != null && string2 != null) {
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
                    int length = string2.length() + iIndexOf$default;
                    SpannableString spannableString = new SpannableString(string);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198)), 0, iIndexOf$default, 33);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0Lu3
                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View view5) {
                            Intrinsics.checkNotNullParameter(view5, "view");
                            Runnable runnable = r6;
                            if (runnable != null) {
                                runnable.run();
                            }
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            super.updateDrawState(ds);
                            ds.setUnderlineText(false);
                            ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f2));
                        }
                    }, iIndexOf$default, length, 33);
                    textView.setText(spannableString);
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                    textView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, android.R.color.transparent));
                }
            }
        }
    }

    private final void initChapterContent() {
        ALambdaS928S0100000_44 aLambdaS928S0100000_44;
        String str;
        String eventType;
        String searchParams;
        String str2;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        Function1<? super Integer, Unit> function1;
        int i;
        if (!this.chapterHeightSetByOutSide) {
            aLambdaS928S0100000_44 = new ALambdaS928S0100000_44(this, 102);
        } else {
            aLambdaS928S0100000_44 = null;
        }
        C21588119Tw c21588119Tw = this.chapterListDialogParams;
        boolean z = false;
        if (c21588119Tw != null && c21588119Tw.LJFF == 1) {
            str = "rec_page_sec_panel";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            if (c21588119Tw != null && c21588119Tw.LJFF == 1) {
                eventType = "recommend_page";
            } else {
                eventType = videoItemParams.getEventType();
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Aweme aweme = videoItemParams.getAweme();
            FeedParam feedParamLJJ = videoItemParams.LJJ();
            if (feedParamLJJ != null) {
                searchParams = feedParamLJJ.getSearchParams();
            } else {
                searchParams = null;
            }
            Disposable disposable = ChapterUtil.LIZ;
            boolean zLJII = ChapterUtil.LJII(this.aweme);
            Context realContext = getRealContext();
            C21588119Tw c21588119Tw2 = this.chapterListDialogParams;
            if (c21588119Tw2 != null) {
                str2 = c21588119Tw2.LJII;
            } else {
                str2 = null;
            }
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null) {
                interfaceC2238708j8 = videoItemParams2.mOnInternalEventListener;
            } else {
                interfaceC2238708j8 = null;
            }
            ChapterListFragment chapterListFragmentLIZ = C19V3.LIZ(aweme, new C21590619Uv(1, eventType, searchParams, zLJII, str, realContext, str2, interfaceC2238708j8, 384), getShowChapterContentData(), new C1679790thm(this.videoItemParams), aLambdaS928S0100000_44);
            this.chapterListFragment = chapterListFragmentLIZ;
            if (this.chapterHeightSetByOutSide) {
                if (getMaxPanelHeight() / this.finalHeight < 0.6d) {
                    i = 4;
                } else {
                    i = 5;
                }
                chapterListFragmentLIZ.q = i;
            }
            C21588119Tw c21588119Tw3 = this.chapterListDialogParams;
            if (c21588119Tw3 != null) {
                z = c21588119Tw3.LJI;
            }
            chapterListFragmentLIZ.r = z;
            if (c21588119Tw3 != null) {
                function1 = c21588119Tw3.LIZLLL;
            } else {
                function1 = null;
            }
            chapterListFragmentLIZ.s = function1;
            fragmentTransactionBeginTransaction.replace(R.id.iwj, chapterListFragmentLIZ);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private final void initDeleteChaptersBtn() throws Resources.NotFoundException {
        List<ChapterInfo> moreChapterList;
        if (!ChapterDeleteBtnExperiment.LIZ()) {
            DuxButton duxButton = this.btnDeleteChapters;
            if (duxButton != null) {
                duxButton.setVisibility(8);
                return;
            }
            return;
        }
        Aweme aweme = this.aweme;
        DuxButton duxButton2 = null;
        if (aweme != null && (moreChapterList = aweme.getMoreChapterList()) != null && !moreChapterList.isEmpty()) {
            DuxButton duxButton3 = this.btnDeleteChapters;
            if (duxButton3 != null && duxButton3.getVisibility() == 0) {
                return;
            }
            DuxButton duxButton4 = this.btnGoEdit;
            if (duxButton4 != null) {
                duxButton4.setIcon(null);
            }
            DuxButton duxButton5 = this.btnGoEdit;
            if (duxButton5 != null) {
                duxButton5.LIZ(R.style.__res_0x7f120379);
            }
            DuxButton duxButton6 = this.btnGoEdit;
            if (duxButton6 != null) {
                ViewExKt.updateLayout(duxButton6, 0, -100);
            }
            if (this.btnDeleteChapters == null) {
                View view = getView();
                if (view != null) {
                    duxButton2 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cg7);
                }
                this.btnDeleteChapters = duxButton2;
                if (duxButton2 != null) {
                    Set<String> set = C21590019Up.LIZ;
                    if (C21590019Up.LIZJ(this.aweme)) {
                        duxButton2.setAlpha(0.4f);
                    }
                }
                DuxButton duxButton7 = this.btnDeleteChapters;
                if (duxButton7 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton7, new ACListenerS35S0200000_22(duxButton7, this, 19));
                }
            }
            DuxButton duxButton8 = this.btnDeleteChapters;
            if (duxButton8 != null) {
                duxButton8.setVisibility(0);
                return;
            }
            return;
        }
        DuxButton duxButton9 = this.btnDeleteChapters;
        if (duxButton9 != null) {
            duxButton9.setVisibility(8);
        }
    }

    private final void initErrorView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Context context;
        Resources resources;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        List<C19UQ> list;
        Aweme aweme;
        RecommendChapterInfo recommendChapterInfo;
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.drz);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        Disposable disposable = ChapterUtil.LIZ;
        if (ChapterUtil.LJFF(this.aweme) && (((list = this.originChapterList) == null || list.isEmpty()) && (aweme = this.aweme) != null && (recommendChapterInfo = aweme.recommendChapterInfo) != null && recommendChapterInfo.generationStatus == 2)) {
            updateDialogShowStatus(GeckoXAdapter.INVALID_BUCKET_ID);
            DuxTextView duxTextView = this.tvHeaderTitle;
            if (duxTextView != null) {
                duxTextView.setText(getResources().getText(R.string.__res_0x7f1119f3));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 2058));
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cju)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, 499));
        }
        C19UD c19ud = C19UD.LIZ;
        Aweme aweme2 = this.aweme;
        c19ud.getClass();
        if (C19UD.LJIIIZ(aweme2) && (context = getContext()) != null && context.getResources() != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            Context context2 = getContext();
            if (context2 != null) {
                resources = context2.getResources();
            } else {
                resources = null;
            }
            Intrinsics.checkNotNull(resources);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ResourcesCompat.getDrawable(resources, R.color.__res_0x7f060529, null));
        }
    }

    private final void initForRecommendChapterPanel() {
        DuxImageView duxImageView;
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        View view;
        View viewLIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewLIZLLL2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DuxImageView duxImageView2 = this.ivClose;
        if (duxImageView2 != null) {
            duxImageView2.setVisibility(8);
        }
        BasicPanelHeader panelHeader = getPanelHeader();
        if (panelHeader != null && (viewLIZLLL2 = panelHeader.LIZLLL()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL2, R.id.j70)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        BasicPanelHeader panelHeader2 = getPanelHeader();
        if (panelHeader2 != null && (viewLIZLLL = panelHeader2.LIZLLL()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL, R.id.j70)) != null) {
            ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.eoj);
        } else {
            duxImageView = null;
        }
        DuxTextView duxTextView = this.tvHeaderTitle;
        if (duxTextView != null) {
            layoutParams = duxTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                layoutParams2.removeRule(20);
                layoutParams2.addRule(17, R.id.eoj);
            }
        } else {
            layoutParams2 = null;
        }
        DuxTextView duxTextView2 = this.tvHeaderTitle;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams2);
        }
        DuxTextView duxTextView3 = this.tvHeaderTitle;
        if (duxTextView3 != null) {
            ViewExKt.LIZIZ(0, duxTextView3);
        }
        DuxTextView duxTextView4 = this.tvHeaderTitle;
        if (duxTextView4 != null) {
            parent = duxTextView4.getParent();
        }
        if ((parent instanceof RelativeLayout) && (view = (View) parent) != null) {
            ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
        }
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, LivePhotoEditExperiments.DEFAULT));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initOuterSeekBarSwitch() {
        /*
            r6 = this;
            io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.aweme
            boolean r0 = com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LJII(r0)
            r2 = 2131370793(0x7f0a2329, float:1.8361603E38)
            r1 = 2131370794(0x7f0a232a, float:1.8361605E38)
            r5 = 0
            if (r0 == 0) goto L5c
            android.view.View r0 = r6.getView()
            if (r0 == 0) goto L20
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            if (r0 == 0) goto L20
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
        L20:
            android.view.View r0 = r6.getView()
            if (r0 == 0) goto L76
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r1)
        L2a:
            r6.chapterOuterContainer = r0
            int r0 = X.C1672480tVz.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.aweme
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.getEventType()
        L38:
            boolean r0 = X.C1672480tVz.LIZ(r1, r0)
            r1 = 8
            if (r0 == 0) goto Ld9
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.aweme
            boolean r0 = com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LJFF(r0)
            if (r0 != 0) goto Ld9
            X.19Tw r0 = r6.chapterListDialogParams
            r2 = 1
            r4 = 0
            if (r0 == 0) goto L78
            boolean r0 = r0.LIZJ
            if (r0 != 0) goto L78
            android.view.View r0 = r6.chapterOuterContainer
            if (r0 == 0) goto L59
            r0.setVisibility(r1)
        L59:
            return
        L5a:
            r0 = r5
            goto L38
        L5c:
            android.view.View r0 = r6.getView()
            if (r0 == 0) goto L6b
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r1)
            if (r0 == 0) goto L6b
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
        L6b:
            android.view.View r0 = r6.getView()
            if (r0 == 0) goto L76
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            goto L2a
        L76:
            r0 = r5
            goto L2a
        L78:
            android.view.View r0 = r6.chapterOuterContainer
            if (r0 == 0) goto L7f
            r0.setVisibility(r4)
        L7f:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.aweme
            boolean r0 = com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LJII(r0)
            if (r0 == 0) goto Lc7
            android.view.View r1 = r6.getView()
            if (r1 == 0) goto Ld7
            r0 = 2131370796(0x7f0a232c, float:1.8361609E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.dux.duxswitch.DuxSwitch r3 = (com.bytedance.dux.duxswitch.DuxSwitch) r3
        L96:
            if (r3 == 0) goto Lac
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.aweme
            boolean r0 = X.C1672480tVz.LIZIZ(r0)
            r3.setChecked(r0)
            r3.setClickable(r2)
            X.19UO r0 = new X.19UO
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(r3, r0)
        Lac:
            X.19Tv r2 = X.C21588019Tv.LIZ
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.videoItemParams
            if (r0 == 0) goto Lb6
            java.lang.String r5 = r0.getEventType()
        Lb6:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.aweme
            if (r3 == 0) goto Lc5
            boolean r0 = r3.isChecked()
        Lbe:
            r2.getClass()
            X.C21588019Tv.LJIILLIIL(r1, r5, r0, r4)
            return
        Lc5:
            r0 = 0
            goto Lbe
        Lc7:
            android.view.View r1 = r6.getView()
            if (r1 == 0) goto Ld7
            r0 = 2131370795(0x7f0a232b, float:1.8361607E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.dux.duxswitch.DuxSwitch r3 = (com.bytedance.dux.duxswitch.DuxSwitch) r3
            goto L96
        Ld7:
            r3 = r5
            goto Lac
        Ld9:
            android.view.View r0 = r6.chapterOuterContainer
            if (r0 == 0) goto Le0
            r0.setVisibility(r1)
        Le0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment.initOuterSeekBarSwitch():void");
    }

    private final void reportDialogShowEvent() {
        String eventType;
        String eventType2;
        int size;
        boolean zHK;
        boolean zZH;
        List<ChapterInfo> moreChapterList;
        String str;
        String eventType3;
        String str2 = "";
        String aid = null;
        if (Intrinsics.areEqual(this.dialogShowStatus, "0")) {
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null) {
                eventType3 = videoItemParams.getEventType();
            } else {
                eventType3 = null;
            }
            Aweme aweme = this.aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            String chapterType = getChapterType();
            c21588019Tv.getClass();
            Intrinsics.checkNotNullParameter(chapterType, "chapterType");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (eventType3 == null) {
                eventType3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType3);
            if (aid != null) {
                str2 = aid;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str2);
            eventMapBuilderNewBuilder.appendParam("chapter_type", chapterType);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_ai_add_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterAIDialogShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            return;
        }
        if (Intrinsics.areEqual(this.dialogShowStatus, "3")) {
            C21588019Tv c21588019Tv2 = C21588019Tv.LIZ;
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null) {
                eventType2 = videoItemParams2.getEventType();
            } else {
                eventType2 = null;
            }
            Aweme aweme2 = this.aweme;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            C21588119Tw c21588119Tw = this.chapterListDialogParams;
            if (c21588119Tw != null && (str = c21588119Tw.LJII) != null) {
                str2 = str;
            }
            Aweme aweme3 = this.aweme;
            if (aweme3 != null && (moreChapterList = aweme3.getMoreChapterList()) != null) {
                size = ((ArrayList) C400320Fg3.LIZ(moreChapterList)).size();
            } else {
                size = 0;
            }
            InterfaceC21589019Uf interfaceC21589019Uf = this.chapterListFragment;
            if (interfaceC21589019Uf != null) {
                zHK = interfaceC21589019Uf.hK();
            } else {
                zHK = false;
            }
            InterfaceC21589019Uf interfaceC21589019Uf2 = this.chapterListFragment;
            if (interfaceC21589019Uf2 != null) {
                zZH = interfaceC21589019Uf2.zH();
            } else {
                zZH = false;
            }
            int i = this.currentHeightType;
            Aweme aweme4 = this.aweme;
            c21588019Tv2.getClass();
            C21588019Tv.LJIIIIZZ(eventType2, aid, "3", str2, size, zHK, zZH, i, aweme4);
            return;
        }
        if (!Intrinsics.areEqual(this.dialogShowStatus, GeckoXAdapter.INVALID_BUCKET_ID)) {
            return;
        }
        C21588019Tv c21588019Tv3 = C21588019Tv.LIZ;
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme5 = this.aweme;
        if (aweme5 != null) {
            aid = aweme5.getAid();
        }
        c21588019Tv3.getClass();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder2.appendParam("enter_from", eventType);
        if (aid != null) {
            str2 = aid;
        }
        eventMapBuilderNewBuilder2.appendParam("group_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_ai_generate_fail_page_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterErrorShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    private final void updateBottomConstraint() {
        View view;
        if ((getView() instanceof ConstraintLayout) && this.bottomAutoApplyContainer != null && (view = this.chapterBottomBar) != null) {
            float f = 8;
            view.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ConstraintSet constraintSet = new ConstraintSet();
            View view2 = getView();
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintSet.clone((ConstraintLayout) view2);
            View view3 = this.chapterBottomBar;
            Intrinsics.checkNotNull(view3);
            constraintSet.clear(view3.getId(), 4);
            View view4 = this.chapterBottomBar;
            Intrinsics.checkNotNull(view4);
            int id = view4.getId();
            View view5 = this.bottomAutoApplyContainer;
            Intrinsics.checkNotNull(view5);
            constraintSet.connect(id, 4, view5.getId(), 3);
            View view6 = getView();
            Intrinsics.checkNotNull(view6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintSet.applyTo((ConstraintLayout) view6);
        }
    }

    private final void updateDialogBackground() {
        BottomSheetDialog bottomSheetDialog;
        FrameLayout bottomSheet;
        if (getContext() == null) {
            return;
        }
        C19UD c19ud = C19UD.LIZ;
        Aweme aweme = this.aweme;
        c19ud.getClass();
        if (C19UD.LJIIIZ(aweme)) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float f = 20;
            gradientDrawable.setCornerRadii(new float[]{MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f, 0.0f, 0.0f, 0.0f});
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f060529));
            Dialog dialog = getDialog();
            if ((dialog instanceof DuxBasePanelDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null && (bottomSheet = bottomSheetDialog.getBottomSheet()) != null) {
                bottomSheet.setBackground(gradientDrawable);
            }
        }
    }

    private final void initBottomBar() throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxButton duxButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Resources resources;
        DuxButton duxButton2;
        DuxButton duxButton3;
        float f;
        View view = getView();
        Drawable drawable = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dc5);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.chapterBottomBar = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = getView();
        if (view2 != null) {
            duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cil);
        } else {
            duxButton = null;
        }
        this.btnGoEdit = duxButton;
        View view3 = getView();
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.chb);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.btnDirectUse = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DuxButton duxButton4 = this.btnGoEdit;
        if (duxButton4 != null) {
            if (!isChapterReviewing(this.aweme) && !isCreateTooLong(this.aweme)) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            duxButton4.setAlpha(f);
        }
        Disposable disposable = ChapterUtil.LIZ;
        if (ChapterUtil.LJFF(this.aweme)) {
            View view4 = this.chapterBottomBar;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            DuxButton duxButton5 = this.btnGoEdit;
            if (duxButton5 != null) {
                duxButton5.setVisibility(0);
            }
            Set<String> set = C21590019Up.LIZ;
            if (C21590019Up.LIZJ(this.aweme) && (duxButton3 = this.btnGoEdit) != null) {
                duxButton3.setAlpha(0.3f);
            }
            DuxButton duxButton6 = this.btnGoEdit;
            if (duxButton6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton6, new ACListenerS35S0200000_22(duxButton6, this, 15));
            }
            if (canShowDirectUseBtn()) {
                updateDialogShowStatus("0");
                View view5 = this.btnDirectUse;
                if (view5 != null) {
                    view5.setVisibility(0);
                }
                DuxButton duxButton7 = this.btnGoEdit;
                if (duxButton7 != null) {
                    ViewExKt.updateLayout(duxButton7, 0, -100);
                }
                DuxButton duxButton8 = this.btnGoEdit;
                if (duxButton8 != null) {
                    duxButton8.setIcon(null);
                }
                View view6 = this.btnDirectUse;
                if (view6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS35S0200000_22(view6, this, 16));
                    return;
                }
                return;
            }
            View view7 = this.btnDirectUse;
            if (view7 != null) {
                view7.setVisibility(8);
            }
            initDeleteChaptersBtn();
            initChapterHeaderLabel();
            if (ChapterDeleteBtnExperiment.LIZ() && (duxButton2 = this.btnDeleteChapters) != null && duxButton2.getVisibility() == 0) {
                return;
            }
            DuxButton duxButton9 = this.btnGoEdit;
            if (duxButton9 != null) {
                ViewExKt.updateLayout(duxButton9, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 175, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -100);
            }
            DuxButton duxButton10 = this.btnGoEdit;
            if (duxButton10 == null) {
                return;
            }
            Context context = getContext();
            if (context != null && (resources = context.getResources()) != null) {
                drawable = resources.getDrawable(R.drawable.__res_0x7f082dec);
            }
            duxButton10.setIcon(drawable);
            return;
        }
        View view8 = this.chapterBottomBar;
        if (view8 == null) {
            return;
        }
        view8.setVisibility(8);
    }

    private final void initChapterHeaderLabel() {
        String from;
        String from2;
        FeedParam feedParamLJJ;
        Aweme aweme;
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        DuxTextView duxTextView = this.tvChapterHeaderLabel;
        if (duxTextView != null) {
            ViewExtensionsKt.makeGone(duxTextView);
        }
        Disposable disposable = ChapterUtil.LIZ;
        String string = null;
        if (ChapterUtil.LJFF(this.aweme) && isChapterReviewRejected(this.aweme)) {
            DuxTextView duxTextView2 = this.tvChapterHeaderLabel;
            if (duxTextView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView2);
            }
            DuxTextView duxTextView3 = this.tvChapterHeaderLabel;
            if (duxTextView3 != null) {
                duxTextView3.setTag("review_rejected");
            }
            DuxTextView duxTextView4 = this.tvChapterHeaderLabel;
            if (duxTextView4 != null) {
                Context context = getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f1111a5);
                }
                duxTextView4.setText(string);
                return;
            }
            return;
        }
        if (ChapterUtil.LJFF(this.aweme)) {
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (feedParamLJJ3 = videoItemParams2.LJJ()) != null) {
                from = feedParamLJJ3.getFrom();
            } else {
                from = null;
            }
            if (!Intrinsics.areEqual(from, "from_profile_self") || (videoItemParams = this.videoItemParams) == null || (feedParamLJJ2 = videoItemParams.LJJ()) == null || feedParamLJJ2.getVideoType() != 0) {
                VideoItemParams videoItemParams3 = this.videoItemParams;
                if (videoItemParams3 != null && (feedParamLJJ = videoItemParams3.LJJ()) != null) {
                    from2 = feedParamLJJ.getFrom();
                } else {
                    from2 = null;
                }
                if (!Intrinsics.areEqual(from2, "jx_content_management")) {
                    return;
                }
            }
            C19UD.LIZ.getClass();
            if (C19UD.LIZJ() && (aweme = this.aweme) != null && aweme.recommendChapterApplyStatus == 1) {
                DuxTextView duxTextView5 = this.tvChapterHeaderLabel;
                if (duxTextView5 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView5);
                }
                DuxTextView duxTextView6 = this.tvChapterHeaderLabel;
                if (duxTextView6 != null) {
                    duxTextView6.setTag("auto_apply");
                }
                DuxTextView duxTextView7 = this.tvChapterHeaderLabel;
                if (duxTextView7 != null) {
                    Context context2 = getContext();
                    if (context2 != null) {
                        string = context2.getString(R.string.__res_0x7f111171);
                    }
                    duxTextView7.setText(string);
                }
                DuxTextView duxTextView8 = this.tvChapterHeaderLabel;
                if (duxTextView8 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView8, new ACListenerS35S0200000_22(duxTextView8, this, 17));
                    return;
                }
                return;
            }
            if (C19UD.LJI(this.aweme)) {
                DuxTextView duxTextView9 = this.tvChapterHeaderLabel;
                if (duxTextView9 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView9);
                }
                DuxTextView duxTextView10 = this.tvChapterHeaderLabel;
                if (duxTextView10 != null) {
                    duxTextView10.setTag("show_directly");
                }
                DuxTextView duxTextView11 = this.tvChapterHeaderLabel;
                if (duxTextView11 != null) {
                    Context context3 = getContext();
                    if (context3 != null) {
                        string = context3.getString(R.string.__res_0x7f11117a);
                    }
                    duxTextView11.setText(string);
                }
                DuxTextView duxTextView12 = this.tvChapterHeaderLabel;
                if (duxTextView12 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView12, new ACListenerS35S0200000_22(duxTextView12, this, 18));
                }
            }
        }
    }

    private final void initHeader() throws Resources.NotFoundException {
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        DuxImageView duxImageView;
        String eventType;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String eventType2;
        DuxTextView duxTextView4;
        FeedParam feedParamLJJ;
        View viewLIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DuxTextView duxTextView5;
        View view = getView();
        String aid = null;
        if (view != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.erj);
        } else {
            duxTextView = null;
        }
        this.tvHeaderTitle = duxTextView;
        View view2 = getView();
        if (view2 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.erh);
        } else {
            duxTextView2 = null;
        }
        this.tvChapterHeaderLabel = duxTextView2;
        if (C21620319cc.LIZIZ.LIZIZ() == FeedFontMode.SCALE_130 && (duxTextView5 = this.tvHeaderTitle) != null) {
            duxTextView5.setTextSize(1, 20.0f);
        }
        View view3 = getView();
        if (view3 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.erk);
        } else {
            duxTextView3 = null;
        }
        this.tvHeaderAIGenerated = duxTextView3;
        View view4 = getView();
        if (view4 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.eok);
        } else {
            duxImageView = null;
        }
        this.ivClose = duxImageView;
        BasicPanelHeader panelHeader = getPanelHeader();
        if (panelHeader != null && (viewLIZLLL = panelHeader.LIZLLL()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL, R.id.j70)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        C21588119Tw c21588119Tw = this.chapterListDialogParams;
        if (c21588119Tw != null && c21588119Tw.LJFF == 1) {
            initForRecommendChapterPanel();
        }
        Disposable disposable = ChapterUtil.LIZ;
        if (ChapterUtil.LJII(this.aweme)) {
            DuxTextView duxTextView6 = this.tvHeaderTitle;
            if (duxTextView6 != null) {
                duxTextView6.setText(getResources().getString(R.string.__res_0x7f1119f3));
            }
        } else {
            String string = getResources().getString(R.string.__res_0x7f1119f5, String.valueOf(getChapterSize()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DuxTextView duxTextView7 = this.tvHeaderTitle;
            if (duxTextView7 != null) {
                duxTextView7.setText(string);
            }
        }
        Aweme aweme = this.aweme;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        if (aweme != null && aweme.chapterGenType == 1 && C1IUN.LIZJ.d(eventType) && (duxTextView4 = this.tvHeaderAIGenerated) != null) {
            duxTextView4.setVisibility(0);
        }
        DuxImageView duxImageView2 = this.ivClose;
        if (duxImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS35S0200000_22(duxImageView2, this, 20));
        }
        View view5 = getView();
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.dry);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.clRecommendChapter = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (canShowRecommendChapterEnter()) {
            View view6 = this.clRecommendChapter;
            if (view6 != null) {
                view6.setVisibility(0);
            }
            View view7 = this.clRecommendChapter;
            if (view7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS35S0200000_22(view7, this, 21));
            }
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null) {
                eventType2 = videoItemParams2.getEventType();
            } else {
                eventType2 = null;
            }
            Aweme aweme2 = this.aweme;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            c21588019Tv.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (eventType2 == null) {
                eventType2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType2);
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_suggestion_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterAiRecommendEnterShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            return;
        }
        View view8 = this.clRecommendChapter;
        if (view8 == null) {
            return;
        }
        view8.setVisibility(8);
    }

    public final void updateChapterView() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        String eventType;
        Resources resources;
        DuxButton duxButton;
        float f;
        InterfaceC21589019Uf interfaceC21589019Uf;
        Aweme aweme;
        String str;
        String str2;
        this.originChapterList = getOriginChapterData();
        int pageType = 0;
        if (C1044620dBJ.LJJJJJ(this)) {
            ActivityResultCaller activityResultCallerFindFragmentById = getChildFragmentManager().findFragmentById(R.id.iwj);
            Drawable drawable = null;
            if ((activityResultCallerFindFragmentById instanceof InterfaceC21589019Uf) && (interfaceC21589019Uf = (InterfaceC21589019Uf) activityResultCallerFindFragmentById) != null) {
                ArrayList arrayList = new ArrayList();
                Disposable disposable = ChapterUtil.LIZ;
                if (ChapterUtil.LJII(this.aweme) && (aweme = this.aweme) != null && (str = aweme.chapterAbstract) != null && str.length() != 0) {
                    C19UV c19uv = new C19UV();
                    Aweme aweme2 = this.aweme;
                    if (aweme2 != null) {
                        str2 = aweme2.chapterAbstract;
                    } else {
                        str2 = null;
                    }
                    c19uv.LIZJ = str2;
                    c19uv.LIZ = aweme2;
                    arrayList.add(c19uv);
                }
                List<C19UQ> list = this.originChapterList;
                if (list != null) {
                    arrayList.addAll(list);
                }
                interfaceC21589019Uf.hQ(arrayList);
            }
            View view = this.btnDirectUse;
            if (view != null) {
                view.setVisibility(8);
            }
            initDeleteChaptersBtn();
            DuxButton duxButton2 = this.btnGoEdit;
            if (duxButton2 != null) {
                if (!isChapterReviewing(this.aweme) && !isCreateTooLong(this.aweme)) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                duxButton2.setAlpha(f);
            }
            if (!ChapterDeleteBtnExperiment.LIZ() || (duxButton = this.btnDeleteChapters) == null || duxButton.getVisibility() != 0) {
                DuxButton duxButton3 = this.btnGoEdit;
                if (duxButton3 != null) {
                    ViewExKt.updateLayout(duxButton3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 175, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -100);
                }
                DuxButton duxButton4 = this.btnGoEdit;
                if (duxButton4 != null) {
                    Context context = getContext();
                    if (context != null && (resources = context.getResources()) != null) {
                        drawable = resources.getDrawable(R.drawable.__res_0x7f082dec);
                    }
                    duxButton4.setIcon(drawable);
                }
            }
            View view2 = this.clRecommendChapter;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            hideHeaderLabel();
        }
        Aweme aweme3 = this.aweme;
        if (aweme3 != null) {
            aweme3.isChapterInfoChanged = true;
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                VideoItemParams videoItemParams2 = this.videoItemParams;
                if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
                    eventType = "";
                }
                VideoItemParams videoItemParams3 = this.videoItemParams;
                if (videoItemParams3 != null) {
                    pageType = videoItemParams3.getPageType();
                }
                EventBusWrapper.post(new C1681480tkV(pageType, aweme3, feedPlayerContext.LIZIZ, eventType));
            }
        }
    }

    public final void setCurrentHeightType(int i) {
        this.currentHeightType = i;
    }

    private final boolean isChapterReviewRejected(Aweme aweme) {
        if (aweme != null && aweme.chapterReviewStatus == 3) {
            return true;
        }
        return false;
    }

    public final boolean isChapterReviewing(Aweme aweme) {
        if (aweme != null && aweme.chapterReviewStatus == 1) {
            return true;
        }
        return false;
    }

    public final void setVideoItemParams(VideoItemParams videoItemParams) {
        Aweme aweme;
        this.videoItemParams = videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        this.aweme = aweme;
    }

    private final void enableDragClose(boolean z) {
        BottomSheetDialog bottomSheetDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null) {
            bottomSheetDialog.getBehavior().f7510m = z;
        }
    }

    private final String getChapterSource(Aweme aweme) {
        RecommendChapterInfo recommendChapterInfo = aweme.recommendChapterInfo;
        if (recommendChapterInfo != null) {
            if (recommendChapterInfo.chapterRecommendSource == 1 && recommendChapterInfo.generationStatus == 1) {
                return ProfileManager.VERSION;
            }
            if (recommendChapterInfo.chapterRecommendSource == 2 && recommendChapterInfo.generationStatus == 1) {
                return "2";
            }
            return "";
        }
        return "";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        setInterceptDialogCancelCallback(new ALambdaS853S0100000_22(this, 667));
        if (ChapterCoCreatorCompatPadExp.LIZ() && C2219761BnX.LIZ()) {
            setLocation(Location.CORNER);
        }
        return super.onCreateDialog(bundle);
    }

    public final void updateDialogShowStatus(String str) {
        this.dialogShowStatus = str;
        InterfaceC21589019Uf interfaceC21589019Uf = this.chapterListFragment;
        if (interfaceC21589019Uf != null) {
            interfaceC21589019Uf.OJ(str);
        }
        enableDragClose(!Intrinsics.areEqual(this.dialogShowStatus, "0"));
    }

    public final boolean isCreateTooLong(Aweme aweme) {
        long createTime;
        if (aweme != null) {
            createTime = aweme.getCreateTime();
        } else {
            createTime = 0;
        }
        if (getDaysGap(createTime, System.currentTimeMillis() / 1000) > 30) {
            Lazy lazy = CreateLongEditChapterEnable.LIZ;
            if (!((Boolean) CreateLongEditChapterEnable.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        DialogShowingManager dialogShowingManager;
        Function1<? super C1075280dyl, Unit> function1;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C21588119Tw c21588119Tw = this.chapterListDialogParams;
        if (c21588119Tw != null && (function1 = c21588119Tw.LJIIIIZZ) != null) {
            function1.invoke(this.chapterDialogDismissBean);
        }
        if (FollowUpPlaybackSequenceExperiment.LIZIZ() && (dialogShowingManager = getDialogShowingManager()) != null) {
            dialogShowingManager.setChapterPanelShowing(false);
        }
    }

    public final void doVideoScalingAnim(float f) {
        Function2<? super Integer, ? super Integer, Unit> function2;
        if (ChapterCoCreatorCompatPadExp.LIZ() && C2219761BnX.LIZ()) {
            return;
        }
        if (ChapterPanelPresentOptExperiment.LIZ() && this.currentHeightType == 1) {
            C21588119Tw c21588119Tw = this.chapterListDialogParams;
            if (c21588119Tw != null && (function2 = c21588119Tw.LJ) != null) {
                function2.invoke(Integer.valueOf((int) f), Integer.valueOf(getMaxPanelHeight()));
                return;
            }
            return;
        }
        if (GeneralVideoScalingSettings.LIZ()) {
            InterfaceC1058130dX6 interfaceC1058130dX6 = this.onPanelHeightChangeListener;
            if (interfaceC1058130dX6 != null) {
                C21588719Uc c21588719Uc = this.videoScalingConfig;
                c21588719Uc.LIZ = f;
                c21588719Uc.LIZIZ = getMaxPanelHeight();
                interfaceC1058130dX6.LIZ(C21588619Ub.LIZ(this.videoScalingConfig));
                return;
            }
            return;
        }
        OnShowHeightChangeListener onShowHeightChangeListener = this.onShowHeightChangeListener;
        if (onShowHeightChangeListener == null) {
            return;
        }
        onShowHeightChangeListener.onShowHeightChange(f, getMaxPanelHeight());
    }

    public final void resizeDialogHeight(int i) {
        BottomSheetDialog bottomSheetDialog;
        BottomSheetBehavior<FrameLayout> behavior;
        ViewGroup.LayoutParams layoutParams;
        BottomSheetDialog bottomSheetDialog2;
        BottomSheetBehavior<FrameLayout> behavior2;
        ViewGroup.LayoutParams layoutParams2;
        if (i != 2) {
            if (i == 3) {
                View view = getView();
                if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
                    layoutParams2.height = C23573095k.LIZLLL(290);
                }
                setMaxPanelHeight(C23573095k.LIZLLL(290));
                Dialog dialog = getDialog();
                if ((dialog instanceof DuxBasePanelDialog) && (bottomSheetDialog2 = (BottomSheetDialog) dialog) != null && (behavior2 = bottomSheetDialog2.getBehavior()) != null) {
                    behavior2.c = C23573095k.LIZLLL(290);
                    return;
                }
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
            layoutParams.height = (int) (this.finalHeight * 0.6d);
        }
        setMaxPanelHeight((int) (this.finalHeight * 0.6d));
        Dialog dialog2 = getDialog();
        if (!(dialog2 instanceof DuxBasePanelDialog) || (bottomSheetDialog = (BottomSheetDialog) dialog2) == null || (behavior = bottomSheetDialog.getBehavior()) == null) {
            return;
        }
        behavior.c = (int) (this.finalHeight * 0.6d);
    }

    public final void updateServerChapterDirectlyFail(int i) {
        String aid;
        SettingsManager settingsManager = SettingsManager.getInstance();
        boolean booleanValue = true;
        if (settingsManager != null) {
            booleanValue = settingsManager.getBooleanValue("chapter_custom_error_toast", true);
        }
        if (booleanValue && i == 2) {
            Aweme aweme = this.aweme;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (C2039407s5.LIZIZ(aid) >= 2) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), getResources().getString(R.string.__res_0x7f1111f0));
            } else {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), getResources().getString(R.string.__res_0x7f1111ef));
            }
            Aweme aweme2 = this.aweme;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            C2039407s5.LIZ(aid2);
            return;
        }
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), getResources().getString(R.string.__res_0x7f1111ef));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r0 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r5 = r0.recommendChapterList;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
    
        if (r0 != null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gotoEditChapter(final boolean r13) {
        /*
            r12 = this;
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r12.videoItemParams
            if (r0 == 0) goto L77
            X.0tB6 r0 = r0.mFeedContext
            if (r0 == 0) goto L77
            android.app.Activity r3 = r0.getActivityP()
            if (r3 == 0) goto L77
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r12.aweme
            if (r2 == 0) goto L77
            com.ss.android.ugc.aweme.services.IExternalService$Companion r4 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r1 = 0
            r0 = 1
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r4, r1, r0, r1)
            com.ss.android.ugc.aweme.services.video.IAVPublishService r1 = r0.publishService()
            java.lang.String r0 = r12.dialogShowStatus
            java.lang.String r4 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L7a
            com.ss.ugc.aweme.RecommendChapterInfo r0 = r2.recommendChapterInfo
            if (r0 == 0) goto L30
        L2c:
            java.util.List<com.ss.ugc.aweme.ChapterInfo> r5 = r0.recommendChapterList
        L2e:
            if (r5 != 0) goto L35
        L30:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L35:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r12.videoItemParams
            java.lang.String r8 = ""
            if (r0 == 0) goto L41
            java.lang.String r7 = r0.getEventType()
            if (r7 != 0) goto L42
        L41:
            r7 = r8
        L42:
            java.lang.String r0 = r2.chapterAbstract
            if (r0 != 0) goto L78
            com.ss.ugc.aweme.RecommendChapterInfo r0 = r2.recommendChapterInfo
            if (r0 == 0) goto L4e
            java.lang.String r0 = r0.chapterAbstract
            if (r0 != 0) goto L78
        L4e:
            java.lang.String r0 = r12.dialogShowStatus
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            java.lang.String r11 = r12.getChapterSource(r2)
            java.lang.String r0 = r2.getAid()
            boolean r0 = X.C778150UXq.LIZ(r0)
            int r0 = com.ss.android.ugc.aweme.utils.ObjectExtKt.toInt(r0)
            com.ss.android.ugc.aweme.shortvideo.chapter.ChapterLaunchConfig r4 = new com.ss.android.ugc.aweme.shortvideo.chapter.ChapterLaunchConfig
            java.lang.String r6 = "chapter"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            X.19UY r0 = new X.19UY
            r0.<init>()
            r1.startEditAwemeChapterPage(r3, r4, r2, r0)
        L77:
            return
        L78:
            r8 = r0
            goto L4e
        L7a:
            X.19UD r0 = X.C19UD.LIZ
            r0.getClass()
            boolean r0 = X.C19UD.LJI(r2)
            if (r0 == 0) goto L8a
            com.ss.ugc.aweme.RecommendChapterInfo r0 = r2.recommendChapterInfo
            if (r0 == 0) goto L30
            goto L2c
        L8a:
            java.util.List<com.ss.ugc.aweme.ChapterInfo> r5 = r2.chapterList
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment.gotoEditChapter(boolean):void");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        int i2;
        super.onCreate(bundle);
        AhaUtil.Companion.getClass();
        Context realContext = getRealContext();
        if (realContext == null) {
            realContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(realContext, "requireContext(...)");
        }
        C19UD c19ud = C19UD.LIZ;
        Aweme aweme = this.aweme;
        c19ud.getClass();
        if (C19UD.LJIIIZ(aweme)) {
            i = R.color.__res_0x7f060529;
        } else {
            i = R.color.__res_0x7f060121;
        }
        int iLIZ = C829940WaL.LIZ(realContext, i);
        setAdaptNavBarColor(true);
        setFloatHeader(true);
        setNavBarColor(Integer.valueOf(iLIZ));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        setPanelHeader(new C831970Wdc(contextRequireContext, false));
        setBackgroundDimEnable(false);
        setExpandable(false);
        setAutoSwitchDayNight(true);
        setFixedPanelHeight(true);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        int iLIZ2 = C553640Lgl.LIZ(contextRequireContext2);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        this.finalHeight = Math.max(iLIZ2, C553640Lgl.LIZIZ(contextRequireContext3));
        if (!this.chapterHeightSetByOutSide) {
            if (ChapterPanelPresentOptExperiment.LIZ()) {
                i2 = (int) (this.finalHeight * 0.73d);
            } else {
                i2 = (int) (this.finalHeight * 0.7f);
            }
            setMaxPanelHeight(i2);
        }
        setOnDismissListener(new ADListenerS724S0100000_44(this, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateServerChapterDirectlySuccess(List<? extends ChapterInfo> list) {
        String eventType;
        String aid;
        String eventType2;
        String str;
        int size;
        boolean zHK;
        boolean zZH;
        Aweme aweme;
        String aid2;
        List<ChapterInfo> list2;
        String str2;
        List<ChapterBarColorInfo> list3;
        Aweme aweme2 = this.aweme;
        if (aweme2 != null) {
            aweme2.chapterReviewStatus = 1;
            aweme2.chapterList = list;
        }
        String aid3 = null;
        if (aweme2 != null) {
            RecommendChapterInfo recommendChapterInfo = aweme2.recommendChapterInfo;
            if (recommendChapterInfo != null) {
                str2 = recommendChapterInfo.chapterAbstract;
            } else {
                str2 = null;
            }
            aweme2.chapterAbstract = str2;
            RecommendChapterInfo recommendChapterInfo2 = aweme2.recommendChapterInfo;
            if (recommendChapterInfo2 != null) {
                list3 = recommendChapterInfo2.chapterBarColor;
            } else {
                list3 = null;
            }
            aweme2.chapterBarColor = list3;
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            iAwemeServiceLJIJI.LLIIIZ(this.aweme);
        }
        updateChapterView();
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), getResources().getString(R.string.__res_0x7f1111f1));
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme3 = this.aweme;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        String chapterType = getChapterType();
        c21588019Tv.getClass();
        C21588019Tv.LJIILJJIL(eventType, aid, chapterType, ProfileManager.VERSION);
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            eventType2 = videoItemParams2.getEventType();
        } else {
            eventType2 = null;
        }
        Aweme aweme4 = this.aweme;
        if (aweme4 != null) {
            aid3 = aweme4.getAid();
        }
        String str3 = this.dialogShowStatus;
        C21588119Tw c21588119Tw = this.chapterListDialogParams;
        if (c21588119Tw == null || (str = c21588119Tw.LJII) == null) {
            str = "";
        }
        Aweme aweme5 = this.aweme;
        if (aweme5 != null && (list2 = aweme5.chapterList) != null) {
            size = ((ArrayList) C400320Fg3.LIZ(list2)).size();
        } else {
            size = 0;
        }
        InterfaceC21589019Uf interfaceC21589019Uf = this.chapterListFragment;
        if (interfaceC21589019Uf != null) {
            zHK = interfaceC21589019Uf.hK();
        } else {
            zHK = false;
        }
        InterfaceC21589019Uf interfaceC21589019Uf2 = this.chapterListFragment;
        if (interfaceC21589019Uf2 != null) {
            zZH = interfaceC21589019Uf2.zH();
        } else {
            zZH = false;
        }
        C21588019Tv.LJIIIIZZ(eventType2, aid3, str3, str, size, zHK, zZH, this.currentHeightType, this.aweme);
        this.chapterDialogDismissBean.LIZ = 1;
        if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable() && (aweme = this.aweme) != null && (aid2 = aweme.getAid()) != null) {
            Aweme aweme6 = this.aweme;
            if (aweme6 != null && aweme6.chapterType == 1) {
                EventBusWrapper.post(new C09AM(aid2, true, true));
            } else {
                EventBusWrapper.post(new C09AM(aid2, false, true));
            }
        }
    }

    private final int getDaysGap(long j, long j2) {
        return (int) ((j2 - j) / 86400);
    }

    private final void markPanelAnimStart(float f, float f2) {
        PanelType panelType;
        if (ChapterCoCreatorCompatPadExp.LIZ() && C2219761BnX.LIZ()) {
            return;
        }
        if (GeneralVideoScalingSettings.LIZ()) {
            if (ChapterPanelPresentOptExperiment.LIZ() && this.currentHeightType == 1) {
                panelType = PanelType.CHAPTER_HIGH;
            } else {
                panelType = PanelType.CHAPTER;
            }
            C21589719Um c21589719Um = new C21589719Um(f, f2, 0, panelType, true);
            InterfaceC1058140dX7 interfaceC1058140dX7 = this.onPanelTransYStartListener;
            if (interfaceC1058140dX7 != null) {
                interfaceC1058140dX7.LIZ(c21589719Um);
                return;
            }
            return;
        }
        InterfaceC2209508eQ interfaceC2209508eQ = this.onCommentTransYStartListener;
        if (interfaceC2209508eQ == null) {
            return;
        }
        interfaceC2209508eQ.LIZIZ(f, f2, 0);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!ChapterCoCreatorCompatPadExp.LIZ() || !C2219761BnX.LIZ()) {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setWindowAnimations(R.style.__res_0x7f12033d);
            }
            final MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(this) { // from class: com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment.onViewCreated.1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((DuxBasicPanelFragment) this.receiver).getMaxPanelHeight());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((DuxBasicPanelFragment) this.receiver).setMaxPanelHeight(((Number) obj).intValue());
                }
            };
            setAnimConfig(new C1EDQ(mutablePropertyReference0Impl) { // from class: X.03gt
                public final Function0<Integer> LIZ;
                public final Activity LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl, "maxPanelHeight");
                    this.LIZ = mutablePropertyReference0Impl;
                    this.LIZIZ = AppMonitor.INSTANCE.getCurrentActivity();
                }

                @Override // X.C1EDQ
                public final ObjectAnimator LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (this.LIZIZ == null) {
                        return null;
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "translationY", this.LIZ.invoke().intValue(), 0.0f);
                    objectAnimatorOfFloat.setDuration(120L);
                    objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.0f, 1.0f));
                    return objectAnimatorOfFloat;
                }

                @Override // X.C1EDQ
                public final ObjectAnimator LIZIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (this.LIZIZ == null) {
                        return null;
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "translationY", 0.0f, this.LIZ.invoke().intValue());
                    objectAnimatorOfFloat.setDuration(160L);
                    objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.0f, 0.4f, 0.2f, 1.0f));
                    return objectAnimatorOfFloat;
                }
            });
        }
        markPanelAnimStart(getMaxPanelHeight(), 0.0f);
        super.onViewCreated(view, bundle);
        this.enterTime = System.currentTimeMillis();
        initDialogView();
        initChapterData();
        initHeader();
        initOuterSeekBarSwitch();
        initChapterContent();
        initBottomBar();
        initBottomActionBar();
        initBottomChapterAIAutoApplyAdd();
        initErrorView();
        reportDialogShowEvent();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(getRealContext()), R.layout.__res_0x7f0d0838, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void editChapterSuccess(List<? extends ChapterInfo> list, String str, Integer num, List<ChapterBarColorInfo> list2) throws Resources.NotFoundException {
        String str2;
        String eventType;
        String aid;
        String eventType2;
        String str3;
        int size;
        boolean zHK;
        boolean zZH;
        Aweme aweme;
        String aid2;
        List<ChapterInfo> moreChapterList;
        DuxButton duxButton;
        Drawable drawable;
        Resources resources;
        DuxButton duxButton2;
        List<ChapterBarColorInfo> mutableList;
        Aweme aweme2 = this.aweme;
        if (aweme2 != null) {
            aweme2.chapterReviewStatus = 1;
            aweme2.chapterList = list;
            aweme2.chapterAbstract = str;
            Intrinsics.checkNotNull(num);
            aweme2.chapterType = num.intValue();
        }
        Aweme aweme3 = this.aweme;
        String aid3 = null;
        if (aweme3 != null) {
            if (list2 != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
            } else {
                mutableList = null;
            }
            aweme3.chapterBarColor = mutableList;
        }
        Aweme aweme4 = this.aweme;
        if (aweme4 != null) {
            aweme4.recommendChapterApplyStatus = 0;
            RecommendChapterInfo recommendChapterInfo = aweme4.recommendChapterInfo;
            if (recommendChapterInfo != null) {
                recommendChapterInfo.chapterRecommendType = 0;
            }
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            iAwemeServiceLJIJI.LLIIIZ(this.aweme);
        }
        updateChapterView();
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), getResources().getString(R.string.__res_0x7f1111f1));
        if (Intrinsics.areEqual(this.dialogShowStatus, "0")) {
            this.chapterDialogDismissBean.LIZ = 2;
            str2 = "2";
            updateDialogShowStatus("2");
            View view = this.btnDirectUse;
            if (view != null) {
                view.setVisibility(8);
            }
            initDeleteChaptersBtn();
            if ((!ChapterDeleteBtnExperiment.LIZ() || (duxButton2 = this.btnDeleteChapters) == null || duxButton2.getVisibility() != 0) && (duxButton = this.btnGoEdit) != null) {
                Context context = getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    drawable = resources.getDrawable(R.drawable.__res_0x7f082dec);
                } else {
                    drawable = null;
                }
                duxButton.setIcon(drawable);
            }
        } else {
            C1075280dyl c1075280dyl = this.chapterDialogDismissBean;
            int i = c1075280dyl.LIZ;
            if (i == 1 || i == 2) {
                c1075280dyl.LIZ = 2;
            }
            str2 = "5";
        }
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme5 = this.aweme;
        if (aweme5 != null) {
            aid = aweme5.getAid();
        } else {
            aid = null;
        }
        String chapterType = getChapterType();
        c21588019Tv.getClass();
        C21588019Tv.LJIILJJIL(eventType, aid, chapterType, str2);
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            eventType2 = videoItemParams2.getEventType();
        } else {
            eventType2 = null;
        }
        Aweme aweme6 = this.aweme;
        if (aweme6 != null) {
            aid3 = aweme6.getAid();
        }
        String str4 = this.dialogShowStatus;
        C21588119Tw c21588119Tw = this.chapterListDialogParams;
        if (c21588119Tw == null || (str3 = c21588119Tw.LJII) == null) {
            str3 = "";
        }
        Aweme aweme7 = this.aweme;
        if (aweme7 != null && (moreChapterList = aweme7.getMoreChapterList()) != null) {
            size = ((ArrayList) C400320Fg3.LIZ(moreChapterList)).size();
        } else {
            size = 0;
        }
        InterfaceC21589019Uf interfaceC21589019Uf = this.chapterListFragment;
        if (interfaceC21589019Uf != null) {
            zHK = interfaceC21589019Uf.hK();
        } else {
            zHK = false;
        }
        InterfaceC21589019Uf interfaceC21589019Uf2 = this.chapterListFragment;
        if (interfaceC21589019Uf2 != null) {
            zZH = interfaceC21589019Uf2.zH();
        } else {
            zZH = false;
        }
        C21588019Tv.LJIIIIZZ(eventType2, aid3, str4, str3, size, zHK, zZH, this.currentHeightType, this.aweme);
        if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable() && (aweme = this.aweme) != null && (aid2 = aweme.getAid()) != null) {
            Aweme aweme8 = this.aweme;
            if (aweme8 != null && aweme8.chapterType == 1) {
                EventBusWrapper.post(new C09AM(aid2, true, true));
            } else {
                EventBusWrapper.post(new C09AM(aid2, false, true));
            }
        }
    }
}
