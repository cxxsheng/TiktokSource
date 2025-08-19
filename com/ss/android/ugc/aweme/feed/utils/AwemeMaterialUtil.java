package com.ss.android.ugc.aweme.feed.utils;

import X.C1335170kjw;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.OriginalMaterial;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class AwemeMaterialUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(327));

    public static String LIZ(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == SucaiType.TrendsMaterialSourceHot.getSource()) {
                return "hot";
            }
            if (num.intValue() == SucaiType.TrendsMaterialSourceOperation.getSource()) {
                return "operation";
            }
            if (num.intValue() == SucaiType.TrendsMaterialSourceVideo.getSource()) {
                return UGCMonitor.TYPE_VIDEO;
            }
            return "";
        }
        return null;
    }

    public static String LIZIZ(Aweme aweme) {
        List<OriginalMaterial> listLIZ;
        if (aweme == null || (listLIZ = C1335170kjw.LIZ(aweme)) == null || listLIZ.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<OriginalMaterial> it = listLIZ.iterator();
        while (it.hasNext()) {
            Object obj = ((Map) LIZ.getValue()).get(it.next().LIZJ());
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.sorted(arrayList), "_", null, null, 0, null, null, 62, null);
    }
}
