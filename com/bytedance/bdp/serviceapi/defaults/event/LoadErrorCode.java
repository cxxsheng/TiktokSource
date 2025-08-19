package com.bytedance.bdp.serviceapi.defaults.event;

import com.bytedance.bdp.serviceapi.defaults.event.BdpLoadFailedType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LoadErrorCode {
    public final BdpLoadFailedType bdpLoadFailedType;
    public final int code;
    public final int monitorStatus;
    public final String msg;
    public final int oldCode;

    public static final class EnvCheck {
        public static final EnvCheck INSTANCE = new EnvCheck();
        public static final LoadErrorCode BDP_MODULE_NOT_FOUND = new LoadErrorCode(10002013, "bdp app module not found", BdpLoadFailedType.ModuleFailed.INSTANCE, -1, -1);
    }

    public static final class Mira {
        public static final Mira INSTANCE = new Mira();
        public static final LoadErrorCode MIRA_INSTALL_FAILED_ERROR = new LoadErrorCode(10008001, "plugin install failed", BdpLoadFailedType.PluginFailed.INSTANCE, -1, -1);
    }

    public final BdpLoadFailedType getBdpLoadFailedType() {
        return this.bdpLoadFailedType;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getMonitorStatus() {
        return this.monitorStatus;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getOldCode() {
        return this.oldCode;
    }

    public LoadErrorCode(int i, String msg, BdpLoadFailedType bdpLoadFailedType, int i2, int i3) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(bdpLoadFailedType, "bdpLoadFailedType");
        this.code = i;
        this.msg = msg;
        this.bdpLoadFailedType = bdpLoadFailedType;
        this.oldCode = i2;
        this.monitorStatus = i3;
    }
}
