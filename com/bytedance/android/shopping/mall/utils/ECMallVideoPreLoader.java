package com.bytedance.android.shopping.mall.utils;

import X.C586870MtG;
import X.C591350N1e;
import X.InterfaceC586820MtB;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallVideoPreLoader {
    public final HashSet<VideoCardData> LIZ = new HashSet<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(372));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(373));
    public final Map<VideoCardData, String> LIZLLL = new LinkedHashMap();

    public final void LIZ() {
        HashSet<VideoCardData> hashSet;
        if (((C586870MtG) this.LIZJ.getValue()).LIZLLL() && (hashSet = this.LIZ) != null && !hashSet.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.LIZ);
            this.LIZ.clear();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                VideoCardData videoCardData = (VideoCardData) it.next();
                Intrinsics.checkNotNull(videoCardData);
                arrayList2.add(LIZIZ(videoCardData));
            }
            InterfaceC586820MtB interfaceC586820MtB = (InterfaceC586820MtB) this.LIZIZ.getValue();
            if (interfaceC586820MtB != null) {
                interfaceC586820MtB.LIZ(arrayList2);
            }
        }
    }

    public final String LIZIZ(VideoCardData videoCardData) {
        String str = (String) ((LinkedHashMap) this.LIZLLL).get(videoCardData);
        if (str != null) {
            return str;
        }
        String strLIZLLL = C591350N1e.LIZLLL(videoCardData.getVideo());
        this.LIZLLL.put(videoCardData, strLIZLLL);
        Intrinsics.checkNotNull(strLIZLLL);
        return strLIZLLL;
    }
}
