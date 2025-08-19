package com.bytedance.android.sif.initializer.global;

import X.AbstractC1506610pCS;
import X.C0KXG;
import X.C1146300fpJ;
import X.C11WW;
import X.C12VC;
import X.C1500870p3C;
import X.C1500890p3E;
import X.C1502460p5l;
import X.C1512560pM3;
import X.C1512580pM5;
import X.C1513100pMv;
import X.C1513190pN4;
import X.C1513330pNI;
import X.C1514300pOr;
import X.C1514330pOu;
import X.C1542390q8A;
import X.C1542440q8F;
import X.C19567211aF;
import X.C21545219Dj;
import X.C521630KRa;
import X.C521900KSb;
import X.C521940KSf;
import X.C522030KSo;
import X.C523230KXe;
import X.C523810KZk;
import X.InterfaceC1500900p3F;
import X.InterfaceC1506300pBx;
import X.InterfaceC1506620pCT;
import X.InterfaceC1512590pM6;
import X.InterfaceC1512600pM7;
import X.InterfaceC1541850q7I;
import X.InterfaceC1542160q7n;
import Y.ARunnableS40S1200000_31;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.bridges.event.BridgeEventCenter;
import com.bytedance.android.ad.bridges.event.EventType;
import com.bytedance.android.ad.bridges.log.SifLog;
import com.bytedance.android.ad.bridges.utils.SifAdExecutors;
import com.bytedance.android.ad.data.base.model.applink.AdAppLinkEventConfig;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.miniapp.IAdMiniAppDepend;
import com.bytedance.android.ad.sdk.api.test.IAdLocalTestDepend;
import com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend;
import com.bytedance.android.ad.sdk.api.user.IAdUserDepend;
import com.bytedance.android.ad.sdk.model.UserInfo;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.android.base.runtime.depend.IAdThirdTrackerDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.base.runtime.depend.IUserDepend;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.container.IBulletActivityDelegate;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.api.IPlatformDataProcessor;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostMediaDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.base.utils.StatusBarUtils;
import com.bytedance.ies.xbridge.event.bridge.XSubscribeEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XUnsubscribeEventMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.network.bridge.XRequestMethod;
import com.bytedance.ies.xbridge.platform.bullet.utils.XBridgeBulletStarter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.manager.DownloadInstallHelper;
import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.OrderItem;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.change.DdlTimeType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SifBridgeService extends BaseBridgeService {
    public XContextProviderFactory a = new XContextProviderFactory();
    public List<IPlatformDataProcessor> b = new ArrayList();

    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
    public final boolean useWebXBridge3() {
        Boolean boolValueOf;
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null) {
            boolValueOf = Boolean.valueOf(c1542440q8F.LJJIIJZLJL());
        } else {
            boolValueOf = null;
        }
        return C0KXG.LIZ(boolValueOf);
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
    public final boolean useXBridge3() {
        Boolean boolValueOf;
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null) {
            boolValueOf = Boolean.valueOf(c1542440q8F.LJJIIJZLJL());
        } else {
            boolValueOf = null;
        }
        return C0KXG.LIZ(boolValueOf);
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
    public final List<IGenericBridgeMethod> createIDLBridges(ContextProviderFactory providerFactory) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return CollectionsKt___CollectionsKt.plus((Collection) super.createIDLBridges(providerFactory), (Iterable) XBridgeBulletStarter.registerXBridgeIDLModuleBridge(this.a, providerFactory, this.b, "sif_x_bridge"));
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
    public final List<IDLXBridgeMethod> createStatefulBridges(ContextProviderFactory providerFactory) throws IllegalAccessException, InstantiationException {
        List<IBridgeMethod> arrayList;
        Collection<Class<? extends XBridgeMethod>> collectionValues;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(LJJLIIIJLLLLLLLZ(providerFactory, CollectionsKt__CollectionsKt.emptyList()));
        arrayList2.add(new C1513100pMv(providerFactory));
        InterfaceC1512590pM6 interfaceC1512590pM6 = (InterfaceC1512590pM6) providerFactory.provideInstance(InterfaceC1512590pM6.class);
        if (interfaceC1512590pM6 == null || (arrayList = interfaceC1512590pM6.createBridges(providerFactory)) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList2.addAll(arrayList);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(IDLBridgeTransformer.INSTANCE.bulletBridge2IDLXBridgeMethod((IBridgeMethod) it.next()));
        }
        ArrayList arrayList4 = new ArrayList();
        Map<String, Class<? extends XBridgeMethod>> methodList = XBridge.INSTANCE.getMethodList(XBridgePlatformType.ALL, "sif_x_bridge");
        if (methodList != null && (collectionValues = methodList.values()) != null) {
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
            Iterator<T> it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                Class cls = (Class) it2.next();
                IDLBridgeTransformer iDLBridgeTransformer = IDLBridgeTransformer.INSTANCE;
                Object objNewInstance = cls.newInstance();
                XBridgeMethod xBridgeMethod = (XBridgeMethod) objNewInstance;
                xBridgeMethod.setProviderFactory(this.a);
                Intrinsics.checkNotNullExpressionValue(objNewInstance, "it.newInstance().apply {…actory(contextProvider) }");
                arrayList5.add(Boolean.valueOf(arrayList4.add(iDLBridgeTransformer.originXBridge2Xbridge3(xBridgeMethod))));
            }
        }
        return CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList4);
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
    public final List<IBridgeMethod> createBridges(final ContextProviderFactory providerFactory) {
        List listListOf;
        List arrayList;
        List arrayList2;
        List<IBridgeMethod> listCreateBridges;
        List<IBridgeMethod> listCreateBridges2;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506610pCS[]{new C1512560pM3(providerFactory), new AbstractC1506610pCS(providerFactory) { // from class: X.0q7Y
            public final String a;
            public IBridgeMethod.Access b;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                Intrinsics.checkNotNullParameter(access, "<set-?>");
                this.b = access;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "appInfo";
                this.b = IBridgeMethod.Access.PRIVATE;
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                String skinType;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                HashMap map = new HashMap();
                IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                if (iHostContextDepend != null) {
                    map.put("appVersion", iHostContextDepend.getVersionName());
                    map.put("device_id", iHostContextDepend.getDeviceId());
                    String networkAccessType = NetworkUtils.getNetworkAccessType(iHostContextDepend.getApplicationContext());
                    Intrinsics.checkNotNullExpressionValue(networkAccessType, "getNetworkAccessType(it.getApplicationContext())");
                    map.put("netType", networkAccessType);
                    map.put("appName", iHostContextDepend.getAppName());
                    map.put("aid", String.valueOf(iHostContextDepend.getAppId()));
                    map.put(DdlTimeType.versionCode, String.valueOf(iHostContextDepend.getVersionCode()));
                    map.put("channel", iHostContextDepend.getChannel());
                    String RELEASE = Build.VERSION.RELEASE;
                    Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                    map.put("os_version", RELEASE);
                    map.put("device_platform", "android");
                    map.put("ironManSupported", String.valueOf(iHostContextDepend.isMiniAppEnable()));
                    map.put("prefetch_enable", ProfileManager.VERSION);
                    String MODEL = Build.MODEL;
                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                    map.put("device_type", MODEL);
                }
                IUserDepend iUserDepend = C1544500qBZ.LJIIJ;
                if (iUserDepend != null) {
                    String userId = iUserDepend.getUserId();
                    String str = "";
                    if (userId == null) {
                        userId = "";
                    }
                    map.put("user_id", userId);
                    String secUid = iUserDepend.getSecUid();
                    if (secUid != null) {
                        str = secUid;
                    }
                    map.put("sec_user_id", str);
                }
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend2 != null && iHostContextDepend2.isDebuggable()) {
                    jSONObject.put("useBOE", iHostContextDepend2.isBoeEnable());
                    jSONObject.put("boeChannel", iHostContextDepend2.getBoeChannel());
                    jSONObject.put("usePPE", iHostContextDepend2.isPPEEnable());
                    jSONObject.put("ppeChannel", iHostContextDepend2.getPPEChannel());
                }
                jSONObject.put("code", 1);
                IHostContextDepend iHostContextDepend3 = C1544500qBZ.LIZLLL;
                String skinName = null;
                if (iHostContextDepend3 != null) {
                    skinType = iHostContextDepend3.getSkinType();
                } else {
                    skinType = null;
                }
                jSONObject.put("app_skin", skinType);
                IHostContextDepend iHostContextDepend4 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend4 != null) {
                    skinName = iHostContextDepend4.getSkinName();
                }
                jSONObject.put("appTheme", skinName);
                Context context = getContext();
                if (context != null) {
                    jSONObject.put("statusBarHeight", StatusBarUtils.INSTANCE.getStatusBarHeight(context));
                }
                ((C1506630pCU) iReturn).onRawSuccess(jSONObject);
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0q8Y
            public final String a;
            public IBridgeMethod.Access b;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                Intrinsics.checkNotNullParameter(access, "<set-?>");
                this.b = access;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "getAppInfo";
                this.b = IBridgeMethod.Access.PRIVATE;
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                String skinType;
                UserInfo currentUserInfo;
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                HashMap map = new HashMap();
                String skinName = null;
                String str = "";
                if (iAppContextDepend != null) {
                    String versionName = iAppContextDepend.getVersionName();
                    if (versionName == null) {
                        versionName = "";
                    }
                    map.put("appVersion", versionName);
                    String deviceId = iAppContextDepend.getDeviceId();
                    if (deviceId == null) {
                        deviceId = "";
                    }
                    map.put("device_id", deviceId);
                    String networkAccessType = NetworkUtils.getNetworkAccessType(iAppContextDepend.getApplicationContext());
                    Intrinsics.checkNotNullExpressionValue(networkAccessType, "getNetworkAccessType(it.applicationContext)");
                    map.put("netType", networkAccessType);
                    String appName = iAppContextDepend.getAppName();
                    if (appName == null) {
                        appName = "";
                    }
                    map.put("appName", appName);
                    String appId = iAppContextDepend.getAppId();
                    if (appId == null) {
                        appId = "";
                    }
                    map.put("aid", appId);
                    String versionCode = iAppContextDepend.getVersionCode();
                    if (versionCode == null) {
                        versionCode = "";
                    }
                    map.put(DdlTimeType.versionCode, versionCode);
                    String channel = iAppContextDepend.getChannel();
                    if (channel == null) {
                        channel = "";
                    }
                    map.put("channel", channel);
                    String RELEASE = Build.VERSION.RELEASE;
                    Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                    map.put("os_version", RELEASE);
                    map.put("device_platform", "android");
                    IAdMiniAppDepend iAdMiniAppDepend = (IAdMiniAppDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdMiniAppDepend.class));
                    if (iAdMiniAppDepend != null) {
                        boolValueOf = Boolean.valueOf(iAdMiniAppDepend.isEnable());
                    } else {
                        boolValueOf = null;
                    }
                    map.put("ironManSupported", String.valueOf(boolValueOf));
                    map.put("prefetch_enable", ProfileManager.VERSION);
                    String MODEL = Build.MODEL;
                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                    map.put("device_type", MODEL);
                }
                IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                if (iAdUserDepend != null && (currentUserInfo = iAdUserDepend.getCurrentUserInfo()) != null) {
                    String str2 = currentUserInfo.LIZ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    map.put("user_id", str2);
                    String str3 = currentUserInfo.LIZIZ;
                    if (str3 != null) {
                        str = str3;
                    }
                    map.put("sec_user_id", str);
                }
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                IAdLocalTestDepend iAdLocalTestDepend = (IAdLocalTestDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdLocalTestDepend.class));
                if (iAdLocalTestDepend != null && iAppContextDepend != null && iAppContextDepend.isDebug()) {
                    jSONObject.put("useBOE", iAdLocalTestDepend.isBOEEnable());
                    jSONObject.put("boeChannel", iAdLocalTestDepend.LIZ());
                    jSONObject.put("usePPE", iAdLocalTestDepend.isPPEEnable());
                    jSONObject.put("ppeChannel", iAdLocalTestDepend.getPPEChannel());
                }
                jSONObject.put("code", 1);
                IAdHostUIDepend iAdHostUIDepend = (IAdHostUIDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostUIDepend.class));
                if (iAdHostUIDepend != null) {
                    skinType = iAdHostUIDepend.getSkinType();
                } else {
                    skinType = null;
                }
                jSONObject.put("app_skin", skinType);
                IAdHostUIDepend iAdHostUIDepend2 = (IAdHostUIDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdHostUIDepend.class));
                if (iAdHostUIDepend2 != null) {
                    skinName = iAdHostUIDepend2.getSkinName();
                }
                jSONObject.put("appTheme", skinName);
                Context context = getContext();
                if (context != null) {
                    jSONObject.put("statusBarHeight", StatusBarUtils.INSTANCE.getStatusBarHeight(context));
                }
                ((C1506630pCU) iReturn).onRawSuccess(jSONObject);
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0q8g
            public final String a;
            public IBridgeMethod.Access b;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                Intrinsics.checkNotNullParameter(access, "<set-?>");
                this.b = access;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "userInfo";
                this.b = IBridgeMethod.Access.PUBLIC;
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                IUserDepend iUserDepend = C1544500qBZ.LJIIJ;
                if (iUserDepend != null) {
                    String userId = iUserDepend.getUserId();
                    String str = "";
                    if (userId == null) {
                        userId = "";
                    }
                    jSONObject.put("userID", userId);
                    String secUid = iUserDepend.getSecUid();
                    if (secUid == null) {
                        secUid = "";
                    }
                    jSONObject.put("secUserID", secUid);
                    String uniqueID = iUserDepend.getUniqueID();
                    if (uniqueID == null) {
                        uniqueID = "";
                    }
                    jSONObject.put("uniqueID", uniqueID);
                    String nickname = iUserDepend.getNickname();
                    if (nickname == null) {
                        nickname = "";
                    }
                    jSONObject.put("nickname", nickname);
                    String avatarURL = iUserDepend.getAvatarURL();
                    if (avatarURL != null) {
                        str = avatarURL;
                    }
                    jSONObject.put("avatarURL", str);
                    jSONObject.put("hasBoundPhone", iUserDepend.hasBoundPhone());
                    jSONObject.put("hasLoggedIn", iUserDepend.hasLogin());
                    jSONObject.put("is_login", iUserDepend.hasLogin());
                    ((C1506630pCU) iReturn).onSuccess(jSONObject);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                ((C1506630pCU) iReturn).onFailed(0, "userDepend depend is null");
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pMk
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "sendThirdTrack";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONArray jSONArrayOptJSONArray = params.optJSONArray("track_url_list");
                String trackLabel = params.optString("track_label");
                String creativeId = params.optString("creative_id");
                String strOptString = params.optString("log_extra");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    if (!TextUtils.isEmpty(trackLabel) && !TextUtils.isEmpty(creativeId)) {
                        ArrayList arrayList3 = new ArrayList();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String strOptString2 = jSONArrayOptJSONArray.optString(i);
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "trackUrlListArr.optString(i)");
                            arrayList3.add(strOptString2);
                        }
                        IAdThirdTrackerDepend iAdThirdTrackerDepend = C1544500qBZ.LJI;
                        if (iAdThirdTrackerDepend != null) {
                            Intrinsics.checkNotNullExpressionValue(trackLabel, "trackLabel");
                            Intrinsics.checkNotNullExpressionValue(creativeId, "creativeId");
                            iAdThirdTrackerDepend.track(trackLabel, arrayList3, StringsKt__StringNumberConversionsKt.toLongOrNull(creativeId), strOptString, null);
                        }
                        ((C1506630pCU) iReturn).onSuccess(null);
                        return;
                    }
                    ((C1506630pCU) iReturn).onFailed(-1, "empty trackLabel or creativeId");
                    return;
                }
                ((C1506630pCU) iReturn).onFailed(-1, "empty track_url_list");
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pHR
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "openAdLandPageLinks";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                C1548490qI0 c1548490qI0;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String url = params.optString("url");
                if (url != null && url.length() != 0) {
                    try {
                        Uri.parse(url);
                        IBulletContainer iBulletContainer = getIBulletContainer();
                        if (iBulletContainer != null) {
                            c1548490qI0 = (C1548490qI0) iBulletContainer.extraSchemaModelOfType(C1548490qI0.class);
                        } else {
                            c1548490qI0 = null;
                        }
                        if (getContextProviderFactory().provideInstance(Context.class) == null) {
                            return;
                        }
                        Intrinsics.checkNotNullExpressionValue(url, "url");
                        if (C1513130pMy.LIZ(c1548490qI0, url, "openAdLandPageLinks")) {
                            ((C1506630pCU) iReturn).onSuccess("");
                            return;
                        } else {
                            ((C1506630pCU) iReturn).onFailed(0, "open url failed");
                            return;
                        }
                    } catch (NullPointerException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.ut.SchemaUtilKt", "isValidSchema", "java/lang/NullPointerException", ProfileManager.VERSION);
                    }
                }
                ((C1506630pCU) iReturn).onFailed(-3, "invalid schema format");
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pMj
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "sendAdLog";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                try {
                    String strOptString = params.optString("tag");
                    String strOptString2 = params.optString("label");
                    JSONObject jSONObjectOptJSONObject = params.optJSONObject("extParam");
                    boolean zOptBoolean = params.optBoolean("has_ad_info", false);
                    String strOptString3 = params.optString("log_extra");
                    String strOptString4 = params.optString("category");
                    JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("ad_extra_data");
                    String refer = params.optString("refer");
                    if (zOptBoolean) {
                        String strOptString5 = params.optString("creative_id");
                        if (jSONObjectOptJSONObject != null) {
                            if (strOptString4 == null || strOptString4.length() == 0) {
                                strOptString4 = jSONObjectOptJSONObject.optString("category");
                            }
                            if (strOptString3 == null || strOptString3.length() == 0) {
                                strOptString3 = jSONObjectOptJSONObject.optString("log_extra");
                            }
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("ad_extra_data");
                            }
                            Intrinsics.checkNotNullExpressionValue(refer, "refer");
                            if (refer.length() == 0) {
                                refer = jSONObjectOptJSONObject.optString("refer");
                            }
                        }
                        if (TextUtils.isEmpty(strOptString5)) {
                            ((C1506630pCU) iReturn).onFailed(-1, "empty creativeId");
                            return;
                        }
                        C1513040pMp c1513040pMp = new C1513040pMp();
                        c1513040pMp.LIZ = strOptString;
                        c1513040pMp.LIZJ = strOptString2;
                        c1513040pMp.LIZIZ = strOptString4;
                        if (!TextUtils.isEmpty(refer)) {
                            c1513040pMp.LJ.put("refer", refer);
                        }
                        c1513040pMp.LIZLLL = strOptString5;
                        c1513040pMp.LJ.put("log_extra", strOptString3);
                        if (jSONObjectOptJSONObject2 != null) {
                            c1513040pMp.LJ.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2));
                        }
                        c1513040pMp.LIZ();
                        ((C1506630pCU) iReturn).onSuccess(null);
                        return;
                    }
                    ((C1506630pCU) iReturn).onFailed(-1, "empty tag or label");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.bri.br.met1.sen40", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    ((C1506630pCU) iReturn).onFailed(-1, "unknown error");
                }
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pMu
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "sendLog";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                long jLongValue;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("eventName");
                String strOptString2 = params.optString("labelName");
                long jOptLong = params.optLong("extValue");
                String strOptString3 = params.optString("value");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "params.optString(\"value\")");
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString3);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("extJson");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LIZ = strOptString;
                c1541980q7V.LIZIZ = strOptString2;
                c1541980q7V.LIZJ = jLongValue;
                c1541980q7V.LIZLLL = jOptLong;
                c1541980q7V.LIZJ(jSONObjectOptJSONObject);
                c1541980q7V.LJ();
                ((C1506630pCU) iReturn).onSuccess("");
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pMq
            public final String a;
            public IBridgeMethod.Access b;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                Intrinsics.checkNotNullParameter(access, "<set-?>");
                this.b = access;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "sendLogV3";
                this.b = IBridgeMethod.Access.PUBLIC;
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("eventName");
                Intrinsics.checkNotNullExpressionValue(strOptString, "params.optString(\"eventName\")");
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("params");
                if (strOptString.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ((C1506630pCU) iReturn).onFailed(-3, "invalid event");
                    return;
                }
                if (jSONObjectOptJSONObject == null) {
                    ((C1506630pCU) iReturn).onFailed(-3, "invalid params");
                    return;
                }
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = strOptString;
                c1541980q7V.LIZJ(jSONObjectOptJSONObject);
                c1541980q7V.LJFF(false);
                ((C1506630pCU) iReturn).onSuccess("");
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pMr
            public final String a;
            public IBridgeMethod.Access b;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                Intrinsics.checkNotNullParameter(access, "<set-?>");
                this.b = access;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "app.sendLogV3";
                this.b = IBridgeMethod.Access.PUBLIC;
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("eventName");
                Intrinsics.checkNotNullExpressionValue(strOptString, "params.optString(\"eventName\")");
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("params");
                if (strOptString.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ((C1506630pCU) iReturn).onFailed(-3, "invalid event");
                    return;
                }
                if (jSONObjectOptJSONObject == null) {
                    ((C1506630pCU) iReturn).onFailed(-3, "invalid params");
                    return;
                }
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = strOptString;
                c1541980q7V.LIZJ(jSONObjectOptJSONObject);
                c1541980q7V.LJFF(false);
                ((C1506630pCU) iReturn).onSuccess("");
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pCX
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "showToast";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Context context = getContext();
                String strOptString = params.optString("message");
                if (context != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ShowToastMethod_handle");
                    transmitHandler.post(new ARunnableS40S1200000_31(context, strOptString, (C1506630pCU) iReturn, 0));
                    return;
                }
                ((C1506630pCU) iReturn).onFailed(0, "");
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pCV
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "toast";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Context context = getContext();
                String strOptString = params.optString("message");
                if (context != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ToastMethod_handle");
                    transmitHandler.post(new ARunnableS40S1200000_31(context, strOptString, (C1506630pCU) iReturn, 1));
                    return;
                }
                ((C1506630pCU) iReturn).onFailed(0, "");
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pMx
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "broadcast";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                try {
                    Lazy<BridgeEventCenter> lazy = BridgeEventCenter.LIZIZ;
                    C1513140pMz.LIZ().LIZ(EventType.BROADCAST, new C1513180pN3(params, 2));
                    ((C1506630pCU) iReturn).onSuccess("");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.br.met1.BroadcastMethod", "h", "org/json/JSONException", ProfileManager.VERSION);
                    ((C1506630pCU) iReturn).onFailed(-1, e.getMessage());
                }
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.12V9
            public static final String e = C12V9.class.getSimpleName();
            public String a;
            public String b;
            public int c;
            public final String d;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.d = "launchWXMiniPro";
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0072 A[PHI: r5
              0x0072: PHI (r5v5 long) = (r5v0 long), (r5v0 long), (r5v7 long) binds: [B:7:0x0046, B:9:0x0050, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00a7  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00d8  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00ea  */
            @Override // X.AbstractC1506610pCS
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(org.json.JSONObject r12, X.InterfaceC1506690pCa r13) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 281
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C12V9.LIZIZ(org.json.JSONObject, X.0pCa):void");
            }
        }, new C1513100pMv(providerFactory), new AbstractC1506610pCS(providerFactory) { // from class: X.0pRd
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "fetch";
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                long jCurrentTimeMillis = System.currentTimeMillis();
                String url = params.optString("url");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fetch_url", url);
                jSONObject.put("params_for_special", "unify_ad_sdk");
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = "bdasif_fetch_method";
                c1541980q7V.LIZJ(jSONObject);
                c1541980q7V.LJFF(false);
                Intrinsics.checkNotNullExpressionValue(url, "url");
                if (url.length() == 0) {
                    ((C1506630pCU) iReturn).onFailed(-3, "FetchMethod url is empty");
                    return;
                }
                final String strOptString = params.optString("method", "GET");
                LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                for (Map.Entry entry : ((LinkedHashMap) C494801pX.LIZ("header", params)).entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue().toString());
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : ((LinkedHashMap) C494801pX.LIZ("params", params)).entrySet()) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue().toString());
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry3 : ((LinkedHashMap) C494801pX.LIZ("data", params)).entrySet()) {
                    linkedHashMap3.put(entry3.getKey(), entry3.getValue().toString());
                }
                boolean zOptBoolean = params.optBoolean("needCommonParams");
                final C1561650qdE c1561650qdE = new C1561650qdE(url);
                c1561650qdE.LIZIZ = linkedHashMap;
                c1561650qdE.LIZLLL = linkedHashMap2;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap3));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(postData as Map<Any, Any>).toString()");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                c1561650qdE.LJ = bytes;
                c1561650qdE.LIZJ = zOptBoolean;
                final LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("recvJsCallTime", Long.valueOf(jCurrentTimeMillis));
                String strOptString2 = params.optString("recvJsFirstTime");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "params.optString(\"recvJsFirstTime\")");
                linkedHashMap4.put("recvJsFirstTime", strOptString2);
                final C1506630pCU c1506630pCU = (C1506630pCU) iReturn;
                SifAdExecutors.LIZIZ().execute(new Runnable() { // from class: X.0pVa
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1518490pVc abstractC1518490pVcLIZIZ;
                        int iIntValue;
                        C1516020pRd this$0 = this.a;
                        String method = strOptString;
                        C1561650qdE request = c1561650qdE;
                        InterfaceC1506690pCa iReturn2 = c1506630pCU;
                        Map data = linkedHashMap4;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(request, "$request");
                        Intrinsics.checkNotNullParameter(iReturn2, "$iReturn");
                        Intrinsics.checkNotNullParameter(data, "$data");
                        Intrinsics.checkNotNullExpressionValue(method, "method");
                        this$0.getClass();
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String upperCase = method.toUpperCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
                        if (Intrinsics.areEqual(upperCase, "GET")) {
                            abstractC1518490pVcLIZIZ = request.LIZ();
                        } else if (Intrinsics.areEqual(upperCase, "POST")) {
                            abstractC1518490pVcLIZIZ = request.LIZIZ();
                        } else {
                            iReturn2.onFailed(-3, "unsupported method");
                            return;
                        }
                        String str = "";
                        if (abstractC1518490pVcLIZIZ == null) {
                            iReturn2.onFailed(-3, "");
                            return;
                        }
                        Integer numLIZJ = abstractC1518490pVcLIZIZ.LIZJ();
                        if (numLIZJ != null) {
                            iIntValue = numLIZJ.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        data.put("status", Integer.valueOf(iIntValue));
                        data.put("header", abstractC1518490pVcLIZIZ.LIZLLL());
                        String strLJ = abstractC1518490pVcLIZIZ.LJ();
                        if (strLJ != null) {
                            str = strLJ;
                        }
                        data.put("response", str);
                        data.put("respJsTime", Long.valueOf(System.currentTimeMillis()));
                        Integer numLIZJ2 = abstractC1518490pVcLIZIZ.LIZJ();
                        if (numLIZJ2 != null && numLIZJ2.intValue() == 200) {
                            iReturn2.onSuccess(data);
                        } else {
                            iReturn2.onFailed(0, abstractC1518490pVcLIZIZ.LIZ());
                        }
                    }
                });
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0q8h
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "login";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Context context = getContext();
                if (context == null) {
                    ((C1506630pCU) iReturn).onFailed(0, "context is null");
                    return;
                }
                final IUserDepend iUserDepend = C1544500qBZ.LJIIJ;
                if (iUserDepend != null) {
                    if (iUserDepend.hasLogin()) {
                        C1542740q8j c1542740q8j = new C1542740q8j();
                        c1542740q8j.LIZ = "loggedIn";
                        ((C1506630pCU) iReturn).onSuccess(c1542740q8j);
                        return;
                    } else {
                        final C1506630pCU c1506630pCU = (C1506630pCU) iReturn;
                        iUserDepend.login(context, new InterfaceC19572811b9() { // from class: X.0q8i
                            @Override // X.InterfaceC19572811b9
                            public final void onFail() {
                                InterfaceC1506690pCa interfaceC1506690pCa = c1506630pCU;
                                C1542740q8j c1542740q8j2 = new C1542740q8j();
                                c1542740q8j2.LIZ = "cancelled";
                                interfaceC1506690pCa.onSuccess(c1542740q8j2);
                            }

                            @Override // X.InterfaceC19572811b9
                            public final void onSuccess() {
                                if (iUserDepend.hasLogin()) {
                                    InterfaceC1506690pCa interfaceC1506690pCa = c1506630pCU;
                                    C1542740q8j c1542740q8j2 = new C1542740q8j();
                                    c1542740q8j2.LIZ = "loggedIn";
                                    interfaceC1506690pCa.onSuccess(c1542740q8j2);
                                    return;
                                }
                                InterfaceC1506690pCa interfaceC1506690pCa2 = c1506630pCU;
                                C1542740q8j c1542740q8j3 = new C1542740q8j();
                                c1542740q8j3.LIZ = "cancelled";
                                interfaceC1506690pCa2.onSuccess(c1542740q8j3);
                            }
                        });
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                }
                ((C1506630pCU) iReturn).onFailed(0, "userDepend depend is null");
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pHP
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "openBrowser";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                C1548490qI0 c1548490qI0;
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                IBulletContainer iBulletContainer = getIBulletContainer();
                if (iBulletContainer != null) {
                    c1548490qI0 = (C1548490qI0) iBulletContainer.extraSchemaModelOfType(C1548490qI0.class);
                } else {
                    c1548490qI0 = null;
                }
                String url = params.optString("url");
                if (url != null && url.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    ((C1506630pCU) iReturn).onFailed(-1, "empty url");
                    return;
                }
                if (getContextProviderFactory().provideInstance(Context.class) != null) {
                    try {
                        Intrinsics.checkNotNullExpressionValue(url, "url");
                        if (C1513130pMy.LIZ(c1548490qI0, url, "openBrowser")) {
                            ((C1506630pCU) iReturn).onSuccess(null);
                            return;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ad.bri.br.met1.ope40", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                ((C1506630pCU) iReturn).onFailed(-1, "can not handle url");
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pHN
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "openSchema";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                C1548490qI0 c1548490qI0;
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                IBulletContainer iBulletContainer = getIBulletContainer();
                if (iBulletContainer != null) {
                    c1548490qI0 = (C1548490qI0) iBulletContainer.extraSchemaModelOfType(C1548490qI0.class);
                } else {
                    c1548490qI0 = null;
                }
                String url = params.optString("schema");
                boolean z2 = true;
                if (url.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((!z || (url = params.optString("url")) != null) && url.length() != 0) {
                    z2 = false;
                }
                if (z2) {
                    ((C1506630pCU) iReturn).onFailed(-1, "empty url");
                    return;
                }
                if (getContextProviderFactory().provideInstance(Context.class) != null) {
                    try {
                        Intrinsics.checkNotNullExpressionValue(url, "url");
                        if (C1513130pMy.LIZ(c1548490qI0, url, "openSchema")) {
                            ((C1506630pCU) iReturn).onSuccess(null);
                            return;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ad.bri.br.met1.OpenSchemaMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                ((C1506630pCU) iReturn).onFailed(-1, "can not handle url");
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0q8f
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "getAdUserProfile";
            }

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                IUserDepend iUserDepend = C1544500qBZ.LJIIJ;
                if (iUserDepend != null) {
                    jSONObject.put("userId", iUserDepend.getUserId());
                    jSONObject.put("secUid", iUserDepend.getSecUid());
                    jSONObject.put("avatar", iUserDepend.getAvatarURL());
                    jSONObject.put("uniqueId", iUserDepend.getUniqueID());
                    jSONObject.put("nickname", iUserDepend.getNickname());
                    jSONObject.put("scenes", 0);
                    jSONObject.put("refer", "full_screen");
                }
                ((C1506630pCU) iReturn).onRawSuccess(jSONObject);
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pDi
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "setNativeItem";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) {
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                try {
                    String repoName = params.optString("repo_name");
                    String string = JSONObjectProtectorUtils.getString(params, "key");
                    if (repoName == null || repoName.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && LIZJ(JSONObjectProtectorUtils.getString(params, "value"), "sif-storage", string)) {
                        ((C1506630pCU) iReturn).onSuccess(null);
                        return;
                    }
                    if (LoaderUtil.INSTANCE.isNotNullOrEmpty(repoName)) {
                        Intrinsics.checkNotNullExpressionValue(repoName, "repoName");
                        if (LIZJ(params.opt("value"), repoName, string)) {
                            ((C1506630pCU) iReturn).onSuccess(null);
                            return;
                        }
                    }
                    ((C1506630pCU) iReturn).onFailed(-1, "");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.br.met1.set27", "h", "java/lang/Exception", ProfileManager.VERSION);
                    ((C1506630pCU) iReturn).onFailed(-1, e.getMessage());
                }
            }

            public final boolean LIZJ(Object obj, String str, String str2) {
                if (str2 != null && obj != null) {
                    Keva repo = Keva.getRepo(str);
                    if (obj instanceof Boolean) {
                        repo.storeBoolean(str2, ((Boolean) obj).booleanValue());
                        return true;
                    }
                    if (obj instanceof String) {
                        repo.storeString(str2, (String) obj);
                        return true;
                    }
                    if (obj instanceof Long) {
                        repo.storeLong(str2, ((Number) obj).longValue());
                        return true;
                    }
                    if (obj instanceof Integer) {
                        repo.storeInt(str2, ((Number) obj).intValue());
                        return true;
                    }
                    if (obj instanceof Float) {
                        repo.storeFloat(str2, ((Number) obj).floatValue());
                        return true;
                    }
                }
                return false;
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pDg
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "getNativeItem";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) {
                Object objLIZJ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                try {
                    String repoName = params.optString("repo_name");
                    Object objOpt = params.opt("default_value");
                    String strOptString = params.optString("key");
                    if (repoName != null && repoName.length() != 0) {
                        Intrinsics.checkNotNullExpressionValue(repoName, "repoName");
                        objLIZJ = LIZJ(objOpt, repoName, strOptString);
                    } else {
                        objLIZJ = LIZJ(objOpt, "sif-storage", strOptString);
                    }
                    if (objLIZJ != null) {
                        ((C1506630pCU) iReturn).onSuccess(objLIZJ);
                    } else {
                        ((C1506630pCU) iReturn).onFailed(-1, "value is null");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.br.met1.get90", "h", "java/lang/Exception", ProfileManager.VERSION);
                    ((C1506630pCU) iReturn).onFailed(-1, e.getMessage());
                }
            }

            public final Object LIZJ(Object obj, String str, String str2) {
                String str3;
                String str4 = "";
                if (str2 == null) {
                    return "";
                }
                Keva repo = Keva.getRepo(str);
                if (obj instanceof Long) {
                    return Long.valueOf(repo.getLong(str2, ((Number) obj).longValue()));
                }
                if (obj instanceof Integer) {
                    return Integer.valueOf(repo.getInt(str2, ((Number) obj).intValue()));
                }
                if (obj instanceof Boolean) {
                    return Boolean.valueOf(repo.getBoolean(str2, ((Boolean) obj).booleanValue()));
                }
                if (obj instanceof Float) {
                    return Float.valueOf(repo.getFloat(str2, ((Number) obj).floatValue()));
                }
                if ((obj instanceof String) && (str3 = (String) obj) != null) {
                    str4 = str3;
                }
                return repo.getString(str2, str4);
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pMe
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "openLink";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                Object objFromJson;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Context context = getContext();
                String strOptString = params.optString("actionInfo");
                if (strOptString == null) {
                    objFromJson = null;
                } else {
                    Gson gson = C345710DaA.LIZ;
                    Intrinsics.checkNotNullParameter(gson, "<this>");
                    try {
                        objFromJson = GsonProtectorUtils.fromJson(gson, strOptString, (Class<Object>) C1554500qRh.class);
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.ut.gso9", "fromJsonOrNull", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        Objects.toString(C1554500qRh.class);
                        objFromJson = null;
                    }
                }
                InterfaceC1512920pMd interfaceC1512920pMd = (InterfaceC1512920pMd) BaseSdkServiceManager.getService$default(C1512970pMi.a, InterfaceC1512920pMd.class, null, 2, null);
                if (context != null && objFromJson != null && interfaceC1512920pMd != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    ((C1506630pCU) iReturn).onRawSuccess(jSONObject);
                    interfaceC1512920pMd.LIZIZ();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can not handle router: context = ");
                sb.append(context);
                sb.append(", routerParams = ");
                sb.append(objFromJson);
                sb.append(", service = ");
                sb.append(interfaceC1512920pMd);
                sb.append('.');
                ((C1506630pCU) iReturn).onFailed(-1, StringBuilderCache.release(sb));
            }
        }, new AbstractC1506610pCS(providerFactory) { // from class: X.0pMc
            public final String a;

            @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "openLive";
            }

            @Override // X.AbstractC1506610pCS
            public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Context context = getContext();
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("liveInfo");
                InterfaceC1512920pMd interfaceC1512920pMd = (InterfaceC1512920pMd) BaseSdkServiceManager.getService$default(C1512970pMi.a, InterfaceC1512920pMd.class, null, 2, null);
                if (context != null && jSONObjectOptJSONObject != null && interfaceC1512920pMd != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    ((C1506630pCU) iReturn).onRawSuccess(jSONObject);
                    interfaceC1512920pMd.LIZ();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can not handle router: context = ");
                sb.append(context);
                sb.append(", liveParams = ");
                sb.append(jSONObjectOptJSONObject);
                sb.append(", service = ");
                sb.append(interfaceC1512920pMd);
                sb.append('.');
                ((C1506630pCU) iReturn).onFailed(-1, StringBuilderCache.release(sb));
            }
        }});
        final ContextProviderFactory contextProviderFactoryCopy = providerFactory.copy();
        final Context context = (Context) contextProviderFactoryCopy.provideInstance(Context.class);
        if (context == null) {
            listListOf = CollectionsKt__CollectionsKt.emptyList();
        } else {
            contextProviderFactoryCopy.registerProvider(C11WW.class, new IContextProvider<C11WW>(context, contextProviderFactoryCopy) { // from class: com.bytedance.android.ad.bridges.bridge.base.AdBridgeEnvProvider$getAdDownloadBridges$1
                public final Lazy a;

                @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                public final void release() {
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [X.11WW, java.lang.Object] */
                @Override // com.bytedance.ies.bullet.core.model.context.IContextProvider
                public final C11WW provideInstance() {
                    ?? value = this.a.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-downloadManager>(...)");
                    return value;
                }

                {
                    this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS556S0200000_31(context, contextProviderFactoryCopy, 0));
                }
            });
            IBulletActivityWrapper iBulletActivityWrapper = (IBulletActivityWrapper) contextProviderFactoryCopy.provideInstance(IBulletActivityWrapper.class);
            if (iBulletActivityWrapper != null) {
                iBulletActivityWrapper.LJI(new IBulletActivityDelegate() { // from class: X.0pRZ
                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onConfigurationChanged(Activity activity, Configuration configuration) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onCreate(Activity activity, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onRequestPermissionsResult(Activity activity, int i, String[] permissions, int[] grantResults) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onRestoreInstanceState(Activity activity, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onSaveInstanceState(Activity activity, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onStart(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onStop(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onWindowFocusChanged(Activity activity, boolean z) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final boolean shouldInterceptBackPressedEvent(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        return false;
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onPause(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        C11WW c11ww = (C11WW) contextProviderFactoryCopy.provideInstance(C11WW.class);
                        if (c11ww != null) {
                            c11ww.LIZ.LIZIZ();
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onDestroy(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        C11WW c11ww = (C11WW) contextProviderFactoryCopy.provideInstance(C11WW.class);
                        if (c11ww != null) {
                            C1515990pRa c1515990pRa = c11ww.LIZ;
                            c1515990pRa.LIZIZ();
                            TTDownloader.inst(c1515990pRa.LJFF).removeDownloadCompletedListener(c1515990pRa);
                            ((HashMap) c1515990pRa.LIZIZ).clear();
                            ((HashMap) c1515990pRa.LIZJ).clear();
                            ((HashMap) c1515990pRa.LJ).clear();
                            ((CopyOnWriteArrayList) c1515990pRa.LIZLLL).clear();
                        }
                        IBulletActivityWrapper iBulletActivityWrapper2 = (IBulletActivityWrapper) contextProviderFactoryCopy.provideInstance(IBulletActivityWrapper.class);
                        if (iBulletActivityWrapper2 != null) {
                            iBulletActivityWrapper2.LJ(this);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onResume(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        C11WW c11ww = (C11WW) contextProviderFactoryCopy.provideInstance(C11WW.class);
                        if (c11ww != null) {
                            C1515990pRa c1515990pRa = c11ww.LIZ;
                            for (Map.Entry entry : ((HashMap) c1515990pRa.LIZIZ).entrySet()) {
                                if (entry != null && !TextUtils.isEmpty((CharSequence) entry.getKey()) && entry.getValue() != null) {
                                    TTDownloader.inst(activity).bind(activity, c1515990pRa.LJI, (DownloadStatusChangeListener) ((HashMap) c1515990pRa.LIZJ).get(entry.getKey()), (DownloadModel) entry.getValue());
                                }
                            }
                        }
                    }
                });
            }
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506610pCS[]{new AbstractC1506610pCS(contextProviderFactoryCopy) { // from class: X.0pRA
                public final String a;
                public IBridgeMethod.Access b;

                @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                    Intrinsics.checkNotNullParameter(access, "<set-?>");
                    this.b = access;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contextProviderFactoryCopy);
                    Intrinsics.checkNotNullParameter(contextProviderFactoryCopy, "contextProviderFactory");
                    this.a = "get_downloading_task";
                    this.b = IBridgeMethod.Access.PRIVATE;
                }

                @Override // X.AbstractC1506610pCS
                public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                    List<DownloadModel> downloadingTask;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    C11WW c11ww = (C11WW) getContextProviderFactory().provideInstance(C11WW.class);
                    if (c11ww != null) {
                        C1515990pRa c1515990pRa = c11ww.LIZ;
                        if (c1515990pRa.LIZ != null) {
                            Context context2 = c1515990pRa.LJFF;
                            if (context2 == null) {
                                downloadingTask = new ArrayList<>();
                            } else {
                                downloadingTask = TTDownloader.inst(context2).getDownloadingTask();
                            }
                            try {
                                JSONArray jSONArrayLIZ = c1515990pRa.LIZ(downloadingTask);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("task_list", jSONArrayLIZ);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("message", "success");
                                jSONObject2.put("method", "get_downloading_task");
                                jSONObject2.put("data", jSONObject);
                                ((C1515770pRE) c1515990pRa.LIZ).LIZ(jSONObject2);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.dow.add3", "gdow7ta", "org/json/JSONException", ProfileManager.VERSION);
                                e.getMessage();
                            }
                        }
                        ((C1506630pCU) iReturn).onSuccess(new JSONObject());
                        return;
                    }
                    ((C1506630pCU) iReturn).onFailed(-1, "jsdownload manager missing");
                }
            }, new AbstractC1506610pCS(contextProviderFactoryCopy) { // from class: X.0pR9
                public final String a;
                public IBridgeMethod.Access b;

                @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                    Intrinsics.checkNotNullParameter(access, "<set-?>");
                    this.b = access;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contextProviderFactoryCopy);
                    Intrinsics.checkNotNullParameter(contextProviderFactoryCopy, "contextProviderFactory");
                    this.a = "get_download_pause_task";
                    this.b = IBridgeMethod.Access.PRIVATE;
                }

                @Override // X.AbstractC1506610pCS
                public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                    List<DownloadModel> downloadPauseTask;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    C11WW c11ww = (C11WW) getContextProviderFactory().provideInstance(C11WW.class);
                    if (c11ww != null) {
                        C1515990pRa c1515990pRa = c11ww.LIZ;
                        if (c1515990pRa.LIZ != null) {
                            Context context2 = c1515990pRa.LJFF;
                            if (context2 == null) {
                                downloadPauseTask = new ArrayList<>();
                            } else {
                                downloadPauseTask = TTDownloader.inst(context2).getDownloadPauseTask();
                            }
                            try {
                                JSONArray jSONArrayLIZ = c1515990pRa.LIZ(downloadPauseTask);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("task_list", jSONArrayLIZ);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("message", "success");
                                jSONObject2.put("method", "get_download_pause_task");
                                jSONObject2.put("data", jSONObject);
                                ((C1515770pRE) c1515990pRa.LIZ).LIZ(jSONObject2);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.dow.add3", "gdowpauta", "org/json/JSONException", ProfileManager.VERSION);
                                e.getMessage();
                            }
                        }
                        ((C1506630pCU) iReturn).onSuccess(new JSONObject());
                        return;
                    }
                    ((C1506630pCU) iReturn).onFailed(-1, "jsdownload manager missing");
                }
            }, new AbstractC1506610pCS(contextProviderFactoryCopy) { // from class: X.0pR6
                public final String a;
                public IBridgeMethod.Access b;

                @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                    Intrinsics.checkNotNullParameter(access, "<set-?>");
                    this.b = access;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contextProviderFactoryCopy);
                    Intrinsics.checkNotNullParameter(contextProviderFactoryCopy, "contextProviderFactory");
                    this.a = "get_install_status";
                    this.b = IBridgeMethod.Access.PRIVATE;
                }

                @Override // X.AbstractC1506610pCS
                public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    C11WW c11ww = (C11WW) getContextProviderFactory().provideInstance(C11WW.class);
                    if (c11ww != null) {
                        if (params.length() != 0) {
                            final JSONArray jSONArrayOptJSONArray = params.optJSONArray("task_list");
                            C1515990pRa c1515990pRa = c11ww.LIZ;
                            c1515990pRa.getClass();
                            if (jSONArrayOptJSONArray != null) {
                                Context context2 = c1515990pRa.LJFF;
                                final C1515700pR7 c1515700pR7 = new C1515700pR7(c1515990pRa, jSONArrayOptJSONArray);
                                Intrinsics.checkNotNullParameter(context2, "context");
                                try {
                                    final ArrayList arrayList3 = new ArrayList();
                                    int length = jSONArrayOptJSONArray.length();
                                    for (int i = 0; i < length; i++) {
                                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                                        DownloadInstallInfo downloadInstallInfo = new DownloadInstallInfo();
                                        downloadInstallInfo.setAppPackageName(jSONObject.optString("pkg_name"));
                                        downloadInstallInfo.setVersionName(jSONObject.optString("version_name"));
                                        arrayList3.add(downloadInstallInfo);
                                    }
                                    TTDownloader.inst(context2).getDownloadInstallStatus(arrayList3, new DownloadInstallHelper.DownloadInstallCallback() { // from class: X.0pR8
                                        @Override // com.ss.android.downloadlib.addownload.manager.DownloadInstallHelper.DownloadInstallCallback
                                        public final void onInstallQueryComplete(List result) throws JSONException {
                                            List queryList = arrayList3;
                                            JSONArray jSONArray = jSONArrayOptJSONArray;
                                            InterfaceC1515750pRC callback = c1515700pR7;
                                            Intrinsics.checkNotNullParameter(queryList, "$queryList");
                                            Intrinsics.checkNotNullParameter(callback, "$callback");
                                            Intrinsics.checkNotNullParameter(result, "result");
                                            if (!result.isEmpty() && result.size() == queryList.size()) {
                                                try {
                                                    int length2 = jSONArray.length();
                                                    for (int i2 = 0; i2 < length2; i2++) {
                                                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                                                        int installStatus = ((DownloadInstallInfo) result.get(i2)).getInstallStatus();
                                                        String str = "";
                                                        if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_DEFAULT) {
                                                            str = "default";
                                                        } else if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_NORMAL) {
                                                            str = LiveAudienceAvatarConfig.DEFAULT;
                                                        } else if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_UPGRADE) {
                                                            str = "upgrade";
                                                        }
                                                        jSONObject2.put("install_status", str);
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.dow.AdDownloadBridgeUtils", "getInstallStatus$lambda$0", "java/lang/Exception", ProfileManager.VERSION);
                                                    e.getStackTrace();
                                                }
                                                C1515700pR7 c1515700pR72 = (C1515700pR7) callback;
                                                C1515990pRa c1515990pRa2 = c1515700pR72.LIZ;
                                                JSONArray jSONArray2 = c1515700pR72.LIZIZ;
                                                if (c1515990pRa2.LIZ != null) {
                                                    try {
                                                        JSONObject jSONObject3 = new JSONObject();
                                                        jSONObject3.put("task_list", jSONArray2);
                                                        JSONObject jSONObject4 = new JSONObject();
                                                        jSONObject4.put("message", "success");
                                                        jSONObject4.put("method", "get_install_status");
                                                        jSONObject4.put("data", jSONObject3);
                                                        ((C1515770pRE) c1515990pRa2.LIZ).LIZ(jSONObject4);
                                                    } catch (JSONException e2) {
                                                        CatcherTrace.reportThrowable(e2, "c.b.a.ad.bri.do.dow.add3", "lam2dowins2sta16", "org/json/JSONException", ProfileManager.VERSION);
                                                        e2.getMessage();
                                                    }
                                                }
                                            }
                                        }
                                    });
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.dow.AdDownloadBridgeUtils", "gins2sta", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                        ((C1506630pCU) iReturn).onSuccess(new JSONObject());
                        return;
                    }
                    ((C1506630pCU) iReturn).onFailed(-1, "jsdownload manager missing");
                }
            }, new AbstractC1506610pCS(contextProviderFactoryCopy) { // from class: X.0pNC
                public final String a;
                public IBridgeMethod.Access b;

                @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                    Intrinsics.checkNotNullParameter(access, "<set-?>");
                    this.b = access;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contextProviderFactoryCopy);
                    Intrinsics.checkNotNullParameter(contextProviderFactoryCopy, "contextProviderFactory");
                    this.a = "download_app_ad";
                    this.b = IBridgeMethod.Access.PRIVATE;
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
                /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
                /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
                /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
                @Override // X.AbstractC1506610pCS
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(org.json.JSONObject r6, X.InterfaceC1506690pCa r7) throws org.json.JSONException {
                    /*
                        r5 = this;
                        java.lang.String r0 = "params"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.String r0 = "iReturn"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        java.lang.String r0 = "data"
                        org.json.JSONObject r4 = r6.optJSONObject(r0)
                        if (r4 == 0) goto L62
                        java.lang.String r1 = "is_landing_page_ad"
                        r0 = 0
                        int r1 = r4.optInt(r1, r0)
                        r0 = 1
                        if (r1 != r0) goto L62
                        com.bytedance.ies.bullet.core.container.IBulletContainer r1 = r5.getIBulletContainer()
                        r3 = 0
                        if (r1 == 0) goto L77
                        java.lang.Class<X.0qI0> r0 = X.C1548490qI0.class
                        com.bytedance.ies.bullet.service.schema.ISchemaModel r2 = r1.extraSchemaModelOfType(r0)
                        X.0qI0 r2 = (X.C1548490qI0) r2
                        if (r2 == 0) goto L78
                        java.lang.String r1 = r2.LIZJ()
                    L31:
                        java.lang.String r0 = "id"
                        X.C494801pX.LIZIZ(r0, r1, r4)
                        if (r2 == 0) goto L75
                        java.lang.String r1 = r2.LJIIIZ()
                    L3c:
                        java.lang.String r0 = "log_extra"
                        X.C494801pX.LIZIZ(r0, r1, r4)
                        if (r2 == 0) goto L73
                        java.lang.String r1 = r2.LJFF()
                    L47:
                        java.lang.String r0 = "name"
                        X.C494801pX.LIZIZ(r0, r1, r4)
                        if (r2 == 0) goto L71
                        java.lang.String r1 = r2.LJ()
                    L52:
                        java.lang.String r0 = "icon"
                        X.C494801pX.LIZIZ(r0, r1, r4)
                        if (r2 == 0) goto L5d
                        java.lang.String r3 = r2.LJIIJJI()
                    L5d:
                        java.lang.String r0 = "quick_app_url"
                        X.C494801pX.LIZIZ(r0, r3, r4)
                    L62:
                        com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r5.getContextProviderFactory()
                        java.lang.Class<X.11WW> r0 = X.C11WW.class
                        java.lang.Object r1 = r1.provideInstance(r0)
                        X.11WW r1 = (X.C11WW) r1
                        if (r1 == 0) goto L99
                        goto L7a
                    L71:
                        r1 = r3
                        goto L52
                    L73:
                        r1 = r3
                        goto L47
                    L75:
                        r1 = r3
                        goto L3c
                    L77:
                        r2 = r3
                    L78:
                        r1 = r3
                        goto L31
                    L7a:
                        android.content.Context r0 = r5.getContext()     // Catch: java.lang.Throwable -> L82
                        r1.LIZ(r0, r6)     // Catch: java.lang.Throwable -> L82
                        goto L8e
                    L82:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.a.ad.bri.br.met1.dow48"
                        java.lang.String r2 = "h"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    L8e:
                        org.json.JSONObject r0 = new org.json.JSONObject
                        r0.<init>()
                        X.0pCU r7 = (X.C1506630pCU) r7
                        r7.onSuccess(r0)
                        return
                    L99:
                        java.lang.String r1 = "jsdownload manager missing"
                        X.0pCU r7 = (X.C1506630pCU) r7
                        r0 = -1
                        r7.onFailed(r0, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1513270pNC.LIZIZ(org.json.JSONObject, X.0pCa):void");
                }
            }, new AbstractC1506610pCS(contextProviderFactoryCopy) { // from class: X.0pRR
                public final String a;
                public IBridgeMethod.Access b;

                @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                    Intrinsics.checkNotNullParameter(access, "<set-?>");
                    this.b = access;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contextProviderFactoryCopy);
                    Intrinsics.checkNotNullParameter(contextProviderFactoryCopy, "contextProviderFactory");
                    this.a = "cancel_download_app_ad";
                    this.b = IBridgeMethod.Access.PRIVATE;
                }

                @Override // X.AbstractC1506610pCS
                public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException, NumberFormatException {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    C11WW c11ww = (C11WW) getContextProviderFactory().provideInstance(C11WW.class);
                    if (c11ww != null) {
                        JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
                        C11WX c11wx = c11ww.LIZJ;
                        c11wx.LIZJ(jSONObjectOptJSONObject);
                        AdDownloadModel adDownloadModelLIZIZ = c11wx.LIZIZ();
                        C1515990pRa c1515990pRa = c11ww.LIZ;
                        c1515990pRa.getClass();
                        if (adDownloadModelLIZIZ != null && jSONObjectOptJSONObject != null) {
                            TTDownloader.inst(c1515990pRa.LJFF).cancel(adDownloadModelLIZIZ.getDownloadUrl());
                            ((HashMap) c1515990pRa.LJ).put(adDownloadModelLIZIZ.getDownloadUrl(), jSONObjectOptJSONObject);
                        }
                        ((C1506630pCU) iReturn).onSuccess(new JSONObject());
                        return;
                    }
                    ((C1506630pCU) iReturn).onFailed(-1, "jsdownload manager missing");
                }
            }, new AbstractC1506610pCS(contextProviderFactoryCopy) { // from class: X.0pO6
                public final String a;
                public IBridgeMethod.Access b;

                @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                    Intrinsics.checkNotNullParameter(access, "<set-?>");
                    this.b = access;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contextProviderFactoryCopy);
                    Intrinsics.checkNotNullParameter(contextProviderFactoryCopy, "contextProviderFactory");
                    this.a = "isAppInstall";
                    this.b = IBridgeMethod.Access.PRIVATE;
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
                @Override // X.AbstractC1506610pCS
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(org.json.JSONObject r9, X.InterfaceC1506690pCa r10) throws org.json.JSONException {
                    /*
                        r8 = this;
                        java.lang.String r0 = "params"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        java.lang.String r0 = "iReturn"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        java.lang.String r0 = "packageName"
                        java.lang.String r6 = r9.optString(r0)
                        com.bytedance.ies.android.base.runtime.depend.IHostContextDepend r0 = X.C1544500qBZ.LIZLLL
                        r5 = -1
                        if (r0 == 0) goto L5d
                        android.app.Application r0 = r0.getApplication()
                        if (r0 == 0) goto L5d
                        android.content.Context r1 = r0.getApplicationContext()
                        if (r1 == 0) goto L5d
                        java.lang.String r7 = "1"
                        java.lang.String r4 = "java/lang/Exception"
                        java.lang.String r3 = "isappins2"
                        java.lang.String r2 = "c.b.a.ad.bri.br.met1.IsAppInstallMethod$Companion"
                        boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L43
                        if (r0 != 0) goto L47
                        android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: java.lang.Exception -> L43
                        if (r6 == 0) goto L47
                        r0 = 16384(0x4000, float:2.2959E-41)
                        android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r1, r6, r0)     // Catch: java.lang.Exception -> L3e
                        if (r0 == 0) goto L47
                        goto L4e
                    L3e:
                        r0 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r7)     // Catch: java.lang.Exception -> L43
                        goto L47
                    L43:
                        r0 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r7)
                    L47:
                        r0 = r10
                        X.0pCU r0 = (X.C1506630pCU) r0
                        r0.onFailed(r5, r6)
                        goto L59
                    L4e:
                        org.json.JSONObject r1 = new org.json.JSONObject
                        r1.<init>()
                        r0 = r10
                        X.0pCU r0 = (X.C1506630pCU) r0
                        r0.onSuccess(r1)
                    L59:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        if (r0 != 0) goto L62
                    L5d:
                        X.0pCU r10 = (X.C1506630pCU) r10
                        r10.onFailed(r5, r6)
                    L62:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1513830pO6.LIZIZ(org.json.JSONObject, X.0pCa):void");
                }
            }, new AbstractC1506610pCS(contextProviderFactoryCopy) { // from class: X.11Pi
                public final String a;

                @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                }

                @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final String getName() {
                    return this.a;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contextProviderFactoryCopy);
                    Intrinsics.checkNotNullParameter(contextProviderFactoryCopy, "contextProviderFactory");
                    this.a = "download_order";
                }

                @Override // X.AbstractC1506610pCS
                public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("order_id")) {
                        String strOptString = jSONObjectOptJSONObject.optString("order_id");
                        String strOptString2 = jSONObjectOptJSONObject.optString("biz_type", "ad");
                        long jOptLong = jSONObjectOptJSONObject.optLong("cid");
                        String strOptString3 = jSONObjectOptJSONObject.optString("log_extra");
                        int iOptInt = jSONObjectOptJSONObject.optInt("is_cancel", 0);
                        String strOptString4 = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_EXTRA);
                        OrderItem orderItem = new OrderItem();
                        orderItem.bizType = strOptString2;
                        orderItem.orderId = strOptString;
                        AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
                        builder.setId(jOptLong);
                        builder.setLogExtra(strOptString3);
                        orderItem.downloadModel = builder.build();
                        if (!TextUtils.isEmpty(strOptString4)) {
                            try {
                                orderItem.downloadModel.setExtra(new JSONObject(strOptString4));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.br.met1.dow58", "h", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        if (getContextProviderFactory().provideInstance(C11WW.class) != null) {
                            Context context2 = getContext();
                            if (TextUtils.isEmpty(orderItem.bizType)) {
                                orderItem.bizType = "ad";
                            }
                            if (iOptInt == 0) {
                                TTDownloader.inst(context2).getOrderDownloader().addOrder(orderItem);
                            } else {
                                TTDownloader.inst(context2).getOrderDownloader().cancelOrder(orderItem);
                            }
                        }
                        ((C1506630pCU) iReturn).onSuccess("");
                        return;
                    }
                    ((C1506630pCU) iReturn).onFailed(-1, "order_id is null");
                }
            }, new AbstractC1506610pCS(contextProviderFactoryCopy) { // from class: X.0pRX
                public final String a;
                public IBridgeMethod.Access b;

                @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                    Intrinsics.checkNotNullParameter(access, "<set-?>");
                    this.b = access;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contextProviderFactoryCopy);
                    Intrinsics.checkNotNullParameter(contextProviderFactoryCopy, "contextProviderFactory");
                    this.a = "subscribe_app_ad";
                    this.b = IBridgeMethod.Access.PRIVATE;
                }

                @Override // X.AbstractC1506610pCS
                public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException, NumberFormatException {
                    NativeDownloadModel nativeDownloadModel;
                    C1548490qI0 c1548490qI0;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("is_landing_page_ad", 0) == 1) {
                        IBulletContainer iBulletContainer = getIBulletContainer();
                        String strLIZJ = null;
                        if (iBulletContainer != null && (c1548490qI0 = (C1548490qI0) iBulletContainer.extraSchemaModelOfType(C1548490qI0.class)) != null) {
                            strLIZJ = c1548490qI0.LIZJ();
                        }
                        C494801pX.LIZIZ("id", strLIZJ, jSONObjectOptJSONObject);
                    }
                    C11WW c11ww = (C11WW) getContextProviderFactory().provideInstance(C11WW.class);
                    if (c11ww != null) {
                        Context context2 = getContext();
                        if (context2 != null) {
                            JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("data");
                            C11WX c11wx = c11ww.LIZJ;
                            c11wx.LIZJ(jSONObjectOptJSONObject2);
                            AdDownloadModel adDownloadModelLIZIZ = c11wx.LIZIZ();
                            adDownloadModelLIZIZ.setSdkMonitorScene("ad_js_method");
                            C1515990pRa c1515990pRa = c11ww.LIZ;
                            if (c1515990pRa.LIZ != null) {
                                if (c11wx.LJJ) {
                                    long j = c11wx.LIZ;
                                    if (TTDownloader.inst(c1515990pRa.LJFF).getAdWebViewDownloadManager().isDownloadInfoExisted(j) && (nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j)) != null) {
                                        AdDownloadModel adDownloadModelGenerateDownloadModel = nativeDownloadModel.generateDownloadModel();
                                        C11Q9 c11q9 = new C11Q9(c1515990pRa, adDownloadModelGenerateDownloadModel, jSONObjectOptJSONObject2);
                                        TTDownloader.inst(c1515990pRa.LJFF).getAdWebViewDownloadManager().bind(context2, j, c11wx.LIZLLL(), c11q9, c1515990pRa.LJI);
                                        ((HashMap) c1515990pRa.LIZIZ).put(adDownloadModelGenerateDownloadModel.getDownloadUrl(), adDownloadModelGenerateDownloadModel);
                                        ((HashMap) c1515990pRa.LIZJ).put(adDownloadModelGenerateDownloadModel.getDownloadUrl(), c11q9);
                                        ((HashMap) c1515990pRa.LJ).put(adDownloadModelGenerateDownloadModel.getDownloadUrl(), jSONObjectOptJSONObject2);
                                    }
                                } else {
                                    C11Q9 c11q92 = new C11Q9(c1515990pRa, adDownloadModelLIZIZ, jSONObjectOptJSONObject2);
                                    TTDownloader.inst(c1515990pRa.LJFF).bind(context2, c1515990pRa.LJI, c11q92, adDownloadModelLIZIZ);
                                    ((HashMap) c1515990pRa.LIZIZ).put(adDownloadModelLIZIZ.getDownloadUrl(), adDownloadModelLIZIZ);
                                    ((HashMap) c1515990pRa.LIZJ).put(adDownloadModelLIZIZ.getDownloadUrl(), c11q92);
                                    ((HashMap) c1515990pRa.LJ).put(adDownloadModelLIZIZ.getDownloadUrl(), jSONObjectOptJSONObject2);
                                }
                            }
                        }
                        ((C1506630pCU) iReturn).onSuccess(new JSONObject());
                        return;
                    }
                    ((C1506630pCU) iReturn).onFailed(-1, "jsdownload manager missing");
                }
            }, new AbstractC1506610pCS(contextProviderFactoryCopy) { // from class: X.0pRS
                public final String a;
                public IBridgeMethod.Access b;

                @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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
                    Intrinsics.checkNotNullParameter(access, "<set-?>");
                    this.b = access;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contextProviderFactoryCopy);
                    Intrinsics.checkNotNullParameter(contextProviderFactoryCopy, "contextProviderFactory");
                    this.a = "unsubscribe_app_ad";
                    this.b = IBridgeMethod.Access.PRIVATE;
                }

                @Override // X.AbstractC1506610pCS
                public final void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) throws JSONException, NumberFormatException {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    C11WW c11ww = (C11WW) getContextProviderFactory().provideInstance(C11WW.class);
                    if (c11ww != null) {
                        JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
                        C11WX c11wx = c11ww.LIZJ;
                        c11wx.LIZJ(jSONObjectOptJSONObject);
                        AdDownloadModel adDownloadModelLIZIZ = c11wx.LIZIZ();
                        C1515990pRa c1515990pRa = c11ww.LIZ;
                        if (c1515990pRa.LIZ != null && adDownloadModelLIZIZ != null) {
                            ((HashMap) c1515990pRa.LIZIZ).remove(adDownloadModelLIZIZ.getDownloadUrl());
                            TTDownloader.inst(c1515990pRa.LJFF).unbind(adDownloadModelLIZIZ.getDownloadUrl(), c1515990pRa.LJI);
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("message", "success");
                                jSONObject.put("status", "unsubscribed");
                                jSONObject.put("appad", jSONObjectOptJSONObject);
                                InterfaceC1515760pRD interfaceC1515760pRD = c1515990pRa.LIZ;
                                if (interfaceC1515760pRD != null) {
                                    ((C1515770pRE) interfaceC1515760pRD).LIZ(jSONObject);
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.dow.add3", "unsub1", "org/json/JSONException", ProfileManager.VERSION);
                                e.getMessage();
                            }
                        }
                        ((C1506630pCU) iReturn).onSuccess(new JSONObject());
                        return;
                    }
                    ((C1506630pCU) iReturn).onFailed(-1, "jsdownload manager missing");
                }
            }});
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.plus((Collection) listListOf2, (Iterable) listListOf));
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            arrayList3.add(((IGenericBridgeMethod) it.next()).getName());
        }
        final ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        InterfaceC1512600pM7 interfaceC1512600pM7 = C1542390q8A.LIZ.LIZ().LJFF;
        if (interfaceC1512600pM7 != null && (listCreateBridges2 = interfaceC1512600pM7.createBridges(providerFactory)) != null && (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listCreateBridges2)) != null) {
            CollectionsKt__MutableCollectionsKt.removeAll(arrayList, (Function1) new ALambdaS249S0300000_26(arrayList5, (List<String>) arrayList3, (List<String>) arrayList4, (List<IBridgeMethod>) 0));
        } else {
            arrayList = new ArrayList();
        }
        InterfaceC1512600pM7 interfaceC1512600pM72 = (InterfaceC1512600pM7) providerFactory.provideInstance(InterfaceC1512600pM7.class);
        if (interfaceC1512600pM72 != null && (listCreateBridges = interfaceC1512600pM72.createBridges(providerFactory)) != null && (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listCreateBridges)) != null) {
            CollectionsKt__MutableCollectionsKt.removeAll(arrayList2, (Function1) new ALambdaS249S0300000_26(arrayList5, (List<String>) arrayList3, (List<String>) arrayList4, (List<IBridgeMethod>) 1));
        } else {
            arrayList2 = new ArrayList();
        }
        InterfaceC1542160q7n interfaceC1542160q7n = (InterfaceC1542160q7n) ServiceCenter.Companion.instance().get("sif", InterfaceC1542160q7n.class);
        if (interfaceC1542160q7n != null) {
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList6.add(((IGenericBridgeMethod) it2.next()).getName());
            }
            interfaceC1542160q7n.LJIILJJIL(arrayList6);
        }
        List<IBridgeMethod> listLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ(providerFactory, arrayList5);
        providerFactory.registerHolder(C12VC.class, new C12VC() { // from class: X.12VL
            @Override // X.C12VC
            public final boolean LIZ(Context context2, C12VD adAppLinkModel, AdAppLinkEventConfig adEventConfig) {
                String str;
                int i;
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(adAppLinkModel, "adAppLinkModel");
                Intrinsics.checkNotNullParameter(adEventConfig, "adEventConfig");
                C12VH c12vh = adAppLinkModel.LIZLLL;
                C19808412Vj c19808412Vj = C19808412Vj.LIZ;
                C12VO c12vo = new C12VO();
                long j = adAppLinkModel.LIZ;
                C12VK c12vk = c12vo.LIZ;
                c12vk.LIZIZ = j;
                c12vk.LIZJ = 0L;
                String str4 = adAppLinkModel.LIZIZ;
                if (str4 == null) {
                    str4 = "";
                }
                C12VK c12vk2 = c12vo.LIZ;
                c12vk2.LJ = str4;
                c12vk2.LIZLLL = true;
                c12vk2.LJIIIZ = false;
                c12vk2.LJIIJ = false;
                c12vk2.LJIIIIZZ = adAppLinkModel.LIZJ;
                c12vo.LIZ.LJFF = "";
                c12vo.LIZ.LJI = "";
                c12vo.LIZ.LJII = "";
                C12VR c12vr = new C12VR();
                C12VM c12vm = c12vr.LIZ;
                c12vm.getClass();
                c12vm.LIZ = "";
                c12vr.LIZ.LJI = 1;
                if (c12vh == null || (str = c12vh.LIZ) == null) {
                    str = "";
                }
                C12VM c12vm2 = c12vr.LIZ;
                c12vm2.LJII = str;
                if (c12vh != null) {
                    i = c12vh.LIZLLL;
                } else {
                    i = 0;
                }
                c12vm2.LJIIJ = i;
                C12VM c12vm3 = c12vr.LIZ;
                c12vm3.getClass();
                c12vm3.LIZJ = "";
                if (c12vh == null || (str2 = c12vh.LIZJ) == null) {
                    str2 = "";
                }
                C12VM c12vm4 = c12vr.LIZ;
                c12vm4.getClass();
                c12vm4.LJIIIZ = str2;
                C12VM c12vm5 = c12vr.LIZ;
                c12vm5.getClass();
                c12vm5.LIZJ = "";
                if (c12vh == null || (str3 = c12vh.LIZIZ) == null) {
                    str3 = "";
                }
                C12VM c12vm6 = c12vr.LIZ;
                c12vm6.getClass();
                c12vm6.LJIIIIZZ = str3;
                C12VM c12vm7 = c12vr.LIZ;
                c12vm7.getClass();
                c12vm7.LIZLLL = "";
                C12VM c12vm8 = c12vr.LIZ;
                c12vm8.LJ = 1;
                String str5 = c12vm8.LIZLLL;
                if (str5 == null || str5.length() == 0) {
                    C12W7.LIZ("AdAppLinkModel not valid");
                }
                C12VM wechatLinkModel = c12vr.LIZ;
                Intrinsics.checkNotNullParameter(wechatLinkModel, "wechatLinkModel");
                c12vo.LIZ.LJIIJJI = wechatLinkModel;
                C12VK c12vkLIZ = c12vo.LIZ();
                C12VQ c12vq = new C12VQ();
                String str6 = adEventConfig.LIZLLL;
                AppLinkEventConfig appLinkEventConfig = c12vq.LIZ;
                appLinkEventConfig.LIZLLL = str6;
                appLinkEventConfig.LJ = null;
                appLinkEventConfig.LJII = null;
                appLinkEventConfig.LJI = false;
                appLinkEventConfig.LIZIZ = adEventConfig.LIZIZ;
                appLinkEventConfig.LIZ = adEventConfig.LIZ;
                appLinkEventConfig.LJIIIZ = 0;
                appLinkEventConfig.LJFF = 0;
                appLinkEventConfig.LIZJ = adEventConfig.LIZJ;
                appLinkEventConfig.LJIIIIZZ = null;
                appLinkEventConfig.LJIIJ = null;
                AppLinkEventConfig appLinkEventConfigLIZ = c12vq.LIZ();
                C12WV c12wv = new C12WV() { // from class: X.0qXi
                    @Override // X.C12WV
                    public final void onFailed() {
                        SifLogger.d("sif", "applink launch wx onFailed!!!");
                    }

                    @Override // X.C12WV
                    public final void onSuccess() {
                        SifLogger.d("sif", "applink launch wx success");
                    }
                };
                c19808412Vj.getClass();
                return C19808412Vj.LJFF(context2, c12vkLIZ, appLinkEventConfigLIZ, c12wv);
            }
        });
        providerFactory.registerHolder(InterfaceC1506620pCT.class, new InterfaceC1506620pCT() { // from class: X.0pCZ
            @Override // X.InterfaceC1506620pCT
            public final List<IBridgeMethod> LIZ() {
                return arrayList4;
            }
        });
        return CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) super.createBridges(providerFactory), (Iterable) arrayList), (Iterable) arrayList2), (Iterable) mutableList), (Iterable) listLJJLIIIJLLLLLLLZ);
    }

    public final List<IBridgeMethod> LJJLIIIJLLLLLLLZ(ContextProviderFactory contextProviderFactory, List<String> duplicateBridgeList) {
        boolean z;
        Object objCreateFailure;
        IPlatformDataProcessor platformDataProcessor;
        IPlatformDataProcessor platformDataProcessor2;
        Intrinsics.checkNotNullParameter(duplicateBridgeList, "duplicateBridgeList");
        C1146300fpJ.LIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) duplicateBridgeList);
        C1146300fpJ.LIZ(C1500890p3E.class, "x.share");
        C1146300fpJ.LIZ(C1513330pNI.class, "x.open");
        C1146300fpJ.LIZ(C1513190pN4.class, "x.close");
        C1146300fpJ.LIZ(C523810KZk.class, "x.setStorageItem");
        C1146300fpJ.LIZ(C1514300pOr.class, "x.removeStorageItem");
        C1146300fpJ.LIZ(C1514330pOu.class, "x.getStorageItem");
        C1146300fpJ.LIZ(XSubscribeEventMethod.class, "x.subscribeEvent");
        C1146300fpJ.LIZ(XUnsubscribeEventMethod.class, "x.unsubscribeEvent");
        C1146300fpJ.LIZ(C1502460p5l.class, "x.makePhoneCall");
        C1146300fpJ.LIZ(XRequestMethod.class, "x.request");
        C1146300fpJ.LIZ(C1500870p3C.class, "x.showToast");
        C1146300fpJ.LIZ(C523230KXe.class, "x.chooseMedia");
        C1146300fpJ.LIZ(C521630KRa.class, "x.downloadFile");
        C1146300fpJ.LIZ(C21545219Dj.class, "x.getAppInfo");
        C1146300fpJ.LIZ(C521940KSf.class, "x.uploadImage");
        C1146300fpJ.LIZ(C521900KSb.class, "x.uploadFile");
        List<String> list = C1146300fpJ.LIZ;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), "x.chooseAndUpload")) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (!z) {
            XBridge.INSTANCE.registerIDLMethod(C522030KSo.class, XBridgePlatformType.ALL, "sif_x_bridge");
        }
        XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        xContextProviderFactory.registerWeakHolder(Context.class, contextProviderFactory.provideInstance(Context.class));
        xContextProviderFactory.registerWeakHolder(ContextProviderFactory.class, contextProviderFactory);
        xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0pM8
            @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
            public final String getNameSpace() {
                return "sif_x_bridge";
            }
        });
        xContextProviderFactory.registerHolder(InterfaceC1500900p3F.class, C1542390q8A.LIZ.LIZ().LIZJ);
        this.a = xContextProviderFactory;
        ArrayList arrayList = new ArrayList();
        InterfaceC1541850q7I interfaceC1541850q7ILIZ = C1512580pM5.LIZ();
        if (interfaceC1541850q7ILIZ != null && (platformDataProcessor2 = interfaceC1541850q7ILIZ.getPlatformDataProcessor()) != null) {
            arrayList.add(platformDataProcessor2);
        }
        InterfaceC1506300pBx interfaceC1506300pBx = C1512580pM5.LIZIZ;
        Boolean boolValueOf = null;
        if (interfaceC1506300pBx == null) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.sif.SifWebImplProvider").getConstructor(new Class[0]).newInstance(new Object[0]);
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.sif.web.ISifWebImplProvider");
                objCreateFailure = (InterfaceC1506300pBx) objNewInstance;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sif.SifImplProviders", "getWebImplProvider", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            interfaceC1506300pBx = (InterfaceC1506300pBx) objCreateFailure;
            C1512580pM5.LIZIZ = interfaceC1506300pBx;
        }
        if (interfaceC1506300pBx != null && (platformDataProcessor = interfaceC1506300pBx.getPlatformDataProcessor()) != null) {
            arrayList.add(platformDataProcessor);
        }
        this.b = arrayList;
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null) {
            boolValueOf = Boolean.valueOf(c1542440q8F.LJIILLIIL());
        }
        if (C0KXG.LIZ(boolValueOf)) {
            XContextProviderFactory xContextProviderFactory2 = this.a;
            XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
            if (instance != null) {
                instance.LIZJ = new IHostMediaDepend() { // from class: X.0KX8
                    /* JADX WARN: Code restructure failed: missing block: B:84:0x0206, code lost:
                    
                        if (X.C0KXG.LIZ(r12) != false) goto L85;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:85:0x0208, code lost:
                    
                        com.bytedance.android.ad.bridges.utils.SifAdExecutors.LIZIZ().execute(new Y.ARunnableS151S0200000_12(r4, r3, 1));
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:86:0x0215, code lost:
                    
                        return;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:91:0x022a, code lost:
                    
                        if (X.C0KXG.LIZ(r12) != false) goto L85;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:93:0x022d, code lost:
                    
                        if (r9 != false) goto L85;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:104:0x024f  */
                    /* JADX WARN: Removed duplicated region for block: B:107:0x0261  */
                    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1  */
                    /* JADX WARN: Removed duplicated region for block: B:26:0x00c0  */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x00df  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
                    /* JADX WARN: Removed duplicated region for block: B:99:0x0239  */
                    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostMediaDepend
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void handleJsInvoke(android.content.Context r14, X.C0KWH r15, com.bytedance.ies.xbridge.base.runtime.depend.IChooseMediaResultCallback r16) {
                        /*
                            Method dump skipped, instructions count: 810
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0KX8.handleJsInvoke(android.content.Context, X.0KWH, com.bytedance.ies.xbridge.base.runtime.depend.IChooseMediaResultCallback):void");
                    }
                };
                xContextProviderFactory2.registerHolder(XBaseRuntime.class, instance);
            }
        }
        return XBridgeBulletStarter.registerXBridgeModuleBridge(this.a, contextProviderFactory, this.b, "sif_x_bridge");
    }
}
