package com.tt.miniapp.lynx;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.lynx.tasm.behavior.Behavior;
import com.tt.miniapp.lynx.BdpBulletService;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpBulletServiceImpl implements BdpBulletService {
    @Override // com.tt.miniapp.lynx.BdpBulletService
    public String closeMiniAppDynamicContainer(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        return null;
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void ensureEnvInit(Application applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public Class<? extends Activity> getBulletContainerActivityClass() {
        return null;
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public String getGeckoAccessKey() {
        return "";
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public Class<? extends Activity> getMiniAppBulletActivityClass() {
        return null;
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void handleBulletCardTagClick(ViewGroup containerView, View view) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void openCommonBulletContainer(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void openMiniAppDynamicContainer(BdpAppContext context, StartUpParam startUpParam, IBulletLifecycleListener iBulletLifecycleListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void preloadAndPrefetch(String condition, int i, String schema, Boolean bool) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void publishBulletEvent(boolean z, String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void registerDynamicContainerEvent(String eventName, EventSubscriber listener) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void registerEventSubscriber(String str, String eventName, EventSubscriber listener) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void transmitNative2TmaEvent(BdpAppContext bdpAppContext, String eventName, Lazy<String> data, boolean z, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public boolean unregisterEventSubscriber(String str, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return false;
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public List<Behavior> getLynxBehaviors() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public boolean supportBullet() {
        return BdpBulletService.DefaultImpls.supportBullet(this);
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void triggerStrategos(BdpAppContext bdpAppContext) {
        BdpBulletService.DefaultImpls.triggerStrategos(this, bdpAppContext);
    }
}
