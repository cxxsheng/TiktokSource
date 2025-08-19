package kotlin.jvm.internal;

import X.C0HPG;
import X.C1EWE;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.database.Cursor;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AFLambdaS423S0000000_10 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(14);
    public final int $t;

    public static AFLambdaS423S0000000_10 get$arr$(int i) {
        AFLambdaS423S0000000_10 aFLambdaS423S0000000_10 = (AFLambdaS423S0000000_10) arr$.get(i);
        if (aFLambdaS423S0000000_10 != null) {
            return aFLambdaS423S0000000_10;
        }
        arr$.compareAndSet(i, null, new AFLambdaS423S0000000_10(i));
        return (AFLambdaS423S0000000_10) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS423S0000000_10(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) throws BPEAException {
        throw new BPEAException(((Number) obj).intValue(), (String) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) {
        return ((Function0) obj2).invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) {
        Cursor cursor = (Cursor) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return Long.valueOf(cursor.getLong(iIntValue));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) {
        Cursor cursor = (Cursor) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return cursor.getString(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object activity, Object intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Activity activity2 = (Activity) activity;
        activity2.setResult(-1, (Intent) intent);
        activity2.finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object activity, Object intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Activity activity2 = (Activity) activity;
        activity2.setResult(-1, (Intent) intent);
        activity2.finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) {
        Cursor cursor = (Cursor) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return Float.valueOf(cursor.getFloat(iIntValue));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) {
        Cursor cursor = (Cursor) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return Integer.valueOf(cursor.getInt(iIntValue));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, "") || Intrinsics.areEqual(value, "")) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('&');
        sb.append(key);
        sb.append('=');
        sb.append(C0HPG.LIZ(value));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i("RemoteDebugManager", "receiveV8CursorMessage:", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopForegroundService error: ");
        sb.append(tr.getMessage());
        BdpLogger.e("MediaProjectorServiceHelper", StringBuilderCache.release(sb));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel panel failure, code = ");
        sb.append(iIntValue);
        sb.append(", msg = ");
        sb.append((String) obj2);
        C1EWE.LIZIZ(4, "CloudGameSubscriptionHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        if (AwemeAdRankUtilsKt.isLocalTest()) {
            Application application = ApplicationUtil.INSTANCE.getApplication();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("生服中间页面是否预加载成功？");
            sb.append(zBooleanValue);
            DmtToast.makeNeutralToast(application, StringBuilderCache.release(sb)).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS423S0000000_10 aFLambdaS423S0000000_10, Object obj, Object obj2) {
        String strOptString;
        Flow map = (Flow) obj;
        JSONArray jSONArray = (JSONArray) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (jSONArray != 0) {
            BdpLogger.i("_MG_MGDataManager", "requestGameResource: succeed.");
            HashMap map2 = new HashMap();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("game_id", null)) != null) {
                    map2.put(strOptString, jSONObjectOptJSONObject);
                }
            }
            return map2;
        }
        BdpLogger.w("_MG_MGDataManager", "requestGameResource failed. ");
        return (Map) jSONArray;
    }
}
