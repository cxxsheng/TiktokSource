package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.awemelist.stereotype;

import X.InterfaceC553750Lgw;
import androidx.fragment.app.Fragment;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TagDetailOperatorService implements IDetailPageOperatorService {
    public static volatile TagDetailOperatorService LIZ;

    public static TagDetailOperatorService LIZIZ() {
        if (LIZ == null) {
            synchronized (TagDetailOperatorService.class) {
                if (LIZ == null) {
                    LIZ = new TagDetailOperatorService();
                }
            }
        }
        return LIZ;
    }

    static {
        new Object() { // from class: X.02rW
        };
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        map.put("from_tag_detail", new InterfaceC553750Lgw() { // from class: X.0lEE
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                final C20633515hq c20633515hq;
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB instanceof C20633515hq) {
                    c20633515hq = (C20633515hq) abstractC1023460cdB;
                } else {
                    c20633515hq = null;
                }
                return new C0Z3R<C20633515hq, BaseListPresenter<C20633515hq>>(c20633515hq) { // from class: X.0mYd
                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 20211012;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, X.0mYf] */
                    {
                        this.mModel = c20633515hq;
                        this.mPresenter = new BaseListPresenter<C20633515hq>() { // from class: X.0mYf
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ
                            public final void unBindView() {
                                ((C20633515hq) getModel()).a.h = null;
                                super.unBindView();
                            }

                            @Override // X.C2244551CmQ
                            public final void bindModel(C0G80 c0g80) {
                                C20633515hq c20633515hq2 = (C20633515hq) c0g80;
                                super.bindModel(c20633515hq2);
                                if (c20633515hq2 != null) {
                                    c20633515hq2.a.h = c20633515hq2.b;
                                }
                            }
                        };
                    }

                    @Override // X.C0Z3R, X.InterfaceC1351250l9s
                    public final boolean init(Fragment owner) {
                        Intrinsics.checkNotNullParameter(owner, "owner");
                        if (this.mModel != 0) {
                            return true;
                        }
                        return false;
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
