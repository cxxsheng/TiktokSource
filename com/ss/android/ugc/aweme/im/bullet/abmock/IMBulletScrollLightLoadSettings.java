package com.ss.android.ugc.aweme.im.bullet.abmock;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_bullet_card_scroll_light_load_settings")
/* loaded from: classes13.dex */
public final class IMBulletScrollLightLoadSettings {
    public static final IMBulletScrollLightLoadSettings LIZ = new IMBulletScrollLightLoadSettings();

    @Group(isDefault = true, value = "线上对照")
    public static final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("msg_video/template.js", "msg_big_product/template.js");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(676));
}
