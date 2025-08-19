package com.ss.android.ugc.aweme.plugin.xground.player.api;

import X.C789140Uqj;
import X.InterfaceC789150Uqk;
import android.content.Context;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public interface XGroundPlayerService {
    public static final Companion Companion = Companion.$$INSTANCE;

    CloudGameBizInterface createCloudGameBusiness(FragmentActivity fragmentActivity);

    CloudGamePlayer createCloudGamePlayer(FragmentActivity fragmentActivity, CloudGameInfo cloudGameInfo);

    XGroundPlayer createPlayer(FragmentActivity fragmentActivity, String str, boolean z, String str2, String str3, String str4, String str5, AuthListener authListener, PayListener payListener, PlayerListener playerListener, boolean z2);

    SeparateBizInterface createSeparateBusiness(Context context, CloudGameInfo cloudGameInfo);

    XplayManagerInterface createXplayManager();

    XplayViewInterface createXplayView(CloudGameBizInterface cloudGameBizInterface);

    Observable<CloudGameCollectEvent> getCloudGameCollectChangedEvent();

    void initSlardarMonitor();

    void initialize(Context context, String str, String str2);

    boolean isExistCloudGameInstance();

    void onSlardarEvent(String str, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3);

    /* loaded from: classes22.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static XGroundPlayerService instance;

        public final synchronized XGroundPlayerService get() {
            return getValidInstance();
        }

        public final synchronized XGroundPlayerService getValidInstance() {
            XGroundPlayerService xGroundPlayerServiceCreate;
            XGroundPlayerService xGroundPlayerService = instance;
            if (xGroundPlayerService != null && !(xGroundPlayerService instanceof Stub)) {
                ALog.i("XGroundPlayerService", "getValidInstance: instance != null");
                XGroundPlayerService xGroundPlayerService2 = instance;
                Intrinsics.checkNotNull(xGroundPlayerService2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService");
                return xGroundPlayerService2;
            }
            boolean z = false;
            IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
            if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null && iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.plugin.xground.player")) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getValidInstance: hasInstalledPlugin=");
            sb.append(z);
            ALog.i("XGroundPlayerService", StringBuilderCache.release(sb));
            XGroundPlayerService xGroundPlayerService3 = instance;
            if (xGroundPlayerService3 == null) {
                ALog.i("XGroundPlayerService", "getValidInstance: instance == null");
                xGroundPlayerServiceCreate = create(z);
                instance = xGroundPlayerServiceCreate;
                Intrinsics.checkNotNull(xGroundPlayerServiceCreate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService");
            } else if (z && (xGroundPlayerService3 instanceof Stub)) {
                ALog.i("XGroundPlayerService", "getValidInstance: instance is Stub");
                xGroundPlayerServiceCreate = create(z);
                instance = xGroundPlayerServiceCreate;
                Intrinsics.checkNotNull(xGroundPlayerServiceCreate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService");
            } else {
                ALog.i("XGroundPlayerService", "getValidInstance: instance is XGroundPlayerService");
                xGroundPlayerServiceCreate = instance;
                Intrinsics.checkNotNull(xGroundPlayerServiceCreate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService");
            }
            return xGroundPlayerServiceCreate;
        }

        public final void getAsync(final XGroundPlayerListener xGroundPlayerListener) {
            Intrinsics.checkNotNullParameter(xGroundPlayerListener, "xGroundPlayerListener");
            ALog.i("XGroundPlayerService", "getAsync");
            if (XGroundPlayerDependImpl.LJ().isPluginInstalled()) {
                ALog.i("XGroundPlayerService", "getAsync, exist");
                xGroundPlayerListener.LIZ(getValidInstance());
            } else {
                ALog.i("XGroundPlayerService", "getAsync, not exist");
                XGroundPlayerDependImpl.LJ().LIZ(false, new InterfaceC789150Uqk() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService$Companion$getAsync$1
                    @Override // X.InterfaceC789150Uqk
                    public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
                        C789140Uqj.LIZ(this, str, z, i);
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
                        C789140Uqj.LIZIZ(this, str, z);
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final void onFailed(String str, boolean z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFailed, ");
                        sb.append(str);
                        sb.append(", ");
                        sb.append(z);
                        ALog.i("XGroundPlayerService", StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final void onSuccess(String str, boolean z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onSuccess, ");
                        sb.append(str);
                        sb.append(", ");
                        sb.append(z);
                        ALog.i("XGroundPlayerService", StringBuilderCache.release(sb));
                        xGroundPlayerListener.LIZ(XGroundPlayerService.Companion.$$INSTANCE.getValidInstance());
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final void onFailed(String str, boolean z, int i) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFailed, ");
                        sb.append(str);
                        sb.append(", ");
                        sb.append(z);
                        sb.append(", ");
                        sb.append(i);
                        ALog.i("XGroundPlayerService", StringBuilderCache.release(sb));
                        xGroundPlayerListener.onFailed(i);
                    }
                });
            }
        }

        private final XGroundPlayerService create(boolean z) {
            if (!z) {
                ALog.i("XGroundPlayerService", "create: Plugin has not installed");
                XGroundPlayerDependImpl.LJ().LIZ(true, null);
                return new Stub();
            }
            try {
                ALog.i("XGroundPlayerService", "create: try create XGroundPlayerService");
                PluginMonitorEntrance.LIZ("com.ss.android.ugc.aweme.plugin.xground.player");
                Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.plugin.xground.player.XGroundPlayerServiceImpl").getField("INSTANCE").get(null);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService");
                return (XGroundPlayerService) obj;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.xg.pl.api.xgr5", "c", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("XGroundPlayerService", "create: Fail to create XGroundPlayerService");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create: e=");
                sb.append(Log.getStackTraceString(th));
                ALog.e("XGroundPlayerService", StringBuilderCache.release(sb));
                return new Stub();
            }
        }
    }

    public static final class Stub implements XGroundPlayerService {
        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService
        public final CloudGameBizInterface createCloudGameBusiness(FragmentActivity fragmentActivity) {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService
        public final CloudGamePlayer createCloudGamePlayer(FragmentActivity fragmentActivity, CloudGameInfo cloudGameInfo) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
            return null;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService
        public final XGroundPlayer createPlayer(FragmentActivity activity, String gameId, boolean z, String clickId, String str, String str2, String str3, AuthListener authListener, PayListener payListener, PlayerListener listener, boolean z2) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Intrinsics.checkNotNullParameter(clickId, "clickId");
            Intrinsics.checkNotNullParameter(listener, "listener");
            return null;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService
        public final XplayManagerInterface createXplayManager() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService
        public final XplayViewInterface createXplayView(CloudGameBizInterface cloudGameBizInterface) {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService
        public final void initSlardarMonitor() {
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService
        public final void initialize(Context context, String userId, String deviceId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService
        public final boolean isExistCloudGameInstance() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService
        public final Observable<CloudGameCollectEvent> getCloudGameCollectChangedEvent() {
            Observable<CloudGameCollectEvent> observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService
        public final SeparateBizInterface createSeparateBusiness(Context context, CloudGameInfo cloudGameInfo) {
            Intrinsics.checkNotNullParameter(context, "context");
            return null;
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService
        public void onSlardarEvent(String eventName, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSlardarEvent, ");
            sb.append(eventName);
            sb.append(", ");
            sb.append(map);
            sb.append(", ");
            sb.append(map2);
            sb.append(", ");
            sb.append(map3);
            ALog.i("STUB", StringBuilderCache.release(sb));
        }
    }

    /* loaded from: classes22.dex */
    public static final class DefaultImpls {
        public static void onSlardarEvent(XGroundPlayerService xGroundPlayerService, String eventName, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void onSlardarEvent$default(XGroundPlayerService xGroundPlayerService, String str, Map map, Map map2, Map map3, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    map = null;
                }
                if ((i & 4) != 0) {
                    map2 = null;
                }
                if ((i & 8) != 0) {
                    map3 = null;
                }
                xGroundPlayerService.onSlardarEvent(str, map, map2, map3);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSlardarEvent");
        }
    }
}
