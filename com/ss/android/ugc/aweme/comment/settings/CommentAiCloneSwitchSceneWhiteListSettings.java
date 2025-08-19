package com.ss.android.ugc.aweme.comment.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("comment_support_ai_enter_from_list")
/* loaded from: classes12.dex */
public final class CommentAiCloneSwitchSceneWhiteListSettings {

    @Group(isDefault = true, value = "默认场景")
    public static final ArrayList<String> LIZ;
    public static final Lazy LIZIZ;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("homepage_hot");
        arrayList.add("others_homepage");
        arrayList.add("homepage_familiar");
        arrayList.add("message");
        arrayList.add("personal_homepage");
        arrayList.add("homepage_follow");
        arrayList.add("homepage_fresh");
        LIZ = arrayList;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(153));
    }
}
