package kotlin.jvm.internal;

import X.C853280XSp;
import X.InterfaceC2308021FFt;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS0S3420000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;
    public String s2;
    public boolean z7;
    public boolean z8;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS0S3420000_46 r17) {
        /*
            r2 = r17
            java.lang.Object r0 = r2.l6
            com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent r0 = (com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent) r0
            X.1BXv r1 = r0.x
            java.lang.String r4 = ""
            r3 = 1
            if (r1 == 0) goto L78
            java.lang.String r0 = r2.s2
            if (r0 != 0) goto L12
            r0 = r4
        L12:
            com.ss.android.ugc.aweme.homepage.tab.pztask.LottieTask r0 = r1.LIZ(r0)
            if (r0 == 0) goto L78
            int r0 = r0.LJ
            if (r0 != r3) goto L78
            r5 = 1
        L1d:
            boolean r0 = r2.z7
            if (r0 == 0) goto L66
            java.lang.Object r0 = r2.l6
            com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent r0 = (com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent) r0
            X.1FEb r1 = r0.y
            if (r1 == 0) goto L31
            java.lang.String r0 = r2.s2
            if (r0 == 0) goto L2e
            r4 = r0
        L2e:
            r1.LJFF(r3, r4)
        L31:
            java.lang.Object r1 = r2.l6
            com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent r1 = (com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent) r1
            java.lang.String r0 = r2.s2
            X.1BVU r12 = r1.LLIILZL(r0)
            if (r12 == 0) goto L63
            java.lang.Object r13 = r2.l5
            com.ss.android.ugc.aweme.message.model.SimpleUser r13 = (com.ss.android.ugc.aweme.message.model.SimpleUser) r13
            java.lang.String r9 = r2.s1
            java.lang.Object r15 = r2.l4
            X.1FFt r15 = (X.InterfaceC2308021FFt) r15
            boolean r0 = r2.z8
            kotlin.jvm.internal.ALambdaS0S3210000_46 r4 = new kotlin.jvm.internal.ALambdaS0S3210000_46
            java.lang.Object r6 = r2.l6
            com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent r6 = (com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent) r6
            java.lang.String r7 = r2.s2
            java.lang.String r8 = r2.s0
            java.lang.Object r10 = r2.l3
            X.0XSp r10 = (X.C853280XSp) r10
            r11 = 2
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r14 = r9
            r17 = r4
            r16 = r0
            r12.A4(r13, r14, r15, r16, r17)
        L63:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L66:
            java.lang.Object r1 = r2.l6
            com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent r1 = (com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent) r1
            java.lang.String r0 = r2.s2
            X.1BVU r1 = r1.LLIILZL(r0)
            if (r1 == 0) goto L63
            boolean r0 = r2.z8
            r1.LJI(r0)
            goto L63
        L78:
            r5 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S3420000_46.invoke$2(kotlin.jvm.internal.ALambdaS0S3420000_46):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS0S3420000_46 r15) {
        /*
            X.1BMi r2 = X.C2207811BMi.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "changeAvatar: "
            r1.append(r0)
            java.lang.String r0 = r15.s2
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            boolean r0 = r15.z7
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MPFBottomTabComponent"
            r2.LIZLLL(r0, r1)
            java.lang.Object r0 = r15.l6
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r0 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r0
            X.1BXv r1 = r0.z
            r2 = 1
            if (r1 == 0) goto La2
            java.lang.String r0 = r15.s2
            if (r0 != 0) goto L32
            java.lang.String r0 = ""
        L32:
            com.ss.android.ugc.aweme.homepage.tab.pztask.LottieTask r0 = r1.LIZ(r0)
            if (r0 == 0) goto La2
            int r0 = r0.LJ
            if (r0 != r2) goto La2
            r3 = 1
        L3d:
            boolean r0 = r15.z7
            if (r0 == 0) goto L8a
            java.lang.Object r1 = r15.l6
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r1 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r1
            java.lang.String r0 = r15.s2
            com.ss.android.ugc.aweme.homepage.ui.view.MainTab r10 = r1.LLILIL(r0)
            boolean r0 = r10 instanceof X.InterfaceC2210271BVu
            if (r0 == 0) goto L87
            X.1BVu r10 = (X.InterfaceC2210271BVu) r10
            if (r10 == 0) goto L87
            java.lang.Object r11 = r15.l5
            com.ss.android.ugc.aweme.message.model.SimpleUser r11 = (com.ss.android.ugc.aweme.message.model.SimpleUser) r11
            X.0vop r12 = new X.0vop
            com.bytedance.lighten.core.CircleOptions$Builder r0 = com.bytedance.lighten.core.CircleOptions.newBuilder()
            r0.roundAsCircle(r2)
            com.bytedance.lighten.core.CircleOptions r1 = r0.build()
            r0 = 1065353216(0x3f800000, float:1.0)
            r12.<init>(r0, r1)
            java.lang.Object r13 = r15.l4
            X.1FFt r13 = (X.InterfaceC2308021FFt) r13
            boolean r14 = r15.z8
            kotlin.jvm.internal.ALambdaS0S3210000_46 r2 = new kotlin.jvm.internal.ALambdaS0S3210000_46
            java.lang.Object r4 = r15.l6
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r4 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r4
            java.lang.String r5 = r15.s2
            java.lang.String r6 = r15.s0
            java.lang.String r7 = r15.s1
            java.lang.Object r8 = r15.l3
            X.0XSp r8 = (X.C853280XSp) r8
            r9 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r15 = r2
            r10.LJJI(r11, r12, r13, r14, r15)
        L87:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8a:
            java.lang.Object r1 = r15.l6
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r1 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r1
            java.lang.String r0 = r15.s2
            com.ss.android.ugc.aweme.homepage.ui.view.MainTab r1 = r1.LLILIL(r0)
            boolean r0 = r1 instanceof X.InterfaceC2210271BVu
            if (r0 == 0) goto L87
            X.1BVu r1 = (X.InterfaceC2210271BVu) r1
            if (r1 == 0) goto L87
            boolean r0 = r15.z8
            r1.LJI(r0)
            goto L87
        La2:
            r3 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S3420000_46.invoke$0(kotlin.jvm.internal.ALambdaS0S3420000_46):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS0S3420000_46 r15) {
        /*
            X.1BMi r2 = X.C2207811BMi.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "changeAvatar: "
            r1.append(r0)
            java.lang.String r0 = r15.s2
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            boolean r0 = r15.z7
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MPFBottomTabComponent"
            r2.LIZLLL(r0, r1)
            java.lang.Object r0 = r15.l6
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r0 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r0
            X.1BXv r1 = r0.z
            r2 = 1
            if (r1 == 0) goto La9
            java.lang.String r0 = r15.s2
            if (r0 != 0) goto L32
            java.lang.String r0 = ""
        L32:
            com.ss.android.ugc.aweme.homepage.tab.pztask.LottieTask r0 = r1.LIZ(r0)
            if (r0 == 0) goto La9
            int r0 = r0.LJ
            if (r0 != r2) goto La9
            r3 = 1
        L3d:
            boolean r0 = r15.z7
            r11 = 0
            if (r0 == 0) goto L91
            java.lang.Object r1 = r15.l6
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r1 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r1
            java.lang.String r0 = r15.s2
            com.ss.android.ugc.aweme.homepage.ui.view.MainTab r10 = r1.LLILIL(r0)
            boolean r0 = r10 instanceof X.InterfaceC2210271BVu
            if (r0 == 0) goto L8e
            X.1BVu r10 = (X.InterfaceC2210271BVu) r10
            if (r10 == 0) goto L8e
            java.lang.Object r0 = r15.l5
            com.ss.android.ugc.aweme.message.model.SimpleUser r0 = (com.ss.android.ugc.aweme.message.model.SimpleUser) r0
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.base.model.UrlModel r11 = r0.getAvatarThumb()
        L5e:
            X.0vop r12 = new X.0vop
            com.bytedance.lighten.core.CircleOptions$Builder r0 = com.bytedance.lighten.core.CircleOptions.newBuilder()
            r0.roundAsCircle(r2)
            com.bytedance.lighten.core.CircleOptions r1 = r0.build()
            r0 = 1065353216(0x3f800000, float:1.0)
            r12.<init>(r0, r1)
            java.lang.Object r13 = r15.l4
            X.1FFt r13 = (X.InterfaceC2308021FFt) r13
            boolean r14 = r15.z8
            kotlin.jvm.internal.ALambdaS0S3210000_46 r2 = new kotlin.jvm.internal.ALambdaS0S3210000_46
            java.lang.Object r4 = r15.l6
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r4 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r4
            java.lang.String r5 = r15.s2
            java.lang.String r6 = r15.s0
            java.lang.String r7 = r15.s1
            java.lang.Object r8 = r15.l3
            X.0XSp r8 = (X.C853280XSp) r8
            r9 = 1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r15 = r2
            r10.LJJIFFI(r11, r12, r13, r14, r15)
        L8e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L91:
            java.lang.Object r1 = r15.l6
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r1 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r1
            java.lang.String r0 = r15.s2
            com.ss.android.ugc.aweme.homepage.ui.view.MainTab r1 = r1.LLILIL(r0)
            boolean r0 = r1 instanceof X.InterfaceC2210271BVu
            if (r0 == 0) goto L8e
            X.1BVu r1 = (X.InterfaceC2210271BVu) r1
            if (r1 == 0) goto L8e
            boolean r0 = r15.z8
            r1.LJI(r0)
            goto L8e
        La9:
            r3 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S3420000_46.invoke$1(kotlin.jvm.internal.ALambdaS0S3420000_46):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3420000_46(String str, boolean z, MPFBottomTabComponent mPFBottomTabComponent, SimpleUser simpleUser, InterfaceC2308021FFt interfaceC2308021FFt, boolean z2, String str2, String str3, C853280XSp c853280XSp, int i) {
        super(0);
        this.$t = i;
        this.s2 = str;
        this.z7 = z;
        this.l6 = mPFBottomTabComponent;
        this.l5 = simpleUser;
        this.l4 = interfaceC2308021FFt;
        this.z8 = z2;
        this.s0 = str2;
        this.s1 = str3;
        this.l3 = c853280XSp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3420000_46(MFTopTabComponent mFTopTabComponent, String str, boolean z, SimpleUser simpleUser, String str2, InterfaceC2308021FFt interfaceC2308021FFt, boolean z2, String str3, C853280XSp c853280XSp, int i) {
        super(0);
        this.$t = i;
        this.l6 = mFTopTabComponent;
        this.s2 = str;
        this.z7 = z;
        this.l5 = simpleUser;
        this.s1 = str2;
        this.l4 = interfaceC2308021FFt;
        this.z8 = z2;
        this.s0 = str3;
        this.l3 = c853280XSp;
    }
}
