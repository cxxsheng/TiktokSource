package com.ss.android.ugc.aweme.dsp.anchor;

import X.AbstractC2194381Anh;
import X.C0L4C;
import X.C1307804xN;
import X.C1363370lTQ;
import X.C1690690tzM;
import X.C18RH;
import X.C2187571Aci;
import X.C2187631Aco;
import X.C2187861AdB;
import X.C2188011AdQ;
import X.C2188021AdR;
import X.C2189241AfP;
import X.C2191221Aib;
import X.C2191591AjC;
import X.C2191621AjF;
import X.C2191871Aje;
import X.C2192731Al2;
import X.C2193201Aln;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C418600GMt;
import X.C540700L2j;
import X.InterfaceC2187691Acu;
import X.InterfaceC2188061AdV;
import X.InterfaceC2191941Ajl;
import X.InterfaceC2199991Awk;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0300000_6;
import Y.ACListenerS82S0100000_46;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musiclist.player.SingleSongPlayList;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.commerce.Anchor;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedCreateMusicPlaylistFragment extends MDBaseFragment implements InterfaceC2188061AdV, InterfaceC2191941Ajl, InterfaceC2187691Acu, InterfaceC2199991Awk {
    public static final /* synthetic */ int K = 0;
    public DmtTextView A;
    public RecyclerView B;
    public DmtTextView C;
    public RecyclerView D;
    public LinearLayout E;
    public View F;
    public LinearLayout G;
    public int H;
    public FeedAnchorPlaylistVideoCreatePageReportData I;

    /* renamed from: J, reason: collision with root package name */
    public Boolean f9569J;
    public C2192731Al2 n;
    public final C2188021AdR o;
    public final C2188021AdR p;
    public TextView q;
    public TextView r;
    public RemoteImageView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f9570t;
    public TextView u;
    public RelativeLayout v;
    public ViewGroup w;
    public DmtTextView x;
    public ImageView y;
    public DmtTextView z;

    @Override // X.InterfaceC2191941Ajl
    public final void Xs() {
    }

    @Override // X.InterfaceC2191941Ajl
    public final void dx() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/anchor/FeedCreateMusicPlaylistFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedCreateMusicPlaylistFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d2405;
    }

    @Override // X.InterfaceC2187691Acu
    public final void nW0() {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean seek() {
        return false;
    }

    public final FeedCreateMusicPlaylistFragmentViewModel HV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (c1363370lTQ instanceof FeedCreateMusicPlaylistFragmentViewModel) {
            return (FeedCreateMusicPlaylistFragmentViewModel) c1363370lTQ;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C2192731Al2 c2192731Al2 = this.n;
        if (c2192731Al2 != null) {
            c2192731Al2.LJJIII(this);
        }
        EventBusWrapper.post(this.I);
    }

    public FeedCreateMusicPlaylistFragment() {
        super(0);
        C2188021AdR c2188021AdR = new C2188021AdR(this);
        c2188021AdR.setShowFooter(false);
        this.o = c2188021AdR;
        C2188021AdR c2188021AdR2 = new C2188021AdR(this);
        c2188021AdR2.setShowFooter(false);
        this.p = c2188021AdR2;
        this.H = 1;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        DspPlaylist dspPlaylistLJIILIIL;
        super.onDetach();
        C2192731Al2 c2192731Al2 = this.n;
        if (c2192731Al2 != null) {
            c2192731Al2.stop(null);
        }
        C2192731Al2 c2192731Al22 = this.n;
        if (c2192731Al22 != null && (dspPlaylistLJIILIIL = c2192731Al22.LJIILIIL()) != null) {
            dspPlaylistLJIILIIL.LIZ(-1);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        C2187861AdB c2187861AdB;
        super.onPause();
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV != null && (c2187861AdB = feedCreateMusicPlaylistFragmentViewModelHV.j) != null && c2187861AdB.LIZJ) {
            feedCreateMusicPlaylistFragmentViewModelHV.cl1(c2187861AdB);
        }
    }

    @Override // X.InterfaceC2187691Acu
    public final void Qa() {
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV;
        HashMap mapLIZJ = C2188011AdQ.LIZJ();
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = this.I;
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            feedAnchorPlaylistVideoCreatePageReportData.h = C2188011AdQ.LIZIZ();
        } else {
            feedAnchorPlaylistVideoCreatePageReportData = null;
        }
        MusicLoggerUtil.LJIILL("kTempMusicPlaylistID", "content_upload", mapLIZJ, feedAnchorPlaylistVideoCreatePageReportData, "create_playlist");
        FragmentActivity activity = getActivity();
        if (activity != null && (feedCreateMusicPlaylistFragmentViewModelHV = HV()) != null) {
            feedCreateMusicPlaylistFragmentViewModelHV.Yk1(new ALambdaS518S0200000_46(this, activity, 34), new ALambdaS886S0100000_2(this, 198));
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        }
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV != null) {
            feedCreateMusicPlaylistFragmentViewModelHV.dl1(null);
        }
    }

    @Override // X.InterfaceC2187691Acu
    public final void pe() {
        HashMap mapLIZJ = C2188011AdQ.LIZJ();
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = this.I;
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            feedAnchorPlaylistVideoCreatePageReportData.h = C2188011AdQ.LIZIZ();
        } else {
            feedAnchorPlaylistVideoCreatePageReportData = null;
        }
        MusicLoggerUtil.LJIILL("kTempMusicPlaylistID", "shoot", mapLIZJ, feedAnchorPlaylistVideoCreatePageReportData, "create_playlist");
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV != null) {
            feedCreateMusicPlaylistFragmentViewModelHV.Yk1(new ALambdaS930S0100000_46(this, 197), new ALambdaS886S0100000_2(this, 197));
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        String string;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) FeedCreateMusicPlaylistFragmentViewModel.class);
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModel = (FeedCreateMusicPlaylistFragmentViewModel) viewModel;
        feedCreateMusicPlaylistFragmentViewModel.c = this.n;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("EXTRA_KEY_CREATE_PLAYLIST_CACHE", "")) != null) {
            str = string;
        }
        feedCreateMusicPlaylistFragmentViewModel.k = str;
        feedCreateMusicPlaylistFragmentViewModel.el1();
        return (C1363370lTQ) viewModel;
    }

    @Override // X.InterfaceC2191941Ajl
    public final void Ue() {
        Object second;
        String str;
        MobParam mobParam;
        Pair pair = new Pair(getContext(), C2188011AdQ.LIZJ.getValue());
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            SongListInfo songListInfo = (SongListInfo) second;
            Context context = (Context) first;
            PageContext pageContext = this.e;
            PageContext pageContext2 = null;
            mobParam = null;
            MobParam mobParam2 = null;
            if (pageContext != null) {
                PageContext.CREATOR.getClass();
                PageContext pageContextLIZ = C2191591AjC.LIZ(pageContext);
                PageContext pageContext3 = this.e;
                if (pageContext3 != null && (mobParam = pageContext3.c) != null) {
                    mobParam2 = (MobParam) C418600GMt.LIZ(mobParam);
                }
                pageContextLIZ.c = mobParam2;
                if (mobParam2 != null) {
                    PageContext pageContext4 = this.e;
                    if (pageContext4 == null || (str = pageContext4.a) == null) {
                        str = "feed_anchor_playlist_video_create_page";
                    }
                    mobParam2.setEnterFrom(str);
                }
                MobParam mobParam3 = pageContextLIZ.c;
                if (mobParam3 != null) {
                    mobParam3.setEnterMethod("settings");
                }
                pageContext2 = pageContextLIZ;
            }
            C2187631Aco.LIZ(context, songListInfo, pageContext2, false);
        }
    }

    @Override // X.InterfaceC2191941Ajl
    public final void Yb() {
        Object second;
        PageContext pageContextLIZ;
        String previousPage;
        MobParam mobParam;
        String str;
        Pair pair = new Pair(getContext(), C2188011AdQ.LIZJ.getValue());
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            Context context = (Context) first;
            String id = ((SongListInfo) second).getId();
            if (id != null) {
                PageContext pageContext = this.e;
                if (pageContext != null) {
                    PageContext.CREATOR.getClass();
                    pageContextLIZ = C2191591AjC.LIZ(pageContext);
                    MobParam mobParam2 = pageContextLIZ.c;
                    if (mobParam2 != null) {
                        mobParam2.setEnterMethod("settings");
                    }
                    MobParam mobParam3 = pageContextLIZ.c;
                    if (mobParam3 != null) {
                        mobParam3.setEmpty(C2188011AdQ.LIZIZ());
                    }
                    MobParam mobParam4 = pageContextLIZ.c;
                    if (mobParam4 != null) {
                        PageContext pageContext2 = this.e;
                        if (pageContext2 == null || (str = pageContext2.a) == null) {
                            str = "feed_anchor_playlist_video_create_page";
                        }
                        mobParam4.setEnterFrom(str);
                    }
                    MobParam mobParam5 = pageContextLIZ.c;
                    if (mobParam5 != null) {
                        PageContext pageContext3 = this.e;
                        if (pageContext3 == null || (mobParam = pageContext3.c) == null || (previousPage = mobParam.getPreviousPage()) == null) {
                            previousPage = "";
                        }
                        mobParam5.setPreviousPage(previousPage);
                    }
                } else {
                    pageContextLIZ = null;
                }
                C540700L2j.LIZ(context, id, 2, pageContextLIZ, true, false);
            }
        }
    }

    @Override // X.InterfaceC2191941Ajl
    public final void iB() {
        Object second;
        PageContext pageContextLIZ;
        String previousPage;
        MobParam mobParam;
        String str;
        Pair pair = new Pair(getContext(), "kTempMusicPlaylistID");
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            String str2 = (String) second;
            Context context = (Context) first;
            PageContext pageContext = this.e;
            if (pageContext != null) {
                PageContext.CREATOR.getClass();
                pageContextLIZ = C2191591AjC.LIZ(pageContext);
                MobParam mobParam2 = pageContextLIZ.c;
                if (mobParam2 != null) {
                    mobParam2.setEnterMethod("settings");
                }
                MobParam mobParam3 = pageContextLIZ.c;
                if (mobParam3 != null) {
                    mobParam3.setEmpty(C2188011AdQ.LIZIZ());
                }
                MobParam mobParam4 = pageContextLIZ.c;
                if (mobParam4 != null) {
                    PageContext pageContext2 = this.e;
                    if (pageContext2 == null || (str = pageContext2.a) == null) {
                        str = "feed_anchor_playlist_video_create_page";
                    }
                    mobParam4.setEnterFrom(str);
                }
                MobParam mobParam5 = pageContextLIZ.c;
                if (mobParam5 != null) {
                    PageContext pageContext3 = this.e;
                    if (pageContext3 == null || (mobParam = pageContext3.c) == null || (previousPage = mobParam.getPreviousPage()) == null) {
                        previousPage = "";
                    }
                    mobParam5.setPreviousPage(previousPage);
                }
            } else {
                pageContextLIZ = null;
            }
            FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = this.I;
            if (feedAnchorPlaylistVideoCreatePageReportData != null) {
                feedAnchorPlaylistVideoCreatePageReportData.h = C2188011AdQ.LIZIZ();
            } else {
                feedAnchorPlaylistVideoCreatePageReportData = null;
            }
            C2187571Aci.LIZ(context, str2, 2, pageContextLIZ, null, feedAnchorPlaylistVideoCreatePageReportData, false, 176);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<C2187861AdB> mutableLiveData3;
        MutableLiveData<C2187861AdB> mutableLiveData4;
        MutableLiveData<List<C2187861AdB>> mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6;
        C2188011AdQ.LIZJ.observe(this, new C1307804xN(new ALambdaS930S0100000_46(this, BuildConfig.VERSION_CODE)));
        C2188011AdQ.LIZLLL.observe(this, new C1307804xN(new ALambdaS930S0100000_46(this, 191)));
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV != null && (mutableLiveData6 = feedCreateMusicPlaylistFragmentViewModelHV.h) != null) {
            mutableLiveData6.observe(this, new C1307804xN(new ALambdaS890S0100000_6(this, 678)));
        }
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV2 = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV2 != null && (mutableLiveData5 = feedCreateMusicPlaylistFragmentViewModelHV2.i) != null) {
            mutableLiveData5.observe(this, new C1307804xN(new ALambdaS930S0100000_46(this, 192)));
        }
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV3 = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV3 != null && (mutableLiveData4 = feedCreateMusicPlaylistFragmentViewModelHV3.d) != null) {
            mutableLiveData4.observe(this, new C1307804xN(new ALambdaS930S0100000_46(this, 193)));
        }
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV4 = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV4 != null && (mutableLiveData3 = feedCreateMusicPlaylistFragmentViewModelHV4.e) != null) {
            mutableLiveData3.observe(this, new C1307804xN(new ALambdaS930S0100000_46(this, 194)));
        }
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV5 = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV5 != null && (mutableLiveData2 = feedCreateMusicPlaylistFragmentViewModelHV5.f) != null) {
            mutableLiveData2.observe(this, new C1307804xN(new ALambdaS930S0100000_46(this, 195)));
        }
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV6 = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV6 != null && (mutableLiveData = feedCreateMusicPlaylistFragmentViewModelHV6.g) != null) {
            mutableLiveData.observe(this, new C1307804xN(new ALambdaS930S0100000_46(this, 196)));
        }
    }

    @Override // X.InterfaceC2199991Awk
    public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        return playable;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) {
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV != null) {
            feedCreateMusicPlaylistFragmentViewModelHV.Zk1(false);
        }
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean stop(C18RH c18rh) {
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV != null) {
            feedCreateMusicPlaylistFragmentViewModelHV.Zk1(false);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        PageContext pageContext;
        MDPageKey mDPageKey;
        C2192731Al2 c2192731Al2;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (getArguments() != null && (pageContext = this.e) != null && (mDPageKey = pageContext.b) != null) {
            C2191221Aib c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey);
            if (c2191221AibLIZLLL != null) {
                c2192731Al2 = c2191221AibLIZLLL.LIZIZ;
            } else {
                c2192731Al2 = null;
            }
            C2192731Al2 c2192731Al22 = this.n;
            if (c2192731Al22 != null) {
                c2192731Al22.LJJI(PlayMode.SINGLE_LOOP, false);
            }
            this.n = c2192731Al2;
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.H = arguments.getInt("EXTRA_KEY_PUBLISH_SHOOT_GUIDE", 1);
            this.I = (FeedAnchorPlaylistVideoCreatePageReportData) arguments.getParcelable("EXTRA_KEY_PLAYLIST_VIDEO_CREATE_INFO");
        }
        C2192731Al2 c2192731Al2 = this.n;
        if (c2192731Al2 != null) {
            c2192731Al2.LIZIZ(this);
        }
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean play(C18RH c18rh) {
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        }
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV != null) {
            feedCreateMusicPlaylistFragmentViewModelHV.Zk1(true);
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean resume(C18RH c18rh) {
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        }
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV != null) {
            feedCreateMusicPlaylistFragmentViewModelHV.Zk1(true);
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2188061AdV
    public final void G1(C2187861AdB wrapper) {
        AbstractC2194381Anh abstractC2194381Anh;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV != null) {
            if (wrapper.LIZJ) {
                feedCreateMusicPlaylistFragmentViewModelHV.cl1(wrapper);
                return;
            }
            C2187861AdB c2187861AdB = feedCreateMusicPlaylistFragmentViewModelHV.j;
            if (c2187861AdB != null && c2187861AdB.LIZJ) {
                feedCreateMusicPlaylistFragmentViewModelHV.cl1(c2187861AdB);
            }
            C2194521Anv c2194521Anv = wrapper.LIZIZ;
            if (c2194521Anv == null || (abstractC2194381Anh = feedCreateMusicPlaylistFragmentViewModelHV.c) == null) {
                return;
            }
            if (Intrinsics.areEqual(abstractC2194381Anh.getCurrent(), c2194521Anv)) {
                if (abstractC2194381Anh.LJIJJLI()) {
                    return;
                }
                abstractC2194381Anh.LJJIIJZLJL(null);
                return;
            }
            feedCreateMusicPlaylistFragmentViewModelHV.j = wrapper;
            SingleSongPlayList singleSongPlayList = new SingleSongPlayList(c2194521Anv);
            C2189241AfP c2189241AfP = C2189241AfP.LJIIIZ;
            Intrinsics.checkNotNullParameter(c2189241AfP, "<set-?>");
            singleSongPlayList.LJIILJJIL = c2189241AfP;
            AbstractC2194381Anh.LJJIJ(abstractC2194381Anh, singleSongPlayList, null, 6);
            abstractC2194381Anh.play(null);
        }
    }

    @Override // X.InterfaceC2188061AdV
    public final void lQ(C2187861AdB wrapper) {
        String strLIZIZ;
        MDMediaStruct mDMediaStruct;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV != null) {
            feedCreateMusicPlaylistFragmentViewModelHV.cl1(wrapper);
        }
        if (wrapper.LIZ) {
            FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV2 = HV();
            if (feedCreateMusicPlaylistFragmentViewModelHV2 != null) {
                feedCreateMusicPlaylistFragmentViewModelHV2.al1(wrapper);
                return;
            }
            return;
        }
        C2194521Anv c2194521Anv = wrapper.LIZIZ;
        Integer num = wrapper.LJ;
        String str = wrapper.LIZLLL;
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = this.I;
        HashMap<String, String> mapLIZ = null;
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            feedAnchorPlaylistVideoCreatePageReportData.h = C2188011AdQ.LIZIZ();
        } else {
            feedAnchorPlaylistVideoCreatePageReportData = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c2194521Anv != null && (mDMediaStruct = c2194521Anv.LIZ) != null) {
            strLIZIZ = C2193201Aln.LIZIZ(mDMediaStruct);
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("playlist_id", "kTempMusicPlaylistID");
        eventMapBuilderNewBuilder.appendParam("rank", num);
        eventMapBuilderNewBuilder.appendParam("song_from", str);
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            mapLIZ = feedAnchorPlaylistVideoCreatePageReportData.LIZ();
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) mapLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_song", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logAnchorPlaylistAddSong", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;Ljava/lang/Integer;Ljava/lang/String;Lcom/ss/android/ugc/aweme/external/FeedAnchorPlaylistVideoCreatePageReportData;)V", "0");
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV3 = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV3 != null) {
            feedCreateMusicPlaylistFragmentViewModelHV3.bl1(wrapper);
        }
        FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModelHV4 = HV();
        if (feedCreateMusicPlaylistFragmentViewModelHV4 == null) {
            return;
        }
        feedCreateMusicPlaylistFragmentViewModelHV4.al1(wrapper);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        int i;
        CharSequence text;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bk8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1907));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rje);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS82S0100000_46(this, 12));
        }
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nbu);
        this.s = remoteImageView;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS82S0100000_46(this, 13));
        }
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2w9_res_0x7f0abbb2);
        this.v = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wc0);
        this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pog);
        this.x = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2w__res_0x7f0abbb4);
        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nb2);
        this.f9570t = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xq_res_0x7f0abbc7);
        this.z = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2wz_res_0x7f0abba8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pkw);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS82S0100000_46(this, 14));
        }
        this.A = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tqc);
        this.B = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wo__res_0x7f0a9484);
        this.C = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xs_res_0x7f0abbc9);
        this.D = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wo__res_0x7f0a9483);
        this.E = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tp__res_0x7f0a81aa);
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pxp);
        this.G = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sy0);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1rt_res_0x7f0ab48e);
        if (this.H == 3) {
            CharSequence text2 = null;
            if (duxTextView != null) {
                Object parent = duxTextView.getParent();
                if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
                    view2.setVisibility(0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, duxTextView, this, 27));
            }
            this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2w1_res_0x7f0abbaa);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2w0_res_0x7f0abba9);
            this.r = textView;
            if (textView != null) {
                text = textView.getText();
            } else {
                text = null;
            }
            TextView textView2 = this.r;
            if (textView2 != null) {
                TextView textView3 = this.q;
                if (textView3 != null) {
                    text2 = textView3.getText();
                }
                textView2.setText(text2);
            }
            TextView textView4 = this.q;
            if (textView4 != null) {
                textView4.setText(text);
            }
        } else {
            this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2w0_res_0x7f0abba9);
            this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2w1_res_0x7f0abbaa);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pw__res_0x7f0a69b5), new ACListenerS40S0100000_2(this, 1908));
        boolean zIsPersonalRecommendOn = ComplianceServiceProvider.businessService().isPersonalRecommendOn();
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tqa);
        if (textView5 != null) {
            if (zIsPersonalRecommendOn) {
                i = R.string.__res_0x7f11605e;
            } else {
                i = R.string.__res_0x7f116058;
            }
            textView5.setText(getString(i));
        }
    }

    public final Anchor GV(String str, String str2) {
        Anchor anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
        anchor.setId(str);
        anchor.setTitle(str2);
        anchor.setTag(C2191871Aje.LIZIZ());
        anchor.setType(AnchorBusinessType.MUSIC_PLAYLIST.getTYPE());
        anchor.setSource(1);
        anchor.setFrom("outer_add");
        if (StringUtilsKt.isNonNullOrEmpty(C0L4C.LIZ().getAnchorUrl())) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(C0L4C.LIZ().getAnchorUrl()));
            anchor.setIcon(urlModel);
        }
        HashMap map = new HashMap();
        map.put("is_from_shoot_guide", String.valueOf(this.H));
        map.put("shoot_previous_page", "playlist_anchor_detail");
        anchor.setPublishParams(map);
        return anchor;
    }
}
