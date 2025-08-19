package com.ss.android.ugc.aweme.im.sdk.utils;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_group_feature_off_exp_tag")
/* loaded from: classes.dex */
public final class ExpTag {
    public static final ExpTag LIZ = new ExpTag();

    @Group(isDefault = true, value = "当前线上, 不做任何改动")
    public static final String DEFAULT = "v1";
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ExpTag$EXP_TAG$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.sdk.utils.ExpTag$EXP_TAG$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("im_group_feature_off_exp_tag", "v1");
            if (stringValue == null) {
                return "v1";
            }
            return stringValue;
        }
    });
}
