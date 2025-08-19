package com.ss.android.vesdk;

import X.C0R6G;
import X.C1762960vrv;
import X.C1763160vsF;
import X.C1763750vtC;
import X.C1763840vtL;
import X.C1765120vvP;
import X.InterfaceC1763660vt3;
import X.InterfaceC1763680vt5;
import X.InterfaceC1763810vtI;
import X.InterfaceC1763880vtP;
import com.ss.android.ttve.model.VEAudioDeviceType;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.audio.VEAudioCaptureListener;
import com.ss.android.vesdk.audio.VEAudioSample;

/* loaded from: classes30.dex */
public class VEAudioCapture implements InterfaceC1763880vtP {
    public C1763840vtL audioRecord;
    public C1763750vtC<InterfaceC1763680vt5> mCaptureListeners = new C1763750vtC<>();
    public InterfaceC1763660vt3 mAudioDeviceListener = null;

    public void clean() {
        this.mCaptureListeners.LIZIZ();
    }

    public int getMicState() {
        return this.audioRecord.LIZ;
    }

    public void onBackGround() {
        this.audioRecord.LIZIZ = true;
    }

    public void onForeGround() {
        this.audioRecord.LIZIZ = false;
    }

    public void release() {
        release(null);
    }

    public int start() {
        return start(null);
    }

    public int stop() {
        return stop(null);
    }

    public VEAudioCapture() {
        C1763840vtL c1763840vtL = new C1763840vtL();
        this.audioRecord = c1763840vtL;
        c1763840vtL.LJI = new InterfaceC1763810vtI() { // from class: X.0vt4
            @Override // X.InterfaceC1763810vtI
            public final void onReceive(VEAudioSample vEAudioSample) {
                for (InterfaceC1763680vt5 interfaceC1763680vt5 : this.LIZ.mCaptureListeners.LIZJ()) {
                    if (interfaceC1763680vt5 == null) {
                        C1765120vvP.LIZJ("VEAudioCapture", "onReceive error listener is null");
                    } else if (interfaceC1763680vt5 instanceof VEAudioCaptureListener) {
                        ((VEAudioCaptureListener) interfaceC1763680vt5).onReceive(vEAudioSample);
                    }
                }
            }

            @Override // X.InterfaceC1763810vtI
            public final void LIZ(int i, int i2, Object obj) {
                for (InterfaceC1763680vt5 interfaceC1763680vt5 : this.LIZ.mCaptureListeners.LIZJ()) {
                    if (interfaceC1763680vt5 == null) {
                        C1765120vvP.LIZJ("VEAudioCapture", "onInfo error listener is null");
                    } else {
                        interfaceC1763680vt5.onInfo(i, i2, 0.0d, obj);
                    }
                }
            }

            @Override // X.InterfaceC1763810vtI
            public final void onError(int i, int i2, String str) {
                for (InterfaceC1763680vt5 interfaceC1763680vt5 : this.LIZ.mCaptureListeners.LIZJ()) {
                    if (interfaceC1763680vt5 == null) {
                        C1765120vvP.LIZJ("VEAudioCapture", "onError error listener is null");
                    } else {
                        interfaceC1763680vt5.onError(i, i2, str);
                    }
                }
            }
        };
    }

    public void setAudioDeviceChangeListener(InterfaceC1763660vt3 interfaceC1763660vt3) {
        this.mAudioDeviceListener = interfaceC1763660vt3;
    }

    public boolean removeCaptureListener(VEAudioCaptureListener vEAudioCaptureListener) {
        return this.mCaptureListeners.LJ(vEAudioCaptureListener);
    }

    public boolean removeStateListener(InterfaceC1763680vt5 interfaceC1763680vt5) {
        return this.mCaptureListeners.LJ(interfaceC1763680vt5);
    }

    @Override // X.InterfaceC1763880vtP
    public int start(Object obj) {
        return this.audioRecord.start(obj);
    }

    @Override // X.InterfaceC1763880vtP
    public int stop(Object obj) {
        return this.audioRecord.stop(obj);
    }

    @Override // X.InterfaceC1763880vtP
    public void release(Object obj) {
        this.audioRecord.release(obj);
    }

    public static boolean isSupportEarBack(C0R6G c0r6g) {
        if (c0r6g == null || c0r6g.LIZ != VEAudioDeviceType.WIRED || !VEConfigCenter.getInstance().getValue("ve_enable_common_earback", true).booleanValue()) {
            return false;
        }
        return true;
    }

    public boolean addCaptureListener(VEAudioCaptureListener vEAudioCaptureListener) {
        if (vEAudioCaptureListener == null) {
            C1765120vvP.LIZJ("VEAudioCapture", "addCaptureListener error listener is null!!!");
            return false;
        }
        this.audioRecord.LJ = vEAudioCaptureListener;
        return this.mCaptureListeners.LIZ(vEAudioCaptureListener);
    }

    public boolean addStateListener(InterfaceC1763680vt5 interfaceC1763680vt5) {
        if (interfaceC1763680vt5 == null) {
            C1765120vvP.LIZJ("VEAudioCapture", "addStateListener error listener is null!!!");
            return false;
        }
        this.audioRecord.LJ = interfaceC1763680vt5;
        return this.mCaptureListeners.LIZ(interfaceC1763680vt5);
    }

    @Override // X.InterfaceC1763880vtP
    public int init(VEAudioCaptureSettings vEAudioCaptureSettings) {
        VEAudioCaptureSettings.Builder builder = new VEAudioCaptureSettings.Builder(vEAudioCaptureSettings);
        builder.setAudioSource(VEConfigCenter.getInstance().getValue("ve_audio_source_type", 1));
        this.audioRecord.init(builder.build());
        return 0;
    }

    public void setAudioDevice(C0R6G c0r6g) {
        boolean z;
        if (c0r6g == null) {
            return;
        }
        this.audioRecord.LJIIZILJ = c0r6g;
        InterfaceC1763660vt3 interfaceC1763660vt3 = this.mAudioDeviceListener;
        if (interfaceC1763660vt3 != null) {
            VEAudioDeviceType vEAudioDeviceType = c0r6g.LIZ;
            C1762960vrv c1762960vrv = ((C1763160vsF) interfaceC1763660vt3).LIZ.LIZ;
            if (vEAudioDeviceType == VEAudioDeviceType.DEFAULT) {
                z = true;
            } else {
                z = false;
            }
            c1762960vrv.getClass();
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setBool("DefaultAudioDevice", z);
            tEBundleObtain.setInt("effectInterfaceName", 47);
            c1762960vrv.a.callEffectInterface(tEBundleObtain);
        }
    }
}
