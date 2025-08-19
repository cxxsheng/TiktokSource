package com.ss.android.ugc.aweme.profile.panda.bubble;

import X.C10TZ;
import com.bytedance.dux.popover.DuxPopover;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PrivateMixListBubbleManager {
    public final C10TZ LIZ;
    public DuxPopover LIZIZ;
    public boolean LIZJ;

    public PrivateMixListBubbleManager(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        if (r3.getBoolean(com.bytedance.memoryx.StringBuilderCache.release(r1), false) == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r13, final boolean r14) {
        /*
            r12 = this;
            X.10TZ r0 = r12.LIZ
            androidx.fragment.app.FragmentActivity r4 = r0.LJFF()
            if (r4 != 0) goto L9
            return
        L9:
            r2 = 1
            if (r14 != 0) goto L39
            boolean r0 = com.ss.android.ugc.aweme.social.utils.PrivateTabManager.LIZLLL()
            r5 = 0
            if (r0 == 0) goto La3
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.social.utils.PrivateTabManager.LJFF
            java.lang.Object r3 = r0.getValue()
            com.bytedance.keva.Keva r3 = (com.bytedance.keva.Keva) r3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "private_pop_guide_show_"
            r1.append(r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r3.getBoolean(r0, r5)
            if (r0 != 0) goto La3
        L39:
            com.bytedance.dux.popover.DuxPopover$Builder r3 = new com.bytedance.dux.popover.DuxPopover$Builder
            r3.<init>(r4)
            java.lang.String r0 = "私密作品移动到这里了"
            r3.setBubbleText(r0)
            r0 = -449234108(0xffffffffe5393b44, float:-5.467069E22)
            r3.setBgColor(r0)
            r0 = 1094713344(0x41400000, float:12.0)
            r3.setTextSize(r0)
            r0 = 2131099796(0x7f060094, float:1.7811955E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r4, r0)
            r3.LJIJ = r0
            r0 = 3000(0xbb8, double:1.482E-320)
            r3.setAutoDismissDelayMillis(r0)
            X.10Ms r0 = new X.10Ms
            r0.<init>()
            r3.getClass()
            r3.LJIJJLI = r0
            X.10Mt r0 = new X.10Mt
            r0.<init>()
            r3.setOnDismissListener(r0)
            com.bytedance.dux.popover.DuxPopover r4 = r3.build()
            r12.LIZIZ = r4
            if (r4 == 0) goto La2
            com.bytedance.dux.popover.PopoverHelper r3 = com.bytedance.dux.popover.PopoverHelper.LIZ
            r6 = 80
            r7 = 0
            r0 = 60
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r8 = android.util.TypedValue.applyDimension(r2, r1, r0)
            r0 = 4
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r10 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r5 = r13
            r9 = r7
            r11 = r7
            r3.showPopoverSmartly(r4, r5, r6, r7, r8, r9, r10, r11)
        La2:
            return
        La3:
            boolean r0 = com.ss.android.ugc.aweme.social.utils.PrivateTabManager.LIZLLL()
            if (r0 == 0) goto La2
            boolean r0 = r12.LIZJ
            if (r0 != 0) goto La2
            r12.LIZJ = r2
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.Set<java.lang.Integer>> r0 = com.ss.android.ugc.aweme.profile.tab.ProfileTabDismissManager.LIZ
            long r2 = java.lang.System.currentTimeMillis()
            kotlin.jvm.internal.ALambdaS922S0100000_38 r1 = new kotlin.jvm.internal.ALambdaS922S0100000_38
            r0 = 709(0x2c5, float:9.94E-43)
            r1.<init>(r12, r0)
            r0 = 10
            com.ss.android.ugc.aweme.profile.tab.ProfileTabDismissManager.LJIIIZ(r1, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.bubble.PrivateMixListBubbleManager.LIZ(android.view.View, boolean):void");
    }
}
