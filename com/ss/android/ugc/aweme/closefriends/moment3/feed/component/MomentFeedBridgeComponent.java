package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C0O4K;
import X.C1075890dzk;
import X.C1402430mUQ;
import X.C1402880mV9;
import X.C1402980mVJ;
import X.C1404260mXN;
import X.C1655110t3y;
import X.C21629419e5;
import X.C852003El;
import X.C982903m4;
import X.C983003m5;
import X.InterfaceC1400690mRc;
import X.InterfaceC1403140mVZ;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.components.FeedState;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS79S0201000_29;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentFeedBridgeComponent extends MomentBaseFeedComponent {
    public static final /* synthetic */ Collection p;
    public InterfaceC1403140mVZ o;

    static {
        ArrayList arrayList = new ArrayList(2);
        p = arrayList;
        FeedState feedState = FeedState.STRING_STATE_NULL;
        arrayList.add(new C0O4K(201, 1, feedState, false, "onPageSelected"));
        arrayList.add(new C0O4K(202, 1, feedState, false, "invokeViewHolderSelected"));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public final void LJJLJLI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final Collection getComponentMessages() {
        return p;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentFeedBridgeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedBridgeComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        C983003m5<List<InterfaceC1400690mRc>> c983003m5;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LJIILIIL().P30().observe(lifecycleOwner, new C852003El(new ALambdaS913S0100000_29(this, 141)));
        LJIILIIL().u81().observe(lifecycleOwner, new C852003El(new ALambdaS885S0100000_1(this, 76)));
        C1402880mV9 c1402880mV9LJJLI = LJJLI();
        if (c1402880mV9LJJLI != null && (c983003m5 = c1402880mV9LJJLI.k) != null) {
            c983003m5.observe(lifecycleOwner, new C852003El(new ALambdaS913S0100000_29(this, 142)));
        }
    }

    public final IFeedViewHolder LJLIL(int i) {
        int childCount;
        VideoItemParams videoItemParams;
        Integer numValueOf;
        VerticalViewPager viewPager = this.a.feedViewPagerContext().a.getViewPager();
        if (viewPager != null) {
            childCount = viewPager.getChildCount();
        } else {
            childCount = 0;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            IFeedViewHolder curViewHolderByPosition = this.a.feedViewPagerContext().a.getCurViewHolderByPosition(i2);
            if (curViewHolderByPosition != null && (videoItemParams = curViewHolderByPosition.getVideoItemParams()) != null && (numValueOf = Integer.valueOf(videoItemParams.LJIJ())) != null && numValueOf.intValue() == i) {
                return curViewHolderByPosition;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public void onInternalEvent(C21629419e5 c21629419e5) {
        C1655110t3y c1655110t3y;
        C1402880mV9 c1402880mV9LJJLI;
        Aweme currentAweme;
        super.onInternalEvent(c21629419e5);
        if (c21629419e5 != null && c21629419e5.LIZ == 55) {
            Object obj = c21629419e5.LIZIZ;
            if (obj instanceof C1075890dzk) {
                C1075890dzk c1075890dzk = (C1075890dzk) obj;
                if (Intrinsics.areEqual(c1075890dzk.LIZ, "on_page_selected")) {
                    Object obj2 = c1075890dzk.LIZIZ;
                    String storyWrappedAwemeId = null;
                    if ((obj2 instanceof C1655110t3y) && (c1655110t3y = (C1655110t3y) obj2) != null && (c1402880mV9LJJLI = LJJLI()) != null) {
                        String str = c1655110t3y.LIZJ;
                        Aweme currentAweme2 = getCurrentAweme();
                        if (currentAweme2 != null) {
                            storyWrappedAwemeId = currentAweme2.getStoryWrappedAwemeId();
                        }
                        if (Intrinsics.areEqual(str, storyWrappedAwemeId) && (currentAweme = getCurrentAweme()) != null) {
                            C1402430mUQ c1402430mUQZk1 = c1402880mV9LJJLI.Zk1(currentAweme);
                            InterfaceC1400690mRc interfaceC1400690mRcYk1 = c1402880mV9LJJLI.Yk1(currentAweme);
                            InterfaceC1403140mVZ interfaceC1403140mVZ = this.o;
                            if (interfaceC1403140mVZ != null) {
                                interfaceC1403140mVZ.c50(c1402430mUQZk1, interfaceC1400690mRcYk1);
                            }
                            InterfaceC1403140mVZ interfaceC1403140mVZ2 = this.o;
                            if (interfaceC1403140mVZ2 != null) {
                                interfaceC1403140mVZ2.lr(new ALambdaS913S0100000_29(this, 140));
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        C982903m4<C1402980mVJ> c982903m4Ki1;
        C1402980mVJ value;
        super.onPageSelected(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected: ");
        sb.append(i);
        sb.append(", curAid ");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        C1402880mV9 c1402880mV9LJJLI = LJJLI();
        if (c1402880mV9LJJLI == null) {
            return;
        }
        Aweme item = this.a.feedDataContext().getItem(i);
        if (item != null) {
            C1402430mUQ c1402430mUQZk1 = c1402880mV9LJJLI.Zk1(item);
            InterfaceC1400690mRc interfaceC1400690mRcYk1 = c1402880mV9LJJLI.Yk1(item);
            InterfaceC1403140mVZ interfaceC1403140mVZ = this.o;
            if (interfaceC1403140mVZ != null) {
                interfaceC1403140mVZ.c50(c1402430mUQZk1, interfaceC1400690mRcYk1);
            }
            InterfaceC1403140mVZ interfaceC1403140mVZ2 = this.o;
            if (interfaceC1403140mVZ2 != null) {
                interfaceC1403140mVZ2.lr(new ALambdaS913S0100000_29(this, 143));
            }
        }
        InterfaceC1403140mVZ interfaceC1403140mVZ3 = this.o;
        if (interfaceC1403140mVZ3 != null && (c982903m4Ki1 = interfaceC1403140mVZ3.ki1()) != null && (value = c982903m4Ki1.getValue()) != null && value.LIZ() == i) {
            return;
        }
        onPageScrolled(i, 0.0f, 0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onAttach(Activity activity, Fragment fragment) throws Exception {
        super.onAttach(activity, fragment);
        if (activity != null && ObjectExtKt.tryAsFragmentActivity(activity) != null) {
            this.o = LJIIIIZZ().LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C1402880mV9 c1402880mV9LJJLI = LJJLI();
        if (c1402880mV9LJJLI != null) {
            MomentFeedPageParam param = LJIIJ();
            Intrinsics.checkNotNullParameter(param, "param");
            c1402880mV9LJJLI.h.setValue(param);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void Hq(IFeedViewHolder feedViewHolder, int i) {
        InterfaceC1400690mRc interfaceC1400690mRc;
        InterfaceC1400690mRc value;
        Aweme awemeLJII;
        Aweme awemeLJII2;
        String storyWrappedAwemeId;
        String aid;
        Aweme awemeLJII3;
        Aweme awemeLJII4;
        C982903m4<InterfaceC1400690mRc> c982903m4Ek0;
        C983003m5<List<InterfaceC1400690mRc>> c983003m5;
        List<InterfaceC1400690mRc> value2;
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        C1402880mV9 c1402880mV9LJJLI = LJJLI();
        String storyWrappedAwemeId2 = null;
        if (c1402880mV9LJJLI != null && (c983003m5 = c1402880mV9LJJLI.k) != null && (value2 = c983003m5.getValue()) != null) {
            interfaceC1400690mRc = (InterfaceC1400690mRc) CollectionsKt___CollectionsKt.getOrNull(value2, i);
        } else {
            interfaceC1400690mRc = null;
        }
        C1402880mV9 c1402880mV9LJJLI2 = LJJLI();
        if (c1402880mV9LJJLI2 != null && (c982903m4Ek0 = c1402880mV9LJJLI2.Ek0()) != null) {
            value = c982903m4Ek0.getValue();
        } else {
            value = null;
        }
        if (!Intrinsics.areEqual(interfaceC1400690mRc, value)) {
            if (interfaceC1400690mRc != null) {
                awemeLJII = interfaceC1400690mRc.LJII();
            } else {
                awemeLJII = null;
            }
            if (C1404260mXN.LIZLLL(awemeLJII) && value != null && (awemeLJII2 = value.LJII()) != null && (storyWrappedAwemeId = awemeLJII2.getStoryWrappedAwemeId()) != null && storyWrappedAwemeId.length() != 0) {
                if (interfaceC1400690mRc != null && (awemeLJII4 = interfaceC1400690mRc.LJII()) != null) {
                    aid = awemeLJII4.getAid();
                } else {
                    aid = null;
                }
                if (value != null && (awemeLJII3 = value.LJII()) != null) {
                    storyWrappedAwemeId2 = awemeLJII3.getStoryWrappedAwemeId();
                }
                if (Intrinsics.areEqual(aid, storyWrappedAwemeId2)) {
                    return;
                }
            }
            onPageSelected(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        InterfaceC1400690mRc interfaceC1400690mRcYk1;
        C1402880mV9 c1402880mV9LJJLI;
        C1402880mV9 c1402880mV9LJJLI2;
        Triple<Integer, Float, Integer> triple = new Triple<>(Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2));
        Aweme item = this.a.feedDataContext().getItem(i);
        int i3 = i + 1;
        Aweme item2 = this.a.feedDataContext().getItem(i3);
        InterfaceC1403140mVZ interfaceC1403140mVZ = this.o;
        if (interfaceC1403140mVZ != null) {
            interfaceC1403140mVZ.Gn0(triple);
        }
        InterfaceC1400690mRc interfaceC1400690mRcYk12 = null;
        if (item != null && (c1402880mV9LJJLI2 = LJJLI()) != null) {
            interfaceC1400690mRcYk1 = c1402880mV9LJJLI2.Yk1(item);
        } else {
            interfaceC1400690mRcYk1 = null;
        }
        if (item2 != null && (c1402880mV9LJJLI = LJJLI()) != null) {
            interfaceC1400690mRcYk12 = c1402880mV9LJJLI.Yk1(item2);
        }
        C1402980mVJ c1402980mVJ = new C1402980mVJ(triple, interfaceC1400690mRcYk1, interfaceC1400690mRcYk12, Integer.valueOf(i), Integer.valueOf(i3));
        InterfaceC1403140mVZ interfaceC1403140mVZ2 = this.o;
        if (interfaceC1403140mVZ2 != null) {
            interfaceC1403140mVZ2.XJ0(c1402980mVJ);
        }
        InterfaceC1403140mVZ interfaceC1403140mVZ3 = this.o;
        if (interfaceC1403140mVZ3 != null) {
            interfaceC1403140mVZ3.lr(new ALambdaS79S0201000_29((Triple) triple, (Triple<Integer, Float, Integer>) this, (MomentFeedBridgeComponent) i, 0));
        }
    }
}
