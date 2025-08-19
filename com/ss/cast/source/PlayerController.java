package com.ss.cast.source;

import X.C2212121BbD;
import X.C2212261BbR;
import X.HandlerC2211871Bao;
import X.RunnableC2211951Baw;
import Y.ARunnableS383S0100000_47;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.MD5;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.api.PlayerInfo;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.MediaInfo;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.config.IMediaInfoListener;
import com.byted.cast.common.source.IPlayerListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.source.Statistics;
import com.byted.cast.common.utils.PlayerInfoUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.cast.source.PlayerController;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class PlayerController {
    public ICastSource LIZ;
    public ICastSource LIZIZ;
    public ICastSource LIZJ;
    public ICastSource LIZLLL;
    public ICastSource LJ;
    public ICastSource LJFF;
    public ICastSource LJI;
    public C2212121BbD LJII;
    public final Map<String, ICastSource> LJIIIIZZ;
    public final List<String> LJIIIZ;
    public IMediaInfoListener LJIIJ;
    public C2212261BbR LJIILIIL;
    public CastLogger LJIILJJIL;
    public CastMonitor LJIILL;
    public final SourceMonitor LJIILLIIL;
    public final TeaEventTrack LJIIZILJ;
    public final ContextManager.CastContext LJIJJ;
    public RunnableC2211951Baw LJIJJLI;
    public final HandlerC2211871Bao LJJ;
    public Long LJJI;
    public String LJIIJJI = "STOPPED";
    public boolean LJIIL = true;
    public final Set<IPlayerListener> LJIJ = new CopyOnWriteArraySet();
    public PlayerInfo LJIJI = null;
    public final Object LJIL = new Object();

    public final String LIZ() {
        ServiceInfo serviceInfo;
        String str;
        String str2 = this.LJIILL.sourceConnectID;
        C2212261BbR c2212261BbR = this.LJIILIIL;
        if (c2212261BbR == null || (serviceInfo = c2212261BbR.LJ) == null || (str = serviceInfo.connectID) == null) {
            return str2;
        }
        return str;
    }

    public final void LIZJ() {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onCompletion();
            }
        }
    }

    public final void LJIIIZ() {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onLoading();
            }
        }
    }

    public final void LJIIJ() {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onPause();
            }
        }
    }

    public final void LJIIJJI() {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onPlayCommandSuccess();
            }
        }
    }

    public final void LJIILJJIL() {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onStart();
            }
        }
    }

    public final void LJIILL() {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onStop();
            }
        }
    }

    /* renamed from: com.ss.cast.source.PlayerController$2, reason: invalid class name */
    public class AnonymousClass2 implements IPlayerListener {
        public boolean LIZ;
        public Long LIZIZ;

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onInfo(int i, int i2, String str) {
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onCompletion() {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                PlayerController.this.LJIILJJIL.d("PlayerController", "BDDLNA PlayerListener onCompletion");
                PlayerController.this.LIZJ();
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onPause() {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                PlayerController.this.LJIILJJIL.d("PlayerController", "BDDLNA PlayerListener onPause");
                PlayerController.this.LJIIJ();
                PlayerController.this.LJIIJJI = "PAUSED_PLAYBACK";
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onPlayCommandSuccess() {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                PlayerController.this.LJIILJJIL.d("PlayerController", "BDDLNA PlayerListener onPlayCommandSuccess");
                PlayerController.this.LJIIJJI();
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onStop() throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                PlayerController.this.LJIILJJIL.d("PlayerController", "BDDLNA PlayerListener onStop");
                PlayerController.this.LJIILL();
                TeaEventTrack teaEventTrack = PlayerController.this.LJIIZILJ;
                if (teaEventTrack != null) {
                    teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_CAST_TIME, new HashMap<String, String>() { // from class: com.ss.cast.source.PlayerController.2.1
                        {
                            put("cast_protocol", "BDDLNA");
                            if (AnonymousClass2.this.LIZIZ != null) {
                                put("cast_duration", String.valueOf(System.currentTimeMillis() - AnonymousClass2.this.LIZIZ.longValue()));
                            }
                        }
                    });
                }
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onLoading() throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                PlayerController.this.LJIILJJIL.d("PlayerController", "BDDLNA PlayerListener onLoading");
                PlayerController.this.LJIIIZ();
                PlayerInfo playerInfo = PlayerController.this.LJIJI;
                if (playerInfo != null && playerInfo.isUseBdLedService()) {
                    PlayerController playerController = PlayerController.this;
                    playerController.LJIILLIIL.LJIIZILJ(playerController.LJJI, "BDLE");
                } else {
                    PlayerController playerController2 = PlayerController.this;
                    playerController2.LJIILLIIL.LJIIZILJ(playerController2.LJJI, "BDDLNA");
                }
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onStart() throws JSONException {
            String str;
            this.LIZIZ = Long.valueOf(System.currentTimeMillis());
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                PlayerController.this.LJIILJJIL.d("PlayerController", "BDDLNA PlayerListener onStart");
                PlayerController.this.LJIILJJIL();
                PlayerController playerController = PlayerController.this;
                if (playerController.LJIIL) {
                    playerController.LJIIL = false;
                    PlayerInfo playerInfo = playerController.LJIJI;
                    String string = "";
                    if (playerInfo == null || playerInfo.getServiceInfo() == null) {
                        str = "";
                    } else {
                        str = PlayerController.this.LJIJI.getServiceInfo().connectID;
                    }
                    PlayerController playerController2 = PlayerController.this;
                    CastMonitor castMonitor = playerController2.LJIILL;
                    PlayerInfo playerInfo2 = playerController2.LJIJI;
                    if (playerInfo2 != null) {
                        string = playerInfo2.toString();
                    }
                    castMonitor.sendSourceEvent("ByteCast_Play_Success", string, str);
                    PlayerInfo playerInfo3 = PlayerController.this.LJIJI;
                    if (playerInfo3 != null && playerInfo3.isUseBdLedService()) {
                        PlayerController playerController3 = PlayerController.this;
                        playerController3.LJIILLIIL.LJIIJJI(playerController3.LJJI, "BDLE", str);
                    } else {
                        PlayerController playerController4 = PlayerController.this;
                        playerController4.LJIILLIIL.LJIIJJI(playerController4.LJJI, "BDDLNA", str);
                    }
                    this.LIZ = false;
                    Dispatcher.getInstance().printThreadPool(PlayerController.this.LJIJJ, "source", "BDDLNA PlayerListener onStart");
                }
                PlayerController.this.LJIIJJI = "PLAYING";
            }
        }

        public AnonymousClass2() {
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onSeekComplete(long j) {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDDLNA PlayerListener onSeekComplete position:");
                sb.append(j);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIILIIL(j);
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onVolumeChanged(float f) {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDDLNA PlayerListener onVolumeChanged percent:");
                sb.append(f);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIILLIIL(f);
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onDramaId(ServiceInfo serviceInfo, String str) {
            if (str != null) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDDLNA PlayerListener onDramaId id:");
                sb.append(str);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LIZLLL(serviceInfo, str);
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onDramaList(ServiceInfo serviceInfo, DramaBean[] dramaBeanArr) {
            if (dramaBeanArr != null) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDDLNA PlayerListener onDramaList dramaBeans:");
                sb.append(Arrays.toString(dramaBeanArr));
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJ(serviceInfo, dramaBeanArr);
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onInfo(int i, int i2) {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDDLNA PlayerListener onInfo what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIIIZZ(i, i2);
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onError(int i, int i2) throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDDLNA PlayerListener onError what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJFF(i, i2);
            }
            TeaEventTrack teaEventTrack = PlayerController.this.LJIIZILJ;
            if (teaEventTrack != null) {
                teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, new HashMap<String, String>(i2, i) { // from class: com.ss.cast.source.PlayerController.2.2
                    public final /* synthetic */ int val$extra;
                    public final /* synthetic */ int val$what;

                    {
                        this.val$extra = i2;
                        this.val$what = i;
                        put("state", "failure");
                        put("err_msg", String.valueOf(i2));
                        put("err_code", String.valueOf(i));
                        PlayerInfo playerInfo = PlayerController.this.LJIJI;
                        if (playerInfo != null && playerInfo.isUseBdLedService()) {
                            put("cast_protocol", "BDLE".toLowerCase(Locale.ROOT));
                        } else {
                            put("cast_protocol", "BDDLNA".toLowerCase(Locale.ROOT));
                        }
                    }
                });
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onPositionUpdate(long j, long j2) throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDDLNA PlayerListener onPositionUpdate duration:");
                sb.append(j);
                sb.append(", position:");
                sb.append(j2);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIL(j, j2);
                if (!this.LIZ && j > 0) {
                    this.LIZ = true;
                    PlayerController.this.LJIILLIIL.LJIJJ(j / 1000, "BDDLNA");
                }
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onError(int i, String str) throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDDLNA PlayerListener onError err:");
                sb.append(i);
                sb.append(", errDesc:");
                sb.append(str);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJI(i, str);
            }
            TeaEventTrack teaEventTrack = PlayerController.this.LJIIZILJ;
            if (teaEventTrack != null) {
                teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, new HashMap<String, String>(str, i) { // from class: com.ss.cast.source.PlayerController.2.3
                    public final /* synthetic */ int val$err;
                    public final /* synthetic */ String val$errDesc;

                    {
                        this.val$errDesc = str;
                        this.val$err = i;
                        put("state", "failure");
                        put("err_msg", str);
                        put("err_code", String.valueOf(i));
                        PlayerInfo playerInfo = PlayerController.this.LJIJI;
                        if (playerInfo != null && playerInfo.isUseBdLedService()) {
                            put("cast_protocol", "BDLE".toLowerCase(Locale.ROOT));
                        } else {
                            put("cast_protocol", "BDDLNA".toLowerCase(Locale.ROOT));
                        }
                    }
                });
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onError(ServiceInfo serviceInfo, int i, String str) throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDDLNA PlayerListener onError errCode:");
                sb.append(i);
                sb.append(", errMsg:");
                sb.append(str);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJII(serviceInfo, i, str);
            }
            TeaEventTrack teaEventTrack = PlayerController.this.LJIIZILJ;
            if (teaEventTrack != null) {
                teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, new HashMap<String, String>(str, i) { // from class: com.ss.cast.source.PlayerController.2.4
                    public final /* synthetic */ int val$errCode;
                    public final /* synthetic */ String val$errMsg;

                    {
                        this.val$errMsg = str;
                        this.val$errCode = i;
                        put("state", "failure");
                        put("err_msg", str);
                        put("err_code", String.valueOf(i));
                        PlayerInfo playerInfo = PlayerController.this.LJIJI;
                        if (playerInfo != null && playerInfo.isUseBdLedService()) {
                            put("cast_protocol", "BDLE".toLowerCase(Locale.ROOT));
                        } else {
                            put("cast_protocol", "BDDLNA".toLowerCase(Locale.ROOT));
                        }
                    }
                });
            }
        }
    }

    public class InnerPlayerListener implements com.byted.cast.common.api.IPlayerListener {
        public boolean LIZ;
        public Long LIZIZ;

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onError(int i, int i2, String str) {
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onStartMirror() {
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onStatistics(Statistics statistics) {
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onStopMirror() {
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onSwitch(int i) {
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onCompletion() {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onCompletion");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LIZJ();
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onLoading() throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onLoading");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIIZ();
                PlayerController playerController = PlayerController.this;
                playerController.LJIILLIIL.LJIIZILJ(playerController.LJJI, "LeLink");
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onPause() {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onPause");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIJ();
                PlayerController.this.LJIIJJI = "PAUSED_PLAYBACK";
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onPlayCommandSuccess() {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onPlayCommandSuccess");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIJJI();
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onStop() throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onStop");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIILL();
                TeaEventTrack teaEventTrack = PlayerController.this.LJIIZILJ;
                if (teaEventTrack != null) {
                    teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_CAST_TIME, new HashMap<String, String>() { // from class: com.ss.cast.source.PlayerController.InnerPlayerListener.1
                        {
                            InnerPlayerListener.this.getClass();
                            put("cast_protocol", "LeLink");
                            if (InnerPlayerListener.this.LIZIZ != null) {
                                put("cast_duration", String.valueOf(System.currentTimeMillis() - InnerPlayerListener.this.LIZIZ.longValue()));
                                InnerPlayerListener.this.LIZIZ = null;
                            }
                        }
                    });
                }
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onStart() throws JSONException {
            String str;
            this.LIZIZ = Long.valueOf(System.currentTimeMillis());
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onStart");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIILJJIL();
                PlayerController playerController = PlayerController.this;
                if (playerController.LJIIL) {
                    PlayerInfo playerInfo = playerController.LJIJI;
                    String string = "";
                    if (playerInfo == null || playerInfo.getServiceInfo() == null) {
                        str = "";
                    } else {
                        str = PlayerController.this.LJIJI.getServiceInfo().connectID;
                    }
                    PlayerController playerController2 = PlayerController.this;
                    CastMonitor castMonitor = playerController2.LJIILL;
                    PlayerInfo playerInfo2 = playerController2.LJIJI;
                    if (playerInfo2 != null) {
                        string = playerInfo2.toString();
                    }
                    castMonitor.sendSourceEvent("ByteCast_Play_Success", string, str);
                    PlayerController playerController3 = PlayerController.this;
                    playerController3.LJIILLIIL.LJIIJJI(playerController3.LJJI, "LeLink", str);
                    this.LIZ = false;
                    PlayerController.this.LJIIL = false;
                }
                PlayerController.this.LJIIJJI = "PLAYING";
                Dispatcher dispatcher = Dispatcher.getInstance();
                ContextManager.CastContext castContext = PlayerController.this.LJIJJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LeLink");
                sb2.append(" PlayerListener onStart");
                dispatcher.printThreadPool(castContext, "source", StringBuilderCache.release(sb2));
            }
        }

        public InnerPlayerListener() {
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onSeekComplete(long j) {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onSeekComplete position:");
                sb.append(j);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIILIIL(j);
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onVolumeChanged(float f) {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onVolumeChanged percent:");
                sb.append(f);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIILLIIL(f);
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onDramaId(ServiceInfo serviceInfo, String str) {
            if (str != null) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onDramaId id:");
                sb.append(str);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LIZLLL(serviceInfo, str);
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onDramaList(ServiceInfo serviceInfo, DramaBean[] dramaBeanArr) {
            if (dramaBeanArr != null) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onDramaList dramaBeans:");
                sb.append(Arrays.toString(dramaBeanArr));
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJ(serviceInfo, dramaBeanArr);
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onInfo(int i, int i2) {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onInfo what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIIIZZ(i, i2);
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onError(int i, int i2) throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onError what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJFF(i, i2);
            }
            TeaEventTrack teaEventTrack = PlayerController.this.LJIIZILJ;
            if (teaEventTrack != null) {
                teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, new HashMap<String, String>(i2, i) { // from class: com.ss.cast.source.PlayerController.InnerPlayerListener.2
                    public final /* synthetic */ int val$extra;
                    public final /* synthetic */ int val$what;

                    {
                        this.val$extra = i2;
                        this.val$what = i;
                        put("state", "failure");
                        put("err_msg", String.valueOf(i2));
                        put("err_code", String.valueOf(i));
                    }
                });
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onPositionUpdate(long j, long j2) throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onPositionUpdate duration:");
                sb.append(j);
                sb.append(", position:");
                sb.append(j2);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIL(j, j2);
                if (!this.LIZ && j > 0) {
                    this.LIZ = true;
                    PlayerController.this.LJIILLIIL.LJIJJ(j / 1000, "LeLink");
                }
            }
        }

        @Override // com.byted.cast.common.api.IPlayerListener
        public final void onInfo(int i, int i2, String str) {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeLink");
                sb.append(" PlayerListener onInfo what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                Iterator it = ((CopyOnWriteArraySet) PlayerController.this.LJIJ).iterator();
                while (it.hasNext()) {
                    IPlayerListener iPlayerListener = (IPlayerListener) it.next();
                    if (iPlayerListener != null) {
                        iPlayerListener.onInfo(i, i2, str);
                    }
                }
            }
        }
    }

    public class InnerSourcePlayerListener implements IPlayerListener {
        public final String LIZ;
        public boolean LIZIZ;
        public Long LIZJ;

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onCompletion() {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onCompletion");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LIZJ();
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onLoading() throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onLoading");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIIZ();
                PlayerController playerController = PlayerController.this;
                playerController.LJIILLIIL.LJIIZILJ(playerController.LJJI, this.LIZ);
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onPause() {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onPause");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIJ();
                PlayerController.this.LJIIJJI = "PAUSED_PLAYBACK";
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onPlayCommandSuccess() {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onPlayCommandSuccess");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIJJI();
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onStop() throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onStop");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIILL();
                TeaEventTrack teaEventTrack = PlayerController.this.LJIIZILJ;
                if (teaEventTrack != null) {
                    teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_CAST_TIME, new HashMap<String, String>() { // from class: com.ss.cast.source.PlayerController.InnerSourcePlayerListener.1
                        {
                            put("cast_protocol", InnerSourcePlayerListener.this.LIZ);
                            if (InnerSourcePlayerListener.this.LIZJ != null) {
                                put("cast_duration", String.valueOf(System.currentTimeMillis() - InnerSourcePlayerListener.this.LIZJ.longValue()));
                            }
                        }
                    });
                }
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onStart() throws JSONException {
            String str;
            String str2;
            this.LIZJ = Long.valueOf(System.currentTimeMillis());
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onStart");
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIILJJIL();
                String string = "";
                if ("LeLink".equals(this.LIZ)) {
                    PlayerController playerController = PlayerController.this;
                    if (playerController.LJIIL) {
                        PlayerInfo playerInfo = playerController.LJIJI;
                        if (playerInfo == null || playerInfo.getServiceInfo() == null) {
                            str2 = "";
                        } else {
                            str2 = PlayerController.this.LJIJI.getServiceInfo().connectID;
                        }
                        PlayerController playerController2 = PlayerController.this;
                        CastMonitor castMonitor = playerController2.LJIILL;
                        PlayerInfo playerInfo2 = playerController2.LJIJI;
                        if (playerInfo2 != null) {
                            string = playerInfo2.toString();
                        }
                        castMonitor.sendSourceEvent("ByteCast_Play_Success", string, str2);
                        PlayerController playerController3 = PlayerController.this;
                        playerController3.LJIILLIIL.LJIIJJI(playerController3.LJJI, this.LIZ, str2);
                        this.LIZIZ = false;
                        PlayerController.this.LJIIL = false;
                    }
                } else if (TextUtils.equals(PlayerController.this.LJIIJJI, "STOPPED")) {
                    PlayerInfo playerInfo3 = PlayerController.this.LJIJI;
                    if (playerInfo3 == null || playerInfo3.getServiceInfo() == null) {
                        str = "";
                    } else {
                        str = PlayerController.this.LJIJI.getServiceInfo().connectID;
                    }
                    PlayerController playerController4 = PlayerController.this;
                    CastMonitor castMonitor2 = playerController4.LJIILL;
                    PlayerInfo playerInfo4 = playerController4.LJIJI;
                    if (playerInfo4 != null) {
                        string = playerInfo4.toString();
                    }
                    castMonitor2.sendSourceEvent("ByteCast_Play_Success", string, str);
                    PlayerController playerController5 = PlayerController.this;
                    playerController5.LJIILLIIL.LJIIJJI(playerController5.LJJI, this.LIZ, str);
                    this.LIZIZ = false;
                }
                PlayerController.this.LJIIJJI = "PLAYING";
                Dispatcher dispatcher = Dispatcher.getInstance();
                ContextManager.CastContext castContext = PlayerController.this.LJIJJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZ);
                sb2.append(" PlayerListener onStart");
                dispatcher.printThreadPool(castContext, "source", StringBuilderCache.release(sb2));
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onSeekComplete(long j) {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onSeekComplete position:");
                sb.append(j);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIILIIL(j);
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onVolumeChanged(float f) {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onVolumeChanged percent:");
                sb.append(f);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIILLIIL(f);
            }
        }

        public InnerSourcePlayerListener(String str) {
            this.LIZ = str;
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onDramaId(ServiceInfo serviceInfo, String str) {
            if (str != null) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onDramaId id:");
                sb.append(str);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LIZLLL(serviceInfo, str);
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onDramaList(ServiceInfo serviceInfo, DramaBean[] dramaBeanArr) {
            if (dramaBeanArr != null) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onDramaList dramaBeans:");
                sb.append(Arrays.toString(dramaBeanArr));
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJ(serviceInfo, dramaBeanArr);
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onInfo(int i, int i2) {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onInfo what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIIIZZ(i, i2);
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onPositionUpdate(long j, long j2) throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onPositionUpdate duration:");
                sb.append(j);
                sb.append(", position:");
                sb.append(j2);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJIIL(j, j2);
                if (!this.LIZIZ && j > 0) {
                    this.LIZIZ = true;
                    PlayerController.this.LJIILLIIL.LJIJJ(j / 1000, this.LIZ);
                }
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onError(int i, int i2) throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onError what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJFF(i, i2);
            }
            TeaEventTrack teaEventTrack = PlayerController.this.LJIIZILJ;
            if (teaEventTrack != null) {
                teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, new HashMap<String, String>(i2, i) { // from class: com.ss.cast.source.PlayerController.InnerSourcePlayerListener.2
                    public final /* synthetic */ int val$extra;
                    public final /* synthetic */ int val$what;

                    {
                        this.val$extra = i2;
                        this.val$what = i;
                        put("state", "failure");
                        put("err_msg", String.valueOf(i2));
                        put("err_code", String.valueOf(i));
                    }
                });
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onError(int i, String str) throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onError errCode:");
                sb.append(i);
                sb.append(", errMsg:");
                sb.append(str);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJI(i, str);
            }
            TeaEventTrack teaEventTrack = PlayerController.this.LJIIZILJ;
            if (teaEventTrack != null) {
                teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, new HashMap<String, String>(str, i) { // from class: com.ss.cast.source.PlayerController.InnerSourcePlayerListener.3
                    public final /* synthetic */ int val$errCode;
                    public final /* synthetic */ String val$errMsg;

                    {
                        this.val$errMsg = str;
                        this.val$errCode = i;
                        put("state", "failure");
                        put("err_msg", str);
                        put("err_code", String.valueOf(i));
                    }
                });
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onError(ServiceInfo serviceInfo, int i, String str) throws JSONException {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onError errCode:");
                sb.append(i);
                sb.append(", errMsg:");
                sb.append(str);
                sb.append(", serviceInfo: ");
                sb.append(serviceInfo);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                PlayerController.this.LJII(serviceInfo, i, str);
            }
            TeaEventTrack teaEventTrack = PlayerController.this.LJIIZILJ;
            if (teaEventTrack != null) {
                teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, new HashMap<String, String>(str, i) { // from class: com.ss.cast.source.PlayerController.InnerSourcePlayerListener.4
                    public final /* synthetic */ int val$errCode;
                    public final /* synthetic */ String val$errMsg;

                    {
                        this.val$errMsg = str;
                        this.val$errCode = i;
                        put("state", "failure");
                        put("err_msg", String.valueOf(str));
                        put("err_code", String.valueOf(i));
                    }
                });
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final void onInfo(int i, int i2, String str) {
            C2212261BbR c2212261BbR = PlayerController.this.LJIILIIL;
            if (c2212261BbR != null && TextUtils.equals(c2212261BbR.LIZJ, this.LIZ)) {
                CastLogger castLogger = PlayerController.this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" PlayerListener onInfo what:");
                sb.append(i);
                sb.append(", extra:");
                sb.append(i2);
                castLogger.d("PlayerController", StringBuilderCache.release(sb));
                Iterator it = ((CopyOnWriteArraySet) PlayerController.this.LJIJ).iterator();
                while (it.hasNext()) {
                    IPlayerListener iPlayerListener = (IPlayerListener) it.next();
                    if (iPlayerListener != null) {
                        iPlayerListener.onInfo(i, i2, str);
                    }
                }
            }
        }
    }

    public final boolean LIZIZ() {
        ServiceInfo serviceInfo;
        C2212261BbR c2212261BbR = this.LJIILIIL;
        if (c2212261BbR != null && (serviceInfo = c2212261BbR.LJ) != null) {
            if (!serviceInfo.isSupportPlayList) {
                this.LJIILJJIL.w("PlayerController", "isAllowDramaCmd, connected device doesn't support drama list.");
                LJFF(210120, 210121);
            }
            return !serviceInfo.isSupportPlayList;
        }
        this.LJIILJJIL.w("PlayerController", "isAllowDramaCmd, currentServiceInfoWrapper or serviceInfo is null.");
        LJFF(210120, 210129);
        return false;
    }

    public void addVolume() throws JSONException {
        ICastSource iCastSource;
        this.LJIILJJIL.d("PlayerController", "addVolume");
        if (this.LJIILIIL == null) {
            return;
        }
        this.LJIILL.sendSourceEvent("bytecast_volume", "addVolume");
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" addVolume");
                    castLogger.d("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.addVolume();
                    return;
                }
            }
        }
    }

    public void pause() throws JSONException {
        ICastSource iCastSource;
        this.LJIILJJIL.i("PlayerController", "pause");
        if (this.LJIILIIL == null) {
            return;
        }
        this.LJIILL.sendSourceEvent("ByteCast_Pause", "");
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pause use ");
                    sb.append(str);
                    castLogger.i("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.pause();
                    return;
                }
            }
        }
    }

    public void resume() throws JSONException {
        ICastSource iCastSource;
        this.LJIILJJIL.i("PlayerController", "resume");
        this.LJIIJJI = "PLAYING";
        if (this.LJIILIIL == null) {
            return;
        }
        this.LJIILL.sendSourceEvent("ByteCast_Resume", "");
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resume use ");
                    sb.append(str);
                    castLogger.i("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.resume();
                    return;
                }
            }
        }
    }

    public void stop() throws JSONException {
        ICastSource iCastSource;
        this.LJIILJJIL.i("PlayerController", "stop");
        if (this.LJIILIIL == null) {
            return;
        }
        this.LJIILL.sendSourceEvent("ByteCast_Stop", "");
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stop use ");
                    sb.append(str);
                    castLogger.i("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.stop();
                    return;
                }
            }
        }
    }

    public void subVolume() throws JSONException {
        ICastSource iCastSource;
        this.LJIILJJIL.d("PlayerController", "subVolume");
        if (this.LJIILIIL == null) {
            return;
        }
        this.LJIILL.sendSourceEvent("bytecast_volume", "subVolume");
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" subVolume");
                    castLogger.d("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.subVolume();
                    return;
                }
            }
        }
    }

    public void clearDramaList() {
        ICastSource iCastSource;
        this.LJIILJJIL.i("PlayerController", "start clearDramaList");
        if (LIZIZ() || this.LJIILIIL == null) {
            return;
        }
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clearDramaList use ");
                    sb.append(str);
                    castLogger.i("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.clearDramaList();
                    CastMonitor castMonitor = this.LJIILL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(" clear Drama list");
                    castMonitor.sendSourceEvent("bytecast_drama_clear", StringBuilderCache.release(sb2), LIZ());
                    this.LJIILLIIL.LJIIL(str, "clear", "");
                    return;
                }
            }
        }
    }

    public void playDramaId(String str) {
        LJIIZILJ(str, null);
    }

    public void removePlayerListener(IPlayerListener iPlayerListener) {
        ((CopyOnWriteArraySet) this.LJIJ).remove(iPlayerListener);
    }

    public final void LJIILIIL(long j) {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onSeekComplete(j);
            }
        }
    }

    public final void LJIILLIIL(float f) {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onVolumeChanged(f);
            }
        }
    }

    public void changeResolution(Resolution resolution) throws JSONException {
        ICastSource iCastSource;
        this.LJIILJJIL.d("PlayerController", "changeResolution");
        if (this.LJIILIIL == null) {
            return;
        }
        this.LJIILL.sendSourceEvent("bytecast_resolution", "changeResolution");
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" changeResolution");
                    castLogger.d("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.changeResolution(resolution);
                    return;
                }
            }
        }
    }

    public void changeSpeed(Speed speed) throws JSONException {
        ICastSource iCastSource;
        this.LJIILJJIL.d("PlayerController", "changeSpeed");
        if (this.LJIILIIL == null) {
            return;
        }
        this.LJIILL.sendSourceEvent("bytecast_speed", "changeSpeed");
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" changeSpeed");
                    castLogger.d("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.changeSpeed(speed);
                    return;
                }
            }
        }
    }

    public void setMediaInfoListener(IMediaInfoListener iMediaInfoListener) {
        this.LJIIJ = iMediaInfoListener;
        ICastSource iCastSource = this.LIZ;
        if (iCastSource != null) {
            final String str = "BDLink";
            iCastSource.setMediaInfoListener(new IMediaInfoListener(str) { // from class: X.1Bav
                public final String LIZ;

                @Override // com.byted.cast.common.config.IMediaInfoListener
                public final void onSuccess(MediaInfo mediaInfo) throws JSONException {
                    PlayerController playerController = this.LIZIZ;
                    if (playerController.LJIIJ != null) {
                        playerController.LJIILLIIL.LJIIIZ(this.LIZ, true);
                        this.LIZIZ.LJIIJ.onSuccess(mediaInfo);
                    }
                }

                {
                    this.LIZ = str;
                }

                @Override // com.byted.cast.common.config.IMediaInfoListener
                public final void onFail(int i, String str2) throws JSONException {
                    PlayerController playerController = this.LIZIZ;
                    if (playerController.LJIIJ != null) {
                        playerController.LJIILLIIL.LJIIIZ(this.LIZ, false);
                        this.LIZIZ.LJIIJ.onFail(i, str2);
                    }
                }
            });
        }
        ICastSource iCastSource2 = this.LJ;
        if (iCastSource2 != null) {
            final String str2 = "BDCloud";
            iCastSource2.setMediaInfoListener(new IMediaInfoListener(str2) { // from class: X.1Bav
                public final String LIZ;

                @Override // com.byted.cast.common.config.IMediaInfoListener
                public final void onSuccess(MediaInfo mediaInfo) throws JSONException {
                    PlayerController playerController = this.LIZIZ;
                    if (playerController.LJIIJ != null) {
                        playerController.LJIILLIIL.LJIIIZ(this.LIZ, true);
                        this.LIZIZ.LJIIJ.onSuccess(mediaInfo);
                    }
                }

                {
                    this.LIZ = str2;
                }

                @Override // com.byted.cast.common.config.IMediaInfoListener
                public final void onFail(int i, String str22) throws JSONException {
                    PlayerController playerController = this.LIZIZ;
                    if (playerController.LJIIJ != null) {
                        playerController.LJIILLIIL.LJIIIZ(this.LIZ, false);
                        this.LIZIZ.LJIIJ.onFail(i, str22);
                    }
                }
            });
        }
        ICastSource iCastSource3 = this.LJFF;
        if (iCastSource3 != null) {
            final String str3 = "SmartView";
            iCastSource3.setMediaInfoListener(new IMediaInfoListener(str3) { // from class: X.1Bav
                public final String LIZ;

                @Override // com.byted.cast.common.config.IMediaInfoListener
                public final void onSuccess(MediaInfo mediaInfo) throws JSONException {
                    PlayerController playerController = this.LIZIZ;
                    if (playerController.LJIIJ != null) {
                        playerController.LJIILLIIL.LJIIIZ(this.LIZ, true);
                        this.LIZIZ.LJIIJ.onSuccess(mediaInfo);
                    }
                }

                {
                    this.LIZ = str3;
                }

                @Override // com.byted.cast.common.config.IMediaInfoListener
                public final void onFail(int i, String str22) throws JSONException {
                    PlayerController playerController = this.LIZIZ;
                    if (playerController.LJIIJ != null) {
                        playerController.LJIILLIIL.LJIIIZ(this.LIZ, false);
                        this.LIZIZ.LJIIJ.onFail(i, str22);
                    }
                }
            });
        }
        ICastSource iCastSource4 = this.LJI;
        if (iCastSource4 != null) {
            final String str4 = "DIAL";
            iCastSource4.setMediaInfoListener(new IMediaInfoListener(str4) { // from class: X.1Bav
                public final String LIZ;

                @Override // com.byted.cast.common.config.IMediaInfoListener
                public final void onSuccess(MediaInfo mediaInfo) throws JSONException {
                    PlayerController playerController = this.LIZIZ;
                    if (playerController.LJIIJ != null) {
                        playerController.LJIILLIIL.LJIIIZ(this.LIZ, true);
                        this.LIZIZ.LJIIJ.onSuccess(mediaInfo);
                    }
                }

                {
                    this.LIZ = str4;
                }

                @Override // com.byted.cast.common.config.IMediaInfoListener
                public final void onFail(int i, String str22) throws JSONException {
                    PlayerController playerController = this.LIZIZ;
                    if (playerController.LJIIJ != null) {
                        playerController.LJIILLIIL.LJIIIZ(this.LIZ, false);
                        this.LIZIZ.LJIIJ.onFail(i, str22);
                    }
                }
            });
        }
        ICastSource iCastSource5 = this.LIZIZ;
        if (iCastSource5 != null) {
            final String str5 = "BDDLNA";
            iCastSource5.setMediaInfoListener(new IMediaInfoListener(str5) { // from class: X.1Bav
                public final String LIZ;

                @Override // com.byted.cast.common.config.IMediaInfoListener
                public final void onSuccess(MediaInfo mediaInfo) throws JSONException {
                    PlayerController playerController = this.LIZIZ;
                    if (playerController.LJIIJ != null) {
                        playerController.LJIILLIIL.LJIIIZ(this.LIZ, true);
                        this.LIZIZ.LJIIJ.onSuccess(mediaInfo);
                    }
                }

                {
                    this.LIZ = str5;
                }

                @Override // com.byted.cast.common.config.IMediaInfoListener
                public final void onFail(int i, String str22) throws JSONException {
                    PlayerController playerController = this.LIZIZ;
                    if (playerController.LJIIJ != null) {
                        playerController.LJIILLIIL.LJIIIZ(this.LIZ, false);
                        this.LIZIZ.LJIIJ.onFail(i, str22);
                    }
                }
            });
        }
    }

    public void setVolume(int i) throws JSONException {
        ICastSource iCastSource;
        this.LJIILJJIL.d("PlayerController", "setVolume");
        if (this.LJIILIIL == null) {
            return;
        }
        this.LJIILL.sendSourceEvent("bytecast_volume", "setVolume");
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" subVolume");
                    castLogger.d("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.setVolume(i);
                    return;
                }
            }
        }
    }

    public void addPlayerListener(IPlayerListener iPlayerListener) {
        if (((CopyOnWriteArraySet) this.LJIJ).isEmpty()) {
            ICastSource iCastSource = this.LIZ;
            if (iCastSource != null) {
                iCastSource.setPlayerListener(new InnerSourcePlayerListener("BDLink"));
            }
            ICastSource iCastSource2 = this.LIZIZ;
            if (iCastSource2 != null) {
                iCastSource2.setPlayerListener(new AnonymousClass2());
            }
            String localProtocols = ContextManager.getConfigManager(this.LJIJJ).getInitConfig().getLocalProtocols();
            if (this.LIZJ != null && localProtocols != null && localProtocols.contains("LeLink")) {
                this.LIZJ.setPlayerListener(new InnerPlayerListener());
            }
            ICastSource iCastSource3 = this.LIZLLL;
            if (iCastSource3 != null) {
                iCastSource3.setPlayerListener(new InnerSourcePlayerListener("ChromeCast"));
            }
            ICastSource iCastSource4 = this.LJ;
            if (iCastSource4 != null) {
                iCastSource4.setPlayerListener(new InnerSourcePlayerListener("BDCloud"));
            }
            ICastSource iCastSource5 = this.LJFF;
            if (iCastSource5 != null) {
                iCastSource5.setPlayerListener(new InnerSourcePlayerListener("SmartView"));
            }
            ICastSource iCastSource6 = this.LJI;
            if (iCastSource6 != null) {
                iCastSource6.setPlayerListener(new InnerSourcePlayerListener("DIAL"));
            }
        }
        ((CopyOnWriteArraySet) this.LJIJ).add(iPlayerListener);
    }

    public void deleteDramaList(List<String> list) {
        ICastSource iCastSource;
        this.LJIILJJIL.i("PlayerController", "start deleteDramaList");
        if (LIZIZ() || this.LJIILIIL == null) {
            return;
        }
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("deleteDramaList use ");
                    sb.append(str);
                    castLogger.i("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.deleteDramaList(list);
                    CastMonitor castMonitor = this.LJIILL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(" del Drama list");
                    castMonitor.sendSourceEvent("bytecast_drama_delete", StringBuilderCache.release(sb2), LIZ());
                    this.LJIILLIIL.LJIIL(str, "delete", "");
                    return;
                }
            }
        }
    }

    public void play(PlayerInfo playerInfo) throws JSONException {
        String str;
        ServiceInfo serviceInfoDeepCopy;
        this.LJIIJJI = "STOPPED";
        this.LJIILJJIL.i("PlayerController", "_START_PLAY play playerInfo");
        if (playerInfo == null) {
            this.LJIILJJIL.w("PlayerController", "playerInfo is null.");
            return;
        }
        ServiceInfo serviceInfo = playerInfo.getServiceInfo();
        if (serviceInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("byteCast_");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(serviceInfo.ip);
            sb2.append(System.currentTimeMillis());
            sb.append(MD5.hexdigest(StringBuilderCache.release(sb2)));
            String strRelease = StringBuilderCache.release(sb);
            this.LJIILL.sourceConnectID = strRelease;
            this.LJIIZILJ.connectId = strRelease;
            serviceInfo.connectID = strRelease;
        }
        CastLogger castLogger = this.LJIILJJIL;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("initConnectID: ");
        sb3.append(this.LJIILL.sourceConnectID);
        castLogger.d("PlayerController", StringBuilderCache.release(sb3));
        if (playerInfo.getServiceInfo() != null) {
            str = playerInfo.getServiceInfo().connectID;
        } else {
            str = "";
        }
        CastMonitor castMonitor = this.LJIILL;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("playInfo:");
        sb4.append(playerInfo);
        castMonitor.sendByteCastSourceEvent("ByteCast_Play", StringBuilderCache.release(sb4), playerInfo.toString(), str);
        C2212121BbD c2212121BbD = this.LJII;
        if (c2212121BbD != null) {
            this.LJIILIIL = c2212121BbD.LIZJ(playerInfo.getServiceInfo());
        }
        if (this.LJIILIIL == null) {
            Dispatcher.getInstance().runOnMainThread(new ARunnableS383S0100000_47(this, 17));
            CastLogger castLogger2 = this.LJIILJJIL;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("_START_PLAY play we cannot find device:");
            sb5.append(playerInfo.getServiceInfo());
            castLogger2.w("PlayerController", StringBuilderCache.release(sb5));
            CastMonitor castMonitor2 = this.LJIILL;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("play we cannot find device playerInfo:");
            sb6.append(playerInfo);
            castMonitor2.sendSourceEvent("ByteCast_Play_Failure", StringBuilderCache.release(sb6), str);
            return;
        }
        this.LJJI = Long.valueOf(System.currentTimeMillis());
        CastLogger castLogger3 = this.LJIILJJIL;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("currentServiceInfoWrapper: ");
        sb7.append(this.LJIILIIL);
        castLogger3.d("PlayerController", StringBuilderCache.release(sb7));
        ServiceInfo serviceInfo2 = this.LJIILIIL.LJ;
        if (serviceInfo2 != null) {
            serviceInfoDeepCopy = serviceInfo2.deepCopy();
            if (serviceInfoDeepCopy != null) {
                serviceInfoDeepCopy.connectID = str;
            }
        } else {
            serviceInfoDeepCopy = null;
        }
        playerInfo.setServiceInfo(serviceInfoDeepCopy);
        this.LJIJI = playerInfo;
        synchronized (this.LJIIIIZZ) {
            for (String str2 : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str2)) {
                    this.LJIILLIIL.LJIIJ(playerInfo, str2, PlayerInfoUtils.getUrlByProtocolType(playerInfo, str2), str);
                    ICastSource iCastSource = this.LJIIIIZZ.get(str2);
                    if (iCastSource != null) {
                        CastLogger castLogger4 = this.LJIILJJIL;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("_START_PLAY play playerInfo use ");
                        sb8.append(str2);
                        castLogger4.i("PlayerController", StringBuilderCache.release(sb8));
                        if ("BDDLNA".equals(str2) || "LeLink".equals(str2)) {
                            this.LJIIL = true;
                        }
                        iCastSource.play(playerInfo);
                        return;
                    }
                }
            }
            Dispatcher.getInstance().runOnMainThread(new ARunnableS383S0100000_47(this, 18));
        }
    }

    public final void LIZLLL(ServiceInfo serviceInfo, String str) {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onDramaId(serviceInfo, str);
            }
        }
    }

    public final void LJ(ServiceInfo serviceInfo, DramaBean[] dramaBeanArr) {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onDramaList(serviceInfo, dramaBeanArr);
            }
        }
    }

    public final void LJFF(int i, int i2) {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onError(i, i2);
            }
        }
    }

    public final void LJI(int i, String str) {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onError(i, str);
            }
        }
    }

    public final void LJIIIIZZ(int i, int i2) {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onInfo(i, i2);
            }
        }
    }

    public final void LJIIL(long j, long j2) {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onPositionUpdate(j, j2);
            }
        }
    }

    public final void LJIJ(String str, String str2) throws JSONException {
        String str3;
        PlayerInfo playerInfo = this.LJIJI;
        if (playerInfo != null && playerInfo.getServiceInfo() != null) {
            str3 = this.LJIJI.getServiceInfo().connectID;
        } else {
            str3 = "";
        }
        this.LJIILLIIL.LJIIJ(this.LJIJI, str, str2, str3);
    }

    public void seekTo(long j, int i) throws JSONException {
        CastLogger castLogger = this.LJIILJJIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekTo:");
        sb.append(j);
        sb.append(", tag:");
        sb.append(i);
        castLogger.d("PlayerController", StringBuilderCache.release(sb));
        if (this.LJIILIIL == null) {
            return;
        }
        this.LJIILL.sendSourceEvent("bytecast_seek", "");
        synchronized (this.LJIL) {
            RunnableC2211951Baw runnableC2211951Baw = this.LJIJJLI;
            if (runnableC2211951Baw == null) {
                RunnableC2211951Baw runnableC2211951Baw2 = new RunnableC2211951Baw(this, j, i);
                this.LJIJJLI = runnableC2211951Baw2;
                postDelayed(runnableC2211951Baw2, 200L);
            } else {
                runnableC2211951Baw.a = j;
                runnableC2211951Baw.b = i;
            }
        }
    }

    public void setSkip(int i, IResultListener iResultListener) {
        ICastSource iCastSource;
        this.LJIILJJIL.i("PlayerController", "start setSkipInfo");
        if (this.LJIILIIL == null) {
            return;
        }
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setSkipInfo use ");
                    sb.append(str);
                    castLogger.i("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.setSkip(i, iResultListener);
                    return;
                }
            }
        }
    }

    public void setStretchMode(int i, IResultListener iResultListener) {
        ICastSource iCastSource;
        this.LJIILJJIL.i("PlayerController", "start setStretchMode");
        if (this.LJIILIIL == null) {
            return;
        }
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setStretchMode use ");
                    sb.append(str);
                    castLogger.i("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.setStretchMode(i, iResultListener);
                    return;
                }
            }
        }
    }

    public final void LJIIZILJ(String str, IResultListener iResultListener) {
        CastLogger castLogger = this.LJIILJJIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start playDramaId, dramaId: ");
        sb.append(str);
        castLogger.i("PlayerController", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str) || LIZIZ() || this.LJIILIIL == null) {
            return;
        }
        synchronized (this.LJIIIIZZ) {
            for (String str2 : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str2)) {
                    LJIJ(str2, "playDramaId");
                    ICastSource iCastSource = this.LJIIIIZZ.get(str2);
                    if (iCastSource != null) {
                        CastLogger castLogger2 = this.LJIILJJIL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("playDramaId use ");
                        sb2.append(str2);
                        castLogger2.i("PlayerController", StringBuilderCache.release(sb2));
                        iCastSource.playDramaId(str, iResultListener);
                        CastMonitor castMonitor = this.LJIILL;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str2);
                        sb3.append(" play DramaId:");
                        sb3.append(str);
                        castMonitor.sendSourceEvent("bytecast_drama_play", StringBuilderCache.release(sb3), LIZ());
                        SourceMonitor sourceMonitor = this.LJIILLIIL;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(" play DramaId:");
                        sb4.append(str);
                        sourceMonitor.LJIIL(str2, "play", StringBuilderCache.release(sb4));
                        return;
                    }
                }
            }
        }
    }

    public final void LJII(ServiceInfo serviceInfo, int i, String str) {
        Iterator it = ((CopyOnWriteArraySet) this.LJIJ).iterator();
        while (it.hasNext()) {
            IPlayerListener iPlayerListener = (IPlayerListener) it.next();
            if (iPlayerListener != null) {
                iPlayerListener.onError(serviceInfo, i, str);
            }
        }
    }

    public PlayerController(ContextManager.CastContext castContext, Map<String, ICastSource> map, List<String> list) {
        this.LJIJJ = castContext;
        this.LJIIIIZZ = map;
        this.LJIIZILJ = ContextManager.getTeaEventTrack(castContext);
        this.LJIILLIIL = SourceMonitor.getSourceMonitor(castContext);
        this.LJIIIZ = list;
        final Looper byteCastThreadLooper = Dispatcher.getInstance().getByteCastThreadLooper();
        TransmitHandler transmitHandler = new TransmitHandler(byteCastThreadLooper) { // from class: X.1Bao
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    if (message.what == 1) {
                        synchronized (this.r.LJIL) {
                            this.r.LJIJJLI = null;
                        }
                    }
                    super.handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "PlayerController_<init>_mHandler");
        this.LJJ = (HandlerC2211871Bao) transmitHandler;
    }

    public void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener) {
        ICastSource iCastSource;
        this.LJIILJJIL.i("PlayerController", "start addDramaList");
        if (LIZIZ() || this.LJIILIIL == null) {
            return;
        }
        synchronized (this.LJIIIIZZ) {
            for (String str2 : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str2) && (iCastSource = this.LJIIIIZZ.get(str2)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addDramaList use ");
                    sb.append(str2);
                    castLogger.i("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.addDramaList(dramaBeanArr, str, iResultListener);
                    return;
                }
            }
        }
    }

    public void setLoopMode(int i, int i2, IResultListener iResultListener) {
        ICastSource iCastSource;
        this.LJIILJJIL.d("PlayerController", "SetLoopMode");
        if (this.LJIILIIL == null) {
            return;
        }
        synchronized (this.LJIIIIZZ) {
            for (String str : this.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.LJIILIIL.LIZJ, str) && (iCastSource = this.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" setLoopMode");
                    castLogger.d("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.setLoopMode(i, i2, iResultListener);
                    return;
                }
            }
        }
    }
}
