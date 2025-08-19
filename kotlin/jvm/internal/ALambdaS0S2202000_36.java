package kotlin.jvm.internal;

import X.C1829800xbj;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.view.render.controller.viewgroup.LinearContainerController$incrementalUpdateWithAnim$2;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS0S2202000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public int i5;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2202000_36 aLambdaS0S2202000_36) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(((LinearContainerController$incrementalUpdateWithAnim$2) aLambdaS0S2202000_36.l3).c.LIZIZ(), (View) aLambdaS0S2202000_36.l2);
        boolean zRemove = ((LinearContainerController$incrementalUpdateWithAnim$2) aLambdaS0S2202000_36.l3).LIZIZ().remove(Integer.valueOf(aLambdaS0S2202000_36.i4));
        C1829800xbj c1829800xbj = ((LinearContainerController$incrementalUpdateWithAnim$2) aLambdaS0S2202000_36.l3).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("动画结束[removeIndex=");
        sb.append(zRemove);
        sb.append(']');
        c1829800xbj.LJII(aLambdaS0S2202000_36.i4, aLambdaS0S2202000_36.i5, StringBuilderCache.release(sb), aLambdaS0S2202000_36.s1, aLambdaS0S2202000_36.s0, ((LinearContainerController$incrementalUpdateWithAnim$2) aLambdaS0S2202000_36.l3).b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2202000_36 aLambdaS0S2202000_36) {
        String str;
        String str2 = aLambdaS0S2202000_36.s0;
        if (str2 == null) {
            List list = (List) aLambdaS0S2202000_36.l2;
            if (list != null) {
                str2 = (String) CollectionsKt___CollectionsKt.getOrNull(list, aLambdaS0S2202000_36.i4);
            } else {
                str2 = null;
            }
        }
        if (Intrinsics.areEqual(str2, aLambdaS0S2202000_36.s1)) {
            str = "✅";
        } else {
            str = "❌";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前状态  viewCount=");
        sb.append(((C1829800xbj) aLambdaS0S2202000_36.l3).LIZIZ().getChildCount());
        sb.append(" diffIndex=");
        sb.append(aLambdaS0S2202000_36.i4);
        sb.append(" viewIndex=");
        sb.append(aLambdaS0S2202000_36.i5);
        sb.append(" diffNodeKey=");
        sb.append(str2);
        sb.append("  isRight=");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2202000_36(C1829800xbj c1829800xbj, String str, List list, int i, String str2, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l3 = c1829800xbj;
        this.s0 = str;
        this.l2 = list;
        this.i4 = i;
        this.s1 = str2;
        this.i5 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2202000_36(LinearContainerController$incrementalUpdateWithAnim$2 linearContainerController$incrementalUpdateWithAnim$2, View view, int i, int i2, String str, String str2, int i3) {
        super(0);
        this.$t = i3;
        this.l3 = linearContainerController$incrementalUpdateWithAnim$2;
        this.l2 = view;
        this.i4 = i;
        this.i5 = i2;
        this.s1 = str;
        this.s0 = str2;
    }
}
