package kotlin.jvm.internal;

import X.C950340ajF;
import X.C950390ajK;
import android.os.Bundle;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.interactivity.InteractivityContext;
import com.bytedance.android.livesdk.interactivity.api.utils.PSTopMessagePayload;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.rts.foundation.Promise;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RelaxInstance;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.LongPressComponent;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFDislikeComponent;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes16.dex */
public class ALambdaS1008S0100000_22 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1008S0100000_22(RelaxInstance relaxInstance, int i) {
        super(3);
        this.$t = i;
        this.l0 = relaxInstance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1008S0100000_22(MPFDislikeComponent mPFDislikeComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = mPFDislikeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1008S0100000_22(Ref.BooleanRef booleanRef, int i) {
        super(3);
        this.$t = i;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1008S0100000_22(LongPressComponent longPressComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = longPressComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1008S0100000_22(InteractivityContext interactivityContext, int i) {
        super(3);
        this.$t = i;
        this.l0 = interactivityContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1008S0100000_22(ActionsManager actionsManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = actionsManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1008S0100000_22 aLambdaS1008S0100000_22, Object obj, Object obj2, Object obj3) {
        final String anchorId = (String) obj;
        final long jLongValue = ((Number) obj2).longValue();
        final String lastTicketId = (String) obj3;
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(lastTicketId, "lastTicketId");
        final Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS1008S0100000_22.l0;
        return new Promise(new Function2<Function1<? super HTSLiveLiveDynamicDetailsForAnchorData, ? extends Unit>, Function1<? super Object, ? extends Unit>, Unit>() { // from class: com.bytedance.android.dynamic.IndexKt$LiveDynamicApp$1$fetchMomentPaidLive$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Function1<? super HTSLiveLiveDynamicDetailsForAnchorData, ? extends Unit> function1, Function1<? super Object, ? extends Unit> function12) {
                Function1<? super HTSLiveLiveDynamicDetailsForAnchorData, ? extends Unit> resolve = function1;
                Function1<? super Object, ? extends Unit> reject = function12;
                Intrinsics.checkNotNullParameter(resolve, "resolve");
                Intrinsics.checkNotNullParameter(reject, "reject");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("anchor_id", anchorId);
                linkedHashMap.put("max_time", Long.valueOf(jLongValue));
                linkedHashMap.put("last_ticket_id", lastTicketId);
                C950340ajF.LIZ(new C950390ajK(null, "https://webcast.amemv.com/webcast/moment/paid_live/", "GET", null, linkedHashMap, null, 8169), new ALambdaS245S0300000_22(booleanRef, (Ref.BooleanRef) reject, (Function1<Object, Unit>) resolve, (Function1<Object, Unit>) 4));
                return Unit.INSTANCE;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1008S0100000_22 aLambdaS1008S0100000_22, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        Function1 listener = (Function1) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        RelaxFrameworkKt.LJJIIZ((RelaxInstance) aLambdaS1008S0100000_22.l0, new ALambdaS151S1200000_22(eventName, (String) listener, (Function1<Object, Unit>) obj3, (Object) 6));
        ALambdaS151S1200000_22 aLambdaS151S1200000_22 = new ALambdaS151S1200000_22((RelaxInstance) aLambdaS1008S0100000_22.l0, (RelaxInstance) eventName, (String) listener, (Function1<Object, Unit>) 7);
        RelaxFrameworkKt.LJJI(aLambdaS151S1200000_22);
        return aLambdaS151S1200000_22;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1008S0100000_22 aLambdaS1008S0100000_22, Object obj, Object obj2, Object obj3) {
        Long typedRoomId;
        PSTopMessagePayload pSTopMessagePayload = (PSTopMessagePayload) obj;
        BackendGeneratedData backendGeneratedData = (BackendGeneratedData) obj2;
        BackendItem backendItem = (BackendItem) obj3;
        Long lValueOf = null;
        if (backendGeneratedData != null && (typedRoomId = backendGeneratedData.getTypedRoomId(PSTopMessagePayload.class)) != null && typedRoomId.longValue() > 0) {
            lValueOf = typedRoomId;
        } else if (backendItem != null) {
            lValueOf = Long.valueOf(backendItem.actualRoomId);
        }
        if (pSTopMessagePayload != null) {
            InteractivityContext interactivityContext = (InteractivityContext) aLambdaS1008S0100000_22.l0;
            if (lValueOf != null) {
                pSTopMessagePayload.setActualRoomId(RangesKt___RangesKt.coerceAtLeast(lValueOf.longValue(), 0L));
            }
            interactivityContext.XC().LIZLLL(pSTopMessagePayload);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1008S0100000_22 aLambdaS1008S0100000_22, Object obj, Object obj2, Object obj3) {
        String secUid;
        Room liveRoomStruct = (Room) obj;
        String enterFrom = (String) obj2;
        String str = (String) obj3;
        Intrinsics.checkNotNullParameter(liveRoomStruct, "liveRoomStruct");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Integer num = (Integer) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("anchor_ab_type", 0);
        Bundle bundle = new Bundle();
        if (liveRoomStruct.getOwner() != null) {
            secUid = liveRoomStruct.getOwner().getSecUid();
            Intrinsics.checkNotNullExpressionValue(secUid, "getSecUid(...)");
        } else {
            secUid = "";
        }
        bundle.putString("sec_target_anchor_id", secUid);
        bundle.putLong("room_id", liveRoomStruct.getId());
        bundle.putString("enter_from_merge", enterFrom);
        bundle.putString("enter_method", "live_cell");
        bundle.putString("anchor_id", liveRoomStruct.getOwnerUserIdString());
        bundle.putString("request_id", str);
        bundle.putString("action_type", "draw");
        Intrinsics.checkNotNull(num);
        bundle.putInt("anchor_ab_type", num.intValue());
        bundle.putString("report_type", "report_anchor");
        bundle.putString("request_page", "keep_press_out");
        LiveOuterService.LLLLLLIL().getLive().liveRoomReport(((LongPressComponent) aLambdaS1008S0100000_22.l0).LJIILL().getActivity(), bundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1008S0100000_22 aLambdaS1008S0100000_22, Object obj, Object obj2, Object obj3) {
        String secUid;
        Room liveRoomStruct = (Room) obj;
        String enterFrom = (String) obj2;
        String str = (String) obj3;
        Intrinsics.checkNotNullParameter(liveRoomStruct, "liveRoomStruct");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Object objLIZ = LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("anchor_ab_type", 0);
        Intrinsics.checkNotNullExpressionValue(objLIZ, "getLiveSettingValue(...)");
        int iIntValue = ((Number) objLIZ).intValue();
        Bundle bundle = new Bundle();
        if (liveRoomStruct.getOwner() != null) {
            User owner = liveRoomStruct.getOwner();
            Intrinsics.checkNotNull(owner);
            secUid = owner.getSecUid();
        } else {
            secUid = "";
        }
        bundle.putString("sec_target_anchor_id", secUid);
        bundle.putLong("room_id", liveRoomStruct.getId());
        bundle.putString("enter_from_merge", enterFrom);
        bundle.putString("enter_method", "live_cell");
        bundle.putLong("anchor_id", UserIdCompat.Companion.toAwemeUserId(liveRoomStruct.getOwnerUserIdString()));
        bundle.putString("request_id", str);
        bundle.putString("action_type", "click");
        bundle.putInt("anchor_ab_type", iIntValue);
        bundle.putString("report_type", "report_anchor");
        bundle.putString("request_page", "keep_press_out");
        LiveOuterService.LLLLLLIL().getLive().liveRoomReport(((ActionsManager) aLambdaS1008S0100000_22.l0).f, bundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1008S0100000_22 aLambdaS1008S0100000_22, Object obj, Object obj2, Object obj3) {
        String secUid;
        Room liveRoomStruct = (Room) obj;
        String enterFrom = (String) obj2;
        String str = (String) obj3;
        Intrinsics.checkNotNullParameter(liveRoomStruct, "liveRoomStruct");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Object objLIZ = LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("anchor_ab_type", 0);
        Intrinsics.checkNotNullExpressionValue(objLIZ, "getLiveSettingValue(...)");
        int iIntValue = ((Number) objLIZ).intValue();
        Bundle bundle = new Bundle();
        if (liveRoomStruct.getOwner() != null) {
            User owner = liveRoomStruct.getOwner();
            Intrinsics.checkNotNull(owner);
            secUid = owner.getSecUid();
        } else {
            secUid = "";
        }
        bundle.putString("sec_target_anchor_id", secUid);
        bundle.putLong("room_id", liveRoomStruct.getId());
        bundle.putString("enter_from_merge", enterFrom);
        bundle.putString("enter_method", "live_cell");
        bundle.putString("anchor_id", liveRoomStruct.getOwnerUserIdString());
        bundle.putString("request_id", str);
        bundle.putString("action_type", "click");
        bundle.putInt("anchor_ab_type", iIntValue);
        bundle.putString("report_type", "report_anchor");
        bundle.putString("request_page", "keep_press_out");
        LiveOuterService.LLLLLLIL().getLive().liveRoomReport(((MPFDislikeComponent) aLambdaS1008S0100000_22.l0).getActivity(), bundle);
        return Unit.INSTANCE;
    }
}
