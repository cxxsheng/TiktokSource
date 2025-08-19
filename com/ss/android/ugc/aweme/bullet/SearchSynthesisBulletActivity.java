package com.ss.android.ugc.aweme.bullet;

import X.C00CC;
import X.C02J2;
import X.C050I;
import X.C0Z8X;
import X.C1181120gjT;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1380105Lo;
import X.C1535650pxI;
import X.C1549950qKM;
import X.C1549960qKN;
import X.C1703290uJg;
import X.C19840112dA;
import X.C2217191BjO;
import X.C2217201BjP;
import X.C2217211BjQ;
import X.C2217291BjY;
import X.C2217301BjZ;
import X.C2217411Bjk;
import X.C2217561Bjz;
import X.C2218011Bki;
import X.C2218071Bko;
import X.C2218271Bl8;
import X.C2218281Bl9;
import X.C2218291BlA;
import X.C2218301BlB;
import X.C2218311BlC;
import X.C2218321BlD;
import X.C2218341BlF;
import X.C2218351BlG;
import X.C2218641Blj;
import X.C441710HDq;
import X.C441720HDr;
import X.C817760Vvn;
import X.C853520XTn;
import X.InterfaceC1684850tpw;
import X.InterfaceC2218821Bm1;
import X.InterfaceC2218901Bm9;
import X.InterfaceC441730HDs;
import Y.ACListenerS29S0200000_16;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS58S0200000_47;
import Y.ACListenerS68S0100000_31;
import Y.ACListenerS83S0100000_47;
import Y.AContinuationS687S0100000_42;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.BaseViewService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.keva.Keva;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.bullet.SearchNovelReaderAB;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.ss.android.ugc.aweme.bullet.reader.NovelMenuLayout;
import com.ss.android.ugc.aweme.bullet.transcode.GeckoFetcher;
import com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.SccType;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeBlackList$Novel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeCommonLogicProcessor;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeScc;
import com.ss.android.ugc.aweme.bullet.transcode.ab.CloseTranscodePageWhenHitScc;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeDialogAtFirst;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeFromServer;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeHideDomain;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimize;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeExperiment;
import com.ss.android.ugc.aweme.bullet.transcode.jsb.SearchTranscodeWebViewJSB;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeMoreOptionsItemClickEvent;
import com.ss.android.ugc.aweme.bullet.transcode.net.TranscodingApi;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.bullet.views.BulletLoadView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.NovelTranscodeDefaultEnable;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLandingPageOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWebSearchBarDefaultContent;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWebTranscodingOptimizeEnableAB;
import com.ss.android.ugc.aweme.search.model.Answer;
import com.ss.android.ugc.aweme.search.model.FeedbackItem;
import com.ss.android.ugc.aweme.search.model.FeedbackModel;
import com.ss.android.ugc.aweme.search.model.SearchWebFeedbackModel;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS127S1200000_47;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS8S1310000_31;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class SearchSynthesisBulletActivity extends AbsBulletContainerActivity implements IActivityResult {
    public static final C2218321BlD D = C2218321BlD.LIZ;
    public static boolean E;
    public final C2218341BlF A;
    public final C1549950qKM B;
    public final C1549960qKN C;
    public Map<Integer, View> a = new LinkedHashMap();
    public final String b = "search_bullet";
    public final C2218351BlG c;
    public final C2218281Bl9 d;
    public final C2218291BlA e;
    public final Function1<PageType, Unit> f;
    public final Lazy g;
    public final Lazy h;
    public ActivityResultListener i;
    public final List<InterfaceC1684850tpw> j;
    public C2218301BlB k;
    public final List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8774m;
    public SynthesisTranscodeViewModel n;
    public C2217411Bjk o;
    public C2218271Bl8 p;
    public C1535650pxI q;
    public final TransmitHandler r;
    public C1380105Lo s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8775t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Map<String, TranscodeCommonLogicProcessor> z;

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBid() {
        String bid;
        BulletContext bulletContext = getBulletContext();
        if (bulletContext == null || (bid = bulletContext.getBid()) == null) {
            return "search_synthesis";
        }
        return bid;
    }

    public final BulletContainerView n4() {
        return (BulletContainerView) this.u.getValue();
    }

    public final SearchNovelHelper o4() {
        return (SearchNovelHelper) this.h.getValue();
    }

    public final BulletContainerView q4() {
        return (BulletContainerView) this.v.getValue();
    }

    public final IAccountUserService r4() {
        Object value = this.f8774m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAccountUserService) value;
    }

    public final VideoTranscodeHelper t4() {
        return (VideoTranscodeHelper) this.g.getValue();
    }

    public final C1703290uJg h4() {
        return new C1703290uJg(R.drawable.__res_0x7f083069, "刷新页面", new ALambdaS878S0100000_47(this, 156));
    }

    public final C1703290uJg j4() {
        return new C1703290uJg(R.drawable.__res_0x7f08306b, "投诉举报", new ALambdaS859S0100000_28(this, 35));
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void X4() {
        ISchemaData schemaData;
        C2218291BlA c2218291BlA = this.e;
        String str = this.d.LJ;
        if (str == null) {
            str = "";
        }
        String str2 = this.c.LIZ().getStr();
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            schemaData = bulletContext.getSchemaData();
        } else {
            schemaData = null;
        }
        c2218291BlA.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C2218291BlA.LIZLLL(schemaData, eventMapBuilderNewBuilder);
        Task.call(new C02J2(eventMapBuilderNewBuilder, 2001, str, str2), ThreadPoolHelper.getBackgroundExecutor());
    }

    public final void l5() {
        D.getClass();
        C2218321BlD.LIZ("SearchSynthesisBulletActivity showOriginalBulletContainer", null);
        BulletContainerView bulletContainerViewN4 = n4();
        if (bulletContainerViewN4 != null) {
            bulletContainerViewN4.setVisibility(0);
        }
        BulletContainerView bulletContainerViewQ4 = q4();
        if (bulletContainerViewQ4 != null) {
            bulletContainerViewQ4.setVisibility(8);
        }
    }

    public final void o5() {
        DuxActionSheet.Companion companion = DuxActionSheet.Companion;
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        duxActionSheetBuilder.LIZ = "是否要继续关闭阅读模式";
        duxActionSheetBuilder.LIZIZ = "关闭后可能受不良的广告影响";
        duxActionSheetBuilder.addAction("仅关闭当前页面的阅读模式", null, new ALambdaS983S0100000_47(this, 9));
        duxActionSheetBuilder.addAction("关闭阅读模式", null, new ALambdaS983S0100000_47(this, 10));
        duxActionSheetBuilder.LJ = new ACListenerS53S0100000_16(this, 39);
        duxActionSheetBuilder.build().show(getSupportFragmentManager(), (String) null);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        ContentResolver contentResolver;
        super.onPause();
        C441720HDr c441720HDr = C441710HDq.LIZ;
        C441710HDq.LIZIZ = null;
        C441720HDr c441720HDr2 = C441710HDq.LIZ;
        c441720HDr2.getClass();
        c441720HDr2.LIZ = new WeakReference<>(null);
        try {
            Context applicationContext = getApplicationContext();
            if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                C441710HDq.LIZIZ(contentResolver, c441720HDr2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.bul14", "unregscrcapobs1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.sea11", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bul.sea11", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void v4() {
        String strOptString;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//search");
        smartRouteBuildRoute.withParam("video_ph_word", this.d.LIZJ());
        smartRouteBuildRoute.withParam("group_id", this.d.LIZIZ());
        JSONObject jSONObject = this.d.LJIIIZ;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("search_author_id");
        } else {
            strOptString = null;
        }
        smartRouteBuildRoute.withParam("author_id", strOptString);
        smartRouteBuildRoute.withParam("enter_from", "toutiao_web_detail");
        smartRouteBuildRoute.open();
    }

    public final void B4() {
        View viewRealView;
        String url;
        IKitViewService kitView;
        this.d.LJIIL = false;
        this.d.LJIJJ = true;
        String curUserId = r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        C2218311BlC.LJIIIIZZ(curUserId, true);
        String curUserId2 = r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
        C2218311BlC.LJI(curUserId2, true);
        BulletContainerView bulletContainerView = getBulletContainerView();
        WebView webView = null;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView instanceof WebView) {
            webView = (WebView) viewRealView;
        }
        if (SearchWebTranscodingOptimizeEnableAB.LIZ()) {
            String curUserId3 = r4().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId3, "getCurUserId(...)");
            if (webView == null || (url = webView.getUrl()) == null) {
                url = "";
            }
            C2218311BlC.LJ(curUserId3, url);
        }
        if (webView != null) {
            webView.reload();
        }
        C2218281Bl9 c2218281Bl9 = this.d;
        String str = c2218281Bl9.LJ;
        if (str != null) {
            this.e.getClass();
            C2218291BlA.LJIIIIZZ(c2218281Bl9, str, "turn_on_transcode");
        }
    }

    public final void E4() {
        View viewRealView;
        String url;
        IKitViewService kitView;
        this.d.LJIIL = false;
        C2218281Bl9 c2218281Bl9 = this.d;
        c2218281Bl9.LJIJJ = true;
        c2218281Bl9.LJIJJLI = true;
        String curUserId = r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        C2218311BlC.LJIIIIZZ(curUserId, true);
        String curUserId2 = r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
        C2218311BlC.LJII(curUserId2, true);
        BulletContainerView bulletContainerView = getBulletContainerView();
        WebView webView = null;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView instanceof WebView) {
            webView = (WebView) viewRealView;
        }
        if (SearchWebTranscodingOptimizeEnableAB.LIZ()) {
            String curUserId3 = r4().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId3, "getCurUserId(...)");
            if (webView == null || (url = webView.getUrl()) == null) {
                url = "";
            }
            C2218311BlC.LJ(curUserId3, url);
        }
        if (webView != null) {
            webView.reload();
        }
        C2218281Bl9 c2218281Bl92 = this.d;
        String str = c2218281Bl92.LJ;
        if (str != null) {
            this.e.getClass();
            C2218291BlA.LJIIIIZZ(c2218281Bl92, str, "turn_on_transcode");
        }
    }

    public final boolean X3() {
        String curUserId = r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (!C2218311BlC.LIZIZ(curUserId) && !C2218311BlC.LJFF(r4(), false)) {
            ALog.d(this.b, "SearchSynthesisBulletActivity.checkTransCodeCondition: false ");
            return false;
        }
        if (f5(this.d.LJ)) {
            ALog.d("search_bullet", "SearchSynthesisBulletActivity.checkTransCodeCondition: 732  tempTranscodeOff = true");
            this.d.LJIIL = true;
            ALog.d("search_bullet", "SearchSynthesisBulletActivity.checkTransCodeCondition: shouldNotTranscoding(webUrl) false ");
            return false;
        }
        ALog.d("search_bullet", "SearchSynthesisBulletActivity.checkTransCodeCondition: true ");
        return true;
    }

    public final void hideLoadingView() {
        D.getClass();
        C2218321BlD.LIZ("SearchSynthesisBulletActivity hideLoadingView", null);
        BulletContainerView bulletContainerView = getBulletContainerView();
        if (bulletContainerView != null) {
            bulletContainerView.setLoadingView(this.C);
        }
        BulletContainerView bulletContainerView2 = getBulletContainerView();
        if (bulletContainerView2 != null) {
            bulletContainerView2.dispatchHideLoading();
        }
        BulletContainerView bulletContainerView3 = (BulletContainerView) _$_findCachedViewByID(R.id.bq__res_0x7f0a0f99);
        if (bulletContainerView3 != null) {
            bulletContainerView3.setLoadingView(this.C);
        }
        BulletContainerView bulletContainerView4 = (BulletContainerView) _$_findCachedViewByID(R.id.bq__res_0x7f0a0f99);
        if (bulletContainerView4 != null) {
            bulletContainerView4.dispatchHideLoading();
        }
        this.d.LJJI = false;
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1684850tpw) it.next()).LIZ(false);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        ContentResolver contentResolver;
        boolean z;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C441720HDr c441720HDr = C441710HDq.LIZ;
        C2218341BlF listener = this.A;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C441710HDq.LIZIZ = listener;
        C441720HDr c441720HDr2 = C441710HDq.LIZ;
        c441720HDr2.getClass();
        c441720HDr2.LIZ = new WeakReference<>(this);
        try {
            Context applicationContext = getApplicationContext();
            if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                if (Build.VERSION.SDK_INT > 28) {
                    z = true;
                } else {
                    z = false;
                }
                C441710HDq.LIZ(contentResolver, uri, z, c441720HDr2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.bul14", "regscrcapobs1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void r5() {
        String curUserId = r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (!C2218311BlC.LJIIIZ(curUserId)) {
            D.getClass();
            C2218321BlD.LIZ("SearchSynthesisBulletActivity showVideoTranscodeSuccessToast: should not show", null);
            return;
        }
        ViewGroup rootLayout = getRootLayout();
        if (rootLayout == null) {
            return;
        }
        TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
        WeakReference weakReference = new WeakReference(this);
        C2218281Bl9 params = this.d;
        final ALambdaS878S0100000_47 aLambdaS878S0100000_47 = new ALambdaS878S0100000_47(this, 166);
        transcodeDialog.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TranscodeDialog.LJFF(rootLayout, weakReference, params, "已开启清爽模式", new InterfaceC2218901Bm9() { // from class: X.1BlI
            @Override // X.InterfaceC2218901Bm9
            public final void LIZ() {
                aLambdaS878S0100000_47.invoke();
            }

            @Override // X.InterfaceC2218901Bm9
            public final boolean shouldShow() {
                TranscodeDialog.LIZ.getClass();
                String curUserId2 = TranscodeDialog.LIZ().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                return C2218311BlC.LJIIIZ(curUserId2);
            }

            @Override // X.InterfaceC2218901Bm9
            public final void LIZIZ(boolean z) {
                TranscodeDialog.LIZ.getClass();
                String curUserId2 = TranscodeDialog.LIZ().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_transcode", 1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_video_auto_show_transcode_dialog");
                sb.append(curUserId2);
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean(StringBuilderCache.release(sb), z);
            }
        });
    }

    public final void showLoadingView() {
        D.getClass();
        C2218321BlD.LIZ("SearchSynthesisBulletActivity showLoadingView", null);
        BulletContainerView bulletContainerView = getBulletContainerView();
        if (bulletContainerView != null) {
            bulletContainerView.setLoadingView(this.B);
        }
        BulletContainerView bulletContainerView2 = getBulletContainerView();
        if (bulletContainerView2 != null) {
            bulletContainerView2.dispatchShowLoading();
        }
        BulletContainerView bulletContainerView3 = (BulletContainerView) _$_findCachedViewByID(R.id.bq__res_0x7f0a0f99);
        if (bulletContainerView3 != null) {
            bulletContainerView3.dispatchShowLoading();
        }
        this.d.LJJI = true;
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1684850tpw) it.next()).LIZ(true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [X.1BlF] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.0qKM] */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0qKN] */
    public SearchSynthesisBulletActivity() {
        C2218351BlG c2218351BlG = new C2218351BlG();
        this.c = c2218351BlG;
        this.d = new C2218281Bl9(getBulletContext(), c2218351BlG);
        this.e = C2218291BlA.LIZ;
        this.f = new ALambdaS931S0100000_47(this, 60);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 167));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(73));
        this.j = new ArrayList();
        this.l = new ArrayList();
        this.f8774m = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(389));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchSynthesisBulletActivity_<init>_mainThreadHandler");
        this.r = transmitHandler;
        this.f8775t = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 151));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, BalanceExecutionNormalLow.ID));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 162));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 161));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 159));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 158));
        this.z = new ConcurrentHashMap();
        this.A = new InterfaceC441730HDs() { // from class: X.1BlF
            @Override // X.InterfaceC441730HDs
            public final void onChange(String filePath) throws JSONException {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity;
                C2218271Bl8 c2218271Bl8;
                Float fValueOf;
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                if (this.LIZ.isActive() && (c2218271Bl8 = (searchSynthesisBulletActivity = this.LIZ).p) != null && c2218271Bl8.b) {
                    C2218291BlA c2218291BlA = searchSynthesisBulletActivity.e;
                    C2218281Bl9 params = searchSynthesisBulletActivity.d;
                    if (c2218271Bl8 != null) {
                        fValueOf = Float.valueOf(c2218271Bl8.a);
                    } else {
                        fValueOf = null;
                    }
                    c2218291BlA.getClass();
                    Intrinsics.checkNotNullParameter(params, "params");
                    EventMapBuilder eventMapBuilderLIZ = C2218291BlA.LIZ(params.LIZ);
                    eventMapBuilderLIZ.appendParam("pct", fValueOf);
                    Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_screenshot", FormatExtensionKtKt.toJSONObject(mapBuilder), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "mobSearchScreenshot", "(Lcom/ss/android/ugc/aweme/bullet/transcode/TranscodeParams;Ljava/lang/Float;)V", "0");
                }
            }
        };
        this.B = new BaseViewService() { // from class: X.0qKM
            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final FrameLayout.LayoutParams getErrorViewLayoutParams(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new FrameLayout.LayoutParams(-1, -1);
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new FrameLayout.LayoutParams(-1, -1);
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final IBulletViewProvider.IBulletTitleBarProvider getTitleBarProvider(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return super.getTitleBarProvider(type);
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final ILoadingView createLoadingView(Context context, String type) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(type, "type");
                BulletLoadView bulletLoadView = new BulletLoadView(context, null, 6, 0);
                bulletLoadView.getView();
                bulletLoadView.setBackgroundResource(R.color.white);
                return bulletLoadView;
            }
        };
        this.C = new BaseViewService() { // from class: X.0qKN
            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final FrameLayout.LayoutParams getErrorViewLayoutParams(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new FrameLayout.LayoutParams(-1, -1);
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new FrameLayout.LayoutParams(-1, -1);
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final ILoadingView createLoadingView(Context context, String type) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(type, "type");
                BulletLoadView bulletLoadView = new BulletLoadView(context, null, 6, 0);
                bulletLoadView.getView();
                bulletLoadView.setAlpha(0.0f);
                return bulletLoadView;
            }
        };
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final void onActivityLoadUri() {
        ContextProviderFactory contextProviderFactory;
        D.getClass();
        C2218321BlD.LIZ("SearchSynthesisBulletActivity onActivityLoadUri", null);
        C2218351BlG.LIZJ(this.c, getBulletContext());
        super.onActivityLoadUri();
        Lazy lazy = TranscodeLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("引擎信号：");
        sb.append(this.c.LIZ.getStrDebug());
        TranscodeLog.LIZIZ(this, StringBuilderCache.release(sb), new C19840112dA());
        C2218291BlA.LIZ.getClass();
        ((ConcurrentHashMap) C2218291BlA.LIZJ).put("activity_load_uri_time", String.valueOf(System.currentTimeMillis() - C2218291BlA.LIZIZ));
        if (((Boolean) SearchBulletFullScreenAB.LIZ.getValue()).booleanValue() && this.q != null && (contextProviderFactory = getContextProviderFactory()) != null) {
            contextProviderFactory.registerWeakHolder(C1535650pxI.class, this.q);
        }
        String strLIZLLL = this.d.LIZLLL();
        if (strLIZLLL != null) {
            C2218291BlA c2218291BlA = this.e;
            C2218281Bl9 c2218281Bl9 = this.d;
            c2218291BlA.getClass();
            C2218291BlA.LJIIIIZZ(c2218281Bl9, strLIZLLL, "general_card_click");
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public final void g5() {
        ALog.d("search_bullet", "SearchSynthesisBulletActivity.showNovelTranscodeCloseBottomPanel: 1393 ");
        if (!NovelTranscodeDefaultEnable.LIZ()) {
            DuxActionSheet.Companion companion = DuxActionSheet.Companion;
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11788d);
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f117859);
            duxActionSheetBuilder.LIZ = strLJFF;
            duxActionSheetBuilder.LIZIZ = strLJFF2;
            duxActionSheetBuilder.addAction(C817760Vvn.LJFF(R.string.__res_0x7f117858), null, new ALambdaS983S0100000_47(this, 8));
            duxActionSheetBuilder.LJ = new ACListenerS53S0100000_16(this, 38);
            duxActionSheetBuilder.build().show(getSupportFragmentManager(), (String) null);
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(this, 0);
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(this, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f117858);
        Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
        duxInfoPanelDoubleBtnActionView.configLeftBtn(strLJFF3, new ACListenerS58S0200000_47(this, objectRef, 0));
        String strLJFF4 = C817760Vvn.LJFF(R.string.__res_0x7f1179de);
        Intrinsics.checkNotNullExpressionValue(strLJFF4, "getString(...)");
        duxInfoPanelDoubleBtnActionView.configRightBtn(strLJFF4, new ACListenerS29S0200000_16(this, objectRef, 25));
        duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
        String strLJFF5 = C817760Vvn.LJFF(R.string.__res_0x7f11788d);
        Intrinsics.checkNotNullExpressionValue(strLJFF5, "getString(...)");
        duxInfoPanelView.setTitle(strLJFF5);
        duxInfoPanelView.setDesc(C817760Vvn.LJFF(R.string.__res_0x7f117859));
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.content(duxInfoPanelView);
        builder.allowHeaderFloating(true);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(this, null, null, false, false, 30, null);
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(objectRef, 1501));
        builder.header(basicPanelDefaultHeader);
        builder.LJIILL = true;
        builder.isExpandable(false);
        ?? Build = builder.build();
        objectRef.element = Build;
        Build.show(getSupportFragmentManager(), "");
    }

    public final void initTitleBar() {
        C2218301BlB c2218301BlB;
        D.getClass();
        VectorDrawableCompat vectorDrawableCompat = null;
        C2218321BlD.LIZ("SearchSynthesisBulletActivity initTitleBar", null);
        C2218301BlB c2218301BlB2 = new C2218301BlB(this);
        BDXPageModel uiModel = getUiModel();
        if (uiModel != null) {
            Integer value = uiModel.getNavBarColor().getValue();
            if (value != null) {
                c2218301BlB2.LIZ(R.id._0ni_res_0x7f0aad86).setBackgroundColor(value.intValue());
            }
            Boolean value2 = uiModel.getHideNavBar().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value2, bool)) {
                c2218301BlB2.b = true;
                c2218301BlB2.LIZ(R.id._0ni_res_0x7f0aad86).setBackgroundColor(0);
            }
            Integer value3 = uiModel.getTitleColor().getValue();
            if (value3 != null) {
                int iIntValue = value3.intValue();
                c2218301BlB2.LIZ(R.id.iv_back).setContentDescription("返回");
                ViewCompat.setAccessibilityDelegate(c2218301BlB2.LIZ(R.id.iv_back), new AccessibilityDelegateCompat() { // from class: X.0Lx5
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        info.setClassName(Button.class.getName());
                    }
                });
                AutoRTLImageView autoRTLImageView = (AutoRTLImageView) c2218301BlB2.LIZ(R.id.iv_back);
                VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(c2218301BlB2.getContext().getResources(), R.drawable.__res_0x7f0856db, c2218301BlB2.getContext().getTheme());
                if (vectorDrawableCompatCreate != null) {
                    vectorDrawableCompatCreate.setTint(iIntValue);
                    vectorDrawableCompat = vectorDrawableCompatCreate;
                }
                autoRTLImageView.setImageDrawable(vectorDrawableCompat);
            }
            if (Intrinsics.areEqual(uiModel.getHideBack().getValue(), bool)) {
                ((ImageView) c2218301BlB2.LIZ(R.id.iv_back)).setVisibility(8);
                c2218301BlB2.setSearchBarVisible(false);
            }
            if (((Boolean) VideoTranscodeExperiment.LIZ.getValue()).booleanValue() && !C0Z8X.LIZ(c2218301BlB2.getContext())) {
                ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2218301BlB2, R.id.iv_back)).setImageResource(c2218301BlB2.c);
            }
        }
        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(this.d.LIZJ()) && SearchLandingPageOptimize.LIZ()) {
            String strLIZJ = this.d.LIZJ();
            Intrinsics.checkNotNull(strLIZJ);
            c2218301BlB2.setSearchBarText(strLIZJ);
        } else {
            c2218301BlB2.setSearchBarHint((String) SearchWebSearchBarDefaultContent.LIZ.getValue());
        }
        c2218301BlB2.setBackListener(new ACListenerS83S0100000_47(this, 1));
        c2218301BlB2.setMoreOptionsListener(new ACListenerS83S0100000_47(this, 3));
        c2218301BlB2.setSearchClickListener(new ACListenerS68S0100000_31(this, 9));
        c2218301BlB2.setSearchBarClickListener(new ACListenerS68S0100000_31(this, 10));
        c2218301BlB2.setSearchBarVisible(this.d.LJJ);
        this.k = c2218301BlB2;
        if (!((Boolean) SearchTitleBarFixAB.LIZ.getValue()).booleanValue()) {
            ((ViewGroup) _$_findCachedViewByID(R.id._2au_res_0x7f0ab82b)).addView(this.k, -1, -2);
        }
        if (SearchWebTranscodingOptimizeEnableAB.LIZ() && C0Z8X.LIZ(this) && (c2218301BlB = this.k) != null && !c2218301BlB.b) {
            c2218301BlB.LIZIZ();
            C853520XTn.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), this);
            C853520XTn.LJIILLIIL(this, getWindow(), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBackPressed() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity.onBackPressed():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019d A[PHI: r14
      0x019d: PHI (r14v2 java.lang.String) = (r14v5 java.lang.String), (r14v6 java.lang.String) binds: [B:38:0x0101, B:36:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025a A[LOOP:1: B:94:0x0254->B:96:0x025a, LOOP_END] */
    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() throws org.json.JSONException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity.onDestroy():void");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    public final C1703290uJg c4(String str) {
        return new C1703290uJg(R.drawable.__res_0x7f083064, "复制链接", new ALambdaS221S1100000_47(this, str, 11));
    }

    public final synchronized void v5(String str) {
        this.d.LJJIIJZLJL = true;
        Function1<? super String, Unit> function1 = this.d.LJJIJIIJI;
        if (function1 != null) {
            function1.invoke(str);
        }
        this.d.LJJIJIIJI = null;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final View _$_findCachedViewByID(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void k5(int i) {
        D.getClass();
        C2218321BlD.LIZ("SearchSynthesisBulletActivity showNovelUIWebView", null);
        if (i == 2200) {
            ALog.d(this.b, "hideBulletContainerView");
            BulletContainerView bulletContainerViewQ4 = q4();
            if (bulletContainerViewQ4 != null) {
                bulletContainerViewQ4.setVisibility(0);
            }
            BulletContainerView bulletContainerViewN4 = n4();
            if (bulletContainerViewN4 != null) {
                bulletContainerViewN4.setVisibility(8);
            }
            this.d.LJIILL = true;
        }
    }

    public static boolean e5(String str) {
        String[] strArr = C00CC.LIZ;
        if (strArr != null) {
            for (String str2 : strArr) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchSynthesisBulletActivity shouldNotShowTitleBar() searchTitleBarBlackList: ");
                sb.append(str2);
                ALog.d("LandingPageKit", StringBuilderCache.release(sb));
                if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SearchSynthesisBulletActivity shouldNotShowTitleBar() isTrue: ");
                    sb2.append(str2);
                    ALog.d("LandingPageKit", StringBuilderCache.release(sb2));
                    return true;
                }
            }
        }
        return false;
    }

    public final void P4(final String str) {
        C2218321BlD c2218321BlD = D;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSynthesisBulletActivity loadUrl: url=");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, null);
        if (str != null && str.length() != 0) {
            C2218291BlA c2218291BlA = this.e;
            C2218281Bl9 c2218281Bl9 = this.d;
            c2218291BlA.getClass();
            C2218291BlA.LJIIIIZZ(c2218281Bl9, str, "switch_chapter");
            BulletContainerView bulletContainerView = getBulletContainerView();
            if (bulletContainerView != null) {
                TimonTransmit.android_view_View_post(bulletContainerView, new Runnable() { // from class: X.1Bkg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BulletContainerView bulletContainerView2 = this.a.getBulletContainerView();
                        if (bulletContainerView2 != null) {
                            Uri uriOldToNew = BulletUriBuilder.oldToNew(str);
                            final SearchSynthesisBulletActivity searchSynthesisBulletActivity = this.a;
                            final String str2 = str;
                            bulletContainerView2.loadUri(uriOldToNew, null, null, new IBulletLifeCycle.Base() { // from class: X.1BkY
                                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                public final void onFallback(Uri uri, Throwable e) {
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    super.onFallback(uri, e);
                                    String strLIZIZ = FunctoolsKt.LIZIZ(this);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("current page onFallback: ");
                                    sb2.append(uri);
                                    ALog.d(strLIZIZ, StringBuilderCache.release(sb2));
                                }

                                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                                    View viewRealView;
                                    C2218011Bki c2218011BkiLJ;
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                    super.onKitViewCreate(uri, iKitViewService);
                                    String strLIZIZ = FunctoolsKt.LIZIZ(this);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("current page onKitViewCreate: ");
                                    sb2.append(uri);
                                    ALog.d(strLIZIZ, StringBuilderCache.release(sb2));
                                    WebView webView = null;
                                    if (iKitViewService != null) {
                                        viewRealView = iKitViewService.realView();
                                    } else {
                                        viewRealView = null;
                                    }
                                    if (viewRealView instanceof WebView) {
                                        webView = (WebView) viewRealView;
                                    }
                                    SearchTranscodeWebViewJSB searchTranscodeWebViewJSB = new SearchTranscodeWebViewJSB(searchSynthesisBulletActivity, PageType.NOVEL, ProfileManager.VERSION, null, false, null);
                                    searchTranscodeWebViewJSB.setCommonLogicProcessor(new TranscodeCommonLogicProcessor(searchTranscodeWebViewJSB));
                                    ((ConcurrentHashMap) searchSynthesisBulletActivity.z).put(str2, searchTranscodeWebViewJSB.getCommonLogicProcessor());
                                    if (webView != null) {
                                        webView.addJavascriptInterface(searchTranscodeWebViewJSB, "WebTranscodeJSBridge");
                                    }
                                    if (TranscodeSccOptimize.LIZ() && webView != null && (c2218011BkiLJ = C2218071Bko.LJ(webView, true)) != null) {
                                        c2218011BkiLJ.LIZJ = true;
                                        c2218011BkiLJ.LIZIZ = "open_chapter";
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                    super.onLoadStart(uri, iBulletContainer);
                                    if (SearchNovelReaderAB.LIZ()) {
                                        BulletContainerView bulletContainerView3 = (BulletContainerView) searchSynthesisBulletActivity.findViewById(R.id.bq__res_0x7f0a0f99);
                                        if (bulletContainerView3 != null) {
                                            final SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = searchSynthesisBulletActivity;
                                            bulletContainerView3.setLoadingView(new BaseViewService() { // from class: X.1Bje
                                                @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
                                                public final FrameLayout.LayoutParams getErrorViewLayoutParams(String type) {
                                                    Intrinsics.checkNotNullParameter(type, "type");
                                                    return new FrameLayout.LayoutParams(-1, -1);
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
                                                public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String type) {
                                                    Intrinsics.checkNotNullParameter(type, "type");
                                                    return new FrameLayout.LayoutParams(-1, -1);
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
                                                public final ILoadingView createLoadingView(Context context, String type) {
                                                    NovelMenuLayout novelMenuLayout;
                                                    Intrinsics.checkNotNullParameter(context, "context");
                                                    Intrinsics.checkNotNullParameter(type, "type");
                                                    BulletLoadView bulletLoadView = new BulletLoadView(context, null, 6, 0);
                                                    SearchNovelHelper searchNovelHelperO4 = searchSynthesisBulletActivity2.o4();
                                                    if (searchNovelHelperO4 != null && (novelMenuLayout = searchNovelHelperO4.LIZLLL) != null) {
                                                        int theme = novelMenuLayout.getTheme();
                                                        bulletLoadView.getView();
                                                        bulletLoadView.setBackgroundColor(C2217381Bjh.LIZ(theme));
                                                        return bulletLoadView;
                                                    }
                                                    bulletLoadView.getView();
                                                    bulletLoadView.setBackgroundResource(R.color.white);
                                                    return bulletLoadView;
                                                }
                                            });
                                        }
                                        searchSynthesisBulletActivity.showLoadingView();
                                    }
                                    String strLIZIZ = FunctoolsKt.LIZIZ(this);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("current page onLoadStart: ");
                                    sb2.append(uri);
                                    ALog.d(strLIZIZ, StringBuilderCache.release(sb2));
                                }

                                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                                    WebView webViewLJI;
                                    C2218011Bki c2218011BkiLJ;
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                    super.onLoadUriSuccess(uri, iKitViewService);
                                    BulletContainerView bulletContainerView3 = searchSynthesisBulletActivity.getBulletContainerView();
                                    if (bulletContainerView3 != null && (webViewLJI = C2218071Bko.LJI(bulletContainerView3)) != null && (c2218011BkiLJ = C2218071Bko.LJ(webViewLJI, false)) != null) {
                                        c2218011BkiLJ.LIZIZ = "real";
                                    }
                                    String strLIZIZ = FunctoolsKt.LIZIZ(this);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("current page onLoadUriSuccess: ");
                                    sb2.append(uri);
                                    ALog.d(strLIZIZ, StringBuilderCache.release(sb2));
                                    if (SearchNovelReaderAB.LIZ()) {
                                        searchSynthesisBulletActivity.hideLoadingView();
                                    }
                                    BulletContainerView bulletContainerView4 = searchSynthesisBulletActivity.getBulletContainerView();
                                    if (bulletContainerView4 != null) {
                                        bulletContainerView4.removeLifeCycleListener(this);
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                public final void onLoadFail(Uri uri, Throwable e) {
                                    WebView webViewLJI;
                                    C2218011Bki c2218011BkiLJ;
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    super.onLoadFail(uri, e);
                                    BulletContainerView bulletContainerView3 = searchSynthesisBulletActivity.getBulletContainerView();
                                    if (bulletContainerView3 != null && (webViewLJI = C2218071Bko.LJI(bulletContainerView3)) != null && (c2218011BkiLJ = C2218071Bko.LJ(webViewLJI, false)) != null) {
                                        c2218011BkiLJ.LIZIZ = "real";
                                    }
                                    SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = searchSynthesisBulletActivity;
                                    searchSynthesisBulletActivity2.b5(0, 2222, ProfileManager.VERSION, searchSynthesisBulletActivity2.d.LJ, "onLoadFail");
                                    searchSynthesisBulletActivity.d.LJJIIZ = true;
                                    if (SearchNovelReaderAB.LIZ()) {
                                        searchSynthesisBulletActivity.hideLoadingView();
                                    }
                                    String strLIZIZ = FunctoolsKt.LIZIZ(this);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("current page onLoadFail: ");
                                    sb2.append(uri);
                                    ALog.d(strLIZIZ, StringBuilderCache.release(sb2));
                                    BulletContainerView bulletContainerView4 = searchSynthesisBulletActivity.getBulletContainerView();
                                    if (bulletContainerView4 != null) {
                                        bulletContainerView4.removeLifeCycleListener(this);
                                    }
                                    searchSynthesisBulletActivity.l5();
                                    String queryParameter = uri.getQueryParameter("url");
                                    if (queryParameter != null) {
                                        searchSynthesisBulletActivity.e.getClass();
                                        C2218291BlA.LJIJJ(0, 1, queryParameter, "原网页死链，转码失败");
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                    super.onKitViewDestroy(uri, iKitViewService, th);
                                    String strLIZIZ = FunctoolsKt.LIZIZ(this);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("current page onKitViewDestroy: ");
                                    sb2.append(uri);
                                    ALog.d(strLIZIZ, StringBuilderCache.release(sb2));
                                }
                            });
                        }
                    }
                });
                return;
            }
            return;
        }
        C2218641Blj.LJIILLIIL(3203, "小说转码openChapter链接为空");
    }

    public final void V4(String str) {
        ISchemaData schemaData;
        b5(1, 2201, str, this.d.LJ, "onNovelTranscodingFail");
        l5();
        SearchNovelHelper searchNovelHelperO4 = o4();
        if (searchNovelHelperO4 != null) {
            searchNovelHelperO4.LJIIJ(this, this.k);
        }
        C2218291BlA c2218291BlA = this.e;
        String str2 = this.d.LJ;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.c.LIZ().getStr();
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            schemaData = bulletContext.getSchemaData();
        } else {
            schemaData = null;
        }
        c2218291BlA.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C2218291BlA.LIZLLL(schemaData, eventMapBuilderNewBuilder);
        Task.call(new C02J2(eventMapBuilderNewBuilder, 2201, str2, str3), ThreadPoolHelper.getBackgroundExecutor());
    }

    public final C1703290uJg a4(String str) {
        ALog.d(this.b, "SearchSynthesisBulletActivity.createCommonReadModeOption: 1199 ");
        String curUserId = r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (C2218311BlC.LIZIZ(curUserId) && r4().isLogin() && !this.d.LJIIL && !f5(str)) {
            ALog.d(this.b, "SearchSynthesisBulletActivity.createCommonReadModeOption: show off ");
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f117858);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            return new C1703290uJg(R.drawable.__res_0x7f083067, strLJFF, new ALambdaS878S0100000_47(this, 153));
        }
        ALog.d(this.b, "SearchSynthesisBulletActivity.createCommonReadModeOption: show open ");
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1177d6);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        return new C1703290uJg(R.drawable.__res_0x7f083068, strLJFF2, new ALambdaS878S0100000_47(this, 152));
    }

    public final boolean f5(String str) {
        if (!SearchWebTranscodingOptimizeEnableAB.LIZ()) {
            return false;
        }
        String curUserId = r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        for (String str2 : C2218311BlC.LIZJ(curUserId)) {
            String str3 = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("black list url: ");
            sb.append(str2);
            ALog.d(str3, StringBuilderCache.release(sb));
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                String str4 = this.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shouldNotTranscoding: 命中站点: ");
                sb2.append(str2);
                ALog.d(str4, StringBuilderCache.release(sb2));
                return true;
            }
        }
        return false;
    }

    public final C1703290uJg d4(String str) {
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSynthesisBulletActivity.createReadModeOption: isNovelPage=");
        sb.append(this.d.LJIILLIIL);
        sb.append(' ');
        ALog.d(str2, StringBuilderCache.release(sb));
        if (NovelTranscodeDefaultEnable.LIZ()) {
            int i = this.d.LJIILLIIL;
            if (i == 1) {
                ALog.d(this.b, "SearchSynthesisBulletActivity.createNovelReadModeOption: 1145 ");
                String curUserId = r4().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                if (C2218311BlC.LIZ(curUserId) && r4().isLogin() && !this.d.LJIIL && !f5(str)) {
                    ALog.d(this.b, "SearchSynthesisBulletActivity.createNovelReadModeOption: show off ");
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f117858);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    return new C1703290uJg(R.drawable.__res_0x7f083067, strLJFF, new ALambdaS878S0100000_47(this, 155));
                }
                ALog.d(this.b, "SearchSynthesisBulletActivity.createNovelReadModeOption: show open ");
                String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1177d6);
                Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
                return new C1703290uJg(R.drawable.__res_0x7f083068, strLJFF2, new ALambdaS878S0100000_47(this, 154));
            }
            if (i == 2) {
                return a4(str);
            }
            return null;
        }
        return a4(str);
    }

    public final void h5(boolean z) {
        if (NovelTranscodeDialogAtFirst.LIZ()) {
            if (z) {
                String curUserId = r4().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                if (C2218311BlC.LIZLLL(curUserId) && NovelTranscodeDefaultEnable.LIZ()) {
                    ViewGroup rootLayout = getRootLayout();
                    if (rootLayout != null) {
                        TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
                        WeakReference weakReference = new WeakReference(this);
                        C2218281Bl9 c2218281Bl9 = this.d;
                        ALambdaS878S0100000_47 aLambdaS878S0100000_47 = new ALambdaS878S0100000_47(this, 164);
                        transcodeDialog.getClass();
                        TranscodeDialog.LIZJ(rootLayout, weakReference, c2218281Bl9, aLambdaS878S0100000_47);
                        return;
                    }
                    return;
                }
            }
            if (!this.d.LJIJJLI) {
                return;
            }
            C1380105Lo c1380105Lo = this.s;
            if (c1380105Lo != null && c1380105Lo.getVisibility() == 0) {
                return;
            }
            TranscodeDialog.LIZ.getClass();
            DuxToast.showText(this, "已开启阅读模式");
            this.d.LJIJJLI = false;
            return;
        }
        if (SearchDisableTranscodingBlankViewAB.LIZ()) {
            C2218281Bl9 c2218281Bl92 = this.d;
            if (!c2218281Bl92.LJIJJ && !c2218281Bl92.LJIILL) {
                String curUserId2 = r4().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                if (C2218311BlC.LIZLLL(curUserId2) && NovelTranscodeDefaultEnable.LIZ() && this.d.LJIILLIIL == 1) {
                    ViewGroup rootLayout2 = getRootLayout();
                    if (rootLayout2 == null) {
                        return;
                    }
                    TranscodeDialog transcodeDialog2 = TranscodeDialog.LIZ;
                    WeakReference weakReference2 = new WeakReference(this);
                    C2218281Bl9 c2218281Bl93 = this.d;
                    ALambdaS878S0100000_47 aLambdaS878S0100000_472 = new ALambdaS878S0100000_47(this, 163);
                    transcodeDialog2.getClass();
                    TranscodeDialog.LIZJ(rootLayout2, weakReference2, c2218281Bl93, aLambdaS878S0100000_472);
                    return;
                }
                C1380105Lo c1380105Lo2 = this.s;
                if (c1380105Lo2 != null && c1380105Lo2.getVisibility() == 0) {
                    return;
                }
                TranscodeDialog.LIZ.getClass();
                DuxToast.showText(this, "已开启阅读模式");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [X.0pxI] */
    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final boolean initOuterContainer(Uri uri) {
        final ViewGroup rootLayout;
        String queryParameter;
        ISchemaData schemaData;
        Uri url;
        Intrinsics.checkNotNullParameter(uri, "uri");
        D.getClass();
        C2218321BlD.LIZ("SearchSynthesisBulletActivity initOuterContainer", null);
        C2218351BlG.LIZJ(this.c, getBulletContext());
        this.d.LIZ = getBulletContext();
        C2218281Bl9 c2218281Bl9 = this.d;
        C2218351BlG holder = this.c;
        c2218281Bl9.getClass();
        Intrinsics.checkNotNullParameter(holder, "holder");
        c2218281Bl9.LIZIZ = holder;
        try {
            C2218281Bl9 c2218281Bl92 = this.d;
            BulletContext bulletContext = getBulletContext();
            if (bulletContext == null || (schemaData = bulletContext.getSchemaData()) == null || (url = schemaData.getUrl()) == null || (queryParameter = url.getQueryParameter("track_duration_custom_params")) == null) {
                queryParameter = "";
            }
            c2218281Bl92.LJIIIZ = new JSONObject(queryParameter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.sea11", "initOuterContainer", "java/lang/Exception", ProfileManager.VERSION);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d31dd);
        setBulletContainerView((BulletContainerView) _$_findCachedViewByID(R.id.but));
        setRootLayout((ViewGroup) _$_findCachedViewByID(R.id.root_layout));
        if (((Boolean) SearchBulletFullScreenAB.LIZ.getValue()).booleanValue() && (rootLayout = getRootLayout()) != null) {
            this.q = new BulletWebChromeClient(rootLayout) { // from class: X.0pxI
                public final View a;
                public View b;

                @Override // android.webkit.WebChromeClient
                public final void onHideCustomView() {
                    ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.root_layout);
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.b);
                    }
                    this.b = null;
                }

                {
                    Intrinsics.checkNotNullParameter(rootLayout, "rootView");
                    this.a = rootLayout;
                }

                @Override // android.webkit.WebChromeClient
                public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                    this.b = view;
                    ViewParent parent = null;
                    if (view != null && view.getParent() != null) {
                        View view2 = this.b;
                        if (view2 != null) {
                            parent = view2.getParent();
                        }
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.b);
                    }
                    ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.root_layout);
                    if (viewGroup != null) {
                        viewGroup.addView(this.b);
                    }
                }
            };
        }
        SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) ViewModelProviders.of(this).get(SynthesisTranscodeViewModel.class);
        this.n = synthesisTranscodeViewModel;
        if (synthesisTranscodeViewModel != null) {
            NextLiveData<Boolean> nextLiveData = synthesisTranscodeViewModel.d;
            if (nextLiveData != null) {
                nextLiveData.observe(this, new C050I(new ALambdaS519S0200000_47(synthesisTranscodeViewModel, this, 21)));
            }
            NextLiveData<Boolean> nextLiveData2 = synthesisTranscodeViewModel.e;
            if (nextLiveData2 != null) {
                nextLiveData2.observe(this, new C050I(new ALambdaS519S0200000_47(synthesisTranscodeViewModel, this, 22)));
            }
            NextLiveData<Boolean> nextLiveData3 = synthesisTranscodeViewModel.g;
            if (nextLiveData3 != null) {
                nextLiveData3.observe(this, new C050I(new ALambdaS931S0100000_47(this, 65)));
            }
            synthesisTranscodeViewModel.h.observe(this, new C050I(new ALambdaS519S0200000_47(this, synthesisTranscodeViewModel, 23)));
            return true;
        }
        return true;
    }

    public final void u5(final boolean z) {
        View viewRealView;
        WebView webView;
        WebView webView2;
        IKitViewService kitView;
        IKitViewService kitView2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSynthesisBulletActivity.tryShowTranscodeDialog: 719 isFromNovel=");
        sb.append(z);
        ALog.d("search_bullet", StringBuilderCache.release(sb));
        BulletContainerView bulletContainerView = getBulletContainerView();
        View viewRealView2 = null;
        if (bulletContainerView != null && (kitView2 = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView2.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView instanceof WebView) {
            webView = (WebView) viewRealView;
        } else {
            webView = null;
        }
        ALog.d("search_bullet", "SearchSynthesisBulletActivity.tryShowTranscodeDialog: call shouldShowTranscodeDialog ");
        if (C2218311BlC.LJFF(r4(), true)) {
            TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
            JSONObject jSONObject = this.d.LJIIIZ;
            IAccountUserService iAccountUserServiceR4 = r4();
            InterfaceC2218821Bm1 interfaceC2218821Bm1 = new InterfaceC2218821Bm1() { // from class: X.1Bl4
                @Override // X.InterfaceC2218821Bm1
                public final void LIZIZ() {
                    WebView webView3;
                    IKitViewService kitView3;
                    ALog.d("search_bullet", "SearchSynthesisBulletActivity.doNotTranscode: 783  tempTranscodeOff = true");
                    this.LIZ.d.LJIIL = true;
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity = this.LIZ;
                    C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity.d;
                    c2218281Bl9.LJIJJLI = true;
                    c2218281Bl9.LJIILL = false;
                    String curUserId = searchSynthesisBulletActivity.r4().getCurUserId();
                    Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                    C2218311BlC.LJII(curUserId, false);
                    TranscodeDialog transcodeDialog2 = TranscodeDialog.LIZ;
                    String curUserId2 = this.LIZ.r4().getCurUserId();
                    Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = this.LIZ;
                    AutoRTLImageView autoRTLImageView = (AutoRTLImageView) searchSynthesisBulletActivity2.y.getValue();
                    transcodeDialog2.getClass();
                    TranscodeDialog.LJ(searchSynthesisBulletActivity2, autoRTLImageView, curUserId2);
                    BulletContainerView bulletContainerView2 = this.LIZ.getBulletContainerView();
                    View viewRealView3 = null;
                    if (bulletContainerView2 != null && (kitView3 = bulletContainerView2.getKitView()) != null) {
                        viewRealView3 = kitView3.realView();
                    }
                    if ((viewRealView3 instanceof WebView) && (webView3 = (WebView) viewRealView3) != null) {
                        webView3.reload();
                    }
                }

                @Override // X.InterfaceC2218821Bm1
                public final void LIZ(FragmentActivity fragmentActivity, WebView webView3, JSONObject jSONObject2) {
                    String str;
                    NextLiveData<Boolean> nextLiveData;
                    this.LIZ.d.LJIIL = false;
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity = this.LIZ;
                    searchSynthesisBulletActivity.d.LJIJJ = true;
                    searchSynthesisBulletActivity.showLoadingView();
                    if (fragmentActivity == null) {
                        this.LIZ.l4(3009, "activity 为空", false);
                        return;
                    }
                    if (webView3 == null) {
                        this.LIZ.l4(3010, "webView 为空", false);
                        return;
                    }
                    SynthesisTranscodeViewModel synthesisTranscodeViewModel = this.LIZ.n;
                    if (synthesisTranscodeViewModel != null && (str = synthesisTranscodeViewModel.i) != null && str.length() != 0) {
                        if (z) {
                            this.LIZ.k5(2200);
                        }
                        this.LIZ.hideLoadingView();
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = this.LIZ;
                        searchSynthesisBulletActivity2.d.LJIILJJIL = true;
                        SynthesisTranscodeViewModel synthesisTranscodeViewModel2 = searchSynthesisBulletActivity2.n;
                        if (synthesisTranscodeViewModel2 != null && (nextLiveData = synthesisTranscodeViewModel2.g) != null) {
                            nextLiveData.postValue(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    this.LIZ.l4(3005, "转码链接失效或为空", false);
                }
            };
            transcodeDialog.getClass();
            TranscodeDialog.LIZIZ(jSONObject, this, webView, iAccountUserServiceR4, interfaceC2218821Bm1);
            return;
        }
        ALog.d("search_bullet", "SearchSynthesisBulletActivity.tryShowTranscodeDialog: shouldShowTranscodeDialog(userService) false ");
        String curUserId = r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (C2218311BlC.LIZIZ(curUserId)) {
            if (z) {
                k5(2200);
            }
            this.d.LJIILJJIL = true;
            hideLoadingView();
            if (!SearchDisableTranscodingBlankViewAB.LIZ()) {
                return;
            }
            h5(true);
            return;
        }
        ALog.d("search_bullet", "SearchSynthesisBulletActivity.tryShowTranscodeDialog: 799  tempTranscodeOff = true");
        this.d.LJIIL = true;
        C2218281Bl9 c2218281Bl9 = this.d;
        c2218281Bl9.LJIILL = false;
        c2218281Bl9.LJIJJLI = true;
        BulletContainerView bulletContainerView2 = getBulletContainerView();
        if (bulletContainerView2 != null && (kitView = bulletContainerView2.getKitView()) != null) {
            viewRealView2 = kitView.realView();
        }
        if (!(viewRealView2 instanceof WebView) || (webView2 = (WebView) viewRealView2) == null) {
            return;
        }
        webView2.reload();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x011d  */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, kotlin.jvm.internal.ALambdaS878S0100000_47] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m5(java.lang.String r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity.m5(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02ca  */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.05Lo, android.view.View, com.bytedance.ies.dmt.ui.widget.DmtStatusView] */
    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1117
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity.onCreate(android.os.Bundle):void");
    }

    public static boolean L4(String str, String str2) {
        if (!Intrinsics.areEqual(str, "synthesis") || str2 == null || !StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "https://tsearch.toutiaoapi.com/search/", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    public static final void n5(View view, List<PopoverMenuLinearLayout> list) {
        if (view instanceof PopoverMenuLinearLayout) {
            ((ArrayList) list).add(view);
        } else {
            if (!(view instanceof ViewGroup)) {
                return;
            }
            Iterator<View> it = ViewGroupKt.getChildren((ViewGroup) view).iterator();
            while (it.hasNext()) {
                n5(it.next(), list);
            }
        }
    }

    public final void W3(final WebView webView, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSynthesisBulletActivity.applyTranscodingWithScript: withDefaultWebView=");
        sb.append(z);
        sb.append(' ');
        ALog.d("search_bullet", StringBuilderCache.release(sb));
        ThreadUtilsKt.runOnMainThread(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity$applyTranscodingWithScript$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                View viewRealView;
                WebView webView2;
                IKitViewService kitView;
                if (z) {
                    BulletContainerView bulletContainerView = this.getBulletContainerView();
                    if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
                        viewRealView = kitView.realView();
                    } else {
                        viewRealView = null;
                    }
                    if ((viewRealView instanceof WebView) && (webView2 = (WebView) viewRealView) != null) {
                        webView2.evaluateJavascript("window.__douyin_transcode_show__();", null);
                    }
                } else {
                    WebView webView3 = webView;
                    if (webView3 != null) {
                        webView3.evaluateJavascript("window.__douyin_transcode_show__();", null);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void c5(String webViewType, final NovelTranscodeResult novelTranscodeResult) {
        View view_$_findCachedViewByID;
        Intrinsics.checkNotNullParameter(webViewType, "webViewType");
        if (Intrinsics.areEqual(webViewType, "2")) {
            View view_$_findCachedViewByID2 = _$_findCachedViewByID(R.id.bq__res_0x7f0a0f99);
            if (view_$_findCachedViewByID2 != null) {
                TimonTransmit.android_view_View_post(view_$_findCachedViewByID2, new Runnable() { // from class: X.1Bjx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2217191BjO c2217191BjOLIZIZ;
                        View viewRealView;
                        WebView webView;
                        IKitViewService kitView;
                        NovelTranscodeResult novelTranscodeResult2 = novelTranscodeResult;
                        if (novelTranscodeResult2 != null && (c2217191BjOLIZIZ = novelTranscodeResult2.LIZIZ()) != null) {
                            BulletCardView bulletCardView = (BulletCardView) this._$_findCachedViewByID(R.id.bq__res_0x7f0a0f99);
                            if (bulletCardView != null && (kitView = bulletCardView.getKitView()) != null) {
                                viewRealView = kitView.realView();
                            } else {
                                viewRealView = null;
                            }
                            if (viewRealView instanceof WebView) {
                                webView = (WebView) viewRealView;
                            } else {
                                webView = null;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("window.douyinNovelPrevContent=");
                            sb.append(c2217191BjOLIZIZ);
                            String strRelease = StringBuilderCache.release(sb);
                            String str = this.b;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("setNovelContent: 2 webViewTypeScript: ");
                            sb2.append(strRelease);
                            ALog.d(str, StringBuilderCache.release(sb2));
                            if (webView != null) {
                                webView.evaluateJavascript(strRelease, null);
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(webViewType, "3") || (view_$_findCachedViewByID = _$_findCachedViewByID(R.id.bq__res_0x7f0a0f99)) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(view_$_findCachedViewByID, new Runnable() { // from class: X.1Bjy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2217191BjO c2217191BjOLIZIZ;
                View viewRealView;
                WebView webView;
                IKitViewService kitView;
                NovelTranscodeResult novelTranscodeResult2 = novelTranscodeResult;
                if (novelTranscodeResult2 != null && (c2217191BjOLIZIZ = novelTranscodeResult2.LIZIZ()) != null) {
                    BulletCardView bulletCardView = (BulletCardView) this._$_findCachedViewByID(R.id.bq__res_0x7f0a0f99);
                    if (bulletCardView != null && (kitView = bulletCardView.getKitView()) != null) {
                        viewRealView = kitView.realView();
                    } else {
                        viewRealView = null;
                    }
                    if (viewRealView instanceof WebView) {
                        webView = (WebView) viewRealView;
                    } else {
                        webView = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("window.douyinNovelNextContent=");
                    sb.append(c2217191BjOLIZIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    String str = this.b;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setNovelContent: 3 webViewTypeScript: ");
                    sb2.append(strRelease);
                    ALog.d(str, StringBuilderCache.release(sb2));
                    if (webView != null) {
                        webView.evaluateJavascript(strRelease, null);
                    }
                }
            }
        });
    }

    public final void k4(int i, String str) {
        hideLoadingView();
        C2218301BlB c2218301BlB = this.k;
        if (c2218301BlB != null) {
            c2218301BlB.setSearchBarVisible(this.d.LJJ);
        }
        String curUserId = r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        C2218311BlC.LJII(curUserId, false);
        this.d.LJJ = false;
        C2218641Blj.LJIILLIIL(i, str);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SearchSynthesisBulletActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        View viewRealView;
        C2218011Bki c2218011BkiLJ;
        String str;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewCreate(uri, iKitViewService);
        if (iKitViewService != null && (viewRealView = iKitViewService.realView()) != null && (c2218011BkiLJ = C2218071Bko.LJ(viewRealView, true)) != null) {
            if (this.c.LIZ.getNotVideo()) {
                str = ProfileManager.VERSION;
            } else {
                str = "11";
            }
            c2218011BkiLJ.LIZ = str;
        }
        D.getClass();
        C2218321BlD.LIZ("SearchSynthesisBulletActivity onKitViewCreate", ProfileManager.VERSION);
    }

    public final void t5(SccConfig.SccLevel sccLevel, String str) {
        if (!this.d.LJIILL && sccLevel == SccConfig.SccLevel.SAFE) {
            if (!e5(str) || SearchLandingPageOptimize.LIZ()) {
                this.d.LJJ = true;
                C2218301BlB c2218301BlB = this.k;
                if (c2218301BlB != null) {
                    c2218301BlB.setSearchBarVisible(true);
                }
                C2218641Blj.LJIILL();
            }
        }
    }

    public final void F4(final String webViewType, final NovelTranscodeResult novelTranscodeResult) {
        Intrinsics.checkNotNullParameter(webViewType, "webViewType");
        D.getClass();
        C2218321BlD.LIZ("SearchSynthesisBulletActivity injectNovelPreloadContent: start", webViewType);
        if (!Intrinsics.areEqual(webViewType, "2") && !Intrinsics.areEqual(webViewType, "3")) {
            return;
        }
        if (Intrinsics.areEqual(webViewType, "2")) {
            BulletContainerView bulletContainerViewQ4 = q4();
            if (bulletContainerViewQ4 != null) {
                TimonTransmit.android_view_View_post(bulletContainerViewQ4, new Runnable(this) { // from class: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity$injectNovelPreloadContent$1
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ SearchSynthesisBulletActivity c;

                    {
                        this.c = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2217191BjO c2217191BjOLIZIZ;
                        WebView webViewLJI;
                        NovelTranscodeResult novelTranscodeResult2 = novelTranscodeResult;
                        if (novelTranscodeResult2 != null && (c2217191BjOLIZIZ = novelTranscodeResult2.LIZIZ()) != null) {
                            C2218321BlD c2218321BlD = SearchSynthesisBulletActivity.D;
                            String str = webViewType;
                            c2218321BlD.getClass();
                            C2218321BlD.LIZ("SearchSynthesisBulletActivity injectNovelPreloadContent: pre", str);
                            BulletContainerView bulletContainerViewQ42 = this.c.q4();
                            if (bulletContainerViewQ42 != null && (webViewLJI = C2218071Bko.LJI(bulletContainerViewQ42)) != null) {
                                C2218071Bko.LIZIZ(webViewLJI, new ALambdaS931S0100000_47(c2217191BjOLIZIZ, 66));
                            }
                        }
                    }
                });
            }
            d5(webViewType, novelTranscodeResult);
        } else if (Intrinsics.areEqual(webViewType, "3")) {
            BulletContainerView bulletContainerViewQ42 = q4();
            if (bulletContainerViewQ42 != null) {
                TimonTransmit.android_view_View_post(bulletContainerViewQ42, new Runnable(this) { // from class: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity$injectNovelPreloadContent$2
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ SearchSynthesisBulletActivity c;

                    {
                        this.c = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2217191BjO c2217191BjOLIZIZ;
                        WebView webViewLJI;
                        NovelTranscodeResult novelTranscodeResult2 = novelTranscodeResult;
                        if (novelTranscodeResult2 != null && (c2217191BjOLIZIZ = novelTranscodeResult2.LIZIZ()) != null) {
                            C2218321BlD c2218321BlD = SearchSynthesisBulletActivity.D;
                            String str = webViewType;
                            c2218321BlD.getClass();
                            C2218321BlD.LIZ("SearchSynthesisBulletActivity injectNovelPreloadContent: next", str);
                            BulletContainerView bulletContainerViewQ43 = this.c.q4();
                            if (bulletContainerViewQ43 != null && (webViewLJI = C2218071Bko.LJI(bulletContainerViewQ43)) != null) {
                                C2218071Bko.LIZIZ(webViewLJI, new ALambdaS931S0100000_47(c2217191BjOLIZIZ, 67));
                            }
                        }
                    }
                });
            }
            d5(webViewType, novelTranscodeResult);
        }
        C2218321BlD.LIZ("SearchSynthesisBulletActivity injectNovelPreloadContent: end", webViewType);
    }

    public final void M4(String webViewType, NovelTranscodeResult novelTranscodeResult) {
        final C2217191BjO c2217191BjOLIZIZ;
        Intrinsics.checkNotNullParameter(webViewType, "webViewType");
        D.getClass();
        C2218321BlD.LIZ("SearchSynthesisBulletActivity loadCatalog: start", webViewType);
        if (!this.d.LJIIZILJ) {
            return;
        }
        if ((Intrinsics.areEqual(webViewType, "5") || Intrinsics.areEqual(webViewType, "6")) && novelTranscodeResult != null && (c2217191BjOLIZIZ = novelTranscodeResult.LIZIZ()) != null) {
            if (Intrinsics.areEqual(webViewType, "5")) {
                this.r.post(new Runnable() { // from class: X.1Bjf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchNovelHelper searchNovelHelperO4 = this.a.o4();
                        if (searchNovelHelperO4 != null) {
                            searchNovelHelperO4.LJFF(c2217191BjOLIZIZ, this.a);
                        }
                    }
                });
            } else {
                if (!Intrinsics.areEqual(webViewType, "6")) {
                    return;
                }
                this.r.post(new Runnable() { // from class: X.1Bjg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchNovelHelper searchNovelHelperO4 = this.a.o4();
                        if (searchNovelHelperO4 != null) {
                            searchNovelHelperO4.LJ(c2217191BjOLIZIZ, this.a);
                        }
                    }
                });
            }
        }
    }

    public final void Y4(String str, final String str2) {
        String strLIZLLL;
        C2218321BlD c2218321BlD = D;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSynthesisBulletActivity openChapter: url=");
        sb.append(str);
        sb.append(" clickSource=");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, null);
        if (Intrinsics.areEqual(str2, "start_reading") && SearchNovelReaderAB.LIZ()) {
            SearchNovelHelper searchNovelHelperO4 = o4();
            if (searchNovelHelperO4 == null || (strLIZLLL = searchNovelHelperO4.LIZIZ.LIZLLL()) == null) {
                strLIZLLL = "";
            }
            C2217301BjZ c2217301BjZLIZLLL = C2217291BjY.LIZLLL(strLIZLLL);
            if (!c2217301BjZLIZLLL.LIZLLL()) {
                DuxToast.showText(this, "已定位至上次阅读章节");
                str = c2217301BjZLIZLLL.LIZJ();
            }
        }
        P4(str);
        if (SearchNovelReaderAB.LIZ()) {
            this.r.post(new Runnable() { // from class: X.1Bjq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iIntValue;
                    NextLiveData<Integer> nextLiveData;
                    Integer value;
                    SearchNovelHelper searchNovelHelperO42 = this.a.o4();
                    if (searchNovelHelperO42 != null) {
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity = this.a;
                        C2217411Bjk c2217411Bjk = searchSynthesisBulletActivity.o;
                        if (c2217411Bjk != null && (nextLiveData = c2217411Bjk.a) != null && (value = nextLiveData.getValue()) != null) {
                            iIntValue = value.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        searchNovelHelperO42.LJIIL(searchSynthesisBulletActivity, str2, iIntValue);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        BulletContainerView bulletContainerView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadStart(uri, iBulletContainer);
        String queryParameter = uri.getQueryParameter("url");
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadStart: ");
        sb.append(uri);
        sb.append(", url queryParameter: ");
        sb.append(queryParameter);
        ALog.d(str, StringBuilderCache.release(sb));
        C2218321BlD c2218321BlD = D;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchSynthesisBulletActivity onLoadStart: url=");
        sb2.append(queryParameter);
        String strRelease = StringBuilderCache.release(sb2);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, null);
        if ((iBulletContainer instanceof BulletContainerView) && (bulletContainerView = (BulletContainerView) iBulletContainer) != null) {
            bulletContainerView.setLoadingView(this.B);
        }
    }

    public final void z5(String originalUrl, String redirectedUrl) {
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Intrinsics.checkNotNullParameter(redirectedUrl, "redirectedUrl");
        C2218291BlA.LIZ.getClass();
        String strLJFF = C2218291BlA.LJFF(originalUrl);
        String strLJFF2 = C2218291BlA.LJFF(redirectedUrl);
        Object obj = ((ConcurrentHashMap) this.z).get(strLJFF);
        if (obj != null) {
            ((ConcurrentHashMap) this.z).put(strLJFF2, obj);
            ((ConcurrentHashMap) this.z).remove(strLJFF);
            return;
        }
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRedirectedUrl: url ");
        sb.append(strLJFF);
        sb.append(" not found in urlToWebJSB! Stacktrace: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        C1181120gjT.LIZLLL(str, StringBuilderCache.release(sb));
    }

    public final void d5(final String webViewType, final NovelTranscodeResult novelTranscodeResult) {
        int i;
        String str;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(webViewType, "webViewType");
        D.getClass();
        C2218321BlD.LIZ("SearchSynthesisBulletActivity setTranscodeResult", webViewType);
        if (!SearchNovelReaderAB.LIZ() || novelTranscodeResult == null) {
            return;
        }
        try {
            JSONObject jSONObject = (JSONObject) novelTranscodeResult.LJFF.getValue();
            if (jSONObject == null) {
                return;
            }
            final String strOptString = jSONObject.optString("url");
            String strOptString2 = jSONObject.optString("method");
            C2218291BlA c2218291BlA = this.e;
            Intrinsics.checkNotNull(strOptString);
            int i4 = 2;
            if (!Intrinsics.areEqual(webViewType, ProfileManager.VERSION) && !Intrinsics.areEqual(webViewType, "4")) {
                i = 2;
            } else {
                i = 0;
            }
            if (Intrinsics.areEqual(strOptString2, "getCatalog")) {
                str = "catalog";
            } else if (Intrinsics.areEqual(strOptString2, "getContent")) {
                str = MiPushMessage.KEY_CONTENT;
            } else {
                str = "unknown";
            }
            c2218291BlA.getClass();
            C2218291BlA.LJJIII(i, strOptString, str);
            C2218291BlA c2218291BlA2 = this.e;
            if (!Intrinsics.areEqual(webViewType, ProfileManager.VERSION) && !Intrinsics.areEqual(webViewType, "4")) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (novelTranscodeResult.LIZIZ) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            c2218291BlA2.getClass();
            C2218291BlA.LJJIFFI(i2, i3, strOptString);
            if (!Intrinsics.areEqual(webViewType, "4") && !novelTranscodeResult.LIZIZ) {
                C2218291BlA c2218291BlA3 = this.e;
                if (Intrinsics.areEqual(webViewType, ProfileManager.VERSION)) {
                    i4 = 0;
                }
                c2218291BlA3.getClass();
                C2218291BlA.LJJ(i4, strOptString, "fe_script_transcode", false);
            }
            this.r.post(new Runnable() { // from class: X.1Bjb
                public CallbackRunnable _d_p;

                /* JADX WARN: Failed to find 'out' block for switch in B:136:0x033f. Please report as an issue. */
                /* JADX WARN: Removed duplicated region for block: B:130:0x0324 A[Catch: Exception -> 0x0503, TryCatch #2 {Exception -> 0x0503, blocks: (B:34:0x00c3, B:35:0x00d0, B:37:0x00da, B:40:0x00e2, B:42:0x00e8, B:45:0x00f0, B:47:0x014f, B:48:0x0152, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:128:0x0320, B:130:0x0324, B:131:0x0327, B:133:0x0331, B:135:0x033b, B:136:0x033f, B:54:0x016a, B:56:0x0172, B:58:0x0178, B:60:0x017e, B:62:0x0184, B:72:0x01c5, B:74:0x01cb, B:76:0x01d1, B:78:0x01d7, B:79:0x01f1, B:63:0x019d, B:65:0x01a8, B:66:0x01ab, B:68:0x01af, B:70:0x01b3, B:71:0x01c1, B:80:0x020b, B:82:0x0216, B:83:0x021b, B:85:0x0225, B:87:0x0229, B:89:0x0234, B:91:0x023a, B:93:0x0240, B:95:0x024a, B:96:0x0257, B:98:0x0261, B:103:0x026c, B:105:0x0272, B:108:0x027a, B:110:0x02d9, B:111:0x02dc, B:113:0x02e0, B:115:0x02e4, B:116:0x02f0, B:120:0x02fe, B:122:0x030c, B:124:0x0310, B:126:0x0318, B:127:0x031c), top: B:279:0x005d }] */
                /* JADX WARN: Removed duplicated region for block: B:148:0x0365 A[Catch: Exception -> 0x0501, TryCatch #3 {Exception -> 0x0501, blocks: (B:251:0x04d8, B:139:0x0346, B:144:0x0354, B:146:0x035f, B:166:0x03ae, B:168:0x03b4, B:173:0x03c1, B:184:0x03dc, B:186:0x03e3, B:187:0x03f8, B:189:0x03fe, B:190:0x0401, B:192:0x0405, B:194:0x0409, B:195:0x040f, B:198:0x0419, B:200:0x041d, B:201:0x043a, B:203:0x043e, B:204:0x0442, B:206:0x0446, B:209:0x044d, B:210:0x0452, B:212:0x045a, B:215:0x0462, B:217:0x046d, B:219:0x0471, B:221:0x0477, B:222:0x047a, B:224:0x047e, B:226:0x0486, B:227:0x048a, B:228:0x048d, B:230:0x0494, B:148:0x0365, B:150:0x0370, B:152:0x0378, B:154:0x037e, B:155:0x0382, B:157:0x0388, B:159:0x0399, B:160:0x039d, B:162:0x03a3, B:164:0x03a7, B:165:0x03ab, B:142:0x034e, B:231:0x0498, B:233:0x04a0, B:235:0x04a4, B:237:0x04ad, B:238:0x04b1, B:240:0x04b5, B:243:0x04bc, B:244:0x04bf, B:246:0x04c7, B:252:0x04de, B:249:0x04d0, B:253:0x04e5, B:255:0x04eb, B:257:0x04f1, B:258:0x04f5, B:260:0x04fd), top: B:281:0x032f }] */
                /* JADX WARN: Removed duplicated region for block: B:150:0x0370 A[Catch: Exception -> 0x0501, TryCatch #3 {Exception -> 0x0501, blocks: (B:251:0x04d8, B:139:0x0346, B:144:0x0354, B:146:0x035f, B:166:0x03ae, B:168:0x03b4, B:173:0x03c1, B:184:0x03dc, B:186:0x03e3, B:187:0x03f8, B:189:0x03fe, B:190:0x0401, B:192:0x0405, B:194:0x0409, B:195:0x040f, B:198:0x0419, B:200:0x041d, B:201:0x043a, B:203:0x043e, B:204:0x0442, B:206:0x0446, B:209:0x044d, B:210:0x0452, B:212:0x045a, B:215:0x0462, B:217:0x046d, B:219:0x0471, B:221:0x0477, B:222:0x047a, B:224:0x047e, B:226:0x0486, B:227:0x048a, B:228:0x048d, B:230:0x0494, B:148:0x0365, B:150:0x0370, B:152:0x0378, B:154:0x037e, B:155:0x0382, B:157:0x0388, B:159:0x0399, B:160:0x039d, B:162:0x03a3, B:164:0x03a7, B:165:0x03ab, B:142:0x034e, B:231:0x0498, B:233:0x04a0, B:235:0x04a4, B:237:0x04ad, B:238:0x04b1, B:240:0x04b5, B:243:0x04bc, B:244:0x04bf, B:246:0x04c7, B:252:0x04de, B:249:0x04d0, B:253:0x04e5, B:255:0x04eb, B:257:0x04f1, B:258:0x04f5, B:260:0x04fd), top: B:281:0x032f }] */
                /* JADX WARN: Removed duplicated region for block: B:168:0x03b4 A[Catch: Exception -> 0x0501, TryCatch #3 {Exception -> 0x0501, blocks: (B:251:0x04d8, B:139:0x0346, B:144:0x0354, B:146:0x035f, B:166:0x03ae, B:168:0x03b4, B:173:0x03c1, B:184:0x03dc, B:186:0x03e3, B:187:0x03f8, B:189:0x03fe, B:190:0x0401, B:192:0x0405, B:194:0x0409, B:195:0x040f, B:198:0x0419, B:200:0x041d, B:201:0x043a, B:203:0x043e, B:204:0x0442, B:206:0x0446, B:209:0x044d, B:210:0x0452, B:212:0x045a, B:215:0x0462, B:217:0x046d, B:219:0x0471, B:221:0x0477, B:222:0x047a, B:224:0x047e, B:226:0x0486, B:227:0x048a, B:228:0x048d, B:230:0x0494, B:148:0x0365, B:150:0x0370, B:152:0x0378, B:154:0x037e, B:155:0x0382, B:157:0x0388, B:159:0x0399, B:160:0x039d, B:162:0x03a3, B:164:0x03a7, B:165:0x03ab, B:142:0x034e, B:231:0x0498, B:233:0x04a0, B:235:0x04a4, B:237:0x04ad, B:238:0x04b1, B:240:0x04b5, B:243:0x04bc, B:244:0x04bf, B:246:0x04c7, B:252:0x04de, B:249:0x04d0, B:253:0x04e5, B:255:0x04eb, B:257:0x04f1, B:258:0x04f5, B:260:0x04fd), top: B:281:0x032f }] */
                /* JADX WARN: Removed duplicated region for block: B:171:0x03bd  */
                /* JADX WARN: Removed duplicated region for block: B:176:0x03ce  */
                /* JADX WARN: Removed duplicated region for block: B:180:0x03d4  */
                /* JADX WARN: Removed duplicated region for block: B:183:0x03da  */
                /* JADX WARN: Removed duplicated region for block: B:189:0x03fe A[Catch: Exception -> 0x0501, TryCatch #3 {Exception -> 0x0501, blocks: (B:251:0x04d8, B:139:0x0346, B:144:0x0354, B:146:0x035f, B:166:0x03ae, B:168:0x03b4, B:173:0x03c1, B:184:0x03dc, B:186:0x03e3, B:187:0x03f8, B:189:0x03fe, B:190:0x0401, B:192:0x0405, B:194:0x0409, B:195:0x040f, B:198:0x0419, B:200:0x041d, B:201:0x043a, B:203:0x043e, B:204:0x0442, B:206:0x0446, B:209:0x044d, B:210:0x0452, B:212:0x045a, B:215:0x0462, B:217:0x046d, B:219:0x0471, B:221:0x0477, B:222:0x047a, B:224:0x047e, B:226:0x0486, B:227:0x048a, B:228:0x048d, B:230:0x0494, B:148:0x0365, B:150:0x0370, B:152:0x0378, B:154:0x037e, B:155:0x0382, B:157:0x0388, B:159:0x0399, B:160:0x039d, B:162:0x03a3, B:164:0x03a7, B:165:0x03ab, B:142:0x034e, B:231:0x0498, B:233:0x04a0, B:235:0x04a4, B:237:0x04ad, B:238:0x04b1, B:240:0x04b5, B:243:0x04bc, B:244:0x04bf, B:246:0x04c7, B:252:0x04de, B:249:0x04d0, B:253:0x04e5, B:255:0x04eb, B:257:0x04f1, B:258:0x04f5, B:260:0x04fd), top: B:281:0x032f }] */
                /* JADX WARN: Removed duplicated region for block: B:192:0x0405 A[Catch: Exception -> 0x0501, TryCatch #3 {Exception -> 0x0501, blocks: (B:251:0x04d8, B:139:0x0346, B:144:0x0354, B:146:0x035f, B:166:0x03ae, B:168:0x03b4, B:173:0x03c1, B:184:0x03dc, B:186:0x03e3, B:187:0x03f8, B:189:0x03fe, B:190:0x0401, B:192:0x0405, B:194:0x0409, B:195:0x040f, B:198:0x0419, B:200:0x041d, B:201:0x043a, B:203:0x043e, B:204:0x0442, B:206:0x0446, B:209:0x044d, B:210:0x0452, B:212:0x045a, B:215:0x0462, B:217:0x046d, B:219:0x0471, B:221:0x0477, B:222:0x047a, B:224:0x047e, B:226:0x0486, B:227:0x048a, B:228:0x048d, B:230:0x0494, B:148:0x0365, B:150:0x0370, B:152:0x0378, B:154:0x037e, B:155:0x0382, B:157:0x0388, B:159:0x0399, B:160:0x039d, B:162:0x03a3, B:164:0x03a7, B:165:0x03ab, B:142:0x034e, B:231:0x0498, B:233:0x04a0, B:235:0x04a4, B:237:0x04ad, B:238:0x04b1, B:240:0x04b5, B:243:0x04bc, B:244:0x04bf, B:246:0x04c7, B:252:0x04de, B:249:0x04d0, B:253:0x04e5, B:255:0x04eb, B:257:0x04f1, B:258:0x04f5, B:260:0x04fd), top: B:281:0x032f }] */
                /* JADX WARN: Removed duplicated region for block: B:224:0x047e A[Catch: Exception -> 0x0501, TryCatch #3 {Exception -> 0x0501, blocks: (B:251:0x04d8, B:139:0x0346, B:144:0x0354, B:146:0x035f, B:166:0x03ae, B:168:0x03b4, B:173:0x03c1, B:184:0x03dc, B:186:0x03e3, B:187:0x03f8, B:189:0x03fe, B:190:0x0401, B:192:0x0405, B:194:0x0409, B:195:0x040f, B:198:0x0419, B:200:0x041d, B:201:0x043a, B:203:0x043e, B:204:0x0442, B:206:0x0446, B:209:0x044d, B:210:0x0452, B:212:0x045a, B:215:0x0462, B:217:0x046d, B:219:0x0471, B:221:0x0477, B:222:0x047a, B:224:0x047e, B:226:0x0486, B:227:0x048a, B:228:0x048d, B:230:0x0494, B:148:0x0365, B:150:0x0370, B:152:0x0378, B:154:0x037e, B:155:0x0382, B:157:0x0388, B:159:0x0399, B:160:0x039d, B:162:0x03a3, B:164:0x03a7, B:165:0x03ab, B:142:0x034e, B:231:0x0498, B:233:0x04a0, B:235:0x04a4, B:237:0x04ad, B:238:0x04b1, B:240:0x04b5, B:243:0x04bc, B:244:0x04bf, B:246:0x04c7, B:252:0x04de, B:249:0x04d0, B:253:0x04e5, B:255:0x04eb, B:257:0x04f1, B:258:0x04f5, B:260:0x04fd), top: B:281:0x032f }] */
                /* JADX WARN: Removed duplicated region for block: B:230:0x0494 A[Catch: Exception -> 0x0501, TryCatch #3 {Exception -> 0x0501, blocks: (B:251:0x04d8, B:139:0x0346, B:144:0x0354, B:146:0x035f, B:166:0x03ae, B:168:0x03b4, B:173:0x03c1, B:184:0x03dc, B:186:0x03e3, B:187:0x03f8, B:189:0x03fe, B:190:0x0401, B:192:0x0405, B:194:0x0409, B:195:0x040f, B:198:0x0419, B:200:0x041d, B:201:0x043a, B:203:0x043e, B:204:0x0442, B:206:0x0446, B:209:0x044d, B:210:0x0452, B:212:0x045a, B:215:0x0462, B:217:0x046d, B:219:0x0471, B:221:0x0477, B:222:0x047a, B:224:0x047e, B:226:0x0486, B:227:0x048a, B:228:0x048d, B:230:0x0494, B:148:0x0365, B:150:0x0370, B:152:0x0378, B:154:0x037e, B:155:0x0382, B:157:0x0388, B:159:0x0399, B:160:0x039d, B:162:0x03a3, B:164:0x03a7, B:165:0x03ab, B:142:0x034e, B:231:0x0498, B:233:0x04a0, B:235:0x04a4, B:237:0x04ad, B:238:0x04b1, B:240:0x04b5, B:243:0x04bc, B:244:0x04bf, B:246:0x04c7, B:252:0x04de, B:249:0x04d0, B:253:0x04e5, B:255:0x04eb, B:257:0x04f1, B:258:0x04f5, B:260:0x04fd), top: B:281:0x032f }] */
                /* JADX WARN: Removed duplicated region for block: B:251:0x04d8 A[Catch: Exception -> 0x0501, TryCatch #3 {Exception -> 0x0501, blocks: (B:251:0x04d8, B:139:0x0346, B:144:0x0354, B:146:0x035f, B:166:0x03ae, B:168:0x03b4, B:173:0x03c1, B:184:0x03dc, B:186:0x03e3, B:187:0x03f8, B:189:0x03fe, B:190:0x0401, B:192:0x0405, B:194:0x0409, B:195:0x040f, B:198:0x0419, B:200:0x041d, B:201:0x043a, B:203:0x043e, B:204:0x0442, B:206:0x0446, B:209:0x044d, B:210:0x0452, B:212:0x045a, B:215:0x0462, B:217:0x046d, B:219:0x0471, B:221:0x0477, B:222:0x047a, B:224:0x047e, B:226:0x0486, B:227:0x048a, B:228:0x048d, B:230:0x0494, B:148:0x0365, B:150:0x0370, B:152:0x0378, B:154:0x037e, B:155:0x0382, B:157:0x0388, B:159:0x0399, B:160:0x039d, B:162:0x03a3, B:164:0x03a7, B:165:0x03ab, B:142:0x034e, B:231:0x0498, B:233:0x04a0, B:235:0x04a4, B:237:0x04ad, B:238:0x04b1, B:240:0x04b5, B:243:0x04bc, B:244:0x04bf, B:246:0x04c7, B:252:0x04de, B:249:0x04d0, B:253:0x04e5, B:255:0x04eb, B:257:0x04f1, B:258:0x04f5, B:260:0x04fd), top: B:281:0x032f }] */
                /* JADX WARN: Removed duplicated region for block: B:271:0x0532  */
                /* JADX WARN: Removed duplicated region for block: B:285:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 1416
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2217321Bjb.run():void");
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.sea11", "setra12res", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception in setTranscodeResult: ");
            sb.append(e.getMessage());
            sb.append(", stack trace: ");
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(e));
            C1181120gjT.LIZJ(str2, StringBuilderCache.release(sb), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4  */
    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadFail(android.net.Uri r10, java.lang.Throwable r11) {
        /*
            r9 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            super.onLoadFail(r10, r11)
            X.1Bl9 r0 = r9.d
            r5 = 0
            r0.LJJIIZI = r5
            X.1BlD r2 = com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity.D
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SearchSynthesisBulletActivity onLoadFail: uri="
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.getClass()
            r7 = 0
            X.C2218321BlD.LIZ(r0, r7)
            java.lang.String r2 = r9.b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SearchSynthesisBulletActivity onLoadFail: "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.d(r2, r0)
            com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper r3 = r9.t4()
            r2 = 1
            if (r3 == 0) goto La4
            java.lang.String r4 = r10.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.lang.String r1 = r3.LJIIIIZZ
            java.lang.String r0 = r10.toString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5e
            r3.LJIIJJI = r2
        L5e:
            java.lang.String r6 = r11.getMessage()
            if (r6 != 0) goto L66
            java.lang.String r6 = ""
        L66:
            r8 = 8
            boolean r0 = com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper.LJIIJJI(r3, r4, r5, r6, r7, r8)
            if (r0 != r2) goto La4
        L6e:
            X.1Bl9 r1 = r9.d
            boolean r0 = r1.LJIIZILJ
            if (r0 == 0) goto L91
            boolean r0 = r1.LJIILL
            if (r0 == 0) goto L91
            r9.l5()
            com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper r3 = r9.o4()
            if (r3 == 0) goto L91
            X.1BlB r1 = r9.k
            boolean r0 = r3.LJIJJ
            if (r0 == 0) goto L91
            com.dragon.reader.lib.ReaderClient r0 = r3.LIZ
            if (r0 == 0) goto L91
            r3.LJIIJ(r9, r1)
            r3.LJII()
        L91:
            java.lang.String r0 = "url"
            java.lang.String r1 = r10.getQueryParameter(r0)
            if (r1 == 0) goto La3
            X.1BlA r0 = r9.e
            r0.getClass()
            java.lang.String r0 = "原网页死链，转码失败"
            X.C2218291BlA.LJIJJ(r5, r2, r1, r0)
        La3:
            return
        La4:
            r9.l5()
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity.onLoadFail(android.net.Uri, java.lang.Throwable):void");
    }

    public final synchronized void N4(String webViewType, NovelTranscodeResult novelTranscodeResult) {
        Boolean boolValueOf;
        C2217191BjO c2217191BjOLIZIZ;
        String strLIZJ;
        int i;
        StringBuilder sb;
        C2217201BjP c2217201BjPLIZLLL;
        C2217201BjP c2217201BjPLIZLLL2;
        Intrinsics.checkNotNullParameter(webViewType, "webViewType");
        C2218321BlD c2218321BlD = D;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchSynthesisBulletActivity loadShowPageOrUpdateData: start fromServer=");
        String strLIZIZ = null;
        if (novelTranscodeResult == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(novelTranscodeResult.LIZIZ);
        }
        sb2.append(boolValueOf);
        sb2.append(" showContainerHasRendered=");
        sb2.append(this.d.LJJIIJZLJL);
        sb2.append(" containerHasLoaded=");
        sb2.append(this.d.LJJIIJ);
        String strRelease = StringBuilderCache.release(sb2);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, webViewType);
        if (!Intrinsics.areEqual(webViewType, ProfileManager.VERSION)) {
            return;
        }
        if (novelTranscodeResult != null && (c2217191BjOLIZIZ = novelTranscodeResult.LIZIZ()) != null) {
            C2217211BjQ c2217211BjQLIZJ = c2217191BjOLIZIZ.LIZJ();
            if (c2217211BjQLIZJ != null && (c2217201BjPLIZLLL2 = c2217211BjQLIZJ.LIZLLL()) != null) {
                strLIZJ = c2217201BjPLIZLLL2.LIZJ();
            } else {
                strLIZJ = null;
            }
            C2217211BjQ c2217211BjQLIZJ2 = c2217191BjOLIZIZ.LIZJ();
            if (c2217211BjQLIZJ2 != null && (c2217201BjPLIZLLL = c2217211BjQLIZJ2.LIZLLL()) != null) {
                strLIZIZ = c2217201BjPLIZLLL.LIZIZ();
            }
            if (c2217191BjOLIZIZ.LIZLLL() == null) {
                return;
            }
            Lazy lazy = TranscodeBlackList$Novel.LIZ;
            String str = (String) novelTranscodeResult.LJII.getValue();
            if (str != null) {
                Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(TranscodeBlackList$Novel.LIZ());
                mutableSet.remove(str);
                ((Keva) TranscodeBlackList$Novel.LIZ.getValue()).storeStringSet("server_transcode_black_list_novel", mutableSet);
            }
            if (!this.d.LJJIIJ) {
                this.d.LJJIIJ = true;
                this.d.LJJIJ = System.currentTimeMillis();
                C2218321BlD.LIZ("SearchSynthesisBulletActivity loadShowPageOrUpdateData: containerLoadUrl", webViewType);
                C2218291BlA.LIZ.getClass();
                ((ConcurrentHashMap) C2218291BlA.LIZJ).put("load_show_page_time", String.valueOf(System.currentTimeMillis() - C2218291BlA.LIZIZ));
                C2218291BlA c2218291BlA = this.e;
                String strLIZLLL = c2217191BjOLIZIZ.LIZLLL();
                if (novelTranscodeResult.LIZIZ) {
                    i = 1;
                } else {
                    i = 0;
                }
                c2218291BlA.getClass();
                C2218291BlA.LJJIFFI(0, i, strLIZLLL);
                Y3(q4(), c2217191BjOLIZIZ.LIZLLL(), "4", novelTranscodeResult, false);
                C2218321BlD.LIZ("SearchSynthesisBulletActivity loadShowPageOrUpdateData: after containerLoadUrl", webViewType);
                C2218281Bl9 c2218281Bl9 = this.d;
                if (c2218281Bl9.LJIIZILJ) {
                    if (c2218281Bl9.LJIJI == null && Intrinsics.areEqual(c2217191BjOLIZIZ.LIZIZ(), "getCatalog")) {
                        C2218281Bl9 c2218281Bl92 = this.d;
                        c2218281Bl92.LJIJI = novelTranscodeResult;
                        c2218281Bl92.LJIJ = true;
                    } else {
                        this.d.LJIJ = false;
                    }
                } else if (c2218281Bl9.LJIJI == null) {
                    c2218281Bl9.LJIJI = novelTranscodeResult;
                    c2218281Bl9.LJIJ = true;
                } else {
                    c2218281Bl9.LJIJ = false;
                }
                if (!this.d.LJIIZILJ && strLIZJ != null && strLIZJ.length() != 0) {
                    C2218321BlD.LIZ("SearchSynthesisBulletActivity loadShowPageOrUpdateData: preload prev", webViewType);
                    Y3((BulletContainerView) this.w.getValue(), strLIZJ, "2", null, false);
                }
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    C2218321BlD.LIZ("SearchSynthesisBulletActivity loadShowPageOrUpdateData: preload next", webViewType);
                    Y3((BulletContainerView) this.x.getValue(), strLIZIZ, "3", null, false);
                }
                Lazy lazy2 = TranscodeLog.LIZ;
                if (novelTranscodeResult.LIZIZ) {
                    sb = StringBuilderCache.get();
                    sb.append("服务端存储渲染");
                } else {
                    sb = StringBuilderCache.get();
                    sb.append("实时转码渲染");
                }
                sb.append(webViewType);
                TranscodeLog.LIZIZ(this, StringBuilderCache.release(sb), new DuxToastCenterLocation(0, 0));
                d5(webViewType, novelTranscodeResult);
            } else {
                this.d.LJJIJIIJI = new ALambdaS127S1200000_47(this, novelTranscodeResult, webViewType, 1);
                if (this.d.LJJIIJZLJL) {
                    v5("loadShowPageOrUpdateData");
                }
            }
            C2218321BlD.LIZ("SearchSynthesisBulletActivity loadShowPageOrUpdateData: end", webViewType);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013e A[PHI: r18
      0x013e: PHI (r18v1 java.lang.String) = (r18v0 java.lang.String), (r18v4 java.lang.String), (r18v4 java.lang.String) binds: [B:65:0x013a, B:17:0x0039, B:19:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z4(java.lang.String r23, com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity.Z4(java.lang.String, com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult):void");
    }

    public final void l4(int i, String str, boolean z) {
        hideLoadingView();
        C2218641Blj.LJIILLIIL(i, str);
        SynthesisTranscodeViewModel synthesisTranscodeViewModel = this.n;
        if (synthesisTranscodeViewModel != null) {
            synthesisTranscodeViewModel.Yk1();
        }
        if (z) {
            this.d.LJIL = false;
        }
        this.d.LJIILJJIL = false;
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("SearchSynthesisBulletActivity");
        }
        super.onActivityResult(i, i2, intent);
        ActivityResultListener activityResultListener = this.i;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    public final void W4(List<Integer> list, ArrayList<FeedbackItem> arrayList, DuxBasicPanel duxBasicPanel) {
        ((ArrayList) this.l).clear();
        if (list.isEmpty()) {
            DuxToast.showText(this, "请勾选举报原因");
            return;
        }
        if (list.size() <= arrayList.size()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                ((ArrayList) this.l).add(arrayList.get(iIntValue).getText());
            }
            String string = new SearchWebFeedbackModel(new FeedbackModel(new Answer(list, this.l, ""), arrayList, "checkbox", "", "", "", "投诉举报")).toString();
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestFeedback: ");
            sb.append(string);
            ALog.d(str, StringBuilderCache.release(sb));
            TranscodingApi.LIZ.getClass();
            TranscodingApi.Companion.LIZ().requestFeedback(20005, string).continueWith(new AContinuationS687S0100000_42(this, 2));
        }
        JSONObject jSONObject = this.d.LJIIIZ;
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.l, null, null, null, 0, null, null, 63, null);
        if (jSONObject != null) {
            TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
            transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
            transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
            transcodeMoreOptionsItemClickEvent.LJJI(C2218641Blj.LIZ(jSONObject));
            transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "report_submit");
            transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_feedback_content", strJoinToString$default);
            transcodeMoreOptionsItemClickEvent.post();
        }
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        BooleanParam hideNavBar;
        ISchemaData schemaData;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        C2218291BlA.LIZ.getClass();
        ((ConcurrentHashMap) C2218291BlA.LIZJ).put("load_model_success_time", String.valueOf(System.currentTimeMillis() - C2218291BlA.LIZIZ));
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C2218321BlD c2218321BlD = D;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSynthesisBulletActivity onLoadModelSuccess: url=");
        sb.append(string);
        String strRelease = StringBuilderCache.release(sb);
        c2218321BlD.getClass();
        Uri originUrl = null;
        C2218321BlD.LIZ(strRelease, null);
        if (TranscodeSccOptimize.LIZ()) {
            TranscodeScc.LIZ.getClass();
            if (TranscodeScc.LIZIZ.contains(string)) {
                return;
            }
        }
        if (NovelTranscodeFromServer.LIZ() && DefaultPathUtils.INSTANCE.isNotNullOrEmpty(string)) {
            this.d.LJI(string);
        }
        SearchNovelHelper searchNovelHelperO4 = o4();
        if (searchNovelHelperO4 != null) {
            searchNovelHelperO4.LJIIJJI(string, this, this.d);
        }
        this.d.LJJIIZI = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchSynthesisBulletActivity onLoadModelSuccess() schemaData: ");
        BulletContext bulletContext = getBulletContext();
        SccConfig.SccLevel sccLevel = null;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null) {
            originUrl = schemaData.getOriginUrl();
        }
        sb2.append(originUrl);
        StringBuilderCache.release(sb2);
        BDXPageModel uiModel = getUiModel();
        if (uiModel != null && (hideNavBar = uiModel.getHideNavBar()) != null && Intrinsics.areEqual(hideNavBar.getValue(), Boolean.TRUE)) {
            _$_findCachedViewByID(R.id.tg__res_0x7f0a8040).setVisibility(8);
        }
        Lazy lazy = SearchTitleBarFixAB.LIZ;
        if (!((Boolean) lazy.getValue()).booleanValue() || this.k == null) {
            initTitleBar();
        }
        if (iKitViewService != null) {
            sccLevel = iKitViewService.getSccLevel();
        }
        t5(sccLevel, string);
        if (((Boolean) lazy.getValue()).booleanValue()) {
            ViewGroup viewGroup = (ViewGroup) _$_findCachedViewByID(R.id._2au_res_0x7f0ab82b);
            C2218301BlB c2218301BlB = this.k;
            if (c2218301BlB != null) {
                if (c2218301BlB.getParent() == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    viewGroup.addView(this.k, -1, -2);
                    return;
                }
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C2218301BlB)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w4(final com.bytedance.ies.bullet.service.base.IKitViewService r18, final java.lang.String r19, final java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 1258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity.w4(com.bytedance.ies.bullet.service.base.IKitViewService, java.lang.String, java.lang.String):void");
    }

    public final void J4(final WebView webView, final String str, final String str2, final NovelTranscodeResult novelTranscodeResult) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C2218291BlA.LIZ.getClass();
        ((ConcurrentHashMap) C2218291BlA.LIZJ).put("gecko_fetch_time", String.valueOf(System.currentTimeMillis() - C2218291BlA.LIZIZ));
        GeckoFetcher.Novel.LIZ(new Function2<Response, String, Unit>() { // from class: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity$injectRenderJsNovel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Response response, String str3) throws JSONException {
                String str4;
                Response resp1 = response;
                String str5 = str3;
                Intrinsics.checkNotNullParameter(resp1, "resp1");
                C2218321BlD c2218321BlD = SearchSynthesisBulletActivity.D;
                String str6 = str;
                c2218321BlD.getClass();
                C2218321BlD.LIZ("SearchSynthesisBulletActivity handleLoadUriSuccessServer: novel response inject", str6);
                int i = 0;
                if (str5 == null) {
                    if (NovelTranscodeFromServer.LIZ()) {
                        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                        long j = jCurrentTimeMillis;
                        c2218291BlA.getClass();
                        C2218291BlA.LJIIIZ(resp1, null, j, 1);
                    }
                    C2218291BlA c2218291BlA2 = this.e;
                    if (Intrinsics.areEqual(str, "4")) {
                        str4 = this.d.LJ;
                        if (str4 == null) {
                            str4 = "";
                        }
                    } else {
                        str4 = str2;
                    }
                    if (!Intrinsics.areEqual(str, "4")) {
                        i = 2;
                    }
                    c2218291BlA2.getClass();
                    C2218291BlA.LJIJJ(i, 6, str4, "转码脚本下载失败，转码失败");
                } else {
                    WebView webView2 = webView;
                    if (webView2 != null) {
                        C2218071Bko.LIZ(webView2, str5);
                    }
                    if (NovelTranscodeFromServer.LIZ()) {
                        C2218291BlA c2218291BlA3 = C2218291BlA.LIZ;
                        long j2 = jCurrentTimeMillis;
                        c2218291BlA3.getClass();
                        C2218291BlA.LJIIIZ(resp1, str5, j2, 1);
                    }
                    if (Intrinsics.areEqual(str, "4")) {
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity = this;
                        String str7 = searchSynthesisBulletActivity.d.LJ;
                        if (str7 != null) {
                            searchSynthesisBulletActivity.e.getClass();
                            C2218291BlA.LJJ(0, str7, "transcode_page_render", true);
                        }
                    } else {
                        C2218291BlA c2218291BlA4 = this.e;
                        String str8 = str2;
                        c2218291BlA4.getClass();
                        C2218291BlA.LJJ(2, str8, "fe_script_transcode", true);
                    }
                    this.H4(webView, novelTranscodeResult, str, str2, false);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void U4(String str, SccType type, String str2, IKitViewService iKitViewService) {
        String str3;
        Intrinsics.checkNotNullParameter(type, "type");
        if (TranscodeSccOptimize.LIZ()) {
            TranscodeScc.LIZ.getClass();
            TranscodeScc.LIZLLL(this, str, type, str2, iKitViewService);
            return;
        }
        C2218321BlD c2218321BlD = D;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSynthesisBulletActivity onHitSCC: url=");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, null);
        VideoTranscodeHelper videoTranscodeHelperT4 = t4();
        if (videoTranscodeHelperT4 != null && ((Boolean) CloseTranscodePageWhenHitScc.LIZ.getValue()).booleanValue()) {
            videoTranscodeHelperT4.LJIIZILJ.LIZ();
            videoTranscodeHelperT4.LJIIL();
        }
        if (this.d.LJIIZILJ) {
            l5();
            SearchNovelHelper searchNovelHelperO4 = o4();
            if (searchNovelHelperO4 != null) {
                C2218301BlB c2218301BlB = this.k;
                if (searchNovelHelperO4.LJIJJ && searchNovelHelperO4.LIZ != null) {
                    searchNovelHelperO4.LJIIJ(this, c2218301BlB);
                    searchNovelHelperO4.LJII();
                }
            }
        }
        TranscodeScc transcodeScc = TranscodeScc.LIZ;
        C2218281Bl9 c2218281Bl9 = this.d;
        SearchNovelHelper searchNovelHelperO42 = o4();
        if (searchNovelHelperO42 != null) {
            str3 = searchNovelHelperO42.LJ;
        } else {
            str3 = null;
        }
        transcodeScc.getClass();
        TranscodeScc.LIZIZ(c2218281Bl9, str3);
    }

    public final void H4(final WebView webView, final NovelTranscodeResult novelTranscodeResult, final String str, final String str2, final boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        GeckoFetcher.Normal.LIZ(new Function2<Response, String, Unit>() { // from class: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity$injectRenderJsNormal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Response response, String str3) throws JSONException {
                String str4;
                Response resp2 = response;
                String str5 = str3;
                Intrinsics.checkNotNullParameter(resp2, "resp2");
                C2218321BlD c2218321BlD = SearchSynthesisBulletActivity.D;
                String str6 = str;
                c2218321BlD.getClass();
                C2218321BlD.LIZ("SearchSynthesisBulletActivity handleLoadUriSuccessServer: normal response inject", str6);
                int i = 0;
                if (str5 == null) {
                    if (NovelTranscodeFromServer.LIZ()) {
                        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                        long j = jCurrentTimeMillis;
                        c2218291BlA.getClass();
                        C2218291BlA.LJIIIZ(resp2, null, j, 2);
                    }
                    C2218291BlA c2218291BlA2 = this.e;
                    if (Intrinsics.areEqual(str, "4")) {
                        str4 = this.d.LJ;
                        if (str4 == null) {
                            str4 = "";
                        }
                    } else {
                        str4 = str2;
                    }
                    if (!Intrinsics.areEqual(str, "4")) {
                        i = 2;
                    }
                    c2218291BlA2.getClass();
                    C2218291BlA.LJIJJ(i, 6, str4, "转码脚本下载失败，转码失败");
                } else {
                    WebView webView2 = webView;
                    if (webView2 != null) {
                        C2218071Bko.LIZ(webView2, str5);
                    }
                    if (z) {
                        if (Intrinsics.areEqual(str, "4")) {
                            SearchSynthesisBulletActivity searchSynthesisBulletActivity = this;
                            String str7 = searchSynthesisBulletActivity.d.LJ;
                            if (str7 != null) {
                                searchSynthesisBulletActivity.e.getClass();
                                C2218291BlA.LJJ(0, str7, "transcode_page_render", true);
                            }
                        } else {
                            C2218291BlA c2218291BlA3 = this.e;
                            String str8 = str2;
                            c2218291BlA3.getClass();
                            C2218291BlA.LJJ(2, str8, "fe_script_transcode", true);
                        }
                    }
                    if (NovelTranscodeFromServer.LIZ()) {
                        C2218291BlA.LIZ.getClass();
                        ((ConcurrentHashMap) C2218291BlA.LIZJ).put("gecko_inject_time", String.valueOf(System.currentTimeMillis() - C2218291BlA.LIZIZ));
                        C2218291BlA.LJIIIZ(resp2, str5, jCurrentTimeMillis, 2);
                        if (Intrinsics.areEqual(str, "4") && novelTranscodeResult != null) {
                            this.v5("handleLoadUriSuccessServer");
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void b5(final int i, final int i2, String str, final String str2, final String errorMsg) {
        BulletContainerView bulletContainerViewQ4;
        WebView webViewLJI;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (NovelTranscodeFromServer.LIZ() && str2 != null) {
            if ((Intrinsics.areEqual(str, ProfileManager.VERSION) || Intrinsics.areEqual(str, "4")) && this.d.LJJIIJZLJL && (bulletContainerViewQ4 = q4()) != null && (webViewLJI = C2218071Bko.LJI(bulletContainerViewQ4)) != null) {
                C2218071Bko.LIZIZ(webViewLJI, new Function1<C2217561Bjz, Unit>() { // from class: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity$sendFailToFe$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C2217561Bjz c2217561Bjz) {
                        C2217561Bjz novelJS = c2217561Bjz;
                        Intrinsics.checkNotNullParameter(novelJS, "$this$novelJS");
                        String url = str2;
                        int i3 = i;
                        String errorMsg2 = errorMsg;
                        Integer numValueOf = Integer.valueOf(i2);
                        novelJS.getClass();
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(errorMsg2, "errorMsg");
                        WebView webView = novelJS.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("window.__sj_open_page_fail_event({'error_type': ");
                        sb.append(i3);
                        sb.append(", 'error_msg': '");
                        sb.append(errorMsg2);
                        sb.append("', 'error_code': ");
                        sb.append(numValueOf);
                        sb.append("})");
                        C2218071Bko.LIZ(webView, StringBuilderCache.release(sb));
                        Lazy lazy = TranscodeLog.LIZ;
                        if (TranscodeLog.LIZ()) {
                            WebView webView2 = novelJS.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("console.log('sendFail:');console.log(");
                            sb2.append(url);
                            sb2.append(')');
                            C2218071Bko.LIZ(webView2, StringBuilderCache.release(sb2));
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y3(final BulletContainerView bulletContainerView, String str, final String str2, final NovelTranscodeResult novelTranscodeResult, final boolean z) throws JSONException {
        final boolean z2;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = str;
        final boolean z3 = true;
        if (!Intrinsics.areEqual(str2, "2") && !Intrinsics.areEqual(str2, "3")) {
            z2 = false;
        } else {
            z2 = true;
        }
        C2218321BlD c2218321BlD = D;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSynthesisBulletActivity containerLoadUrl: url=");
        sb.append((String) objectRef.element);
        String strRelease = StringBuilderCache.release(sb);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, str2);
        if (((CharSequence) objectRef.element).length() == 0) {
            C2218641Blj.LJIILLIIL(3204, "小说转码预加载链接为空");
            return;
        }
        if (z2) {
            C2218291BlA c2218291BlA = this.e;
            C2218281Bl9 c2218281Bl9 = this.d;
            String str3 = (String) objectRef.element;
            c2218291BlA.getClass();
            C2218291BlA.LJI(c2218281Bl9, str3);
        }
        if (!Intrinsics.areEqual(objectRef.element, "https://lf3-static.bytednsdoc.com/obj/eden-cn/nuvklogbvs/douyin_novel_empty.html") && NovelTranscodeFromServer.LIZ() && NovelTranscodeHideDomain.LIZ() && Intrinsics.areEqual(str2, "4")) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("origin_url", objectRef.element);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_novel_transcode_show_page_load", jSONObject, "com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity", "com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity", "containerLoadUrl", "(Lcom/bytedance/ies/bullet/ui/common/BulletContainerView;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/bullet/transcode/NovelTranscodeResult;Z)V", "0");
        } else {
            z3 = false;
        }
        if (bulletContainerView != null) {
            TimonTransmit.android_view_View_post(bulletContainerView, new Runnable() { // from class: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity$containerLoadUrl$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ContextProviderFactory contextProviderFactory;
                    BulletContainerView bulletContainerView2 = bulletContainerView;
                    Uri uriOldToNew = BulletUriBuilder.oldToNew(objectRef.element);
                    if (z3) {
                        contextProviderFactory = new ContextProviderFactory();
                        String str4 = str2;
                        Ref.ObjectRef<String> objectRef2 = objectRef;
                        boolean z4 = z2;
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity = this;
                        NovelTranscodeResult novelTranscodeResult2 = novelTranscodeResult;
                        SearchSynthesisBulletActivity.D.getClass();
                        C2218321BlD.LIZ("SearchSynthesisBulletActivity containerLoadUrl: inject webViewClient", str4);
                        contextProviderFactory.registerProvider(BulletWebViewClient.class, new ALambdaS8S1310000_31(str4, (String) objectRef2, (Ref.ObjectRef<String>) z4, (boolean) searchSynthesisBulletActivity, (SearchSynthesisBulletActivity) novelTranscodeResult2, (NovelTranscodeResult) 1));
                    } else {
                        contextProviderFactory = null;
                    }
                    final String str5 = str2;
                    final SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = this;
                    final boolean z5 = z2;
                    final Ref.ObjectRef<String> objectRef3 = objectRef;
                    final BulletContainerView bulletContainerView3 = bulletContainerView;
                    final NovelTranscodeResult novelTranscodeResult3 = novelTranscodeResult;
                    final boolean z6 = z;
                    bulletContainerView2.loadUri(uriOldToNew, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.1BkV
                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadFail(Uri uri, Throwable e) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            super.onLoadFail(uri, e);
                            String strLIZIZ = FunctoolsKt.LIZIZ(this);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("virtual page onLoadFail: ");
                            sb2.append(uri);
                            sb2.append(", webViewType: ");
                            sb2.append(str5);
                            ALog.d(strLIZIZ, StringBuilderCache.release(sb2));
                            BulletContainerView bulletContainerView4 = bulletContainerView3;
                            if (bulletContainerView4 != null) {
                                bulletContainerView4.removeLifeCycleListener(this);
                            }
                            if (Intrinsics.areEqual(str5, "4")) {
                                SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                                String str6 = searchSynthesisBulletActivity3.d.LJ;
                                if (str6 != null) {
                                    searchSynthesisBulletActivity3.e.getClass();
                                    C2218291BlA.LJIJJ(0, 100012, str6, "转码页加载失败");
                                    return;
                                }
                                return;
                            }
                            C2218291BlA c2218291BlA2 = searchSynthesisBulletActivity2.e;
                            String str7 = objectRef3.element;
                            c2218291BlA2.getClass();
                            C2218291BlA.LJIJJ(2, 1, str7, "原网页死链，转码失败");
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                            BulletContainerView bulletContainerView4;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            super.onLoadStart(uri, iBulletContainer);
                            String strLIZIZ = FunctoolsKt.LIZIZ(this);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("virtual page onLoadStart: ");
                            sb2.append(uri);
                            sb2.append(", webViewType: ");
                            sb2.append(str5);
                            ALog.d(strLIZIZ, StringBuilderCache.release(sb2));
                            if (Intrinsics.areEqual(str5, "2") || Intrinsics.areEqual(str5, "3")) {
                                C2218291BlA c2218291BlA2 = searchSynthesisBulletActivity2.e;
                                String str6 = objectRef3.element;
                                c2218291BlA2.getClass();
                                C2218291BlA.LJJ(2, str6, "original_website_load", true);
                            }
                            if ((iBulletContainer instanceof BulletContainerView) && (bulletContainerView4 = (BulletContainerView) iBulletContainer) != null) {
                                bulletContainerView4.setLoadingView(new BaseViewService() { // from class: X.0qKO
                                    @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
                                    public final FrameLayout.LayoutParams getErrorViewLayoutParams(String type) {
                                        Intrinsics.checkNotNullParameter(type, "type");
                                        return new FrameLayout.LayoutParams(-1, -1);
                                    }

                                    @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
                                    public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String type) {
                                        Intrinsics.checkNotNullParameter(type, "type");
                                        return new FrameLayout.LayoutParams(-1, -1);
                                    }

                                    @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
                                    public final ILoadingView createLoadingView(Context context, String type) {
                                        Intrinsics.checkNotNullParameter(context, "context");
                                        Intrinsics.checkNotNullParameter(type, "type");
                                        BulletLoadView bulletLoadView = new BulletLoadView(context, null, 6, 0);
                                        bulletLoadView.getView();
                                        bulletLoadView.setBackgroundResource(R.color.white);
                                        return bulletLoadView;
                                    }
                                });
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) throws JSONException {
                            View viewRealView;
                            C2218011Bki c2218011BkiLJ;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            super.onKitViewCreate(uri, iKitViewService);
                            String strLIZIZ = FunctoolsKt.LIZIZ(this);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("virtual page onKitViewCreate: ");
                            sb2.append(uri);
                            sb2.append(", webViewType: ");
                            sb2.append(str5);
                            ALog.d(strLIZIZ, StringBuilderCache.release(sb2));
                            WebView webView = null;
                            if (iKitViewService != null) {
                                viewRealView = iKitViewService.realView();
                            } else {
                                viewRealView = null;
                            }
                            if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null && (c2218011BkiLJ = C2218071Bko.LJ(webView, true)) != null) {
                                String str6 = str5;
                                boolean z7 = z5;
                                Intrinsics.checkNotNullParameter(str6, "<set-?>");
                                c2218011BkiLJ.LIZ = str6;
                                if (TranscodeSccOptimize.LIZ() && z7) {
                                    c2218011BkiLJ.LIZIZ = "content_preload";
                                    c2218011BkiLJ.LIZJ = true;
                                }
                            }
                            TTWebViewExtension tTWebViewExtension = new TTWebViewExtension(webView);
                            if (TranscodeSccOptimize.LIZ()) {
                                TranscodeScc transcodeScc = TranscodeScc.LIZ;
                                String str7 = searchSynthesisBulletActivity2.d.LIZJ;
                                transcodeScc.getClass();
                                TranscodeScc.LIZ(tTWebViewExtension, str7);
                            }
                            if (z5) {
                                TranscodeScc transcodeScc2 = TranscodeScc.LIZ;
                                SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                                String str8 = str5;
                                transcodeScc2.getClass();
                                tTWebViewExtension.setTTSafeBrowsingListener((IWebViewExtension.TTSafeBrowsingListener) new C2218731Bls(iKitViewService, searchSynthesisBulletActivity3, str8));
                            }
                            String str9 = str5;
                            switch (str9.hashCode()) {
                                case 50:
                                    if (!str9.equals("2")) {
                                        return;
                                    }
                                    break;
                                case 51:
                                    if (!str9.equals("3")) {
                                        return;
                                    }
                                    break;
                                case 52:
                                    if (!str9.equals("4")) {
                                        return;
                                    }
                                    break;
                                default:
                                    return;
                            }
                            SearchTranscodeWebViewJSB searchTranscodeWebViewJSB = new SearchTranscodeWebViewJSB(searchSynthesisBulletActivity2, PageType.NOVEL, str5, null, false, null);
                            searchTranscodeWebViewJSB.setCommonLogicProcessor(new TranscodeCommonLogicProcessor(searchTranscodeWebViewJSB));
                            ((ConcurrentHashMap) searchSynthesisBulletActivity2.z).put(objectRef3.element, searchTranscodeWebViewJSB.getCommonLogicProcessor());
                            if (webView == null) {
                                return;
                            }
                            webView.addJavascriptInterface(searchTranscodeWebViewJSB, "WebTranscodeJSBridge");
                        }

                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                        /* JADX WARN: Removed duplicated region for block: B:27:0x00a5  */
                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onLoadUriSuccess(android.net.Uri r18, com.bytedance.ies.bullet.service.base.IKitViewService r19) {
                            /*
                                Method dump skipped, instructions count: 876
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C2217881BkV.onLoadUriSuccess(android.net.Uri, com.bytedance.ies.bullet.service.base.IKitViewService):void");
                        }
                    });
                }
            });
        }
    }
}
