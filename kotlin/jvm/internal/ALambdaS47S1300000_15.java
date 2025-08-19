package kotlin.jvm.internal;

import X.C0AZG;
import X.C0CC2;
import X.C0CKT;
import X.C0PQL;
import X.C0PQW;
import X.C12M5;
import X.C2566809ux;
import X.C2567009uz;
import X.C270280Abn;
import X.C270760AcZ;
import X.C309430Bxq;
import X.C314320CDr;
import X.C648820PQf;
import X.C648950PQs;
import X.C662830PsU;
import X.C670680QCh;
import X.C936650aNA;
import X.InterfaceC304590Bq2;
import X.InterfaceC648860PQj;
import X.InterfaceC650530PWu;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.model.api.JoinRealTimeChorusResponse;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.CutMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusViewModel;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS47S1300000_15 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S1300000_15 aLambdaS47S1300000_15, Object obj) throws JSONException {
        if (new SSettingKey<Boolean>() { // from class: X.0OkJ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            C670680QCh c670680QCh = (C670680QCh) aLambdaS47S1300000_15.l3;
            IMessage iMessage = (IMessage) aLambdaS47S1300000_15.l2;
            Intrinsics.checkNotNull(iMessage);
            String messageMethod = ((IMessage) aLambdaS47S1300000_15.l2).getMessageMethod();
            Intrinsics.checkNotNullExpressionValue(messageMethod, "getMessageMethod(...)");
            c670680QCh.LJIIIIZZ(iMessage, messageMethod, (CallContext) aLambdaS47S1300000_15.l1);
        } else {
            C670680QCh c670680QCh2 = (C670680QCh) aLambdaS47S1300000_15.l3;
            IMessage iMessage2 = (IMessage) aLambdaS47S1300000_15.l2;
            Intrinsics.checkNotNull(iMessage2);
            c670680QCh2.LJIIIIZZ(iMessage2, aLambdaS47S1300000_15.s0, (CallContext) aLambdaS47S1300000_15.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS47S1300000_15 aLambdaS47S1300000_15, Object obj) throws JSONException {
        Throwable throwable = (Throwable) obj;
        ((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).w = false;
        Function1 function1 = (Function1) aLambdaS47S1300000_15.l1;
        Intrinsics.checkNotNull(throwable);
        function1.invoke(throwable);
        Long lValueOf = null;
        if (((MusicPanel) aLambdaS47S1300000_15.l2).getMusic().LJJIJ(((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).Zk1())) {
            Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
            C270280Abn.LIZ().LIZLLL(new CutMusicControlNode((MusicPanel) aLambdaS47S1300000_15.l2, false, ModeType.KTV_MODE), null);
        }
        MusicPanel musicPanel = (MusicPanel) aLambdaS47S1300000_15.l2;
        String source = aLambdaS47S1300000_15.s0;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("music_name", musicPanel.getMusic().getTitle());
        jSONObject.put("music_id", musicPanel.getMusic().LJIILIIL());
        InteractiveSongUserInfo topUser = musicPanel.getTopUser();
        if (topUser != null) {
            lValueOf = Long.valueOf(topUser.getId());
        }
        jSONObject.put("order_user_id", String.valueOf(lValueOf));
        C0CKT.LJJII(throwable, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.JoinChorus, "JoinChorusFailed", 0, null, jSONObject, 88);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S1300000_15 aLambdaS47S1300000_15, Object obj) throws JSONException {
        MusicPanel musicPanelCl1;
        String str;
        InterfaceC304590Bq2 interfaceC304590Bq2MuteManager;
        boolean z;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        InterfaceC304590Bq2 interfaceC304590Bq2MuteManager2;
        boolean z2;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2;
        C2567009uz c2567009uz;
        String str2;
        String str3;
        C2567009uz c2567009uz2;
        String str4;
        C2567009uz c2567009uz3;
        C2567009uz c2567009uz4;
        C12M5 c12m5 = (C12M5) obj;
        Function1 function1 = (Function1) aLambdaS47S1300000_15.l2;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        NextLiveData<String> nextLiveData = ((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).g;
        String str5 = ((JoinRealTimeChorusResponse) c12m5.LIZJ).e;
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        nextLiveData.setValue(str5);
        RealTimeChorusViewModel realTimeChorusViewModel = (RealTimeChorusViewModel) aLambdaS47S1300000_15.l3;
        realTimeChorusViewModel.w = false;
        realTimeChorusViewModel.y = true;
        C648950PQs c648950PQsEl1 = realTimeChorusViewModel.el1();
        Long lValueOf = null;
        if (c648950PQsEl1 != null) {
            musicPanelCl1 = c648950PQsEl1.cl1();
        } else {
            musicPanelCl1 = null;
        }
        realTimeChorusViewModel.gl1(musicPanelCl1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinChorus success type ");
        sb.append(((JoinRealTimeChorusResponse) c12m5.LIZJ).b);
        sb.append(" cdnStream ");
        C2566809ux c2566809ux = ((JoinRealTimeChorusResponse) c12m5.LIZJ).f;
        if (c2566809ux != null && (c2567009uz4 = c2566809ux.c) != null) {
            str = c2567009uz4.b;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" token ");
        sb.append(((JoinRealTimeChorusResponse) c12m5.LIZJ).c);
        sb.append(" isEngineOn ");
        sb.append(((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).ll1());
        C0AZG.LIZ("RealTimeChorusViewModel", StringBuilderCache.release(sb));
        int i = ((JoinRealTimeChorusResponse) c12m5.LIZJ).b;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    RealTimeChorusViewModel realTimeChorusViewModel2 = (RealTimeChorusViewModel) aLambdaS47S1300000_15.l3;
                    C648820PQf c648820PQf = new C648820PQf();
                    c648820PQf.LIZ = (MusicPanel) aLambdaS47S1300000_15.l1;
                    c648820PQf.LIZIZ = true;
                    realTimeChorusViewModel2.getClass();
                    realTimeChorusViewModel2.j = c648820PQf;
                    RealTimeChorusViewModel realTimeChorusViewModel3 = (RealTimeChorusViewModel) aLambdaS47S1300000_15.l3;
                    String str7 = ((JoinRealTimeChorusResponse) c12m5.LIZJ).d;
                    if (str7 == null) {
                        str7 = "";
                    }
                    realTimeChorusViewModel3.getClass();
                    if (!C270760AcZ.LJIIIIZZ()) {
                        InterfaceC648860PQj.LLLIIIL.getClass();
                        InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
                        if (interfaceC648860PQjLIZ != null) {
                            interfaceC648860PQjLIZ.LJJZ(str7, "joinChorus");
                        }
                    }
                    InterfaceC648860PQj.LLLIIIL.getClass();
                    InterfaceC648860PQj interfaceC648860PQjLIZ2 = C314320CDr.LIZ();
                    if (interfaceC648860PQjLIZ2 != null) {
                        C2566809ux c2566809ux2 = ((JoinRealTimeChorusResponse) c12m5.LIZJ).f;
                        if (c2566809ux2 == null || (c2567009uz3 = c2566809ux2.c) == null || (str4 = c2567009uz3.b) == null) {
                            str4 = "";
                        }
                        interfaceC648860PQjLIZ2.We(str4);
                    }
                    InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
                    if (interfaceC650530PWuLIZLLL != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setPlayerVolume ");
                        sb2.append(interfaceC650530PWuLIZLLL.LJJL() / interfaceC650530PWuLIZLLL.LJJJJIZL());
                        C0AZG.LIZ("KSongTuningCore", StringBuilderCache.release(sb2));
                        ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
                        if (currentClient != null) {
                            currentClient.setPlayerVolume(interfaceC650530PWuLIZLLL.LJJL() / interfaceC650530PWuLIZLLL.LJJJJIZL());
                        }
                    }
                    C2566809ux c2566809ux3 = ((JoinRealTimeChorusResponse) c12m5.LIZJ).f;
                    if (c2566809ux3 == null || (c2567009uz2 = c2566809ux3.c) == null || (str3 = c2567009uz2.b) == null) {
                        str3 = "";
                    }
                    C0PQL.LJII(str3, "JoinChorus");
                }
            } else if (((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).ll1()) {
                RealTimeChorusViewModel realTimeChorusViewModel4 = (RealTimeChorusViewModel) aLambdaS47S1300000_15.l3;
                C648820PQf c648820PQf2 = new C648820PQf();
                c648820PQf2.LIZ = (MusicPanel) aLambdaS47S1300000_15.l1;
                c648820PQf2.LIZIZ = true;
                realTimeChorusViewModel4.getClass();
                realTimeChorusViewModel4.i = c648820PQf2;
                QmiHandler.removeMessages2(((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).A, 1);
                ((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).A.sendEmptyMessageDelayed(1, 100L);
            } else {
                RealTimeChorusViewModel realTimeChorusViewModel5 = (RealTimeChorusViewModel) aLambdaS47S1300000_15.l3;
                C648820PQf c648820PQf3 = new C648820PQf();
                c648820PQf3.LIZ = (MusicPanel) aLambdaS47S1300000_15.l1;
                c648820PQf3.LIZIZ = true;
                realTimeChorusViewModel5.getClass();
                realTimeChorusViewModel5.j = c648820PQf3;
                RealTimeChorusViewModel realTimeChorusViewModel6 = (RealTimeChorusViewModel) aLambdaS47S1300000_15.l3;
                JoinRealTimeChorusResponse joinRealTimeChorusResponse = (JoinRealTimeChorusResponse) c12m5.LIZJ;
                String str8 = joinRealTimeChorusResponse.d;
                if (str8 == null) {
                    str8 = "";
                }
                String str9 = joinRealTimeChorusResponse.c;
                if (str9 == null) {
                    str9 = "";
                }
                realTimeChorusViewModel6.getClass();
                if (!C270760AcZ.LJIIIIZZ()) {
                    InterfaceC648860PQj.LLLIIIL.getClass();
                    InterfaceC648860PQj interfaceC648860PQjLIZ3 = C314320CDr.LIZ();
                    if (interfaceC648860PQjLIZ3 != null) {
                        interfaceC648860PQjLIZ3.LJJLL(str8, str9, false);
                    }
                }
            }
        } else if (((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).ll1()) {
            RealTimeChorusViewModel realTimeChorusViewModel7 = (RealTimeChorusViewModel) aLambdaS47S1300000_15.l3;
            C648820PQf c648820PQf4 = new C648820PQf();
            c648820PQf4.LIZ = (MusicPanel) aLambdaS47S1300000_15.l1;
            c648820PQf4.LIZIZ = true;
            realTimeChorusViewModel7.getClass();
            realTimeChorusViewModel7.i = c648820PQf4;
            QmiHandler.removeMessages2(((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).A, 1);
            ((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).A.sendEmptyMessageDelayed(1, 100L);
            if (((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).a) {
                InterfaceC648860PQj.LLLIIIL.getClass();
                InterfaceC648860PQj interfaceC648860PQjLIZ4 = C314320CDr.LIZ();
                if (interfaceC648860PQjLIZ4 != null) {
                    interfaceC304590Bq2MuteManager2 = interfaceC648860PQjLIZ4.muteManager();
                } else {
                    interfaceC304590Bq2MuteManager2 = null;
                }
                InterfaceC648860PQj interfaceC648860PQjLIZ5 = C314320CDr.LIZ();
                if (interfaceC648860PQjLIZ5 != null && (linkUserInfoCenter2 = interfaceC648860PQjLIZ5.getLinkUserInfoCenter()) != null && linkUserInfoCenter2.G(C309430Bxq.LJJJJZI())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ALogger.i("RealTimeChorusViewModel", "joinChorus success, isMute: " + z2);
                if ((interfaceC304590Bq2MuteManager2 != null && interfaceC304590Bq2MuteManager2.isMute()) || z2) {
                    if (((MusicPanel) aLambdaS47S1300000_15.l1).getMusic().LJJIJ(((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).Zk1())) {
                        ToastUtil.centerToast(R.string.__res_0x7f119f18);
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f119e47);
                    }
                    if (interfaceC304590Bq2MuteManager2 != null) {
                        interfaceC304590Bq2MuteManager2.LIZJ("force UnSilence", true, null, false);
                    }
                    ((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).b = true;
                }
            }
            if (C270760AcZ.LJIIIIZZ()) {
                C0PQW.LLLIIII.getClass();
                C0PQW c0pqwLIZ = C0CC2.LIZ();
                if (c0pqwLIZ != null) {
                    interfaceC304590Bq2MuteManager = c0pqwLIZ.muteManager();
                } else {
                    interfaceC304590Bq2MuteManager = null;
                }
                C0PQW c0pqwLIZ2 = C0CC2.LIZ();
                if (c0pqwLIZ2 != null && (linkUserInfoCenter = c0pqwLIZ2.getLinkUserInfoCenter()) != null && linkUserInfoCenter.G(C309430Bxq.LJJJJZI())) {
                    z = true;
                } else {
                    z = false;
                }
                if ((interfaceC304590Bq2MuteManager != null && interfaceC304590Bq2MuteManager.isMute()) || z) {
                    if (((MusicPanel) aLambdaS47S1300000_15.l1).getMusic().LJJIJ(((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).Zk1())) {
                        ToastUtil.centerToast(R.string.__res_0x7f119f15);
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f119e46);
                    }
                }
            }
        } else {
            RealTimeChorusViewModel realTimeChorusViewModel8 = (RealTimeChorusViewModel) aLambdaS47S1300000_15.l3;
            C648820PQf c648820PQf5 = new C648820PQf();
            c648820PQf5.LIZ = (MusicPanel) aLambdaS47S1300000_15.l1;
            c648820PQf5.LIZIZ = true;
            realTimeChorusViewModel8.getClass();
            realTimeChorusViewModel8.j = c648820PQf5;
            RealTimeChorusViewModel realTimeChorusViewModel9 = (RealTimeChorusViewModel) aLambdaS47S1300000_15.l3;
            JoinRealTimeChorusResponse joinRealTimeChorusResponse2 = (JoinRealTimeChorusResponse) c12m5.LIZJ;
            String str10 = joinRealTimeChorusResponse2.d;
            if (str10 == null) {
                str10 = "";
            }
            String str11 = joinRealTimeChorusResponse2.c;
            if (str11 == null) {
                str11 = "";
            }
            realTimeChorusViewModel9.getClass();
            if (!C270760AcZ.LJIIIIZZ()) {
                InterfaceC648860PQj.LLLIIIL.getClass();
                InterfaceC648860PQj interfaceC648860PQjLIZ6 = C314320CDr.LIZ();
                if (interfaceC648860PQjLIZ6 != null) {
                    interfaceC648860PQjLIZ6.LJJLL(str10, str11, false);
                }
            }
        }
        ((RealTimeChorusViewModel) aLambdaS47S1300000_15.l3).rl1(((JoinRealTimeChorusResponse) c12m5.LIZJ).b, "joinRealTimeChorus");
        MusicPanel musicPanel = (MusicPanel) aLambdaS47S1300000_15.l1;
        String logId = c12m5.logId;
        C2566809ux c2566809ux4 = ((JoinRealTimeChorusResponse) c12m5.LIZJ).f;
        if (c2566809ux4 != null && (c2567009uz = c2566809ux4.c) != null && (str2 = c2567009uz.b) != null) {
            str6 = str2;
        }
        String source = aLambdaS47S1300000_15.s0;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("music_name", musicPanel.getMusic().getTitle());
        jSONObject.put("music_id", musicPanel.getMusic().LJIILIIL());
        InteractiveSongUserInfo topUser = musicPanel.getTopUser();
        if (topUser != null) {
            lValueOf = Long.valueOf(topUser.getId());
        }
        jSONObject.put("order_user_id", String.valueOf(lValueOf));
        jSONObject.put("streamData", str6);
        jSONObject.put("source", source);
        jSONObject.put("log_id", logId);
        C0PQL.LJFF(jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.JoinChorus, "JoinChorusSuccess", 0, null, jSONObject, 88);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S1300000_15(Function1 function1, Function1<Object, Unit> function12, RealTimeChorusViewModel realTimeChorusViewModel, MusicPanel musicPanel, String str) {
        super(1);
        this.$t = str;
        this.l2 = function1;
        this.l3 = function12;
        this.l1 = realTimeChorusViewModel;
        this.s0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S1300000_15(RealTimeChorusViewModel realTimeChorusViewModel, RealTimeChorusViewModel realTimeChorusViewModel2, Function1<? super Throwable, Unit> function1, MusicPanel musicPanel, String str) {
        super(1);
        this.$t = str;
        this.l3 = realTimeChorusViewModel;
        this.l1 = realTimeChorusViewModel2;
        this.l2 = function1;
        this.s0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S1300000_15(C670680QCh c670680QCh, IMessage iMessage, CallContext callContext, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = c670680QCh;
        this.l2 = iMessage;
        this.l1 = callContext;
        this.s0 = str;
    }
}
