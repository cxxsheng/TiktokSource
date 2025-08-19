package kotlin.jvm.internal;

import X.C13HZ;
import X.C155P;
import X.C21223317um;
import X.C2237671CbK;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.address.api.AddressItemVO;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.giftwall.GiftWallPreRequestManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes37.dex */
public class ALambdaS166S1100000_41 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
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

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS166S1100000_41 aLambdaS166S1100000_41, Object obj) {
        boolean z;
        C2237671CbK it = (C2237671CbK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, aLambdaS166S1100000_41.s0)) {
            ((List) aLambdaS166S1100000_41.l1).add(it);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS166S1100000_41 aLambdaS166S1100000_41, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        C155P.LIZLLL(null, aLambdaS166S1100000_41.s0, null);
        AddressSDK.LJ("report address error", th, 4);
        Function2 function2 = (Function2) aLambdaS166S1100000_41.l1;
        if (function2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("请求失败：");
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            function2.invoke(null, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS166S1100000_41 aLambdaS166S1100000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        ((BaseActionTaskExecutor) aLambdaS166S1100000_41.l1).stop();
        ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
        actionTaskManager.LJIJI(aLambdaS166S1100000_41.s0);
        actionTaskManager.LJJIIJ(aLambdaS166S1100000_41.s0);
        LuckyDogLogger.i(ActionTaskManager.b, "发生 globalTaskId冲突, 停止老任务");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS166S1100000_41 aLambdaS166S1100000_41, Object obj) {
        Pair pair = (Pair) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchExhibitionData uid=");
        sb.append(aLambdaS166S1100000_41.s0);
        sb.append(" success");
        C21223317um.LIZ("ttlive_gift_wall", StringBuilderCache.release(sb));
        ((GiftWallPreRequestManager) aLambdaS166S1100000_41.l1).h.put(aLambdaS166S1100000_41.s0, TuplesKt.to(Long.valueOf(System.currentTimeMillis()), pair.getFirst()));
        ((GiftWallPreRequestManager) aLambdaS166S1100000_41.l1).i.put(aLambdaS166S1100000_41.s0, TuplesKt.to(Long.valueOf(System.currentTimeMillis()), pair.getSecond()));
        if (((GiftWallPreRequestManager) aLambdaS166S1100000_41.l1).g.LJ()) {
            GiftWallPreRequestManager giftWallPreRequestManager = (GiftWallPreRequestManager) aLambdaS166S1100000_41.l1;
            String str = aLambdaS166S1100000_41.s0;
            Object first = pair.getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
            JsonObject jsonObject = (JsonObject) first;
            Object second = pair.getSecond();
            Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
            JsonObject jsonObject2 = (JsonObject) second;
            IRoom room = giftWallPreRequestManager.a.k6();
            boolean zLIZLLL = giftWallPreRequestManager.b.LIZLLL(str);
            IBaseUser owner = room.getOwner();
            if ((owner != null && owner.isFollowing()) || zLIZLLL) {
                C13HZ c13hz = C13HZ.LIZ;
                ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41(jsonObject2, giftWallPreRequestManager, 8);
                c13hz.getClass();
                C13HZ.LIZIZ(aLambdaS566S0200000_41);
                ALambdaS566S0200000_41 aLambdaS566S0200000_412 = new ALambdaS566S0200000_41(jsonObject, giftWallPreRequestManager, 7);
                c13hz.getClass();
                C13HZ.LIZIZ(aLambdaS566S0200000_412);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S1100000_41(String str, GiftWallPreRequestManager giftWallPreRequestManager, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = giftWallPreRequestManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S1100000_41(BaseActionTaskExecutor baseActionTaskExecutor, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseActionTaskExecutor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS166S1100000_41(String str, String str2, List<C2237671CbK> list) {
        super(1);
        this.$t = list;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS166S1100000_41(String str, String str2, Function2<? super AddressItemVO, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.s0 = str;
        this.l1 = str2;
    }
}
