package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.IMSdkOptions;
import com.bytedance.ttnet.http.RequestContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("im_options_config")
/* loaded from: classes36.dex */
public final class SDKOptionsExperiment {
    public static final String TAG = "SdkOptionsExperiment";
    public static final SDKOptionsExperiment INSTANCE = new SDKOptionsExperiment();

    @Group(isDefault = true)
    public static final IMSdkOptions DEFAULT = new IMSdkOptions();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(16));

    public final IMSdkOptions getDEFAULT() {
        return DEFAULT;
    }

    public final IMSdkOptions getValue() {
        return (IMSdkOptions) value$delegate.getValue();
    }

    public final RequestContext getHttpRequestContext() {
        IMSdkOptions value = INSTANCE.getValue();
        if (value == null || !value.LJII() || value.LIZ() == 0) {
            return null;
        }
        RequestContext requestContext = new RequestContext();
        requestContext.protect_timeout = value.LIZJ();
        return requestContext;
    }
}
