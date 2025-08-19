package kotlin.jvm.internal;

import X.AbstractC922680a0d;
import X.C1931907ak;
import X.C921610Zyu;
import X.C923160a1P;
import X.C942590aWk;
import X.InterfaceC923220a1V;
import X.InterfaceC942600aWl;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.INewProfileUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS2S1410000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S1410000_22 aLambdaS2S1410000_22, Object obj) {
        InterfaceC942600aWl interfaceC942600aWl = ((C942590aWk) aLambdaS2S1410000_22.l4).a;
        if (interfaceC942600aWl != null) {
            interfaceC942600aWl.LIZIZ();
        }
        ((C942590aWk) aLambdaS2S1410000_22.l4).LIZIZ((InterfaceC923220a1V) aLambdaS2S1410000_22.l1, aLambdaS2S1410000_22.z5, ((Ref.LongRef) aLambdaS2S1410000_22.l2).element, ((User) aLambdaS2S1410000_22.l3).getUid(), aLambdaS2S1410000_22.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S1410000_22 aLambdaS2S1410000_22, Object obj) {
        C921610Zyu c921610Zyu;
        User user;
        Long l = (Long) obj;
        if (l != null && l.longValue() > 0) {
            ((Ref.LongRef) aLambdaS2S1410000_22.l2).element = l.longValue();
        }
        InterfaceC942600aWl interfaceC942600aWl = ((C942590aWk) aLambdaS2S1410000_22.l4).a;
        if (interfaceC942600aWl != null) {
            Intrinsics.checkNotNull(l);
            l.longValue();
            interfaceC942600aWl.LIZ();
        }
        InterfaceC923220a1V interfaceC923220a1V = (InterfaceC923220a1V) aLambdaS2S1410000_22.l1;
        if (interfaceC923220a1V instanceof C923160a1P) {
            AbstractC922680a0d abstractC922680a0d = ((C923160a1P) interfaceC923220a1V).LIZIZ;
            if ((abstractC922680a0d instanceof C921610Zyu) && (c921610Zyu = (C921610Zyu) abstractC922680a0d) != null && (user = c921610Zyu.LJIJJ) != null) {
                user.roomId = ((Ref.LongRef) aLambdaS2S1410000_22.l2).element;
            }
            if ((abstractC922680a0d instanceof C921610Zyu) && abstractC922680a0d != null) {
                abstractC922680a0d.LIZ = ((Ref.LongRef) aLambdaS2S1410000_22.l2).element;
            }
        }
        ((C942590aWk) aLambdaS2S1410000_22.l4).LIZIZ(interfaceC923220a1V, aLambdaS2S1410000_22.z5, ((Ref.LongRef) aLambdaS2S1410000_22.l2).element, ((User) aLambdaS2S1410000_22.l3).getUid(), aLambdaS2S1410000_22.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0 A[PHI: r8
      0x00e0: PHI (r8v1 int) = (r8v0 int), (r8v3 int) binds: [B:39:0x00dc, B:11:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS2S1410000_22 r13, java.lang.Object r14) throws org.json.JSONException {
        /*
            kotlin.Pair r14 = (kotlin.Pair) r14
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r5 = "[source: "
            r1.append(r5)
            java.lang.String r0 = r13.s0
            r1.append(r0)
            java.lang.String r0 = "]:: IMDB info: "
            r1.append(r0)
            r6 = 0
            if (r14 == 0) goto Le3
            java.lang.String r0 = r14.toString()
        L1c:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "FollowUtil"
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            java.lang.Object r7 = r13.l2
            X.07ak r7 = (X.C1931907ak) r7
            r2 = -1
            if (r14 == 0) goto Ldb
            java.lang.Object r0 = r14.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Ldb
            int r8 = r0.intValue()
        L3b:
            java.lang.Object r0 = r14.getSecond()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Le0
            int r9 = r0.intValue()
        L47:
            java.lang.Object r0 = r13.l4
            com.bytedance.android.live.base.model.user.INewProfileUser r0 = (com.bytedance.android.live.base.model.user.INewProfileUser) r0
            com.bytedance.android.live.base.model.user.IBaseProfileInfo r0 = r0.getBaseProfileInfo()
            java.lang.String r10 = r0.getIdStr()
            java.lang.String r11 = r13.s0
            java.lang.Object r12 = r13.l3
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r12 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r12
            r7.LIZ(r8, r9, r10, r11, r12)
            X.0avR r0 = X.C957900avR.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4 = 0
            if (r0 == 0) goto Ld8
            if (r14 == 0) goto Le6
            java.lang.Object r0 = r14.getSecond()
            if (r0 == 0) goto Ld8
            java.lang.Object r0 = r14.getSecond()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L81
            int r0 = r0.intValue()
            if (r0 == r2) goto Lc2
        L81:
            boolean r0 = r13.z5
            if (r0 == 0) goto Lc2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = r13.s0
            r1.append(r0)
            java.lang.String r0 = "]:: write IMDB followInfo back to user"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            java.lang.Object r0 = r13.l4
            com.bytedance.android.live.base.model.user.INewProfileUser r0 = (com.bytedance.android.live.base.model.user.INewProfileUser) r0
            com.bytedance.android.live.api.IFollowInfo r3 = r0.getFollowInfo()
            if (r3 == 0) goto Lb5
            java.lang.Object r0 = r14.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            long r0 = (long) r0
            r3.setFollowStatus(r0)
        Lb5:
            java.lang.Object r0 = r13.l4
            com.bytedance.android.live.base.model.user.INewProfileUser r0 = (com.bytedance.android.live.base.model.user.INewProfileUser) r0
            com.bytedance.android.live.api.IFollowInfo r0 = r0.getFollowInfo()
            if (r0 == 0) goto Lc2
            r0.setInvalidFollowStatus(r4)
        Lc2:
            java.lang.Object r1 = r14.getSecond()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto Le6
            int r0 = r1.intValue()
            if (r0 == r2) goto Le6
            java.lang.Object r0 = r13.l1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r1)
            return r6
        Ld8:
            if (r14 == 0) goto Le6
            goto Lc2
        Ldb:
            r8 = -1
            if (r14 == 0) goto Le0
            goto L3b
        Le0:
            r9 = -1
            goto L47
        Le3:
            r0 = r6
            goto L1c
        Le6:
            java.lang.Object r1 = r13.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.invoke(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S1410000_22.invoke$0(kotlin.jvm.internal.ALambdaS2S1410000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de A[PHI: r7
      0x00de: PHI (r7v1 int) = (r7v0 int), (r7v3 int) binds: [B:39:0x00da, B:11:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS2S1410000_22 r12, java.lang.Object r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S1410000_22.invoke$1(kotlin.jvm.internal.ALambdaS2S1410000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de A[PHI: r7
      0x00de: PHI (r7v1 int) = (r7v0 int), (r7v3 int) binds: [B:39:0x00da, B:11:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS2S1410000_22 r12, java.lang.Object r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S1410000_22.invoke$2(kotlin.jvm.internal.ALambdaS2S1410000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S1410000_22(String str, String str2, C1931907ak c1931907ak, INewProfileUser iNewProfileUser, IRoom iRoom, boolean z, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l4 = c1931907ak;
        this.l3 = iNewProfileUser;
        this.z5 = iRoom;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S1410000_22(String str, String str2, C1931907ak c1931907ak, IBaseUser iBaseUser, IRoom iRoom, boolean z, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l4 = c1931907ak;
        this.l3 = iBaseUser;
        this.z5 = iRoom;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1410000_22(Ref.LongRef longRef, C942590aWk c942590aWk, InterfaceC923220a1V interfaceC923220a1V, boolean z, User user, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = longRef;
        this.l4 = c942590aWk;
        this.l1 = interfaceC923220a1V;
        this.z5 = z;
        this.l3 = user;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1410000_22(C942590aWk c942590aWk, InterfaceC923220a1V interfaceC923220a1V, boolean z, Ref.LongRef longRef, User user, String str, int i) {
        super(1);
        this.$t = i;
        this.l4 = c942590aWk;
        this.l1 = interfaceC923220a1V;
        this.z5 = z;
        this.l2 = longRef;
        this.l3 = user;
        this.s0 = str;
    }
}
