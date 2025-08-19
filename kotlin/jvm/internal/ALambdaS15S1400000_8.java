package kotlin.jvm.internal;

import X.C0FMT;
import X.C1745020vOz;
import X.C1838840xqJ;
import X.InterfaceC385310Eww;
import android.content.Context;
import android.view.WindowManager;
import androidx.compose.ui.platform.WrappedComposition;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupLayout;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.RecommendGroupInviteViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public class ALambdaS15S1400000_8 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S1400000_8 aLambdaS15S1400000_8, Object obj) {
        PopupLayout popupLayout = (PopupLayout) aLambdaS15S1400000_8.l3;
        WindowManager windowManager = popupLayout.n;
        WindowManager.LayoutParams layoutParams = popupLayout.o;
        WindowViewHook.onWindowViewAdded(new Object[]{popupLayout, layoutParams});
        windowManager.addView(popupLayout, layoutParams);
        ((PopupLayout) aLambdaS15S1400000_8.l3).LJII((Function0) aLambdaS15S1400000_8.l2, (C0FMT) aLambdaS15S1400000_8.l4, aLambdaS15S1400000_8.s0, (LayoutDirection) aLambdaS15S1400000_8.l1);
        final PopupLayout popupLayout2 = (PopupLayout) aLambdaS15S1400000_8.l3;
        return new InterfaceC385310Eww() { // from class: X.0FMO
            @Override // X.InterfaceC385310Eww
            public final void dispose() {
                PopupLayout popupLayout3 = popupLayout2;
                WrappedComposition wrappedComposition = popupLayout3.c;
                if (wrappedComposition != null) {
                    wrappedComposition.dispose();
                }
                popupLayout3.c = null;
                popupLayout3.requestLayout();
                PopupLayout popupLayout4 = popupLayout2;
                popupLayout4.getClass();
                ViewTreeLifecycleOwner.LIZ(popupLayout4, null);
                popupLayout4.n.removeViewImmediate(popupLayout4);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S1400000_8 aLambdaS15S1400000_8, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ArrayList arrayList = new ArrayList();
            List list = (List) aLambdaS15S1400000_8.l2;
            List list2 = (List) aLambdaS15S1400000_8.l3;
            arrayList.addAll(list);
            arrayList.addAll(list2);
            ((RecommendGroupInviteViewModel) aLambdaS15S1400000_8.l4).hl1(arrayList.size(), 0);
            String str = aLambdaS15S1400000_8.s0;
            if (str != null && str.length() != 0 && !arrayList.isEmpty()) {
                C1838840xqJ.LIZIZ.join().LJIIIZ(aLambdaS15S1400000_8.s0, arrayList, false, 0, null, null);
                C1745020vOz.LJII((Context) aLambdaS15S1400000_8.l1, R.string.__res_0x7f114343, 0, 12);
                ((RecommendGroupInviteViewModel) aLambdaS15S1400000_8.l4).el1();
            }
        } else {
            ((RecommendGroupInviteViewModel) aLambdaS15S1400000_8.l4).fl1(R.string.__res_0x7f114341, ((List) aLambdaS15S1400000_8.l2).size(), (Context) aLambdaS15S1400000_8.l1, (List) aLambdaS15S1400000_8.l3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S1400000_8(RecommendGroupInviteViewModel recommendGroupInviteViewModel, RecommendGroupInviteViewModel recommendGroupInviteViewModel2, String str, Context context, List<String> list, List<String> list2) {
        super(1);
        this.$t = list2;
        this.l4 = recommendGroupInviteViewModel;
        this.s0 = recommendGroupInviteViewModel2;
        this.l1 = str;
        this.l2 = context;
        this.l3 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S1400000_8(PopupLayout popupLayout, PopupLayout popupLayout2, Function0<Unit> function0, C0FMT c0fmt, String str, LayoutDirection layoutDirection) {
        super(1);
        this.$t = layoutDirection;
        this.l3 = popupLayout;
        this.l2 = popupLayout2;
        this.l4 = function0;
        this.s0 = c0fmt;
        this.l1 = str;
    }
}
