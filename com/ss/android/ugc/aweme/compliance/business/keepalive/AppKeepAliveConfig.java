package com.ss.android.ugc.aweme.compliance.business.keepalive;

import X.C02HZ;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes14.dex */
public final class AppKeepAliveConfig {

    @SerializedName("forbidden_services")
    public final Map<String, String> forbiddenServiceList;

    @SerializedName("is_forbidden")
    public final boolean isForbidden;

    @SerializedName("is_forbidden_account")
    public final boolean isForbiddenAccount;

    @SerializedName("is_forbidden_push")
    public final boolean isForbiddenPush;

    @SerializedName("is_forbidden_sticky_service")
    public final boolean isForbiddenStickyService;

    @SerializedName("is_forbidden_ttwebview")
    public final boolean isForbiddenTTWebview;

    @SerializedName("is_init_anti_survival_sdk")
    public final boolean isInitAntiSurvivalSDK;

    @SerializedName("service_whitelist")
    public final List<String> whiteList;

    public AppKeepAliveConfig() {
        this(false, false, false, false, false, false, null, null, 255, null);
    }

    public final Map<String, String> getForbiddenServiceList() {
        return this.forbiddenServiceList;
    }

    public final List<String> getWhiteList() {
        return this.whiteList;
    }

    public final boolean isForbidden() {
        return this.isForbidden;
    }

    public final boolean isForbiddenAccount() {
        return this.isForbiddenAccount;
    }

    public final boolean isForbiddenPush() {
        return this.isForbiddenPush;
    }

    public final boolean isForbiddenStickyService() {
        return this.isForbiddenStickyService;
    }

    public final boolean isForbiddenTTWebview() {
        return this.isForbiddenTTWebview;
    }

    public final boolean isInitAntiSurvivalSDK() {
        return this.isInitAntiSurvivalSDK;
    }

    public AppKeepAliveConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, List<String> list, Map<String, String> map) {
        this.isForbidden = z;
        this.isForbiddenPush = z2;
        this.isForbiddenTTWebview = z3;
        this.isForbiddenAccount = z4;
        this.isForbiddenStickyService = z5;
        this.isInitAntiSurvivalSDK = z6;
        this.whiteList = list;
        this.forbiddenServiceList = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppKeepAliveConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            AppKeepAliveConfig appKeepAliveConfig = C02HZ.LIZ;
            z = C02HZ.LIZIZ;
        }
        if ((i & 2) != 0) {
            AppKeepAliveConfig appKeepAliveConfig2 = C02HZ.LIZ;
            z2 = C02HZ.LIZIZ;
        }
        if ((i & 4) != 0) {
            AppKeepAliveConfig appKeepAliveConfig3 = C02HZ.LIZ;
            z3 = C02HZ.LIZIZ;
        }
        if ((i & 8) != 0) {
            AppKeepAliveConfig appKeepAliveConfig4 = C02HZ.LIZ;
            z4 = C02HZ.LIZIZ;
        }
        if ((i & 16) != 0) {
            AppKeepAliveConfig appKeepAliveConfig5 = C02HZ.LIZ;
            z5 = C02HZ.LIZIZ;
        }
        if ((i & 32) != 0) {
            AppKeepAliveConfig appKeepAliveConfig6 = C02HZ.LIZ;
            z6 = C02HZ.LIZIZ;
        }
        this(z, z2, z3, z4, z5, z6, (i & 64) != 0 ? null : list, (i & 128) != 0 ? MapsKt__MapsKt.mapOf(TuplesKt.to("com.bytedance.common.process.service.CrossProcessServiceForMain", ""), TuplesKt.to("com.bytedance.apm6.traffic.TrafficTransportService", ""), TuplesKt.to("com.a.b.SmpReceiver1", "push"), TuplesKt.to("com.ss.android.ugc.aweme.impl.downgrade.notice.MainProcessWsChannelService", ""), TuplesKt.to("com.bytedance.common.process.service.CrossProcessServiceForPush", "push"), TuplesKt.to("com.ss.android.ugc.aweme.tile.PublishTileService", ""), TuplesKt.to("com.ss.android.newmedia.redbadge.RedbadgeHandler", ""), TuplesKt.to("com.bytedance.sdk.account.sync.AccountSyncService", "push"), TuplesKt.to("com.ss.android.socialbase.downloader.notification.DownloadNotificationService", ""), TuplesKt.to("com.ss.android.ugc.aweme.impl.ListenMainProcessService", "push"), TuplesKt.to("com.bytedance.push.alliance.partner.Service1", "push"), TuplesKt.to("com.bytedance.common.process.service.CrossProcessServiceForSmp", "push"), TuplesKt.to("com.ss.android.message.PushJobService", "push"), TuplesKt.to("com.heytap.msp.push.service.DataMessageCallbackService", ""), TuplesKt.to("com.ss.android.socialbase.downloader.downloader.DownloadService", ""), TuplesKt.to("com.bytedance.push.service.PushServiceProcessService", "pushservice"), TuplesKt.to("com.bytedance.common.wschannel.server.WsChannelService", "push"), TuplesKt.to("com.aweme.storage.CompatJobService", "")) : map);
    }
}
