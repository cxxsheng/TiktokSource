package com.ss.android.ugc.aweme.qrcode.userqr;

import X.C0LXS;
import X.C1295660jiD;
import X.C20668415nT;
import X.C20678615p7;
import X.C20701515so;
import X.InterfaceC20701615sp;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.QRCodeParams;
import com.ss.android.ugc.aweme.qrcode.data.AvatarInfo;
import com.ss.android.ugc.aweme.qrcode.experiments.EnableAigcQRExperiments;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes38.dex */
public final class QRPageViewModel extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public boolean a;
    public final CompositeDisposable b = new CompositeDisposable();
    public final CoroutineScope c = CoroutineScopeKt.MainScope();
    public final MutableLiveData<Result<C0LXS>> d = new MutableLiveData<>();
    public final C20701515so e = new C20701515so(new C20678615p7(), new InterfaceC20701615sp() { // from class: X.0LXe
        @Override // X.InterfaceC20701615sp
        public final void getQRCodeFailed(Exception exc) {
            this.a.getClass();
            QRPageViewModel.Zk1(0, null, exc);
            MutableLiveData<Result<C0LXS>> mutableLiveData = this.a.d;
            if (exc == null) {
                exc = new RuntimeException("getQRCodeFailed");
            }
            Object objCreateFailure = ResultKt.createFailure(exc);
            Result.m1866constructorimpl(objCreateFailure);
            mutableLiveData.postValue(Result.m1865boximpl(objCreateFailure));
        }

        @Override // X.InterfaceC20701615sp
        public final void onGetQRCodeInfoSuccess(QRCodeInfo qRCodeInfo) {
            UrlModel urlModelLIZ;
            if (qRCodeInfo == null) {
                return;
            }
            C0LXS c0lxs = new C0LXS();
            c0lxs.LIZJ = qRCodeInfo.LJJLJ();
            AvatarInfo avatarInfo = new AvatarInfo();
            C548720LXf c548720LXfLJJLIIJ = qRCodeInfo.LJJLIIJ();
            if (c548720LXfLJJLIIJ != null) {
                urlModelLIZ = c548720LXfLJJLIIJ.LIZ();
            } else {
                urlModelLIZ = null;
            }
            avatarInfo.setAvatarThumb(urlModelLIZ);
            c0lxs.LIZLLL = avatarInfo;
            this.a.getClass();
            QRPageViewModel.Zk1(1, qRCodeInfo, null);
            MutableLiveData<Result<C0LXS>> mutableLiveData = this.a.d;
            Result.m1866constructorimpl(c0lxs);
            mutableLiveData.postValue(Result.m1865boximpl(c0lxs));
        }
    });

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b.clear();
    }

    public final void Yk1(QRCodeParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strLIZ = "";
        C20668415nT.LIZ = TuplesKt.to("", "");
        if (this.a) {
            strLIZ = C20668415nT.LIZ();
        }
        if (!EnableAigcQRExperiments.LIZ()) {
            C20701515so c20701515so = this.e;
            ((C20678615p7) c20701515so.a).LIZIZ(params.type, 1, params.objectId, strLIZ);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.c, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new QRPageViewModel$load$1(strLIZ, this, null), 2, null);
    }

    public static void Zk1(int i, QRCodeInfo qRCodeInfo, Throwable th) {
        String str;
        Exception runtimeException;
        String message;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        String str2 = "";
        if (qRCodeInfo == null || (serverTimeExtra = qRCodeInfo.extra) == null || (str = serverTimeExtra.logid) == null) {
            str = "";
        }
        C1295660jiD c1295660jiD = new C1295660jiD("awe_qrcode_img_load_result", i);
        c1295660jiD.LIZJ.addValuePair("type", "request");
        c1295660jiD.LIZJ.addValuePair("log_id", str);
        if (!(th instanceof Exception) || (runtimeException = (Exception) th) == null) {
            if (th != null && (message = th.getMessage()) != null) {
                str2 = message;
            }
            runtimeException = new RuntimeException(str2);
        }
        c1295660jiD.LIZ(runtimeException);
        c1295660jiD.LIZIZ();
    }
}
