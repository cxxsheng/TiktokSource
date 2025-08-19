package com.bytedance.xbridge.cn.gen;

import X.AbstractC525201uR;
import X.InterfaceC525401uT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class xbridge3_Creator_appendFreqVisitedUnreadVideo {
    public static IDLXBridgeMethod create() {
        return new AbstractC525201uR() { // from class: X.022f
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final InterfaceC525301uS params = (InterfaceC525301uS) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: X.022y
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Boolean> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        try {
                            Object objFromJson = GsonProvider.CC.get().getGson().fromJson(params.getData(), new TypeToken<Map<String, ? extends List<? extends String>>>() { // from class: X.01TJ
                            }.getType());
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                            C378410Elo.LIZJ((Map) objFromJson);
                            it.onNext(Boolean.TRUE);
                            it.onComplete();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hos.br.AppendFreqVisitedUnreadData$handle$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("AppendFreqVisitedUnreadData", String.valueOf(e));
                            it.onError(e);
                        }
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.host.bridge.AppendFreqVisitedUnreadData$handle$disposable$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC525401uT.class), null, 2, null);
                        return Unit.INSTANCE;
                    }
                };
                Consumer consumer = new Consumer(function1) { // from class: X.022j
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(function1, "function");
                        this.a = function1;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        this.a.invoke(obj);
                    }
                };
                final Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.host.bridge.AppendFreqVisitedUnreadData$handle$disposable$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        CompletionBlock<InterfaceC525401uT> completionBlock = callback;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("data process error:");
                        sb.append(th);
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, StringBuilderCache.release(sb), null, 4, null);
                        return Unit.INSTANCE;
                    }
                };
                observableObserveOn.subscribe(consumer, new Consumer(function12) { // from class: X.022j
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(function12, "function");
                        this.a = function12;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        this.a.invoke(obj);
                    }
                });
            }
        };
    }
}
