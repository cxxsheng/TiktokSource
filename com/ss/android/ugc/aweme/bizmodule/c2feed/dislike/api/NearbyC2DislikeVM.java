package com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.api;

import X.C551301ye;
import Y.AConsumerS97S0100000_9;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.api.NearbyC2DislikeApi;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NearbyC2DislikeVM {
    public Disposable LIZ;

    public final void LIZ(Context context, C551301ye param, final Function1<? super Boolean, Unit> afterReq) {
        Context applicationContext;
        Disposable disposable;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(afterReq, "afterReq");
        if (context == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        } else {
            applicationContext = context;
        }
        if (!NetworkUtils.isNetworkAvailable(applicationContext)) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f11134a).show();
            return;
        }
        Disposable disposable2 = this.LIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZ) != null) {
            disposable.dispose();
        }
        NearbyC2DislikeApi.RealApi realApi = NearbyC2DislikeApi.LIZ;
        this.LIZ = NearbyC2DislikeApi.LIZ.dislikeItem(param.LIZ).subscribeOn(Schedulers.io()).subscribe(new AConsumerS97S0100000_9((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.api.NearbyC2DislikeVM$dislike$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                afterReq.invoke(Boolean.TRUE);
                return Unit.INSTANCE;
            }
        }, 7), new AConsumerS97S0100000_9((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.api.NearbyC2DislikeVM$dislike$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                afterReq.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, 7));
    }
}
