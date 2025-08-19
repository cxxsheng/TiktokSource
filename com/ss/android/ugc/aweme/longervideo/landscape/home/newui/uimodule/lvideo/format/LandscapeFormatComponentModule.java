package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.lvideo.format;

import Y.AObjectS144S0100000_4;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.ml.video.format.component.modules.FormatComponentModule;
import com.ss.android.ugc.aweme.ml.video.format.viewmodel.LVideoFormatViewModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class LandscapeFormatComponentModule extends FormatComponentModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeFormatComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public LandscapeFormatComponentModule() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        qGroupPresenter.add(new LandscapeFragmentBasePresenter(fragment) { // from class: X.08uC
            public final AObjectS144S0100000_4 u;
            public boolean v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.u = new AObjectS144S0100000_4(this, 116);
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLFZ(View view, QModel qModel) {
                String requestId;
                String str;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
                LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
                LVideoFormatViewModel lVideoFormatViewModelLIZ = LVideoFormatViewModel.Companion.LIZ(getFragment());
                if (lVideoFormatViewModelLIZ == null) {
                    return;
                }
                lVideoFormatViewModelLIZ.c = Intrinsics.areEqual(LLJZIJLIL().v.getValue(), Boolean.TRUE);
                Aweme aweme = landscapeFeedItem.getAweme();
                String aid = null;
                if (aweme != null) {
                    requestId = aweme.getRequestId();
                } else {
                    requestId = null;
                }
                Pair[] pairArr = new Pair[12];
                pairArr[0] = TuplesKt.to("log_pb", C1972707hK.LIZ.LIZIZ(requestId));
                String fromPage = landscapeFeedItem.getFromPage();
                String str2 = "";
                if (fromPage == null) {
                    fromPage = "";
                }
                pairArr[1] = TuplesKt.to("enter_from", fromPage);
                String str3 = LLJZ().k4;
                if (str3 != null) {
                    str2 = str3;
                }
                pairArr[2] = TuplesKt.to("previous_page", str2);
                pairArr[3] = TuplesKt.to("group_id", C1695730u7U.LJJI(landscapeFeedItem.getAweme()));
                if (landscapeFeedItem.isAutoPlay()) {
                    str = "auto";
                } else {
                    str = LiveAudienceAvatarConfig.DEFAULT;
                }
                pairArr[4] = TuplesKt.to("play_mode", str);
                pairArr[5] = TuplesKt.to("group_source", String.valueOf(C1695730u7U.LJJIFFI(landscapeFeedItem.getAweme())));
                pairArr[6] = TuplesKt.to("episode_type", String.valueOf(C1695730u7U.LJJ(landscapeFeedItem.getAweme())));
                pairArr[7] = TuplesKt.to("album_id", C1695730u7U.LJIIZILJ(landscapeFeedItem.getAweme()));
                pairArr[8] = TuplesKt.to("episode_id", C1695730u7U.LJIJJLI(landscapeFeedItem.getAweme()));
                pairArr[9] = TuplesKt.to("parent_group_id", LLJZ().b);
                pairArr[10] = TuplesKt.to("is_landscape_status", ProfileManager.VERSION);
                LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
                Aweme aweme2 = landscapeFeedItem.getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                }
                pairArr[11] = TuplesKt.to("enter_method", landscapeActivityVMLLJZ.il1(aid));
                lVideoFormatViewModelLIZ.a = MapsKt__MapsKt.mapOf(pairArr);
                if (!this.v) {
                    lVideoFormatViewModelLIZ.b.observe(getFragment(), this.u);
                    LLJZIJLIL().v.observe(getQContext().lifecycleOwner(), new C03LX(new ALambdaS888S0100000_4(lVideoFormatViewModelLIZ, 435)));
                    View view2 = getQuery().find(R.id.p_e_res_0x7f0a6c1a).view();
                    LLJZIJLIL().Z.observe(getQContext().lifecycleOwner(), new C03LX(new ALambdaS885S0100000_1(view2, 196)));
                    LLJZIJLIL().f.observe(getQContext().lifecycleOwner(), new C03LX(new ALambdaS888S0100000_4(lVideoFormatViewModelLIZ, 436)));
                    LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C03LX(new ALambdaS888S0100000_4(lVideoFormatViewModelLIZ, 437)));
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
                    this.v = true;
                }
            }
        });
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        qGroupPresenter.add(new OFormatComponentPresenter(fragment2));
        return qGroupPresenter;
    }
}
