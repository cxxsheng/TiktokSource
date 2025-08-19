package com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.operator;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.HashMap;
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
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("media_history", new InterfaceC553750Lgw() { // from class: X.0Lgu
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C410510FwU, BaseListPresenter<C410510FwU>>(abstractC1023460cdB) { // from class: X.0GsT
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return i + 30000;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = (!(abstractC1023460cdB instanceof C410510FwU) || abstractC1023460cdB == null) ? new C410510FwU(new ArrayList()) : abstractC1023460cdB;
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
}
