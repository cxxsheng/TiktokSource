package com.ss.android.ugc.aweme.comment.util;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommentAnimManager {
    public boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final List<View> LIZLLL;
    public int LJ;
    public final Lazy LJFF;

    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((ArrayList) this.LIZLLL).add(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CommentAnimManager(android.content.Context r4) {
        /*
            r3 = this;
            r3.<init>()
            if (r4 != 0) goto Lb
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r4 = r0.getApplicationContext()
        Lb:
            com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel r2 = X.C1041280d5v.LIZ()
            r1 = 1
            if (r2 == 0) goto L49
            boolean r0 = r2.al1()
            if (r0 != r1) goto L3f
            r0 = 2131099712(0x7f060040, float:1.7811785E38)
        L1b:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r4, r0)
            r3.LIZIZ = r0
            r0 = 2131100006(0x7f060166, float:1.7812381E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r4, r0)
            r3.LIZJ = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.LIZLLL = r0
            kotlin.jvm.internal.ALambdaS835S0100000_4 r1 = new kotlin.jvm.internal.ALambdaS835S0100000_4
            r0 = 161(0xa1, float:2.26E-43)
            r1.<init>(r3, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r3.LJFF = r0
            return
        L3f:
            boolean r0 = r2.Zk1()
            if (r0 != r1) goto L49
            r0 = 2131099793(0x7f060091, float:1.781195E38)
            goto L1b
        L49:
            r0 = 2131099708(0x7f06003c, float:1.7811777E38)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.util.CommentAnimManager.<init>(android.content.Context):void");
    }
}
