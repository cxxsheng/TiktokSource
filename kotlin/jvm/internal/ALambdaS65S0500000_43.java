package kotlin.jvm.internal;

import X.C1430760nE7;
import X.C1484700od7;
import X.C1838850xqK;
import X.C189F;
import X.C21230417vv;
import X.C289910BHu;
import X.InterfaceC1616790s4A;
import X.InterfaceDialogInterfaceOnDismissListenerC1481950oYg;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.broadcast.utils.ShareUtil;
import com.bytedance.android.live.broadcast.viewmodel.GroupChooseVM;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class ALambdaS65S0500000_43 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS65S0500000_43 aLambdaS65S0500000_43) throws NumberFormatException {
        ((C21230417vv) aLambdaS65S0500000_43.l4).d.LIZIZ((Context) aLambdaS65S0500000_43.l2, (Uri) aLambdaS65S0500000_43.l3, (Bundle) aLambdaS65S0500000_43.l0, (InterfaceDialogInterfaceOnDismissListenerC1481950oYg) aLambdaS65S0500000_43.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS65S0500000_43 aLambdaS65S0500000_43) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) aLambdaS65S0500000_43.l2;
        GroupChooseVM groupChooseVM = (GroupChooseVM) aLambdaS65S0500000_43.l4;
        ShareUtil.LIZJ(c1430760nE7, groupChooseVM.c, (ArrayList) aLambdaS65S0500000_43.l3, groupChooseVM.b, 10);
        C189F.LJI("livesdk_live_announce_share_to_group_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", ((GroupChooseVM) aLambdaS65S0500000_43.l4).e.getValue()), TuplesKt.to("group_id", ((StringBuilder) aLambdaS65S0500000_43.l1).toString()), TuplesKt.to("appointment_id", String.valueOf(((GroupChooseVM) aLambdaS65S0500000_43.l4).c.LIZ))));
        PluginProperty<HashSet<String>> pluginProperty = LivePluginProperties.LJIL;
        HashSet hashSet = (HashSet) aLambdaS65S0500000_43.l0;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, hashSet);
        GroupChooseVM groupChooseVM2 = (GroupChooseVM) aLambdaS65S0500000_43.l4;
        ((InterfaceC1616790s4A) groupChooseVM2.h.LIZ(groupChooseVM2, GroupChooseVM.i[1])).LIZ(Unit.INSTANCE);
        ToastUtil.centerToast("分享成功");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS65S0500000_43(C1430760nE7 c1430760nE7, C1430760nE7<C1484700od7, Extra> c1430760nE72, GroupChooseVM groupChooseVM, ArrayList<C1838850xqK> arrayList, StringBuilder sb, HashSet<String> hashSet) {
        super(0);
        this.$t = hashSet;
        this.l2 = c1430760nE7;
        this.l4 = c1430760nE72;
        this.l3 = groupChooseVM;
        this.l1 = arrayList;
        this.l0 = sb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0500000_43(C21230417vv c21230417vv, Context context, Uri uri, Bundle bundle, InterfaceDialogInterfaceOnDismissListenerC1481950oYg interfaceDialogInterfaceOnDismissListenerC1481950oYg, int i) {
        super(0);
        this.$t = i;
        this.l4 = c21230417vv;
        this.l2 = context;
        this.l3 = uri;
        this.l0 = bundle;
        this.l1 = interfaceDialogInterfaceOnDismissListenerC1481950oYg;
    }
}
