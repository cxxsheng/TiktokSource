package kotlin.jvm.internal;

import X.C1767000vyR;
import X.InterfaceC1767010vyS;
import X.InterfaceC704500RdV;
import android.webkit.ValueCallback;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiCameraController;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiCameraController$generateCameraStateExtListener$1;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController$generateCameraStateListener$1;
import com.ss.android.ugc.asve.recorder.camera.CameraTypeUtils;
import com.ss.android.ugc.asve.recorder.camera.VECameraController;
import com.ss.android.ugc.asve.recorder.camera.VECameraController$generateCameraStateExtListener$1;
import com.tt.miniapp.map.LocationCore;
import com.tt.miniapp.rtc.MiniAppRtcService;
import com.tt.miniapp.rtc.RtcOperateListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS124S0201000_35 extends Lambda implements Function0 {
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
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS124S0201000_35 aLambdaS124S0201000_35) {
        if (((AtomicBoolean) aLambdaS124S0201000_35.l1).compareAndSet(false, true)) {
            BdpPool.cancelTask(aLambdaS124S0201000_35.i2);
            ((ValueCallback) aLambdaS124S0201000_35.l0).onReceiveValue(LocationCore.cacheLocation);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS124S0201000_35 aLambdaS124S0201000_35) {
        LiteCamVECameraController liteCamVECameraController = (LiteCamVECameraController) aLambdaS124S0201000_35.l0;
        liteCamVECameraController.o = false;
        liteCamVECameraController.p = -1;
        C1767000vyR.LIZ = -1;
        ((LiteCamVECameraController) aLambdaS124S0201000_35.l0).getClass();
        LiteCamVECameraController liteCamVECameraController2 = (LiteCamVECameraController) aLambdaS124S0201000_35.l0;
        liteCamVECameraController2.C = 0.0f;
        int i = aLambdaS124S0201000_35.i2;
        LiteCamVECameraController$generateCameraStateListener$1 liteCamVECameraController$generateCameraStateListener$1 = (LiteCamVECameraController$generateCameraStateListener$1) aLambdaS124S0201000_35.l1;
        liteCamVECameraController2.LJFF(i, liteCamVECameraController$generateCameraStateListener$1.LIZ, liteCamVECameraController$generateCameraStateListener$1.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS124S0201000_35 aLambdaS124S0201000_35) {
        BizApiCameraController bizApiCameraController = (BizApiCameraController) aLambdaS124S0201000_35.l0;
        bizApiCameraController.p = false;
        bizApiCameraController.r = -1;
        CameraTypeUtils.LIZ.setCurrentCameraType(-1);
        BizApiCameraController bizApiCameraController2 = (BizApiCameraController) aLambdaS124S0201000_35.l0;
        bizApiCameraController2.E = 0.0f;
        bizApiCameraController2.F = 0.0f;
        InterfaceC1767010vyS interfaceC1767010vyS = bizApiCameraController2.f7464m;
        if (interfaceC1767010vyS != null) {
            BizApiCameraController$generateCameraStateExtListener$1 bizApiCameraController$generateCameraStateExtListener$1 = (BizApiCameraController$generateCameraStateExtListener$1) aLambdaS124S0201000_35.l1;
            interfaceC1767010vyS.LJIILLIIL(bizApiCameraController$generateCameraStateExtListener$1.LIZ, bizApiCameraController$generateCameraStateExtListener$1.LIZIZ);
        }
        CopyOnWriteArrayList<InterfaceC704500RdV> copyOnWriteArrayList = ((BizApiCameraController) aLambdaS124S0201000_35.l0).j;
        int i = aLambdaS124S0201000_35.i2;
        BizApiCameraController$generateCameraStateExtListener$1 bizApiCameraController$generateCameraStateExtListener$12 = (BizApiCameraController$generateCameraStateExtListener$1) aLambdaS124S0201000_35.l1;
        Iterator<InterfaceC704500RdV> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i, bizApiCameraController$generateCameraStateExtListener$12.LIZ, bizApiCameraController$generateCameraStateExtListener$12.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS124S0201000_35 aLambdaS124S0201000_35) {
        VECameraController vECameraController = (VECameraController) aLambdaS124S0201000_35.l0;
        vECameraController.f8357t = false;
        vECameraController.u = -1;
        CameraTypeUtils.LIZ.setCurrentCameraType(-1);
        VECameraController vECameraController2 = (VECameraController) aLambdaS124S0201000_35.l0;
        vECameraController2.L = 0.0f;
        vECameraController2.M = 0.0f;
        InterfaceC1767010vyS interfaceC1767010vyS = vECameraController2.p;
        if (interfaceC1767010vyS != null) {
            VECameraController$generateCameraStateExtListener$1 vECameraController$generateCameraStateExtListener$1 = (VECameraController$generateCameraStateExtListener$1) aLambdaS124S0201000_35.l1;
            interfaceC1767010vyS.LJIILLIIL(vECameraController$generateCameraStateExtListener$1.LIZ, vECameraController$generateCameraStateExtListener$1.LIZIZ);
        }
        CopyOnWriteArrayList<InterfaceC704500RdV> copyOnWriteArrayList = ((VECameraController) aLambdaS124S0201000_35.l0).f8356m;
        int i = aLambdaS124S0201000_35.i2;
        VECameraController$generateCameraStateExtListener$1 vECameraController$generateCameraStateExtListener$12 = (VECameraController$generateCameraStateExtListener$1) aLambdaS124S0201000_35.l1;
        Iterator<InterfaceC704500RdV> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i, vECameraController$generateCameraStateExtListener$12.LIZ, vECameraController$generateCameraStateExtListener$12.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS124S0201000_35 aLambdaS124S0201000_35) {
        if (((MiniAppRtcService) aLambdaS124S0201000_35.l1).hasVideoFromType(aLambdaS124S0201000_35.i2)) {
            ((MiniAppRtcService) aLambdaS124S0201000_35.l1).localVideoPublish = Boolean.TRUE;
            String str = ((MiniAppRtcService) aLambdaS124S0201000_35.l1).curUser;
            if (str != null) {
                MiniAppRtcService miniAppRtcService = (MiniAppRtcService) aLambdaS124S0201000_35.l1;
                if (!miniAppRtcService.startVideoPublishMembers.contains(str)) {
                    miniAppRtcService.startVideoPublishMembers.add(str);
                    miniAppRtcService.tryCheckAndDoVideoMembersAdd(str);
                }
            }
        } else if (((MiniAppRtcService) aLambdaS124S0201000_35.l1).hasAudioFromType(aLambdaS124S0201000_35.i2)) {
            ((MiniAppRtcService) aLambdaS124S0201000_35.l1).localAudioPublish = Boolean.TRUE;
            String str2 = ((MiniAppRtcService) aLambdaS124S0201000_35.l1).curUser;
            if (str2 != null) {
                MiniAppRtcService miniAppRtcService2 = (MiniAppRtcService) aLambdaS124S0201000_35.l1;
                if (!miniAppRtcService2.startAudioPublishMembers.contains(str2)) {
                    miniAppRtcService2.startAudioPublishMembers.add(str2);
                    miniAppRtcService2.tryCheckAndDoAudioMembersAdd(str2);
                }
            }
        }
        ((RtcOperateListener) aLambdaS124S0201000_35.l0).onSuccess();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS124S0201000_35 aLambdaS124S0201000_35) {
        if (((MiniAppRtcService) aLambdaS124S0201000_35.l1).hasVideoFromType(aLambdaS124S0201000_35.i2)) {
            ((MiniAppRtcService) aLambdaS124S0201000_35.l1).localVideoPublish = Boolean.FALSE;
            String str = ((MiniAppRtcService) aLambdaS124S0201000_35.l1).curUser;
            if (str != null) {
                MiniAppRtcService miniAppRtcService = (MiniAppRtcService) aLambdaS124S0201000_35.l1;
                if (miniAppRtcService.startVideoPublishMembers.contains(str)) {
                    miniAppRtcService.startVideoPublishMembers.remove(str);
                    miniAppRtcService.tryCheckAndDoVideoMembersRemove(str);
                }
            }
        } else if (((MiniAppRtcService) aLambdaS124S0201000_35.l1).hasAudioFromType(aLambdaS124S0201000_35.i2)) {
            ((MiniAppRtcService) aLambdaS124S0201000_35.l1).localAudioPublish = Boolean.FALSE;
            String str2 = ((MiniAppRtcService) aLambdaS124S0201000_35.l1).curUser;
            if (str2 != null) {
                MiniAppRtcService miniAppRtcService2 = (MiniAppRtcService) aLambdaS124S0201000_35.l1;
                if (miniAppRtcService2.startAudioPublishMembers.contains(str2)) {
                    miniAppRtcService2.startAudioPublishMembers.remove(str2);
                    miniAppRtcService2.tryCheckAndDoAudioMembersRemove(str2);
                }
            }
        }
        ((RtcOperateListener) aLambdaS124S0201000_35.l0).onSuccess();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0201000_35(BizApiCameraController bizApiCameraController, BizApiCameraController$generateCameraStateExtListener$1 bizApiCameraController$generateCameraStateExtListener$1, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = bizApiCameraController;
        this.l1 = bizApiCameraController$generateCameraStateExtListener$1;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0201000_35(LiteCamVECameraController liteCamVECameraController, int i, LiteCamVECameraController$generateCameraStateListener$1 liteCamVECameraController$generateCameraStateListener$1, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = liteCamVECameraController;
        this.i2 = i;
        this.l1 = liteCamVECameraController$generateCameraStateListener$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS124S0201000_35(AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, int i, ValueCallback<BdpLocation> valueCallback) {
        super(0);
        this.$t = valueCallback;
        this.l1 = atomicBoolean;
        this.i2 = atomicBoolean2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0201000_35(VECameraController vECameraController, VECameraController$generateCameraStateExtListener$1 vECameraController$generateCameraStateExtListener$1, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = vECameraController;
        this.l1 = vECameraController$generateCameraStateExtListener$1;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0201000_35(MiniAppRtcService miniAppRtcService, int i, RtcOperateListener rtcOperateListener, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = miniAppRtcService;
        this.i2 = i;
        this.l0 = rtcOperateListener;
    }
}
