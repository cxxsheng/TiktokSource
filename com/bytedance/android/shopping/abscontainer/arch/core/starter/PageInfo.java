package com.bytedance.android.shopping.abscontainer.arch.core.starter;

import X.C0D14;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class PageInfo implements Serializable {
    public final String bizCode;
    public final C0D14 schemaModel;
    public final String sessionID;

    public final String getBizCode() {
        return this.bizCode;
    }

    public final C0D14 getSchemaModel() {
        return this.schemaModel;
    }

    public final String getSessionID() {
        return this.sessionID;
    }

    public PageInfo(String bizCode, String sessionID, C0D14 schemaModel) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        this.bizCode = bizCode;
        this.sessionID = sessionID;
        this.schemaModel = schemaModel;
    }
}
