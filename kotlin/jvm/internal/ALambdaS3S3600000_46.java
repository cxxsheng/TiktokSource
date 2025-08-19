package kotlin.jvm.internal;

import X.C1758680vl1;
import X.C1790480waJ;
import X.C1BUJ;
import X.C1BVM;
import X.C1BVN;
import X.C1BXW;
import X.C2210191BVm;
import X.C853280XSp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ALambdaS3S3600000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS3S3600000_46 r12) {
        /*
            java.lang.Object r6 = r12.l6
            X.0XSp r6 = (X.C853280XSp) r6
            if (r6 != 0) goto L11
            X.0XSp r6 = new X.0XSp
            r7 = 0
            r11 = 15
            r8 = r7
            r9 = r7
            r10 = r7
            r6.<init>(r7, r8, r9, r10, r11)
        L11:
            java.lang.String r0 = r12.s2
            boolean r0 = com.ss.android.ugc.aweme.homepage.experiment.HomeDotTabAsyncSetting.LIZ(r0)
            if (r0 == 0) goto L43
            java.lang.Object r1 = r12.l8
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r1 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r1
            java.lang.String r2 = r12.s2
            java.lang.Object r3 = r12.l5
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.String r4 = r12.s0
            java.lang.String r5 = r12.s1
            java.lang.Object r7 = r12.l3
            X.0vl1 r7 = (X.C1758680vl1) r7
            java.lang.Object r8 = r12.l7
            java.util.List r8 = (java.util.List) r8
            int r0 = r1.LLJILJIL(r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r1 = r12.l4
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto L40
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r0)
        L40:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L43:
            com.ss.android.ugc.aweme.homepage.touch.utils.ABMessageReachBadgeVerifyProcessReuse r0 = com.ss.android.ugc.aweme.homepage.touch.utils.ABMessageReachBadgeVerifyProcessReuse.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.homepage.touch.utils.ABMessageReachBadgeVerifyProcessReuse.LIZIZ()
            if (r0 == 0) goto L85
            java.lang.Object r3 = r12.l8
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r3 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r3
            java.lang.String r2 = r12.s2
            java.lang.String r1 = r12.s1
            java.lang.Object r0 = r12.l5
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L82
            r0 = 103(0x67, float:1.44E-43)
        L5e:
            boolean r0 = X.C2333311GFa.LIZIZ(r3, r2, r1, r0)
            if (r0 == 0) goto L85
            java.lang.Object r0 = r12.l8
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r0 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r0
            java.lang.String r1 = r12.s2
            java.lang.Object r2 = r12.l5
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.String r3 = r12.s0
            java.lang.String r4 = r12.s1
            java.lang.Object r5 = r12.l4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r7 = r12.l3
            X.0vl1 r7 = (X.C1758680vl1) r7
            java.lang.Object r8 = r12.l7
            java.util.List r8 = (java.util.List) r8
            r0.showRedPointV2(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L40
        L82:
            r0 = 101(0x65, float:1.42E-43)
            goto L5e
        L85:
            java.lang.Object r0 = r12.l8
            com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent r0 = (com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent) r0
            java.lang.String r1 = r12.s2
            java.lang.Object r2 = r12.l5
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.String r3 = r12.s0
            java.lang.String r4 = r12.s1
            java.lang.Object r5 = r12.l4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r7 = r12.l3
            X.0vl1 r7 = (X.C1758680vl1) r7
            java.lang.Object r8 = r12.l7
            java.util.List r8 = (java.util.List) r8
            r0.showRedPointV1(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S3600000_46.invoke$0(kotlin.jvm.internal.ALambdaS3S3600000_46):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S3600000_46 aLambdaS3S3600000_46) {
        Map<String, Object> map;
        String str;
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomTab.showRedPointV2: ");
        sb.append((Integer) aLambdaS3S3600000_46.l5);
        sb.append(", \ttabId:");
        sb.append(aLambdaS3S3600000_46.s2);
        sb.append(" \tbizId:");
        sb.append(aLambdaS3S3600000_46.s0);
        sb.append("\tcomponentId:");
        sb.append(aLambdaS3S3600000_46.s1);
        sb.append("\textraMobParams:");
        C853280XSp c853280XSp = (C853280XSp) aLambdaS3S3600000_46.l6;
        if (c853280XSp != null) {
            map = c853280XSp.LIZ;
        } else {
            map = null;
        }
        sb.append(map);
        c1buj.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        Integer num = (Integer) aLambdaS3S3600000_46.l5;
        if (num != null && num.intValue() > 0) {
            str = "NumberDot";
        } else {
            str = "RedDot";
        }
        String str2 = aLambdaS3S3600000_46.s2;
        final String str3 = aLambdaS3S3600000_46.s0;
        String str4 = aLambdaS3S3600000_46.s1;
        final MPFBottomTabComponent mPFBottomTabComponent = (MPFBottomTabComponent) aLambdaS3S3600000_46.l8;
        C1BXW c1bxw = mPFBottomTabComponent.y;
        Function1 function1 = (Function1) aLambdaS3S3600000_46.l4;
        final C853280XSp c853280XSp2 = (C853280XSp) aLambdaS3S3600000_46.l6;
        List list = (List) aLambdaS3S3600000_46.l7;
        final Integer num2 = (Integer) aLambdaS3S3600000_46.l5;
        final C1758680vl1 c1758680vl1 = (C1758680vl1) aLambdaS3S3600000_46.l3;
        final String str5 = str;
        C1BVM.LIZLLL("BottomTab.showRedPointV2", "bottom_bar", str, str2, str3, str4, null, c1bxw, function1, c853280XSp2, list, new Function1<C2210191BVm, Integer>() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$showRedPointV2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(C2210191BVm c2210191BVm) {
                C2210191BVm badgeVerifyResult = c2210191BVm;
                Intrinsics.checkNotNullParameter(badgeVerifyResult, "badgeVerifyResult");
                C853280XSp c853280XSp3 = c853280XSp2;
                MPFBottomTabComponent mPFBottomTabComponent2 = mPFBottomTabComponent;
                BadgeTask badgeTask = badgeVerifyResult.LIZ;
                c853280XSp3.LJ = C1BVM.LIZ(mPFBottomTabComponent2, badgeTask.LIZ, badgeTask.LIZIZ, str5, null, num2);
                MPFBottomTabComponent mPFBottomTabComponent3 = mPFBottomTabComponent;
                BadgeTask badgeTask2 = badgeVerifyResult.LIZ;
                String str6 = badgeTask2.LIZ;
                Integer num3 = num2;
                String str7 = str3;
                if (str7 == null) {
                    str7 = "";
                }
                return Integer.valueOf(mPFBottomTabComponent3.LLJ(str6, num3, str7, badgeTask2.LIZIZ, c853280XSp2, badgeVerifyResult.LIZIZ.LIZ, c1758680vl1));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS3S3600000_46 aLambdaS3S3600000_46) {
        Map<String, Object> map;
        String str;
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showRedPointV2:");
        sb.append((Integer) aLambdaS3S3600000_46.l5);
        sb.append(", \ttabId:");
        sb.append(aLambdaS3S3600000_46.s2);
        sb.append(" \tbizId:");
        sb.append(aLambdaS3S3600000_46.s0);
        sb.append("\tcomponentId:");
        sb.append(aLambdaS3S3600000_46.s1);
        sb.append("\textraMobParams:");
        C853280XSp c853280XSp = (C853280XSp) aLambdaS3S3600000_46.l6;
        if (c853280XSp != null) {
            map = c853280XSp.LIZ;
        } else {
            map = null;
        }
        sb.append(map);
        c1buj.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        Integer num = (Integer) aLambdaS3S3600000_46.l5;
        if (num != null && num.intValue() > 0) {
            str = "NumberDot";
        } else {
            str = "RedDot";
        }
        final String str2 = aLambdaS3S3600000_46.s2;
        final String str3 = aLambdaS3S3600000_46.s0;
        String str4 = aLambdaS3S3600000_46.s1;
        final MFTopTabComponent mFTopTabComponent = (MFTopTabComponent) aLambdaS3S3600000_46.l8;
        C1BVN c1bvn = mFTopTabComponent.l;
        C1BXW c1bxw = mFTopTabComponent.w;
        Function1 function1 = (Function1) aLambdaS3S3600000_46.l4;
        final C853280XSp c853280XSp2 = (C853280XSp) aLambdaS3S3600000_46.l6;
        List list = (List) aLambdaS3S3600000_46.l7;
        final Integer num2 = (Integer) aLambdaS3S3600000_46.l5;
        final C1758680vl1 c1758680vl1 = (C1758680vl1) aLambdaS3S3600000_46.l3;
        final String str5 = str;
        C1BVM.LIZLLL("TopTab.showRedPointV2", "top_bar", str, str2, str3, str4, c1bvn, c1bxw, function1, c853280XSp2, list, new Function1<C2210191BVm, Integer>() { // from class: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent$showRedPointV2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Integer invoke(X.C2210191BVm r25) {
                /*
                    Method dump skipped, instructions count: 233
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent$showRedPointV2$1$1.invoke(java.lang.Object):java.lang.Object");
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS3S3600000_46 r20) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S3600000_46.invoke$1(kotlin.jvm.internal.ALambdaS3S3600000_46):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0148  */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS3S3600000_46 r20) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S3600000_46.invoke$4(kotlin.jvm.internal.ALambdaS3S3600000_46):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0145 A[PHI: r5
      0x0145: PHI (r5v7 java.lang.String) = (r5v6 java.lang.String), (r5v9 java.lang.String) binds: [B:23:0x00b3, B:38:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS3S3600000_46 r28) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S3600000_46.invoke$3(kotlin.jvm.internal.ALambdaS3S3600000_46):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S3600000_46(String str, String str2, MPFBottomTabComponent mPFBottomTabComponent, Integer num, String str3, String str4, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s2 = str;
        this.l8 = str2;
        this.l5 = mPFBottomTabComponent;
        this.s0 = num;
        this.s1 = str3;
        this.l6 = str4;
        this.l3 = c853280XSp;
        this.l7 = c1758680vl1;
        this.l4 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S3600000_46(C853280XSp c853280XSp, C853280XSp c853280XSp2, String str, MPFBottomTabComponent mPFBottomTabComponent, Integer num, String str2, String str3, C1758680vl1 c1758680vl1, List<C1790480waJ> list, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l6 = c853280XSp;
        this.s2 = c853280XSp2;
        this.l8 = str;
        this.l5 = mPFBottomTabComponent;
        this.s0 = num;
        this.s1 = str2;
        this.l3 = str3;
        this.l7 = c1758680vl1;
        this.l4 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S3600000_46(C853280XSp c853280XSp, C853280XSp c853280XSp2, String str, MFTopTabComponent mFTopTabComponent, Integer num, String str2, String str3, C1758680vl1 c1758680vl1, List<C1790480waJ> list, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l6 = c853280XSp;
        this.s2 = c853280XSp2;
        this.l8 = str;
        this.l5 = mFTopTabComponent;
        this.s0 = num;
        this.s1 = str2;
        this.l3 = str3;
        this.l7 = c1758680vl1;
        this.l4 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S3600000_46(Integer num, Integer num2, String str, String str2, String str3, C853280XSp c853280XSp, MFTopTabComponent mFTopTabComponent, Function1<? super Integer, Unit> function1, List<C1790480waJ> list, C1758680vl1 c1758680vl1) {
        super(0);
        this.$t = c1758680vl1;
        this.l5 = num;
        this.s2 = num2;
        this.s0 = str;
        this.s1 = str2;
        this.l6 = str3;
        this.l8 = c853280XSp;
        this.l4 = mFTopTabComponent;
        this.l7 = function1;
        this.l3 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S3600000_46(Integer num, Integer num2, String str, String str2, String str3, C853280XSp c853280XSp, MPFBottomTabComponent mPFBottomTabComponent, Function1<? super Integer, Unit> function1, List<C1790480waJ> list, C1758680vl1 c1758680vl1) {
        super(0);
        this.$t = c1758680vl1;
        this.l5 = num;
        this.s2 = num2;
        this.s0 = str;
        this.s1 = str2;
        this.l6 = str3;
        this.l8 = c853280XSp;
        this.l4 = mPFBottomTabComponent;
        this.l7 = function1;
        this.l3 = list;
    }
}
