package com.ss.android.ugc.aweme.feed.quick.presenter;

import O.O;
import X.AnonymousClass0857;
import X.C086R;
import X.C08WS;
import X.C1104540ejx;
import X.C1162900gG5;
import X.C1164580gIn;
import X.C1166530gLw;
import X.C1166560gLz;
import X.C1166630gM6;
import X.C1181130gjU;
import X.C1229440hzP;
import X.C1320800kMl;
import X.C16EO;
import X.C1700060uET;
import X.C19QS;
import X.C19QW;
import X.C19QX;
import X.C19QY;
import X.C19QZ;
import X.C1IUN;
import X.C21578319Qc;
import X.C21578819Qh;
import X.C21579119Qk;
import X.C21580019Qt;
import X.C21620319cc;
import X.C2401111IsM;
import X.C835720Wjf;
import X.C902903Ya;
import X.C968260bC9;
import X.InterfaceC20352514dc;
import X.InterfaceC21579719Qq;
import X.InterfaceC987230bgk;
import X.InterpolatorC699100RNp;
import Y.ACListenerS8S0110000_4;
import Y.AObjectS80S0200000_24;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS20S0101000_1;
import Y.AUListenerS20S0201000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.experiment.SearchEntrancePoiConfSettings;
import com.ss.android.ugc.aweme.experiment.SearchEntrancePoiConfig;
import com.ss.android.ugc.aweme.feed.experiment.FeedSearchBarPuredDismissAB;
import com.ss.android.ugc.aweme.feed.experiment.SearchFeedBarAnimationOptExperimentV2;
import com.ss.android.ugc.aweme.feed.experiment.SearchFeedBarScrollBackKeepWordFixExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchMultiBarModel;
import com.ss.android.ugc.aweme.feed.utils.NearbyPageSourceHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.SearchServiceDelegate;
import com.ss.android.ugc.aweme.search.abtest.experiment.MultiAimBarRefreshTimingOptExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarVisibilityOpt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedBarChangeWordPollingExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.search.abtest.settings.VSearchRsEntranceSettings;
import com.ss.android.ugc.aweme.search.api.ISearchMobEventService;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.ss.ugc.aweme.SuggestOneWordOfSearchCommonBar;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWordOfSearchCommonBar;
import com.ss.ugc.aweme.SuggestWordOfSearchCommonBarExtraInfo;
import com.ss.ugc.aweme.Text;
import com.ss.ugc.aweme.UiInfoOfCommonSearchBar;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS73S0210000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public abstract class FeedSearchBaseBarPresenter extends FeedKtAsyncPresenter implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int R = 0;
    public C21578819Qh A;
    public SearchBarModel C;
    public SearchMultiBarModel D;
    public BottomBarInfo E;
    public String F;
    public long G;
    public C1700060uET H;
    public C21580019Qt I;

    /* renamed from: J, reason: collision with root package name */
    public int f10044J;
    public List<Long> K;
    public FeedPlayListener L;
    public AObjectS80S0200000_24 M;
    public AnimatorSet N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f10045O;
    public boolean Q;
    public InterfaceC21579719Qq s;

    /* renamed from: t, reason: collision with root package name */
    public List<? extends InterfaceC21579719Qq> f10046t;
    public boolean x;
    public boolean y;
    public InterfaceC20352514dc z;
    public String q = "0";
    public String r = "0";
    public final List<String> u = new ArrayList();
    public final List<String> v = new ArrayList();
    public int w = 1;
    public final String B = BottomBarName.RELATED_SEARCH.getNameValue();
    public final Lazy P = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 344));

    public abstract SearchBarModel LJJZ(String str);

    public abstract InterfaceC20352514dc LJJZZI(Aweme aweme);

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final int LJJLJ() {
        SearchBarModel searchBarModel = this.C;
        if (searchBarModel != null) {
            return searchBarModel.LIZIZ;
        }
        return this.f10044J;
    }

    public final boolean LJL() {
        SearchBarModel searchBarModel = this.C;
        if (searchBarModel != null) {
            return searchBarModel.LJJIIZ();
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.08EU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (EventBusWrapper.isRegistered(this.a)) {
                    EventBusWrapper.unregister(this.a);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        this.x = false;
        SearchBarModel searchBarModel = this.C;
        if (searchBarModel != null && searchBarModel.LJJIII()) {
            QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.0hPW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1206600hOZ c1206600hOZ = (C1206600hOZ) this.a.P.getValue();
                    c1206600hOZ.getClass();
                    C1204600hLL.LIZ.removeObserver(c1206600hOZ.LIZJ);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        this.I = null;
        getQuery().LJJ(new ALambdaS855S0100000_24(this, 531));
    }

    public static float LJJLL() {
        FeedFontMode feedFontMode;
        int i = C08WS.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1 && i != 2) {
            return 1.0f;
        }
        boolean zIsElderModeEnable = LargeFontModeService.LIZ().isElderModeEnable();
        if (((Boolean) FeedElderModeAdapt.LIZ.getValue()).booleanValue() && zIsElderModeEnable) {
            feedFontMode = FeedFontMode.SCALE_130;
        } else {
            feedFontMode = FeedFontMode.SCALE_115;
        }
        return feedFontMode.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        if (this.G != 0 && Intrinsics.areEqual(this.h, "homepage_hot")) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.G;
            String nameValue = BottomBarName.RELATED_SEARCH.getNameValue();
            if (jCurrentTimeMillis < PageSessionHandleDelay.DEFAULT) {
                C1229440hzP.LIZ(LJJIJLIJ(), nameValue);
            }
        }
        this.G = 0L;
    }

    public final boolean LJLI() {
        String strLJFF;
        C21578819Qh c21578819Qh = this.A;
        if (c21578819Qh != null) {
            strLJFF = c21578819Qh.LJFF();
        } else {
            strLJFF = null;
        }
        if (Intrinsics.areEqual(strLJFF, "visual") && ((Boolean) VSearchRsEntranceSettings.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public final void LJZI() {
        boolean z;
        SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBar;
        SuggestWordOfSearchCommonBarExtraInfo extraInfo;
        SearchMultiBarModel searchMultiBarModel = this.D;
        if (searchMultiBarModel != null) {
            searchMultiBarModel.LIZJ = 0L;
            searchMultiBarModel.LJ = 2;
            this.f10045O = true;
            InterfaceC20352514dc interfaceC20352514dc = this.z;
            if ((interfaceC20352514dc instanceof SuggestWordOfSearchCommonBar) && (suggestWordOfSearchCommonBar = (SuggestWordOfSearchCommonBar) interfaceC20352514dc) != null && (extraInfo = suggestWordOfSearchCommonBar.getExtraInfo()) != null && extraInfo.getAllowAutoSwitchAfterSearch() == 1) {
                z = true;
            } else {
                z = false;
            }
            searchMultiBarModel.LJFF = z;
            searchMultiBarModel.LJI = true ^ z;
        }
    }

    public final void LJLL() {
        ViewGroup viewGroup;
        try {
            View viewLJJIJL = getQuery().LJJIJL();
            ViewParent parent = null;
            if (viewLJJIJL != null) {
                parent = viewLJJIJL.getParent();
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                StringBuilder sb = new StringBuilder();
                LJJLIL(sb, viewGroup);
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C1181130gjU.LIZJ("FeedSearchBaseBar", string);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee13", "pri3vlaylay1str2", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("printViewLayoutLayerStr error: " + e.getMessage());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        SearchBarModel searchBarModel;
        int i;
        LifecycleOwner lifecycleOwnerLIZIZ;
        Lifecycle lifecycle;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        String queryParameter = null;
        if ((fragmentActivityActivity instanceof AppCompatActivity) && fragmentActivityActivity != null && (lifecycleOwnerLIZIZ = AnonymousClass0857.LIZIZ(fragmentActivityActivity, LJJIZ())) != null && (lifecycle = lifecycleOwnerLIZIZ.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.x = true;
        if (SearchMaskMobConfig.LIZIZ() && this.Q) {
            QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.0hpB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewLJJIJL = this.a.getQuery().LJJIJL();
                    if (viewLJJIJL != null && viewLJJIJL.getVisibility() == 0) {
                        Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                        final FeedSearchBaseBarPresenter feedSearchBaseBarPresenter = this.a;
                        handlerLIZIZ.post(new Runnable() { // from class: X.19Qd
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
                            /* JADX WARN: Removed duplicated region for block: B:45:0x0094  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    r13 = this;
                                    com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter r0 = r1
                                    com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.LJJIJLIJ()
                                    java.lang.String r11 = ""
                                    r7 = 0
                                    if (r5 == 0) goto L58
                                    com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter r6 = r1
                                    com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel r0 = r6.C
                                    if (r0 == 0) goto L38
                                    com.ss.ugc.aweme.SuggestWord r0 = r0.LJIILL()
                                    if (r0 == 0) goto L38
                                    java.lang.String r0 = r0.extraInfo
                                    if (r0 == 0) goto L38
                                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L29
                                    r1.<init>(r0)     // Catch: java.lang.Exception -> L29
                                    java.lang.String r0 = "vir_impression_extra_info"
                                    java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> L29
                                    if (r1 != 0) goto L39
                                    goto L38
                                L29:
                                    r4 = move-exception
                                    java.lang.String r3 = "c.s.a.u.aw.f.q.pre.FeedSearchBaseBarPresenter$asyncPageSelected$2$1"
                                    java.lang.String r2 = "ru"
                                    java.lang.String r1 = "java/lang/Exception"
                                    java.lang.String r0 = "1"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                                    com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
                                L38:
                                    r1 = r11
                                L39:
                                    com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel r0 = r6.C
                                    if (r0 == 0) goto L49
                                    com.ss.ugc.aweme.SuggestWordOfSearchCommonBar r0 = r0.LJIILLIIL()
                                    if (r0 == 0) goto L49
                                    java.util.List r0 = r0.getWords()
                                    if (r0 != 0) goto L55
                                L49:
                                    com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel r0 = r6.C
                                    if (r0 == 0) goto L94
                                    com.ss.ugc.aweme.SuggestWord r0 = r0.LJIILL()
                                    if (r0 == 0) goto L94
                                    java.util.List<com.ss.ugc.aweme.SuggestOneWord> r0 = r0.words
                                L55:
                                    X.C21578319Qc.LJFF(r5, r1, r0)
                                L58:
                                    com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter r1 = r1
                                    X.19Qq r9 = r1.s
                                    if (r9 == 0) goto L93
                                    com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel r8 = r1.C
                                    if (r8 == 0) goto L93
                                    kotlin.Lazy<android.util.LruCache<java.lang.String, java.lang.Boolean>> r0 = com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel.LIZJ
                                    java.lang.String r10 = r1.h
                                    if (r10 != 0) goto L69
                                    r10 = r11
                                L69:
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LJJIJLIJ()
                                    if (r0 == 0) goto L76
                                    java.lang.String r0 = r0.getAid()
                                    if (r0 == 0) goto L76
                                    r11 = r0
                                L76:
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LJJIJLIJ()
                                    java.util.Map r12 = r1.LJJLJLI(r0)
                                    r1.LJJJLL(r12)
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LJJIJLIJ()
                                    r1.LJJJZ(r0, r12)
                                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r1.LJJIZ()
                                    if (r0 == 0) goto L90
                                    androidx.fragment.app.Fragment r7 = r0.fragment
                                L90:
                                    X.C19QS.LIZ(r7, r8, r9, r10, r11, r12)
                                L93:
                                    return
                                L94:
                                    r0 = r7
                                    goto L55
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21578419Qd.run():void");
                            }
                        });
                    }
                }
            });
        } else {
            final ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 530);
            Task.call(new Callable() { // from class: X.01Ti
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    aLambdaS855S0100000_24.invoke();
                    return null;
                }
            }, MobClickHelper.getExecutorService());
        }
        SearchBarModel searchBarModel2 = this.C;
        if (searchBarModel2 != null && searchBarModel2.LJJIII() && (searchBarModel = this.C) != null) {
            if (searchBarModel.LJJIIZ()) {
                i = searchBarModel.LIZIZ;
            } else {
                i = 0;
            }
            Uri uriLJIJ = searchBarModel.LJIJ(i);
            if (uriLJIJ != null) {
                queryParameter = uriLJIJ.getQueryParameter("shrink_video_type");
            }
            if (Intrinsics.areEqual(queryParameter, "2") && getQuery().LJIIZILJ()) {
                QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.0hPV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1206600hOZ c1206600hOZ = (C1206600hOZ) this.a.P.getValue();
                        LifecycleOwner lifecycleOwner = this.a.getQContext().lifecycleOwner();
                        c1206600hOZ.getClass();
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                        C1204600hLL.LIZ.observe(lifecycleOwner, c1206600hOZ.LIZJ);
                    }
                });
            }
        }
    }

    public final void LJJJJLI() {
        AsyncQuery query = getQuery();
        int i = C08WS.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        float fLJJLL = LJJLL();
        TextView textView = (TextView) query.LJIIJ(R.id.title).LJJIJL();
        if (textView != null) {
            LJLLLLLL(textView, 13, fLJJLL);
        }
        View viewLJJIJL = query.LJIIJ(R.id.dl_).LJJIJL();
        if (viewLJJIJL != null) {
            LJLLJ(viewLJJIJL, 3, fLJJLL, 3);
        }
        TextView textView2 = (TextView) query.LJIIJ(R.id.content).LJJIJL();
        if (textView2 != null) {
            LJLLLLLL(textView2, 13, fLJJLL);
        }
        TextView textView3 = (TextView) query.LJIIJ(R.id.w51).LJJIJL();
        if (textView3 != null) {
            LJLLLLLL(textView3, 12, fLJJLL);
        }
        View viewLJJIJL2 = query.LJIIJ(R.id.yyj).LJJIJL();
        if (viewLJJIJL2 != null) {
            LJLLJ(viewLJJIJL2, 20, fLJJLL, 20);
        }
        View viewLJJIJL3 = query.LJIIJ(R.id.hp5).LJJIJL();
        if (viewLJJIJL3 != null) {
            LJLLJ(viewLJJIJL3, 10, fLJJLL, 20);
        }
        View viewLJJIJL4 = query.LJIIJ(R.id.n_s).LJJIJL();
        if (viewLJJIJL4 == null) {
            return;
        }
        LJLLJ(viewLJJIJL4, 12, fLJJLL, 12);
    }

    public final void LJLIIIL() {
        int size;
        String strLJIIZILJ;
        String string;
        String string2;
        InterfaceC21579719Qq interfaceC21579719Qq;
        String strLJIIZILJ2;
        String string3;
        String string4;
        LJLIL(Integer.valueOf(this.w));
        List<String> list = this.v;
        if (list != null) {
            size = ((ArrayList) list).size();
        } else {
            size = 0;
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str = this.h;
        SearchBarModel searchBarModel = this.C;
        if (searchBarModel != null) {
            strLJIIZILJ = searchBarModel.LJIIZILJ(0);
        } else {
            strLJIIZILJ = null;
        }
        List<String> list2 = this.u;
        if (list2 != null) {
            string = list2.toString();
        } else {
            string = null;
        }
        List<String> list3 = this.v;
        if (list3 != null) {
            string2 = list3.toString();
        } else {
            string2 = null;
        }
        LJLILLLLZI(size, awemeLJJIJLIJ, str, strLJIIZILJ, string, string2);
        for (int i = 0; i < size; i++) {
            List<? extends InterfaceC21579719Qq> list4 = this.f10046t;
            if (list4 != null && (interfaceC21579719Qq = (InterfaceC21579719Qq) CollectionsKt___CollectionsKt.getOrNull(list4, i)) != null) {
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                String str2 = this.h;
                SearchBarModel searchBarModel2 = this.C;
                if (searchBarModel2 != null) {
                    strLJIIZILJ2 = searchBarModel2.LJIIZILJ(i);
                } else {
                    strLJIIZILJ2 = null;
                }
                List<String> list5 = this.u;
                if (list5 != null) {
                    string3 = list5.toString();
                } else {
                    string3 = null;
                }
                List<String> list6 = this.v;
                if (list6 != null) {
                    string4 = list6.toString();
                } else {
                    string4 = null;
                }
                LJLJJL(this, awemeLJJIJLIJ2, interfaceC21579719Qq, str2, strLJIIZILJ2, string3, string4, Integer.valueOf(i), null, 128);
            }
        }
    }

    public final void LJJJJLL() {
        AsyncQuery query = getQuery();
        InterfaceC987230bgk interfaceC987230bgkLJFF = C21620319cc.LIZIZ.LJFF();
        if (interfaceC987230bgkLJFF == FeedFontMode.SCALE_115) {
            TextView textView = (TextView) query.LJIIJ(R.id.title).LJJIJL();
            if (textView != null) {
                textView.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            TextView textView2 = (TextView) query.LJIIJ(R.id.content).LJJIJL();
            if (textView2 != null) {
                textView2.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            TextView textView3 = (TextView) query.LJIIJ(R.id.w51).LJJIJL();
            if (textView3 != null) {
                textView3.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewLJJIJL = query.LJIIJ(R.id.dl_).LJJIJL();
            if (viewLJJIJL != null) {
                LJLLJ(viewLJJIJL, 3, 1.15f, 3);
            }
            View viewLJJIJL2 = query.LJIIJ(R.id.n_s).LJJIJL();
            if (viewLJJIJL2 != null) {
                LJLLL(13, 13, viewLJJIJL2);
                return;
            }
            return;
        }
        if (interfaceC987230bgkLJFF != FeedFontMode.SCALE_130) {
            return;
        }
        TextView textView4 = (TextView) query.LJIIJ(R.id.title).LJJIJL();
        if (textView4 != null) {
            textView4.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView textView5 = (TextView) query.LJIIJ(R.id.content).LJJIJL();
        if (textView5 != null) {
            textView5.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView textView6 = (TextView) query.LJIIJ(R.id.w51).LJJIJL();
        if (textView6 != null) {
            textView6.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View viewLJJIJL3 = query.LJIIJ(R.id.dl_).LJJIJL();
        if (viewLJJIJL3 != null) {
            LJLLJ(viewLJJIJL3, 3, 1.3f, 3);
        }
        View viewLJJIJL4 = query.LJIIJ(R.id.yyj).LJJIJL();
        if (viewLJJIJL4 != null) {
            LJLLL(22, 22, viewLJJIJL4);
        }
        View viewLJJIJL5 = query.LJIIJ(R.id.hp5).LJJIJL();
        if (viewLJJIJL5 != null) {
            LJLLJ(viewLJJIJL5, 10, 1.15f, 20);
        }
        View viewLJJIJL6 = query.LJIIJ(R.id.n_s).LJJIJL();
        if (viewLJJIJL6 == null) {
            return;
        }
        LJLLL(14, 14, viewLJJIJL6);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01f3 A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0201 A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x020a A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x023a A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0298 A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083 A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7 A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0 A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5 A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0172 A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0178 A[Catch: Exception -> 0x02e4, TryCatch #1 {Exception -> 0x02e4, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x0013, B:8:0x0017, B:10:0x001d, B:12:0x002a, B:14:0x0032, B:15:0x0043, B:17:0x0049, B:18:0x0052, B:20:0x005a, B:22:0x0060, B:24:0x0066, B:26:0x0083, B:27:0x0086, B:29:0x008c, B:31:0x0092, B:33:0x0098, B:34:0x009d, B:36:0x00a3, B:38:0x00af, B:55:0x00f0, B:56:0x00f5, B:59:0x00fd, B:61:0x0103, B:64:0x010b, B:79:0x013d, B:39:0x00b7, B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:80:0x014b, B:82:0x0153, B:84:0x0159, B:86:0x015f, B:87:0x0172, B:89:0x0178, B:91:0x017e, B:93:0x0184, B:95:0x0193, B:97:0x01a7, B:99:0x01ad, B:101:0x01b8, B:102:0x01c2, B:104:0x01c8, B:106:0x01ce, B:107:0x01d3, B:109:0x01d9, B:111:0x01e5, B:114:0x01f3, B:112:0x01ed, B:115:0x01f8, B:117:0x0204, B:119:0x020a, B:121:0x0210, B:123:0x0216, B:124:0x021a, B:126:0x0220, B:128:0x022c, B:144:0x0274, B:146:0x027a, B:147:0x027e, B:149:0x0283, B:151:0x0289, B:153:0x028f, B:169:0x02c4, B:171:0x02ca, B:172:0x02ce, B:173:0x02d5, B:157:0x0298, B:159:0x029e, B:161:0x02a4, B:163:0x02aa, B:164:0x02ae, B:166:0x02b4, B:168:0x02c0, B:140:0x0254, B:131:0x023a, B:134:0x0242, B:136:0x0248, B:138:0x024e, B:116:0x0201, B:47:0x00da, B:49:0x00e0, B:51:0x00e6, B:66:0x0110, B:68:0x0116, B:70:0x011c, B:73:0x0124, B:75:0x012a, B:76:0x012e, B:77:0x0135), top: B:181:0x000a, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJZL() {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter.LJZL():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        C1700060uET c1700060uET;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            c1700060uET = (C1700060uET) ViewModelProviders.of(activity).get(C1700060uET.class);
        } else {
            c1700060uET = null;
        }
        this.H = c1700060uET;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJIZL(int i) {
        View viewLJJIJL = getQuery().LJJIJL();
        if (viewLJJIJL != null) {
            TimonTransmit.android_view_View_post(viewLJJIJL, new Runnable() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter$onResume$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String aid;
                    int i2;
                    AsyncQuery asyncQueryLJIIJ = this.a.getQuery().LJIIJ(R.id.xac);
                    if (C1104540ejx.LIZ()) {
                        AsyncService.Companion.from(ISearchService.class).execute(new ALambdaS517S0200000_44(this.a, asyncQueryLJIIJ, 27));
                    } else {
                        ISearchGoldService iSearchGoldServiceLLLLZI = C1IUN.LIZJ.LLLLZI();
                        Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                        String wordOfOneWord = null;
                        if (awemeLJJIJLIJ != null) {
                            aid = awemeLJJIJLIJ.getAid();
                        } else {
                            aid = null;
                        }
                        InterfaceC21579719Qq interfaceC21579719Qq = this.a.s;
                        if (interfaceC21579719Qq != null) {
                            wordOfOneWord = interfaceC21579719Qq.getWordOfOneWord();
                        }
                        if (!iSearchGoldServiceLLLLZI.isShowCoinIcon("bottom_search_bar", null, wordOfOneWord, aid)) {
                            asyncQueryLJIIJ.LJIIL();
                        }
                    }
                    CommentService.LIZ.getClass();
                    if (!CommentServiceImpl.LLLL().LLJZ(this.a.getQContext().activity())) {
                        FeedSearchBaseBarPresenter feedSearchBaseBarPresenter = this.a;
                        if (feedSearchBaseBarPresenter.f10045O) {
                            int iLJJLJ = feedSearchBaseBarPresenter.LJJLJ() + 1;
                            SearchMultiBarModel searchMultiBarModel = feedSearchBaseBarPresenter.D;
                            if (searchMultiBarModel != null) {
                                i2 = searchMultiBarModel.LJ;
                            } else {
                                i2 = 0;
                            }
                            feedSearchBaseBarPresenter.LJJLIIJ(iLJJLJ, i2);
                        }
                        feedSearchBaseBarPresenter.f10045O = false;
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        if (SearchMaskMobConfig.LIZIZ()) {
            getQuery().LJJ(new ALambdaS835S0100000_4(this, 282));
        }
    }

    public final String LJJZZIII(InterfaceC21579719Qq word) {
        String wordOfOneWord;
        Intrinsics.checkNotNullParameter(word, "word");
        if (LJLI()) {
            C21578819Qh c21578819Qh = this.A;
            if (c21578819Qh == null || (wordOfOneWord = c21578819Qh.LJ()) == null) {
                return "";
            }
        } else {
            wordOfOneWord = word.getWordOfOneWord();
            if (wordOfOneWord == null) {
                return "";
            }
        }
        return wordOfOneWord;
    }

    public static void LJLLILLLL(int i) {
        try {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("crash_from", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_bar_crash_monitor", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter", "reportCrashEvent", "(I)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee13", "rcrae", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(O.C("Search bar crash event report crashed: ", e.getMessage()));
        }
    }

    public final void LJJJLL(Map map) {
        C21578819Qh c21578819Qh = this.A;
        if (c21578819Qh != null) {
            if (c21578819Qh.LJI() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                map.put("word_tag", c21578819Qh.LJI());
            }
            if (c21578819Qh.LJIIIZ() != null) {
                map.put("query_extra", c21578819Qh.LJIIIZ());
            }
        }
    }

    public final void LJJLIIIJLLLLLLLZ(int i) {
        String wordOfOneWord;
        InterfaceC21579719Qq interfaceC21579719Qq;
        if (i == LJJLJ()) {
            return;
        }
        if (i != 0) {
            List<? extends InterfaceC21579719Qq> list = this.f10046t;
            if (list != null && (interfaceC21579719Qq = (InterfaceC21579719Qq) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                wordOfOneWord = interfaceC21579719Qq.getWordOfOneWord();
            } else {
                wordOfOneWord = null;
            }
            if (C968260bC9.LIZIZ(wordOfOneWord)) {
                return;
            }
        }
        LJJLIIIJLJLI(i, 1);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchGoldChangeEvent(C1166560gLz searchGoldChangeEvent) {
        Intrinsics.checkNotNullParameter(searchGoldChangeEvent, "searchGoldChangeEvent");
        if (!C1104540ejx.LIZ()) {
            return;
        }
        C1166630gM6 c1166630gM6 = searchGoldChangeEvent.LIZ;
        if (c1166630gM6 != null && !C1164580gIn.LIZ(c1166630gM6)) {
            return;
        }
        getQuery().LJIIJ(R.id.xac).LJIIL();
        this.q = "0";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchGoldFinishEvent(C1166530gLw searchGoldFinishEvent) {
        String wordOfOneWord;
        Intrinsics.checkNotNullParameter(searchGoldFinishEvent, "searchGoldFinishEvent");
        if (!C1104540ejx.LIZ()) {
            return;
        }
        String str = searchGoldFinishEvent.LIZ;
        InterfaceC21579719Qq interfaceC21579719Qq = this.s;
        if (interfaceC21579719Qq != null) {
            wordOfOneWord = interfaceC21579719Qq.getWordOfOneWord();
        } else {
            wordOfOneWord = null;
        }
        if (Intrinsics.areEqual(str, wordOfOneWord)) {
            getQuery().LJIIJ(R.id.xac).LJIIL();
            this.q = "0";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL(java.util.Map r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r5.getQuery()
            r0 = 2131369336(0x7f0a1d78, float:1.8358647E38)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r1.LJIIJ(r0)
            android.view.View r3 = r0.LJJIJL()
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L47
            int r2 = r3.getWidth()
            android.text.TextPaint r1 = r3.getPaint()
            java.lang.CharSequence r0 = r3.getText()
            java.lang.String r0 = r0.toString()
            float r1 = r1.measureText(r0)
            float r0 = (float) r2
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L48
            java.lang.CharSequence r4 = r3.getText()
            java.lang.String r0 = "getText(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r3 = 2
            r2 = 0
            java.lang.String r1 = "…"
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r4, r1, r0, r3, r2)
            if (r0 != 0) goto L48
            java.lang.String r1 = "0"
        L42:
            java.lang.String r0 = "is_long"
            r6.put(r0, r1)
        L47:
            return
        L48:
            java.lang.String r1 = "1"
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter.LJJJLIIL(java.util.Map):void");
    }

    public final Map<String, String> LJJLJLI(Aweme aweme) {
        String strLJIIIIZZ;
        boolean z;
        try {
            if (FeedSearchBarPuredDismissAB.LIZ(aweme, Boolean.FALSE)) {
                return new HashMap();
            }
            SearchBarModel searchBarModel = this.C;
            if (searchBarModel != null) {
                strLJIIIIZZ = searchBarModel.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            if (strLJIIIIZZ == null || strLJIIIIZZ.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return new HashMap();
            }
            Object objFromJson = GsonUtil.getGson().fromJson(strLJIIIIZZ, new TypeToken<Map<String, ? extends String>>() { // from class: X.088S
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (Map) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee13", "gexlma", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAwemeSearchEvent(C1162900gG5 c1162900gG5) {
        String aid;
        if (c1162900gG5 == null) {
            return;
        }
        String str = c1162900gG5.LIZJ;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String wordOfOneWord = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str, aid)) {
            return;
        }
        int i = MultiAimBarRefreshTimingOptExp.LIZ;
        if (((Boolean) MultiAimBarRefreshTimingOptExp.LIZLLL.getValue()).booleanValue()) {
            String str2 = c1162900gG5.LIZ;
            InterfaceC21579719Qq interfaceC21579719Qq = this.s;
            if (interfaceC21579719Qq != null) {
                wordOfOneWord = interfaceC21579719Qq.getWordOfOneWord();
            }
            if (Intrinsics.areEqual(str2, wordOfOneWord)) {
                LJZI();
                return;
            }
            return;
        }
        if (((Boolean) MultiAimBarRefreshTimingOptExp.LIZJ.getValue()).booleanValue()) {
            if (!Intrinsics.areEqual(c1162900gG5.LIZIZ, "related_search_anchor_v2")) {
                return;
            }
            LJZI();
        } else {
            if (!Intrinsics.areEqual(c1162900gG5.LIZIZ, "related_search_anchor_v2") && !Intrinsics.areEqual(c1162900gG5.LIZIZ, "comment_related_search") && !Intrinsics.areEqual(c1162900gG5.LIZIZ, "comment_named_entity_search")) {
                return;
            }
            LJZI();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchIntermediateGuessWordEvent(C086R c086r) {
        String strOptString;
        if (c086r == null || MultiAimBarRefreshTimingOptExp.LIZIZ) {
            return;
        }
        String str = c086r.LIZ;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String aid = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        }
        if (Intrinsics.areEqual(str, aid)) {
            try {
                JSONObject jSONObject = c086r.LIZIZ;
                if (jSONObject != null && (strOptString = jSONObject.optString("search_extra")) != null && strOptString.length() != 0 && Intrinsics.areEqual(new JSONObject(strOptString).optString("words_type"), "qrec_sar")) {
                    LJZI();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee13", "oseaint11gue1woe", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    public final void LJLIL(Integer num) {
        TextView textView;
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobShowEventUpload: barName=");
        sb.append(this.B);
        sb.append(", class=");
        sb.append(getClass().getName());
        C1181130gjU.LIZJ("FeedSearchBaseBar", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(this.B)) {
            return;
        }
        View viewLJJIJL = getQuery().LJIIJ(R.id.content).LJJIJL();
        Long l = null;
        if (viewLJJIJL instanceof TextView) {
            textView = (TextView) viewLJJIJL;
        } else {
            textView = null;
        }
        String strLIZLLL = LeftBottomBarHelper.LIZLLL(textView);
        String str = "";
        if (num != null && (strLIZLLL = num.toString()) == null) {
            strLIZLLL = "";
        }
        String strLJJIIZ = C16EO.LJJIIZ(this.i, LJJIJLIJ());
        if (strLJJIIZ == null) {
            strLJJIIZ = "";
        }
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        String str3 = this.B;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
            aid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            l = awemeLJJIJLIJ2.authorUserId;
        }
        C1320800kMl.LJ(str, str3, aid, String.valueOf(l), strLIZLLL, strLJJIIZ, null, new ALambdaS912S0100000_28(this, 130));
    }

    public final void LLD(AsyncQuery asyncQuery) {
        boolean z;
        String str;
        String strLJIIIZ;
        SuggestWord suggestWordLJIILL;
        String word;
        String strLJIIIZ2;
        String infoOfOneWord;
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBarLJJ;
        List<Text> text;
        String strLIZIZ;
        SuggestOneWordOfSearchCommonBar suggestOneWordOfSearchCommonBar;
        AsyncQuery asyncQueryLJIIJ = asyncQuery.LJIIJ(R.id.title);
        AsyncQuery asyncQueryLJIIJ2 = asyncQuery.LJIIJ(R.id.content);
        SearchBarModel searchBarModel = this.C;
        if (searchBarModel != null && searchBarModel.LJJIIJZLJL()) {
            z = true;
        } else {
            z = false;
        }
        String wordOfOneWord = null;
        String str2 = "";
        if (z) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.ConstTextInverse);
            asyncQueryLJIIJ.LJJIIJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            asyncQueryLJIIJ.LJJIJLIJ(0);
            asyncQueryLJIIJ2.LJJIIJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            asyncQueryLJIIJ2.LJJIJLIJ(0);
            StringBuilder sb = StringBuilderCache.get();
            InterfaceC21579719Qq interfaceC21579719Qq = this.s;
            if ((interfaceC21579719Qq instanceof SuggestOneWordOfSearchCommonBar) && (suggestOneWordOfSearchCommonBar = (SuggestOneWordOfSearchCommonBar) interfaceC21579719Qq) != null) {
                word = suggestOneWordOfSearchCommonBar.getWord();
            } else {
                word = null;
            }
            sb.append(word);
            C21578819Qh c21578819Qh = this.A;
            if (c21578819Qh == null || (strLJIIIZ2 = c21578819Qh.LJIIIZ()) == null) {
                strLJIIIZ2 = "";
            }
            sb.append(strLJIIIZ2);
            String strRelease = StringBuilderCache.release(sb);
            C835720Wjf c835720Wjf = C835720Wjf.LIZ;
            InterfaceC21579719Qq interfaceC21579719Qq2 = this.s;
            if (interfaceC21579719Qq2 != null) {
                infoOfOneWord = interfaceC21579719Qq2.getInfoOfOneWord();
            } else {
                infoOfOneWord = null;
            }
            c835720Wjf.getClass();
            if (infoOfOneWord != null && infoOfOneWord.length() != 0) {
                if (infoOfOneWord != null) {
                    str2 = infoOfOneWord;
                }
                Object objOpt = new JSONObject(str2).opt("exper_query_tag");
                if ((Intrinsics.areEqual(objOpt, "feed_bottom_sub_text_exp") || Intrinsics.areEqual(objOpt, "feed_bottom_sub_icon_exp") || Intrinsics.areEqual(objOpt, "feed_bottom_live_exp")) && (strLIZIZ = C835720Wjf.LIZIZ(18, strRelease)) != null) {
                    strRelease = strLIZIZ;
                }
            }
            SearchBarModel searchBarModel2 = this.C;
            if (searchBarModel2 != null && (uiInfoOfCommonSearchBarLJJ = searchBarModel2.LJJ()) != null && (text = uiInfoOfCommonSearchBarLJJ.getText()) != null) {
                for (Text text2 : text) {
                    if (text2.isTitleText()) {
                        LJJJJZ(text2, asyncQueryLJIIJ, false, null);
                        LJJJJZ(text2, asyncQueryLJIIJ2, true, strRelease);
                    }
                }
                return;
            }
            return;
        }
        SearchBarModel searchBarModel3 = this.C;
        if (searchBarModel3 != null && searchBarModel3.LJIJI() == 1) {
            int iIntValue = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.ConstTextInverse)).intValue();
            SearchBarModel searchBarModel4 = this.C;
            if (searchBarModel4 != null && (suggestWordLJIILL = searchBarModel4.LJIILL()) != null) {
                str = suggestWordLJIILL.hintText;
            } else {
                str = null;
            }
            asyncQueryLJIIJ.LJJIII(str);
            asyncQueryLJIIJ.LJJIIJ(iIntValue);
            asyncQueryLJIIJ.LJJIJLIJ(0);
            StringBuilder sb2 = StringBuilderCache.get();
            InterfaceC21579719Qq interfaceC21579719Qq3 = this.s;
            if (interfaceC21579719Qq3 != null) {
                wordOfOneWord = interfaceC21579719Qq3.getWordOfOneWord();
            }
            sb2.append(wordOfOneWord);
            C21578819Qh c21578819Qh2 = this.A;
            if (c21578819Qh2 != null && (strLJIIIZ = c21578819Qh2.LJIIIZ()) != null) {
                str2 = strLJIIIZ;
            }
            sb2.append(str2);
            asyncQueryLJIIJ2.LJJIII(StringBuilderCache.release(sb2));
            asyncQueryLJIIJ2.LJJIIJ(iIntValue);
            asyncQueryLJIIJ2.LJJIJLIJ(0);
        }
    }

    public final void LL(final int i, final int i2) {
        getQuery().LJJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter$triggerSubViewVisibleForBusinessLayout$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Sequence<View> children;
                AsyncQuery asyncQueryLJIIJ = this.this$0.getQuery().LJIIJ(R.id.w48);
                asyncQueryLJIIJ.LJIIJ(i).LJJIJLIJ(0);
                ViewGroup viewGroup = (ViewGroup) asyncQueryLJIIJ.LJJIJL();
                if (viewGroup != null && (children = ViewGroupKt.getChildren(viewGroup)) != null) {
                    int i3 = i;
                    for (View view : children) {
                        if (view.getId() != i3 && !(view instanceof ViewStub)) {
                            view.setVisibility(8);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJLI(Aweme aweme, Map map) {
        AwemeStarAtlas starAtlasInfo;
        Map<String, String> mapLIZ;
        if (aweme != null && (starAtlasInfo = aweme.getStarAtlasInfo()) != null && starAtlasInfo.getStarAtlasLogExtra() != null && (mapLIZ = AdAppendLogUtils.LJIIIIZZ().LIZ(aweme)) != null) {
            map.putAll(mapLIZ);
        }
    }

    public static void LJJLIL(StringBuilder sb, View view) {
        ViewGroup viewGroup;
        int childCount;
        if (view == null) {
            return;
        }
        sb.append(view.toString());
        if (!(view instanceof ViewGroup) || (childCount = (viewGroup = (ViewGroup) view).getChildCount()) <= 0) {
            return;
        }
        int i = 0;
        do {
            LJJLIL(sb, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
            i++;
        } while (i < childCount);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        SearchBarModel.SubClassType subClassType;
        Aweme aweme;
        VideoItemParams videoItemParams;
        VideoItemParams videoItemParams2;
        super.mustBind(qModel, qUIManager);
        if (SearchBarVisibilityOpt.LIZIZ()) {
            String eventType = null;
            if (this instanceof C19QY) {
                subClassType = SearchBarModel.SubClassType.COMMON;
            } else if (this instanceof C19QW) {
                subClassType = SearchBarModel.SubClassType.NORMAL;
            } else {
                subClassType = null;
            }
            boolean z = qModel instanceof VideoItemParams;
            if (z && (videoItemParams2 = (VideoItemParams) qModel) != null) {
                aweme = videoItemParams2.getAweme();
            } else {
                aweme = null;
            }
            if (z && (videoItemParams = (VideoItemParams) qModel) != null) {
                eventType = videoItemParams.getEventType();
            }
            if (subClassType != null && aweme != null && eventType != null) {
                LJJLIIIJ(subClassType, aweme, eventType);
            }
        }
    }

    public static Map LJJL(String str, Map map) {
        SearchEntrancePoiConfig searchEntrancePoiConfig;
        if (NearbyPageSourceHelper.INSTANCE.isFromNearbyWithSingleStyle(str) || (searchEntrancePoiConfig = SearchEntrancePoiConfSettings.INSTANCE.getSearchEntrancePoiConfig(str)) == null) {
            return map;
        }
        String innerStreamSelfEnterFrom = searchEntrancePoiConfig.getInnerStreamSelfEnterFrom();
        if (innerStreamSelfEnterFrom == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_video_detail");
            innerStreamSelfEnterFrom = StringBuilderCache.release(sb);
        }
        String strLJIJI = C2401111IsM.LIZIZ.LJIJI();
        if (!searchEntrancePoiConfig.getInnerStreamShouldAppendEnterFromSecond() || strLJIJI == null || strLJIJI.length() == 0) {
            strLJIJI = "video_detail";
        }
        map.put("enter_from", innerStreamSelfEnterFrom);
        map.put("enter_from_second", strLJIJI);
        return map;
    }

    public final void LJJJZ(Aweme aweme, Map map) {
        long j;
        PlayProgressStruct playProgressStruct;
        SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBar;
        SuggestWordOfSearchCommonBarExtraInfo extraInfo;
        String respFrom;
        map.put("is_coin", this.q);
        String str = this.F;
        if (str == null) {
            str = "";
        }
        map.put("impr_id", str);
        InterfaceC20352514dc interfaceC20352514dc = this.z;
        if ((interfaceC20352514dc instanceof SuggestWordOfSearchCommonBar) && (suggestWordOfSearchCommonBar = (SuggestWordOfSearchCommonBar) interfaceC20352514dc) != null && (extraInfo = suggestWordOfSearchCommonBar.getExtraInfo()) != null && (respFrom = extraInfo.getRespFrom()) != null) {
            map.put("resp_from", respFrom);
        }
        if (aweme != null && (playProgressStruct = aweme.playProgress) != null) {
            j = playProgressStruct.playProgress;
        } else {
            j = 0;
        }
        map.put("video_play_duration", String.valueOf(j));
    }

    public final void LJJLIIIJILLIZJL(AsyncQuery asyncQuery, int i) {
        if (asyncQuery != null) {
            if (i != 0) {
                if (i == 8) {
                    asyncQuery.LJIIJ(R.id.yyj).LJIIL();
                    asyncQuery.LJIIJ(R.id.dl_).LJIIL();
                    return;
                }
                return;
            }
            SearchBarModel searchBarModel = this.C;
            if (searchBarModel != null && searchBarModel.LJJII()) {
                asyncQuery.LJJ(new ALambdaS529S0200000_4(this, asyncQuery, 57));
            } else {
                AsyncQuery asyncQueryLJIIJ = asyncQuery.LJIIJ(R.id.yyj);
                asyncQueryLJIIJ.LJIILIIL(R.drawable.__res_0x7f0813f4);
                asyncQueryLJIIJ.LJJIJLIJ(0);
            }
            asyncQuery.LJIIJ(R.id.dl_).LJJIJLIJ(0);
        }
    }

    public final void LJJLIIJ(int i, int i2) {
        int size;
        InterfaceC21579719Qq interfaceC21579719Qq;
        InterfaceC21579719Qq interfaceC21579719Qq2;
        InterfaceC21579719Qq interfaceC21579719Qq3;
        int iLJJLJ = LJJLJ();
        List<? extends InterfaceC21579719Qq> list = this.f10046t;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        boolean zBooleanValue = ((Boolean) SearchFeedBarChangeWordPollingExperiment.LIZ.getValue()).booleanValue();
        if (zBooleanValue && i >= size) {
            i = 0;
        }
        while (i < size) {
            if (i != iLJJLJ) {
                String wordOfOneWord = null;
                if (zBooleanValue) {
                    if (i == 0) {
                        LJJLIIIJLJLI(i, i2);
                        return;
                    }
                    if (i == size - 1) {
                        List<? extends InterfaceC21579719Qq> list2 = this.f10046t;
                        if (list2 != null && (interfaceC21579719Qq3 = (InterfaceC21579719Qq) CollectionsKt___CollectionsKt.getOrNull(list2, i)) != null) {
                            wordOfOneWord = interfaceC21579719Qq3.getWordOfOneWord();
                        }
                        if (!C968260bC9.LIZIZ(wordOfOneWord)) {
                            LJJLIIIJLJLI(i, i2);
                            return;
                        } else if (iLJJLJ != 0) {
                            LJJLIIIJLJLI(0, i2);
                            return;
                        }
                    } else {
                        List<? extends InterfaceC21579719Qq> list3 = this.f10046t;
                        if (list3 != null && (interfaceC21579719Qq2 = (InterfaceC21579719Qq) CollectionsKt___CollectionsKt.getOrNull(list3, i)) != null) {
                            wordOfOneWord = interfaceC21579719Qq2.getWordOfOneWord();
                        }
                        if (!C968260bC9.LIZIZ(wordOfOneWord)) {
                            LJJLIIIJLJLI(i, i2);
                            return;
                        }
                    }
                } else {
                    List<? extends InterfaceC21579719Qq> list4 = this.f10046t;
                    if (list4 != null && (interfaceC21579719Qq = (InterfaceC21579719Qq) CollectionsKt___CollectionsKt.getOrNull(list4, i)) != null) {
                        wordOfOneWord = interfaceC21579719Qq.getWordOfOneWord();
                    }
                    if (!C968260bC9.LIZIZ(wordOfOneWord)) {
                        LJJLIIIJLJLI(i, i2);
                        return;
                    }
                }
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJLLL(X.InterfaceC21579719Qq r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter.LJLJLLL(X.19Qq, java.lang.String):void");
    }

    public final void LJJLIIIJLJLI(final int i, final int i2) {
        final int height;
        int height2;
        final ImageView imageView;
        int height3;
        int height4;
        if (((Boolean) SearchFeedBarAnimationOptExperimentV2.LIZ.getValue()).booleanValue()) {
            View viewLJJIJL = getQuery().LJIIJ(R.id.content_container).LJJIJL();
            if (viewLJJIJL != null && (imageView = (ImageView) getQuery().LJIIJ(R.id.e5q).LJJIJL()) != null) {
                try {
                    final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{getQuery().LJIIJ(R.id.yyj).LJJIJL(), getQuery().LJIIJ(R.id.title).LJJIJL(), getQuery().LJIIJ(R.id.dl_).LJJIJL(), getQuery().LJIIJ(R.id.content).LJJIJL(), getQuery().LJIIJ(R.id.w48).LJJIJL()});
                    Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{getQuery().LJIIJ(R.id.yyj).LJJIJL(), getQuery().LJIIJ(R.id.title).LJJIJL(), getQuery().LJIIJ(R.id.content).LJJIJL()}).iterator();
                    if (it.hasNext()) {
                        View view = (View) it.next();
                        if (view != null) {
                            height3 = view.getHeight();
                        } else {
                            height3 = 0;
                        }
                        while (it.hasNext()) {
                            View view2 = (View) it.next();
                            if (view2 != null) {
                                height4 = view2.getHeight();
                            } else {
                                height4 = 0;
                            }
                            if (height3 < height4) {
                                height3 = height4;
                            }
                        }
                        int iCoerceIn = RangesKt___RangesKt.coerceIn(height3, 0, Math.max(viewLJJIJL.getHeight(), 0));
                        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewLJJIJL.getWidth(), viewLJJIJL.getHeight(), Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        viewLJJIJL.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, imageView.getLeft(), imageView.getTop(), imageView.getWidth(), imageView.getHeight());
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                        imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                        imageView.setVisibility(0);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(200L);
                        valueAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.32d, 0.0d, 0.67d, 0.0d));
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(iCoerceIn, imageView, 14));
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat2.setDuration(400L);
                        valueAnimatorOfFloat2.setInterpolator(new InterpolatorC699100RNp(0.65d, 0.0d, 0.35d, 1.0d));
                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(imageView, 151));
                        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat3.setDuration(400L);
                        valueAnimatorOfFloat3.setInterpolator(new InterpolatorC699100RNp(0.65d, 0.0d, 0.35d, 1.0d));
                        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS20S0101000_1(iCoerceIn, listListOf, 13));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.19Qj
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                InterfaceC21579719Qq interfaceC21579719Qq;
                                FeedSearchBaseBarPresenter feedSearchBaseBarPresenter = this.a;
                                int i3 = i;
                                feedSearchBaseBarPresenter.f10044J = i3;
                                SearchBarModel searchBarModel = feedSearchBaseBarPresenter.C;
                                if (searchBarModel != null) {
                                    searchBarModel.LIZIZ = i3;
                                }
                                imageView.setVisibility(0);
                                List<? extends InterfaceC21579719Qq> list = this.a.f10046t;
                                if (list != null && (interfaceC21579719Qq = (InterfaceC21579719Qq) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                                    FeedSearchBaseBarPresenter feedSearchBaseBarPresenter2 = this.a;
                                    feedSearchBaseBarPresenter2.s = interfaceC21579719Qq;
                                    int i4 = i2;
                                    SearchMultiBarModel searchMultiBarModel = feedSearchBaseBarPresenter2.D;
                                    if (searchMultiBarModel != null) {
                                        searchMultiBarModel.LIZJ = System.currentTimeMillis();
                                    }
                                    SearchMultiBarModel searchMultiBarModel2 = feedSearchBaseBarPresenter2.D;
                                    if (searchMultiBarModel2 != null) {
                                        searchMultiBarModel2.LIZLLL = i4;
                                    }
                                    FeedSearchBaseBarPresenter feedSearchBaseBarPresenter3 = this.a;
                                    feedSearchBaseBarPresenter3.getClass();
                                    AsyncService.Companion.from(ISearchService.class).execute(new ALambdaS928S0100000_44(feedSearchBaseBarPresenter3, 128));
                                    feedSearchBaseBarPresenter3.LLD(feedSearchBaseBarPresenter3.getQuery());
                                    FeedSearchBaseBarPresenter feedSearchBaseBarPresenter4 = this.a;
                                    InterfaceC21579719Qq interfaceC21579719Qq2 = feedSearchBaseBarPresenter4.s;
                                    if (interfaceC21579719Qq2 != null) {
                                        Aweme awemeLJJIJLIJ = feedSearchBaseBarPresenter4.LJJIJLIJ();
                                        FeedSearchBaseBarPresenter feedSearchBaseBarPresenter5 = this.a;
                                        FeedSearchBaseBarPresenter.LJLJJL(feedSearchBaseBarPresenter4, awemeLJJIJLIJ, interfaceC21579719Qq2, feedSearchBaseBarPresenter5.h, null, null, null, null, feedSearchBaseBarPresenter5.r, 120);
                                    }
                                }
                            }
                        });
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0e22
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                imageView.setVisibility(4);
                                imageView.setTranslationY(0.0f);
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.recycle();
                                this.N = null;
                            }
                        });
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0e21
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                imageView.setVisibility(4);
                                imageView.setTranslationY(0.0f);
                                for (View view3 : listListOf) {
                                    if (view3 != null) {
                                        view3.setTranslationY(0.0f);
                                    }
                                }
                                for (View view4 : listListOf) {
                                    if (view4 != null) {
                                        view4.setAlpha(1.0f);
                                    }
                                }
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.recycle();
                                this.N = null;
                            }
                        });
                        AnimatorSet animatorSet2 = this.N;
                        if (animatorSet2 != null) {
                            animatorSet2.cancel();
                        }
                        this.N = animatorSet;
                        animatorSet.start();
                        return;
                    }
                    throw new NoSuchElementException();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee13", "changeBarInfoMultiAimV3", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return;
                }
            }
            return;
        }
        this.f10044J = i;
        SearchBarModel searchBarModel = this.C;
        if (searchBarModel != null) {
            searchBarModel.LIZIZ = i;
        }
        final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{getQuery().LJIIJ(R.id.yyj).LJJIJL(), getQuery().LJIIJ(R.id.title).LJJIJL(), getQuery().LJIIJ(R.id.dl_).LJJIJL(), getQuery().LJIIJ(R.id.content).LJJIJL(), getQuery().LJIIJ(R.id.w48).LJJIJL()});
        Iterator it2 = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{getQuery().LJIIJ(R.id.title).LJJIJL(), getQuery().LJIIJ(R.id.content).LJJIJL()}).iterator();
        if (it2.hasNext()) {
            View view3 = (View) it2.next();
            if (view3 != null) {
                height = view3.getHeight();
            } else {
                height = 0;
            }
            while (it2.hasNext()) {
                View view4 = (View) it2.next();
                if (view4 != null) {
                    height2 = view4.getHeight();
                } else {
                    height2 = 0;
                }
                if (height < height2) {
                    height = height2;
                }
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat4.setDuration(400L);
            valueAnimatorOfFloat4.setInterpolator(new InterpolatorC699100RNp(0.32d, 0.0d, 0.67d, 0.0d));
            valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.03kA
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Object animatedValue = v.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    if (booleanRef.element) {
                        valueAnimatorOfFloat4.cancel();
                        return;
                    }
                    List<View> list = listListOf2;
                    int i3 = height;
                    for (View view5 : list) {
                        if (view5 != null) {
                            view5.setTranslationY((-i3) * fFloatValue);
                        }
                    }
                }
            });
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat5.setDuration(200L);
            valueAnimatorOfFloat5.setInterpolator(new InterpolatorC699100RNp(0.65d, 0.0d, 0.35d, 1.0d));
            valueAnimatorOfFloat5.addUpdateListener(new AUListenerS189S0100000_1(listListOf2, 150));
            Intrinsics.checkNotNull(valueAnimatorOfFloat5);
            final int i3 = height;
            C902903Ya.LIZ(valueAnimatorOfFloat5, new Function1<Animator, Unit>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter$changeBarInfoMultiAimV2$outOpacityAnimator$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
                    InterfaceC21579719Qq interfaceC21579719Qq;
                    booleanRef.element = true;
                    List<? extends InterfaceC21579719Qq> list = this.f10046t;
                    if (list != null && (interfaceC21579719Qq = (InterfaceC21579719Qq) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                        FeedSearchBaseBarPresenter feedSearchBaseBarPresenter = this;
                        int i4 = i2;
                        feedSearchBaseBarPresenter.s = interfaceC21579719Qq;
                        SearchMultiBarModel searchMultiBarModel = feedSearchBaseBarPresenter.D;
                        if (searchMultiBarModel != null) {
                            searchMultiBarModel.LIZJ = System.currentTimeMillis();
                        }
                        SearchMultiBarModel searchMultiBarModel2 = feedSearchBaseBarPresenter.D;
                        if (searchMultiBarModel2 != null) {
                            searchMultiBarModel2.LIZLLL = i4;
                        }
                        AsyncService.Companion.from(ISearchService.class).execute(new ALambdaS928S0100000_44(feedSearchBaseBarPresenter, 128));
                        feedSearchBaseBarPresenter.LLD(feedSearchBaseBarPresenter.getQuery());
                        InterfaceC21579719Qq interfaceC21579719Qq2 = feedSearchBaseBarPresenter.s;
                        if (interfaceC21579719Qq2 != null) {
                            FeedSearchBaseBarPresenter.LJLJJL(feedSearchBaseBarPresenter, feedSearchBaseBarPresenter.LJJIJLIJ(), interfaceC21579719Qq2, feedSearchBaseBarPresenter.h, null, null, null, null, feedSearchBaseBarPresenter.r, 120);
                        }
                    }
                    List<View> list2 = listListOf2;
                    int i5 = i3;
                    for (View view5 : list2) {
                        if (view5 != null) {
                            view5.setTranslationY(i5 * 0.5f);
                            view5.setAlpha(1.0f);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat6.setDuration(400L);
            valueAnimatorOfFloat6.setInterpolator(new InterpolatorC699100RNp(0.65d, 0.0d, 0.35d, 1.0d));
            valueAnimatorOfFloat6.addUpdateListener(new AUListenerS20S0201000_1(height, listListOf2, booleanRef, 3));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(valueAnimatorOfFloat6, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
            C902903Ya.LIZ(animatorSet3, new ALambdaS928S0100000_44(this, 129));
            AnimatorSet animatorSet4 = this.N;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
            this.N = animatorSet3;
            animatorSet3.start();
            return;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016d  */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(android.view.View r20, com.ss.android.ugc.aweme.kiwi.model.QModel r21) {
        /*
            Method dump skipped, instructions count: 1147
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter.LJJJIL(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public static void LJLLLLLL(TextView textView, int i, float f) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f);
    }

    public final void LJLLL(int i, int i2, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final boolean LJLZ(SearchBarModel.SubClassType type, Aweme aweme, String eventType) {
        InterfaceC21579719Qq interfaceC21579719Qq;
        boolean zLJJIIZI;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LJJLIIIJ(type, aweme, eventType);
        SearchBarModel searchBarModel = this.C;
        if (searchBarModel == null || (interfaceC21579719Qq = this.s) == null) {
            return false;
        }
        boolean zLIZ = SearchBarVisibilityOpt.LIZ();
        Lazy<LruCache<String, Boolean>> lazy = SearchBarModel.LIZJ;
        if (zLIZ) {
            C19QS.LIZIZ(searchBarModel, aweme, eventType, interfaceC21579719Qq);
            zLJJIIZI = C19QX.LIZLLL(type, aweme, interfaceC21579719Qq);
        } else {
            zLJJIIZI = searchBarModel.LJJIIZI(aweme);
            C19QS.LIZIZ(searchBarModel, aweme, eventType, interfaceC21579719Qq);
        }
        if (!zLJJIIZI) {
            return false;
        }
        return true;
    }

    public final void LJJLIIIIJ(AsyncQuery asyncQuery, int i, boolean z) {
        if (asyncQuery != null) {
            if (i != 0) {
                if (i == 1) {
                    asyncQuery.LJIIJ(R.id.hp5).LJIIL();
                    return;
                }
                return;
            }
            AsyncQuery asyncQueryLJIIJ = asyncQuery.LJIIJ(R.id.hp5);
            asyncQueryLJIIJ.LJIILIIL(R.drawable.__res_0x7f0813e6);
            asyncQueryLJIIJ.LJJIJLIJ(0);
            asyncQueryLJIIJ.LJFF(new ACListenerS8S0110000_4(this, z, 3));
            try {
                new ALambdaS73S0210000_4(asyncQuery, this, z, 1).invoke();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee13", "cat1finbl", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("FeedSearchBaseBar", e.toString());
            }
        }
    }

    public final void LJJLIIIJ(SearchBarModel.SubClassType subClassType, Aweme aweme, String str) {
        SearchMultiBarModel searchMultiBarModel;
        C21578819Qh c21578819QhLJJI;
        InterfaceC21579719Qq interfaceC21579719QqLJIJJLI;
        SearchBarModel searchBarModel;
        SearchBarModel searchBarModel2;
        String aid;
        String aid2;
        String strRelease;
        String requestId;
        String aid3;
        String aid4;
        this.g = aweme;
        this.F = aweme.getRequestId();
        if (SearchBarVisibilityOpt.LIZ()) {
            C19QZ c19qzLIZIZ = C19QX.LIZIZ(subClassType, aweme);
            this.Q = c19qzLIZIZ.LIZJ;
            InterfaceC20352514dc interfaceC20352514dc = c19qzLIZIZ.LIZ;
            this.z = interfaceC20352514dc;
            this.C = C19QX.LIZ(subClassType, aweme, str, interfaceC20352514dc);
        } else {
            this.z = LJJZZI(LJJIJLIJ());
            this.C = LJJZ(str);
        }
        Lazy<LruCache<String, SearchMultiBarModel>> lazy = SearchMultiBarModel.LJIIIIZZ;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        int i = 0;
        List<InterfaceC21579719Qq> listLJIJJ = null;
        if (SearchFeedBarScrollBackKeepWordFixExperiment.LIZ().getLruMultiBarCacheFixEnable() && awemeLJJIJLIJ != null && (aid = awemeLJJIJLIJ.getAid()) != null && aid.length() > 0) {
            if (SearchFeedBarScrollBackKeepWordFixExperiment.LIZ().getLruMultiBarCachePutOpt() && C21578319Qc.LIZIZ(awemeLJJIJLIJ) == null) {
                searchMultiBarModel = new SearchMultiBarModel();
            } else {
                if (SearchFeedBarScrollBackKeepWordFixExperiment.LIZ().getLruMultiBarCacheKey()) {
                    if (awemeLJJIJLIJ != null) {
                        requestId = awemeLJJIJLIJ.getRequestId();
                    } else {
                        requestId = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("create: multi hashCode: ");
                    sb.append(requestId);
                    sb.append(", cacheKey: ");
                    if (awemeLJJIJLIJ != null) {
                        aid3 = awemeLJJIJLIJ.getAid();
                    } else {
                        aid3 = null;
                    }
                    sb.append(aid3);
                    sb.append('_');
                    sb.append(str);
                    sb.append('_');
                    sb.append(requestId);
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    if (awemeLJJIJLIJ != null) {
                        aid4 = awemeLJJIJLIJ.getAid();
                    } else {
                        aid4 = null;
                    }
                    sb2.append(aid4);
                    sb2.append('_');
                    sb2.append(str);
                    sb2.append('_');
                    sb2.append(requestId);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    if (awemeLJJIJLIJ != null) {
                        aid2 = awemeLJJIJLIJ.getAid();
                    } else {
                        aid2 = null;
                    }
                    sb3.append(aid2);
                    sb3.append('_');
                    sb3.append(str);
                    strRelease = StringBuilderCache.release(sb3);
                }
                Lazy<LruCache<String, SearchMultiBarModel>> lazy2 = SearchMultiBarModel.LJIIIIZZ;
                searchMultiBarModel = lazy2.getValue().get(strRelease);
                if (searchMultiBarModel == null) {
                    searchMultiBarModel = new SearchMultiBarModel();
                    lazy2.getValue().put(strRelease, searchMultiBarModel);
                }
            }
        } else {
            searchMultiBarModel = new SearchMultiBarModel();
        }
        this.D = searchMultiBarModel;
        SearchBarModel searchBarModel3 = this.C;
        if (searchBarModel3 != null) {
            i = searchBarModel3.LIZIZ;
        }
        this.f10044J = i;
        if (searchBarModel3 != null) {
            searchBarModel3.LIZIZ = i;
            c21578819QhLJJI = searchBarModel3.LJJI();
        } else {
            c21578819QhLJJI = null;
        }
        this.A = c21578819QhLJJI;
        if (SearchBarVisibilityOpt.LIZ()) {
            this.s = C19QX.LIZJ(this.z, this.C);
        } else {
            InterfaceC20352514dc interfaceC20352514dc2 = this.z;
            if (interfaceC20352514dc2 != null && (searchBarModel = this.C) != null) {
                interfaceC21579719QqLJIJJLI = searchBarModel.LJIJJLI(interfaceC20352514dc2);
            } else {
                interfaceC21579719QqLJIJJLI = null;
            }
            this.s = interfaceC21579719QqLJIJJLI;
        }
        InterfaceC20352514dc interfaceC20352514dc3 = this.z;
        if (interfaceC20352514dc3 != null && (searchBarModel2 = this.C) != null) {
            listLJIJJ = searchBarModel2.LJIJJ(interfaceC20352514dc3);
        }
        this.f10046t = listLJIJJ;
    }

    public final void LJLLJ(View view, int i, float f, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = MathKt__MathJVMKt.roundToInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f);
        layoutParams.width = MathKt__MathJVMKt.roundToInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f A[Catch: all -> 0x00c3, TryCatch #0 {all -> 0x00c3, blocks: (B:2:0x0000, B:4:0x0006, B:7:0x0012, B:10:0x001f, B:11:0x0026, B:13:0x0031, B:15:0x0037, B:17:0x003f, B:19:0x0047, B:21:0x0063, B:23:0x0067, B:24:0x007f, B:26:0x008d, B:28:0x0095, B:29:0x009f, B:20:0x005e, B:33:0x00aa, B:35:0x00bf, B:34:0x00b5, B:8:0x0016), top: B:40:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJZ(com.ss.ugc.aweme.Text r5, com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r6, boolean r7, java.lang.String r8) {
        /*
            java.lang.String r0 = r5.getColor()     // Catch: java.lang.Throwable -> Lc3
            if (r0 == 0) goto Lf
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Throwable -> Lc3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lc3
            goto L10
        Lf:
            r1 = 0
        L10:
            if (r7 == 0) goto L16
            r6.LJJIII(r8)     // Catch: java.lang.Throwable -> Lc3
            goto L1d
        L16:
            java.lang.String r0 = r5.getText()     // Catch: java.lang.Throwable -> Lc3
            r6.LJJIII(r0)     // Catch: java.lang.Throwable -> Lc3
        L1d:
            if (r1 == 0) goto L26
            int r0 = r1.intValue()     // Catch: java.lang.Throwable -> Lc3
            r6.LJJIIJ(r0)     // Catch: java.lang.Throwable -> Lc3
        L26:
            r3 = 0
            r6.LJJIJLIJ(r3)     // Catch: java.lang.Throwable -> Lc3
            int r4 = r5.getFont()     // Catch: java.lang.Throwable -> Lc3
            r2 = 1
            if (r4 == 0) goto L5e
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.FeedSearchComponentFontModeV3Exp.LIZ()     // Catch: java.lang.Throwable -> Lc3
            if (r0 == 0) goto L7f
            X.19cc r1 = X.C21620319cc.LIZIZ     // Catch: java.lang.Throwable -> Lc3
            boolean r0 = r1.LJ()     // Catch: java.lang.Throwable -> Lc3
            if (r0 == 0) goto L7f
            X.0bgk r1 = r1.LJFF()     // Catch: java.lang.Throwable -> Lc3
            com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode.SCALE_115     // Catch: java.lang.Throwable -> Lc3
            if (r1 != r0) goto L63
            r0 = 15
            float r1 = (float) r0     // Catch: java.lang.Throwable -> Lc3
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()     // Catch: java.lang.Throwable -> Lc3
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()     // Catch: java.lang.Throwable -> Lc3
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)     // Catch: java.lang.Throwable -> Lc3
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)     // Catch: java.lang.Throwable -> Lc3
            float r0 = (float) r0     // Catch: java.lang.Throwable -> Lc3
            r6.LJJIJ(r0, r2)     // Catch: java.lang.Throwable -> Lc3
        L5e:
            boolean r0 = r5.isBoldStyle()     // Catch: java.lang.Throwable -> Lc3
            goto La5
        L63:
            com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode.SCALE_130     // Catch: java.lang.Throwable -> Lc3
            if (r1 != r0) goto L5e
            r0 = 17
            float r1 = (float) r0     // Catch: java.lang.Throwable -> Lc3
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()     // Catch: java.lang.Throwable -> Lc3
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()     // Catch: java.lang.Throwable -> Lc3
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)     // Catch: java.lang.Throwable -> Lc3
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)     // Catch: java.lang.Throwable -> Lc3
            float r0 = (float) r0     // Catch: java.lang.Throwable -> Lc3
            r6.LJJIJ(r0, r2)     // Catch: java.lang.Throwable -> Lc3
            goto L5e
        L7f:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.FeedSearchComponentFontModeExp.LIZ     // Catch: java.lang.Throwable -> Lc3
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lc3
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> Lc3
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Lc3
            if (r0 == 0) goto L9f
            X.19cc r0 = X.C21620319cc.LIZIZ     // Catch: java.lang.Throwable -> Lc3
            boolean r0 = r0.LIZ()     // Catch: java.lang.Throwable -> Lc3
            if (r0 == 0) goto L9f
            float r1 = (float) r4     // Catch: java.lang.Throwable -> Lc3
            float r0 = LJJLL()     // Catch: java.lang.Throwable -> Lc3
            float r1 = r1 * r0
            r6.LJJIJ(r1, r2)     // Catch: java.lang.Throwable -> Lc3
            goto L5e
        L9f:
            r1 = 2
            float r0 = (float) r4     // Catch: java.lang.Throwable -> Lc3
            r6.LJJIJ(r0, r1)     // Catch: java.lang.Throwable -> Lc3
            goto L5e
        La5:
            java.lang.String r1 = "defaultFromStyle(...)"
            if (r0 == 0) goto Laa
            goto Lb5
        Laa:
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r3)     // Catch: java.lang.Throwable -> Lc3
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)     // Catch: java.lang.Throwable -> Lc3
            r6.LJJIJIIJIL(r0)     // Catch: java.lang.Throwable -> Lc3
            goto Lbf
        Lb5:
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r2)     // Catch: java.lang.Throwable -> Lc3
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)     // Catch: java.lang.Throwable -> Lc3
            r6.LJJIJIIJIL(r0)     // Catch: java.lang.Throwable -> Lc3
        Lbf:
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> Lc3
            return
        Lc3:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.q.pre.fee13"
            java.lang.String r2 = "adjtevofasq"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter.LJJJJZ(com.ss.ugc.aweme.Text, com.ss.android.ugc.aweme.kiwi.util.AsyncQuery, boolean, java.lang.String):void");
    }

    public final Uri.Builder LJJLIIIJJIZ(Aweme aweme, InterfaceC21579719Qq interfaceC21579719Qq, String str, int i) {
        SearchBarModel searchBarModel = this.C;
        Uri.Builder builderAppendQueryParameter = null;
        if (searchBarModel != null) {
            String strLJIL = searchBarModel.LJIL();
            if (searchBarModel.LJJIIJZLJL()) {
                Uri uriLJIJ = searchBarModel.LJIJ(i);
                if (uriLJIJ != null) {
                    builderAppendQueryParameter = uriLJIJ.buildUpon();
                }
            } else {
                builderAppendQueryParameter = new Uri.Builder().scheme("aweme").authority("search").appendQueryParameter("keyword", interfaceC21579719Qq.getWordOfOneWord()).appendQueryParameter("needBack2Origin", searchBarModel.LJIILJJIL()).appendQueryParameter("suggest_words_extra", searchBarModel.LJIIIIZZ()).appendQueryParameter("client_engine_extra", C1IUN.LIZJ.LLLLLL().appendClientEngineExtra(searchBarModel.LJII(interfaceC21579719Qq.getInfoOfOneWord()), aweme));
                if (strLJIL != null && !StringsKt__StringsKt.isBlank(strLJIL)) {
                    builderAppendQueryParameter.appendQueryParameter("type", strLJIL);
                }
            }
            if (builderAppendQueryParameter != null) {
                builderAppendQueryParameter.appendQueryParameter("search_from", C21579119Qk.LIZIZ(aweme)).appendQueryParameter("enter_from", str).appendQueryParameter("enter_bar_from", this.B).appendQueryParameter("search_style", LiveAudienceAvatarConfig.DEFAULT).appendQueryParameter("tab_status", ProfileManager.VERSION);
            }
        }
        return builderAppendQueryParameter;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.router.SmartRoute LJJLIIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme r19, X.InterfaceC21579719Qq r20, java.lang.String r21, int r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter.LJJLIIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme, X.19Qq, java.lang.String, int, java.lang.String):com.bytedance.router.SmartRoute");
    }

    public final void LJLILLLLZI(int i, Aweme aweme, String str, String str2, String str3, String str4) {
        Fragment fragment;
        if (aweme == null || str == null) {
            return;
        }
        ISearchMobEventService iSearchMobEventServiceLLLII = SearchServiceDelegate.LIZIZ.LLLII();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        Map<String, String> mapLJJLJLI = LJJLJLI(aweme);
        LJJJLL(mapLJJLJLI);
        LJJJZ(aweme, mapLJJLJLI);
        if (FeedSearchBarPuredDismissAB.LIZ(aweme, Boolean.FALSE)) {
            mapLJJLJLI.put("is_fake", ProfileManager.VERSION);
        }
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null) {
            fragment = videoItemParamsLJJIZ.fragment;
        } else {
            fragment = null;
        }
        iSearchMobEventServiceLLLII.mobTrendingShow(i, "related_search_anchor_v2", str, aid, str2, str3, str4, mapLJJLJLI, fragment);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJJLL(X.InterfaceC21579719Qq r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.Integer r27, java.lang.Integer r28) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter.LJLJJLL(X.19Qq, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:98|21|(1:45)(32:25|26|(1:34)(2:30|(1:32)(1:33))|100|35|(1:42)(2:39|(1:41))|102|47|53|(1:55)(1:96)|56|(1:58)(1:95)|59|(1:61)|62|(1:64)|65|(1:67)|68|(1:70)|71|(1:75)|76|(1:80)|81|(1:83)(1:94)|84|(1:86)(1:93)|87|(1:89)(1:92)|90|91)|46|102|47|53|(0)(0)|56|(0)(0)|59|(0)|62|(0)|65|(0)|68|(0)|71|(2:73|75)(0)|76|(2:78|80)(0)|81|(0)(0)|84|(0)(0)|87|(0)(0)|90|91) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJLJJL(com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter r17, com.ss.android.ugc.aweme.feed.model.Aweme r18, X.InterfaceC21579719Qq r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.Integer r24, java.lang.String r25, int r26) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter.LJLJJL(com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter, com.ss.android.ugc.aweme.feed.model.Aweme, X.19Qq, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, int):void");
    }
}
