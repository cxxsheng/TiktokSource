package com.ss.android.ugc.aweme.basic.component;

import X.C039G;
import X.C0O4K;
import X.C1000810c2e;
import X.C1003980c7l;
import X.C1004310c8I;
import X.C1004810c96;
import X.C1056660dUj;
import X.C2401111IsM;
import X.C788130Up6;
import X.C972830bJW;
import X.C974770bMe;
import X.C982570bZE;
import X.C982620bZJ;
import X.InterfaceC1005800cAh;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbySnackBarHelper;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyFeedFMPManager;
import com.ss.android.ugc.aweme.basic.monitor.NearbyTabMonitorManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.cache.NearbyFeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.constants.NearbyConstants$SnackBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MANearByComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(151));
    public boolean b = true;

    static {
        ArrayList arrayList = new ArrayList(5);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, State.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestory"));
        arrayList.add(new C0O4K(105, 0, State.ON_CONFIGURATION_CHANGED, false, "onConfigurationChanged"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MANearByComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Disposable disposable;
        Disposable disposable2;
        String aid;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1000810c2e.LIZ.clear();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (NearbyFeedFMPManager.LJIJJLI <= 0) {
                NearbyFeedFMPManager.LJIJJLI = jCurrentTimeMillis;
            }
            if (NearbyTabMonitorManager.LIZ <= 0) {
                NearbyTabMonitorManager.LIZ = jCurrentTimeMillis;
            }
            NearbyTabMonitorManager.LJII = Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0c2c
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (NearbyTabMonitorManager.LJI) {
                        return;
                    }
                    boolean z2 = NearbyTabMonitorManager.LIZIZ;
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    if (!C1021840caZ.LJI()) {
                        return;
                    }
                    NearbyTabMonitorManager.LJFF(3, "", "");
                }
            }, 20L, TimeUnit.SECONDS);
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, 177);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZ("nearby_component", aLambdaS854S0100000_23);
            return;
        }
        if (i == 102) {
            final FragmentActivity activity = getActivity();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (this.b) {
                this.b = false;
                return;
            }
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0c7C
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String scene;
                    NearbySnackBarHelper nearbySnackBarHelper = NearbySnackBarHelper.LIZ;
                    if (!NearbySnackBarHelper.LIZIZ()) {
                        nearbySnackBarHelper.LIZJ();
                        return;
                    }
                    if (NearbySnackBarHelper.LIZJ == 2) {
                        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                        Aweme aweme = NearbySnackBarHelper.LIZLLL;
                        FragmentActivity fragmentActivity = activity;
                        Integer num = NearbySnackBarHelper.LJ;
                        Intrinsics.checkNotNull(num);
                        int iIntValue = num.intValue();
                        NearbyConstants$SnackBar.TriggerScene triggerScene = C1003690c7I.LIZJ;
                        if (triggerScene == null || (scene = triggerScene.getScene()) == null) {
                            scene = "";
                        }
                        c2401111IsM.LLJLLL(iIntValue, fragmentActivity, aweme, "homepage_hot", scene);
                        nearbySnackBarHelper.LIZJ();
                    }
                }
            }, 200L);
            Keva keva = C1003980c7l.LIZ;
            if (C1003980c7l.LJI != null) {
                C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                Aweme aweme = C1003980c7l.LJI;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                c2401111IsM.LJJJJI(activity, aid, "enter_poi_back", 4);
            }
            C1003980c7l.LJI = null;
            C788130Up6.LIZ.getClass();
            InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity);
            if (interfaceC1005800cAh == null || !interfaceC1005800cAh.isUnderRecommendFeed(false) || interfaceC1005800cAh.isUnderRecommendFeed()) {
                return;
            }
            C2401111IsM.LIZIZ.LL(activity);
            return;
        }
        if (i == 103) {
            C1004810c96.LIZ(NearbyPageType.TAB_NEARBY, "main_activity_stop");
            C1004810c96.LIZ(NearbyPageType.TAB_GROUP_BUY, "main_activity_stop");
            return;
        }
        if (i == 104) {
            Collection<NearbyPreloadManager> collectionValues = NearbyPreloadManager.LIZIZ.LIZIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (NearbyPreloadManager nearbyPreloadManager : collectionValues) {
                nearbyPreloadManager.getClass();
                C972830bJW<NearbyC2FeedPreloadManager> c972830bJW = NearbyC2FeedPreloadManager.f8721O;
                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManagerLIZ = C974770bMe.LIZ(nearbyPreloadManager.LIZ);
                if (nearbyC2FeedPreloadManagerLIZ != null) {
                    if (nearbyC2FeedPreloadManagerLIZ.H != null && (!r0.isDisposed()) && (disposable2 = nearbyC2FeedPreloadManagerLIZ.H) != null) {
                        disposable2.dispose();
                    }
                    nearbyC2FeedPreloadManagerLIZ.LIZ();
                }
                NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                if (NearbyFeedPreloadManager.H != null && (!r0.isDisposed()) && (disposable = NearbyFeedPreloadManager.H) != null) {
                    disposable.dispose();
                }
                nearbyFeedPreloadManager.LJII();
                nearbyFeedPreloadManager.LIZJ();
            }
            Lazy lazy = NearbyFeedCacheManager.a;
            C982620bZJ c982620bZJ = C982570bZE.LIZ;
            if (c982620bZJ.LIZIZ.booleanValue()) {
                c982620bZJ.LIZIZ = Boolean.FALSE;
                c982620bZJ.LIZ.onComplete();
                C1056660dUj.LIZJ(BusinessType.FEED_VIDEO, c982620bZJ.LIZJ);
            }
            C1004310c8I c1004310c8I = C1004310c8I.LIZ;
            if (EventBusWrapper.isRegistered(c1004310c8I)) {
                EventBusWrapper.unregister(c1004310c8I);
            }
            Keva keva2 = C1003980c7l.LIZ;
            return;
        }
        if (i == 105) {
            EventBusWrapper.post(new Object() { // from class: X.0c2f
            });
        }
    }
}
