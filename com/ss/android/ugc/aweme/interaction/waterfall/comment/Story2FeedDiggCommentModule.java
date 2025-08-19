package com.ss.android.ugc.aweme.interaction.waterfall.comment;

import X.AnonymousClass0341;
import X.C03CP;
import X.C1078470e3u;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FeedDiggCommentModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2FeedDiggCommentModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QGroupPresenter2();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList<QUIModule> arrayList = new ArrayList<>();
        C03CP.LIZIZ.LIZJ(arrayList);
        return arrayList;
    }

    public Story2FeedDiggCommentModule(int i) {
        super(i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!(qModel instanceof C1078470e3u)) {
            return 8;
        }
        C1078470e3u c1078470e3u = (C1078470e3u) qModel;
        if (AnonymousClass0341.LIZIZ(c1078470e3u.b)) {
            if (AnonymousClass0341.LIZ(c1078470e3u.b, "digg_list_module") != 0 && AnonymousClass0341.LIZ(c1078470e3u.b, "comment_list_module") != 0) {
                return 8;
            }
            return 0;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10e3, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
