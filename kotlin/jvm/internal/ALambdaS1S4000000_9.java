package kotlin.jvm.internal;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ALambdaS1S4000000_9 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        final String str = aLambdaS1S4000000_9.s1;
        final String str2 = aLambdaS1S4000000_9.s0;
        final String str3 = aLambdaS1S4000000_9.s3;
        final String str4 = aLambdaS1S4000000_9.s2;
        creation.setBizData(CreationDslKt.bizData(new Function1<BizDataDsl, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$launchToInfiniEditActivityWithoutDraftFromIM$creationData$1$5$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BizDataDsl bizDataDsl) {
                ImShootBaseData baseData;
                ImShootBaseData baseData2;
                ImShootBaseData baseData3;
                ImShootBaseData baseData4;
                BizDataDsl bizData = bizDataDsl;
                Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
                bizData.setShootWay("im_mango");
                bizData.setCreationId(str);
                InfiniIMShareModel infiniIMShareModel = new InfiniIMShareModel(false, false, false, false, false, new HashMap(), null, null, null, null, null, null, null, null, 0, null, false, false, false, false, false, null, null, null, null, null, false, null, false, null);
                String str5 = str2;
                String str6 = str3;
                String str7 = str4;
                IMStartEditPageParam startEditPageParam = infiniIMShareModel.getStartEditPageParam();
                if (startEditPageParam != null && (baseData4 = startEditPageParam.getBaseData()) != null) {
                    baseData4.setConversationId(str5);
                }
                infiniIMShareModel.setTaskId(str6);
                IMStartEditPageParam startEditPageParam2 = infiniIMShareModel.getStartEditPageParam();
                if (startEditPageParam2 != null && (baseData3 = startEditPageParam2.getBaseData()) != null) {
                    baseData3.setStartActivityClass(str7);
                }
                IMStartEditPageParam startEditPageParam3 = infiniIMShareModel.getStartEditPageParam();
                if (startEditPageParam3 != null && (baseData2 = startEditPageParam3.getBaseData()) != null) {
                    baseData2.setEnterMethod("click_notice");
                }
                infiniIMShareModel.setAigcEffect(true);
                IMStartEditPageParam startEditPageParam4 = infiniIMShareModel.getStartEditPageParam();
                if (startEditPageParam4 != null && (baseData = startEditPageParam4.getBaseData()) != null) {
                    baseData.setConversationType(ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getConversationService().LJIIJ(str5));
                }
                infiniIMShareModel.setToUserId(ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getConversationService().LJIIJJI(str5));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(PassDataType.IM_SHARE, infiniIMShareModel);
                bizData.setComposerPassData(linkedHashMap);
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("aigc_generated_mode", aLambdaS1S4000000_9.s0);
        creativeMobEvent.appendParam("aigc_type", aLambdaS1S4000000_9.s1);
        creativeMobEvent.appendParam("prop_list", aLambdaS1S4000000_9.s3);
        creativeMobEvent.appendParam("enter_from", aLambdaS1S4000000_9.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S4000000_9.s3);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS1S4000000_9.s0);
        creativeMobEvent.appendParam("role_type", aLambdaS1S4000000_9.s2);
        creativeMobEvent.appendParam("click_type", aLambdaS1S4000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S4000000_9.s2);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS1S4000000_9.s0);
        creativeMobEvent.appendParam("to_status", aLambdaS1S4000000_9.s3);
        creativeMobEvent.appendParam("from_status", aLambdaS1S4000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_enter_from", aLambdaS1S4000000_9.s1);
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S4000000_9.s2);
        creativeMobEvent.appendParam("creation_id", aLambdaS1S4000000_9.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS1S4000000_9.s3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS1S4000000_9.s1;
        if (str == null) {
            str = "no_message";
        }
        creativeMobEvent.appendParam("error_desc", str);
        String str2 = aLambdaS1S4000000_9.s0;
        if (str2 == null) {
            str2 = "mo_id";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS1S4000000_9.s2);
        creativeMobEvent.appendParam("step", aLambdaS1S4000000_9.s3);
        if (aLambdaS1S4000000_9.s0 != null) {
            creativeMobEvent.appendParam("status", 0);
        } else {
            creativeMobEvent.appendParam("status", 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S4000000_9.s3);
        creativeMobEvent.appendParam("enter_from", aLambdaS1S4000000_9.s0);
        creativeMobEvent.appendParam("lora_ai_ugc_type", aLambdaS1S4000000_9.s1);
        creativeMobEvent.appendParam("prop_id", aLambdaS1S4000000_9.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S4000000_9.s2);
        creativeMobEvent.appendParam("lora_ai_ugc_type", aLambdaS1S4000000_9.s0);
        creativeMobEvent.appendParam("warning_type", aLambdaS1S4000000_9.s3);
        creativeMobEvent.appendParam("prop_id", aLambdaS1S4000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("aigc_generated_mode", aLambdaS1S4000000_9.s0);
        creativeMobEvent.appendParam("aigc_type", aLambdaS1S4000000_9.s1);
        creativeMobEvent.appendParam("prop_list", aLambdaS1S4000000_9.s3);
        creativeMobEvent.appendParam("enter_from", aLambdaS1S4000000_9.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S4000000_9.s2);
        creativeMobEvent.appendParam("lora_ai_ugc_type", aLambdaS1S4000000_9.s0);
        creativeMobEvent.appendParam("warning_type", aLambdaS1S4000000_9.s3);
        creativeMobEvent.appendParam("prop_id", aLambdaS1S4000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("aigc_generated_mode", aLambdaS1S4000000_9.s0);
        creativeMobEvent.appendParam("aigc_type", aLambdaS1S4000000_9.s1);
        creativeMobEvent.appendParam("prop_list", aLambdaS1S4000000_9.s3);
        creativeMobEvent.appendParam("enter_from", aLambdaS1S4000000_9.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS1S4000000_9.s1);
        creativeMobEvent.appendParam("enter_method", aLambdaS1S4000000_9.s2);
        creativeMobEvent.appendParam("ai_entrance", aLambdaS1S4000000_9.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS1S4000000_9.s3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S4000000_9 aLambdaS1S4000000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(AFLambdaS362S0000000_9.get$arr$(470)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS21S2000000_9(aLambdaS1S4000000_9.s0, aLambdaS1S4000000_9.s1, 11)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(818)));
        creation.setCallback(CreationDslKt.callback(new ALambdaS35S2000000_53(aLambdaS1S4000000_9.s2, aLambdaS1S4000000_9.s3, 1)));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS1S4000000_9(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            switch(r7) {
                case 0: goto L55;
                case 1: goto L4a;
                case 2: goto L3f;
                case 3: goto L34;
                case 4: goto L29;
                case 5: goto L1e;
                case 6: goto L4a;
                case 7: goto L1e;
                case 8: goto L4a;
                case 9: goto L13;
                case 10: goto L5;
                case 11: goto L1e;
                case 12: goto L13;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s3 = r3
            r1.s0 = r4
            r1.s2 = r5
            r1.s1 = r6
            r0 = 1
        Lf:
            r1.<init>(r0)
            return
        L13:
            r1 = r2
            r1.s1 = r3
            r1.s2 = r4
            r1.s0 = r5
            r1.s3 = r6
            r0 = 1
            goto Lf
        L1e:
            r1 = r2
            r1.s2 = r3
            r1.s0 = r4
            r1.s3 = r5
            r1.s1 = r6
            r0 = 1
            goto Lf
        L29:
            r1 = r2
            r1.s3 = r3
            r1.s0 = r4
            r1.s1 = r5
            r1.s2 = r6
            r0 = 1
            goto Lf
        L34:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r1.s2 = r5
            r1.s3 = r6
            r0 = 1
            goto Lf
        L3f:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r1.s2 = r5
            r1.s3 = r6
            r0 = 1
            goto Lf
        L4a:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r1.s3 = r5
            r1.s2 = r6
            r0 = 1
            goto Lf
        L55:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r1.s3 = r5
            r1.s2 = r6
            r0 = 1
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S4000000_9.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
