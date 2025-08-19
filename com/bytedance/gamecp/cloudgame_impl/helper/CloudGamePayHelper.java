package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AnonymousClass1258;
import X.C124M;
import X.C124W;
import X.C12CK;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C197371123y;
import X.C197411125m;
import X.C19872312iM;
import X.C1EWE;
import X.InterfaceC197421125w;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePayHelper;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS77S2100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CloudGamePayHelper {
    public Context LIZ;
    public String LIZIZ;
    public String LIZJ;
    public C124M LIZLLL;
    public C124W LJ;
    public CompositeDisposable LJFF;
    public Function3<? super String, ? super Integer, ? super String, Unit> LJI;
    public Function2<? super String, ? super Function2<? super Boolean, ? super String, Unit>, Unit> LJII;
    public String LJIIIIZZ;
    public C197411125m LJIIIZ;
    public AnonymousClass1258 LJIIJ;
    public String LJIIJJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PayErrorCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PayErrorCode[] $VALUES;
        public static final PayErrorCode ERROR_LIMIT;
        public static final PayErrorCode ERROR_NETWORK;
        public static final PayErrorCode ERROR_PARAMETER;
        public static final PayErrorCode ERROR_PAY_CANCEL;
        public static final PayErrorCode ERROR_PAY_NOT_ENOUGH_MONEY;
        public static final PayErrorCode ERROR_PAY_TIME_OUT;
        public static final PayErrorCode ERROR_REQUEST_PARAMETER;
        public static final PayErrorCode ERROR_USER_NO_LOGIN;
        public static final PayErrorCode ERROR_USER_RISK;
        public static final PayErrorCode SUCCESS;
        public final int code;
        public final String des;

        public static EnumEntries<PayErrorCode> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getDes() {
            return this.des;
        }

        public static PayErrorCode[] values() {
            return (PayErrorCode[]) $VALUES.clone();
        }

        static {
            PayErrorCode payErrorCode = new PayErrorCode("SUCCESS", 0, 0, "成功");
            SUCCESS = payErrorCode;
            PayErrorCode payErrorCode2 = new PayErrorCode("ERROR_PARAMETER", 1, 102, "请求参数错误");
            ERROR_PARAMETER = payErrorCode2;
            PayErrorCode payErrorCode3 = new PayErrorCode("ERROR_REQUEST_PARAMETER", 2, 201, "请求服务错误");
            ERROR_REQUEST_PARAMETER = payErrorCode3;
            PayErrorCode payErrorCode4 = new PayErrorCode("ERROR_PAY_TIME_OUT", 3, 301, "支付超时");
            ERROR_PAY_TIME_OUT = payErrorCode4;
            PayErrorCode payErrorCode5 = new PayErrorCode("ERROR_PAY_CANCEL", 4, 302, "支付取消");
            ERROR_PAY_CANCEL = payErrorCode5;
            PayErrorCode payErrorCode6 = new PayErrorCode("ERROR_PAY_NOT_ENOUGH_MONEY", 5, 303, "余额不足");
            ERROR_PAY_NOT_ENOUGH_MONEY = payErrorCode6;
            PayErrorCode payErrorCode7 = new PayErrorCode("ERROR_USER_NO_LOGIN", 6, 401, "用户未登陆");
            ERROR_USER_NO_LOGIN = payErrorCode7;
            PayErrorCode payErrorCode8 = new PayErrorCode("ERROR_USER_RISK", 7, 402, "风控取消");
            ERROR_USER_RISK = payErrorCode8;
            PayErrorCode payErrorCode9 = new PayErrorCode("ERROR_NETWORK", 8, 501, "网络错误");
            ERROR_NETWORK = payErrorCode9;
            PayErrorCode payErrorCode10 = new PayErrorCode("ERROR_LIMIT", 9, 701, "充值超过限额");
            ERROR_LIMIT = payErrorCode10;
            PayErrorCode[] payErrorCodeArr = {payErrorCode, payErrorCode2, payErrorCode3, payErrorCode4, payErrorCode5, payErrorCode6, payErrorCode7, payErrorCode8, payErrorCode9, payErrorCode10};
            $VALUES = payErrorCodeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(payErrorCodeArr);
        }

        public static PayErrorCode valueOf(String str) {
            return (PayErrorCode) Enum.valueOf(PayErrorCode.class, str);
        }

        public PayErrorCode(String str, int i, int i2, String str2) {
            this.code = i2;
            this.des = str2;
        }
    }

    public final Map<String, String> LIZ() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_source", this.LJIIJJI), TuplesKt.to("device_id", HostProxy.getHostService().getHostContext().getDeviceId()));
    }

    public final void LIZJ() {
        CompositeDisposable compositeDisposable;
        C197347123a.LIZLLL("LiveCloudGamePay", "initBootConfig()");
        Disposable disposableSubscribe = ((LiveCloudGameApi) C12CK.LIZ().LIZIZ(LiveCloudGameApi.class)).bootConfigRequest("", "", this.LIZIZ, 4, 0L, 0L, 0L, 0, "", "", "", "", "").subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(167), 105), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 400), 105));
        if (disposableSubscribe != null && (compositeDisposable = this.LJFF) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    public CloudGamePayHelper(AnonymousClass1258 middleWire) {
        Context context;
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LJIIIIZZ = "";
        this.LJIIJJI = "";
        String str = middleWire.LJJII;
        InterfaceC197421125w interfaceC197421125w = middleWire.LIZ;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        } else {
            context = null;
        }
        LIZLLL(context, str, middleWire.LJJIIJ, middleWire.LJJIJ, C197348123b.LIZJ(str), C197349123c.LIZ(str), new CompositeDisposable(), null, null, middleWire, "douyin");
    }

    public final void LJ(String outOrderId) {
        Boolean boolValueOf;
        CompositeDisposable compositeDisposable;
        Intrinsics.checkNotNullParameter(outOrderId, "outOrderId");
        if (this.LIZ == null) {
            C1EWE.LIZIZ(6, "LiveCloudGamePay", "ctx is null");
            return;
        }
        C124M c124m = this.LIZLLL;
        if (c124m != null) {
            c124m.LJJJI(outOrderId, LIZ());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("outOrderId: ");
        sb.append(outOrderId);
        C1EWE.LIZIZ(4, "LiveCloudGamePay", StringBuilderCache.release(sb));
        if (StringsKt__StringsKt.isBlank(outOrderId)) {
            ToastUtil.LIZIZ("outOrderId is blank", 0);
            C124M c124m2 = this.LIZLLL;
            if (c124m2 != null) {
                c124m2.LJIJJLI(outOrderId, 0, "outOrderId异常", LIZ(), false);
            }
            LJFF("", PayErrorCode.ERROR_PARAMETER);
            return;
        }
        Context context = this.LIZ;
        Intrinsics.checkNotNull(context);
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(outOrderId);
        if (longOrNull == null) {
            C124M c124m3 = this.LIZLLL;
            if (c124m3 != null) {
                c124m3.LJIJJLI(null, 0, "outOrderId异常", LIZ(), false);
            }
            LJFF("", PayErrorCode.ERROR_PARAMETER);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("orderPay--->compositeDisposable disposed: ");
        CompositeDisposable compositeDisposable2 = this.LJFF;
        if (compositeDisposable2 != null) {
            boolValueOf = Boolean.valueOf(compositeDisposable2.isDisposed());
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        C1EWE.LIZIZ(4, "LiveCloudGamePay", StringBuilderCache.release(sb2));
        Lazy lazy = LiveBroadcastBaseClient.LIZ;
        LiveCloudGameApi liveCloudGameApi = (LiveCloudGameApi) LiveBroadcastBaseClient.LIZ(LiveCloudGameApi.class);
        CloudGameInternalDataProvider.U.getClass();
        Disposable disposableSubscribe = liveCloudGameApi.orderPay("https://webcast.amemv.com/aweme/cloudgaming/order/pay/", longOrNull, CloudGameInternalDataProvider.W).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS262S0300000_39(this, longOrNull, context, 18), 105), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, longOrNull, 140), 105));
        if (disposableSubscribe == null || (compositeDisposable = this.LJFF) == null) {
            return;
        }
        compositeDisposable.add(disposableSubscribe);
    }

    public final void LIZIZ(String str, String str2) {
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS77S2100000_39(this, str2, str, 5));
    }

    public final void LJFF(String str, PayErrorCode payErrorCode) {
        CompositeDisposable compositeDisposable;
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", "pay");
        jSONObject.put("outOrderId", str);
        jSONObject.put("code", payErrorCode.getCode());
        if (payErrorCode != PayErrorCode.SUCCESS) {
            jSONObject.put("errorMsg", payErrorCode.getDes());
        }
        final AFLambdaS337S0000000_39 aFLambdaS337S0000000_39 = AFLambdaS337S0000000_39.get$arr$(237);
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePayHelper$sendMessageWithRetry$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (this.LIZ.LJII == null) {
                    aFLambdaS337S0000000_39.invoke();
                    it.onComplete();
                }
                Function2<? super String, ? super Function2<? super Boolean, ? super String, Unit>, Unit> function2 = this.LIZ.LJII;
                if (function2 != null) {
                    function2.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new ALambdaS940S0100000_3(it, (ObservableEmitter<Unit>) 23));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        C19872312iM c19872312iM = new C19872312iM(3);
        ObjectHelper.requireNonNull(c19872312iM, "handler is null");
        ObservableRetryWhen observableRetryWhen = new ObservableRetryWhen(observableCreate, c19872312iM);
        RxJavaPlugins.onAssembly(observableRetryWhen);
        Disposable disposableSubscribe = observableRetryWhen.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 403), 105), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, (CloudGamePayHelper) aFLambdaS337S0000000_39, (Function0<Unit>) 141), 105));
        if (disposableSubscribe != null && (compositeDisposable = this.LJFF) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        Function3<? super String, ? super Integer, ? super String, Unit> function3 = this.LJI;
        if (function3 != null) {
            function3.invoke(str, Integer.valueOf(payErrorCode.getCode()), payErrorCode.getDes());
        }
    }

    public CloudGamePayHelper(Context context, String gameId, String gameName, C124M c124m, C124W c124w, CompositeDisposable compositeDisposable, Function3 function3, Function2 function2) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LJIIIIZZ = "";
        this.LJIIJJI = "";
        compositeDisposable.add(new Disposable() { // from class: X.126k
            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                CloudGamePayHelper cloudGamePayHelper = this.a;
                if (cloudGamePayHelper.LJI == null && cloudGamePayHelper.LJII == null && cloudGamePayHelper.LJ == null && cloudGamePayHelper.LIZLLL == null && cloudGamePayHelper.LJIIIZ == null) {
                    return true;
                }
                return false;
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                C197411125m c197411125m = this.a.LJIIIZ;
                if (c197411125m != null) {
                    c197411125m.LIZIZ();
                }
                CloudGamePayHelper cloudGamePayHelper = this.a;
                cloudGamePayHelper.LJIIIZ = null;
                cloudGamePayHelper.LJI = null;
                cloudGamePayHelper.LJII = null;
                C124W c124w2 = cloudGamePayHelper.LJ;
                if (c124w2 != null) {
                    c124w2.clear();
                }
                CloudGamePayHelper cloudGamePayHelper2 = this.a;
                cloudGamePayHelper2.LJ = null;
                C124M c124m2 = cloudGamePayHelper2.LIZLLL;
                if (c124m2 != null) {
                    c124m2.clear();
                }
                CloudGamePayHelper cloudGamePayHelper3 = this.a;
                cloudGamePayHelper3.LIZLLL = null;
                cloudGamePayHelper3.LIZ = null;
            }
        });
        LIZLLL(context, gameId, gameName, 4, c124m, c124w, compositeDisposable, function3, function2, null, "gp");
    }

    public final void LIZLLL(Context context, String str, String str2, int i, C124M c124m, C124W c124w, CompositeDisposable compositeDisposable, Function3<? super String, ? super Integer, ? super String, Unit> function3, Function2<? super String, ? super Function2<? super Boolean, ? super String, Unit>, Unit> function2, AnonymousClass1258 anonymousClass1258, String str3) {
        String str4;
        CompositeDisposable compositeDisposable2;
        CompositeDisposable compositeDisposable3;
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LJI = function3;
        this.LJFF = compositeDisposable;
        this.LIZLLL = c124m;
        this.LJ = c124w;
        this.LJII = function2;
        this.LJIIIZ = new C197411125m(this);
        this.LJIIJ = anonymousClass1258;
        this.LJIIJJI = str3;
        if (C197371123y.LIZ(i)) {
            str4 = "live";
        } else if (C197371123y.LIZJ(i)) {
            str4 = UGCMonitor.TYPE_VIDEO;
        } else {
            str4 = "official";
        }
        this.LJIIIIZZ = str4;
        C1EWE.LIZIZ(4, "LiveCloudGamePay", "start register JsEvent wallet.order.game_pay");
        Disposable disposableSubscribe = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("wallet.order.game_pay").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 401), 105), new AConsumerS126S0100000_39((Function1) AFLambdaS365S0000000_12.get$arr$(82), 105));
        if (disposableSubscribe != null && (compositeDisposable3 = this.LJFF) != null) {
            compositeDisposable3.add(disposableSubscribe);
        }
        C1EWE.LIZIZ(4, "LiveCloudGamePay", "start register JsEvent cloud_game_wallet_page_event");
        Disposable disposableSubscribe2 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("cloud_game_wallet_page_event").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 402), 105), new AConsumerS126S0100000_39((Function1) AFLambdaS365S0000000_12.get$arr$(83), 105));
        if (disposableSubscribe2 != null && (compositeDisposable2 = this.LJFF) != null) {
            compositeDisposable2.add(disposableSubscribe2);
        }
    }
}
