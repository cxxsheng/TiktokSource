package kotlin.jvm.internal;

import X.InterfaceC1304000jvf;
import android.content.Intent;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS32S0102000_28 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S0102000_28 aLambdaS32S0102000_28, Object obj) {
        InterfaceC1304000jvf it = (InterfaceC1304000jvf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S0102000_28 aLambdaS32S0102000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        if (((TeenFeedViewHolder) aLambdaS32S0102000_28.l0).R.getTop() - aLambdaS32S0102000_28.i1 < 0) {
            configMarginLayoutParams.topMargin = ((TeenFeedViewHolder) aLambdaS32S0102000_28.l0).R.getTop() - UnitUtils.dp2px(12);
        } else if (((TeenFeedViewHolder) aLambdaS32S0102000_28.l0).R.getTop() - (aLambdaS32S0102000_28.i2 + ((TeenFeedViewHolder) aLambdaS32S0102000_28.l0).V0.getHeight()) < UnitUtils.dp2px(12)) {
            configMarginLayoutParams.topMargin = aLambdaS32S0102000_28.i1;
        } else {
            configMarginLayoutParams.topMargin = aLambdaS32S0102000_28.i2;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0102000_28(TeenFeedViewHolder teenFeedViewHolder, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = teenFeedViewHolder;
        this.i1 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0102000_28(int i, int i2, Intent intent, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.i2 = i2;
        this.l0 = intent;
    }
}
