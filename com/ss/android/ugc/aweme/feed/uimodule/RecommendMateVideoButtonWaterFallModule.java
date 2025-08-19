package com.ss.android.ugc.aweme.feed.uimodule;

import X.C1078470e3u;
import X.C19418810rP;
import X.C19419810rZ;
import X.C19419910ra;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class RecommendMateVideoButtonWaterFallModule extends QUIModule {
    public final C19418810rP a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RecommendMateVideoButtonWaterFallModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public RecommendMateVideoButtonWaterFallModule() {
        super(R.id.y9d);
        this.a = new C19418810rP(RecommendMateVideoButtonWaterFallModule.class);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C1078470e3u c1078470e3u;
        if (qModel instanceof C1078470e3u) {
            c1078470e3u = (C1078470e3u) qModel;
        } else {
            c1078470e3u = null;
        }
        if (c1078470e3u == null || !this.a.a0(c1078470e3u)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        String nickname;
        String aid;
        User author;
        C19418810rP c19418810rP = this.a;
        if (i == 0) {
            boolean zY = c19418810rP.Y();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleModuleVisibility: nickname=");
            Aweme aweme = c19418810rP.j;
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(", isForceHide=");
            sb.append(zY);
            C19419810rZ.LIZ(StringBuilderCache.release(sb));
            if (zY) {
                c19418810rP.getQuery().gone();
                return true;
            }
            if (c19418810rP.getQuery().isVisible() || c19418810rP.Y()) {
                return false;
            }
            c19418810rP.X();
            String str = c19418810rP.g.f;
            Aweme aweme2 = c19418810rP.j;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            C19419910ra.LIZIZ(0, str, aid, null);
            return false;
        }
        c19418810rP.getClass();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d109e, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
