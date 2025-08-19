package com.bytedance.minigame.mix;

import X.C0J29;
import X.C0J2A;
import X.C0J5K;
import X.C472290IXg;
import X.C472300IXh;
import X.C472370IXo;
import X.C473250IaO;
import X.C473750IbC;
import X.C484670Iso;
import X.C485550IuE;
import X.C485560IuF;
import X.C486830IwI;
import X.C489900J2z;
import X.InterfaceC485580IuH;
import X.InterfaceC485590IuI;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.UnityGameAbilityServiceImpl;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchTask;
import com.bytedance.minigame.cloudgame.UnityCloudGameAbility;
import com.bytedance.minigame.common.engine.UnityJsEngine;
import com.bytedance.minigame.nativegame.UnityNativeGameAbility;
import com.bytedance.minigame.webglgame.UnityWebGlGameAbility;
import com.bytedance.minigame.webglgame.loader.StarkLoader;
import com.bytedance.minigame.webglgame.service.exit.ScGameEventServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.mix.IUnityMixService;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.game.IUnityGameAbilityService;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.ScGameEventService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.util.TimeMeter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class UnityMixService extends IUnityMixService {
    public static final Companion Companion = new Companion();
    public String innerToken;

    public static final class Companion {
    }

    @Override // com.minigame.merge.miniapp.mix.IUnityMixService
    public boolean consumerBackPress() {
        Iterator it = ((CopyOnWriteArrayList) C485560IuF.LIZ.LIZ).iterator();
        while (it.hasNext()) {
            if (((InterfaceC485580IuH) it.next()).onBackPressed()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.minigame.merge.miniapp.mix.IUnityMixService
    public String getInnerTokenWithParam() throws NoSuchAlgorithmException {
        String str = this.innerToken;
        if (str != null && str.length() != 0) {
            return this.innerToken;
        }
        String innerTokenInternal = getInnerTokenInternal();
        this.innerToken = innerTokenInternal;
        return innerTokenInternal;
    }

    @Override // com.minigame.merge.miniapp.mix.IUnityMixService
    public Chain<Event> requirePlugin() {
        return ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().join(new ALambdaS948S0100000_11(this, 297)).certain(AFLambdaS473S0000000_11.get$arr$(7));
    }

    private final String getInnerTokenInternal() throws NoSuchAlgorithmException {
        try {
            String appId = getAppContext().e.getAppId();
            if (appId == null) {
                appId = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(appId);
            sb.append(System.currentTimeMillis() / 1000.0d);
            String strRelease = StringBuilderCache.release(sb);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = strRelease.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] hashBytes = messageDigest.digest(bytes);
            StringBuilder sb2 = new StringBuilder();
            Intrinsics.checkNotNullExpressionValue(hashBytes, "hashBytes");
            for (byte b : hashBytes) {
                String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb2.append(str);
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.mix1.UnityMixService", "getInnerTokenInternal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getInnerTokenWithParam error:");
            sb3.append(e.getMessage());
            BdpLogger.e("UnityMixServiceImpl", StringBuilderCache.release(sb3));
            return "";
        }
    }

    @Override // com.minigame.merge.miniapp.mix.IUnityMixService
    public void setIsNewUser(boolean z) {
        C489900J2z.LIZ().LIZLLL(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityMixService(C484670Iso bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.innerToken = "";
    }

    @Override // com.minigame.merge.miniapp.mix.IUnityMixService
    public void enterBackground(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            C486830IwI.LIZ.LIZ(fragmentActivity, getAppContext());
        }
    }

    @Override // com.minigame.merge.miniapp.mix.IUnityMixService
    public void enterForeground(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            C486830IwI.LIZ.LIZIZ(fragmentActivity, getAppContext());
        }
    }

    @Override // com.minigame.merge.miniapp.mix.IUnityMixService
    public boolean startActivity(Intent intent) throws JSONException {
        Uri data;
        Object obj;
        if (intent != null && (data = intent.getData()) != null) {
            String string = data.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
            String action = intent.getAction();
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread().getName(), "UnityMain") && string.length() != 0 && action != null && Intrinsics.areEqual(action, "android.intent.action.VIEW")) {
                Object objLIZ = C472370IXo.LIZ("enable_open_url", Boolean.FALSE);
                Intrinsics.checkNotNullExpressionValue(objLIZ, "get(UCDefaultConfig.ENABLE_OPEN_URL, false)");
                if (((Boolean) objLIZ).booleanValue()) {
                    C484670Iso appContext = getAppContext();
                    String string2 = data.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "uri.toString()");
                    C473750IbC.LJII(appContext, string2, false);
                    return false;
                }
                JSONArray jSONArray = (JSONArray) C472370IXo.LIZ("open_url_white_list", new JSONArray());
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    try {
                        obj = jSONArray.get(i);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.mix1.UnityMixService", "stac", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) obj, false, 2, (Object) null)) {
                        C473750IbC.LJII(getAppContext(), string, false);
                        return false;
                    }
                    continue;
                }
                C484670Iso appContext2 = getAppContext();
                String string3 = data.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "uri.toString()");
                C473750IbC.LJII(appContext2, string3, true);
                return true;
            }
        }
        return false;
    }

    @Override // com.minigame.merge.miniapp.mix.IUnityMixService
    public void registerNativeSCConfig(JsScopedContext ctx, MetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        StarkLoader.INSTANCE.registerNativeSCConfigForMixEngine(ctx, metaInfo);
    }

    @Override // com.minigame.merge.miniapp.mix.IUnityMixService
    public void updateEngineStatus(C0J2A c0j2a, boolean z) {
        if (c0j2a instanceof UnityWebGlGameAbility) {
            if (z) {
                UnityJsEngine webGlEngine = ((UnityWebGlGameAbility) c0j2a).getWebGlEngine();
                if (webGlEngine != null) {
                    webGlEngine.onResume();
                    return;
                }
                return;
            }
            UnityJsEngine webGlEngine2 = ((UnityWebGlGameAbility) c0j2a).getWebGlEngine();
            if (webGlEngine2 == null) {
                return;
            }
            webGlEngine2.onPause();
        }
    }

    @Override // com.minigame.merge.miniapp.mix.IUnityMixService
    public void registerUnityService(C0J2A c0j2a, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LaunchTask launchTask = LaunchTask.INSTANCE;
        launchTask.onCreateTimeline(getAppContext());
        launchTask.initServiceMap(getAppContext());
        launchTask.launchRegisterService(getAppContext());
        UnityGameAbilityServiceImpl unityGameAbilityServiceImpl = new UnityGameAbilityServiceImpl(getAppContext());
        unityGameAbilityServiceImpl.setUnityAbility(c0j2a);
        getAppContext().registerService(IUnityGameAbilityService.class, unityGameAbilityServiceImpl);
        getAppContext().registerService(ScGameEventService.class, new ScGameEventServiceImpl(getAppContext(), new ALambdaS842S0100000_11(callback, (Function0<Unit>) 345)));
    }

    private final C0J2A createCloudAbility(MiniAppFileDao miniAppFileDao, int i, InterfaceC485590IuI interfaceC485590IuI, Function0<Unit> function0) {
        return new UnityCloudGameAbility(getAppContext(), miniAppFileDao, C472290IXg.LIZIZ(miniAppFileDao), i, ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).getMiniGameView().getRootLayout(), new ALambdaS842S0100000_11(interfaceC485590IuI, 343), new ALambdaS895S0100000_11(interfaceC485590IuI, 57), function0);
    }

    public final C0J2A createNativeAbility(MiniAppFileDao fileDao, C472300IXh gameEngineInfo, Function1<? super TimeMeter, Unit> jsLoadSucceedCallback, Function1<? super Integer, Unit> firstFrameCallback) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        Intrinsics.checkNotNullParameter(jsLoadSucceedCallback, "jsLoadSucceedCallback");
        Intrinsics.checkNotNullParameter(firstFrameCallback, "firstFrameCallback");
        return new UnityNativeGameAbility(getAppContext(), fileDao, gameEngineInfo, ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).getMiniGameView().getRootLayout(), jsLoadSucceedCallback, firstFrameCallback);
    }

    private final C0J2A createWebGlAbility(MiniAppFileDao miniAppFileDao, C472300IXh c472300IXh, Function1<? super TimeMeter, Unit> function1, Function2<? super Throwable, ? super TimeMeter, Unit> function2, Function1<? super Integer, Unit> function12) {
        C0J5K rootLayout = ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).getMiniGameView().getRootLayout();
        C484670Iso appContext = getAppContext();
        Intrinsics.checkNotNull(c472300IXh);
        return new UnityWebGlGameAbility(appContext, miniAppFileDao, c472300IXh, rootLayout, new ALambdaS895S0100000_11(function12, (Function1<? super View, Unit>) 58), new ALambdaS895S0100000_11(this, 59), new ALambdaS895S0100000_11(function1, (Function1<? super View, Unit>) 60), new ALambdaS948S0100000_11((Function2) function2, 296));
    }

    public final C0J2A createLocalAbility(MiniAppFileDao miniAppFileDao, C472300IXh c472300IXh, Function1<? super TimeMeter, Unit> function1, Function2<? super Throwable, ? super TimeMeter, Unit> function2, Function1<? super Integer, Unit> function12) {
        Integer numValueOf;
        boolean zIsNativeGame = ((IUnityGameManagerService) getAppContext().getService(IUnityGameManagerService.class)).isNativeGame();
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createLocalAbility: name:");
        sb.append(getAppContext().e.getAppName());
        sb.append(" engine:");
        sb.append(c472300IXh.LIZIZ);
        sb.append(", ");
        sb.append(c472300IXh.LIZ);
        sb.append(", mixType:");
        MetaInfo metaInfo = getAppContext().e.getMetaInfo();
        if (metaInfo != null) {
            numValueOf = Integer.valueOf(metaInfo.mixType);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" isNativeGame:");
        sb.append(zIsNativeGame);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("UnityMixServiceImpl", objArr);
        if (zIsNativeGame) {
            return createNativeAbility(miniAppFileDao, c472300IXh, function1, function12);
        }
        return createWebGlAbility(miniAppFileDao, c472300IXh, function1, function2, function12);
    }

    private final C0J2A createCloudPlusAbility(MiniAppFileDao miniAppFileDao, C472300IXh c472300IXh, InterfaceC485590IuI interfaceC485590IuI, Function1<? super TimeMeter, Unit> function1, Function2<? super Throwable, ? super TimeMeter, Unit> function2, Function1<? super Integer, Unit> function12) {
        C0J2A c0j2aCreateLocalAbility = createLocalAbility(miniAppFileDao, c472300IXh, function1, function2, function12);
        C0J2A c0j2aCreateCloudAbility = createCloudAbility(miniAppFileDao, 2, interfaceC485590IuI, new ALambdaS285S0300000_11(interfaceC485590IuI, c0j2aCreateLocalAbility, this, 18));
        C484670Iso appContext = getAppContext();
        Intrinsics.checkNotNull(c0j2aCreateLocalAbility);
        return new C0J29(appContext, miniAppFileDao, c472300IXh, c0j2aCreateCloudAbility, c0j2aCreateLocalAbility);
    }

    @Override // com.minigame.merge.miniapp.mix.IUnityMixService
    public C0J2A createUnityGameAbility(final MiniAppFileDao miniAppFileDao, LaunchData launchData, SchemaInfo schemaEntity, final InterfaceC485590IuI cloudAbilityProvider, final Function1<? super TimeMeter, Unit> jsLoadSucceedCallback, final Function2<? super Throwable, ? super TimeMeter, Unit> jsCoreLoadFailed, final Function1<? super Integer, Unit> firstFrameCallback) {
        Intrinsics.checkNotNullParameter(miniAppFileDao, "miniAppFileDao");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(cloudAbilityProvider, "cloudAbilityProvider");
        Intrinsics.checkNotNullParameter(jsLoadSucceedCallback, "jsLoadSucceedCallback");
        Intrinsics.checkNotNullParameter(jsCoreLoadFailed, "jsCoreLoadFailed");
        Intrinsics.checkNotNullParameter(firstFrameCallback, "firstFrameCallback");
        final C472300IXh c472300IXhLIZIZ = C472290IXg.LIZIZ(miniAppFileDao);
        if (((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            ((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).getFeedGameEngineService().setMetaReady();
            return createLocalAbility(miniAppFileDao, c472300IXhLIZIZ, jsLoadSucceedCallback, jsCoreLoadFailed, firstFrameCallback);
        }
        if (C489900J2z.LIZ().LJIILL()) {
            C473250IaO.LIZIZ = launchData.getStartTimestamp();
            if (C489900J2z.LIZ().LJIIZILJ()) {
                return createCloudAbility(miniAppFileDao, 3, cloudAbilityProvider, new Function0<Unit>() { // from class: com.bytedance.minigame.mix.UnityMixService.createUnityGameAbility.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ((C485550IuE) cloudAbilityProvider).LIZ.mGameAbility = this.createLocalAbility(miniAppFileDao, c472300IXhLIZIZ, jsLoadSucceedCallback, jsCoreLoadFailed, firstFrameCallback);
                        return Unit.INSTANCE;
                    }
                });
            }
            return createCloudPlusAbility(miniAppFileDao, c472300IXhLIZIZ, cloudAbilityProvider, jsLoadSucceedCallback, jsCoreLoadFailed, firstFrameCallback);
        }
        return createLocalAbility(miniAppFileDao, c472300IXhLIZIZ, jsLoadSucceedCallback, jsCoreLoadFailed, firstFrameCallback);
    }
}
