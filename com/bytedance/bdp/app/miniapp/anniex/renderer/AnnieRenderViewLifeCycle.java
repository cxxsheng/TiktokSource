package com.bytedance.bdp.app.miniapp.anniex.renderer;

import X.C490060J3p;
import X.C894320Yvz;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.anniex.renderer.AnnieRenderViewLifeCycle;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.base.ui.viewwindow.PkgLoadingView;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import com.tt.miniapp.titlemenu.item.FeedbackAndHelperMenuItem;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AnnieRenderViewLifeCycle extends C894320Yvz {
    public final BdpAppContext a;
    public final C490060J3p b;
    public final PageRouteParams c;
    public AppbrandViewWindowBase.LoadingViewDelegate d;
    public final Function0<Unit> e;
    public boolean f;
    public boolean g;
    public final Lazy h;
    public TimeMeter i;
    public String j;
    public Boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7414m;
    public String n;
    public String o;
    public boolean p;

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
    }

    @Override // X.C894320Yvz
    public final void LIZIZ(Response response) {
        String string;
        Intrinsics.checkNotNullParameter(response, "response");
        this.l = response.LJIIJJI;
        this.f7414m = response.LJIIL;
        ResourceFrom from = response.getFrom();
        String string2 = null;
        if (from != null) {
            string = from.toString();
        } else {
            string = null;
        }
        this.n = string;
        ResourceFrom originFrom = response.getOriginFrom();
        if (originFrom != null) {
            string2 = originFrom.toString();
        }
        this.o = string2;
        this.p = response.isCache();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTemplateReady isPreloaded: ");
        sb.append(this.l);
        sb.append(" isRequestReused: ");
        sb.append(this.f7414m);
        sb.append(" from: ");
        sb.append(this.n);
        sb.append(", originFrom: ");
        sb.append(this.o);
        sb.append(" isCache: ");
        sb.append(this.p);
        BdpLogger.i("AnnieRenderViewLifeCycle", StringBuilderCache.release(sb));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        BdpLogger.i("AnnieRenderViewLifeCycle", "onFirstScreen");
        ((MiniAppViewService) this.a.getService(MiniAppViewService.class)).getTtAppbrandView().onDOMReady();
        ((MiniAppViewService) this.a.getService(MiniAppViewService.class)).getMiniAppView().removeLoadingViewByExp();
        ((PageTimeline) this.a.getService(PageTimeline.class)).setRenderViewReady(this.c.routeId, false);
        ((LaunchScheduler) this.a.getService(LaunchScheduler.class)).onRenderViewReady();
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        long millisAfterStart;
        BdpLogger.i("AnnieRenderViewLifeCycle", "onRuntimeReady");
        this.b.l.setValueIfAbsent(Boolean.TRUE);
        ((AnnieContainerContextService) this.a.getService(AnnieContainerContextService.class)).onRuntimeReady();
        ((PageTimeline) this.a.getService(PageTimeline.class)).setRenderViewReady(this.c.routeId, true);
        if (!this.b.p) {
            PageTimeline pageTimeline = (PageTimeline) this.a.getService(PageTimeline.class);
            String str = this.c.routeId;
            TimeMeter timeMeter = this.i;
            if (timeMeter != null) {
                millisAfterStart = timeMeter.getMillisAfterStart();
            } else {
                millisAfterStart = 0;
            }
            pageTimeline.onLynxRuntimeReady(str, millisAfterStart);
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        if (str != null && PathUtil.isLocalTTFileSchemePath(str)) {
            try {
                if (!PathUtil.isLegalTTFilePath(str)) {
                    return null;
                }
                return new File(((PathService) this.a.getService(PathService.class)).toRealPath(str)).toURI().toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.ren1.ann69", "shored1imur", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AnnieRenderViewLifeCycle", e);
            }
        }
        return null;
    }

    public static Map LJI(Map map) {
        Object value;
        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"extra_timing", "update_timings", "setup_timing", "metrics"});
        Sequence<Map.Entry> sequenceFilter = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(map.entrySet()), new Function1<Map.Entry<? extends String, ? extends Object>, Boolean>() { // from class: com.bytedance.bdp.app.miniapp.anniex.renderer.AnnieRenderViewLifeCycle$extractTimingInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends String, ? extends Object> entry) {
                Map.Entry<? extends String, ? extends Object> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(listListOf.contains(it.getKey()));
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : sequenceFilter) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("annie_");
            sb.append((String) entry.getKey());
            String strRelease = StringBuilderCache.release(sb);
            if (entry.getValue() instanceof Map) {
                Object value2 = entry.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                value = new JSONObject((Map) value2);
            } else {
                value = entry.getValue();
            }
            Pair pair = TuplesKt.to(strRelease, value);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
        mutableMap.put("render_type", "annie");
        return mutableMap;
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        Map map2;
        Long l;
        boolean zBooleanValue;
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTimingSetup: ");
            sb.append(map);
            BdpLogger.i("AnnieRenderViewLifeCycle", StringBuilderCache.release(sb));
        }
        if (map != null && !this.f) {
            Object obj = map.get("setup_timing");
            if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
                Object obj2 = map2.get("draw_end");
                if ((obj2 instanceof Long) && (l = (Long) obj2) != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue > 0) {
                        this.f = true;
                        Map<String, ? extends Object> mapLJI = LJI(map);
                        String str = this.j;
                        String str2 = "";
                        if (str == null) {
                            str = "";
                        }
                        mapLJI.put("resFrom", str);
                        Boolean bool = this.k;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        mapLJI.put("is_From_memory", Boolean.valueOf(zBooleanValue));
                        mapLJI.put("load_start", Long.valueOf(this.b.getLoadStartTimeStamp()));
                        mapLJI.put("load_end", Long.valueOf(this.b.getLoadEndTimeStamp()));
                        mapLJI.put("before_wait", Long.valueOf(this.b.getBeforeWaitAppServiceTs()));
                        mapLJI.put("after_wait", Long.valueOf(this.b.getAfterWaitAppServiceTs()));
                        mapLJI.put("is_preloaded", Boolean.valueOf(this.l));
                        mapLJI.put("is_request_reused", Boolean.valueOf(this.f7414m));
                        mapLJI.put("is_cache", Boolean.valueOf(this.p));
                        String str3 = this.n;
                        if (str3 == null) {
                            str3 = "";
                        }
                        mapLJI.put("from", str3);
                        String str4 = this.o;
                        if (str4 != null) {
                            str2 = str4;
                        }
                        mapLJI.put("origin_from", str2);
                        this.b.f.LIZ = jLongValue;
                        ((PageTimeline) this.a.getService(PageTimeline.class)).fp(this.c.routeId, jLongValue, mapLJI);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Annie page fp reported: ");
                        sb2.append(this.c.routeId);
                        BdpLogger.i("AnnieRenderViewLifeCycle", StringBuilderCache.release(sb2));
                        ((AbsPkgSource) this.a.getService(AbsPkgSource.class)).checkAppConfigPreloadRule(this.c.url);
                    }
                }
            }
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        BdpLogger.i("AnnieRenderViewLifeCycle", "onPageStart");
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        if (DebugUtil.DEBUG) {
            BdpLogger.d("AnnieRenderViewLifeCycle", "onFirstLoadPerfReady");
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedError: ");
        sb.append(str);
        BdpLogger.w("AnnieRenderViewLifeCycle", StringBuilderCache.release(sb));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        Integer numValueOf;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedError: ");
        String msg = null;
        if (lynxError != null) {
            numValueOf = Integer.valueOf(lynxError.getErrorCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" - ");
        if (lynxError != null) {
            msg = lynxError.getMsg();
        }
        sb.append(msg);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.w("AnnieRenderViewLifeCycle", objArr);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(String resFrom, boolean z) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        this.j = resFrom;
        this.k = Boolean.valueOf(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTemplateReady resFrom: ");
        sb.append(resFrom);
        sb.append(" isFromMemory ");
        sb.append(z);
        BdpLogger.i("AnnieRenderViewLifeCycle", StringBuilderCache.release(sb));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        BdpLogger.i("AnnieRenderViewLifeCycle", "onLoadStart");
        ((MiniAppViewService) this.a.getService(MiniAppViewService.class)).getMiniAppView().showViewWindowPage(false);
        AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate = this.d;
        if (loadingViewDelegate != null) {
            loadingViewDelegate.setCallback(new PkgLoadingView.Callback() { // from class: X.0J3v
                @Override // com.tt.miniapp.base.ui.viewwindow.PkgLoadingView.Callback
                public final void onClickFeedbackButton() {
                    new FeedbackAndHelperMenuItem(this.LIZ.a).onItemClick();
                }

                @Override // com.tt.miniapp.base.ui.viewwindow.PkgLoadingView.Callback
                public final void onClickBackButton() {
                    AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate2 = this.LIZ.d;
                    if (loadingViewDelegate2 != null) {
                        loadingViewDelegate2.closeCurrentPage();
                    }
                    AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate3 = this.LIZ.d;
                    if (loadingViewDelegate3 != null) {
                        loadingViewDelegate3.hideLoading();
                    }
                }

                @Override // com.tt.miniapp.base.ui.viewwindow.PkgLoadingView.Callback
                public final void onClickRetry() {
                    AnnieRenderViewLifeCycle annieRenderViewLifeCycle = this.LIZ;
                    AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate2 = annieRenderViewLifeCycle.d;
                    if (loadingViewDelegate2 != null) {
                        loadingViewDelegate2.showLoading(annieRenderViewLifeCycle.c.getPath());
                    }
                    this.LIZ.e.invoke();
                }
            });
        }
        if (Intrinsics.areEqual(this.c.routeType, RouteType.Launch.INSTANCE)) {
            ((LaunchScheduler) this.a.getService(LaunchScheduler.class)).onEnvironmentReady();
        }
        this.i = TimeMeter.newAndStart();
        InnerEventHelper.mpPageLoadStart(this.a, this.c.getPath(), "lynx");
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        long millisAfterStart;
        BdpLogger.i("AnnieRenderViewLifeCycle", "onLoadUriSuccess");
        PageRouteParams pageRouteParams = this.c;
        ((PageTimeline) this.a.getService(PageTimeline.class)).lynxPageResult(pageRouteParams.routeId, null, pageRouteParams.url);
        BdpAppContext bdpAppContext = this.a;
        String path = this.c.getPath();
        boolean zBooleanValue = ((Boolean) this.h.getValue()).booleanValue();
        String query = this.c.getQuery();
        TimeMeter timeMeter = this.i;
        if (timeMeter != null) {
            millisAfterStart = timeMeter.getMillisAfterStart();
        } else {
            millisAfterStart = 0;
        }
        InnerEventHelper.mpPageLoadResult(bdpAppContext, path, zBooleanValue ? 1 : 0, 0, false, query, "lynx", "success", millisAfterStart, CharacterUtils.empty(), this.a.getAppInfo().getVersionType());
    }

    @Override // X.C894320Yvz
    public final void LIZ(AnnieXLynxView annieXLynxView, int i, String str) throws JSONException {
        ErrorCode.LYNX bdpError;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('-');
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onLoadFailed: ");
        sb2.append(strRelease);
        BdpLogger.e("AnnieRenderViewLifeCycle", StringBuilderCache.release(sb2));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorMsg", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.ren1.ann69", "olofai", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (i >= 0 && i != 102) {
            if (i != 107) {
                if (i != 201) {
                    if (i != 1111) {
                        if (i != 501) {
                            if (i != 502) {
                                bdpError = ErrorCode.LYNX.j;
                            } else {
                                bdpError = ErrorCode.LYNX.h;
                            }
                        } else {
                            bdpError = ErrorCode.LYNX.g;
                        }
                    } else {
                        bdpError = ErrorCode.LYNX.i;
                    }
                } else {
                    bdpError = ErrorCode.LYNX.f;
                }
            } else {
                bdpError = ErrorCode.LYNX.e;
            }
        } else {
            bdpError = ErrorCode.LYNX.d;
        }
        Intrinsics.checkNotNullExpressionValue(bdpError, "bdpError");
        if (str == null) {
            str = " ";
        }
        ErrorCodeEvent errorCodeEvent = new ErrorCodeEvent(bdpError, str, null, jSONObject);
        errorCodeEvent.setSubErrorCode(String.valueOf(i));
        AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate = this.d;
        if (loadingViewDelegate != null) {
            loadingViewDelegate.showError(this.c.getPath(), errorCodeEvent);
        }
        ((PageTimeline) this.a.getService(PageTimeline.class)).loadFailed(this.c.routeId, errorCodeEvent);
        PageRouteParams pageRouteParams = this.c;
        ((PageTimeline) this.a.getService(PageTimeline.class)).lynxPageResult(pageRouteParams.routeId, strRelease, pageRouteParams.url);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) throws JSONException {
        Map map3;
        Map map4;
        Long l;
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTimingUpdate: timing-");
            sb.append(map);
            sb.append(", update-");
            sb.append(map2);
            BdpLogger.i("AnnieRenderViewLifeCycle", StringBuilderCache.release(sb));
        }
        if (map != null && !this.g) {
            Object obj = map.get("update_timings");
            if ((obj instanceof Map) && (map3 = (Map) obj) != null) {
                Object obj2 = map3.get("__lynx_timing_actual_fmp");
                if ((obj2 instanceof Map) && (map4 = (Map) obj2) != null) {
                    Object obj3 = map4.get("draw_end");
                    if ((obj3 instanceof Long) && (l = (Long) obj3) != null) {
                        long jLongValue = l.longValue();
                        if (jLongValue > 0) {
                            this.g = true;
                            ((PageTimeline) this.a.getService(PageTimeline.class)).fmp(jLongValue, LJI(map));
                            ((PageTimeline) this.a.getService(PageTimeline.class)).lcp(this.c.routeId, jLongValue, "", null);
                            ((LaunchScheduler) this.a.getService(LaunchScheduler.class)).onLargestContentfulPaint(System.currentTimeMillis(), ((Boolean) this.h.getValue()).booleanValue(), "", null);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Annie page fmp reported: ");
                            sb2.append(this.c.routeId);
                            BdpLogger.i("AnnieRenderViewLifeCycle", StringBuilderCache.release(sb2));
                        }
                    }
                }
            }
        }
    }

    public AnnieRenderViewLifeCycle(BdpAppContext appContext, C490060J3p renderView, PageRouteParams params, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate, Function0<Unit> reloadFunction) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(reloadFunction, "reloadFunction");
        this.a = appContext;
        this.b = renderView;
        this.c = params;
        this.d = loadingViewDelegate;
        this.e = reloadFunction;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 26));
    }
}
