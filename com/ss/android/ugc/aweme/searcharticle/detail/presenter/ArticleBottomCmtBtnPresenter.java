package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import X.C1048150dH0;
import X.C1068460dnl;
import X.C1077650e2a;
import X.C2177108Yc;
import Y.ACListenerS37S0200000_24;
import Y.AObjectS162S0100000_24;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ArticleBottomCmtBtnPresenter extends AbstractC2377509De {
    public View b;
    public TextView c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 706));

    public final C1068460dnl X() {
        return (C1068460dnl) this.d.getValue();
    }

    @Override // X.AbstractC2377409Dd
    public final void V() {
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0.LIZ.LIZJ(getQContext().activity(), new AObjectS162S0100000_24(this, 132));
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        long commentCount;
        Aweme aweme;
        AwemeStatistics statistics;
        this.b = T(R.id.a4k);
        this.c = (TextView) T(R.id.a4n);
        View view = this.b;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentContainer");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS37S0200000_24(this, view, 87));
        C2177108Yc c2177108Yc = this.a;
        if (c2177108Yc != null && (aweme = c2177108Yc.b) != null && (statistics = aweme.getStatistics()) != null) {
            commentCount = statistics.getCommentCount();
        } else {
            commentCount = 0;
        }
        Y(commentCount);
    }

    public final void Y(long j) {
        TextView textView = this.c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentNumbersText");
            textView = null;
        }
        textView.setText(C1077650e2a.LIZIZ(C1077650e2a.LIZ, j, "评论", false, false, false, 28));
    }
}
