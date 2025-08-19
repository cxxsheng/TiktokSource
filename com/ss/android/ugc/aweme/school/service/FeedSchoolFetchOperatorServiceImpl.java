package com.ss.android.ugc.aweme.school.service;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.school.model.SchoolAwemeModel;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedSchoolFetchOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile FeedSchoolFetchOperatorServiceImpl LIZ;

    public static FeedSchoolFetchOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedSchoolFetchOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedSchoolFetchOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("school_daily", new InterfaceC553750Lgw() { // from class: X.0LhC
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<SchoolAwemeModel, BaseListPresenter<SchoolAwemeModel>>(abstractC1023460cdB) { // from class: X.0Z3P
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 26000;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = abstractC1023460cdB instanceof SchoolAwemeModel ? abstractC1023460cdB : new SchoolAwemeModel();
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(Integer.valueOf(i), feedParam.getSchoolId());
                    }
                };
            }
        });
        return map;
    }
}
