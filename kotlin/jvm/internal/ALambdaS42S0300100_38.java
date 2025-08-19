package kotlin.jvm.internal;

import X.AbstractC192398108r;
import X.AbstractC19245310Au;
import X.C0WIM;
import X.C0WIN;
import X.C0WIO;
import X.C0WIP;
import X.C109X;
import X.C10CG;
import X.C192402108v;
import X.C19244810Ap;
import X.C427090Gi8;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.ActionHandler;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes33.dex */
public class ALambdaS42S0300100_38 extends Lambda implements Function2 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S0300100_38 aLambdaS42S0300100_38, Object obj, Object obj2) throws Resources.NotFoundException {
        CharSequence text;
        C427090Gi8 c427090Gi8;
        Long lLIZ;
        AbstractC192398108r abstractC192398108r;
        Object objLIZJ;
        C427090Gi8 c427090Gi82;
        Long lLIZ2;
        C19244810Ap c19244810Ap;
        int iIntValue = ((Number) obj).intValue();
        ArrayList arrayList = (ArrayList) obj2;
        RecyclerView recyclerView = (RecyclerView) aLambdaS42S0300100_38.l0;
        if (recyclerView != null) {
            Iterator<View> it = new C0WIN(recyclerView).iterator();
            while (true) {
                C0WIM c0wim = (C0WIM) it;
                if (!c0wim.hasNext()) {
                    break;
                }
                View view = (View) c0wim.next();
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
                if (childViewHolder instanceof AbstractC19245310Au) {
                    abstractC192398108r = (AbstractC192398108r) childViewHolder;
                    if (abstractC192398108r != null && (c19244810Ap = (C19244810Ap) abstractC192398108r.a) != null) {
                        objLIZJ = c19244810Ap.LIZJ();
                    }
                    if (!(objLIZJ instanceof C427090Gi8) && (c427090Gi82 = (C427090Gi8) objLIZJ) != null && (lLIZ2 = c427090Gi82.LIZ()) != null) {
                        long jLongValue = lLIZ2.longValue();
                        if (arrayList != null && arrayList.contains(Long.valueOf(jLongValue))) {
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC192398108r.itemView, R.id.su2)).setText(view.getContext().getResources().getText(R.string.__res_0x7f110677));
                        }
                    }
                } else {
                    abstractC192398108r = null;
                }
                objLIZJ = null;
                if (!(objLIZJ instanceof C427090Gi8)) {
                }
            }
        }
        ArrayList arrayList2 = (ArrayList) aLambdaS42S0300100_38.l1;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object objLIZJ2 = ((C19244810Ap) it2.next()).LIZJ();
                if ((objLIZJ2 instanceof C427090Gi8) && (c427090Gi8 = (C427090Gi8) objLIZJ2) != null && (lLIZ = c427090Gi8.LIZ()) != null) {
                    long jLongValue2 = lLIZ.longValue();
                    if (arrayList != null && arrayList.contains(Long.valueOf(jLongValue2))) {
                        c427090Gi8.LJFF(Boolean.TRUE);
                    }
                }
            }
        }
        ((ActionHandler) aLambdaS42S0300100_38.l2).LIZIZ();
        RecyclerView recyclerView2 = (RecyclerView) aLambdaS42S0300100_38.l0;
        if (recyclerView2 != null) {
            long j = aLambdaS42S0300100_38.j3;
            int i = -2;
            if (iIntValue != -2) {
                i = -1;
                if (iIntValue != -1) {
                    if (iIntValue != 0) {
                        text = recyclerView2.getResources().getText(R.string.__res_0x7f1162d0);
                        i = -3;
                    } else {
                        text = recyclerView2.getResources().getText(R.string.__res_0x7f1162d2);
                        i = 0;
                    }
                } else {
                    text = recyclerView2.getResources().getText(R.string.__res_0x7f1162d1);
                }
            } else {
                text = recyclerView2.getResources().getText(R.string.__res_0x7f1162cf);
            }
            Intrinsics.checkNotNull(text);
            DuxToast.showText(recyclerView2.getContext(), text);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appointment all new year show finish, status: ");
            sb.append(iIntValue);
            C109X.LIZLLL("ActionHandler", StringBuilderCache.release(sb));
            C192402108v.LIZIZ(i, SystemClock.elapsedRealtime() - j, "all", false);
            C192402108v.LIZLLL(text.toString());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S0300100_38 aLambdaS42S0300100_38, Object obj, Object obj2) throws Resources.NotFoundException {
        CharSequence text;
        C10CG c10cg;
        String strLIZIZ;
        AbstractC192398108r abstractC192398108r;
        Object objLIZJ;
        C10CG c10cg2;
        C19244810Ap c19244810Ap;
        int iIntValue = ((Number) obj).intValue();
        ArrayList arrayList = (ArrayList) obj2;
        RecyclerView recyclerView = (RecyclerView) aLambdaS42S0300100_38.l0;
        if (recyclerView != null) {
            Iterator<View> it = new C0WIP(recyclerView).iterator();
            while (true) {
                C0WIO c0wio = (C0WIO) it;
                if (!c0wio.hasNext()) {
                    break;
                }
                View view = (View) c0wio.next();
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
                if (childViewHolder instanceof AbstractC19245310Au) {
                    abstractC192398108r = (AbstractC192398108r) childViewHolder;
                    if (abstractC192398108r != null && (c19244810Ap = (C19244810Ap) abstractC192398108r.a) != null) {
                        objLIZJ = c19244810Ap.LIZJ();
                    }
                    if (!(objLIZJ instanceof C10CG) && (c10cg2 = (C10CG) objLIZJ) != null && arrayList != null && CollectionsKt___CollectionsKt.contains(arrayList, c10cg2.LIZIZ())) {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC192398108r.itemView, R.id.su2)).setText(view.getContext().getResources().getText(R.string.__res_0x7f110677));
                    }
                } else {
                    abstractC192398108r = null;
                }
                objLIZJ = null;
                if (!(objLIZJ instanceof C10CG)) {
                }
            }
        }
        ArrayList arrayList2 = (ArrayList) aLambdaS42S0300100_38.l1;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object objLIZJ2 = ((C19244810Ap) it2.next()).LIZJ();
                if ((objLIZJ2 instanceof C10CG) && (c10cg = (C10CG) objLIZJ2) != null && (strLIZIZ = c10cg.LIZIZ()) != null && arrayList != null && arrayList.contains(strLIZIZ)) {
                    c10cg.LJIJI(1);
                }
            }
        }
        ((ActionHandler) aLambdaS42S0300100_38.l2).LIZIZ();
        RecyclerView recyclerView2 = (RecyclerView) aLambdaS42S0300100_38.l0;
        if (recyclerView2 != null) {
            long j = aLambdaS42S0300100_38.j3;
            int i = -1;
            int i2 = -2;
            if (iIntValue != -2) {
                if (iIntValue != -1) {
                    if (iIntValue != 0) {
                        text = recyclerView2.getResources().getText(R.string.__res_0x7f1162d0);
                        i2 = -3;
                    } else {
                        text = recyclerView2.getResources().getText(R.string.__res_0x7f1162d2);
                        i = 0;
                    }
                } else {
                    text = recyclerView2.getResources().getText(R.string.__res_0x7f1162cf);
                }
                i = i2;
            } else {
                text = recyclerView2.getResources().getText(R.string.__res_0x7f1162d1);
            }
            Intrinsics.checkNotNull(text);
            DuxToast.showText(recyclerView2.getContext(), text);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appointment all limited free finish, status: ");
            sb.append(iIntValue);
            C109X.LIZLLL("ActionHandler", StringBuilderCache.release(sb));
            C192402108v.LIZ(i, SystemClock.elapsedRealtime() - j, "all", false);
            C192402108v.LIZLLL(text.toString());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS42S0300100_38) (LINE:84017152) kotlin.jvm.internal.ALambdaS42S0300100_38.$t int, block:B:2:0x0000 */
    public ALambdaS42S0300100_38(RecyclerView recyclerView, RecyclerView recyclerView2, ArrayList<C19244810Ap> arrayList, ActionHandler actionHandler, long j) {
        int i;
        super(2);
        this.$t = i;
        this.l0 = recyclerView;
        this.l1 = recyclerView2;
        this.l2 = arrayList;
        this.j3 = actionHandler;
    }
}
