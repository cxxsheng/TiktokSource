package com.ss.android.ugc.aweme.shortvideo.shootmode.combine;

import X.C0GHI;
import X.C0R57;
import X.C0RXV;
import X.C1G59;
import X.C2268221DjV;
import X.C2325508x8;
import X.C680150QfK;
import X.C680170QfM;
import X.C687530QrE;
import X.C687760Qrb;
import X.C701690RXo;
import X.InterfaceC383470Ety;
import X.InterfaceC684500QmL;
import X.InterfaceC685160QnP;
import X.InterfaceC685240QnX;
import X.InterfaceC685690QoG;
import X.InterfaceC686230Qp8;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688950QtW;
import X.InterfaceC690730QwO;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import X.InterfaceC730710Seg;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.camera.CameraRecordMode;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CombineShootModeComponent extends BaseShootModeComponent<InterfaceC685690QoG> implements InterfaceC685690QoG {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer c;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> d;
    public final C680150QfK e;
    public final C680150QfK f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0() {
        return this.d;
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.f.getValue(this, g[1]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.e.getValue(this, g[0]);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 628));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CombineShootModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CombineShootModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC687500QrB
    public final void LLLZIIL(C687530QrE switchEvent) throws Exception {
        CameraRecordMode cameraRecordMode;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        whenReady(this, InterfaceC692890Qzs.class, AFLambdaS371S0000000_16.get$arr$(256));
        whenReady(this, InterfaceC690940Qwj.class, AFLambdaS371S0000000_16.get$arr$(257));
        String str = C687760Qrb.LIZ;
        int iLIZ = C687760Qrb.LIZ(switchEvent.LIZIZ.getUiTag());
        getShortVideoContext().x2 = iLIZ;
        ICameraController cameraController = getCameraApiComponent().l0().getCameraController();
        if (getShortVideoContext().LJLLLL()) {
            cameraRecordMode = CameraRecordMode.DUET;
        } else {
            cameraRecordMode = CameraRecordMode.SPLIT_SHOOT;
        }
        cameraController.LLJJL(cameraRecordMode);
        whenReady(this, InterfaceC684500QmL.class, AFLambdaS371S0000000_16.get$arr$(258));
        whenReady(this, InterfaceC690730QwO.class, AFLambdaS371S0000000_16.get$arr$(259));
        getCameraApiComponent().O31(getCameraApiComponent().JQ());
        whenReady(this, InterfaceC685240QnX.class, AFLambdaS371S0000000_16.get$arr$(260));
        whenReady(this, InterfaceC688950QtW.class, new ALambdaS900S0100000_16(this, 629));
        whenReady(this, InterfaceC730710Seg.class, new ALambdaS900S0100000_16(this, 630));
        whenReady(this, InterfaceC685160QnP.class, AFLambdaS371S0000000_16.get$arr$(261));
        String uiTag = switchEvent.LIZIZ.getUiTag();
        ShortVideoContext shortVideoContext = getShortVideoContext();
        boolean zLIZ = switchEvent.LIZ();
        if ((C687760Qrb.LIZJ(uiTag) || Intrinsics.areEqual(C687760Qrb.LIZ, uiTag)) && !shortVideoContext.LJLLLL()) {
            C0R57 c0r57 = new C0R57(!C687760Qrb.LIZJ(uiTag));
            c0r57.LIZJ = zLIZ;
            c0r57.LIZIZ = 2;
            whenReady(this, InterfaceC686230Qp8.class, new ALambdaS900S0100000_16(c0r57, 627));
        }
        String uiTag2 = switchEvent.LIZIZ.getUiTag();
        ShortVideoContext shortVideoContext2 = getShortVideoContext();
        if ((C687760Qrb.LIZJ(uiTag2) || Intrinsics.areEqual(C687760Qrb.LIZ, uiTag2)) && shortVideoContext2.LJJJ()) {
            if (!shortVideoContext2.u1 || shortVideoContext2.LJI().isEmpty()) {
                shortVideoContext2.b.f12347t = 0;
            }
            String str2 = shortVideoContext2.b.D;
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            int i = shortVideoContext2.b.f12347t;
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
            editorEdit.putString("music_path", str2);
            if (aVMusic != null) {
                try {
                    strLIZJ = C2325508x8.LIZJ(aVMusic);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.bl.pub8", "samu", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = new StringBuilder();
                    if (aVMusic.getMusicWaveData() != null) {
                        for (float f : aVMusic.getMusicWaveData()) {
                            sb.append(f + Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    C1G59.LJI(C0GHI.LIZIZ, "music id:" + aVMusic.getMusicId() + "; music name:" + aVMusic.getName() + "; music wave data:" + sb.toString());
                    throw e;
                }
            } else {
                strLIZJ = "";
            }
            editorEdit.putString("music_model", strLIZJ);
            editorEdit.putInt("music_start", i);
            SharedPrefsEditorCompat.apply(editorEdit);
            IMediaController mediaController = getCameraApiComponent().l0().getMediaController();
            CameraComponentModel cameraComponentModel = shortVideoContext2.b;
            mediaController.LJJLIIIJLJLI(cameraComponentModel.f12347t, cameraComponentModel.i, cameraComponentModel.D, cameraComponentModel.E);
        }
        C0RXV.LJIIJ(iLIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CombineShootModeComponent(ObjectContainer diContainer, CameraShootMode shootMode, Function2<? super InterfaceC687510QrC, ? super InterfaceC687500QrB, Unit> registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = registerShootMode;
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
    }
}
