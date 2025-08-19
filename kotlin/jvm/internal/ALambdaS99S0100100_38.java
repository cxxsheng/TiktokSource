package kotlin.jvm.internal;

import X.AbstractC192398108r;
import X.AbstractC19245310Au;
import X.C0WIQ;
import X.C0WIR;
import X.C0WIS;
import X.C0WIT;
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
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.appointment.PadChannelAppointmentSection;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes33.dex */
public class ALambdaS99S0100100_38 extends Lambda implements Function2 {
    public final int $t;
    public long j1;
    public Object l0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0100100_38(PadChannelAppointmentSection padChannelAppointmentSection, long j, int i) {
        super(2);
        this.$t = i;
        this.l0 = padChannelAppointmentSection;
        this.j1 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS99S0100100_38 aLambdaS99S0100100_38, Object obj, Object obj2) throws Resources.NotFoundException {
        CharSequence text;
        C427090Gi8 c427090Gi8;
        Long lLIZ;
        RecyclerView.ViewHolder childViewHolder;
        AbstractC192398108r abstractC192398108r;
        Object objLIZJ;
        C427090Gi8 c427090Gi82;
        Long lLIZ2;
        C19244810Ap c19244810Ap;
        int iIntValue = ((Number) obj).intValue();
        ArrayList arrayList = (ArrayList) obj2;
        PadChannelAppointmentSection padChannelAppointmentSection = (PadChannelAppointmentSection) aLambdaS99S0100100_38.l0;
        RecyclerView recyclerView = padChannelAppointmentSection.C;
        if (recyclerView != null) {
            Iterator<View> it = new C0WIR(recyclerView).iterator();
            while (true) {
                C0WIQ c0wiq = (C0WIQ) it;
                if (!c0wiq.hasNext()) {
                    break;
                }
                View view = (View) c0wiq.next();
                RecyclerView recyclerView2 = padChannelAppointmentSection.C;
                if (recyclerView2 != null) {
                    childViewHolder = recyclerView2.getChildViewHolder(view);
                } else {
                    childViewHolder = null;
                }
                if (childViewHolder instanceof AbstractC19245310Au) {
                    abstractC192398108r = (AbstractC192398108r) childViewHolder;
                    if (abstractC192398108r != null && (c19244810Ap = (C19244810Ap) abstractC192398108r.a) != null) {
                        objLIZJ = c19244810Ap.LIZJ();
                    }
                    if (!(objLIZJ instanceof C427090Gi8) && (c427090Gi82 = (C427090Gi8) objLIZJ) != null && (lLIZ2 = c427090Gi82.LIZ()) != null) {
                        long jLongValue = lLIZ2.longValue();
                        if (arrayList != null && arrayList.contains(Long.valueOf(jLongValue))) {
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC192398108r.itemView, R.id.su2)).setText(padChannelAppointmentSection.getResources().getText(R.string.__res_0x7f110677));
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
        ArrayList<C19244810Ap> mCardList = ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getMCardList();
        if (mCardList != null) {
            Iterator<C19244810Ap> it2 = mCardList.iterator();
            while (it2.hasNext()) {
                Object objLIZJ2 = it2.next().LIZJ();
                if ((objLIZJ2 instanceof C427090Gi8) && (c427090Gi8 = (C427090Gi8) objLIZJ2) != null && (lLIZ = c427090Gi8.LIZ()) != null) {
                    long jLongValue2 = lLIZ.longValue();
                    if (arrayList != null && arrayList.contains(Long.valueOf(jLongValue2))) {
                        c427090Gi8.LJFF(Boolean.TRUE);
                    }
                }
            }
        }
        ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).LJIILJJIL();
        int i = -2;
        if (iIntValue != -2) {
            i = -1;
            if (iIntValue != -1) {
                if (iIntValue != 0) {
                    text = ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getResources().getText(R.string.__res_0x7f1162d0);
                    i = -3;
                } else {
                    text = ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getResources().getText(R.string.__res_0x7f1162d2);
                    i = 0;
                }
            } else {
                text = ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getResources().getText(R.string.__res_0x7f1162d1);
            }
        } else {
            text = ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getResources().getText(R.string.__res_0x7f1162cf);
        }
        Intrinsics.checkNotNull(text);
        DuxToast.showText(((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getContext(), text);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appointment all new year show finish, status: ");
        sb.append(iIntValue);
        C109X.LIZLLL("PadChannelAppointmentSection", StringBuilderCache.release(sb));
        C192402108v.LIZIZ(i, SystemClock.elapsedRealtime() - aLambdaS99S0100100_38.j1, "all", false);
        C192402108v.LIZLLL(text.toString());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS99S0100100_38 aLambdaS99S0100100_38, Object obj, Object obj2) throws Resources.NotFoundException {
        CharSequence text;
        C10CG c10cg;
        String strLIZIZ;
        RecyclerView.ViewHolder childViewHolder;
        AbstractC192398108r abstractC192398108r;
        Object objLIZJ;
        C10CG c10cg2;
        C19244810Ap c19244810Ap;
        int iIntValue = ((Number) obj).intValue();
        ArrayList arrayList = (ArrayList) obj2;
        PadChannelAppointmentSection padChannelAppointmentSection = (PadChannelAppointmentSection) aLambdaS99S0100100_38.l0;
        RecyclerView recyclerView = padChannelAppointmentSection.C;
        if (recyclerView != null) {
            Iterator<View> it = new C0WIT(recyclerView).iterator();
            while (true) {
                C0WIS c0wis = (C0WIS) it;
                if (!c0wis.hasNext()) {
                    break;
                }
                View view = (View) c0wis.next();
                RecyclerView recyclerView2 = padChannelAppointmentSection.C;
                if (recyclerView2 != null) {
                    childViewHolder = recyclerView2.getChildViewHolder(view);
                } else {
                    childViewHolder = null;
                }
                if (childViewHolder instanceof AbstractC19245310Au) {
                    abstractC192398108r = (AbstractC192398108r) childViewHolder;
                    if (abstractC192398108r != null && (c19244810Ap = (C19244810Ap) abstractC192398108r.a) != null) {
                        objLIZJ = c19244810Ap.LIZJ();
                    }
                    if (!(objLIZJ instanceof C10CG) && (c10cg2 = (C10CG) objLIZJ) != null && arrayList != null && CollectionsKt___CollectionsKt.contains(arrayList, c10cg2.LIZIZ())) {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC192398108r.itemView, R.id.su2)).setText(padChannelAppointmentSection.getResources().getText(R.string.__res_0x7f110677));
                    }
                } else {
                    abstractC192398108r = null;
                }
                objLIZJ = null;
                if (!(objLIZJ instanceof C10CG)) {
                }
            }
        }
        ArrayList<C19244810Ap> mCardList = ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getMCardList();
        if (mCardList != null) {
            Iterator<C19244810Ap> it2 = mCardList.iterator();
            while (it2.hasNext()) {
                Object objLIZJ2 = it2.next().LIZJ();
                if ((objLIZJ2 instanceof C10CG) && (c10cg = (C10CG) objLIZJ2) != null && (strLIZIZ = c10cg.LIZIZ()) != null && arrayList != null && arrayList.contains(strLIZIZ)) {
                    c10cg.LJIJI(1);
                }
            }
        }
        ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).LJIILJJIL();
        int i = -1;
        int i2 = -2;
        if (iIntValue != -2) {
            if (iIntValue != -1) {
                if (iIntValue != 0) {
                    text = ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getResources().getText(R.string.__res_0x7f1162d0);
                    i2 = -3;
                } else {
                    text = ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getResources().getText(R.string.__res_0x7f1162d2);
                    i = 0;
                }
            } else {
                text = ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getResources().getText(R.string.__res_0x7f1162cf);
            }
            i = i2;
        } else {
            text = ((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getResources().getText(R.string.__res_0x7f1162d1);
        }
        Intrinsics.checkNotNull(text);
        DuxToast.showText(((PadChannelAppointmentSection) aLambdaS99S0100100_38.l0).getContext(), text);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appointment all limited free finish, status: ");
        sb.append(iIntValue);
        C109X.LIZLLL("PadChannelAppointmentSection", StringBuilderCache.release(sb));
        C192402108v.LIZ(i, SystemClock.elapsedRealtime() - aLambdaS99S0100100_38.j1, "all", false);
        C192402108v.LIZLLL(text.toString());
        return Unit.INSTANCE;
    }
}
