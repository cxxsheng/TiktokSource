package com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick;

import X.C1072910duw;
import X.C1072920dux;
import X.C1171504bO;
import Y.ACListenerS61S0100000_24;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MentionFeedBottomMessageV3TextPresenter extends DetailFeedQPresenter<FeedParam> {
    public final C1072910duw a;
    public MentionTextView b;
    public ConstraintLayout c;

    public final Map<String, String> T() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1072920dux value = this.a.a.getValue();
        if (value != null && value.LJII()) {
            str = "share_feed_bottom_reply_bar";
        } else {
            str = "mention_action_bar";
        }
        linkedHashMap.put("enter_method", str);
        linkedHashMap.put("enter_from", this.a.j.LIZ);
        linkedHashMap.put("fast_reply_type", "mention_feed_bottom_bar");
        linkedHashMap.put("is_mention", ProfileManager.VERSION);
        linkedHashMap.put("mention_play_method", this.a.j.LIZIZ);
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionFeedBottomMessageV3TextPresenter(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = (C1072910duw) LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(detailFeedContext, 647)).getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        if (!hasBind()) {
            this.c = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.l37);
            this.b = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rl4);
            ConstraintLayout constraintLayout = this.c;
            if (constraintLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS61S0100000_24(this, 109));
            }
            MutableLiveData<C1072920dux> mutableLiveData = ((C1072910duw) LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(getDetailFeedContext(), 646)).getValue()).a;
            if (mutableLiveData != null) {
                mutableLiveData.observeForever(new C1171504bO(new ALambdaS908S0100000_24(this, 538)));
            }
        }
    }
}
