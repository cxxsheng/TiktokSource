package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.INetEnv;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class Config {
    public static final Companion LJI = new Companion(0);
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;

    public Config() {
        this(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public static Config LIZ(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            Config config = new Config(0);
            String strOptString = jsonObject.optString("schema", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            config.LIZ = strOptString;
            String strOptString2 = jsonObject.optString("boe_ak", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            config.LIZIZ = strOptString2;
            String strOptString3 = jsonObject.optString("ppe_ak", "");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            config.LIZJ = strOptString3;
            String strOptString4 = jsonObject.optString("prod_ak", "");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            config.LIZLLL = strOptString4;
            String strOptString5 = jsonObject.optString("channel", "");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            config.LJ = strOptString5;
            String strOptString6 = jsonObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            config.LJFF = strOptString6;
            return config;
        }
    }

    public final String LIZ() {
        boolean zBooleanValue;
        INetEnv netEnvHelper;
        Boolean boolValueOf;
        INetEnv netEnvHelper2;
        CJHostService cJHostService = (CJHostService) CJServiceManagerKt.getCJService(CJHostService.class);
        Boolean boolValueOf2 = null;
        if (cJHostService != null && (netEnvHelper2 = cJHostService.getNetEnvHelper()) != null) {
            boolValueOf2 = Boolean.valueOf(netEnvHelper2.isBoe());
        }
        boolean zBooleanValue2 = false;
        if (boolValueOf2 != null) {
            zBooleanValue = boolValueOf2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        CJHostService cJHostService2 = (CJHostService) CJServiceManagerKt.getCJService(CJHostService.class);
        if (cJHostService2 != null && (netEnvHelper = cJHostService2.getNetEnvHelper()) != null && (boolValueOf = Boolean.valueOf(netEnvHelper.isPpe())) != null) {
            zBooleanValue2 = boolValueOf.booleanValue();
        }
        if (zBooleanValue) {
            return this.LIZIZ;
        }
        if (zBooleanValue2) {
            return this.LIZJ;
        }
        return this.LIZLLL;
    }

    public Config(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
    }
}
