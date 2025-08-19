package kotlin.jvm.internal;

import X.C1000600c2J;
import X.C1002310c54;
import X.C1002590c5W;
import X.C1006140cBF;
import X.C1007220cCz;
import X.C1016110cRK;
import X.C1016120cRL;
import X.C1016130cRM;
import X.C1016140cRN;
import X.C1016150cRO;
import X.C1020630cYc;
import X.C556160Lkp;
import X.C787900Uoj;
import X.C960900b0H;
import X.C974350bLy;
import X.C976470bPO;
import X.C980180bVN;
import X.C997300bwz;
import X.InterfaceC995530bu8;
import X.RunnableC974630bMQ;
import android.animation.AnimatorSet;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.InPagePreloadHandler;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.InPagePreloadHandler$preload$1;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.MultiTabClickPreloadHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.ui.NearbyC2DiamondBulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyBottomDialogFragment;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.RoundedNativeContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.anniex.RoundedAnnieXContainerView;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2DiamondLynxLoadAsyncExp;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.RoundedBulletContainerView;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes17.dex */
public class ALambdaS297S0300000_23 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS297S0300000_23(C1016150cRO c1016150cRO, C1016140cRN c1016140cRN, NearbyBottomDialogFragment nearbyBottomDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1016150cRO;
        this.l2 = c1016140cRN;
        this.l0 = nearbyBottomDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS297S0300000_23(Fragment fragment, C974350bLy c974350bLy, NearbyPageType nearbyPageType, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l2 = c974350bLy;
        this.l1 = nearbyPageType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS297S0300000_23(InPagePreloadHandler inPagePreloadHandler, InPagePreloadHandler$preload$1 inPagePreloadHandler$preload$1, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = inPagePreloadHandler;
        this.l2 = inPagePreloadHandler$preload$1;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS297S0300000_23(CityChangeHandler cityChangeHandler, C1000600c2J c1000600c2J, NearbyCities.CityBean cityBean, int i) {
        super(0);
        this.$t = i;
        this.l2 = cityChangeHandler;
        this.l1 = c1000600c2J;
        this.l0 = cityBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS297S0300000_23(User user, User user2, Ref.ObjectRef<UrlModel> objectRef, Ref.ObjectRef<UrlModel> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l2 = user;
        this.l1 = user2;
        this.l0 = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        ((GuessLikeContainer) aLambdaS297S0300000_23.l2).LJIJ((GuessLikePageViewModel) aLambdaS297S0300000_23.l0, (C976470bPO) aLambdaS297S0300000_23.l1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        ((HandlerQueryTypeHandler) aLambdaS297S0300000_23.l2).notifyPageDataChange((FeedItemList) aLambdaS297S0300000_23.l0, (C1020630cYc) aLambdaS297S0300000_23.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0buL] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        final NearbyC2DiamondBulletCard nearbyC2DiamondBulletCard = (NearbyC2DiamondBulletCard) aLambdaS297S0300000_23.l2;
        InterfaceC995530bu8<T> interfaceC995530bu8 = nearbyC2DiamondBulletCard.a;
        if (interfaceC995530bu8 != 0) {
            final C980180bVN c980180bVN = (C980180bVN) aLambdaS297S0300000_23.l0;
            interfaceC995530bu8.LJFF(c980180bVN.LIZJ, (Uri) aLambdaS297S0300000_23.l1, nearbyC2DiamondBulletCard.c, new IBulletLifeCycle.Base() { // from class: X.0buL
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onKitViewCreate(uri, iKitViewService);
                    if (NearbyC2DiamondLynxLoadAsyncExp.LIZ()) {
                        nearbyC2DiamondBulletCard.LIZLLL(c980180bVN);
                    }
                }
            }, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        ((GuessLikeContainer) aLambdaS297S0300000_23.l2).LJIIZILJ((GuessLikePageViewModel) aLambdaS297S0300000_23.l0, (C976470bPO) aLambdaS297S0300000_23.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        Fragment fragment = (Fragment) aLambdaS297S0300000_23.l0;
        if (fragment instanceof NearbyC2BaseFragment) {
            LifecycleRegistry lifecycleRegistry = ((NearbyC2BaseFragment) fragment).GV().c;
            final C974350bLy c974350bLy = (C974350bLy) aLambdaS297S0300000_23.l2;
            final NearbyPageType nearbyPageType = (NearbyPageType) aLambdaS297S0300000_23.l1;
            lifecycleRegistry.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0bM0
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_STOP) {
                        onStop();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                public final void onStop() {
                    C974350bLy c974350bLy2 = c974350bLy;
                    NearbyPageType nearbyPageType2 = nearbyPageType;
                    Map<NearbyPageType, Set<String>> map = c974350bLy2.LIZLLL;
                    Map map2 = (Map) ((LinkedHashMap) c974350bLy2.LIZIZ).get(nearbyPageType2.name());
                    Map map3 = null;
                    if (map2 != null) {
                        if (map2.size() > 20) {
                            map2 = null;
                        }
                        map3 = map2;
                    }
                    ThreadPoolHelper.getScheduledExecutor().schedule(new C08DA(nearbyPageType2, "all_last_load_lynx_config", map3, map), 5L, TimeUnit.SECONDS);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        Fragment fragment = ((InPagePreloadHandler) aLambdaS297S0300000_23.l1).LJFF;
        if (fragment instanceof NearbyC2BaseFragment) {
            LifecycleRegistry lifecycleRegistry = ((NearbyC2BaseFragment) fragment).GV().c;
            final InPagePreloadHandler$preload$1 inPagePreloadHandler$preload$1 = (InPagePreloadHandler$preload$1) aLambdaS297S0300000_23.l2;
            final Context context = (Context) aLambdaS297S0300000_23.l0;
            final InPagePreloadHandler inPagePreloadHandler = (InPagePreloadHandler) aLambdaS297S0300000_23.l1;
            lifecycleRegistry.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0bMB
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    Lazy lazy = UtilsKt.LIZ;
                    RunnableC974630bMQ runnableC974630bMQ = inPagePreloadHandler$preload$1.a;
                    if (runnableC974630bMQ != null) {
                        runnableC974630bMQ.LIZ();
                    }
                    C974340bLx c974340bLx = C974340bLx.LIZ;
                    Context context2 = context;
                    NearbyPageType nearbyPageType = inPagePreloadHandler.LJ;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
                    C974340bLx.LIZLLL.LIZJ(context2, nearbyPageType);
                    C974340bLx.LJ.LJ(context2, nearbyPageType);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        IUserService iUserService = C556160Lkp.LIZ;
        String uid = ((User) aLambdaS297S0300000_23.l2).getUid();
        if (uid == null) {
            uid = "";
        }
        iUserService.LJJIJIIJI(new C960900b0H(uid, (UrlModel) ((Ref.ObjectRef) aLambdaS297S0300000_23.l1).element, (UrlModel) ((Ref.ObjectRef) aLambdaS297S0300000_23.l0).element));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        Fragment fragment = ((MultiTabClickPreloadHandler) aLambdaS297S0300000_23.l2).LJFF;
        if (fragment instanceof NearbyC2BaseFragment) {
            LifecycleRegistry lifecycleRegistry = ((NearbyC2BaseFragment) fragment).GV().c;
            final RunnableC974630bMQ runnableC974630bMQ = (RunnableC974630bMQ) aLambdaS297S0300000_23.l0;
            final Context context = (Context) aLambdaS297S0300000_23.l1;
            final MultiTabClickPreloadHandler multiTabClickPreloadHandler = (MultiTabClickPreloadHandler) aLambdaS297S0300000_23.l2;
            lifecycleRegistry.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0bM8
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    Lazy lazy = UtilsKt.LIZ;
                    RunnableC974630bMQ runnableC974630bMQ2 = runnableC974630bMQ;
                    if (runnableC974630bMQ2 != null) {
                        runnableC974630bMQ2.LIZ();
                    }
                    C974340bLx c974340bLx = C974340bLx.LIZ;
                    Context context2 = context;
                    NearbyPageType nearbyPageType = multiTabClickPreloadHandler.LJ;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
                    C974340bLx.LIZLLL.LIZJ(context2, nearbyPageType);
                    C974340bLx.LJ.LJ(context2, nearbyPageType);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        RoundedBulletContainerView roundedBulletContainerView = (RoundedBulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C1016150cRO) aLambdaS297S0300000_23.l1, R.id.but);
        ((C1016120cRL) aLambdaS297S0300000_23.l2).LJIIIIZZ((NearbyBottomDialogFragment) aLambdaS297S0300000_23.l0, roundedBulletContainerView, (RoundedNativeContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C1016150cRO) aLambdaS297S0300000_23.l1, R.id.ryk));
        roundedBulletContainerView.setDiamondContext((NearbyBottomDialogFragment) aLambdaS297S0300000_23.l0);
        ((C1016120cRL) aLambdaS297S0300000_23.l2).LJII = roundedBulletContainerView;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        RoundedBulletContainerView roundedBulletContainerView = (RoundedBulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C1016150cRO) aLambdaS297S0300000_23.l1, R.id.but);
        ((C1016140cRN) aLambdaS297S0300000_23.l2).LJIIIIZZ((NearbyBottomDialogFragment) aLambdaS297S0300000_23.l0, roundedBulletContainerView, (RoundedNativeContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C1016150cRO) aLambdaS297S0300000_23.l1, R.id.ryk));
        roundedBulletContainerView.setDiamondContext((NearbyBottomDialogFragment) aLambdaS297S0300000_23.l0);
        ((C1016140cRN) aLambdaS297S0300000_23.l2).LJII = roundedBulletContainerView;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        RoundedAnnieXContainerView roundedAnnieXContainerView = (RoundedAnnieXContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C1016150cRO) aLambdaS297S0300000_23.l1, R.id.azt);
        ((C1016130cRM) aLambdaS297S0300000_23.l2).LJIIIIZZ((NearbyBottomDialogFragment) aLambdaS297S0300000_23.l0, roundedAnnieXContainerView, (RoundedNativeContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C1016150cRO) aLambdaS297S0300000_23.l1, R.id.ryk));
        roundedAnnieXContainerView.setDiamondContext((NearbyBottomDialogFragment) aLambdaS297S0300000_23.l0);
        ((C1016130cRM) aLambdaS297S0300000_23.l2).LJII = roundedAnnieXContainerView;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        RoundedAnnieXContainerView roundedAnnieXContainerView = (RoundedAnnieXContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C1016150cRO) aLambdaS297S0300000_23.l1, R.id.azt);
        ((C1016110cRK) aLambdaS297S0300000_23.l2).LJIIIIZZ((NearbyBottomDialogFragment) aLambdaS297S0300000_23.l0, roundedAnnieXContainerView, (RoundedNativeContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C1016150cRO) aLambdaS297S0300000_23.l1, R.id.ryk));
        roundedAnnieXContainerView.setDiamondContext((NearbyBottomDialogFragment) aLambdaS297S0300000_23.l0);
        ((C1016110cRK) aLambdaS297S0300000_23.l2).LJII = roundedAnnieXContainerView;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        Function0 function0 = (Function0) aLambdaS297S0300000_23.l2;
        if (function0 != null) {
            function0.invoke();
        }
        NearbyContainerFragment nearbyContainerFragment = (NearbyContainerFragment) aLambdaS297S0300000_23.l0;
        View view = (View) aLambdaS297S0300000_23.l1;
        nearbyContainerFragment.getClass();
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i2__res_0x7f0a3e1a);
        ArrayList arrayList = new ArrayList();
        C1007220cCz.LIZ(arrayList, C1007220cCz.LIZJ(false));
        C1007220cCz.LIZ(arrayList, C1007220cCz.LJ(false));
        C1007220cCz.LIZ(arrayList, C1007220cCz.LIZLLL(frameLayout, false));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS297S0300000_23 aLambdaS297S0300000_23) {
        String name;
        C1002590c5W.LIZ(((CityChangeHandler) aLambdaS297S0300000_23.l2).LIZJ).post(new C787900Uoj(((CityChangeHandler) aLambdaS297S0300000_23.l2).LIZJ));
        C1000600c2J c1000600c2J = (C1000600c2J) aLambdaS297S0300000_23.l1;
        if (c1000600c2J.LIZIZ) {
            c1000600c2J.LIZ = false;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CityChangeHandler cityChangeHandler = (CityChangeHandler) aLambdaS297S0300000_23.l2;
            NearbyCities.CityBean cityBean = (NearbyCities.CityBean) aLambdaS297S0300000_23.l0;
            linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(cityChangeHandler.LIZJ));
            NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
            String str = "";
            if (cityBeanLIZ == null || (name = cityBeanLIZ.getName()) == null) {
                name = "";
            }
            linkedHashMap.put("from_city_name", name);
            String name2 = cityBean.getName();
            if (name2 != null) {
                str = name2;
            }
            linkedHashMap.put("to_city_name", str);
            linkedHashMap.put("click_type", "none");
            C1002310c54.LIZJ("life_window_city_change_click", linkedHashMap);
        }
        ((C1000600c2J) aLambdaS297S0300000_23.l1).LIZIZ = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS297S0300000_23(MultiTabClickPreloadHandler multiTabClickPreloadHandler, RunnableC974630bMQ runnableC974630bMQ, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = multiTabClickPreloadHandler;
        this.l0 = runnableC974630bMQ;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS297S0300000_23(Function0 function0, Function0<Unit> function02, NearbyContainerFragment nearbyContainerFragment, View view) {
        super(0);
        this.$t = view;
        this.l2 = function0;
        this.l0 = function02;
        this.l1 = nearbyContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS297S0300000_23(NearbyC2DiamondBulletCard nearbyC2DiamondBulletCard, C980180bVN c980180bVN, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l2 = nearbyC2DiamondBulletCard;
        this.l0 = c980180bVN;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS297S0300000_23(GuessLikeContainer guessLikeContainer, GuessLikePageViewModel guessLikePageViewModel, C976470bPO c976470bPO, int i) {
        super(0);
        this.$t = i;
        this.l2 = guessLikeContainer;
        this.l0 = guessLikePageViewModel;
        this.l1 = c976470bPO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS297S0300000_23(HandlerQueryTypeHandler handlerQueryTypeHandler, FeedItemList feedItemList, C1020630cYc c1020630cYc, int i) {
        super(0);
        this.$t = i;
        this.l2 = handlerQueryTypeHandler;
        this.l0 = feedItemList;
        this.l1 = c1020630cYc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS297S0300000_23(C1016150cRO c1016150cRO, C1016120cRL c1016120cRL, NearbyBottomDialogFragment nearbyBottomDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1016150cRO;
        this.l2 = c1016120cRL;
        this.l0 = nearbyBottomDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS297S0300000_23(C1016150cRO c1016150cRO, C1016130cRM c1016130cRM, NearbyBottomDialogFragment nearbyBottomDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1016150cRO;
        this.l2 = c1016130cRM;
        this.l0 = nearbyBottomDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS297S0300000_23(C1016150cRO c1016150cRO, C1016110cRK c1016110cRK, NearbyBottomDialogFragment nearbyBottomDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1016150cRO;
        this.l2 = c1016110cRK;
        this.l0 = nearbyBottomDialogFragment;
    }
}
