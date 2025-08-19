package kotlin.jvm.internal;

import X.C784400Uj5;
import X.C784450UjA;
import X.C801500VPl;
import X.C812840Vnr;
import com.bytedance.android.sdk.bdticketguard.TicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.init.InitTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS338S0300000_19 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS338S0300000_19 aLambdaS338S0300000_19, Object obj, Object obj2) {
        if (((AtomicInteger) aLambdaS338S0300000_19.l1).addAndGet(1) == InitTask.values().length) {
            InitTask[] initTaskArrValues = InitTask.values();
            int length = initTaskArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (Intrinsics.areEqual(((TicketGuardManager) aLambdaS338S0300000_19.l2).LJIILLIIL(initTaskArrValues[i]), C812840Vnr.LIZIZ)) {
                        Function1 function1 = (Function1) aLambdaS338S0300000_19.l0;
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                    } else {
                        i++;
                    }
                } else {
                    Function1 function12 = (Function1) aLambdaS338S0300000_19.l0;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS338S0300000_19 aLambdaS338S0300000_19, Object obj, Object obj2) {
        String uid = null;
        if (((Boolean) obj).booleanValue()) {
            User user = (User) aLambdaS338S0300000_19.l1;
            if (user != null) {
                uid = user.getUid();
            }
            PushSwitchAccountManager.LIZJ("获取 vcd 账号成功", uid, ((C801500VPl) aLambdaS338S0300000_19.l2).LJIIIZ());
            ((Function1) aLambdaS338S0300000_19.l0).invoke(Boolean.TRUE);
        } else {
            User user2 = (User) aLambdaS338S0300000_19.l1;
            if (user2 != null) {
                uid = user2.getUid();
            }
            PushSwitchAccountManager.LIZJ("vcd 验证失败", uid, ((C801500VPl) aLambdaS338S0300000_19.l2).LJIIIZ());
            ((Function1) aLambdaS338S0300000_19.l0).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS338S0300000_19 aLambdaS338S0300000_19, Object obj, Object obj2) {
        String string;
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        Function2<Integer, String, Unit> function2 = ((C784450UjA) aLambdaS338S0300000_19.l2).LJIILJJIL;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(iIntValue), str);
        }
        C784400Uj5 c784400Uj5 = C784400Uj5.LIZ;
        int i = ((Ref.IntRef) aLambdaS338S0300000_19.l1).element;
        Map<String, Object> map = ((C784450UjA) aLambdaS338S0300000_19.l2).LJIIIIZZ;
        Map map2 = (Map) aLambdaS338S0300000_19.l0;
        c784400Uj5.getClass();
        if (map != null && !map.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(map);
                jSONObject.put("button_type", "click_source_link");
                Object obj3 = map.get("list_item_id");
                if (obj3 != null && (string = obj3.toString()) != null && string.length() != 0 && string != null) {
                    jSONObject.put("search_third_item_id", string + '_' + i);
                }
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        if (entry.getValue() != null) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                }
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_result_click", jSONObject, "com.ss.android.ugc.aweme.component.gallery.SearchGalleryEventUtil", "com.ss.android.ugc.aweme.component.gallery.SearchGalleryEventUtil", "searchResultClick", "(ILjava/util/Map;Ljava/util/Map;)V", "0");
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com3.gal.SearchGalleryEventUtil", "searchResultClick", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS338S0300000_19(TicketGuardManager ticketGuardManager, AtomicInteger atomicInteger, Function1 function1, int i) {
        super(2);
        this.$t = i;
        this.l2 = ticketGuardManager;
        this.l1 = atomicInteger;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS338S0300000_19(User user, User user2, C801500VPl c801500VPl, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = user;
        this.l2 = user2;
        this.l0 = c801500VPl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS338S0300000_19(C784450UjA c784450UjA, C784450UjA c784450UjA2, Ref.IntRef intRef, Map<String, ? extends Object> map) {
        super(2);
        this.$t = map;
        this.l2 = c784450UjA;
        this.l1 = c784450UjA2;
        this.l0 = intRef;
    }
}
