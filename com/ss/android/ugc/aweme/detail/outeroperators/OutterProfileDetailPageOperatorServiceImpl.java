package com.ss.android.ugc.aweme.detail.outeroperators;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OutterProfileDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile OutterProfileDetailPageOperatorServiceImpl LIZ;

    public static OutterProfileDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (OutterProfileDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new OutterProfileDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("profile_with_video_push", new InterfaceC553750Lgw() { // from class: X.0Lh6
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(final FeedParam param, final AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB == null) {
                    abstractC1023460cdB = null;
                }
                return new C0Z3R<AbstractC1023460cdB<Aweme, FeedItemList>, BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>>>(abstractC1023460cdB, param) { // from class: X.0cOv
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 2033;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        AbstractC1023460cdB<Aweme, FeedItemList> c410990FxG = abstractC1023460cdB;
                        Intrinsics.checkNotNullParameter(param, "feedParam");
                        if (c410990FxG == null) {
                            String uid = param.getUid();
                            uid = uid == null ? "" : uid;
                            String secUid = param.getSecUid();
                            c410990FxG = new C410990FxG(0, uid, secUid != null ? secUid : "", "", new ArrayList(), 48);
                        }
                        this.mModel = c410990FxG;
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
