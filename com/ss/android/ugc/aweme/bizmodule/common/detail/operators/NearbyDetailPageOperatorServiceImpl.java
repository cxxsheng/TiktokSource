package com.ss.android.ugc.aweme.bizmodule.common.detail.operators;

import X.InterfaceC553750Lgw;
import Y.ACallableS396S0100000_9;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class NearbyDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile NearbyDetailPageOperatorServiceImpl LIZ;

    public static NearbyDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (NearbyDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NearbyDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("poi_street", new InterfaceC553750Lgw() { // from class: X.0hoj
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                SharkMobHelper.LIZJ("unexpected_reach", "NearbyDetailPageOperatorServiceImpl#IDetailPageOperatorGenerator#POI_STREET", "", null);
                return new C0Z3R<C410840Fx1, BaseListPresenter<C410840Fx1>>(abstractC1023460cdB) { // from class: X.16Ep
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 10;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        Intrinsics.checkNotNull(abstractC1023460cdB, "null cannot be cast to non-null type com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.viewmodel.PoiStreetJediListModel");
                        this.mModel = abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        String cityCode = feedParam.getCityCode();
                        Intrinsics.checkNotNullExpressionValue(cityCode, "getCityCode(...)");
                        String streetId = feedParam.getStreetId();
                        Intrinsics.checkNotNullExpressionValue(streetId, "getStreetId(...)");
                        String streetName = feedParam.getStreetName();
                        Intrinsics.checkNotNullExpressionValue(streetName, "getStreetName(...)");
                        Long streetAwemeId = feedParam.getStreetAwemeId();
                        Intrinsics.checkNotNullExpressionValue(streetAwemeId, "getStreetAwemeId(...)");
                        this.mPresenter.sendRequest(Integer.valueOf(i), new C2282451EFk(cityCode, streetId, streetName, streetAwemeId.longValue(), 0, feedParam.getStreetLongitude(), feedParam.getStreetLatitude()));
                        SharkMobHelper.LIZJ("unexpected_reach", "PoiStreetOperator#request", "", null);
                    }
                };
            }
        });
        map.put("from_nearby", new InterfaceC553750Lgw() { // from class: X.0hoa
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C1004440c8V(abstractC1023460cdB);
            }
        });
        map.put("homepage_fresh_subpage", new InterfaceC553750Lgw() { // from class: X.0hob
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C1004430c8U(abstractC1023460cdB);
            }
        });
        map.put("nearby_red_envelope", new InterfaceC553750Lgw() { // from class: X.0hoi
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                SharkMobHelper.LIZJ("unexpected_reach", "NearbyDetailPageOperatorServiceImpl#IDetailPageOperatorGenerator#EVENT_NEARBY_RED_ENVELOP", "", null);
                return new C0Z3R<C409990Fve, BaseListPresenter<C409990Fve>>(abstractC1023460cdB) { // from class: X.0GsR
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 7;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = (!(abstractC1023460cdB instanceof C409990Fve) || abstractC1023460cdB == null) ? new AbstractC1023460cdB<Aweme, RedEnvelopeResponse>() { // from class: X.0Fve
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final boolean isHasMore() {
                                T t2 = this.mData;
                                if (t2 != 0 && ((RedEnvelopeResponse) t2).getHasMore()) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final List<Aweme> getItems() {
                                List<Aweme> awemeList;
                                List<Aweme> mutableList;
                                RedEnvelopeResponse redEnvelopeResponse = (RedEnvelopeResponse) this.mData;
                                if (redEnvelopeResponse == null || (awemeList = redEnvelopeResponse.getAwemeList()) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) awemeList)) == null) {
                                    return new ArrayList();
                                }
                                return mutableList;
                            }

                            @Override // X.C0G80
                            public final boolean checkParams(Object... params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                if (params.length < 2 || !(params[0] instanceof Integer) || !(params[1] instanceof C410680Fwl)) {
                                    return false;
                                }
                                return true;
                            }

                            @Override // X.AbstractC1023460cdB
                            public final void loadMoreList(Object... params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                Object obj = params[1];
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeReqParams");
                                C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS396S0100000_9((C410680Fwl) obj, 29), 0);
                            }

                            @Override // X.AbstractC1023460cdB
                            public final void refreshList(Object... params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                Object obj = params[1];
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeReqParams");
                                C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS396S0100000_9((C410680Fwl) obj, 29), 0);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
                            /* JADX WARN: Type inference failed for: r0v0 */
                            /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeResponse] */
                            /* JADX WARN: Type inference failed for: r0v7 */
                            @Override // X.C0G80
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void handleData(java.lang.Object r12) {
                                /*
                                    r11 = this;
                                    com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeResponse r12 = (com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeResponse) r12
                                    com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r5 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
                                    T r10 = r11.mData
                                    com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeResponse r10 = (com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeResponse) r10
                                    r0 = 0
                                    if (r10 == 0) goto L69
                                    if (r12 == 0) goto L5a
                                    java.lang.Integer r9 = r12.getStatusCode()
                                    java.lang.Long r8 = r12.getOffset()
                                    boolean r7 = r12.getHasMore()
                                L1b:
                                    java.util.ArrayList r6 = new java.util.ArrayList
                                    r6.<init>()
                                    T r1 = r11.mData
                                    com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeResponse r1 = (com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeResponse) r1
                                    if (r1 == 0) goto L2f
                                    java.util.List r1 = r1.getAwemeList()
                                    if (r1 == 0) goto L2f
                                    r6.addAll(r1)
                                L2f:
                                    if (r12 == 0) goto L61
                                    java.util.List r1 = r12.getAwemeList()
                                    if (r1 == 0) goto L61
                                    java.util.ArrayList r4 = new java.util.ArrayList
                                    r4.<init>()
                                    java.util.Iterator r3 = r1.iterator()
                                L40:
                                    boolean r1 = r3.hasNext()
                                    if (r1 == 0) goto L5e
                                    java.lang.Object r2 = r3.next()
                                    com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
                                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.LLIIIZ(r2)
                                    if (r1 != 0) goto L56
                                    r4.add(r2)
                                    goto L40
                                L56:
                                    r4.add(r1)
                                    goto L40
                                L5a:
                                    r9 = r0
                                    r8 = r0
                                    r7 = 0
                                    goto L1b
                                L5e:
                                    r6.addAll(r4)
                                L61:
                                    com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeResponse r1 = r10.copy(r9, r8, r7, r6)
                                    if (r1 == 0) goto L69
                                    r0 = r1
                                    goto La6
                                L69:
                                    if (r12 == 0) goto La6
                                    java.util.ArrayList r4 = new java.util.ArrayList
                                    r4.<init>()
                                    java.util.List r0 = r12.getAwemeList()
                                    if (r0 == 0) goto L9c
                                    java.util.ArrayList r3 = new java.util.ArrayList
                                    r3.<init>()
                                    java.util.Iterator r2 = r0.iterator()
                                L7f:
                                    boolean r0 = r2.hasNext()
                                    if (r0 == 0) goto L99
                                    java.lang.Object r1 = r2.next()
                                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LLIIIZ(r1)
                                    if (r0 != 0) goto L95
                                    r3.add(r1)
                                    goto L7f
                                L95:
                                    r3.add(r0)
                                    goto L7f
                                L99:
                                    r4.addAll(r3)
                                L9c:
                                    java.lang.Integer r2 = r12.statusCode
                                    java.lang.Long r1 = r12.offset
                                    boolean r0 = r12.hasMore
                                    com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeResponse r0 = r12.copy(r2, r1, r0, r4)
                                La6:
                                    r11.mData = r0
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C409990Fve.handleData(java.lang.Object):void");
                            }
                        } : abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        long jLongValue;
                        Long offset;
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        PRESENTER presenter = this.mPresenter;
                        Object[] objArr = new Object[2];
                        objArr[0] = Integer.valueOf(i);
                        C410680Fwl c410680Fwl = new C410680Fwl();
                        RedEnvelopeResponse redEnvelopeResponse = (RedEnvelopeResponse) this.mPresenter.getModel().getData();
                        if (redEnvelopeResponse != null && (offset = redEnvelopeResponse.getOffset()) != null) {
                            jLongValue = offset.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        c410680Fwl.LIZ = jLongValue;
                        objArr[1] = c410680Fwl;
                        presenter.sendRequest(objArr);
                    }
                };
            }
        });
        return map;
    }
}
