package com.bytedance.xbridge.cn.gen;

import X.C023C;
import X.C023E;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class xbridge3_Creator_enterFreqVisitedUnreadFeed {
    public static IDLXBridgeMethod create() {
        return new C023C() { // from class: X.0230
            public Disposable d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final C023D params = (C023D) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (bridgeContext.getOwnerActivity() == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "activity container is null", null, 4, null);
                    return;
                }
                Disposable disposable = this.d;
                if (disposable != null) {
                    disposable.dispose();
                }
                Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: X.022z
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<List<User>> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        try {
                            Object objFromJson = GsonProvider.CC.get().getGson().fromJson(params.getLoadedUsersInfo(), new TypeToken<List<? extends User>>() { // from class: X.01nT
                            }.getType());
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                            it.onNext((List) objFromJson);
                            it.onComplete();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hos.br.EnterFreqVisitedUnreadFeed$handle$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("EnterFreqVisitedUnreadFeed", String.valueOf(e));
                            it.onError(e);
                        }
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                final ALambdaS493S0200000_20 aLambdaS493S0200000_20 = new ALambdaS493S0200000_20(callback, (CompletionBlock<C023E>) params, (C023D) 62);
                Consumer consumer = new Consumer(aLambdaS493S0200000_20) { // from class: X.0231
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS493S0200000_20, "function");
                        this.a = aLambdaS493S0200000_20;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        this.a.invoke(obj);
                    }
                };
                final Function1<Throwable, Unit> function1 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.host.bridge.EnterFreqVisitedUnreadFeed$handle$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        CompletionBlock<C023E> completionBlock = callback;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("process data error:");
                        sb.append(th);
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, StringBuilderCache.release(sb), null, 4, null);
                        return Unit.INSTANCE;
                    }
                };
                this.d = observableObserveOn.subscribe(consumer, new Consumer(function1) { // from class: X.0231
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(function1, "function");
                        this.a = function1;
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
