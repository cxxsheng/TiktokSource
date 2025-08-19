package kotlin.jvm.internal;

import X.C0V19;
import X.C0V1H;
import X.C0V5I;
import X.C21062086v;
import X.C778190UXu;
import com.ss.android.ugc.aweme.account.experiment.SmsLoginOpt;
import com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS17S1001000_19 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S1001000_19 aLambdaS17S1001000_19, Object obj) throws JSONException {
        ((JSONObject) obj).put(aLambdaS17S1001000_19.s0, aLambdaS17S1001000_19.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S1001000_19 aLambdaS17S1001000_19, Object obj) {
        String strOptString;
        C0V19 c0v19 = (C0V19) obj;
        if (SmsLoginOpt.LIZ()) {
            JSONObject jSONObjectLIZJ = C0V5I.LIZJ(c0v19);
            if (jSONObjectLIZJ == null || (strOptString = jSONObjectLIZJ.optString("log_id", "")) == null) {
                strOptString = "";
            }
            String phoneNum = aLambdaS17S1001000_19.s0;
            Intrinsics.checkNotNullParameter(phoneNum, "phoneNum");
            C0V1H.LIZIZ.put(strOptString, phoneNum);
        }
        C21062086v.LIZ(0, aLambdaS17S1001000_19.i1, 0, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S1001000_19 aLambdaS17S1001000_19, Object obj) {
        Object obj2;
        Object next;
        List<UserLiveStatus> listLIZIZ;
        CheckUserLiveStatusResponse it = (CheckUserLiveStatusResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<C778190UXu> data = it.getData();
        int i = aLambdaS17S1001000_19.i1;
        Iterator<T> it2 = data.iterator();
        while (true) {
            obj2 = null;
            if (it2.hasNext()) {
                next = it2.next();
                C778190UXu c778190UXu = (C778190UXu) next;
                if (c778190UXu != null && c778190UXu.LIZ() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C778190UXu c778190UXu2 = (C778190UXu) next;
        if (c778190UXu2 != null && (listLIZIZ = c778190UXu2.LIZIZ()) != null) {
            String str = aLambdaS17S1001000_19.s0;
            Iterator<T> it3 = listLIZIZ.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next2 = it3.next();
                if (Intrinsics.areEqual(String.valueOf(((UserLiveStatus) next2).LIZLLL()), str)) {
                    obj2 = next2;
                    break;
                }
            }
            UserLiveStatus userLiveStatus = (UserLiveStatus) obj2;
            if (userLiveStatus != null) {
                return userLiveStatus;
            }
        }
        UserLiveStatus userLiveStatus2 = new UserLiveStatus();
        userLiveStatus2.LJFF(Long.parseLong(aLambdaS17S1001000_19.s0));
        userLiveStatus2.setRoomId(0L);
        userLiveStatus2.setLiveStatus(0);
        return userLiveStatus2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS17S1001000_19 aLambdaS17S1001000_19, Object obj) {
        Object obj2;
        Object next;
        List<UserLiveStatus> listLIZIZ;
        CheckUserLiveStatusResponse it = (CheckUserLiveStatusResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<C778190UXu> data = it.getData();
        int i = aLambdaS17S1001000_19.i1;
        Iterator<T> it2 = data.iterator();
        while (true) {
            obj2 = null;
            if (it2.hasNext()) {
                next = it2.next();
                C778190UXu c778190UXu = (C778190UXu) next;
                if (c778190UXu != null && c778190UXu.LIZ() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C778190UXu c778190UXu2 = (C778190UXu) next;
        if (c778190UXu2 != null && (listLIZIZ = c778190UXu2.LIZIZ()) != null) {
            String str = aLambdaS17S1001000_19.s0;
            Iterator<T> it3 = listLIZIZ.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next2 = it3.next();
                if (Intrinsics.areEqual(String.valueOf(((UserLiveStatus) next2).LIZLLL()), str)) {
                    obj2 = next2;
                    break;
                }
            }
            UserLiveStatus userLiveStatus = (UserLiveStatus) obj2;
            if (userLiveStatus != null) {
                return userLiveStatus;
            }
        }
        UserLiveStatus userLiveStatus2 = new UserLiveStatus();
        userLiveStatus2.LJFF(Long.parseLong(aLambdaS17S1001000_19.s0));
        userLiveStatus2.setRoomId(0L);
        userLiveStatus2.setLiveStatus(0);
        return userLiveStatus2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1001000_19(int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1001000_19(String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}
