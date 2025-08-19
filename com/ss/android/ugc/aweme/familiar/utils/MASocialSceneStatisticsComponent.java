package com.ss.android.ugc.aweme.familiar.utils;

import X.C039G;
import X.C0O4K;
import X.C1024200ceN;
import X.C997103oM;
import X.InterfaceC1277160jEN;
import Y.ACallableS4S1001000_44;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes40.dex */
public final class MASocialSceneStatisticsComponent extends BaseComponent<ViewModel> implements InterfaceC1277160jEN {
    public static final /* synthetic */ KProperty<Object>[] c;
    public static final /* synthetic */ Collection d;
    public boolean a = true;
    public final C1024200ceN b = new C1024200ceN(14, "app_last_boot_start_time", (String) null, false);

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MASocialSceneStatisticsComponent";
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        SocialTimeStatisticsUtil socialTimeStatisticsUtil = SocialTimeStatisticsUtil.LIZ;
        socialTimeStatisticsUtil.getClass();
        String str = SocialTimeStatisticsUtil.LIZLLL;
        if (str != null) {
            SocialTimeStatisticsUtil.LIZLLL(socialTimeStatisticsUtil, str, -1);
        }
        Disposable disposable = SocialTimeStatisticsUtil.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        SocialTimeStatisticsUtil.LIZ.getClass();
        SocialTimeStatisticsUtil.LJII();
        String str = SocialTimeStatisticsUtil.LIZLLL;
        if (str != null) {
            Task.callInBackground(new ACallableS4S1001000_44(str, 0, 0));
        }
    }

    static {
        ArrayList arrayList = new ArrayList(3);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.BEFORE_SUPER_ON_DESTROY, false, "beforeSuperOnDestroy"));
        arrayList.add(new C0O4K(103, 0, State.ON_PAUSE, false, "onPause"));
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(MASocialSceneStatisticsComponent.class, "lastBootTime", "getLastBootTime()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        c = new KProperty[]{mutablePropertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            BusinessComponentServiceUtils.getAppStateReporter().LIZJ(this);
            return;
        }
        if (i == 102) {
            BusinessComponentServiceUtils.getAppStateReporter().LIZ(this);
        } else if (i == 103 && this.a) {
            this.a = false;
            this.b.LIZIZ(this, c[0], C997103oM.LIZ.LJIIIIZZ);
        }
    }
}
