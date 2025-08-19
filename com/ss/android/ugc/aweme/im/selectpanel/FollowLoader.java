package com.ss.android.ugc.aweme.im.selectpanel;

import com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;

/* loaded from: classes31.dex */
public final class FollowLoader extends Loader<IMUser, IMContact> {
    public static final /* synthetic */ int LJIILL = 0;
    public final String LJIIIIZZ;
    public Function0<? extends List<String>> LJIIIZ;
    public String LJIIJ;
    public List<? extends ContactFollowCondition> LJIIJJI;
    public boolean LJIIL;
    public int LJIILIIL;
    public final Function1<IMUser, IMContact> LJIILJJIL = AFLambdaS381S0000000_23.get$arr$(238);

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final Function1<IMUser, IMContact> LJ() {
        return this.LJIILJJIL;
    }

    public final List<String> LJIIIZ() {
        List<String> listInvoke;
        Function0<? extends List<String>> function0 = this.LJIIIZ;
        if (function0 == null || (listInvoke = function0.invoke()) == null) {
            return null;
        }
        return listInvoke;
    }

    public final int LJIIJ() {
        if (this.LJIIL) {
            return -1;
        }
        if (this.LJI < 0) {
            this.LJI = 100;
        }
        return this.LJI + 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser> LJI() {
        /*
            r11 = this;
            X.0y0Q r0 = new X.0y0Q
            r0.<init>()
            r0.run()
            boolean r0 = r11.LJIIL
            r2 = 14
            r6 = 0
            r1 = 0
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LJIIJ()
            java.lang.String r4 = "FollowLoader-loadInternalWithSort-2"
            if (r0 != 0) goto L7a
            X.119t r2 = X.C194974119t.LJIILLIIL()
            java.lang.String r0 = r11.LJIIJ
            r2.getClass()
            java.util.List r5 = X.C194974119t.LJIJ(r0, r4, r1)
        L2a:
            java.lang.String r0 = r11.LJIIIIZZ
            X.C1842230xvm.LIZ(r0)
            int r0 = r11.LJIILIIL
            int r0 = r0 + 1
            r11.LJIILIIL = r0
        L35:
            java.lang.String r8 = "Loaders"
            java.lang.String r0 = "FollowLoader-----------:\n"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r8, r0)
            java.util.ArrayList r7 = new java.util.ArrayList
            r6 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r6)
            r7.<init>(r0)
            java.util.Iterator r4 = r5.iterator()
        L4b:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lf7
            java.lang.Object r3 = r4.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r3 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r3
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.service.model.IMContact
            if (r0 == 0) goto L78
            if (r3 == 0) goto L78
            java.lang.String r0 = r3.getDisplayName()
        L65:
            r2.append(r0)
            r2.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r8, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r7.add(r0)
            goto L4b
        L78:
            r0 = r1
            goto L65
        L7a:
            java.util.List<? extends com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition> r3 = r11.LJIIJJI
            if (r3 == 0) goto L8d
            X.0FS5 r0 = X.C0FS5.LIZ
            r0.getClass()
            java.util.List r0 = X.C0FS5.LIZJ(r4, r3, r1)
            java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r0)
            if (r5 != 0) goto L2a
        L8d:
            java.lang.String r0 = "FollowLoader-loadInternalWithSort, condition is null"
            X.C559630LqQ.LJFF(r0, r6, r6, r6, r2)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            goto L2a
        L98:
            com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LJIIJ()
            if (r0 != 0) goto Lc8
            X.119t r0 = X.C194974119t.LJIILLIIL()
            java.lang.String r4 = "FollowLoader-loadInternalWithoutSort"
            java.util.List r8 = r11.LJIIIZ()
            int r3 = r11.LJIIJ()
            java.lang.String r5 = r11.LJIIJ
            r0.getClass()
            r7 = r6
            java.util.List r5 = X.C194974119t.LJI(r3, r4, r5, r6, r7, r8)
        Lbb:
            java.lang.String r0 = r11.LJIIIIZZ
            X.C1842230xvm.LIZ(r0)
            int r0 = r11.LJIILIIL
            int r0 = r0 + 1
            r11.LJIILIIL = r0
            goto L35
        Lc8:
            java.util.List<? extends com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition> r8 = r11.LJIIJJI
            if (r8 == 0) goto Lec
            X.0FS5 r0 = X.C0FS5.LIZ
            java.lang.String r7 = "FollowLoader-loadInternalWithoutSort"
            java.util.List r10 = r11.LJIIIZ()
            if (r10 != 0) goto Lda
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
        Lda:
            int r5 = r11.LJIIJ()
            r0.getClass()
            r9 = r6
            java.util.List r0 = X.C0FS5.LIZ(r5, r6, r7, r8, r9, r10)
            java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r0)
            if (r5 != 0) goto Lbb
        Lec:
            java.lang.String r0 = "FollowLoader-loadInternalWithoutSort, condition is null"
            X.C559630LqQ.LJFF(r0, r6, r6, r6, r2)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            goto Lbb
        Lf7:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.selectpanel.FollowLoader.LJI():java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0088  */
    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser> LJII() {
        /*
            r9 = this;
            int r3 = r9.LJIIJ()
            boolean r0 = r9.LJIIL
            if (r0 == 0) goto L40
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        Ld:
            int r0 = r9.LJIILIIL
            int r0 = r0 + 1
            r9.LJIILIIL = r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "result size: "
            r1.<init>(r0)
            int r0 = r2.size()
            r1.append(r0)
            java.lang.String r0 = ", pageIndex: "
            r1.append(r0)
            int r0 = r9.LJIILIIL
            r1.append(r0)
            java.lang.String r0 = ", readPageSize: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", 0, false"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return r2
        L40:
            com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LJIIJ()
            if (r0 != 0) goto L64
            X.119t r1 = X.C194974119t.LJIILLIIL()
            java.lang.String r4 = "FollowLoader-loadMoreInternal-2"
            java.util.List r8 = r9.LJIIIZ()
            int r0 = r9.LJIILIIL
            int r7 = r3 * r0
            java.lang.String r5 = r9.LJIIJ
            r1.getClass()
            r6 = 0
            java.util.List r2 = X.C194974119t.LJI(r3, r4, r5, r6, r7, r8)
            goto Ld
        L64:
            java.util.List<? extends com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition> r6 = r9.LJIIJJI
            if (r6 == 0) goto L88
            X.0FS5 r1 = X.C0FS5.LIZ
            java.lang.String r5 = "FollowLoader-loadMoreInternal-2"
            java.util.List r8 = r9.LJIIIZ()
            if (r8 != 0) goto L76
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
        L76:
            int r0 = r9.LJIILIIL
            int r4 = r3 * r0
            r7 = 0
            r1.getClass()
            java.util.List r0 = X.C0FS5.LIZ(r3, r4, r5, r6, r7, r8)
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r0)
            if (r2 != 0) goto Ld
        L88:
            java.lang.String r2 = "FollowLoader-loadMoreInternal-2, condition is null"
            r1 = 14
            r0 = 0
            X.C559630LqQ.LJFF(r2, r0, r0, r0, r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.selectpanel.FollowLoader.LJII():java.util.List");
    }

    public FollowLoader(String str) {
        this.LJIIIIZZ = str;
    }
}
