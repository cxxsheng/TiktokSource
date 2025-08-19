package com.bytedance.android.shopping.commentv3.action.handler;

import X.AbstractC20562515Rk;
import X.C15SU;
import X.C15SY;
import X.C20562215Rh;
import X.C20563315Rs;
import Y.AConsumerS129S0100000_42;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.commentv3.action.ActionType;
import com.bytedance.android.shopping.commentv3.data.interfaces.ICommentFetchApi;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FetchActionHandler extends AbstractC20562515Rk<C15SU> {
    public final String LJFF = ActionType.FETCH.getType();
    public Disposable LJI;

    @Override // X.AbstractC20562515Rk
    public final String LIZIZ() {
        return this.LJFF;
    }

    public final void LJI(C20562215Rh c20562215Rh) {
        SlcCommonAction slcCommonAction = (SlcCommonAction) ((LinkedHashMap) this.LJ).get("fail");
        if (slcCommonAction != null) {
            LIZ().LIZ(C20562215Rh.LIZ(c20562215Rh, slcCommonAction));
        }
    }

    @Override // X.AbstractC20562515Rk
    public final void LJ(final C20562215Rh handleActionParams) {
        Map<?, ?> mapLIZ;
        Object obj;
        final String string;
        Object obj2;
        Boolean bool;
        Observable<String> observableObserveOn;
        Object obj3;
        Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
        IAction iAction = handleActionParams.LIZ;
        Intrinsics.checkNotNullParameter(iAction, "<this>");
        final Map<String, Object> mutableMap = null;
        if ((iAction instanceof SlcCommonAction) && (mapLIZ = C20563315Rs.LIZ(iAction)) != null && (obj = mapLIZ.get("url_path")) != null && (string = obj.toString()) != null) {
            IAction iAction2 = handleActionParams.LIZ;
            Intrinsics.checkNotNullParameter(iAction2, "<this>");
            if (iAction2 instanceof SlcCommonAction) {
                Map<?, ?> mapLIZ2 = C20563315Rs.LIZ(iAction2);
                if (mapLIZ2 != null) {
                    obj2 = mapLIZ2.get("use_post");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                    final boolean zBooleanValue = bool.booleanValue();
                    IAction iAction3 = handleActionParams.LIZ;
                    Intrinsics.checkNotNullParameter(iAction3, "<this>");
                    if (iAction3 instanceof SlcCommonAction) {
                        Map<?, ?> mapLIZ3 = C20563315Rs.LIZ(iAction3);
                        if (mapLIZ3 != null) {
                            obj3 = mapLIZ3.get("params");
                        } else {
                            obj3 = null;
                        }
                        if (obj3 instanceof Map) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry entry : ((Map) obj3).entrySet()) {
                                linkedHashMap.put(String.valueOf(entry.getKey()), entry.getValue());
                            }
                            mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
                        }
                    }
                    if (!zBooleanValue) {
                        ICommentFetchApi.LIZ.getClass();
                        observableObserveOn = C15SY.LIZIZ.fetchPost(string, mutableMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                        Intrinsics.checkNotNull(observableObserveOn);
                    } else {
                        ICommentFetchApi.LIZ.getClass();
                        observableObserveOn = C15SY.LIZIZ.fetchGet(string, mutableMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                        Intrinsics.checkNotNull(observableObserveOn);
                    }
                    this.LJI = observableObserveOn.subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(this, handleActionParams, 11), 12), new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.commentv3.action.handler.FetchActionHandler$handleInner$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            ECLogService eCLogService = ECLogService.INSTANCE;
                            this.this$0.getClass();
                            ECLogService.ECLogger eCLoggerTag = eCLogService.tag("BaseActionHandler");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetch fail, url: ");
                            sb.append(string);
                            sb.append(", usePost: ");
                            sb.append(zBooleanValue);
                            sb.append(", params: ");
                            sb.append(mutableMap);
                            sb.append(", throwable: ");
                            sb.append(th.getMessage());
                            eCLoggerTag.i(StringBuilderCache.release(sb));
                            this.this$0.LJI(handleActionParams);
                            Disposable disposable = this.this$0.LJI;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            return Unit.INSTANCE;
                        }
                    }, 12));
                }
            }
        }
    }
}
