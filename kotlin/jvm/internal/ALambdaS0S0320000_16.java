package kotlin.jvm.internal;

import X.C0R9S;
import X.C1339120kqJ;
import X.C2317371Fga;
import X.C425370GfM;
import X.C698080RJr;
import X.C698410RKy;
import X.C701330RWe;
import X.C705310Reo;
import X.InterfaceC687550QrG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.creativex.camerakit.camera.session.builder.IStrategicalContextBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.RatioSupport1TO1;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.setting.CameraFpsMax;
import com.ss.android.ugc.aweme.setting.CameraFpsMin;
import com.ss.android.ugc.aweme.setting.ToolRecordDownFps;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeSessionRatioStrategyKey;
import com.ss.android.ugc.aweme.shortvideo.record.CameraLogicComponentConfigure;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S0320000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0320000_16 aLambdaS0S0320000_16, Object obj) {
        IStrategicalContextBuilder session = (IStrategicalContextBuilder) obj;
        Intrinsics.checkNotNullParameter(session, "$this$session");
        AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey = AwemeSessionRatioStrategyKey.RATIO_9_TO_16;
        AwemeCaptureSessionKey awemeCaptureSessionKey = AwemeCaptureSessionKey.TAKE_PHOTO;
        boolean zLJFF = C0R9S.LJFF(awemeCaptureSessionKey.toString(), C698410RKy.LIZIZ((ShortVideoContext) aLambdaS0S0320000_16.l2), C701330RWe.LJJLIIIIJ((ShortVideoContext) aLambdaS0S0320000_16.l2));
        session.LIZ(awemeSessionRatioStrategyKey, zLJFF, zLJFF, new ALambdaS6S0220000_16((C705310Reo) aLambdaS0S0320000_16.l1, (ShortVideoContext) aLambdaS0S0320000_16.l2, aLambdaS0S0320000_16.z4, aLambdaS0S0320000_16.z3, 0));
        AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey2 = AwemeSessionRatioStrategyKey.RATIO_3_TO_4;
        boolean zLIZLLL = C0R9S.LIZLLL(awemeCaptureSessionKey.toString(), Ratio.RATIO_9_TO_16, C698410RKy.LIZIZ((ShortVideoContext) aLambdaS0S0320000_16.l2), C701330RWe.LJJLIIIIJ((ShortVideoContext) aLambdaS0S0320000_16.l2));
        session.LIZ(awemeSessionRatioStrategyKey2, zLIZLLL, zLIZLLL, new ALambdaS6S0220000_16((C705310Reo) aLambdaS0S0320000_16.l1, (ShortVideoContext) aLambdaS0S0320000_16.l2, aLambdaS0S0320000_16.z4, aLambdaS0S0320000_16.z3, 1));
        if (C701330RWe.LJJJZ((ShortVideoContext) aLambdaS0S0320000_16.l2) || aLambdaS0S0320000_16.z4) {
            AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey3 = AwemeSessionRatioStrategyKey.RATIO_1_TO_1;
            boolean zLIZJ = C0R9S.LIZJ(awemeCaptureSessionKey.toString(), C698410RKy.LIZIZ((ShortVideoContext) aLambdaS0S0320000_16.l2), C701330RWe.LJJLIIIIJ((ShortVideoContext) aLambdaS0S0320000_16.l2));
            session.LIZ(awemeSessionRatioStrategyKey3, zLIZJ, zLIZJ, new ALambdaS900S0100000_16((C705310Reo) aLambdaS0S0320000_16.l1, 730));
            if (C698080RJr.LJ()) {
                session.LIZIZ(Boolean.TRUE);
            }
            if (C698080RJr.LJFF()) {
                session.LIZJ(Boolean.TRUE);
            }
        }
        session.initCameraFacing(((CameraLogicComponentConfigure) aLambdaS0S0320000_16.l0).LIZLLL);
        if ((ToolRecordDownFps.allEnabled() || ((ShortVideoContext) aLambdaS0S0320000_16.l2).u6) && (CameraFpsMin.getValue() != CameraFpsMin.getDefault() || CameraFpsMax.getValue() != CameraFpsMax.getDefault())) {
            session.fpsRange(Integer.valueOf(CameraFpsMin.getValue()), Integer.valueOf(CameraFpsMax.getValue()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0320000_16 aLambdaS0S0320000_16, Object obj) {
        IStrategicalContextBuilder session = (IStrategicalContextBuilder) obj;
        Intrinsics.checkNotNullParameter(session, "$this$session");
        if ((ToolRecordDownFps.allEnabled() || ((ShortVideoContext) aLambdaS0S0320000_16.l2).u6) && (CameraFpsMin.getValue() != CameraFpsMin.getDefault() || CameraFpsMax.getValue() != CameraFpsMax.getDefault())) {
            session.fpsRange(Integer.valueOf(CameraFpsMin.getValue()), Integer.valueOf(CameraFpsMax.getValue()));
        }
        ((C705310Reo) aLambdaS0S0320000_16.l1).LIZ(RecordRatioApiComponent.StrategyTag.OTHER);
        C705310Reo c705310Reo = (C705310Reo) aLambdaS0S0320000_16.l1;
        session.outputSize(c705310Reo.LIZJ, c705310Reo.LIZJ());
        session.previewRatio(PreviewRatio.RATIO_9_TO_16);
        session.initCameraFacing(((CameraLogicComponentConfigure) aLambdaS0S0320000_16.l0).LIZLLL);
        if (RatioSupport1TO1.LIZ() || C701330RWe.LJJJZ((ShortVideoContext) aLambdaS0S0320000_16.l2) || aLambdaS0S0320000_16.z4 || aLambdaS0S0320000_16.z3) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "CaptureImpl createCaptureServiceFactory: register video session and set initialize preview size");
            C705310Reo c705310Reo2 = (C705310Reo) aLambdaS0S0320000_16.l1;
            session.renderSize(c705310Reo2.LIZJ, c705310Reo2.LIZJ());
            C705310Reo c705310Reo3 = (C705310Reo) aLambdaS0S0320000_16.l1;
            session.previewSize(c705310Reo3.LIZJ, c705310Reo3.LIZJ());
            session.fitMode(((C705310Reo) aLambdaS0S0320000_16.l1).LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0320000_16 aLambdaS0S0320000_16, Object obj) {
        IStrategicalContextBuilder session = (IStrategicalContextBuilder) obj;
        Intrinsics.checkNotNullParameter(session, "$this$session");
        if ((ToolRecordDownFps.allEnabled() || ((ShortVideoContext) aLambdaS0S0320000_16.l2).u6) && (CameraFpsMin.getValue() != CameraFpsMin.getDefault() || CameraFpsMax.getValue() != CameraFpsMax.getDefault())) {
            session.fpsRange(Integer.valueOf(CameraFpsMin.getValue()), Integer.valueOf(CameraFpsMax.getValue()));
        }
        AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey = AwemeSessionRatioStrategyKey.RATIO_9_TO_16;
        AwemeCaptureSessionKey awemeCaptureSessionKey = AwemeCaptureSessionKey.QUICK_SHOOT;
        boolean zLJFF = C0R9S.LJFF(awemeCaptureSessionKey.toString(), C698410RKy.LIZIZ((ShortVideoContext) aLambdaS0S0320000_16.l2), C701330RWe.LJJLIIIIJ((ShortVideoContext) aLambdaS0S0320000_16.l2));
        session.LIZ(awemeSessionRatioStrategyKey, zLJFF, zLJFF, new ALambdaS6S0220000_16((C705310Reo) aLambdaS0S0320000_16.l1, (ShortVideoContext) aLambdaS0S0320000_16.l2, aLambdaS0S0320000_16.z4, aLambdaS0S0320000_16.z3, 2));
        AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey2 = AwemeSessionRatioStrategyKey.RATIO_3_TO_4;
        boolean zLIZLLL = C0R9S.LIZLLL(awemeCaptureSessionKey.toString(), Ratio.RATIO_9_TO_16, C698410RKy.LIZIZ((ShortVideoContext) aLambdaS0S0320000_16.l2), C701330RWe.LJJLIIIIJ((ShortVideoContext) aLambdaS0S0320000_16.l2));
        session.LIZ(awemeSessionRatioStrategyKey2, zLIZLLL, zLIZLLL, new ALambdaS6S0220000_16((C705310Reo) aLambdaS0S0320000_16.l1, (ShortVideoContext) aLambdaS0S0320000_16.l2, aLambdaS0S0320000_16.z4, aLambdaS0S0320000_16.z3, 3));
        if (C701330RWe.LJJJZ((ShortVideoContext) aLambdaS0S0320000_16.l2) || aLambdaS0S0320000_16.z4) {
            AwemeSessionRatioStrategyKey awemeSessionRatioStrategyKey3 = AwemeSessionRatioStrategyKey.RATIO_1_TO_1;
            boolean zLIZJ = C0R9S.LIZJ(awemeCaptureSessionKey.toString(), C698410RKy.LIZIZ((ShortVideoContext) aLambdaS0S0320000_16.l2), C701330RWe.LJJLIIIIJ((ShortVideoContext) aLambdaS0S0320000_16.l2));
            session.LIZ(awemeSessionRatioStrategyKey3, zLIZJ, zLIZJ, new ALambdaS900S0100000_16((C705310Reo) aLambdaS0S0320000_16.l1, 732));
        }
        session.initCameraFacing(((CameraLogicComponentConfigure) aLambdaS0S0320000_16.l0).LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0320000_16 aLambdaS0S0320000_16, Object obj) {
        IStrategicalContextBuilder session = (IStrategicalContextBuilder) obj;
        Intrinsics.checkNotNullParameter(session, "$this$session");
        if ((ToolRecordDownFps.allEnabled() || ((ShortVideoContext) aLambdaS0S0320000_16.l2).u6) && (CameraFpsMin.getValue() != CameraFpsMin.getDefault() || CameraFpsMax.getValue() != CameraFpsMax.getDefault())) {
            session.fpsRange(Integer.valueOf(CameraFpsMin.getValue()), Integer.valueOf(CameraFpsMax.getValue()));
        }
        ((C705310Reo) aLambdaS0S0320000_16.l1).LIZ(RecordRatioApiComponent.StrategyTag.OTHER);
        C705310Reo c705310Reo = (C705310Reo) aLambdaS0S0320000_16.l1;
        session.outputSize(c705310Reo.LIZJ, c705310Reo.LIZJ());
        session.previewRatio(PreviewRatio.RATIO_9_TO_16);
        session.initCameraFacing(((CameraLogicComponentConfigure) aLambdaS0S0320000_16.l0).LIZLLL);
        if (RatioSupport1TO1.LIZ() || C701330RWe.LJJJZ((ShortVideoContext) aLambdaS0S0320000_16.l2) || aLambdaS0S0320000_16.z4 || aLambdaS0S0320000_16.z3) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "CaptureImpl createCaptureServiceFactory: register video session and set initialize preview size");
            C705310Reo c705310Reo2 = (C705310Reo) aLambdaS0S0320000_16.l1;
            session.renderSize(c705310Reo2.LIZJ, c705310Reo2.LIZJ());
            C705310Reo c705310Reo3 = (C705310Reo) aLambdaS0S0320000_16.l1;
            session.previewSize(c705310Reo3.LIZJ, c705310Reo3.LIZJ());
            session.fitMode(((C705310Reo) aLambdaS0S0320000_16.l1).LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS0S0320000_16 aLambdaS0S0320000_16, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String currentEffect;
        RecordPresetResource recordPresetResource;
        BizData bizData;
        Map<String, String> passThrough;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS0S0320000_16.l2).F);
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS0S0320000_16.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("shoot_enter_from", ((ShortVideoContext) aLambdaS0S0320000_16.l2).getEditReportModel().getShootEnterFrom());
        creativeMobEvent.appendParam("enter_from", ((ShortVideoContext) aLambdaS0S0320000_16.l2).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("enter_method", ((ShortVideoContext) aLambdaS0S0320000_16.l2).getEditReportModel().getEnterMethod());
        creativeMobEvent.appendParam("comment_enter_from", ((ShortVideoContext) aLambdaS0S0320000_16.l2).getEditReportModel().getCommentEnterFrom());
        creativeMobEvent.appendParam("comment_enter_method", ((ShortVideoContext) aLambdaS0S0320000_16.l2).getEditReportModel().getCommentEnterMethod());
        boolean z = aLambdaS0S0320000_16.z3;
        String str6 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_use_beauty", str);
        if (!aLambdaS0S0320000_16.z4) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_use_filter", str2);
        if (((InterfaceC687550QrG) aLambdaS0S0320000_16.l0).getCameraFacing() != 1) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_use_switch", str3);
        if (((InterfaceC687550QrG) aLambdaS0S0320000_16.l0).i0() == 0) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_use_flash", str4);
        Creation creation = ((ShortVideoContext) aLambdaS0S0320000_16.l2).U6;
        if (creation == null || (bizData = creation.getBizData()) == null || (passThrough = bizData.getPassThrough()) == null || (str5 = passThrough.get("today_in_past")) == null) {
            str5 = "0";
        }
        creativeMobEvent.appendParam("today_in_past", str5);
        creativeMobEvent.appendParam("aigc_type", ((ShortVideoContext) aLambdaS0S0320000_16.l2).getEditReportModel().getAigcType());
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS0S0320000_16.l2;
        String musicId = shortVideoContext.d;
        String str7 = "";
        if (musicId == null && ((recordPresetResource = shortVideoContext.L1) == null || (musicId = recordPresetResource.getMusicId()) == null)) {
            musicId = "";
        }
        creativeMobEvent.appendParam("music_id", musicId);
        EditReportModel editReportModel = ((ShortVideoContext) aLambdaS0S0320000_16.l2).getEditReportModel();
        if (editReportModel != null && (currentEffect = editReportModel.getCurrentEffect()) != null) {
            str7 = currentEffect;
        }
        creativeMobEvent.appendParam("prop_id", str7);
        if (!CreativePermissionManager.LIZLLL(31, C2317371Fga.LIZ)) {
            str6 = "0";
        }
        creativeMobEvent.appendParam("mic_permission", str6);
        C425370GfM.LIZ(creativeMobEvent, CreativeBizCoreMobEventName.RECORD_VIDEO, (ShortVideoContext) aLambdaS0S0320000_16.l2);
        MobUtilsKt.LJJJ(creativeMobEvent, (ShortVideoContext) aLambdaS0S0320000_16.l2);
        creativeMobEvent.appendParam(((ShortVideoContext) aLambdaS0S0320000_16.l2).getEditReportModel().getPassthoughMobParams());
        creativeMobEvent.appendParam(((ShortVideoContext) aLambdaS0S0320000_16.l2).getEditReportModel().getCoreTrackParams());
        creativeMobEvent.appendParam("is_default_prop", Intrinsics.areEqual((Boolean) aLambdaS0S0320000_16.l1, Boolean.TRUE) ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0320000_16(ShortVideoContext shortVideoContext, boolean z, boolean z2, InterfaceC687550QrG interfaceC687550QrG, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l2 = shortVideoContext;
        this.z3 = z;
        this.z4 = z2;
        this.l0 = interfaceC687550QrG;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0320000_16(ShortVideoContext shortVideoContext, boolean z, CameraLogicComponentConfigure cameraLogicComponentConfigure, C705310Reo c705310Reo, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l2 = shortVideoContext;
        this.z4 = z;
        this.l0 = cameraLogicComponentConfigure;
        this.l1 = c705310Reo;
        this.z3 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0320000_16(ShortVideoContext shortVideoContext, C705310Reo c705310Reo, CameraLogicComponentConfigure cameraLogicComponentConfigure, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l2 = shortVideoContext;
        this.l1 = c705310Reo;
        this.l0 = cameraLogicComponentConfigure;
        this.z4 = z;
        this.z3 = z2;
    }
}
