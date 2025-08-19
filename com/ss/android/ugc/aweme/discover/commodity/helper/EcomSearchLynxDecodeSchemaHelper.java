package com.ss.android.ugc.aweme.discover.commodity.helper;

import X.C3294019l;
import android.net.Uri;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EcomSearchLynxDecodeSchemaHelper {
    public static final Lazy LIZ;
    public static final List<Triple<String, String, String>> LIZIZ;

    static {
        ArrayList arrayList;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((EcomSearchLynxDecodeSchemaHelper$lynxSchemaList$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.discover.commodity.helper.EcomSearchLynxDecodeSchemaHelper$lynxSchemaList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends String> invoke() {
                List<? extends String> list;
                List<String> list2 = C3294019l.LIZ;
                Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("ecom_search_lynx_card_decode_stand_alone_schema", String[].class, null);
                if (objArr != null && (list = ArraysKt___ArraysKt.toList(objArr)) != null) {
                    return list;
                }
                return C3294019l.LIZ;
            }
        });
        LIZ = lazy;
        List<String> list = (List) lazy.getValue();
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                Uri uri = Uri.parse(str);
                SchemaService companion = SchemaService.Companion.getInstance();
                Intrinsics.checkNotNull(uri);
                ISchemaData iSchemaDataGenerateSchemaData = companion.generateSchemaData("default_bid", uri);
                arrayList.add(new Triple(str, iSchemaDataGenerateSchemaData.getQueryItems().get("channel"), iSchemaDataGenerateSchemaData.getQueryItems().get("bundle")));
            }
        } else {
            arrayList = null;
        }
        LIZIZ = arrayList;
    }
}
