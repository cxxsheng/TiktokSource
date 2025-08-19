package com.ss.android.ugc.aweme.dislike.component;

import X.C03AP;
import X.C556160Lkp;
import X.C953103hG;
import X.InterfaceC1659530tB6;
import X.InterfaceC8391039m;
import Y.AObjectS280S0000000_1;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dislike.filter.RecommendFeedFilterHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedDislikeFilterUnusedComponent extends AbsFeedComponent implements C03AP {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedDislikeFilterUnusedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        CommonFeedServiceImpl.LJJJ().LJJIJIL();
        RecommendFeedFilterHelper.LIZ.LJI(this);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJI((AObjectS280S0000000_1) this.j.getValue());
        iUserService.LIZ((AObjectS280S0000000_1) this.k.getValue());
        AccountProxyService.get().userService().removeUserChangeListener((C953103hG) this.l.getValue());
    }

    @Override // X.C03AP
    public final void LJJJLIIL(final InterfaceC8391039m<? extends Object> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: X.039l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IFeedDataContext iFeedDataContextFeedDataContext = this.a.a.feedDataContext();
                int currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition();
                List<Aweme> listV3 = iFeedDataContextFeedDataContext.v3();
                int i = currentPosition + 1;
                if (i >= listV3.size()) {
                    return;
                }
                List<Aweme> listSubList = listV3.subList(i, listV3.size());
                InterfaceC8391039m<? extends Object> interfaceC8391039m = filter;
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSubList) {
                    if (interfaceC8391039m.LIZIZ((Aweme) obj, "feed_unread")) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        iFeedDataContextFeedDataContext.LJIIJ(((Aweme) it.next()).getAid(), "none");
                    }
                }
            }
        }, 500L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedDislikeFilterUnusedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(188));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(189));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 162));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        CommonFeedServiceImpl.LJJJ().LJJIJIL();
        RecommendFeedFilterHelper.LIZ.LIZ(this);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LIZJ((AObjectS280S0000000_1) this.j.getValue());
        iUserService.LJJIJLIJ((AObjectS280S0000000_1) this.k.getValue());
        AccountProxyService.get().userService().addUserChangeListener((C953103hG) this.l.getValue());
    }
}
