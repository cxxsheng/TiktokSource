package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_gson_parses_async")
/* loaded from: classes48.dex */
public final class ABGsonParseAsyncExp {

    @Group(isDefault = true, value = "不异步")
    public static final GsonParseAsyncScene LIZ = new GsonParseAsyncScene();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(181));

    public static boolean LIZ() {
        if (Intrinsics.areEqual("message_conf_manager", "message_conf_manager") && ((GsonParseAsyncScene) LIZIZ.getValue()).getMessageConfManager() == 1) {
            return true;
        }
        return false;
    }
}
