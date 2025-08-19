package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story;

import X.C582100MlZ;
import X.C582110Mla;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("settings_media_message_cover_config")
/* loaded from: classes6.dex */
public final class SettingsMediaMessageCoverConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(215));

    @Group(isDefault = true, value = "默认配置")
    public static final C582100MlZ LIZIZ = new C582100MlZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C582110Mla[]{new C582110Mla(0.0f, 1.0f, 0.4f, 0.4f, 0.88f), new C582110Mla(1.0f, 1.2f, 0.4f, 0.4f, 0.48f), new C582110Mla(1.2f, -1.0f, 0.5f, 0.28f, 0.4f)}), 1.5f, 440);
}
