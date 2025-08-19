package com.bytedance.im.core.internal;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.ICloudConfig;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.proto.Config;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public class CloudConfig extends MultiInstanceBaseObject implements ICloudConfig {
    public boolean a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public long f;
    public long g;
    public int h;
    public float i;
    public boolean j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final ConcurrentHashMap<Integer, Boolean> f7839m;

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final int getConversationMsgRepairCount() {
        return this.h;
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final long getConversationMsgRepairInterval() {
        return this.f;
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final float getConversationMsgRepairRatio() {
        return this.i;
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final long getConversationMsgRepairStart() {
        return this.g;
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final long getDefaultPollingMsgInterval() {
        return this.d;
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final long getP2PMinInterval() {
        return this.k;
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final long getRecentMsgInterval() {
        return this.l;
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final boolean isP2PEnabled() {
        return this.j;
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final boolean isRepairEnabled() {
        return this.e;
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final boolean isTriggerPollingMsgEnabled() {
        return this.b;
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final boolean autoPollingWhenNoWs() {
        if (!getOptions().isAutoPollingWhenNoWs && !this.c) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final float getDBReportRate() {
        return getSPUtils().a.getFloat("db_report_rate", Float.valueOf(0.02f)).floatValue();
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final boolean isAutoPollingMsgEnabled() {
        if (!this.a && !this.imSdkContext.getOptions().isAutoPollingWhenNoWs) {
            return false;
        }
        return true;
    }

    public CloudConfig(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.d = 60L;
        this.f = 86400000L;
        this.h = 100;
        this.i = 0.2f;
        this.j = true;
        this.k = 100L;
        this.f7839m = new ConcurrentHashMap<>();
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final boolean isForceHttpCmd(int i) {
        if (this.f7839m.containsKey(Integer.valueOf(i))) {
            return true;
        }
        DefaultForceHttpCmd.LIZ.getClass();
        return ((Set) DefaultForceHttpCmd.LIZIZ.getValue()).contains(Integer.valueOf(i));
    }

    @Override // com.bytedance.im.core.client.ICloudConfig
    public final void loadConfig(List<Config> list) {
        String str;
        int i;
        if (list != null && !list.isEmpty()) {
            for (Config config : list) {
                if (config != null && (str = config.conf_name) != null && config.conf_value != null) {
                    str.getClass();
                    switch (str) {
                        case "p2pMinInterval":
                            this.k = getCommonUtil().getLong(config.conf_value, this.k);
                            break;
                        case "conversationMsgRepairCount":
                            this.h = getCommonUtil().getInt(config.conf_value, this.h);
                            break;
                        case "conversationMsgRepairRatio":
                            this.i = getCommonUtil().j3(config.conf_value, this.i);
                            break;
                        case "conversationMsgRepairStart":
                            this.g = getCommonUtil().getLong(config.conf_value, this.g);
                            break;
                        case "auto_polling_when_no_ws":
                            this.c = TextUtils.equals(getCommonUtil().getSafeString(config.conf_value), ProfileManager.VERSION);
                            break;
                        case "dbReportRate":
                            getSPUtils().a.putFloat("db_report_rate", Float.valueOf(getCommonUtil().j3(config.conf_value, getDBReportRate())));
                            break;
                        case "repairEnabled":
                            this.e = getCommonUtil().getBoolean(config.conf_value, this.e);
                            break;
                        case "recentMsgInterval":
                            this.l = getCommonUtil().getLong(config.conf_value, this.l);
                            break;
                        case "autoPollingMsgEnabled":
                            this.a = getCommonUtil().getBoolean(config.conf_value, this.a);
                            break;
                        case "conversationMsgRepairInterval":
                            this.f = getCommonUtil().getLong(config.conf_value, this.f);
                            break;
                        case "defaultPollingMsgInterval":
                            this.d = getCommonUtil().getLong(config.conf_value, this.d);
                            break;
                        case "p2pEnabled":
                            this.j = getCommonUtil().getBoolean(config.conf_value, this.j);
                            break;
                        case "forceHttpCmd":
                            String safeString = getCommonUtil().getSafeString(config.conf_value);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("IMCloudConfig forceHttpCmd config:");
                            sb.append(safeString);
                            logi(StringBuilderCache.release(sb));
                            if (TextUtils.isEmpty(safeString)) {
                                break;
                            } else {
                                try {
                                    for (int i2 : (int[]) GsonUtil.getGson().fromJson(safeString, new TypeToken<int[]>(this) { // from class: com.bytedance.im.core.internal.CloudConfig.1
                                    }.getType())) {
                                        this.f7839m.put(Integer.valueOf(i2), Boolean.TRUE);
                                    }
                                    break;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.clo58", "pafor2htcm", "java/lang/Exception", ProfileManager.VERSION);
                                    loge("IMCloudConfig parseForceHttpCmd error", e);
                                    break;
                                }
                            }
                        case "triggerPollingMsgEnabled":
                            this.b = getCommonUtil().getBoolean(config.conf_value, this.b);
                            break;
                    }
                }
            }
        }
    }
}
