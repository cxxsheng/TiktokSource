package com.bytedance.timon.network.appmode.v2;

import X.C1242550iKY;
import X.InterfaceC1242780iKv;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextServiceImpl;
import com.bytedance.timon.scenecontext.api.ISceneContextService;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.providers.DataProviderType;
import com.bytedance.timonbase.v2.kit.providers.IDataProvider;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SceneContextPageCodeProvider implements IDataProvider {
    public static volatile SceneContextPageCodeProvider LIZ;

    public static SceneContextPageCodeProvider LIZLLL() {
        if (LIZ == null) {
            synchronized (SceneContextPageCodeProvider.class) {
                if (LIZ == null) {
                    LIZ = new SceneContextPageCodeProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String LIZJ(Object obj) {
        return null;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String getKey() {
        return "scene_context_page_code";
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final HookType LIZ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final DataProviderType type() {
        return DataProviderType.LAZY;
    }

    public static String LJ(String str) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (str != null) {
            try {
                Field field = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getField("_tmPageCode");
                Intrinsics.checkExpressionValueIsNotNull(field, "clazz.getField(\"_tmPageCode\")");
                Object obj = field.get(null);
                if (obj != null) {
                    String string = obj.toString();
                    if (string != null) {
                        return string;
                    }
                    return "";
                }
                return "";
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.n.appmode.v2.SceneContextPageCodeProvider", "getPageCode", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final Object LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        SceneInfoNode currentActivity;
        SceneInfoNode currentFragment;
        SceneInfoNode sceneInfoNodeLIZLLL;
        String name;
        String name2;
        String name3;
        if (!SceneContextServiceImpl.LJI().enable()) {
            return null;
        }
        ISceneContextService iSceneContextServiceLJI = SceneContextServiceImpl.LJI();
        if (iSceneContextServiceLJI != null) {
            currentActivity = iSceneContextServiceLJI.getCurrentActivity();
        } else {
            currentActivity = null;
        }
        ISceneContextService iSceneContextServiceLJI2 = SceneContextServiceImpl.LJI();
        if (iSceneContextServiceLJI2 != null) {
            currentFragment = iSceneContextServiceLJI2.getCurrentFragment();
        } else {
            currentFragment = null;
        }
        ISceneContextService iSceneContextServiceLJI3 = SceneContextServiceImpl.LJI();
        if (iSceneContextServiceLJI3 != null) {
            sceneInfoNodeLIZLLL = iSceneContextServiceLJI3.LIZLLL();
        } else {
            sceneInfoNodeLIZLLL = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        if (currentActivity != null) {
            name = currentActivity.getName();
        } else {
            name = null;
        }
        sb.append(LJ(name));
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        if (currentFragment != null) {
            name2 = currentFragment.getName();
        } else {
            name2 = null;
        }
        sb3.append(LJ(name2));
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease3);
        sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        String strRelease4 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease4);
        if (sceneInfoNodeLIZLLL != null) {
            name3 = sceneInfoNodeLIZLLL.getName();
        } else {
            name3 = null;
        }
        sb5.append(LJ(name3));
        String strRelease5 = StringBuilderCache.release(sb5);
        if (TextUtils.equals(strRelease5, ",,")) {
            return null;
        }
        return strRelease5;
    }
}
