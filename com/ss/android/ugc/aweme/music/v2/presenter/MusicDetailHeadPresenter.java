package com.ss.android.ugc.aweme.music.v2.presenter;

import X.C029F;
import X.C029G;
import X.C029H;
import X.C06RF;
import X.C0FU9;
import X.C0G0D;
import X.C0YS8;
import X.C0YS9;
import X.C1336570kmC;
import X.C1336620kmH;
import X.C1336800kmZ;
import X.C1336870kmg;
import X.C1336900kmj;
import X.C1336910kmk;
import X.C1337530knk;
import X.C1337600knr;
import X.C1337660knx;
import X.C1338680kpb;
import X.C1348040l4h;
import X.C1348470l5O;
import X.C1776250wDM;
import X.C2194581Ao1;
import X.C2199171AvQ;
import X.C2199621Aw9;
import X.C2249061Cth;
import X.C510290Jt2;
import X.C539701wm;
import X.InterfaceC1337020kmv;
import X.InterfaceC1337610kns;
import X.InterfaceC2195491ApU;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.experiment.MusicRankExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.ab.MusicMultiCardStyle;
import com.ss.android.ugc.aweme.music.fullsong.service.FullSongServiceImpl;
import com.ss.android.ugc.aweme.music.model.LunaAuthorStruct;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicChartRankInfo;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicMultiDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.service.Copyright;
import com.ss.android.ugc.aweme.music.service.IFullSongService;
import com.ss.android.ugc.aweme.music.utils.MusicDetailClickArea;
import com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadView;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailPlayerVM;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MusicDetailHeadPresenter implements C06RF, InterfaceC1337020kmv {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public final FragmentActivity LIZ;
    public final InterfaceC1337610kns LIZIZ;
    public final MusicDetailFragmentData LIZJ;
    public final LifecycleOwner LIZLLL;
    public final ViewModelProvider LJ;
    public MusicDetailViewModel LJFF;
    public MusicDetailPlayerVM LJI;
    public C1336910kmk LJII;
    public BubblePopupWindow LJIIIIZZ;
    public C1336620kmH LJIIIZ;
    public final Lazy LJIIJ;
    public String LJIIJJI;
    public MusicDetail LJIIL;
    public Music LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public C1337600knr LJIILLIIL;

    public final void LJIJ() {
        C1336910kmk c1336910kmk;
        MusicDetail musicDetail = this.LJIIL;
        if (musicDetail != null && (c1336910kmk = this.LJII) != null) {
            c1336910kmk.Yk1(musicDetail, this);
        }
        if (this.LJIIIZ == null) {
            C1336620kmH c1336620kmH = (C1336620kmH) this.LJ.get(C1336620kmH.class);
            c1336620kmH.a.observe(this.LIZLLL, new C510290Jt2(new ALambdaS912S0100000_28(this, 279)));
            this.LJIIIZ = c1336620kmH;
        }
    }

    public final void LJIJI() {
        MusicDetailPlayerVM musicDetailPlayerVM = this.LJI;
        if (musicDetailPlayerVM != null) {
            musicDetailPlayerVM.stopPlay();
            C2194581Ao1 current = musicDetailPlayerVM.Yk1().getCurrent();
            if (current != null) {
                long displayDuration = current.getDisplayDuration();
                musicDetailPlayerVM.c.setValue(Long.valueOf(displayDuration));
                musicDetailPlayerVM.Yk1().LIZIZ(displayDuration, null);
            }
        }
    }

    @Override // X.C06RF
    public final void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        MusicDetailPlayerVM musicDetailPlayerVM = this.LJI;
        if (musicDetailPlayerVM != null) {
            musicDetailPlayerVM.stopPlay();
        }
    }

    @Override // X.C06RF
    public final void LIZ(View view) {
        MusicDetail musicDetail;
        C1336910kmk c1336910kmk;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.LJIILJJIL && (musicDetail = this.LJIIL) != null && (c1336910kmk = this.LJII) != null) {
            c1336910kmk.Zk1(this.LIZ, 1, musicDetail);
        }
    }

    @Override // X.C06RF
    public final void LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.LJIILJJIL) {
            return;
        }
        C1336900kmj.LIZIZ(this.LJIIL, MusicDetailClickArea.SongCover, this.LIZJ);
    }

    @Override // X.C06RF
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.LJIILJJIL) {
            return;
        }
        C1336900kmj.LIZIZ(this.LJIIL, MusicDetailClickArea.PlayIcon, this.LIZJ);
    }

    @Override // X.C06RF
    public final void LJIILIIL(String schemaUrl) {
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        if (!this.LJIILJJIL) {
            return;
        }
        SmartRouter.buildRoute(this.LIZ, schemaUrl).open();
    }

    public final void LJIILLIIL(boolean z) {
        BubblePopupWindow bubblePopupWindow = this.LJIIIIZZ;
        if (bubblePopupWindow != null) {
            if (bubblePopupWindow.isShowing()) {
                if (z) {
                    bubblePopupWindow.LJ();
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                }
            }
            this.LJIIIIZZ = null;
        }
    }

    @Override // X.C06RF
    public final void LIZIZ(View view) {
        MDMusic mDMusicLJJLIIIJLJLI;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.LJIILJJIL) {
            return;
        }
        C1336900kmj.LIZIZ(this.LJIIL, MusicDetailClickArea.Arrow, this.LIZJ);
        MusicDetail musicDetail = this.LJIIL;
        if (musicDetail != null && (mDMusicLJJLIIIJLJLI = musicDetail.LJJLIIIJLJLI()) != null) {
            FragmentActivity fragmentActivity = this.LIZ;
            MusicDetailFragmentData musicDetailFragmentData = this.LIZJ;
            EnterMiniMethod.Companion.getClass();
            C1348040l4h.LIZLLL(fragmentActivity, mDMusicLJJLIIIJLJLI, musicDetailFragmentData, EnterMiniMethod.MUSIC_DETAIL_ARROW, Integer.valueOf(this.LJIILL));
        }
    }

    @Override // X.InterfaceC1337020kmv
    public final void LJIIJJI(C1336570kmC collectState) {
        String mid;
        Intrinsics.checkNotNullParameter(collectState, "collectState");
        String str = collectState.LIZ;
        Music music = this.LJIILIIL;
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        if (!Intrinsics.areEqual(str, mid)) {
            return;
        }
        boolean z = false;
        if (!collectState.LIZIZ) {
            LJIILLIIL(false);
        }
        if (!collectState.LIZJ && collectState.LIZLLL == 1) {
            z = true;
        }
        this.LIZIZ.LJ(collectState.LIZIZ, z);
    }

    @Override // X.C06RF
    public final void LJIILL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.LJIILJJIL) {
            return;
        }
        IPadCommonServiceDelegate.INSTANCE.LJJIJIIJI(new ALambdaS859S0100000_28(this, 456), new ALambdaS859S0100000_28(this, 457));
        ToolsLogUtil.d(C1776250wDM.LIZIZ, "[LunaMusicDetailHeadMainMusicView.kt setOnClickListener] tools detail, video play, 开始播放音乐");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00df  */
    @Override // X.InterfaceC1337020kmv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C1336570kmC r14) {
        /*
            r13 = this;
            java.lang.String r0 = "collectState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.ss.android.ugc.aweme.music.model.Music r0 = r13.LJIILIIL
            r4 = 0
            if (r0 == 0) goto Le1
            java.lang.String r7 = r0.getMid()
            r2 = 1
            r1 = 0
            if (r7 == 0) goto Le1
            int r0 = r7.length()
            if (r0 == 0) goto Le1
            java.lang.String r0 = r14.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto Le1
            int r0 = r14.LIZLLL
            if (r0 == r2) goto L25
            return
        L25:
            boolean r0 = r13.LJIILJJIL
            if (r0 != 0) goto L2a
            return
        L2a:
            boolean r0 = r14.LIZIZ
            if (r0 != 0) goto L4a
            r13.LJIILLIIL(r1)
            boolean r0 = r14.LIZJ
            if (r0 != 0) goto L49
            com.ss.android.ugc.aweme.services.IExternalService r0 = X.C1337870koI.LIZIZ()
            com.ss.android.ugc.aweme.services.external.IInfoService r0 = r0.infoService()
            com.ss.android.ugc.aweme.services.external.ICreativeUIKitService r2 = r0.uiKitService()
            androidx.fragment.app.FragmentActivity r1 = r13.LIZ
            r0 = 2131824546(0x7f110fa2, float:1.9281923E38)
            r2.showToast(r1, r0)
        L49:
            return
        L4a:
            com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow r0 = r13.LJIIIIZZ
            if (r0 == 0) goto L55
            boolean r0 = r0.isShowing()
            if (r0 != r2) goto L55
            return
        L55:
            X.0kns r1 = r13.LIZIZ
            com.ss.android.ugc.aweme.music.detail.ViewType r0 = com.ss.android.ugc.aweme.music.detail.ViewType.Collect
            android.view.View r5 = r1.LIZIZ(r0)
            if (r5 == 0) goto Le1
            int r0 = r5.getVisibility()
            if (r0 != 0) goto Le1
            com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData r0 = r13.LIZJ
            boolean r0 = X.C1336870kmg.LIZIZ(r0)
            if (r0 == 0) goto Ldf
            com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel r0 = r13.LJFF
            if (r0 == 0) goto Ldd
            int r0 = r0.c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L77:
            int r0 = X.C0G0D.LJI(r0)
            if (r0 > r2) goto Ldf
            X.0kns r1 = r13.LIZIZ
            com.ss.android.ugc.aweme.music.detail.ViewType r0 = com.ss.android.ugc.aweme.music.detail.ViewType.LeftButton
            android.view.View r0 = r1.LIZIZ(r0)
            boolean r0 = com.im.infra.utils.IMExtKt.LJIIIIZZ(r0)
            if (r0 == 0) goto Ldf
            r3 = 1
        L8c:
            com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData r0 = r13.LIZJ
            boolean r0 = r0.isMultiDetail()
            if (r0 == 0) goto Ld9
            int r0 = com.ss.android.ugc.aweme.music.ab.MusicMultiCardStyle.LIZ()
            if (r0 != 0) goto Laa
            com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel r0 = r13.LJFF
            if (r0 == 0) goto La4
            int r0 = r0.c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        La4:
            int r0 = X.C0G0D.LJI(r4)
            if (r0 <= r2) goto Lb1
        Laa:
            int r1 = com.ss.android.ugc.aweme.music.ab.MusicMultiCardStyle.LIZ()
            r0 = 2
            if (r1 != r0) goto Ld9
        Lb1:
            X.0kns r1 = r13.LIZIZ
            com.ss.android.ugc.aweme.music.detail.ViewType r0 = com.ss.android.ugc.aweme.music.detail.ViewType.LeftButton
            android.view.View r0 = r1.LIZIZ(r0)
            boolean r0 = com.im.infra.utils.IMExtKt.LJIIIIZZ(r0)
            if (r0 == 0) goto Ld9
        Lbf:
            r12 = 1
        Lc0:
            androidx.fragment.app.FragmentActivity r6 = r13.LIZ
            r8 = r12 ^ 1
            if (r12 == 0) goto Ld7
            r9 = 200(0xc8, float:2.8E-43)
        Lc8:
            r10 = 0
            r11 = -40
            com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow r0 = X.C1333240kgp.LIZIZ(r5, r6, r7, r8, r9, r10, r11, r12)
            r13.LJIIIIZZ = r0
            if (r0 == 0) goto Le1
            r0.setFocusable(r2)
            return
        Ld7:
            r9 = 0
            goto Lc8
        Ld9:
            if (r3 != 0) goto Lbf
            r12 = 0
            goto Lc0
        Ldd:
            r0 = r4
            goto L77
        Ldf:
            r3 = 0
            goto L8c
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailHeadPresenter.LJI(X.0kmC):void");
    }

    @Override // X.C06RF
    public final void LJFF(int i, String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        if (this.LJIILJJIL && !((C539701wm) this.LJIIJ.getValue()).Yk1(musicId, "group_user_name_tag_showed")) {
            DspBaseHelper.LJIIJ().LJIIIZ();
            C0FU9.LIZ.LIZIZ(i, musicId);
        }
    }

    @Override // X.C06RG
    public final boolean LJIIIIZZ(Music music, boolean z) {
        Intrinsics.checkNotNullParameter(music, "music");
        if (!z) {
            return false;
        }
        if (music.getExtra() != null) {
            try {
                if (JSONObjectProtectorUtils.getInt(new JSONObject(music.getExtra()), "has_edited") == 1) {
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.pre.mus30", "hamutitedi1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        String ownerId = music.getOwnerId();
        if (StringUtils.isEmpty(ownerId) || !StringUtils.equal(ownerId, AccountProxyService.userService().getCurUserId())) {
            return false;
        }
        return true;
    }

    @Override // X.C06RF
    public final void LJIIJ(View view, LunaAuthorStruct lunaAuthorStruct) {
        String ownerId;
        String secUid;
        MDMusic mDMusicLJJLIIIJLJLI;
        MDMusic mDMusicLJJLIIIJLJLI2;
        MDMusic mDMusicLJJLIIIJLJLI3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.LJIILJJIL && !NoDoubleClickUtils.isDoubleClick(view)) {
            C1336900kmj.LIZIZ(this.LJIIL, MusicDetailClickArea.Author, this.LIZJ);
            Integer numValueOf = null;
            if (lunaAuthorStruct == null) {
                FragmentActivity fragmentActivity = this.LIZ;
                MusicDetailFragmentData musicDetailFragmentData = this.LIZJ;
                MusicDetail musicDetail = this.LJIIL;
                if (musicDetail != null && (mDMusicLJJLIIIJLJLI3 = musicDetail.LJJLIIIJLJLI()) != null) {
                    ownerId = mDMusicLJJLIIIJLJLI3.getOwnerId();
                } else {
                    ownerId = null;
                }
                MusicDetail musicDetail2 = this.LJIIL;
                if (musicDetail2 != null && (mDMusicLJJLIIIJLJLI2 = musicDetail2.LJJLIIIJLJLI()) != null) {
                    secUid = mDMusicLJJLIIIJLJLI2.getSecUid();
                } else {
                    secUid = null;
                }
                MusicDetail musicDetail3 = this.LJIIL;
                if (musicDetail3 != null && (mDMusicLJJLIIIJLJLI = musicDetail3.LJJLIIIJLJLI()) != null) {
                    numValueOf = Integer.valueOf(mDMusicLJJLIIIJLJLI.getOwnerFollowStatus());
                }
                C1348040l4h.LIZIZ(fragmentActivity, musicDetailFragmentData, ownerId, secUid, numValueOf);
                return;
            }
            C1348040l4h.LIZIZ(this.LIZ, this.LIZJ, lunaAuthorStruct.getAuthorUid(), lunaAuthorStruct.getAuthorSecUid(), null);
        }
    }

    @Override // X.C06RF
    public final void LJIIL(View view, MusicChartRankInfo musicChartRankInfo) {
        String authorUid;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.LJIILJJIL) {
            return;
        }
        C1336900kmj.LIZIZ(this.LJIIL, MusicDetailClickArea.HotChart, this.LIZJ);
        Aweme aweme = this.LIZJ.getAweme();
        MusicDetailFragmentData pageData = this.LIZJ;
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        if (musicChartRankInfo != null) {
            if (Intrinsics.areEqual(Uri.parse(musicChartRankInfo.getRankDetailUrl()).getAuthority(), "webview")) {
                String rankDetailUrl = musicChartRankInfo.getRankDetailUrl();
                Intrinsics.checkNotNull(rankDetailUrl);
                C029F c029fLIZ = C029G.LIZ(rankDetailUrl);
                c029fLIZ.LIZ("uiAbTest", String.valueOf(MusicRankExperiment.LIZ()));
                c029fLIZ.LIZ("previous_page", "single_song");
                String musicId = pageData.getMusicId();
                if (musicId == null) {
                    musicId = "";
                }
                c029fLIZ.LIZ("music_id", musicId);
                c029fLIZ.LIZ("order", musicChartRankInfo.getRankNum() + "");
                C029H.LIZ(TiktokSkinHelper.isNightMode(), c029fLIZ);
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJIIIZ(c029fLIZ.LIZIZ().toString());
            } else if (musicChartRankInfo.getRankDetailUrl() != null) {
                String rankDetailUrl2 = musicChartRankInfo.getRankDetailUrl();
                Intrinsics.checkNotNull(rankDetailUrl2);
                C0YS8 c0ys8LIZ = C0YS9.LIZ(rankDetailUrl2);
                c0ys8LIZ.LIZ("uiAbTest", String.valueOf(MusicRankExperiment.LIZ()));
                c0ys8LIZ.LIZ("previous_page", "single_song");
                String musicId2 = pageData.getMusicId();
                if (musicId2 == null) {
                    musicId2 = "";
                }
                c0ys8LIZ.LIZ("music_id", musicId2);
                c0ys8LIZ.LIZ("order", musicChartRankInfo.getRankNum() + "");
                String string = c0ys8LIZ.LIZIZ().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJIIIZ(string);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("group_id", pageData.getAwemeId());
            if (aweme == null) {
                authorUid = "";
            } else {
                authorUid = aweme.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            String musicId3 = pageData.getMusicId();
            if (musicId3 == null) {
                musicId3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("music_id", musicId3);
            eventMapBuilderNewBuilder.appendParam("page", "single_song");
            eventMapBuilderNewBuilder.appendParam("chart_id", musicChartRankInfo.getRankId());
            eventMapBuilderNewBuilder.appendParam("order", musicChartRankInfo.getRankNum() + "");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_music_list_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailHeaderUtils", "com.ss.android.ugc.aweme.music.utils.MusicDetailHeaderUtils", "onMusicRankInfoClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/music/model/MusicChartRankInfo;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;)V", "0");
        }
    }

    public final void LJIIZILJ(MusicDetail musicDetail, MDMusic music) {
        boolean z;
        Integer numValueOf;
        MutableLiveData<MusicMultiDetail> mutableLiveData;
        MusicMultiDetail value;
        List<MusicDetail> musicList;
        Intrinsics.checkNotNullParameter(musicDetail, "musicDetail");
        Intrinsics.checkNotNullParameter(music, "music");
        this.LJIIL = musicDetail;
        this.LJIILIIL = music;
        if ((this.LIZJ.isMultiDetail() || C1336870kmg.LIZIZ(this.LIZJ)) && this.LJFF == null) {
            MusicDetailViewModel musicDetailViewModel = (MusicDetailViewModel) this.LJ.get(MusicDetailViewModel.class);
            this.LJFF = musicDetailViewModel;
            Lazy lazy = MusicMultiCardStyle.LIZ;
            if (MusicMultiCardStyle.LIZJ(this.LIZJ) || C1336870kmg.LIZIZ(this.LIZJ)) {
                MusicDetail value2 = musicDetailViewModel.f.getValue();
                if (value2 != null && value2 == this.LJIIL) {
                    z = true;
                } else {
                    z = false;
                }
                this.LJIILJJIL = z;
                if (!z) {
                    this.LIZIZ.LIZLLL();
                    Music music2 = this.LJIILIIL;
                    if (music2 != null) {
                        this.LIZIZ.LIZJ(C2199621Aw9.LIZ(music2), 0L);
                    }
                }
                musicDetailViewModel.f.observe(this.LIZLLL, new C510290Jt2(new ALambdaS912S0100000_28(this, 277)));
            }
        }
        if (this.LIZJ.isMultiDetail()) {
            MusicDetailViewModel musicDetailViewModel2 = this.LJFF;
            if (musicDetailViewModel2 != null && (mutableLiveData = musicDetailViewModel2.d) != null && (value = mutableLiveData.getValue()) != null && (musicList = value.getMusicList()) != null) {
                numValueOf = Integer.valueOf(musicList.indexOf(musicDetail));
            } else {
                numValueOf = null;
            }
            this.LJIILL = C0G0D.LJI(numValueOf) + 1;
        }
        MusicDetailPlayerVM musicDetailPlayerVM = this.LJI;
        if (musicDetailPlayerVM != null) {
            Lazy lazy2 = MusicMultiCardStyle.LIZ;
            if (MusicMultiCardStyle.LIZIZ(this.LIZJ) || C1336870kmg.LIZIZ(this.LIZJ)) {
                this.LIZIZ.LJFF();
                this.LIZIZ.LIZJ(C2199621Aw9.LIZ(music), 0L);
                musicDetailPlayerVM.al1(this.LIZ, music, false, false);
            }
        } else {
            final MusicDetailPlayerVM musicDetailPlayerVM2 = (MusicDetailPlayerVM) this.LJ.get(MusicDetailPlayerVM.class);
            Lazy lazy3 = MusicMultiCardStyle.LIZ;
            if ((MusicMultiCardStyle.LIZIZ(this.LIZJ) || C1336870kmg.LIZIZ(this.LIZJ)) && this.LIZLLL.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                musicDetailPlayerVM2.onResume();
            }
            this.LIZLLL.getLifecycle().addObserver(musicDetailPlayerVM2);
            musicDetailPlayerVM2.a.observe(this.LIZLLL, new C510290Jt2(new ALambdaS912S0100000_28(this, 278)));
            musicDetailPlayerVM2.b.observe(this.LIZLLL, new C510290Jt2(new ALambdaS501S0200000_28(this, musicDetailPlayerVM2, 54)));
            musicDetailPlayerVM2.c.observe(this.LIZLLL, new C510290Jt2(new ALambdaS501S0200000_28(this, music, 55)));
            FragmentActivity activity = this.LIZ;
            MusicDetailFragmentData pageData = this.LIZJ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(pageData, "pageData");
            if (musicDetailPlayerVM2.d == null) {
                musicDetailPlayerVM2.d = pageData;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(activity.hashCode());
                sb.append("--single_song");
                C1337660knx c1337660knx = new C1337660knx(0, StringBuilderCache.release(sb));
                c1337660knx.LIZJ = "single_song";
                c1337660knx.LIZLLL = "single_song";
                c1337660knx.LJFF = pageData.getPreviousPage();
                c1337660knx.LJ = pageData.getEnterMethod();
                IMusicListPlayerController iMusicListPlayerControllerYk1 = musicDetailPlayerVM2.Yk1();
                IMusicListPlayerController.DefaultImpls.attach$default(iMusicListPlayerControllerYk1, c1337660knx, null, 2, null);
                iMusicListPlayerControllerYk1.LJ();
                iMusicListPlayerControllerYk1.LJIJJ(null);
                iMusicListPlayerControllerYk1.LJJIIZI(new InterfaceC2195491ApU() { // from class: X.0knl
                    @Override // X.InterfaceC2195491ApU
                    public final void onCurrentPlayItemChanged(String id) {
                        Intrinsics.checkNotNullParameter(id, "id");
                    }

                    @Override // X.InterfaceC2195491ApU
                    public final void onPlaybackTimeChanged(long j, long j2) {
                    }

                    @Override // X.InterfaceC2195491ApU
                    public final void onCompletion() {
                        musicDetailPlayerVM2.a.setValue(C1337140kn7.LIZ);
                        musicDetailPlayerVM2.Zk1(true);
                    }

                    @Override // X.InterfaceC2195491ApU
                    public final void onPlaybackTimeChangedFast(long j) {
                        musicDetailPlayerVM2.b.setValue(Long.valueOf(j));
                    }

                    @Override // X.InterfaceC2195491ApU
                    public final void onPlaybackState(PlaybackStatus status) {
                        String mid;
                        int i;
                        String awemeId;
                        String searchParams;
                        Intrinsics.checkNotNullParameter(status, "status");
                        int i2 = C2199201AvT.LIZ[status.ordinal()];
                        int i3 = 0;
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3 && i2 != 4) {
                                    return;
                                }
                                musicDetailPlayerVM2.a.setValue(C1337140kn7.LIZ);
                                return;
                            }
                            Long lValueOf = null;
                            C1289380jY5.LJI("music", "preview", null);
                            musicDetailPlayerVM2.a.setValue(C1337180knB.LIZ);
                            MusicDetailPlayerVM musicDetailPlayerVM3 = musicDetailPlayerVM2;
                            musicDetailPlayerVM3.getClass();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            Music music3 = musicDetailPlayerVM3.e;
                            if (music3 != null) {
                                mid = music3.getMid();
                            } else {
                                mid = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("music_id", mid);
                            eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
                            MusicDetailFragmentData musicDetailFragmentData = musicDetailPlayerVM3.d;
                            Intrinsics.checkNotNull(musicDetailFragmentData);
                            eventMapBuilderNewBuilder.appendParam("process_id", musicDetailFragmentData.getProcessId());
                            eventMapBuilderNewBuilder.appendParam("enter_method", "click_play_music");
                            eventMapBuilderNewBuilder.appendParam("is_music_page_auto_play", musicDetailPlayerVM3.f ? 1 : 0);
                            MusicDetailFragmentData musicDetailFragmentData2 = musicDetailPlayerVM3.d;
                            if (musicDetailFragmentData2 != null && musicDetailFragmentData2.getUseMergeMusic()) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            eventMapBuilderNewBuilder.appendParam("is_merge", i);
                            MusicDetailFragmentData musicDetailFragmentData3 = musicDetailPlayerVM3.d;
                            if (musicDetailFragmentData3 != null) {
                                awemeId = musicDetailFragmentData3.getAwemeId();
                            } else {
                                awemeId = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("from_group_id", awemeId);
                            MusicDetailFragmentData musicDetailFragmentData4 = musicDetailPlayerVM3.d;
                            if (musicDetailFragmentData4 != null) {
                                searchParams = musicDetailFragmentData4.getSearchParams();
                            } else {
                                searchParams = null;
                            }
                            C781850Uey.LIZIZ("search_params", searchParams, eventMapBuilderNewBuilder);
                            MusicDetailFragmentData musicDetailFragmentData5 = musicDetailPlayerVM3.d;
                            if (musicDetailFragmentData5 != null && musicDetailFragmentData5.getCandidateMusic() != null) {
                                i3 = 1;
                            }
                            eventMapBuilderNewBuilder.appendParam("is_similar_music", i3);
                            eventMapBuilderNewBuilder.appendParam("lastpage_play_gid", IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().getLastPagePlayGid());
                            eventMapBuilderNewBuilder.appendParam("is_trends_page", "0");
                            Music music4 = musicDetailPlayerVM3.e;
                            if (music4 != null) {
                                lValueOf = Long.valueOf(music4.clipMaterialId);
                            }
                            C781850Uey.LIZ(eventMapBuilderNewBuilder, "material_id", lValueOf);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("play_music", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.viewmodel.MusicDetailPlayerVM", "com.ss.android.ugc.aweme.music.viewmodel.MusicDetailPlayerVM", "mobStartPlay", "()V", "0");
                            return;
                        }
                        musicDetailPlayerVM2.Zk1(false);
                    }
                });
            }
            if (C1336800kmZ.LJIIIIZZ() && this.LJIILJJIL) {
                musicDetailPlayerVM2.al1(this.LIZ, music, false, true);
            }
            this.LJI = musicDetailPlayerVM2;
        }
        if (this.LJII == null) {
            C1336910kmk c1336910kmk = (C1336910kmk) this.LJ.get(C1336910kmk.class);
            c1336910kmk.b.observe(this.LIZLLL, new C510290Jt2(new ALambdaS912S0100000_28(this, 276)));
            this.LJII = c1336910kmk;
        }
    }

    @Override // X.C06RF
    public final void LJIIIZ(View view, Music music, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(music, "music");
        if (this.LJIILJJIL && !NoDoubleClickUtils.isDoubleClick(view)) {
            C1336900kmj.LIZIZ(this.LJIIL, MusicDetailClickArea.SongTitle, this.LIZJ);
            if (z) {
                FragmentActivity fragmentActivity = this.LIZ;
                MusicDetailFragmentData musicDetailFragmentData = this.LIZJ;
                EnterMiniMethod.Companion.getClass();
                C1348040l4h.LIZLLL(fragmentActivity, music, musicDetailFragmentData, EnterMiniMethod.MUSIC_DETAIL_SNAME, Integer.valueOf(this.LJIILL));
            }
        }
    }

    @Override // X.C06RF
    public final void LIZLLL(Music music, int i, boolean z, String str) {
        String sourceId;
        Intrinsics.checkNotNullParameter(music, "music");
        String string = null;
        if (z) {
            try {
                String extra = music.getExtra();
                if (extra != null) {
                    string = JSONObjectProtectorUtils.getString(new JSONObject(extra), "rec_extra");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.pre.mus30", "parec12ex", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LJIIJJI = string;
            return;
        }
        if (!this.LJIILJJIL) {
            this.LJIILLIIL = new C1337600knr(i, music, str);
            return;
        }
        this.LJIILLIIL = null;
        if (((C539701wm) this.LJIIJ.getValue()).Yk1(music, "group_luna_button_showed")) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                IFullSongService iFullSongServiceLIZJ = FullSongServiceImpl.LIZJ();
                MatchedSongStruct matchedSongStructValid = music.getMatchedSongStructValid();
                if (matchedSongStructValid == null) {
                    sourceId = "";
                } else {
                    sourceId = matchedSongStructValid.getSourceId();
                }
                String musicId = this.LIZJ.getMusicId();
                String musicAuthorId = this.LIZJ.getMusicAuthorId();
                String groupId = this.LIZJ.getGroupId();
                String musicAuthorId2 = this.LIZJ.getMusicAuthorId();
                Copyright.Companion.getClass();
                iFullSongServiceLIZJ.LIZ(new C1348470l5O(musicId, musicAuthorId, sourceId, groupId, musicAuthorId2, "single_song", "single_song", C1338680kpb.LIZ(matchedSongStructValid)));
                return;
            }
            C1337530knk.LJ(music, this.LIZJ, null, str, Integer.valueOf(this.LJIILL), 4);
            return;
        }
        C1337530knk.LJ(music, this.LIZJ, null, str, Integer.valueOf(this.LJIILL), 4);
    }

    @Override // X.C06RF
    public final void LJIILJJIL(int i, View view, Music music, String str) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(music, "music");
        if (view != null && this.LJIILJJIL && !NoDoubleClickUtils.isDoubleClick(view)) {
            try {
                String extra = music.getExtra();
                if (extra != null) {
                    jSONObject = new JSONObject(extra);
                } else {
                    jSONObject = null;
                }
                if (jSONObject != null && !jSONObject.has("rec_extra")) {
                    jSONObject.put("rec_extra", this.LJIIJJI);
                    music.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.v2.pre.mus30", "aprec12ex", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (i != 1) {
                if (i != 2) {
                    C1348040l4h.LIZJ(this.LIZ, music.getMatchedSongStructValid(), this.LIZJ);
                    return;
                } else {
                    C1337530knk.LIZJ(music, this.LIZJ, str, null, Integer.valueOf(this.LJIILL), 8);
                    C1348040l4h.LIZ(this.LIZ, music, C2199171AvQ.LIZ(GuideUseLunaScene.MUSIC_DETAIL_FULL_SONG_ENTRANCE), C2199171AvQ.LIZ(GuideUseLunaScene.MUSIC_DETAIL_GUIDE_DIALOG), this.LIZJ, null, null, Integer.valueOf(this.LJIILL), 96);
                    return;
                }
            }
            C1337530knk.LIZJ(music, this.LIZJ, str, null, Integer.valueOf(this.LJIILL), 8);
            C1348040l4h.LIZ(this.LIZ, music, C2199171AvQ.LIZ(GuideUseLunaScene.MUSIC_DETAIL_FULL_SONG_ENTRANCE), C2199171AvQ.LIZ(GuideUseLunaScene.MUSIC_DETAIL_GUIDE_DIALOG), this.LIZJ, null, null, Integer.valueOf(this.LJIILL), 96);
        }
    }

    public MusicDetailHeadPresenter(FragmentActivity activity, LunaMusicDetailHeadView header, MusicDetailFragmentData pageData, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.LIZ = activity;
        this.LIZIZ = header;
        this.LIZJ = pageData;
        this.LIZLLL = lifecycleOwner;
        this.LJ = viewModelProvider;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 455));
        if (!MusicMultiCardStyle.LIZJ(pageData) && !C1336870kmg.LIZIZ(pageData)) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILJJIL = z;
        this.LJIILL = 1;
    }
}
