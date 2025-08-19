package kotlin.jvm.internal;

import X.C355310Dpe;
import X.C355810DqS;
import X.InterfaceC354840Dot;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.abscontainer.commonbiz.platform.util.CommonHandleSchemaUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS32S2100000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S2100000_7 aLambdaS32S2100000_7, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doCreateTemplateViews biz is :");
        sb.append(((SlcRenderContext) aLambdaS32S2100000_7.l2).getBiz());
        sb.append(" urlNotNull is：");
        sb.append(aLambdaS32S2100000_7.s1);
        sb.append(" nameNotNull is:");
        sb.append(aLambdaS32S2100000_7.s0);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S2100000_7 aLambdaS32S2100000_7, Object obj) throws JSONException {
        Uri it = (Uri) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = StringExtensionsKt.toJSONObject(SchemaUtilsKt.getQueryParameterSafely(it, "mega_object"));
        ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
        String str = aLambdaS32S2100000_7.s1;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        ECLiveHybridUtil.LIZLLL(((C355310Dpe) aLambdaS32S2100000_7.l2).LIZ.LJFF.getContainerContext(), CommonHandleSchemaUtils.LIZ(eCUrlUtil.replaceOrAppend(str, "mega_object", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), aLambdaS32S2100000_7.s0, null, ((C355310Dpe) aLambdaS32S2100000_7.l2).LIZ.LJFF), null, true, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S2100000_7(String str, String str2, String str3, C355310Dpe<InterfaceC354840Dot, C355810DqS> c355310Dpe) {
        super(1);
        this.$t = c355310Dpe;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S2100000_7(SlcRenderContext slcRenderContext, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = slcRenderContext;
        this.s1 = str;
        this.s0 = str2;
    }
}
