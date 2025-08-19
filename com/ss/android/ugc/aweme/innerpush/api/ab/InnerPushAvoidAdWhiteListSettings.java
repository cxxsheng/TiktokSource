package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("inner_push_avoid_ad_white_list")
/* loaded from: classes44.dex */
public final class InnerPushAvoidAdWhiteListSettings {
    public static final InnerPushAvoidAdWhiteListSettings INSTANCE = new InnerPushAvoidAdWhiteListSettings();

    @Group(isDefault = true, value = "默认")
    public static final String[] DEFAULT = new String[0];
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(349));

    public final String[] getDEFAULT() {
        return DEFAULT;
    }

    private final String[] getValue() {
        return (String[]) value$delegate.getValue();
    }

    @JvmStatic
    public static final boolean isInWhiteList(InnerPushRequest innerPushRequest) {
        InnerPushMessage innerPushMessage;
        Long lValueOf;
        InnerPushAvoidAdWhiteListSettings innerPushAvoidAdWhiteListSettings = INSTANCE;
        if (innerPushAvoidAdWhiteListSettings.getValue().length == 0) {
            return false;
        }
        String string = null;
        if (innerPushRequest != null && (((innerPushMessage = innerPushRequest.getInnerPushMessage()) != null && (lValueOf = innerPushMessage.getTemplateId()) != null) || (lValueOf = Long.valueOf(innerPushRequest.getImcTemplateID())) != null)) {
            string = lValueOf.toString();
        }
        return ArraysKt___ArraysKt.contains(innerPushAvoidAdWhiteListSettings.getValue(), string);
    }
}
