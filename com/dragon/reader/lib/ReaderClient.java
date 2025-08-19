package com.dragon.reader.lib;

import X.C1IPY;
import X.C2214001BeF;
import X.C2216131Bhg;
import X.C2216481BiF;
import X.C2216491BiG;
import X.C2216511BiI;
import X.C2216531BiK;
import X.InterfaceC2216111Bhe;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.datalevel.AbsBookProviderProxy;
import com.dragon.reader.lib.datalevel.CatalogProvider;
import com.dragon.reader.lib.dispatcher.config.IConfigChangedObservable;
import com.dragon.reader.lib.dispatcher.raw.IRawDataObservable;
import com.dragon.reader.lib.drawlevel.DefaultPageDrawHelper;
import com.dragon.reader.lib.interfaces.IClient;
import com.dragon.reader.lib.interfaces.IDataFlowListener;
import com.dragon.reader.lib.interfaces.IFrameClickListener;
import com.dragon.reader.lib.interfaces.ILogDependency;
import com.dragon.reader.lib.interfaces.IObjectDestroy;
import com.dragon.reader.lib.interfaces.IOptimizeConfig;
import com.dragon.reader.lib.interfaces.IPageDataInterceptor;
import com.dragon.reader.lib.interfaces.IPageDrawHelper;
import com.dragon.reader.lib.interfaces.IPageViewUpdateHandler;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.interfaces.IReaderDependency;
import com.dragon.reader.lib.interfaces.IRectProvider;
import com.dragon.reader.lib.interfaces.IUIEventListener;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import com.dragon.reader.lib.pager.AbsFrameController;
import com.dragon.reader.lib.parserlevel.AbsLayoutHandler;
import com.dragon.reader.lib.parserlevel.AbsPageResultHandler;
import com.dragon.reader.lib.parserlevel.IChapterParser;
import com.dragon.reader.lib.support.DefaultDataFlowListener;
import com.dragon.reader.lib.support.DefaultFrameController;
import com.dragon.reader.lib.support.DefaultOptimizeConfig;
import com.dragon.reader.lib.support.DefaultPageDataInterceptor;
import com.dragon.reader.lib.support.DefaultPageViewUpdateHandler;
import com.dragon.reader.lib.support.DefaultReaderConfig;
import com.dragon.reader.lib.support.DefaultRectProvider;
import com.dragon.reader.lib.support.DefaultUIEventListener;
import com.dragon.reader.lib.support.gesture.DefaultFrameClickListener;
import com.dragon.reader.lib.support.handler.IChangeChapterHandler;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ReaderClient implements IObjectDestroy {
    public final IPageDataInterceptor a;
    public final IUIEventListener b;
    public final AbsBookProviderProxy bookProvider;
    public final IDataFlowListener c;
    public final CatalogProvider catalogProvider;
    public final IConfigChangedObservable configObservable;
    public final Context context;
    public final IReaderDependency d;
    public final ILogDependency e;
    public final IChangeChapterHandler f;
    public final AbsFrameController frameController;
    public final IChapterParser g;
    public final AbsPageResultHandler h;
    public final IFrameClickListener i;
    public final C2216511BiI j;
    public final long k;
    public volatile boolean l;
    public final AbsLayoutHandler layoutHandler;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f8156m;
    public final IOptimizeConfig optimizeConfig;
    public final IPageDrawHelper pageDrawHelper;
    public final IPageViewUpdateHandler pageViewUpdateHandler;
    public final IRawDataObservable rawDataObservable;
    public final IReaderConfig readerConfig;
    public final IReaderMonitor readerMonitor;
    public final IRectProvider rectProvider;

    public AbsBookProviderProxy getBookProviderProxy() {
        return this.bookProvider;
    }

    public CatalogProvider getCatalogProvider() {
        return this.catalogProvider;
    }

    public IConfigChangedObservable getConfigObservable() {
        return this.configObservable;
    }

    public Context getContext() {
        return this.context;
    }

    public AbsFrameController getFrameController() {
        return this.frameController;
    }

    public AbsLayoutHandler getLayoutHandler() {
        return this.layoutHandler;
    }

    public IOptimizeConfig getOptimizeConfig() {
        return this.optimizeConfig;
    }

    public IPageDrawHelper getPageDrawHelper() {
        return this.pageDrawHelper;
    }

    public IPageViewUpdateHandler getPageViewUpdateHandler() {
        return this.pageViewUpdateHandler;
    }

    public IRawDataObservable getRawDataObservable() {
        return this.rawDataObservable;
    }

    public IReaderConfig getReaderConfig() {
        return this.readerConfig;
    }

    public IReaderMonitor getReaderMonitor() {
        return this.readerMonitor;
    }

    public IRectProvider getRectProvider() {
        return this.rectProvider;
    }

    public IChapterParser getChapterParser() {
        return this.g.getProxyParser();
    }

    public static class Builder {
        public final Context LIZ;
        public DefaultRectProvider LIZIZ;
        public IPageViewUpdateHandler LIZJ;
        public C2216491BiG LIZLLL;
        public C1IPY LJ;
        public IUIEventListener LJFF;
        public IReaderDependency LJI;
        public ILogDependency LJII;
        public IChangeChapterHandler LJIIIIZZ;
        public AbsBookProviderProxy LJIIIZ;
        public IChapterParser LJIIJ;
        public C2216481BiF LJIIJJI;
        public C2216511BiI LJIIL;
        public CatalogProvider catalogProvider;
        public IDataFlowListener dataFlowListener;
        public IFrameClickListener frameClickListener;
        public AbsFrameController frameController;
        public IOptimizeConfig optimizeConfig = new DefaultOptimizeConfig();
        public IPageDataInterceptor pageDataInterceptor;
        public IPageDrawHelper pageDrawHelper;
        public AbsPageResultHandler pageResultHandler;
        public IReaderConfig readerConfig;

        public ReaderClient build() {
            if (this.LJI != null) {
                if (this.LJIIIZ != null) {
                    if (this.LJIIJ != null) {
                        if (this.LJIIIIZZ != null) {
                            if (this.LJIIL == null) {
                                this.LJIIL = new C2216511BiI();
                            }
                            if (this.catalogProvider == null) {
                                this.catalogProvider = new CatalogProvider();
                            }
                            if (this.readerConfig == null) {
                                this.readerConfig = new DefaultReaderConfig(this.LIZ);
                            }
                            if (this.LIZIZ == null) {
                                this.LIZIZ = new DefaultRectProvider();
                            }
                            if (this.LIZJ == null) {
                                this.LIZJ = new DefaultPageViewUpdateHandler();
                            }
                            if (this.LIZLLL == null) {
                                this.LIZLLL = new C2216491BiG();
                            }
                            if (this.LJ == null) {
                                this.LJ = new C1IPY();
                            }
                            if (this.pageDataInterceptor == null) {
                                this.pageDataInterceptor = new DefaultPageDataInterceptor();
                            }
                            if (this.pageDrawHelper == null) {
                                this.pageDrawHelper = new DefaultPageDrawHelper();
                            }
                            if (this.frameController == null) {
                                this.frameController = new DefaultFrameController();
                            }
                            if (this.LJFF == null) {
                                this.LJFF = new DefaultUIEventListener();
                            }
                            if (this.dataFlowListener == null) {
                                this.dataFlowListener = new DefaultDataFlowListener();
                            }
                            if (this.optimizeConfig == null) {
                                this.optimizeConfig = new DefaultOptimizeConfig();
                            }
                            if (this.LJIIJJI == null) {
                                this.LJIIJJI = new C2216481BiF();
                            }
                            if (this.frameClickListener == null) {
                                this.frameClickListener = new DefaultFrameClickListener();
                            }
                            return new ReaderClient(this);
                        }
                        throw new RuntimeException("ChangeChapterHandler cannot be null");
                    }
                    throw new RuntimeException("ChapterParser cannot be null");
                }
                throw new RuntimeException("BookProvider cannot be null.");
            }
            throw new RuntimeException("ReaderDependency cannot be null.");
        }

        public Builder setBookProvider(AbsBookProviderProxy absBookProviderProxy) {
            this.LJIIIZ = absBookProviderProxy;
            return this;
        }

        public Builder setCatalogProvider(CatalogProvider catalogProvider) {
            this.catalogProvider = catalogProvider;
            return this;
        }

        public Builder setChangeChapterHandler(IChangeChapterHandler iChangeChapterHandler) {
            this.LJIIIIZZ = iChangeChapterHandler;
            return this;
        }

        public Builder setChapterParser(IChapterParser iChapterParser) {
            this.LJIIJ = iChapterParser;
            return this;
        }

        public Builder setDataFlowListener(IDataFlowListener iDataFlowListener) {
            this.dataFlowListener = iDataFlowListener;
            return this;
        }

        public Builder setFrameClickListener(IFrameClickListener iFrameClickListener) {
            this.frameClickListener = iFrameClickListener;
            return this;
        }

        public Builder setFrameController(AbsFrameController absFrameController) {
            this.frameController = absFrameController;
            return this;
        }

        public Builder setLogDependency(ILogDependency iLogDependency) {
            this.LJII = iLogDependency;
            return this;
        }

        public Builder setOptimizeConfig(IOptimizeConfig iOptimizeConfig) {
            this.optimizeConfig = iOptimizeConfig;
            return this;
        }

        public Builder setPageDataInterceptor(IPageDataInterceptor iPageDataInterceptor) {
            this.pageDataInterceptor = iPageDataInterceptor;
            return this;
        }

        public Builder setPageDrawHelper(IPageDrawHelper iPageDrawHelper) {
            this.pageDrawHelper = iPageDrawHelper;
            return this;
        }

        public Builder setPageResultHandler(AbsPageResultHandler absPageResultHandler) {
            this.pageResultHandler = absPageResultHandler;
            return this;
        }

        public Builder setPageViewUpdateHandler(IPageViewUpdateHandler iPageViewUpdateHandler) {
            this.LIZJ = iPageViewUpdateHandler;
            return this;
        }

        public Builder setReaderConfig(IReaderConfig iReaderConfig) {
            this.readerConfig = iReaderConfig;
            return this;
        }

        public Builder setReaderDependency(IReaderDependency iReaderDependency) {
            this.LJI = iReaderDependency;
            return this;
        }

        public Builder setUIEventListener(IUIEventListener iUIEventListener) {
            this.LJFF = iUIEventListener;
            return this;
        }

        public Builder(Activity activity) {
            this.LIZ = activity;
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public void onDestroy() throws JSONException {
        InterfaceC2216111Bhe interfaceC2216111BheRemove;
        this.f8156m = true;
        synchronized (InterfaceC2216111Bhe.LIZ) {
            interfaceC2216111BheRemove = C2216131Bhg.LIZ.remove(this);
        }
        if (interfaceC2216111BheRemove != null) {
            interfaceC2216111BheRemove.LIZIZ();
        }
        if (this.readerConfig.isAutoPageMode()) {
            IReaderConfig iReaderConfig = this.readerConfig;
            iReaderConfig.setPageTurnMode(iReaderConfig.getOriginalPageTurnMode());
        }
        this.rawDataObservable.dispatch(new Object() { // from class: X.1BiM
        });
        ReaderUtils.LIZ(this.readerConfig, this.rectProvider, this.pageViewUpdateHandler, this.a, this.pageDrawHelper, this.frameController, this.b, this.c, this.rawDataObservable, this.f, this.catalogProvider, this.g, this.h, this.layoutHandler, this.bookProvider, this.configObservable);
        long j = this.k;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", (SystemClock.elapsedRealtime() - j) / 1000);
            C2214001BeF.LIZIZ("reader_sdk_stay", null, jSONObject, null);
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C2216531BiK.LIZJ.LIZ(this);
        this.l = true;
    }

    public ReaderClient(Builder builder) throws JSONException {
        this.context = builder.LIZ;
        IReaderConfig iReaderConfig = builder.readerConfig;
        this.readerConfig = iReaderConfig;
        DefaultRectProvider defaultRectProvider = builder.LIZIZ;
        this.rectProvider = defaultRectProvider;
        IPageViewUpdateHandler iPageViewUpdateHandler = builder.LIZJ;
        this.pageViewUpdateHandler = iPageViewUpdateHandler;
        IPageDataInterceptor iPageDataInterceptor = builder.pageDataInterceptor;
        this.a = iPageDataInterceptor;
        C2216491BiG c2216491BiG = builder.LIZLLL;
        this.rawDataObservable = c2216491BiG;
        this.configObservable = builder.LJ;
        IPageDrawHelper iPageDrawHelper = builder.pageDrawHelper;
        this.pageDrawHelper = iPageDrawHelper;
        AbsFrameController absFrameController = builder.frameController;
        this.frameController = absFrameController;
        IUIEventListener iUIEventListener = builder.LJFF;
        this.b = iUIEventListener;
        IDataFlowListener iDataFlowListener = builder.dataFlowListener;
        this.c = iDataFlowListener;
        this.d = builder.LJI;
        this.e = builder.LJII;
        this.f = builder.LJIIIIZZ;
        AbsBookProviderProxy absBookProviderProxy = builder.LJIIIZ;
        this.bookProvider = absBookProviderProxy;
        CatalogProvider catalogProvider = builder.catalogProvider;
        this.catalogProvider = catalogProvider;
        IChapterParser iChapterParser = builder.LJIIJ;
        this.g = iChapterParser;
        AbsPageResultHandler absPageResultHandler = builder.pageResultHandler;
        this.h = absPageResultHandler;
        this.layoutHandler = null;
        IOptimizeConfig iOptimizeConfig = builder.optimizeConfig;
        this.optimizeConfig = iOptimizeConfig;
        this.readerMonitor = builder.LJIIJJI;
        this.i = builder.frameClickListener;
        this.j = builder.LJIIL;
        c2216491BiG.dispatch(new Object() { // from class: X.1BiL
        });
        Object[] objArr = {iReaderConfig, defaultRectProvider, iPageViewUpdateHandler, iPageDataInterceptor, iPageDrawHelper, absFrameController, iUIEventListener, c2216491BiG, iDataFlowListener, absBookProviderProxy, catalogProvider, iChapterParser, absPageResultHandler, null, iOptimizeConfig, null};
        int i = 0;
        do {
            Object obj = objArr[i];
            try {
                if (obj instanceof IClient) {
                    try {
                        ((IClient) obj).onClientAttach(this);
                    } catch (Exception e) {
                        e = e;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("attachClient ");
                        sb.append(Log.getStackTraceString(e));
                        ReaderLog.e(StringBuilderCache.release(sb), new Object[0]);
                        this.j.LIZ(e);
                        i++;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
            i++;
        } while (i < 16);
        Context context = this.context;
        List<String> configUrl = this.d.getConfigUrl();
        List<String> reportUrl = this.d.getReportUrl();
        String strValueOf = String.valueOf(this.d.getDeviceId());
        String strValueOf2 = String.valueOf(this.d.getAppId());
        String strValueOf3 = String.valueOf(this.d.getChannelName());
        String strValueOf4 = String.valueOf(this.d.getUpdateVersionCode());
        SDKMonitorUtils.setConfigUrl("1114", configUrl);
        SDKMonitorUtils.setDefaultReportUrl("1114", reportUrl);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", strValueOf).put("host_aid", strValueOf2).put("channel", strValueOf3).put(Constants.EXTRA_KEY_APP_VERSION, "0.0.34").put("update_version_code", strValueOf4);
            SDKMonitorUtils.initMonitor(context.getApplicationContext(), "1114", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.13KZ
                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public final Map<String, String> getCommonParams() {
                    return null;
                }

                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public final String getSessionId() {
                    return null;
                }
            });
        } catch (JSONException e3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        this.readerMonitor.monitorSDKStatus("bdreader_sdk_launch", true);
        C2214001BeF.LIZ = SystemClock.elapsedRealtime();
        IReaderMonitor iReaderMonitor = this.readerMonitor;
        if (iReaderMonitor instanceof C2216481BiF) {
            ((C2216481BiF) iReaderMonitor).LIZ = this;
        }
        this.readerConfig.setUseTTEngine(this.optimizeConfig.useTTEngine());
        this.k = SystemClock.elapsedRealtime();
    }
}
