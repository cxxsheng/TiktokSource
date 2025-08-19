package com.ss.android.ugc.aweme.horizon.utils;

import X.C01VX;
import Y.AConsumerS120S0100000_33;
import android.util.LruCache;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.experiment.ImageBitrate;
import com.ss.android.ugc.aweme.horizon.experiment.ImageBitrateSettings;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;

/* loaded from: classes28.dex */
public final class HorizonPhotoUrlSelector {
    public static final LruCache<String, String> LIZ = new LruCache<>(100);

    public static boolean LJ() {
        ImageBitrate imageBitrateLIZ = ImageBitrateSettings.LIZ();
        if (imageBitrateLIZ != null && imageBitrateLIZ.getDefaultGear() != null) {
            return true;
        }
        return false;
    }

    static {
        AppMonitor.INSTANCE.getAppQuitOb().subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(156), 82));
    }

    public static String LIZIZ() {
        String defaultGear;
        List<ImageBitrate.Item> gears;
        Integer numValueOf;
        Object next;
        String name;
        Integer numValueOf2;
        String name2;
        int speedInKBps = C01VX.LIZ().getSpeedInKBps();
        ImageBitrate imageBitrateLIZ = ImageBitrateSettings.LIZ();
        if (imageBitrateLIZ == null || (defaultGear = imageBitrateLIZ.getDefaultGear()) == null) {
            defaultGear = "";
        }
        ImageBitrate imageBitrateLIZ2 = ImageBitrateSettings.LIZ();
        if (imageBitrateLIZ2 == null || (gears = imageBitrateLIZ2.getGears()) == null) {
            return defaultGear;
        }
        Iterator<T> it = gears.iterator();
        while (true) {
            numValueOf = null;
            if (it.hasNext()) {
                next = it.next();
                ImageBitrate.Item item = (ImageBitrate.Item) next;
                if (speedInKBps >= item.getNetworkLower() && speedInKBps <= item.getNetworkUpper() && item.getName() != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ImageBitrate.Item item2 = (ImageBitrate.Item) next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findAdaptiveBitrateKey：匹配档位 ");
        if (item2 != null) {
            name = item2.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(" (");
        if (item2 != null) {
            numValueOf2 = Integer.valueOf(item2.getNetworkLower());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(" ~ ");
        if (item2 != null) {
            numValueOf = Integer.valueOf(item2.getNetworkUpper());
        }
        sb.append(numValueOf);
        sb.append(')');
        StringBuilderCache.release(sb);
        if (item2 != null && (name2 = item2.getName()) != null) {
            return name2;
        }
        return defaultGear;
    }

    public static List LJFF(Aweme aweme) {
        List listLIZ = LIZ(aweme);
        if (listLIZ == null) {
            if (aweme != null) {
                return aweme.images;
            }
            return null;
        }
        return listLIZ;
    }

    public static String LIZJ(Aweme aweme) {
        String str;
        if (!LJ() || aweme == null || aweme.getAid() == null || (str = LIZ.get(aweme.getAid())) == null) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.List");
    }

    public static List LIZLLL(CommonHorizonModel commonHorizonModel, Aweme aweme, List list, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new CommonHorizonStruct((ImageUrlStruct) it.next(), aweme, commonHorizonModel.LJIIIZ));
            }
        }
        if (function1 != null) {
            function1.invoke(arrayList);
        }
        return arrayList;
    }
}
