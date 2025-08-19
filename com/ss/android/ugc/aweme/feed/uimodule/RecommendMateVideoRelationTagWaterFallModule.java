package com.ss.android.ugc.aweme.feed.uimodule;

import X.AbstractC1078480e3v;
import X.C1078470e3u;
import X.C19362310iI;
import X.C933903eA;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class RecommendMateVideoRelationTagWaterFallModule extends QUIModule {
    public final C933903eA a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RecommendMateVideoRelationTagWaterFallModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.03eA] */
    public RecommendMateVideoRelationTagWaterFallModule() {
        super(R.id.y9e);
        final Class<RecommendMateVideoRelationTagWaterFallModule> cls = RecommendMateVideoRelationTagWaterFallModule.class;
        this.a = new AbstractC1078480e3v(cls) { // from class: X.03eA
            @Override // X.AbstractC1078480e3v
            public final void observeVM(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            {
                Intrinsics.checkNotNullParameter(cls, "moduleClass");
            }

            @Override // X.AbstractC1078480e3v
            public final void T(C1078470e3u c1078470e3u) {
                TextView textView;
                User author;
                super.T(c1078470e3u);
                View view = this.e;
                String recommendReason = null;
                if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_o)) != null) {
                    Aweme aweme = this.j;
                    if (aweme != null && (author = aweme.getAuthor()) != null) {
                        recommendReason = author.getRecommendReason();
                    }
                    textView.setText(recommendReason);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C1078470e3u c1078470e3u;
        User author;
        String recommendReason = null;
        if (qModel instanceof C1078470e3u) {
            c1078470e3u = (C1078470e3u) qModel;
        } else {
            c1078470e3u = null;
        }
        if (c1078470e3u == null) {
            return 8;
        }
        getClass();
        Aweme aweme = c1078470e3u.c;
        if (!C19362310iI.LIZIZ.LJIJJ(aweme, c1078470e3u.f, "")) {
            return 8;
        }
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            recommendReason = author.getRecommendReason();
        }
        if (!StringExtKt.isNotNullOrEmpty(recommendReason)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d109f, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
