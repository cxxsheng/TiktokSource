package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.dcard;

import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct;
import com.ss.android.ugc.aweme.poi.dcard.DCardVH;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyPoiMallDCardVHDelegateProvider implements IPoiDCardVHDelegateProvider {
    public static NearbyPoiMallDCardVHDelegateProvider LIZJ() {
        return new NearbyPoiMallDCardVHDelegateProvider();
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
    public final DCardVHDelegate LIZIZ(final VideoViewHolderProducerParams params, final DCardVH viewHolder, final Aweme aweme, final PoiDcardStruct poiDCardStruct) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        return new DCardVHDelegate(params, viewHolder, aweme, poiDCardStruct) { // from class: X.0cHs
            public final Aweme LJIIIZ;

            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            public final C1011590cK2 LIZJ() {
                return new C1011590cK2() { // from class: X.0cHv
                    {
                        super(this.LIZIZ);
                    }

                    @Override // X.C1011590cK2
                    public final void LIZ(String scene, InterfaceC1012060cKn params2, CompletionBlock<InterfaceC1012110cKs> callback) {
                        PoiMallCardStruct poiMallCardStruct;
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(params2, "params");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        if (Intrinsics.areEqual(scene, "PoiMallCard_dc")) {
                            Aweme aweme2 = this.LIZIZ.LJ;
                            if (aweme2 != null) {
                                poiMallCardStruct = aweme2.getPoiMallCardStruct();
                            } else {
                                poiMallCardStruct = null;
                            }
                            C1010620cIT.LJ(poiMallCardStruct, "life_offline_module_click", "long_press");
                            C1010250cHs c1010250cHs = this.LIZIZ;
                            C1010620cIT.LJFF(c1010250cHs.LIZIZ.I, c1010250cHs.LJ, new InterfaceC836150WkM() { // from class: X.0cHw
                                @Override // X.InterfaceC836150WkM
                                public final void dismiss() {
                                }
                            });
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1012110cKs.class), null, 2, null);
                            return;
                        }
                        super.LIZ(scene, params2, callback);
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            public final String LIZLLL(Aweme aweme2) {
                UrlModel music;
                List<String> urlList;
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                PoiMallCardStruct poiMallCardStruct = aweme2.getPoiMallCardStruct();
                if (poiMallCardStruct != null && (music = poiMallCardStruct.getMusic()) != null && (urlList = music.getUrlList()) != null) {
                    return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
            @Override // com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIIIZZ(int r19) {
                /*
                    r18 = this;
                    r0 = r19
                    r2 = r18
                    super.LJIIIIZZ(r0)
                    com.ss.android.ugc.aweme.feed.model.Aweme r4 = r2.LJ
                    r8 = 0
                    if (r4 != 0) goto L1f
                    X.0cAO r4 = new X.0cAO
                    java.lang.String r5 = "poi_mall_client_card_show_result"
                    r6 = 0
                    java.lang.String r7 = "aweme_card_disposed"
                    r12 = 120(0x78, float:1.68E-43)
                    r9 = r8
                    r10 = r8
                    r11 = r8
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
                    X.C1005620cAP.LJ(r4, r8)
                    return
                L1f:
                    com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct r7 = r4.getPoiMallCardStruct()
                    com.bytedance.keva.Keva r0 = X.C1003920c7f.LIZ
                    java.lang.String r1 = r4.getAid()
                    java.lang.String r6 = ""
                    if (r1 != 0) goto L2e
                    r1 = r6
                L2e:
                    java.util.ArrayList<java.lang.String> r0 = X.C1003920c7f.LIZJ
                    boolean r0 = r0.contains(r1)
                    if (r0 != 0) goto La1
                    X.0cAO r9 = new X.0cAO
                    java.lang.String r10 = "poi_mall_client_card_show_result"
                    r11 = 1
                    if (r7 == 0) goto Le3
                    com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData r13 = r7.getSyncData()
                    java.lang.String r15 = r7.getMainPoiId()
                L45:
                    r17 = 80
                    r12 = r8
                    r14 = r8
                    r16 = r8
                    r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
                    if (r7 == 0) goto Ldf
                    com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData r3 = r7.getSyncData()
                    java.lang.Integer r0 = r7.getCacheSource()
                L58:
                    java.lang.String r1 = X.C1005810cAi.LIZJ(r0)
                    if (r7 == 0) goto Ldd
                    java.lang.String r0 = r7.getMainPoiId()
                L62:
                    java.util.HashMap r0 = X.C1005620cAP.LIZIZ(r3, r1, r0)
                    X.C1005620cAP.LJ(r9, r0)
                    if (r7 == 0) goto L6e
                    r7.getSyncData()
                L6e:
                    com.ss.android.ugc.aweme.poi.dcard.DCardVH r0 = r2.LIZIZ
                    android.content.Context r5 = r0.I
                    java.lang.String r0 = "getContext(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
                    if (r7 == 0) goto Lda
                    java.lang.String r3 = r7.getMainPoiId()
                    com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData r0 = r7.getSyncData()
                    if (r0 == 0) goto Ldb
                    java.lang.String r0 = r0.getLogId()
                L87:
                    java.lang.String r1 = X.C547560LSt.LJFF(r0)
                    r0 = 2
                    X.C1010620cIT.LJI(r5, r0, r3, r1)
                    boolean r0 = com.ss.android.ugc.aweme.basic.experiment.OfflineBubbleCacheExp.LIZ()
                    if (r0 == 0) goto La1
                    if (r7 == 0) goto Ld8
                    java.lang.String r0 = r7.getMainPoiId()
                L9b:
                    if (r0 != 0) goto L9e
                    r0 = r6
                L9e:
                    X.C1004820c97.LJ(r0)
                La1:
                    java.lang.String r0 = r4.getAid()
                    if (r0 == 0) goto La8
                    r6 = r0
                La8:
                    X.C1003920c7f.LJ(r6)
                    X.0cAN r0 = X.C1005600cAN.LIZ
                    r0.LJFF()
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "linkType: "
                    r1.append(r0)
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LJIIIZ
                    com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct r0 = r0.getPoiMallCardStruct()
                    if (r0 == 0) goto Lcb
                    com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData r0 = r0.getSyncData()
                    if (r0 == 0) goto Lcb
                    java.lang.String r8 = r0.getLinkType()
                Lcb:
                    r1.append(r8)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "msg"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    return
                Ld8:
                    r0 = r8
                    goto L9b
                Lda:
                    r3 = r8
                Ldb:
                    r0 = r8
                    goto L87
                Ldd:
                    r0 = r8
                    goto L62
                Ldf:
                    r3 = r8
                    r0 = r8
                    goto L58
                Le3:
                    r13 = r8
                    r15 = r8
                    goto L45
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1010250cHs.LJIIIIZZ(int):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params, viewHolder, aweme, poiDCardStruct);
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
                this.LJIIIZ = aweme;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.dcard.IPoiDCardVHDelegateProvider
    public final boolean LIZ(VideoViewHolderProducerParams params, DCardVH viewHolder, Aweme aweme, PoiDcardStruct poiDCardStruct) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        if (Intrinsics.areEqual(poiDCardStruct.scene, "PoiMallCard_dc")) {
            return true;
        }
        return false;
    }
}
