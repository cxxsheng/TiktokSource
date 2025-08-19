package com.ss.android.ugc.aweme.profile.privateForward;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile DetailPageOperatorServiceImpl LIZ;

    public static DetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("forward_merge_page", new InterfaceC553750Lgw() { // from class: X.0Lgt
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C410010Fvg, BaseListPresenter<C410010Fvg>>(abstractC1023460cdB) { // from class: X.0GsU
                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = (!(abstractC1023460cdB instanceof C410010Fvg) || abstractC1023460cdB == null) ? new C410010Fvg() : abstractC1023460cdB;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Object obj;
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        PRESENTER presenter = this.mPresenter;
                        if (presenter != 0) {
                            Object[] objArr = new Object[4];
                            objArr[0] = Integer.valueOf(i);
                            C410010Fvg c410010Fvg = this.mModel;
                            if (c410010Fvg != null) {
                                obj = c410010Fvg.a;
                            } else {
                                obj = null;
                            }
                            objArr[1] = obj;
                            objArr[2] = Integer.valueOf(i);
                            objArr[3] = Boolean.valueOf(z);
                            presenter.sendRequest(objArr);
                        }
                    }
                };
            }
        });
        return map;
    }
}
