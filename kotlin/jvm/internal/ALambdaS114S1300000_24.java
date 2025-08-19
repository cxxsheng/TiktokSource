package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService;
import com.ss.android.ugc.aweme.share.command.Schema;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ALambdaS114S1300000_24 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS114S1300000_24 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            java.lang.String r5 = (java.lang.String) r5
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            java.lang.String r0 = "originSchema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "ecParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            X.C617090O2e.LIZ(r3, r6)
            java.lang.String r0 = "is_ec_shopping"
            java.lang.Object r1 = r3.get(r0)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L99
            com.bytedance.android.ec.sdk.helper.ECUserService r0 = com.bytedance.android.ec.sdk.helper.ECUserService.INSTANCE
            java.lang.String r1 = r0.getCurrentUserId()
            java.lang.String r0 = "user_id"
            r3.put(r0, r1)
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.share.command.Schema r0 = (com.ss.android.ugc.aweme.share.command.Schema) r0
            int r1 = r0.getSchemaType()
            r0 = 1
            if (r1 == r0) goto Lcc
            r0 = 31
            if (r1 == r0) goto Lc3
            r0 = 38
            if (r1 == r0) goto Lba
            r0 = 60
            if (r1 == r0) goto Lb1
            r0 = 4
            if (r1 == r0) goto La8
            r0 = 5
            if (r1 == r0) goto Lc3
            r0 = 20
            if (r1 == r0) goto L9f
            r0 = 21
            if (r1 != r0) goto L74
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvP r2 = r0.LJJIJ()
        L5c:
            if (r2 == 0) goto L74
            android.net.Uri r1 = android.net.Uri.parse(r5)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.share.command.Schema r0 = (com.ss.android.ugc.aweme.share.command.Schema) r0
            java.util.Map r0 = r2.LJIIIIZZ(r1, r0)
            if (r0 == 0) goto L74
            r3.putAll(r0)
        L74:
            java.lang.String r1 = r4.s0
            java.lang.String r0 = "link"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9c
            java.lang.String r1 = "copy"
        L80:
            java.lang.String r0 = "share_object"
            r3.put(r0, r1)
            java.lang.Object r0 = r4.l1
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L8e
            r3.putAll(r0)
        L8e:
            X.0cva r0 = new X.0cva
            r0.<init>()
            r0.LIZ(r3)
            r0.LJI()
        L99:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9c:
            java.lang.String r1 = r4.s0
            goto L80
        L9f:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvT r2 = r0.LJJIIJ()
            goto L5c
        La8:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvS r2 = r0.LJJIJL()
            goto L5c
        Lb1:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvR r2 = r0.LJJIIZ()
            goto L5c
        Lba:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvQ r2 = r0.LJJIIZI()
            goto L5c
        Lc3:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvU r2 = r0.LJJIJIIJI()
            goto L5c
        Lcc:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvO r2 = r0.LJJIIJZLJL()
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS114S1300000_24.invoke$1(kotlin.jvm.internal.ALambdaS114S1300000_24, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS114S1300000_24 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            java.lang.String r5 = (java.lang.String) r5
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            java.lang.String r0 = "originSchema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "ecParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            X.C617090O2e.LIZ(r3, r6)
            java.lang.String r0 = "is_ec_shopping"
            java.lang.Object r1 = r3.get(r0)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L99
            com.bytedance.android.ec.sdk.helper.ECUserService r0 = com.bytedance.android.ec.sdk.helper.ECUserService.INSTANCE
            java.lang.String r1 = r0.getCurrentUserId()
            java.lang.String r0 = "user_id"
            r3.put(r0, r1)
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.share.command.Schema r0 = (com.ss.android.ugc.aweme.share.command.Schema) r0
            int r1 = r0.getSchemaType()
            r0 = 1
            if (r1 == r0) goto Lcc
            r0 = 31
            if (r1 == r0) goto Lc3
            r0 = 38
            if (r1 == r0) goto Lba
            r0 = 60
            if (r1 == r0) goto Lb1
            r0 = 4
            if (r1 == r0) goto La8
            r0 = 5
            if (r1 == r0) goto Lc3
            r0 = 20
            if (r1 == r0) goto L9f
            r0 = 21
            if (r1 != r0) goto L74
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvP r2 = r0.LJJIJ()
        L5c:
            if (r2 == 0) goto L74
            android.net.Uri r1 = android.net.Uri.parse(r5)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.share.command.Schema r0 = (com.ss.android.ugc.aweme.share.command.Schema) r0
            java.util.Map r0 = r2.LJIIIIZZ(r1, r0)
            if (r0 == 0) goto L74
            r3.putAll(r0)
        L74:
            java.lang.String r1 = r4.s0
            java.lang.String r0 = "link"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9c
            java.lang.String r1 = "copy"
        L80:
            java.lang.String r0 = "share_object"
            r3.put(r0, r1)
            java.lang.Object r0 = r4.l1
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L8e
            r3.putAll(r0)
        L8e:
            X.0cvb r0 = new X.0cvb
            r0.<init>()
            r0.LIZ(r3)
            r0.LJI()
        L99:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9c:
            java.lang.String r1 = r4.s0
            goto L80
        L9f:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvT r2 = r0.LJJIIJ()
            goto L5c
        La8:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvS r2 = r0.LJJIJL()
            goto L5c
        Lb1:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvR r2 = r0.LJJIIZ()
            goto L5c
        Lba:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvQ r2 = r0.LJJIIZI()
            goto L5c
        Lc3:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvU r2 = r0.LJJIJIIJI()
            goto L5c
        Lcc:
            java.lang.Object r0 = r4.l3
            com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService r0 = (com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService) r0
            X.0cvO r2 = r0.LJJIIJZLJL()
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS114S1300000_24.invoke$2(kotlin.jvm.internal.ALambdaS114S1300000_24, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x011b  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS114S1300000_24 r9, java.lang.Object r10, java.lang.Object r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS114S1300000_24.invoke$0(kotlin.jvm.internal.ALambdaS114S1300000_24, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S1300000_24(Schema schema, Schema schema2, ECShareService eCShareService, String str, Map<String, String> map) {
        super(2);
        this.$t = map;
        this.l2 = schema;
        this.l3 = schema2;
        this.s0 = eCShareService;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S1300000_24(Ref.ObjectRef objectRef, Ref.ObjectRef<JSONObject> objectRef2, Schema schema, ECShareService eCShareService, String str) {
        super(2);
        this.$t = str;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l3 = schema;
        this.s0 = eCShareService;
    }
}
