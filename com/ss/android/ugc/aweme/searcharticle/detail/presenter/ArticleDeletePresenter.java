package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import X.C039S;
import X.C1068460dnl;
import X.C2177108Yc;
import Y.AObjectS158S0100000_20;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public final class ArticleDeletePresenter extends AbstractC2377509De {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 683));
    public final AObjectS158S0100000_20 c = new AObjectS158S0100000_20(this, 85);

    @Override // X.AbstractC2377409Dd
    public final void V() {
        EventBusWrapper.register(this);
        ((C1068460dnl) this.b.getValue()).l.LJ(this.c);
    }

    @Override // X.AbstractC2377409Dd, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        EventBusWrapper.unregister(this);
        ((C1068460dnl) this.b.getValue()).l.removeObserver(this.c);
        super.onUnBind();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCommonDislike(C039S event) throws Throwable {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme2 = event.LIZ;
        String aid2 = null;
        if (aweme2 != null && (aid = aweme2.getAid()) != null && aid.length() != 0) {
            C2177108Yc c2177108Yc = this.a;
            if (c2177108Yc != null && (aweme = c2177108Yc.b) != null) {
                aid2 = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                this.c.onChanged(aid);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDeleteDislike(DeleteAwemeEvent event) throws Throwable {
        String aid;
        String enterFrom;
        ArticleDetailParams articleDetailParams;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme2 = event.LIZ;
        String aid2 = null;
        if (aweme2 != null && (aid = aweme2.getAid()) != null && aid.length() != 0) {
            C2177108Yc c2177108Yc = this.a;
            if (c2177108Yc != null && (aweme = c2177108Yc.b) != null) {
                aid2 = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2) && Intrinsics.areEqual(event.LIZIZ, "long_graphic")) {
                this.c.onChanged(aid);
                Aweme aweme3 = event.LIZ;
                C2177108Yc c2177108Yc2 = this.a;
                String str = "";
                if (c2177108Yc2 == null || (articleDetailParams = c2177108Yc2.a) == null || (enterFrom = articleDetailParams.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                String str2 = event.LIZJ;
                if (str2 != null) {
                    str = str2;
                }
                EventBusWrapper.post(new DeleteAwemeEvent(aweme3, enterFrom, str));
            }
        }
    }
}
