package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1740710vI2;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_skylight_subtitle")
/* loaded from: classes31.dex */
public final class ImSkylightSubtitleSettings {

    @Group(isDefault = true)
    public static final Map<String, String> LIZ;
    public static final Lazy LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114afc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        linkedHashMap.put("invisible", string);
        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114af7);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        linkedHashMap.put("birthday", string2);
        String string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b00);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        linkedHashMap.put("promot", string3);
        String string4 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b01);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        linkedHashMap.put("school_story", string4);
        String string5 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114afe);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        linkedHashMap.put("feed_match", string5);
        String string6 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114af8);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        linkedHashMap.put("virtual_avatar_guide", string6);
        String string7 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114af9);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        linkedHashMap.put("virtual_avatar_self", string7);
        String string8 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b01);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        linkedHashMap.put("close_friends", string8);
        String string9 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114afa);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        linkedHashMap.put("close_friends_guide", string9);
        String string10 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114afb);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        linkedHashMap.put("friend_color_emotion", string10);
        String string11 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b06);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        linkedHashMap.put("color_emotion", string11);
        String string12 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b03);
        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
        linkedHashMap.put("online", string12);
        String string13 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b02);
        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
        linkedHashMap.put(BuiltinFetcher.BUILTIN_DIR, string13);
        String string14 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114afd);
        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
        linkedHashMap.put("live_status", string14);
        linkedHashMap.put("privacy_setting", "");
        String string15 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b02);
        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
        linkedHashMap.put("user_default", string15);
        String string16 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114aff);
        Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
        linkedHashMap.put("mention_feed", string16);
        String string17 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b05);
        Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
        linkedHashMap.put("share_feed", string17);
        String string18 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b04);
        Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
        linkedHashMap.put("real_share_feed", string18);
        LIZ = linkedHashMap;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(492));
    }

    public static String LIZ(String scene) {
        String str;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map map = (Map) LIZIZ.getValue();
        if (map == null || (str = (String) map.get(scene)) == null) {
            return (String) ((LinkedHashMap) LIZ).get(scene);
        }
        return str;
    }
}
