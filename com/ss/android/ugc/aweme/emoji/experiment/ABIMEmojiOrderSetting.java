package com.ss.android.ugc.aweme.emoji.experiment;

import X.C034K;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("im_emoji_panel_sort_settings")
/* loaded from: classes12.dex */
public final class ABIMEmojiOrderSetting {

    @Group(isDefault = true, value = "默认关闭")
    public static final C034K LIZ = new C034K(false, 1, LIZ());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(208));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(207));

    public static Map LIZIZ() {
        return (Map) LIZJ.getValue();
    }

    public static boolean LIZLLL() {
        return ((C034K) LIZIZ.getValue()).LIZIZ();
    }

    public static List LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);
        arrayList.add(6);
        arrayList.add(7);
        arrayList.add(8);
        arrayList.add(9);
        arrayList.add(10);
        arrayList.add(11);
        return arrayList;
    }

    public static boolean LIZJ(int i, int i2) {
        if (i2 != 0 || !LIZLLL()) {
            return true;
        }
        List<Integer> listLIZ = ((C034K) LIZIZ.getValue()).LIZ();
        if (listLIZ == null) {
            listLIZ = LIZ();
        }
        return listLIZ.contains(Integer.valueOf(i));
    }
}
