package com.ss.android.ugc.aweme.feed.behavior;

import X.C0XHV;
import X.C0XHY;
import X.C2077207yB;
import X.C215600lb;
import X.C409470Fuo;
import X.InterfaceC937550aOc;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.Collection;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes14.dex */
public final class FollowFeedBehaviorRecorderImpl implements InterfaceC937550aOc, CoroutineScope, CoroutineExceptionHandler {
    public static final FollowFeedBehaviorRecorderImpl a;
    public static final /* synthetic */ KProperty<Object>[] b;
    public static final C0XHY c;
    public static final C0XHY d;
    public static final Lazy e;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext context, Throwable exception) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exception, "exception");
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key<?> getKey() {
        return CoroutineExceptionHandler.Key;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
    }

    public final Keva LIZJ() {
        return c.LIZ(b[0]);
    }

    @Override // X.InterfaceC937550aOc
    public final boolean LIZLLL() {
        return LJFF((C0XHV) e.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FollowFeedBehaviorRecorderImpl.class, "mKeva", "getMKeva()Lcom/bytedance/keva/Keva;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FollowFeedBehaviorRecorderImpl.class, "followFeedBehaviorRecordKeva", "getFollowFeedBehaviorRecordKeva()Lcom/bytedance/keva/Keva;", 0);
        Reflection.property1(propertyReference1Impl2);
        b = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        a = new FollowFeedBehaviorRecorderImpl();
        c = new C0XHY("follow_feed_watch_live_repo");
        d = new C0XHY("follow_feed_behavior_repo");
        e = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(234));
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) CoroutineExceptionHandler.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return CoroutineExceptionHandler.DefaultImpls.minusKey(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineExceptionHandler.DefaultImpls.plus(this, coroutineContext);
    }

    @Override // X.InterfaceC937550aOc
    public final void LJ(C409470Fuo event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C215600lb.LIZ) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, this, null, new FollowFeedBehaviorRecorderImpl$onWatch$1(event, null), 2, null);
    }

    public final boolean LJFF(C0XHV c0xhv) {
        try {
            String string = LIZJ().getString("key_watch_live_history", "[]");
            AhaUtil.Companion.getClass();
            return c0xhv.LIZ(ArraysKt___ArraysKt.toList((C2077207yB[]) Json.INSTANCE.fromJson(string, C2077207yB[].class)));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.beh.fol73", "islivact2us", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LJI(String from) {
        Object obj;
        Intrinsics.checkNotNullParameter(from, "from");
        Pair[] pairArr = new Pair[3];
        boolean zLIZLLL = LIZLLL();
        String str = ProfileManager.VERSION;
        if (!zLIZLLL) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_live_active_user", obj);
        pairArr[1] = TuplesKt.to("from", from);
        if (!LIZJ().getBoolean("key_watch_live_once", false) && !LJFF(new C0XHV() { // from class: X.0XHW
            @Override // X.C0XHV
            public final boolean LIZ(Collection<C2077207yB> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                C561410LtI c561410LtILIZJ = DateUtils.LIZJ();
                C561410LtI c561410LtILIZ = DateUtils.LIZ(29);
                for (C2077207yB c2077207yB : items) {
                    long j = c561410LtILIZ.LIZ;
                    long j2 = c561410LtILIZJ.LIZIZ;
                    long j3 = c2077207yB.LIZ;
                    if (j <= j3 && j3 <= j2) {
                        return true;
                    }
                }
                return false;
            }
        })) {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("is_live_active_user_30", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_feed_live_active_reporter", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.behavior.FollowFeedBehaviorRecorderImpl", "com.ss.android.ugc.aweme.feed.behavior.FollowFeedBehaviorRecorderImpl", "sendActiveLiveEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineExceptionHandler.DefaultImpls.fold(this, r, function2);
    }
}
