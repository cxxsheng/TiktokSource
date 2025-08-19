package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("im_comment_mention_group_share_enable_enter_from_list")
/* loaded from: classes18.dex */
public final class IMComment2GroupEnableEnterFromListSetting {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ;
    public static final Lazy LIZIZ;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("homepage_hot");
        arrayList.add("homepage_square");
        arrayList.add("personal_homepage");
        arrayList.add("homepage_familiar");
        arrayList.add("general_search");
        arrayList.add("homepage_follow");
        arrayList.add("chat");
        arrayList.add("others_homepage");
        arrayList.add("trending_page");
        arrayList.add("homepage_search_home");
        arrayList.add("homepage_search_result");
        arrayList.add("homepage_mediumvideo");
        arrayList.add("yumme_week_recommend");
        arrayList.add("homepage_video_hotsoon");
        LIZ = arrayList;
        LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS322S0000000_24.get$arr$(488));
    }
}
