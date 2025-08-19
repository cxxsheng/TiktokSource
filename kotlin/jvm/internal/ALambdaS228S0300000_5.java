package kotlin.jvm.internal;

import X.C0A68;
import X.C0B9E;
import X.C0PWP;
import X.C12M5;
import X.C2478009gd;
import X.C2479009gn;
import X.C2518909nE;
import X.C268820AYr;
import X.C268840AYt;
import X.C269520AaZ;
import X.C269660Aan;
import X.C270210Abg;
import X.C270760AcZ;
import X.C270770Aca;
import X.C270860Acj;
import X.C271040Ad1;
import X.C271120Ad9;
import X.C271160AdD;
import X.C274780Aj3;
import X.C298690BgW;
import X.C309360Bxj;
import X.C648850PQi;
import X.C652010Pb2;
import X.C941030aUE;
import X.InterfaceC1591810rPs;
import X.InterfaceC271070Ad4;
import X.InterfaceC271390Ada;
import X.InterfaceC649050PRc;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.model.api.PromptsResult;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.chatroom.model.FastMatchData;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.PersonalSongInfo;
import com.bytedance.android.livesdk.schema.FastMatchRoomActionHandler;
import com.bytedance.android.livesdk.wgamex.gameinvite.WGameInviteControlWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes51.dex */
public class ALambdaS228S0300000_5 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS228S0300000_5(List list, List<MusicPanel> list2, C270860Acj c270860Acj, BaseOrderSongViewModel baseOrderSongViewModel) {
        super(1);
        this.$t = baseOrderSongViewModel;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = c270860Acj;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS228S0300000_5 aLambdaS228S0300000_5, Object obj) {
        IMiddlewareHostSocial iMiddlewareHostSocial = (IMiddlewareHostSocial) ServiceManager.getService(IMiddlewareHostSocial.class);
        if (iMiddlewareHostSocial != null) {
            iMiddlewareHostSocial.inviteFriendByIM(((BaseMultiLinkWindowManager) aLambdaS228S0300000_5.l2).a, (IBaseUser) aLambdaS228S0300000_5.l1, new ALambdaS889S0100000_5((IRoom) aLambdaS228S0300000_5.l0, 46));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS228S0300000_5 aLambdaS228S0300000_5, Object obj) {
        Map<String, C271120Ad9> map;
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvComponentOrderSongViewModel) aLambdaS228S0300000_5.l2).ul1((KtvMusic) aLambdaS228S0300000_5.l0);
        C298690BgW.f.getClass();
        C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
        if (c298690BgWLIZ != null && (map = c298690BgWLIZ.c) != null) {
            map.remove(String.valueOf(((MusicPanel) aLambdaS228S0300000_5.l1).getMusic().hashCode()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS228S0300000_5 aLambdaS228S0300000_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0A68.LIZ("MultiChorusViewModel", "leaveMultiChorus success");
        NextLiveData<C269660Aan> nextLiveData = ((MultiChorusViewModel) aLambdaS228S0300000_5.l2).u;
        C269660Aan c269660Aan = new C269660Aan();
        c269660Aan.LIZ = (MusicPanel) aLambdaS228S0300000_5.l0;
        c269660Aan.LIZIZ = false;
        nextLiveData.setValue(c269660Aan);
        ToastUtil.centerToast(R.string.__res_0x7f119e61);
        Function1 function1 = (Function1) aLambdaS228S0300000_5.l1;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS228S0300000_5 aLambdaS228S0300000_5, Object obj) {
        C2478009gd c2478009gd;
        String str;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (c2478009gd = (C2478009gd) c12m5.LIZJ) != null && (str = c2478009gd.c) != null) {
            WGameInviteControlWidget wGameInviteControlWidget = (WGameInviteControlWidget) aLambdaS228S0300000_5.l2;
            C2479009gn c2479009gn = (C2479009gn) aLambdaS228S0300000_5.l1;
            C2518909nE c2518909nE = (C2518909nE) aLambdaS228S0300000_5.l0;
            wGameInviteControlWidget.Kg(c2479009gn, str);
            if (wGameInviteControlWidget.i != 0) {
                wGameInviteControlWidget.Ig().al1(c2518909nE, c2479009gn);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS228S0300000_5 aLambdaS228S0300000_5, Object obj) {
        Integer num = (Integer) obj;
        if (!((C271040Ad1) aLambdaS228S0300000_5.l1).LJFF.isEmpty()) {
            C271040Ad1 c271040Ad1 = (C271040Ad1) aLambdaS228S0300000_5.l1;
            MusicPanel panel = (MusicPanel) aLambdaS228S0300000_5.l2;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            c271040Ad1.getClass();
            Intrinsics.checkNotNullParameter(panel, "panel");
            Iterator<InterfaceC271070Ad4> it = c271040Ad1.LJFF.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().LIZJ(iIntValue, panel);
            }
        } else {
            InterfaceC271070Ad4 interfaceC271070Ad4 = (InterfaceC271070Ad4) aLambdaS228S0300000_5.l0;
            MusicPanel musicPanel = (MusicPanel) aLambdaS228S0300000_5.l2;
            Intrinsics.checkNotNull(num);
            interfaceC271070Ad4.LIZJ(num.intValue(), musicPanel);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS228S0300000_5 aLambdaS228S0300000_5, Object obj) {
        Throwable th = (Throwable) obj;
        int iLIZ = C0B9E.LIZ(th);
        String strLIZIZ = C0B9E.LIZIZ(th);
        Function3 function3 = (Function3) aLambdaS228S0300000_5.l0;
        if (function3 != null) {
            function3.invoke(null, Integer.valueOf(iLIZ), strLIZIZ);
        }
        Function3<? super String, ? super Long, ? super String, Unit> function32 = ((KtvMvModel) aLambdaS228S0300000_5.l2).h;
        if (function32 != null) {
            function32.invoke(null, Long.valueOf(((C268820AYr) aLambdaS228S0300000_5.l1).LIZ), ((C268820AYr) aLambdaS228S0300000_5.l1).LIZJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestMvInfo error ");
        sb.append(th.getMessage());
        C652010Pb2.LJ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestMvInfo error ");
        sb2.append(th.getMessage());
        C652010Pb2.LIZJ(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS228S0300000_5 aLambdaS228S0300000_5, Object obj) {
        FastMatchData fastMatchData;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && (fastMatchData = (FastMatchData) c941030aUE.data) != null && fastMatchData.matchedRoomId > 0) {
            FastMatchRoomActionHandler fastMatchRoomActionHandler = (FastMatchRoomActionHandler) aLambdaS228S0300000_5.l2;
            Context context = (Context) aLambdaS228S0300000_5.l0;
            T t2 = c941030aUE.data;
            fastMatchRoomActionHandler.handleEnterRoom(context, ((FastMatchData) t2).matchedRoomId, (Uri) aLambdaS228S0300000_5.l1, ((FastMatchData) t2).micPosTagInfo);
        } else {
            ToastUtil.systemToast((Context) aLambdaS228S0300000_5.l0, R.string.__res_0x7f11963d);
        }
        Disposable disposable = ((FastMatchRoomActionHandler) aLambdaS228S0300000_5.l2).mDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS228S0300000_5 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS228S0300000_5.invoke$5(kotlin.jvm.internal.ALambdaS228S0300000_5, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS228S0300000_5 aLambdaS228S0300000_5, Object obj) {
        InterfaceC271390Ada interfaceC271390Ada;
        String userType;
        String str;
        boolean zContains;
        String strLIZIZ;
        Object obj2;
        char c;
        PersonalSongInfo personalSongInfoLJJII;
        List<MusicPanel> list;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        DATA data = response.LIZJ;
        List<MusicPanel> list2 = (List) aLambdaS228S0300000_5.l1;
        C270860Acj c270860Acj = (C270860Acj) aLambdaS228S0300000_5.l0;
        BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aLambdaS228S0300000_5.l2;
        PromptsResult promptsResult = (PromptsResult) data;
        String prompt = promptsResult.getPrompt();
        boolean z = true;
        if (prompt != null && prompt.length() > 0) {
            ToastUtil.centerToast(promptsResult.getPrompt());
        }
        for (MusicPanel musicPanel : list2) {
            List<Long> songIdList = promptsResult.getSongIdList();
            if (songIdList != null && songIdList.contains(Long.valueOf(musicPanel.getMusic().LJIILIIL())) == z) {
                if (c270860Acj != null && (list = c270860Acj.LJFF) != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        MusicPanel musicPanel2 = (MusicPanel) it.next();
                        if (musicPanel2.getMusic().LJIILIIL() == musicPanel.getMusic().LJIILIIL()) {
                            musicPanel2.setState(4);
                            break;
                        }
                    }
                }
                musicPanel.setState(4);
                String fromRequestType = musicPanel.getFromRequestType();
                KtvContext.L1.getClass();
                InterfaceC649050PRc value = C0PWP.LJI().tl1().getValue();
                String connectionType = C270760AcZ.LIZIZ((DataCenter) baseOrderSongViewModel.f.getValue());
                long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ == null) {
                    userType = "";
                } else {
                    userType = C270760AcZ.LJII(interfaceC1591810rPsLJIIJ);
                }
                String strLJIJJ = musicPanel.getMusic().LJIJJ();
                if (strLJIJJ == null) {
                    strLJIJJ = "";
                }
                long jLJIILIIL2 = musicPanel.getMusic().LJIILIIL();
                C270770Aca c270770Aca = baseOrderSongViewModel.u;
                String strLIZ = null;
                if (c270770Aca != null) {
                    str = c270770Aca.LIZ;
                } else {
                    str = null;
                }
                String artistId = musicPanel.getArtistIdsString();
                String strLJIIJ = musicPanel.getMusic().LJIIJ();
                if (strLJIIJ == null) {
                    strLJIIJ = "";
                }
                List<String> tags = musicPanel.getMusic().getTags();
                if (tags != null) {
                    zContains = tags.contains("原唱");
                } else {
                    zContains = false;
                }
                if (value != null) {
                    strLIZIZ = value.LIZIZ();
                    strLIZ = value.LIZ();
                } else {
                    strLIZIZ = null;
                }
                Intrinsics.checkNotNullParameter(connectionType, "connectionType");
                Intrinsics.checkNotNullParameter(userType, "userType");
                Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
                Intrinsics.checkNotNullParameter(artistId, "artistId");
                HashMap map = new HashMap();
                map.put("from_request_type", fromRequestType);
                map.put("connection_type", connectionType);
                if (jLJIILIIL > 0) {
                    map.put("ksong_id", String.valueOf(jLJIILIIL));
                }
                KtvLoggerHelper.LJJII(map);
                if (jLJIILIIL2 > 0) {
                    map.put("song_id", String.valueOf(jLJIILIIL2));
                }
                map.put("song_name", strLJIJJ);
                map.put("user_type", userType);
                if (str != null) {
                    map.put("enter_from", str);
                }
                map.put("is_original", ProfileManager.VERSION);
                if (!zContains) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                map.put("is_original_flag", obj2);
                map.put("is_play_all", ProfileManager.VERSION);
                map.put("artist_id", artistId);
                map.put("artist_name", strLJIIJ);
                map.put("live_type", KtvLoggerHelper.LJJIIZI());
                map.put("is_priority_sing", "0");
                KtvLoggerHelper.LJJLIIIJLLLLLLLZ(map);
                if (strLIZIZ != null) {
                    map.put("ksong_element_source", strLIZIZ);
                }
                if (strLIZ != null) {
                    map.put("element_open_method", strLIZ);
                }
                map.put("midi_score", "");
                KtvMusic music = musicPanel.getMusic();
                if (music != null && (personalSongInfoLJJII = music.LJJII()) != null) {
                    double midiScore = personalSongInfoLJJII.getMidiScore();
                    if (midiScore > 0.0d) {
                        map.put("midi_score", String.valueOf(midiScore));
                    }
                }
                KtvLoggerHelper.LJJLIIIJLJLI(musicPanel, map);
                map.put("search_result_id", String.valueOf(jLJIILIIL2));
                C269520AaZ.LIZIZ(map);
                if (!Intrinsics.areEqual(fromRequestType, "recommend") && !Intrinsics.areEqual(fromRequestType, "推荐")) {
                    c = 1;
                } else {
                    c = 1;
                    C270210Abg.LIZ(musicPanel, map, true);
                }
                C648850PQi.LIZIZ(map);
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                Object[] objArr = new Object[2];
                objArr[0] = IRoom.class;
                objArr[c] = new C274780Aj3();
                middlewareLiveLoggerInst.sendLog("anchor_ksong_request_button_click", map, objArr);
                KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
                if (KtvUtilsKt.LJIIL(musicPanel)) {
                    baseOrderSongViewModel.il1(musicPanel);
                }
            }
            z = true;
        }
        if (c270860Acj != null && (interfaceC271390Ada = baseOrderSongViewModel.a) != null) {
            interfaceC271390Ada.QV0(c270860Acj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS228S0300000_5(KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel, KtvMusic ktvMusic, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l2 = ktvComponentOrderSongViewModel;
        this.l0 = ktvMusic;
        this.l1 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS228S0300000_5(BaseMultiLinkWindowManager baseMultiLinkWindowManager, IBaseUser iBaseUser, IRoom iRoom, int i) {
        super(1);
        this.$t = i;
        this.l2 = baseMultiLinkWindowManager;
        this.l1 = iBaseUser;
        this.l0 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS228S0300000_5(KtvMvModel ktvMvModel, KtvMvModel ktvMvModel2, C268820AYr c268820AYr, Function3<? super C268840AYt, ? super Integer, ? super String, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l2 = ktvMvModel;
        this.l1 = ktvMvModel2;
        this.l0 = c268820AYr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS228S0300000_5(WGameInviteControlWidget wGameInviteControlWidget, C2479009gn c2479009gn, C2518909nE c2518909nE, int i) {
        super(1);
        this.$t = i;
        this.l2 = wGameInviteControlWidget;
        this.l1 = c2479009gn;
        this.l0 = c2518909nE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS228S0300000_5(MultiChorusViewModel multiChorusViewModel, MultiChorusViewModel multiChorusViewModel2, Function1<? super C12M5<Object>, Unit> function1, MusicPanel musicPanel) {
        super(1);
        this.$t = musicPanel;
        this.l2 = multiChorusViewModel;
        this.l1 = multiChorusViewModel2;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS228S0300000_5(FastMatchRoomActionHandler fastMatchRoomActionHandler, Context context, Uri uri, int i) {
        super(1);
        this.$t = i;
        this.l2 = fastMatchRoomActionHandler;
        this.l0 = context;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS228S0300000_5(Function3 function3, Function3<? super C268840AYt, ? super Integer, ? super String, Unit> function32, KtvMvModel ktvMvModel, C268820AYr c268820AYr) {
        super(1);
        this.$t = c268820AYr;
        this.l0 = function3;
        this.l2 = function32;
        this.l1 = ktvMvModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS228S0300000_5(C271040Ad1 c271040Ad1, MusicPanel musicPanel, InterfaceC271070Ad4 interfaceC271070Ad4, int i) {
        super(1);
        this.$t = i;
        this.l1 = c271040Ad1;
        this.l2 = musicPanel;
        this.l0 = interfaceC271070Ad4;
    }
}
