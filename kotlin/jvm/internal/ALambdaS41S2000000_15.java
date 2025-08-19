package kotlin.jvm.internal;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public class ALambdaS41S2000000_15 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS41S2000000_15 aLambdaS41S2000000_15) {
        return Boolean.valueOf(!Intrinsics.areEqual(aLambdaS41S2000000_15.s0, aLambdaS41S2000000_15.s1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS41S2000000_15 aLambdaS41S2000000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Seclink inspect onFail: ");
        sb.append(aLambdaS41S2000000_15.s1);
        sb.append(", result=");
        sb.append(aLambdaS41S2000000_15.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S2000000_15 aLambdaS41S2000000_15) {
        if (Intrinsics.areEqual(aLambdaS41S2000000_15.s1, "local")) {
            ToastUtil.centerToast("连接已断开");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 19982);
            sb.append(aLambdaS41S2000000_15.s0);
            sb.append("的连接已断开");
            ToastUtil.centerToast(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S2000000_15 aLambdaS41S2000000_15) {
        if (Intrinsics.areEqual(aLambdaS41S2000000_15.s1, "local")) {
            ToastUtil.centerToast("连接已断开");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 19982);
            sb.append(aLambdaS41S2000000_15.s0);
            sb.append("的连接已断开");
            ToastUtil.centerToast(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS41S2000000_15(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto L5;
                case 3: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 0
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS41S2000000_15.<init>(java.lang.String, java.lang.String, int):void");
    }
}
