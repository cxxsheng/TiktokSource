package com.ss.android.ugc.aweme.pad_impl.channel.common.data.operator;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadDetailCollectionOperatorExperiment;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DetailCollectionOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile DetailCollectionOperatorServiceImpl LIZ;

    public static DetailCollectionOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DetailCollectionOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DetailCollectionOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        Lazy lazy = PadDetailCollectionOperatorExperiment.LIZ;
        if (((Number) PadDetailCollectionOperatorExperiment.LIZ.getValue()).intValue() == 1) {
            HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
            map.put("homepage_pad_cinema", new InterfaceC553750Lgw() { // from class: X.0Lh9
                @Override // X.InterfaceC553750Lgw
                public final InterfaceC1351250l9s LIZ(FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    return new C0Z3R<C10BG, BaseListPresenter<C10BG>>(abstractC1023460cdB) { // from class: X.16Cg
                        @Override // X.C0Z3R, X.InterfaceC1351250l9s
                        public final int getPageType(int i) {
                            return i + 30000;
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                        {
                            this.mModel = (!(abstractC1023460cdB instanceof C10BG) || abstractC1023460cdB == null) ? new C10BG(new ArrayList(), "homepage_pad_cinema", "", 0) : abstractC1023460cdB;
                            this.mPresenter = new BaseListPresenter();
                        }

                        @Override // X.C0Z3R, X.InterfaceC1351250l9s
                        public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                            PRESENTER presenter = this.mPresenter;
                            if (presenter != 0) {
                                presenter.sendRequest(Integer.valueOf(i));
                            }
                        }
                    };
                }
            });
            map.put("homepage_pad_kids", new InterfaceC553750Lgw() { // from class: X.0Lh9
                @Override // X.InterfaceC553750Lgw
                public final InterfaceC1351250l9s LIZ(FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    return new C0Z3R<C10BG, BaseListPresenter<C10BG>>(abstractC1023460cdB) { // from class: X.16Cg
                        @Override // X.C0Z3R, X.InterfaceC1351250l9s
                        public final int getPageType(int i) {
                            return i + 30000;
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                        {
                            this.mModel = (!(abstractC1023460cdB instanceof C10BG) || abstractC1023460cdB == null) ? new C10BG(new ArrayList(), "homepage_pad_cinema", "", 0) : abstractC1023460cdB;
                            this.mPresenter = new BaseListPresenter();
                        }

                        @Override // X.C0Z3R, X.InterfaceC1351250l9s
                        public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                            PRESENTER presenter = this.mPresenter;
                            if (presenter != 0) {
                                presenter.sendRequest(Integer.valueOf(i));
                            }
                        }
                    };
                }
            });
            return map;
        }
        return null;
    }
}
