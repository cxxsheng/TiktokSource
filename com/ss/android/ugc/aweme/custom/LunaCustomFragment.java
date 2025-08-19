package com.ss.android.ugc.aweme.custom;

import X.AbstractC2192671Akw;
import X.AbstractC2194381Anh;
import X.C1363370lTQ;
import X.C2189291AfU;
import X.C2191991Ajq;
import X.C2192041Ajv;
import X.C2192291AkK;
import X.C2192381AkT;
import X.C2194401Anj;
import X.C2194581Ao1;
import X.C509150JrC;
import X.C510070Jsg;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.external.AggregatedParams;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment;
import com.ss.android.ugc.aweme.player.player.PageContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;

/* loaded from: classes42.dex */
public final class LunaCustomFragment extends MDLunaBasePlayerFragment {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f9285O = 0;
    public DspParam L;
    public boolean M;
    public final TabInfo N;

    static {
        new C2191991Ajq();
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void CV() {
        this.M = true;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/custom/LunaCustomFragment";
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LunaCustomFragment";
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final TabInfo KV() {
        return this.N;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final boolean wV() {
        return this.M;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final void RV() {
        C2192041Ajv.LIZIZ.LIZJ(LJLLLL());
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final boolean JV() {
        PageParam pageParam;
        DspParam dspParam = this.L;
        if (dspParam != null && (pageParam = dspParam.getPageParam()) != null) {
            return pageParam.getEnablePlayModeSwitch();
        }
        return true;
    }

    @Override // X.InterfaceC2193541AmL
    public final AbstractC2194381Anh LJLLLL() {
        MDCustomActivity mDCustomActivity;
        C2194401Anj c2194401Anj;
        FragmentActivity activity = getActivity();
        if ((activity instanceof MDCustomActivity) && (mDCustomActivity = (MDCustomActivity) activity) != null && (c2194401Anj = mDCustomActivity.u) != null) {
            return c2194401Anj;
        }
        return new C2194401Anj();
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final boolean OV() {
        PageParam pageParam;
        DspParam dspParam = this.L;
        if (dspParam == null || (pageParam = dspParam.getPageParam()) == null || !pageParam.getPlayWhenEnter()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        RequestParam requestParam;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) LunaCustomPlayerViewModel.class);
        LunaCustomPlayerViewModel lunaCustomPlayerViewModel = (LunaCustomPlayerViewModel) viewModel;
        DspParam dspParam = this.L;
        if (dspParam != null) {
            requestParam = dspParam.getRequestParam();
        } else {
            requestParam = null;
        }
        lunaCustomPlayerViewModel.E = requestParam;
        return (C1363370lTQ) viewModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LunaCustomFragment() {
        MiniLunaSceneName.Companion.getClass();
        MiniLunaSceneName miniLunaSceneName = MiniLunaSceneName.SINGLE_PLAY_PAGE;
        MiniLunaPage.Companion.getClass();
        this(miniLunaSceneName, MiniLunaPage.SINGLE_PLAY_PAGE);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        LunaCustomPlayerViewModel lunaCustomPlayerViewModel;
        super.observeLiveData();
        AbstractC2192671Akw abstractC2192671AkwNV = NV();
        if ((abstractC2192671AkwNV instanceof LunaCustomPlayerViewModel) && (lunaCustomPlayerViewModel = (LunaCustomPlayerViewModel) abstractC2192671AkwNV) != null) {
            C510070Jsg.LIZ(this, lunaCustomPlayerViewModel.f4587t, new ALambdaS930S0100000_46(this, 178));
            lunaCustomPlayerViewModel.v.observe(this, new C509150JrC(new ALambdaS518S0200000_46(lunaCustomPlayerViewModel, this, 30)));
        }
    }

    public final Map<String, String> UV() {
        AggregatedParams aggregatedParams;
        Map<String, String> searchLunaMobParam;
        MDLunaDataSource mDLunaDataSource;
        String subSceneName;
        String sceneName;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DspParam dspParam = this.L;
        if (dspParam != null && (aggregatedParams = dspParam.getAggregatedParams()) != null && (searchLunaMobParam = aggregatedParams.getSearchLunaMobParam()) != null) {
            linkedHashMap.putAll(searchLunaMobParam);
            MiniLunaPage.Companion.getClass();
            linkedHashMap.put("mini_page", MiniLunaPage.SINGLE_PLAY_PAGE.getPage());
            DspPlaylist dspPlaylistLJIILIIL = LJLLLL().LJIILIIL();
            if (dspPlaylistLJIILIIL != null && (str = dspPlaylistLJIILIIL.LJII) != null) {
                linkedHashMap.put("queue_type", str);
            }
            C2194581Ao1 current = LJLLLL().getCurrent();
            if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
                IPlayable lunaOriginData = mDLunaDataSource.getLunaOriginData();
                if (lunaOriginData != null && (sceneName = lunaOriginData.getSceneName()) != null) {
                    linkedHashMap.put("scene_name", sceneName);
                }
                IPlayable lunaOriginData2 = mDLunaDataSource.getLunaOriginData();
                if (lunaOriginData2 != null && (subSceneName = lunaOriginData2.getSubSceneName()) != null) {
                    linkedHashMap.put("sub_scene_name", subSceneName);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initView(android.view.View r8) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            super.initView(r8)
            X.1Akw r0 = r7.NV()
            if (r0 == 0) goto L4d
            kotlin.jvm.functions.Function1<? super X.12Y1, kotlin.Unit> r6 = r0.z
            if (r6 == 0) goto L4d
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r7.e
            r5 = 0
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.external.DiversionEntranceParam r4 = r0.e
        L19:
            com.ss.android.ugc.aweme.miniluna.util.DiversionBottomBarAction r3 = com.ss.android.ugc.aweme.miniluna.util.DiversionBottomBarAction.FirstMusicArrived
            X.1Anh r0 = r7.LJLLLL()
            X.1Ao1 r1 = r0.getCurrent()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r1 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r1
            if (r1 == 0) goto L5f
            com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable r1 = r1.getLunaOriginData()
        L2f:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable
            if (r0 == 0) goto L36
            r5 = r1
            com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable r5 = (com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable) r5
        L36:
            r2 = 0
            if (r5 == 0) goto L5d
            com.ss.android.ugc.aweme.miniluna.idl.media.Track r0 = r5.getTrack()
            if (r0 == 0) goto L5d
            boolean r1 = r0.getOnlyVipPlayable()
            r0 = 1
            if (r1 != r0) goto L5d
        L46:
            X.12Y1 r0 = com.ss.android.ugc.aweme.miniluna.util.DiversionEntranceUtils.LIZ(r4, r3, r2, r0)
            r6.invoke(r0)
        L4d:
            X.1Anh r0 = r7.LJLLLL()
            X.1AkE r1 = r0.LJFF()
            if (r1 == 0) goto L5c
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r7.e
            r1.LJIILL(r0)
        L5c:
            return
        L5d:
            r0 = 0
            goto L46
        L5f:
            r1 = r5
            goto L2f
        L61:
            r4 = r5
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.custom.LunaCustomFragment.initView(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        DspParam dspParam;
        DspParam dspParam2;
        Bundle arguments = getArguments();
        DiversionEntranceParam diversionEntranceParam = null;
        if (arguments != null) {
            dspParam = (DspParam) arguments.getParcelable("EXTRA_KEY_DSP_PARAM");
        } else {
            dspParam = null;
        }
        this.L = dspParam;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (dspParam2 = (DspParam) arguments2.getParcelable("EXTRA_KEY_DSP_PARAM")) != null) {
            dspParam2.getRequestParam();
        }
        super.onCreate(bundle);
        TabInfo tabInfo = TabInfo.DSP_PLAY_PAGE;
        PageContext pageContext = this.e;
        if (pageContext != null) {
            diversionEntranceParam = pageContext.e;
        }
        MiniLunaEnterData miniLunaEnterDataLIZJ = C2189291AfU.LIZJ(pageContext);
        C2192291AkK c2192291AkK = MiniLunaPage.Companion;
        PageContext pageContext2 = this.e;
        c2192291AkK.getClass();
        MiniLunaPage miniLunaPageLIZ = C2192291AkK.LIZ(pageContext2);
        C2192381AkT c2192381AkT = MiniLunaSceneName.Companion;
        PageContext pageContext3 = this.e;
        c2192381AkT.getClass();
        MusicLoggerUtil.LJJJI(tabInfo, diversionEntranceParam, miniLunaEnterDataLIZJ, miniLunaPageLIZ, C2192381AkT.LIZIZ(pageContext3), UV());
    }

    public LunaCustomFragment(MiniLunaSceneName miniLunaSceneName, MiniLunaPage miniLunaPage) {
        super(new Page(miniLunaSceneName, miniLunaPage, null), 1);
        this.M = true;
        this.N = TabInfo.DSP_PLAY_PAGE;
    }
}
