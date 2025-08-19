package com.ss.android.ugc.aweme.familiar.friends_story.card.quick;

import X.AnonymousClass0341;
import X.C1078470e3u;
import X.C19452010wl;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.posttime.Story2FeedPostTimeModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.privacypermission.Story2FeedPrivacyPermissionModule;
import com.ss.android.ugc.aweme.interaction.api.waterfall.IWaterfallInteractionService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FeedInteractionModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2FeedInteractionModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QGroupPresenter2();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Story2FeedPostTimeModule());
        arrayList.add(new Story2FeedPrivacyPermissionModule());
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        IWaterfallInteractionService iWaterfallInteractionServiceLJI = c19452010wl.LJI();
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        arrayList.add(iWaterfallInteractionServiceLJI.getInteractionDiggModule(context, R.id.f6b));
        arrayList.add(c19452010wl.LJI().getInteractionCommentModule(R.id.d_5_res_0x7f0a1ff3));
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story2FeedInteractionModule(View rootView) {
        super(R.id.y8__res_0x7f0aa459);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!(qModel instanceof C1078470e3u)) {
            return 8;
        }
        C1078470e3u c1078470e3u = (C1078470e3u) qModel;
        if (AnonymousClass0341.LIZIZ(c1078470e3u.b)) {
            return AnonymousClass0341.LIZ(c1078470e3u.b, "interaction_module");
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10e4, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
