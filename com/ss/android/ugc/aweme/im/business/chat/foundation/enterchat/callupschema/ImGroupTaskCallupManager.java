package com.ss.android.ugc.aweme.im.business.chat.foundation.enterchat.callupschema;

import X.C1723450uqC;
import X.C1842380xw1;
import X.C557940Lnh;
import X.RunnableC1724040ur9;
import X.RunnableC1724050urA;
import android.app.Activity;
import android.net.Uri;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ImGroupTaskCallupManager {
    public final String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public Boolean LJI;
    public String LJII;
    public int LJIIIIZZ;
    public C557940Lnh LJIIIZ;
    public final RunnableC1724050urA LJIIJ;
    public final RunnableC1724040ur9 LJIIJJI;
    public final Lazy LJIIL;

    public final void LIZ() {
        String str;
        Long lValueOf;
        String string;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PANEL_ROUTE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupTaskCallUp, realOpenSchema, schema = ");
        sb.append(this.LJII);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null && (str = this.LJII) != null) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            String str2 = this.LIZIZ;
            if (str2 == null) {
                str2 = null;
            }
            builderBuildUpon.appendQueryParameter("task_type", str2);
            String str3 = this.LIZIZ;
            if (str3 != null) {
                lValueOf = Long.valueOf(IMExtKt.LJIJ(str3));
            } else {
                lValueOf = null;
            }
            builderBuildUpon.appendQueryParameter("chat_game_type", C1842380xw1.LIZ(lValueOf));
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ);
            builderBuildUpon.appendQueryParameter("cid", this.LIZ);
            if (conversationLJII != null) {
                string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
            } else {
                string = null;
            }
            builderBuildUpon.appendQueryParameter("c_short_id", string);
            builderBuildUpon.appendQueryParameter("enter_from", this.LIZLLL);
            builderBuildUpon.appendQueryParameter("enter_method", this.LJ);
            builderBuildUpon.appendQueryParameter("ext", this.LJFF);
            String string2 = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GroupTaskCallUp, realOpenSchema, schema = ");
            sb2.append(this.LJII);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            SmartRouter.buildRoute(topActivity, string2).open();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0urA] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ur9] */
    public ImGroupTaskCallupManager(String cid, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LIZ = cid;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = Boolean.TRUE;
        this.LJIIJ = new Runnable() { // from class: X.0urA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        };
        this.LJIIJJI = new Runnable() { // from class: X.0ur9
            public CallbackRunnable _d_p;

            /* JADX WARN: Code restructure failed: missing block: B:23:0x00d7, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r6, com.bytedance.common.profilesdk.ProfileManager.VERSION) == false) goto L24;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r11 = this;
                    com.ss.android.ugc.aweme.im.business.chat.foundation.enterchat.callupschema.ImGroupTaskCallupManager r7 = r11.a
                    int r0 = r7.LJIIIIZZ
                    r10 = 1
                    int r0 = r0 + 1
                    r7.LJIIIIZZ = r0
                    kotlin.jvm.internal.ALambdaS865S0100000_34 r5 = new kotlin.jvm.internal.ALambdaS865S0100000_34
                    r0 = 391(0x187, float:5.48E-43)
                    r5.<init>(r7, r0)
                    kotlin.jvm.internal.ALambdaS865S0100000_34 r4 = new kotlin.jvm.internal.ALambdaS865S0100000_34
                    r0 = 392(0x188, float:5.5E-43)
                    r4.<init>(r7, r0)
                    r0 = 51
                    kotlin.jvm.internal.AFLambdaS384S0000000_26 r2 = kotlin.jvm.internal.AFLambdaS384S0000000_26.get$arr$(r0)
                    kotlin.jvm.internal.AFLambdaS384S0000000_26 r2 = (kotlin.jvm.internal.AFLambdaS384S0000000_26) r2
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r8 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_PANEL_ROUTE
                    java.lang.StringBuilder r9 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "GroupTaskCallUp, canOpenSchemaNow, strongCheckTask = true, isPageActive = "
                    r9.append(r0)
                    java.lang.Boolean r0 = r7.LJI
                    r9.append(r0)
                    java.lang.String r0 = ", downgrade = "
                    r9.append(r0)
                    java.lang.String r1 = r7.LIZ
                    X.14qf r0 = X.C1723450uqC.LIZ()
                    com.bytedance.im.core.model.Conversation r1 = r0.LJII(r1)
                    r6 = 0
                    if (r1 == 0) goto L91
                    java.lang.String r0 = "a:pitaya_downgrade"
                    java.lang.String r0 = r1.getLocalKV(r0)
                L47:
                    java.lang.String r3 = "1"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
                    r9.append(r0)
                    java.lang.String r0 = ", currentCount = "
                    r9.append(r0)
                    int r0 = r7.LJIIIIZZ
                    r9.append(r0)
                    java.lang.String r0 = ", ispad = "
                    r9.append(r0)
                    com.im.platform.PlatformAbility r1 = com.im.platform.PlatformAbility.LIZIZ
                    X.0vZ8 r0 = r1.getPad()
                    boolean r0 = r0.isPad()
                    r9.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r9)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r8, r0, r6)
                    X.0vZ8 r0 = r1.getPad()
                    boolean r0 = r0.isPad()
                    if (r0 == 0) goto L93
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.business.huolongguo.settings.ABFullTestHuolongguoPad.LIZIZ
                    java.lang.Object r0 = r0.getValue()
                    X.0vSK r0 = (X.C1747090vSK) r0
                    java.lang.String r0 = r0.LIZIZ()
                    if (r0 != 0) goto L8d
                    java.lang.String r0 = "当前机型不支持"
                L8d:
                    r2.invoke(r0)
                    return
                L91:
                    r0 = r6
                    goto L47
                L93:
                    java.lang.Boolean r1 = r7.LJI
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ldd
                    java.lang.String r2 = r7.LIZIZ
                    com.ss.android.ugc.aweme.im.business.huolongguo.EnumTaskType r0 = com.ss.android.ugc.aweme.im.business.huolongguo.EnumTaskType.MergePhoto
                    long r0 = r0.getTaskType()
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 == 0) goto Ld9
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SHOOT_TOGETHER
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "isFetching: "
                    r1.append(r0)
                    boolean r0 = X.C0MG7.LIZIZ
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r6)
                    boolean r0 = X.C0MG7.LIZIZ
                    r10 = r10 ^ r0
                    if (r10 != 0) goto Ld9
                    X.0Lnh r0 = r7.LJIIIZ
                    if (r0 == 0) goto Ld3
                    java.lang.String r6 = r0.LIZIZ()
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r3)
                    if (r0 != 0) goto Ldd
                Ld9:
                    r4.invoke()
                    return
                Ldd:
                    r5.invoke()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1724040ur9.run():void");
            }
        };
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(203));
    }
}
