package com.ss.android.ugc.aweme.trends.presenter;

import X.C0BA3;
import X.C1075010dyK;
import X.C1076210e0G;
import X.C1337570kno;
import X.C1337660knx;
import X.C1337670kny;
import X.C1338680kpb;
import X.C1345790l14;
import X.C1348470l5O;
import X.C2199171AvQ;
import X.InterfaceC2195491ApU;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.constant.MusicDetailAppendPlaylistStyle;
import com.ss.android.ugc.aweme.music.fullsong.service.FullSongServiceImpl;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicAppendPlaylistStruct;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentDataProxy;
import com.ss.android.ugc.aweme.music.service.Copyright;
import com.ss.android.ugc.aweme.music.service.IFullSongService;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAppendPlaylistViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailMusicCollectViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailMusicPlayerViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailPlayState;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.RelatedMusicAnchorStruct;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TrendsDetailHeadPresenter {
    public final C1075010dyK<TrendsDetailActivityPageData> LIZ;
    public final FragmentActivity LIZIZ;
    public String LIZJ;
    public final MutableLiveData<TrendsDetailPlayState> LIZLLL;
    public TrendsDetailMusicPlayerViewModel LJ;
    public final OwnerViewModelLazy LJFF;
    public final OwnerViewModelLazy LJI;
    public final OwnerViewModelLazy LJII;

    public final TrendsDetailActivityPageData LIZIZ() {
        return this.LIZ.LIZ;
    }

    public final ChainLifecycleOwner LIZ() {
        return C1076210e0G.LIZ(this.LIZ.LIZIZ);
    }

    public final void LIZLLL() {
        Music music;
        String str;
        String str2;
        List<TrendsInfo> trendsInfos;
        TrendsInfo trendsInfo;
        List<Music> list;
        if (this.LJ == null) {
            final TrendsDetailMusicPlayerViewModel trendsDetailMusicPlayerViewModel = (TrendsDetailMusicPlayerViewModel) new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailMusicPlayerViewModel.class), new ALambdaS859S0100000_28(this, 995), null).getValue();
            this.LJ = trendsDetailMusicPlayerViewModel;
            if (trendsDetailMusicPlayerViewModel != null) {
                LIZ().getLifecycle().addObserver(trendsDetailMusicPlayerViewModel);
                trendsDetailMusicPlayerViewModel.a.observe(LIZ(), new C0BA3(new ALambdaS912S0100000_28(this, 620)));
                TrendsDetail value = ((TrendsDetailViewModel) this.LJI.getValue()).b.getValue();
                if (value != null && (trendsInfos = value.getTrendsInfos()) != null && (trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos)) != null && (list = trendsInfo.trendsMusicInfo) != null) {
                    music = (Music) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                } else {
                    music = null;
                }
                FragmentActivity activity = this.LIZIZ;
                final TrendsDetailActivityPageData pageData = LIZIZ();
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(pageData, "pageData");
                trendsDetailMusicPlayerViewModel.b = pageData;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(activity.hashCode());
                sb.append("--trends_page");
                C1337660knx c1337660knx = new C1337660knx(0, StringBuilderCache.release(sb));
                c1337660knx.LIZJ = "trends_page";
                c1337660knx.LIZLLL = "trends_page";
                Map<String, String> mobParam = pageData.getMobParam();
                if (mobParam != null) {
                    str = mobParam.get("previous_page");
                } else {
                    str = null;
                }
                c1337660knx.LJFF = str;
                Map<String, String> mobParam2 = pageData.getMobParam();
                if (mobParam2 != null) {
                    str2 = mobParam2.get("enter_method");
                } else {
                    str2 = null;
                }
                c1337660knx.LJ = str2;
                IMusicListPlayerController iMusicListPlayerControllerYk1 = trendsDetailMusicPlayerViewModel.Yk1();
                if (iMusicListPlayerControllerYk1 != null) {
                    IMusicListPlayerController.DefaultImpls.attach$default(iMusicListPlayerControllerYk1, c1337660knx, null, 2, null);
                    iMusicListPlayerControllerYk1.LJ();
                    iMusicListPlayerControllerYk1.LJIJJ(null);
                    iMusicListPlayerControllerYk1.LJJIIZI(new InterfaceC2195491ApU() { // from class: X.0knm
                        @Override // X.InterfaceC2195491ApU
                        public final void onCurrentPlayItemChanged(String id) {
                            Intrinsics.checkNotNullParameter(id, "id");
                        }

                        @Override // X.InterfaceC2195491ApU
                        public final void onPlaybackTimeChanged(long j, long j2) {
                        }

                        @Override // X.InterfaceC2195491ApU
                        public final void onPlaybackTimeChangedFast(long j) {
                        }

                        @Override // X.InterfaceC2195491ApU
                        public final void onCompletion() {
                            IMusicListPlayerController iMusicListPlayerControllerYk12;
                            trendsDetailMusicPlayerViewModel.a.setValue(TrendsDetailPlayState.STOP);
                            TrendsDetailMusicPlayerViewModel trendsDetailMusicPlayerViewModel2 = trendsDetailMusicPlayerViewModel;
                            if (trendsDetailMusicPlayerViewModel2.c != null && (iMusicListPlayerControllerYk12 = trendsDetailMusicPlayerViewModel2.Yk1()) != null) {
                                iMusicListPlayerControllerYk12.LIZIZ(r0.trendMusicStartTime, null);
                            }
                        }

                        @Override // X.InterfaceC2195491ApU
                        public final void onPlaybackState(PlaybackStatus status) {
                            IMusicListPlayerController iMusicListPlayerControllerYk12;
                            String awemeId;
                            String mid;
                            TrendsInfo trendsInfo2;
                            TrendsInfo trendsInfo3;
                            Intrinsics.checkNotNullParameter(status, "status");
                            int i = C2199211AvU.LIZ[status.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3 && i != 4) {
                                        return;
                                    }
                                    trendsDetailMusicPlayerViewModel.a.setValue(TrendsDetailPlayState.STOP);
                                    return;
                                }
                                trendsDetailMusicPlayerViewModel.a.setValue(TrendsDetailPlayState.START);
                                Lazy lazy = TrendsDetailMobUtils.LIZ;
                                TrendsDetailActivityPageData trendsDetailActivityPageData = pageData;
                                Music music2 = trendsDetailMusicPlayerViewModel.c;
                                IAVMobService iAVMobServiceLIZIZ = TrendsDetailMobUtils.LIZIZ();
                                if (iAVMobServiceLIZIZ == null) {
                                    return;
                                }
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", TrendsDetailMobUtils.LIZ(trendsDetailActivityPageData));
                                eventMapBuilderNewBuilder.appendParam("is_trends_page", ProfileManager.VERSION);
                                if (trendsDetailActivityPageData != null) {
                                    awemeId = trendsDetailActivityPageData.getAwemeId();
                                } else {
                                    awemeId = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("from_group_id", awemeId);
                                if (music2 != null) {
                                    mid = music2.getMid();
                                } else {
                                    mid = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("music_id", mid);
                                if (trendsDetailActivityPageData != null) {
                                    trendsInfo2 = trendsDetailActivityPageData.getTrendsInfo();
                                } else {
                                    trendsInfo2 = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("trends_type", TrendsDetailMobUtils.LJI(trendsInfo2));
                                if (trendsDetailActivityPageData != null && (trendsInfo3 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                                    eventMapBuilderNewBuilder.appendParam("trends_id", trendsInfo3.id);
                                    eventMapBuilderNewBuilder.appendParam("trends_name", trendsInfo3.title);
                                }
                                eventMapBuilderNewBuilder.appendParam("lastpage_play_gid", IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().getLastPagePlayGid());
                                iAVMobServiceLIZIZ.onEventV3("play_music", eventMapBuilderNewBuilder.builder());
                                return;
                            }
                            TrendsDetailMusicPlayerViewModel trendsDetailMusicPlayerViewModel2 = trendsDetailMusicPlayerViewModel;
                            if (trendsDetailMusicPlayerViewModel2.c == null || (iMusicListPlayerControllerYk12 = trendsDetailMusicPlayerViewModel2.Yk1()) == null) {
                                return;
                            }
                            iMusicListPlayerControllerYk12.LIZIZ(r0.trendMusicStartTime, null);
                        }
                    });
                }
                TrendsDetailMusicPlayerViewModel trendsDetailMusicPlayerViewModel2 = this.LJ;
                if (trendsDetailMusicPlayerViewModel2 != null) {
                    trendsDetailMusicPlayerViewModel2.Zk1(this.LIZIZ, music, false, true);
                }
            }
        }
    }

    public final void LJI(Music music) {
        IPadCommonServiceDelegate.INSTANCE.LJJIJIIJI(new ALambdaS553S0200000_28(this, music, 99), new ALambdaS553S0200000_28(this, music, 100));
    }

    public final MusicDetailFragmentData LIZJ(Music music) {
        String from;
        boolean z;
        String fromTokenType;
        String previousPage;
        int awemeType;
        String tickerIconType;
        boolean zBooleanValue;
        Boolean boolLIZJ;
        String enterMethod;
        boolean z2;
        String metaSongId;
        String videoType;
        Object objCreateFailure;
        Boolean boolValueOf;
        RelatedMusicAnchorStruct relatedMusicAnchorStruct;
        String str;
        C1337570kno c1337570kno = MusicDetailFragmentDataProxy.Companion;
        Bundle originBundle = LIZIZ().getOriginBundle();
        c1337570kno.getClass();
        MusicDetailFragmentData musicDetailFragmentDataLIZIZ = C1337570kno.LIZIZ(originBundle);
        Aweme aweme = LIZIZ().getAweme();
        musicDetailFragmentDataLIZIZ.setMusicId(music.getMid());
        musicDetailFragmentDataLIZIZ.setMusicAuthorId(music.getOwnerId());
        String from2 = musicDetailFragmentDataLIZIZ.getFrom();
        boolean zBooleanValue2 = false;
        if (from2 != null && from2.length() != 0) {
            from = musicDetailFragmentDataLIZIZ.getFrom();
        } else {
            Map<String, String> mobParam = LIZIZ().getMobParam();
            if (mobParam == null || (from = mobParam.get("extra_music_from")) == null) {
                from = "";
            }
        }
        musicDetailFragmentDataLIZIZ.setFrom(from);
        String fromTokenType2 = musicDetailFragmentDataLIZIZ.getFromTokenType();
        if (fromTokenType2 != null && fromTokenType2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (z) {
            Map<String, String> mobParam2 = LIZIZ().getMobParam();
            if (mobParam2 != null) {
                fromTokenType = mobParam2.get("from_token");
            } else {
                fromTokenType = null;
            }
        } else {
            fromTokenType = musicDetailFragmentDataLIZIZ.getFromTokenType();
        }
        musicDetailFragmentDataLIZIZ.setFromTokenType(fromTokenType);
        String previousPage2 = musicDetailFragmentDataLIZIZ.getPreviousPage();
        if (previousPage2 != null && previousPage2.length() != 0) {
            previousPage = musicDetailFragmentDataLIZIZ.getPreviousPage();
        } else {
            Map<String, String> mobParam3 = LIZIZ().getMobParam();
            if (mobParam3 != null) {
                previousPage = mobParam3.get("previous_page");
            } else {
                previousPage = null;
            }
        }
        musicDetailFragmentDataLIZIZ.setPreviousPage(previousPage);
        if (musicDetailFragmentDataLIZIZ.getAwemeType() == 0) {
            if (aweme != null) {
                awemeType = aweme.getAwemeType();
            } else {
                awemeType = 0;
            }
        } else {
            awemeType = musicDetailFragmentDataLIZIZ.getAwemeType();
        }
        musicDetailFragmentDataLIZIZ.setAwemeType(awemeType);
        musicDetailFragmentDataLIZIZ.setGroupId(musicDetailFragmentDataLIZIZ.getAwemeId());
        String tickerIconType2 = musicDetailFragmentDataLIZIZ.getTickerIconType();
        if (tickerIconType2 != null && tickerIconType2.length() != 0) {
            tickerIconType = musicDetailFragmentDataLIZIZ.getTickerIconType();
        } else {
            Map<String, String> mobParam4 = LIZIZ().getMobParam();
            if (mobParam4 != null) {
                tickerIconType = mobParam4.get("ticker_icon_type");
            } else {
                tickerIconType = null;
            }
        }
        musicDetailFragmentDataLIZIZ.setTickerIconType(tickerIconType);
        if (musicDetailFragmentDataLIZIZ.isAutoPlay()) {
            zBooleanValue = musicDetailFragmentDataLIZIZ.isAutoPlay();
        } else {
            Map<String, String> mobParam5 = LIZIZ().getMobParam();
            if (mobParam5 != null && (boolLIZJ = FormatExtensionKtKt.LIZJ("is_auto_play", mobParam5)) != null) {
                zBooleanValue = boolLIZJ.booleanValue();
            } else {
                zBooleanValue = false;
            }
        }
        musicDetailFragmentDataLIZIZ.setAutoPlay(zBooleanValue);
        String enterMethod2 = musicDetailFragmentDataLIZIZ.getEnterMethod();
        if (enterMethod2 != null && enterMethod2.length() != 0) {
            enterMethod = musicDetailFragmentDataLIZIZ.getEnterMethod();
        } else {
            Map<String, String> mobParam6 = LIZIZ().getMobParam();
            if (mobParam6 != null) {
                enterMethod = mobParam6.get("enter_method");
            } else {
                enterMethod = null;
            }
        }
        musicDetailFragmentDataLIZIZ.setEnterMethod(enterMethod);
        String metaSongId2 = musicDetailFragmentDataLIZIZ.getMetaSongId();
        if (metaSongId2 != null && metaSongId2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            MatchedSongStruct matchedSongStructValid = music.getMatchedSongStructValid();
            if (matchedSongStructValid == null || (metaSongId = matchedSongStructValid.getSongId()) == null) {
                if (aweme != null && (relatedMusicAnchorStruct = aweme.relatedMusicAnchor) != null && (str = relatedMusicAnchorStruct.schemaUrl) != null) {
                    try {
                        metaSongId = Uri.parse(str).getQueryParameter("meta_song_id");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.pre.tre2", "gmupagd", "java/lang/Exception", ProfileManager.VERSION);
                        Lazy lazy = TrendsDetailMobUtils.LIZ;
                        String str2 = String.format("meta_song_id parsing failed at %s", Arrays.copyOf(new Object[]{musicDetailFragmentDataLIZIZ}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        IAVMobService iAVMobServiceLIZIZ = TrendsDetailMobUtils.LIZIZ();
                        if (iAVMobServiceLIZIZ != null) {
                            iAVMobServiceLIZIZ.creativeEnsureNotReach(e, str2);
                        }
                        metaSongId = null;
                    }
                } else {
                    metaSongId = null;
                }
            }
        } else {
            metaSongId = musicDetailFragmentDataLIZIZ.getMetaSongId();
        }
        musicDetailFragmentDataLIZIZ.setMetaSongId(metaSongId);
        String videoType2 = musicDetailFragmentDataLIZIZ.getVideoType();
        if (videoType2 != null && videoType2.length() != 0) {
            videoType = musicDetailFragmentDataLIZIZ.getVideoType();
        } else {
            Map<String, String> mobParam7 = LIZIZ().getMobParam();
            if (mobParam7 != null) {
                videoType = mobParam7.get("video_type");
            } else {
                videoType = null;
            }
        }
        musicDetailFragmentDataLIZIZ.setVideoType(videoType);
        musicDetailFragmentDataLIZIZ.setPromote(Boolean.FALSE);
        if (!Intrinsics.areEqual(musicDetailFragmentDataLIZIZ.isHighFollow(), Boolean.TRUE)) {
            try {
                String extra = music.getExtra();
                if (extra != null) {
                    objCreateFailure = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(new JSONObject(extra), "is_high_follow_user"));
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tre.pre.tre2", "gmupagd", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Boolean bool = (Boolean) obj;
            if (bool != null) {
                zBooleanValue2 = bool.booleanValue();
            }
            boolValueOf = Boolean.valueOf(zBooleanValue2);
        } else {
            boolValueOf = musicDetailFragmentDataLIZIZ.isHighFollow();
        }
        musicDetailFragmentDataLIZIZ.setHighFollow(boolValueOf);
        return musicDetailFragmentDataLIZIZ;
    }

    public TrendsDetailHeadPresenter(C1075010dyK<TrendsDetailActivityPageData> vhContext, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = vhContext;
        this.LIZIZ = activity;
        this.LIZLLL = new MutableLiveData<>(TrendsDetailPlayState.INITIAL);
        this.LJFF = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailMusicCollectViewModel.class), new ALambdaS859S0100000_28(this, 994), null);
        this.LJI = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailViewModel.class), new ALambdaS859S0100000_28(this, 996), null);
        this.LJII = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailAppendPlaylistViewModel.class), new ALambdaS859S0100000_28(this, 993), null);
    }

    public final void LJFF(int i, Music music, String buttonText) {
        String string;
        String sourceId;
        String extra;
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        String str = null;
        try {
            extra = music.getExtra();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.pre.tre2", "parec12ex", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (extra != null) {
            string = JSONObjectProtectorUtils.getString(new JSONObject(extra), "rec_extra");
        } else {
            string = null;
        }
        this.LIZJ = string;
        MusicDetailFragmentData musicDetailFragmentDataLIZJ = LIZJ(music);
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    IFullSongService iFullSongServiceLIZJ = FullSongServiceImpl.LIZJ();
                    MatchedSongStruct matchedSongStructValid = music.getMatchedSongStructValid();
                    if (matchedSongStructValid == null) {
                        sourceId = "";
                    } else {
                        sourceId = matchedSongStructValid.getSourceId();
                    }
                    String mid = music.getMid();
                    String ownerId = music.getOwnerId();
                    Map<String, String> mobParam = LIZIZ().getMobParam();
                    if (mobParam != null) {
                        str = mobParam.get("group_id");
                    }
                    String ownerId2 = music.getOwnerId();
                    Copyright.Companion.getClass();
                    iFullSongServiceLIZJ.LIZ(new C1348470l5O(mid, ownerId, sourceId, str, ownerId2, "trends_page", "trends_page", C1338680kpb.LIZ(matchedSongStructValid)));
                    return;
                }
                C1337670kny.LIZIZ.LIZ(music, musicDetailFragmentDataLIZJ, buttonText);
                return;
            }
            C1337670kny.LIZIZ.LIZ(music, musicDetailFragmentDataLIZJ, buttonText);
            return;
        }
        C1337670kny.LIZIZ.LIZ(music, musicDetailFragmentDataLIZJ, buttonText);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.ss.android.ugc.aweme.trends.presenter.TrendsDetailHeadPresenter] */
    public final void LJ(int i, View view, Music music, String buttonText) {
        ?? IsDoubleClick;
        TrendsDetailHeadPresenter trendsDetailHeadPresenter;
        MusicAppendPlaylistStruct appendPlaylistInfo;
        String playlistTitleBefore;
        String playlistDefaultTitleBefore;
        String lunaSongId;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        if (view == null || (IsDoubleClick = NoDoubleClickUtils.isDoubleClick(view)) != 0) {
            return;
        }
        String authorUid = null;
        try {
            IsDoubleClick = this;
            String extra = music.getExtra();
            if (extra != null) {
                jSONObject = new JSONObject(extra);
            } else {
                jSONObject = null;
            }
            if (jSONObject != null && !jSONObject.has("rec_extra")) {
                jSONObject.put("rec_extra", IsDoubleClick.LIZJ);
                music.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            trendsDetailHeadPresenter = IsDoubleClick;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tre.pre.tre2", "aprec12ex", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            trendsDetailHeadPresenter = IsDoubleClick;
        }
        MusicDetailFragmentData musicDetailFragmentDataLIZJ = trendsDetailHeadPresenter.LIZJ(music);
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    C1337670kny.LIZIZ.LIZIZ(trendsDetailHeadPresenter.LIZIZ, music.getMatchedSongStructValid(), musicDetailFragmentDataLIZJ);
                    return;
                }
                C1337670kny c1337670kny = C1337670kny.LIZIZ;
                c1337670kny.LJIIJJI(music, musicDetailFragmentDataLIZJ, buttonText);
                MusicDiversion musicDiversion = music.musicDiversion;
                if (musicDiversion != null && (appendPlaylistInfo = musicDiversion.getAppendPlaylistInfo()) != null) {
                    boolean zAreEqual = Intrinsics.areEqual(((TrendsDetailAppendPlaylistViewModel) trendsDetailHeadPresenter.LJII.getValue()).e.getValue(), Boolean.TRUE);
                    if (zAreEqual) {
                        playlistTitleBefore = appendPlaylistInfo.getPlaylistTitleAfter();
                    } else {
                        playlistTitleBefore = appendPlaylistInfo.getPlaylistTitleBefore();
                    }
                    if (zAreEqual) {
                        playlistDefaultTitleBefore = appendPlaylistInfo.getPlaylistDefaultTitleAfter();
                    } else {
                        playlistDefaultTitleBefore = appendPlaylistInfo.getPlaylistDefaultTitleBefore();
                    }
                    if (appendPlaylistInfo.getDialogStyle(zAreEqual) == MusicDetailAppendPlaylistStyle.PLAYLIST) {
                        Aweme aweme = musicDetailFragmentDataLIZJ.getAweme();
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(trendsDetailHeadPresenter.LIZIZ, "//music_card/dialog");
                        smartRouteBuildRoute.withParam("type", "5");
                        smartRouteBuildRoute.withParam("page", "trends_page");
                        smartRouteBuildRoute.withParam("enter_from", "trends_page");
                        MusicDiversion musicDiversion2 = music.musicDiversion;
                        if (musicDiversion2 != null) {
                            lunaSongId = musicDiversion2.getLunaSongId();
                        } else {
                            lunaSongId = null;
                        }
                        smartRouteBuildRoute.withParam("track_id", lunaSongId);
                        smartRouteBuildRoute.withParam("playlist_id", appendPlaylistInfo.getPlaylistId());
                        smartRouteBuildRoute.withParam("popview_title", playlistTitleBefore);
                        smartRouteBuildRoute.withParam("popview_default_title", playlistDefaultTitleBefore);
                        smartRouteBuildRoute.withParam("popview_subtitle", appendPlaylistInfo.getPlaylistSubTitle());
                        smartRouteBuildRoute.withParam("track_count", appendPlaylistInfo.getPlaylistTrackCount());
                        smartRouteBuildRoute.withParam("is_collect", zAreEqual);
                        smartRouteBuildRoute.withParam("group_id", musicDetailFragmentDataLIZJ.getGroupId());
                        if (aweme != null) {
                            authorUid = aweme.getAuthorUid();
                        }
                        smartRouteBuildRoute.withParam("author_id", authorUid);
                        smartRouteBuildRoute.open();
                    } else {
                        c1337670kny.LJIILJJIL(trendsDetailHeadPresenter.LIZIZ, music, C2199171AvQ.LIZ(GuideUseLunaScene.MUSIC_DETAIL_FULL_SONG_ENTRANCE), C2199171AvQ.LIZ(GuideUseLunaScene.MUSIC_DETAIL_GUIDE_DIALOG), trendsDetailHeadPresenter.LIZJ(music), new C1345790l14(appendPlaylistInfo.getPlaylistTrackCount(), playlistTitleBefore, playlistDefaultTitleBefore, appendPlaylistInfo.getPlaylistSubTitle(), zAreEqual));
                    }
                }
                ((TrendsDetailAppendPlaylistViewModel) trendsDetailHeadPresenter.LJII.getValue()).Yk1();
                return;
            }
            C1337670kny c1337670kny2 = C1337670kny.LIZIZ;
            c1337670kny2.LJIIJJI(music, musicDetailFragmentDataLIZJ, buttonText);
            c1337670kny2.LJIILJJIL(trendsDetailHeadPresenter.LIZIZ, music, C2199171AvQ.LIZ(GuideUseLunaScene.AWEME_TREND_DETAIL_BTN_ACTIVE), C2199171AvQ.LIZ(GuideUseLunaScene.AWEME_TREND_DETAIL_BTN), musicDetailFragmentDataLIZJ, null);
            return;
        }
        C1337670kny c1337670kny3 = C1337670kny.LIZIZ;
        c1337670kny3.LJIIJJI(music, musicDetailFragmentDataLIZJ, buttonText);
        c1337670kny3.LJIILJJIL(trendsDetailHeadPresenter.LIZIZ, music, C2199171AvQ.LIZ(GuideUseLunaScene.AWEME_TREND_DETAIL_BTN_ACTIVE), C2199171AvQ.LIZ(GuideUseLunaScene.AWEME_TREND_DETAIL_BTN), musicDetailFragmentDataLIZJ, null);
    }
}
