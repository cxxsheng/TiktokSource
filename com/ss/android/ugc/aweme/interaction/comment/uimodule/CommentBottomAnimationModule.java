package com.ss.android.ugc.aweme.interaction.comment.uimodule;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager;
import com.ss.android.ugc.aweme.interaction.comment.presenter.CommentBottomAnimationPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommentBottomAnimationModule extends QUIModule {
    public final CommentBottomAnimationPresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentBottomAnimationModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public CommentBottomAnimationModule() {
        super(-1, null);
        this.a = new CommentBottomAnimationPresenter();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        boolean z;
        if (!(qModel instanceof VideoItemParams)) {
            return 8;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        if (videoItemParams.getEventType() == null) {
            return 8;
        }
        Aweme aweme = videoItemParams.getAweme();
        boolean z2 = true;
        if (aweme != null && aweme.isMeteor()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String eventType = videoItemParams.getEventType();
            if (TextUtils.equals(eventType, "homepage_follow") || TextUtils.equals(eventType, "homepage_hot") || TextUtils.equals(eventType, "homepage_familiar")) {
                return 0;
            }
        }
        videoItemParams.LJI();
        String eventType2 = videoItemParams.getEventType();
        String str = FollowPublishPushLandingManager.LIZ;
        if (!TextUtils.equals(eventType2, "homepage_familiar") && !Intrinsics.areEqual("homepage_follow", eventType2)) {
            z2 = false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(z2);
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue() && !ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJJIJLIJ(videoItemParams.getAweme(), videoItemParams.getEventType())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10da, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
