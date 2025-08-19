package com.ss.android.ugc.aweme.longvideoplus.highlights;

import X.AnonymousClass1454;
import X.C1697090u9g;
import X.C1EIC;
import X.C1EID;
import X.C20792916Ia;
import X.C2312108uy;
import X.C869403Ld;
import X.InterfaceC2375809Cn;
import Y.AObserverS275S0100000_49;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longvideoplus.highlights.LandscapeHighlightFragment;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeHighlightFragment extends AbsFragment implements InterfaceC2375809Cn {
    public LandscapeActivityVM c;
    public long d;
    public C1EID e;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/longvideoplus/highlights/LandscapeHighlightFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LandscapeHighlightFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        AnnieXLynxView annieXLynxView;
        super.onDestroy();
        C1EID c1eid = this.e;
        if (c1eid != null && (annieXLynxView = c1eid.c) != null) {
            annieXLynxView.destroy();
        }
    }

    @Override // X.InterfaceC2375809Cn
    public final void onShow() {
        String str;
        Aweme currentAweme;
        this.d = System.currentTimeMillis();
        LandscapeActivityVM landscapeActivityVM = this.c;
        if (landscapeActivityVM != null) {
            str = landscapeActivityVM.g1;
            currentAweme = landscapeActivityVM.getCurrentAweme();
        } else {
            str = null;
            currentAweme = null;
        }
        C1697090u9g.LJIILJJIL(str, "highlight_panel_show", null, currentAweme, null);
    }

    @Override // X.InterfaceC2375809Cn
    public final void onHide() {
        String str;
        LandscapeActivityVM landscapeActivityVM = this.c;
        Aweme currentAweme = null;
        if (landscapeActivityVM != null) {
            str = landscapeActivityVM.g1;
            currentAweme = landscapeActivityVM.getCurrentAweme();
        } else {
            str = null;
        }
        C1697090u9g.LJIILJJIL(str, "highlight_panel_stay_time", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.d))), currentAweme, null);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Aweme aweme;
        String str;
        String str2;
        long duration;
        C1EID c1eid;
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme2;
        Video video;
        C2312108uy c2312108uyHl1;
        MutableLiveData<Integer> mutableLiveData;
        FragmentActivity activity;
        LandscapeFeedItem landscapeFeedItem2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        LandscapeActivityVM landscapeActivityVM = this.c;
        Aweme aweme3 = null;
        if (landscapeActivityVM != null && (landscapeFeedItem2 = landscapeActivityVM.A) != null) {
            aweme = landscapeFeedItem2.getAweme();
        } else {
            aweme = null;
        }
        LandscapeActivityVM landscapeActivityVM2 = this.c;
        if (landscapeActivityVM2 == null || (str = landscapeActivityVM2.g1) == null) {
            str = "";
        }
        C20792916Ia c20792916Ia = new C20792916Ia(aweme, str, true);
        C1EIC c1eic = new C1EIC() { // from class: X.0tzj
            @Override // X.C1EIC
            public final void LIZ() {
            }

            @Override // X.C1EIC
            public final void LIZIZ() {
            }

            @Override // X.C1EIC
            public final void LIZLLL() {
            }

            @Override // X.C1EIC
            public final void share() {
            }

            @Override // X.C1EIC
            public final void close() {
                LandscapeActivityVM landscapeActivityVM3 = this.LIZ.c;
                if (landscapeActivityVM3 != null) {
                    landscapeActivityVM3.ql1(-1);
                }
            }

            @Override // X.C1EIC
            public final String LIZJ() {
                C2312108uy c2312108uyHl12;
                C09B0<Pair<Integer, EpisodeHighlight>> c09b0;
                Pair<Integer, EpisodeHighlight> value;
                EpisodeHighlight second;
                String string;
                LandscapeActivityVM landscapeActivityVM3 = this.LIZ.c;
                if (landscapeActivityVM3 == null || (c2312108uyHl12 = landscapeActivityVM3.hl1()) == null || (c09b0 = c2312108uyHl12.b2) == null || (value = c09b0.getValue()) == null || (second = value.getSecond()) == null || (string = Long.valueOf(second.highlightEpisodeId).toString()) == null) {
                    return GeckoXAdapter.INVALID_BUCKET_ID;
                }
                return string;
            }

            @Override // X.C1EIC
            public final void LJ(String highlightEpisodeId) {
                LandscapeFeedItem landscapeFeedItem3;
                Aweme aweme4;
                LVideoBriefStruct lVideoBriefStruct;
                EpisodeInfoStructNew episodeInfoStructNew;
                List<EpisodeHighlight> list;
                LandscapeActivityVM landscapeActivityVM3;
                C2312108uy c2312108uyHl12;
                C09B0<Pair<Integer, EpisodeHighlight>> c09b0;
                Intrinsics.checkNotNullParameter(highlightEpisodeId, "highlightEpisodeId");
                LandscapeActivityVM landscapeActivityVM4 = this.LIZ.c;
                if (landscapeActivityVM4 != null && (landscapeFeedItem3 = landscapeActivityVM4.A) != null && (aweme4 = landscapeFeedItem3.getAweme()) != null && (lVideoBriefStruct = aweme4.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (list = episodeInfoStructNew.highlights) != null) {
                    LandscapeHighlightFragment landscapeHighlightFragment = this.LIZ;
                    int i = 0;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        EpisodeHighlight episodeHighlight = (EpisodeHighlight) obj;
                        if (Intrinsics.areEqual(String.valueOf(episodeHighlight.highlightEpisodeId), highlightEpisodeId) && (landscapeActivityVM3 = landscapeHighlightFragment.c) != null && (c2312108uyHl12 = landscapeActivityVM3.hl1()) != null && (c09b0 = c2312108uyHl12.b2) != null) {
                            C619902Ne.LIZ(c09b0, TuplesKt.to(Integer.valueOf(i), episodeHighlight));
                        }
                        i = i2;
                    }
                }
            }

            @Override // X.C1EIC
            public final void LJFF(Aweme aweme4, float f) {
                InterfaceC1684230tow interfaceC1684230towGl1;
                C09DR player;
                LandscapeActivityVM landscapeActivityVM3 = this.LIZ.c;
                if (landscapeActivityVM3 != null && (interfaceC1684230towGl1 = landscapeActivityVM3.gl1()) != null && (player = interfaceC1684230towGl1.getPlayer()) != null) {
                    player.seek(f);
                    if (player != null && player.isPaused()) {
                        player.resume();
                    }
                }
            }

            @Override // X.C1EIC
            public final void LJI(LifecycleOwner lifecycleOwner, AObserverS275S0100000_49 observer) {
                C2312108uy c2312108uyHl12;
                C09B0<Pair<Integer, EpisodeHighlight>> c09b0;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                LandscapeActivityVM landscapeActivityVM3 = this.LIZ.c;
                if (landscapeActivityVM3 != null && (c2312108uyHl12 = landscapeActivityVM3.hl1()) != null && (c09b0 = c2312108uyHl12.b2) != null) {
                    Transformations.map(c09b0, AFLambdaS387S0000000_29.get$arr$(108)).observe(lifecycleOwner, observer);
                }
            }
        };
        C1EID c1eid2 = new C1EID();
        c1eid2.d = c20792916Ia;
        c1eid2.e = c1eic;
        this.e = c1eid2;
        fragmentTransactionBeginTransaction.replace(R.id.i0b, c1eid2);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (this.c == null && (activity = getActivity()) != null) {
            ViewModelProviders.of(activity).get(LandscapeActivityVM.class);
        }
        LandscapeActivityVM landscapeActivityVM3 = this.c;
        if (landscapeActivityVM3 != null && (c2312108uyHl1 = landscapeActivityVM3.hl1()) != null && (mutableLiveData = c2312108uyHl1.c) != null) {
            mutableLiveData.observeForever(new C869403Ld(new ALambdaS917S0100000_33(this, 365)));
        }
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        FragmentActivity activity2 = getActivity();
        LandscapeActivityVM landscapeActivityVM4 = this.c;
        if (landscapeActivityVM4 != null) {
            str2 = landscapeActivityVM4.y1;
            LandscapeFeedItem landscapeFeedItem3 = landscapeActivityVM4.A;
            if (landscapeFeedItem3 != null) {
                aweme3 = landscapeFeedItem3.getAweme();
            }
        } else {
            str2 = null;
        }
        long jLJIJJLI = anonymousClass1454.LJIJJLI(activity2, aweme3, str2);
        LandscapeActivityVM landscapeActivityVM5 = this.c;
        if (landscapeActivityVM5 != null && (landscapeFeedItem = landscapeActivityVM5.A) != null && (aweme2 = landscapeFeedItem.getAweme()) != null && (video = aweme2.getVideo()) != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        if (jLJIJJLI > 0 && jLJIJJLI != duration && (c1eid = this.e) != null) {
            c1eid.xV(jLJIJJLI);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2313, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
