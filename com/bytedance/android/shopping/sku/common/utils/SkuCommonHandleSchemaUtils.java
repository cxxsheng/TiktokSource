package com.bytedance.android.shopping.sku.common.utils;

import X.C348050Ddw;
import X.C349920Dgx;
import android.net.Uri;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS63S2100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class SkuCommonHandleSchemaUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(String schema, String str, Map map, C349920Dgx c349920Dgx, String tag, PageFinder btmPageFinder) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(btmPageFinder, "btmPageFinder");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BcmParams bcmParams = new BcmParams();
            bcmParams.merge((Map<String, ? extends Object>) map);
            final String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(str, btmPageFinder, bcmParams);
            if (strCreateJumpSourceBtmToken != null && strCreateJumpSourceBtmToken.length() != 0) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = schema;
                C348050Ddw.LIZ(new Function1<Uri, Unit>() { // from class: com.bytedance.android.shopping.sku.common.utils.SkuCommonHandleSchemaUtils$handleSchemaWithBtm$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Uri uri) {
                        Uri it = uri;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Ref.ObjectRef<String> objectRef2 = objectRef;
                        ?? string = it.buildUpon().appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken).build().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        objectRef2.element = string;
                        return Unit.INSTANCE;
                    }
                }, schema, new ALambdaS63S2100000_7(c349920Dgx, tag, schema, 1));
                return (String) objectRef.element;
            }
            return schema;
        }
        return schema;
    }
}
