package com.ss.android.ugc.aweme.lvideo.theater.recommend.pad;

import X.C08VH;
import X.C092G;
import X.C09DR;
import X.C09ER;
import X.C09H8;
import X.C09HB;
import X.C09HE;
import X.C09HG;
import X.C09HI;
import X.C1683170tnE;
import X.C1695730u7U;
import X.C1B9A;
import X.InterfaceC1684230tow;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.TheaterScene;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.PageCardManager;
import com.ss.android.ugc.aweme.lvideo.theater.model.PreviewLVideo;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.submodule.InfoPanelModuleKt;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.pad_api.experiment.PadCinemaExperiment;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS11S0220000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class PadRecommendVideoVH extends RecommendVideoVH {
    public int A;
    public C09H8 B;
    public C08VH z;

    @Override // com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C09L0
    public final int T() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH
    public final void p2() {
        View view = this.itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.luj);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 260));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.smu);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS6S0300000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, view, 58));
    }

    public final void s2() {
        C09DR player;
        RecommendVideoPresenter recommendVideoPresenter = (RecommendVideoPresenter) this.f.LIZ;
        InterfaceC1684230tow interfaceC1684230tow = recommendVideoPresenter.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.pause();
        }
        recommendVideoPresenter.f11162m = null;
        recommendVideoPresenter.n = null;
        if (!this.v) {
            View view = this.itemView;
            this.c = false;
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sm2)).setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH
    public final void k2() {
        String aid;
        List listLJFF;
        List<String> awemeIdList;
        String aid2;
        if (PadCinemaExperiment.LIZ()) {
            if (this.w) {
                this.v = true;
            }
            String strLIZLLL = C09HG.LIZLLL("aweme://theater/", "recommend_card_click");
            Aweme aweme = this.k;
            String str = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            String strLJFF = C09HG.LJFF(C09HG.LIZJ(C09HG.LIZ(strLIZLLL, aid), C1695730u7U.LJIIZILJ(this.k)), C1695730u7U.LJIJJLI(this.k));
            C09H8 c09h8 = this.B;
            if (c09h8 != null && (awemeIdList = c09h8.getAwemeIdList()) != null) {
                Map<Integer, Integer> map = PageCardManager.LIZ;
                Aweme aweme2 = this.k;
                if (aweme2 != null && (aid2 = aweme2.getAid()) != null) {
                    str = aid2;
                }
                listLJFF = PageCardManager.LJFF(str, awemeIdList);
            } else {
                listLJFF = null;
            }
            String strLJI = C09HG.LJI(C09HG.LJ(TheaterScene.PadCinemaTab.getValue(), C09HG.LIZIZ(strLJFF, listLJFF)));
            String str2 = j2().g;
            if (str2 == null) {
                str2 = "lvideo_page";
            }
            Intrinsics.checkNotNullParameter(strLJI, "<this>");
            Uri uri = Uri.parse(strLJI);
            if (!StringExtKt.isNotNullOrEmpty(uri.getQueryParameter("previous_page"))) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                Intrinsics.checkNotNull(builderBuildUpon);
                HunterUtilsKt.LJ(builderBuildUpon, "previous_page");
                strLJI = builderBuildUpon.appendQueryParameter("previous_page", str2).build().toString();
                Intrinsics.checkNotNullExpressionValue(strLJI, "toString(...)");
            }
            FragmentActivity activity = this.e.getActivity();
            C09HI c09hiJ2 = j2();
            c09hiJ2.getClass();
            C09HG.LJIIIIZZ(activity, strLJI, new C09HE(c09hiJ2));
            return;
        }
        super.k2();
    }

    public final void r2(Function2<? super Boolean, ? super Boolean, Unit> function2) {
        this.d = true;
        Job job = this.o;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Boolean bool = Boolean.TRUE;
        function2.invoke(bool, bool);
        q2("card_detail", "rewatch");
        C08VH c08vh = this.z;
        if (c08vh != null) {
            c08vh.LIZIZ(this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH, X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        String aid;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String aid2;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.w = false;
        this.d = false;
        String str = "";
        if (this.b) {
            RecommendVideoPresenter recommendVideoPresenter = (RecommendVideoPresenter) this.f.LIZ;
            Aweme aweme = this.k;
            if (aweme != null && (aid2 = aweme.getAid()) != null) {
                str = aid2;
            }
            recommendVideoPresenter.p0(str);
        } else {
            RecommendVideoPresenter recommendVideoPresenter2 = (RecommendVideoPresenter) this.f.LIZ;
            Aweme aweme2 = this.k;
            if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                str = aid;
            }
            recommendVideoPresenter2.getClass();
            LVTPlayerViewModel lVTPlayerViewModelI0 = recommendVideoPresenter2.i0();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recommend:");
            sb.append(str);
            lVTPlayerViewModelI0.bl1(recommendVideoPresenter2.s, StringBuilderCache.release(sb));
        }
        Aweme aweme3 = this.k;
        if (aweme3 != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            Intrinsics.checkNotNull(aweme3);
            C09ER.LIZ(this, albumInfoStruct, aweme3);
            if (!this.v && !this.b) {
                Aweme aweme4 = this.k;
                Intrinsics.checkNotNull(aweme4);
                InfoPanelModuleKt.LIZLLL(this, false, albumInfoStruct, aweme4, false);
            }
        }
        s2();
        this.v = false;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH, X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        if (this.c) {
            return;
        }
        super.LLZZLLIL(contextState, actionCallback);
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        super.onCardDisplay(contextState, cardCallback);
        C08VH c08vh = this.z;
        if (c08vh != null) {
            c08vh.LIZ(this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH
    public final void h2(PreviewLVideo data, String log) {
        String aid;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(log, "log");
        super.h2(data, log);
        RecommendVideoPresenter recommendVideoPresenter = (RecommendVideoPresenter) this.f.LIZ;
        Aweme aweme = this.k;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        recommendVideoPresenter.p0(aid);
        s2();
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH
    public final void m2(boolean z, boolean z2) {
        Aweme aweme = this.k;
        if (aweme != null) {
            this.b = false;
            this.c = true;
            RecommendVideoPresenter recommendVideoPresenter = (RecommendVideoPresenter) this.f.LIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            int i = this.A;
            recommendVideoPresenter.getClass();
            recommendVideoPresenter.i0().cl1(i, aid);
            ((RecommendVideoPresenter) this.f.LIZ).q0(aweme, this.l, z, z2);
            RecommendVideoPresenter recommendVideoPresenter2 = (RecommendVideoPresenter) this.f.LIZ;
            recommendVideoPresenter2.i0().Yk1(this.A, false);
            this.d = false;
            ViewExtensionsKt.makeGone(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sm2));
            ALambdaS835S0100000_4 aLambdaS835S0100000_4 = new ALambdaS835S0100000_4(this, 569);
            RecommendVideoPresenter recommendVideoPresenter3 = (RecommendVideoPresenter) this.f.LIZ;
            recommendVideoPresenter3.getClass();
            recommendVideoPresenter3.p = aLambdaS835S0100000_4;
            C092G.LIZ(this, new ALambdaS11S0220000_4(this, z, z2, aweme, 1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadRecommendVideoVH(Fragment fragment, C1683170tnE<RecommendVideoVH, RecommendVideoPresenter> playerContext, Function1<? super String, Unit> onFocused) {
        super(fragment, playerContext, onFocused, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        Intrinsics.checkNotNullParameter(onFocused, "onFocused");
    }
}
