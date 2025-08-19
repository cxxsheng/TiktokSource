package com.ss.android.ugc.aweme.social.relation.utils;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("social_scene_list")
/* loaded from: classes33.dex */
public final class SocialSceneListSettings {

    @Group(isDefault = true, value = "默认")
    public static final String[] LIZ = {"chat", "chat_detail", "phone_number", "face_to_face", "token", "f2f", "friend_application_list", "friends_list", "message"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(696));
}
