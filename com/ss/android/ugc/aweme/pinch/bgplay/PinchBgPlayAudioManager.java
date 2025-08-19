package com.ss.android.ugc.aweme.pinch.bgplay;

import X.BinderC1668260tPB;
import X.C1072610duS;
import X.C1655700t4v;
import X.C1659760tBT;
import X.C1664550tJC;
import X.C1671290tU4;
import X.C21629519e6;
import X.InterfaceC1657860t8P;
import X.InterfaceC1658440t9L;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.graphics.Bitmap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.helper.PlaybackMode;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.metrics.VideoPlayPauseEvent;
import com.ss.android.ugc.aweme.pinch.bgplay.service.notification.MediaSessionController;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PinchBgPlayAudioManager {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public InterfaceC1659530tB6 LIZIZ;
    public Integer LIZLLL;
    public BinderC1668260tPB LJ;
    public String LJFF;
    public int LIZ = 1;
    public final Map<Integer, Long> LIZJ = new LinkedHashMap();
    public final HashMap<String, Bitmap> LJI = new HashMap<>();
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(444));

    public final Aweme LIZ() {
        IFeedDataContext iFeedDataContextFeedDataContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        if (interfaceC1659530tB6 != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
            return iFeedDataContextFeedDataContext.getCurrentItem();
        }
        return null;
    }

    public final IPlayerManager LJ() {
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            return feedPlayerContext.LJIIJ();
        }
        return null;
    }

    public final boolean LJII() {
        Activity activityP;
        List<Integer> list = C1659760tBT.g;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        if (interfaceC1659530tB6 != null) {
            activityP = interfaceC1659530tB6.getActivityP();
        } else {
            activityP = null;
        }
        return C1072610duS.LIZIZ(activityP);
    }

    public final boolean LJIIIIZZ() {
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            return iPlayerManagerLJIIJ.isPlaying();
        }
        return false;
    }

    public final boolean LJIIIZ() {
        InterfaceC1658440t9L interfaceC1658440t9LFeedStoryContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        if (interfaceC1659530tB6 != null && (interfaceC1658440t9LFeedStoryContext = interfaceC1659530tB6.feedStoryContext()) != null) {
            return interfaceC1658440t9LFeedStoryContext.LJII();
        }
        return false;
    }

    public final void LJIIJJI() {
        String storyWrappedAwemeId;
        IPinchViewModel iPinchViewModelLIZJ = LIZJ();
        if (iPinchViewModelLIZJ != null) {
            C1655700t4v c1655700t4v = new C1655700t4v();
            c1655700t4v.LIZ = 2;
            Aweme awemeLIZ = LIZ();
            if (awemeLIZ != null) {
                storyWrappedAwemeId = awemeLIZ.getStoryWrappedAwemeId();
            } else {
                storyWrappedAwemeId = null;
            }
            c1655700t4v.LIZIZ = storyWrappedAwemeId;
            iPinchViewModelLIZJ.Ig1(c1655700t4v);
        }
    }

    public final IPinchViewModel LIZJ() {
        Fragment fragmentP;
        FragmentActivity activity;
        FeedParam paramP;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        String eventType = null;
        if (interfaceC1659530tB6 == null || (fragmentP = interfaceC1659530tB6.getFragmentP()) == null || (activity = fragmentP.getActivity()) == null) {
            return null;
        }
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.LIZIZ;
        if (interfaceC1659530tB62 != null && (paramP = interfaceC1659530tB62.getParamP()) != null) {
            eventType = paramP.getEventType();
        }
        return feedPinchService.getPinchViewModel(activity, eventType);
    }

    public final float LIZLLL() {
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
            return videoInfoProvider.getSpeed();
        }
        return 1.0f;
    }

    public final List<Aweme> LJFF() {
        Aweme awemeY01;
        String storyWrappedAwemeId;
        if (!LJIIIZ()) {
            return null;
        }
        InterfaceC1657860t8P interfaceC1657860t8PLJI = LJI();
        if (interfaceC1657860t8PLJI != null) {
            Aweme awemeLIZ = LIZ();
            if (awemeLIZ != null) {
                storyWrappedAwemeId = awemeLIZ.getStoryWrappedAwemeId();
            } else {
                storyWrappedAwemeId = null;
            }
            awemeY01 = interfaceC1657860t8PLJI.Y01(storyWrappedAwemeId);
        } else {
            awemeY01 = null;
        }
        InterfaceC1657860t8P interfaceC1657860t8PLJI2 = LJI();
        if (interfaceC1657860t8PLJI2 == null) {
            return null;
        }
        return interfaceC1657860t8PLJI2.MG(awemeY01);
    }

    public final InterfaceC1657860t8P LJI() {
        Fragment fragmentP;
        String eventType;
        FeedParam paramP;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        if (interfaceC1659530tB6 != null && (fragmentP = interfaceC1659530tB6.getFragmentP()) != null) {
            InterfaceC1659530tB6 interfaceC1659530tB62 = this.LIZIZ;
            if (interfaceC1659530tB62 == null || (paramP = interfaceC1659530tB62.getParamP()) == null || (eventType = paramP.getEventType()) == null) {
                eventType = "";
            }
            if (fragmentP.isAdded()) {
                return FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragmentP, fragmentP, eventType);
            }
        }
        return null;
    }

    public final void LJIILJJIL() {
        String storyWrappedAwemeId;
        IPinchViewModel iPinchViewModelLIZJ = LIZJ();
        if (iPinchViewModelLIZJ != null) {
            C1655700t4v c1655700t4v = new C1655700t4v();
            c1655700t4v.LIZ = 1;
            Aweme awemeLIZ = LIZ();
            if (awemeLIZ != null) {
                storyWrappedAwemeId = awemeLIZ.getStoryWrappedAwemeId();
            } else {
                storyWrappedAwemeId = null;
            }
            c1655700t4v.LIZIZ = storyWrappedAwemeId;
            c1655700t4v.LIZJ = true;
            iPinchViewModelLIZJ.Ig1(c1655700t4v);
        }
    }

    public final long LIZIZ() {
        Aweme awemeLIZ = LIZ();
        long currentPosition = 0;
        if (awemeLIZ == null) {
            return 0L;
        }
        if (C21629519e6.LJJJIL(awemeLIZ)) {
            ImageAlbumMusicInfo imageAlbumMusicInfo = awemeLIZ.imageAlbumMusicInfo;
            int i = 0;
            if (imageAlbumMusicInfo != null && imageAlbumMusicInfo.endTime > imageAlbumMusicInfo.beginTime) {
                IPlayerManager iPlayerManagerLJ = LJ();
                if (iPlayerManagerLJ != null) {
                    currentPosition = iPlayerManagerLJ.getCurrentPosition();
                }
                ImageAlbumMusicInfo imageAlbumMusicInfo2 = awemeLIZ.imageAlbumMusicInfo;
                if (imageAlbumMusicInfo2 != null) {
                    i = imageAlbumMusicInfo2.beginTime;
                }
                return currentPosition - i;
            }
            IPlayerManager iPlayerManagerLJ2 = LJ();
            if (iPlayerManagerLJ2 == null) {
                return 0L;
            }
            return iPlayerManagerLJ2.getCurrentPosition();
        }
        IPlayerManager iPlayerManagerLJ3 = LJ();
        if (iPlayerManagerLJ3 == null) {
            return 0L;
        }
        return iPlayerManagerLJ3.getCurrentPosition();
    }

    public final void LJIIZILJ() {
        FragmentActivity activity;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Fragment fragmentP;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        Activity activityP = null;
        if (interfaceC1659530tB6 != null && (fragmentP = interfaceC1659530tB6.getFragmentP()) != null) {
            activity = fragmentP.getActivity();
        } else {
            activity = null;
        }
        if (!C1671290tU4.LJIILL(activity)) {
            List<Integer> list = C1659760tBT.g;
            InterfaceC1659530tB6 interfaceC1659530tB62 = this.LIZIZ;
            if (interfaceC1659530tB62 != null) {
                activityP = interfaceC1659530tB62.getActivityP();
            }
            if (!C1072610duS.LIZIZ(activityP) && AppMonitor.INSTANCE.isAppBackground()) {
                return;
            }
        }
        InterfaceC1659530tB6 interfaceC1659530tB63 = this.LIZIZ;
        if (interfaceC1659530tB63 != null && (feedPlayerContext = interfaceC1659530tB63.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            iPlayerManagerLJIIJ.resumePlay();
        }
        BinderC1668260tPB binderC1668260tPB = this.LJ;
        if (binderC1668260tPB != null) {
            binderC1668260tPB.LIZIZ(true);
        }
        this.LIZ = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILLIIL() {
        FragmentActivity activity;
        String strAl;
        Fragment fragmentP;
        long jLIZLLL;
        FeedPlayProgressParam feedPlayProgressParam;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Fragment fragmentP2;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        Activity activityP = null;
        if (interfaceC1659530tB6 != null && (fragmentP2 = interfaceC1659530tB6.getFragmentP()) != null) {
            activity = fragmentP2.getActivity();
        } else {
            activity = null;
        }
        if (!C1671290tU4.LJIILL(activity)) {
            List<Integer> list = C1659760tBT.g;
            InterfaceC1659530tB6 interfaceC1659530tB62 = this.LIZIZ;
            if (interfaceC1659530tB62 != null) {
                activityP = interfaceC1659530tB62.getActivityP();
            }
            if (!C1072610duS.LIZIZ(activityP) && AppMonitor.INSTANCE.isAppBackground()) {
                return;
            }
        }
        IPinchViewModel iPinchViewModelLIZJ = LIZJ();
        if (iPinchViewModelLIZJ != null) {
            iPinchViewModelLIZJ.JT0("click");
        }
        InterfaceC1659530tB6 interfaceC1659530tB63 = this.LIZIZ;
        if (interfaceC1659530tB63 != null && (feedPlayerContext = interfaceC1659530tB63.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            iPlayerManagerLJIIJ.LJIIIZ();
        }
        BinderC1668260tPB binderC1668260tPB = this.LJ;
        int pageTypeP = 0;
        if (binderC1668260tPB != null) {
            binderC1668260tPB.LIZIZ(false);
        }
        this.LIZ = 0;
        IPinchViewModel iPinchViewModelLIZJ2 = LIZJ();
        if (iPinchViewModelLIZJ2 != null && !iPinchViewModelLIZJ2.HU0()) {
            return;
        }
        InterfaceC1659530tB6 interfaceC1659530tB64 = this.LIZIZ;
        if (interfaceC1659530tB64 != null) {
            pageTypeP = interfaceC1659530tB64.getPageTypeP();
        }
        IPinchViewModel iPinchViewModelLIZJ3 = LIZJ();
        String str = "";
        if (iPinchViewModelLIZJ3 == null) {
            strAl = "";
        } else {
            iPinchViewModelLIZJ3.Eg1();
            strAl = iPinchViewModelLIZJ3.Al();
            iPinchViewModelLIZJ3.HU0();
        }
        LJII();
        InterfaceC1659530tB6 interfaceC1659530tB65 = this.LIZIZ;
        if (interfaceC1659530tB65 == null || (fragmentP = interfaceC1659530tB65.getFragmentP()) == null) {
            return;
        }
        if (fragmentP.getActivity() != null && (feedPlayProgressParam = (FeedPlayProgressParam) ((QPlayVM) ViewModelProviders.of(fragmentP).get(QPlayVM.class)).g.getValue()) != null) {
            jLIZLLL = (long) (feedPlayProgressParam.LIZLLL() * (feedPlayProgressParam.LJFF() / 100));
        } else {
            jLIZLLL = -1;
        }
        String str2 = this.LJFF;
        if (str2 != null) {
            str = str2;
        }
        VideoPlayPauseEvent videoPlayPauseEvent = new VideoPlayPauseEvent();
        videoPlayPauseEvent.LJJJJIZL(pageTypeP, LIZ());
        videoPlayPauseEvent.LJJJJZI = str;
        videoPlayPauseEvent.LJJJZ = strAl;
        videoPlayPauseEvent.LJJL = Long.valueOf(jLIZLLL);
        videoPlayPauseEvent.post();
    }

    public final void LJIILL(InterfaceC1659530tB6 newContext) {
        String eventType;
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        if (!Intrinsics.areEqual(this.LIZIZ, newContext)) {
            this.LIZIZ = newContext;
            FeedParam paramP = newContext.getParamP();
            if (paramP != null) {
                eventType = paramP.getEventType();
            } else {
                eventType = null;
            }
            this.LJFF = eventType;
        }
    }

    public final void LJIILIIL(int i) {
        IPlayerManager iPlayerManagerLJIIJ;
        long currentPosition;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        FeedPlayerContext feedPlayerContext2;
        int i2 = i * 1000;
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.LIZIZ;
        if (interfaceC1659530tB62 != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null) {
            iPlayerManagerLJIIJ = feedPlayerContext2.LJIIJ();
        } else {
            iPlayerManagerLJIIJ = null;
        }
        int iLIZ = C1664550tJC.LIZ(LIZ(), this.LIZIZ);
        if (iPlayerManagerLJIIJ != null) {
            currentPosition = iPlayerManagerLJIIJ.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        long j = iLIZ - currentPosition;
        if (i2 > 0) {
            if (j >= i2) {
                if (iPlayerManagerLJIIJ != null) {
                    iPlayerManagerLJIIJ.seek(((currentPosition + r0) / iLIZ) * 100.0f);
                    return;
                }
                return;
            }
            if (iPlayerManagerLJIIJ != null) {
                iPlayerManagerLJIIJ.seek(0.0f);
            }
            if (!BgAudioPlaybackModeConfig.LIZLLL() || !C1671290tU4.LJFF() || LJII() || BgPlaybackModeHelper.LIZIZ() != PlaybackMode.COMPLETE_PAUSE || (interfaceC1659530tB6 = this.LIZIZ) == null || (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) == null) {
                return;
            }
            feedPlayerContext.LJJIII();
            return;
        }
        if (i2 >= 0) {
            return;
        }
        if (currentPosition >= Math.abs(i2)) {
            if (iPlayerManagerLJIIJ == null) {
                return;
            }
            iPlayerManagerLJIIJ.seek(((currentPosition + i2) / iLIZ) * 100.0f);
        } else {
            if (iPlayerManagerLJIIJ == null) {
                return;
            }
            iPlayerManagerLJIIJ.seek(0.0f);
        }
    }

    public final void LJIIL(int i) {
        FragmentActivity activity;
        String str;
        IPlayerManager iPlayerManagerLJIIJ;
        int currentPosition;
        InterfaceC1657860t8P interfaceC1657860t8PLJIIL;
        Integer numValueOf;
        Fragment fragmentP;
        String enterFrom;
        FeedParam paramP;
        FeedPlayerContext feedPlayerContext;
        Activity activityP;
        Fragment fragmentP2;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        String storyWrappedAwemeId = null;
        numValueOf = null;
        Integer numValueOf2 = null;
        if (interfaceC1659530tB6 != null && (fragmentP2 = interfaceC1659530tB6.getFragmentP()) != null) {
            activity = fragmentP2.getActivity();
        } else {
            activity = null;
        }
        if (!C1671290tU4.LJIILL(activity)) {
            List<Integer> list = C1659760tBT.g;
            InterfaceC1659530tB6 interfaceC1659530tB62 = this.LIZIZ;
            if (interfaceC1659530tB62 != null) {
                activityP = interfaceC1659530tB62.getActivityP();
            } else {
                activityP = null;
            }
            if (!C1072610duS.LIZIZ(activityP) && AppMonitor.INSTANCE.isAppBackground()) {
                return;
            }
        }
        Aweme awemeLIZ = LIZ();
        if (awemeLIZ == null) {
            return;
        }
        int i2 = 2;
        int i3 = 0;
        if (LJIIIZ()) {
            if (C21629519e6.LJJJIL(awemeLIZ)) {
                LJIIJ(i, awemeLIZ);
            } else if (BgAudioPlaybackModeConfig.LIZLLL() && C1671290tU4.LJFF() && !BgPlaybackModeHelper.LIZ() && !LJII()) {
                LJIILIIL(i);
            } else {
                int i4 = i * 1000;
                InterfaceC1659530tB6 interfaceC1659530tB63 = this.LIZIZ;
                if (interfaceC1659530tB63 != null && (feedPlayerContext = interfaceC1659530tB63.feedPlayerContext()) != null) {
                    iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ();
                } else {
                    iPlayerManagerLJIIJ = null;
                }
                int iLIZ = C1664550tJC.LIZ(LIZ(), this.LIZIZ);
                if (iPlayerManagerLJIIJ != null) {
                    currentPosition = (int) iPlayerManagerLJIIJ.getCurrentPosition();
                } else {
                    currentPosition = 0;
                }
                int i5 = iLIZ - currentPosition;
                InterfaceC1659530tB6 interfaceC1659530tB64 = this.LIZIZ;
                if (interfaceC1659530tB64 != null && (fragmentP = interfaceC1659530tB64.getFragmentP()) != null) {
                    IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
                    InterfaceC1659530tB6 interfaceC1659530tB65 = this.LIZIZ;
                    if (interfaceC1659530tB65 == null || (paramP = interfaceC1659530tB65.getParamP()) == null || (enterFrom = paramP.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    interfaceC1657860t8PLJIIL = familiarStoryService.LJIIL(fragmentP, fragmentP, enterFrom);
                } else {
                    interfaceC1657860t8PLJIIL = null;
                }
                if (i4 > 0) {
                    if (i5 >= i4) {
                        if (iPlayerManagerLJIIJ != null) {
                            iPlayerManagerLJIIJ.seek(((currentPosition + i4) / iLIZ) * 100.0f);
                        }
                    } else {
                        if (interfaceC1657860t8PLJIIL != null) {
                            numValueOf = Integer.valueOf(interfaceC1657860t8PLJIIL.Vq(LIZ()));
                            List<Aweme> listMG = interfaceC1657860t8PLJIIL.MG(LIZ());
                            if (listMG != null) {
                                numValueOf2 = Integer.valueOf(listMG.size() - 1);
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                            this.LIZLLL = Integer.valueOf(i4 - i5);
                            LJIILJJIL();
                        } else {
                            this.LIZLLL = Integer.valueOf(i4 - i5);
                            LJIILJJIL();
                        }
                    }
                } else if (i4 < 0) {
                    if (currentPosition >= Math.abs(i4)) {
                        if (iPlayerManagerLJIIJ != null) {
                            iPlayerManagerLJIIJ.seek(((currentPosition + i4) / iLIZ) * 100.0f);
                        }
                    } else {
                        List<Aweme> listLJFF = LJFF();
                        if (listLJFF != null && CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) listLJFF, LIZ()) == 0) {
                            if (iPlayerManagerLJIIJ != null) {
                                iPlayerManagerLJIIJ.seek(0.0f);
                            }
                        } else {
                            IPinchViewModel iPinchViewModelLIZJ = LIZJ();
                            if (iPinchViewModelLIZJ != null) {
                                C1655700t4v c1655700t4v = new C1655700t4v();
                                c1655700t4v.LIZ = 2;
                                Aweme awemeLIZ2 = LIZ();
                                if (awemeLIZ2 != null) {
                                    storyWrappedAwemeId = awemeLIZ2.getStoryWrappedAwemeId();
                                }
                                c1655700t4v.LIZIZ = storyWrappedAwemeId;
                                iPinchViewModelLIZJ.Ig1(c1655700t4v);
                            }
                        }
                    }
                }
            }
        } else if (C21629519e6.LJJJIL(awemeLIZ)) {
            LJIIJ(i, awemeLIZ);
        } else {
            LJIILIIL(i);
        }
        if (this.LIZ == 1) {
            i2 = 3;
        }
        LJIJ(LIZLLL(), i2);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (i > 0) {
            str = "forward";
        } else {
            str = "backward";
        }
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        eventMapBuilderNewBuilder.appendParam("is_small_window", LJII() ? 1 : 0);
        IPinchViewModel iPinchViewModelLIZJ2 = LIZJ();
        if (iPinchViewModelLIZJ2 != null && iPinchViewModelLIZJ2.HU0()) {
            i3 = 1;
        }
        eventMapBuilderNewBuilder.appendParam("is_pinch_background", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fast_forward_backward", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.bgplay.PinchBgPlayAudioManager", "com.ss.android.ugc.aweme.pinch.bgplay.PinchBgPlayAudioManager", "moveVideoProgress", "(I)V", "0");
    }

    public final void LJIJ(float f, int i) {
        MediaSessionController mediaSessionController;
        BinderC1668260tPB binderC1668260tPB = this.LJ;
        if (binderC1668260tPB != null && (mediaSessionController = binderC1668260tPB.a.d) != null) {
            mediaSessionController.LIZLLL(f, i);
        }
    }

    public final void LJIIJ(int i, Aweme aweme) {
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        float f;
        float f2;
        int i2 = i * 1000;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            long duration = iPlayerManagerLJIIJ.getDuration();
            long j = i2;
            long currentPosition = iPlayerManagerLJIIJ.getCurrentPosition() + j;
            if (currentPosition < duration && currentPosition >= 0) {
                f = (currentPosition * 100.0f) / duration;
            } else {
                f = 0.0f;
            }
            ImageAlbumMusicInfo imageAlbumMusicInfo = aweme.imageAlbumMusicInfo;
            if (imageAlbumMusicInfo != null && imageAlbumMusicInfo.endTime > imageAlbumMusicInfo.beginTime) {
                long jLIZIZ = LIZIZ() + j;
                if (jLIZIZ < C1664550tJC.LIZ(aweme, this.LIZIZ) && jLIZIZ >= 0) {
                    f2 = jLIZIZ + imageAlbumMusicInfo.beginTime;
                } else {
                    f2 = imageAlbumMusicInfo.beginTime;
                }
                f = (f2 * 100.0f) / duration;
            }
            iPlayerManagerLJIIJ.seek(f);
        }
    }
}
