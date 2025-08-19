package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.provider;

import X.C030H;
import X.C036U;
import X.C809502zC;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.Collection;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearBySequenceDistanceProvider implements ISequenceItemProviderService {
    public static NearBySequenceDistanceProvider LIZIZ() {
        return new NearBySequenceDistanceProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService
    public final Collection<C809502zC> LIZ() {
        return C030H.LIZ(TuplesKt.to("distance", new C036U() { // from class: X.02zR
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getDistanceRaw();
            }
        }), TuplesKt.to("poi_id", new C036U() { // from class: X.02zS
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                PoiStruct poiStruct = aweme.getPoiStruct();
                if (poiStruct != null) {
                    return poiStruct.poiId;
                }
                return null;
            }
        }), TuplesKt.to("poi_type_code", new C036U() { // from class: X.02zT
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                PoiStruct poiStruct = aweme.getPoiStruct();
                if (poiStruct != null) {
                    return poiStruct.typeCode;
                }
                return null;
            }
        }));
    }
}
