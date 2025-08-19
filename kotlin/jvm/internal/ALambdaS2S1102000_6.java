package kotlin.jvm.internal;

import X.C0CIJ;
import X.C1621630sBy;
import X.C1762306oU;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.livesdk.floatwindow.LiveFloatView;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS2S1102000_6 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1102000_6 aLambdaS2S1102000_6, Object obj) {
        C1762306oU c1762306oU;
        LiveFloatView floatView;
        Long l = (Long) obj;
        LiveFloatWindow liveFloatWindowLJI = ((LinkmicApplyFloatWindowManager) aLambdaS2S1102000_6.l1).LJI();
        View contentView = null;
        if (liveFloatWindowLJI != null && (floatView = liveFloatWindowLJI.getFloatView()) != null) {
            contentView = floatView.getContentView();
        }
        if ((contentView instanceof C1762306oU) && (c1762306oU = (C1762306oU) contentView) != null) {
            long j = aLambdaS2S1102000_6.i2;
            Intrinsics.checkNotNull(l);
            c1762306oU.LIZ((int) (j - l.longValue()), aLambdaS2S1102000_6.i3, aLambdaS2S1102000_6.s0);
        }
        if (((int) l.longValue()) == aLambdaS2S1102000_6.i2) {
            IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default((LinkmicApplyFloatWindowManager) aLambdaS2S1102000_6.l1, 0L, null, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1102000_6 aLambdaS2S1102000_6, Object obj) {
        C0CIJ c0cij;
        LiveFloatView floatView;
        Long l = (Long) obj;
        LiveFloatWindow liveFloatWindowLLF = ((LinkmicOnlineFloatWindowManager) aLambdaS2S1102000_6.l1).LLF();
        View contentView = null;
        if (liveFloatWindowLLF != null && (floatView = liveFloatWindowLLF.getFloatView()) != null) {
            contentView = floatView.getContentView();
        }
        if ((contentView instanceof C0CIJ) && (c0cij = (C0CIJ) contentView) != null) {
            long j = aLambdaS2S1102000_6.i2;
            Intrinsics.checkNotNull(l);
            int iLongValue = (int) (j - l.longValue());
            String tips = aLambdaS2S1102000_6.s0;
            int i = aLambdaS2S1102000_6.i3;
            Intrinsics.checkNotNullParameter(tips, "tips");
            if (iLongValue == 5) {
                c0cij.a.LIZIZ();
                ViewGroup viewGroup = c0cij.e;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                RecyclerView recyclerView = c0cij.d;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
                TextView textView = c0cij.f1441m;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ViewGroup viewGroup2 = c0cij.h;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
            }
            TextView textView2 = c0cij.f;
            if (textView2 != null) {
                textView2.setText(tips);
            }
            TextView textView3 = c0cij.f;
            if (textView3 != null) {
                textView3.setTextSize(i);
            }
            TextView textView4 = c0cij.g;
            if (textView4 != null) {
                textView4.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119b1b, Integer.valueOf(iLongValue)));
            }
        }
        if (((int) l.longValue()) == aLambdaS2S1102000_6.i2) {
            ((LinkmicOnlineFloatWindowManager) aLambdaS2S1102000_6.l1).LLJZIJLIL("small_window_close");
            ((LinkmicOnlineFloatWindowManager) aLambdaS2S1102000_6.l1).LLLLJI();
            IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default((LinkmicOnlineFloatWindowManager) aLambdaS2S1102000_6.l1, 0L, null, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1102000_6(LinkmicApplyFloatWindowManager linkmicApplyFloatWindowManager, int i, String str, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = linkmicApplyFloatWindowManager;
        this.i2 = i;
        this.s0 = str;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1102000_6(LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManager, int i, String str, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = linkmicOnlineFloatWindowManager;
        this.i2 = i;
        this.s0 = str;
        this.i3 = i2;
    }
}
