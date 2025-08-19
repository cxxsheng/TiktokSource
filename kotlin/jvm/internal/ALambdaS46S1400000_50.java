package kotlin.jvm.internal;

import X.C14W9;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public class ALambdaS46S1400000_50 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S1400000_50 aLambdaS46S1400000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Add BCM unit params,content:");
        sb.append((C14W9) aLambdaS46S1400000_50.l1);
        sb.append(",path:");
        sb.append(aLambdaS46S1400000_50.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S1400000_50 aLambdaS46S1400000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS46S1400000_50.s0);
        sb.append(", not fromManual & invisible, result is true, ");
        sb.append("hint=");
        sb.append(((Ref.BooleanRef) aLambdaS46S1400000_50.l4).element);
        sb.append(", it.hint=");
        sb.append(((PageInfoStack) aLambdaS46S1400000_50.l1).getUserVisibleHint());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S1400000_50(Ref.BooleanRef booleanRef, PageInfoStack pageInfoStack, Fragment fragment, String str, ResumeFuncOrigin resumeFuncOrigin, int i) {
        super(0);
        this.$t = i;
        this.l4 = booleanRef;
        this.l1 = pageInfoStack;
        this.l2 = fragment;
        this.s0 = str;
        this.l3 = resumeFuncOrigin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S1400000_50(C14W9 c14w9, BufferBtm bufferBtm, BcmRawChain.Item item, String str, BcmRawChain bcmRawChain, int i) {
        super(0);
        this.$t = i;
        this.l1 = c14w9;
        this.l2 = bufferBtm;
        this.l3 = item;
        this.s0 = str;
        this.l4 = bcmRawChain;
    }
}
