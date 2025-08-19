package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay;

import X.C1093450eS4;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.data.AutoPlayRepo;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AutoPlayViewModel extends QViewModel {
    public static final /* synthetic */ int i = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 349));
    public final QLiveData<String> b = new QLiveData<>();
    public final QLiveData<String> c = new QLiveData<>();
    public final QLiveData<String> d = new QLiveData<>();
    public final QLiveData<String> e = new QLiveData<>();
    public final QLiveData<Integer> f = new QLiveData<>();
    public final QLiveData<Integer> g = new QLiveData<>();
    public final QLiveData<String> h = new QLiveData<>();

    @JvmStatic
    public static final boolean al1(String str) {
        return C1093450eS4.LIZIZ(str);
    }

    public final QLiveData<Boolean> Yk1() {
        return (QLiveData) this.a.getValue();
    }

    public final boolean Zk1() {
        return Intrinsics.areEqual(Yk1().getValue(), Boolean.TRUE);
    }

    public static boolean bl1() {
        AutoPlayExperiment.LIZ.getClass();
        if (AutoPlayExperiment.LIZIZ().LJIIIIZZ() && AutoPlayExperiment.LIZIZ().LJ()) {
            return true;
        }
        return false;
    }

    public static void cl1(AutoPlayViewModel autoPlayViewModel) {
        int i2;
        boolean zZk1 = autoPlayViewModel.Zk1();
        if (zZk1) {
            if (autoPlayViewModel.Zk1()) {
                ToastOpt.LJ(R.string.__res_0x7f1119c1, AFLambdaS417S0000000_4.get$arr$(53), AppContextManager.INSTANCE.getApplicationContext());
                autoPlayViewModel.Yk1().postValue(Boolean.FALSE);
            }
        } else if (!autoPlayViewModel.Zk1()) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (Intrinsics.areEqual(LiveAudienceAvatarConfig.DEFAULT, "swipe")) {
                i2 = R.string.__res_0x7f1119c4;
            } else {
                i2 = R.string.__res_0x7f1119c3;
            }
            ToastOpt.LJ(i2, AFLambdaS417S0000000_4.get$arr$(54), applicationContext);
            autoPlayViewModel.Yk1().postValue(Boolean.TRUE);
        }
        if (bl1()) {
            AutoPlayRepo.LIZJ("auto_play_key", !zZk1);
        }
    }
}
