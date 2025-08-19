package kotlin.jvm.internal;

import X.C1342630kvy;
import X.C1344930kzg;
import X.C368460EPx;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.template.view.TemplateDetailFragment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes22.dex */
public class ALambdaS2S4300000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S4300000_28 aLambdaS2S4300000_28, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setEnterFrom(aLambdaS2S4300000_28.s0);
        bizData.setShootWay(aLambdaS2S4300000_28.s3);
        bizData.setShootEnterMethod(aLambdaS2S4300000_28.s2);
        bizData.setCallbackBusinessId(((C1344930kzg) aLambdaS2S4300000_28.l5).LJIILLIIL);
        bizData.activity(new ALambdaS56S1300000_28((Map) aLambdaS2S4300000_28.l6, (Map<String, String>) aLambdaS2S4300000_28.l4, (Map<String, String>) aLambdaS2S4300000_28.s1, (String) aLambdaS2S4300000_28.l5, (C1344930kzg) 1));
        bizData.getCoreTrackParams().putAll(((C1344930kzg) aLambdaS2S4300000_28.l5).LJJIII);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S4300000_28 aLambdaS2S4300000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        C1342630kvy c1342630kvy = ((TemplateDetailFragment) aLambdaS2S4300000_28.l6).A;
        if (c1342630kvy != null) {
            return Boolean.valueOf(c1342630kvy.sendRequest("", GsonUtil.toJson((ArrayList) aLambdaS2S4300000_28.l4), aLambdaS2S4300000_28.s1, aLambdaS2S4300000_28.s0, Integer.valueOf(((Ref.IntRef) aLambdaS2S4300000_28.l5).element), aLambdaS2S4300000_28.s2, aLambdaS2S4300000_28.s3));
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S4300000_28(TemplateDetailFragment templateDetailFragment, TemplateDetailFragment templateDetailFragment2, ArrayList<C368460EPx> arrayList, String str, String str2, Ref.IntRef intRef, String str3, String str4) {
        super(1);
        this.$t = str4;
        this.l6 = templateDetailFragment;
        this.l4 = templateDetailFragment2;
        this.s1 = arrayList;
        this.s0 = str;
        this.l5 = str2;
        this.s2 = intRef;
        this.s3 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S4300000_28(String str, String str2, String str3, String str4, C1344930kzg c1344930kzg, Map<String, String> map, Map<String, String> map2, String str5) {
        super(1);
        this.$t = str5;
        this.s0 = str;
        this.s3 = str2;
        this.s2 = str3;
        this.l5 = str4;
        this.l6 = c1344930kzg;
        this.l4 = map;
        this.s1 = map2;
    }
}
