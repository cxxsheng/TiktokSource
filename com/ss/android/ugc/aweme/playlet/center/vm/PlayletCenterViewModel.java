package com.ss.android.ugc.aweme.playlet.center.vm;

import X.AbstractC554310Lhq;
import X.C11JM;
import X.C2046107tA;
import X.C411190Fxa;
import X.C554320Lhr;
import X.C554370Lhw;
import Y.AConsumerS115S0100000_28;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.playlet.center.api.PlayletCenterApi;
import com.ss.android.ugc.aweme.playlet.center.api.PlayletCenterSingleColumnResponse;
import com.ss.android.ugc.aweme.playlet.setting.PlayletFreeWatchSettings;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS68S0100100_46;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlayletCenterViewModel extends AbstractC554310Lhq<FlowAwemeSet> {
    public final MutableLiveData<Pair<Boolean, Float>> A;
    public final MutableLiveData<String> B;
    public String C;
    public String D;
    public String E;
    public String F;
    public C2046107tA G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final C11JM f11614J;
    public long u;
    public boolean v;
    public Disposable w;
    public Disposable x;
    public Disposable y;
    public Disposable z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final boolean Zk1() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw ql1() {
        return new FlowAwemeSet(0);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void fl1() {
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        this.y = null;
    }

    public final String getScene() {
        if (TextUtils.equals(this.C, "find")) {
            return "find";
        }
        if (Intrinsics.areEqual(this.C, "toufanglahuo")) {
            return "toufanglahuo";
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void jl1() {
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        this.w = null;
        Disposable disposable2 = this.x;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.x = null;
    }

    public PlayletCenterViewModel() {
        super(new C554320Lhr(false, false, false, false, 27));
        this.v = true;
        this.A = new MutableLiveData<>();
        this.B = new MutableLiveData<>();
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        new MutableLiveData();
        this.I = true;
        this.f11614J = new C11JM();
    }

    public final String Gl1() {
        if (this.v) {
            this.v = false;
            if (!TextUtils.isEmpty(this.D)) {
                return this.D;
            }
            if (TextUtils.equals(this.C, "micro_end")) {
                return "micro_end";
            }
            if (TextUtils.equals(this.C, "incentive_task_page")) {
                return "incentive_task_page";
            }
            return "other";
        }
        return null;
    }

    public final void Jl1() {
        Disposable disposable = this.x;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposableSubscribe = null;
        this.x = null;
        Observable observableLIZLLL = PlayletTabDataPreload.LIZLLL(PlayletTabDataPreload.LIZ, false, "playlet_center_page_stream", true, null, getScene(), 8);
        if (observableLIZLLL != null) {
            disposableSubscribe = observableLIZLLL.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 317), 80), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 318), 80));
        }
        this.x = disposableSubscribe;
    }

    @Override // X.AbstractC554310Lhq, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        this.w = null;
        Disposable disposable2 = this.y;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.y = null;
        Disposable disposable3 = this.x;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.x = null;
        Disposable disposable4 = this.z;
        if (disposable4 != null) {
            disposable4.dispose();
        }
        this.z = null;
    }

    public final int Fl1() {
        C2046107tA c2046107tA;
        List<Integer> listLIZ;
        C2046107tA c2046107tA2;
        List<Integer> listLIZ2;
        String strLIZIZ;
        C2046107tA c2046107tA3 = this.G;
        if (((c2046107tA3 != null && (strLIZIZ = c2046107tA3.LIZIZ()) != null && strLIZIZ.length() == 0) || (c2046107tA = this.G) == null || (listLIZ = c2046107tA.LIZ()) == null || !listLIZ.contains(2)) && (((c2046107tA2 = this.G) == null || (listLIZ2 = c2046107tA2.LIZ()) == null || !listLIZ2.contains(7)) && !TextUtils.equals(this.C, "incentive_task_page"))) {
            return 0;
        }
        return 1;
    }

    public final void Hl1() {
        Disposable disposableSubscribe;
        if (!AccountProxyService.userService().isLogin() || !((Boolean) PlayletFreeWatchSettings.LIZ.getValue()).booleanValue() || this.z != null) {
            return;
        }
        PlayletTabDataPreload playletTabDataPreload = PlayletTabDataPreload.LIZ;
        Observable observableLIZJ = PlayletTabDataPreload.LIZJ("playlet_center_page_stream", "");
        if (observableLIZJ != null) {
            disposableSubscribe = observableLIZJ.subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS391S0000000_33.get$arr$(222), 80), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 316), 80));
        } else {
            disposableSubscribe = null;
        }
        this.z = disposableSubscribe;
    }

    public static void Il1(PlayletCenterSingleColumnResponse playletCenterSingleColumnResponse) {
        List<Aweme> list;
        String str;
        if (playletCenterSingleColumnResponse != null && (list = playletCenterSingleColumnResponse.getList()) != null) {
            for (Aweme aweme : list) {
                BaseResponse.ServerTimeExtra serverTimeExtra = playletCenterSingleColumnResponse.extra;
                if (serverTimeExtra != null) {
                    str = serverTimeExtra.logid;
                } else {
                    str = null;
                }
                aweme.setRequestId(str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        String str = null;
        this.y = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        PlayletCenterApi.LIZ.getClass();
        PlayletCenterApi playletCenterApiLIZ = C411190Fxa.LIZ();
        long j = this.u;
        String scene = getScene();
        Integer numValueOf = Integer.valueOf(Fl1());
        if (TextUtils.equals(this.C, "incentive_task_page")) {
            str = this.C;
        }
        this.y = playletCenterApiLIZ.requestSingleColumnData(j, 10, "0", scene, "", numValueOf, str, Gl1(), "playlet_center_page_stream").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS68S0100100_46(jCurrentTimeMillis, this, 11), 80), new AConsumerS115S0100000_28((Function1) new ALambdaS930S0100000_46(this, 711), 80));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0194  */
    /* JADX WARN: Type inference failed for: r6v5, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r7v2, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ml1(java.util.HashMap<java.lang.String, java.lang.Object> r18) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.center.vm.PlayletCenterViewModel.ml1(java.util.HashMap):void");
    }
}
