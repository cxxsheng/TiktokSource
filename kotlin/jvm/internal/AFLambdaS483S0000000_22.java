package kotlin.jvm.internal;

import X.C915890Zpg;
import X.C923050a1E;
import X.C939940aST;
import X.C947810afA;
import X.C948400ag7;
import X.C948660agX;
import X.C948750agg;
import X.C948920agx;
import X.InterfaceC949340ahd;
import android.graphics.Rect;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.search.impl.search.adapter.LiveSearchUserViewHolder;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.rts.foundation.RTSStringKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;

/* loaded from: classes16.dex */
public class AFLambdaS483S0000000_22 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(18);
    public final int $t;

    public static AFLambdaS483S0000000_22 get$arr$(int i) {
        AFLambdaS483S0000000_22 aFLambdaS483S0000000_22 = (AFLambdaS483S0000000_22) arr$.get(i);
        if (aFLambdaS483S0000000_22 != null) {
            return aFLambdaS483S0000000_22;
        }
        arr$.compareAndSet(i, null, new AFLambdaS483S0000000_22(i));
        return (AFLambdaS483S0000000_22) arr$.get(i);
    }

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
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS483S0000000_22(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        C948660agX keyframe = (C948660agX) obj;
        ((Number) obj2).intValue();
        ArrayList arr = (ArrayList) obj3;
        Intrinsics.checkNotNullParameter(keyframe, "keyframe");
        Intrinsics.checkNotNullParameter(arr, "arr");
        return keyframe.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        C948660agX keyframe = (C948660agX) obj;
        ((Number) obj2).intValue();
        ArrayList arr = (ArrayList) obj3;
        Intrinsics.checkNotNullParameter(keyframe, "keyframe");
        Intrinsics.checkNotNullParameter(arr, "arr");
        return keyframe.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        C948660agX keyframe = (C948660agX) obj;
        ((Number) obj2).intValue();
        ArrayList arr = (ArrayList) obj3;
        Intrinsics.checkNotNullParameter(keyframe, "keyframe");
        Intrinsics.checkNotNullParameter(arr, "arr");
        return keyframe.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        InterfaceC949340ahd m2 = (InterfaceC949340ahd) obj;
        ((Number) obj2).intValue();
        ArrayList arr = (ArrayList) obj3;
        Intrinsics.checkNotNullParameter(m2, "m");
        Intrinsics.checkNotNullParameter(arr, "arr");
        m2.apply();
        return Integer.valueOf(m2.id());
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((Part) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Iterable) obj3, "<unused var>");
        return C923050a1E.LJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        Room liveRoom = (Room) obj;
        String str1 = (String) obj2;
        Intrinsics.checkNotNullParameter(liveRoom, "liveRoom");
        Intrinsics.checkNotNullParameter(str1, "str1");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        C948750agg item = (C948750agg) obj;
        ((Number) obj2).intValue();
        ArrayList array = (ArrayList) obj3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(array, "array");
        String strLJ = item.LJ();
        if (strLJ == null) {
            return "";
        }
        return strLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        C948750agg item = (C948750agg) obj;
        ((Number) obj2).intValue();
        ArrayList array = (ArrayList) obj3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(array, "array");
        String strLJ = item.LJ();
        if (strLJ == null) {
            return "";
        }
        return strLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        C948750agg item = (C948750agg) obj;
        ((Number) obj2).intValue();
        ArrayList array = (ArrayList) obj3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(array, "array");
        String strLJ = item.LJ();
        if (strLJ == null) {
            return "";
        }
        return strLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter((User) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((LiveSearchUserViewHolder) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object v, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ArrayList array = (ArrayList) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(array, "array");
        return Double.valueOf(C939940aST.LIZIZ(v));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object v, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ArrayList array = (ArrayList) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(array, "array");
        return Integer.valueOf(C939940aST.LIZLLL(v));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object v, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ArrayList array = (ArrayList) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(array, "array");
        return C939940aST.LJFF(v);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        C948400ag7 item = (C948400ag7) obj;
        ((Number) obj2).intValue();
        ArrayList array = (ArrayList) obj3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(array, "array");
        if (item.LJI() != null) {
            return item.LJI();
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        boolean z;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((Part) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Iterable) obj3, "<unused var>");
        if (iIntValue == 0) {
            z = true;
        } else {
            z = false;
        }
        int iLIZIZ = C915890Zpg.LIZIZ(3);
        return new C923050a1E(z, new Rect(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ), C915890Zpg.LIZIZ(2), C915890Zpg.LIZIZ(2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((Part) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Iterable) obj3, "<unused var>");
        return new C923050a1E(new Rect((int) C915890Zpg.LIZ(11.5f), (int) C915890Zpg.LIZ(3.5f), (int) C915890Zpg.LIZ(11.5f), (int) C915890Zpg.LIZ(3.5f)), C915890Zpg.LIZIZ(4), 9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        String item = (String) obj;
        ((Number) obj2).intValue();
        ArrayList array = (ArrayList) obj3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(array, "array");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C948920agx.LJI("点", RTSStringKt.split(0, item, Constants.COLON_SEPARATOR)));
        sb.append((char) 20998);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS483S0000000_22 aFLambdaS483S0000000_22, Object obj, Object obj2, Object obj3) {
        C947810afA item = (C947810afA) obj;
        ((Number) obj2).intValue();
        ArrayList array = (ArrayList) obj3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(array, "array");
        Pair[] pairArr = new Pair[2];
        String strLIZ = item.LIZ();
        String str = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        pairArr[0] = TuplesKt.to("challenge_id", strLIZ);
        String strLIZIZ = item.LIZIZ();
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        pairArr[1] = TuplesKt.to("challenge_name", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        return TypeIntrinsics.asMutableMap(mapMutableMapOf);
    }
}
