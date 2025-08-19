package com.ss.android.ugc.aweme.openplatform.im.handler;

import X.C0LEV;
import X.C0LG1;
import X.C0LG8;
import X.C0LHN;
import X.C0LHO;
import X.C0LHP;
import X.C0LI6;
import X.C0LI7;
import X.C0LI8;
import X.C0LIC;
import X.C535900KtF;
import X.C543730LEa;
import X.C544440LGt;
import X.C544680LHr;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.openplatform.network.ShareApi;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public class IMShareHandler {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final long LIZ;
    public final long LIZIZ;
    public final C0LHN LIZJ;
    public final Function2<C0LHN, C0LHP, Unit> LIZLLL;
    public final Function2<C0LHN, C0LHP, Unit> LJ;
    public final String LJFF;
    public final Lazy LJI;
    public String LJII;

    public Object LIZJ(Activity activity, C543730LEa c543730LEa, Continuation<? super Unit> continuation) {
        throw null;
    }

    public String LJ() {
        throw null;
    }

    public int LJFF() {
        throw null;
    }

    public boolean LJI() {
        return true;
    }

    public String LIZLLL() {
        return this.LJFF;
    }

    public boolean LIZIZ() {
        String str = this.LIZJ.LIZIZ;
        if (str == null || str.length() != 0) {
            return true;
        }
        LJIIIIZZ(20002, "Params parsing error, media resource type difference you pass");
        return false;
    }

    public void LJIIIZ() {
        C0LI7 c0li7 = this.LIZJ.openExtraData;
        if (c0li7 != null) {
            c0li7.LIZ("douyin_call_other");
        }
        C0LHP c0lhp = new C0LHP();
        c0lhp.LIZ = this.LIZJ.LJFF;
        c0lhp.errorCode = 0;
        c0lhp.errorMsg = LIZ("Success", this.LJII);
        new ShareCallbackMob(this.LIZJ, this.LIZ, this.LIZIZ, C0LHO.LIZ()).LIZJ();
        LJII(0, "Success");
        this.LIZLLL.invoke(this.LIZJ, c0lhp);
    }

    public final void LJIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new IMShareHandler$share$1(this, activity, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(kotlin.coroutines.Continuation r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler$requestScopeRight$1
            if (r0 == 0) goto L20
            r4 = r6
            com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler$requestScopeRight$1 r4 = (com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler$requestScopeRight$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L2e
            if (r0 != r2) goto L26
            goto L4c
        L20:
            com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler$requestScopeRight$1 r4 = new com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler$requestScopeRight$1
            r4.<init>(r5, r6)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.String r1 = r5.LJ()
            java.lang.String r0 = "skip_scope"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L43
            X.0LEa r0 = new X.0LEa
            r0.<init>()
            return r0
        L43:
            r4.label = r2     // Catch: java.lang.Exception -> L52
            java.lang.Object r1 = r5.LJIIJ(r4)     // Catch: java.lang.Exception -> L52
            if (r1 != r3) goto L4f
            return r3
        L4c:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L52
        L4f:
            X.0LEa r1 = (X.C543730LEa) r1     // Catch: java.lang.Exception -> L52
            return r1
        L52:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.o.i.ha.ims7"
            java.lang.String r2 = "resco1ri"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0LEa r1 = new X.0LEa
            r1.<init>()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler.LJIIJJI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJIIJ(Continuation<? super C543730LEa> continuation) throws Throwable {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C0LG1 c0lg1 = new C0LG1(null, null, null, null, null);
        C0LEV c0lev = new C0LEV();
        String str = this.LIZJ.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        c0lev.LIZ(str);
        c0lg1.LJIIIZ(c0lev);
        C0LHN c0lhn = this.LIZJ;
        String str3 = c0lhn.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = c0lhn.callerPackage;
        if (str4 == null) {
            str4 = "";
        }
        c0lg1.LIZJ(new C544680LHr(str3, str4, "android"));
        C0LG8 c0lg8 = new C0LG8();
        String str5 = this.LIZJ.LIZIZ;
        if (str5 != null) {
            str2 = str5;
        }
        c0lg8.LIZIZ(str2);
        c0lg8.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(LJ()));
        c0lg1.LJII(c0lg8);
        ShareApi.LIZ.getClass();
        C0LIC.LIZ().checkPermission(c0lg1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C543730LEa>() { // from class: X.0G20
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C543730LEa t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                Continuation<C543730LEa> continuation2 = safeContinuation;
                Result.m1866constructorimpl(t2);
                continuation2.resumeWith(t2);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Continuation<C543730LEa> continuation2 = safeContinuation;
                Object objCreateFailure = ResultKt.createFailure(e);
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static String LIZ(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" extra_msg=");
            sb.append(str2);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LJII(int i, String str) {
        if (str == null) {
            str = "";
        }
        String str2 = this.LIZJ.LIZIZ;
        String strLIZIZ = C544440LGt.LIZIZ(LJFF());
        String strLIZLLL = LIZLLL();
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        eventJsonBuilderNewBuilder.addValuePair("share_way", "sdk_share");
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("client_key", str2);
        eventJsonBuilderNewBuilder.addValuePair("share_type", strLIZIZ);
        eventJsonBuilderNewBuilder.addValuePair(MiPushMessage.KEY_CONTENT, strLIZLLL);
        eventJsonBuilderNewBuilder.addValuePair("share_media_size", (Integer) 1);
        TerminalMonitor.monitorStatusRate("monitor_share_to_contacts", 1, eventJsonBuilderNewBuilder.build());
    }

    public final void LJIIIIZZ(int i, String str) {
        C0LHP c0lhp = new C0LHP();
        c0lhp.LIZ = this.LIZJ.LJFF;
        c0lhp.errorCode = i;
        c0lhp.errorMsg = LIZ(str, this.LJII);
        LJII(i, str);
        ArrayList<C0LI8> arrayList = C0LI6.LIZ;
        C0LI6.LIZ(this.LIZJ.openExtraData, i, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errCode=");
        sb.append(i);
        sb.append(", errMsg=");
        sb.append(str);
        C535900KtF.LIZJ("IM_IMShareHandler", StringBuilderCache.release(sb), null);
        this.LJ.invoke(this.LIZJ, c0lhp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IMShareHandler(long j, long j2, C0LHN request, Bundle intentBundle, Function2<? super C0LHN, ? super C0LHP, Unit> onSuccess, Function2<? super C0LHN, ? super C0LHP, Unit> onFail) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(intentBundle, "intentBundle");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = request;
        this.LIZLLL = onSuccess;
        this.LJ = onFail;
        this.LJFF = "";
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(336));
    }
}
