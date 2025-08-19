package com.ss.android.ugc.aweme.contact.service;

import X.C0G0B;
import X.C1381380lwT;
import X.C19440310us;
import X.C821200W3f;
import X.InterfaceC1161740gED;
import X.InterfaceC19440810ux;
import Y.AActionS583S0100000_19;
import Y.ACallableS406S0100000_19;
import Y.AConsumerS125S0100000_38;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ContactListServiceImpl implements InterfaceC1161740gED {
    public static final ContactListServiceImpl LIZ = new ContactListServiceImpl();

    @Override // X.InterfaceC1161740gED
    public final String LIZIZ(String str) {
        String strLIZ = C19440310us.LIZ(str);
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // X.InterfaceC1161740gED
    public final void LIZLLL(final Function1<? super Boolean, Unit> function1) {
        if (C1381380lwT.LIZ()) {
            C19440310us.LIZLLL(new InterfaceC19440810ux() { // from class: X.10uu
                @Override // X.InterfaceC19440810ux
                public final void LIZ(boolean z) {
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.valueOf(z));
                    }
                }
            }, false);
        } else {
            function1.invoke(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC1161740gED
    public final void LIZ(C821200W3f params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Observable observableFromCallable = Observable.fromCallable(new ACallableS406S0100000_19(params, 27));
        Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
        C0G0B.LIZ(observableFromCallable).doOnTerminate(new AActionS583S0100000_19(params, 98)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS903S0100000_19(params, 439), 36), new AConsumerS125S0100000_38((Function1) new ALambdaS903S0100000_19(params, 440), 36), new Action() { // from class: X.10uw
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS903S0100000_19(params, 441), 36));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    @Override // X.InterfaceC1161740gED
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C968110bBu LIZJ(java.lang.String r5) {
        /*
            r4 = this;
            if (r5 == 0) goto Ld
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto Ld
            r0 = 0
        L9:
            r3 = 0
            if (r0 == 0) goto Lf
            return r3
        Ld:
            r0 = 1
            goto L9
        Lf:
            java.lang.String r0 = "ContactsKit.getContactBeanMap"
            X.C194855115e.LIZ(r0)
            java.lang.String r2 = "getContactBeanMap: config is invalid!!"
            boolean r0 = com.bytedance.contactsKit.internal.util.CommonUtilsKt.LIZ()
            if (r0 != 0) goto L4b
            X.C194855115e.LIZIZ(r2)
            X.115g r0 = X.C194857115g.LIZJ
            com.bytedance.contactsKit.service.param.ContactsInitParams r0 = r0.LIZ()
            if (r0 == 0) goto L49
            java.lang.Boolean r1 = r0.LIZJ
        L29:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6c
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        L35:
            java.lang.Object r0 = r0.get(r5)
            X.10ut r0 = (X.C19440410ut) r0
            if (r0 == 0) goto L48
            X.0bBu r3 = new X.0bBu
            java.lang.String r2 = r0.LIZ
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = r0.LIZJ
            r3.<init>(r2, r1, r0)
        L48:
            return r3
        L49:
            r1 = r3
            goto L29
        L4b:
            boolean r0 = com.bytedance.contactsKit.internal.util.CommonUtilsKt.LIZJ()
            if (r0 != 0) goto L56
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            goto L35
        L56:
            com.bytedance.contactsKit.internal.cache.UserContactRelatedStorage r0 = X.C19440910uy.LIZ
            if (r0 == 0) goto L67
            java.lang.Object r1 = r0.LIZJ
            monitor-enter(r1)
            java.util.Map<java.lang.String, X.10ut> r0 = r0.LIZ     // Catch: java.lang.Throwable -> L72
            java.util.Map r0 = kotlin.collections.MapsKt.toMap(r0)     // Catch: java.lang.Throwable -> L72
            monitor-exit(r1)
            if (r0 == 0) goto L67
            goto L35
        L67:
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            goto L35
        L6c:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r2)
            throw r0
        L72:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.contact.service.ContactListServiceImpl.LIZJ(java.lang.String):X.0bBu");
    }
}
