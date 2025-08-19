package com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo;

import X.InterfaceC553750Lgw;
import androidx.fragment.app.Fragment;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListModel;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECKolVideoListOperatorService implements IDetailPageOperatorService {
    public static volatile ECKolVideoListOperatorService LIZ;

    public static ECKolVideoListOperatorService LIZIZ() {
        if (LIZ == null) {
            synchronized (ECKolVideoListOperatorService.class) {
                if (LIZ == null) {
                    LIZ = new ECKolVideoListOperatorService();
                }
            }
        }
        return LIZ;
    }

    static {
        new Object() { // from class: X.02rV
        };
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_kol_product_video", new InterfaceC553750Lgw() { // from class: X.0hoX
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<ECKolVideoListModel, BaseListPresenter<ECKolVideoListModel>>(abstractC1023460cdB) { // from class: X.0cMw
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 30306;
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final boolean init(Fragment owner) {
                        Intrinsics.checkNotNullParameter(owner, "owner");
                        if (this.mModel != 0) {
                            return true;
                        }
                        return false;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        this.mModel = abstractC1023460cdB instanceof ECKolVideoListModel ? abstractC1023460cdB : null;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(Integer.valueOf(i));
                    }
                };
            }
        });
        return map;
    }
}
