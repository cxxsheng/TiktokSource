package kotlin.jvm.internal;

import X.C0NP7;
import X.InterfaceC624060OSz;
import android.graphics.Point;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.vo.ShopComponentResponseVO;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public class AFLambdaS427S0000000_14 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(11);
    public final int $t;

    public static AFLambdaS427S0000000_14 get$arr$(int i) {
        AFLambdaS427S0000000_14 aFLambdaS427S0000000_14 = (AFLambdaS427S0000000_14) arr$.get(i);
        if (aFLambdaS427S0000000_14 != null) {
            return aFLambdaS427S0000000_14;
        }
        arr$.compareAndSet(i, null, new AFLambdaS427S0000000_14(i));
        return (AFLambdaS427S0000000_14) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS427S0000000_14(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS427S0000000_14 aFLambdaS427S0000000_14, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((ECUIPromotion) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS427S0000000_14 aFLambdaS427S0000000_14, Object obj, Object obj2) {
        WindowTabInfoProvider tabDTO = (WindowTabInfoProvider) obj2;
        Intrinsics.checkNotNullParameter((C0NP7) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(tabDTO, "tabDTO");
        return tabDTO;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS427S0000000_14 aFLambdaS427S0000000_14, Object obj, Object obj2) {
        ShopComponentResponseVO componentDTO = (ShopComponentResponseVO) obj2;
        Intrinsics.checkNotNullParameter((WindowTabInfoProvider) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        return componentDTO;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS427S0000000_14 aFLambdaS427S0000000_14, Object obj, Object obj2) {
        String repoName = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        if (zBooleanValue) {
            ECHybridItemDataShrinkHelper.LJI.erase(repoName);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS427S0000000_14 aFLambdaS427S0000000_14, Object obj, Object obj2) {
        String name = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(name, "name");
        if (zBooleanValue) {
            ECHybridItemDataShrinkHelper.LJI.erase(name);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS427S0000000_14 aFLambdaS427S0000000_14, Object obj, Object obj2) {
        int i;
        Point point = (Point) obj;
        Point point2 = (Point) obj2;
        int i2 = point.x;
        int i3 = point2.x;
        if (i2 == i3) {
            i = point.y - point2.y;
        } else {
            i = i2 - i3;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS427S0000000_14 aFLambdaS427S0000000_14, Object obj, Object obj2) {
        final String eventName = (String) obj;
        final Map reportParams = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        AsyncTaskKt.asyncEvent(new Runnable() { // from class: X.0OSf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C625110OXa.LJ(eventName, reportParams);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS427S0000000_14 aFLambdaS427S0000000_14, Object obj, Object obj2) {
        final String eventName = (String) obj;
        final Map reportParams = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        AsyncTaskKt.asyncEvent(new Runnable() { // from class: X.0ORI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C625110OXa.LJ(eventName, reportParams);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS427S0000000_14 aFLambdaS427S0000000_14, Object obj, Object obj2) {
        String roomId = (String) obj;
        String roomUniqueKey = (String) obj2;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(roomUniqueKey, "roomUniqueKey");
        return ControllerCenter.LIZLLL(roomId, roomUniqueKey).LJJJIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS427S0000000_14 aFLambdaS427S0000000_14, Object obj, Object obj2) {
        String sessionId = (String) obj;
        InterfaceC624060OSz callback = (InterfaceC624060OSz) obj2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Function1<Boolean, Unit> function1LIZLLL = callback.LIZLLL();
        if (function1LIZLLL != null) {
            function1LIZLLL.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS427S0000000_14 aFLambdaS427S0000000_14, Object obj, Object obj2) {
        ECUIPromotion promotion = (ECUIPromotion) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        promotion.updateStatus(!zBooleanValue, promotion.canSold);
        return Unit.INSTANCE;
    }
}
