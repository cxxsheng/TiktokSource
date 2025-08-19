package com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview;

import X.AbstractC1309490k4W;
import X.C0VSS;
import X.C1305620jyH;
import X.C1309060k3p;
import X.C1309070k3q;
import X.C1309510k4Y;
import X.C1310450k64;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C2224908gu;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.actionapi.TeenAwemeActionApi;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.Observable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LikeActionViewHelperQuickWrapper extends AbstractC1309490k4W {
    public String LIZLLL;
    public final C1309510k4Y LJ;

    @Override // X.InterfaceC1309500k4X
    public final int LJI() {
        return R.string.__res_0x7f118a10;
    }

    @Override // X.InterfaceC1309520k4Z
    public final C1309510k4Y LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC1309500k4X
    public final List<String> LJFF() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"group_id", "impr_id", "author_id", "to_user_id", "duration", "enter_method", "if_follow", "enter_from", "is_fullscreen", "search_id", "search_attach_info", "search_result_id", "search_keyword"});
    }

    @Override // X.InterfaceC1309500k4X
    public final boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return ModelExtKt.LJIIIIZZ(aweme);
    }

    @Override // X.InterfaceC1309500k4X
    public final String LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (ModelExtKt.LJIIIIZZ(aweme)) {
            return "like_cancel";
        }
        return "like";
    }

    @Override // X.InterfaceC1309500k4X
    public final long LJIIIIZZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            return statistics.getDiggCount();
        }
        return 0L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LikeActionViewHelperQuickWrapper(LikeViewHelper actionViewHelper) {
        ViewModel viewModel;
        TeenAmeBaseFragment teenAmeBaseFragment;
        super(actionViewHelper);
        Intrinsics.checkNotNullParameter(actionViewHelper, "actionViewHelper");
        this.LIZLLL = "";
        C1310450k64 c1310450k64 = actionViewHelper.b;
        if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null) {
            try {
                viewModel = new ViewModelProvider(teenAmeBaseFragment).get((Class<ViewModel>) TeenSearchGeneralLottieVM.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.gen.car.sin7.act19.lik6", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            viewModel = null;
        }
        TeenSearchGeneralLottieVM teenSearchGeneralLottieVM = (TeenSearchGeneralLottieVM) viewModel;
        this.LJ = teenSearchGeneralLottieVM != null ? (C1309510k4Y) teenSearchGeneralLottieVM.a.getValue() : null;
    }

    @Override // X.InterfaceC1309500k4X
    public final void LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Context context = this.LIZ.LJIIJJI().getContext();
        MobParams mobParamsLJII = C2224908gu.LJII(this.LIZ.LJIIJJI());
        TeenTrackMobHelper teenTrackMobHelper = TeenTrackMobHelper.LIZ;
        C0VSS c0vss = new C0VSS();
        teenTrackMobHelper.putMobParams(c0vss, mobParamsLJII.getExtraMob());
        C1305620jyH.LIZIZ.showLogin(context, mobParamsLJII.getEnterFrom(), "like", c0vss.LIZ, new ALambdaS553S0200000_28(this, aweme, 93));
    }

    @Override // X.InterfaceC1309500k4X
    public final Observable<BaseResponse> LJ(Aweme aweme) {
        int i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1311310k7S c1311310k7SLIZJ = C1311300k7R.LIZJ();
        if (!ModelExtKt.LJIIIIZZ(aweme)) {
            i = 1;
        } else {
            i = 2;
        }
        c1311310k7SLIZJ.LIZLLL = i;
        c1311310k7SLIZJ.LJFF = 1;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        c1311310k7SLIZJ.LJI = aid;
        this.LIZLLL = c1311310k7SLIZJ.LIZ;
        int i2 = !ModelExtKt.LJIIIIZZ(aweme) ? 1 : 0;
        TeenAwemeActionApi.RetrofitApi retrofitApi = TeenAwemeActionApi.LIZ;
        return TeenAwemeActionApi.LIZ.diggAweme(aweme.getAid(), i2, 0);
    }

    @Override // X.InterfaceC1309500k4X
    public final void LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        boolean z = !ModelExtKt.LJIIIIZZ(aweme);
        C1309060k3p.LIZ.getClass();
        C1309070k3q.LIZJ(z);
        ModelExtKt.LJIILIIL(aweme, z);
        EventBusWrapper.post(new DiggChangeEvent(aweme, z));
        LJIILJJIL(aweme);
        C1311300k7R.LIZIZ(this.LIZLLL);
    }

    public final int LJIILL(Aweme aweme, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!ModelExtKt.LJIIIIZZ(aweme)) {
            return R.string.__res_0x7f112497;
        }
        return R.string.__res_0x7f11b4dc;
    }

    @Override // X.AbstractC1309490k4W
    public final void LJIIJ(Aweme aweme, Throwable throwable) {
        int i;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        UiExtKt.LJIJI(Integer.valueOf(LJIILL(aweme, throwable)));
        LJIILJJIL(aweme);
        if (!NetworkUtils.isNetworkAvailable(UiExtKt.LJI())) {
            i = 1;
        } else {
            i = 2;
        }
        C1311300k7R.LIZ(Integer.valueOf(i), this.LIZLLL, "");
    }
}
