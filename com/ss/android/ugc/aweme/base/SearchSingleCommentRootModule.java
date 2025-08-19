package com.ss.android.ugc.aweme.base;

import X.C860910XjC;
import X.C862300XlR;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.DividerLineModule;
import com.ss.android.ugc.aweme.base.module.InteractFollowFeedPresenter;
import com.ss.android.ugc.aweme.base.module.press.VideoPressTapPresenter;
import com.ss.android.ugc.aweme.base.module.singlecomment.SingleCommentDescModule;
import com.ss.android.ugc.aweme.base.module.singlecomment.SingleCommentHeaderModule;
import com.ss.android.ugc.aweme.base.module.singlecomment.SingleCommentImageModule;
import com.ss.android.ugc.aweme.base.module.singlecomment.SingleCommentPopularRecommendPresenter;
import com.ss.android.ugc.aweme.base.module.singlecomment.SingleCommentVideoSourceModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchSingleCommentRootModule extends SearchBaseUIModule {
    public final View i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchSingleCommentRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SingleCommentHeaderModule());
        arrayList.add(new SingleCommentDescModule());
        arrayList.add(new SingleCommentImageModule());
        arrayList.add(new SingleCommentVideoSourceModule());
        arrayList.add(new DividerLineModule(this.i));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new SearchVideoRootPresenter(this));
        C860910XjC c860910XjC = new C860910XjC();
        LJJ(c860910XjC);
        qGroupPresenter2.add(c860910XjC);
        qGroupPresenter2.add(new C862300XlR());
        qGroupPresenter2.add(new SingleCommentPopularRecommendPresenter());
        qGroupPresenter2.add(new VideoPressTapPresenter());
        InteractFollowFeedPresenter interactFollowFeedPresenter = new InteractFollowFeedPresenter();
        LJJ(interactFollowFeedPresenter);
        qGroupPresenter2.add(interactFollowFeedPresenter);
        qGroupPresenter2.add(new SearchBasePresenter() { // from class: X.0Xih
            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Z() {
                String str;
                Runnable runnable = new Runnable() { // from class: X.0Xl8
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r4 = this;
                            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1.LIZ()
                            if (r0 == 0) goto L1e
                            X.0Xih r0 = r4.a
                            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r0.h
                            if (r0 == 0) goto L10
                            java.lang.String r3 = r0.q
                            if (r3 != 0) goto L12
                        L10:
                            java.lang.String r3 = "single"
                        L12:
                            Y.ACallableS12S1100000_21 r2 = new Y.ACallableS12S1100000_21
                            X.0Xih r1 = r4.a
                            r0 = 0
                            r2.<init>(r1, r3, r0)
                            bolts.Task.callInBackground(r2)
                            return
                        L1e:
                            X.0Xih r0 = r4.a
                            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r0.h
                            if (r0 == 0) goto L10
                            X.0Xl7 r0 = r0.a
                            if (r0 == 0) goto L10
                            X.0YAt r0 = r0.LIZ()
                            if (r0 == 0) goto L10
                            java.util.List r0 = r0.LIZIZ()
                            java.util.Iterator r3 = r0.iterator()
                        L36:
                            boolean r0 = r3.hasNext()
                            r2 = 0
                            if (r0 == 0) goto L55
                            java.lang.Object r1 = r3.next()
                            boolean r0 = r1 instanceof X.C0Y2B
                            if (r0 == 0) goto L36
                        L45:
                            boolean r0 = r1 instanceof X.C0Y2B
                            if (r0 == 0) goto L4a
                            r2 = r1
                        L4a:
                            X.0Y2B r2 = (X.C0Y2B) r2
                            if (r2 == 0) goto L10
                            java.lang.String r3 = r2.LLIFFJFJJ()
                            if (r3 != 0) goto L12
                            goto L10
                        L55:
                            r1 = r2
                            goto L45
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC862110Xl8.run():void");
                    }
                };
                View viewRootView = getQContext().getUiManager().rootView();
                Aweme aweme = getAweme();
                if (aweme == null || (str = aweme.fp) == null) {
                    str = "";
                }
                C1192970h2a.LIZIZ(viewRootView, runnable, str, Boolean.TRUE);
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSingleCommentRootModule(View rootView, SearchCardParams cardParams) {
        super(null, 0, null, cardParams, 7);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(cardParams, "cardParams");
        this.i = rootView;
    }
}
