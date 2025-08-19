package com.bytedance.android.livesdk.tetris;

import X.C1621630sBy;
import X.RunnableC1586510rHK;
import X.RunnableC1586520rHL;
import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.tetris.MoveDownMaskManager;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MoveDownMaskManager implements Observer<KVData> {

    /* renamed from: m, reason: collision with root package name */
    public static final int f6911m = C1621630sBy.LIZJ(55.0f);
    public static final int n = C1621630sBy.LIZJ(28.0f);
    public static final int o = C1621630sBy.LIZJ(15.0f);
    public final DataCenter a;
    public final Handler b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final RunnableC1586510rHK j;
    public boolean k;
    public final RunnableC1586520rHL l;

    public enum UpdateSource {
        EnterAnimPlayingStateChange,
        EnterAnimVisibleStateChange,
        GiftTrayPlayingStateChange,
        GiftTrayVisibleStateChange,
        MaxMaskLengthChange
    }

    public final void LIZIZ(int i) {
        if (i == this.e) {
            return;
        }
        int iLIZ = LIZ(this, 0, 31);
        int iLIZ2 = LIZ(this, i, 30);
        this.e = i;
        if (iLIZ2 < iLIZ) {
            this.b.postDelayed(this.l, 300L);
            this.k = true;
        } else {
            LIZJ(UpdateSource.GiftTrayPlayingStateChange);
        }
    }

    public final void LIZJ(UpdateSource updateSource) {
        int iLIZ = LIZ(this, 0, 31);
        if (iLIZ != this.d) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1003;
            float f = iLIZ;
            if (iLIZ > 0) {
                f += o;
            }
            messageObtain.obj = Float.valueOf(f);
            this.b.sendMessage(messageObtain);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Mask changed cause of ");
            sb.append(updateSource.name());
            sb.append(", old length: ");
            sb.append(this.d);
            sb.append(", new length: ");
            sb.append(iLIZ);
            ALogger.i("MoveDownMaskManager", StringBuilderCache.release(sb));
            this.d = iLIZ;
            this.k = false;
            this.i = false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i;
        int i2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            Object obj2 = null;
            switch (key.hashCode()) {
                case -148972461:
                    if (key.equals("data_enter_anim_showing")) {
                        Object data = kVData.getData();
                        if (data instanceof Boolean) {
                            obj2 = data;
                        }
                        Boolean bool = (Boolean) obj2;
                        if (bool != null && this.f != (zBooleanValue3 = bool.booleanValue())) {
                            this.f = zBooleanValue3;
                            if (!zBooleanValue3) {
                                this.b.postDelayed(this.j, 300L);
                                this.i = true;
                                break;
                            } else {
                                LIZJ(UpdateSource.EnterAnimPlayingStateChange);
                                break;
                            }
                        }
                    }
                    break;
                case 449264114:
                    if (key.equals("data_gift_tray_visiable")) {
                        Object data2 = kVData.getData();
                        if (data2 instanceof Boolean) {
                            obj2 = data2;
                        }
                        Boolean bool2 = (Boolean) obj2;
                        if (bool2 != null && this.h != (zBooleanValue2 = bool2.booleanValue())) {
                            this.h = zBooleanValue2;
                            LIZJ(UpdateSource.GiftTrayVisibleStateChange);
                            break;
                        }
                    }
                    break;
                case 1599126101:
                    if (key.equals("data_enter_anim_visiable")) {
                        Object data3 = kVData.getData();
                        if (data3 instanceof Boolean) {
                            obj2 = data3;
                        }
                        Boolean bool3 = (Boolean) obj2;
                        if (bool3 != null && this.g != (zBooleanValue = bool3.booleanValue())) {
                            this.g = zBooleanValue;
                            LIZJ(UpdateSource.EnterAnimVisibleStateChange);
                            break;
                        }
                    }
                    break;
                case 1755014242:
                    if (key.equals("cmd_bottom_gift_tray_busy")) {
                        Boolean bool4 = Boolean.FALSE;
                        Object data4 = kVData.getData();
                        if (data4 instanceof Boolean) {
                            obj2 = data4;
                        }
                        Boolean bool5 = (Boolean) obj2;
                        if (bool5 != null) {
                            bool4 = bool5;
                        }
                        if (bool4.booleanValue()) {
                            i2 = this.e | 1;
                        } else {
                            i2 = this.e & (-2);
                        }
                        LIZIZ(i2);
                        break;
                    }
                    break;
                case 2018820194:
                    if (key.equals("cmd_top_gift_tray_busy")) {
                        Object data5 = kVData.getData();
                        if (data5 instanceof Boolean) {
                            obj2 = data5;
                        }
                        Boolean bool6 = (Boolean) obj2;
                        if (bool6 != null) {
                            if (bool6.booleanValue()) {
                                i = this.e | 2;
                            } else {
                                i = this.e & (-3);
                            }
                            LIZIZ(i);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0rHK] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0rHL] */
    public MoveDownMaskManager(DataCenter dataCenter, WeakHandler mainHandler) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        this.a = dataCenter;
        this.b = mainHandler;
        dataCenter.observe("cmd_bottom_gift_tray_busy", this);
        dataCenter.observe("cmd_top_gift_tray_busy", this);
        dataCenter.observe("data_enter_anim_showing", this);
        dataCenter.observe("data_gift_tray_visiable", this);
        dataCenter.observe("data_enter_anim_visiable", this);
        this.g = true;
        this.h = true;
        this.j = new Runnable() { // from class: X.0rHK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MoveDownMaskManager moveDownMaskManager = this.a;
                if (moveDownMaskManager.i) {
                    moveDownMaskManager.LIZJ(MoveDownMaskManager.UpdateSource.EnterAnimPlayingStateChange);
                    this.a.i = false;
                }
            }
        };
        this.l = new Runnable() { // from class: X.0rHL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MoveDownMaskManager moveDownMaskManager = this.a;
                if (moveDownMaskManager.k) {
                    moveDownMaskManager.LIZJ(MoveDownMaskManager.UpdateSource.GiftTrayPlayingStateChange);
                    this.a.k = false;
                }
            }
        };
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0031, code lost:
    
        if (r7 != 3) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(com.bytedance.android.livesdk.tetris.MoveDownMaskManager r6, int r7, int r8) {
        /*
            r0 = r8 & 1
            if (r0 == 0) goto L6
            int r7 = r6.e
        L6:
            r0 = r8 & 2
            r5 = 0
            if (r0 == 0) goto L49
            boolean r4 = r6.h
        Ld:
            r0 = r8 & 4
            if (r0 == 0) goto L47
            boolean r3 = r6.f
        L13:
            r0 = r8 & 8
            if (r0 == 0) goto L45
            boolean r2 = r6.g
        L19:
            r0 = r8 & 16
            if (r0 == 0) goto L43
            int r1 = r6.c
        L1f:
            r6.getClass()
            if (r3 == 0) goto L26
            if (r2 != 0) goto L38
        L26:
            if (r1 == 0) goto L38
            if (r4 == 0) goto L33
            r0 = 1
            if (r7 == r0) goto L3f
            r0 = 2
            if (r7 == r0) goto L39
            r0 = 3
            if (r7 == r0) goto L3f
        L33:
            r1 = 0
        L34:
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r5)
        L38:
            return r1
        L39:
            int r0 = com.bytedance.android.livesdk.tetris.MoveDownMaskManager.n
            int r1 = r1 - r0
            int r0 = com.bytedance.android.livesdk.tetris.MoveDownMaskManager.f6911m
            goto L41
        L3f:
            int r0 = com.bytedance.android.livesdk.tetris.MoveDownMaskManager.n
        L41:
            int r1 = r1 - r0
            goto L34
        L43:
            r1 = 0
            goto L1f
        L45:
            r2 = 0
            goto L19
        L47:
            r3 = 0
            goto L13
        L49:
            r4 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.tetris.MoveDownMaskManager.LIZ(com.bytedance.android.livesdk.tetris.MoveDownMaskManager, int, int):int");
    }
}
