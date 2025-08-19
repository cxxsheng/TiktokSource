package com.ss.android.ugc.aweme.im.business.tickle.setting.vm;

import X.C1725560utb;
import X.C1745020vOz;
import X.C1847520y4J;
import X.C1854540yFd;
import X.C959900ayf;
import Y.AConsumerS115S0100000_28;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS50S2100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class TickleSettingVM extends ViewModel {
    public static final /* synthetic */ int j = 0;
    public final MutableLiveData<C959900ayf> a;
    public final MutableLiveData<C1847520y4J> b;
    public final MutableLiveData<Boolean> c;
    public final CompositeDisposable d;
    public final C959900ayf e;
    public final String f;
    public final String g;
    public final String h;
    public boolean i;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.d.clear();
    }

    public TickleSettingVM(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.a = new MutableLiveData<>();
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new CompositeDisposable();
        C959900ayf c959900ayfLIZ = C1725560utb.LIZ.LIZ(false);
        this.e = c959900ayfLIZ;
        String str = c959900ayfLIZ.LIZIZ;
        this.f = str == null ? "" : str;
        this.g = bundle.getString("conversation_id");
        this.h = bundle.getString("enter_method");
    }

    public final boolean Yk1(String str, String str2) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Application application = platformAbility.getApplication().getApplication();
        if (!platformAbility.getNetwork().LJIIJJI(application)) {
            IMLog2.LIZJ(IMModuleTag.IM_TICKLE, "network is not available");
            C1745020vOz.LJII(application, R.string.__res_0x7f11452e, 0, 12);
            this.b.postValue(new C1847520y4J(false, str, str2));
            return false;
        }
        return true;
    }

    public final void Zk1(String str, String str2) {
        Single<BaseResponse> singleLJIILLIIL;
        int iIntValue;
        if (this.i) {
            return;
        }
        this.i = true;
        C1854540yFd c1854540yFdLIZJ = PlatformAbility.LIZIZ.getProfile().LIZJ();
        if (c1854540yFdLIZJ != null) {
            if (Intrinsics.areEqual(str, "allow_im_tickle_me")) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                singleLJIILLIIL = c1854540yFdLIZJ.LJIILIIL(iIntValue, str);
            } else if (Intrinsics.areEqual(str, "im_tickle_content")) {
                singleLJIILLIIL = c1854540yFdLIZJ.LJIILLIIL(str, str2);
            }
            if (singleLJIILLIIL != null) {
                Disposable disposableSubscribe = singleLJIILLIIL.subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS50S2100000_36(this, str, str2, 0), 56), new AConsumerS115S0100000_28((Function1) new ALambdaS50S2100000_36(this, str, str2, 1), 56));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.d.add(disposableSubscribe);
                return;
            }
        }
        this.i = false;
        IMLog2.LIZJ(IMModuleTag.IM_TICKLE, "single is null");
    }
}
