package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C2005207mZ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("im_thread_session_info_config")
/* loaded from: classes45.dex */
public final class IMThreadSessionInfoSetting {
    public static final List<String> LIZ;
    public static final ArrayList<String> LIZIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final C2005207mZ LIZJ;
    public static final Lazy LIZLLL;

    static {
        List<String> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        LIZ = listEmptyList;
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("NameCellLogic", "AvatarCellLogic", "TagsCellLogic");
        LIZIZ = arrayListArrayListOf;
        LIZJ = new C2005207mZ(listEmptyList, arrayListArrayListOf);
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(579));
    }
}
