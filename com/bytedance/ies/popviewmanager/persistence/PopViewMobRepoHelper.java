package com.bytedance.ies.popviewmanager.persistence;

import X.AbstractC792390Uvy;
import X.C19527511Li;
import X.C792380Uvx;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.IExceptionHandlerKt;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class PopViewMobRepoHelper {
    public static boolean LIZIZ;
    public static final AbstractC792390Uvy LJ;
    public static final PopViewMobRepoHelper LIZ = new PopViewMobRepoHelper();
    public static final Gson LIZJ = new Gson();
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);

    public static void LIZJ() {
        if (!LIZIZ) {
            LIZIZ = true;
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PopViewMobRepoHelper$tryMobLastLaunchWhenFirstTrigger$1(null), 2, null);
        }
    }

    static {
        AbstractC792390Uvy abstractC792390UvyInvoke;
        PopViewManager.LIZ.getClass();
        Function1<String, AbstractC792390Uvy> function1 = PopViewManager.LIZIZ().LJIIZILJ;
        if (function1 != null) {
            abstractC792390UvyInvoke = function1.invoke("popview_mob_disk_repo");
        } else {
            abstractC792390UvyInvoke = null;
        }
        LJ = abstractC792390UvyInvoke;
    }

    public static void LIZIZ(LastLaunchMobScene mobScene) {
        Intrinsics.checkNotNullParameter(mobScene, "mobScene");
        AbstractC792390Uvy abstractC792390Uvy = LJ;
        if (abstractC792390Uvy == null) {
            return;
        }
        AtomicBoolean atomicBoolean = LIZLLL;
        if (!atomicBoolean.get()) {
            C19527511Li.LIZ(new ALambdaS835S0100000_4(mobScene, 70));
            synchronized (atomicBoolean) {
                if (!atomicBoolean.get()) {
                    Map<String, ?> all = ((C792380Uvx) abstractC792390Uvy).LIZ.getAll();
                    Intrinsics.checkNotNull(all);
                    ((C792380Uvx) abstractC792390Uvy).LIZ.clear();
                    atomicBoolean.set(true);
                    LIZ.getClass();
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PopViewMobRepoHelper$mobLastLaunchMsg$1(all, null), 2, null);
                }
            }
        }
    }

    public static void LIZ(String key, Map value) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ(LastLaunchMobScene.FirstStore);
        try {
            AbstractC792390Uvy abstractC792390Uvy = LJ;
            if (abstractC792390Uvy != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show_");
                sb.append(key);
                String key2 = StringBuilderCache.release(sb);
                String json = LIZJ.toJson(value);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                Intrinsics.checkNotNullParameter(key2, "key");
                ((C792380Uvx) abstractC792390Uvy).LIZ.storeString(key2, json);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.per2.PopViewMobRepoHelper", "storePopViewShowMsg", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            IExceptionHandlerKt.LIZIZ("storePopViewShowMsg", thM1869exceptionOrNullimpl, true);
        }
    }
}
