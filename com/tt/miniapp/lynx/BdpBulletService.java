package com.tt.miniapp.lynx;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.lynx.tasm.behavior.Behavior;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpBulletService extends IBdpService {
    String closeMiniAppDynamicContainer(String str);

    void ensureEnvInit(Application application);

    Class<? extends Activity> getBulletContainerActivityClass();

    String getGeckoAccessKey();

    List<Behavior> getLynxBehaviors();

    Class<? extends Activity> getMiniAppBulletActivityClass();

    void handleBulletCardTagClick(ViewGroup viewGroup, View view);

    void openCommonBulletContainer(Context context, String str);

    void openMiniAppDynamicContainer(BdpAppContext bdpAppContext, StartUpParam startUpParam, IBulletLifecycleListener iBulletLifecycleListener);

    void preloadAndPrefetch(String str, int i, String str2, Boolean bool);

    void publishBulletEvent(boolean z, String str, JSONObject jSONObject);

    void registerDynamicContainerEvent(String str, EventSubscriber eventSubscriber);

    void registerEventSubscriber(String str, String str2, EventSubscriber eventSubscriber);

    boolean supportBullet();

    void transmitNative2TmaEvent(BdpAppContext bdpAppContext, String str, Lazy<String> lazy, boolean z, String str2);

    void triggerStrategos(BdpAppContext bdpAppContext);

    boolean unregisterEventSubscriber(String str, String str2);

    public static final class DefaultImpls {
        public static boolean supportBullet(BdpBulletService bdpBulletService) {
            return false;
        }

        public static void triggerStrategos(BdpBulletService bdpBulletService, BdpAppContext appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
        }

        public static /* synthetic */ void preloadAndPrefetch$default(BdpBulletService bdpBulletService, String str, int i, String str2, Boolean bool, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    i = 1;
                }
                if ((i2 & 8) != 0) {
                    bool = null;
                }
                bdpBulletService.preloadAndPrefetch(str, i, str2, bool);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preloadAndPrefetch");
        }

        public static /* synthetic */ void transmitNative2TmaEvent$default(BdpBulletService bdpBulletService, BdpAppContext bdpAppContext, String str, Lazy lazy, boolean z, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    z = true;
                }
                if ((i & 16) != 0) {
                    str2 = null;
                }
                bdpBulletService.transmitNative2TmaEvent(bdpAppContext, str, lazy, z, str2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transmitNative2TmaEvent");
        }
    }
}
