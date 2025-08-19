package kotlin.jvm.internal;

import X.C0G7D;
import X.C0GW1;
import X.C0RE4;
import X.C0RHL;
import X.C0RRL;
import X.C1339120kqJ;
import X.C1880570yvc;
import X.C2269431DlS;
import X.C3172014t;
import X.C686300QpF;
import X.C689820Quv;
import X.C692300Qyv;
import X.C756160Ted;
import X.InterfaceC680500Qft;
import X.InterfaceC681720Qhr;
import X.InterfaceC683580Qkr;
import X.InterfaceC686400QpP;
import X.InterfaceC689830Quw;
import X.InterfaceC690230Qva;
import X.InterfaceC690840QwZ;
import X.InterfaceC690940Qwj;
import X.InterfaceC694670R6o;
import android.os.SystemClock;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.creativex.recorder.beauty.RecordBeautyLogicComponent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.component.BeautyComponentLayerConfig;
import com.ss.android.ugc.aweme.frescomonitor.ToolsFrescoMonitorComponent;
import com.ss.android.ugc.aweme.property.CreationXBizExpr;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.publish.HealthLazyLoadShootComponentSwitch;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyComponent;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.RecordCKBeautyExperiment;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPageUIComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.MainRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.PropShootStickerComponentDirectLoad;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.SupportStickerComponentDelayLoad;
import com.ss.android.ugc.aweme.shortvideo.ui.component.AwemeFilterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.xbiz.CreationXBizRecordComponent;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.preset.EffectIconLoaderEarlyComponent;
import com.ss.android.ugc.aweme.sticker.preset.EffectIconLoaderEarlyManager;
import com.ss.android.ugc.aweme.sticker.type.game.GameStickerLogicComponent;
import com.ss.android.ugc.gamora.recorder.sticker.extention.CategoryExtLogicComponent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public class ALambdaS20S1400000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S1400000_16 aLambdaS20S1400000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("ve_mime_type", aLambdaS20S1400000_16.s0);
        creativeMobEvent.appendParam("import_type", ((C1880570yvc) aLambdaS20S1400000_16.l3).LIZIZ);
        creativeMobEvent.appendParam("success", Boolean.valueOf(!((Ref.BooleanRef) aLambdaS20S1400000_16.l1).element));
        creativeMobEvent.appendParam("uri", ((C1880570yvc) aLambdaS20S1400000_16.l3).LIZ.toString());
        if (((CharSequence) ((Ref.ObjectRef) aLambdaS20S1400000_16.l2).element).length() > 0) {
            creativeMobEvent.appendParam("img_mime_type", (String) ((Ref.ObjectRef) aLambdaS20S1400000_16.l2).element);
        }
        String str = aLambdaS20S1400000_16.s0;
        Intrinsics.checkNotNull(str);
        if (StringsKt__StringsJVMKt.startsWith(str, "image", true)) {
            creativeMobEvent.appendParam("media_type", "image");
        } else {
            String str2 = aLambdaS20S1400000_16.s0;
            Intrinsics.checkNotNull(str2);
            if (StringsKt__StringsJVMKt.startsWith(str2, UGCMonitor.TYPE_VIDEO, true)) {
                creativeMobEvent.appendParam("media_type", UGCMonitor.TYPE_VIDEO);
            }
        }
        C756160Ted c756160Ted = (C756160Ted) aLambdaS20S1400000_16.l4;
        if (c756160Ted != null) {
            creativeMobEvent.appendParam("width", c756160Ted.LIZ);
            creativeMobEvent.appendParam("height", c756160Ted.LIZIZ);
            creativeMobEvent.appendParam("fps", c756160Ted.LJII);
            creativeMobEvent.appendParam("duration", c756160Ted.LJFF);
            creativeMobEvent.appendParam("is_support_fast_import", c756160Ted.LJIILL);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S1400000_16 aLambdaS20S1400000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("ve_mime_type", aLambdaS20S1400000_16.s0);
        creativeMobEvent.appendParam("import_type", ((C1880570yvc) aLambdaS20S1400000_16.l3).LIZIZ);
        creativeMobEvent.appendParam("success", Boolean.valueOf(!((Ref.BooleanRef) aLambdaS20S1400000_16.l1).element));
        creativeMobEvent.appendParam("uri", ((C1880570yvc) aLambdaS20S1400000_16.l3).LIZ.toString());
        if (((CharSequence) ((Ref.ObjectRef) aLambdaS20S1400000_16.l2).element).length() > 0) {
            creativeMobEvent.appendParam("img_mime_type", (String) ((Ref.ObjectRef) aLambdaS20S1400000_16.l2).element);
        }
        String str = aLambdaS20S1400000_16.s0;
        Intrinsics.checkNotNull(str);
        if (StringsKt__StringsJVMKt.startsWith(str, "image", true)) {
            creativeMobEvent.appendParam("media_type", "image");
        } else {
            String str2 = aLambdaS20S1400000_16.s0;
            Intrinsics.checkNotNull(str2);
            if (StringsKt__StringsJVMKt.startsWith(str2, UGCMonitor.TYPE_VIDEO, true)) {
                creativeMobEvent.appendParam("media_type", UGCMonitor.TYPE_VIDEO);
            }
        }
        C756160Ted c756160Ted = (C756160Ted) aLambdaS20S1400000_16.l4;
        if (c756160Ted != null) {
            creativeMobEvent.appendParam("width", c756160Ted.LIZ);
            creativeMobEvent.appendParam("height", c756160Ted.LIZIZ);
            creativeMobEvent.appendParam("fps", c756160Ted.LJII);
            creativeMobEvent.appendParam("duration", c756160Ted.LJFF);
            creativeMobEvent.appendParam("is_support_fast_import", c756160Ted.LJIILL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S1400000_16 aLambdaS20S1400000_16, Object obj) {
        String stringValue;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraEffect effect;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "BasicEffectLogicScene#recordStickerLogicComponent");
        }
        Creation creation = ((MainRecordRootScene) aLambdaS20S1400000_16.l3).getShortVideoContext().U6;
        if (creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (effect = feature.getEffect()) == null || (stringValue = effect.getCustomPanelName()) == null) {
            stringValue = "";
        }
        if (stringValue.length() <= 0) {
            if (C3172014t.LIZ()) {
                stringValue = ABManager.getInstance().getStringValue(true, "tools_record_effect_panel", 31744, "record-effect-rd");
            } else {
                stringValue = "default";
            }
        }
        ((MainRecordRootScene) aLambdaS20S1400000_16.l3).getShortVideoContext().getEditReportModel().getShootWay();
        ((MainRecordRootScene) aLambdaS20S1400000_16.l3).getShortVideoContext().getEditReportModel().getEnterFrom();
        RecordStickerLogicComponent component = C0RRL.LIZIZ(it, aLambdaS20S1400000_16.s0, (ArrayList) aLambdaS20S1400000_16.l2, new ALambdaS141S1100000_16(stringValue, (MainRecordRootScene) aLambdaS20S1400000_16.l3, 39));
        ((AlsComponentBuilder) aLambdaS20S1400000_16.l4).getClass();
        Intrinsics.checkNotNullParameter(component, "component");
        component.afterInit$als_release(jUptimeMillis);
        return component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S1400000_16 aLambdaS20S1400000_16, Object obj) {
        RecordPresetResource recordPresetResource;
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        AttachOption attachOption = (AttachOption) aLambdaS20S1400000_16.l2;
        C692300Qyv c692300Qyv = (C692300Qyv) aLambdaS20S1400000_16.l1;
        MainRecordRootScene mainRecordRootScene = (MainRecordRootScene) aLambdaS20S1400000_16.l4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(AwemeRecordControlComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC683580Qkr.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        String str = null;
        attach.LIZ.LIZ(null, attachOption, c692300Qyv, InterfaceC683580Qkr.class, AwemeRecordControlComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, mainRecordRootScene, 219));
        if (CreationXBizExpr.LIZ()) {
            AttachOption attachOption2 = AttachOption.IMMEDIATE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(CreationXBizRecordComponent.class.getName());
            sb2.append(" api ");
            sb2.append(InterfaceC694670R6o.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            str = null;
            attach.LIZ.LIZ(null, attachOption2, null, InterfaceC694670R6o.class, CreationXBizRecordComponent.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 241));
        }
        boolean zLJIL = C0RE4.LJIL(((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext());
        AttachOption attachOption3 = (AttachOption) aLambdaS20S1400000_16.l2;
        C692300Qyv c692300Qyv2 = (C692300Qyv) aLambdaS20S1400000_16.l1;
        MainRecordRootScene mainRecordRootScene2 = (MainRecordRootScene) aLambdaS20S1400000_16.l4;
        if (zLJIL) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("register component ");
            sb3.append(AwemeFilterLogicComponent.class.getName());
            sb3.append(" api ");
            sb3.append(InterfaceC689830Quw.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb3));
            attach.LIZ.LIZ(str, attachOption3, c692300Qyv2, InterfaceC689830Quw.class, AwemeFilterLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, mainRecordRootScene2, 221));
        }
        if (!BeautyComponentLayerConfig.LIZ() && RecordCKBeautyExperiment.LIZ(((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext())) {
            boolean zLJIILJJIL = C0RE4.LJIILJJIL(((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext(), true);
            AttachOption attachOption4 = (AttachOption) aLambdaS20S1400000_16.l2;
            C692300Qyv c692300Qyv3 = (C692300Qyv) aLambdaS20S1400000_16.l1;
            MainRecordRootScene mainRecordRootScene3 = (MainRecordRootScene) aLambdaS20S1400000_16.l4;
            if (zLJIILJJIL) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("register component ");
                sb4.append(CKRecordBeautyComponent.class.getName());
                sb4.append(" api ");
                sb4.append(InterfaceC690840QwZ.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb4));
                attach.LIZ.LIZ(null, attachOption4, c692300Qyv3, InterfaceC690840QwZ.class, CKRecordBeautyComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, mainRecordRootScene3, 222));
            }
        } else if (!RecordCKBeautyExperiment.LIZ(((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext())) {
            boolean zLJIILJJIL2 = C0RE4.LJIILJJIL(((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext(), true);
            AttachOption attachOption5 = (AttachOption) aLambdaS20S1400000_16.l2;
            C692300Qyv c692300Qyv4 = (C692300Qyv) aLambdaS20S1400000_16.l1;
            if (zLJIILJJIL2) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("register component ");
                sb5.append(RecordBeautyLogicComponent.class.getName());
                sb5.append(" api ");
                sb5.append(InterfaceC690940Qwj.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb5));
                attach.LIZ.LIZ(str, attachOption5, c692300Qyv4, InterfaceC690940Qwj.class, RecordBeautyLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 242));
            }
        }
        AttachOption attachOptionLIZ = C689820Quv.LIZ(((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext(), (AttachOption) aLambdaS20S1400000_16.l2);
        ShortVideoContext shortVideoContext = ((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext();
        C692300Qyv c692300Qyv5 = (C692300Qyv) aLambdaS20S1400000_16.l1;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if ((((Boolean) PropShootStickerComponentDirectLoad.LIZ.getValue()).booleanValue() && (recordPresetResource = shortVideoContext.L1) != null && recordPresetResource.containsEffect()) || EnableRecordEffectIconOpti.LIZIZ || !((Boolean) SupportStickerComponentDelayLoad.LIZ.getValue()).booleanValue()) {
            c692300Qyv5 = null;
        }
        ToolsLogUtil.e(C1339120kqJ.LIZIZ, "StickerRootComponent", "camera: stickerLoadOption-" + attachOptionLIZ + " stickerAttachAction-" + c692300Qyv5);
        boolean zLJIJJ = C0RE4.LJIJJ(((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext(), true);
        MainRecordRootScene mainRecordRootScene4 = (MainRecordRootScene) aLambdaS20S1400000_16.l4;
        String str2 = aLambdaS20S1400000_16.s0;
        ArrayList arrayList = (ArrayList) aLambdaS20S1400000_16.l3;
        if (zLJIJJ) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("register component ");
            sb6.append(RecordStickerLogicComponent.class.getName());
            sb6.append(" api ");
            sb6.append(C0RHL.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb6));
            attach.LIZ.LIZ(null, attachOptionLIZ, c692300Qyv5, C0RHL.class, RecordStickerLogicComponent.class, new ALambdaS20S1400000_16(new C0GW1(), attach, mainRecordRootScene4, str2, arrayList, 2));
        }
        if (C0RE4.LJIJJ(((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext(), true) && ((EnableRecordEffectIconOpti.LJIILIIL || EnableRecordEffectIconOpti.LJIILLIIL) && EffectIconLoaderEarlyManager.LIZIZ(((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext()))) {
            AttachOption attachOption6 = AttachOption.IMMEDIATE;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("register component ");
            sb7.append(EffectIconLoaderEarlyComponent.class.getName());
            sb7.append(" api ");
            sb7.append(InterfaceC681720Qhr.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb7));
            attach.LIZ.LIZ(null, attachOption6, null, InterfaceC681720Qhr.class, EffectIconLoaderEarlyComponent.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 243));
        }
        AttachOption attachOption7 = (AttachOption) aLambdaS20S1400000_16.l2;
        AttachOption attachOption8 = AttachOption.IMMEDIATE;
        if (attachOptionLIZ == attachOption8) {
            attachOption7 = attachOption8;
        }
        boolean zLJIJJ2 = C0RE4.LJIJJ(((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext(), true);
        C692300Qyv c692300Qyv6 = (C692300Qyv) aLambdaS20S1400000_16.l1;
        MainRecordRootScene mainRecordRootScene5 = (MainRecordRootScene) aLambdaS20S1400000_16.l4;
        if (zLJIJJ2) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("register component ");
            sb8.append(GameStickerLogicComponent.class.getName());
            sb8.append(" api ");
            sb8.append(InterfaceC680500Qft.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb8));
            attach.LIZ.LIZ(null, attachOption7, c692300Qyv6, InterfaceC680500Qft.class, GameStickerLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, mainRecordRootScene5, 223));
        }
        boolean zLJIJJ3 = C0RE4.LJIJJ(((MainRecordRootScene) aLambdaS20S1400000_16.l4).getShortVideoContext(), true);
        AttachOption attachOption9 = (AttachOption) aLambdaS20S1400000_16.l2;
        C692300Qyv c692300Qyv7 = (C692300Qyv) aLambdaS20S1400000_16.l1;
        if (zLJIJJ3) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("register component ");
            sb9.append(CategoryExtLogicComponent.class.getName());
            sb9.append(" api ");
            sb9.append(C0G7D.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb9));
            attach.LIZ.LIZ(null, attachOption9, c692300Qyv7, C0G7D.class, CategoryExtLogicComponent.class, new ALambdaS482S0200000_9(new C0GW1(), attach, 107));
        }
        MainRecordRootScene mainRecordRootScene6 = (MainRecordRootScene) aLambdaS20S1400000_16.l4;
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("register component ");
        sb10.append(RecordPageUIComponent.class.getName());
        sb10.append(" api ");
        sb10.append(InterfaceC690230Qva.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb10));
        attach.LIZ.LIZ(null, attachOption8, null, InterfaceC690230Qva.class, RecordPageUIComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, mainRecordRootScene6, 220));
        if (!((Boolean) HealthLazyLoadShootComponentSwitch.LIZ.getValue()).booleanValue()) {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("register component ");
            sb11.append(C686300QpF.class.getName());
            sb11.append(" api ");
            sb11.append(InterfaceC686400QpP.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb11));
            attach.LIZ.LIZ(null, attachOption8, null, InterfaceC686400QpP.class, C686300QpF.class, new ALambdaS489S0200000_16(new C0GW1(), attach, 244));
        }
        ToolsFrescoMonitorComponent.Companion companion = ToolsFrescoMonitorComponent.Companion;
        ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene = ALSComponentFirstFrameMonitor$MonitorScene.SHOOT_PAGE;
        AFLambdaS335S0000000_37 aFLambdaS335S0000000_37 = AFLambdaS335S0000000_37.get$arr$(669);
        companion.getClass();
        ToolsFrescoMonitorComponent.Companion.LIZ(attach, aLSComponentFirstFrameMonitor$MonitorScene, aFLambdaS335S0000000_37);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S1400000_16(String str, String str2, C1880570yvc c1880570yvc, Ref.BooleanRef booleanRef, Ref.ObjectRef<String> objectRef, C756160Ted c756160Ted) {
        super(1);
        this.$t = c756160Ted;
        this.s0 = str;
        this.l3 = str2;
        this.l1 = c1880570yvc;
        this.l2 = booleanRef;
        this.l4 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S1400000_16(AttachOption attachOption, AttachOption attachOption2, C692300Qyv<Boolean> c692300Qyv, MainRecordRootScene mainRecordRootScene, String str, ArrayList<StickerWrapper> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l2 = attachOption;
        this.l1 = attachOption2;
        this.l4 = c692300Qyv;
        this.s0 = mainRecordRootScene;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1400000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, MainRecordRootScene mainRecordRootScene, String str, ArrayList arrayList, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gw1;
        this.l4 = alsComponentBuilder;
        this.l3 = mainRecordRootScene;
        this.s0 = str;
        this.l2 = arrayList;
    }
}
