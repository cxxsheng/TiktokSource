package com.ss.android.ugc.aweme.specialplus;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class SpecialPlusResourceStrategy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SpecialPlusResourceStrategy$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.specialplus.SpecialPlusResourceStrategy$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("special_plus_keva_random_sticker");
        }
    });

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static List LIZJ() {
        boolean z;
        try {
            List listLIZIZ = LIZIZ();
            String string = LIZ().getString("read_show_sticker_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                String str = (String) obj;
                boolean z2 = true;
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || listLIZIZ.contains(str)) {
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe3.spe8", "grea2sstiid", "java/lang/Exception", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static List LIZIZ() {
        String strRelease = "";
        try {
            ArrayList arrayList = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = LIZ().getString("show_stickers_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            for (String str : StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2 && Long.parseLong((String) listSplit$default.get(1)) + 86400000 > jCurrentTimeMillis) {
                    arrayList.add(listSplit$default.get(0));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(',');
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            LIZ().storeString("show_stickers_id", strRelease);
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe3.spe8", "gonedaysstiids", "java/lang/Exception", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static boolean LIZLLL(SpecialPlusConfigV2 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (LIZ().getInt("show_not_click_count", 0) > config.getMaxSkipTimes()) {
            LIZ().storeInt("show_not_click_count", 0);
            LIZ().storeLong("not_show_plus_time", System.currentTimeMillis());
            return false;
        }
        long j = LIZ().getLong("not_show_plus_time", 0L);
        if (j != 0 && config.getSuppressionDays() > 0 && System.currentTimeMillis() - j < config.getSuppressionDays() * 86400000) {
            return false;
        }
        return true;
    }
}
