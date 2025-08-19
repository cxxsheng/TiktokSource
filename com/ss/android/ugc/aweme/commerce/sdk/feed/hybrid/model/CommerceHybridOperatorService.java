package com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.model;

import X.InterfaceC553750Lgw;
import androidx.fragment.app.Fragment;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommerceHybridOperatorService implements IDetailPageOperatorService {
    public static volatile CommerceHybridOperatorService LIZ;

    public static CommerceHybridOperatorService LIZIZ() {
        if (LIZ == null) {
            synchronized (CommerceHybridOperatorService.class) {
                if (LIZ == null) {
                    LIZ = new CommerceHybridOperatorService();
                }
            }
        }
        return LIZ;
    }

    static {
        new Object() { // from class: X.02pB
        };
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_live_video_hybrid", new InterfaceC553750Lgw() { // from class: X.0hoW
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C1030800cp1, BaseListPresenter<C1030800cp1>>(abstractC1023460cdB) { // from class: X.0cF1
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 30304;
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
                        this.mModel = abstractC1023460cdB instanceof C1030800cp1 ? abstractC1023460cdB : null;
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
