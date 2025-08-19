package com.ss.android.ugc.aweme.newdetail.component.feed;

import X.AbstractC1910230zhS;
import X.C0MF9;
import X.InterfaceC1917140zsb;
import android.graphics.Rect;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS450S0000000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiFeedScrollManager {
    public final DitoFragment LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public final Rect LJ = new Rect(0, 0, 0, 0);
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(566));
    public InterfaceC1917140zsb LJI;

    public final int[] LJ() {
        return (int[]) this.LJFF.getValue();
    }

    public static void LJII(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        LIZLLL(recyclerView, AFLambdaS450S0000000_37.get$arr$(103));
    }

    public final void LIZIZ(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        LIZLLL(recyclerView, new ALambdaS974S0100000_37(this, 35));
    }

    public PoiFeedScrollManager(DitoFragment ditoFragment) {
        this.LIZ = ditoFragment;
    }

    public static boolean LJIIJ(Rect rect) {
        if (rect.right > rect.left) {
            int i = rect.bottom;
            int i2 = rect.top;
            if (i > i2 && i2 < UIUtils.getScreenHeight(ApplicationUtil.INSTANCE.getApplication())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIIIZZ(RecyclerView recyclerView) {
        InterfaceC1917140zsb interfaceC1917140zsbLJFF;
        if (recyclerView == null) {
            return;
        }
        LIZLLL(recyclerView, AFLambdaS450S0000000_37.get$arr$(102));
        LIZIZ(recyclerView);
        if (this.LIZJ != 2 && (interfaceC1917140zsbLJFF = LJFF(recyclerView)) != null) {
            interfaceC1917140zsbLJFF.LJJII(this.LIZJ);
        }
    }

    public final float LJI(Rect rect) {
        if (!LJIIJ(rect)) {
            return 0.0f;
        }
        int i = rect.right;
        int i2 = rect.left;
        int i3 = (i - i2) * (rect.bottom - rect.top);
        int iMax = Math.max(i2, this.LJ.left);
        int iMax2 = Math.max(rect.top, this.LJ.top);
        int iMin = Math.min(rect.right, this.LJ.right);
        int iMin2 = Math.min(rect.bottom, this.LJ.bottom);
        float f = (iMin - iMax) * (iMin2 - iMax2);
        if (iMax >= iMin || iMax2 >= iMin2) {
            return 0.0f;
        }
        return f / i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(RecyclerView recyclerView) {
        int iOptInt;
        DitoDataCenter ditoDataCenterOV;
        JSONObject jSONObject;
        if (recyclerView == null || this.LIZJ == 2) {
            return;
        }
        this.LJ.set(0, 0, 0, 0);
        DitoFragment ditoFragment = this.LIZ;
        if (ditoFragment != null && (ditoDataCenterOV = ditoFragment.OV()) != null && (jSONObject = (JSONObject) ditoDataCenterOV.LJJJJZ(1, "poi_detail_header_view").getValue()) != null) {
            iOptInt = jSONObject.optInt("view_height");
        } else {
            iOptInt = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, LJ());
        this.LJ.left = LJ()[0];
        Rect rect = this.LJ;
        if (LJ()[1] >= iOptInt) {
            iOptInt = LJ()[1];
        }
        rect.top = iOptInt;
        this.LJ.right = LJ()[0] + recyclerView.getWidth();
        this.LJ.bottom = Math.min(LJ()[1] + recyclerView.getHeight(), ScreenUtils.getScreenHeight(recyclerView.getContext()));
        InterfaceC1917140zsb interfaceC1917140zsbLJFF = LJFF(recyclerView);
        if (interfaceC1917140zsbLJFF != null) {
            interfaceC1917140zsbLJFF.LJJIII(this.LIZJ);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0203, code lost:
    
        r8 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x022c A[PHI: r8 r11
      0x022c: PHI (r8v2 int) = (r8v4 int), (r8v3 int), (r8v5 int), (r8v6 int), (r8v9 int) binds: [B:124:0x022b, B:95:0x01c4, B:119:0x0218, B:113:0x0203, B:87:0x01ac] A[DONT_GENERATE, DONT_INLINE]
      0x022c: PHI (r11v2 boolean) = (r11v3 boolean), (r11v3 boolean), (r11v3 boolean), (r11v3 boolean), (r11v6 boolean) binds: [B:124:0x022b, B:95:0x01c4, B:119:0x0218, B:113:0x0203, B:87:0x01ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:237:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1917140zsb LJFF(androidx.recyclerview.widget.RecyclerView r21) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.PoiFeedScrollManager.LJFF(androidx.recyclerview.widget.RecyclerView):X.0zsb");
    }

    public static boolean LJIIIZ(int i, InterfaceC1917140zsb interfaceC1917140zsb) {
        if (interfaceC1917140zsb == null || interfaceC1917140zsb.getStatus() == i) {
            return false;
        }
        interfaceC1917140zsb.setStatus(i);
        return true;
    }

    public static void LIZLLL(RecyclerView recyclerView, Function2 function2) {
        int iIntValue;
        int iIntValue2;
        if (recyclerView == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        Pair<Integer, Integer> pairLIZIZ = C0MF9.LIZIZ(recyclerView);
        Integer num = pairLIZIZ.first;
        Integer num2 = pairLIZIZ.second;
        if (num == null || num2 == null || (iIntValue = num.intValue()) > (iIntValue2 = num2.intValue())) {
            return;
        }
        while (true) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIntValue);
            if (viewHolderFindViewHolderForAdapterPosition instanceof AbstractC1910230zhS) {
                BaseDitoView baseDitoView = ((AbstractC1910230zhS) viewHolderFindViewHolderForAdapterPosition).b;
                if (baseDitoView instanceof InterfaceC1917140zsb) {
                    function2.invoke(Integer.valueOf(iIntValue), baseDitoView);
                }
            }
            if (iIntValue != iIntValue2) {
                iIntValue++;
            } else {
                return;
            }
        }
    }

    public final int LIZ(Rect rect, Rect rect2) {
        float f;
        boolean z = !LJIIJ(rect);
        boolean z2 = !LJIIJ(rect2);
        if (!z) {
            if (z2) {
                return -1;
            }
        } else if (z) {
            if (!z2) {
                return 1;
            }
            return 0;
        }
        float f2 = this.LJ.top + ((r0.bottom - r1) / 3.0f);
        int i = rect.top;
        int i2 = rect.bottom;
        float f3 = i;
        float f4 = 0.0f;
        if (f3 <= f2 && i2 >= f2) {
            f = 0.0f;
        } else if (f3 > f2) {
            f = f3 - f2;
        } else {
            f = f2 - i2;
        }
        int i3 = rect2.top;
        int i4 = rect2.bottom;
        float f5 = i3;
        if (f5 > f2 || i4 < f2) {
            if (f5 > f2) {
                f4 = f5 - f2;
            } else {
                f4 = f2 - i4;
            }
        }
        if (f < f4) {
            return -1;
        }
        if (f != f4) {
            return 1;
        }
        return 0;
    }
}
