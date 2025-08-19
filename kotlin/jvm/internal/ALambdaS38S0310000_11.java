package kotlin.jvm.internal;

import X.C479920Il9;
import X.C479950IlC;
import X.C479980IlF;
import android.content.Context;
import android.widget.Button;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.debug.DebugSettingHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS38S0310000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS38S0310000_11 aLambdaS38S0310000_11) {
        ((DebugSettingHelper.RequestMultiLatestVersionCallback) aLambdaS38S0310000_11.l0).onSuccess((List) aLambdaS38S0310000_11.l2);
        if (aLambdaS38S0310000_11.z3) {
            DebugSettingHelper.showResult((Context) aLambdaS38S0310000_11.l1, 0, DebugSettingHelper.ErrorReason.NONE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S0310000_11 aLambdaS38S0310000_11) {
        Context context;
        int i;
        int color;
        int i2;
        Button button = (Button) aLambdaS38S0310000_11.l1;
        if (button != null) {
            button.setVisibility(0);
            Button button2 = (Button) aLambdaS38S0310000_11.l1;
            if (aLambdaS38S0310000_11.z3) {
                context = ((MoreMenuV1Dialog) aLambdaS38S0310000_11.l2).getContext();
                i = R.string.__res_0x7f115a18;
            } else {
                context = ((MoreMenuV1Dialog) aLambdaS38S0310000_11.l2).getContext();
                i = R.string.__res_0x7f1159be;
            }
            button2.setText(context.getString(i));
            Button button3 = (Button) aLambdaS38S0310000_11.l1;
            if (aLambdaS38S0310000_11.z3) {
                color = ResUtils.getColor(R.color.__res_0x7f0613e4);
            } else {
                color = ResUtils.getColor(R.color.__res_0x7f0613e3);
            }
            button3.setTextColor(color);
            Button button4 = (Button) aLambdaS38S0310000_11.l1;
            if (aLambdaS38S0310000_11.z3) {
                i2 = R.drawable.__res_0x7f0845a6;
            } else {
                i2 = R.drawable.__res_0x7f0845a5;
            }
            button4.setBackgroundResource(i2);
            ((MoreMenuV1Dialog) aLambdaS38S0310000_11.l2).initFollowBtnClickListener((Button) aLambdaS38S0310000_11.l1, aLambdaS38S0310000_11.z3, (FollowAwemeModel) aLambdaS38S0310000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S0310000_11 aLambdaS38S0310000_11) {
        Context context;
        int i;
        int color;
        int i2;
        Button button = (Button) aLambdaS38S0310000_11.l1;
        if (button != null) {
            button.setVisibility(0);
            Button button2 = (Button) aLambdaS38S0310000_11.l1;
            if (aLambdaS38S0310000_11.z3) {
                context = ((MoreMenuV2Dialog) aLambdaS38S0310000_11.l2).getContext();
                i = R.string.__res_0x7f115a18;
            } else {
                context = ((MoreMenuV2Dialog) aLambdaS38S0310000_11.l2).getContext();
                i = R.string.__res_0x7f1159be;
            }
            button2.setText(context.getString(i));
            Button button3 = (Button) aLambdaS38S0310000_11.l1;
            if (aLambdaS38S0310000_11.z3) {
                color = ResUtils.getColor(R.color.__res_0x7f0613e4);
            } else {
                color = ResUtils.getColor(R.color.__res_0x7f0613e3);
            }
            button3.setTextColor(color);
            Button button4 = (Button) aLambdaS38S0310000_11.l1;
            if (aLambdaS38S0310000_11.z3) {
                i2 = R.drawable.__res_0x7f0845a6;
            } else {
                i2 = R.drawable.__res_0x7f0845a5;
            }
            button4.setBackgroundResource(i2);
            ((MoreMenuV2Dialog) aLambdaS38S0310000_11.l2).initFollowBtnClickListener((Button) aLambdaS38S0310000_11.l1, aLambdaS38S0310000_11.z3, (FollowAwemeModel) aLambdaS38S0310000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S0310000_11 aLambdaS38S0310000_11) {
        List list = (List) aLambdaS38S0310000_11.l2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C479950IlC.LIZ(((C479920Il9) it.next()).LIZ));
        }
        ((DebugSettingHelper.RequestMultiLatestVersionCallback) aLambdaS38S0310000_11.l0).onSuccess(arrayList);
        if (aLambdaS38S0310000_11.z3) {
            DebugSettingHelper.showResult((Context) aLambdaS38S0310000_11.l1, 0, DebugSettingHelper.ErrorReason.NONE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0310000_11(Button button, boolean z, MoreMenuV2Dialog moreMenuV2Dialog, FollowAwemeModel followAwemeModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = button;
        this.z3 = z;
        this.l2 = moreMenuV2Dialog;
        this.l0 = followAwemeModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0310000_11(Button button, boolean z, MoreMenuV1Dialog moreMenuV1Dialog, FollowAwemeModel followAwemeModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = button;
        this.z3 = z;
        this.l2 = moreMenuV1Dialog;
        this.l0 = followAwemeModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS38S0310000_11(List list, List<C479920Il9> list2, DebugSettingHelper.RequestMultiLatestVersionCallback requestMultiLatestVersionCallback, boolean z, Context context) {
        super(0);
        this.$t = context;
        this.l2 = list;
        this.l0 = list2;
        this.z3 = requestMultiLatestVersionCallback;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS38S0310000_11(DebugSettingHelper.RequestMultiLatestVersionCallback requestMultiLatestVersionCallback, DebugSettingHelper.RequestMultiLatestVersionCallback requestMultiLatestVersionCallback2, List<C479980IlF> list, boolean z, Context context) {
        super(0);
        this.$t = context;
        this.l0 = requestMultiLatestVersionCallback;
        this.l2 = requestMultiLatestVersionCallback2;
        this.z3 = list;
        this.l1 = z;
    }
}
