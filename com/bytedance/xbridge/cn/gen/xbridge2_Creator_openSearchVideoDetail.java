package com.bytedance.xbridge.cn.gen;

import X.C0YDO;
import Y.AConsumerS108S0100000_21;
import Y.AFunctionS454S0100000_21;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS244S0300000_21;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class xbridge2_Creator_openSearchVideoDetail {
    public static IDLXBridgeMethod create() {
        return new C0YDO() { // from class: X.0YDQ
            public final String c = "openSearchVideoDetail";

            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
            public final String getName() {
                return this.c;
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                C0YDM params = (C0YDM) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                    DmtToast.makeNegativeToast((Context) C524630Kb4.LIZ(getContextProviderFactory(), Context.class), R.string.network_unavailable).show();
                    C1181120gjT.LIZJ("openSearchVideoDetail", "network not available", null);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "network not available", null, 4, null);
                } else if (!h.LIZ()) {
                    C1181120gjT.LIZJ("openSearchVideoDetail", "EnsureSingleClickUtil return false!", null);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "EnsureSingleClickUtil return false!", null, 4, null);
                } else {
                    final ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(callback, (CompletionBlock<C0YDN>) 123);
                    Flowable.LJIL(params).map(new AFunctionS454S0100000_21(new ALambdaS494S0200000_21(this, (C0YDQ) OpenDetailData.class, (Class<Object>) 40), 2)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS108S0100000_21(new ALambdaS903S0100000_19(new ALambdaS244S0300000_21(this, (C0YDQ) callback, (CompletionBlock<C0YDN>) params, (C0YDM) 10), (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 444), 8), new AConsumerS108S0100000_21(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XOpenSearchVideoDetailMethod$transAsync$result$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            Throwable th2 = th;
                            Function1<Throwable, Unit> function1 = aLambdaS905S0100000_21;
                            Intrinsics.checkNotNull(th2);
                            function1.invoke(th2);
                            return Unit.INSTANCE;
                        }
                    }, 8));
                }
            }
        };
    }
}
