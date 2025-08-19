package com.minigame.merge.miniapp.lynx;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.tt.miniapp.lynx.EventSubscriber;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.MiniGameBulletStartUpParam;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface BdpGameBulletService extends IBdpService {
    String closeMiniAppDynamicContainer(String str);

    void ensureEnvInit(Application application);

    Class<? extends Activity> getBulletContainerActivityClass();

    String getGeckoAccessKey();

    void handleBulletCardTagClick(ViewGroup viewGroup, View view);

    void openCommonBulletContainer(Context context, String str);

    void openMiniGameDynamicContainer(BdpAppContext bdpAppContext, MiniGameBulletStartUpParam miniGameBulletStartUpParam, IBulletLifecycleListener iBulletLifecycleListener);

    void publishBulletEvent(boolean z, String str, JSONObject jSONObject);

    void registerEventSubscriber(String str, String str2, EventSubscriber eventSubscriber);

    boolean supportBullet();

    boolean unregisterEventSubscriber(String str, String str2);
}
