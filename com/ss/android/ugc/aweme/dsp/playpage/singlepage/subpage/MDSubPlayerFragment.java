package com.ss.android.ugc.aweme.dsp.playpage.singlepage.subpage;

import X.AbstractC2194381Anh;
import X.C1363370lTQ;
import X.C2189241AfP;
import X.C2191251Aie;
import X.C2192181Ak9;
import X.C509030Jr0;
import X.InterfaceC2192231AkE;
import X.InterfaceC2199061AvF;
import Y.AObjectS182S0100000_46;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.guider.CompleteMethod;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment;
import com.ss.android.ugc.aweme.dsp.playpage.singlepage.subpage.MDSubPlayerFragment;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MDSubPlayerFragment extends MDBasePlayerFragment {
    public static final /* synthetic */ int K = 0;
    public AbstractC2194381Anh H;
    public String I = "TYPE_CONTROLLER_SUB";

    /* renamed from: J, reason: collision with root package name */
    public final C2192181Ak9 f9636J = new InterfaceC2199061AvF() { // from class: X.1Ak9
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
            int i = C1216520heZ.LIZ[currentState.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.a.GV(CompleteMethod.CLICK_PAGE);
                }
            } else {
                MDSubPlayerFragment mDSubPlayerFragment = this.a;
                if (mDSubPlayerFragment.v) {
                    return;
                }
                mDSubPlayerFragment.RV();
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment
    public final boolean PV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playpage/singlepage/subpage/MDSubPlayerFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MDSubPlayerFragment";
    }

    @Override // X.InterfaceC2193541AmL
    public final AbstractC2194381Anh LJLLLL() {
        return this.H;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment
    public final String MV() {
        return this.I;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, X.InterfaceC2197911AtO
    public final void onClean() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        AbstractC2194381Anh abstractC2194381Anh = this.H;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJII(this.f9636J);
        }
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AbstractC2194381Anh abstractC2194381Anh = this.H;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJJIFFI();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        AbstractC2194381Anh abstractC2194381Anh = this.H;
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

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment
    public final TabInfo KV() {
        String str;
        PageContext pageContextLJIILIIL = LJIILIIL();
        if (pageContextLJIILIIL != null) {
            str = pageContextLJIILIIL.a;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "my_music")) {
            return TabInfo.DSP_MY_COLLECTION;
        }
        if (Intrinsics.areEqual(str, "others_music")) {
            return TabInfo.DSP_OTHER_COLLECTION;
        }
        return TabInfo.DSP_MY_COLLECTION;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        SubPlayerViewModel subPlayerViewModel;
        MutableLiveData<Unit> mutableLiveData;
        MutableLiveData<BackgroundPlayableGuideLogicCenter.GuideStatus> mutableLiveData2;
        super.observeLiveData();
        C1363370lTQ c1363370lTQ = this.f;
        if ((c1363370lTQ instanceof SubPlayerViewModel) && (subPlayerViewModel = (SubPlayerViewModel) c1363370lTQ) != null) {
            BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter = subPlayerViewModel.u;
            if (backgroundPlayableGuideLogicCenter != null && (mutableLiveData2 = backgroundPlayableGuideLogicCenter.d) != null) {
                mutableLiveData2.observe(this, new AObjectS182S0100000_46(this, 108));
            }
            BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter2 = subPlayerViewModel.u;
            if (backgroundPlayableGuideLogicCenter2 != null && (mutableLiveData = backgroundPlayableGuideLogicCenter2.e) != null) {
                mutableLiveData.observe(this, new C509030Jr0(new ALambdaS896S0100000_12(this, 261)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        DspPlaylist dspPlaylistLJIILIIL;
        C2189241AfP c2189241AfPLJIIJJI;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) SubPlayerViewModel.class);
        SubPlayerViewModel subPlayerViewModel = (SubPlayerViewModel) viewModel;
        AbstractC2194381Anh abstractC2194381AnhAl1 = subPlayerViewModel.al1();
        boolean zAreEqual = true;
        if (abstractC2194381AnhAl1 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) != null && (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL.LJIIJJI()) != null) {
            zAreEqual = true ^ Intrinsics.areEqual(c2189241AfPLJIIJJI, C2189241AfP.LJFF);
        }
        MDPageKey mDPageKey = this.d;
        TabInfo tabInfo = KV();
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        subPlayerViewModel.f9638t = tabInfo;
        C2191251Aie c2191251Aie = new C2191251Aie(mDPageKey, tabInfo, AccountProxyService.userService().isLogin(), zAreEqual, false);
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter = new BackgroundPlayableGuideLogicCenter(subPlayerViewModel, subPlayerViewModel.f9638t);
        backgroundPlayableGuideLogicCenter.LIZIZ(c2191251Aie);
        subPlayerViewModel.u = backgroundPlayableGuideLogicCenter;
        return (C1363370lTQ) viewModel;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        AbstractC2194381Anh abstractC2194381Anh = this.H;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJIJ(this.f9636J);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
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
            r3.I = r1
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
            r3.H = r1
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.singlepage.subpage.MDSubPlayerFragment.onAttach(android.content.Context):void");
    }
}
