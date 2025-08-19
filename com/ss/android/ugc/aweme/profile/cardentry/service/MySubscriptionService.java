package com.ss.android.ugc.aweme.profile.cardentry.service;

import O.O;
import X.C115A;
import X.InterfaceC19407610pb;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes33.dex */
public final class MySubscriptionService implements InterfaceC19407610pb {
    public static final /* synthetic */ int h = 0;
    public boolean c;
    public C115A d;
    public IProfileCardEntryView e;
    public boolean f;
    public final Map<String, Long> a = new ConcurrentHashMap();
    public final Map<String, Long> b = new ConcurrentHashMap();
    public String g = "";

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    public MySubscriptionService() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("my_subscription_info");
        sb.append('_');
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        ((ConcurrentHashMap) this.a).clear();
        Map<String, ?> all = repo.getAll();
        Intrinsics.checkNotNull(all);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            Object value = entry.getValue();
            if ((value instanceof Long) && value != null) {
                ((ConcurrentHashMap) this.a).put(entry.getKey(), value);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("my_subscription_info_notice");
        sb2.append('_');
        sb2.append(AccountProxyService.userService().getCurUserId());
        Keva repo2 = Keva.getRepo(StringBuilderCache.release(sb2));
        ((ConcurrentHashMap) this.b).clear();
        Map<String, ?> all2 = repo2.getAll();
        Intrinsics.checkNotNull(all2);
        for (Map.Entry<String, ?> entry2 : all2.entrySet()) {
            Object value2 = entry2.getValue();
            if ((value2 instanceof Long) && value2 != null) {
                ((ConcurrentHashMap) this.b).put(entry2.getKey(), value2);
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.cardentry.service.MySubscriptionService$1", f = "MySubscriptionService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.cardentry.service.MySubscriptionService$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MySubscriptionService.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MySubscriptionService.this.LIZIZ();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static C115A LIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (C115A) GsonUtil.fromJson(str, C115A.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.se.mys", "gsub4fcard", "java/lang/Exception", ProfileManager.VERSION);
            PandaLog.LIZLLL("MySubscriptionCardService", O.C("card data invalid: ", e.getMessage()));
            return null;
        }
    }

    public final boolean LJ(C115A c115a) {
        if (c115a == null || c115a.LIZ() == null || c115a.LIZLLL() == 0 || c115a.LIZJ() == 0) {
            return false;
        }
        if (((ConcurrentHashMap) this.a).containsKey(c115a.LIZ())) {
            Object obj = ((ConcurrentHashMap) this.a).get(c115a.LIZ());
            Intrinsics.checkNotNull(obj);
            if (((Number) obj).longValue() >= c115a.LIZJ()) {
                return false;
            }
        }
        return true;
    }

    public final void LIZLLL(IProfileCardEntryView iProfileCardEntryView, C115A c115a) {
        if (iProfileCardEntryView != null && iProfileCardEntryView.getPointVisible() && c115a != null && c115a.LIZ() != null) {
            ((ConcurrentHashMap) this.a).put(c115a.LIZ(), Long.valueOf(c115a.LIZLLL()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("my_subscription_info");
            sb.append('_');
            sb.append(AccountProxyService.userService().getCurUserId());
            Keva.getRepo(StringBuilderCache.release(sb)).storeLong(c115a.LIZ(), c115a.LIZLLL());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    @Override // X.InterfaceC19407610pb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC19408910po LIZJ(X.C19408410pj r13, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r14, androidx.fragment.app.FragmentActivity r15) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.cardentry.service.MySubscriptionService.LIZJ(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, androidx.fragment.app.FragmentActivity):X.10po");
    }
}
