package kotlin.jvm.internal;

import X.C0YOB;
import X.C0YQ7;
import X.C0Z8B;
import X.InterfaceC870590Xyo;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes15.dex */
public class ALambdaS72S1000000_21 extends Lambda implements Function1 {
    public final int $t;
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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S1000000_21(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS72S1000000_21 aLambdaS72S1000000_21, Object obj) {
        InterfaceC870590Xyo it = (InterfaceC870590Xyo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onError(aLambdaS72S1000000_21.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS72S1000000_21 aLambdaS72S1000000_21, Object obj) {
        C0Z8B it = (C0Z8B) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ(aLambdaS72S1000000_21.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS72S1000000_21 aLambdaS72S1000000_21, Object obj) {
        String cardTypeName;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        if (renderInfoItem != null) {
            cardTypeName = renderInfoItem.getCardTypeName();
        } else {
            cardTypeName = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(cardTypeName, aLambdaS72S1000000_21.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS72S1000000_21 aLambdaS72S1000000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getDataId(), aLambdaS72S1000000_21.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS72S1000000_21 aLambdaS72S1000000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getFp(), aLambdaS72S1000000_21.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS72S1000000_21 aLambdaS72S1000000_21, Object obj) {
        Object data;
        C0YQ7 c0yq7;
        Comment commentLIZ;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        String cid = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if ((data instanceof C0YQ7) && (c0yq7 = (C0YQ7) data) != null && (commentLIZ = c0yq7.LIZ()) != null) {
            cid = commentLIZ.getCid();
        }
        return Boolean.valueOf(Intrinsics.areEqual(cid, aLambdaS72S1000000_21.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS72S1000000_21 aLambdaS72S1000000_21, Object obj) {
        String asString;
        JsonObject jsonObjectLIZ;
        JsonPrimitive asJsonPrimitive;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (asJsonPrimitive = jsonObjectLIZ.getAsJsonPrimitive("type")) != null) {
            asString = asJsonPrimitive.getAsString();
        } else {
            asString = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(asString, aLambdaS72S1000000_21.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS72S1000000_21 aLambdaS72S1000000_21, Object obj) {
        Object data;
        Aweme aweme;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        String aid = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if ((data instanceof Aweme) && (aweme = (Aweme) data) != null) {
            aid = aweme.getAid();
        }
        return Boolean.valueOf(Intrinsics.areEqual(aid, aLambdaS72S1000000_21.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS72S1000000_21 aLambdaS72S1000000_21, Object obj) {
        Object data;
        Aweme awemeLJJLL;
        String aid;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        if (businessDataItem != null && (data = businessDataItem.getData()) != null && (awemeLJJLL = C0YOB.LJJLL(data)) != null && (aid = awemeLJJLL.getAid()) != null) {
            return Boolean.valueOf(Intrinsics.areEqual(aid, aLambdaS72S1000000_21.s0));
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS72S1000000_21 r7, java.lang.Object r8) {
        /*
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r8 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r8.getBusinessDataItem()
            java.lang.String r6 = "search_result_id"
            if (r0 == 0) goto L21
            com.google.gson.JsonObject r0 = r0.getLog()
            if (r0 == 0) goto L21
            com.google.gson.JsonElement r0 = r0.get(r6)
            if (r0 == 0) goto L21
            java.lang.String r5 = r0.getAsString()
            if (r5 != 0) goto L80
        L21:
            com.ss.android.ugc.aweme.discover.model.EntityPaths$Companion r2 = com.ss.android.ugc.aweme.discover.model.EntityPaths.Companion
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r8.getBusinessDataItem()
            r5 = 0
            if (r0 == 0) goto L34
            com.google.gson.JsonObject r1 = r0.getLog()
        L2e:
            r2.getClass()
            if (r1 == 0) goto L6d
            goto L36
        L34:
            r1 = r5
            goto L2e
        L36:
            java.lang.String r0 = "entity_paths"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L6d
            java.lang.String r2 = r0.getAsString()     // Catch: java.lang.Exception -> L61
            if (r2 == 0) goto L6d
            com.google.gson.Gson r1 = X.C898070Z4w.LIZ     // Catch: java.lang.Exception -> L61
            java.lang.Class<com.ss.android.ugc.aweme.discover.model.EntityPaths> r0 = com.ss.android.ugc.aweme.discover.model.EntityPaths.class
            java.lang.Object r1 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L61
            r0 = r1
            com.ss.android.ugc.aweme.discover.model.EntityPaths r0 = (com.ss.android.ugc.aweme.discover.model.EntityPaths) r0     // Catch: java.lang.Exception -> L61
            com.ss.ugc.aweme.DcmInfo r0 = r0.getDcmInfo()     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L5e
            java.util.Map r0 = r0.getDcmExtra()     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.LIZ(r0)     // Catch: java.lang.Exception -> L61
        L5e:
            com.ss.android.ugc.aweme.discover.model.EntityPaths r1 = (com.ss.android.ugc.aweme.discover.model.EntityPaths) r1     // Catch: java.lang.Exception -> L61
            goto L6e
        L61:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.mo.ent73"
            java.lang.String r2 = "f"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L6d:
            r1 = r5
        L6e:
            if (r1 == 0) goto L80
            com.ss.ugc.aweme.DcmInfo r0 = r1.getDcmInfo()
            if (r0 == 0) goto L80
            java.util.Map r0 = r0.getDcmExtra()
            if (r0 == 0) goto L80
            java.lang.Object r5 = r0.get(r6)
        L80:
            java.lang.String r0 = r7.s0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS72S1000000_21.invoke$1(kotlin.jvm.internal.ALambdaS72S1000000_21, java.lang.Object):java.lang.Object");
    }
}
