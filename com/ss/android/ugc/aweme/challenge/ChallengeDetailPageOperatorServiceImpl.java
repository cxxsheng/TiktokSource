package com.ss.android.ugc.aweme.challenge;

import X.InterfaceC553750Lgw;
import android.text.TextUtils;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChallengeDetailPageOperatorServiceImpl implements IDetailPageOperatorService {
    public static volatile ChallengeDetailPageOperatorServiceImpl LIZ;

    public static ChallengeDetailPageOperatorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ChallengeDetailPageOperatorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ChallengeDetailPageOperatorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_discovery_challenge", new InterfaceC553750Lgw() { // from class: X.0Lgz
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C433650Gsi(abstractC1023460cdB, "from_discovery_challenge");
            }
        });
        map.put("from_challenge", new InterfaceC553750Lgw() { // from class: X.0Lh0
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C433650Gsi(abstractC1023460cdB, "from_challenge");
            }
        });
        map.put("im_friend_recommend", new InterfaceC553750Lgw() { // from class: X.0Lgx
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C414130G5o, BaseListPresenter<C414130G5o>>(abstractC1023460cdB) { // from class: X.0Gsh
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return i + 3000;
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final boolean isDataEmpty() {
                        if (((ArrayList) this.mModel.getItems()).size() <= 1) {
                            return true;
                        }
                        return false;
                    }

                    /* JADX WARN: Type inference failed for: r0v8, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        C414130G5o c414130G5o;
                        String aid;
                        if (abstractC1023460cdB instanceof C414130G5o) {
                            c414130G5o = (C414130G5o) abstractC1023460cdB;
                        } else {
                            c414130G5o = new C414130G5o();
                        }
                        this.mModel = c414130G5o;
                        c414130G5o.getClass();
                        if (!TextUtils.isEmpty("challenge_video")) {
                            c414130G5o.f = "challenge_video";
                        }
                        List items = this.mModel.getItems();
                        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull(items);
                        this.mModel.b = (aweme == null || (aid = aweme.getAid()) == null) ? "" : aid;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        if (i == 1) {
                            this.mModel.LJIILL(Boolean.valueOf(z), feedParam.getChallengeId(), feedParam.getAid());
                            return;
                        }
                        PRESENTER presenter = this.mPresenter;
                        Object[] objArr = new Object[4];
                        objArr[0] = Integer.valueOf(i);
                        objArr[1] = feedParam.getChallengeId();
                        objArr[2] = Integer.valueOf(feedParam.getVideoType());
                        if (!isDataEmpty()) {
                            z = false;
                        }
                        objArr[3] = Boolean.valueOf(z);
                        presenter.sendRequest(objArr);
                    }
                };
            }
        });
        map.put("from_search_recalled_challenge", new InterfaceC553750Lgw() { // from class: X.0Lgy
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C0Z3R<C414130G5o, BaseListPresenter<C414130G5o>>(abstractC1023460cdB) { // from class: X.0Gsg
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return i + 3000;
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final boolean isDataEmpty() {
                        if (((ArrayList) this.mModel.getItems()).size() <= 1) {
                            return true;
                        }
                        return false;
                    }

                    /* JADX WARN: Type inference failed for: r0v8, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
                    {
                        C414130G5o c414130G5o;
                        String aid;
                        if (abstractC1023460cdB instanceof C414130G5o) {
                            c414130G5o = (C414130G5o) abstractC1023460cdB;
                        } else {
                            c414130G5o = new C414130G5o();
                        }
                        this.mModel = c414130G5o;
                        c414130G5o.getClass();
                        if (!TextUtils.isEmpty("challenge_video")) {
                            c414130G5o.f = "challenge_video";
                        }
                        List items = this.mModel.getItems();
                        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull(items);
                        this.mModel.b = (aweme == null || (aid = aweme.getAid()) == null) ? "" : aid;
                        this.mPresenter = new BaseListPresenter();
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                        this.mPresenter.sendRequest(4, feedParam.getCidFromSearch(), 2, Boolean.FALSE);
                    }
                };
            }
        });
        return map;
    }
}
