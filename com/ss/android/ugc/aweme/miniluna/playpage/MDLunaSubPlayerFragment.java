package com.ss.android.ugc.aweme.miniluna.playpage;

import X.AbstractC2194381Anh;
import X.C1363370lTQ;
import X.C2189241AfP;
import X.C2189261AfR;
import X.C2191251Aie;
import X.C2192191AkA;
import X.C510080Jsh;
import X.InterfaceC2192231AkE;
import X.InterfaceC2193831Amo;
import X.InterfaceC2199061AvF;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.guider.CompleteMethod;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaSubPlayerFragment;
import com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MDLunaSubPlayerFragment extends MDLunaBasePlayerFragment {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f11279O = 0;
    public AbstractC2194381Anh L;
    public String M;
    public final C2192191AkA N;

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final boolean OV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniluna/playpage/MDLunaSubPlayerFragment";
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MDLunaSubPlayerFragment";
    }

    @Override // X.InterfaceC2193541AmL
    public final AbstractC2194381Anh LJLLLL() {
        return this.L;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final String MV() {
        return this.M;
    }

    public MDLunaSubPlayerFragment() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final void RV() {
        AbstractC2194381Anh abstractC2194381Anh = this.L;
        if (abstractC2194381Anh != null) {
            C2189261AfR.LIZIZ.LIZJ(abstractC2194381Anh);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, X.InterfaceC2197911AtO
    public final void onClean() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        AbstractC2194381Anh abstractC2194381Anh = this.L;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJII(this.N);
        }
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AbstractC2194381Anh abstractC2194381Anh = this.L;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJJIFFI();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final TabInfo KV() {
        String str = LJIILIIL().a;
        if (Intrinsics.areEqual(str, "my_music")) {
            return TabInfo.DSP_MY_COLLECTION;
        }
        if (Intrinsics.areEqual(str, "others_music")) {
            return TabInfo.DSP_OTHER_COLLECTION;
        }
        return TabInfo.DSP_MY_COLLECTION;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        AbstractC2194381Anh abstractC2194381Anh = this.L;
        if (abstractC2194381Anh != null) {
            ServiceCenter serviceCenter = ServiceCenter.LIZ;
            String str = abstractC2194381Anh.a;
            serviceCenter.getClass();
            InterfaceC2192231AkE interfaceC2192231AkE = (InterfaceC2192231AkE) ServiceCenter.LIZLLL(InterfaceC2192231AkE.class, str);
            if (interfaceC2192231AkE != null) {
                interfaceC2192231AkE.onHide();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        MDLunaSubPlayerViewModel mDLunaSubPlayerViewModel;
        MutableLiveData<Unit> mutableLiveData;
        MutableLiveData<BackgroundPlayableGuideLogicCenter.GuideStatus> mutableLiveData2;
        super.observeLiveData();
        C1363370lTQ c1363370lTQ = this.f;
        if ((c1363370lTQ instanceof MDLunaSubPlayerViewModel) && (mDLunaSubPlayerViewModel = (MDLunaSubPlayerViewModel) c1363370lTQ) != null) {
            BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter = mDLunaSubPlayerViewModel.F;
            if (backgroundPlayableGuideLogicCenter != null && (mutableLiveData2 = backgroundPlayableGuideLogicCenter.d) != null) {
                mutableLiveData2.observe(this, new C510080Jsh(new ALambdaS930S0100000_46(this, 541)));
            }
            BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter2 = mDLunaSubPlayerViewModel.F;
            if (backgroundPlayableGuideLogicCenter2 != null && (mutableLiveData = backgroundPlayableGuideLogicCenter2.e) != null) {
                mutableLiveData.observe(this, new C510080Jsh(new ALambdaS896S0100000_12(this, 590)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        DspPlaylist dspPlaylistLJIILIIL;
        C2189241AfP c2189241AfPLJIIJJI;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) MDLunaSubPlayerViewModel.class);
        MDLunaSubPlayerViewModel mDLunaSubPlayerViewModel = (MDLunaSubPlayerViewModel) viewModel;
        AbstractC2194381Anh abstractC2194381AnhAl1 = mDLunaSubPlayerViewModel.al1();
        boolean zAreEqual = true;
        if (abstractC2194381AnhAl1 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) != null && (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL.LJIIJJI()) != null) {
            zAreEqual = true ^ Intrinsics.areEqual(c2189241AfPLJIIJJI, C2189241AfP.LJFF);
        }
        MDPageKey mDPageKey = this.d;
        TabInfo tabInfo = KV();
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        mDLunaSubPlayerViewModel.E = tabInfo;
        C2191251Aie c2191251Aie = new C2191251Aie(mDPageKey, tabInfo, AccountProxyService.userService().isLogin(), zAreEqual, false);
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter = new BackgroundPlayableGuideLogicCenter(mDLunaSubPlayerViewModel, mDLunaSubPlayerViewModel.E);
        backgroundPlayableGuideLogicCenter.LIZIZ(c2191251Aie);
        mDLunaSubPlayerViewModel.F = backgroundPlayableGuideLogicCenter;
        return (C1363370lTQ) viewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1AkA] */
    public MDLunaSubPlayerFragment(InterfaceC2193831Amo interfaceC2193831Amo) {
        super(interfaceC2193831Amo, new Page(null, MiniLunaPage.SUB_PLAY_PAGE, null));
        MiniLunaPage.Companion.getClass();
        this.M = "TYPE_CONTROLLER_SUB";
        this.N = new InterfaceC2199061AvF() { // from class: X.1AkA
            @Override // X.InterfaceC2199061AvF
            public final void onBufferingUpdate(float f) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onCompletion() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackTimeChanged(long j) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackTimeChangedFast(long j) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPrepare() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPrepared() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onVideoSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onError(C2195581Apd errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onLoadStateChanged(LoadingState loadingState) {
                Intrinsics.checkNotNullParameter(loadingState, "loadingState");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlayableChanged(C2194581Ao1 playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlayerInfoSet(IPlayable playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onSeekStateChanged(SeekState seekState) {
                Intrinsics.checkNotNullParameter(seekState, "seekState");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackStateChanged(PlaybackState currentState) {
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                int i = C1216540heb.LIZ[currentState.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.a.GV(CompleteMethod.CLICK_PAGE);
                    }
                } else {
                    MDLunaSubPlayerFragment mDLunaSubPlayerFragment = this.a;
                    if (mDLunaSubPlayerFragment.y) {
                        return;
                    }
                    mDLunaSubPlayerFragment.SV();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        AbstractC2194381Anh abstractC2194381Anh = this.L;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJIJ(this.N);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttach(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            super.onAttach(r4)
            android.os.Bundle r1 = r3.getArguments()
            if (r1 == 0) goto L16
            java.lang.String r0 = "KEY_PLAY_CONTROLLER_TYPE"
            java.lang.String r1 = r1.getString(r0)
            if (r1 != 0) goto L18
        L16:
            java.lang.String r1 = "TYPE_CONTROLLER_SUB"
        L18:
            r3.M = r1
            com.ss.android.ugc.aweme.dsp.MDPageKey r2 = r3.d
            if (r2 == 0) goto L34
            java.lang.String r0 = "TYPE_CONTROLLER_MAIN"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 0
            if (r0 == 0) goto L35
            X.1Aib r0 = X.C2191621AjF.LIZLLL(r2)
            if (r0 == 0) goto L3e
            X.1AlK r0 = r0.LIZ
        L2f:
            if (r0 == 0) goto L3e
            r1 = r0
        L32:
            r3.L = r1
        L34:
            return
        L35:
            X.1Aib r0 = X.C2191621AjF.LIZLLL(r2)
            if (r0 == 0) goto L3e
            X.1Al2 r0 = r0.LIZIZ
            goto L2f
        L3e:
            X.1Aib r0 = X.C2191621AjF.LIZLLL(r2)
            if (r0 == 0) goto L32
            X.1Al2 r1 = r0.LIZIZ
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.playpage.MDLunaSubPlayerFragment.onAttach(android.content.Context):void");
    }
}
