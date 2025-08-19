package com.ss.android.ugc.aweme.feed.component;

import X.C039G;
import X.C0O4K;
import X.C1BPH;
import X.InterfaceC1146810fq8;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.MAQuitOptExp;
import com.ss.android.ugc.aweme.feed.experiment.MAQuitOptTimeExp;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MARecommendFeedQuitOptComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection e;
    public boolean b;
    public long a = -1;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 364));
    public final MARecommendFeedQuitOptComponent$handles$1 d = new MessageQueue.IdleHandler() { // from class: com.ss.android.ugc.aweme.feed.component.MARecommendFeedQuitOptComponent$handles$1
        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            LifecycleOwnerKt.getLifecycleScope(this.LIZ.getActivity()).launchWhenResumed(new MARecommendFeedQuitOptComponent$handles$1$1$1(this.LIZ, null));
            return false;
        }
    };

    static {
        ArrayList arrayList = new ArrayList(4);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(104, 0, State.ON_PAUSE, false, "onPause"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MARecommendFeedQuitOptComponent";
    }

    public static void LLFZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "unknow";
        }
        eventMapBuilderNewBuilder.appendParam("topTab", str);
        if (str2 == null) {
            str2 = "unknow";
        }
        eventMapBuilderNewBuilder.appendParam("bottomTab", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("where_fake_quit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.component.MARecommendFeedQuitOptComponent", "com.ss.android.ugc.aweme.feed.component.MARecommendFeedQuitOptComponent", "mobWhereQuit", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        String stringExtra;
        String strCurrentShowTab;
        Intent intent;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
            FragmentActivity activity = getActivity();
            String strCurrentShowTab2 = null;
            if (activity != null && (intent = activity.getIntent()) != null) {
                stringExtra = intent.getStringExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB");
            } else {
                stringExtra = null;
            }
            boolean zIsNonNullOrEmpty = IMExtensionsKt.isNonNullOrEmpty(stringExtra);
            if (this.b && ((Boolean) MAQuitOptExp.LIZIZ.getValue()).booleanValue() && this.a != -1 && jCurrentTimeMillis >= ((Number) MAQuitOptTimeExp.LIZ.getValue()).intValue() && !zIsNonNullOrEmpty) {
                this.a = -1L;
                this.b = false;
                String strLJII = C1BPH.LIZJ.LJII();
                if (strLJII == null) {
                    strLJII = "homepage_hot";
                }
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    strCurrentShowTab = bottomTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab2 = topTabAbility.currentShowTab(true);
                }
                if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home") || !Intrinsics.areEqual(strCurrentShowTab2, strLJII)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (strCurrentShowTab2 == null) {
                        strCurrentShowTab2 = "unknow";
                    }
                    eventMapBuilderNewBuilder.appendParam("topTab", strCurrentShowTab2);
                    if (strCurrentShowTab == null) {
                        strCurrentShowTab = "unknow";
                    }
                    eventMapBuilderNewBuilder.appendParam("bottomTab", strCurrentShowTab);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("where_switch_to_homepage_hot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.component.MARecommendFeedQuitOptComponent", "com.ss.android.ugc.aweme.feed.component.MARecommendFeedQuitOptComponent", "mobWhereSwitch", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    InterfaceC1146810fq8 homeRouteAbility = EzHomePage.INSTANCE.getHomeRouteAbility();
                    if (homeRouteAbility != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("tabid", strLJII);
                        bundle2.putString("enter_from", "back_hot_launch");
                        bundle2.putString("enter_method", "back_hot_launch");
                        bundle2.putString("route_cid", "MARecommendFeedQuitOptComponent_onResume");
                        homeRouteAbility.z81(bundle2, getActivity());
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == 102) {
            Looper.myQueue().addIdleHandler(this.d);
        } else if (i == 103) {
            Looper.myQueue().removeIdleHandler(this.d);
        }
    }
}
