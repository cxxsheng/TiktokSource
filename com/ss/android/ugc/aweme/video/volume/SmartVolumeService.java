package com.ss.android.ugc.aweme.video.volume;

import X.C1232350i46;
import X.C13K8;
import X.C13MR;
import X.C13MT;
import X.C13MV;
import X.C13TF;
import X.C20059413Tx;
import android.media.AudioManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.ISmartVolumeAdjustService;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartVolumeService;
import com.ss.android.ugc.aweme.video.config.IPlayerExperiment;
import com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes36.dex */
public class SmartVolumeService implements ISmartVolumeService, C13TF {
    public AudioManager audioManager;
    public final Handler handler;
    public final HandlerThread handlerThread;
    public ISmartVolumeAdjustService service = (ISmartVolumeAdjustService) InjectedConfigManager.getConfig(ISmartVolumeAdjustService.class);
    public IPlayerExperiment playerExperiment = (IPlayerExperiment) InjectedConfigManager.getConfig(IPlayerExperiment.class);
    public final ConcurrentHashMap<String, C13MR> sceneMap = new ConcurrentHashMap<>();

    @Override // X.C13TF
    public void onAddMediaList(String str, List<SimVideoUrlModel> list, boolean z) {
    }

    private int checkHeadSetPluggedIn() {
        try {
            if (this.audioManager == null) {
                this.audioManager = (AudioManager) C20059413Tx.LIZ.getSystemService("audio");
            }
            if (!this.audioManager.isWiredHeadsetOn() && !this.audioManager.isBluetoothScoOn()) {
                if (!this.audioManager.isBluetoothA2dpOn()) {
                    return 0;
                }
                return 1;
            }
            return 1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.vol.sma70", "chhea1seplu3in", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    private boolean enableAdjustWhenLowPower() {
        IPowerThermalTransmitter powerThermalTransmitter = ISimPlayerService.CC.get().getPowerThermalTransmitter();
        C13K8 feedSmartVolumeLowPower = PlayerSettingCenter.getFeedSmartVolumeLowPower();
        if (feedSmartVolumeLowPower.LIZIZ() && feedSmartVolumeLowPower.LJI() != 1 && checkHeadSetPluggedIn() == 0 && powerThermalTransmitter != null) {
            if (powerThermalTransmitter.LJ() >= PlayerSettingCenter.getLowPowerThresholdPowerMode().intValue() || powerThermalTransmitter.LJIIJ() >= PlayerSettingCenter.getLowPowerThresholdThermal().intValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public SmartVolumeService() {
        HandlerThread handlerThread = ThreadUtil.getHandlerThread("SmartVolumeService");
        this.handlerThread = handlerThread;
        final Looper looper = handlerThread.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.13MS
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                if (!PlayerSettingCenter.getEnableAudioSceneCache()) {
                }
                C13MV c13mv = (C13MV) message.obj;
                switch (message.what) {
                    case 1:
                        this.r.moveToSceneInternal(c13mv);
                        break;
                    case 2:
                        this.r.destroySceneInternal(c13mv);
                        break;
                    case 3:
                        this.r.addMediaListInternal(c13mv);
                        break;
                    case 4:
                        this.r.removeMediaInternal(c13mv);
                        break;
                    case 5:
                        this.r.insertMediaInternal(c13mv);
                        break;
                    case 6:
                        this.r.moveMediaInternal(c13mv);
                        break;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "SmartVolumeService_<init>_handler");
        this.handler = transmitHandler;
        if (PlayerSettingCenter.getEnableAudioSceneCache()) {
            ((CopyOnWriteArrayList) C1232350i46.LIZ.LJII).add(this);
        }
    }

    @Override // X.C13TF
    public void onDestroyScene(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        C13MV c13mv = new C13MV();
        c13mv.LIZ = str;
        messageObtain.obj = c13mv;
        this.handler.sendMessage(messageObtain);
    }

    @Override // X.C13TF
    public void onMoveToScene(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        C13MV c13mv = new C13MV();
        c13mv.LIZ = str;
        messageObtain.obj = c13mv;
        this.handler.sendMessage(messageObtain);
    }

    public void destroySceneInternal(C13MV c13mv) {
        if (c13mv != null && !TextUtils.isEmpty(c13mv.LIZ)) {
            C13MR c13mr = this.sceneMap.get(c13mv.LIZ);
            if (c13mr != null) {
                c13mr.LIZ.clear();
                ((ConcurrentHashMap) c13mr.LIZIZ).clear();
            }
            this.sceneMap.remove(c13mv.LIZ);
        }
    }

    public void moveToSceneInternal(C13MV c13mv) {
        if (c13mv == null || TextUtils.isEmpty(c13mv.LIZ) || this.sceneMap.containsKey(c13mv.LIZ)) {
            return;
        }
        this.sceneMap.put(c13mv.LIZ, new C13MR());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addMediaListInternal(X.C13MV r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L7e
            java.lang.String r0 = r6.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L7e
            java.util.List<com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel> r0 = r6.LIZIZ
            if (r0 == 0) goto L7e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L7e
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.13MR> r1 = r5.sceneMap
            java.lang.String r0 = r6.LIZ
            java.lang.Object r4 = r1.get(r0)
            X.13MR r4 = (X.C13MR) r4
            if (r4 != 0) goto L2e
            X.13MR r4 = new X.13MR
            r4.<init>()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.13MR> r1 = r5.sceneMap
            java.lang.String r0 = r6.LIZ
            r1.put(r0, r4)
        L2e:
            java.util.List<com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel> r0 = r6.LIZIZ
            if (r0 == 0) goto L7e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L7e
            java.util.List<X.13MT> r0 = r4.LIZ
            int r3 = r0.size()
            boolean r0 = r6.LIZJ
            if (r0 == 0) goto L7f
            java.util.List<X.13MT> r0 = r4.LIZ
            r0.clear()
            java.util.Map<java.lang.String, X.13MT> r0 = r4.LIZIZ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            r0.clear()
            r3 = 0
        L51:
            r0 = 0
        L52:
            java.util.List<com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel> r1 = r6.LIZIZ
            java.util.List r2 = X.C13MR.LIZJ(r1)
            java.util.List<X.13MT> r1 = r4.LIZ
            r1.addAll(r2)
            if (r0 == 0) goto L73
            java.util.List<X.13MT> r1 = r4.LIZ
            java.lang.Object r1 = r1.get(r3)
            X.13MT r1 = (X.C13MT) r1
            r0.LJI = r1
            java.util.List<X.13MT> r1 = r4.LIZ
            java.lang.Object r1 = r1.get(r3)
            X.13MT r1 = (X.C13MT) r1
            r1.LJFF = r0
        L73:
            java.util.List<X.13MT> r0 = r4.LIZ
            int r0 = r0.size()
            int r0 = r0 + (-1)
            r4.LIZIZ(r3, r0)
        L7e:
            return
        L7f:
            if (r3 <= 0) goto L51
            java.util.List<X.13MT> r1 = r4.LIZ
            int r0 = r3 + (-1)
            java.lang.Object r0 = r1.get(r0)
            X.13MT r0 = (X.C13MT) r0
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.volume.SmartVolumeService.addMediaListInternal(X.13MV):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void insertMediaInternal(C13MV c13mv) {
        List<SimVideoUrlModel> list;
        List<SimVideoUrlModel> list2;
        C13MT c13mt;
        if (c13mv != null && !TextUtils.isEmpty(c13mv.LIZ) && (list = c13mv.LIZIZ) != null && !((ArrayList) list).isEmpty()) {
            C13MR c13mr = this.sceneMap.get(c13mv.LIZ);
            if (c13mr == null) {
                c13mr = new C13MR();
                this.sceneMap.put(c13mv.LIZ, c13mr);
            }
            if (c13mv.LIZLLL >= 0 && (list2 = c13mv.LIZIZ) != null && !((ArrayList) list2).isEmpty() && c13mv.LIZLLL <= ((ArrayList) c13mv.LIZIZ).size()) {
                List listLIZJ = C13MR.LIZJ(c13mv.LIZIZ);
                int i = c13mv.LIZLLL;
                C13MT c13mt2 = null;
                if (i > 0) {
                    c13mt = c13mr.LIZ.get(i - 1);
                } else {
                    c13mt = null;
                }
                if (c13mv.LIZLLL < ((ArrayList) c13mv.LIZIZ).size()) {
                    c13mt2 = c13mr.LIZ.get(c13mv.LIZLLL);
                }
                if (c13mt != null) {
                    c13mt.LJI = (C13MT) ((ArrayList) listLIZJ).get(0);
                }
                ArrayList arrayList = (ArrayList) listLIZJ;
                ((C13MT) arrayList.get(0)).LJFF = c13mt;
                if (c13mt2 != null) {
                    ((C13MT) arrayList.get(arrayList.size() - 1)).LJI = c13mt2;
                    c13mt2.LJFF = (C13MT) arrayList.get(arrayList.size() - 1);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    c13mr.LIZ.add(c13mv.LIZLLL + i2, arrayList.get(i2));
                }
                c13mr.LIZIZ(c13mv.LIZLLL, (((ArrayList) c13mv.LIZIZ).size() + r1) - 1);
            }
        }
    }

    public void moveMediaInternal(C13MV c13mv) {
        int i;
        int i2;
        C13MT c13mt;
        C13MT c13mt2;
        C13MT c13mt3;
        if (c13mv != null && !TextUtils.isEmpty(c13mv.LIZ)) {
            C13MR c13mr = this.sceneMap.get(c13mv.LIZ);
            if (c13mr == null) {
                c13mr = new C13MR();
                this.sceneMap.put(c13mv.LIZ, c13mr);
            }
            int i3 = c13mv.LIZLLL;
            if (i3 >= 0 && i3 <= c13mr.LIZ.size() && (i = c13mv.LJFF) >= 0 && i <= c13mr.LIZ.size() && (i2 = c13mv.LIZLLL) != c13mv.LJFF) {
                C13MT c13mt4 = c13mr.LIZ.get(i2);
                int i4 = c13mv.LIZLLL;
                C13MT c13mt5 = null;
                if (i4 > 0) {
                    c13mt = c13mr.LIZ.get(i4 - 1);
                } else {
                    c13mt = null;
                }
                if (c13mv.LIZLLL < c13mr.LIZ.size() - 1) {
                    c13mt2 = c13mr.LIZ.get(c13mv.LIZLLL + 1);
                } else {
                    c13mt2 = null;
                }
                c13mr.LIZ.remove(c13mv.LIZLLL);
                if (c13mt != null) {
                    c13mt.LJI = c13mt2;
                }
                if (c13mt2 != null) {
                    c13mt2.LJFF = c13mt;
                }
                c13mr.LIZ.add(c13mv.LJFF, c13mt4);
                int i5 = c13mv.LJFF;
                if (i5 > 0) {
                    c13mt3 = c13mr.LIZ.get(i5 - 1);
                } else {
                    c13mt3 = null;
                }
                if (c13mv.LJFF < c13mr.LIZ.size() - 1) {
                    c13mt5 = c13mr.LIZ.get(c13mv.LJFF + 1);
                }
                c13mt4.LJFF = c13mt3;
                c13mt4.LJI = c13mt5;
                if (c13mt3 != null) {
                    c13mt3.LJI = c13mt4;
                }
                if (c13mt5 != null) {
                    c13mt5.LJFF = c13mt4;
                }
            }
        }
    }

    public void removeMediaInternal(C13MV c13mv) {
        C13MT c13mt;
        C13MT c13mt2;
        if (c13mv != null && !TextUtils.isEmpty(c13mv.LIZ)) {
            C13MR c13mr = this.sceneMap.get(c13mv.LIZ);
            if (c13mr == null) {
                this.sceneMap.put(c13mv.LIZ, new C13MR());
                return;
            }
            if (c13mv.LIZLLL >= 0 && c13mv.LJ > 0 && !c13mr.LIZ.isEmpty()) {
                int i = c13mv.LIZLLL;
                int i2 = c13mv.LJ;
                if (i > 0) {
                    c13mt = c13mr.LIZ.get(i - 1);
                } else {
                    c13mt = null;
                }
                int i3 = i2 + i;
                if (i3 >= c13mr.LIZ.size()) {
                    c13mt2 = null;
                } else {
                    c13mt2 = c13mr.LIZ.get(i3);
                }
                for (int i4 = i; i4 < c13mr.LIZ.size() && i4 < i3; i4++) {
                    c13mr.LIZ.get(i4).LJI = null;
                    c13mr.LIZ.get(i4).LJFF = null;
                }
                if (c13mt2 == null) {
                    c13mr.LIZ = c13mr.LIZ.subList(0, i);
                    if (c13mt != null) {
                        c13mt.LJI = null;
                        return;
                    }
                    return;
                }
                c13mr.LIZ.subList(i, i3).clear();
                if (c13mt != null) {
                    c13mt.LJI = c13mt2;
                }
                c13mt2.LJFF = c13mt;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010f  */
    @Override // com.ss.android.ugc.aweme.player.sdk.smart.ISmartVolumeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float getTargetLoudness(java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.volume.SmartVolumeService.getTargetLoudness(java.lang.String, java.lang.String):float");
    }

    @Override // X.C13TF
    public void onMoveMedia(String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 6;
        C13MV c13mv = new C13MV();
        c13mv.LIZ = str;
        c13mv.LJFF = i2;
        messageObtain.obj = c13mv;
        this.handler.sendMessage(messageObtain);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.ISmartVolumeService
    public void addMediaList(String str, List<SimVideoUrlModel> list, boolean z) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            C13MV c13mv = new C13MV();
            c13mv.LIZ = str;
            c13mv.LIZIZ = new ArrayList(list);
            c13mv.LIZJ = z;
            messageObtain.obj = c13mv;
            this.handler.sendMessage(messageObtain);
        }
    }

    @Override // X.C13TF
    public void onInsertMedia(String str, int i, List<SimVideoUrlModel> list) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 5;
            C13MV c13mv = new C13MV();
            c13mv.LIZ = str;
            c13mv.LIZIZ = new ArrayList(list);
            c13mv.LIZLLL = i;
            messageObtain.obj = c13mv;
            this.handler.sendMessage(messageObtain);
        }
    }

    @Override // X.C13TF
    public void onRemoveMedia(String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        C13MV c13mv = new C13MV();
        c13mv.LIZ = str;
        c13mv.LIZLLL = i;
        c13mv.LJ = i2;
        messageObtain.obj = c13mv;
        this.handler.sendMessage(messageObtain);
    }
}
