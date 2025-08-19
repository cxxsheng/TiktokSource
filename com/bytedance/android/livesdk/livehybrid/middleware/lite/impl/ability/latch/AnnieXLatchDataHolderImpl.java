package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.latch;

import X.InterfaceC618002Ml;
import android.net.Uri;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AnnieXLatchDataHolderImpl implements InterfaceC618002Ml {
    public final Lazy LIZ;

    @Override // X.InterfaceC618002Ml
    public final Object LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // X.InterfaceC618002Ml
    public final Map<String, Object> getGlobalProps() {
        return (Map) this.LIZ.getValue();
    }

    public AnnieXLatchDataHolderImpl(final Uri schema, final String bid, final String sessionId) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, ? extends Object>>() { // from class: com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.latch.AnnieXLatchDataHolderImpl$globalProps$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
                Map<String, Object> mapEmptyMap;
                if (Intrinsics.areEqual(bid, "liveSaaS")) {
                    GlobalPropsHelper globalPropsHelper = GlobalPropsHelper.INSTANCE;
                    Uri uri = schema;
                    KitType kitType = KitType.LYNX;
                    String str = bid;
                    String str2 = sessionId;
                    globalPropsHelper.getClass();
                    return GlobalPropsHelper.LJIIJJI(str, kitType, uri, str2);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                GlobalPropsHelper globalPropsHelper2 = GlobalPropsHelper.INSTANCE;
                KitType kitType2 = KitType.LYNX;
                Uri uri2 = schema;
                String str3 = bid;
                String str4 = sessionId;
                globalPropsHelper2.getClass();
                linkedHashMap.putAll(GlobalPropsHelper.LJIILIIL(kitType2, uri2, str3, str4, false));
                AnnieX annieX = AnnieX.INSTANCE;
                String str5 = bid;
                annieX.getClass();
                IAnnieXBizPropsProvider iAnnieXBizPropsProvider = (IAnnieXBizPropsProvider) AnnieX.LJI(IAnnieXBizPropsProvider.class, str5);
                if (iAnnieXBizPropsProvider == null || (mapEmptyMap = iAnnieXBizPropsProvider.LIZIZ(kitType2, bid, schema)) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap.putAll(mapEmptyMap);
                return linkedHashMap;
            }
        });
    }
}
