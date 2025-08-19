package kotlin.jvm.internal;

import X.C0R23;
import X.C0RHL;
import X.C0RJ1;
import X.C0TM6;
import X.C692300Qyv;
import X.C700060RRh;
import X.C702790Rak;
import X.C705760RfX;
import X.InterfaceC1393240mFb;
import X.InterfaceC419010GOi;
import X.InterfaceC687550QrG;
import X.InterfaceC688860QtN;
import X.InterfaceC690860Qwb;
import X.InterfaceC690900Qwf;
import X.InterfaceC690940Qwj;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyBuriedInfo;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlMob;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VECameraFrameTime;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ALambdaS1S1800100_16 extends Lambda implements Function0 {
    public final int $t;
    public long j9;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.String, kotlin.jvm.functions.Function1] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1800100_16 aLambdaS1S1800100_16) {
        C0TM6 c0tm6Ri;
        InterfaceC690900Qwf function;
        Integer numValueOf;
        C692300Qyv c692300QyvLu;
        FilterBean filterBean;
        C0TM6 c0tm6Ri2;
        InterfaceC690900Qwf function2;
        InterfaceC1393240mFb interfaceC1393240mFbZ5;
        Integer numValueOf2;
        C692300Qyv c692300QyvLu2;
        FilterBean filterBean2;
        InterfaceC690940Qwj interfaceC690940Qwj = (InterfaceC690940Qwj) aLambdaS1S1800100_16.l1;
        ?? r11 = 0;
        if (interfaceC690940Qwj != null) {
            ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS1S1800100_16.l7;
            InterfaceC687550QrG interfaceC687550QrG = (InterfaceC687550QrG) aLambdaS1S1800100_16.l2;
            C0RHL c0rhl = (C0RHL) aLambdaS1S1800100_16.l8;
            C0R23 c0r23 = (C0R23) aLambdaS1S1800100_16.l6;
            C702790Rak c702790Rak = (C702790Rak) aLambdaS1S1800100_16.l5;
            if (c0r23 != null && (c692300QyvLu2 = c0r23.Lu()) != null && (filterBean2 = (FilterBean) c692300QyvLu2.getValue()) != null) {
                numValueOf2 = Integer.valueOf(filterBean2.getId());
            } else {
                numValueOf2 = null;
            }
            C0RJ1.LIZJ(shortVideoContext, interfaceC687550QrG, c0rhl, numValueOf2, RecordControlMob.LIZ(interfaceC690940Qwj.z5().LJJ()), RecordControlMob.LIZIZ(interfaceC690940Qwj.z5().LJIJJLI()), "exit_record_page", null, c702790Rak, -1L);
        } else {
            ObjectContainer objectContainer = (ObjectContainer) aLambdaS1S1800100_16.l4;
            ShortVideoContext shortVideoContext2 = (ShortVideoContext) aLambdaS1S1800100_16.l7;
            InterfaceC687550QrG interfaceC687550QrG2 = (InterfaceC687550QrG) aLambdaS1S1800100_16.l2;
            C0RHL c0rhl2 = (C0RHL) aLambdaS1S1800100_16.l8;
            C0R23 c0r232 = (C0R23) aLambdaS1S1800100_16.l6;
            C702790Rak c702790Rak2 = (C702790Rak) aLambdaS1S1800100_16.l5;
            Object objLJII = objectContainer.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC690860Qwb interfaceC690860Qwb = (InterfaceC690860Qwb) ((InterfaceC419010GOi) objLJII).B41(InterfaceC690860Qwb.class);
            if (interfaceC690860Qwb == null || (c0tm6Ri = interfaceC690860Qwb.ri()) == null) {
                InterfaceC688860QtN interfaceC688860QtN = (InterfaceC688860QtN) ObjectContainerExtensionsKt.LIZ(objectContainer, InterfaceC688860QtN.class);
                if (interfaceC688860QtN != null && (function = interfaceC688860QtN.getFunction()) != null) {
                    c0tm6Ri = function.ri();
                } else {
                    c0tm6Ri = null;
                }
            }
            if (c0r232 != null && (c692300QyvLu = c0r232.Lu()) != null && (filterBean = (FilterBean) c692300QyvLu.getValue()) != null) {
                numValueOf = Integer.valueOf(filterBean.getId());
            } else {
                numValueOf = null;
            }
            r11 = 0;
            C0RJ1.LIZJ(shortVideoContext2, interfaceC687550QrG2, c0rhl2, numValueOf, null, null, "exit_record_page", c0tm6Ri, c702790Rak2, -1L);
        }
        Object objLJII2 = ((ObjectContainer) aLambdaS1S1800100_16.l4).LJII(r11, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC690940Qwj interfaceC690940Qwj2 = (InterfaceC690940Qwj) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC690940Qwj.class);
        if (interfaceC690940Qwj2 == null || (interfaceC1393240mFbZ5 = interfaceC690940Qwj2.z5()) == 0 || (c0tm6Ri2 = interfaceC1393240mFbZ5.LJIILLIIL(false, false, false, r11)) == null) {
            Object objLJII3 = ((ObjectContainer) aLambdaS1S1800100_16.l4).LJII(r11, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC690860Qwb interfaceC690860Qwb2 = (InterfaceC690860Qwb) ((InterfaceC419010GOi) objLJII3).B41(InterfaceC690860Qwb.class);
            if (interfaceC690860Qwb2 != null) {
                c0tm6Ri2 = interfaceC690860Qwb2.ri();
            } else {
                InterfaceC688860QtN interfaceC688860QtN2 = (InterfaceC688860QtN) ObjectContainerExtensionsKt.LIZ((ObjectContainer) aLambdaS1S1800100_16.l4, InterfaceC688860QtN.class);
                if (interfaceC688860QtN2 != null && (function2 = interfaceC688860QtN2.getFunction()) != null) {
                    c0tm6Ri2 = function2.ri();
                } else {
                    c0tm6Ri2 = r11;
                }
            }
        }
        C0RHL c0rhl3 = (C0RHL) aLambdaS1S1800100_16.l8;
        Effect effectLIZLLL = r11;
        if (c0rhl3 != null) {
            effectLIZLLL = C700060RRh.LIZLLL(c0rhl3);
        }
        C0RJ1.LIZ((ObjectContainer) aLambdaS1S1800100_16.l4, "exit_page", effectLIZLLL, c0tm6Ri2, aLambdaS1S1800100_16.s0, (VECameraFrameTime) aLambdaS1S1800100_16.l3, Long.valueOf(aLambdaS1S1800100_16.j9));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1800100_16 aLambdaS1S1800100_16) {
        Integer numValueOf;
        C692300Qyv c692300QyvLu;
        FilterBean filterBean;
        Effect effectLIZLLL;
        String strLJJJJJ;
        VECameraFrameTime cameraFrameTime;
        ICameraController cameraController;
        ICameraController cameraController2;
        ICameraController cameraController3;
        IEffectController effectController;
        Integer numValueOf2;
        C692300Qyv c692300QyvLu2;
        FilterBean filterBean2;
        InterfaceC690940Qwj interfaceC690940Qwj = (InterfaceC690940Qwj) aLambdaS1S1800100_16.l2;
        if (interfaceC690940Qwj != null) {
            String str = BeautyInfoBuriedPoint.LIZ;
            ComposerBeautyBuriedInfo composerBeautyBuriedInfoLIZ = RecordControlMob.LIZ(interfaceC690940Qwj.z5().LJJ());
            Intrinsics.checkNotNull(composerBeautyBuriedInfoLIZ);
            C705760RfX c705760RfXLIZIZ = RecordControlMob.LIZIZ(interfaceC690940Qwj.z5().LJIJJLI());
            Intrinsics.checkNotNull(c705760RfXLIZIZ);
            BeautyInfoBuriedPoint.LIZ(composerBeautyBuriedInfoLIZ, c705760RfXLIZIZ);
        }
        CreativeMonitorExperiment.LJII("earphone_status", new ALambdaS67S1000000_16(aLambdaS1S1800100_16.s0, 11));
        C702790Rak c702790RakLJJIJIIJI = ((ICaptureSessionProtoService) aLambdaS1S1800100_16.l4).getEffectController().LJJIJIIJI();
        InterfaceC690940Qwj interfaceC690940Qwj2 = (InterfaceC690940Qwj) aLambdaS1S1800100_16.l2;
        Long lValueOf = null;
        if (interfaceC690940Qwj2 != null) {
            ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS1S1800100_16.l7;
            InterfaceC687550QrG interfaceC687550QrG = (InterfaceC687550QrG) aLambdaS1S1800100_16.l3;
            C0RHL c0rhl = (C0RHL) aLambdaS1S1800100_16.l8;
            C0R23 c0r23 = (C0R23) aLambdaS1S1800100_16.l6;
            long j = aLambdaS1S1800100_16.j9;
            if (c0r23 != null && (c692300QyvLu2 = c0r23.Lu()) != null && (filterBean2 = (FilterBean) c692300QyvLu2.getValue()) != null) {
                numValueOf2 = Integer.valueOf(filterBean2.getId());
            } else {
                numValueOf2 = null;
            }
            C0RJ1.LIZJ(shortVideoContext, interfaceC687550QrG, c0rhl, numValueOf2, RecordControlMob.LIZ(interfaceC690940Qwj2.z5().LJJ()), RecordControlMob.LIZIZ(interfaceC690940Qwj2.z5().LJIJJLI()), "start_record", null, c702790RakLJJIJIIJI, j);
        } else {
            ShortVideoContext shortVideoContext2 = (ShortVideoContext) aLambdaS1S1800100_16.l7;
            InterfaceC687550QrG interfaceC687550QrG2 = (InterfaceC687550QrG) aLambdaS1S1800100_16.l3;
            C0RHL c0rhl2 = (C0RHL) aLambdaS1S1800100_16.l8;
            C0R23 c0r232 = (C0R23) aLambdaS1S1800100_16.l6;
            C0TM6 c0tm6 = (C0TM6) aLambdaS1S1800100_16.l1;
            long j2 = aLambdaS1S1800100_16.j9;
            if (c0r232 != null && (c692300QyvLu = c0r232.Lu()) != null && (filterBean = (FilterBean) c692300QyvLu.getValue()) != null) {
                numValueOf = Integer.valueOf(filterBean.getId());
            } else {
                numValueOf = null;
            }
            C0RJ1.LIZJ(shortVideoContext2, interfaceC687550QrG2, c0rhl2, numValueOf, null, null, "start_record", c0tm6, c702790RakLJJIJIIJI, j2);
        }
        C0RHL c0rhl3 = (C0RHL) aLambdaS1S1800100_16.l8;
        if (c0rhl3 != null) {
            effectLIZLLL = C700060RRh.LIZLLL(c0rhl3);
        } else {
            effectLIZLLL = null;
        }
        ICaptureSessionProtoService iCaptureSessionProtoService = (ICaptureSessionProtoService) aLambdaS1S1800100_16.l4;
        if (iCaptureSessionProtoService != null && (effectController = iCaptureSessionProtoService.getEffectController()) != null) {
            strLJJJJJ = effectController.LJJJJJ(0);
        } else {
            strLJJJJJ = null;
        }
        ICaptureSessionProtoService iCaptureSessionProtoService2 = (ICaptureSessionProtoService) aLambdaS1S1800100_16.l4;
        if (iCaptureSessionProtoService2 != null && (cameraController3 = iCaptureSessionProtoService2.getCameraController()) != null) {
            cameraFrameTime = cameraController3.getCameraFrameTime();
        } else {
            cameraFrameTime = null;
        }
        ICaptureSessionProtoService iCaptureSessionProtoService3 = (ICaptureSessionProtoService) aLambdaS1S1800100_16.l4;
        if (iCaptureSessionProtoService3 != null && (cameraController2 = iCaptureSessionProtoService3.getCameraController()) != null) {
            lValueOf = Long.valueOf(cameraController2.getAvgExpTime(true));
        }
        ICaptureSessionProtoService iCaptureSessionProtoService4 = (ICaptureSessionProtoService) aLambdaS1S1800100_16.l4;
        if (iCaptureSessionProtoService4 != null && (cameraController = iCaptureSessionProtoService4.getCameraController()) != null) {
            cameraController.resetCameraFrameTime();
        }
        C0RJ1.LIZ((ObjectContainer) aLambdaS1S1800100_16.l5, "start_record", effectLIZLLL, (C0TM6) aLambdaS1S1800100_16.l1, strLJJJJJ, cameraFrameTime, lValueOf);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1800100_16(InterfaceC690940Qwj interfaceC690940Qwj, ObjectContainer objectContainer, C0RHL c0rhl, String str, VECameraFrameTime vECameraFrameTime, long j, ShortVideoContext shortVideoContext, InterfaceC687550QrG interfaceC687550QrG, C0R23 c0r23, C702790Rak c702790Rak, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC690940Qwj;
        this.l4 = objectContainer;
        this.l8 = c0rhl;
        this.s0 = str;
        this.l3 = vECameraFrameTime;
        this.j9 = j;
        this.l7 = shortVideoContext;
        this.l2 = interfaceC687550QrG;
        this.l6 = c0r23;
        this.l5 = c702790Rak;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1800100_16(InterfaceC690940Qwj interfaceC690940Qwj, ICaptureSessionProtoService iCaptureSessionProtoService, C0RHL c0rhl, ObjectContainer objectContainer, C0TM6 c0tm6, String str, ShortVideoContext shortVideoContext, InterfaceC687550QrG interfaceC687550QrG, C0R23 c0r23, long j, int i) {
        super(0);
        this.$t = i;
        this.l2 = interfaceC690940Qwj;
        this.l4 = iCaptureSessionProtoService;
        this.l8 = c0rhl;
        this.l5 = objectContainer;
        this.l1 = c0tm6;
        this.s0 = str;
        this.l7 = shortVideoContext;
        this.l3 = interfaceC687550QrG;
        this.l6 = c0r23;
        this.j9 = j;
    }
}
