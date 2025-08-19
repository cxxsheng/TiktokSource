package com.ss.android.ugc.aweme.openplatform.commonability.handler;

import X.C0LEV;
import X.C0LG1;
import X.C0LG2;
import X.C0LG6;
import X.C0LG8;
import X.C0LGA;
import X.C535900KtF;
import X.C543730LEa;
import X.C544540LHd;
import X.C544600LHj;
import X.C544620LHl;
import X.InterfaceC544550LHe;
import X.InterfaceC544590LHi;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AbilityHandlerImpl implements InterfaceC544590LHi {
    public final Context LIZ;
    public final C544620LHl LIZIZ;
    public final C544600LHj LIZJ;
    public final String LIZLLL;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl", f = "AbilityHandlerImpl.kt", i = {0}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "requestCheckPermission", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl$requestCheckPermission$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbilityHandlerImpl.this.requestCheckPermission(null, this);
        }
    }

    @Override // X.InterfaceC544590LHi
    public final C544620LHl LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC544590LHi
    public final Context getContext() {
        return this.LIZ;
    }

    @Override // X.InterfaceC544590LHi
    public final C544600LHj getRequest() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC544590LHi
    public final boolean LIZJ() {
        String str = this.LIZJ.LIZLLL;
        if (str != null && str.length() != 0) {
            return true;
        }
        C535900KtF.LJ(this.LIZLLL, "clientKey is empty");
        this.LIZIZ.LIZ(20002, "clientKey is empty", null);
        return false;
    }

    @Override // X.InterfaceC544590LHi
    public final String getScope() {
        int i = this.LIZJ.LIZIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "";
                    }
                    return "not_check_scope";
                }
                return "jump.profile.video_selection";
            }
            return "jump.im.conversation";
        }
        return "jump.profile";
    }

    @Override // X.InterfaceC544590LHi
    public final C0LG1 LIZ() {
        C0LG1 c0lg1 = new C0LG1(null, null, null, null, null);
        C0LEV c0lev = new C0LEV();
        c0lev.LIZ(this.LIZJ.LIZLLL);
        c0lg1.LJIIIZ(c0lev);
        if (!Intrinsics.areEqual(getScope(), "not_check_scope")) {
            C0LG8 c0lg8 = new C0LG8();
            c0lg8.LIZIZ(this.LIZJ.LIZLLL);
            c0lg8.LIZJ(CollectionsKt__CollectionsKt.mutableListOf(getScope()));
            c0lg1.LJII(c0lg8);
        }
        return c0lg1;
    }

    @Override // X.InterfaceC544590LHi
    public final boolean LJFF() {
        boolean z;
        C543730LEa c543730LEa;
        Integer numLIZ;
        String strLIZIZ;
        C0LG2 c0lg2LJ;
        C0LGA c0lgaLJI;
        C0LG2 c0lg2LJ2;
        C0LGA c0lgaLJI2;
        C0LG2 c0lg2LJ3;
        C0LGA c0lgaLJI3;
        C0LG6 c0lg6LJ;
        Map<String, Boolean> mapLIZ;
        Integer numLIZ2;
        String strLIZIZ2;
        String strLIZIZ3;
        C543730LEa c543730LEa2 = this.LIZIZ.LJIIJ;
        if (c543730LEa2 == null) {
            C535900KtF.LJ(this.LIZLLL, "checkPermissionResponse is null");
            this.LIZIZ.LIZ(20001, "Unknown", null);
            return false;
        }
        Integer numLIZ3 = c543730LEa2.LIZ();
        if (numLIZ3 != null && numLIZ3.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String str = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkPermissionResponse errCode=");
            C543730LEa c543730LEa3 = this.LIZIZ.LJIIJ;
            if (c543730LEa3 != null) {
                numLIZ2 = c543730LEa3.LIZ();
            } else {
                numLIZ2 = null;
            }
            sb.append(numLIZ2);
            sb.append(" errMsg=");
            C543730LEa c543730LEa4 = this.LIZIZ.LJIIJ;
            if (c543730LEa4 != null) {
                strLIZIZ2 = c543730LEa4.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            sb.append(strLIZIZ2);
            C535900KtF.LJ(str, StringBuilderCache.release(sb));
            C544620LHl c544620LHl = this.LIZIZ;
            C543730LEa c543730LEa5 = c544620LHl.LJIIJ;
            if (c543730LEa5 == null || (strLIZIZ3 = c543730LEa5.LIZIZ()) == null) {
                strLIZIZ3 = "";
            }
            c544620LHl.LIZ(20003, strLIZIZ3, null);
            return false;
        }
        if (Intrinsics.areEqual(getScope(), "not_check_scope") || ((c543730LEa = this.LIZIZ.LJIIJ) != null && (c0lg2LJ3 = c543730LEa.LJ()) != null && (c0lgaLJI3 = c0lg2LJ3.LJI()) != null && (c0lg6LJ = c0lgaLJI3.LJ()) != null && (mapLIZ = c0lg6LJ.LIZ()) != null && Intrinsics.areEqual(mapLIZ.get(getScope()), Boolean.TRUE))) {
            return true;
        }
        String str2 = this.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scope=");
        sb2.append(getScope());
        sb2.append(" errCode=");
        C543730LEa c543730LEa6 = this.LIZIZ.LJIIJ;
        if (c543730LEa6 != null && (c0lg2LJ2 = c543730LEa6.LJ()) != null && (c0lgaLJI2 = c0lg2LJ2.LJI()) != null) {
            numLIZ = c0lgaLJI2.LIZ();
        } else {
            numLIZ = null;
        }
        sb2.append(numLIZ);
        sb2.append(" errMsg=");
        C543730LEa c543730LEa7 = this.LIZIZ.LJIIJ;
        if (c543730LEa7 != null && (c0lg2LJ = c543730LEa7.LJ()) != null && (c0lgaLJI = c0lg2LJ.LJI()) != null) {
            strLIZIZ = c0lgaLJI.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb2.append(strLIZIZ);
        C535900KtF.LJ(str2, StringBuilderCache.release(sb2));
        C544620LHl c544620LHl2 = this.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Not enough permissions to operation., not scope=");
        sb3.append(getScope());
        c544620LHl2.LIZ(20003, StringBuilderCache.release(sb3), null);
        return false;
    }

    @Override // X.InterfaceC544590LHi
    public final Object LJ(Continuation<? super Unit> continuation) {
        C535900KtF.LJ(this.LIZLLL, "not support");
        this.LIZIZ.LIZ(20025, "capability unavailable", null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    @Override // X.InterfaceC544590LHi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object requestCheckPermission(X.C0LG1 r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl.AnonymousClass1
            if (r0 == 0) goto L24
            r5 = r8
            com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl$requestCheckPermission$1 r5 = (com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L32
            if (r0 != r3) goto L2a
            java.lang.Object r5 = r5.L$0
            com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl r5 = (com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl) r5
            goto L4c
        L24:
            com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl$requestCheckPermission$1 r5 = new com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl$requestCheckPermission$1
            r5.<init>(r8)
            goto L12
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L5a
            com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl$requestCheckPermission$checkPermission$1 r1 = new com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl$requestCheckPermission$checkPermission$1     // Catch: java.lang.Exception -> L5a
            r0 = 0
            r1.<init>(r7, r0)     // Catch: java.lang.Exception -> L5a
            r5.L$0 = r6     // Catch: java.lang.Exception -> L5a
            r5.label = r3     // Catch: java.lang.Exception -> L5a
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)     // Catch: java.lang.Exception -> L5a
            if (r1 != r4) goto L4a
            return r4
        L4a:
            r5 = r6
            goto L4f
        L4c:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L58
        L4f:
            X.0LEa r1 = (X.C543730LEa) r1     // Catch: java.lang.Exception -> L58
            X.0LHl r0 = r5.LIZIZ
            r0.LJIIJ = r1
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L58:
            r4 = move-exception
            goto L5c
        L5a:
            r4 = move-exception
            r5 = r6
        L5c:
            java.lang.String r3 = "c.s.a.u.aw.o.com24.ha.abi8"
            java.lang.String r2 = "rechpe"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = r5.LIZLLL
            X.C535900KtF.LIZLLL(r0, r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.commonability.handler.AbilityHandlerImpl.requestCheckPermission(X.0LG1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public AbilityHandlerImpl(Context context, C544620LHl abilityParam, C544600LHj request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(abilityParam, "abilityParam");
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = context;
        this.LIZIZ = abilityParam;
        this.LIZJ = request;
        this.LIZLLL = "AbilityHandlerImpl";
    }

    @Override // X.InterfaceC544590LHi
    public final Object LIZLLL(String str, List list, InterfaceC544550LHe interfaceC544550LHe, ContinuationImpl continuationImpl) {
        return C544540LHd.LIZ(str, list, interfaceC544550LHe, continuationImpl);
    }
}
