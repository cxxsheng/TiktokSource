package com.bytedance.ies.bullet.service.base;

import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class MonitorConfig {
    public static final Companion Companion = new Companion();
    public String bizTag;
    public JSONObject category;
    public JSONObject common;
    public final String containerName;
    public Function4<? super String, ? super Integer, ? super JSONObject, ? super JSONObject, Unit> customReporter;
    public boolean injectBrowser;
    public BulletMonitorIntercept intercept;
    public boolean logSwitch;
    public Function2<? super String, ? super JSONObject, Unit> teaReporter;
    public String virtualAID;

    public static final class Companion {
    }

    @Deprecated(message = "该字段已经废弃，容器名称统一为 AnnieX")
    public static /* synthetic */ void getContainerName$annotations() {
    }

    @Deprecated(message = "废弃接口，若拦截上报请使用 interceptor, 注入 tea 上报逻辑请使用 teaReporter")
    public static /* synthetic */ void getCustomReporter$annotations() {
    }

    @Deprecated(message = "推荐直接新建对象，Builder 仅兼容 Rifle 逻辑")
    /* loaded from: classes19.dex */
    public static final class Builder {
        public boolean logSwitch = true;
        public String mBizTag;
        public String mContainerName;
        public String mVirtualAID;

        public final boolean getLogSwitch() {
            return this.logSwitch;
        }

        public final String getMBizTag() {
            return this.mBizTag;
        }

        public final String getMContainerName() {
            return this.mContainerName;
        }

        public final String getMVirtualAID() {
            return this.mVirtualAID;
        }

        public final MonitorConfig build() {
            String str = this.mContainerName;
            if (str == null) {
                str = "bullet";
            }
            MonitorConfig monitorConfig = new MonitorConfig(str);
            String str2 = this.mBizTag;
            if (str2 != null) {
                monitorConfig.setBizTag(str2);
            }
            String str3 = this.mVirtualAID;
            if (str3 != null) {
                monitorConfig.setVirtualAID(str3);
            }
            monitorConfig.setLogSwitch(this.logSwitch);
            return monitorConfig;
        }

        public final void setLogSwitch(boolean z) {
            this.logSwitch = z;
        }

        public final void setMBizTag(String str) {
            this.mBizTag = str;
        }

        public final void setMContainerName(String str) {
            this.mContainerName = str;
        }

        public final void setMVirtualAID(String str) {
            this.mVirtualAID = str;
        }

        public final Builder bizTag(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.mBizTag = tag;
            return this;
        }

        public final Builder containerName(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.mContainerName = name;
            return this;
        }

        public final Builder virtualAID(String aid) {
            Intrinsics.checkNotNullParameter(aid, "aid");
            this.mVirtualAID = aid;
            return this;
        }

        @Deprecated(message = "废弃接口")
        public final Builder logSwitch(Boolean bool) {
            boolean zBooleanValue;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            this.logSwitch = zBooleanValue;
            return this;
        }
    }

    public final String getBizTag() {
        return this.bizTag;
    }

    public final JSONObject getCategory() {
        return this.category;
    }

    public final JSONObject getCommon() {
        return this.common;
    }

    public final String getContainerName() {
        return this.containerName;
    }

    public final Function4<String, Integer, JSONObject, JSONObject, Unit> getCustomReporter() {
        return this.customReporter;
    }

    public final boolean getInjectBrowser() {
        return this.injectBrowser;
    }

    public final BulletMonitorIntercept getIntercept() {
        return this.intercept;
    }

    public final boolean getLogSwitch() {
        return this.logSwitch;
    }

    public final Function2<String, JSONObject, Unit> getTeaReporter() {
        return this.teaReporter;
    }

    public final String getVirtualAID() {
        return this.virtualAID;
    }

    public MonitorConfig() {
        this("AnnieX");
    }

    public final void setCategory(JSONObject jSONObject) {
        this.category = jSONObject;
    }

    public final void setCommon(JSONObject jSONObject) {
        this.common = jSONObject;
    }

    public final void setCustomReporter(Function4<? super String, ? super Integer, ? super JSONObject, ? super JSONObject, Unit> function4) {
        this.customReporter = function4;
    }

    public final void setInjectBrowser(boolean z) {
        this.injectBrowser = z;
    }

    public final void setIntercept(BulletMonitorIntercept bulletMonitorIntercept) {
        this.intercept = bulletMonitorIntercept;
    }

    public final void setLogSwitch(boolean z) {
        this.logSwitch = z;
    }

    public final void setTeaReporter(Function2<? super String, ? super JSONObject, Unit> function2) {
        this.teaReporter = function2;
    }

    public final void setVirtualAID(String str) {
        this.virtualAID = str;
    }

    public final void setBizTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bizTag = str;
    }

    public MonitorConfig(String containerName) {
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        this.containerName = containerName;
        this.logSwitch = true;
        this.bizTag = "bullet_custom_bid";
        this.injectBrowser = true;
    }
}
