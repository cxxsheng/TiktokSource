package com.tt.miniapp.ad.service;

import com.bytedance.bdp.appbase.context.BdpAppContext;

/* loaded from: classes43.dex */
public class FlowAdInsertData {
    public final String adUnitId;
    public final BdpAppContext appContext;
    public final String componentId;
    public final int errorCode;
    public final String errorMsg;
    public final boolean isSuccess;
    public final String source;

    public String getAdUnitId() {
        return this.adUnitId;
    }

    public BdpAppContext getAppContext() {
        return this.appContext;
    }

    public String getComponentId() {
        return this.componentId;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getSource() {
        return this.source;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public FlowAdInsertData(BdpAppContext bdpAppContext, String str, String str2, String str3, boolean z, int i, String str4) {
        this.appContext = bdpAppContext;
        this.source = str;
        this.adUnitId = str2;
        this.componentId = str3;
        this.isSuccess = z;
        this.errorCode = i;
        this.errorMsg = str4;
    }
}
