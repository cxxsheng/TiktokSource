package kotlin.jvm.internal;

import X.C13KR;
import X.C1ATV;
import X.C1B50;
import X.C1B52;
import X.C1B5T;
import X.C1B5U;
import X.C1BJW;
import X.C1BMS;
import X.C2184181ATl;
import X.C2185381AYb;
import X.C2185701AZh;
import X.C2185721AZj;
import X.C2187861AdB;
import X.C2188011AdQ;
import X.C2189121AfD;
import X.C2189431Afi;
import X.C2191661AjJ;
import X.C2192311AkM;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2196331Aqq;
import X.C2209401BSl;
import X.C2310931FQy;
import X.C855740Xar;
import X.InterfaceC2207861BMn;
import Y.AActionS600S0100000_40;
import Y.AConsumerS133S0100000_46;
import android.app.Activity;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.helper.ExitMethod;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.interactive.user.UserInfoPresenter;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.c2recommend.service.preloadtask.C2RecommendIdlePreCreateFragmentTask;
import com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragmentViewModel;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.minibar.MiniBarUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicFeedGuideUseLunaController;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.minibar.IMiniBarService;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.music.MusicServiceController;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.aweme.specact.f2.GlobalSettingStore;
import com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public class ALambdaS319S0300000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(C1B5T c1b5t, C1B52 c1b52, C1B5U c1b5u, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1b5t;
        this.l2 = c1b52;
        this.l1 = c1b5u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(C1BJW c1bjw, C2OtherEntranceViewModel c2OtherEntranceViewModel, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1bjw;
        this.l2 = c2OtherEntranceViewModel;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(UserInfoPresenter userInfoPresenter, Aweme aweme, SmartImageView smartImageView, int i) {
        super(0);
        this.$t = i;
        this.l2 = userInfoPresenter;
        this.l1 = aweme;
        this.l0 = smartImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(C2RecommendIdlePreCreateFragmentTask c2RecommendIdlePreCreateFragmentTask, FragmentActivity fragmentActivity, InterfaceC2207861BMn interfaceC2207861BMn, int i) {
        super(0);
        this.$t = i;
        this.l2 = c2RecommendIdlePreCreateFragmentTask;
        this.l0 = fragmentActivity;
        this.l1 = interfaceC2207861BMn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS319S0300000_46(FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModel, FeedCreateMusicPlaylistFragmentViewModel feedCreateMusicPlaylistFragmentViewModel2, Function1<? super MusicPlaylistCreateResponse, Unit> function1, Function1<? super String, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l2 = feedCreateMusicPlaylistFragmentViewModel;
        this.l1 = feedCreateMusicPlaylistFragmentViewModel2;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(MiniBarUtil miniBarUtil, PageContext pageContext, IPlayable iPlayable, int i) {
        super(0);
        this.$t = i;
        this.l2 = miniBarUtil;
        this.l1 = pageContext;
        this.l0 = iPlayable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS319S0300000_46(MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel, MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel2, C2187861AdB c2187861AdB, Function3<? super Boolean, ? super Boolean, ? super Integer, Unit> function3) {
        super(0);
        this.$t = function3;
        this.l2 = musicPlaylistAddSongViewModel;
        this.l1 = musicPlaylistAddSongViewModel2;
        this.l0 = c2187861AdB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(MDMusicFeedGuideUseLunaController mDMusicFeedGuideUseLunaController, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l2 = mDMusicFeedGuideUseLunaController;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS319S0300000_46(MessageEntranceManager messageEntranceManager, MessageEntranceManager messageEntranceManager2, C2184181ATl c2184181ATl, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = messageEntranceManager;
        this.l1 = messageEntranceManager2;
        this.l0 = c2184181ATl;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        ((UserInfoPresenter) aLambdaS319S0300000_46.l2).LIZ((SmartImageView) aLambdaS319S0300000_46.l0, (Aweme) aLambdaS319S0300000_46.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        C2185381AYb c2185381AYb = ((RedPacketReceiveActivity) aLambdaS319S0300000_46.l2).e;
        if (c2185381AYb != null) {
            ((RedPacketDetailPanel) aLambdaS319S0300000_46.l0).LJJIJIL((RedPacketOpenResponse) aLambdaS319S0300000_46.l1, c2185381AYb);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        MessageQueue messageQueueMyQueue = Looper.myQueue();
        final C2RecommendIdlePreCreateFragmentTask c2RecommendIdlePreCreateFragmentTask = (C2RecommendIdlePreCreateFragmentTask) aLambdaS319S0300000_46.l2;
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS319S0300000_46.l0;
        final InterfaceC2207861BMn interfaceC2207861BMn = (InterfaceC2207861BMn) aLambdaS319S0300000_46.l1;
        messageQueueMyQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.1BN6
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                C2RecommendIdlePreCreateFragmentTask c2RecommendIdlePreCreateFragmentTask2 = c2RecommendIdlePreCreateFragmentTask;
                FragmentActivity fragmentActivity2 = fragmentActivity;
                InterfaceC2207861BMn interfaceC2207861BMn2 = interfaceC2207861BMn;
                c2RecommendIdlePreCreateFragmentTask2.getClass();
                C2RecommendIdlePreCreateFragmentTask.LIZLLL(fragmentActivity2, interfaceC2207861BMn2);
                return false;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        ((MiniBarUtil) aLambdaS319S0300000_46.l2).LIZJ((IPlayable) aLambdaS319S0300000_46.l0, (PageContext) aLambdaS319S0300000_46.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (Unit) C2191661AjJ.LIZ().LJIIL(null, new ALambdaS319S0300000_46((MiniBarUtil) aLambdaS319S0300000_46.l2, (PageContext) aLambdaS319S0300000_46.l1, (IPlayable) aLambdaS319S0300000_46.l0, 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        return (Unit) C2191661AjJ.LIZ().LJIILJJIL(null, new ALambdaS319S0300000_46((MiniBarUtil) aLambdaS319S0300000_46.l2, (PageContext) aLambdaS319S0300000_46.l1, (IPlayable) aLambdaS319S0300000_46.l0, 7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        ((View) aLambdaS319S0300000_46.l1).setVisibility(0);
        ((View) aLambdaS319S0300000_46.l0).setVisibility(0);
        View view = ((MDMusicFeedGuideUseLunaController) aLambdaS319S0300000_46.l2).LJIIJ;
        if (view != null) {
            view.setClickable(false);
        }
        TextView textView = ((MDMusicFeedGuideUseLunaController) aLambdaS319S0300000_46.l2).LJIILIIL;
        if (textView != null) {
            textView.setClickable(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        MDMusicFeedGuideUseLunaController.LIZJ((View) aLambdaS319S0300000_46.l1, (View) aLambdaS319S0300000_46.l0);
        View view = ((MDMusicFeedGuideUseLunaController) aLambdaS319S0300000_46.l2).LJIIJ;
        if (view != null) {
            view.setClickable(true);
        }
        TextView textView = ((MDMusicFeedGuideUseLunaController) aLambdaS319S0300000_46.l2).LJIILIIL;
        if (textView != null) {
            textView.setClickable(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        ((IFeedAvatarEntranceService) aLambdaS319S0300000_46.l1).LJ((FeedAvatarEntranceIdentify) aLambdaS319S0300000_46.l0, false);
        PopupToast popupToastLIZLLL = DuxToastV2.INSTANCE.LIZLLL(((C1BMS) aLambdaS319S0300000_46.l2).LIZ, "已隐藏", true, AFLambdaS405S0000000_46.get$arr$(131));
        if (popupToastLIZLLL != null) {
            popupToastLIZLLL.makeShow(3000, 17);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        ((Function1) aLambdaS319S0300000_46.l1).invoke(new C2185721AZj((C2310931FQy) aLambdaS319S0300000_46.l0, ((C2185701AZh) ((GlobalSettingStore) aLambdaS319S0300000_46.l2).LIZJ.getValue()).LIZ, ((C2185701AZh) ((GlobalSettingStore) aLambdaS319S0300000_46.l2).LIZLLL.getValue()).LIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        ((MessageEntranceManager) aLambdaS319S0300000_46.l2).LJ = true;
        C1ATV c1atv = ((MessageEntranceManager) aLambdaS319S0300000_46.l2).LIZIZ;
        if (c1atv != null) {
            c1atv.LIZJ((C2184181ATl) aLambdaS319S0300000_46.l1);
        }
        CrashlyticsWrapper.log("festival_message", "downloadImage & display succeed");
        ((MessageEntranceManager) aLambdaS319S0300000_46.l2).LJJ();
        Function0 function0 = (Function0) aLambdaS319S0300000_46.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        GuideUseLunaDialogScene guideUseLunaDialogScene = (GuideUseLunaDialogScene) aLambdaS319S0300000_46.l0;
        GuideUseLunaDialogScene.Companion.getClass();
        if (Intrinsics.areEqual(guideUseLunaDialogScene, GuideUseLunaDialogScene.MINI_BOTTOM_BAR) && Intrinsics.areEqual(((C2196331Aqq) aLambdaS319S0300000_46.l1).LIZLLL, NetMediaType.TRACK.getServerValue())) {
            ((Ref.IntRef) aLambdaS319S0300000_46.l2).element = 0;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        TrackPlayable trackPlayable;
        Track track;
        IPlayable iPlayable = (IPlayable) aLambdaS319S0300000_46.l2;
        if (!(iPlayable instanceof TrackPlayable) || (trackPlayable = (TrackPlayable) iPlayable) == null || (track = trackPlayable.getTrack()) == null) {
            return null;
        }
        return (Boolean) C2192311AkM.LIZ(track, new ALambdaS571S0200000_46((C2189121AfD) aLambdaS319S0300000_46.l0, (PageContext) aLambdaS319S0300000_46.l1, 39));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        FragmentActivity fragmentActivity;
        if (C2RecommendFeedNewEntryExp.LIZIZ()) {
            if (C2RecommendFeedNewEntryExp.LJI()) {
                C1BJW c1bjw = (C1BJW) aLambdaS319S0300000_46.l1;
                if (c1bjw != null) {
                    c1bjw.BA(AFLambdaS344S0000000_46.get$arr$(102));
                } else {
                    C855740Xar.LIZ.getClass();
                    C855740Xar.LJ();
                }
            } else if (C2RecommendFeedNewEntryExp.LJII()) {
                C2OtherEntranceViewModel c2OtherEntranceViewModel = (C2OtherEntranceViewModel) aLambdaS319S0300000_46.l2;
                if (c2OtherEntranceViewModel != null) {
                    Activity activity = (Activity) aLambdaS319S0300000_46.l0;
                    if (activity instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) activity;
                    } else {
                        fragmentActivity = null;
                    }
                    C2OtherEntranceViewModel.wl1(c2OtherEntranceViewModel, fragmentActivity, ExitMethod.CLICK_BACK_SINGLE_SNACK_BAR.getMethod(), "homepage_hot", null, false, false, AFLambdaS344S0000000_46.get$arr$(103), 40);
                }
            } else {
                C855740Xar.LIZ.getClass();
                C855740Xar.LJ();
            }
        } else {
            C855740Xar.LIZ.getClass();
            C855740Xar.LJ();
        }
        C855740Xar.LIZ.getClass();
        C855740Xar.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        ((View) aLambdaS319S0300000_46.l1).setVisibility(8);
        ((View) aLambdaS319S0300000_46.l0).setVisibility(0);
        ((View) aLambdaS319S0300000_46.l1).setAlpha(1.0f);
        ((View) aLambdaS319S0300000_46.l0).setAlpha(1.0f);
        ((View) aLambdaS319S0300000_46.l1).setScaleX(1.0f);
        ((View) aLambdaS319S0300000_46.l1).setScaleY(1.0f);
        ((View) aLambdaS319S0300000_46.l0).setScaleX(1.0f);
        ((View) aLambdaS319S0300000_46.l0).setScaleY(1.0f);
        ((MDMusicFeedGuideUseLunaController) aLambdaS319S0300000_46.l2).LIZLLL.sendEmptyMessageDelayed(1, r0.LIZ().LJ() * 1000);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        List<C2Model> list = ((C1B5T) aLambdaS319S0300000_46.l0).LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof C13KR) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CardUIUtilsKt.LJFF((C13KR) it.next());
        }
        ((C1B52) aLambdaS319S0300000_46.l2).wM(new C1B50((C1B5U) aLambdaS319S0300000_46.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        MusicServiceController musicServiceController;
        PageContext pageContext;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        IMiniBarService iMiniBarService;
        if (Intrinsics.areEqual(((MusicServiceController) aLambdaS319S0300000_46.l2).LJIJI, Boolean.TRUE) && !Intrinsics.areEqual((Boolean) aLambdaS319S0300000_46.l0, (Boolean) aLambdaS319S0300000_46.l1) && (pageContext = (musicServiceController = (MusicServiceController) aLambdaS319S0300000_46.l2).LJIJJ) != null) {
            C2194581Ao1 c2194581Ao1LIZJ = musicServiceController.LIZJ();
            if ((c2194581Ao1LIZJ instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1LIZJ) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null && (iMiniBarService = (IMiniBarService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IMiniBarService.class))) != null) {
                iMiniBarService.LIZIZ(lunaOriginData, pageContext);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        String strLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyNodeEnable, parentNode: ");
        C2209401BSl c2209401BSl = (C2209401BSl) aLambdaS319S0300000_46.l1;
        String strLIZJ2 = null;
        if (c2209401BSl != null) {
            strLIZJ = c2209401BSl.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb.append(strLIZJ);
        sb.append(", fromNode: ");
        C2209401BSl c2209401BSl2 = (C2209401BSl) aLambdaS319S0300000_46.l0;
        if (c2209401BSl2 != null) {
            strLIZJ2 = c2209401BSl2.LIZJ();
        }
        sb.append(strLIZJ2);
        sb.append(", toNode: ");
        sb.append(((C2209401BSl) aLambdaS319S0300000_46.l2).LIZJ());
        ALog.e("Tetris-ObserveManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        int iIntValue;
        String id;
        ((MusicPlaylistAddSongViewModel) aLambdaS319S0300000_46.l2).n.postValue(Boolean.FALSE);
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel = (MusicPlaylistAddSongViewModel) aLambdaS319S0300000_46.l2;
        C2187861AdB c2187861AdB = (C2187861AdB) aLambdaS319S0300000_46.l1;
        musicPlaylistAddSongViewModel.getClass();
        C2194521Anv c2194521Anv = c2187861AdB.LIZIZ;
        if (c2194521Anv != null && (id = c2194521Anv.getId()) != null) {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = musicPlaylistAddSongViewModel.B;
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                musicPlaylistAddSongViewModel.B = copyOnWriteArrayList;
            }
            copyOnWriteArrayList.add(id);
        }
        MutableLiveData<Integer> mutableLiveData = musicPlaylistAddSongViewModel.f9604t;
        Integer value = mutableLiveData.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        mutableLiveData.postValue(Integer.valueOf(iIntValue + 1));
        Function3 function3 = (Function3) aLambdaS319S0300000_46.l0;
        Boolean bool = Boolean.TRUE;
        function3.invoke(bool, bool, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS319S0300000_46 aLambdaS319S0300000_46) {
        String title;
        ArrayList arrayList;
        String uri;
        SongListInfo value;
        PlaylistPicURLStruct picUrl;
        String mid;
        String songId;
        MDMediaStruct mDMediaStruct;
        MDMusic music;
        MDMediaStruct mDMediaStruct2;
        MDMusic music2;
        SongListInfo value2 = C2188011AdQ.LIZJ.getValue();
        if (value2 == null || (title = value2.getTitle()) == null) {
            title = "";
        }
        List<C2187861AdB> value3 = C2188011AdQ.LIZLLL.getValue();
        String desc = null;
        if (value3 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value3, 10));
            for (C2187861AdB c2187861AdB : value3) {
                DspMusicItemStruct dspMusicItemStruct = new DspMusicItemStruct();
                C2194521Anv c2194521Anv = c2187861AdB.LIZIZ;
                if (c2194521Anv != null && (mDMediaStruct2 = c2194521Anv.LIZ) != null && (music2 = mDMediaStruct2.getMusic()) != null) {
                    mid = music2.getMid();
                } else {
                    mid = null;
                }
                dspMusicItemStruct.setMusicId(mid);
                C2194521Anv c2194521Anv2 = c2187861AdB.LIZIZ;
                if (c2194521Anv2 != null && (mDMediaStruct = c2194521Anv2.LIZ) != null && (music = mDMediaStruct.getMusic()) != null) {
                    songId = music.getSongId();
                } else {
                    songId = null;
                }
                dspMusicItemStruct.setSongId(songId);
                arrayList.add(dspMusicItemStruct);
            }
        } else {
            arrayList = null;
        }
        if (!C2188011AdQ.LIZ() && (value = C2188011AdQ.LIZJ.getValue()) != null && (picUrl = value.getPicUrl()) != null) {
            uri = picUrl.getUri();
        } else {
            uri = null;
        }
        SongListInfo value4 = C2188011AdQ.LIZJ.getValue();
        if (value4 != null) {
            desc = value4.getDesc();
        }
        Observable observableDoFinally = DspRepository.LIZ(title, 2, arrayList, uri, desc, false, 64).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS600S0100000_40((FeedCreateMusicPlaylistFragmentViewModel) aLambdaS319S0300000_46.l2, 0));
        AConsumerS133S0100000_46 aConsumerS133S0100000_46 = new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46((Function1) aLambdaS319S0300000_46.l1, (Function1<? super MusicPlaylistCreateResponse, Unit>) aLambdaS319S0300000_46.l0, (Function1<? super String, Unit>) 35), 34);
        final Function1 function1 = (Function1) aLambdaS319S0300000_46.l0;
        Disposable disposableSubscribe = observableDoFinally.subscribe(aConsumerS133S0100000_46, new AConsumerS133S0100000_46((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragmentViewModel$createPlaylist$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                function1.invoke(null);
                return Unit.INSTANCE;
            }
        }, 34));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, (FeedCreateMusicPlaylistFragmentViewModel) aLambdaS319S0300000_46.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(IFeedAvatarEntranceService iFeedAvatarEntranceService, FeedAvatarEntranceIdentify feedAvatarEntranceIdentify, C1BMS c1bms, int i) {
        super(0);
        this.$t = i;
        this.l1 = iFeedAvatarEntranceService;
        this.l0 = feedAvatarEntranceIdentify;
        this.l2 = c1bms;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(C2209401BSl c2209401BSl, C2209401BSl c2209401BSl2, C2209401BSl c2209401BSl3, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2209401BSl;
        this.l0 = c2209401BSl2;
        this.l2 = c2209401BSl3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(View view, View view2, MDMusicFeedGuideUseLunaController mDMusicFeedGuideUseLunaController, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = view2;
        this.l2 = mDMusicFeedGuideUseLunaController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS319S0300000_46(Function1 function1, Function1<? super C2185721AZj, Unit> function12, C2310931FQy c2310931FQy, GlobalSettingStore globalSettingStore) {
        super(0);
        this.$t = globalSettingStore;
        this.l1 = function1;
        this.l0 = function12;
        this.l2 = c2310931FQy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(GuideUseLunaDialogScene guideUseLunaDialogScene, C2196331Aqq c2196331Aqq, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l0 = guideUseLunaDialogScene;
        this.l1 = c2196331Aqq;
        this.l2 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(RedPacketReceiveActivity redPacketReceiveActivity, RedPacketDetailPanel redPacketDetailPanel, RedPacketOpenResponse redPacketOpenResponse, int i) {
        super(0);
        this.$t = i;
        this.l2 = redPacketReceiveActivity;
        this.l0 = redPacketDetailPanel;
        this.l1 = redPacketOpenResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(IPlayable iPlayable, C2189121AfD c2189121AfD, PageContext pageContext, int i) {
        super(0);
        this.$t = i;
        this.l2 = iPlayable;
        this.l0 = c2189121AfD;
        this.l1 = pageContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS319S0300000_46(MusicServiceController musicServiceController, Boolean bool, Boolean bool2, int i) {
        super(0);
        this.$t = i;
        this.l2 = musicServiceController;
        this.l0 = bool;
        this.l1 = bool2;
    }
}
