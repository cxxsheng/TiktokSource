package kotlin.jvm.internal;

import com.bytedance.android.btm.impl.page.lifecycle.PauseFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.pageshow.PageShowLog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS23S1210000_39 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S1210000_39 aLambdaS23S1210000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS23S1210000_39.s0);
        sb.append(", node.tree.mResumed=true, shouldResumePre=");
        sb.append(aLambdaS23S1210000_39.z3);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S1210000_39 aLambdaS23S1210000_39) throws JSONException {
        PageShowLog pageShowLog = PageShowLog.LIZLLL;
        PageInfo pageInfo = (PageInfo) aLambdaS23S1210000_39.l1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isBack", aLambdaS23S1210000_39.z3);
        jSONObject.put("resumeFuncOrigin", (ResumeFuncOrigin) aLambdaS23S1210000_39.l2);
        jSONObject.put("resumedPageId", aLambdaS23S1210000_39.s0);
        return PageShowLog.LJ(pageShowLog, pageInfo, jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1210000_39(PageInfo pageInfo, boolean z, ResumeFuncOrigin resumeFuncOrigin, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageInfo;
        this.z3 = z;
        this.l2 = resumeFuncOrigin;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1210000_39(boolean z, Object obj, PauseFuncOrigin pauseFuncOrigin, String str, int i) {
        super(0);
        this.$t = i;
        this.z3 = z;
        this.l1 = obj;
        this.l2 = pauseFuncOrigin;
        this.s0 = str;
    }
}
