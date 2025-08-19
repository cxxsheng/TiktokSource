package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

@SettingsKey("im_un_read_group_owner_msg_fallback_setting")
/* loaded from: classes49.dex */
public final class IMUnReadGroupOwnerMsgOptFallback {

    @Group(isDefault = true, value = "默认关闭")
    public static final String CLOSE = "";
    public static final IMUnReadGroupOwnerMsgOptFallback INSTANCE = new IMUnReadGroupOwnerMsgOptFallback();
    public static final Lazy IS_FALLBACK$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(367));
    public static final Lazy FALLBACK_KEY$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(366));

    public final String getFALLBACK_KEY() {
        return (String) FALLBACK_KEY$delegate.getValue();
    }

    public final boolean getIS_FALLBACK() {
        return ((Boolean) IS_FALLBACK$delegate.getValue()).booleanValue();
    }
}
