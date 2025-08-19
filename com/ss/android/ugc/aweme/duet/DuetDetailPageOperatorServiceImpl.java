package com.ss.android.ugc.aweme.duet;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DuetDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile DuetDetailPageOperatorServiceImpl LIZ;

    public static DuetDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DuetDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DuetDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_duet_page", new InterfaceC553750Lgw() { // from class: X.0Lgs
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C410000Fvf, BaseListPresenter<C410000Fvf>>(abstractC1023460cdB) { // from class: X.0Gsl
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return i + 21000;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = (!(abstractC1023460cdB instanceof C410000Fvf) || abstractC1023460cdB == null) ? new C410000Fvf() : abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        PRESENTER presenter = this.mPresenter;
                        if (presenter != 0) {
                            presenter.sendRequest(Integer.valueOf(i), feedParam.getDuetOriginId());
                        }
                    }
                };
            }
        });
        return map;
    }
}
