package kotlin.jvm.internal;

import X.AbstractC2325061Fsz;
import X.C1CYI;
import X.C1FL9;
import X.C1FLA;
import X.C2302161Ex9;
import X.C2313031FZa;
import X.C2324971Fsq;
import X.C2325751Fu6;
import X.InterfaceC1101290eei;
import X.InterfaceC2311281FSh;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.btm.impl.page.HybridContainerFinder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.utils.AVSecurityMobHelper;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS99S1000000_50 extends Lambda implements Function1 {
    public final int $t;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S1000000_50(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) throws JSONException {
        ((JSONObject) obj).put("btm_page", aLambdaS99S1000000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) throws JSONException {
        String str = HybridContainerFinder.LIZ;
        String str2 = HybridContainerFinder.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("view:");
        sb.append(aLambdaS99S1000000_50.s0);
        ((JSONObject) obj).put(str2, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        InterfaceC2311281FSh it = (InterfaceC2311281FSh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(aLambdaS99S1000000_50.s0, it.LJI()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        C1CYI it = (C1CYI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1FL9 c1fl9 = C1FLA.l2;
        String str = aLambdaS99S1000000_50.s0;
        c1fl9.getClass();
        C1FLA c1flaLIZ = C1FL9.LIZ(str);
        if (c1flaLIZ != null) {
            c1flaLIZ.Fa1(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        InterfaceC1101290eei it = (InterfaceC1101290eei) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C2324971Fsq) {
            return Boolean.valueOf(Intrinsics.areEqual(((C2324971Fsq) it).LJI, aLambdaS99S1000000_50.s0));
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        boolean z;
        InterfaceC1101290eei it = (InterfaceC1101290eei) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof C2325751Fu6) && Intrinsics.areEqual(((C2325751Fu6) it).LJIIIIZZ, aLambdaS99S1000000_50.s0)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS99S1000000_50.s0);
        creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        ((C2302161Ex9) obj).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expr:");
        sb.append(aLambdaS99S1000000_50.s0);
        sb.append(" hash:");
        sb.append(aLambdaS99S1000000_50.s0.hashCode());
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        ((C2302161Ex9) obj).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expr hash:");
        sb.append(aLambdaS99S1000000_50.s0.hashCode());
        sb.append(" parse from cache");
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        AbstractC2325061Fsz abstractC2325061Fsz;
        InterfaceC1101290eei it = (InterfaceC1101290eei) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String string = null;
        if ((it instanceof AbstractC2325061Fsz) && (abstractC2325061Fsz = (AbstractC2325061Fsz) it) != null) {
            string = Long.valueOf(abstractC2325061Fsz.LIZ()).toString();
        }
        return Boolean.valueOf(Intrinsics.areEqual(string, aLambdaS99S1000000_50.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS99S1000000_50 aLambdaS99S1000000_50, Object obj) {
        long jLongValue;
        String stickerId;
        AwemeDraftModel awemeDraftModelLJJIJ;
        Long createdTime;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AIGCStickerModel aigcStickerModel = null;
        IAVDraftService iAVDraftServiceDraftService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService();
        Keva keva = C2313031FZa.LIZ;
        AwemeDraft awemeDraftQueryDraft = iAVDraftServiceDraftService.queryDraft(1, C2313031FZa.LIZIZ(aLambdaS99S1000000_50.s0));
        if (awemeDraftQueryDraft != null && (awemeDraftModelLJJIJ = awemeDraftQueryDraft.LJJIJ()) != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null && (createdTime = aigcStickerModel.getCreatedTime()) != null) {
            jLongValue = createdTime.longValue();
        } else {
            jLongValue = 0;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - jLongValue) / 1000;
        creativeMobEvent.appendParam("status_code", 0);
        creativeMobEvent.appendParam("total_duration", jCurrentTimeMillis);
        if (aigcStickerModel == null || (stickerId = aigcStickerModel.getStickerId()) == null) {
            stickerId = "";
        }
        creativeMobEvent.appendParam("sticker_id", stickerId);
        creativeMobEvent.appendParam("task_id", aLambdaS99S1000000_50.s0);
        return Unit.INSTANCE;
    }
}
