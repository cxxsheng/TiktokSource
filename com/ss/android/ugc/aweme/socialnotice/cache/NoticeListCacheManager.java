package com.ss.android.ugc.aweme.socialnotice.cache;

import X.C14G1;
import X.C14G2;
import X.C19914312p8;
import X.C20277814Fx;
import X.C434801fr;
import X.CallableC20277914Fy;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.experiment.JsonAggregationOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFrom;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.cache.NoticeListCacheManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeCacheMemSizeOptExp;
import com.ss.android.ugc.aweme.socialnotice.settings.NoticeCacheExpiredTimeSettings;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS91S1000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public final class NoticeListCacheManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(847));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(848));
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(846));

    public static C20277814Fx LIZIZ() {
        return (C20277814Fx) LIZIZ.getValue();
    }

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.14Fz
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "NoticeListCacheManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (!z) {
                    return;
                }
                if (i != 1 && i != 2) {
                    return;
                }
                NoticeListCacheManager.LIZIZ().LIZ.clear();
                AtomicBoolean atomicBoolean = NoticeListCacheManager.LIZJ;
                atomicBoolean.set(false);
                if (!atomicBoolean.compareAndSet(false, true)) {
                    return;
                }
                Task.callInBackground(CallableC20277914Fy.a);
            }
        });
    }

    public static void LIZ(String nid) {
        Intrinsics.checkNotNullParameter(nid, "nid");
        C14G1.LIZ(new ALambdaS91S1000000_40(nid, 6));
    }

    public static void LIZJ(final int i, final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (NoticeCacheMemSizeOptExp.LIZ() && C19914312p8.LIZ(i)) {
            LIZIZ().LIZ(i);
            ((C14G2) LIZ.getValue()).LIZ(i);
        } else {
            if (!NoticeCacheMemSizeOptExp.LIZ()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = C434801fr.LIZ("notice_list_cache_expired", true).getLong("notice_list_store_time", -1L);
                if (j != -1 && jCurrentTimeMillis - j > ((Number) NoticeCacheExpiredTimeSettings.LIZ.getValue()).intValue() * 24 * 60 * 60 * 1000) {
                    LIZIZ().LIZ.clear();
                    LIZ.getValue().getClass();
                    C434801fr.LIZ("notice_list_cache", true).clear();
                }
            }
            NoticeResponse noticeResponseLIZIZ = LIZIZ().LIZIZ(i);
            if (noticeResponseLIZIZ != null) {
                callback.invoke(noticeResponseLIZIZ);
                return;
            }
            ((NoticeCacheRefreshController) LIZLLL.getValue()).LIZ(new Runnable() { // from class: X.14G0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    callback.invoke(NoticeListCacheManager.LIZIZ().LIZIZ(i));
                }
            });
            if (!LIZJ.compareAndSet(false, true)) {
                return;
            }
            Task.callInBackground(CallableC20277914Fy.a);
            return;
        }
        callback.invoke(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZLLL(final int i, final NoticeResponse noticeResponse, final NoticeFrom noticeFrom) {
        T tFromJson;
        Intrinsics.checkNotNullParameter(noticeFrom, "noticeFrom");
        if (noticeResponse == null) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (!JsonAggregationOptAB.LIZ()) {
            try {
                tFromJson = GsonUtil.fromJson(GsonUtil.toJson(noticeResponse), NoticeResponse.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ca.not41", "sto1notli", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                tFromJson = 0;
            }
            objectRef.element = tFromJson;
        }
        Task.callInBackground(new Callable() { // from class: X.14Fv
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                T tFromJson2;
                if (JsonAggregationOptAB.LIZ()) {
                    Ref.ObjectRef<NoticeResponse> objectRef2 = objectRef;
                    try {
                        tFromJson2 = GsonUtil.fromJson(GsonUtil.toJson(noticeResponse), NoticeResponse.class);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.soc.ca.NoticeListCacheManager$storeNoticeList$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e2);
                        tFromJson2 = 0;
                    }
                    objectRef2.element = tFromJson2;
                }
                NoticeResponse noticeResponse2 = objectRef.element;
                if (noticeResponse2 != null) {
                    int i2 = i;
                    NoticeFrom noticeFrom2 = noticeFrom;
                    List<BaseNotice> list = noticeResponse2.items;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            ((BaseNotice) it.next()).noticeFrom = noticeFrom2.getFrom();
                        }
                    }
                    ((C14G2) NoticeListCacheManager.LIZ.getValue()).LIZJ(i2, noticeResponse2);
                    NoticeListCacheManager.LIZIZ().LIZJ(i2, noticeResponse2);
                }
                return Unit.INSTANCE;
            }
        });
        C434801fr.LIZ("notice_list_operation_record", true).clear();
        if (NoticeCacheMemSizeOptExp.LIZ()) {
            Keva kevaLIZ = C434801fr.LIZ("notice_list_cache_expired", true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notice_list_store_time_");
            sb.append(i);
            kevaLIZ.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
            return;
        }
        C434801fr.LIZ("notice_list_cache_expired", true).storeLong("notice_list_store_time", System.currentTimeMillis());
    }
}
