package com.ss.android.ugc.aweme.poi.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes41.dex */
public final class PoiMobConstants {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        new PoiMobConstants();
        LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"18", "08"});
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"01", "03", "1901", "1905", "0501", "0502", "0503", "0505", "0520", "0521", "0701", "0201", "0402", "0403", "1701"});
    }

    @JvmStatic
    public static final String LIZ(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 49) {
                if (iHashCode != 1629) {
                    if (iHashCode != 1598) {
                        if (iHashCode != 1599) {
                            if (iHashCode != 1815) {
                                if (iHashCode == 1816 && str.equals("91")) {
                                    return "groupbuy";
                                }
                                return "";
                            }
                            if (str.equals("90")) {
                                return "yuding";
                            }
                            return "";
                        }
                        if (!str.equals("21")) {
                            return "";
                        }
                    } else if (!str.equals("20")) {
                        return "";
                    }
                    return "dianshang";
                }
                if (str.equals("30")) {
                    return "yushou";
                }
                return "";
            }
            if (str.equals(ProfileManager.VERSION)) {
                return "yuding";
            }
            return "";
        }
        return "";
    }

    @JvmStatic
    public static final String LIZIZ(String str) {
        if (str == null) {
            return "";
        }
        Iterator<T> it = LIZ.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, (String) it.next(), false, 2, null)) {
                return ProfileManager.VERSION;
            }
        }
        Iterator<T> it2 = LIZIZ.iterator();
        while (it2.hasNext()) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, (String) it2.next(), false, 2, null)) {
                return "2";
            }
        }
        return "0";
    }
}
