package com.ss.android.ugc.aweme.services;

import X.C1HGI;
import X.C5778026z;
import com.ss.android.ugc.aweme.framework.services.IFansManagerService;
import com.ss.android.ugc.aweme.settings.FansCountWhiteListSettings;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class FansManagerServiceImpl implements IFansManagerService {
    public static final FansManagerServiceImpl INSTANCE = new FansManagerServiceImpl();

    @Override // com.ss.android.ugc.aweme.framework.services.IFansManagerService
    public String getDisplayFansCount(long j, String str, boolean z) {
        String[] strArr;
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(j, 0L);
        if (jCoerceAtLeast > 99990000) {
            C5778026z c5778026z = FansCountWhiteListSettings.LIZ;
            if (FansCountWhiteListSettings.LIZJ && (strArr = FansCountWhiteListSettings.LIZLLL) != null && ArraysKt___ArraysKt.contains(strArr, str)) {
                if (z) {
                    return "9999万+";
                }
                return "9999w+";
            }
        }
        String strLIZ = C1HGI.LIZ(jCoerceAtLeast);
        if (z) {
            Intrinsics.checkNotNull(strLIZ);
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(strLIZ);
                strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
            }
        }
        Intrinsics.checkNotNull(strLIZ);
        return strLIZ;
    }
}
