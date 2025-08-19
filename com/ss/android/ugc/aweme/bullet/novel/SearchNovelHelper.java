package com.ss.android.ugc.aweme.bullet.novel;

import O.O;
import X.C0O55;
import X.C0Z8X;
import X.C101Z;
import X.C2177391A3i;
import X.C2216121Bhf;
import X.C2217021Bj7;
import X.C2217051BjA;
import X.C2217151BjK;
import X.C2217181BjN;
import X.C2217191BjO;
import X.C2217201BjP;
import X.C2217211BjQ;
import X.C2217221BjR;
import X.C2217291BjY;
import X.C2217301BjZ;
import X.C2217381Bjh;
import X.C2217391Bji;
import X.C2217411Bjk;
import X.C2217651Bk8;
import X.C2217941Bkb;
import X.C2218281Bl9;
import X.C2218291BlA;
import X.C2218301BlB;
import X.C2218321BlD;
import X.C601602Gd;
import X.C853520XTn;
import Y.ACListenerS50S0100000_13;
import Y.ACallableS1S3100000_26;
import Y.ADListenerS726S0100000_47;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.dragon.reader.lib.DefaultLineParser;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.annotation.TextType;
import com.dragon.reader.lib.datalevel.AbsBookProviderProxy;
import com.dragon.reader.lib.dispatcher.IReceiver;
import com.dragon.reader.lib.drawlevel.DefaultPageDrawHelper;
import com.dragon.reader.lib.drawlevel.view.PageViewLayout;
import com.dragon.reader.lib.interfaces.IBookProvider;
import com.dragon.reader.lib.interfaces.ILogDependency;
import com.dragon.reader.lib.interfaces.IReaderDependency;
import com.dragon.reader.lib.model.PageSelectedArgs;
import com.dragon.reader.lib.model.TurnPageByUserArgs;
import com.dragon.reader.lib.pager.AbsFrameController;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.pager.PagerClickArgs;
import com.dragon.reader.lib.parserlevel.interfaces.IDataParser;
import com.dragon.reader.lib.parserlevel.model.ContentParseResult;
import com.dragon.reader.lib.parserlevel.model.ContentParserArgs;
import com.dragon.reader.lib.parserlevel.model.RawData;
import com.dragon.reader.lib.parserlevel.model.page.EmptyPage;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.DefaultPageViewUpdateHandler;
import com.dragon.reader.lib.support.DefaultUIEventListener;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import com.dragon.reader.parser.normal.AbsChapterParser;
import com.dragon.reader.parser.normal.line.AbsLineParser;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.bullet.SearchNativeReaderAB;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.ss.android.ugc.aweme.bullet.reader.NovelMenuLayout;
import com.ss.android.ugc.aweme.bullet.reader.SearchBookProvider;
import com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeBlackList$Novel;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeFromServer;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeTypeSignalSupport;
import com.ss.android.ugc.aweme.bullet.views.BulletLoadView;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.model.TranscodingResponse;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS356S0300000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class SearchNovelHelper {
    public static final C2218321BlD LJJIFFI;
    public static final int[] LJJII;
    public ReaderClient LIZ;
    public NovelMenuLayout LIZLLL;
    public TextView LJFF;
    public FrameLayout LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public ObjectAnimator LJIIIZ;
    public ISchemaData LJIIJ;
    public String LJIIJJI;
    public boolean LJIILJJIL;
    public long LJIIZILJ;
    public boolean LJIJ;
    public long LJIJI;
    public boolean LJIJJLI;
    public C2217191BjO LIZIZ = new C2217191BjO("", new C2217211BjQ("", new C2217221BjR("", "", "", "", "", "", "", "", "", "", ""), "", null, null, "", "", "", "", "", "", new C2217201BjP("", "", ""), null, "", "", "", Boolean.FALSE, 0, "", "", 0), "", 0);
    public C2217191BjO LIZJ = new C2217191BjO("", new C2217211BjQ("", new C2217221BjR("", "", "", "", "", "", "", "", "", "", ""), "", null, null, "", "", "", "", "", "", new C2217201BjP("", "", ""), null, "", "", "", Boolean.FALSE, 0, "", "", 0), "", 0);
    public String LJ = "no_init";
    public String LJIIL = "chapter_not_init";
    public String LJIILIIL = "unknown";
    public final List<String> LJIILL = new ArrayList();
    public final C2217941Bkb LJIILLIIL = new C2217941Bkb();
    public final boolean LJIJJ = SearchNativeReaderAB.LIZ();
    public final Gson LJIL = new Gson();
    public boolean LJJ = true;
    public final SearchNovelHelper$hideCatalogLoadListener$1 LJJI = new C2217651Bk8() { // from class: com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper$hideCatalogLoadListener$1
        @Override // X.C2217651Bk8, X.InterfaceC2217671BkA
        public final void LIZ(FragmentActivity fragmentActivity) {
            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
            ISchemaData iSchemaData = this.LIZ.LJIIJ;
            String strValueOf = String.valueOf(System.currentTimeMillis() - this.LIZ.LJIJI);
            c2218291BlA.getClass();
            C2218291BlA.LJIILJJIL(iSchemaData, strValueOf, "hide_catalog", "2");
            ThreadUtilsKt.runOnMainThread(new ALambdaS878S0100000_47(this.LIZ, 175));
        }

        @Override // X.C2217651Bk8, X.InterfaceC2217671BkA
        public final void LIZIZ(FragmentActivity fragmentActivity) {
            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
            ISchemaData iSchemaData = this.LIZ.LJIIJ;
            String strValueOf = String.valueOf(System.currentTimeMillis() - this.LIZ.LJIJI);
            c2218291BlA.getClass();
            C2218291BlA.LJIILJJIL(iSchemaData, strValueOf, "hide_catalog", "3");
            ThreadUtilsKt.runOnMainThread(new ALambdaS878S0100000_47(this.LIZ, 174));
        }

        @Override // X.C2217651Bk8, X.InterfaceC2217671BkA
        public final void LIZLLL(int i) {
            if (i == 2001) {
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                ISchemaData iSchemaData = this.LIZ.LJIIJ;
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.LIZ.LJIJI);
                c2218291BlA.getClass();
                C2218291BlA.LJIILJJIL(iSchemaData, strValueOf, "hide_catalog", "5");
            }
        }
    };

    public final void LJII() {
        NovelMenuLayout novelMenuLayout;
        DmtStatusView dmtStatusView;
        if (this.LJIJJ && (novelMenuLayout = this.LIZLLL) != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(novelMenuLayout, R.id.uje)) != null) {
            dmtStatusView.setVisibility(8);
            dmtStatusView.reset();
        }
    }

    static {
        new C2217291BjY();
        LJJIFFI = C2218321BlD.LIZ;
        LJJII = new int[]{17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28};
    }

    public final void LJIILL() {
        NovelMenuLayout novelMenuLayout;
        BulletLoadView bulletLoadView;
        if (this.LJIJJ && (novelMenuLayout = this.LIZLLL) != null && (bulletLoadView = (BulletLoadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(novelMenuLayout, R.id.uje)) != null) {
            NovelMenuLayout novelMenuLayout2 = this.LIZLLL;
            if (novelMenuLayout2 != null) {
                int theme = novelMenuLayout2.getTheme();
                bulletLoadView.getView();
                bulletLoadView.setBackgroundColor(C2217381Bjh.LIZ(theme));
            } else {
                bulletLoadView.getView();
                bulletLoadView.setBackgroundResource(R.color.white);
            }
            bulletLoadView.setVisibility(0);
            bulletLoadView.showLoading();
        }
    }

    public final void LJI() {
        NovelMenuLayout novelMenuLayout;
        if (this.LJIJJ) {
            NovelMenuLayout novelMenuLayout2 = this.LIZLLL;
            if (novelMenuLayout2 != null) {
                novelMenuLayout2.setVisibility(8);
            }
        } else {
            NovelMenuLayout novelMenuLayout3 = this.LIZLLL;
            if (novelMenuLayout3 != null) {
                ViewGroup viewGroup = novelMenuLayout3.e;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                ViewGroup viewGroup2 = novelMenuLayout3.f;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                novelMenuLayout3.LJIIZILJ(false);
                novelMenuLayout3.D = false;
                if (this.LJIJJ && (novelMenuLayout = this.LIZLLL) != null) {
                    novelMenuLayout.framePager.setVisibility(8);
                }
            }
        }
        FrameLayout frameLayout = this.LJI;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        FrameLayout frameLayout2 = this.LJI;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(0.0f);
        }
        TextView textView = this.LJFF;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public final void LJIIIIZZ() {
        int measuredHeight;
        ObjectAnimator objectAnimator = this.LJIIIZ;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        FrameLayout frameLayout = this.LJI;
        if (frameLayout != null) {
            measuredHeight = frameLayout.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJI, "translationY", 0.0f, -measuredHeight);
        this.LJIIIZ = objectAnimatorOfFloat;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.setDuration(250L);
        ObjectAnimator objectAnimator2 = this.LJIIIZ;
        Intrinsics.checkNotNull(objectAnimator2);
        TimonTransmit.android_animation_Animator_addListener(objectAnimator2, new AnimatorListenerAdapter() { // from class: X.1Bjs
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ObjectAnimator objectAnimator3 = this.a.LJIIIZ;
                Intrinsics.checkNotNull(objectAnimator3);
                TimonTransmit.android_animation_Animator_removeListener(objectAnimator3, this);
                FrameLayout frameLayout2 = this.a.LJI;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ObjectAnimator objectAnimator3 = this.a.LJIIIZ;
                Intrinsics.checkNotNull(objectAnimator3);
                TimonTransmit.android_animation_Animator_removeListener(objectAnimator3, this);
                FrameLayout frameLayout2 = this.a.LJI;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
            }
        });
        ObjectAnimator objectAnimator3 = this.LJIIIZ;
        Intrinsics.checkNotNull(objectAnimator3);
        objectAnimator3.start();
    }

    public final void LJIILIIL() {
        String strLIZLLL;
        C2217211BjQ c2217211BjQLIZJ = this.LIZJ.LIZJ();
        if (c2217211BjQLIZJ != null && (strLIZLLL = this.LIZIZ.LIZLLL()) != null) {
            C2217301BjZ c2217301BjZ = new C2217301BjZ(c2217211BjQLIZJ.LJI(), c2217211BjQLIZJ.LJIIJJI(), c2217211BjQLIZJ.LJIIL());
            Keva kevaLIZJ = C2217291BjY.LIZJ();
            String strC = O.C("chapter_store_data", DeviceidManager.INSTANCE.tryGetDeviceId(), strLIZLLL);
            try {
                kevaLIZJ.storeString(strC, GsonUtil.toJson(c2217301BjZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.nov.sea187", "sacha5sto1d", "java/lang/Exception", ProfileManager.VERSION);
                ALog.w("CommonKevaUtils", O.C("can storeGsonObject ", C2217301BjZ.class.getSimpleName(), ", key=", strC), e);
            }
        }
    }

    public final void LJIILJJIL() {
        ObjectAnimator objectAnimator;
        if (this.LIZLLL == null || !Intrinsics.areEqual(this.LJ, MiPushMessage.KEY_CONTENT)) {
            return;
        }
        NovelMenuLayout novelMenuLayout = this.LIZLLL;
        if (novelMenuLayout != null) {
            if (novelMenuLayout.D) {
                novelMenuLayout.LIZJ();
                LJIIIIZZ();
                return;
            }
            novelMenuLayout.setVisibility(0);
        }
        NovelMenuLayout novelMenuLayout2 = this.LIZLLL;
        if (novelMenuLayout2 != null) {
            novelMenuLayout2.setSchemaData(this.LJIIJ);
        }
        NovelMenuLayout novelMenuLayout3 = this.LIZLLL;
        if (novelMenuLayout3 != null && ((objectAnimator = novelMenuLayout3.S) == null || !objectAnimator.isRunning())) {
            if (novelMenuLayout3.E) {
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                ISchemaData iSchemaData = novelMenuLayout3.I;
                c2218291BlA.getClass();
                C2218291BlA.LJIL(iSchemaData, "function_panel");
            }
            ViewGroup viewGroup = novelMenuLayout3.e;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            Intrinsics.checkNotNullExpressionValue(novelMenuLayout3.getContext(), "getContext(...)");
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(novelMenuLayout3, R.id.a_x_res_0x7f0a0c61), "translationY", C0O55.LIZ(r4, 110.0f), 0.0f);
            novelMenuLayout3.S = objectAnimatorOfFloat;
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            objectAnimatorOfFloat.setDuration(250L);
            ObjectAnimator objectAnimator2 = novelMenuLayout3.S;
            Intrinsics.checkNotNull(objectAnimator2);
            objectAnimator2.start();
            novelMenuLayout3.D = true;
            novelMenuLayout3.E = false;
        }
        ObjectAnimator objectAnimator3 = this.LJIIIZ;
        if (objectAnimator3 != null && objectAnimator3.isRunning()) {
            return;
        }
        FrameLayout frameLayout = this.LJI;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJI, "translationY", -C0O55.LIZ(AppContextManager.INSTANCE.getApplicationContext(), 110.0f), 0.0f);
        this.LJIIIZ = objectAnimatorOfFloat2;
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        objectAnimatorOfFloat2.setDuration(250L);
        ObjectAnimator objectAnimator4 = this.LJIIIZ;
        Intrinsics.checkNotNull(objectAnimator4);
        objectAnimator4.start();
    }

    public final void LIZ(final SearchSynthesisBulletActivity searchSynthesisBulletActivity) {
        C2217151BjK c2217151BjK;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.LIZ == null && this.LJIJJ) {
            String strLIZLLL = this.LIZIZ.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            C2217151BjK c2217151BjK2 = new C2217151BjK(strLIZLLL);
            C2216121Bhf c2216121Bhf = new C2216121Bhf(this);
            DefaultUIEventListener defaultUIEventListener = new DefaultUIEventListener() { // from class: X.1BiQ
                @Override // com.dragon.reader.lib.support.DefaultUIEventListener, com.dragon.reader.lib.interfaces.IUIEventListener
                public final void LIZJ() {
                    this.b.LJIILJJIL();
                }

                @Override // com.dragon.reader.lib.support.DefaultUIEventListener, com.dragon.reader.lib.interfaces.IUIEventListener
                public final void LIZ() {
                    SearchNovelHelper searchNovelHelper = this.b;
                    searchNovelHelper.getClass();
                    searchNovelHelper.LJIILIIL = "previous";
                }

                @Override // com.dragon.reader.lib.support.DefaultUIEventListener, com.dragon.reader.lib.interfaces.IUIEventListener
                public final void LIZIZ() {
                    SearchNovelHelper searchNovelHelper = this.b;
                    searchNovelHelper.getClass();
                    searchNovelHelper.LJIILIIL = "previous";
                }

                @Override // com.dragon.reader.lib.support.DefaultUIEventListener, com.dragon.reader.lib.interfaces.IUIEventListener
                public final void LJ() {
                    SearchNovelHelper searchNovelHelper = this.b;
                    searchNovelHelper.getClass();
                    searchNovelHelper.LJIILIIL = "next";
                }

                @Override // com.dragon.reader.lib.support.DefaultUIEventListener, com.dragon.reader.lib.interfaces.IUIEventListener
                public final boolean LIZLLL(PagerClickArgs pagerClickArgs) {
                    IDragonPage currentPageData;
                    AbsFrameController controller;
                    AbsFrameController controller2;
                    SearchNovelHelper searchNovelHelper = this.b;
                    searchNovelHelper.getClass();
                    searchNovelHelper.LJIILIIL = "next";
                    FramePager pager = pagerClickArgs.getPager();
                    IDragonPage nextData = null;
                    if (pager != null && (controller2 = pager.getController()) != null) {
                        currentPageData = controller2.getCurrentPageData();
                    } else {
                        currentPageData = null;
                    }
                    FramePager pager2 = pagerClickArgs.getPager();
                    if (pager2 != null && (controller = pager2.getController()) != null) {
                        nextData = controller.getNextData(currentPageData);
                    }
                    String strLJI = this.a.getCatalogProvider().LJI(StringsKt__StringsJVMKt.replace$default(this.b.LJIIL, "_next_page", "", false, 4, (Object) null));
                    if ((currentPageData != null && !(currentPageData instanceof EmptyPage)) || ((nextData != null && !(nextData instanceof EmptyPage)) || (strLJI != null && strLJI.length() != 0))) {
                        return false;
                    }
                    return true;
                }
            };
            ReaderClient.Builder builder = new ReaderClient.Builder(searchSynthesisBulletActivity);
            builder.setBookProvider(c2217151BjK2);
            builder.setReaderDependency(new IReaderDependency() { // from class: X.0iw6
                @Override // com.dragon.reader.lib.interfaces.IReaderDependency
                public final List<String> getConfigUrl() {
                    return new ArrayList();
                }

                @Override // com.dragon.reader.lib.interfaces.IReaderDependency
                public final List<String> getReportUrl() {
                    return new ArrayList();
                }

                @Override // com.dragon.reader.lib.interfaces.IReaderDependency
                public final String getChannelName() {
                    C1264590iu6 c1264590iu6 = C1265600ivj.LIZLLL;
                    String channel = C1266580ixJ.LIZ.getChannel();
                    if (channel == null) {
                        return "";
                    }
                    return channel;
                }

                @Override // com.dragon.reader.lib.interfaces.IReaderDependency
                public final String getDeviceId() {
                    String serverDeviceId = TeaAgent.getServerDeviceId();
                    if (serverDeviceId == null) {
                        return "";
                    }
                    return serverDeviceId;
                }

                @Override // com.dragon.reader.lib.interfaces.IReaderDependency
                public final int getUpdateVersionCode() {
                    C1264590iu6 c1264590iu6 = C1265600ivj.LIZLLL;
                    return (int) C1266580ixJ.LIZ.getUpdateVersionCode();
                }

                @Override // com.dragon.reader.lib.interfaces.IReaderDependency
                public final int getAppId() {
                    C1264590iu6 c1264590iu6 = C1265600ivj.LIZLLL;
                    String appId = C1266580ixJ.LIZ.getAppId();
                    if (appId == null) {
                        appId = "0";
                    }
                    return Integer.parseInt(appId);
                }
            });
            builder.setChapterParser(new AbsChapterParser() { // from class: X.1BhD
                @Override // com.dragon.reader.parser.normal.AbsChapterParser
                public final IDataParser initContentParser() {
                    return new IDataParser() { // from class: X.1BhE
                        /* JADX WARN: Type inference failed for: r3v1, types: [X.0H8Z] */
                        @Override // com.dragon.reader.lib.parserlevel.interfaces.IDataParser
                        public final ContentParseResult parse(ContentParserArgs contentParserArgs) {
                            String string;
                            int i;
                            boolean z;
                            Intrinsics.checkNotNullParameter(contentParserArgs, "contentParserArgs");
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new RawData(contentParserArgs.getChapterInfo().getChapterName(), TextType.TITLE));
                            try {
                                List<String> listLIZJ = new Object() { // from class: X.0H8Z
                                    public final List<String> LIZ = new ArrayList();
                                    public int LIZIZ = -1;
                                    public int LIZJ = 0;
                                    public final StringBuilder LIZLLL = new StringBuilder();

                                    public final void LIZIZ(char[] cArr) {
                                        int i2;
                                        int i3 = this.LIZIZ;
                                        if (i3 >= 0 && (i2 = this.LIZJ) > 0) {
                                            this.LIZLLL.append(new String(cArr, i3, i2));
                                            this.LIZIZ = -1;
                                            this.LIZJ = 0;
                                        }
                                        if (this.LIZLLL.length() <= 0) {
                                            return;
                                        }
                                        String strReplaceFirst = this.LIZLLL.toString().trim().replace("\n", "").replace("\t", "").replace("\r", "").replace("&nbsp;", "").replaceFirst("\\s*", "");
                                        if (!TextUtils.isEmpty(strReplaceFirst)) {
                                            ((ArrayList) this.LIZ).add(strReplaceFirst);
                                        }
                                        this.LIZLLL.setLength(0);
                                    }

                                    public final List<String> LIZJ(String str) {
                                        int i2;
                                        if (!TextUtils.isEmpty(str)) {
                                            ((ArrayList) this.LIZ).clear();
                                            this.LIZJ = 0;
                                            this.LIZIZ = -1;
                                            char[] charArray = str.toCharArray();
                                            int[] iArr = {0};
                                            int length = charArray.length;
                                            while (true) {
                                                int i3 = 0;
                                                while (true) {
                                                    int i4 = iArr[0];
                                                    if (i4 < length) {
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 2) {
                                                                    if (i3 != 3) {
                                                                        if (i3 != 4) {
                                                                            if (i3 == 5) {
                                                                                if (this.LIZIZ < 0) {
                                                                                    this.LIZIZ = i4 - 1;
                                                                                }
                                                                                this.LIZJ++;
                                                                                i3 = new int[]{1, 0, 2, 3, 5, 5}[LIZ(iArr, charArray)];
                                                                            }
                                                                        } else {
                                                                            i3 = new int[]{1, 0, 2, 3, 5, 5}[LIZ(iArr, charArray)];
                                                                        }
                                                                    } else {
                                                                        int i5 = this.LIZIZ;
                                                                        if (i5 >= 0 && (i2 = this.LIZJ) > 0) {
                                                                            this.LIZLLL.append(new String(charArray, i5, i2));
                                                                            this.LIZIZ = -1;
                                                                            this.LIZJ = 0;
                                                                        }
                                                                        i3 = new int[]{1, 0, 2, 3, 4, 3}[LIZ(iArr, charArray)];
                                                                    }
                                                                } else {
                                                                    i3 = new int[]{1, 0, 2, 2, 1, 2}[LIZ(iArr, charArray)];
                                                                }
                                                            } else {
                                                                i3 = new int[]{5, 0, 1, 3, 5, 5}[LIZ(iArr, charArray)];
                                                            }
                                                        } else {
                                                            i3 = new int[]{1, 0, 2, 0, 0, 0}[LIZ(iArr, charArray)];
                                                        }
                                                    } else {
                                                        return new ArrayList(this.LIZ);
                                                    }
                                                }
                                            }
                                        } else {
                                            throw new RuntimeException("run the empty content is illegal");
                                        }
                                    }

                                    public final int LIZ(int[] iArr, char[] cArr) {
                                        boolean z2;
                                        char c;
                                        int i2 = iArr[0];
                                        if (cArr.length - i2 >= 3 && cArr[i2] == '<' && cArr[i2 + 1] == 'p' && cArr[i2 + 2] == '>') {
                                            iArr[0] = i2 + 3;
                                            LIZIZ(cArr);
                                            return 0;
                                        }
                                        int i3 = iArr[0];
                                        if (cArr.length - i3 >= 4 && cArr[i3] == '<' && cArr[i3 + 1] == '/' && cArr[i3 + 2] == 'p' && cArr[i3 + 3] == '>') {
                                            iArr[0] = i3 + 4;
                                            LIZIZ(cArr);
                                            return 1;
                                        }
                                        int i4 = iArr[0];
                                        if (cArr.length - i4 >= 3 && cArr[i4] == '<' && cArr[i4 + 1] == 'p' && cArr[i4 + 2] == ' ') {
                                            iArr[0] = i4 + 3;
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            LIZIZ(cArr);
                                            return 2;
                                        }
                                        int i5 = iArr[0];
                                        if (cArr.length - i5 >= 2 && cArr[i5] == '<' && ((c = cArr[i5 + 1]) < 'a' ? !(c < 'A' || c > 'Z') : c <= 'z')) {
                                            iArr[0] = i5 + 2;
                                            return 3;
                                        }
                                        int i6 = iArr[0];
                                        if (cArr.length - i6 >= 3 && cArr[i6] == '<' && cArr[i6 + 1] == '/') {
                                            iArr[0] = i6 + 2;
                                            return 3;
                                        }
                                        int i7 = iArr[0];
                                        if (cArr.length - i7 >= 1 && cArr[i7] == '>') {
                                            iArr[0] = i7 + 1;
                                            return 4;
                                        }
                                        iArr[0] = iArr[0] + 1;
                                        return 5;
                                    }
                                }.LIZJ(contentParserArgs.getOriginalContent());
                                Intrinsics.checkNotNullExpressionValue(listLIZJ, "run(...)");
                                Iterator<String> it = listLIZJ.iterator();
                                int i2 = 0;
                                while (it.hasNext()) {
                                    int i3 = i2 + 1;
                                    boolean z2 = false;
                                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(Html.fromHtml(it.next()).toString(), "\\n", "", false, 4, (Object) null);
                                    int length = strReplace$default.length() - 1;
                                    int i4 = 0;
                                    while (i4 <= length) {
                                        if (!z2) {
                                            i = i4;
                                        } else {
                                            i = length;
                                        }
                                        if (Intrinsics.compare((int) strReplace$default.charAt(i), 32) > 0) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (!z2) {
                                            if (!z) {
                                                z2 = true;
                                            } else {
                                                i4++;
                                            }
                                        } else if (z) {
                                            length--;
                                        }
                                    }
                                    String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strReplace$default.subSequence(i4, length + 1).toString(), "\u3000", "", false, 4, (Object) null);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("");
                                    sb.append(strReplace$default2);
                                    arrayList.add(new RawData(i2, StringBuilderCache.release(sb), TextType.PARAGRAPH));
                                    i2 = i3;
                                }
                                return new ContentParseResult(contentParserArgs.getChapterInfo(), arrayList, false);
                            } catch (RuntimeException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.rea1.ChapterParser$initContentParser$1", "pa", "java/lang/RuntimeException", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("parse error:");
                                sb2.append(e.getMessage());
                                ALog.e("ChapterParser", StringBuilderCache.release(sb2));
                                if (Build.VERSION.SDK_INT >= 24) {
                                    string = Html.fromHtml(contentParserArgs.getOriginalContent(), 0).toString();
                                } else {
                                    string = Html.fromHtml(contentParserArgs.getOriginalContent()).toString();
                                }
                                arrayList.add(new RawData(string, TextType.PARAGRAPH));
                                return new ContentParseResult(contentParserArgs.getChapterInfo(), arrayList, false);
                            }
                        }
                    };
                }

                @Override // com.dragon.reader.parser.normal.AbsChapterParser
                public final AbsLineParser initLineParser() {
                    return new DefaultLineParser(getReaderClient());
                }
            });
            builder.setChangeChapterHandler(c2216121Bhf);
            builder.setLogDependency(new ILogDependency() { // from class: X.1BjD
                @Override // com.dragon.reader.lib.interfaces.ILogDependency
                public final int getLogLevel() {
                    return 2;
                }

                @Override // com.dragon.reader.lib.interfaces.ILogDependency
                public final void debug(String str, String str2) {
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                    }
                }

                @Override // com.dragon.reader.lib.interfaces.ILogDependency
                public final void error(String str, String str2) {
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                    }
                }

                @Override // com.dragon.reader.lib.interfaces.ILogDependency
                public final void info(String str, String str2) {
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                    }
                }

                @Override // com.dragon.reader.lib.interfaces.ILogDependency
                public final void warn(String str, String str2) {
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                    }
                }
            });
            NovelMenuLayout novelMenuLayout = this.LIZLLL;
            final BulletLoadView bulletLoadView = null;
            if (novelMenuLayout != null) {
                bulletLoadView = (BulletLoadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(novelMenuLayout, R.id.uje);
            }
            builder.setPageViewUpdateHandler(new DefaultPageViewUpdateHandler(bulletLoadView) { // from class: X.1Bjt
                public final BulletLoadView a;

                {
                    this.a = bulletLoadView;
                }

                @Override // com.dragon.reader.lib.support.DefaultPageViewUpdateHandler
                public final View getLoadingView(PageViewLayout pageViewLayout) {
                    DmtLoadingLayout dmtLoadingLayout = new DmtLoadingLayout(this.client.getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout, new FrameLayout.LayoutParams(-1, -1));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtLoadingLayout, new View.OnClickListener() { // from class: X.04fo
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1198904fo.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1198904fo viewOnClickListenerC1198904fo, View view) {
                            String simpleName;
                            viewOnClickListenerC1198904fo.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1198904fo.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.rea1.SearchPageViewUpdateHandler$getLoadingView$1", "com_ss_android_ugc_aweme_bullet_reader_SearchPageViewUpdateHandler$getLoadingView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    return dmtLoadingLayout;
                }

                @Override // com.dragon.reader.lib.support.DefaultPageViewUpdateHandler
                public final View getErrorView(PageViewLayout pageViewLayout, Throwable throwable) {
                    View statusView;
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(this.client.getContext());
                    builder2.LIZJ("网络错误");
                    DmtDefaultStatus dmtDefaultStatusBuild = builder2.build();
                    Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
                    DmtDefaultView dmtDefaultView = new DmtDefaultView(this.client.getContext(), null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView, new FrameLayout.LayoutParams(-1, -1));
                    dmtDefaultView.setStatus(dmtDefaultStatusBuild);
                    BulletLoadView bulletLoadView2 = this.a;
                    if (bulletLoadView2 != null && (statusView = bulletLoadView2.getStatusView(2)) != null) {
                        return statusView;
                    }
                    View loadingView = super.getLoadingView(pageViewLayout);
                    Intrinsics.checkNotNullExpressionValue(loadingView, "getLoadingView(...)");
                    return loadingView;
                }
            });
            builder.setUIEventListener(defaultUIEventListener);
            if (NovelTranscodeFromServer.LIZ()) {
                builder.setPageDrawHelper(new DefaultPageDrawHelper() { // from class: X.1BiN
                    public static final /* synthetic */ int e = 0;

                    @Override // com.dragon.reader.lib.drawlevel.DefaultPageDrawHelper
                    public final void drawTopContent(IDragonPage iDragonPage, Context context, Canvas canvas, Rect rect, Paint paint) {
                        String strLIZJ;
                        super.drawTopContent(iDragonPage, context, canvas, rect, paint);
                        if (rect != null && !getReaderConfig().isUpDownPageMode()) {
                            float f = rect.left;
                            float f2 = rect.top;
                            float fLJI = ReaderUtils.LJI(context, 11.0f);
                            int iWidth = rect.width();
                            String str = C2218281Bl9.LJJIJIIJIL;
                            if (str != null) {
                                strLIZJ = C2218071Bko.LIZJ(str);
                            } else {
                                strLIZJ = null;
                            }
                            C2213208f1.LIZ(canvas, f, f2, paint, fLJI, iWidth, strLIZJ);
                        }
                    }
                });
            }
            this.LIZ = builder.build();
            ReaderLog.setLogDependency(new ILogDependency() { // from class: X.1BjD
                @Override // com.dragon.reader.lib.interfaces.ILogDependency
                public final int getLogLevel() {
                    return 2;
                }

                @Override // com.dragon.reader.lib.interfaces.ILogDependency
                public final void debug(String str, String str2) {
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                    }
                }

                @Override // com.dragon.reader.lib.interfaces.ILogDependency
                public final void error(String str, String str2) {
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                    }
                }

                @Override // com.dragon.reader.lib.interfaces.ILogDependency
                public final void info(String str, String str2) {
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                    }
                }

                @Override // com.dragon.reader.lib.interfaces.ILogDependency
                public final void warn(String str, String str2) {
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                    }
                }
            });
            NovelMenuLayout novelMenuLayout2 = this.LIZLLL;
            if (novelMenuLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(novelMenuLayout2, R.id.uje)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04fm
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1198704fm.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1198704fm viewOnClickListenerC1198704fm, View view) {
                        String simpleName;
                        viewOnClickListenerC1198704fm.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1198704fm.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.nov.SearchNovelHelper$createReaderClient$2", "com_ss_android_ugc_aweme_bullet_novel_SearchNovelHelper$createReaderClient$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            final ReaderClient readerClient = this.LIZ;
            if (readerClient != null) {
                c2216121Bhf.LIZIZ = readerClient;
                AbsBookProviderProxy bookProviderProxy = readerClient.getBookProviderProxy();
                if ((bookProviderProxy instanceof C2217151BjK) && (c2217151BjK = (C2217151BjK) bookProviderProxy) != null) {
                    c2217151BjK.LJFF(this.LIZIZ);
                }
                NovelMenuLayout novelMenuLayout3 = this.LIZLLL;
                if (novelMenuLayout3 != null) {
                    novelMenuLayout3.initialize(readerClient);
                }
                readerClient.getRawDataObservable().register(TurnPageByUserArgs.class, new IReceiver() { // from class: X.1BjH
                    @Override // com.dragon.reader.lib.dispatcher.IReceiver
                    public final void onReceive(Object it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.a.LJIIZILJ = System.currentTimeMillis();
                    }
                });
                readerClient.getRawDataObservable().register(C2217021Bj7.class, new IReceiver() { // from class: X.1Bjc
                    @Override // com.dragon.reader.lib.dispatcher.IReceiver
                    public final void onReceive(Object it) {
                        String str;
                        Intrinsics.checkNotNullParameter(it, "it");
                        SearchNovelHelper searchNovelHelper = this.a;
                        if (searchNovelHelper.LJIIZILJ != 0) {
                            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                            ISchemaData iSchemaData = searchNovelHelper.LJIIJ;
                            String duration = String.valueOf(System.currentTimeMillis() - this.a.LJIIZILJ);
                            if (this.a.LJIJ) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            String str2 = PageType.NOVEL.getStr();
                            c2218291BlA.getClass();
                            Intrinsics.checkNotNullParameter(duration, "duration");
                            Task.call(new ACallableS1S3100000_26(iSchemaData, duration, str, str2, 1), ThreadPoolHelper.getBackgroundExecutor());
                        }
                    }
                });
                readerClient.getRawDataObservable().register(C2217051BjA.class, new IReceiver() { // from class: X.1Bjd
                    @Override // com.dragon.reader.lib.dispatcher.IReceiver
                    public final void onReceive(Object it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        SearchNovelHelper searchNovelHelper = this;
                        if (searchNovelHelper.LJIILJJIL) {
                            NovelMenuLayout novelMenuLayout4 = searchNovelHelper.LIZLLL;
                            if (novelMenuLayout4 != null) {
                                novelMenuLayout4.LIZJ();
                            }
                            this.LJIIIIZZ();
                            NovelMenuLayout novelMenuLayout5 = this.LIZLLL;
                            if (novelMenuLayout5 != null) {
                                novelMenuLayout5.LJIIIIZZ();
                                return;
                            }
                            return;
                        }
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        FragmentActivity fragmentActivity = searchSynthesisBulletActivity;
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f11794f), null, null, 0, false, null, false, 252, null);
                        this.LJIILJJIL = true;
                    }
                });
                readerClient.getRawDataObservable().register(PageSelectedArgs.class, new IReceiver() { // from class: X.1BjL
                    /* JADX WARN: Removed duplicated region for block: B:102:0x019e  */
                    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1  */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x00f0  */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x014c  */
                    @Override // com.dragon.reader.lib.dispatcher.IReceiver
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onReceive(java.lang.Object r14) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 644
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2217161BjL.onReceive(java.lang.Object):void");
                    }
                });
            }
        }
    }

    public final void LJIILLIIL(SearchSynthesisBulletActivity searchSynthesisBulletActivity) {
        FragmentManager supportFragmentManager;
        C2217301BjZ c2217301BjZ;
        String strLJIIJJI;
        Integer numLJI;
        String strRelease;
        String strRelease2;
        String strLJIIJJI2;
        String strLJIIJJI3;
        if (this.LJII) {
            return;
        }
        this.LJII = true;
        if (Intrinsics.areEqual(this.LJIIJJI, "start_reading")) {
            LJIILIIL();
            this.LJIIIIZZ = true;
            return;
        }
        if (searchSynthesisBulletActivity != null && (supportFragmentManager = searchSynthesisBulletActivity.getSupportFragmentManager()) != null) {
            String strLIZLLL = this.LIZIZ.LIZLLL();
            if (strLIZLLL != null) {
                c2217301BjZ = C2217291BjY.LIZLLL(strLIZLLL);
            } else {
                c2217301BjZ = new C2217301BjZ(null, null, null);
            }
            if (c2217301BjZ.LIZLLL()) {
                LJIILIIL();
                this.LJIIIIZZ = true;
                return;
            }
            C2217211BjQ c2217211BjQLIZJ = this.LIZJ.LIZJ();
            if (c2217211BjQLIZJ != null) {
                strLJIIJJI = c2217211BjQLIZJ.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
            if (C601602Gd.LIZJ(strLJIIJJI)) {
                C2217211BjQ c2217211BjQLIZJ2 = this.LIZJ.LIZJ();
                if (c2217211BjQLIZJ2 != null) {
                    strLJIIJJI3 = c2217211BjQLIZJ2.LJIIJJI();
                } else {
                    strLJIIJJI3 = null;
                }
                if (Intrinsics.areEqual(strLJIIJJI3, c2217301BjZ.LIZ())) {
                    this.LJIIIIZZ = true;
                    return;
                }
            }
            DuxActionSheet.Companion companion = DuxActionSheet.Companion;
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            duxActionSheetBuilder.LIZ = null;
            duxActionSheetBuilder.LIZIZ = "发现有历史阅读进度";
            C2217211BjQ c2217211BjQLIZJ3 = this.LIZJ.LIZJ();
            if (c2217211BjQLIZJ3 != null) {
                numLJI = c2217211BjQLIZJ3.LJI();
            } else {
                numLJI = null;
            }
            if (numLJI != null && numLJI.intValue() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("当前进度：");
                C2217211BjQ c2217211BjQLIZJ4 = this.LIZJ.LIZJ();
                if (c2217211BjQLIZJ4 != null) {
                    strLJIIJJI2 = c2217211BjQLIZJ4.LJIIJJI();
                } else {
                    strLJIIJJI2 = null;
                }
                sb.append(strLJIIJJI2);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("当前进度：第");
                sb2.append(numLJI);
                sb2.append((char) 31456);
                strRelease = StringBuilderCache.release(sb2);
            }
            Integer numLIZIZ = c2217301BjZ.LIZIZ();
            if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("上次读到：");
                sb3.append(c2217301BjZ.LIZ());
                strRelease2 = StringBuilderCache.release(sb3);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("上次读到：第");
                sb4.append(numLIZIZ);
                sb4.append((char) 31456);
                strRelease2 = StringBuilderCache.release(sb4);
            }
            duxActionSheetBuilder.addAction(strRelease, null, new ALambdaS950S0100000_13(this, 12));
            duxActionSheetBuilder.addAction(strRelease2, null, new ALambdaS356S0300000_47(c2217301BjZ, searchSynthesisBulletActivity, this, 8));
            duxActionSheetBuilder.LJ = new ACListenerS50S0100000_13(this, 40);
            DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
            duxActionSheetBuild.show(supportFragmentManager, (String) null);
            duxActionSheetBuild.addOnDismissListener(new ADListenerS726S0100000_47(this, 2));
            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
            ISchemaData iSchemaData = this.LJIIJ;
            c2218291BlA.getClass();
            C2218291BlA.LJIL(iSchemaData, "history");
        }
    }

    public static void LIZIZ(WebView webView, int i) {
        if (webView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window.setAwemeReadFont(");
            sb.append(i);
            sb.append(");");
            webView.evaluateJavascript(StringBuilderCache.release(sb), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("window.__novel_font_size__=");
            sb2.append(i);
            sb2.append(';');
            webView.evaluateJavascript(StringBuilderCache.release(sb2), null);
        }
    }

    public static void LIZLLL(WebView webView, int i) {
        String str;
        String str2 = "light";
        if (webView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window.setAwemeReadTheme(\"");
            if (i == 2) {
                str = "yellow";
            } else if (i == 3) {
                str = "green";
            } else if (i == 4) {
                str = "blue";
            } else if (i != 5) {
                str = "light";
            } else {
                str = "dark";
            }
            sb.append(str);
            sb.append("\");");
            webView.evaluateJavascript(StringBuilderCache.release(sb), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("window.__novel_theme__=\"");
            if (i == 2) {
                str2 = "yellow";
            } else if (i == 3) {
                str2 = "green";
            } else if (i == 4) {
                str2 = "blue";
            } else if (i == 5) {
                str2 = "dark";
            }
            sb2.append(str2);
            sb2.append("\";");
            webView.evaluateJavascript(StringBuilderCache.release(sb2), null);
        }
    }

    public static void LJIIIZ(BulletContext bulletContext, WebView webView) {
        Map<String, String> queryItems;
        String str;
        if (bulletContext != null) {
            try {
                ISchemaData schemaData = bulletContext.getSchemaData();
                if (schemaData != null && (queryItems = schemaData.getQueryItems()) != null && (str = queryItems.get("track_duration_custom_params")) != null) {
                    JSONObject jSONObject = new JSONObject(str);
                    if (webView != null) {
                        webView.evaluateJavascript("window.searchParams=" + jSONObject, null);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.nov.sea148", "injmp", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("search_bullet", "injectMobParams error," + e.getMessage());
            }
        }
    }

    public final void LJFF(C2217191BjO novelData, SearchSynthesisBulletActivity activity) {
        AbsBookProviderProxy bookProviderProxy;
        AbsBookProviderProxy bookProviderProxy2;
        C2217151BjK c2217151BjK;
        String strLJIIJ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(novelData, "novelData");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LJIJJ) {
            IBookProvider bookProvider = null;
            AbsBookProviderProxy bookProviderProxy3 = null;
            bookProvider = null;
            if (Intrinsics.areEqual(C2217291BjY.LIZ(novelData), "second")) {
                LJIILL();
                C2217211BjQ c2217211BjQLIZJ = novelData.LIZJ();
                if (c2217211BjQLIZJ != null && (strLJIIJ = c2217211BjQLIZJ.LJIIJ()) != null && (strLIZIZ = C601602Gd.LIZIZ(strLJIIJ, novelData.LIZLLL())) != null) {
                    this.LJIILLIIL.LIZIZ(strLIZIZ, activity, "5", this.LJJI);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setTranscodeResult: hide catalog load finish ");
                sb.append(C2217291BjY.LIZ(novelData));
                StringBuilderCache.release(sb);
                return;
            }
            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
            ISchemaData iSchemaData = this.LJIIJ;
            String strValueOf = String.valueOf(System.currentTimeMillis() - this.LJIJI);
            c2218291BlA.getClass();
            C2218291BlA.LJIILJJIL(iSchemaData, strValueOf, "hide_catalog", ProfileManager.VERSION);
            this.LIZIZ = novelData;
            ReaderClient readerClient = this.LIZ;
            if (readerClient != null) {
                bookProviderProxy = readerClient.getBookProviderProxy();
            } else {
                bookProviderProxy = null;
            }
            if ((bookProviderProxy instanceof C2217151BjK) && (c2217151BjK = (C2217151BjK) bookProviderProxy) != null) {
                c2217151BjK.LJFF(this.LIZIZ);
            }
            if (Intrinsics.areEqual(C2217291BjY.LIZ(novelData), "first_all")) {
                ReaderClient readerClient2 = this.LIZ;
                if (readerClient2 != null) {
                    bookProviderProxy3 = readerClient2.getBookProviderProxy();
                }
                if ((bookProviderProxy3 instanceof C2217151BjK) && bookProviderProxy3 != null) {
                    bookProviderProxy3.parseBookSync();
                }
            } else if (Intrinsics.areEqual(C2217291BjY.LIZ(novelData), "first_selector")) {
                ReaderClient readerClient3 = this.LIZ;
                if (readerClient3 != null && (bookProviderProxy2 = readerClient3.getBookProviderProxy()) != null) {
                    bookProvider = bookProviderProxy2.getBookProvider();
                }
                Intrinsics.checkNotNull(bookProvider, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bullet.reader.SearchBookProvider");
                ((SearchBookProvider) bookProvider).LJFF();
            }
            NovelMenuLayout novelMenuLayout = this.LIZLLL;
            if (novelMenuLayout != null) {
                novelMenuLayout.LJIIJ(this.LIZIZ, "5");
            }
            NovelMenuLayout novelMenuLayout2 = this.LIZLLL;
            if (novelMenuLayout2 != null && novelMenuLayout2.Q) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(novelMenuLayout2, R.id._1u1_res_0x7f0ab510).setVisibility(8);
            }
            NovelMenuLayout novelMenuLayout3 = this.LIZLLL;
            if (novelMenuLayout3 != null) {
                novelMenuLayout3.LJIIJJI(this.LIZJ, "5");
            }
            LIZJ(activity, novelData, false);
        }
    }

    public final void LJIIJ(FragmentActivity fragmentActivity, C2218301BlB c2218301BlB) {
        C2218321BlD c2218321BlD = LJJIFFI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchNovelHelper.kt SearchNovelHelper onBackPressed: novelPageType=");
        sb.append(this.LJ);
        String strRelease = StringBuilderCache.release(sb);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, null);
        if (Intrinsics.areEqual(this.LJ, MiPushMessage.KEY_CONTENT)) {
            LJI();
            if (fragmentActivity != null) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f06189c);
                if (C0Z8X.LIZ(fragmentActivity)) {
                    if (c2218301BlB != null) {
                        c2218301BlB.setTitleBarMode(true);
                        c2218301BlB.LIZIZ();
                    }
                    C853520XTn.LJIILLIIL(fragmentActivity, fragmentActivity.getWindow(), false);
                    Window window = fragmentActivity.getWindow();
                    Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                    C0O55.LIZIZ(window, ViewCompat.MEASURED_STATE_MASK);
                } else {
                    if (c2218301BlB != null) {
                        c2218301BlB.setTitleBarMode(false);
                    }
                    C853520XTn.LJIILLIIL(fragmentActivity, fragmentActivity.getWindow(), true);
                    Window window2 = fragmentActivity.getWindow();
                    Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
                    C0O55.LIZIZ(window2, -1);
                }
                C853520XTn.LJII(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, fragmentActivity);
                if (c2218301BlB != null) {
                    c2218301BlB.setSearchBarBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
                fragmentActivity.findViewById(R.id.bq__res_0x7f0a0f99).setBackground(null);
            }
        }
        this.LJ = "chapter";
    }

    public final void LJ(C2217191BjO novelData, SearchSynthesisBulletActivity activity) {
        AbsBookProviderProxy bookProviderProxy;
        IBookProvider bookProvider;
        C2217211BjQ c2217211BjQLIZJ;
        List<C2217181BjN> listLJ;
        List<C2217181BjN> listLJ2;
        List<C2217181BjN> mutableList;
        List<C2217181BjN> listLJ3;
        List<C2217181BjN> listLJ4;
        List<C2217181BjN> listLJ5;
        Boolean boolValueOf;
        List<C2217181BjN> listLJ6;
        C2217211BjQ c2217211BjQLIZJ2;
        List<C2217181BjN> listLJ7;
        List<C2217181BjN> listLJ8;
        Intrinsics.checkNotNullParameter(novelData, "novelData");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LJIJJ) {
            NovelMenuLayout novelMenuLayout = this.LIZLLL;
            List<C2217181BjN> listLJ9 = null;
            if (novelMenuLayout != null && novelMenuLayout.Q) {
                novelMenuLayout.M = false;
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                ISchemaData iSchemaData = novelMenuLayout.I;
                String strValueOf = String.valueOf(System.currentTimeMillis() - novelMenuLayout.P);
                c2218291BlA.getClass();
                C2218291BlA.LJIILJJIL(iSchemaData, strValueOf, "catalog_load_more", ProfileManager.VERSION);
                C2217211BjQ c2217211BjQLIZJ3 = novelData.LIZJ();
                if (c2217211BjQLIZJ3 != null && (listLJ5 = c2217211BjQLIZJ3.LJ()) != null && !listLJ5.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadMoreFinish: , ");
                    C2217211BjQ c2217211BjQLIZJ4 = novelMenuLayout.z.LIZJ();
                    if (c2217211BjQLIZJ4 != null && (listLJ8 = c2217211BjQLIZJ4.LJ()) != null) {
                        boolValueOf = Boolean.valueOf(listLJ8.containsAll(listLJ5));
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    StringBuilderCache.release(sb);
                    C2217211BjQ c2217211BjQLIZJ5 = novelMenuLayout.z.LIZJ();
                    if (c2217211BjQLIZJ5 != null && (listLJ6 = c2217211BjQLIZJ5.LJ()) != null && !listLJ6.containsAll(listLJ5) && (c2217211BjQLIZJ2 = novelMenuLayout.z.LIZJ()) != null && (listLJ7 = c2217211BjQLIZJ2.LJ()) != null) {
                        listLJ7.addAll(listLJ5);
                    }
                    novelMenuLayout.LJIJI();
                    C2217391Bji c2217391Bji = novelMenuLayout.B;
                    if (c2217391Bji != null) {
                        c2217391Bji.a = novelMenuLayout.z;
                        c2217391Bji.notifyDataSetChanged();
                    }
                } else {
                    novelMenuLayout.f8781O--;
                }
            }
            ReaderClient readerClient = this.LIZ;
            if (readerClient != null) {
                bookProviderProxy = readerClient.getBookProviderProxy();
            } else {
                bookProviderProxy = null;
            }
            if ((bookProviderProxy instanceof C2217151BjK) && bookProviderProxy != null && (bookProvider = bookProviderProxy.getBookProvider()) != null) {
                SearchBookProvider searchBookProvider = (SearchBookProvider) bookProvider;
                if (Intrinsics.areEqual(C2217291BjY.LIZ(novelData), "first_selector") && (c2217211BjQLIZJ = novelData.LIZJ()) != null && (listLJ = c2217211BjQLIZJ.LJ()) != null) {
                    C2217211BjQ c2217211BjQLIZJ6 = searchBookProvider.e.LIZJ();
                    if (c2217211BjQLIZJ6 != null && (listLJ2 = c2217211BjQLIZJ6.LJ()) != null && !listLJ2.containsAll(listLJ)) {
                        C2217211BjQ c2217211BjQLIZJ7 = searchBookProvider.e.LIZJ();
                        if (c2217211BjQLIZJ7 != null && (listLJ4 = c2217211BjQLIZJ7.LJ()) != null) {
                            listLJ4.addAll(listLJ);
                        }
                        C2217211BjQ c2217211BjQLIZJ8 = searchBookProvider.e.LIZJ();
                        if (c2217211BjQLIZJ8 == null || (listLJ3 = c2217211BjQLIZJ8.LJ()) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJ3)) == null) {
                            mutableList = searchBookProvider.f;
                        }
                        searchBookProvider.f = mutableList;
                    }
                    searchBookProvider.LJ();
                    searchBookProvider.LJFF();
                }
            }
            LIZJ(activity, novelData, false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setTranscodeResult: load more finish ");
            C2217211BjQ c2217211BjQLIZJ9 = novelData.LIZJ();
            if (c2217211BjQLIZJ9 != null) {
                listLJ9 = c2217211BjQLIZJ9.LJ();
            }
            sb2.append(listLJ9);
            StringBuilderCache.release(sb2);
        }
    }

    public final void LJIIJJI(String str, final SearchSynthesisBulletActivity activity, C2218281Bl9 params) {
        boolean zIsVideo;
        final String url = str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        C2218321BlD c2218321BlD = LJJIFFI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchNovelHelper.kt SearchNovelHelper onLoadStart: start url=");
        sb.append(url);
        String strRelease = StringBuilderCache.release(sb);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, ProfileManager.VERSION);
        params.LJJIIJ = false;
        params.LJJIIJZLJL = false;
        params.LJJIIZ = false;
        if (url != null) {
            if (TranscodeTypeSignalSupport.LIZ()) {
                zIsVideo = activity.c.LIZ.getNotNovel();
            } else {
                zIsVideo = activity.c.LIZ.isVideo();
            }
            if (!zIsVideo) {
                if (Intrinsics.areEqual(ProfileManager.VERSION, ProfileManager.VERSION) && NovelTranscodeFromServer.LIZ() && this.LJJ) {
                    this.LJJ = false;
                    if (TranscodeBlackList$Novel.LIZ().contains(url)) {
                        C2218321BlD.LIZ("SearchNovelHelper.kt SearchNovelHelper onLoadStart: end black list hit || notNovel", ProfileManager.VERSION);
                    } else {
                        if (!this.LJIJJ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(url);
                            sb2.append("#web_h5");
                            url = StringBuilderCache.release(sb2);
                        }
                        Intrinsics.checkNotNullParameter(url, "url");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("SearchNovelHelper.kt SearchNovelHelper getServerData: start url=");
                        sb3.append(url);
                        C2218321BlD.LIZ(StringBuilderCache.release(sb3), ProfileManager.VERSION);
                        String strLIZIZ = C2177391A3i.LIZIZ(url);
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        C2218291BlA.LIZ.getClass();
                        ((ConcurrentHashMap) C2218291BlA.LIZJ).put("get_server_data_time", String.valueOf(System.currentTimeMillis() - C2218291BlA.LIZIZ));
                        C2218291BlA.LJJ(0, StringsKt__StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null), "server_data_request", true);
                        Single.fromObservable(SearchApi.LJIIIIZZ(1, strLIZIZ)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C101Z>() { // from class: X.1Bjv
                            public final /* synthetic */ String c = ProfileManager.VERSION;

                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable e) throws JSONException {
                                Intrinsics.checkNotNullParameter(e, "e");
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                                String str2 = url;
                                long j = jCurrentTimeMillis;
                                c2218291BlA.getClass();
                                C2218291BlA.LJIIJ(0, str2, j, jCurrentTimeMillis2, jCurrentTimeMillis2);
                                C2218321BlD c2218321BlD2 = SearchNovelHelper.LJJIFFI;
                                String str3 = this.c;
                                c2218321BlD2.getClass();
                                C2218321BlD.LIZ("NovelTranscodeHelper.kt NovelTranscodeHelper getServerData onError: ", str3);
                                C2218291BlA.LJIJJ(0, 100017, StringsKt__StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null), "影视/小说站点related_detail接口请求失败");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(C101Z c101z) throws JSONException {
                                String strLIZJ;
                                NovelTranscodeResult novelTranscodeResult;
                                SynthesisTranscodeViewModel synthesisTranscodeViewModel;
                                JSONObject jSONObjectOptJSONObject;
                                C101Z t2 = c101z;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                C2218291BlA.LIZ.getClass();
                                ((ConcurrentHashMap) C2218291BlA.LIZJ).put("get_server_data_on_success_time", String.valueOf(System.currentTimeMillis() - C2218291BlA.LIZIZ));
                                C2218321BlD c2218321BlD2 = SearchNovelHelper.LJJIFFI;
                                String str2 = this.c;
                                c2218321BlD2.getClass();
                                C2218321BlD.LIZ("NovelTranscodeHelper.kt NovelTranscodeHelper getServerData onSuccess", str2);
                                TranscodingResponse transcodingResponse = null;
                                C2218291BlA.LJJ(0, StringsKt__StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null), "server_data_request", false);
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                String strLIZ = t2.LIZ();
                                if (strLIZ != null && strLIZ.length() != 0 && (strLIZJ = t2.LIZJ()) != null && strLIZJ.length() != 0) {
                                    if (activity.d.LJJIIZ) {
                                        Lazy lazy = TranscodeBlackList$Novel.LIZ;
                                        String str3 = url;
                                        if (str3 != null) {
                                            Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(TranscodeBlackList$Novel.LIZ());
                                            mutableSet.add(str3);
                                            ((Keva) TranscodeBlackList$Novel.LIZ.getValue()).storeStringSet("server_transcode_black_list_novel", mutableSet);
                                        }
                                        C2218291BlA.LJIIJ(3, url, jCurrentTimeMillis, jCurrentTimeMillis2, jCurrentTimeMillis2);
                                        return;
                                    }
                                    if (!Intrinsics.areEqual(this.c, ProfileManager.VERSION)) {
                                        return;
                                    }
                                    C2218321BlD.LIZ("NovelTranscodeHelper.kt NovelTranscodeHelper getServerData onSuccess: decrypt", null);
                                    SearchNovelHelper searchNovelHelper = this;
                                    String strLIZ2 = C2177391A3i.LIZ(t2.LIZ());
                                    searchNovelHelper.getClass();
                                    try {
                                        jSONObjectOptJSONObject = new JSONObject(strLIZ2).optJSONObject("data");
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.nov.sea148", "getResultFromServerData", "java/lang/Exception", ProfileManager.VERSION);
                                        C2218321BlD c2218321BlD3 = SearchNovelHelper.LJJIFFI;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("SearchNovelHelper.kt SearchNovelHelper getResultFromServerData: exception msg=");
                                        sb4.append(e.getMessage());
                                        C2218321BlD.LIZJ(c2218321BlD3, StringBuilderCache.release(sb4));
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                    if (jSONObjectOptJSONObject != null) {
                                        novelTranscodeResult = new NovelTranscodeResult(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), true);
                                    } else {
                                        novelTranscodeResult = null;
                                    }
                                    SearchNovelHelper searchNovelHelper2 = this;
                                    String strLIZ3 = C2177391A3i.LIZ(t2.LIZJ());
                                    searchNovelHelper2.getClass();
                                    try {
                                        transcodingResponse = (TranscodingResponse) searchNovelHelper2.LJIL.fromJson(strLIZ3, TranscodingResponse.class);
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.nov.sea148", "getLabelFromServerData", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    }
                                    if (novelTranscodeResult == null || transcodingResponse == null) {
                                        return;
                                    }
                                    C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                                    String str4 = url;
                                    long j = jCurrentTimeMillis;
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    c2218291BlA.getClass();
                                    C2218291BlA.LJIIJ(1, str4, j, jCurrentTimeMillis2, jCurrentTimeMillis3);
                                    if (!Intrinsics.areEqual(novelTranscodeResult.LJ.getValue(), "4") || !Intrinsics.areEqual(novelTranscodeResult.LJIIIIZZ.getValue(), "getCatalog")) {
                                        return;
                                    }
                                    if (transcodingResponse.getExtra() != null && (synthesisTranscodeViewModel = activity.n) != null) {
                                        synthesisTranscodeViewModel.f = transcodingResponse.getExtra();
                                    }
                                    activity.N4(this.c, novelTranscodeResult);
                                    return;
                                }
                                C2218291BlA.LJIIJ(2, url, jCurrentTimeMillis, jCurrentTimeMillis2, jCurrentTimeMillis2);
                            }
                        });
                    }
                }
                C2218321BlD.LIZ("SearchNovelHelper.kt SearchNovelHelper onLoadStart: end", ProfileManager.VERSION);
                return;
            }
        }
        C2218321BlD.LIZ("SearchNovelHelper.kt SearchNovelHelper onLoadStart: end check not pass", ProfileManager.VERSION);
    }

    public final void LJIIL(SearchSynthesisBulletActivity searchSynthesisBulletActivity, String str, int i) {
        View viewFindViewById;
        NovelMenuLayout novelMenuLayout;
        C2217411Bjk c2217411Bjk;
        NextLiveData<Integer> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        NextLiveData<Integer> nextLiveData3;
        this.LJ = MiPushMessage.KEY_CONTENT;
        this.LJIIJJI = str;
        NovelMenuLayout novelMenuLayout2 = this.LIZLLL;
        if (novelMenuLayout2 != null) {
            C2217411Bjk c2217411Bjk2 = novelMenuLayout2.f8780J;
            if (c2217411Bjk2 != null && (nextLiveData3 = c2217411Bjk2.a) != null) {
                nextLiveData3.setValue(nextLiveData3.getValue());
            }
            C2217411Bjk c2217411Bjk3 = novelMenuLayout2.f8780J;
            if (c2217411Bjk3 != null && (nextLiveData2 = c2217411Bjk3.b) != null) {
                nextLiveData2.setValue(nextLiveData2.getValue());
            }
            if (novelMenuLayout2.Q && (c2217411Bjk = novelMenuLayout2.f8780J) != null && (nextLiveData = c2217411Bjk.c) != null) {
                Integer value = nextLiveData.getValue();
                if (value != null && value.intValue() == 0) {
                    nextLiveData.setValue(1);
                }
                nextLiveData.setValue(nextLiveData.getValue());
            }
        }
        if (this.LJIJJ && (novelMenuLayout = this.LIZLLL) != null) {
            novelMenuLayout.setVisibility(0);
        }
        FrameLayout frameLayout = this.LJI;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        NovelMenuLayout novelMenuLayout3 = this.LIZLLL;
        if (novelMenuLayout3 != null) {
            ViewGroup viewGroup = novelMenuLayout3.e;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = novelMenuLayout3.f;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            novelMenuLayout3.LJIIZILJ(false);
            novelMenuLayout3.D = false;
        }
        TextView textView = this.LJFF;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (searchSynthesisBulletActivity != null && (viewFindViewById = searchSynthesisBulletActivity.findViewById(R.id.bq__res_0x7f0a0f99)) != null) {
            viewFindViewById.setBackgroundColor(C2217381Bjh.LIZ(i));
        }
        if (this.LJIJJ) {
            LJIILL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity r10, X.C2217191BjO r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper.LIZJ(com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity, X.1BjO, boolean):void");
    }
}
