package com.bytedance.minigame.bdp.unitycontainer.launch;

import X.C472290IXg;
import X.C472300IXh;
import X.C480960Imp;
import X.C484670Iso;
import X.C491680J9v;
import X.InterfaceC480990Ims;
import X.InterfaceC484260Is9;
import X.InterfaceC489530J1o;
import android.app.Activity;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.UnityGameActivity;
import com.bytedance.minigame.directplay.FeedUnityEngineService;
import com.bytedance.minigame.directplay.UnityGameActivityProxyHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GameInfo;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityGameManagerServiceImpl extends IUnityGameManagerService {
    public static final Companion Companion = new Companion();
    public final C484670Iso context;
    public WeakReference<InterfaceC480990Ims> proxyHelperWeakReference;
    public WeakReference<InterfaceC489530J1o> weakReference;

    public static final class Companion {
    }

    public final C484670Iso getContext() {
        return this.context;
    }

    @Override // com.minigame.merge.miniapphost.game.IUnityGameManagerService
    public InterfaceC484260Is9 createUnityEngineProxyHelper() {
        return new FeedUnityEngineService(this.context);
    }

    @Override // com.minigame.merge.miniapphost.game.IUnityGameManagerService
    public InterfaceC480990Ims createUnityGameActivityProxyHelper() {
        UnityGameActivityProxyHelper unityGameActivityProxyHelper = new UnityGameActivityProxyHelper(this.context);
        this.proxyHelperWeakReference = new WeakReference<>(unityGameActivityProxyHelper);
        return unityGameActivityProxyHelper;
    }

    @Override // com.minigame.merge.miniapphost.game.IUnityGameManagerService
    public GameEngineType getUnityWebGlEngineType() {
        return ((BdpUnityGameSdkService) BdpManager.getInst().getService(BdpUnityGameSdkService.class)).getUnityWebGLEngineType();
    }

    @Override // com.minigame.merge.miniapphost.game.IUnityGameManagerService
    public boolean isNativeGame() {
        return isNativeGame(getAppContext().getAppInfo().getMetaInfo());
    }

    @Override // com.minigame.merge.miniapphost.game.IUnityGameManagerService
    public void cleanOldUnityWebGLCache() {
        String appId;
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && metaInfo.mixType == 2 && (appId = getAppContext().getAppInfo().getAppId()) != null) {
            BdpPool.postIOQuickly(new ALambdaS187S1100000_11(appId, this, 5));
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        InterfaceC480990Ims interfaceC480990Ims;
        InterfaceC489530J1o interfaceC489530J1o;
        super.onDestroy();
        WeakReference<InterfaceC489530J1o> weakReference = this.weakReference;
        if (weakReference != null && (interfaceC489530J1o = weakReference.get()) != null) {
            interfaceC489530J1o.onDestroy();
        }
        WeakReference<InterfaceC480990Ims> weakReference2 = this.proxyHelperWeakReference;
        if (weakReference2 != null && (interfaceC480990Ims = weakReference2.get()) != null) {
            interfaceC480990Ims.contextDestroy();
            if (interfaceC480990Ims instanceof InterfaceC489530J1o) {
                ((InterfaceC489530J1o) interfaceC480990Ims).onDestroy();
            }
        }
    }

    @Override // com.minigame.merge.miniapphost.game.IUnityGameManagerService
    public void clearUnityGameCache() {
        if (isNativeGame()) {
            IAppInfo appInfo = getAppContext().getAppInfo();
            int engineCode = C472290IXg.LIZIZ.LIZJ.getEngineCode();
            String appId = appInfo.getAppId();
            if (!TextUtils.isEmpty(appId)) {
                String versionType = appInfo.getVersionType().name();
                String version = appInfo.getVersion();
                StarkGameManager starkGameManager = StarkGameManager.LIZ;
                Intrinsics.checkNotNull(appId);
                starkGameManager.getClass();
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(versionType, "versionType");
                Intrinsics.checkNotNullParameter(version, "version");
                GameInfo gameInfo = new GameInfo();
                gameInfo.setEngine(engineCode);
                gameInfo.setAppid(appId);
                gameInfo.setVersionType(versionType);
                gameInfo.setVersion(version);
                gameInfo.setAccessTime(System.currentTimeMillis());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Start clearUserInfo ");
                sb.append(gameInfo);
                BdpLogger.i("StarkClean", StringBuilderCache.release(sb));
                C480960Imp.LIZ(gameInfo).LJII();
                Activity currentActivity = getAppContext().getCurrentActivity();
                if (currentActivity != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(currentActivity.getPackageName());
                    sb2.append(".v2.playerprefs");
                    SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(currentActivity, StringBuilderCache.release(sb2), 0).edit();
                    editorEdit.clear();
                    editorEdit.commit();
                    return;
                }
                return;
            }
            return;
        }
        ((FileService) getAppContext().getService(FileService.class)).cleanTempDirAsync();
        C491680J9v.LIZLLL(((PathService) getAppContext().getService(PathService.class)).getCurrentContextUserDir());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityGameManagerServiceImpl(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.minigame.merge.miniapphost.game.IUnityGameManagerService
    public InterfaceC489530J1o createUnityGameActivityProxy(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UnityGameActivity unityGameActivity = new UnityGameActivity(this.context, activity);
        this.weakReference = new WeakReference<>(unityGameActivity);
        return unityGameActivity;
    }

    @Override // com.minigame.merge.miniapphost.game.IUnityGameManagerService
    public boolean isNativeGame(MetaInfo metaInfo) {
        if (metaInfo != null) {
            int i = metaInfo.mixType;
            if (i > 0) {
                if (i == 4 || i == 3) {
                    return true;
                }
                return false;
            }
            C472300IXh c472300IXh = C472290IXg.LIZ;
            int engineCode = C472290IXg.LIZIZ.LIZJ.getEngineCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentEngineVersion: ");
            sb.append(engineCode);
            BdpLogger.i("UnityGameManagerServiceImpl", StringBuilderCache.release(sb));
            if (engineCode != GameEngineVersion.UnityWebGL_Unity2019_4_4_LTS.getEngineCode() && engineCode != GameEngineVersion.GodotWebGL_3_x.getEngineCode()) {
                return true;
            }
            return false;
        }
        BdpLogger.i("UnityGameManagerServiceImpl", "isNativeGame, call invalid, metaInfo is null");
        return false;
    }
}
