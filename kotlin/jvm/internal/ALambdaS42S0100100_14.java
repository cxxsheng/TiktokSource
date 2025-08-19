package kotlin.jvm.internal;

import X.C02Y7;
import X.C0NL9;
import X.C357980Dtx;
import X.C624460OUn;
import android.app.Activity;
import android.net.Uri;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.CustomExplainCardShowStrategy;
import com.bytedance.android.shopping.mall.preload.ECMallSubsidyBootExecutor;
import com.bytedance.android.shopping.mall.preload.ECMallSubsidyBootExecutorV2;
import com.bytedance.android.shopping.store.mall.follows.FollowStoreResponse;
import com.bytedance.android.shopping.store.mall.follows.apidata.FollowStoreApiDataManager;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS42S0100100_14 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S0100100_14 aLambdaS42S0100100_14, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("ecom_group_type", "live");
        sendEvent.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        sendEvent.put("duration", String.valueOf(aLambdaS42S0100100_14.j1));
        Map map = (Map) aLambdaS42S0100100_14.l0;
        if (map != null) {
            sendEvent.putAll(map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S0100100_14 aLambdaS42S0100100_14, Object obj) {
        boolean z;
        ECUIPromotion eCUIPromotion = (ECUIPromotion) obj;
        ECLogService.ECLogger eCLoggerLIZ = C624460OUn.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFullDialogHoverHide, no cached data and query, is query data exists = ");
        if (eCUIPromotion != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        eCLoggerLIZ.i(StringBuilderCache.release(sb));
        ((CustomExplainCardShowStrategy) aLambdaS42S0100100_14.l0).LJIJJLI(SystemClock.elapsedRealtime() - aLambdaS42S0100100_14.j1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS42S0100100_14 aLambdaS42S0100100_14, Object obj) {
        Activity activity = (Activity) obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C02Y7 c02y7 = new C02Y7((Uri) aLambdaS42S0100100_14.l0);
        String strLIZ = c02y7.LIZ("entrance_location");
        String str = "open_url";
        if (strLIZ == null) {
            strLIZ = "open_url";
        }
        String strLIZ2 = c02y7.LIZ("enter_method");
        if (strLIZ2 != null) {
            str = strLIZ2;
        }
        LoginUtil.INSTANCE.checkLogin(activity, strLIZ, str, new ALambdaS33S0300100_14(c02y7, activity, (Uri) aLambdaS42S0100100_14.l0, aLambdaS42S0100100_14.j1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS42S0100100_14 aLambdaS42S0100100_14, Object obj) {
        C0NL9 c0nl9;
        FollowStoreResponse it = (FollowStoreResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS42S0100100_14.j1 == 0 && it.getStatusCode() == 0) {
            FollowStoreApiDataManager followStoreApiDataManager = (FollowStoreApiDataManager) aLambdaS42S0100100_14.l0;
            followStoreApiDataManager.getClass();
            if (ECSettingKeys.getENABLE_XTAB_FOLLOW_PAGE_OPT() == 1) {
                String key = followStoreApiDataManager.LIZJ();
                String json = GsonProtectorUtils.toJson(GsonHelper.get(), it);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                Intrinsics.checkNotNullParameter(key, "key");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("follow_store", 1).storeString(key, json);
                String key2 = followStoreApiDataManager.LIZIZ.getNativeTime();
                String value = String.valueOf(System.currentTimeMillis());
                Intrinsics.checkNotNullParameter(key2, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("follow_store", 1).storeString(key2, value);
            }
        }
        if (it.getStatusCode() == 0 && (c0nl9 = ((FollowStoreApiDataManager) aLambdaS42S0100100_14.l0).LIZ) != null) {
            c0nl9.LIZJ(aLambdaS42S0100100_14.j1, C357980Dtx.LIZIZ(it));
        }
        return it;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS42S0100100_14 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS42S0100100_14.invoke$2(kotlin.jvm.internal.ALambdaS42S0100100_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS42S0100100_14 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS42S0100100_14.invoke$3(kotlin.jvm.internal.ALambdaS42S0100100_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x040f  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.String, java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS42S0100100_14 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 1346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS42S0100100_14.invoke$5(kotlin.jvm.internal.ALambdaS42S0100100_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0100100_14(CustomExplainCardShowStrategy customExplainCardShowStrategy, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = customExplainCardShowStrategy;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0100100_14(ECMallSubsidyBootExecutorV2 eCMallSubsidyBootExecutorV2, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCMallSubsidyBootExecutorV2;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0100100_14(ECMallSubsidyBootExecutor eCMallSubsidyBootExecutor, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCMallSubsidyBootExecutor;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0100100_14(ECWindowViewModel eCWindowViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCWindowViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0100100_14(Uri uri, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = uri;
        this.j1 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS42S0100100_14) (LINE:50790403) kotlin.jvm.internal.ALambdaS42S0100100_14.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS42S0100100_14) (LINE:50790405) kotlin.jvm.internal.ALambdaS42S0100100_14.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS42S0100100_14, kotlin.jvm.internal.Lambda] */
    public ALambdaS42S0100100_14(long j, long j2, Map<String, String> map) {
        long j3;
        Object obj;
        lambda.$t = map;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0100100_14(long j, FollowStoreApiDataManager followStoreApiDataManager, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = followStoreApiDataManager;
    }
}
