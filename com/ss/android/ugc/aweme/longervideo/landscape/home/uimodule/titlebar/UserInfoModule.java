package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.titlebar;

import X.C2264408nH;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.xigua.uimodule.XiguaFollowModule;
import com.ss.android.ugc.aweme.longervideo.landscape.xigua.uimodule.XiguaLogoModule;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class UserInfoModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "UserInfoModule";
    }

    public UserInfoModule() {
        super(R.id.longer_video_landscape_user_layout);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new C2264408nH(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        QUIModule followModule;
        QUIModule[] qUIModuleArr = new QUIModule[3];
        if (LandscapeLayoutUIOpt.LIZLLL()) {
            followModule = new JxFollowModule();
        } else {
            followModule = new FollowModule();
        }
        qUIModuleArr[0] = followModule;
        qUIModuleArr[1] = new XiguaFollowModule();
        qUIModuleArr[2] = new XiguaLogoModule();
        return CollectionsKt__CollectionsKt.listOf((Object[]) qUIModuleArr);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!(qModel instanceof LandscapeFeedItem)) {
            return 8;
        }
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
        if (CoCreatorUtils.LJ(landscapeFeedItem.getAweme())) {
            return 8;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            if (!ILongVideoPlusService.Companion.LIZ().LJJ(landscapeFeedItem.getAweme())) {
                return 8;
            }
        }
        Aweme aweme2 = landscapeFeedItem.getAweme();
        if (aweme2 == null || aweme2.getAuthor() == null) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d233f, viewGroup, false);
        if (LandscapeLayoutUIOpt.LIZJ()) {
            IMExtKt.LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
