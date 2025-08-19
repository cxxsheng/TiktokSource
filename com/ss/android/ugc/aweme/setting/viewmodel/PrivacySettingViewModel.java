package com.ss.android.ugc.aweme.setting.viewmodel;

import X.C19424210sH;
import X.C2397761Imx;
import X.C820240Vzn;
import X.C820340Vzx;
import X.C820800W1r;
import X.InterfaceC820910W2c;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.setting.model.PrivacyListSettingInfoModel;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@SingleCreationIgnoreTag
/* loaded from: classes13.dex */
public final class PrivacySettingViewModel extends ViewModel {
    public Bundle b;
    public static final Lazy<MutableLiveData<Integer>> i = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(914));
    public static final Lazy<MutableLiveData<Integer>> j = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(904));
    public static final Lazy<MutableLiveData<Integer>> k = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(905));
    public static final Lazy<MutableLiveData<Integer>> l = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(903));

    /* renamed from: m, reason: collision with root package name */
    public static final Lazy<MutableLiveData<Integer>> f12322m = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(911));
    public static final Lazy<MutableLiveData<Integer>> n = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(912));
    public static final Lazy<MutableLiveData<Integer>> o = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(910));
    public static final Lazy<MutableLiveData<Integer>> p = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(917));
    public static final Lazy<MutableLiveData<Integer>> q = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(909));
    public static final Lazy<MutableLiveData<Integer>> r = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(907));
    public static final Lazy<MutableLiveData<Integer>> s = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(908));

    /* renamed from: t, reason: collision with root package name */
    public static final Lazy<MutableLiveData<Integer>> f12323t = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(932));
    public static final Lazy<MutableLiveData<PrivacyListSettingInfoModel>> u = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(924));
    public static final Lazy<MutableLiveData<Integer>> v = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(931));
    public static final Lazy<MutableLiveData<PrivacyListSettingInfoModel>> w = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(921));
    public static final Lazy<MutableLiveData<PrivacyListSettingInfoModel>> x = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(918));
    public static final Lazy<MutableLiveData<PrivacyListSettingInfoModel>> y = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(920));
    public static final Lazy<MutableLiveData<PrivacyListSettingInfoModel>> z = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(923));
    public static final Lazy<MutableLiveData<PrivacyListSettingInfoModel>> A = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(922));
    public static final Lazy<MutableLiveData<PrivacyListSettingInfoModel>> B = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(919));
    public static final Lazy<MutableLiveData<Boolean>> C = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(926));
    public static final Lazy<MutableLiveData<Boolean>> D = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(927));
    public static final Lazy<MutableLiveData<PrivacyListSettingInfoModel>> E = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(916));
    public static final Lazy<MutableLiveData<Boolean>> F = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(915));
    public static final Lazy<MutableLiveData<Integer>> G = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(896));
    public static final Lazy<MutableLiveData<Integer>> H = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(897));
    public static final Lazy<MutableLiveData<Integer>> I = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(895));

    /* renamed from: J, reason: collision with root package name */
    public static final Lazy<MutableLiveData<Integer>> f12320J = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(930));
    public static final Lazy<MutableLiveData<Integer>> K = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(901));
    public static final Lazy<MutableLiveData<Integer>> L = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(929));
    public static final Lazy<MutableLiveData<Integer>> M = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(900));
    public static final Lazy<MutableLiveData<Integer>> N = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(899));

    /* renamed from: O, reason: collision with root package name */
    public static final Lazy<MutableLiveData<Integer>> f12321O = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(913));
    public static final Lazy<MutableLiveData<ChatBlockSetting>> P = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(902));
    public static final Lazy<MutableLiveData<Integer>> Q = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(925));
    public static final Lazy<MutableLiveData<C820340Vzx>> R = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(928));
    public static final Lazy<MutableLiveData<Integer>> S = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(906));
    public static final Lazy<MutableLiveData<Integer>> T = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(933));
    public static final Lazy<MutableLiveData<Integer>> U = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(898));
    public final CompositeDisposable a = new CompositeDisposable();
    public final InterfaceC820910W2c c = C2397761Imx.LIZIZ.getLoadingController();
    public String d = "";
    public String e = "";
    public String f = "";
    public final String g = "";
    public String h = "privacy_setting";

    public static MutableLiveData cl1() {
        return P.getValue();
    }

    public static MutableLiveData dl1() {
        return l.getValue();
    }

    public static MutableLiveData el1() {
        return k.getValue();
    }

    public static MutableLiveData gl1() {
        return v.getValue();
    }

    public static MutableLiveData hl1() {
        return f12323t.getValue();
    }

    public final void fl1() {
        Disposable disposableSubscribe = C820800W1r.LIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(481), 220), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(482), 220));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.add(disposableSubscribe);
    }

    public static void jl1(int i2) {
        q.getValue().setValue(Integer.valueOf(i2));
    }

    public static void kl1(int i2) {
        f12321O.getValue().setValue(Integer.valueOf(i2));
    }

    public static void ml1(int i2) {
        f12320J.getValue().setValue(Integer.valueOf(i2));
    }

    public static void nl1(int i2) {
        f12323t.getValue().setValue(Integer.valueOf(i2));
    }

    public final void Yk1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c.LIZIZ(context);
    }

    public static void il1(ChatBlockSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        P.getValue().setValue(setting);
    }

    public static void ll1(boolean z2, boolean z3) {
        D.getValue().setValue(Boolean.valueOf(z3));
        C.getValue().setValue(Boolean.valueOf(z2));
    }

    public final void Zk1(ChatBlockSetting chatBlockSetting, final Function1<? super Boolean, Unit> callback) {
        List<String> list;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (chatBlockSetting == null) {
            callback.invoke(Boolean.FALSE);
            return;
        }
        IExternalMiscService miscService = IMProxy.get().getMiscService();
        int iLIZIZ = chatBlockSetting.LIZIZ();
        long jLJ = chatBlockSetting.LJ();
        ArrayList<String> arrayListLJFF = chatBlockSetting.LJFF();
        List<String> list2 = null;
        if (arrayListLJFF != null) {
            list = CollectionsKt___CollectionsKt.toList(arrayListLJFF);
        } else {
            list = null;
        }
        ArrayList<String> arrayListLIZ = chatBlockSetting.LIZ();
        if (arrayListLIZ != null) {
            list2 = CollectionsKt___CollectionsKt.toList(arrayListLIZ);
        }
        Disposable disposableSubscribe = miscService.postChatBlockSetting(iLIZIZ, jLJ, list, list2, chatBlockSetting.LJI()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel$changeChatBlockSetting$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                if (baseResponse.status_code == 0) {
                    callback.invoke(Boolean.TRUE);
                } else {
                    callback.invoke(Boolean.FALSE);
                }
                return Unit.INSTANCE;
            }
        }, 220), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel$changeChatBlockSetting$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                callback.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, 220));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.add(disposableSubscribe);
    }

    public final void bl1(final Function1 callback, boolean z2) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Disposable disposableSubscribe = C19424210sH.LIZIZ.LIZJ(Boolean.valueOf(z2), 3, z2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel$changeReduceRecommendStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                if (baseResponse.status_code == 0) {
                    callback.invoke(Boolean.TRUE);
                } else {
                    callback.invoke(Boolean.FALSE);
                }
                return Unit.INSTANCE;
            }
        }, 220), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel$changeReduceRecommendStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                callback.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, 220));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.add(disposableSubscribe);
    }

    public final void al1(int i2, String key, Function1 callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a.add(C820240Vzn.LIZIZ(i2, key, callback));
    }
}
