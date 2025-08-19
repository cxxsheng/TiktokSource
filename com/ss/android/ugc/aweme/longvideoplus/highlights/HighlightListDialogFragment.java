package com.ss.android.ugc.aweme.longvideoplus.highlights;

import O.O;
import X.C1025120cfr;
import X.C1679780thl;
import X.C1697090u9g;
import X.C1700090uEW;
import X.C1EDE;
import X.C1EDQ;
import X.C1EIC;
import X.C1EID;
import X.C20792916Ia;
import X.C21620319cc;
import X.C2280408pr;
import X.C2377209Db;
import X.InterfaceC987230bgk;
import Y.ADListenerS698S0100000_4;
import Y.AObserverS275S0100000_49;
import Y.AUListenerS192S0100000_4;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longvideoplus.highlights.HighlightListDialogFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HighlightListDialogFragment extends DuxBasicPanelFragment {
    public static final Companion Companion = new Companion();
    public View cacheView;
    public FrameLayout container;
    public C1EID contentFragment;
    public Function1<? super Boolean, Unit> dismissCallback;
    public long enterTime;
    public boolean ignoreExeExitAnimOnce;
    public final Lazy lvFeedItemFragmentVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 482));
    public boolean needScale;
    public boolean needShowCommentWhenDismiss;
    public OnShowHeightChangeListener onShowHeightChangeListener;
    public C1679780thl seekBarVM;
    public VideoItemParams videoItemParams;

    @JvmStatic
    public static final HighlightListDialogFragment show(FragmentManager fragmentManager, Function1<? super Boolean, Unit> function1, VideoItemParams videoItemParams) {
        Companion.getClass();
        return Companion.LIZ(fragmentManager, function1, videoItemParams);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/longvideoplus/highlights/HighlightListDialogFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HighlightListDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    public final Aweme getAweme() {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            return videoItemParams.getAweme();
        }
        return null;
    }

    public final C2377209Db getLvFeedItemFragmentVM() {
        return (C2377209Db) this.lvFeedItemFragmentVM$delegate.getValue();
    }

    public final void release() {
        AnnieXLynxView annieXLynxView;
        C1EID c1eid = this.contentFragment;
        if (c1eid != null && (annieXLynxView = c1eid.c) != null) {
            annieXLynxView.destroy();
        }
    }

    private final int determineHeight() {
        int iLIZLLL;
        int iLIZJ;
        int size;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<EpisodeHighlight> list;
        C1700090uEW c1700090uEW = LongVideoHighlightPanelHeight.LIZ;
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        InterfaceC987230bgk interfaceC987230bgkLJFF = c21620319cc.LJFF();
        FeedFontMode feedFontMode = FeedFontMode.SCALE_100;
        if (interfaceC987230bgkLJFF == feedFontMode) {
            iLIZLLL = LongVideoHighlightPanelHeight.LIZ().LIZLLL();
        } else if (interfaceC987230bgkLJFF == FeedFontMode.SCALE_115) {
            iLIZLLL = LongVideoHighlightPanelHeight.LIZ().LIZIZ();
        } else if (interfaceC987230bgkLJFF == FeedFontMode.SCALE_130) {
            iLIZLLL = LongVideoHighlightPanelHeight.LIZ().LJFF();
        } else {
            iLIZLLL = LongVideoHighlightPanelHeight.LIZ().LIZLLL();
        }
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(iLIZLLL);
        InterfaceC987230bgk interfaceC987230bgkLJFF2 = c21620319cc.LJFF();
        if (interfaceC987230bgkLJFF2 == feedFontMode) {
            iLIZJ = LongVideoHighlightPanelHeight.LIZ().LIZJ();
        } else if (interfaceC987230bgkLJFF2 == FeedFontMode.SCALE_115) {
            iLIZJ = LongVideoHighlightPanelHeight.LIZ().LIZ();
        } else if (interfaceC987230bgkLJFF2 == FeedFontMode.SCALE_130) {
            iLIZJ = LongVideoHighlightPanelHeight.LIZ().LJ();
        } else {
            iLIZJ = LongVideoHighlightPanelHeight.LIZ().LIZJ();
        }
        int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(iLIZJ);
        Aweme aweme = getAweme();
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (list = episodeInfoStructNew.highlights) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        int i = (iLJIIJ * size) + iLJIIJ2;
        int screenHeight = (int) (ScreenUtils.getScreenHeight(getContext()) * 0.7f);
        if (i >= screenHeight) {
            this.needScale = true;
            setAnimConfig(new C1EDQ() { // from class: X.03gv
                public final Activity LIZ = AppMonitor.INSTANCE.getCurrentActivity();

                @Override // X.C1EDQ
                public final ObjectAnimator LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (this.LIZ == null) {
                        return null;
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 0.97f, 1.0f);
                    objectAnimatorOfFloat.setDuration(150L);
                    return objectAnimatorOfFloat;
                }

                @Override // X.C1EDQ
                public final ObjectAnimator LIZIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (this.LIZ == null) {
                        return null;
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 1.0f, 0.97f);
                    objectAnimatorOfFloat.setDuration(150L);
                    return objectAnimatorOfFloat;
                }
            });
            return screenHeight;
        }
        return i;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return super.onCreateDialog(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setAutoSwitchDayNight(true);
        setAdaptNavBarColor(true);
        setMaxPanelHeight(determineHeight());
        setOnDismissListener(new ADListenerS698S0100000_4(this, 10));
        setFixedPanelHeight(true);
    }

    public final void processDurationChange(Pair<String, Long> pair) {
        String aid;
        C1EID c1eid;
        String first = pair.getFirst();
        long jLongValue = pair.getSecond().longValue();
        if (first.length() > 0) {
            Aweme aweme = getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(first, aid) && (c1eid = this.contentFragment) != null) {
                c1eid.xV(jLongValue);
            }
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String eventType;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function1<? super Boolean, Unit> function1 = this.dismissCallback;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this.needShowCommentWhenDismiss));
        }
        this.needShowCommentWhenDismiss = false;
        VideoItemParams videoItemParams = this.videoItemParams;
        Aweme aweme = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        }
        C1697090u9g.LJIILJJIL(eventType, "highlight_panel_stay_time", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.enterTime))), aweme, null);
    }

    public final void dispatchAnimProgress(float f, boolean z) {
        if (this.onShowHeightChangeListener == null) {
            return;
        }
        if (z) {
            float maxPanelHeight = (1 - f) * getMaxPanelHeight();
            OnShowHeightChangeListener onShowHeightChangeListener = this.onShowHeightChangeListener;
            if (onShowHeightChangeListener != null) {
                onShowHeightChangeListener.onShowHeightChange(maxPanelHeight, getMaxPanelHeight());
                return;
            }
            return;
        }
        float maxPanelHeight2 = f * getMaxPanelHeight();
        OnShowHeightChangeListener onShowHeightChangeListener2 = this.onShowHeightChangeListener;
        if (onShowHeightChangeListener2 == null) {
            return;
        }
        onShowHeightChangeListener2.onShowHeightChange(maxPanelHeight2, getMaxPanelHeight());
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Pair<String, Long>> mutableLiveData;
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        Integer numValueOf;
        Aweme aweme;
        String eventType;
        DuxBasePanelDialog duxBasePanelDialog;
        RadiusLayout contentContainer;
        BottomSheetDialog bottomSheetDialog;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.container = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p47);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.08GF
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    String eventType2;
                    Aweme aweme2;
                    Dialog dialog2;
                    Window window;
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    this.a.enterTime = System.currentTimeMillis();
                    VideoItemParams videoItemParams = this.a.videoItemParams;
                    if (videoItemParams != null) {
                        eventType2 = videoItemParams.getEventType();
                    } else {
                        eventType2 = null;
                    }
                    VideoItemParams videoItemParams2 = this.a.videoItemParams;
                    if (videoItemParams2 != null) {
                        aweme2 = videoItemParams2.getAweme();
                    } else {
                        aweme2 = null;
                    }
                    C1697090u9g.LJIILJJIL(eventType2, "highlight_panel_show", null, aweme2, null);
                    HighlightListDialogFragment highlightListDialogFragment = this.a;
                    if (highlightListDialogFragment.needScale && (dialog2 = highlightListDialogFragment.getDialog()) != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "alpha", 0.97f, 1.0f);
                        objectAnimatorOfFloat.setDuration(150L);
                        objectAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this.a, 130));
                        objectAnimatorOfFloat.start();
                    }
                }
            });
        }
        C1679780thl c1679780thl = null;
        if (this.needScale) {
            Dialog dialog2 = getDialog();
            if ((dialog2 instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog2) != null) {
                BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
                Intrinsics.checkNotNullExpressionValue(behavior, "getBehavior(...)");
                behavior.LJFF(new C1EDE() { // from class: X.0uEV
                    @Override // X.C1EDE
                    public final void LIZLLL(View bottomSheet, int i) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (i == 5) {
                            this.a.ignoreExeExitAnimOnce = true;
                        }
                    }

                    @Override // X.C1EDE
                    public final void LIZJ(View bottomSheet, float f) {
                        HighlightListDialogFragment highlightListDialogFragment;
                        OnShowHeightChangeListener onShowHeightChangeListener;
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (!Float.isNaN(f) && (onShowHeightChangeListener = (highlightListDialogFragment = this.a).onShowHeightChangeListener) != null) {
                            onShowHeightChangeListener.onShowHeightChange(highlightListDialogFragment.getMaxPanelHeight() * (1 + f), this.a.getMaxPanelHeight());
                        }
                    }
                });
                behavior.N = true;
            }
        }
        if (getDialog() instanceof DuxBasePanelDialog) {
            Dialog dialog3 = getDialog();
            Intrinsics.checkNotNull(dialog3, "null cannot be cast to non-null type com.bytedance.dux.panel.DuxBasePanelDialog");
            ((DuxBasePanelDialog) dialog3).hideHeader();
        }
        Dialog dialog4 = getDialog();
        if ((dialog4 instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) dialog4) != null && (contentContainer = duxBasePanelDialog.getContentContainer()) != null) {
            LayoutParamExtensionsKt.LJIIJ(contentContainer, -1);
        }
        this.needShowCommentWhenDismiss = false;
        if (this.contentFragment == null) {
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            } else {
                aweme = null;
            }
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
                eventType = "";
            }
            C20792916Ia c20792916Ia = new C20792916Ia(aweme, eventType, false);
            C1EIC c1eic = new C1EIC() { // from class: X.0tzk
                @Override // X.C1EIC
                public final void close() {
                    this.LIZ.dismissAllowingStateLoss();
                }

                @Override // X.C1EIC
                public final void LIZIZ() {
                    HighlightListDialogFragment highlightListDialogFragment = this.LIZ;
                    highlightListDialogFragment.needShowCommentWhenDismiss = true;
                    highlightListDialogFragment.dismissAllowingStateLoss();
                }

                @Override // X.C1EIC
                public final String LIZJ() {
                    QArchLiveData<String> qArchLiveData;
                    String value;
                    C2377209Db lvFeedItemFragmentVM = this.LIZ.getLvFeedItemFragmentVM();
                    if (lvFeedItemFragmentVM == null || (qArchLiveData = lvFeedItemFragmentVM.f) == null || (value = qArchLiveData.getValue()) == null) {
                        return GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    return value;
                }

                @Override // X.C1EIC
                public final void share() {
                    String aid;
                    Aweme aweme2 = this.LIZ.getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    EventBusWrapper.post(new C318970CVo(aid));
                }

                @Override // X.C1EIC
                public final void LIZLLL() {
                    String aid;
                    boolean z;
                    Aweme aweme2 = this.LIZ.getAweme();
                    String eventType2 = null;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    VideoItemParams videoItemParams3 = this.LIZ.videoItemParams;
                    if (videoItemParams3 != null) {
                        eventType2 = videoItemParams3.getEventType();
                    }
                    Aweme aweme3 = this.LIZ.getAweme();
                    if (aweme3 != null && aweme3.getUserDigg() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    EventBusWrapper.post(new C780380Ucb(aid, eventType2, z));
                }

                @Override // X.C1EIC
                public final void LIZ() {
                    C1025120cfr c1025120cfr2;
                    InterfaceC1690940tzl interfaceC1690940tzl;
                    try {
                        VideoItemParams videoItemParams3 = this.LIZ.videoItemParams;
                        if (videoItemParams3 != null && (c1025120cfr2 = videoItemParams3.feedItemFragment) != null && c1025120cfr2.isAdded() && c1025120cfr2.getActivity() != null && (interfaceC1690940tzl = (InterfaceC1690940tzl) C1328480kZ9.LIZ(c1025120cfr2).getAbility(InterfaceC1690940tzl.class)) != null) {
                            interfaceC1690940tzl.x();
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon11.highlights.HighlightListDialogFragment$onViewCreated$5", "col1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }

                @Override // X.C1EIC
                public final void LJ(String highlightEpisodeId) {
                    QArchLiveData<String> qArchLiveData;
                    Intrinsics.checkNotNullParameter(highlightEpisodeId, "highlightEpisodeId");
                    C2377209Db lvFeedItemFragmentVM = this.LIZ.getLvFeedItemFragmentVM();
                    if (lvFeedItemFragmentVM != null && (qArchLiveData = lvFeedItemFragmentVM.f) != null) {
                        C619902Ne.LIZ(qArchLiveData, highlightEpisodeId);
                    }
                }

                @Override // X.C1EIC
                public final void LJFF(Aweme aweme2, float f) {
                    InterfaceC1659530tB6 interfaceC1659530tB6;
                    FeedPlayerContext feedPlayerContext;
                    VideoItemParams videoItemParams3 = this.LIZ.videoItemParams;
                    if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                        feedPlayerContext.seek(aweme2, f);
                        if (feedPlayerContext != null && feedPlayerContext.LJIJI(aweme2)) {
                            feedPlayerContext.LJJIL(aweme2);
                        }
                    }
                }

                @Override // X.C1EIC
                public final void LJI(LifecycleOwner lifecycleOwner, AObserverS275S0100000_49 observer) {
                    QArchLiveData<String> qArchLiveData;
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    C2377209Db lvFeedItemFragmentVM = this.LIZ.getLvFeedItemFragmentVM();
                    if (lvFeedItemFragmentVM != null && (qArchLiveData = lvFeedItemFragmentVM.f) != null) {
                        qArchLiveData.observe(lifecycleOwner, observer);
                    }
                }
            };
            C1EID c1eid = new C1EID();
            c1eid.d = c20792916Ia;
            c1eid.e = c1eic;
            this.contentFragment = c1eid;
        }
        if (bundle != null && this.videoItemParams == null && ((Boolean) LongVideoHighlightPanelDisableRebuild.LIZ.getValue()).booleanValue()) {
            super.dismissAllowingStateLoss();
            return;
        }
        try {
            C1EID c1eid2 = this.contentFragment;
            if (c1eid2 != null && (!c1eid2.isAdded())) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.p47, c1eid2);
                numValueOf = Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss());
            } else {
                numValueOf = null;
            }
            Result.m1866constructorimpl(numValueOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon11.highlights.HighlightListDialogFragment", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null && (c1025120cfr = videoItemParams3.feedItemFragment) != null && (activity = c1025120cfr.getActivity()) != null) {
            c1679780thl = (C1679780thl) ViewModelProviders.of(activity).get(C1679780thl.class);
        }
        this.seekBarVM = c1679780thl;
        if (c1679780thl != null && (mutableLiveData = c1679780thl.v) != null) {
            mutableLiveData.observeForever(new C2280408pr(new ALambdaS888S0100000_4(this, 542)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.cacheView == null) {
            this.cacheView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d22df, viewGroup, false);
        }
        View view = this.cacheView;
        ViewParent parent = null;
        if (view != null && view.getParent() != null) {
            View view2 = this.cacheView;
            if (view2 != null) {
                parent = view2.getParent();
            }
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.cacheView);
            }
        }
        return this.cacheView;
    }

    /* loaded from: classes45.dex */
    public static final class Companion {
        @JvmStatic
        public static HighlightListDialogFragment LIZ(FragmentManager fragmentManager, Function1 dismissCallback, VideoItemParams videoItemParams) {
            Fragment fragmentFindFragmentByTag;
            HighlightListDialogFragment highlightListDialogFragment;
            ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
            Intrinsics.checkNotNullParameter(dismissCallback, "dismissCallback");
            OnShowHeightChangeListener onShowHeightChangeListener = null;
            if (fragmentManager != null) {
                fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("HighlightListDialogFragment");
            } else {
                fragmentFindFragmentByTag = null;
            }
            if (!(fragmentFindFragmentByTag instanceof HighlightListDialogFragment) || (highlightListDialogFragment = (HighlightListDialogFragment) fragmentFindFragmentByTag) == null) {
                highlightListDialogFragment = new HighlightListDialogFragment();
            }
            highlightListDialogFragment.videoItemParams = videoItemParams;
            if (videoItemParams != null && (contentConsumptionViewHolderDelegate = videoItemParams.mContentConsumptionViewHolderDelegate) != null) {
                onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS356S0000000_4.get$arr$(426));
            }
            highlightListDialogFragment.onShowHeightChangeListener = onShowHeightChangeListener;
            highlightListDialogFragment.dismissCallback = dismissCallback;
            try {
                if (!highlightListDialogFragment.isAdded() && fragmentManager != null) {
                    highlightListDialogFragment.showNow(fragmentManager, "HighlightListDialogFragment");
                    return highlightListDialogFragment;
                }
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.highlights.HighlightListDialogFragment$Companion", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
                ALog.e("HighlightListDialogFragment", O.C("show dialog error = ", e.getMessage()));
            }
            return highlightListDialogFragment;
        }
    }
}
