package com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick;

import X.C1072910duw;
import X.C509710Js6;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.interaction.mention.feed.viewmodel.MentionFeedEmojiVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MentionFeedBottomMessageV3EmojiPresenter extends DetailFeedQPresenter<FeedParam> {
    public final C1072910duw a;
    public final MentionFeedEmojiVM b;
    public final List<RemoteImageView> c;
    public LinearLayout d;

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionFeedBottomMessageV3EmojiPresenter(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = (C1072910duw) LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(detailFeedContext, 644)).getValue();
        this.b = (MentionFeedEmojiVM) LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(detailFeedContext, 645)).getValue();
        this.c = new ArrayList();
    }

    public final Map<String, String> T(String str) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_method", "mention_action_bar_quick_reply");
        linkedHashMap.put("enter_from", getDetailFeedContext().LJJIL().getEventType());
        linkedHashMap.put("fast_reply_type", "mention_feed_bottom_bar");
        linkedHashMap.put("is_mention", ProfileManager.VERSION);
        if (Intrinsics.areEqual("mention_feed_bottom_bar", "text")) {
            str2 = "ref_message";
        } else {
            str2 = "notice_emoji_lite_interaction";
        }
        linkedHashMap.put("light_interaction_type", str2);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        super.onFirstBind(qModel);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rl3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ia9);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ((ArrayList) this.c).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ia__res_0x7f0a39ba);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ((ArrayList) this.c).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ia_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            ((ArrayList) this.c).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        this.a.a.observe(getDetailFeedContext().getActivity(), new C509710Js6(new ALambdaS908S0100000_24(this, 537)));
    }
}
