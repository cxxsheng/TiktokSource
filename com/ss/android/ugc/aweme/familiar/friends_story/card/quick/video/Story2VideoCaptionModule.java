package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video;

import X.AnonymousClass0341;
import X.C1078470e3u;
import X.C932003dr;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.caption.Story2FeedDescriptionPresenter;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2VideoCaptionModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2VideoCaptionModule";
    }

    public Story2VideoCaptionModule() {
        super(R.id.y85);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new Story2FeedDescriptionPresenter() { // from class: X.03dv
            @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.quick.caption.Story2FeedDescriptionPresenter
            public final String b0() {
                Aweme aweme = this.j;
                if (aweme != null) {
                    return aweme.caption;
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.quick.caption.Story2FeedDescriptionPresenter
            public final String c0() {
                Aweme aweme = this.j;
                if (aweme != null) {
                    return aweme.getDesc();
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.quick.caption.Story2FeedDescriptionPresenter
            public final String d0() {
                Aweme aweme = this.j;
                if (aweme != null) {
                    return aweme.itemTitle;
                }
                return null;
            }
        });
        qGroupPresenter2.add(new C932003dr() { // from class: X.03ds
            @Override // X.C932003dr
            public final String X() {
                Aweme aweme = this.j;
                if (aweme != null) {
                    return aweme.itemTitle;
                }
                return null;
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C1078470e3u c1078470e3u;
        FamiliarFeed familiarFeed;
        Aweme aweme;
        String desc;
        if (!(qModel instanceof C1078470e3u) || (familiarFeed = (c1078470e3u = (C1078470e3u) qModel).b) == null || (aweme = familiarFeed.getAweme()) == null || (desc = aweme.getDesc()) == null || desc.length() == 0) {
            return 8;
        }
        if (AnonymousClass0341.LIZIZ(c1078470e3u.b)) {
            return AnonymousClass0341.LIZ(c1078470e3u.b, "caption_module");
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10e2, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
