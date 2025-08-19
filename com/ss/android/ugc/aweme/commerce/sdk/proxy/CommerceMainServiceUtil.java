package com.ss.android.ugc.aweme.commerce.sdk.proxy;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.CommerceMainServiceImpl;
import com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommerceMainServiceUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommerceMainServiceUtil$COMMERCE_MAIN_SERVICE$2) new Function0<ICommerceMainService>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.proxy.CommerceMainServiceUtil$COMMERCE_MAIN_SERVICE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ICommerceMainService invoke() {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommerceMainService.class, false);
            if (serviceFromMap != null) {
                return (ICommerceMainService) serviceFromMap;
            }
            return CommerceMainServiceImpl.LJIIIIZZ();
        }
    });

    public static ICommerceMainService LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ICommerceMainService) value;
    }
}
