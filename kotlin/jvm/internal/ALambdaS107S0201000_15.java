package kotlin.jvm.internal;

import X.C0PAM;
import X.C0PRG;
import X.C643430P5m;
import X.C644590P9y;
import X.C936650aNA;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.servermergecast.XplayRTCManager;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.player.KtvMusicPlayer;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS107S0201000_15 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS107S0201000_15 aLambdaS107S0201000_15) {
        String str;
        Client client;
        int i = aLambdaS107S0201000_15.i2;
        if (i != 4) {
            if (i != 5) {
                if (i != 11) {
                    if (i != 404) {
                        if (i == 504) {
                            XplayLog.LIZJ("XplayRTCManager", "wtn stream first frame decode");
                            C643430P5m c643430P5m = ((XplayRTCManager) aLambdaS107S0201000_15.l1).g;
                            if (c643430P5m != null) {
                                c643430P5m.LJFF = true;
                            }
                            Client client2 = (Client) aLambdaS107S0201000_15.l0;
                            if (client2 != null) {
                                client2.LIZLLL();
                            }
                            C644590P9y c644590P9y = ((XplayRTCManager) aLambdaS107S0201000_15.l1).f;
                            if (c644590P9y != null && (str = c644590P9y.LIZIZ) != null && (client = (Client) aLambdaS107S0201000_15.l0) != null) {
                                client.LJI(str);
                            }
                            ((XplayRTCManager) aLambdaS107S0201000_15.l1).b.LJIIJ(1, null);
                        }
                    } else {
                        Client client3 = (Client) aLambdaS107S0201000_15.l0;
                        if (client3 != null) {
                            client3.LIZLLL();
                        }
                    }
                } else {
                    XplayLog.LIZJ("XplayRTCManager", "remote first frame arrived");
                    C643430P5m c643430P5m2 = ((XplayRTCManager) aLambdaS107S0201000_15.l1).g;
                    if (c643430P5m2 != null) {
                        c643430P5m2.LJFF = true;
                    }
                    Client client4 = (Client) aLambdaS107S0201000_15.l0;
                    if (client4 != null) {
                        client4.LIZLLL();
                    }
                    Client client5 = (Client) aLambdaS107S0201000_15.l0;
                    if (client5 != null) {
                        client5.LJLZ(true);
                    }
                    Client client6 = (Client) aLambdaS107S0201000_15.l0;
                    if (client6 != null) {
                        client6.LLILLJJLI(true, "mute all audio");
                    }
                    ((XplayRTCManager) aLambdaS107S0201000_15.l1).b.LJIIJ(1, null);
                }
            } else {
                XplayLog.LIZJ("XplayRTCManager", "leave RTC room success");
            }
        } else {
            XplayLog.LIZJ("XplayRTCManager", "join RTC room successes, start merge stream");
            ((XplayRTCManager) aLambdaS107S0201000_15.l1).b.LJFF(System.currentTimeMillis() - ((XplayRTCManager) aLambdaS107S0201000_15.l1).n, "start server merge cast");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS107S0201000_15 aLambdaS107S0201000_15) throws JSONException {
        String message;
        Object objValueOf;
        String strLJIJJ;
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError ");
        sb.append(aLambdaS107S0201000_15.i2);
        sb.append(' ');
        sb.append((Exception) aLambdaS107S0201000_15.l0);
        C0PAM.LIZ("KtvMusicPlayer", StringBuilderCache.release(sb));
        KtvMusicPlayer ktvMusicPlayer = (KtvMusicPlayer) aLambdaS107S0201000_15.l1;
        ktvMusicPlayer.LJIIJJI = false;
        ktvMusicPlayer.LJIILIIL("live_core_stop_music_callback_source");
        KtvMusicPlayer ktvMusicPlayer2 = (KtvMusicPlayer) aLambdaS107S0201000_15.l1;
        MusicPanel musicPanel = ktvMusicPlayer2.LIZLLL;
        if (musicPanel != null) {
            int i = aLambdaS107S0201000_15.i2;
            Exception exc = (Exception) aLambdaS107S0201000_15.l0;
            C0PRG c0prg = C0PRG.LIZIZ;
            String strName = ktvMusicPlayer2.LIZJ.name();
            c0prg.getClass();
            C0PRG.LJJJJI(musicPanel, strName, i, exc);
            if (exc == null || (message = exc.getMessage()) == null) {
                message = "setBgm error";
            }
            JSONObject jSONObject = new JSONObject();
            KtvMusic music = musicPanel.getMusic();
            String str = "";
            if (music == null) {
                objValueOf = "";
            } else {
                objValueOf = Long.valueOf(music.LJIILIIL());
            }
            jSONObject.put("music_id", objValueOf);
            KtvMusic music2 = musicPanel.getMusic();
            if (music2 == null || (strLJIJJ = music2.LJIJJ()) == null) {
                strLJIJJ = "";
            }
            jSONObject.put("music_name", strLJIJJ);
            InteractiveSongUserInfo topUser = musicPanel.getTopUser();
            if (topUser != null && (string = Long.valueOf(topUser.getId()).toString()) != null) {
                str = string;
            }
            jSONObject.put("order_user_id", str);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.JoinChorus, "PlayMusicError", i, message, jSONObject, 64);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x02f3, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, 0.0d) == false) goto L131;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS107S0201000_15 r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS107S0201000_15.invoke$1(kotlin.jvm.internal.ALambdaS107S0201000_15):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0201000_15(int i, Exception exc, KtvMusicPlayer ktvMusicPlayer, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l0 = exc;
        this.l1 = ktvMusicPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0201000_15(int i, XplayRTCManager xplayRTCManager, Client client, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = xplayRTCManager;
        this.l0 = client;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0201000_15(int i, LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget, Object[] objArr, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = linkmicSubtitleBusinessWidget;
        this.l0 = objArr;
    }
}
