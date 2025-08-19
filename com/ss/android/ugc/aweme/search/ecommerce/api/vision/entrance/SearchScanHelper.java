package com.ss.android.ugc.aweme.search.ecommerce.api.vision.entrance;

import X.C0UZ5;
import java.util.Iterator;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class SearchScanHelper {
    public static final SearchScanHelper INSTANCE = new SearchScanHelper();

    public final boolean isEcomScan(String str) {
        String str2;
        String next;
        if (str == null || StringsKt__StringsKt.isBlank(str) || !((Boolean) EcomScanEntranceConfigLibraAB.LIZ.getValue()).booleanValue()) {
            return false;
        }
        C0UZ5 config = EcomScanEntranceConfigSetting.INSTANCE.getConfig();
        if (config.LIZJ().contains(str)) {
            return false;
        }
        if (config.LIZ().contains(str)) {
            return true;
        }
        Iterator<String> it = config.LIZLLL().iterator();
        while (true) {
            str2 = null;
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.startsWith$default(str, next, false, 2, null)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        String str3 = next;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            return false;
        }
        Iterator<String> it2 = config.LIZIZ().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            String next2 = it2.next();
            if (StringsKt__StringsJVMKt.startsWith$default(str, next2, false, 2, null)) {
                str2 = next2;
                break;
            }
        }
        String str4 = str2;
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            return true;
        }
        return false;
    }
}
