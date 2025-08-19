package com.ss.android.ugc.aweme.poi.dcard;

import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public interface IPoiDCardVHDelegateProvider {
    public static final Companion LIZ = Companion.LIZ;

    boolean LIZ(VideoViewHolderProducerParams videoViewHolderProducerParams, DCardVH dCardVH, Aweme aweme, PoiDcardStruct poiDcardStruct);

    DCardVHDelegate LIZIZ(VideoViewHolderProducerParams videoViewHolderProducerParams, DCardVH dCardVH, Aweme aweme, PoiDcardStruct poiDcardStruct);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<List<IPoiDCardVHDelegateProvider>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(779));

        @JvmStatic
        public static IPoiDCardVHDelegateProvider LIZ(VideoViewHolderProducerParams params, DCardVH viewHolder, Aweme aweme, PoiDcardStruct poiDCardStruct) {
            Object next;
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
            Iterator<T> it = LIZIZ.getValue().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((IPoiDCardVHDelegateProvider) next).LIZ(params, viewHolder, aweme, poiDCardStruct)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            return (IPoiDCardVHDelegateProvider) next;
        }
    }
}
