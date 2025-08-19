package com.ss.android.ugc.aweme.feed.quick.uimodule;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoAbstractPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedVideoAbstractRealModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedVideoAbstractRealModule";
    }

    public FeedVideoAbstractRealModule() {
        super(R.id._4bj_res_0x7f0ac4e7);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedVideoAbstractPresenter();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0042 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r2 = 0
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r4 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r4
            if (r4 == 0) goto L40
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
        Ld:
            boolean r0 = X.C21629519e6.LJJJIL(r0)
            if (r0 != 0) goto L42
            if (r4 == 0) goto L3d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
        L19:
            boolean r0 = X.C0W41.LIZ(r0)
            if (r0 == 0) goto L42
            X.1IUN r1 = X.C1IUN.LIZJ
            if (r4 == 0) goto L3b
            java.lang.String r0 = r4.getEventType()
        L27:
            boolean r0 = r1.d(r0)
            if (r0 == 0) goto L42
            if (r4 == 0) goto L33
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.getAweme()
        L33:
            boolean r0 = X.C798550VEc.LIZ(r2)
            if (r0 != 0) goto L42
            r0 = 0
            return r0
        L3b:
            r0 = r2
            goto L27
        L3d:
            r0 = r2
            goto L19
        L3f:
            r4 = r2
        L40:
            r0 = r2
            goto Ld
        L42:
            r0 = 8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedVideoAbstractRealModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d09d8);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
