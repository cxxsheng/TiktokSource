package kotlin.jvm.internal;

import X.C0YD0;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public class ALambdaS36S0001000_21 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0001000_21(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S0001000_21 aLambdaS36S0001000_21, Object obj) {
        WeakReference<View> weakReference;
        View view;
        C0YD0 it = (C0YD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String schema = it.LIZ.getSchema();
        if (schema != null && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "need_containerwidth_update", false, 2, (Object) null) && (weakReference = it.LJIIZILJ) != null && (view = weakReference.get()) != null) {
            int i = aLambdaS36S0001000_21.i0;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS36S0001000_21 r3, java.lang.Object r4) {
        /*
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r4 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r4.getBusinessDataItem()
            r2 = 1
            if (r0 == 0) goto L41
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L41
            int r1 = r0.intValue()
            r0 = 666779(0xa2c9b, float:9.34356E-40)
            if (r1 != r0) goto L41
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r4.getBusinessDataItem()
            r1 = 0
            if (r0 == 0) goto L28
            java.lang.Object r1 = r0.getData()
        L28:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData r1 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData) r1
            if (r1 == 0) goto L41
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r0 = r1.getLocalData()
            if (r0 == 0) goto L41
            int r1 = r0.a
            int r0 = r3.i0
            if (r1 != r0) goto L41
        L3c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L41:
            r2 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS36S0001000_21.invoke$0(kotlin.jvm.internal.ALambdaS36S0001000_21, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS36S0001000_21 r3, java.lang.Object r4) {
        /*
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r4 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r4.getRenderInfoItem()
            r2 = 1
            if (r0 == 0) goto L43
            com.google.gson.JsonObject r1 = r0.LIZ()
            if (r1 == 0) goto L43
            java.lang.String r0 = "type"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L43
            int r1 = r0.getAsInt()
            r0 = 999665(0xf40f1, float:1.400829E-39)
            if (r1 != r0) goto L43
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r4.getBusinessDataItem()
            r1 = 0
            if (r0 == 0) goto L30
            java.lang.Object r1 = r0.getData()
        L30:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r1 = (com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder) r1
            if (r1 == 0) goto L43
            int r1 = r1.a
            int r0 = r3.i0
            if (r1 != r0) goto L43
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L43:
            r2 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS36S0001000_21.invoke$1(kotlin.jvm.internal.ALambdaS36S0001000_21, java.lang.Object):java.lang.Object");
    }
}
