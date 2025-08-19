package com.ss.android.ugc.aweme.live.extend;

import X.C938960aQt;
import X.C938980aQv;
import X.C939090aR6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FeedLiveBottomExtendTemplateModule implements IFeedBottomBtnBizModule {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(919));

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public final List<String> LIZ(QModel qModel) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        return new C938960aQt(ability);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public final View createView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new FeedBottomBtnTemplateView(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        C938980aQv c938980aQv = C938960aQt.I;
        Keva keva = (Keva) this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(keva, "<get-keva>(...)");
        String eventType = videoItemParams.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        return C939090aR6.LIZIZ(keva, eventType, videoItemParams.getAweme());
    }
}
