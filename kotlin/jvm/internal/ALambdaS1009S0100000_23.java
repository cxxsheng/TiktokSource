package kotlin.jvm.internal;

import X.C1022980ccP;
import X.C1022990ccQ;
import X.C2229308hc;
import X.C972310bIg;
import X.C973600bKl;
import X.C987930bhs;
import X.C987950bhu;
import X.C988020bi1;
import X.InterfaceC985870beY;
import X.RunnableC987940bht;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.gesture.NearbyC2GestureView;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2FragmentV2;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basic.experiment.NearbyC2SwipeUpGuideV2Experiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2FeedbackPresent;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager;
import com.ss.android.ugc.aweme.bizmodule.common.switchbutton.ButtonPosition;
import com.ss.android.ugc.aweme.bizmodule.common.switchbutton.NearbyC2SwitchButton;
import com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleGuideKeva;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class ALambdaS1009S0100000_23 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1009S0100000_23(DCardVHDelegate dCardVHDelegate, int i) {
        super(3);
        this.$t = i;
        this.l0 = dCardVHDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1009S0100000_23(HashMap map, HashMap<String, String> map2) {
        super(3);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1009S0100000_23(NearbyC2FragmentV2 nearbyC2FragmentV2, int i) {
        super(3);
        this.$t = i;
        this.l0 = nearbyC2FragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1009S0100000_23(NearbyC2Fragment nearbyC2Fragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = nearbyC2Fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1009S0100000_23(NearbyC2FeedbackPresent nearbyC2FeedbackPresent, int i) {
        super(3);
        this.$t = i;
        this.l0 = nearbyC2FeedbackPresent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1009S0100000_23 aLambdaS1009S0100000_23, Object obj, Object obj2, Object obj3) {
        String finalKey = (String) obj;
        ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(finalKey, "finalKey");
        C1022990ccQ.LIZJ(finalKey, (String) obj2, (HashMap) aLambdaS1009S0100000_23.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1009S0100000_23 aLambdaS1009S0100000_23, Object obj, Object obj2, Object obj3) {
        DCardLynxLayer.LoadStatus status = (DCardLynxLayer.LoadStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.isFailed()) {
            ((DCardVHDelegate) aLambdaS1009S0100000_23.l0).LJIIJ(DCardVHDelegate.SkipCardReason.LOAD_FAILED);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1009S0100000_23 aLambdaS1009S0100000_23, Object obj, Object obj2, Object obj3) {
        String finalKey = (String) obj;
        ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(finalKey, "finalKey");
        C1022980ccP.LIZIZ(finalKey, (String) obj2, (HashMap) aLambdaS1009S0100000_23.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1009S0100000_23 aLambdaS1009S0100000_23, Object obj, Object obj2, Object obj3) {
        ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        NearbyLongClickFrameLayout itemView = (NearbyLongClickFrameLayout) obj3;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        InterfaceC985870beY interfaceC985870beY = ((NearbyC2FeedbackPresent) aLambdaS1009S0100000_23.l0).n.q0().LJIIJ;
        if (interfaceC985870beY != null) {
            interfaceC985870beY.LJJIIJ(((NearbyC2FeedbackPresent) aLambdaS1009S0100000_23.l0).f, itemView, false, itemView.getHeight());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1009S0100000_23 aLambdaS1009S0100000_23, Object obj, Object obj2, Object obj3) {
        boolean z;
        Object obj4;
        Object next;
        Boolean bool;
        Object next2;
        Boolean bool2;
        NearbyContainerViewModel nearbyContainerViewModelHV;
        MutableLiveData<Boolean> tryShowGuideUp;
        C973600bKl event = (C973600bKl) obj;
        List tagResult = (List) obj2;
        long jLongValue = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(tagResult, "tagResult");
        NearbyC2FragmentV2 nearbyC2FragmentV2 = (NearbyC2FragmentV2) aLambdaS1009S0100000_23.l0;
        nearbyC2FragmentV2.getClass();
        if (event.LIZ == RefreshScene.NOW && (event.LIZIZ.scroll2Top() || event.LIZIZ == RefreshType.INIT)) {
            NearbyPageType nearbyPageType = nearbyC2FragmentV2.f7938m;
            if (event.LIZIZ == RefreshType.INIT) {
                z = true;
            } else {
                z = false;
            }
            Iterator it = tagResult.iterator();
            while (true) {
                obj4 = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C972310bIg) next).LIZ, "diamond")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C972310bIg c972310bIg = (C972310bIg) next;
            if (c972310bIg != null) {
                bool = c972310bIg.LIZIZ;
            } else {
                bool = null;
            }
            Iterator it2 = tagResult.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (Intrinsics.areEqual(((C972310bIg) next2).LIZ, "feed")) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C972310bIg c972310bIg2 = (C972310bIg) next2;
            if (c972310bIg2 != null) {
                bool2 = c972310bIg2.LIZIZ;
            } else {
                bool2 = null;
            }
            C2229308hc.LIZ(nearbyPageType, z, bool, bool2, jLongValue);
            if (event.LIZIZ == RefreshType.INIT) {
                NearbyInnerCacheManager.a.LJFF(nearbyC2FragmentV2.GV());
                if (NearbyC2SwipeUpGuideV2Experiment.LIZLLL) {
                    Iterator it3 = tagResult.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next3 = it3.next();
                        if (Intrinsics.areEqual(((C972310bIg) next3).LIZ, "feed")) {
                            obj4 = next3;
                            break;
                        }
                    }
                    C972310bIg c972310bIg3 = (C972310bIg) obj4;
                    if (c972310bIg3 != null && Intrinsics.areEqual(c972310bIg3.LIZIZ, Boolean.TRUE) && (nearbyContainerViewModelHV = nearbyC2FragmentV2.HV()) != null && (tryShowGuideUp = nearbyContainerViewModelHV.getTryShowGuideUp()) != null) {
                        tryShowGuideUp.setValue(Boolean.TRUE);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1009S0100000_23 aLambdaS1009S0100000_23, Object obj, Object obj2, Object obj3) {
        boolean z;
        Object obj4;
        Object next;
        Boolean bool;
        Object next2;
        Boolean bool2;
        C973600bKl event = (C973600bKl) obj;
        List tagResult = (List) obj2;
        long jLongValue = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(tagResult, "tagResult");
        NearbyC2Fragment nearbyC2Fragment = (NearbyC2Fragment) aLambdaS1009S0100000_23.l0;
        nearbyC2Fragment.getClass();
        if (event.LIZ == RefreshScene.NOW && (event.LIZIZ.scroll2Top() || event.LIZIZ == RefreshType.INIT)) {
            NearbyPageType nearbyPageType = nearbyC2Fragment.f7938m;
            if (event.LIZIZ == RefreshType.INIT) {
                z = true;
            } else {
                z = false;
            }
            Iterator it = tagResult.iterator();
            while (true) {
                obj4 = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C972310bIg) next).LIZ, "diamond")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C972310bIg c972310bIg = (C972310bIg) next;
            if (c972310bIg != null) {
                bool = c972310bIg.LIZIZ;
            } else {
                bool = null;
            }
            Iterator it2 = tagResult.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (Intrinsics.areEqual(((C972310bIg) next2).LIZ, "feed")) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C972310bIg c972310bIg2 = (C972310bIg) next2;
            if (c972310bIg2 != null) {
                bool2 = c972310bIg2.LIZIZ;
            } else {
                bool2 = null;
            }
            C2229308hc.LIZ(nearbyPageType, z, bool, bool2, jLongValue);
            if (event.LIZIZ == RefreshType.INIT) {
                NearbyInnerCacheManager.a.LJFF(nearbyC2Fragment.RV());
                C987930bhs c987930bhs = (C987930bhs) nearbyC2Fragment.g1.getValue();
                C988020bi1 c988020bi1 = c987930bhs.d;
                if (c988020bi1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guideManager");
                    c988020bi1 = null;
                }
                if (c988020bi1.LIZ) {
                    NearbyFeedStyleGuideKeva nearbyFeedStyleGuideKeva = c988020bi1.LIZIZ;
                    NearbyFeedStyle feedStyle = NearbyFeedStyle.DUAL;
                    if (!nearbyFeedStyleGuideKeva.LJ(feedStyle)) {
                        NearbyFeedStyleGuideKeva nearbyFeedStyleGuideKeva2 = c988020bi1.LIZIZ;
                        nearbyFeedStyleGuideKeva2.getClass();
                        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
                        Keva keva = nearbyFeedStyleGuideKeva2.LIZ;
                        String strName = feedStyle.name();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(nearbyFeedStyleGuideKeva2.LIZLLL());
                        sb.append("_has_done_first_guide_");
                        sb.append(strName);
                        if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                            C987950bhu c987950bhu = c987930bhs.e;
                            if (c987950bhu == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("feedStyleMob");
                                c987950bhu = null;
                            }
                            c987950bhu.LIZIZ(true);
                            c987930bhs.a.setValue(new NearbyFeedStyleAnimEvent(NearbyFeedStyleAnimEvent.AnimStyle.NORMAL, NearbyFeedStyleAnimEvent.Action.SHOW, false, false, 12));
                        }
                    }
                }
                if (NearbyC2SwipeUpGuideV2Experiment.LIZLLL) {
                    Iterator it3 = tagResult.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next3 = it3.next();
                        if (Intrinsics.areEqual(((C972310bIg) next3).LIZ, "feed")) {
                            obj4 = next3;
                            break;
                        }
                    }
                    C972310bIg c972310bIg3 = (C972310bIg) obj4;
                    if (c972310bIg3 != null && Intrinsics.areEqual(c972310bIg3.LIZIZ, Boolean.TRUE)) {
                        NearbyC2GestureView nearbyC2GestureView = (NearbyC2GestureView) nearbyC2Fragment.V0.getValue();
                        if (nearbyC2GestureView.LIZJ(nearbyC2GestureView.LIZLLL)) {
                            RunnableC987940bht runnableC987940bht = new RunnableC987940bht(nearbyC2GestureView);
                            nearbyC2GestureView.LJIIJJI = runnableC987940bht;
                            TimonTransmit.android_view_View_postDelayed(nearbyC2GestureView.LIZIZ, runnableC987940bht, nearbyC2GestureView.LJIIIIZZ * 1000);
                        }
                    }
                }
                NearbyC2SwitchButton nearbyC2SwitchButton = nearbyC2Fragment.M;
                if (nearbyC2SwitchButton != null) {
                    View view = nearbyC2SwitchButton.LJ;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    nearbyC2SwitchButton.LIZLLL.LIZIZ(ButtonPosition.BOTTOM);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
