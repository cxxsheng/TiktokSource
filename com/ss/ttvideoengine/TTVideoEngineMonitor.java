package com.ss.ttvideoengine;

import O.O;
import X.C0I2A;
import X.C0IPE;
import X.C0IPH;
import X.C0IPL;
import X.C0IPM;
import X.C1C7B;
import Y.ARunnableS347S0100000_11;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.AutoReleaseConfig;
import com.ss.android.ugc.playerkit.exp.model.AutoReleaseRule;
import com.ss.android.ugc.playerkit.exp.model.EngineAutoReleaseConfig;
import com.ss.ttvideoengine.TTVideoEngineMonitor;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class TTVideoEngineMonitor {
    public static final HashMap<String, Integer> allEngineProgress = new HashMap<>();
    public static volatile TTVideoEngineMonitor instance;
    public final Context mContext;
    public Runnable mCrosstalkCheckRunnable;
    public C0IPH mCrosstalkReceiver;
    public Runnable mCrosstalkRecordProgressRunnable;
    public Handler mainHandler;
    public final HashMap<String, C0IPM> allEngineWrapper = new HashMap<>();
    public final HashMap<String, C0IPM> allEngineWrapperCopy = new HashMap<>();
    public int playingCount = 0;
    public final SparseArray<C0IPE> nonTTPlayers = new SparseArray<>();

    public String getCurrentActivity() {
        return C0I2A.LIZ();
    }

    public String getPrevActivity() {
        return C0I2A.LIZLLL();
    }

    public void stop() {
        unregisterBroadcastReceiver(this.mContext);
    }

    public void start() {
        if (this.mCrosstalkReceiver == null) {
            registerBroadcastReceiver(this.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: recordPlayersProgress, reason: merged with bridge method [inline-methods] */
    public void lambda$postRunCrosstalkCheck$2() {
        TTVideoEngine tTVideoEngine;
        allEngineProgress.clear();
        this.allEngineWrapperCopy.clear();
        synchronized (this) {
            this.allEngineWrapperCopy.putAll(this.allEngineWrapper);
        }
        Iterator<String> it = this.allEngineWrapperCopy.keySet().iterator();
        while (it.hasNext()) {
            C0IPM c0ipm = this.allEngineWrapperCopy.get(it.next());
            if (c0ipm != null && (tTVideoEngine = c0ipm.LIZ.get()) != null && tTVideoEngine.getMediaPlayer() != null && c0ipm.LIZIZ) {
                allEngineProgress.put(tTVideoEngine.getHash(), Integer.valueOf(tTVideoEngine.getMediaPlayer().getCurrentPosition()));
            }
        }
    }

    public synchronized void postRunCrosstalkCheck() {
        if (this.mainHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TTVideoEngineMonitor_postRunCrosstalkCheck_mainHandler");
            this.mainHandler = transmitHandler;
        }
        if (PlayerSettingCenter.getCrosstalkCheckOpt()) {
            if (this.mCrosstalkCheckRunnable == null) {
                this.mCrosstalkCheckRunnable = new ARunnableS347S0100000_11(this, 44);
            }
            QmiHandler.removeCallbacks2(this.mainHandler, this.mCrosstalkCheckRunnable);
            this.mainHandler.postDelayed(this.mCrosstalkCheckRunnable, PlayerSettingCenter.getCrosstalkDelay());
            if (PlayerSettingCenter.getCrosstalkProgressUpdateCheck()) {
                if (this.mCrosstalkRecordProgressRunnable == null) {
                    this.mCrosstalkRecordProgressRunnable = new ARunnableS347S0100000_11(this, 45);
                }
                QmiHandler.removeCallbacks2(this.mainHandler, this.mCrosstalkRecordProgressRunnable);
                this.mainHandler.postDelayed(this.mCrosstalkRecordProgressRunnable, 300L);
            }
        } else {
            this.mainHandler.postDelayed(new ARunnableS347S0100000_11(this, 47), 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: autoReleaseIdleEngines, reason: merged with bridge method [inline-methods] */
    public void lambda$startObserve$0() {
        HashMap map;
        TTVideoEngine tTVideoEngine;
        if (!PlayerSettingCenter.getEngineAutoReleaseConfig().isEnable()) {
            return;
        }
        EngineAutoReleaseConfig engineAutoReleaseConfig = PlayerSettingCenter.getEngineAutoReleaseConfig();
        if (this.allEngineWrapper.size() > engineAutoReleaseConfig.getThreshold() && !engineAutoReleaseConfig.getAutoReleaseConfigs().isEmpty()) {
            synchronized (this) {
                map = new HashMap(this.allEngineWrapper);
            }
            try {
                Iterator it = map.keySet().iterator();
                while (it.hasNext()) {
                    C0IPM c0ipm = (C0IPM) map.get((String) it.next());
                    if (c0ipm != null && (tTVideoEngine = c0ipm.LIZ.get()) != null && !tTVideoEngine.isReleased()) {
                        Iterator<AutoReleaseConfig> it2 = engineAutoReleaseConfig.getAutoReleaseConfigs().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                AutoReleaseConfig next = it2.next();
                                if (isSubTagOrTagMatch(next, tTVideoEngine)) {
                                    Iterator<AutoReleaseRule> it3 = next.getAutoReleaseRules().iterator();
                                    while (it3.hasNext()) {
                                        if (shouldReleaseEngine(tTVideoEngine, c0ipm, it3.next())) {
                                            new StringBuilder();
                                            TTVideoEngineLog.i("TTVideoEngineMonitor", O.C("auto release engine: ", tTVideoEngine.getHash()));
                                            tTVideoEngine.autoReleaseInternal();
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv10", "autoReleaseIdleEngines", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.e("TTVideoEngineMonitor", e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: crosstalkCheck, reason: merged with bridge method [inline-methods] */
    public void lambda$postRunCrosstalkCheck$1() {
        ArrayList<TTVideoEngine> arrayList;
        int i;
        SparseArray<C0IPE> sparseArrayClone;
        boolean z;
        boolean z2;
        boolean z3;
        int size;
        int size2;
        ArrayList<TTVideoEngine> arrayList2;
        synchronized (this) {
            int size3 = this.nonTTPlayers.size();
            int i2 = this.playingCount;
            arrayList = null;
            if (i2 + size3 >= 2) {
                if (i2 > 0) {
                    arrayList2 = new ArrayList<>();
                    ArrayList arrayList3 = new ArrayList();
                    for (String str : this.allEngineWrapper.keySet()) {
                        C0IPM c0ipm = this.allEngineWrapper.get(str);
                        if (c0ipm != null) {
                            TTVideoEngine tTVideoEngine = c0ipm.LIZ.get();
                            if (tTVideoEngine != null) {
                                if (c0ipm.LIZIZ) {
                                    arrayList2.add(tTVideoEngine);
                                }
                            } else {
                                arrayList3.add(str);
                            }
                        }
                    }
                    if (arrayList3.size() > 0) {
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            this.allEngineWrapper.remove((String) it.next());
                        }
                    }
                    z2 = true;
                } else {
                    arrayList2 = null;
                    z2 = false;
                }
                if (size3 <= 0) {
                    sparseArrayClone = null;
                    z3 = false;
                    arrayList = arrayList2;
                    z = true;
                } else {
                    sparseArrayClone = this.nonTTPlayers.clone();
                    z3 = true;
                    arrayList = arrayList2;
                    z = true;
                }
            } else {
                sparseArrayClone = null;
                z = false;
                z2 = false;
                z3 = false;
            }
        }
        if (!z) {
            return;
        }
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        if (sparseArrayClone != null) {
            size2 = sparseArrayClone.size();
        } else {
            size2 = 0;
        }
        if (size + size2 < 1) {
            return;
        }
        if (arrayList == null || arrayList.size() == 0) {
            z2 = false;
        }
        ArrayList arrayList4 = new ArrayList();
        if (z2 && arrayList.size() > 0) {
            Iterator<TTVideoEngine> it2 = arrayList.iterator();
            boolean z4 = false;
            while (it2.hasNext()) {
                ArrayList<HashMap<String, Object>> arrayListCrosstalkHappen = it2.next().crosstalkHappen(arrayList, sparseArrayClone);
                if (z3 && !z4 && arrayListCrosstalkHappen != null && arrayListCrosstalkHappen.size() > 0) {
                    arrayList4.addAll(arrayListCrosstalkHappen);
                    z4 = true;
                }
            }
        }
        if (sparseArrayClone != null && sparseArrayClone.size() != 0) {
            ArrayList arrayList5 = new ArrayList();
            for (i = 0; i < sparseArrayClone.size(); i++) {
                C0IPE c0ipe = sparseArrayClone.get(sparseArrayClone.keyAt(i));
                if (c0ipe != null && c0ipe.LIZ.equals("live")) {
                    arrayList5.add(c0ipe);
                }
            }
            if (arrayList5.size() > 0) {
                Iterator it3 = arrayList5.iterator();
                while (it3.hasNext()) {
                    C0IPE c0ipe2 = (C0IPE) it3.next();
                    if (c0ipe2 != null) {
                        arrayList4.add(generateLiveCrosstalkMap(c0ipe2.LIZJ, c0ipe2.LIZIZ));
                    }
                }
                String strGenerateCrosstalkCallbackStr = generateCrosstalkCallbackStr(arrayList4);
                if (!TextUtils.isEmpty(strGenerateCrosstalkCallbackStr)) {
                    Intent intent = new Intent("com.bytedance.android.vodsdk.player.monitor.ACTION_CROSSTALK_DIDHAPPEN");
                    intent.putExtra("crosstalk_info_list", strGenerateCrosstalkCallbackStr);
                    try {
                        LocalBroadcastManager.getInstance(this.mContext).sendBroadcast(intent);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.ttv10", "cro3ch", "java/lang/Exception", ProfileManager.VERSION);
                        TTVideoEngineLog.w("TTVideoEngineMonitor", e.getMessage());
                    }
                }
            }
        }
    }

    public ArrayList<C0IPL> getAliveEngineInfo() {
        HashMap map;
        SparseArray<C0IPE> sparseArrayClone;
        TTVideoEngine tTVideoEngine;
        String subTag;
        ArrayList<C0IPL> arrayList = new ArrayList<>();
        try {
            synchronized (this) {
                map = new HashMap(this.allEngineWrapper);
                sparseArrayClone = this.nonTTPlayers.clone();
            }
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                C0IPM c0ipm = (C0IPM) map.get((String) it.next());
                if (c0ipm != null && (tTVideoEngine = c0ipm.LIZ.get()) != null && !tTVideoEngine.isReleased()) {
                    C0IPL c0ipl = new C0IPL();
                    c0ipl.LIZ = tTVideoEngine.getGroupID();
                    c0ipl.LIZIZ = tTVideoEngine.getHash();
                    c0ipl.LJI = tTVideoEngine.isMute();
                    c0ipl.LJII = tTVideoEngine.getVolume();
                    c0ipl.LIZJ = tTVideoEngine.getTag();
                    c0ipl.LJIIIZ = c0ipm.LIZLLL;
                    c0ipl.LJIIJ = c0ipm.LJ;
                    c0ipl.LJIIJJI = "TTEngine";
                    if (tTVideoEngine.getSubTag().isEmpty()) {
                        subTag = c0ipm.LIZLLL;
                    } else {
                        subTag = tTVideoEngine.getSubTag();
                    }
                    c0ipl.LIZLLL = subTag;
                    c0ipl.LJ = tTVideoEngine.getEnterFrom();
                    c0ipl.LJFF = tTVideoEngine.getPlaybackState();
                    c0ipl.LJIIIIZZ = tTVideoEngine.getIntOption(57);
                    c0ipl.LJIIL = false;
                    if (c0ipm.LIZJ > 0) {
                        c0ipl.LJIILIIL = (System.currentTimeMillis() - c0ipm.LIZJ) / 1000;
                    }
                    arrayList.add(c0ipl);
                }
            }
            for (int i = 0; i < sparseArrayClone.size(); i++) {
                C0IPE c0ipe = sparseArrayClone.get(sparseArrayClone.keyAt(i));
                if (c0ipe != null) {
                    C0IPL c0ipl2 = new C0IPL();
                    c0ipl2.LIZLLL = c0ipe.LIZJ;
                    c0ipl2.LJIIIZ = c0ipe.LJIIIZ;
                    c0ipl2.LJIIJ = c0ipe.LJIIJ;
                    int i2 = c0ipe.LJ;
                    if (i2 == 1) {
                        c0ipl2.LJFF = 1;
                    } else if (i2 == 2) {
                        c0ipl2.LJFF = 2;
                    } else if (i2 == 3) {
                        c0ipl2.LJFF = 0;
                    } else {
                        c0ipl2.LJFF = -1;
                    }
                    c0ipl2.LJII = c0ipe.LJI;
                    c0ipl2.LJIIJJI = c0ipe.LIZ;
                    String str = c0ipe.LIZLLL;
                    if (str != null && !str.equals("unknown") && !c0ipe.LIZLLL.isEmpty()) {
                        c0ipl2.LIZ = c0ipe.LIZLLL;
                    } else {
                        c0ipl2.LIZ = c0ipe.LJIIIIZZ;
                    }
                    c0ipl2.LJIIL = Objects.equals(c0ipe.LIZ, "live");
                    arrayList.add(c0ipl2);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv10", "getAliveEngineInfo", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.e("TTVideoEngineMonitor", e.getMessage());
        }
        return arrayList;
    }

    public void logAliveEngineInfo() {
        HashMap map;
        SparseArray<C0IPE> sparseArrayClone;
        TTVideoEngine tTVideoEngine;
        if (!PlayerSettingCenter.getEngineInstanceCountReport() || !TTVideoEngineLog.disableStringBuilderOptimize()) {
            return;
        }
        try {
            synchronized (this) {
                map = new HashMap(this.allEngineWrapper);
                sparseArrayClone = this.nonTTPlayers.clone();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("AliveEngineInfo:");
            sb.append(map.size() + this.nonTTPlayers.size());
            sb.append("[");
            sb.append("vod:[");
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                C0IPM c0ipm = (C0IPM) map.get((String) it.next());
                if (c0ipm != null && (tTVideoEngine = c0ipm.LIZ.get()) != null && !tTVideoEngine.isReleased()) {
                    sb.append(tTVideoEngine);
                    sb.append("#");
                    sb.append(tTVideoEngine.getHash());
                    sb.append('#');
                    sb.append(tTVideoEngine.getTag());
                    sb.append("#");
                    sb.append(tTVideoEngine.getSubTag());
                    sb.append("#");
                    sb.append(tTVideoEngine.getEnterFrom());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(tTVideoEngine.getStateStr());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(tTVideoEngine.getPlaybackStateStr());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            sb.append("],live:[");
            for (int i = 0; i < sparseArrayClone.size(); i++) {
                C0IPE c0ipe = sparseArrayClone.get(sparseArrayClone.keyAt(i));
                if (c0ipe != null) {
                    sb.append(c0ipe.LJIIIIZZ);
                    sb.append("#");
                    sb.append(c0ipe.LIZJ);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            sb.append(']');
            TTVideoEngineLog.i("TTVideoEngineMonitor", sb.toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv10", "logAliveEngineInfo", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.e("TTVideoEngineMonitor", e.getMessage());
        }
    }

    public void stopObserve(String str) {
        synchronized (this) {
            this.allEngineWrapper.remove(str);
            logAliveEngineInfo();
        }
    }

    public TTVideoEngineMonitor(Context context) {
        this.mContext = context.getApplicationContext();
        start();
    }

    public static String generateCrosstalkCallbackStr(ArrayList<HashMap<String, Object>> arrayList) {
        if (arrayList != null && arrayList.size() > 0) {
            try {
                return new JSONArray((Collection) arrayList).toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv10", "gecro3cal1str2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static TTVideoEngineMonitor getInstance(Context context) {
        if (instance == null) {
            synchronized (TTVideoEngineMonitor.class) {
                if (instance == null && context != null) {
                    instance = new TTVideoEngineMonitor(context);
                    TTVideoEngineLog.i("TTVideoEngineMonitor", "Construct TTVideoEngineMonitor");
                }
            }
        }
        return instance;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0IPH] */
    private void registerBroadcastReceiver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        if (PlayerSettingCenter.getCrosstalkCheckOtherPlayers()) {
            intentFilter.addAction("CrossTalkDetectPlayerStatusChangeNotification");
            intentFilter.addAction("com.bytedance.android.livesdk.player.monitor.ACTION_LIVE_PLAYER_PLAYING");
            intentFilter.addAction("com.bytedance.android.livesdk.player.monitor.ACTION_LIVE_PLAYER_STOP_OR_RELEASE");
        }
        if (intentFilter.countActions() > 0) {
            this.mCrosstalkReceiver = new BroadcastReceiver() { // from class: X.0IPH
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                public final void LIZ(Intent intent) {
                    int intExtra;
                    C0IPE c0ipe;
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground()) {
                        if (intent != null) {
                            if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                        } else {
                            return;
                        }
                    } else if (intent == null) {
                        return;
                    }
                    if (!TextUtils.isEmpty(intent.getAction()) && (intExtra = intent.getIntExtra("player_hash", -1)) != -1) {
                        String action = intent.getAction();
                        action.getClass();
                        switch (action.hashCode()) {
                            case -1620504154:
                                if (action.equals("com.bytedance.android.livesdk.player.monitor.ACTION_LIVE_PLAYER_STOP_OR_RELEASE")) {
                                    synchronized (this.LIZ) {
                                        this.LIZ.nonTTPlayers.remove(intExtra);
                                        this.LIZ.logAliveEngineInfo();
                                    }
                                    break;
                                }
                                break;
                            case -404776500:
                                if (action.equals("com.bytedance.android.livesdk.player.monitor.ACTION_LIVE_PLAYER_PLAYING")) {
                                    synchronized (this.LIZ) {
                                        if (this.LIZ.nonTTPlayers.get(intExtra) == null) {
                                            C0IPE c0ipe2 = new C0IPE();
                                            c0ipe2.LIZIZ = intExtra;
                                            this.LIZ.nonTTPlayers.put(intExtra, c0ipe2);
                                            c0ipe2.LIZ = "live";
                                            c0ipe2.LIZJ = intent.getStringExtra("tag");
                                            c0ipe2.LJI = intent.getFloatExtra("volume", 1.0f);
                                            c0ipe2.LJII = intent.getBooleanExtra("mute", false);
                                            c0ipe2.LJ = 1;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(intExtra);
                                            sb.append("");
                                            c0ipe2.LJIIIIZZ = StringBuilderCache.release(sb);
                                            c0ipe2.LJIIIZ = this.LIZ.getCurrentActivity();
                                            c0ipe2.LJIIJ = this.LIZ.getPrevActivity();
                                            this.LIZ.logAliveEngineInfo();
                                            break;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                break;
                            case 1746758365:
                                if (action.equals("CrossTalkDetectPlayerStatusChangeNotification")) {
                                    String stringExtra = intent.getStringExtra("player_type");
                                    if (stringExtra.isEmpty()) {
                                        return;
                                    }
                                    int intExtra2 = intent.getIntExtra("play_state", 0);
                                    synchronized (this.LIZ) {
                                        c0ipe = this.LIZ.nonTTPlayers.get(intExtra);
                                        if (intExtra2 == 1) {
                                            if (c0ipe == null) {
                                                c0ipe = new C0IPE();
                                                c0ipe.LIZIZ = intExtra;
                                                this.LIZ.nonTTPlayers.put(intExtra, c0ipe);
                                            }
                                        } else {
                                            if (c0ipe != null) {
                                                this.LIZ.nonTTPlayers.remove(intExtra);
                                            }
                                            c0ipe = null;
                                        }
                                    }
                                    if (c0ipe == null) {
                                        return;
                                    }
                                    c0ipe.LIZ = stringExtra;
                                    c0ipe.LJ = intExtra2;
                                    c0ipe.LJII = intent.getBooleanExtra("is_mute", false);
                                    c0ipe.LJFF = intent.getIntExtra("play_start_timestamp", -1);
                                    c0ipe.LJIIIZ = this.LIZ.getCurrentActivity();
                                    c0ipe.LJIIJ = this.LIZ.getPrevActivity();
                                    c0ipe.LIZJ = intent.getStringExtra("biz_tag");
                                    c0ipe.LJI = intent.getFloatExtra("volume", 100.0f);
                                    c0ipe.LIZLLL = intent.getStringExtra("play_source_id");
                                    this.LIZ.logAliveEngineInfo();
                                    break;
                                }
                                break;
                        }
                        int size = this.LIZ.nonTTPlayers.size();
                        TTVideoEngineMonitor tTVideoEngineMonitor = this.LIZ;
                        if (size + tTVideoEngineMonitor.playingCount >= 2) {
                            tTVideoEngineMonitor.postRunCrosstalkCheck();
                        }
                    }
                }
            };
            LocalBroadcastManager.getInstance(context).registerReceiver(this.mCrosstalkReceiver, intentFilter);
        }
    }

    private void unregisterBroadcastReceiver(Context context) {
        if (this.mCrosstalkReceiver != null) {
            try {
                LocalBroadcastManager.getInstance(context).unregisterReceiver(this.mCrosstalkReceiver);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv10", "unr1bro1rec4", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.w("TTVideoEngineMonitor", e.getMessage());
            }
            this.mCrosstalkReceiver = null;
        }
    }

    public static void enableCrosstalkCheck(Context context, boolean z) {
        getInstance(context);
    }

    public static HashMap<String, Object> generateLiveCrosstalkMap(String str, int i) {
        HashMap<String, Object> map = new HashMap<>();
        if (!TextUtils.isEmpty(str)) {
            map.put("tag", str);
        }
        map.put("islive", 1);
        map.put("player_hash", Integer.valueOf(i));
        return map;
    }

    private boolean isSubTagOrTagMatch(AutoReleaseConfig autoReleaseConfig, TTVideoEngine tTVideoEngine) {
        if (autoReleaseConfig.getSubtag().isEmpty() || !autoReleaseConfig.getSubtag().equals(tTVideoEngine.getSubTag())) {
            if (!autoReleaseConfig.getTag().isEmpty() && autoReleaseConfig.getTag().equals(tTVideoEngine.getTag())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void startObserve(String str, TTVideoEngine tTVideoEngine) {
        if (tTVideoEngine == null) {
            return;
        }
        C0IPM c0ipm = new C0IPM(tTVideoEngine);
        c0ipm.LIZJ = System.currentTimeMillis();
        synchronized (this) {
            this.allEngineWrapper.put(str, c0ipm);
            logAliveEngineInfo();
        }
        C1C7B.LIZ(new ARunnableS347S0100000_11(this, 43), false);
    }

    public void engineStateChange(String str, int i) {
        logAliveEngineInfo();
        boolean z = false;
        if (i != 1) {
            synchronized (this) {
                C0IPM c0ipm = this.allEngineWrapper.get(str);
                if (c0ipm != null) {
                    c0ipm.LIZJ = System.currentTimeMillis();
                    if (!TTVideoEngine.sEngineCrosstalkCheck) {
                        return;
                    }
                    if (c0ipm.LIZIZ) {
                        c0ipm.LIZIZ = false;
                        this.playingCount--;
                    }
                }
                return;
            }
        }
        synchronized (this) {
            C0IPM c0ipm2 = this.allEngineWrapper.get(str);
            if (c0ipm2 != null) {
                c0ipm2.LIZJ = System.currentTimeMillis();
                if (!TTVideoEngine.sEngineCrosstalkCheck) {
                    return;
                }
                if (!c0ipm2.LIZIZ) {
                    c0ipm2.LIZIZ = true;
                    this.playingCount++;
                    if (this.playingCount + this.nonTTPlayers.size() >= 2) {
                        z = true;
                    }
                }
            }
            if (z) {
                postRunCrosstalkCheck();
            }
        }
    }

    public void updateEngineCurActivtyProp(String str, String str2, String str3) {
        synchronized (this) {
            C0IPM c0ipm = this.allEngineWrapper.get(str);
            if (c0ipm != null) {
                c0ipm.LIZLLL = str2;
                c0ipm.LJ = str3;
            }
        }
    }

    private boolean shouldReleaseEngine(TTVideoEngine tTVideoEngine, C0IPM c0ipm, AutoReleaseRule autoReleaseRule) {
        if (autoReleaseRule.getPlayState() == tTVideoEngine.getPlaybackState() && !c0ipm.LIZLLL.equals(C0I2A.LIZ()) && autoReleaseRule.getIdleTime() > 0 && c0ipm.LIZJ > 0 && (System.currentTimeMillis() - c0ipm.LIZJ) / 1000 >= autoReleaseRule.getIdleTime()) {
            return true;
        }
        return false;
    }
}
