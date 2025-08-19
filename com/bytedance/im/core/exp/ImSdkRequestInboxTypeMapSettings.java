package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.ImSdkRequestInboxTypeMapConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ImSdkRequestInboxTypeMapSettings {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new ImSdkRequestInboxTypeMapSettings();
    }

    @JvmStatic
    public static final ImSdkRequestInboxTypeMapConfig LIZ(IMSdkContext context) {
        ImSdkRequestInboxTypeMapConfig imSdkRequestInboxTypeMapConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            imSdkRequestInboxTypeMapConfig = new ImSdkRequestInboxTypeMapConfig(false, MapsKt__MapsKt.emptyMap());
        } else {
            imSdkRequestInboxTypeMapConfig = new ImSdkRequestInboxTypeMapConfig(true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(IMCMD.MARK_CONVERSATION_READ_V3.getValue()), MapsKt__MapsJVMKt.mapOf(TuplesKt.to(0, 1)))));
        }
        ABSettingsManager.LIZ.getClass();
        return (ImSdkRequestInboxTypeMapConfig) ABSettingsManager.LIZLLL(context, "im_sdk_request_inbox_type_map", imSdkRequestInboxTypeMapConfig, true);
    }
}
