package com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget;

import X.C564470LyE;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomMessageV3EmojiPresenter;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomMessageV3TextPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MentionFeedBottomMsgModule extends DetailFeedQUIModule<FeedParam> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MentionFeedBottomMsgModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new MentionFeedBottomMessageV3TextPresenter(this.a));
        qGroupPresenter2.add(new MentionFeedBottomMessageV3EmojiPresenter(this.a));
        qGroupPresenter2.add(new C564470LyE(this.a));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        String aid;
        if (qModel instanceof DetailAwemeQModel) {
            DetailAwemeQModel detailAwemeQModel = (DetailAwemeQModel) qModel;
            if (detailAwemeQModel.getAweme() != null) {
                Aweme aweme = detailAwemeQModel.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, "mention_feed_empty_aid")) {
                    return 8;
                }
            } else {
                return 8;
            }
        }
        return super.visibility(qModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionFeedBottomMsgModule(int i, IDetailFeedContext<FeedParam> detailFeedContext) {
        super(i, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1d85, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
