package com.bytedance.ies.ugc.aweme.cube.api.model;

import android.net.Uri;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.DoubleParam;
import com.bytedance.ies.bullet.service.sdk.param.PercentParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class CubeInternalSchemaModel {
    public final Lazy bundle$delegate;
    public final Lazy channel$delegate;
    public final Lazy disableGecko$delegate;
    public final Lazy enableDataDirectPass$delegate;
    public final Lazy enableMemoryCache$delegate;
    public final Lazy extra$delegate;
    public final Lazy geckoInfo$delegate;
    public final String originSchema;
    public final Lazy schema$delegate;
    public final long schemaCost;
    public final Uri schemaUri;

    private final String getBundle() {
        return (String) this.bundle$delegate.getValue();
    }

    private final String getChannel() {
        return (String) this.channel$delegate.getValue();
    }

    private final int getDisableGecko() {
        return ((Number) this.disableGecko$delegate.getValue()).intValue();
    }

    private final int getEnableDataDirectPass() {
        return ((Number) this.enableDataDirectPass$delegate.getValue()).intValue();
    }

    private final int getEnableMemoryCache() {
        return ((Number) this.enableMemoryCache$delegate.getValue()).intValue();
    }

    public final boolean disableGecko() {
        if (getDisableGecko() == 1) {
            return true;
        }
        return false;
    }

    public final Map<String, Object> getExtra() {
        return (Map) this.extra$delegate.getValue();
    }

    public final GeckoInfo getGeckoInfo() {
        return (GeckoInfo) this.geckoInfo$delegate.getValue();
    }

    public final String getLynxBundle() {
        String bundle = getBundle();
        if (bundle == null) {
            return "";
        }
        return bundle;
    }

    public final String getLynxChannel() {
        String channel = getChannel();
        if (channel == null) {
            return "";
        }
        return channel;
    }

    public final String getSchema() {
        return (String) this.schema$delegate.getValue();
    }

    public final boolean isDataDirectPassEnable() {
        if (getEnableDataDirectPass() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isEnableMemoryCache() {
        if (getEnableMemoryCache() != 0) {
            return true;
        }
        return false;
    }

    public final String getSimpleLynxBundle() {
        int iLastIndexOf$default;
        String lynxBundle = getLynxBundle();
        if (lynxBundle.length() == 0 || (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) lynxBundle, "/", 0, false, 6, (Object) null)) < 0) {
            return lynxBundle;
        }
        String strSubstring = lynxBundle.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String getQueryParameter(String itemKey, String str) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        String queryParameter = this.schemaUri.getQueryParameter(itemKey);
        if (queryParameter != null) {
            return queryParameter;
        }
        return str;
    }

    public final Boolean queryBooleanParam(String itemKey, Boolean bool) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        String queryParameter = getQueryParameter(itemKey, null);
        if (queryParameter == null) {
            return bool;
        }
        new BooleanParam(null);
        Boolean boolLIZ = BooleanParam.LIZ(queryParameter);
        if (boolLIZ != null) {
            return boolLIZ;
        }
        return bool;
    }

    public final Double queryDoubleParam(String itemKey, Double d) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        String queryParameter = getQueryParameter(itemKey, null);
        if (queryParameter == null) {
            return d;
        }
        new DoubleParam(null);
        Double dLIZ = DoubleParam.LIZ(queryParameter);
        if (dLIZ != null) {
            return dLIZ;
        }
        return d;
    }

    public final Integer queryPercentParam(String itemKey, Integer num) {
        Integer numStringToValue;
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        String queryParameter = getQueryParameter(itemKey, null);
        if (queryParameter != null && (numStringToValue = new PercentParam(null).stringToValue(queryParameter)) != null) {
            return numStringToValue;
        }
        return num;
    }

    public final Integer queryUIColorParam(String itemKey, Integer num) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Boolean boolQueryBooleanParam = queryBooleanParam("use_argb", Boolean.FALSE);
        if (boolQueryBooleanParam != null) {
            zBooleanValue = boolQueryBooleanParam.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return queryUIColorParam(itemKey, zBooleanValue, num);
    }

    public final Integer queryUIColorParam(String itemKey, boolean z, Integer num) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        String queryParameter = getQueryParameter(itemKey, null);
        if (queryParameter == null) {
            return num;
        }
        UIColorParam uIColorParam = new UIColorParam(null);
        uIColorParam.setUseArgb(Boolean.valueOf(z));
        Integer numStringToValue = uIColorParam.stringToValue(queryParameter);
        if (numStringToValue != null) {
            return numStringToValue;
        }
        return num;
    }

    public CubeInternalSchemaModel(Uri schemaUri, String originSchema, long j) {
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        this.schemaUri = schemaUri;
        this.originSchema = originSchema;
        this.schemaCost = j;
        this.schema$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 21));
        this.geckoInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 217));
        this.channel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 216));
        this.bundle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 215));
        this.enableMemoryCache$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 20));
        this.enableDataDirectPass$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 19));
        this.disableGecko$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 18));
        this.extra$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(50));
    }
}
