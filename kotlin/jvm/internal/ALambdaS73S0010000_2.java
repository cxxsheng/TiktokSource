package kotlin.jvm.internal;

import X.C1AGN;
import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes23.dex */
public class ALambdaS73S0010000_2 extends Lambda implements Function2 {
    public final int $t;
    public boolean z0;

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
    public ALambdaS73S0010000_2(boolean z, int i) {
        super(2);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S0010000_2 aLambdaS73S0010000_2, Object obj, Object obj2) {
        C1AGN error = (C1AGN) obj;
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(error, "$this$error");
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) view;
        Integer numValueOf = Integer.valueOf(R.color.__res_0x7f060dc6);
        boolean z = aLambdaS73S0010000_2.z0;
        Integer numValueOf2 = Integer.valueOf(R.color.__res_0x7f060dd3);
        if (z) {
            numValueOf = numValueOf2;
        }
        ViewUtilsKt.LJI(numValueOf.intValue(), textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, error, 214));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS73S0010000_2 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            java.lang.Number r5 = (java.lang.Number) r5
            int r1 = r5.intValue()
            java.util.List r6 = (java.util.List) r6
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.size()
            r5 = 0
            if (r1 == r0) goto L38
            boolean r0 = r4.z0
            if (r0 != 0) goto L38
            int r0 = r6.size()     // Catch: java.lang.Exception -> L28
            if (r0 <= r1) goto L34
            java.lang.Object r0 = r6.get(r1)     // Catch: java.lang.Exception -> L28
            boolean r0 = r0 instanceof X.C1AY4     // Catch: java.lang.Exception -> L28
            if (r0 != 0) goto L34
            r0 = 1
            goto L35
        L28:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fun.red.vh.RedPacketSpringDetailUserViewHolder$Companion$getRegister$matcher$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L34:
            r0 = 0
        L35:
            if (r0 == 0) goto L38
            r5 = 1
        L38:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS73S0010000_2.invoke$1(kotlin.jvm.internal.ALambdaS73S0010000_2, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
