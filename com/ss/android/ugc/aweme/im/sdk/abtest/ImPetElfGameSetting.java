package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("pet_elf_game_settings")
/* loaded from: classes29.dex */
public final class ImPetElfGameSetting {

    @Group(isDefault = true, value = "默认打开")
    public static final JsonObject LIZ = new JsonObject();
    public static final Lazy LIZIZ;
    public static final String LIZJ;
    public static final int LIZLLL;

    static {
        String asString;
        int asInt;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(574));
        LIZIZ = lazy;
        JsonObject jsonObject = (JsonObject) lazy.getValue();
        if (jsonObject == null || (jsonElement2 = jsonObject.get("sidebar_schema")) == null || (asString = jsonElement2.getAsString()) == null) {
            asString = "aweme://lynxview?hide_back_button=1&trans_status_bar=1&hide_nav_bar=1&disable_gecko=0&show_loading=1&enable_canvas=1&use_bullet_container=1&use_xbridge3=1&dependency_plugin=dog&static_settings_keys=common_info.extra.sf_game&bdx_launch_mode=remove_same_page&block_back_press=0&launch_mode=0&enable_canvas_optimize=1&enable_dynamic_v8=1&disable_swipe=1&surl=https%3A%2F%2Flf-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fgrowth%2Fluckycat%2Flynx%2Fdino_pet_efl_sidebar_game%2Fpages%2Fmain%2Ftemplate.js%3F__dev%3D1&disable_share=1&share_group=0&ab_params=pet_elf_game_settings%2Cim_fire_config&channel=dino_pet_efl_sidebar_game&bundle=pet_elf_sidebar&group=-1&dino_slardar_sample_rate=0.1";
        }
        LIZJ = asString;
        JsonObject jsonObject2 = (JsonObject) lazy.getValue();
        if (jsonObject2 != null && (jsonElement = jsonObject2.get("invite_card_version")) != null) {
            asInt = jsonElement.getAsInt();
        } else {
            asInt = 1;
        }
        LIZLLL = asInt;
    }
}
