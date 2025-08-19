package com.ss.android.ugc.aweme.music.service;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.v2.MusicDetailFeedParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MusicDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile MusicDetailPageOperatorServiceImpl LIZ;

    public static MusicDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MusicDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MusicDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_music", new InterfaceC553750Lgw() { // from class: X.0LhA
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C1336760kmV, BaseListPresenter<C1336760kmV>>(abstractC1023460cdB) { // from class: X.0kms
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return i + ReportExperiment.REPORT_RANDOM_MAX;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = abstractC1023460cdB instanceof C1336760kmV ? abstractC1023460cdB : new C1336760kmV();
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        HashMap<String, Object> queryMap;
                        HashMap map2 = new HashMap();
                        C1338870kpu c1338870kpu = new C1338870kpu(map2);
                        c1338870kpu.LJFF(feedParam.getMusicId());
                        c1338870kpu.LJIILL.LIZJ(c1338870kpu, C1338870kpu.LJJIFFI[3], Integer.valueOf(feedParam.getVideoType()));
                        if ((feedParam instanceof MusicDetailFeedParam) && (queryMap = ((MusicDetailFeedParam) feedParam).getQueryMap()) != null) {
                            map2.putAll(queryMap);
                        }
                        this.mPresenter.sendRequest(Integer.valueOf(i), c1338870kpu);
                    }
                };
            }
        });
        map.put("from_music_related", new InterfaceC553750Lgw() { // from class: X.0LhB
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C1336750kmU, BaseListPresenter<C1336750kmU>>(abstractC1023460cdB) { // from class: X.0kmr
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return i + ReportExperiment.REPORT_RANDOM_MAX;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = (!(abstractC1023460cdB instanceof C1336750kmU) || abstractC1023460cdB == null) ? new C1336750kmU(new InterfaceC1336960kmp() { // from class: X.0kmq
                            public final List<InterfaceC1336850kme> LIZ = new ArrayList();

                            @Override // X.InterfaceC1336960kmp
                            public final List<InterfaceC1336850kme> LIZ() {
                                return this.LIZ;
                            }

                            {
                                new ArrayList();
                            }
                        }) : abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        HashMap<String, Object> queryMap;
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        HashMap map2 = new HashMap();
                        C1338870kpu c1338870kpu = new C1338870kpu(map2);
                        c1338870kpu.LJFF(feedParam.getMusicId());
                        c1338870kpu.LJIILL.LIZJ(c1338870kpu, C1338870kpu.LJJIFFI[3], Integer.valueOf(feedParam.getVideoType()));
                        if ((feedParam instanceof MusicDetailFeedParam) && (queryMap = ((MusicDetailFeedParam) feedParam).getQueryMap()) != null) {
                            map2.putAll(queryMap);
                        }
                        this.mPresenter.sendRequest(Integer.valueOf(i), c1338870kpu);
                    }
                };
            }
        });
        return map;
    }
}
