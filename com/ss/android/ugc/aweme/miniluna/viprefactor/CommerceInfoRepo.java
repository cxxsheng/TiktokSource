package com.ss.android.ugc.aweme.miniluna.viprefactor;

import X.C102S;
import X.C21712719rW;
import X.C2188271Adq;
import X.C2201091AyW;
import X.InterfaceC2195191Ap0;
import Y.AActionS420S0200000_46;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import com.ss.android.ugc.aweme.miniluna.viprefactor.api.CommerceInfoApi;
import com.ss.android.ugc.aweme.miniluna.viprefactor.api.CommerceInfoRequest;
import com.ss.android.ugc.aweme.miniluna.viprefactor.api.CommerceInfoResponse;
import com.ss.android.ugc.aweme.miniluna.viprefactor.db.CommerceInfoActivityFreeEntity;
import com.ss.android.ugc.aweme.miniluna.viprefactor.db.CommerceInfoMemberShipEntity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS68S0210000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class CommerceInfoRepo {
    public static final Lazy<CommerceInfoRepo> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(399));
    public static final List<String> LJIIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"membership", "activity_free_vip", "offers"});
    public CommerceInfoMemberShipEntity LIZIZ;
    public CommerceInfoActivityFreeEntity LIZJ;
    public String LIZLLL;
    public boolean LJFF;
    public long LJI;
    public final Set<InterfaceC2195191Ap0> LIZ = new LinkedHashSet();
    public final CompositeDisposable LJ = new CompositeDisposable();
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 865));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy((CommerceInfoRepo$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CommerceInfoRepo$mainHandler$2_invoke");
            return transmitHandler;
        }
    });

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commerce_info_");
        sb.append(AccountProxyService.get().userService().getCurSecUserId());
        return StringBuilderCache.release(sb);
    }

    public final CommerceInfoMemberShipEntity LIZ() throws JSONException {
        Long lValueOf;
        Long expireDate;
        CommerceInfoMemberShipEntity commerceInfoMemberShipEntity = this.LIZIZ;
        if (commerceInfoMemberShipEntity != null && (expireDate = commerceInfoMemberShipEntity.getExpireDate()) != null) {
            lValueOf = Long.valueOf(expireDate.longValue() * 1000);
        } else {
            lValueOf = null;
        }
        CommerceInfoMemberShipEntity commerceInfoMemberShipEntity2 = this.LIZIZ;
        if (commerceInfoMemberShipEntity2 != null && Intrinsics.areEqual(commerceInfoMemberShipEntity2.isVip(), Boolean.TRUE) && lValueOf != null && C102S.LIZ() - lValueOf.longValue() > 600000) {
            new C21712719rW("CommerceInfoRepo").LIZJ("expired over 300 seconds, force refresh", null);
            this.LIZIZ = null;
            LJFF(this, LJIIJ, true, 4);
        }
        return this.LIZIZ;
    }

    public CommerceInfoRepo() {
        boolean z;
        Object objCreateFailure;
        Lazy lazy = MusicKVUtils.LIZ;
        Object objLIZLLL = MusicKVUtils.LIZLLL(LIZIZ(), "");
        if (((String) objLIZLLL).length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str = (String) (z ? objLIZLLL : null);
        this.LIZLLL = str;
        if (str != null) {
            try {
                Lazy lazy2 = JSONUtil.LIZ;
                Object objFromJson = JSONUtil.LIZIZ().fromJson(str, CommerceInfoResponse.class);
                ((CommerceInfoResponse) objFromJson).setRawResponse(null);
                CommerceInfoResponse commerceInfoResponse = (CommerceInfoResponse) objFromJson;
                Intrinsics.checkNotNull(commerceInfoResponse);
                LIZJ(commerceInfoResponse, false);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.viprefactor.CommerceInfoRepo", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C21712719rW c21712719rW = new C21712719rW("CommerceInfoRepo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init lastCachedRepsonse failed,");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
                Lazy lazy3 = MusicKVUtils.LIZ;
                MusicKVUtils.LJI("", LIZIZ());
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public final void LIZLLL(CommerceInfoActivityFreeEntity commerceInfoActivityFreeEntity) {
        CommerceInfoActivityFreeEntity commerceInfoActivityFreeEntity2 = this.LIZJ;
        if (!Intrinsics.areEqual(commerceInfoActivityFreeEntity2, commerceInfoActivityFreeEntity)) {
            Iterator<T> it = this.LIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC2195191Ap0) it.next()).LIZIZ(commerceInfoActivityFreeEntity, commerceInfoActivityFreeEntity2);
            }
        }
    }

    public final void LJII(CommerceInfoMemberShipEntity commerceInfoMemberShipEntity) throws JSONException {
        Long lValueOf;
        Long expireDate;
        this.LIZIZ = commerceInfoMemberShipEntity;
        CommerceInfoMemberShipEntity commerceInfoMemberShipEntityLIZ = LIZ();
        if (commerceInfoMemberShipEntityLIZ != null && (expireDate = commerceInfoMemberShipEntityLIZ.getExpireDate()) != null) {
            lValueOf = Long.valueOf(expireDate.longValue() * 1000);
        } else {
            lValueOf = null;
        }
        if (LIZ() != null && lValueOf != null) {
            CommerceInfoMemberShipEntity commerceInfoMemberShipEntityLIZ2 = LIZ();
            if (commerceInfoMemberShipEntityLIZ2 != null && Intrinsics.areEqual(commerceInfoMemberShipEntityLIZ2.isVip(), Boolean.FALSE)) {
                new C21712719rW("CommerceInfoRepo").LIZJ("!vip no need set expire", null);
                return;
            }
            long jAbs = Math.abs(lValueOf.longValue() - this.LJI);
            C21712719rW c21712719rW = new C21712719rW("CommerceInfoRepo");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("expire tieme diff ");
            sb.append(jAbs);
            c21712719rW.LIZJ(StringBuilderCache.release(sb), null);
            if (jAbs < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                new C21712719rW("CommerceInfoRepo").LIZJ("too close, ignore", null);
                return;
            }
            long jAbs2 = Math.abs(RangesKt___RangesKt.coerceAtLeast(lValueOf.longValue() - C102S.LIZ(), -60000L)) + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            QmiHandler.removeCallbacks2((Handler) this.LJIIIIZZ.getValue(), (Runnable) this.LJII.getValue());
            ((Handler) this.LJIIIIZZ.getValue()).postDelayed((Runnable) this.LJII.getValue(), jAbs2);
            C21712719rW c21712719rW2 = new C21712719rW("CommerceInfoRepo");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("post expire refreshTask, delay: ");
            sb2.append(jAbs2);
            c21712719rW2.LIZJ(StringBuilderCache.release(sb2), null);
            this.LJI = lValueOf.longValue();
            return;
        }
        new C21712719rW("CommerceInfoRepo").LIZJ(" config == null || expireMs == null ", null);
    }

    public static void LJI(Throwable th, List list) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", C2188271Adq.LIZ(0, th));
        jSONObject.put("errorMessage", C2188271Adq.LIZIZ("get commerce info failed", th));
        jSONObject.put("includes", list);
        EventCenter.enqueueEvent(new Event("app.onCommerceInfoUpdated", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    public final void LJ(CommerceInfoMemberShipEntity commerceInfoMemberShipEntity, boolean z) throws JSONException {
        CommerceInfoMemberShipEntity commerceInfoMemberShipEntityLIZ = LIZ();
        C21712719rW c21712719rW = new C21712719rW("CommerceInfoRepo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processMemberShip, isSame:");
        sb.append(!Intrinsics.areEqual(commerceInfoMemberShipEntityLIZ, commerceInfoMemberShipEntity));
        sb.append(", fromExpire: ");
        sb.append(z);
        c21712719rW.LIZJ(StringBuilderCache.release(sb), null);
        if (!Intrinsics.areEqual(commerceInfoMemberShipEntityLIZ, commerceInfoMemberShipEntity) || z) {
            Iterator<InterfaceC2195191Ap0> it = this.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(commerceInfoMemberShipEntity, commerceInfoMemberShipEntityLIZ, z);
            }
        }
    }

    public final void LIZJ(CommerceInfoResponse commerceInfoResponse, boolean z) throws JSONException {
        Boolean boolIsVip;
        Long expireDate;
        String endDate;
        String latestApplyDate;
        String rawResponse = commerceInfoResponse.getRawResponse();
        if (rawResponse != null) {
            this.LIZLLL = rawResponse;
            Lazy lazy = MusicKVUtils.LIZ;
            MusicKVUtils.LJI(rawResponse, LIZIZ());
        }
        CommerceInfoMemberShipEntity commerceInfoMemberShipEntityLIZ = LIZ();
        CommerceInfoActivityFreeEntity commerceInfoActivityFreeEntity = this.LIZJ;
        C21712719rW c21712719rW = new C21712719rW("CommerceInfoRepo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new memberShip received: ");
        sb.append(commerceInfoResponse.getMemberShip());
        sb.append(", isVip:");
        CommerceInfoMemberShipEntity memberShip = commerceInfoResponse.getMemberShip();
        if (memberShip != null) {
            boolIsVip = memberShip.isVip();
        } else {
            boolIsVip = null;
        }
        sb.append(boolIsVip);
        sb.append(", expireDate: ");
        CommerceInfoMemberShipEntity memberShip2 = commerceInfoResponse.getMemberShip();
        if (memberShip2 != null) {
            expireDate = memberShip2.getExpireDate();
        } else {
            expireDate = null;
        }
        sb.append(expireDate);
        c21712719rW.LIZJ(StringBuilderCache.release(sb), null);
        CommerceInfoMemberShipEntity memberShip3 = commerceInfoResponse.getMemberShip();
        if (memberShip3 != null) {
            LJII(memberShip3);
        }
        C21712719rW c21712719rW2 = new C21712719rW("CommerceInfoRepo");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("new activityFreeVip received: ");
        sb2.append(commerceInfoResponse.getActivityFreeVip());
        sb2.append(", endTime: ");
        CommerceInfoActivityFreeEntity activityFreeVip = commerceInfoResponse.getActivityFreeVip();
        if (activityFreeVip != null) {
            endDate = activityFreeVip.getEndDate();
        } else {
            endDate = null;
        }
        sb2.append(endDate);
        sb2.append(", lastApplyDate: ");
        CommerceInfoActivityFreeEntity activityFreeVip2 = commerceInfoResponse.getActivityFreeVip();
        if (activityFreeVip2 != null) {
            latestApplyDate = activityFreeVip2.getLatestApplyDate();
        } else {
            latestApplyDate = null;
        }
        sb2.append(latestApplyDate);
        c21712719rW2.LIZJ(StringBuilderCache.release(sb2), null);
        CommerceInfoActivityFreeEntity activityFreeVip3 = commerceInfoResponse.getActivityFreeVip();
        if (activityFreeVip3 != null) {
            this.LIZJ = activityFreeVip3;
        }
        LJ(commerceInfoMemberShipEntityLIZ, z);
        LIZLLL(commerceInfoActivityFreeEntity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [T, io.reactivex.disposables.Disposable] */
    public static void LJFF(final CommerceInfoRepo commerceInfoRepo, final List includes, final boolean z, int i) {
        final boolean z2 = false;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        commerceInfoRepo.getClass();
        Intrinsics.checkNotNullParameter(includes, "includes");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CommerceInfoApi.LIZ.getClass();
        Observable observableRetryWhen = CommerceInfoApi.Companion.LIZIZ.getValue().getMyCommerceInfo(new CommerceInfoRequest(includes)).map(new AFunctionS477S0100000_46(new ALambdaS68S0210000_46(commerceInfoRepo, (CommerceInfoRepo) z2, (boolean) includes, (List<String>) 8), 28)).retryWhen(new C2201091AyW(3));
        Intrinsics.checkNotNullExpressionValue(observableRetryWhen, "retryWhen(...)");
        Observable observableObserveOn = observableRetryWhen.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        ?? Subscribe = observableObserveOn.doOnSubscribe(new AConsumerS133S0100000_46((Function1) new Function1<Disposable, Unit>() { // from class: com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo$requestCommerceInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Disposable disposable) throws JSONException {
                C21712719rW c21712719rW = new C21712719rW("CommerceInfoRepo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestCommerceInfo start, fromExpire:");
                sb.append(z);
                c21712719rW.LIZJ(StringBuilderCache.release(sb), null);
                return Unit.INSTANCE;
            }
        }, 98)).doFinally(new AActionS420S0200000_46(objectRef, commerceInfoRepo, 1)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(commerceInfoRepo, z, 15), 98), new AConsumerS133S0100000_46((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo$requestCommerceInfo$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                String message;
                Throwable th2 = th;
                C21712719rW c21712719rW = new C21712719rW("CommerceInfoRepo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestCommerceInfo failed, fromExpire:");
                sb.append(z);
                sb.append(',');
                Throwable cause = th2.getCause();
                if (cause != null) {
                    message = cause.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, th2);
                if (z2) {
                    CommerceInfoRepo commerceInfoRepo2 = commerceInfoRepo;
                    List<String> list = includes;
                    try {
                        Intrinsics.checkNotNull(th2);
                        commerceInfoRepo2.getClass();
                        CommerceInfoRepo.LJI(th2, list);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.min4.viprefactor.CommerceInfoRepo$requestCommerceInfo$5", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                    }
                }
                if (z) {
                    CommerceInfoRepo commerceInfoRepo3 = commerceInfoRepo;
                    commerceInfoRepo3.LJ(commerceInfoRepo3.LIZ(), true);
                }
                return Unit.INSTANCE;
            }
        }, 98));
        objectRef.element = Subscribe;
        commerceInfoRepo.LJ.add(Subscribe);
        T element = objectRef.element;
        Intrinsics.checkNotNullExpressionValue(element, "element");
    }
}
