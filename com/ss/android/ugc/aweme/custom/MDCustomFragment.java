package com.ss.android.ugc.aweme.custom;

import X.AbstractC2194381Anh;
import X.C1363370lTQ;
import X.C1DQL;
import X.C1DQU;
import X.C1DQX;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2194401Anj;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2259771DQe;
import X.C509160JrD;
import X.InterfaceC20284914Iq;
import X.InterfaceC2199501Avx;
import X.RunnableC1033540ctR;
import Y.AObjectS182S0100000_46;
import Y.AObjectS96S0200000_46;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.musicdsp.MDAweme;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MDCustomFragment extends MDBasePlayerFragment implements C1DQU {
    public static final /* synthetic */ int M = 0;
    public boolean H;
    public InterfaceC2199501Avx I;

    /* renamed from: J, reason: collision with root package name */
    public DspParam f9288J;
    public final RunnableC1033540ctR K = new Runnable() { // from class: X.0ctR
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            Resources resources;
            Resources resources2;
            String string = null;
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                Context context = this.a.getContext();
                Context context2 = this.a.getContext();
                if (context2 != null && (resources2 = context2.getResources()) != null) {
                    string = resources2.getString(R.string.__res_0x7f11575d);
                }
                UIUtils.displayToast(context, string);
                return;
            }
            Context context3 = this.a.getContext();
            Context context4 = this.a.getContext();
            if (context4 != null && (resources = context4.getResources()) != null) {
                string = resources.getString(R.string.__res_0x7f11575e);
            }
            UIUtils.displayToast(context3, string);
        }
    };
    public final TabInfo L = TabInfo.DSP_PLAY_PAGE;

    @Override // X.C1DQU
    public final /* synthetic */ void Ex(MusicBuzModel musicBuzModel, long j) {
    }

    @Override // X.C1DQU
    public final /* synthetic */ void Kb() {
    }

    @Override // X.C1DQU
    public final /* synthetic */ void Ma(MusicBuzModel musicBuzModel) {
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment
    public final boolean PV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/custom/MDCustomFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MDCustomFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment
    public final TabInfo KV() {
        return this.L;
    }

    @Override // X.C1DQU
    public final boolean LLILLIZIL() {
        return this.H;
    }

    @Override // X.C1DQU
    public final Activity getCurActivity() {
        return getActivity();
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC2199501Avx interfaceC2199501Avx = this.I;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.onDestroy();
        }
        this.I = null;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        InterfaceC2199501Avx interfaceC2199501Avx = this.I;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.LJJIIZ(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.H = true;
        InterfaceC2199501Avx interfaceC2199501Avx = this.I;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.LJJIIZ(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        QmiHandler.removeCallbacks2(this.f9629t, this.K);
        this.H = false;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment
    public final boolean IV() {
        PageParam pageParam;
        DspParam dspParam = this.f9288J;
        if (dspParam != null && (pageParam = dspParam.getPageParam()) != null) {
            return pageParam.getEnableDialogSplit();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment
    public final boolean JV() {
        PageParam pageParam;
        DspParam dspParam = this.f9288J;
        if (dspParam != null && (pageParam = dspParam.getPageParam()) != null) {
            return pageParam.getEnablePlayModeSwitch();
        }
        return true;
    }

    @Override // X.InterfaceC2193541AmL
    public final AbstractC2194381Anh LJLLLL() {
        if (getActivity() instanceof MDCustomActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.custom.MDCustomActivity");
            return ((MDCustomActivity) activity).u;
        }
        return new C2194401Anj();
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        super.observeLiveData();
        MDPlayerBaseViewModel mDPlayerBaseViewModelNV = NV();
        Intrinsics.checkNotNull(mDPlayerBaseViewModelNV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.custom.CustomPlayerViewModel");
        CustomPlayerViewModel customPlayerViewModel = (CustomPlayerViewModel) mDPlayerBaseViewModelNV;
        customPlayerViewModel.w.observe(this, new AObjectS96S0200000_46(this, customPlayerViewModel, 2));
        customPlayerViewModel.A.d.observe(this, new AObjectS182S0100000_46(this, 33));
        customPlayerViewModel.A.e.observe(this, new C509160JrD(new ALambdaS896S0100000_12(this, 206)));
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        boolean enablePreload;
        RequestParam requestParam;
        PageParam pageParam;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) CustomPlayerViewModel.class);
        CustomPlayerViewModel customPlayerViewModel = (CustomPlayerViewModel) viewModel;
        DspParam dspParam = this.f9288J;
        if (dspParam != null && (pageParam = dspParam.getPageParam()) != null) {
            enablePreload = pageParam.getEnablePreload();
        } else {
            enablePreload = false;
        }
        customPlayerViewModel.x = enablePreload;
        DspParam dspParam2 = this.f9288J;
        if (dspParam2 != null) {
            requestParam = dspParam2.getRequestParam();
        } else {
            requestParam = null;
        }
        customPlayerViewModel.v = requestParam;
        customPlayerViewModel.b = this.e;
        return (C1363370lTQ) viewModel;
    }

    @Override // X.C1DQU
    public final MusicBuzModel getModel() {
        C2194581Ao1 current;
        C2194521Anv c2194521Anv;
        MDMediaStruct mDMediaStruct;
        Music music;
        MDMediaStruct mDMediaStruct2;
        MDAweme aweme;
        MDMediaStruct mDMediaStruct3;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL = LJLLLL();
        String mediaType = null;
        if (abstractC2194381AnhLJLLLL != null) {
            current = abstractC2194381AnhLJLLLL.getCurrent();
        } else {
            current = null;
        }
        if (current instanceof C2194521Anv) {
            c2194521Anv = (C2194521Anv) current;
            if (c2194521Anv != null && (mDMediaStruct3 = c2194521Anv.LIZ) != null) {
                mediaType = mDMediaStruct3.getMediaType();
            }
        } else {
            c2194521Anv = null;
        }
        if (Intrinsics.areEqual(mediaType, "2")) {
            if (c2194521Anv != null && (mDMediaStruct2 = c2194521Anv.LIZ) != null && (aweme = mDMediaStruct2.getAweme()) != null) {
                music = aweme.getMusic();
                if (music == null) {
                }
            }
            music = new Music();
        } else {
            if (c2194521Anv != null && (mDMediaStruct = c2194521Anv.LIZ) != null) {
                music = mDMediaStruct.getMusic();
                if (music == null) {
                }
            }
            music = new Music();
        }
        MusicBuzModel.Companion.getClass();
        return C2259771DQe.LIZ(music);
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        DspParam dspParam;
        DspParam dspParam2;
        Bundle arguments = getArguments();
        if (arguments != null) {
            dspParam = (DspParam) arguments.getParcelable("EXTRA_KEY_DSP_PARAM");
        } else {
            dspParam = null;
        }
        this.f9288J = dspParam;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (dspParam2 = (DspParam) arguments2.getParcelable("EXTRA_KEY_DSP_PARAM")) != null) {
            dspParam2.getRequestParam();
        }
        super.onCreate(bundle);
        this.H = true;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1DQL c1dqlLJIL = MusicServiceV2Impl.LIZJ().LJIL(this);
        c1dqlLJIL.LJJI();
        c1dqlLJIL.LJFF(new InterfaceC20284914Iq() { // from class: X.1Akt
            @Override // X.InterfaceC20284914Iq
            public final void LIZ() {
            }
        });
        c1dqlLJIL.LJ = new C1DQX() { // from class: X.1Ako
            @Override // X.C1DQX
            public final void LJJIFFI() {
            }

            @Override // X.C1DQX
            public final void LJJII() {
            }

            @Override // X.C1DQX
            public final void LJL() {
            }

            @Override // X.C1DQX
            public final void onStartPlay() {
            }
        };
        this.I = c1dqlLJIL;
    }

    @Override // X.C1DQU
    public final void LLLLLIL(final String str, final MusicBuzModel musicBuzModel, final String str2) {
        C2191221Aib c2191221AibLIZLLL;
        C2194401Anj c2194401Anj;
        if (musicBuzModel != null && musicBuzModel.getMusic() != null && (getActivity() instanceof Activity)) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("OriginMusic", new SimpleServiceLoadCallback() { // from class: X.0l24
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    String enterFrom;
                    MobParam mobParam;
                    MobParam mobParam2;
                    Intrinsics.checkNotNullParameter(service, "service");
                    IRecordService iRecordServiceRecordService = service.uiService().recordService();
                    FragmentActivity activity = this.LIZ.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                    RecordConfig.Builder builder = new RecordConfig.Builder();
                    String str3 = str2;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    builder.musicOrigin(str3);
                    String str5 = str;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    builder.musicPath(str4);
                    builder.shootWay("musician_personal_homepage");
                    DspParam dspParam = this.LIZ.f9288J;
                    String enterFrom2 = null;
                    if (dspParam != null && (mobParam2 = dspParam.getMobParam()) != null) {
                        enterFrom = mobParam2.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    builder.enterFrom(enterFrom);
                    DspParam dspParam2 = this.LIZ.f9288J;
                    if (dspParam2 != null && (mobParam = dspParam2.getMobParam()) != null) {
                        enterFrom2 = mobParam.getEnterFrom();
                    }
                    builder.shootEnterFrom(enterFrom2);
                    builder.enterMethod("music_dsp");
                    RecordConfig recordConfigBuild = builder.build();
                    MusicModel musicModelConvertToMusicModel = musicBuzModel.getMusic().convertToMusicModel();
                    Intrinsics.checkNotNullExpressionValue(musicModelConvertToMusicModel, "convertToMusicModel(...)");
                    iRecordServiceRecordService.startRecord((Activity) activity, recordConfigBuild, musicModelConvertToMusicModel, true);
                }
            });
            MDPageKey mDPageKey = this.d;
            if (mDPageKey != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null && (c2194401Anj = c2191221AibLIZLLL.LIZJ) != null) {
                c2194401Anj.pause(null);
            }
        }
    }
}
