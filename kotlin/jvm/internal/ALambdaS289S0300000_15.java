package kotlin.jvm.internal;

import X.C0P1M;
import X.C0P1O;
import X.C0P1Y;
import X.C0P20;
import X.C0P28;
import X.C0P2M;
import X.C0P2N;
import X.C0P4R;
import X.C0P9S;
import X.C0PLW;
import X.C0PQD;
import X.C0PVV;
import X.C0PVZ;
import X.C0PWA;
import X.C0PYH;
import X.C0PYK;
import X.C0PYL;
import X.C0PYN;
import X.C0PYO;
import X.C0PYP;
import X.C0PYQ;
import X.C0Q5V;
import X.C0QGL;
import X.C269880Ab9;
import X.C270860Acj;
import X.C307640Bux;
import X.C641890Ozo;
import X.C642490P1w;
import X.C642700P2r;
import X.C652880PcR;
import X.C653050Pci;
import X.C656710Pic;
import X.C671580QFt;
import X.InterfaceC271390Ada;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642500P1x;
import X.InterfaceC642710P2s;
import X.InterfaceC647480PLb;
import X.InterfaceC655010Pfs;
import X.InterfaceC655430PgY;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProGameByteSinkManager;
import com.bytedance.android.live.broadcast.liveprocast.ui.LiveProMultiDeviceStatusWidget;
import com.bytedance.android.live.browser.jsbridge.base.SendInteractEffectEventResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment;
import com.bytedance.android.live.ktv.common.model.api.WantSingSongListItem;
import com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.animation.universalwidget.effect.LynxEffectJsbController;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.CommonDynamicIslandLayoutManager;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel$preparePracticeResource$3;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.focus.FocusAndExposureManager;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.BusinessListSecondLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.MusicListSecondLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvMvLyricPresenter;
import com.bytedance.android.livesdk.ktvimpl.base.lyricv2.view.ScrollLyricAdapterV2;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.musicreportinfo.KtvComponentMusicReportInfoManager;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvPlayer;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.live.livelink.kmp.api.core.mixer.FrameType;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.impl.base.rtc.CommonStreamMixManager;
import com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.instance.AndroidClient;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusVideoSinkManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioEncodeConfig;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.video.IVideoFrame;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class ALambdaS289S0300000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS289S0300000_15(C0P28 c0p28, C0P28 c0p282, C0P4R c0p4r, Function1<? super C0P20, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = c0p28;
        this.l2 = c0p282;
        this.l0 = c0p4r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS289S0300000_15(Context context, Context context2, KtvMvPlayer ktvMvPlayer, HashMap<Integer, Integer> map) {
        super(0);
        this.$t = map;
        this.l0 = context;
        this.l2 = context2;
        this.l1 = ktvMvPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS289S0300000_15(BaseSecondLevelTabFragment baseSecondLevelTabFragment, BaseSecondLevelTabFragment baseSecondLevelTabFragment2, C270860Acj c270860Acj, Function3<? super List<MusicPanel>, ? super List<Object>, ? super C270860Acj, Unit> function3) {
        super(0);
        this.$t = function3;
        this.l1 = baseSecondLevelTabFragment;
        this.l2 = baseSecondLevelTabFragment2;
        this.l0 = c270860Acj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(LynxEffectJsbController lynxEffectJsbController, JsonObject jsonObject, C0QGL c0qgl, int i) {
        super(0);
        this.$t = i;
        this.l2 = lynxEffectJsbController;
        this.l1 = jsonObject;
        this.l0 = c0qgl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS289S0300000_15(CommonDynamicIslandLayoutManager commonDynamicIslandLayoutManager, CommonDynamicIslandLayoutManager commonDynamicIslandLayoutManager2, KVData kVData, Ref.ObjectRef<Function0<Unit>> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l2 = commonDynamicIslandLayoutManager;
        this.l1 = commonDynamicIslandLayoutManager2;
        this.l0 = kVData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS289S0300000_15(FocusAndExposureManager focusAndExposureManager, FocusAndExposureManager focusAndExposureManager2, View view, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = focusAndExposureManager;
        this.l1 = focusAndExposureManager2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(BusinessListSecondLevelTabFragment businessListSecondLevelTabFragment, C270860Acj c270860Acj, InterfaceC271390Ada interfaceC271390Ada, int i) {
        super(0);
        this.$t = i;
        this.l2 = businessListSecondLevelTabFragment;
        this.l1 = c270860Acj;
        this.l0 = interfaceC271390Ada;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(MusicListSecondLevelTabFragment musicListSecondLevelTabFragment, C270860Acj c270860Acj, InterfaceC271390Ada interfaceC271390Ada, int i) {
        super(0);
        this.$t = i;
        this.l2 = musicListSecondLevelTabFragment;
        this.l1 = c270860Acj;
        this.l0 = interfaceC271390Ada;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(ScrollLyricService scrollLyricService, ScrollLyricConfigV2 scrollLyricConfigV2, C653050Pci c653050Pci, int i) {
        super(0);
        this.$t = i;
        this.l2 = scrollLyricService;
        this.l0 = scrollLyricConfigV2;
        this.l1 = c653050Pci;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(KtvComponentUIWidget ktvComponentUIWidget, C0PVV c0pvv, KtvMusic ktvMusic, int i) {
        super(0);
        this.$t = i;
        this.l2 = ktvComponentUIWidget;
        this.l0 = c0pvv;
        this.l1 = ktvMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS289S0300000_15(KtvComponentUIWidget ktvComponentUIWidget, KtvComponentUIWidget ktvComponentUIWidget2, Function0<Unit> function0, MusicPanel musicPanel) {
        super(0);
        this.$t = musicPanel;
        this.l2 = ktvComponentUIWidget;
        this.l1 = ktvComponentUIWidget2;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(CommonStreamMixManager commonStreamMixManager, FrameType frameType, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = commonStreamMixManager;
        this.l1 = frameType;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(AndroidClient androidClient, C641890Ozo c641890Ozo, VideoSuperResolutionMode videoSuperResolutionMode, int i) {
        super(0);
        this.$t = i;
        this.l2 = androidClient;
        this.l1 = c641890Ozo;
        this.l0 = videoSuperResolutionMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(ChorusManager chorusManager, RemoteStreamKey remoteStreamKey, AudioAlignmentMode audioAlignmentMode, int i) {
        super(0);
        this.$t = i;
        this.l2 = chorusManager;
        this.l1 = remoteStreamKey;
        this.l0 = audioAlignmentMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS289S0300000_15(ChorusManager chorusManager, ChorusManager chorusManager2, Ref.ObjectRef<StreamIndex> objectRef, AudioEncodeConfig audioEncodeConfig) {
        super(0);
        this.$t = audioEncodeConfig;
        this.l2 = chorusManager;
        this.l1 = chorusManager2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(ChorusManager chorusManager, byte[] bArr, StreamSycnInfoConfig streamSycnInfoConfig, int i) {
        super(0);
        this.$t = i;
        this.l2 = chorusManager;
        this.l1 = bArr;
        this.l0 = streamSycnInfoConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(StreamIndex streamIndex, CommonAudioManager commonAudioManager, AudioEncodeConfig audioEncodeConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = streamIndex;
        this.l2 = commonAudioManager;
        this.l0 = audioEncodeConfig;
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
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(((FocusAndExposureManager) aLambdaS289S0300000_15.l2).LIZ, (View) aLambdaS289S0300000_15.l1);
        ((Function0) aLambdaS289S0300000_15.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        BusinessListSecondLevelTabFragment businessListSecondLevelTabFragment = (BusinessListSecondLevelTabFragment) aLambdaS289S0300000_15.l2;
        final Map<String, Boolean> map = businessListSecondLevelTabFragment.lastExposureItemMap;
        final C270860Acj c270860Acj = (C270860Acj) aLambdaS289S0300000_15.l1;
        final InterfaceC271390Ada interfaceC271390Ada = (InterfaceC271390Ada) aLambdaS289S0300000_15.l0;
        final InterfaceC655010Pfs interfaceC655010Pfs = businessListSecondLevelTabFragment.baseOrderSongViewModel;
        return new InterfaceC655430PgY(map, c270860Acj, interfaceC271390Ada, interfaceC655010Pfs) { // from class: X.0AcM
            public final Map<String, Boolean> LIZ;
            public final C270860Acj LIZIZ;
            public final InterfaceC271390Ada LIZJ;
            public final InterfaceC655010Pfs LIZLLL;

            @Override // X.InterfaceC655430PgY
            public final void LJI(int i, boolean z) {
                boolean z2;
                String str;
                WantSingSongListItem wantSingSongListItem;
                KtvMusic song;
                String string;
                String str2;
                C270770Aca c270770AcaFC;
                String idString;
                C270860Acj c270860AcjTj;
                Pair<Integer, UpdateTabType> pairGX;
                InterfaceC271390Ada interfaceC271390Ada2 = this.LIZJ;
                if (interfaceC271390Ada2 != null && (pairGX = interfaceC271390Ada2.GX()) != null && pairGX.getFirst().intValue() == this.LIZIZ.LJIIIIZZ) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                InterfaceC271390Ada interfaceC271390Ada3 = this.LIZJ;
                MusicPanel musicPanel = null;
                if (interfaceC271390Ada3 != null && (c270860AcjTj = interfaceC271390Ada3.Tj(this.LIZIZ.LJIIIIZZ)) != null) {
                    str = c270860AcjTj.LIZ;
                } else {
                    str = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(str, this.LIZIZ.LIZ);
                if (z2 && zAreEqual && i >= 0 && i < this.LIZIZ.LJI.size()) {
                    Object obj = this.LIZIZ.LJI.get(i);
                    if (obj instanceof KtvSongWaitingUser) {
                        KtvSongWaitingUser ktvSongWaitingUser = (KtvSongWaitingUser) obj;
                        IBaseUser user = ktvSongWaitingUser.getUser();
                        if (user != null && (idString = user.getIdString()) != null && !this.LIZ.containsKey(idString)) {
                            this.LIZ.put(idString, Boolean.TRUE);
                            String songName = ktvSongWaitingUser.getFirstMusicTile();
                            int musicCount = (int) ktvSongWaitingUser.getMusicCount();
                            String songId = ktvSongWaitingUser.getFirstMusicSongId();
                            C270860Acj c270860Acj2 = this.LIZIZ;
                            String str3 = c270860Acj2.LIZIZ;
                            String strLIZIZ = C271340AdV.LIZIZ(C271340AdV.LIZ(c270860Acj2.LJIIIIZZ));
                            Intrinsics.checkNotNullParameter(songName, "songName");
                            Intrinsics.checkNotNullParameter(songId, "songId");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            C271180AdF.LJIIIZ(linkedHashMap);
                            C271180AdF.LJIILL(linkedHashMap);
                            C271180AdF.LJIIL(linkedHashMap);
                            C271180AdF.LJIIJJI(linkedHashMap);
                            C271180AdF.LJIIJ(linkedHashMap);
                            linkedHashMap.put("applicant_id", idString);
                            linkedHashMap.put("song_name", songName);
                            linkedHashMap.put("song_id", songId);
                            linkedHashMap.put("applicant_song_cnt", String.valueOf(musicCount));
                            C269520AaZ.LIZIZ(linkedHashMap);
                            if (strLIZIZ.length() > 0) {
                                linkedHashMap.put("main_tab", strLIZIZ);
                            }
                            if (str3 != null && str3.length() > 0) {
                                linkedHashMap.put("sub_tab", str3);
                            }
                            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_apply_msg_show", linkedHashMap, IRoom.class);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("position == ");
                            sb.append(i);
                            sb.append(" ;; orderUserId == ");
                            sb.append(idString);
                            sb.append(" ;; secondLevelTabData.name == ");
                            sb.append(this.LIZIZ.LIZ);
                            C270760AcZ.LJIIIZ("BusinessListItemExposureListener", StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    if (!(obj instanceof WantSingSongListItem) || (song = (wantSingSongListItem = (WantSingSongListItem) obj).getSong()) == null || (string = Long.valueOf(song.LJIILIIL()).toString()) == null || this.LIZ.containsKey(string)) {
                        return;
                    }
                    this.LIZ.put(string, Boolean.TRUE);
                    KtvMusic song2 = wantSingSongListItem.getSong();
                    if (song2 != null) {
                        musicPanel = new MusicPanel(song2, 0, "mine_want_sing", false, null, null, null, 536870902);
                    }
                    String str4 = this.LIZIZ.LIZIZ;
                    InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZLLL;
                    if (interfaceC655010Pfs2 == null || (c270770AcaFC = interfaceC655010Pfs2.FC()) == null || (str2 = c270770AcaFC.LIZ) == null) {
                        str2 = "";
                    }
                    C651350PZy.LIZJ(musicPanel, str4, str2, C271340AdV.LIZIZ(C271340AdV.LIZ(this.LIZIZ.LJIIIIZZ)));
                    C270760AcZ.LJIIIZ("BusinessListItemExposureListener", "position == " + i + " ;; songId == " + string + " ;; secondLevelTabData.name == " + this.LIZIZ.LIZ);
                }
            }

            {
                Intrinsics.checkNotNullParameter(map, "lastExposureItemMap");
                Intrinsics.checkNotNullParameter(c270860Acj, "secondLevelTabData");
                this.LIZ = map;
                this.LIZIZ = c270860Acj;
                this.LIZJ = interfaceC271390Ada;
                this.LIZLLL = interfaceC655010Pfs;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        MusicListSecondLevelTabFragment musicListSecondLevelTabFragment = (MusicListSecondLevelTabFragment) aLambdaS289S0300000_15.l2;
        final Map<Long, Boolean> map = musicListSecondLevelTabFragment.lastExposureItemMap;
        final C270860Acj c270860Acj = (C270860Acj) aLambdaS289S0300000_15.l1;
        final InterfaceC271390Ada interfaceC271390Ada = (InterfaceC271390Ada) aLambdaS289S0300000_15.l0;
        final InterfaceC655010Pfs interfaceC655010Pfs = musicListSecondLevelTabFragment.baseOrderSongViewModel;
        return new InterfaceC655430PgY(map, c270860Acj, interfaceC271390Ada, interfaceC655010Pfs) { // from class: X.0AcO
            public final Map<Long, Boolean> LIZ;
            public final C270860Acj LIZIZ;
            public final InterfaceC271390Ada LIZJ;
            public final InterfaceC655010Pfs LIZLLL;

            @Override // X.InterfaceC655430PgY
            public final void LJI(int i, boolean z) {
                boolean z2;
                String str;
                C270770Aca c270770AcaFC;
                String str2;
                C270770Aca c270770AcaFC2;
                String str3;
                C270860Acj c270860AcjTj;
                Pair<Integer, UpdateTabType> pairGX;
                InterfaceC271390Ada interfaceC271390Ada2 = this.LIZJ;
                if (interfaceC271390Ada2 != null && (pairGX = interfaceC271390Ada2.GX()) != null && pairGX.getFirst().intValue() == this.LIZIZ.LJIIIIZZ) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                InterfaceC271390Ada interfaceC271390Ada3 = this.LIZJ;
                if (interfaceC271390Ada3 != null && (c270860AcjTj = interfaceC271390Ada3.Tj(this.LIZIZ.LJIIIIZZ)) != null) {
                    str = c270860AcjTj.LIZ;
                } else {
                    str = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(str, this.LIZIZ.LIZ);
                if (z2 && zAreEqual && i >= 0 && i < this.LIZIZ.LJFF.size()) {
                    MusicPanel musicPanel = this.LIZIZ.LJFF.get(i);
                    String str4 = "";
                    if (Intrinsics.areEqual(this.LIZIZ.LIZ, "sung")) {
                        long j = i;
                        if (!this.LIZ.containsKey(Long.valueOf(j))) {
                            this.LIZ.put(Long.valueOf(j), Boolean.TRUE);
                            String strLIZLLL = KSongOrderSongUtilKt.LIZLLL(musicPanel);
                            InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZLLL;
                            if (interfaceC655010Pfs2 != null && (c270770AcaFC2 = interfaceC655010Pfs2.FC()) != null && (str3 = c270770AcaFC2.LIZ) != null) {
                                str4 = str3;
                            }
                            C651350PZy.LIZJ(musicPanel, strLIZLLL, str4, C271340AdV.LIZIZ(C271340AdV.LIZ(this.LIZIZ.LJIIIIZZ)));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("position == ");
                            sb.append(i);
                            sb.append(" ;; id == ");
                            sb.append(musicPanel.getMusic().LJIILIIL());
                            sb.append(" ;; secondLevelTabData.name == ");
                            sb.append(this.LIZIZ.LIZ);
                            C270760AcZ.LJIIIZ("MusicListItemExposureListener", StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    if (this.LIZ.containsKey(Long.valueOf(musicPanel.getMusic().LJIILIIL()))) {
                        return;
                    }
                    this.LIZ.put(Long.valueOf(musicPanel.getMusic().LJIILIIL()), Boolean.TRUE);
                    String strLIZLLL2 = KSongOrderSongUtilKt.LIZLLL(musicPanel);
                    InterfaceC655010Pfs interfaceC655010Pfs3 = this.LIZLLL;
                    if (interfaceC655010Pfs3 != null && (c270770AcaFC = interfaceC655010Pfs3.FC()) != null && (str2 = c270770AcaFC.LIZ) != null) {
                        str4 = str2;
                    }
                    C651350PZy.LIZJ(musicPanel, strLIZLLL2, str4, C271340AdV.LIZIZ(C271340AdV.LIZ(this.LIZIZ.LJIIIIZZ)));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("position == ");
                    sb2.append(i);
                    sb2.append(" ;; id == ");
                    sb2.append(musicPanel.getMusic().LJIILIIL());
                    sb2.append(" ;; secondLevelTabData.name == ");
                    sb2.append(this.LIZIZ.LIZ);
                    C270760AcZ.LJIIIZ("MusicListItemExposureListener", StringBuilderCache.release(sb2));
                }
            }

            {
                Intrinsics.checkNotNullParameter(map, "lastExposureItemMap");
                Intrinsics.checkNotNullParameter(c270860Acj, "secondLevelTabData");
                this.LIZ = map;
                this.LIZIZ = c270860Acj;
                this.LIZJ = interfaceC271390Ada;
                this.LIZLLL = interfaceC655010Pfs;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        return new ScrollLyricAdapterV2((Context) aLambdaS289S0300000_15.l0, (ScrollLyricConfigV2) aLambdaS289S0300000_15.l1, (C653050Pci) aLambdaS289S0300000_15.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        return new C656710Pic(((ScrollLyricService) aLambdaS289S0300000_15.l2).LJII, (ScrollLyricConfigV2) aLambdaS289S0300000_15.l0, (C653050Pci) aLambdaS289S0300000_15.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF((ChorusManager) aLambdaS289S0300000_15.l2);
        if (interfaceC642410P1oLJFF != null) {
            interfaceC642410P1oLJFF.LJLIIL((byte[]) aLambdaS289S0300000_15.l1, (StreamSycnInfoConfig) aLambdaS289S0300000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF((ChorusManager) aLambdaS289S0300000_15.l2);
        if (interfaceC642410P1oLJFF != null) {
            interfaceC642410P1oLJFF.LIZIZ((RemoteStreamKey) aLambdaS289S0300000_15.l1, (AudioAlignmentMode) aLambdaS289S0300000_15.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF((ChorusManager) aLambdaS289S0300000_15.l2);
        if (interfaceC642410P1oLJFF != null) {
            interfaceC642410P1oLJFF.LJJLJ((StreamIndex) ((Ref.ObjectRef) aLambdaS289S0300000_15.l1).element, (AudioEncodeConfig) aLambdaS289S0300000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        ((BaseSecondLevelTabFragment) aLambdaS289S0300000_15.l1).setDataAndNotify((C270860Acj) aLambdaS289S0300000_15.l2, (Function3) aLambdaS289S0300000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        C0PLW liveByteCastSinkService;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LLJZ("douyin_camera", null, false);
        }
        ((InterfaceC647480PLb) aLambdaS289S0300000_15.l1).LLLFZ((FragmentManager) aLambdaS289S0300000_15.l0, "take_page", "douyin_camera");
        ((LiveProByteSinkManager) aLambdaS289S0300000_15.l2).LIZJ("click", "reconnect");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        C0PLW liveByteCastSinkService;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LLJZ("douyin_camera", null, false);
        }
        ((InterfaceC647480PLb) aLambdaS289S0300000_15.l1).LLLFZ((FragmentManager) aLambdaS289S0300000_15.l0, "broadcast_page", "douyin_camera");
        ((LiveProByteSinkManager) aLambdaS289S0300000_15.l2).LIZJ("click", "reconnect");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS289S0300000_15 aLambdaS289S0300000_15) throws JSONException {
        KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) aLambdaS289S0300000_15.l2;
        ktvComponentUIWidget.g = true;
        ktvComponentUIWidget.Vh();
        ((KtvComponentUIWidget) aLambdaS289S0300000_15.l2).Rh(((C0PVV) aLambdaS289S0300000_15.l0).LIZ);
        KtvComponentMusicReportInfoManager.LJFF(((KtvComponentUIWidget) aLambdaS289S0300000_15.l2).V, (KtvMusic) aLambdaS289S0300000_15.l1, PageSessionHandleDelay.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) aLambdaS289S0300000_15.l2;
        ktvComponentUIWidget.g = true;
        ktvComponentUIWidget.Vh();
        Function0 function0 = (Function0) aLambdaS289S0300000_15.l1;
        if (function0 != null) {
            function0.invoke();
        }
        KtvComponentMusicReportInfoManager.LJFF(((KtvComponentUIWidget) aLambdaS289S0300000_15.l2).V, ((MusicPanel) aLambdaS289S0300000_15.l0).getMusic(), 5000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        C0PLW liveByteCastSinkService;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LLJZ("douyin_screencast", null, false);
        }
        ((InterfaceC647480PLb) aLambdaS289S0300000_15.l1).LLLFZ((FragmentManager) aLambdaS289S0300000_15.l0, "take_page", "douyin_screencast");
        ((LiveProGameByteSinkManager) aLambdaS289S0300000_15.l2).LIZJ("click", "reconnect");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioAlignmentProperty remoteStreamKey ");
        sb.append(((RemoteStreamKey) aLambdaS289S0300000_15.l1).userId);
        C0P9S.LIZJ("CommonAudioManager", StringBuilderCache.release(sb));
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = ((CommonAudioManager) aLambdaS289S0300000_15.l2).LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            interfaceC642410P1oLIZ.LIZIZ((RemoteStreamKey) aLambdaS289S0300000_15.l1, (AudioAlignmentMode) aLambdaS289S0300000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioEncodeConfig streamIndex ");
        sb.append((StreamIndex) aLambdaS289S0300000_15.l1);
        C0P9S.LIZJ("CommonAudioManager", StringBuilderCache.release(sb));
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = ((CommonAudioManager) aLambdaS289S0300000_15.l2).LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            interfaceC642410P1oLIZ.LJJLJ((StreamIndex) aLambdaS289S0300000_15.l1, (AudioEncodeConfig) aLambdaS289S0300000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        C0P1O c0p1oLJFF;
        StreamIndex streamIndex;
        C0P1Y c0p1yLJIJJ = ((AndroidClient) aLambdaS289S0300000_15.l2).LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p1oLJFF = c0p1yLJIJJ.LJFF()) != null) {
            C641890Ozo c641890Ozo = (C641890Ozo) aLambdaS289S0300000_15.l1;
            String str = c641890Ozo.LIZ;
            String str2 = c641890Ozo.LIZIZ;
            if (c641890Ozo.LIZJ == Client.RTCStreamIndex.STREAM_INDEX_MAIN) {
                streamIndex = StreamIndex.STREAM_INDEX_MAIN;
            } else {
                streamIndex = StreamIndex.STREAM_INDEX_SCREEN;
            }
            c0p1oLJFF.LJIILJJIL(new RemoteStreamKey(str, str2, streamIndex), (VideoSuperResolutionMode) aLambdaS289S0300000_15.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        C0PLW liveByteCastSinkService;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LLJZ("douyin_screencast", null, false);
        }
        ((InterfaceC647480PLb) aLambdaS289S0300000_15.l1).LLLFZ((FragmentManager) aLambdaS289S0300000_15.l0, "broadcast_page", "douyin_screencast");
        ((LiveProGameByteSinkManager) aLambdaS289S0300000_15.l2).LIZJ("click", "reconnect");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        C0PLW liveByteCastSinkService;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LLJZ("douyin_screencast", null, false);
        }
        ((InterfaceC647480PLb) aLambdaS289S0300000_15.l1).LLLFZ((FragmentManager) aLambdaS289S0300000_15.l0, "take_page", "douyin_screencast");
        ((LiveProMultiDeviceStatusWidget) aLambdaS289S0300000_15.l2).getClass();
        LiveProMultiDeviceStatusWidget.Ig("click", "reconnect");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        C0PLW liveByteCastSinkService;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LLJZ("douyin_screencast", null, false);
        }
        ((InterfaceC647480PLb) aLambdaS289S0300000_15.l1).LLLFZ((FragmentManager) aLambdaS289S0300000_15.l0, "take_page", "douyin_screencast");
        ((LiveProMultiDeviceStatusWidget) aLambdaS289S0300000_15.l2).getClass();
        LiveProMultiDeviceStatusWidget.Ig("click", "reconnect");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        try {
            ((LynxEffectJsbController) aLambdaS289S0300000_15.l2).LIZIZ((JsonObject) aLambdaS289S0300000_15.l1, (C0QGL) aLambdaS289S0300000_15.l0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.ani1.uni19.ef.LynxEffectJsbController$sendEffectMessage$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((C0QGL) aLambdaS289S0300000_15.l0).LIZ(SendInteractEffectEventResultModel.Code.Failed, "", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        try {
            LynxEffectJsbController.LIZLLL((JsonObject) aLambdaS289S0300000_15.l1, (C671580QFt) ((LynxEffectJsbController) aLambdaS289S0300000_15.l2).LIZ, (C0QGL) aLambdaS289S0300000_15.l0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.ani1.uni19.ef.LynxEffectJsbController$setEffectComposer$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((C0QGL) aLambdaS289S0300000_15.l0).LIZ(SendInteractEffectEventResultModel.Code.Failed, "", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        TTVideoEngine tTVideoEngine = new TTVideoEngine((Context) aLambdaS289S0300000_15.l0, 0);
        KtvMvPlayer ktvMvPlayer = (KtvMvPlayer) aLambdaS289S0300000_15.l2;
        HashMap map = (HashMap) aLambdaS289S0300000_15.l1;
        tTVideoEngine.setIntOption(4, 2);
        tTVideoEngine.setIntOption(7, ktvMvPlayer.o ? 1 : 0);
        tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
        tTVideoEngine.setIntOption(21, 1);
        tTVideoEngine.setVideoEngineCallback(ktvMvPlayer.f6778t);
        tTVideoEngine.setVideoInfoListener(ktvMvPlayer.v);
        tTVideoEngine.setIntOption(17, 0);
        tTVideoEngine.setVideoEngineInfoListener(ktvMvPlayer.w);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                tTVideoEngine.setIntOption(((Number) entry.getKey()).intValue(), ((Number) entry.getValue()).intValue());
            }
        }
        return tTVideoEngine;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS289S0300000_15 aLambdaS289S0300000_15) throws JSONException {
        MixStreamType mixStreamTypeLJI;
        C0P1M c0p1mLIZ = ((CommonStreamMixManager) aLambdaS289S0300000_15.l2).LIZ.LIZ();
        if (c0p1mLIZ != null) {
            mixStreamTypeLJI = c0p1mLIZ.LJI();
        } else {
            mixStreamTypeLJI = null;
        }
        if (mixStreamTypeLJI == MixStreamType.SERVER_MIX) {
            try {
                JSONObject jSONObject = ((CommonStreamMixManager) aLambdaS289S0300000_15.l2).LIZJ;
                if (jSONObject != null) {
                    jSONObject.put("dynamicLabel", "TTLive");
                }
                JSONObject jSONObject2 = ((CommonStreamMixManager) aLambdaS289S0300000_15.l2).LIZJ;
                if (jSONObject2 != null) {
                    jSONObject2.put("frameType", ((FrameType) aLambdaS289S0300000_15.l1).ordinal());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.rt.CommonStreamMixManager$updateAuthInfo$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C0P9S.LIZIZ("CommonStreamMixManager", "updateAuthInfo exception " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            ((CommonStreamMixManager) aLambdaS289S0300000_15.l2).getClass();
        }
        ((CommonStreamMixManager) aLambdaS289S0300000_15.l2).LIZJ = (JSONObject) aLambdaS289S0300000_15.l0;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$28(kotlin.jvm.internal.ALambdaS289S0300000_15 r11) {
        /*
            java.lang.Object r7 = r11.l0
            java.lang.String[] r7 = (java.lang.String[]) r7
            java.lang.Object r6 = r11.l1
            com.ss.bytertc.engine.video.IVideoFrame[] r6 = (com.ss.bytertc.engine.video.IVideoFrame[]) r6
            java.lang.Object r8 = r11.l2
            com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusVideoSinkManager r8 = (com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusVideoSinkManager) r8
            int r5 = r7.length
            r4 = 0
            r0 = 0
        Lf:
            if (r4 >= r5) goto L75
            r9 = r7[r4]
            int r11 = r0 + 1
            java.lang.Object r3 = kotlin.collections.ArraysKt.getOrNull(r6, r0)
            com.ss.bytertc.engine.video.IVideoFrame r3 = (com.ss.bytertc.engine.video.IVideoFrame) r3
            if (r3 == 0) goto L6f
            java.util.List<java.lang.String> r0 = r8.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.contains(r9)
            if (r0 == 0) goto L6c
            java.util.Map<java.lang.String, com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread> r10 = r8.LIZLLL
            java.util.LinkedHashMap r10 = (java.util.LinkedHashMap) r10
            java.lang.Object r1 = r10.get(r9)
            if (r1 != 0) goto L5d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ConsumerVideoDispatcher_"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.bytedance.live.livelink.kmp.impl.extend.ExtendContext r0 = r8.LIZJ()
            X.0P3F r1 = r0.LIZIZ
            r0 = 0
            if (r1 == 0) goto L73
            com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread r1 = r1.LIZLLL(r2)
            if (r1 == 0) goto L73
            com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2 r0 = r1.LIZ
            com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.start(r0)
        L5a:
            r10.put(r9, r1)
        L5d:
            com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread r1 = (com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread) r1
            if (r1 == 0) goto L6c
            com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusVideoSinkManager$onSyncedVideoFrames$2$1$1 r0 = new com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusVideoSinkManager$onSyncedVideoFrames$2$1$1
            r0.<init>()
            boolean r0 = r1.LIZ(r0)
            if (r0 != 0) goto L6f
        L6c:
            r3.releaseRef()
        L6f:
            int r4 = r4 + 1
            r0 = r11
            goto Lf
        L73:
            r1 = r0
            goto L5a
        L75:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS289S0300000_15.invoke$28(kotlin.jvm.internal.ALambdaS289S0300000_15):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        String str = ((CommonDynamicIslandLayoutManager) aLambdaS289S0300000_15.l2).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("3d兼容-3d动画播放完毕，开始继续消费灵活布局动画，同时清除对3d动画的等待 layoutManager=");
        sb.append((CommonDynamicIslandLayoutManager) aLambdaS289S0300000_15.l2);
        ALogger.i(str, StringBuilderCache.release(sb));
        ((CommonDynamicIslandLayoutManager) aLambdaS289S0300000_15.l2).LJIJJLI((C0Q5V) ((KVData) aLambdaS289S0300000_15.l1).getData());
        RecyclerView recyclerView = ((CommonDynamicIslandLayoutManager) aLambdaS289S0300000_15.l2).e;
        if (recyclerView != null) {
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS289S0300000_15.l0;
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Q33
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0QGB.LJJJI.getClass();
                    C0QGB c0qgbLIZ = C0QGC.LIZ();
                    if (c0qgbLIZ != null) {
                        c0qgbLIZ.h8(objectRef.element);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        String lrcLocalPath;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadSuccess: 主线程: ");
        sb.append(((MusicPanel) aLambdaS289S0300000_15.l0).getMusic().LJIJJ());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PracticeSongViewModel");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(PracticeSongViewModel$preparePracticeResource$3.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        PracticeSongViewModel practiceSongViewModel = (PracticeSongViewModel) aLambdaS289S0300000_15.l2;
        practiceSongViewModel.z = 100;
        Function1<? super Integer, Unit> function1 = practiceSongViewModel.i;
        if (function1 != null) {
            function1.invoke(100);
        }
        C307640Bux.LIZIZ(((PracticeSongViewModel) aLambdaS289S0300000_15.l2).g, AFLambdaS369S0000000_15.get$arr$(110));
        MutableLiveData<Boolean> mutableLiveData = ((PracticeSongViewModel) aLambdaS289S0300000_15.l2).h;
        MusicPanel musicPanel = (MusicPanel) aLambdaS289S0300000_15.l0;
        if (musicPanel == null || (lrcLocalPath = musicPanel.getLrcLocalPath()) == null) {
            lrcLocalPath = "";
        }
        mutableLiveData.setValue(Boolean.valueOf(!TextUtils.isEmpty(lrcLocalPath)));
        ((PracticeSongViewModel) aLambdaS289S0300000_15.l2).Zk1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS289S0300000_15 aLambdaS289S0300000_15) {
        C0P2M c0p2m;
        String str;
        C0P20 c0p20LIZJ;
        Function1 function1;
        C0P28 c0p28 = (C0P28) aLambdaS289S0300000_15.l1;
        String str2 = c0p28.LIZIZ;
        String str3 = c0p28.LIZ;
        C0P4R c0p4r = (C0P4R) aLambdaS289S0300000_15.l2;
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        C0P2N c0p2nLJI = C642490P1w.LJI(c0p4r);
        if (c0p2nLJI != null) {
            c0p2m = c0p2nLJI.LIZJ;
        } else {
            c0p2m = null;
        }
        if (c0p2m == null || (str = c0p2m.LJ) == null) {
            str = "";
        }
        C642700P2r c642700P2r = new C642700P2r(str2, str3, str);
        C0P4R c0p4r2 = (C0P4R) aLambdaS289S0300000_15.l2;
        Intrinsics.checkNotNullParameter(c0p4r2, "<this>");
        InterfaceC642500P1x interfaceC642500P1x = c0p4r2.LIZJ().LIZLLL;
        if (interfaceC642500P1x != null) {
            String str4 = ((C0P28) aLambdaS289S0300000_15.l1).LIZ;
            String str5 = c642700P2r.LIZ;
            UserInfo userInfo = new UserInfo(c642700P2r.LIZJ, "");
            C0P28 c0p282 = (C0P28) aLambdaS289S0300000_15.l1;
            interfaceC642500P1x.LJIIJ(str4, str5, userInfo, c0p282.LJII, new RTCRoomConfig(c0p282.LIZJ, c0p282.LIZLLL, c0p282.LJ, c0p282.LJFF, c0p282.LJI));
        }
        InterfaceC642710P2s interfaceC642710P2s = ((C0P4R) aLambdaS289S0300000_15.l2).LIZJ().LJ;
        if (interfaceC642710P2s != null && (c0p20LIZJ = interfaceC642710P2s.LIZJ(((C0P28) aLambdaS289S0300000_15.l1).LIZ)) != null && (function1 = (Function1) aLambdaS289S0300000_15.l0) != null) {
            function1.invoke(c0p20LIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS289S0300000_15 aLambdaS289S0300000_15) throws JSONException {
        C0PYP c0pyp;
        int i;
        int i2;
        C0PYP c0pyp2;
        Long lValueOf;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        C0PYK c0pyk = (C0PYK) aLambdaS289S0300000_15.l1;
        if (c0pyk instanceof C0PYL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ParseSucceed, id:");
            sb.append(((C0PYK) aLambdaS289S0300000_15.l1).LIZ);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C269880Ab9.LIZIZ());
            sb2.append("-lyric-");
            sb2.append("mv_lyric");
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(", invoke class :");
            sb3.append(KtvMvLyricPresenter.class.getSimpleName());
            ALogger.i(strRelease2, StringBuilderCache.release(sb3));
            C0PYQ.LIZ(new ALambdaS899S0100000_15((C0PYK) aLambdaS289S0300000_15.l1, 471));
            ((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).a.getDisplayConfig().LJIILIIL = ((C0PYL) ((C0PYK) aLambdaS289S0300000_15.l1)).LIZJ;
            if (KtvSettingHelper.LJIJ()) {
                KtvMvLyricPresenter ktvMvLyricPresenter = (KtvMvLyricPresenter) aLambdaS289S0300000_15.l2;
                ktvMvLyricPresenter.a.updateCurrentState(ktvMvLyricPresenter.q);
            }
            C0PYO c0pyo = ((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).a;
            C0PYL c0pyl = (C0PYL) ((C0PYK) aLambdaS289S0300000_15.l1);
            c0pyo.addLyrics(c0pyl.LIZIZ, c0pyl.LIZLLL);
            Integer numValueOf = null;
            if (KtvSettingHelper.LJIJ() && ((C0PWA) aLambdaS289S0300000_15.l0) != null && ((c0pyp2 = ((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).b) == null || !c0pyp2.currentUserIsSinger())) {
                C0PVZ c0pvz = ((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).q;
                if (c0pvz != null && (musicPanelLIZIZ = c0pvz.LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null) {
                    lValueOf = Long.valueOf(music.LJIIJJI());
                } else {
                    lValueOf = null;
                }
                long j = ((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).d;
                if (j != -1 && lValueOf != null && j <= lValueOf.longValue() * 1000) {
                    KtvMvLyricPresenter ktvMvLyricPresenter2 = (KtvMvLyricPresenter) aLambdaS289S0300000_15.l2;
                    ktvMvLyricPresenter2.a.renderLyricsByPlayTime(ktvMvLyricPresenter2.d);
                }
            }
            KtvMvLyricPresenter ktvMvLyricPresenter3 = (KtvMvLyricPresenter) aLambdaS289S0300000_15.l2;
            ktvMvLyricPresenter3.p = new C0PYN(new ALambdaS899S0100000_15(ktvMvLyricPresenter3, 472));
            C0PYN c0pyn = ((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).p;
            if (c0pyn != null) {
                List<C652880PcR> lyricsLineInfoList = ((C0PYL) ((C0PYK) aLambdaS289S0300000_15.l1)).LIZIZ;
                Intrinsics.checkNotNullParameter(lyricsLineInfoList, "lyricsLineInfoList");
                c0pyn.LIZIZ = lyricsLineInfoList;
                C652880PcR c652880PcR = (C652880PcR) KtvUtilsKt.LJJIJLIJ(0, lyricsLineInfoList);
                if (c652880PcR != null) {
                    i = c652880PcR.LIZIZ;
                } else {
                    i = 0;
                }
                Long lValueOf2 = Long.valueOf(i - c0pyn.LJ);
                if (lValueOf2.longValue() > 0) {
                    numValueOf = Integer.valueOf((int) lValueOf2.longValue());
                }
                c0pyn.LIZJ = numValueOf;
                for (C652880PcR c652880PcR2 : lyricsLineInfoList) {
                    if (c652880PcR2.LJIIIZ && (i2 = c652880PcR2.LIZIZ) > 0) {
                        Integer numValueOf2 = Integer.valueOf((int) (i2 - c0pyn.LJ));
                        if (numValueOf2.intValue() > 0) {
                            c0pyn.LJI.add(Integer.valueOf(numValueOf2.intValue()));
                        }
                    }
                }
                if (c0pyn.LJI.isEmpty() && numValueOf == null) {
                    c0pyn.LIZ.invoke(-1);
                }
            }
            if (!((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).a.getCurrentLyrics().isEmpty()) {
                ((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).g = true;
            }
            C0PYP c0pyp3 = ((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).b;
            if ((c0pyp3 == null || !c0pyp3.currentUserIsSinger()) && (c0pyp = ((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).b) != null && c0pyp.LJ() != null) {
                ((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).LIZLLL(3);
            }
            C0PYP c0pyp4 = ((KtvMvLyricPresenter) aLambdaS289S0300000_15.l2).b;
            if (c0pyp4 != null && c0pyp4.currentUserIsSinger()) {
                C0PYK c0pyk2 = (C0PYK) aLambdaS289S0300000_15.l1;
                long j2 = c0pyk2.LIZ;
                C0PYL c0pyl2 = (C0PYL) c0pyk2;
                C0PQD.LJFF(c0pyl2.LIZJ, c0pyl2.LIZIZ.size(), j2);
            }
        } else if (c0pyk instanceof C0PYH) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(C269880Ab9.LIZIZ());
            sb4.append("-lyric-");
            sb4.append("mv_lyric");
            String strRelease3 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("onStageAttach ParseFailed");
            sb5.append(", invoke class :");
            sb5.append(KtvMvLyricPresenter.class.getSimpleName());
            ALogger.i(strRelease3, StringBuilderCache.release(sb5));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(String[] strArr, IVideoFrame[] iVideoFrameArr, ChorusVideoSinkManager chorusVideoSinkManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = strArr;
        this.l1 = iVideoFrameArr;
        this.l2 = chorusVideoSinkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(Context context, ScrollLyricConfigV2 scrollLyricConfigV2, C653050Pci c653050Pci, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = scrollLyricConfigV2;
        this.l2 = c653050Pci;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(InterfaceC647480PLb interfaceC647480PLb, FragmentManager fragmentManager, LiveProMultiDeviceStatusWidget liveProMultiDeviceStatusWidget, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC647480PLb;
        this.l0 = fragmentManager;
        this.l2 = liveProMultiDeviceStatusWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(PracticeSongViewModel$preparePracticeResource$3 practiceSongViewModel$preparePracticeResource$3, MusicPanel musicPanel, PracticeSongViewModel practiceSongViewModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = practiceSongViewModel$preparePracticeResource$3;
        this.l0 = musicPanel;
        this.l2 = practiceSongViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(InterfaceC647480PLb interfaceC647480PLb, FragmentManager fragmentManager, LiveProGameByteSinkManager liveProGameByteSinkManager, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC647480PLb;
        this.l0 = fragmentManager;
        this.l2 = liveProGameByteSinkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(InterfaceC647480PLb interfaceC647480PLb, FragmentManager fragmentManager, LiveProByteSinkManager liveProByteSinkManager, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC647480PLb;
        this.l0 = fragmentManager;
        this.l2 = liveProByteSinkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(C0PYK c0pyk, KtvMvLyricPresenter ktvMvLyricPresenter, C0PWA c0pwa, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0pyk;
        this.l2 = ktvMvLyricPresenter;
        this.l0 = c0pwa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS289S0300000_15(RemoteStreamKey remoteStreamKey, CommonAudioManager commonAudioManager, AudioAlignmentMode audioAlignmentMode, int i) {
        super(0);
        this.$t = i;
        this.l1 = remoteStreamKey;
        this.l2 = commonAudioManager;
        this.l0 = audioAlignmentMode;
    }
}
