package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.C818150VwQ;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MusicCardBgMaskModule extends FeedBasicModeModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MusicCardBgMaskModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C818150VwQ() { // from class: X.0VuN
            @Override // X.C818150VwQ
            public final void unBindSafe() {
                getView().setBackground(null);
                super.unBindSafe();
            }

            @Override // X.C818150VwQ
            public final void onBindSafe(QModel qModel) {
                VideoItemParams videoItemParams;
                Aweme aweme;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
                super.onBindSafe(qModel);
                if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null) {
                    View view = getView();
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    Integer numLIZ = C817470VvK.LIZ(aweme, "gradient_effect_start");
                    if (numLIZ != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = numLIZ.intValue();
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, R.color.__res_0x7f0608d9);
                    }
                    Integer numLIZ2 = C817470VvK.LIZ(aweme, "gradient_effect_end");
                    if (numLIZ2 != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = numLIZ2.intValue();
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, R.color.__res_0x7f0608da);
                    }
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22}));
                    return;
                }
                EnsureManager.ensureNotReachHere("Get aweme failed");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsJVMKt.listOf(new MusicCardBgCoverModule(0));
    }

    public MusicCardBgMaskModule(int i) {
        super(R.id.rqc);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rqd)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id.rqd);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.feed.plato.business.music.card.MusicCardBgMaskModule.onCreateView()");
        return frameLayout;
    }
}
