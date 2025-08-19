package com.bytedance.android.shopping.abscontainer.commonbiz.platform.util;

import X.C337620D5h;
import X.C348050Ddw;
import X.C355580Dq5;
import X.InterfaceC355980Dqj;
import android.net.Uri;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class CommonHandleSchemaUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(String schema, String str, Map map, InterfaceC355980Dqj platformContainerDelegate) {
        final String strLIZ;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        if (str != null && !StringsKt__StringsKt.isBlank(str) && (strLIZ = C355580Dq5.LIZ(platformContainerDelegate, str, C337620D5h.LJIJJ(map))) != null && strLIZ.length() != 0) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = schema;
            C348050Ddw.LIZ(new Function1<Uri, Unit>() { // from class: com.bytedance.android.shopping.abscontainer.commonbiz.platform.util.CommonHandleSchemaUtils$handleSchemaWithBtm$1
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
                    ?? string = it.buildUpon().appendQueryParameter("source_btm_token", strLIZ).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    objectRef2.element = string;
                    return Unit.INSTANCE;
                }
            }, schema, AFLambdaS303S0000000_7.get$arr$(259));
            return (String) objectRef.element;
        }
        return schema;
    }
}
