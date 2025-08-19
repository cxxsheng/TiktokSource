package com.ss.android.ugc.aweme.socialnotice.fans;

import X.AbstractC19343310fE;
import X.C0G80;
import X.C1008460cEz;
import X.C1383900m0X;
import X.C158T;
import X.C19471010zp;
import X.C556160Lkp;
import X.InterfaceC19343410fF;
import Y.ACallableS13S1000000_31;
import Y.AConsumerS125S0100000_38;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.profile.model.FollowBackGuideParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.fans.FollowRequestApiManager;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS89S1000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowRequestPresenter extends AbstractC19343310fE {
    public final String c = "follow_request_log";
    public int d = Integer.MIN_VALUE;
    public String e = "";
    public FollowBackGuideParams f;

    public FollowRequestPresenter() {
        bindModel(new C0G80<BaseResponse>() { // from class: com.ss.android.ugc.aweme.socialnotice.fans.FollowRequestPresenter.1
            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... params) throws Throwable {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.length != 3) {
                    RelationLog.i(FollowRequestPresenter.this.c, "sendRequest param count invalid");
                    return false;
                }
                FollowRequestPresenter followRequestPresenter = FollowRequestPresenter.this;
                Object obj = params[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                followRequestPresenter.d = ((Integer) obj).intValue();
                FollowRequestPresenter.this.e = "";
                Object obj2 = params[0];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj2).intValue();
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        Object obj3 = params[1];
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj3;
                        RelationLog.i(FollowRequestPresenter.this.c, "sendRequest real");
                        FollowRequestPresenter.this.e = str;
                        Object obj4 = params[2];
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue2 = ((Integer) obj4).intValue();
                        FollowRequestPresenter.this.a = iIntValue2;
                        if (iIntValue2 != 1) {
                            if (iIntValue2 == 2) {
                                FollowRequestApiManager.LIZ.approveRequestAsync(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS89S1000000_38(str, 11), 143)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 908), 143), new AConsumerS125S0100000_38((Function1) new ALambdaS893S0100000_9(this, 630), 143));
                            }
                        } else {
                            WeakHandler weakHandler = this.mHandler;
                            FollowRequestApiManager.FollowRequestApi followRequestApi = FollowRequestApiManager.LIZ;
                            C1008460cEz.LIZIZ().LIZ(weakHandler, new ACallableS13S1000000_31(str, 5), 2);
                            return true;
                        }
                    }
                    return true;
                }
                String str2 = (String) params[1];
                if (str2 == null) {
                    str2 = "0";
                }
                Object obj5 = params[2];
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue3 = ((Integer) obj5).intValue();
                FollowRequestPresenter.this.a = iIntValue3;
                Single.fromObservable(C158T.b.deleteNotice(str2, iIntValue3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0G1z
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        handleException(e);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(BaseResponse t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        handleResponse(t2);
                    }
                });
                return true;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess() {
        /*
            r3 = this;
            java.lang.String r2 = r3.c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onSuccess, apiType="
            r1.append(r0)
            int r0 = r3.d
            r1.append(r0)
            java.lang.String r0 = ", mAction="
            r1.append(r0)
            int r0 = r3.a
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.utils.RelationLog.i(r2, r0)
            K extends X.08jI r1 = r3.mView
            if (r1 == 0) goto L31
            T extends X.0G80 r0 = r3.mModel
            if (r0 == 0) goto L31
            X.10fF r1 = (X.InterfaceC19343410fF) r1
            r0.getData()
            r1.de0()
        L31:
            com.ss.android.ugc.aweme.profile.model.FollowBackGuideParams r1 = r3.f
            if (r1 == 0) goto L3d
            X.11Fk r0 = X.C19512111Fk.LIZIZ
            r0.showFollowBackDialog(r1)
            r0 = 0
            r3.f = r0
        L3d:
            int r0 = r3.d
            r2 = 2
            if (r0 != r2) goto L54
            int r1 = r3.a
            r0 = 1
            if (r1 == r0) goto L55
            if (r1 == r2) goto L56
        L49:
            boolean r0 = r3.b
            if (r0 == 0) goto L54
            X.158s r1 = X.C205139158s.LIZIZ
            java.lang.String r0 = r3.e
            r1.LJIIIZ(r0)
        L54:
            return
        L55:
            r0 = 3
        L56:
            r3.LJJJJL(r0)
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.fans.FollowRequestPresenter.onSuccess():void");
    }

    public final void LJJJJL(int i) {
        String uid;
        if (this.e.length() == 0) {
            return;
        }
        String str = this.e;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || (uid = curUser.getUid()) == null) {
            uid = "";
        }
        C556160Lkp.LIZ.LJJIIJZLJL(new C1383900m0X(str, uid, i));
        C19471010zp.LIZIZ.LIZ().LIZ();
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        String message;
        ApiException apiException;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed, apiType=");
        sb.append(this.d);
        sb.append(", mAction=");
        sb.append(this.a);
        sb.append(", ");
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        RelationLog.i(str, StringBuilderCache.release(sb));
        K k = this.mView;
        if (k != 0 && this.mModel != 0) {
            ((InterfaceC19343410fF) k).J60(exc);
        }
        this.f = null;
        if (this.d == 2 && this.a == 2 && (exc instanceof ApiServerException) && (apiException = (ApiException) exc) != null && apiException.getErrorCode() == 3078) {
            LJJJJL(2);
        }
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        FollowBackGuideParams followBackGuideParams;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 4) {
            Object obj = params[3];
            if (obj instanceof FollowBackGuideParams) {
                if (obj instanceof FollowBackGuideParams) {
                    followBackGuideParams = (FollowBackGuideParams) obj;
                } else {
                    followBackGuideParams = null;
                }
                this.f = followBackGuideParams;
                RelationLog.i(this.c, "sendRequest with 4->3 param");
                return super.sendRequest(params[0], params[1], params[2]);
            }
        }
        RelationLog.i(this.c, "sendRequest with 3 param");
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }
}
