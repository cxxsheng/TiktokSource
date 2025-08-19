package kotlin.jvm.internal;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S1420000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public boolean z5;
    public boolean z6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1420000_16 aLambdaS0S1420000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("exit_type", aLambdaS0S1420000_16.s0);
        creativeMobEvent.appendParam("is_use_edit_beautify", aLambdaS0S1420000_16.z5 ? 1 : 0);
        creativeMobEvent.appendParam("is_change", aLambdaS0S1420000_16.z6 ? 1 : 0);
        creativeMobEvent.appendParam("beautify_name_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS0S1420000_16.l4));
        creativeMobEvent.appendParam("beautify_id_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS0S1420000_16.l3));
        creativeMobEvent.appendParam("beautify_name_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS0S1420000_16.l2));
        creativeMobEvent.appendParam("beautify_id_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS0S1420000_16.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1420000_16 aLambdaS0S1420000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("exit_type", aLambdaS0S1420000_16.s0);
        creativeMobEvent.appendParam("is_use_edit_beautify", aLambdaS0S1420000_16.z5 ? 1 : 0);
        creativeMobEvent.appendParam("is_change", aLambdaS0S1420000_16.z6 ? 1 : 0);
        creativeMobEvent.appendParam("beautify_name_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS0S1420000_16.l4));
        creativeMobEvent.appendParam("beautify_id_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS0S1420000_16.l3));
        creativeMobEvent.appendParam("beautify_name_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS0S1420000_16.l2));
        creativeMobEvent.appendParam("beautify_id_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS0S1420000_16.l1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1420000_16(String str, String str2, boolean z, boolean z2, List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        super(1);
        this.$t = list4;
        this.s0 = str;
        this.z5 = str2;
        this.z6 = z;
        this.l4 = z2;
        this.l3 = list;
        this.l2 = list2;
        this.l1 = list3;
    }
}
