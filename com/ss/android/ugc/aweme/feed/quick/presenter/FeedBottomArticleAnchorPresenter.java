package com.ss.android.ugc.aweme.feed.quick.presenter;

import O.O;
import X.C1229440hzP;
import X.C1690690tzM;
import X.C16DV;
import X.C1700060uET;
import X.C1975207hj;
import X.C19868312hi;
import X.C19M1;
import X.C19M6;
import X.C19MP;
import X.C19MS;
import X.C21566919Ls;
import X.C780950UdW;
import Y.ACListenerS81S0100000_44;
import Y.ACallableS13S1100000_22;
import Y.ACallableS406S0100000_19;
import Y.ACallableS409S0100000_22;
import Y.AConsumerS106S0100000_19;
import Y.AObserverS235S0100000_1;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.api.TouTiaoNewAttributionReporter;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper;
import com.ss.android.ugc.aweme.feed.bottombar.helper.ReadingBarDataHelperKt;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.fragment.ClientParamsConfig;
import com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_api.settings.TmaMpShowConfigSettings;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.a;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ReadingBarStruct;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class FeedBottomArticleAnchorPresenter extends FeedKtAsyncPresenter implements C19MP, WeakHandler.IHandler, ByteXGenericLifecycleObserver {
    public static final C21566919Ls F = new C21566919Ls();
    public static ApplicationInfo G;
    public static ApplicationInfo H;
    public static long I;

    /* renamed from: J, reason: collision with root package name */
    public static long f10015J;
    public static final long K;
    public C19M6 A;
    public long C;
    public boolean E;
    public boolean x;
    public C1700060uET z;
    public final String q = "FeedBottomArticleAnchorPresenter";
    public final String r = "general_daoliu";
    public final String s = "radical_daoliu";

    /* renamed from: t, reason: collision with root package name */
    public final String f10016t = "aweme://lynxview";
    public final String u = "aweme://webview";
    public final String v = "sslocal://microapp";
    public final String w = "aweme://toutiao_panel";
    public final String y = "bpea-feed_related_article_bottombar_jump_toutiao";
    public final Lazy B = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 674));
    public final String D = BottomBarName.RELATED_TOUTIAO.getNameValue();

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        this.x = true;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        Task.call(new ACallableS406S0100000_19(this, 29), MobClickHelper.getExecutorService());
    }

    static {
        Keva.getRepo("diversion_hint_status");
        K = TimeUnit.SECONDS.toMillis(20L);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        if (this.x && TmaMpShowConfigSettings.canReportMpShow()) {
            Task.call(new ACallableS409S0100000_22(this, 10), MobClickHelper.getExecutorService());
        }
        LJJLJLI(LJJIJLIJ());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        if (this.C != 0 && Intrinsics.areEqual(this.h, "homepage_hot")) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.C;
            String nameValue = BottomBarName.RELATED_TOUTIAO.getNameValue();
            if (jCurrentTimeMillis < PageSessionHandleDelay.DEFAULT) {
                C1229440hzP.LIZ(LJJIJLIJ(), nameValue);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        String str;
        ReadingBarStruct readingBarStruct;
        String str2 = this.q;
        StringBuilder sb = StringBuilderCache.get();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (readingBarStruct = awemeLJJIJLIJ.toutiaoReadingBar) != null) {
            str = readingBarStruct.title;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", asyncPageUnSelected, so set hasReportShow to false");
        ALogService.LIZLLL(str2, StringBuilderCache.release(sb));
        this.E = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onStop() {
        String str;
        ReadingBarStruct readingBarStruct;
        String str2 = this.q;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(' ');
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (readingBarStruct = awemeLJJIJLIJ.toutiaoReadingBar) != null) {
            str = readingBarStruct.title;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" onStop");
        ALogService.LIZLLL(str2, StringBuilderCache.release(sb));
        C19M6 c19m6 = this.A;
        if (c19m6 != null) {
            QmiHandler.removeCallbacks2((Handler) this.B.getValue(), c19m6);
            c19m6.LIZ(LJJIJLIJ(), true);
            this.A = null;
        }
    }

    public final String LJJJJZ() {
        Integer numValueOf;
        FeedParam feedParamLJJ = LJJIZ().LJJ();
        String from = null;
        if (feedParamLJJ != null && (numValueOf = Integer.valueOf(feedParamLJJ.getPageType())) != null) {
            if (numValueOf.intValue() == 0) {
                return "feed";
            }
            if (numValueOf.intValue() == 9) {
                return "search";
            }
        }
        FeedParam feedParamLJJ2 = LJJIZ().LJJ();
        if (feedParamLJJ2 != null) {
            from = feedParamLJJ2.getFrom();
        }
        if (Intrinsics.areEqual(from, "from_profile_self") || Intrinsics.areEqual(from, "from_profile_other")) {
            return "aweme_mine";
        }
        return "other";
    }

    public final void LJJJJLL() {
        String str;
        String str2;
        String str3;
        Uri.Builder builderBuildUpon;
        String strLJJJLL;
        ReadingBarStruct readingBarStruct;
        ReadingBarStruct readingBarStruct2;
        ReadingBarStruct readingBarStruct3;
        ReadingBarStruct readingBarStruct4;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        Uri uriBuild = null;
        if (awemeLJJIJLIJ != null && (readingBarStruct4 = awemeLJJIJLIJ.toutiaoReadingBar) != null) {
            str = readingBarStruct4.openAppSchema;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "mp_enter", false, 2, (Object) null)) {
                try {
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null && (readingBarStruct3 = awemeLJJIJLIJ2.toutiaoReadingBar) != null) {
                        str2 = readingBarStruct3.openUrl;
                    } else {
                        str2 = null;
                    }
                    Uri uri = Uri.parse(str2);
                    Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                    if (awemeLJJIJLIJ3 != null && (readingBarStruct2 = awemeLJJIJLIJ3.toutiaoReadingBar) != null) {
                        str3 = readingBarStruct2.openAppSchema;
                    } else {
                        str3 = null;
                    }
                    Uri uri2 = Uri.parse(str3);
                    String queryParameter = uri.getQueryParameter("bdp_log");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    if (uri2 == null) {
                        builderBuildUpon = null;
                    } else {
                        builderBuildUpon = uri2.buildUpon();
                    }
                    JSONObject jSONObject = new JSONObject(queryParameter);
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "launch_from");
                    String string2 = JSONObjectProtectorUtils.getString(jSONObject, "location");
                    Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
                    if (awemeLJJIJLIJ4 != null) {
                        strLJJJLL = LJJJLL(awemeLJJIJLIJ4);
                    } else {
                        strLJJJLL = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("{\"launch_from\": \"");
                    sb.append(string);
                    sb.append("\",\"location\": \"");
                    sb.append(string2);
                    sb.append("\",\"enter_micro_pattern\": \"");
                    sb.append(strLJJJLL);
                    sb.append("\"}");
                    String string3 = StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb)).toString();
                    if (builderBuildUpon != null) {
                        builderBuildUpon.appendQueryParameter("mp_enter", string3);
                        builderBuildUpon.appendQueryParameter("source", "");
                        builderBuildUpon.appendQueryParameter("search_id", "");
                        builderBuildUpon.appendQueryParameter("main_group_id", "");
                    }
                    Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
                    if (awemeLJJIJLIJ5 != null && (readingBarStruct = awemeLJJIJLIJ5.toutiaoReadingBar) != null) {
                        if (builderBuildUpon != null) {
                            uriBuild = builderBuildUpon.build();
                        }
                        readingBarStruct.openAppSchema = String.valueOf(uriBuild);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee30", "apptsch", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public final void LJJLIIIJLJLI() {
        String str;
        ReadingBarStruct readingBarStruct;
        ReadingBarStruct readingBarStruct2;
        String str2 = null;
        if (this.E) {
            String str3 = this.q;
            StringBuilder sb = StringBuilderCache.get();
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (readingBarStruct2 = awemeLJJIJLIJ.toutiaoReadingBar) != null) {
                str2 = readingBarStruct2.title;
            }
            sb.append(str2);
            sb.append(" has reported show, show don't report show again");
            ALogService.LIZLLL(str3, StringBuilderCache.release(sb));
            return;
        }
        String str4 = this.q;
        StringBuilder sb2 = StringBuilderCache.get();
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (readingBarStruct = awemeLJJIJLIJ2.toutiaoReadingBar) != null) {
            str = readingBarStruct.title;
        } else {
            str = null;
        }
        sb2.append(str);
        sb2.append(" hasn't reported show, show report show");
        ALogService.LIZLLL(str4, StringBuilderCache.release(sb2));
        this.E = true;
        FeedBottomArticleBarHelper feedBottomArticleBarHelper = FeedBottomArticleBarHelper.LIZ;
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        feedBottomArticleBarHelper.getClass();
        if (awemeLJJIJLIJ3 != null && ABManager.getInstance().getIntValue(true, "article_bottom_search_bar_prefetch", 31744, 0) == 1 && FeedBottomArticleBarHelper.LJIIIIZZ(awemeLJJIJLIJ3) && !FeedBottomArticleBarHelper.LIZJ(awemeLJJIJLIJ3)) {
            C19MS.LJ(LJJIJLIJ(), "show");
        }
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null) {
            LJJLIIIJJIZ(awemeLJJIJLIJ4, null, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        Aweme aweme;
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null) {
            aweme = videoItemParamsLJJIZ.getAweme();
        } else {
            aweme = null;
        }
        this.g = aweme;
    }

    public final void LJJLIIIJJI(String str) {
        Task.call(new ACallableS13S1100000_22(this, str, 2), MobClickHelper.getExecutorService());
    }

    public static boolean LJJLI(String str) {
        if (TextUtils.isEmpty(str) || str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "liandong_extra", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final boolean LJJL(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct == null || (str = readingBarStruct.openUrl) == null || !StringsKt__StringsJVMKt.startsWith$default(str, this.w, false, 2, null)) {
            return false;
        }
        return true;
    }

    public final boolean LJJLIIIIJ(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct == null || (str = readingBarStruct.openUrl) == null || !StringsKt__StringsJVMKt.startsWith$default(str, this.f10016t, false, 2, null)) {
            return false;
        }
        return true;
    }

    public final boolean LJJLIIIJ(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct == null || (str = readingBarStruct.openUrl) == null || !StringsKt__StringsJVMKt.startsWith$default(str, this.v, false, 2, null)) {
            return false;
        }
        return true;
    }

    public final boolean LJJLIIIJILLIZJL(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct == null || (str = readingBarStruct.openUrl) == null || !StringsKt__StringsJVMKt.startsWith$default(str, this.u, false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // X.C19MP
    public final void LJIIZILJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJJJLI(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("aweme_author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("item_site", LJJJJZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_related_article_jump_off_alert_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter", "reportDialogShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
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
        this.z = c1700060uET;
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).b.observe(fragment, new AObserverS235S0100000_1(this, 16));
    }

    public final String LJJJLL(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        try {
            ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
            if (readingBarStruct != null) {
                str = readingBarStruct.openAppSchema;
            } else {
                str = null;
            }
            if (str != null) {
                return "radical_daoliu";
            }
            return LJJJLIIL(aweme);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee30", "genmicpat1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final String LJJJZ(Aweme aweme) {
        String queryParameter;
        Uri uri;
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct == null) {
            return "";
        }
        try {
            Uri uri2 = Uri.parse(readingBarStruct.openUrl);
            if (!LJJLIIIIJ(aweme) && !LJJLIIIJILLIZJL(aweme) && !LJJL(aweme)) {
                if (!LJJLIIIJ(aweme) || (uri = Uri.parse(O.C("http://", uri2.getQueryParameter("start_page")))) == null || (queryParameter = uri.getQueryParameter("log_data")) == null) {
                    return "";
                }
            } else {
                queryParameter = Uri.parse(uri2.getQueryParameter("url")).getQueryParameter("log_data");
                if (queryParameter == null) {
                    return "";
                }
            }
            return queryParameter;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee30", "gld", "java/lang/Exception", ProfileManager.VERSION);
        }
        return "";
    }

    public final void LJJLJLI(Aweme aweme) {
        String strLIZLLL;
        if (aweme == null) {
            return;
        }
        F.getClass();
        if (!C21566919Ls.LIZ(aweme)) {
            return;
        }
        FeedBottomArticleBarHelper.LIZ.getClass();
        if (FeedBottomArticleBarHelper.LIZJ(aweme)) {
            if (FeedBottomArticleBarHelper.LJIILIIL() || !FeedBottomArticleBarHelper.LJJIIJZLJL(aweme)) {
                if (C21566919Ls.LIZJ()) {
                    strLIZLLL = C780950UdW.LIZ().LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.f_a);
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                asyncQueryLJIIJ.LJJIII(strLIZLLL);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJJJLIIL(Aweme aweme) {
        String str;
        Uri uri;
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "unknown";
        try {
            ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
            Object obj = null;
            if (readingBarStruct != null) {
                str = readingBarStruct.openUrl;
            } else {
                str = null;
            }
            Uri uri2 = Uri.parse(str);
            if (!LJJLIIIIJ(aweme) && !LJJLIIIJILLIZJL(aweme) && !LJJL(aweme)) {
                Uri uri3 = Uri.parse(O.C("http://", uri2.getQueryParameter("start_page")));
                if (uri3 != null) {
                    try {
                        objCreateFailure2 = uri3.getQueryParameter("diversion_type_v2");
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.fee30", "gdivtyv2", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                        obj = objCreateFailure2;
                    }
                    String str2 = (String) obj;
                    T t2 = str2;
                    if (str2 == null) {
                        t2 = (String) objectRef.element;
                    }
                    objectRef.element = t2;
                }
            } else {
                String queryParameter = uri2.getQueryParameter("url");
                if (queryParameter != null && (uri = Uri.parse(queryParameter)) != null) {
                    try {
                        objCreateFailure = uri.getQueryParameter("diversion_type_v2");
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.q.pre.fee30", "gdivtyv2", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    String str3 = (String) obj;
                    T t3 = str3;
                    if (str3 == null) {
                        t3 = (String) objectRef.element;
                    }
                    objectRef.element = t3;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee30", "gdivtyv2", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (String) objectRef.element;
    }

    public final void LJJLIIIJLLLLLLLZ(final Aweme aweme) {
        String str;
        boolean z;
        String str2 = null;
        if (LJJLIIIIJ(aweme)) {
            Context context = getQContext().context();
            ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
            if (readingBarStruct != null) {
                str2 = readingBarStruct.openUrl;
            }
            SmartRouter.buildRoute(context, str2).open();
            return;
        }
        if (LJJL(aweme)) {
            String str3 = this.q;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isHalfScreenSchema, ");
            ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
            if (readingBarStruct2 != null) {
                str = readingBarStruct2.title;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", enablePrefetchWhenClick? ");
            if (ABManager.getInstance().getIntValue(true, "article_bottom_search_bar_prefetch", 31744, 0) == 2) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ALogService.LIZLLL(str3, StringBuilderCache.release(sb));
            FeedBottomArticleBarHelper.LIZ.getClass();
            if (ABManager.getInstance().getIntValue(true, "article_bottom_search_bar_prefetch", 31744, 0) == 2 && FeedBottomArticleBarHelper.LJIIIIZZ(aweme) && !FeedBottomArticleBarHelper.LIZJ(aweme)) {
                C19MS.LJ(aweme, "click");
            }
            C19MS.LIZJ = System.currentTimeMillis();
            ClientParamsConfig clientParams = ReadingBarDataHelperKt.getClientParams(aweme);
            if (clientParams != null && clientParams.LIZ()) {
                Context context2 = getQContext().context();
                ReadingBarStruct readingBarStruct3 = aweme.toutiaoReadingBar;
                if (readingBarStruct3 != null) {
                    str2 = readingBarStruct3.openUrl;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, String.valueOf(str2));
                smartRouteBuildRoute.withParam("aweme", (Serializable) aweme);
                smartRouteBuildRoute.withParam("callback", new IArticleHalfScreenPanelCallback() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter$openLynxOrMiniApp$1
                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public String getSource() {
                        return "feed";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public boolean isAddMask() {
                        ClientParamsConfig clientParams2 = ReadingBarDataHelperKt.getClientParams(aweme);
                        if (clientParams2 != null) {
                            return Intrinsics.areEqual(clientParams2.LIZJ(), Boolean.FALSE);
                        }
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public void onPanelClose() {
                        ClientParamsConfig clientParams2 = ReadingBarDataHelperKt.getClientParams(aweme);
                        if (clientParams2 != null && Intrinsics.areEqual(clientParams2.isVideoPause(), Boolean.TRUE) && !((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public void onPanelShow() {
                        ClientParamsConfig clientParams2 = ReadingBarDataHelperKt.getClientParams(aweme);
                        if (clientParams2 != null && Intrinsics.areEqual(clientParams2.isVideoPause(), Boolean.TRUE) && ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public void onShowHeightPercentChange(float f) {
                        ClientParamsConfig clientParams2 = ReadingBarDataHelperKt.getClientParams(aweme);
                        if (clientParams2 != null && Intrinsics.areEqual(clientParams2.isVideoPause(), Boolean.TRUE)) {
                            return;
                        }
                        if (f == 1.0f) {
                            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                            }
                        } else {
                            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                                return;
                            }
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                        }
                    }
                });
                smartRouteBuildRoute.open();
                return;
            }
            Context context3 = getQContext().context();
            ReadingBarStruct readingBarStruct4 = aweme.toutiaoReadingBar;
            if (readingBarStruct4 != null) {
                str2 = readingBarStruct4.openUrl;
            }
            SmartRouter.buildRoute(context3, String.valueOf(str2)).open();
            return;
        }
        if (!LJJLIIIJ(aweme) && !LJJLIIIJILLIZJL(aweme)) {
            return;
        }
        LJJLIIJ(aweme, false, false);
    }

    public final String LJJLL(String str) throws JSONException, UnsupportedEncodingException {
        Uri uri;
        String queryParameter;
        Uri uri2;
        String packageName;
        try {
            uri = Uri.parse(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee30", "uex", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (uri == null || (uri2 = Uri.parse((queryParameter = uri.getQueryParameter("url")))) == null) {
            return str;
        }
        String queryParameter2 = uri2.getQueryParameter("liandong_extra");
        if (TextUtils.isEmpty(queryParameter2)) {
            return str;
        }
        JSONObject jSONObject = new JSONObject(queryParameter2);
        C21566919Ls c21566919Ls = F;
        Context context = getQContext().context();
        c21566919Ls.getClass();
        jSONObject.put("installed", C21566919Ls.LJFF(context));
        jSONObject.put("enter_micro_pattern_result", this.r);
        Context context2 = getQContext().context();
        String packageName2 = null;
        if (context2 != null) {
            packageName = context2.getPackageName();
        } else {
            packageName = null;
        }
        if (Intrinsics.areEqual("com.ss.android.ugc.aweme", packageName)) {
            jSONObject.put("from_app_name", "aweme");
        } else {
            Context context3 = getQContext().context();
            if (context3 != null) {
                packageName2 = context3.getPackageName();
            }
            if (Intrinsics.areEqual("com.ss.android.ugc.aweme.lite", packageName2)) {
                jSONObject.put("from_app_name", "douyin_lite");
            } else {
                jSONObject.put("from_app_name", "");
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            Intrinsics.checkNotNull(queryParameter, "null cannot be cast to non-null type kotlin.String");
            String strEncode = URLEncoder.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            String strEncode2 = URLEncoder.encode(LJJLIL(queryParameter, "liandong_extra", strEncode), "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode2, "encode(...)");
            str = LJJLIL(str, "url", strEncode2);
            return str;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.app.event.EventMapBuilder LJJJJLI(com.ss.android.ugc.aweme.app.event.EventMapBuilder r13) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter.LJJJJLI(com.ss.android.ugc.aweme.app.event.EventMapBuilder):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    @Override // X.C19MP
    public final void LJIIIZ(int i, Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (i != 1) {
            if (i != 2) {
                str = null;
            } else {
                str = this.s;
            }
        } else {
            str = this.r;
        }
        LJJLIIIJJI(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null) {
            return;
        }
        getQuery().LJIIJ(R.id.container).LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f060035));
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
        Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle, "defaultFromStyle(...)");
        asyncQueryLJIIJ.LJJIJIIJIL(typefaceDefaultFromStyle);
        AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.z0q);
        Typeface typefaceDefaultFromStyle2 = Typeface.defaultFromStyle(1);
        Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle2, "defaultFromStyle(...)");
        asyncQueryLJIIJ2.LJJIJIIJIL(typefaceDefaultFromStyle2);
        getQuery().LJFF(new ACListenerS81S0100000_44(this, 24));
        ReadingBarStruct readingBarStruct = awemeLJJIJLIJ.toutiaoReadingBar;
        if (readingBarStruct == null) {
            getQuery().LJJIJLIJ(8);
            return;
        }
        getQuery().LJIIJ(R.id.kk0).LJJII(R.string.__res_0x7f111c69);
        final RemoteImageView remoteImageView = (RemoteImageView) getQuery().LJIIJ(R.id.kj8).LJJIJL();
        if (remoteImageView != null) {
            TimonTransmit.android_view_View_post(remoteImageView, new Runnable() { // from class: X.0kZU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f08145c);
                }
            });
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.ConstTextInverse);
        getQuery().LJIIJ(R.id.kk0).LJJIIJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        AsyncQuery asyncQueryLJIIJ3 = getQuery().LJIIJ(R.id.z0q);
        String str = readingBarStruct.title;
        if (str == null) {
            str = "";
        }
        asyncQueryLJIIJ3.LJJIII(str);
        getQuery().LJIIJ(R.id.z0q).LJJIIJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        getQuery().LJJ(new ALambdaS544S0200000_19(this, view, 69));
        LJJLJLI(LJJIJLIJ());
        String str2 = readingBarStruct.tag;
        String eventType = LJJIZ().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals(eventType, "general_search")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            getQuery().LJIIJ(R.id.u_o).LJJIJLIJ(0);
            getQuery().LJIIJ(R.id.u_o).LJJIII(readingBarStruct.tag);
        } else {
            getQuery().LJIIJ(R.id.u_o).LJJIJLIJ(8);
        }
        final String str3 = readingBarStruct.openUrl;
        if (str3 != null) {
            LegoExecutor.INSTANCE.workExecutor(true).execute(new Runnable() { // from class: X.0frs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MiniAppServiceProxy.inst().getService().preloadMiniApp(str3);
                }
            });
        }
        if (TextUtils.isEmpty(readingBarStruct.title)) {
            getQuery().LJJIJLIJ(8);
        }
    }

    @Override // X.C19MP
    public final void LJIJJ(Aweme aweme, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJJLIIJ(aweme, z, z2);
    }

    public static String LJJLIL(String url, String key, String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!TextUtils.isEmpty(url) && !TextUtils.isEmpty(key)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(key);
            sb.append("=[^&]*)");
            Regex regex = new Regex(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(key);
            sb2.append('=');
            sb2.append(value);
            return regex.replace(url, StringBuilderCache.release(sb2));
        }
        return url;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.19M6] */
    @Override // X.C19MP
    public final void LJ(Aweme aweme, boolean z, boolean z2) {
        String strReplace$default;
        Activity activity;
        String str;
        ReadingBarStruct readingBarStruct;
        Object obj;
        Integer num;
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        F.getClass();
        if (!C21566919Ls.LIZ(aweme)) {
            LJJLIIJ(aweme, z, z2);
            return;
        }
        if (z) {
            LJJLJ("open", z2 ? 1 : 0, aweme, this.s);
        }
        ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
        if (readingBarStruct2 != null) {
            strReplace$default = readingBarStruct2.openAppSchema;
            if (strReplace$default != null && StringsKt__StringsJVMKt.startsWith$default(strReplace$default, "snssdk143detail:", false, 2, null)) {
                Context context = getQContext().context();
                Intrinsics.checkNotNullParameter(context, "context");
                ReadingBarStruct readingBarStruct3 = aweme.toutiaoReadingBar;
                if (readingBarStruct3 != null) {
                    str = readingBarStruct3.openAppSchema;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str) && (readingBarStruct = aweme.toutiaoReadingBar) != null && !TextUtils.isEmpty(readingBarStruct.openAppSchema) && !TextUtils.isEmpty(readingBarStruct.abParam)) {
                    try {
                        String string = JSONObjectProtectorUtils.getString(new JSONObject(readingBarStruct.abParam), "target_app_package_name");
                        if (!TextUtils.isEmpty(string) && "com.ss.android.article.news".equals(string)) {
                            PackageManager packageManager = context.getPackageManager();
                            if (packageManager != null && (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, string, 128)) != null && (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) != null) {
                                obj = bundle.get("UPDATE_VERSION_CODE");
                            } else {
                                obj = null;
                            }
                            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                                if (num.intValue() < 85010) {
                                    strReplace$default = strReplace$default != null ? StringsKt__StringsJVMKt.replace$default(strReplace$default, "snssdk143detail:", "snssdk143dydl1:", false, 4, (Object) null) : null;
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee65", "chtou1minve", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                }
            }
        } else {
            strReplace$default = null;
        }
        Uri uri = Uri.parse(strReplace$default);
        if (uri == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("zlink");
        if (queryParameter != null) {
            TouTiaoNewAttributionReporter.LIZ(queryParameter).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04ZJ
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                }
            }, new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(309), 136));
        }
        if (LJJLI(uri.getQueryParameter("url"))) {
            Intrinsics.checkNotNull(strReplace$default, "null cannot be cast to non-null type kotlin.String");
            Uri uri2 = Uri.parse(LJJLL(strReplace$default));
            if (uri2 != null) {
                uri = uri2;
            }
        }
        Uri uriBuild = uri.buildUpon().appendQueryParameter("timestamp", String.valueOf(System.currentTimeMillis())).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        TokenCert tokenCertWith = TokenCert.Companion.with(this.y);
        Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
        intent.setFlags(268435456);
        Context context2 = getQContext().context();
        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
            AppJumpEntry.startActivity(activity, intent, (Cert) tokenCertWith);
        }
        final String string2 = uriBuild.toString();
        C19M6 c19m6 = this.A;
        if (c19m6 != null) {
            QmiHandler.removeCallbacks2((Handler) this.B.getValue(), c19m6);
            c19m6.run();
            this.A = null;
        }
        this.A = new C19M1(string2) { // from class: X.19M6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LIZ(this.c.LJJIJLIJ(), false);
                this.c.A = null;
            }
        };
        Handler handler = (Handler) this.B.getValue();
        C19M6 c19m62 = this.A;
        Intrinsics.checkNotNull(c19m62);
        handler.postDelayed(c19m62, 5000L);
    }

    public final void LJJLIIIJJIZ(Aweme aweme, String str, boolean z) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i;
        String str7;
        ReadingBarStruct readingBarStruct;
        String strLJJJLIIL = str;
        if (aweme.toutiaoReadingBar == null) {
            return;
        }
        if (z) {
            str2 = "mp_click";
        } else {
            str2 = "mp_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
        String str8 = null;
        if (readingBarStruct2 != null) {
            str3 = readingBarStruct2.id;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("mp_id", str3);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, MicroConstants.Scene.HOME_PAGE_BAR);
        eventMapBuilderNewBuilder.appendParam("launch_from", "homepage_bottom");
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
        eventMapBuilderNewBuilder.appendParam("position", "related_reading");
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("impr_id", aweme.getRequestId());
        int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(LJJIJLIJ());
        if (iLJIIIZ != 1) {
            if (iLJIIIZ != 2) {
                str4 = "natural";
            } else {
                str4 = "effective_ad";
            }
        } else {
            str4 = "dou_plus";
        }
        eventMapBuilderNewBuilder.appendParam("is_ad_channel", str4);
        eventMapBuilderNewBuilder.appendParam("entrance_form", UGCMonitor.TYPE_VIDEO);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", LJJIZ().getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_position", "bottom_related_link");
        if (DetailPagePanelProxy.LJFF(LJJIZ())) {
            eventMapBuilderNewBuilder.appendParam("show_from", "title_toast");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter", "mobClickOrShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;)V", "0");
        if (!z) {
            String str9 = this.q;
            new StringBuilder();
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (readingBarStruct = awemeLJJIJLIJ.toutiaoReadingBar) != null) {
                str8 = readingBarStruct.title;
            }
            ALogService.LIZLLL(str9, O.C(str8, " report show"));
            str5 = "toutiao_related_article_show";
        } else {
            str5 = "toutiao_related_article_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
        LJJJJLI(eventMapBuilderNewBuilder2);
        eventMapBuilderNewBuilder2.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder2.appendParam("author_id", aweme.getAuthorUid());
        int iLIZ = BottomBarDiversionController.LIZ(2);
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                str6 = "always_ask";
            } else {
                str6 = "open_toutiao";
            }
        } else {
            str6 = "stay_aweme";
        }
        eventMapBuilderNewBuilder2.appendParam("open_state", str6);
        FeedBottomArticleBarHelper feedBottomArticleBarHelper = FeedBottomArticleBarHelper.LIZ;
        if (FeedBottomArticleBarHelper.LJIILIIL()) {
            i = 1;
        } else if (FeedBottomArticleBarHelper.LJIIL()) {
            i = 0;
        } else {
            i = -1;
        }
        eventMapBuilderNewBuilder2.appendParam("jumpoff_status", i);
        if (z) {
            if (Intrinsics.areEqual(strLJJJLIIL, "general_daoliu")) {
                strLJJJLIIL = LJJJLIIL(aweme);
            }
            eventMapBuilderNewBuilder2.appendParam("enter_micro_pattern_result", strLJJJLIIL);
        }
        String strLJJJZ = LJJJZ(aweme);
        if ((!StringsKt__StringsKt.isBlank(strLJJJZ)) && strLJJJZ != null) {
            eventMapBuilderNewBuilder2.appendParam("log_data", strLJJJZ);
        }
        if (C16DV.LIZ(aweme)) {
            str7 = "word";
        } else {
            str7 = UGCMonitor.TYPE_ARTICLE;
        }
        eventMapBuilderNewBuilder2.appendParam("bind_type", str7);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            eventMapBuilderNewBuilder2.appendParam("daoliang_route_type", FeedBottomArticleBarHelper.LJI(awemeLJJIJLIJ2));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str5, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter", "mobClickOrShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;)V", "0");
    }

    public final void LJJLIIJ(Aweme aweme, boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String schema;
        if (z) {
            String strLJJJLL = LJJJLL(aweme);
            if (!Intrinsics.areEqual("un_general_daoliu", strLJJJLL)) {
                strLJJJLL = "general_daoliu";
            }
            LJJLJ("cancel", z2 ? 1 : 0, aweme, strLJJJLL);
        }
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        String launchFrom = null;
        if (readingBarStruct != null) {
            str = readingBarStruct.openUrl;
        } else {
            str = null;
        }
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, this.u, false, 2, null)) {
            SmartRouter.buildRoute(getQContext().context(), LJJLL(str)).open();
            return;
        }
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.position("related_reading");
        String aid = aweme.getAid();
        String str6 = "";
        if (aid == null) {
            aid = "";
        }
        builder.groupId(aid);
        if (C1975207hj.LIZ(aweme)) {
            str2 = MicroConstants.Scene.AD_FEED;
        } else {
            str2 = MicroConstants.Scene.HOME_PAGE_BAR;
        }
        builder.scene(str2);
        ExtraParams extraParamsBuild = builder.build();
        ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
        if (readingBarStruct2 != null && (str3 = readingBarStruct2.openUrl) != null) {
            SchemaInfo.Builder builder2 = new SchemaInfo.Builder(str3);
            String requestId = aweme.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            builder2.bdpLogField("impr_id", requestId);
            String authorUid = aweme.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            builder2.bdpLogField("author_id", authorUid);
            int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(LJJIJLIJ());
            if (iLJIIIZ != 1) {
                if (iLJIIIZ != 2) {
                    str4 = "natural";
                } else {
                    str4 = "effective_ad";
                }
            } else {
                str4 = "dou_plus";
            }
            builder2.bdpLogField("is_ad_channel", str4);
            builder2.bdpLogField("entrance_form", UGCMonitor.TYPE_VIDEO);
            String eventType = LJJIZ().getEventType();
            if (eventType == null) {
                eventType = "";
            }
            builder2.bdpLogField("enter_from_merge", eventType);
            builder2.bdpLogField("enter_position", "bottom_related_link");
            builder2.bdpLogField("timestamp", String.valueOf(System.currentTimeMillis()));
            SchemaInfo schemaInfoBuild = builder2.build();
            if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                str3 = schema;
            }
            FragmentActivity fragmentActivityActivity = getQContext().activity();
            Intrinsics.checkNotNull(fragmentActivityActivity, "null cannot be cast to non-null type android.app.Activity");
            IMiniAppDistributeService iMiniAppDistributeServiceLJ = MiniAppDistributeService.LJ();
            SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str3);
            if (schemaInfo != null) {
                launchFrom = schemaInfo.getLaunchFrom();
            }
            if (C1975207hj.LIZ(aweme)) {
                str5 = MicroConstants.Scene.AD_FEED;
            } else {
                str5 = MicroConstants.Scene.HOME_PAGE_BAR;
            }
            Intrinsics.checkNotNull(str5);
            if (launchFrom == null) {
                launchFrom = "";
            }
            String eventType2 = LJJIZ().getEventType();
            if (eventType2 != null) {
                str6 = eventType2;
            }
            a aVarLIZIZ = iMiniAppDistributeServiceLJ.LIZIZ(new C19868312hi(str5, "related_reading", launchFrom, UGCMonitor.TYPE_VIDEO, str6, "bottom_related_link", DistributeType.NATIVE));
            aVarLIZIZ.LIZ = str3;
            aVarLIZIZ.LIZIZ = extraParamsBuild;
            aVarLIZIZ.LIZ(fragmentActivityActivity, null);
        }
    }

    public final void LJJLJ(String str, int i, Aweme aweme, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJJJLI(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("aweme_author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("item_site", LJJJJZ());
        eventMapBuilderNewBuilder.appendParam("hide_type", str);
        if (i != -1) {
            eventMapBuilderNewBuilder.appendParam("if_remember", i);
        }
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("enter_micro_pattern_result", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_related_article_jump_off_alert_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter", "reportNewAlertEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }
}
