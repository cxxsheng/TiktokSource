package kotlin.jvm.internal;

import X.C1485820oev;
import X.C17S0;
import X.C17UX;
import X.C187G;
import X.C21071617Rf;
import X.C21072517Ro;
import X.C21078917Ua;
import X.C21079117Uc;
import X.C429200GlX;
import X.InterfaceC1486810ogW;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.profit.lottery.ICandidateUser;
import com.bytedance.android.live.profit.lottery.Lottery;
import com.bytedance.android.live.profit.lottery.LotteryRepository;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.profit.lottery.LotteryTraceMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.draft.utils.ClassFieldCollectionHandler;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class ALambdaS41S0500000_43 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS41S0500000_43 aLambdaS41S0500000_43, Object obj) throws SecurityException {
        Field it = (Field) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((List) aLambdaS41S0500000_43.l0).add(new C429200GlX((Field) aLambdaS41S0500000_43.l1, (Class) aLambdaS41S0500000_43.l3));
        List list = (List) aLambdaS41S0500000_43.l2;
        ClassFieldCollectionHandler classFieldCollectionHandler = (ClassFieldCollectionHandler) aLambdaS41S0500000_43.l4;
        Field field = (Field) aLambdaS41S0500000_43.l1;
        classFieldCollectionHandler.getClass();
        field.setAccessible(true);
        Type genericType = field.getGenericType();
        Intrinsics.checkNotNullExpressionValue(genericType, "getGenericType(...)");
        list.addAll(classFieldCollectionHandler.LIZLLL(genericType));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S0500000_43 aLambdaS41S0500000_43, Object obj) throws JSONException {
        Long lValueOf;
        boolean z;
        LotteryState state;
        C21072517Ro c21072517RoLIZ;
        C21079117Uc c21079117Uc = (C21079117Uc) obj;
        LotteryTraceMonitor.EventName eventName = LotteryTraceMonitor.EventName.lottery_old_draw_interaction_success;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lotteryid = ");
        Lottery lottery = (Lottery) aLambdaS41S0500000_43.l2;
        if (lottery != null && (state = lottery.getState()) != null && (c21072517RoLIZ = C21071617Rf.LIZ(state)) != null) {
            lValueOf = Long.valueOf(c21072517RoLIZ.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        LotteryTraceMonitor.LIZ(eventName, StringBuilderCache.release(sb));
        String userId = ((InterfaceC1486810ogW) aLambdaS41S0500000_43.l3).getCurrentUser().getIdString();
        c21079117Uc.getClass();
        Intrinsics.checkNotNullParameter(userId, "userId");
        List<ICandidateUser> candidateUsers = c21079117Uc.LIZIZ.getCandidateUsers();
        boolean z2 = true;
        if ((candidateUsers instanceof Collection) && candidateUsers.isEmpty()) {
            z = false;
        } else {
            for (ICandidateUser iCandidateUser : candidateUsers) {
                Intrinsics.checkNotNullParameter(iCandidateUser, "<this>");
                if (Intrinsics.areEqual(UserIdCompat.Companion.userId(Long.valueOf(iCandidateUser.get_userId()), iCandidateUser.get_userOpenId()), userId)) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (c21079117Uc.LIZIZ.getUserLuckyInfo() == null) {
            z2 = false;
        }
        C17S0 c17s0 = new C17S0(c21079117Uc.LIZ, z, z2, ((LotteryRepository) aLambdaS41S0500000_43.l4).LJFF());
        ((LotteryRepository) aLambdaS41S0500000_43.l4).LIZJ((Lottery) aLambdaS41S0500000_43.l2, c17s0);
        ((C21078917Ua) aLambdaS41S0500000_43.l1).LIZIZ(c17s0.toString());
        LotteryRepository lotteryRepository = (LotteryRepository) aLambdaS41S0500000_43.l4;
        C21072517Ro lotteryInfo = ((C1485820oev) aLambdaS41S0500000_43.l0).LIZ;
        Intrinsics.checkNotNullParameter(lotteryRepository, "<this>");
        Intrinsics.checkNotNullParameter(lotteryInfo, "lotteryInfo");
        JSONObject jSONObject = new JSONObject();
        C17UX.LIZ(lotteryRepository, jSONObject);
        BaseMonitor.LJIILIIL(jSONObject, "lottery_id", lotteryInfo.LIZ);
        BaseMonitor.LJIILJJIL(jSONObject, "is_participate", String.valueOf(c17s0.LIZ));
        BaseMonitor.LJIILJJIL(jSONObject, "is_lucky", String.valueOf(c17s0.LIZIZ));
        C17UX.LJ("ttlive_lottery_participate_status", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S0500000_43 aLambdaS41S0500000_43, Object obj) throws SecurityException {
        Field it = (Field) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(((Field) aLambdaS41S0500000_43.l1).getName(), "name") && !Intrinsics.areEqual(((Field) aLambdaS41S0500000_43.l1).getName(), "ordinal")) {
            if (!Intrinsics.areEqual(((Field) aLambdaS41S0500000_43.l1).getType().getComponentType(), (Class) aLambdaS41S0500000_43.l3)) {
                ((List) aLambdaS41S0500000_43.l0).add(new C429200GlX((Field) aLambdaS41S0500000_43.l1, (Class) aLambdaS41S0500000_43.l3));
            }
            if (!Intrinsics.areEqual(((Field) aLambdaS41S0500000_43.l1).getType(), (Class) aLambdaS41S0500000_43.l3) && !Intrinsics.areEqual(((Field) aLambdaS41S0500000_43.l1).getType().getComponentType(), (Class) aLambdaS41S0500000_43.l3)) {
                List list = (List) aLambdaS41S0500000_43.l2;
                ClassFieldCollectionHandler classFieldCollectionHandler = (ClassFieldCollectionHandler) aLambdaS41S0500000_43.l4;
                Field field = (Field) aLambdaS41S0500000_43.l1;
                classFieldCollectionHandler.getClass();
                field.setAccessible(true);
                Type genericType = field.getGenericType();
                Intrinsics.checkNotNullExpressionValue(genericType, "getGenericType(...)");
                list.addAll(classFieldCollectionHandler.LIZLLL(genericType));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0500000_43(Lottery lottery, InterfaceC1486810ogW interfaceC1486810ogW, LotteryRepository lotteryRepository, C21078917Ua c21078917Ua, C1485820oev c1485820oev, int i) {
        super(1);
        this.$t = i;
        this.l2 = lottery;
        this.l3 = interfaceC1486810ogW;
        this.l4 = lotteryRepository;
        this.l1 = c21078917Ua;
        this.l0 = c1485820oev;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S0500000_43(Field field, Field field2, Class<?> cls, List<C429200GlX> list, List<C187G> list2, ClassFieldCollectionHandler classFieldCollectionHandler) {
        super(1);
        this.$t = classFieldCollectionHandler;
        this.l1 = field;
        this.l3 = field2;
        this.l0 = cls;
        this.l2 = list;
        this.l4 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S0500000_43(List list, List<C429200GlX> list2, Class<?> cls, Field field, List<C187G> list3, ClassFieldCollectionHandler classFieldCollectionHandler) {
        super(1);
        this.$t = classFieldCollectionHandler;
        this.l0 = list;
        this.l3 = list2;
        this.l1 = cls;
        this.l2 = field;
        this.l4 = list3;
    }
}
