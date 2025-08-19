package kotlin.jvm.internal;

import android.content.Context;
import android.widget.TextView;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public class ALambdaS134S1200000_2 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS134S1200000_2 aLambdaS134S1200000_2) {
        ((DataCenter) aLambdaS134S1200000_2.l2).removeObserver(aLambdaS134S1200000_2.s0, (Observer) aLambdaS134S1200000_2.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS134S1200000_2 aLambdaS134S1200000_2) {
        ((DataCenter) aLambdaS134S1200000_2.l2).observe(aLambdaS134S1200000_2.s0, (Observer) aLambdaS134S1200000_2.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS134S1200000_2 aLambdaS134S1200000_2) {
        ((Function3) aLambdaS134S1200000_2.l2).invoke(Boolean.FALSE, aLambdaS134S1200000_2.s0, "passive");
        UIToastUtil.showTextToast$default(UIToastUtil.LIZ, (Context) aLambdaS134S1200000_2.l1, R.string.__res_0x7f11afa6, 0, false, false, 28, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS134S1200000_2 aLambdaS134S1200000_2) {
        String strRelease;
        TextView textView = (TextView) aLambdaS134S1200000_2.l2;
        if (((Ref.BooleanRef) aLambdaS134S1200000_2.l1).element) {
            strRelease = aLambdaS134S1200000_2.s0;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            String str = aLambdaS134S1200000_2.s0;
            Intrinsics.checkNotNull(str);
            String strSubstring = str.substring(0, 150);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("……");
            strRelease = StringBuilderCache.release(sb);
        }
        textView.setText(strRelease);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS134S1200000_2(Function3 function3, Function3<? super Boolean, ? super String, ? super String, Unit> function32, String str, Context context) {
        super(0);
        this.$t = context;
        this.l2 = function3;
        this.s0 = function32;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS134S1200000_2(DataCenter dataCenter, DataCenter dataCenter2, String str, Observer<KVData> observer) {
        super(0);
        this.$t = observer;
        this.l2 = dataCenter;
        this.s0 = dataCenter2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S1200000_2(TextView textView, Ref.BooleanRef booleanRef, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = textView;
        this.l1 = booleanRef;
        this.s0 = str;
    }
}
