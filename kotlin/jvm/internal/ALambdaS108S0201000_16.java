package kotlin.jvm.internal;

import X.C0R50;
import X.C0RSH;
import X.C1339120kqJ;
import X.C1G59;
import X.C694070R4g;
import X.C695500R9t;
import X.C701330RWe;
import X.C705360Ret;
import X.InterfaceC687510QrC;
import X.InterfaceC695430R9m;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorderCallbackRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2$frameVECommonCallback$1;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2$surfaceVECommonCallback$1;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.social.SocialCameraCommonModeComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.vesdk.VEInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ALambdaS108S0201000_16 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS108S0201000_16 aLambdaS108S0201000_16) {
        SocialCameraCommonModeComponent socialCameraCommonModeComponent = (SocialCameraCommonModeComponent) aLambdaS108S0201000_16.l1;
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) socialCameraCommonModeComponent.findReadyComponent(socialCameraCommonModeComponent, InterfaceC687510QrC.class);
        if (interfaceC687510QrC != null) {
            interfaceC687510QrC.pG(aLambdaS108S0201000_16.i2, (CameraShootMode) aLambdaS108S0201000_16.l0, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS108S0201000_16 aLambdaS108S0201000_16) {
        C0RSH c0rshP0 = ((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).P0();
        if (c0rshP0 != null && c0rshP0.LIZLLL()) {
            ((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).O0().onNext(new C695500R9t(((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).f12504J, true));
        } else {
            InterfaceC695430R9m interfaceC695430R9mV0 = ((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).V0();
            RecordRatioComponentV2 recordRatioComponentV2 = (RecordRatioComponentV2) aLambdaS108S0201000_16.l0;
            interfaceC695430R9mV0.LJIIIZ(recordRatioComponentV2.z, 0L, recordRatioComponentV2.a1(), new ALambdaS66S0001000_16(aLambdaS108S0201000_16.i2, 1));
        }
        ((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).V0().LJIJ(((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).z);
        IRecorderCallbackRegistry recorderCallbackRegistry = ((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).F0().l0().getIRecorder().getRecorderCallbackRegistry();
        RecordRatioComponentV2$frameVECommonCallback$1 recordRatioComponentV2$frameVECommonCallback$1 = (RecordRatioComponentV2$frameVECommonCallback$1) aLambdaS108S0201000_16.l1;
        RecordRatioComponentV2 recordRatioComponentV22 = (RecordRatioComponentV2) aLambdaS108S0201000_16.l0;
        recorderCallbackRegistry.LJII(recordRatioComponentV2$frameVECommonCallback$1);
        recorderCallbackRegistry.LJII(recordRatioComponentV22.W);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS108S0201000_16 aLambdaS108S0201000_16) {
        C0RSH c0rshP0 = ((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).P0();
        if (c0rshP0 != null && c0rshP0.LIZLLL()) {
            ((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).O0().onNext(new C695500R9t(((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).f12504J, true));
        } else {
            InterfaceC695430R9m interfaceC695430R9mV0 = ((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).V0();
            RecordRatioComponentV2 recordRatioComponentV2 = (RecordRatioComponentV2) aLambdaS108S0201000_16.l0;
            interfaceC695430R9mV0.LJIIIZ(recordRatioComponentV2.z, 0L, recordRatioComponentV2.a1(), new ALambdaS66S0001000_16(aLambdaS108S0201000_16.i2, 2));
        }
        ((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).V0().LJIJ(((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).z);
        IRecorderCallbackRegistry recorderCallbackRegistry = ((RecordRatioComponentV2) aLambdaS108S0201000_16.l0).F0().l0().getIRecorder().getRecorderCallbackRegistry();
        RecordRatioComponentV2$surfaceVECommonCallback$1 recordRatioComponentV2$surfaceVECommonCallback$1 = (RecordRatioComponentV2$surfaceVECommonCallback$1) aLambdaS108S0201000_16.l1;
        RecordRatioComponentV2 recordRatioComponentV22 = (RecordRatioComponentV2) aLambdaS108S0201000_16.l0;
        recorderCallbackRegistry.LJII(recordRatioComponentV2$surfaceVECommonCallback$1);
        recorderCallbackRegistry.LJII(recordRatioComponentV22.V);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS108S0201000_16 aLambdaS108S0201000_16) {
        Integer num;
        ShortVideoContext shortVideoContext;
        EditReportModel editReportModel;
        ShortVideoContext shortVideoContext2;
        int i = aLambdaS108S0201000_16.i2;
        if (i == 1022) {
            C1G59.LIZJ(C1339120kqJ.LIZIZ, "AwemeRecordControlComponent.handleExternalOnInfoCallback TET_RECORD_STOPPED_WHEN_STOP_PREVIEW");
            C0R50 c0r50 = new C0R50("record stopped when stop preview");
            c0r50.LIZ = 3;
            AwemeRecordControlComponent awemeRecordControlComponent = (AwemeRecordControlComponent) aLambdaS108S0201000_16.l1;
            ShortVideoContext shortVideoContext3 = awemeRecordControlComponent.getShortVideoContext();
            if ((shortVideoContext3 != null && shortVideoContext3.LJJIJIIJI()) || ((shortVideoContext2 = awemeRecordControlComponent.getShortVideoContext()) != null && C701330RWe.LJJJ(shortVideoContext2))) {
                c0r50.LIZLLL = true;
            }
            AwemeRecordControlComponent awemeRecordControlComponent2 = (AwemeRecordControlComponent) aLambdaS108S0201000_16.l1;
            Intrinsics.checkNotNull(c0r50);
            awemeRecordControlComponent2.a81(c0r50);
            ((AwemeRecordControlComponent) aLambdaS108S0201000_16.l1).iE0(c0r50);
        } else if (i == 1054) {
            ((AwemeRecordControlComponent) aLambdaS108S0201000_16.l1).n4 = true;
        } else if (i == 1061) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11586c, ((AwemeRecordControlComponent) aLambdaS108S0201000_16.l1).u4);
            C0R50 c0r502 = new C0R50("record mic start error");
            c0r502.LIZ = 1;
            AwemeRecordControlComponent awemeRecordControlComponent3 = (AwemeRecordControlComponent) aLambdaS108S0201000_16.l1;
            Intrinsics.checkNotNull(c0r502);
            awemeRecordControlComponent3.a81(c0r502);
        } else if (i == 1080) {
            ((C705360Ret) ((AwemeRecordControlComponent) aLambdaS108S0201000_16.l1).P0().Ep()).LJI();
        } else if (i == VEInfo.TE_RECORD_INFO_PERFORMANCE_DYNAMIC_CONTROL) {
            Integer num2 = (Integer) aLambdaS108S0201000_16.l0;
            if (num2 != null) {
                AwemeRecordControlComponent awemeRecordControlComponent4 = (AwemeRecordControlComponent) aLambdaS108S0201000_16.l1;
                int iIntValue = num2.intValue();
                ShortVideoContext shortVideoContext4 = awemeRecordControlComponent4.getShortVideoContext();
                if (shortVideoContext4 != null && (editReportModel = shortVideoContext4.getEditReportModel()) != null) {
                    editReportModel.setVeRecordDynamicControl(iIntValue);
                }
                awemeRecordControlComponent4.A4.postValue(num2);
            }
        } else if (i == VEInfo.TE_RECORD_INFO_STOP_RECORD && (num = (Integer) aLambdaS108S0201000_16.l0) != null && num.intValue() == -224) {
            C1G59.LJIJ(C1339120kqJ.LIZIZ, "AwemeRecordControlComponent.handleExternalOnInfoCallback TE_RECORD_INFO_STOP_RECORD record file size 0");
            ((AwemeRecordControlComponent) aLambdaS108S0201000_16.l1).u0(new C694070R4g(((Integer) aLambdaS108S0201000_16.l0).intValue()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("record stopped file size 0 code:");
            sb.append((Integer) aLambdaS108S0201000_16.l0);
            C0R50 c0r503 = new C0R50(StringBuilderCache.release(sb));
            c0r503.LIZ = 1;
            AwemeRecordControlComponent awemeRecordControlComponent5 = (AwemeRecordControlComponent) aLambdaS108S0201000_16.l1;
            ShortVideoContext shortVideoContext5 = awemeRecordControlComponent5.getShortVideoContext();
            if ((shortVideoContext5 != null && shortVideoContext5.LJJIJIIJI()) || ((shortVideoContext = awemeRecordControlComponent5.getShortVideoContext()) != null && C701330RWe.LJJJ(shortVideoContext))) {
                c0r503.LIZLLL = true;
            }
            AwemeRecordControlComponent awemeRecordControlComponent6 = (AwemeRecordControlComponent) aLambdaS108S0201000_16.l1;
            Intrinsics.checkNotNull(c0r503);
            awemeRecordControlComponent6.a81(c0r503);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0201000_16(RecordRatioComponentV2 recordRatioComponentV2, int i, RecordRatioComponentV2$frameVECommonCallback$1 recordRatioComponentV2$frameVECommonCallback$1, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = recordRatioComponentV2;
        this.i2 = i;
        this.l1 = recordRatioComponentV2$frameVECommonCallback$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0201000_16(RecordRatioComponentV2 recordRatioComponentV2, int i, RecordRatioComponentV2$surfaceVECommonCallback$1 recordRatioComponentV2$surfaceVECommonCallback$1, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = recordRatioComponentV2;
        this.i2 = i;
        this.l1 = recordRatioComponentV2$surfaceVECommonCallback$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0201000_16(SocialCameraCommonModeComponent socialCameraCommonModeComponent, CameraShootMode cameraShootMode, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = socialCameraCommonModeComponent;
        this.l0 = cameraShootMode;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0201000_16(int i, AwemeRecordControlComponent awemeRecordControlComponent, Integer num, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = awemeRecordControlComponent;
        this.l0 = num;
    }
}
