package com.bytedance.android.shopping.store.router;

import X.C0NRZ;
import X.C0NYC;
import X.C599920NYd;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.base.router.ECUriUtil;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ShopHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(storeParam.getSecShopId());
        sb.append(storeParam.getEntranceLocation());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0243 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.shopping.store.home.api.ECStoreParam LIZ(android.net.Uri r74) {
        /*
            Method dump skipped, instructions count: 1790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.router.ShopHelper.LIZ(android.net.Uri):com.bytedance.android.shopping.store.home.api.ECStoreParam");
    }

    public static void LIZJ(final Context context, final Uri uri, final int i) {
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportLoginStatus,fromAct:");
            sb.append(context);
            sb.append(",status:");
            sb.append(i);
            iEShoppingHostService.postAdAlogEvent("ECStore", StringBuilderCache.release(sb));
        }
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.shopping.store.router.ShopHelper$reportLoginStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                ECMonitorService.Companion companion = ECMonitorService.Companion;
                JSONObject jSONObject = new JSONObject();
                int i2 = i;
                Context context2 = context;
                Uri uri2 = uri;
                jSONObject.put("login_result", i2);
                jSONObject.put("entrance_class_name", context2.getClass().getName());
                ECUriUtil eCUriUtil = ECUriUtil.INSTANCE;
                String uriStringBeforeQuery = eCUriUtil.getUriStringBeforeQuery(uri2);
                if (uriStringBeforeQuery == null) {
                    uriStringBeforeQuery = "";
                }
                jSONObject.put("uri", uriStringBeforeQuery);
                try {
                    for (Map.Entry<String, String> entry : eCUriUtil.getQueryParams(uri2).entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ro.ShopHelper$reportLoginStatus$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                companion.monitorEvent("ec_perf_shop_start_router", jSONObject, null, null);
                return Unit.INSTANCE;
            }
        };
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZIZ(function0);
    }

    public static void LIZIZ(Activity activity, ECStoreParam eCStoreParam, FragmentActivity fragmentActivity, Uri uri) {
        if (fragmentActivity != null) {
            int i = C0NYC.r;
            C599920NYd.LIZIZ(eCStoreParam, fragmentActivity, uri);
        } else {
            int i2 = C0NYC.r;
            C599920NYd.LIZIZ(eCStoreParam, activity, uri);
        }
    }
}
