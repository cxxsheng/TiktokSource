package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1847680y4Z;
import X.C405390FoE;
import X.C791440UuR;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.service.PaymentUIService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedTagRootModule extends QUIModule {
    public static final /* synthetic */ int b = 0;
    public final String a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "tag";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedTagRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        FeedTagModule feedTagModule;
        String str = this.a;
        QUIModule qUIModuleLJII = null;
        if (PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIJJLI(str)) {
            C1847680y4Z.LIZIZ.LIZIZ(null, str, "module_unregister");
            feedTagModule = null;
        } else {
            feedTagModule = new FeedTagModule();
        }
        if (PaymentUIService.LJIILL().LJI(this.a)) {
            qUIModuleLJII = PaymentUIService.LJIILL().LJII();
        }
        ArrayList arrayList = new ArrayList();
        if (feedTagModule != null) {
            arrayList.add(feedTagModule);
        }
        if (qUIModuleLJII != null) {
            arrayList.add(qUIModuleLJII);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return C791440UuR.LIZ(qModel);
    }

    public FeedTagRootModule(String str, int i) {
        super(i);
        this.a = str;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        VideoItemParams videoItemParams;
        QUIAction qUIAction;
        VideoItemParams videoItemParams2;
        Aweme aweme;
        User author;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        boolean z = qModel instanceof VideoItemParams;
        String nickname = null;
        if (z) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && C405390FoE.LIZIZ(aweme2)) {
            qUIAction = QUIAction.HIDE;
        } else {
            qUIAction = QUIAction.REPLACE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleConflict, nickname: ");
        if (z && (videoItemParams2 = (VideoItemParams) qModel) != null && (aweme = videoItemParams2.getAweme()) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append(", action: ");
        sb.append(qUIAction);
        sb.append(", cur module: ");
        sb.append(this);
        sb.append(", conflictModule: ");
        sb.append(CollectionsKt___CollectionsKt.getOrNull(conflictModule, 0));
        sb.append(", size: ");
        sb.append(conflictModule.size());
        ALog.i("FeedTagRootModule", StringBuilderCache.release(sb));
        return qUIAction;
    }
}
