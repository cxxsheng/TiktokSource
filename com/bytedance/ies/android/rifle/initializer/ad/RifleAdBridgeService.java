package com.bytedance.ies.android.rifle.initializer.ad;

import X.C11WY;
import X.C1256270igg;
import X.C1514870pPm;
import X.C1514930pPs;
import X.C1515010pQ0;
import X.C1515090pQ8;
import X.C1515510pQo;
import X.C1541030q5y;
import X.C19555611Wd;
import X.InterfaceC1515050pQ4;
import X.InterfaceC1515670pR4;
import X.InterfaceC1526670pio;
import X.InterfaceC1526700pir;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.android.base.runtime.depend.IAdThirdTrackerDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.rifle.initializer.ad.download.bridge.AdDownloadBridgeProvider$getAdDownloadBridges$1;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulBridgeMethodProvider;
import com.bytedance.ies.android.rifle.loader.prerender.PreRenderStatus;
import com.bytedance.ies.android.rifle.settings.RifleAdSettingManager;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.container.IBulletActivityDelegate;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.api.IPlatformDataProcessor;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.platform.bullet.utils.XBridgeBulletStarter;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.manager.DownloadInstallHelper;
import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RifleAdBridgeService extends BaseBridgeService {
    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
    public final boolean useXBridge3() {
        RifleAdSettingManager.LIZLLL.getClass();
        C1541030q5y c1541030q5yLIZIZ = C1515010pQ0.LIZ().LIZIZ();
        if (c1541030q5yLIZIZ != null) {
            return c1541030q5yLIZIZ.LIZJ();
        }
        return super.useXBridge3();
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
    public final List<IDLXBridgeMethod> createStatefulBridges(ContextProviderFactory contextProviderFactory) {
        List<IBridgeMethod> listCreateBridges;
        IStatefulBridgeMethodProvider iStatefulBridgeMethodProvider = (IStatefulBridgeMethodProvider) contextProviderFactory.provideInstance(IStatefulBridgeMethodProvider.class);
        if (iStatefulBridgeMethodProvider != null && (listCreateBridges = iStatefulBridgeMethodProvider.createBridges(contextProviderFactory)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listCreateBridges, 10));
            Iterator<T> it = listCreateBridges.iterator();
            while (it.hasNext()) {
                arrayList.add(IDLBridgeTransformer.INSTANCE.bulletBridge2IDLXBridgeMethod((IBridgeMethod) it.next()));
            }
            return arrayList;
        }
        return new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.0pPt] */
    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
    public final List<IBridgeMethod> createBridges(final ContextProviderFactory contextProviderFactory) {
        IPlatformDataProcessor platformDataProcessor;
        IPlatformDataProcessor platformDataProcessor2;
        List<IBridgeMethod> listCreateBridges;
        C1514930pPs c1514930pPs = C1514930pPs.LIZIZ;
        if (!C1514930pPs.LIZ) {
            synchronized (c1514930pPs) {
                if (!C1514930pPs.LIZ) {
                    C1515090pQ8.LIZ();
                    C1514930pPs.LIZ = true;
                }
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C1256270igg.LIZJ.LIZIZ().getClass();
        IBridgeMethodProvider iBridgeMethodProvider = (IBridgeMethodProvider) contextProviderFactory.provideInstance(IBridgeMethodProvider.class);
        if (iBridgeMethodProvider != null && (listCreateBridges = iBridgeMethodProvider.createBridges(contextProviderFactory)) != null) {
            if (!(!listCreateBridges.isEmpty())) {
                listCreateBridges = null;
            }
            if (listCreateBridges != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listCreateBridges, 10));
                Iterator<T> it = listCreateBridges.iterator();
                while (it.hasNext()) {
                    arrayList.add(((IGenericBridgeMethod) it.next()).getName());
                }
                linkedHashSet.addAll(arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        InterfaceC1526700pir interfaceC1526700pirLIZ = C1515510pQo.LIZ();
        if (interfaceC1526700pirLIZ != null && (platformDataProcessor2 = interfaceC1526700pirLIZ.getPlatformDataProcessor()) != null) {
            arrayList3.add(platformDataProcessor2);
        }
        InterfaceC1526670pio interfaceC1526670pioLIZIZ = C1515510pQo.LIZIZ();
        if (interfaceC1526670pioLIZIZ != null && (platformDataProcessor = interfaceC1526670pioLIZIZ.getPlatformDataProcessor()) != null) {
            arrayList3.add(platformDataProcessor);
        }
        XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        Context context = (Context) contextProviderFactory.provideInstance(Context.class);
        if (context != null) {
            LazyAdParamModel lazyAdParamModel = new LazyAdParamModel(contextProviderFactory);
            xContextProviderFactory.registerWeakHolder(Context.class, context);
            xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0pPq
                @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
                public final String getNameSpace() {
                    return "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE";
                }
            });
            xContextProviderFactory.registerHolder(InterfaceC1515050pQ4.class, lazyAdParamModel);
            xContextProviderFactory.registerHolder(C11WY.class, new C11WY(context, new InterfaceC1515670pR4() { // from class: X.0pPt
                @Override // X.InterfaceC1515670pR4
                public final void LIZ(final JSONObject jSONObject) {
                    IBulletContainer iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
                    if (iBulletContainer != null) {
                        iBulletContainer.onEvent(new IEvent(jSONObject) { // from class: X.0pPu
                            public final String LIZ = "app_ad_event";
                            public final Object LIZIZ;

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return this.LIZ;
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return this.LIZIZ;
                            }

                            {
                                this.LIZIZ = jSONObject;
                            }
                        });
                    }
                }
            }));
        }
        xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0pPo
            @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
            public final String getNameSpace() {
                return "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE_NG";
            }
        });
        arrayList2.addAll(XBridgeBulletStarter.registerXBridgeModuleBridge(xContextProviderFactory, contextProviderFactory, arrayList3, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE_NG"));
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) super.createBridges(contextProviderFactory), (Iterable) arrayList2);
        final ContextProviderFactory contextProviderFactoryCopy = contextProviderFactory.copy();
        contextProviderFactoryCopy.registerProvider(C19555611Wd.class, new AdDownloadBridgeProvider$getAdDownloadBridges$1(contextProviderFactoryCopy));
        IBulletActivityWrapper iBulletActivityWrapper = (IBulletActivityWrapper) contextProviderFactoryCopy.provideInstance(IBulletActivityWrapper.class);
        if (iBulletActivityWrapper != null) {
            iBulletActivityWrapper.LJI(new IBulletActivityDelegate() { // from class: X.0pRY
                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onConfigurationChanged(Activity activity, Configuration configuration) {
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onCreate(Activity activity, Bundle bundle) {
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onRequestPermissionsResult(Activity activity, int i, String[] strArr, int[] iArr) {
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onRestoreInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onSaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onStart(Activity activity) {
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onStop(Activity activity) {
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onWindowFocusChanged(Activity activity, boolean z) {
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final boolean shouldInterceptBackPressedEvent(Activity activity) {
                    return false;
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onPause(Activity activity) {
                    C19555611Wd c19555611Wd = (C19555611Wd) contextProviderFactoryCopy.provideInstance(C19555611Wd.class);
                    if (c19555611Wd != null) {
                        c19555611Wd.LIZ.LIZJ();
                    }
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onDestroy(Activity activity) {
                    C19555611Wd c19555611Wd = (C19555611Wd) contextProviderFactoryCopy.provideInstance(C19555611Wd.class);
                    if (c19555611Wd != null) {
                        C11UT c11ut = c19555611Wd.LIZ;
                        c11ut.LIZJ();
                        TTDownloader.inst(c11ut.LJ).removeDownloadCompletedListener(c11ut);
                        ((HashMap) c11ut.LIZIZ).clear();
                        ((HashMap) c11ut.LIZJ).clear();
                        ((HashMap) c11ut.LIZLLL).clear();
                    }
                    IBulletActivityWrapper iBulletActivityWrapper2 = (IBulletActivityWrapper) contextProviderFactoryCopy.provideInstance(IBulletActivityWrapper.class);
                    if (iBulletActivityWrapper2 != null) {
                        iBulletActivityWrapper2.LJ(this);
                    }
                }

                @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onResume(Activity activity) {
                    C19555611Wd c19555611Wd = (C19555611Wd) contextProviderFactoryCopy.provideInstance(C19555611Wd.class);
                    if (c19555611Wd != null) {
                        C11UT c11ut = c19555611Wd.LIZ;
                        for (Map.Entry entry : ((HashMap) c11ut.LIZIZ).entrySet()) {
                            if (entry != null && !TextUtils.isEmpty((CharSequence) entry.getKey()) && entry.getValue() != null) {
                                TTDownloader.inst(activity).bind(activity, c11ut.LJFF, (DownloadStatusChangeListener) ((HashMap) c11ut.LIZJ).get(entry.getKey()), (DownloadModel) entry.getValue());
                            }
                        }
                    }
                }
            });
        }
        List<IBridgeMethod> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.plus((Collection<? extends BaseBridgeMethod>) CollectionsKt___CollectionsKt.plus((Collection<? extends BaseBridgeMethod>) CollectionsKt___CollectionsKt.plus((Collection<? extends BaseBridgeMethod>) CollectionsKt___CollectionsKt.plus((Collection<? extends BaseBridgeMethod>) CollectionsKt___CollectionsKt.plus((Collection<? extends BaseBridgeMethod>) CollectionsKt___CollectionsKt.plus((Collection<? extends C1514870pPm>) CollectionsKt___CollectionsKt.plus((Collection) listPlus, (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new BaseBridgeMethod[]{new BaseBridgeMethod(contextProviderFactoryCopy) { // from class: X.0pRJ
            public final String a = "get_downloading_task";
            public IBridgeMethod.Access b = IBridgeMethod.Access.PRIVATE;

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                this.b = access;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) throws JSONException {
                List<DownloadModel> downloadingTask;
                C19555611Wd c19555611Wd = (C19555611Wd) getContextProviderFactory().provideInstance(C19555611Wd.class);
                if (c19555611Wd != null) {
                    C11UT c11ut = c19555611Wd.LIZ;
                    if (c11ut.LIZ != null) {
                        C1515850pRM c1515850pRM = C1515850pRM.LIZ;
                        Context context2 = c11ut.LJ;
                        c1515850pRM.getClass();
                        if (context2 == null) {
                            downloadingTask = new ArrayList<>();
                        } else {
                            TTDownloader tTDownloaderInst = TTDownloader.inst(context2);
                            Intrinsics.checkExpressionValueIsNotNull(tTDownloaderInst, "TTDownloader.inst(context)");
                            downloadingTask = tTDownloaderInst.getDownloadingTask();
                        }
                        try {
                            JSONArray jSONArrayLIZIZ = c11ut.LIZIZ(downloadingTask);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("task_list", jSONArrayLIZIZ);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("message", "success");
                            jSONObject3.put("method", "get_downloading_task");
                            jSONObject3.put("data", jSONObject2);
                            c11ut.LIZ.LIZ(jSONObject3);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.add3", "gdow7ta", "java/lang/Exception", ProfileManager.VERSION);
                            e.getStackTrace();
                        }
                    }
                    iReturn.onSuccess(new JSONObject());
                    return;
                }
                iReturn.onFailed(-1, "jsdownload manager missing");
            }
        }, new BaseBridgeMethod(contextProviderFactoryCopy) { // from class: X.0pRI
            public final String a = "get_download_pause_task";
            public IBridgeMethod.Access b = IBridgeMethod.Access.PRIVATE;

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                this.b = access;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) throws JSONException {
                List<DownloadModel> downloadPauseTask;
                C19555611Wd c19555611Wd = (C19555611Wd) getContextProviderFactory().provideInstance(C19555611Wd.class);
                if (c19555611Wd != null) {
                    C11UT c11ut = c19555611Wd.LIZ;
                    if (c11ut.LIZ != null) {
                        C1515850pRM c1515850pRM = C1515850pRM.LIZ;
                        Context context2 = c11ut.LJ;
                        c1515850pRM.getClass();
                        if (context2 == null) {
                            downloadPauseTask = new ArrayList<>();
                        } else {
                            TTDownloader tTDownloaderInst = TTDownloader.inst(context2);
                            Intrinsics.checkExpressionValueIsNotNull(tTDownloaderInst, "TTDownloader.inst(context)");
                            downloadPauseTask = tTDownloaderInst.getDownloadPauseTask();
                        }
                        try {
                            JSONArray jSONArrayLIZIZ = c11ut.LIZIZ(downloadPauseTask);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("task_list", jSONArrayLIZIZ);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("message", "success");
                            jSONObject3.put("method", "get_download_pause_task");
                            jSONObject3.put("data", jSONObject2);
                            c11ut.LIZ.LIZ(jSONObject3);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.add3", "gdowpauta", "java/lang/Exception", ProfileManager.VERSION);
                            e.getStackTrace();
                        }
                    }
                    iReturn.onSuccess(new JSONObject());
                    return;
                }
                iReturn.onFailed(-1, "jsdownload manager missing");
            }
        }, new BaseBridgeMethod(contextProviderFactoryCopy) { // from class: X.0pRH
            public final String a = "get_install_status";
            public IBridgeMethod.Access b = IBridgeMethod.Access.PRIVATE;

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                this.b = access;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) {
                C19555611Wd c19555611Wd = (C19555611Wd) getContextProviderFactory().provideInstance(C19555611Wd.class);
                if (c19555611Wd != null) {
                    if (jSONObject != null && jSONObject.length() != 0) {
                        final JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("task_list");
                        C11UT c11ut = c19555611Wd.LIZ;
                        c11ut.getClass();
                        if (jSONArrayOptJSONArray != null) {
                            C1515850pRM c1515850pRM = C1515850pRM.LIZ;
                            Context context2 = c11ut.LJ;
                            final C1515840pRL c1515840pRL = new C1515840pRL(c11ut, jSONArrayOptJSONArray);
                            c1515850pRM.getClass();
                            try {
                                final ArrayList arrayList4 = new ArrayList();
                                int length = jSONArrayOptJSONArray.length();
                                for (int i = 0; i < length; i++) {
                                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                                    DownloadInstallInfo downloadInstallInfo = new DownloadInstallInfo();
                                    downloadInstallInfo.setAppPackageName(jSONObject2.optString("pkg_name"));
                                    downloadInstallInfo.setVersionName(jSONObject2.optString("version_name"));
                                    arrayList4.add(downloadInstallInfo);
                                }
                                TTDownloader.inst(context2).getDownloadInstallStatus(arrayList4, new DownloadInstallHelper.DownloadInstallCallback() { // from class: X.0pRK
                                    @Override // com.ss.android.downloadlib.addownload.manager.DownloadInstallHelper.DownloadInstallCallback
                                    public final void onInstallQueryComplete(List<? extends DownloadInstallInfo> list) throws JSONException {
                                        if (!CollectionUtils.isEmpty(list) && list.size() == arrayList4.size()) {
                                            try {
                                                int length2 = jSONArrayOptJSONArray.length();
                                                for (int i2 = 0; i2 < length2; i2++) {
                                                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                                                    int installStatus = list.get(i2).getInstallStatus();
                                                    String str = "";
                                                    if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_DEFAULT) {
                                                        str = "default";
                                                    } else if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_NORMAL) {
                                                        str = LiveAudienceAvatarConfig.DEFAULT;
                                                    } else if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_UPGRADE) {
                                                        str = "upgrade";
                                                    }
                                                    jSONObject3.put("install_status", str);
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.RifleAppDownloadBridgeUtils$getInstallStatus$1", "onInstallQueryComplete", "java/lang/Exception", ProfileManager.VERSION);
                                                e.getStackTrace();
                                            }
                                            C1515840pRL c1515840pRL2 = (C1515840pRL) c1515840pRL;
                                            C11UT c11ut2 = c1515840pRL2.LIZ;
                                            JSONArray jSONArray = c1515840pRL2.LIZIZ;
                                            if (c11ut2.LIZ != null) {
                                                try {
                                                    JSONObject jSONObject4 = new JSONObject();
                                                    jSONObject4.put("task_list", jSONArray);
                                                    JSONObject jSONObject5 = new JSONObject();
                                                    jSONObject5.put("message", "success");
                                                    jSONObject5.put("method", "get_install_status");
                                                    jSONObject5.put("data", jSONObject4);
                                                    c11ut2.LIZ.LIZ(jSONObject5);
                                                } catch (JSONException e2) {
                                                    CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.ini2.ad.do.ha.add3", "lam2dowins2sta16", "org/json/JSONException", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                                }
                                            }
                                        }
                                    }
                                });
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.RifleAppDownloadBridgeUtils", "gins2sta", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                    iReturn.onSuccess(new JSONObject());
                    return;
                }
                iReturn.onFailed(-1, "jsdownload manager missing");
            }
        }, new BaseBridgeMethod(contextProviderFactoryCopy) { // from class: X.0pRW
            public final String a = "subscribe_app_ad";
            public IBridgeMethod.Access b = IBridgeMethod.Access.PRIVATE;

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                this.b = access;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) throws JSONException {
                long jLongValue;
                NativeDownloadModel nativeDownloadModel;
                C1548480qHz c1548480qHz;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("is_landing_page_ad", 0) == 1) {
                    IBulletContainer iBulletContainer = getIBulletContainer();
                    String strLJFF = null;
                    if (iBulletContainer != null) {
                        c1548480qHz = (C1548480qHz) iBulletContainer.extraSchemaModelOfType(C1548480qHz.class);
                    } else {
                        c1548480qHz = null;
                    }
                    C1513820pO5.LIZ(getContextProviderFactory(), getIBulletContainer(), c1548480qHz);
                    if (c1548480qHz != null) {
                        strLJFF = c1548480qHz.LJFF();
                    }
                    C1514010pOO.LIZ("id", strLJFF, jSONObjectOptJSONObject);
                }
                C19555611Wd c19555611Wd = (C19555611Wd) getContextProviderFactory().provideInstance(C19555611Wd.class);
                if (c19555611Wd != null) {
                    Context context2 = getContext();
                    if (context2 != null) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
                        C19555711We c19555711WeLIZ = C1545550qDG.LIZ(c19555611Wd.LIZJ);
                        c19555711WeLIZ.LIZLLL(jSONObjectOptJSONObject2);
                        AdDownloadModel adDownloadModelLIZIZ = c19555711WeLIZ.LIZIZ();
                        adDownloadModelLIZIZ.setSdkMonitorScene("ad_js_method");
                        C11UT c11ut = c19555611Wd.LIZ;
                        if (c11ut.LIZ != null) {
                            if (c19555711WeLIZ.LJJ) {
                                try {
                                    jLongValue = Long.valueOf(c19555711WeLIZ.LIZIZ).longValue();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.add3", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                    jLongValue = -1;
                                }
                                if (TTDownloader.inst(c11ut.LJ).getAdWebViewDownloadManager().isDownloadInfoExisted(jLongValue) && (nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(jLongValue)) != null) {
                                    AdDownloadModel adDownloadModelGenerateDownloadModel = nativeDownloadModel.generateDownloadModel();
                                    C11Q7 c11q7 = new C11Q7(c11ut, adDownloadModelGenerateDownloadModel, jSONObjectOptJSONObject2);
                                    TTDownloader.inst(c11ut.LJ).getAdWebViewDownloadManager().bind(context2, jLongValue, c19555711WeLIZ.LJ(), c11q7, c11ut.LJFF);
                                    ((HashMap) c11ut.LIZIZ).put(adDownloadModelGenerateDownloadModel.getDownloadUrl(), adDownloadModelGenerateDownloadModel);
                                    ((HashMap) c11ut.LIZJ).put(adDownloadModelGenerateDownloadModel.getDownloadUrl(), c11q7);
                                    ((HashMap) c11ut.LIZLLL).put(adDownloadModelGenerateDownloadModel.getDownloadUrl(), jSONObjectOptJSONObject2);
                                }
                            } else {
                                C11Q7 c11q72 = new C11Q7(c11ut, adDownloadModelLIZIZ, jSONObjectOptJSONObject2);
                                TTDownloader.inst(c11ut.LJ).bind(context2, c11ut.LJFF, c11q72, adDownloadModelLIZIZ);
                                ((HashMap) c11ut.LIZIZ).put(adDownloadModelLIZIZ.getDownloadUrl(), adDownloadModelLIZIZ);
                                ((HashMap) c11ut.LIZJ).put(adDownloadModelLIZIZ.getDownloadUrl(), c11q72);
                                ((HashMap) c11ut.LIZLLL).put(adDownloadModelLIZIZ.getDownloadUrl(), jSONObjectOptJSONObject2);
                            }
                        }
                        InterfaceC1515940pRV interfaceC1515940pRV = c19555611Wd.LIZLLL;
                        if (interfaceC1515940pRV != null) {
                            interfaceC1515940pRV.LIZIZ(c19555711WeLIZ.LIZIZ);
                        }
                    }
                    iReturn.onSuccess(new JSONObject());
                    return;
                }
                iReturn.onFailed(-1, "jsdownload manager missing");
            }
        }, new BaseBridgeMethod(contextProviderFactoryCopy) { // from class: X.0pRU
            public final String a = "unsubscribe_app_ad";
            public IBridgeMethod.Access b = IBridgeMethod.Access.PRIVATE;

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                this.b = access;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) throws JSONException {
                C19555611Wd c19555611Wd = (C19555611Wd) getContextProviderFactory().provideInstance(C19555611Wd.class);
                if (c19555611Wd != null) {
                    if (jSONObject != null) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        C19555711We c19555711WeLIZ = C1545550qDG.LIZ(c19555611Wd.LIZJ);
                        c19555711WeLIZ.LIZLLL(jSONObjectOptJSONObject);
                        AdDownloadModel adDownloadModelLIZIZ = c19555711WeLIZ.LIZIZ();
                        C11UT c11ut = c19555611Wd.LIZ;
                        if (c11ut.LIZ != null && adDownloadModelLIZIZ != null) {
                            ((HashMap) c11ut.LIZIZ).remove(adDownloadModelLIZIZ.getDownloadUrl());
                            TTDownloader.inst(c11ut.LJ).unbind(adDownloadModelLIZIZ.getDownloadUrl(), c11ut.LJFF);
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("message", "success");
                                jSONObject2.put("status", "unsubscribed");
                                jSONObject2.put("appad", jSONObjectOptJSONObject);
                                InterfaceC1515860pRN interfaceC1515860pRN = c11ut.LIZ;
                                if (interfaceC1515860pRN != null) {
                                    interfaceC1515860pRN.LIZ(jSONObject2);
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.add3", "unsub1", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        InterfaceC1515940pRV interfaceC1515940pRV = c19555611Wd.LIZLLL;
                        if (interfaceC1515940pRV != null) {
                            interfaceC1515940pRV.LIZ(c19555711WeLIZ.LIZIZ);
                        }
                    }
                    iReturn.onSuccess(new JSONObject());
                    return;
                }
                iReturn.onFailed(-1, "jsdownload manager missing");
            }
        }, new BaseBridgeMethod(contextProviderFactoryCopy) { // from class: X.0pON
            public final String a = "download_app_ad";
            public IBridgeMethod.Access b = IBridgeMethod.Access.PRIVATE;

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                this.b = access;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) throws JSONException {
                C1548480qHz c1548480qHz;
                String strLJFF;
                String strLJIILIIL;
                String strLJIIIIZZ;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("is_landing_page_ad", 0) == 1) {
                    IBulletContainer iBulletContainer = getIBulletContainer();
                    String strLJIILL = null;
                    if (iBulletContainer != null) {
                        c1548480qHz = (C1548480qHz) iBulletContainer.extraSchemaModelOfType(C1548480qHz.class);
                    } else {
                        c1548480qHz = null;
                    }
                    C1513820pO5.LIZ(getContextProviderFactory(), getIBulletContainer(), c1548480qHz);
                    if (c1548480qHz != null) {
                        strLJFF = c1548480qHz.LJFF();
                    } else {
                        strLJFF = null;
                    }
                    C1514010pOO.LIZ("id", strLJFF, jSONObjectOptJSONObject);
                    if (c1548480qHz != null) {
                        strLJIILIIL = c1548480qHz.LJIILIIL();
                    } else {
                        strLJIILIIL = null;
                    }
                    C1514010pOO.LIZ("log_extra", strLJIILIIL, jSONObjectOptJSONObject);
                    if (c1548480qHz != null) {
                        strLJIIIIZZ = c1548480qHz.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ = null;
                    }
                    C1514010pOO.LIZ("name", strLJIIIIZZ, jSONObjectOptJSONObject);
                    if (c1548480qHz != null) {
                        strLJIILL = c1548480qHz.LJIILL();
                    }
                    C1514010pOO.LIZ("quick_app_url", strLJIILL, jSONObjectOptJSONObject);
                }
                C19555611Wd c19555611Wd = (C19555611Wd) getContextProviderFactory().provideInstance(C19555611Wd.class);
                if (c19555611Wd != null) {
                    try {
                        c19555611Wd.LIZ(getContext(), jSONObject);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.ad.do.br.met.dow48", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    iReturn.onSuccess(new JSONObject());
                    return;
                }
                iReturn.onFailed(-1, "jsdownload manager missing");
            }
        }, new BaseBridgeMethod(contextProviderFactoryCopy) { // from class: X.0pRT
            public final String a = "cancel_download_app_ad";
            public IBridgeMethod.Access b = IBridgeMethod.Access.PRIVATE;

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                this.b = access;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) throws JSONException {
                C19555611Wd c19555611Wd = (C19555611Wd) getContextProviderFactory().provideInstance(C19555611Wd.class);
                if (c19555611Wd != null) {
                    if (jSONObject != null && c19555611Wd.LIZIZ != null) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        C19555711We c19555711WeLIZ = C1545550qDG.LIZ(c19555611Wd.LIZJ);
                        c19555711WeLIZ.LIZLLL(jSONObjectOptJSONObject);
                        AdDownloadModel adDownloadModelLIZIZ = c19555711WeLIZ.LIZIZ();
                        C11UT c11ut = c19555611Wd.LIZ;
                        c11ut.getClass();
                        if (adDownloadModelLIZIZ != null && jSONObjectOptJSONObject != null) {
                            TTDownloader.inst(c11ut.LJ).cancel(adDownloadModelLIZIZ.getDownloadUrl());
                            ((HashMap) c11ut.LIZLLL).put(adDownloadModelLIZIZ.getDownloadUrl(), jSONObjectOptJSONObject);
                        }
                    }
                    iReturn.onSuccess(new JSONObject());
                    return;
                }
                iReturn.onFailed(-1, "jsdownload manager missing");
            }
        }, new BaseBridgeMethod(contextProviderFactoryCopy) { // from class: X.0pO9
            public final String a = "isAppInstall";
            public IBridgeMethod.Access b = IBridgeMethod.Access.PRIVATE;

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                this.b = access;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) {
                Application application;
                Context applicationContext;
                String strOptString = jSONObject.optString("packageName");
                IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                if (iHostContextDepend != null && (application = iHostContextDepend.getApplication()) != null && (applicationContext = application.getApplicationContext()) != null) {
                    try {
                        if (!StringUtils.isEmpty(strOptString)) {
                            PackageManager packageManager = applicationContext.getPackageManager();
                            if (strOptString == null) {
                                try {
                                    Intrinsics.throwNpe();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.br.IsAppInstallMethod$Companion", "isappins2", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, strOptString, 16384) != null) {
                                iReturn.onSuccess(new JSONObject());
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.ini2.ad.do.br.IsAppInstallMethod$Companion", "isappins2", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    iReturn.onFailed(-1, strOptString);
                    return;
                }
                iReturn.onFailed(-1, strOptString);
            }
        }})), new C1514870pPm(contextProviderFactory)), new BaseBridgeMethod(contextProviderFactory) { // from class: X.0pO0
            public final String a = "sendAdLog";

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) {
                try {
                    String strOptString = jSONObject.optString("tag");
                    String strOptString2 = jSONObject.optString("label");
                    String strOptString3 = jSONObject.optString("refer");
                    String strOptString4 = jSONObject.optString("category");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extParam");
                    if (jSONObject.optBoolean("has_ad_info", false)) {
                        String strOptString5 = jSONObject.optString("creative_id");
                        String strOptString6 = jSONObject.optString("log_extra");
                        if (TextUtils.isEmpty(strOptString5)) {
                            iReturn.onFailed(-1, "empty creativeId");
                            return;
                        }
                        C1513790pO2 c1513790pO2 = new C1513790pO2();
                        c1513790pO2.LIZ = strOptString;
                        c1513790pO2.LIZJ = strOptString2;
                        c1513790pO2.LIZIZ = strOptString4;
                        if (!TextUtils.isEmpty(strOptString3)) {
                            c1513790pO2.LJ.put("refer", strOptString3);
                        }
                        c1513790pO2.LIZLLL = strOptString5;
                        c1513790pO2.LJ.put("log_extra", strOptString6);
                        if (jSONObjectOptJSONObject != null) {
                            c1513790pO2.LJ.put("ad_extra_data", jSONObjectOptJSONObject);
                        }
                        c1513790pO2.LIZ();
                        iReturn.onSuccess(null);
                        return;
                    }
                    iReturn.onFailed(-1, "empty tag or label");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.br.sen40", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    C0KZV.LIZIZ("SendAdLogMethod");
                    iReturn.onFailed(-1, "unknown error");
                }
            }
        }), new BaseBridgeMethod(contextProviderFactory) { // from class: X.0pMl
            public final String a = "sendThirdTrack";

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("track_url_list");
                String trackLabel = jSONObject.optString("track_label");
                String creativeId = jSONObject.optString("creative_id");
                String strOptString = jSONObject.optString("log_extra");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    if (!TextUtils.isEmpty(trackLabel) && !TextUtils.isEmpty(creativeId)) {
                        ArrayList arrayList4 = new ArrayList();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String strOptString2 = jSONArrayOptJSONArray.optString(i);
                            Intrinsics.checkExpressionValueIsNotNull(strOptString2, "trackUrlListArr.optString(i)");
                            arrayList4.add(strOptString2);
                        }
                        IAdThirdTrackerDepend iAdThirdTrackerDepend = C1544500qBZ.LJI;
                        if (iAdThirdTrackerDepend != null) {
                            Intrinsics.checkExpressionValueIsNotNull(trackLabel, "trackLabel");
                            Intrinsics.checkExpressionValueIsNotNull(creativeId, "creativeId");
                            iAdThirdTrackerDepend.track(trackLabel, arrayList4, StringsKt__StringNumberConversionsKt.toLongOrNull(creativeId), strOptString, null);
                        }
                        iReturn.onSuccess(null);
                        return;
                    }
                    iReturn.onFailed(-1, "empty trackLabel or creativeId");
                    return;
                }
                iReturn.onFailed(-1, "empty track_url_list");
            }
        }), new BaseBridgeMethod(contextProviderFactory) { // from class: X.0pNi
            public final String a = "openBrowser";

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) {
                C1548480qHz c1548480qHz;
                boolean z;
                IBulletContainer iBulletContainer = getIBulletContainer();
                if (iBulletContainer != null) {
                    c1548480qHz = (C1548480qHz) iBulletContainer.extraSchemaModelOfType(C1548480qHz.class);
                } else {
                    c1548480qHz = null;
                }
                C1513820pO5.LIZ(getContextProviderFactory(), getIBulletContainer(), c1548480qHz);
                Objects.toString(jSONObject);
                C0KZV.LIZ("OpenMethod");
                String strOptString = jSONObject.optString("url");
                if (strOptString != null && strOptString.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    iReturn.onFailed(-1, "empty url");
                    return;
                }
                Context context2 = (Context) getContextProviderFactory().provideInstance(Context.class);
                if (context2 != null) {
                    try {
                        if (C1557860qX7.LIZJ(context2, strOptString, c1548480qHz)) {
                            iReturn.onSuccess(null);
                            return;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.br.ado4", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
                iReturn.onFailed(-1, "can not handle url");
            }
        }), new BaseBridgeMethod(contextProviderFactory) { // from class: X.0pHf
            public final String a = "getWebViewInfo";

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) throws JSONException {
                int i;
                int i2;
                JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                int i3 = 0;
                if (getContextProviderFactory().provideInstance(PreRenderStatus.class) == PreRenderStatus.PRE_RENDER) {
                    i = 2;
                } else {
                    i = 0;
                }
                PoolResult poolResult = (PoolResult) getContextProviderFactory().provideInstance(PoolResult.class);
                if (poolResult != null && ((i2 = C1532910pss.LIZ[poolResult.ordinal()]) == 1 || i2 == 2)) {
                    i3 = 1;
                }
                jSONObject2.putOpt("appearanceState", Integer.valueOf(i));
                jSONObject2.putOpt("preloadType", Integer.valueOf(i3));
                iReturn.onRawSuccess(jSONObject2);
            }
        }), new BaseBridgeMethod(contextProviderFactory) { // from class: X.0pPZ
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "reportAd";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            public final Activity LIZIZ(Context context2) {
                if (context2 == null) {
                    return null;
                }
                if (context2 instanceof Activity) {
                    return (Activity) context2;
                }
                if (!(context2 instanceof ContextWrapper)) {
                    return null;
                }
                return LIZIZ(((ContextWrapper) context2).getBaseContext());
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject jSONObject, BaseBridgeMethod.IReturn iReturn) {
                String strLIZJ;
                InterfaceC1514750pPa interfaceC1514750pPa;
                C1544560qBf c1544560qBf;
                IBulletContainer iBulletContainer = getIBulletContainer();
                if (iBulletContainer != null && (c1544560qBf = (C1544560qBf) iBulletContainer.extraSchemaModelOfType(C1544560qBf.class)) != null) {
                    strLIZJ = c1544560qBf.LIZJ();
                } else {
                    strLIZJ = null;
                }
                Activity activityLIZIZ = LIZIZ(getContext());
                if (activityLIZIZ != null && (interfaceC1514750pPa = C1256270igg.LIZJ.LIZIZ().LIZIZ) != null) {
                    ((C1555190qSo) interfaceC1514750pPa).LIZ(activityLIZIZ, strLIZJ, getContextProviderFactory());
                }
            }
        }));
        CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList, (Function1) new ALambdaS910S0100000_26((Set) linkedHashSet, 4));
        return mutableList;
    }
}
