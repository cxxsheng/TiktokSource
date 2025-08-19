package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.ImSdkRequestInboxTypeMapConfig;
import com.bytedance.im.core.proto.IMCMD;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_sdk_request_inbox_type_map")
/* loaded from: classes13.dex */
public final class ImSdkRequestInboxTypeMapSettings {
    public static final ImSdkRequestInboxTypeMapSettings INSTANCE = new ImSdkRequestInboxTypeMapSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final ImSdkRequestInboxTypeMapConfig DEFAULT = new ImSdkRequestInboxTypeMapConfig(true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(IMCMD.MARK_CONVERSATION_READ_V3.getValue()), MapsKt__MapsJVMKt.mapOf(TuplesKt.to(0, 1)))));
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(125));

    public final ImSdkRequestInboxTypeMapConfig getConfig() {
        return (ImSdkRequestInboxTypeMapConfig) config$delegate.getValue();
    }
}
