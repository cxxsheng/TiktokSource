package com.ss.android.ugc.aweme.musiccard.musicdetail;

import X.AbstractC2194971Aoe;
import X.AbstractC2195271Ap8;
import X.C12PS;
import X.C1900440zRf;
import X.C2194891AoW;
import X.C2195371ApI;
import X.C2196161AqZ;
import X.C2196281Aql;
import X.C2196531ArA;
import X.C2196671ArO;
import X.C508970Jqu;
import X.C5622020z;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.os.Trace;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import com.ss.android.ugc.aweme.musiccard.musicdetail.MusicDetailAppendPlaylistFragment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class MusicDetailAppendPlaylistFragment extends BaseMusicCardExtensionDialogFragment {
    public static final C2196281Aql Companion = new C2196281Aql();
    public final Lazy backgroundListener$delegate;
    public final GuideUseLunaScene diversionScene = GuideUseLunaScene.MUSIC_DETAIL_GUIDE_DIALOG;
    public final C2196531ArA eventParams;

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public String getPlayerTitle() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/musiccard/musicdetail/MusicDetailAppendPlaylistFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MusicDetailAppendPlaylistFragment";
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public List<String> getTrackIdList() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public int layoutId() {
        return R.layout.__res_0x7f0d2440;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, X.C05C6
    public void onClickOnlyBeSeenSong() {
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public GuideUseLunaScene getDiversionScene() {
        return this.diversionScene;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C2196531ArA getEventParams() {
        return this.eventParams;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initPlayController() {
        setPlayerController(null);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C12PS getBackgroundListener() {
        return (C12PS) this.backgroundListener$delegate.getValue();
    }

    private final void updateContainerHeight() {
        ViewTreeObserver viewTreeObserver;
        resetContainerHeight();
        final Ref.IntRef intRef = new Ref.IntRef();
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0e2C
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    RecyclerView recyclerView2 = this.a.getRecyclerView();
                    if (recyclerView2 != null && (viewTreeObserver2 = recyclerView2.getViewTreeObserver()) != null) {
                        final MusicDetailAppendPlaylistFragment musicDetailAppendPlaylistFragment = this.a;
                        final Ref.IntRef intRef2 = intRef;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver2, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e2B
                            @Override // android.view.ViewTreeObserver.OnPreDrawListener
                            public final boolean onPreDraw() {
                                RecyclerView recyclerView3;
                                int height;
                                ViewTreeObserver viewTreeObserver3;
                                RecyclerView recyclerView4 = musicDetailAppendPlaylistFragment.getRecyclerView();
                                if (recyclerView4 != null && (viewTreeObserver3 = recyclerView4.getViewTreeObserver()) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver3, this);
                                }
                                View container = musicDetailAppendPlaylistFragment.getContainer();
                                if (container != null && (recyclerView3 = musicDetailAppendPlaylistFragment.getRecyclerView()) != null) {
                                    int height2 = recyclerView3.getHeight();
                                    int height3 = container.getHeight();
                                    int iLIZIZ = DimensUtilKt.LIZIZ(266);
                                    int iLIZIZ2 = DimensUtilKt.LIZIZ(453);
                                    if (!musicDetailAppendPlaylistFragment.isWrapContent(container) && height2 < intRef2.element) {
                                        musicDetailAppendPlaylistFragment.resetContainerHeight();
                                    } else if (iLIZIZ <= height3 && height3 <= iLIZIZ2) {
                                        Ref.IntRef intRef3 = intRef2;
                                        RecyclerView recyclerView5 = musicDetailAppendPlaylistFragment.getRecyclerView();
                                        if (recyclerView5 != null) {
                                            height = recyclerView5.getHeight();
                                        } else {
                                            height = 0;
                                        }
                                        intRef3.element = height;
                                    } else {
                                        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
                                        container.getLayoutParams();
                                        layoutParams.height = Math.max(iLIZIZ, Math.min(iLIZIZ2, height3));
                                        container.requestLayout();
                                    }
                                    String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1077400e2B.class.getName());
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
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public C2196161AqZ createAdapter() {
        C2196161AqZ c2196161AqZ = new C2196161AqZ(this) { // from class: X.1Aqb
            public final C05C6 y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "interaction");
                this.y = this;
            }

            @Override // X.C2196161AqZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i == MusicCardExtensionDialogItemType.TYPE_MUSIC_DETAIL_PLAYLIST_HEAD.getValue()) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2441, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1358890lMC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2442, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C2196511Ar8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.y);
            }

            @Override // X.C2196161AqZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C2195361ApH c2195361ApH;
                C2195261Ap7 c2195261Ap7 = (C2195261Ap7) this.mItems.get(i);
                if ((viewHolder instanceof C1358890lMC) && (c2195261Ap7 instanceof C2196671ArO)) {
                    C1358890lMC c1358890lMC = (C1358890lMC) viewHolder;
                    C2196671ArO itemData = (C2196671ArO) c2195261Ap7;
                    c1358890lMC.getClass();
                    Intrinsics.checkNotNullParameter(itemData, "itemData");
                    TextView textView = c1358890lMC.a;
                    if (textView != null) {
                        if (c1358890lMC.c != null) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(textView.getViewTreeObserver(), c1358890lMC.c);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mus4.mus100.mus101", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        c1358890lMC.c = C1077100e1h.LIZ(textView, itemData.LJFF, itemData.LIZLLL, 26, 24, 32);
                    }
                    TextView textView2 = c1358890lMC.b;
                    if (textView2 != null) {
                        textView2.setText(itemData.LJ);
                        return;
                    }
                    return;
                }
                if (viewHolder instanceof C2196511Ar8) {
                    if (c2195261Ap7 instanceof C2195371ApI) {
                        C2196511Ar8 c2196511Ar8 = (C2196511Ar8) viewHolder;
                        C2195371ApI trackData = (C2195371ApI) c2195261Ap7;
                        c2196511Ar8.getClass();
                        Intrinsics.checkNotNullParameter(trackData, "trackData");
                        LinearLayout linearLayout = c2196511Ar8.b;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(0);
                        }
                        LinearLayout linearLayout2 = c2196511Ar8.c;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                        TextView textView3 = c2196511Ar8.d;
                        if (textView3 != null) {
                            textView3.setText(String.valueOf(trackData.LIZLLL));
                        }
                        TextView textView4 = c2196511Ar8.e;
                        if (textView4 != null) {
                            textView4.setText(trackData.LJFF);
                        }
                        TextView textView5 = c2196511Ar8.f;
                        if (textView5 != null) {
                            textView5.setText(trackData.LJI);
                        }
                        LinearLayout linearLayout3 = c2196511Ar8.b;
                        if (linearLayout3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS16S0200000_2(c2196511Ar8, trackData, 822));
                            return;
                        }
                        return;
                    }
                    C2196511Ar8 c2196511Ar82 = (C2196511Ar8) viewHolder;
                    Integer numValueOf = null;
                    if ((c2195261Ap7 instanceof C2195361ApH) && (c2195361ApH = (C2195361ApH) c2195261Ap7) != null) {
                        numValueOf = Integer.valueOf(c2195361ApH.LIZLLL);
                    }
                    LinearLayout linearLayout4 = c2196511Ar82.b;
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(8);
                    }
                    LinearLayout linearLayout5 = c2196511Ar82.c;
                    if (linearLayout5 != null) {
                        linearLayout5.setVisibility(0);
                    }
                    TextView textView6 = c2196511Ar82.d;
                    if (textView6 == null) {
                        return;
                    }
                    textView6.setText(String.valueOf(numValueOf));
                }
            }
        };
        c2196161AqZ.setShowFooter(false);
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setAdapter(c2196161AqZ);
        }
        return c2196161AqZ;
    }

    public final void resetContainerHeight() {
        ViewGroup.LayoutParams layoutParams;
        View container = getContainer();
        if (container != null) {
            View container2 = getContainer();
            if (container2 != null && (layoutParams = container2.getLayoutParams()) != null) {
                layoutParams.height = -2;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(container, layoutParams);
        }
    }

    public MusicDetailAppendPlaylistFragment() {
        MusicCardExtensionDialogContext pageContext = getPageContext();
        String str = (pageContext == null || (str = pageContext.a) == null) ? "" : str;
        EnterMiniMethod.Companion.getClass();
        this.eventParams = new C2196531ArA(str, EnterMiniMethod.MUSIC_DETAIL_APPEND_PLAYLIST);
        this.backgroundListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 930));
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void observeLiveData() {
        C2194891AoW c2194891AoW;
        super.observeLiveData();
        AbstractC2194971Aoe viewModel = getViewModel();
        if ((viewModel instanceof C2194891AoW) && (c2194891AoW = (C2194891AoW) viewModel) != null) {
            MutableLiveData mutableLiveData = c2194891AoW.f4593t;
            if (mutableLiveData != null) {
                C508970Jqu.LIZ(this, mutableLiveData, new ALambdaS930S0100000_46(this, 683));
            }
            MutableLiveData mutableLiveData2 = c2194891AoW.v;
            if (mutableLiveData2 != null) {
                C508970Jqu.LIZ(this, mutableLiveData2, new ALambdaS930S0100000_46(this, 684));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initViewModel() {
        String str;
        int iLongValue;
        Long l;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) C2194891AoW.class);
        C2194891AoW c2194891AoW = (C2194891AoW) viewModel;
        int iCeil = (((int) Math.ceil(7.306452f)) + 4) - 1;
        MusicCardExtensionDialogContext pageContext = getPageContext();
        String str2 = null;
        if (pageContext != null) {
            str = pageContext.f;
        } else {
            str = null;
        }
        MusicCardExtensionDialogContext pageContext2 = getPageContext();
        if (pageContext2 != null) {
            str2 = pageContext2.c;
        }
        MusicCardExtensionDialogContext pageContext3 = getPageContext();
        if (pageContext3 != null && (l = pageContext3.j) != null) {
            c2194891AoW.getClass();
            iLongValue = (int) l.longValue();
        } else {
            iLongValue = 1;
        }
        c2194891AoW.o = str;
        c2194891AoW.p = str2;
        c2194891AoW.r = iCeil;
        c2194891AoW.q = Math.max(1, Math.min(iLongValue, iCeil));
        setViewModel((AbstractC2194971Aoe) viewModel);
    }

    public final boolean isWrapContent(View view) {
        if (view.getLayoutParams().height == -2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void onDiversion(boolean z) {
        C2196281Aql c2196281Aql = Companion;
        MusicCardExtensionDialogContext pageContext = getPageContext();
        c2196281Aql.getClass();
        C2196281Aql.LIZ(pageContext, z);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void onStartDownload(boolean z) {
        if (z) {
            C5622020z.LJ.LJ(Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        updateContainerHeight();
        setEnableListScroll(false);
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
    }

    public final void updateUICheckFakeData(boolean z) {
        if (z) {
            LinearLayout diversionArea = getDiversionArea();
            if (diversionArea != null) {
                diversionArea.setVisibility(4);
            }
            View diversionAreaPlaceholder = getDiversionAreaPlaceholder();
            if (diversionAreaPlaceholder != null) {
                diversionAreaPlaceholder.setVisibility(0);
                return;
            }
            return;
        }
        LinearLayout diversionArea2 = getDiversionArea();
        if (diversionArea2 != null) {
            diversionArea2.setVisibility(0);
        }
        View diversionAreaPlaceholder2 = getDiversionAreaPlaceholder();
        if (diversionAreaPlaceholder2 == null) {
            return;
        }
        diversionAreaPlaceholder2.setVisibility(8);
    }

    public final void showMaskView(long j) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_n_res_0x7f0a6c4b);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view2 = getView();
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2nw_res_0x7f0aba3c);
        } else {
            textView = null;
        }
        View view3 = getView();
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._36g_res_0x7f0ac37a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        if (textView != null) {
            String str = String.format(C1900440zRf.LJFF(R.string.__res_0x7f1156fa), Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            textView.setTextColor(C1900440zRf.LIZ(R.color.__res_0x7f0612c5, null));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04hE
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, ViewOnClickListenerC1207704hE.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1207704hE viewOnClickListenerC1207704hE, View view4) {
                    String simpleName;
                    viewOnClickListenerC1207704hE.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1207704hE.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mus4.mus100.MusicDetailAppendPlaylistFragment$showMaskView$1", "com_ss_android_ugc_aweme_musiccard_musicdetail_MusicDetailAppendPlaylistFragment$showMaskView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final List<AbstractC2195271Ap8> wrapWithHeadItem(List<? extends AbstractC2195271Ap8> list) {
        String strLJFF;
        String str;
        String str2;
        String str3;
        ArrayList arrayList = new ArrayList();
        MusicCardExtensionDialogContext pageContext = getPageContext();
        if (pageContext != null && pageContext.k) {
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f11572b);
        } else {
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f11572a);
        }
        MusicCardExtensionDialogContext pageContext2 = getPageContext();
        if (pageContext2 != null) {
            str = pageContext2.h;
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            if (str == null) {
                strLJFF = "";
            } else {
                strLJFF = str;
            }
        }
        String strLJFF2 = C1900440zRf.LJFF(R.string.__res_0x7f11572c);
        MusicCardExtensionDialogContext pageContext3 = getPageContext();
        if (pageContext3 == null || (str2 = pageContext3.g) == null) {
            str2 = strLJFF;
        }
        MusicCardExtensionDialogContext pageContext4 = getPageContext();
        if (pageContext4 != null && (str3 = pageContext4.i) != null) {
            strLJFF2 = str3;
        }
        arrayList.add(new C2196671ArO(str2, strLJFF2, strLJFF));
        arrayList.addAll(list);
        return arrayList;
    }

    private final void openMiniLunaPlayPage(String str, List<String> list) {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService;
        IAccountUserService iAccountUserServiceUserService2;
        IDspHelper iDspHelperLJIIJ = DspHelper.LJIIJ();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IAccountService iAccountService = AccountProxyService.get();
        String curSecUserId = null;
        if (iAccountService != null && (iAccountUserServiceUserService2 = iAccountService.userService()) != null) {
            curUserId = iAccountUserServiceUserService2.getCurUserId();
        } else {
            curUserId = null;
        }
        IAccountService iAccountService2 = AccountProxyService.get();
        if (iAccountService2 != null && (iAccountUserServiceUserService = iAccountService2.userService()) != null) {
            curSecUserId = iAccountUserServiceUserService.getCurSecUserId();
        }
        TabInfo tabInfo = TabInfo.DSP_GUESS_LIKE;
        DspParam dspParamBuildDspParams = buildDspParams(str);
        PageParam pageParam = dspParamBuildDspParams.getPageParam();
        if (pageParam != null) {
            pageParam.setEnablePreload(true);
        }
        PageParam pageParam2 = dspParamBuildDspParams.getPageParam();
        if (pageParam2 != null) {
            pageParam2.setReleaseWhenExit(true);
        }
        iDspHelperLJIIJ.LIZLLL(contextRequireContext, curUserId, curSecUserId, null, tabInfo, null, dspParamBuildDspParams, true, null, MediaResourceType.TRACK, list);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment, X.C05C6
    public void onMusicClick(String id, Integer num) {
        C2194891AoW c2194891AoW;
        MutableLiveData mutableLiveData;
        List list;
        C2195371ApI c2195371ApI;
        String str;
        Intrinsics.checkNotNullParameter(id, "id");
        ArrayList arrayList = null;
        if (num != null) {
            int iIntValue = num.intValue() - 1;
            int i = iIntValue + 4;
            AbstractC2194971Aoe viewModel = getViewModel();
            if ((viewModel instanceof C2194891AoW) && (c2194891AoW = (C2194891AoW) viewModel) != null && (mutableLiveData = c2194891AoW.f4593t) != null && (list = (List) mutableLiveData.getValue()) != null) {
                List<AbstractC2195271Ap8> listSubList = list.subList(iIntValue, Math.min(list.size(), i));
                arrayList = new ArrayList();
                for (AbstractC2195271Ap8 abstractC2195271Ap8 : listSubList) {
                    if ((abstractC2195271Ap8 instanceof C2195371ApI) && (c2195371ApI = (C2195371ApI) abstractC2195271Ap8) != null && (str = c2195371ApI.LJ) != null) {
                        arrayList.add(str);
                    }
                }
            }
        }
        logDirectToLunaClick(DirectToLunaClickArea.PLAY_SINGLE_SONG, num);
        openMiniLunaPlayPage(id, arrayList);
    }
}
