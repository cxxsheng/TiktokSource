package kotlin.jvm.internal;

import X.C804740Van;
import X.C807300Vev;
import X.C807370Vf2;
import X.C807390Vf4;
import X.C813260VoX;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.credential.AccountCredentialPopManager;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS114S1000000_19 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS114S1000000_19 aLambdaS114S1000000_19) {
        return Long.valueOf(Long.parseLong(aLambdaS114S1000000_19.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS114S1000000_19 aLambdaS114S1000000_19) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("client_cert", C813260VoX.LIZ(aLambdaS114S1000000_19.s0));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS114S1000000_19 aLambdaS114S1000000_19) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sn", C813260VoX.LIZ(aLambdaS114S1000000_19.s0));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS114S1000000_19 aLambdaS114S1000000_19) {
        boolean z;
        if (Long.parseLong(aLambdaS114S1000000_19.s0) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS114S1000000_19 aLambdaS114S1000000_19) {
        boolean z;
        if (Long.parseLong(aLambdaS114S1000000_19.s0) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS114S1000000_19 aLambdaS114S1000000_19) {
        boolean z;
        if (Long.parseLong(aLambdaS114S1000000_19.s0) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS114S1000000_19 aLambdaS114S1000000_19) {
        boolean z;
        if (Long.parseLong(aLambdaS114S1000000_19.s0) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS114S1000000_19 aLambdaS114S1000000_19) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("client_cert", aLambdaS114S1000000_19.s0);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS114S1000000_19 aLambdaS114S1000000_19) {
        return C804740Van.LIZ(TuplesKt.to("instance_name", aLambdaS114S1000000_19.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS114S1000000_19 aLambdaS114S1000000_19) {
        boolean z;
        if (Long.parseLong(aLambdaS114S1000000_19.s0) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS114S1000000_19 aLambdaS114S1000000_19) {
        boolean z;
        if (Long.parseLong(aLambdaS114S1000000_19.s0) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS114S1000000_19 aLambdaS114S1000000_19) {
        boolean z;
        if (Long.parseLong(aLambdaS114S1000000_19.s0) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS114S1000000_19 aLambdaS114S1000000_19) {
        Event event = new Event("event_live_maybe_exit_to_preview", System.currentTimeMillis(), null);
        String str = aLambdaS114S1000000_19.s0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", "open_schema");
        linkedHashMap.put("special_params", str);
        event.setMapParams(linkedHashMap);
        EventCenter.enqueueEvent(event);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS114S1000000_19 aLambdaS114S1000000_19) {
        String uid;
        List<C807390Vf4> listLIZJ;
        Object next;
        String taskId = aLambdaS114S1000000_19.s0;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        ConcurrentHashMap<String, C807370Vf2> concurrentHashMap = AccountCredentialPopManager.LIZ;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            uid = curUser.getUid();
        } else {
            uid = null;
        }
        C807370Vf2 c807370Vf2 = concurrentHashMap.get(uid);
        if (c807370Vf2 == null || (listLIZJ = c807370Vf2.LIZJ()) == null) {
            return null;
        }
        Iterator<T> it = listLIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C807390Vf4) next).LJ(), taskId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C807390Vf4 c807390Vf4 = (C807390Vf4) next;
        if (c807390Vf4 == null) {
            return null;
        }
        return new C807300Vev(c807390Vf4.LIZJ(), c807390Vf4.LIZIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S1000000_19(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
