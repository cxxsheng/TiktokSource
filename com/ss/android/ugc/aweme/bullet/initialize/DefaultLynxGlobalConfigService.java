package com.ss.android.ugc.aweme.bullet.initialize;

import X.C0KLP;
import X.C1193010h2e;
import X.C1542610q8W;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.IPreLoadService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.monitor.deviceperf.ScrollInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import m.l.lynx.svs.api.ILynxService;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class DefaultLynxGlobalConfigService extends BaseLynxGlobalConfigService {
    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public final ILynxClientDelegate createGlobalClientDelegate(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new ILynxClientDelegate.Base(providerFactory) { // from class: X.0qHM
            public String a;
            public final FpsTracer b = new FpsTracer("bullet_lynx");
            public final AnnieXLiveContext c;

            {
                this.c = (AnnieXLiveContext) providerFactory.provideInstance(AnnieXLiveContext.class);
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onScrollStart(ScrollInfo scrollInfo) {
                if (scrollInfo != null) {
                    RealFpsMonitor realFpsMonitorLIZ = FpsMonitorFactory.Companion.create("bullet_lynx").LIZ(scrollInfo.getMScrollMonitorTag(), "tag_name");
                    realFpsMonitorLIZ.LIZ(scrollInfo.getUrl(), "url");
                    realFpsMonitorLIZ.LIZ("after_fmp", "stage");
                    realFpsMonitorLIZ.start();
                    this.b.addTag("custom_scene", scrollInfo.getMScrollMonitorTag());
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onScrollStop(ScrollInfo scrollInfo) {
                if (scrollInfo != null) {
                    RealFpsMonitor realFpsMonitorLIZ = FpsMonitorFactory.Companion.create("bullet_lynx").LIZ(scrollInfo.getMScrollMonitorTag(), "tag_name");
                    realFpsMonitorLIZ.LIZ(scrollInfo.getUrl(), "url");
                    realFpsMonitorLIZ.LIZ("after_fmp", "stage");
                    realFpsMonitorLIZ.stop();
                    this.b.removeTag("custom_scene");
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str) {
                if (str != null && this.c == null) {
                    this.a = str;
                    RealFpsMonitor realFpsMonitorLIZ = FpsMonitorFactory.Companion.create("bullet_lynx").LIZ(str, "url");
                    realFpsMonitorLIZ.LIZ("before_fmp", "stage");
                    realFpsMonitorLIZ.start();
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) throws JSONException {
                IMonitorReportService iMonitorReportService;
                if (lynxError != null) {
                    if ((lynxError.getCode() == 100 || lynxError.getCode() == 1201) && (iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class)) != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("gecko_unzip_type", ABManager.getInstance().getIntValue(true, "gecko_unzip_type", 31744, 1));
                        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, lynxError.getMsg());
                        jSONObject.put("error_code", lynxError.getCode());
                        jSONObject.put("template_url", lynxError.getTemplateFilePath());
                        jSONObject.put("template_from", lynxError.getTemplateLoadFrom());
                        jSONObject.put("trigger", "lynx_error");
                        iMonitorReportService.report(new ReportInfo("gecko_unzip_ab", null, null, jSONObject, null, Boolean.FALSE, null, null));
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                if (this.a != null && this.c == null) {
                    FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("bullet_lynx");
                    String str2 = this.a;
                    Intrinsics.checkNotNull(str2);
                    RealFpsMonitor realFpsMonitorLIZ = fpsMonitorCreate.LIZ(str2, "url");
                    realFpsMonitorLIZ.LIZ("before_fmp", "stage");
                    realFpsMonitorLIZ.stop();
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void loadImage(IKitViewService iKitViewService, Context context, String str, String str2, float f, float f2, Transformer transformer, Function2<Object, ? super Throwable, Unit> handler) {
                Object cache;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(handler, "handler");
                if (str2 != null) {
                    try {
                        IPreLoadService iPreLoadService = (IPreLoadService) StandardServiceManager.INSTANCE.get(IPreLoadService.class);
                        if (iPreLoadService != null && (cache = iPreLoadService.getCache(str2, 1)) != null) {
                            handler.invoke(cache, null);
                            return;
                        }
                        new IllegalStateException("preload image cache missed");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.ini1.DefaultLynxGlobalConfigService$createGlobalClientDelegate$1", "loim", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    new IllegalStateException("preload image cache missed");
                }
                handler.invoke(null, null);
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
    public final IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new IBulletLoadLifeCycle.Base() { // from class: X.0cEN
            public WeakReference<IKitViewService> a;

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onBulletBroadCastEvent(C1225040hsJ broadCastEvent) {
                IKitViewService iKitViewService;
                Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
                WeakReference<IKitViewService> weakReference = this.a;
                if (weakReference != null && (iKitViewService = weakReference.get()) != null) {
                    iKitViewService.sendEvent(broadCastEvent.LIZ, broadCastEvent.LIZIZ);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                View viewRealView;
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (iKitViewService != null) {
                    this.a = new WeakReference<>(iKitViewService);
                }
                EventBusWrapper.register(this);
                if (iKitViewService != null && (viewRealView = iKitViewService.realView()) != null) {
                    C19K6.LIZ(viewRealView);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                WeakReference<IKitViewService> weakReference = this.a;
                if (weakReference != null) {
                    weakReference.clear();
                }
                EventBusWrapper.unregister(this);
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public List<?> createBehaviors(ContextProviderFactory providerFactory) {
        Context context;
        List<Object> listEmptyList;
        Uri uri;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(((ILynxService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ILynxService.class))).getLynxBehaviors());
        arrayList.addAll(C1193010h2e.LIZ(providerFactory));
        IContextProvider provider = providerFactory.getProvider(Context.class);
        String string = null;
        if (provider != null) {
            context = (Context) provider.provideInstance();
        } else {
            context = null;
        }
        IContextProvider provider2 = providerFactory.getProvider(Uri.class);
        if (provider2 != null && (uri = (Uri) provider2.provideInstance()) != null) {
            string = uri.toString();
        }
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService == null || (listEmptyList = iEShoppingService.ecBehaviorAdd(context, string)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.addAll(listEmptyList);
        return arrayList;
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final Map<String, Object> getConstants(ContextProviderFactory providerFactory) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        C1542610q8W.LIZ.getClass();
        Map<String, Object> mapLIZ = C1542610q8W.LIZ(providerFactory);
        try {
            LJJLIIIJLLLLLLLZ(providerFactory, TypeIntrinsics.asMutableMap(mapLIZ));
            Map mapAsMutableMap = TypeIntrinsics.asMutableMap(mapLIZ);
            if (((Context) providerFactory.provideInstance(Context.class)) != null) {
                mapAsMutableMap.put("search_landing_page_navigation_bar_height", Integer.valueOf(((int) ((UIUtils.getStatusBarHeight(r0) / r0.getResources().getDisplayMetrics().density) + 0.5f)) + 44));
                mapAsMutableMap.put("use_standard_search_landing_page_navigation_bar", 1);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return mapLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.ini1.def53", "gcon50", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return mapLIZ;
        }
    }

    public final void LJJLIIIJLLLLLLLZ(ContextProviderFactory contextProviderFactory, Map<String, Object> map) {
        ComponentCallbacks2 activity;
        AVPublishInfo aVPublishInfoN;
        Context context = (Context) contextProviderFactory.provideInstance(Context.class);
        IBulletActivityWrapper iBulletActivityWrapper = (IBulletActivityWrapper) contextProviderFactory.provideInstance(IBulletActivityWrapper.class);
        if (iBulletActivityWrapper == null || (activity = iBulletActivityWrapper.getActivity()) == null) {
            if (context != null && (context instanceof Activity)) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
        }
        if ((activity instanceof C0KLP) && (aVPublishInfoN = ((C0KLP) activity).N()) != null && aVPublishInfoN.isCreationIdUpdated()) {
            map.put("to_comment_id", aVPublishInfoN.getCreationId());
        }
    }
}
