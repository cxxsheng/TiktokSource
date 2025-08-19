package com.ss.android.ugc.aweme.feed;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.dcard.DCardVH;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.PoiDcardStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiCollectionDCardVHDelegateProvider implements IPoiDCardVHDelegateProvider {
    public static PoiCollectionDCardVHDelegateProvider LIZJ() {
        return new PoiCollectionDCardVHDelegateProvider();
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
    public final DCardVHDelegate LIZIZ(final VideoViewHolderProducerParams params, final DCardVH viewHolder, final Aweme aweme, final PoiDcardStruct poiDCardStruct) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        return new DCardVHDelegate(params, viewHolder, aweme, poiDCardStruct) { // from class: X.02zd
            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            public final C1011590cK2 LIZJ() {
                return new C1011590cK2(this) { // from class: X.0cHq
                    {
                        super(this);
                    }

                    @Override // X.C1011590cK2
                    public void onJsEvent(Js2NativeEvent event) {
                        String string;
                        String string2;
                        Intrinsics.checkNotNullParameter(event, "event");
                        XReadableMap params2 = event.getParams();
                        Integer numValueOf = null;
                        if (params2 != null) {
                            string = params2.getString("event");
                        } else {
                            string = null;
                        }
                        if (Intrinsics.areEqual(string, "collect_poi")) {
                            XReadableMap params3 = event.getParams();
                            if (params3 != null) {
                                string2 = params3.getString("poi_id");
                            } else {
                                string2 = null;
                            }
                            XReadableMap params4 = event.getParams();
                            if (params4 != null) {
                                numValueOf = Integer.valueOf(params4.getInt("status"));
                            }
                            if (C041T.LIZ(string2) && numValueOf != null) {
                                EventBusWrapper.post(new C20744015zf(numValueOf.intValue(), string2, 11));
                            }
                        }
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params, viewHolder, aweme, poiDCardStruct);
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
    public final boolean LIZ(VideoViewHolderProducerParams params, DCardVH viewHolder, Aweme aweme, PoiDcardStruct poiDCardStruct) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        if (Intrinsics.areEqual(poiDCardStruct.scene, "poi_collect_card")) {
            return true;
        }
        return false;
    }
}
