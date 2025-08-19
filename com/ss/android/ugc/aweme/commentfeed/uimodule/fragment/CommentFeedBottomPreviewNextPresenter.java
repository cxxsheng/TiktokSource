package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment;

import X.AbstractC1035410cwS;
import X.C03LA;
import X.C1035830cx8;
import X.C1036530cyG;
import Y.ACListenerS61S0100000_24;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedBottomPreviewNextPresenter extends AbstractC1035410cwS {
    public Integer f;

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        return false;
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedBottomPreviewNextUIModule.class;
    }

    @Override // X.AbstractC1035870cxC
    public final void W() {
        Integer numValueOf;
        MutableLiveData<Pair<Boolean, Integer>> mutableLiveData;
        List<? extends Comment> list;
        super.W();
        C1035830cx8 c1035830cx8 = this.d;
        if (c1035830cx8 != null && (list = c1035830cx8.LIZLLL) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        this.f = numValueOf;
        C1036530cyG c1036530cyGV = V();
        if (c1036530cyGV != null && (mutableLiveData = c1036530cyGV.A) != null) {
            mutableLiveData.observe(this.a, new C03LA(new ALambdaS885S0100000_1(this, 92)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedBottomPreviewNextPresenter(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1035410cwS, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        TextView textView = (TextView) getQuery().find(R.id.r_y_res_0x7f0a7871).view();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("下一步（");
        sb.append(this.f);
        sb.append((char) 65289);
        textView.setText(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.r_y_res_0x7f0a7871).view(), new ACListenerS61S0100000_24(this, 70));
    }
}
