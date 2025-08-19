package kotlin.jvm.internal;

import X.C0GNX;
import X.C2268221DjV;
import X.C2397761Imx;
import X.C406070FpK;
import X.C411480Fy3;
import X.C422520Gal;
import X.C422550Gao;
import X.C424620Ge9;
import X.InterfaceC411460Fy1;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.cutsamemv.helper.MobHelper;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.aweme.wavepublish.RedPacketSendTask$updateDraftRpId$1$1$1;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniRedPacketSendTask$updateDraftRpId$2$1$1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ALambdaS21S2000000_9 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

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
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("biz", aLambdaS21S2000000_9.s1);
        jSONObject.put("api", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("xingtu_anchor");
        bizData.setCreationId(aLambdaS21S2000000_9.s0);
        bizData.setEnterFrom(aLambdaS21S2000000_9.s1);
        bizData.setDisableShootMob(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("error_msg", aLambdaS21S2000000_9.s0);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS21S2000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cancel_type", aLambdaS21S2000000_9.s0);
        creativeMobEvent.appendParam("enter_from", aLambdaS21S2000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cancel_type", aLambdaS21S2000000_9.s0);
        creativeMobEvent.appendParam("enter_from", aLambdaS21S2000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cancel_type", aLambdaS21S2000000_9.s0);
        creativeMobEvent.appendParam("enter_from", aLambdaS21S2000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setOnPreSave(new RedPacketSendTask$updateDraftRpId$1$1$1(aLambdaS21S2000000_9.s0, aLambdaS21S2000000_9.s1, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setOnPreSave(new InfiniRedPacketSendTask$updateDraftRpId$2$1$1(aLambdaS21S2000000_9.s0, aLambdaS21S2000000_9.s1, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("lora_ai_ugc_type", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("shoot_way", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("ai_entrance", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("ai_entrance", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("ai_entrance", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS21S2000000_9.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS21S2000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("click_content", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_enter_from", aLambdaS21S2000000_9.s0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS21S2000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("creation_id", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("creation_id", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("click_content", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("click_content", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tab_name", aLambdaS21S2000000_9.s0);
        creativeMobEvent.appendParam("tag_name", aLambdaS21S2000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tab_name", aLambdaS21S2000000_9.s0);
        creativeMobEvent.appendParam("tag_name", aLambdaS21S2000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("create_role_status", aLambdaS21S2000000_9.s0);
        creativeMobEvent.appendParam("role_card_type", aLambdaS21S2000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C422550Gao.LIZ(aLambdaS21S2000000_9.s0, aLambdaS21S2000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C422520Gal.LIZ(aLambdaS21S2000000_9.s0, aLambdaS21S2000000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        C406070FpK c406070FpK;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        List list = (List) map.get(aLambdaS21S2000000_9.s0);
        C406070FpK c406070FpK2 = null;
        if (list != null) {
            c406070FpK = (C406070FpK) CollectionsKt___CollectionsKt.firstOrNull(list);
        } else {
            c406070FpK = null;
        }
        List list2 = (List) map.get(aLambdaS21S2000000_9.s1);
        if (list2 != null) {
            c406070FpK2 = (C406070FpK) CollectionsKt___CollectionsKt.firstOrNull(list2);
        }
        if (c406070FpK != null && c406070FpK2 != null) {
            return Long.valueOf(c406070FpK.LIZIZ - c406070FpK2.LIZIZ);
        }
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = MobHelper.LIZ();
        eventMapBuilderLIZ.appendParam("order", aLambdaS21S2000000_9.s0);
        eventMapBuilderLIZ.appendParam("is_toasted", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        HashMap<? extends String, ? extends String> map = new HashMap<>();
        map.put("error_code", aLambdaS21S2000000_9.s0);
        map.put("error_time", String.valueOf(System.currentTimeMillis()));
        map.put("error_msg", aLambdaS21S2000000_9.s1);
        Map<? extends Object, ? extends Object> mapLIZ = EditorMobHelper.LIZ();
        if (!((HashMap) mapLIZ).isEmpty()) {
            map.putAll(mapLIZ);
        }
        creativeMobEvent.appendParam(map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        String str;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            InterfaceC411460Fy1 settingChecker = C2397761Imx.LIZIZ.setSettingChecker();
            String str2 = aLambdaS21S2000000_9.s0;
            String str3 = aLambdaS21S2000000_9.s1;
            BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            settingChecker.LIZ(new C411480Fy3(str2, str3, str));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        String str;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            InterfaceC411460Fy1 settingChecker = C2397761Imx.LIZIZ.setSettingChecker();
            String str2 = aLambdaS21S2000000_9.s0;
            String str3 = aLambdaS21S2000000_9.s1;
            BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            settingChecker.LIZ(new C411480Fy3(str2, str3, str));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        C424620Ge9 setState = (C424620Ge9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C424620Ge9.LIZ(setState, null, null, null, null, null, null, new Triple(aLambdaS21S2000000_9.s1, new ArrayList(), aLambdaS21S2000000_9.s0), NitaOptAB.OPEN_ALL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100014);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task id: ");
        sb.append(aLambdaS21S2000000_9.s1);
        sb.append(" effectId: ");
        sb.append(aLambdaS21S2000000_9.s0);
        endConcurrentReportableProcedure.param("error_msg", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        String uid;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            uid = curUser.getUid();
        } else {
            uid = null;
        }
        creativeMobEvent.appendParam("uid", uid);
        creativeMobEvent.appendParam("mention_Id", aLambdaS21S2000000_9.s1);
        creativeMobEvent.appendParam("hashtag_name", aLambdaS21S2000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        boolean z;
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        boolean z2 = true;
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100011);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aiCreationQueueService is null: ");
        String str = aLambdaS21S2000000_9.s1;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(" stickerId: ");
        String str2 = aLambdaS21S2000000_9.s0;
        if (str2 != null && str2.length() != 0) {
            z2 = false;
        }
        sb.append(z2);
        endConcurrentReportableProcedure.param("error_msg", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        boolean z;
        C0GNX endConcurrentReportableProcedure = (C0GNX) obj;
        Intrinsics.checkNotNullParameter(endConcurrentReportableProcedure, "$this$endConcurrentReportableProcedure");
        boolean z2 = true;
        endConcurrentReportableProcedure.param("status", 1);
        endConcurrentReportableProcedure.param("error_code", -100011);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notice click params error taskId: ");
        String str = aLambdaS21S2000000_9.s1;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(" stickerId: ");
        String str2 = aLambdaS21S2000000_9.s0;
        if (str2 != null && str2.length() != 0) {
            z2 = false;
        }
        sb.append(z2);
        endConcurrentReportableProcedure.param("error_msg", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS21S2000000_9 aLambdaS21S2000000_9, Object obj) {
        InfiniResourceMode infiniResourceMode;
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS21S2000000_9.s1);
        clip.setFileUri(aLambdaS21S2000000_9.s1);
        clip.setFastImport(true);
        Pair<Integer, Integer> pairLJJIFFI = C2268221DjV.LIZ().LJJIIJ().LJJIFFI();
        clip.setCanvasSize(TuplesKt.to(Integer.valueOf((pairLJJIFFI.getSecond().intValue() * 9) / 16), pairLJJIFFI.getSecond()));
        clip.setOriginWidth((pairLJJIFFI.getSecond().intValue() * 9) / 16);
        clip.setOriginHeight(pairLJJIFFI.getSecond().intValue());
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        String str = aLambdaS21S2000000_9.s0;
        if (Intrinsics.areEqual(str, "image")) {
            infiniResourceMode = InfiniResourceMode.IMAGE;
        } else if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
            infiniResourceMode = InfiniResourceMode.VIDEO;
        } else {
            infiniResourceMode = InfiniResourceMode.NONE;
        }
        clip.setType(infiniResourceMode);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS21S2000000_9(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto L5;
                case 2: goto L5;
                case 3: goto L5;
                case 4: goto Lf;
                case 5: goto L5;
                case 6: goto L5;
                case 7: goto L5;
                case 8: goto Lf;
                case 9: goto Lf;
                case 10: goto Lf;
                case 11: goto L5;
                case 12: goto L5;
                case 13: goto L5;
                case 14: goto L5;
                case 15: goto L5;
                case 16: goto L5;
                case 17: goto L5;
                case 18: goto L5;
                case 19: goto L5;
                case 20: goto Lf;
                case 21: goto Lf;
                case 22: goto Lf;
                case 23: goto Lf;
                case 24: goto L5;
                case 25: goto Lf;
                case 26: goto Lf;
                case 27: goto Lf;
                case 28: goto Lf;
                case 29: goto Lf;
                case 30: goto L5;
                case 31: goto Lf;
                case 32: goto Lf;
                case 33: goto Lf;
                case 34: goto Lf;
                case 35: goto Lf;
                case 36: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS21S2000000_9.<init>(java.lang.String, java.lang.String, int):void");
    }
}
