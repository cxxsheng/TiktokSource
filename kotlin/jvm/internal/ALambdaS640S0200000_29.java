package kotlin.jvm.internal;

import X.C1369810ldo;
import X.C1384090m0q;
import X.C1393120mFP;
import X.C1394050mGu;
import X.C1402430mUQ;
import X.C963790b4w;
import X.C968603jl;
import X.InterfaceC1393130mFQ;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes24.dex */
public class ALambdaS640S0200000_29 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS640S0200000_29(InternalBeautyListView internalBeautyListView, C1369810ldo c1369810ldo, int i) {
        super(3);
        this.$t = i;
        this.l1 = internalBeautyListView;
        this.l0 = c1369810ldo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS640S0200000_29(C1384090m0q c1384090m0q, C1402430mUQ c1402430mUQ, int i) {
        super(3);
        this.$t = i;
        this.l1 = c1384090m0q;
        this.l0 = c1402430mUQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS640S0200000_29 aLambdaS640S0200000_29, Object obj, Object obj2, Object obj3) {
        String aid;
        Aweme aweme;
        List list = (List) obj;
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        C1384090m0q c1384090m0q = (C1384090m0q) aLambdaS640S0200000_29.l1;
        C1402430mUQ c1402430mUQ = (C1402430mUQ) aLambdaS640S0200000_29.l0;
        C968603jl c968603jl = c1384090m0q.a.LIZJ;
        if (c968603jl != null) {
            if (c1402430mUQ != null && (aweme = c1402430mUQ.LIZ) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c968603jl.f.setValue(new C963790b4w(aid, zBooleanValue, jLongValue, list));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS640S0200000_29 aLambdaS640S0200000_29, Object obj, Object obj2, Object obj3) {
        InterfaceC1393130mFQ interfaceC1393130mFQ;
        String categoryId = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String enableBy = (String) obj3;
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(enableBy, "enableBy");
        C1393120mFP c1393120mFP = ((InternalBeautyListView) aLambdaS640S0200000_29.l1).LIZLLL;
        c1393120mFP.getClass();
        c1393120mFP.LIZ.LIZJ(categoryId, zBooleanValue);
        if (!zBooleanValue) {
            Iterator<ComposerBeauty> it = ((C1369810ldo) aLambdaS640S0200000_29.l0).d.iterator();
            while (it.hasNext()) {
                it.next().setSelected(false);
            }
            ((InternalBeautyListView) aLambdaS640S0200000_29.l1).LIZLLL.LIZLLL(false);
            Function2<Context, String, Unit> beautyDmtToast = BeautyContext.INSTANCE.getBeautyDmtToast();
            if (beautyDmtToast != null) {
                Context context = ((InternalBeautyListView) aLambdaS640S0200000_29.l1).LIZ;
                String string = context.getString(R.string.__res_0x7f110d03);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                beautyDmtToast.invoke(context, string);
            }
        }
        ((InternalBeautyListView) aLambdaS640S0200000_29.l1).LIZLLL.LIZJ();
        BeautyLog beautyLog = BeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSwitchStatus categoryId = ");
        sb.append(categoryId);
        sb.append(",value = ");
        sb.append(zBooleanValue);
        String strRelease = StringBuilderCache.release(sb);
        beautyLog.getClass();
        BeautyLog.LIZIZ(strRelease);
        ((InternalBeautyListView) aLambdaS640S0200000_29.l1).LJJIFFI(categoryId, zBooleanValue);
        C1393120mFP c1393120mFP2 = ((InternalBeautyListView) aLambdaS640S0200000_29.l1).LIZLLL;
        c1393120mFP2.getClass();
        C1394050mGu c1394050mGu = c1393120mFP2.LIZLLL;
        if (c1394050mGu != null && (interfaceC1393130mFQ = c1394050mGu.LIZ) != null) {
            interfaceC1393130mFQ.LJII(enableBy, zBooleanValue);
        }
        return Unit.INSTANCE;
    }
}
