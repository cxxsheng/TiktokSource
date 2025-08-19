package kotlin.jvm.internal;

import X.C0GHW;
import X.C418540GMn;
import X.C424650GeC;
import X.C687760Qrb;
import android.app.Activity;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aigc.model.AICreationInfiniAvatar;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.AICreationLoraFixLoraPostProcessAnr;
import com.ss.android.ugc.aweme.services.composer.editor.AICreationComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ALambdaS0S8510000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l10;
    public Object l11;
    public Object l12;
    public Object l8;
    public Object l9;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;
    public String s5;
    public String s6;
    public String s7;
    public boolean z13;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S8510000_9 aLambdaS0S8510000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS33S2100000_9(aLambdaS0S8510000_9.s5, TEImageFactory.getImageInfo(((Activity) aLambdaS0S8510000_9.l8).getContentResolver(), aLambdaS0S8510000_9.s5), aLambdaS0S8510000_9.s3, 14));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        final C0GHW c0ghw = (C0GHW) aLambdaS0S8510000_9.l12;
        final String str = aLambdaS0S8510000_9.s1;
        final Effect effect = (Effect) aLambdaS0S8510000_9.l10;
        final String str2 = aLambdaS0S8510000_9.s4;
        final String str3 = aLambdaS0S8510000_9.s5;
        final boolean z = aLambdaS0S8510000_9.z13;
        final String str4 = aLambdaS0S8510000_9.s6;
        final String str5 = aLambdaS0S8510000_9.s0;
        final String str6 = aLambdaS0S8510000_9.s7;
        final String str7 = aLambdaS0S8510000_9.s3;
        final String str8 = aLambdaS0S8510000_9.s2;
        final List list = (List) aLambdaS0S8510000_9.l11;
        final List list2 = (List) aLambdaS0S8510000_9.l9;
        pack.aiCreationComposer(new Function1<AICreationComposer, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask$launchToInfiniEditActivityWithoutDraft$buildSingleImagePack$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AICreationComposer aICreationComposer) {
                String str9;
                String strLJI;
                String json;
                AICreationComposer aiCreationComposer = aICreationComposer;
                Intrinsics.checkNotNullParameter(aiCreationComposer, "$this$aiCreationComposer");
                C0GHW c0ghw2 = c0ghw;
                List<String> list3 = c0ghw2.LIZLLL;
                String str10 = c0ghw2.LJFF;
                Boolean boolValueOf = c0ghw2.LJII;
                if (boolValueOf == null) {
                    boolValueOf = Boolean.valueOf(Intrinsics.areEqual(AIType.AIUGCLora.getValue(), str));
                }
                Effect effect2 = effect;
                Boolean boolValueOf2 = null;
                if (effect2 != null && C418540GMn.LJJI(effect2) != null) {
                    str9 = SyncSampleEntry.TYPE;
                } else {
                    str9 = "async";
                }
                Effect effect3 = effect;
                if (effect3 != null && C418540GMn.LJJI(effect3) != null) {
                    AICreationLoraPreDownloader aICreationLoraPreDownloader = AICreationLoraPreDownloader.LIZ;
                    String str11 = str2;
                    aICreationLoraPreDownloader.getClass();
                    strLJI = AICreationLoraPreDownloader.LJI(str11);
                    if (strLJI == null) {
                        strLJI = str3;
                    }
                } else {
                    strLJI = str3;
                }
                if (AICreationLoraFixLoraPostProcessAnr.LIZ()) {
                    boolValueOf2 = Boolean.valueOf(z);
                }
                boolean zAreEqual = Intrinsics.areEqual(str4, "custom_ugc_lora");
                C0GHW c0ghw3 = c0ghw;
                Boolean bool = boolValueOf;
                AIGCUGCLORAData aIGCUGCLORAData = new AIGCUGCLORAData(bool, Boolean.valueOf(c0ghw3.LIZJ), c0ghw3.LJ, null, null, null, null, null, null, str9, null, null, null, strLJI, -1, null, null, Boolean.valueOf(zAreEqual), null, null, null, null, c0ghw3.LJIIIIZZ, null, null, null, null, boolValueOf2);
                String str12 = c0ghw.LJI;
                AIGCMobData aIGCMobData = new AIGCMobData(null, null, null, str5, null);
                AICreationQueueInfo aICreationQueueInfo = new AICreationQueueInfo(false, -1, str6, 60000L, null, 0L, "", null, "", "", AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage.getValue(), null);
                Effect effect4 = effect;
                String str13 = str7;
                String str14 = str8;
                String str15 = str;
                List<String> list4 = list;
                String str16 = str3;
                String str17 = str2;
                List<AICreationInfiniAvatar> list5 = list2;
                String str18 = str4;
                if (effect4 != null) {
                    json = GsonUtil.toJson(effect4);
                } else {
                    json = null;
                }
                aiCreationComposer.setAiCreationModel(new AICreationModel(true, effect4, str13, list3, json, str14, null, null, null, null, aIGCMobData, str15, list4, str16, null, null, null, aIGCUGCLORAData, null, null, null, null, null, aICreationQueueInfo, null, null, null, str10, null, null, effect4, "async", str17, null, list5, str12, str18, null, null, null, null));
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S8510000_9 aLambdaS0S8510000_9, Object obj) {
        String str;
        String shootWay;
        String str2;
        String enterFrom;
        Integer numValueOf;
        int iIntValue;
        EditReportModel editReportModel;
        Map<String, Map<String, String>> presetTrackParamsForEvents;
        Map<String, String> map;
        EditReportModel editReportModel2;
        EditReportModel editReportModel3;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", aLambdaS0S8510000_9.s3);
        creativeMobEvent.appendParam("prop_req_id", aLambdaS0S8510000_9.s4);
        creativeMobEvent.appendParam("impr_position", (Integer) aLambdaS0S8510000_9.l10);
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS0S8510000_9.l12;
        String str3 = null;
        if (shortVideoContext != null) {
            str = shortVideoContext.F;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("creation_id", str);
        ShortVideoContext shortVideoContext2 = (ShortVideoContext) aLambdaS0S8510000_9.l12;
        if (shortVideoContext2 != null && (editReportModel3 = shortVideoContext2.getEditReportModel()) != null) {
            shootWay = editReportModel3.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        ShortVideoContext shortVideoContext3 = (ShortVideoContext) aLambdaS0S8510000_9.l12;
        if (shortVideoContext3 != null) {
            str2 = shortVideoContext3.d5;
        } else {
            str2 = null;
        }
        creativeMobEvent.appendParam("plus_icon_type", str2);
        creativeMobEvent.appendParam("is_default_prop", Intrinsics.areEqual((Boolean) aLambdaS0S8510000_9.l11, Boolean.TRUE) ? 1 : 0);
        ShortVideoContext shortVideoContext4 = (ShortVideoContext) aLambdaS0S8510000_9.l12;
        if (shortVideoContext4 != null && (editReportModel2 = shortVideoContext4.getEditReportModel()) != null) {
            enterFrom = editReportModel2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("prop_selected_from", aLambdaS0S8510000_9.s5);
        creativeMobEvent.appendParam("tab_type", aLambdaS0S8510000_9.s6);
        ShortVideoContext shortVideoContext5 = (ShortVideoContext) aLambdaS0S8510000_9.l12;
        if (shortVideoContext5 != null) {
            numValueOf = Integer.valueOf(shortVideoContext5.P2);
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("camera_direction", C424650GeC.LIZ(numValueOf));
        ShortVideoContext shortVideoContext6 = (ShortVideoContext) aLambdaS0S8510000_9.l12;
        if (shortVideoContext6 != null) {
            str3 = shortVideoContext6.m5;
        }
        creativeMobEvent.appendParam("from_prop_id", str3);
        ShortVideoContext shortVideoContext7 = (ShortVideoContext) aLambdaS0S8510000_9.l12;
        if (shortVideoContext7 != null) {
            creativeMobEvent.appendParam("record_mode", C687760Qrb.LIZIZ(shortVideoContext7.x2));
        }
        creativeMobEvent.appendParam("effect_provider", (Integer) aLambdaS0S8510000_9.l9);
        creativeMobEvent.appendParam("upload_method", aLambdaS0S8510000_9.s7);
        creativeMobEvent.appendParam("aigc_type", aLambdaS0S8510000_9.s0);
        creativeMobEvent.appendParam("original_prop_id", aLambdaS0S8510000_9.s2);
        Integer num = (Integer) aLambdaS0S8510000_9.l8;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 999999;
        }
        creativeMobEvent.appendParam("aigc_estimated_duration", iIntValue);
        creativeMobEvent.appendParam("aigc_loading_type", AIGCMobUtils.LJIIJ((Integer) aLambdaS0S8510000_9.l8));
        creativeMobEvent.appendParam("is_multi_content", aLambdaS0S8510000_9.z13 ? 1 : 0);
        creativeMobEvent.appendParamIfNotNull("aigc_mix_type", aLambdaS0S8510000_9.s1);
        ShortVideoContext shortVideoContext8 = (ShortVideoContext) aLambdaS0S8510000_9.l12;
        if (shortVideoContext8 != null && (editReportModel = shortVideoContext8.getEditReportModel()) != null && (presetTrackParamsForEvents = editReportModel.getPresetTrackParamsForEvents()) != null && (map = presetTrackParamsForEvents.get("upload_prop_content_finish")) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S8510000_9(Activity activity, Activity activity2, String str, String str2, C0GHW c0ghw, String str3, Effect effect, String str4, boolean z, String str5, String str6, String str7, String str8, List<String> list, List<AICreationInfiniAvatar> list2) {
        super(1);
        this.$t = list2;
        this.l8 = activity;
        this.s5 = activity2;
        this.s3 = str;
        this.l12 = str2;
        this.s1 = c0ghw;
        this.l10 = str3;
        this.s4 = effect;
        this.z13 = str4;
        this.s6 = z;
        this.s0 = str5;
        this.s7 = str6;
        this.s2 = str7;
        this.l11 = str8;
        this.l9 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S8510000_9(String str, String str2, Integer num, ShortVideoContext shortVideoContext, Boolean bool, String str3, String str4, Integer num2, String str5, String str6, String str7, Integer num3, boolean z, String str8, int i) {
        super(1);
        this.$t = i;
        this.s3 = str;
        this.s4 = str2;
        this.l10 = num;
        this.l12 = shortVideoContext;
        this.l11 = bool;
        this.s5 = str3;
        this.s6 = str4;
        this.l9 = num2;
        this.s7 = str5;
        this.s0 = str6;
        this.s2 = str7;
        this.l8 = num3;
        this.z13 = z;
        this.s1 = str8;
    }
}
