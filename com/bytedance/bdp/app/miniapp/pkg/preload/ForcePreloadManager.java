package com.bytedance.bdp.app.miniapp.pkg.preload;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ForcePreloadManager {
    public static final ForcePreloadManager INSTANCE = new ForcePreloadManager();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(123));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(BuildConfig.VERSION_CODE));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(122));

    public final boolean isNeedForcePreload(SchemaInfo schemaInfo, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        String launchFrom = schemaInfo.getLaunchFrom();
        String location = schemaInfo.getLocation();
        if (map != null) {
            if (TextUtils.isEmpty(launchFrom)) {
                launchFrom = map.get("launch_from");
            }
            if (TextUtils.isEmpty(location)) {
                location = map.get("location");
            }
        }
        if (!TextUtils.isEmpty(launchFrom) || !TextUtils.isEmpty(location)) {
            Object value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-FORCE_PRELOAD_LAUNCHFROMS>(...)");
            if (!CollectionsKt___CollectionsKt.contains((List) value, launchFrom)) {
                Object value2 = LIZJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "<get-FORCE_PRELOAD_LOCATIONS>(...)");
                if (CollectionsKt___CollectionsKt.contains((List) value2, location)) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }
}
