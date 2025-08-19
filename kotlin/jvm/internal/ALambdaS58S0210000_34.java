package kotlin.jvm.internal;

import X.C1720070ukk;
import X.C1720120ukp;
import X.C1721670unK;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS58S0210000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS58S0210000_34 aLambdaS58S0210000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720120ukp.LIZ(setState, false, CollectionsKt___CollectionsKt.toMutableList((Collection) aLambdaS58S0210000_34.l0), aLambdaS58S0210000_34.z2, false, false, ((C1720070ukk) aLambdaS58S0210000_34.l1).LJFF, 57);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS58S0210000_34 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS58S0210000_34.invoke$1(kotlin.jvm.internal.ALambdaS58S0210000_34, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0210000_34(GifRecomReplyViewModel gifRecomReplyViewModel, Message message, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = gifRecomReplyViewModel;
        this.l0 = message;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS58S0210000_34(List list, List<C1721670unK> list2, C1720070ukk c1720070ukk, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = list;
        this.l1 = list2;
        this.z2 = c1720070ukk;
    }
}
