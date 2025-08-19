package com.ss.android.ugc.aweme.album.settings;

import X.C424760GeN;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.property.CreateEnableTemplate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("template_followup_support_shoot")
/* loaded from: classes2.dex */
public final class TemplateFollowupSupportShoot {

    @Group(isDefault = true, value = "默认配置")
    public static final C424760GeN LIZ = new C424760GeN(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(132));

    @JvmStatic
    public static final boolean LIZ() {
        if (CreateEnableTemplate.LIZ() && ((C424760GeN) LIZIZ.getValue()).LIZ()) {
            return true;
        }
        return false;
    }
}
