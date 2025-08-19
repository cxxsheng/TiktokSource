package com.ss.android.ugc.aweme.im.abtest;

import X.C1226020htt;
import X.C1226030htu;
import X.C1719090ujA;
import X.C1727120uw7;
import X.C1727190uwE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_msg_post_config")
/* loaded from: classes29.dex */
public final class IMMsgPublishConfigSetting {
    public static final Map<String, C1226020htt> LIZ;

    @Group(isDefault = true, value = "默认")
    public static final C1727190uwE LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final C1226020htt LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;

    public static CharSequence LIZIZ() {
        String strLJIILL = LIZJ().LJIILL();
        if (strLJIILL == null) {
            return "仅能选择2025年5月30日后的消息发布";
        }
        return strLJIILL;
    }

    public static final C1727190uwE LIZJ() {
        return (C1727190uwE) LIZJ.getValue();
    }

    public static C1727120uw7 LIZLLL() {
        return (C1727120uw7) LIZLLL.getValue();
    }

    public static long LIZ() {
        Long lLJIILJJIL = LIZJ().LJIILJJIL();
        if (lLJIILJJIL != null) {
            return lLJIILJJIL.longValue();
        }
        return 1748620800000L;
    }

    static {
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("#FFCED4D2", "#FFCBD4CE", "#00CBD4CF");
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(0.82f);
        Float fValueOf3 = Float.valueOf(1.0f);
        C1226030htu c1226030htu = new C1226030htu(arrayListArrayListOf, CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf2, fValueOf3));
        ArrayList arrayListArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf("#00BAD6BE", "#FFBAD6BE", "#FFB6D7B9");
        Float fValueOf4 = Float.valueOf(0.18f);
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(ProfileManager.VERSION, new C1226020htt(c1226030htu, new C1226030htu(arrayListArrayListOf2, CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf4, fValueOf3)))), TuplesKt.to("2", new C1226020htt(new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#FFADA5DA", "#FFB8ABDB", "#00B8ABDB"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf2, fValueOf3)), new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#00EFD1CE", "#FFEFD1CE", "#FFEFD6C5"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf4, fValueOf3)))), TuplesKt.to("3", new C1226020htt(new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#FFBFE1D0", "#FFC5E0C6", "#00C5E0C6"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf2, fValueOf3)), new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#00F1D27F", "#FFF1D27F", "#FFFBCE6E"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf4, fValueOf3)))), TuplesKt.to("4", new C1226020htt(new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#FFBAE2E7", "#FFB8DCE6", "#00B8DEE6"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf2, fValueOf3)), new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#0089B7E3", "#FF89B7E3", "#FF74ABE2"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf4, fValueOf3)))), TuplesKt.to("5", new C1226020htt(new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#FF545A57", "#FF4E5954", "#004E5954"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf2, fValueOf3)), new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#00315142", "#FF315142", "#FF2A4E3D"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf4, fValueOf3)))), TuplesKt.to("6", new C1226020htt(new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#FF4B476B", "#FF524A68", "#00524A68"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf2, fValueOf3)), new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#00725E5C", "#FF725E5C", "#FFEFD6C5"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf4, fValueOf3)))), TuplesKt.to("7", new C1226020htt(new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#FF495E52", "#FF4C5E49", "#004C5E49"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf2, fValueOf3)), new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#00595C1B", "#FF595C1B", "#FF5C5B0F"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf4, fValueOf3)))), TuplesKt.to("8", new C1226020htt(new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#FF4A6778", "#FF446377", "#00446377"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf2, fValueOf3)), new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#0022415D", "#FF22415D", "#FF74ABE2"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf4, fValueOf3)))));
        LIZIZ = new C1727190uwE("发作品", "发作品", "发作品", 20, "已选消息条数大于20，无法发布作品", null, null, "点击进群", "为保护隐私，将不显示完整头像昵称", 500L, 4, "117442826", new C1727120uw7(30, 1048576, 1.7777778f, 11000), "#4D262626", LIZ, "所选消息过长无法发作品", "该条消息暂无法展示", new C1719090ujA(false), null, null, null, null, false, null);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(197));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(198));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(196));
        LJFF = new C1226020htt(new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#FFCED4D2", "#FFCBD4CE", "#00CBD4CF"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf2, fValueOf3)), new C1226030htu(CollectionsKt__CollectionsKt.arrayListOf("#00BAD6BE", "#FFBAD6BE", "#FFB6D7B9"), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf4, fValueOf3)));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(669));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(579));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(580));
    }
}
