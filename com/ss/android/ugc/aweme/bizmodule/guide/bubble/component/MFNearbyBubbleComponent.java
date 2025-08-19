package com.ss.android.ugc.aweme.bizmodule.guide.bubble.component;

import X.C039G;
import X.C0O4K;
import X.C1004400c8R;
import X.C1004810c96;
import X.C1BTA;
import X.C2209551BTa;
import X.C2210121BVf;
import X.InterfaceC1005090c9Y;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.component.MFNearbyBubbleComponent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabBubble;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes17.dex */
public final class MFNearbyBubbleComponent extends BaseComponent<ViewModel> implements InterfaceC1005090c9Y {
    public static final /* synthetic */ Collection e;
    public C1004400c8R a;
    public View b;
    public boolean c;
    public boolean d;

    static {
        ArrayList arrayList = new ArrayList(2);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFNearbyBubbleComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC1005090c9Y
    public final C1004400c8R getViewModel() {
        return this.a;
    }

    @Override // X.InterfaceC1005090c9Y
    public final View pV() {
        return this.b;
    }

    @Override // X.InterfaceC1005090c9Y
    public final boolean wO0() {
        if (this.d && !this.c) {
            return true;
        }
        return false;
    }

    @Subscribe
    public final void onDismissTitleTabEvent(C2209551BTa event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ) {
            C1004810c96.LIZ(NearbyPageType.TAB_GROUP_BUY, "dismiss_title");
            C1004810c96.LIZ(NearbyPageType.TAB_NEARBY, "dismiss_title");
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (BaseMainPageExperimentHelper.LIZJ()) {
                EventBusWrapper.register(this);
                this.a = (C1004400c8R) ViewModelProviders.of(getActivity()).get(C1004400c8R.class);
                C1BTA.LIZIZ.LJ(new Runnable() { // from class: X.0cCZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View tabView;
                        final MFNearbyBubbleComponent mFNearbyBubbleComponent = this.a;
                        mFNearbyBubbleComponent.getClass();
                        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        if (topTabAbility != null) {
                            tabView = topTabAbility.getTabView("homepage_nearby");
                        } else {
                            tabView = null;
                        }
                        mFNearbyBubbleComponent.b = tabView;
                        if (tabView != null) {
                            tabView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0cCX
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                                    C1004400c8R c1004400c8R;
                                    MutableLiveData<Boolean> mutableLiveData;
                                    MFNearbyBubbleComponent mFNearbyBubbleComponent2 = mFNearbyBubbleComponent;
                                    mFNearbyBubbleComponent2.d = true;
                                    if (!mFNearbyBubbleComponent2.c && (c1004400c8R = mFNearbyBubbleComponent2.a) != null && (mutableLiveData = c1004400c8R.a) != null) {
                                        mutableLiveData.setValue(Boolean.TRUE);
                                    }
                                    View view2 = mFNearbyBubbleComponent.b;
                                    if (view2 != null) {
                                        view2.removeOnLayoutChangeListener(this);
                                    }
                                }
                            });
                            C788130Up6 c788130Up6 = C788130Up6.LIZ;
                            FragmentActivity activity = mFNearbyBubbleComponent.getActivity();
                            c788130Up6.getClass();
                            C788130Up6.LJ(InterfaceC1005090c9Y.class, mFNearbyBubbleComponent, activity);
                            C565630M0g c565630M0g = AbstractC21647719h2.w;
                            FragmentActivity activity2 = mFNearbyBubbleComponent.getActivity();
                            c565630M0g.getClass();
                            C565630M0g.LIZ(activity2);
                            C2210121BVf.LIZ(MultiTabBubble.NEARBY_CLOD_LAUNCH, new InterfaceC2210461BWn() { // from class: X.0cCa
                                @Override // X.InterfaceC2210461BWn
                                public final void LIZ() {
                                    C1004810c96.LIZ(NearbyPageType.TAB_NEARBY, "multi_tab");
                                    C1004810c96.LIZ(NearbyPageType.TAB_GROUP_BUY, "multi_tab");
                                }

                                @Override // X.InterfaceC2210461BWn
                                public final void LIZIZ() {
                                    C1004810c96.LIZ(NearbyPageType.TAB_NEARBY, "multi_tab");
                                    C1004810c96.LIZ(NearbyPageType.TAB_GROUP_BUY, "multi_tab");
                                }
                            });
                            InterfaceC2210461BWn interfaceC2210461BWn = new InterfaceC2210461BWn() { // from class: X.0cCb
                                @Override // X.InterfaceC2210461BWn
                                public final void LIZIZ() {
                                }

                                @Override // X.InterfaceC2210461BWn
                                public final void LIZ() {
                                    C1004810c96.LIZ(NearbyPageType.TAB_NEARBY, "multi_tab");
                                    C1004810c96.LIZ(NearbyPageType.TAB_GROUP_BUY, "multi_tab");
                                }
                            };
                            C2210121BVf.LIZ(MultiTabBubble.NEARBY_ON_RECOMMEND, interfaceC2210461BWn);
                            C2210121BVf.LIZ(MultiTabBubble.XTAB_NEARBY_ON_RECOMMEND, interfaceC2210461BWn);
                            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                            C03HC.LIZ().LIZIZ.observe(mFNearbyBubbleComponent.getActivity(), new C851503Eg(new ALambdaS907S0100000_23(mFNearbyBubbleComponent, 293)), false);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (i == 102) {
            EventBusWrapper.unregister(this);
            C2210121BVf.LIZJ(MultiTabBubble.NEARBY_CLOD_LAUNCH);
            C2210121BVf.LIZJ(MultiTabBubble.NEARBY_ON_RECOMMEND);
            C2210121BVf.LIZJ(MultiTabBubble.XTAB_NEARBY_ON_RECOMMEND);
        }
    }
}
