package com.ss.android.ugc.aweme.commentfeed.viewholder;

import X.AbstractC1035900cxF;
import X.C1035520cwd;
import X.C1035830cx8;
import X.C1036850cym;
import X.C1053000dOp;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHRootUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class CommentFeedImageViewHolder extends AbstractC1035900cxF {
    public final Lazy c;

    @Override // X.AbstractC1035900cxF
    public final void i2() throws JSONException {
        C1053000dOp.LJI("CommentFeed#ImageVH: unBind");
        ((QUIManager) this.c.getValue()).unbind(CommentFeedVHRootUIModule.class);
    }

    @Override // X.AbstractC1035900cxF
    public final void h2(Aweme aweme) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentFeed#ImageVH: onBind ");
        C1035830cx8 c1035830cx8 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        QUIManager qUIManager = (QUIManager) this.c.getValue();
        C1035520cwd c1035520cwd = new C1035520cwd();
        c1035520cwd.b = aweme;
        C1036850cym c1036850cym = this.b;
        if (c1036850cym != null) {
            c1035830cx8 = c1036850cym.c;
        }
        c1035520cwd.c = c1035830cx8;
        qUIManager.bind(CommentFeedVHRootUIModule.class, c1035520cwd);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedImageViewHolder(View layout, C1036850cym c1036850cym, CommentFeedFragment fragment) {
        Aweme aweme;
        super(layout, c1036850cym, fragment);
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(230));
        this.c = lazy;
        QUIManager qUIManager = (QUIManager) lazy.getValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.d_d_res_0x7f0a2027);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (c1036850cym != null) {
            aweme = c1036850cym.a;
        } else {
            aweme = null;
        }
        C1035520cwd c1035520cwd = new C1035520cwd();
        c1035520cwd.b = aweme;
        C1036850cym c1036850cym2 = this.b;
        c1035520cwd.c = c1036850cym2 != null ? c1036850cym2.c : null;
        CommentFeedVHRootUIModule commentFeedVHRootUIModule = new CommentFeedVHRootUIModule(viewGroup, fragment, c1035520cwd);
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init((QUIModule) commentFeedVHRootUIModule, contextRequireContext, true);
    }
}
