package com.ss.android.ugc.gamora.recorder.earback;

import X.C0R1H;
import X.C0R5I;
import X.C0R6G;
import X.C0RTF;
import X.C1339120kqJ;
import X.C1G59;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C697690RIe;
import X.C700720RTv;
import X.C739390Ssg;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC685190QnS;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ttve.model.VEAudioDeviceType;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.recorder.earback.EarBackLogicComponent;
import com.ss.android.vesdk.VEAudioCapture;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.audio.VEAudioCaptureListener;
import com.ss.android.vesdk.audio.VEAudioSample;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class EarBackLogicComponent extends LogicComponent<InterfaceC685190QnS> implements InterfaceC685190QnS, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Lazy d;
    public final C680150QfK e;
    public final EarBackLogicComponent f;
    public final Keva g;
    public final C694510R5y<C0R5I> h;
    public Boolean i;
    public volatile boolean j;
    public final Lazy k;
    public final C697690RIe l;

    /* renamed from: m, reason: collision with root package name */
    public final EarBackLogicComponent$veAudioCaptureListener$1 f13997m;

    @Override // X.InterfaceC685190QnS
    public final C694510R5y<C0R5I> FF0() {
        return this.h;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC692890Qzs s0() {
        return (InterfaceC692890Qzs) this.e.getValue(this, n[2]);
    }

    @Override // X.InterfaceC685190QnS
    public final boolean QP() {
        Boolean bool = this.i;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        boolean z = this.g.getBoolean("ear_back_on", false);
        this.i = Boolean.valueOf(z);
        return z;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EarBackLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EarBackLogicComponent.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EarBackLogicComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC685190QnS
    public final boolean UM() {
        VEAudioDeviceType vEAudioDeviceType;
        if (!((ShortVideoContext) this.b.getValue(this, n[0])).LJJIIJ()) {
            return false;
        }
        boolean z = C700720RTv.LJFF;
        boolean z2 = C700720RTv.LJ;
        if (!z) {
            vEAudioDeviceType = VEAudioDeviceType.DEFAULT;
        } else if (z2) {
            vEAudioDeviceType = VEAudioDeviceType.BLUETOOTH;
        } else {
            vEAudioDeviceType = VEAudioDeviceType.WIRED;
        }
        if (!VEAudioCapture.isSupportEarBack(new C0R6G(vEAudioDeviceType))) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = n;
        if (((ShortVideoContext) c680150QfK.getValue(this, kPropertyArr[0])).LJJIIJ()) {
            C697690RIe listener = this.l;
            Intrinsics.checkNotNullParameter(listener, "listener");
            C700720RTv.LJIIIIZZ.remove(listener);
            C700720RTv.LIZIZ(C2274291DtI.LJ(this));
            C700720RTv.LIZ(this.l);
            ((C0R1H) this.c.getValue(this, kPropertyArr[1])).l0().getAudioController().addAudioCaptureListener(this.f13997m);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Object objLJII = this.a.LJII(null, Intent.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        Intent intent = (Intent) objLJII;
        if (intent.getBooleanExtra("extra_recreate_record_activity", false) && intent.getBooleanExtra("is_duet_sing", false)) {
            C700720RTv.LJIIIZ = true;
        }
        C700720RTv.LIZJ();
        ((C0R1H) this.c.getValue(this, n[1])).l0().getAudioController().removeAudioCaptureListener(this.f13997m);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0RIe] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.gamora.recorder.earback.EarBackLogicComponent$veAudioCaptureListener$1] */
    public EarBackLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1228));
        this.e = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.f = this;
        Keva repo = Keva.getRepo("record_ear_back");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.g = repo;
        this.h = new C694510R5y<>();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1227));
        this.l = new C0RTF() { // from class: X.0RIe
            @Override // X.C0RTF
            public final void LIZ(boolean z) {
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ktv-syz onHeadsetUnPlug, wireless=");
                sb.append(z);
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                this.LIZ.t0(false, z);
                EarBackLogicComponent earBackLogicComponent = this.LIZ;
                if (!((ShortVideoContext) earBackLogicComponent.b.getValue(earBackLogicComponent, EarBackLogicComponent.n[0])).LJJIIJ()) {
                    return;
                }
                this.LIZ.s0().a81(new C0R50("on headset unplug"));
                this.LIZ.h.LJI(new C0R5I(3));
                ((ICaptureSessionProtoService) this.LIZ.d.getValue()).getMediaController().LJJLIIIJJI(false);
            }

            @Override // X.C0RTF
            public final void LIZIZ(boolean z) {
                VEAudioDeviceType vEAudioDeviceType;
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ktv-syz onHeadsetPlug, wireless=");
                sb.append(z);
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                int i = 1;
                this.LIZ.t0(true, z);
                EarBackLogicComponent earBackLogicComponent = this.LIZ;
                boolean z2 = false;
                if (!((ShortVideoContext) earBackLogicComponent.b.getValue(earBackLogicComponent, EarBackLogicComponent.n[0])).LJJIIJ()) {
                    return;
                }
                if (z) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114fad, C2274291DtI.LJ(this.LIZ));
                } else {
                    this.LIZ.j = true;
                }
                this.LIZ.s0().a81(new C0R50("on headset plug"));
                this.LIZ.getClass();
                if (z) {
                    vEAudioDeviceType = VEAudioDeviceType.BLUETOOTH;
                } else {
                    vEAudioDeviceType = VEAudioDeviceType.WIRED;
                }
                if (VEAudioCapture.isSupportEarBack(new C0R6G(vEAudioDeviceType))) {
                    if (this.LIZ.QP() && !z) {
                        z2 = true;
                    }
                    C694510R5y<C0R5I> c694510R5y = this.LIZ.h;
                    if (!z2) {
                        i = 2;
                    }
                    c694510R5y.LJI(new C0R5I(i));
                    ((ICaptureSessionProtoService) this.LIZ.d.getValue()).getMediaController().LJJLIIIJJI(z2);
                    EarBackLogicComponent earBackLogicComponent2 = this.LIZ;
                    earBackLogicComponent2.i = null;
                    earBackLogicComponent2.g.storeBoolean("ear_back_on", z2);
                    return;
                }
                this.LIZ.h.LJI(new C0R5I(3));
                ((ICaptureSessionProtoService) this.LIZ.d.getValue()).getMediaController().LJJLIIIJJI(false);
                EarBackLogicComponent earBackLogicComponent3 = this.LIZ;
                earBackLogicComponent3.i = null;
                earBackLogicComponent3.g.storeBoolean("ear_back_on", false);
            }
        };
        this.f13997m = new VEAudioCaptureListener() { // from class: com.ss.android.ugc.gamora.recorder.earback.EarBackLogicComponent$veAudioCaptureListener$1
            @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener
            public final void onReceive(VEAudioSample vEAudioSample) {
            }

            @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
            public final void onError(int i, int i2, String str) {
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ktv-syz CaptureListener onError ret=");
                sb.append(i2);
                sb.append(", msg=");
                sb.append(str);
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                EarBackLogicComponent earBackLogicComponent = this.a;
                if (!((ShortVideoContext) earBackLogicComponent.b.getValue(earBackLogicComponent, EarBackLogicComponent.n[0])).LJJIIJ()) {
                    return;
                }
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this.a, 1229));
            }

            @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
            public final void onInfo(int i, int i2, double d, Object obj) {
                Integer numValueOf;
                AudioDeviceInfo[] devices;
                AudioDeviceInfo[] devices2;
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ktv-syz CaptureListener onInfo, infoType=");
                sb.append(i);
                sb.append(", ext=");
                sb.append(i2);
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                EarBackLogicComponent earBackLogicComponent = this.a;
                if (!((ShortVideoContext) earBackLogicComponent.b.getValue(earBackLogicComponent, EarBackLogicComponent.n[0])).LJJIIJ()) {
                    return;
                }
                if (i != VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_INIT && i != VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_START) {
                    if (i == VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_DEVICE_RECORDING) {
                        AudioManager audioManager = (AudioManager) this.a.k.getValue();
                        String strJoinToString$default = null;
                        if (audioManager != null && (devices2 = audioManager.getDevices(1)) != null) {
                            for (AudioDeviceInfo audioDeviceInfo : devices2) {
                                if (audioDeviceInfo.getId() == i2) {
                                    numValueOf = Integer.valueOf(audioDeviceInfo.getType());
                                    break;
                                }
                            }
                            numValueOf = null;
                        } else {
                            numValueOf = null;
                        }
                        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                        StringBuilder sb2 = new StringBuilder("ktv-syz CaptureListener onInfo, recording, devices=");
                        AudioManager audioManager2 = (AudioManager) this.a.k.getValue();
                        if (audioManager2 != null && (devices = audioManager2.getDevices(1)) != null) {
                            ArrayList arrayList = new ArrayList(devices.length);
                            for (AudioDeviceInfo audioDeviceInfo2 : devices) {
                                arrayList.add(Integer.valueOf(audioDeviceInfo2.getId()));
                            }
                            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                        }
                        sb2.append(strJoinToString$default);
                        sb2.append(", ext=");
                        sb2.append(i2);
                        sb2.append(", type=");
                        sb2.append(numValueOf);
                        sb2.append(", headset on=");
                        sb2.append(C700720RTv.LJFF);
                        C1G59.LIZJ(c1339120kqJ2, sb2.toString());
                        if (numValueOf != null && numValueOf.intValue() == 15 && C700720RTv.LJFF && !C700720RTv.LJ && this.a.j) {
                            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114fad, C2274291DtI.LJ(this.a));
                            this.a.j = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i2 < 0) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this.a, 1230));
                }
            }
        };
    }

    @Override // X.InterfaceC685190QnS
    public final void hx0(boolean z) {
        int i;
        C694510R5y<C0R5I> c694510R5y = this.h;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        c694510R5y.LJI(new C0R5I(i));
        ((ICaptureSessionProtoService) this.d.getValue()).getMediaController().LJJLIIIJJI(z);
        if (z) {
            if (this.g.getBoolean("ear_back_on_bubble", true)) {
                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this), C739390Ssg.LIZJ(R.string.__res_0x7f1173f4));
                this.g.storeBoolean("ear_back_on_bubble", false);
            }
        } else if (this.g.getBoolean("ear_back_off_bubble", true)) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this), C739390Ssg.LIZJ(R.string.__res_0x7f1173f3));
            this.g.storeBoolean("ear_back_off_bubble", false);
        }
        this.i = null;
        this.g.storeBoolean("ear_back_on", z);
    }

    public final void t0(boolean z, boolean z2) {
        VEAudioDeviceType vEAudioDeviceType;
        IAudioController audioController = ((ICaptureSessionProtoService) this.d.getValue()).getAudioController();
        if (!z) {
            vEAudioDeviceType = VEAudioDeviceType.DEFAULT;
        } else if (z2) {
            vEAudioDeviceType = VEAudioDeviceType.BLUETOOTH;
        } else {
            vEAudioDeviceType = VEAudioDeviceType.WIRED;
        }
        audioController.LJIIJ(new C0R6G(vEAudioDeviceType));
    }
}
