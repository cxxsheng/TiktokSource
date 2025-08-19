package com.bytedance.ug.sdk.luckycat.offline;

import O.O;
import X.C1156180g5F;
import X.C1156240g5L;
import X.C1156270g5O;
import X.C1156280g5P;
import X.C1156550g5q;
import X.C1157310g74;
import X.C1159330gAK;
import X.C1160410gC4;
import X.C1540570q5E;
import X.C1540590q5G;
import X.C1554810qSC;
import X.C439150H3u;
import X.C818870Vxa;
import X.C827310WQs;
import X.InterfaceC1156200g5H;
import X.InterfaceC1157240g6x;
import X.InterfaceC1157750g7m;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.offline.LuckyCatGeckoClient;
import com.bytedance.ug.sdk.luckydog.service.DeviceUtils;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatGeckoClient implements InterfaceC1156200g5H {
    public GeckoClient LIZ;
    public final AtomicInteger LIZIZ = new AtomicInteger(0);
    public final C1157310g74 LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final C1156270g5O LJFF;

    @Override // X.InterfaceC1156210g5I
    public final boolean isUpdating() {
        if (this.LIZIZ.get() > 0) {
            return true;
        }
        return false;
    }

    public static void LJ() {
        InterfaceC1157750g7m interfaceC1157750g7m = (InterfaceC1157750g7m) UgServiceMgr.get(InterfaceC1157750g7m.class);
        if (interfaceC1157750g7m != null) {
            interfaceC1157750g7m.LJJJ();
        }
        InterfaceC1157240g6x interfaceC1157240g6x = (InterfaceC1157240g6x) UgServiceMgr.get(InterfaceC1157240g6x.class);
        if (interfaceC1157240g6x != null) {
            interfaceC1157240g6x.onGeckoUpdate(new JSONObject());
        }
    }

    @Override // X.InterfaceC1156200g5H
    public final List<Pair<String, Long>> LIZLLL() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        return ResLoadUtils.getAllLocalChannels(new File(C827310WQs.LIZ(luckyCatConfigManager.getAppContext())), this.LJ);
    }

    public final Map<String, Map<String, ? extends Object>> LJFF() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        if (luckyCatSettingsManger.LJ()) {
            linkedHashMap.put("lucky_sdk_version", C439150H3u.LIZ());
        }
        if (luckyCatSettingsManger.LIZLLL()) {
            DeviceUtils deviceUtils = DeviceUtils.INSTANCE;
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            linkedHashMap.put("is_build_32", Integer.valueOf(deviceUtils.is32Bit(luckyCatConfigManager.getAppContext()) ? 1 : 0));
        }
        LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
        linkedHashMap.put("lucky_app_id", Integer.valueOf(luckyCatConfigManager2.getAppId()));
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(this.LJ, linkedHashMap));
    }

    public final void LJI() {
        String str;
        try {
            if (this.LIZ != null) {
                return;
            }
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            C1156550g5q appInfo = luckyCatConfigManager.getAppInfo();
            LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
            Context appContext = luckyCatConfigManager2.getAppContext();
            LuckyCatConfigManager luckyCatConfigManager3 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager3, "LuckyCatConfigManager.getInstance()");
            long appId = luckyCatConfigManager3.getAppId();
            if (appContext == null) {
                C1159330gAK.LIZ(100001, "gecko_init", "context、 appId or deviceId is null");
                return;
            }
            GeckoConfig.Builder builder = new GeckoConfig.Builder(appContext);
            builder.accessKey(this.LJ);
            builder.appId(appId);
            builder.deviceId(this.LIZLLL);
            builder.host("gecko.zijieapi.com");
            if (appInfo == null || (str = appInfo.LIZJ) == null) {
                str = "0.0.0";
            }
            builder.appVersion(str);
            LuckyCatConfigManager luckyCatConfigManager4 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager4, "LuckyCatConfigManager.getInstance()");
            builder.resRootDir(new File(C827310WQs.LIZ(luckyCatConfigManager4.getAppContext())));
            builder.allLocalAccessKeys(this.LJ);
            builder.netStack((INetWork) new GeckoNetworkImpl());
            builder.setEnableSync(true);
            this.LIZ = GeckoClient.create(builder.build());
            C1159330gAK.LIZIZ("gecko_init");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.off.LuckyCatGeckoClient", "ingeccli", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initNormalGeckoClient() error: ");
            sb.append(e.getLocalizedMessage());
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initNormalGeckoClient() error: ");
            sb2.append(e.getLocalizedMessage());
            C1160410gC4.LIZIZ("LuckyCatGeckoClient", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initNormalGeckoClient() error: ");
            sb3.append(e.getLocalizedMessage());
            C1159330gAK.LIZ(100005, "gecko_init", StringBuilderCache.release(sb3));
        }
    }

    @Override // X.InterfaceC1156210g5I
    public final String LIZIZ(String str) {
        String strValueOf;
        LJI();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.LJ)) {
            return "";
        }
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        Long latestChannelVersion = ResLoadUtils.getLatestChannelVersion(new File(C827310WQs.LIZ(luckyCatConfigManager.getAppContext())), this.LJ, str);
        if (latestChannelVersion == null || (strValueOf = String.valueOf(latestChannelVersion.longValue())) == null) {
            strValueOf = "";
        }
        if (TextUtils.isEmpty(strValueOf)) {
            return "";
        }
        return strValueOf;
    }

    @Override // X.InterfaceC1156210g5I
    public final String getGeckoOfflinePath(String str) {
        String strGroup;
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        List<String> listLJI = this.LJFF.LJI();
        if (listLJI == null) {
            listLJI = new ArrayList<>();
        }
        if (listLJI.isEmpty()) {
            return null;
        }
        Iterator<String> it = listLJI.iterator();
        String strGroup2 = null;
        while (true) {
            if (it.hasNext()) {
                String next = it.next();
                if (!TextUtils.isEmpty(next)) {
                    try {
                        new StringBuilder();
                        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(O.C(next, "/(([^/]+)/([^?]*))")).matcher(path);
                        if (matcher.find() && matcher.groupCount() == 3) {
                            strGroup2 = matcher.group(2);
                            strGroup = matcher.group(3);
                            break;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.off.LuckyCatGeckoClient", "ggecoffpat", "java/lang/Throwable", ProfileManager.VERSION);
                        th.toString();
                    }
                }
            } else {
                strGroup = null;
                break;
            }
        }
        if (TextUtils.isEmpty(strGroup2) || TextUtils.isEmpty(strGroup)) {
            return null;
        }
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        String strLIZ = C827310WQs.LIZ(luckyCatConfigManager.getAppContext());
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        String channelPath = ResLoadUtils.getChannelPath(new File(strLIZ), this.LJ, strGroup2);
        if (TextUtils.isEmpty(channelPath)) {
            return null;
        }
        File file = new File(channelPath, strGroup);
        if (!file.exists()) {
            return null;
        }
        return file.getAbsolutePath();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v1, types: [X.0g72, com.bytedance.geckox.listener.GeckoUpdateListener] */
    @Override // X.InterfaceC1156210g5I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.offline.LuckyCatGeckoClient.LIZJ(java.lang.String):boolean");
    }

    @Override // X.InterfaceC1156210g5I
    public final void LIZ(final List list, final C1156180g5F c1156180g5F) throws Exception {
        Object objCreateFailure;
        LJI();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            CheckRequestBodyModel.TargetChannel targetChannel = new CheckRequestBodyModel.TargetChannel();
            targetChannel.channelName = str;
            arrayList.add(targetChannel);
        }
        linkedHashMap.put(this.LJ, arrayList);
        GeckoClient geckoClient = this.LIZ;
        if (geckoClient != null) {
            C1156240g5L.LIZ("start update gecko");
            try {
                GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
                Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
                objCreateFailure = Boolean.valueOf(geckoGlobalManagerInst.isGeckoEnable());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.off.LuckyCatGeckoClient", "tryUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.TRUE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
            if (zBooleanValue) {
                this.LIZIZ.incrementAndGet();
            }
            try {
                geckoClient.checkUpdateMulti("default", LJFF(), linkedHashMap, new GeckoUpdateListener() { // from class: X.0g73
                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdateFinish() {
                        super.onUpdateFinish();
                        this.LIZ.LIZIZ.decrementAndGet();
                        C1156240g5L.LIZ("gecko update finished");
                        this.LIZ.getClass();
                        LuckyCatGeckoClient.LJ();
                        InterfaceC1157320g75 interfaceC1157320g75 = c1156180g5F;
                        if (interfaceC1157320g75 != null) {
                            interfaceC1157320g75.LJJL();
                        }
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                        String channel;
                        InterfaceC1157320g75 interfaceC1157320g75;
                        super.onLocalNewestVersion(localPackageModel);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLocalNewestVersion. ");
                        Long lValueOf = null;
                        if (localPackageModel != null) {
                            channel = localPackageModel.getChannel();
                        } else {
                            channel = null;
                        }
                        sb.append(channel);
                        sb.append(' ');
                        if (localPackageModel != null) {
                            lValueOf = Long.valueOf(localPackageModel.getLatestVersion());
                        }
                        sb.append(lValueOf);
                        C1156240g5L.LIZ(StringBuilderCache.release(sb));
                        if (localPackageModel != null && (interfaceC1157320g75 = c1156180g5F) != null) {
                            interfaceC1157320g75.LIZ(localPackageModel.getLatestVersion(), localPackageModel.getChannel());
                        }
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.off.LuckyCatGeckoClient", "tryUpdate", "java/lang/Exception", ProfileManager.VERSION);
                if (zBooleanValue) {
                    this.LIZIZ.decrementAndGet();
                }
                throw e;
            }
        }
        C1159330gAK.LIZIZ("gecko_update");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryUpdate channels: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null));
        C1160410gC4.LIZJ("LuckyCatGeckoClient", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1156210g5I
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse webResourceResponseLIZ;
        List<String> listLJI;
        C1157310g74 c1157310g74 = this.LIZJ;
        if (c1157310g74.LIZ == null) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            Context appContext = luckyCatConfigManager.getAppContext();
            if (appContext != null) {
                if (TextUtils.isEmpty(c1157310g74.LIZIZ)) {
                    C1160410gC4.LIZJ("luckycat_offline", "initDefaultWebOffline failed: null accessKey");
                } else {
                    LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                    String deviceId = luckyCatConfigManager2.getDeviceId();
                    if (TextUtils.isEmpty(deviceId)) {
                        C1160410gC4.LIZJ("luckycat_offline", "initDefaultWebOffline failed: null deviceId");
                    } else {
                        ArrayList arrayList = new ArrayList();
                        LuckyCatConfigManager luckyCatConfigManager3 = LuckyCatConfigManager.getInstance();
                        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager3, "LuckyCatConfigManager.getInstance()");
                        Uri uriFromFile = Uri.fromFile(new File(C827310WQs.LIZ(luckyCatConfigManager3.getAppContext())));
                        Intrinsics.checkExpressionValueIsNotNull(uriFromFile, "Uri.fromFile(File(LuckyC…elper.getGeckoBaseDir()))");
                        arrayList.add(uriFromFile);
                        ArrayList arrayList2 = new ArrayList();
                        C1156270g5O defaultGeckoConfigInfo = C1156280g5P.b.getDefaultGeckoConfigInfo();
                        if (defaultGeckoConfigInfo != null && (listLJI = defaultGeckoConfigInfo.LJI()) != null) {
                            Iterator<T> it = listLJI.iterator();
                            while (it.hasNext()) {
                                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next());
                                Intrinsics.checkExpressionValueIsNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "Pattern.compile(it)");
                                arrayList2.add(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
                            }
                        }
                        C1540570q5E c1540570q5E = new C1540570q5E(appContext);
                        c1540570q5E.LIZIZ = c1157310g74.LIZIZ;
                        c1540570q5E.LJIIJ = "CN";
                        c1540570q5E.LJI = arrayList2;
                        c1540570q5E.LJII = arrayList;
                        c1540570q5E.LJIIIIZZ = deviceId;
                        c1540570q5E.LJIIIZ = "gecko.zijieapi.com";
                        c1157310g74.LIZ = new C1554810qSC(new C1540590q5G(c1540570q5E));
                    }
                }
            }
        }
        C1554810qSC c1554810qSC = c1157310g74.LIZ;
        if (c1554810qSC != null) {
            webResourceResponseLIZ = c1554810qSC.LIZ(webView, str);
        } else {
            webResourceResponseLIZ = null;
        }
        LuckyCatConfigManager luckyCatConfigManager4 = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager4, "LuckyCatConfigManager.getInstance()");
        if (luckyCatConfigManager4.isDebug() && webResourceResponseLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url : ");
            sb.append(str);
            sb.append(" response : ");
            sb.append(webResourceResponseLIZ);
            C1159330gAK.LIZJ("gecko_load", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("url : ");
        sb2.append(str);
        sb2.append(" response : ");
        sb2.append(webResourceResponseLIZ);
        StringBuilderCache.release(sb2);
        return webResourceResponseLIZ;
    }

    public LuckyCatGeckoClient(String str, String str2, C1156270g5O c1156270g5O) {
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = c1156270g5O;
        this.LIZJ = new C1157310g74(str2);
    }
}
