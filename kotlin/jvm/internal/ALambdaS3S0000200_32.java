package kotlin.jvm.internal;

import X.C1600910reY;
import X.C637200OsF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS3S0000200_32 extends Lambda implements Function1 {
    public final int $t;
    public long j0;
    public long j1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS3S0000200_32 r6, java.lang.Object r7) {
        /*
            X.0rTR r7 = (X.InterfaceC1594020rTR) r7
            com.bytedance.android.live.base.model.message.IBaseLiveMessage r5 = r7.getMessage()
            boolean r0 = r5 instanceof com.bytedance.android.live.base.model.message.ICommonChatMessage
            if (r0 == 0) goto L36
            com.bytedance.android.live.base.model.message.ICommonChatMessage r5 = (com.bytedance.android.live.base.model.message.ICommonChatMessage) r5
            long r3 = r5.getDanmakuReceiveTime()
            long r0 = r6.j1
            long r3 = r3 + r0
            long r1 = r6.j0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L36
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "drop shooter waiting msgId: "
            r2.append(r0)
            long r0 = r5.getMessageId()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C637200OsF.LIZJ(r0)
            r0 = 1
        L31:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L36:
            r0 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S0000200_32.invoke$0(kotlin.jvm.internal.ALambdaS3S0000200_32, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0000200_32 aLambdaS3S0000200_32, Object obj) {
        boolean z;
        C1600910reY it = (C1600910reY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJI().c + aLambdaS3S0000200_32.j1 <= aLambdaS3S0000200_32.j0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("drop player prepared msgId: ");
            sb.append(it.LJII().a);
            C637200OsF.LIZJ(StringBuilderCache.release(sb));
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS3S0000200_32 r6, java.lang.Object r7) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7 instanceof X.InterfaceC1594020rTR
            r5 = 0
            if (r0 == 0) goto L12
            X.0rTR r7 = (X.InterfaceC1594020rTR) r7
            if (r7 == 0) goto L12
            com.bytedance.android.live.base.model.message.IBaseLiveMessage r5 = r7.getMessage()
        L12:
            boolean r0 = r5 instanceof com.bytedance.android.live.base.model.message.ICommonChatMessage
            if (r0 == 0) goto L42
            com.bytedance.android.live.base.model.message.ICommonChatMessage r5 = (com.bytedance.android.live.base.model.message.ICommonChatMessage) r5
            long r3 = r5.getDanmakuReceiveTime()
            long r0 = r6.j1
            long r3 = r3 + r0
            long r1 = r6.j0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L42
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "drop player waiting msgId: "
            r2.append(r0)
            long r0 = r5.getMessageId()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C637200OsF.LIZJ(r0)
            r0 = 1
        L3d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L42:
            r0 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S0000200_32.invoke$2(kotlin.jvm.internal.ALambdaS3S0000200_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0000200_32(long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.j0 = j2;
    }
}
