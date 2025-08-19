package com.ss.android.ugc.aweme.familiar.friends_story.card.quick;

import X.AbstractC1078480e3v;
import X.C1078470e3u;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FeedPostTagModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2FeedPostTagModule";
    }

    public Story2FeedPostTagModule() {
        super(R.id.y9k);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC1078480e3v() { // from class: X.03dz
            public DuxTextView n;

            @Override // X.AbstractC1078480e3v
            public final void T(C1078470e3u c1078470e3u) {
                Aweme aweme;
                String str;
                DuxTextView duxTextView;
                super.T(c1078470e3u);
                if (c1078470e3u != null && (aweme = c1078470e3u.c) != null && (str = aweme.mateVideoTag) != null && (duxTextView = this.n) != null) {
                    duxTextView.setText(str);
                }
            }

            @Override // X.AbstractC1078480e3v
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ud7);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ud8);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C1078470e3u c1078470e3u;
        String str = null;
        if (qModel instanceof C1078470e3u) {
            c1078470e3u = (C1078470e3u) qModel;
        } else {
            c1078470e3u = null;
        }
        if (c1078470e3u == null) {
            return 8;
        }
        Aweme aweme = c1078470e3u.c;
        if (aweme != null) {
            str = aweme.mateVideoTag;
        }
        if (!StringExtKt.isNotNullOrEmpty(str)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10e8, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
