package com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike;

import X.InterfaceC553750Lgw;
import androidx.fragment.app.Fragment;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike.GuessYouLikeVideoListModel;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GuessYouLikeDetailOperatorService implements IDetailPageOperatorService {
    public static volatile GuessYouLikeDetailOperatorService LIZ;

    public static GuessYouLikeDetailOperatorService LIZIZ() {
        if (LIZ == null) {
            synchronized (GuessYouLikeDetailOperatorService.class) {
                if (LIZ == null) {
                    LIZ = new GuessYouLikeDetailOperatorService();
                }
            }
        }
        return LIZ;
    }

    static {
        new Object() { // from class: X.02pA
        };
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_guess_you_like", new InterfaceC553750Lgw() { // from class: X.0hoe
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (param.isEcNewContainer() && C326640CkV.LIZ()) {
                    return new C1013110cMU(abstractC1023460cdB);
                }
                return new C0Z3R<GuessYouLikeVideoListModel, BaseListPresenter<GuessYouLikeVideoListModel>>(abstractC1023460cdB) { // from class: X.0cMv
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 30303;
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
                        this.mModel = abstractC1023460cdB instanceof GuessYouLikeVideoListModel ? abstractC1023460cdB : null;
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
