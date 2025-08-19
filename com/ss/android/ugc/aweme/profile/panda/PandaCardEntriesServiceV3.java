package com.ss.android.ugc.aweme.profile.panda;

import X.AbstractC19412610qP;
import X.C10TV;
import X.C10UV;
import X.C10VI;
import X.C10W6;
import X.C1214150hak;
import X.C19290610Sf;
import X.C19348710g6;
import X.C19408310pi;
import X.C19408510pk;
import X.C19409310ps;
import X.C19409510pu;
import X.C19410610q5;
import X.C19412910qS;
import X.C19415610qt;
import X.C856600XcF;
import X.InterfaceC19410810q7;
import X.InterfaceC19411510qE;
import X.InterfaceC19414010qd;
import X.InterfaceC19415410qr;
import X.InterfaceC19416310r0;
import X.RunnableC19403910p0;
import Y.AObjectS175S0100000_38;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileHeaderSpaceUIOptExp;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesLinearLayout;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollBar;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManagerV2;
import com.ss.android.ugc.aweme.profile.cardentry.DiamondCardEntryUtils;
import com.ss.android.ugc.aweme.profile.cardentry.Event;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.Page;
import com.ss.android.ugc.aweme.profile.cardentry.ProfileCardEntryServiceManger;
import com.ss.android.ugc.aweme.profile.cardentry.Scene;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.NoticeType;
import com.ss.android.ugc.aweme.profile.event.ProfileTabMergeEvent;
import com.ss.android.ugc.aweme.profile.model.CardEntriesInfoV3;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.CollectTabViewModel;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt;
import com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesServiceV3;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS26S1101000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PandaCardEntriesServiceV3 extends C10TV implements InterfaceC19410810q7, ByteXGenericLifecycleObserver {
    public View e;
    public CardEntriesScrollView f;
    public CardEntriesScrollBar g;
    public CardEntriesLinearLayout h;
    public CardEntryManagerV2 j;
    public PandaEventViewModel.PageVisibleChangedEvent k;
    public AnimatorSet l;

    /* renamed from: m, reason: collision with root package name */
    public C856600XcF f11805m;
    public boolean n;
    public long r;

    /* renamed from: t, reason: collision with root package name */
    public C19415610qt f11806t;
    public final String d = "PandaCardEntriesServiceV3";
    public final IProfileCardEntryView.CardAppearance i = new IProfileCardEntryView.CardAppearance(IProfileCardEntryView.CardAppearance.CardShowingPage.MY_PROFILE, IProfileCardEntryView.CardAppearance.CardShowingArea.SERVICE, IProfileCardEntryView.CardAppearance.CardShowingStyle.DIAMOND_ICON);
    public final RunnableC19403910p0 o = new Runnable() { // from class: X.10p0
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.LJJLJ()) {
                C10U2 c10u2LIZJ = this.a.LJJJJIZL().LIZJ();
                if (!c10u2LIZJ.LJI && !c10u2LIZJ.LJIIIIZZ) {
                    DiamondCardEntryUtils.LIZ.getClass();
                    if (!DiamondCardEntryUtils.LIZJ()) {
                        AnimatorSet animatorSet = this.a.l;
                        if (animatorSet != null) {
                            animatorSet.start();
                        }
                        this.a.f11805m = null;
                        DiamondCardEntryUtils.LJ();
                        return;
                    }
                }
            }
            C856600XcF c856600XcF = this.a.f11805m;
            if (c856600XcF != null) {
                c856600XcF.LIZJ();
            }
        }
    };
    public boolean p = true;
    public boolean q = true;
    public final C19408510pk s = new InterfaceC19414010qd() { // from class: X.10pk
        @Override // X.InterfaceC19414010qd
        public final void LIZ(NoticeType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            PandaCardEntriesServiceV3 pandaCardEntriesServiceV3 = this.LIZ;
            pandaCardEntriesServiceV3.p = false;
            if (type != NoticeType.ICON) {
                pandaCardEntriesServiceV3.q = false;
            }
        }

        @Override // X.InterfaceC19414010qd
        public final boolean LIZIZ(NoticeType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            boolean zLIZLLL = this.LIZ.LJJIZ().q.LIZLLL();
            int i = C19408610pl.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            if (!this.LIZ.q || zLIZLLL) {
                                return false;
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else if (!this.LIZ.q || zLIZLLL || System.currentTimeMillis() - this.LIZ.r >= 2000) {
                        return false;
                    }
                } else if (!this.LIZ.p || zLIZLLL) {
                    return false;
                }
            } else if (!this.LIZ.p || zLIZLLL) {
                return false;
            }
            return true;
        }
    };
    public final C19408310pi u = new InterfaceC19411510qE() { // from class: X.10pi
        @Override // X.InterfaceC19411510qE
        public final boolean LIZIZ(String bubbleText, IProfileCardEntryView anchorView, Runnable runnable) {
            PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent;
            Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            if (this.LIZ.LJJIZ().q.LIZLLL()) {
                return false;
            }
            PandaCardEntriesServiceV3 pandaCardEntriesServiceV3 = this.LIZ;
            if (!pandaCardEntriesServiceV3.p || (pageVisibleChangedEvent = pandaCardEntriesServiceV3.k) == null || !pageVisibleChangedEvent.isVisible()) {
                return false;
            }
            PandaCardEntriesServiceV3 pandaCardEntriesServiceV32 = this.LIZ;
            pandaCardEntriesServiceV32.p = false;
            pandaCardEntriesServiceV32.q = false;
            C19415610qt c19415610qt = pandaCardEntriesServiceV32.f11806t;
            if (c19415610qt == null) {
                return false;
            }
            return c19415610qt.LIZIZ(bubbleText, anchorView, runnable, null, pandaCardEntriesServiceV32.f, 500L);
        }

        @Override // X.InterfaceC19411510qE
        public final boolean LIZ(String bubbleText, IProfileCardEntryView anchorView, boolean z, long j, final Runnable runnable) {
            PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent;
            Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            if (this.LIZ.LJJIZ().q.LIZIZ) {
                return false;
            }
            if ((!z && !this.LIZ.p) || (pageVisibleChangedEvent = this.LIZ.k) == null || !pageVisibleChangedEvent.isVisible()) {
                return false;
            }
            final PandaCardEntriesServiceV3 pandaCardEntriesServiceV3 = this.LIZ;
            pandaCardEntriesServiceV3.p = false;
            pandaCardEntriesServiceV3.q = false;
            Runnable runnable2 = new Runnable() { // from class: X.10My
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    pandaCardEntriesServiceV3.LJJIZ().q.LIZIZ = true;
                    Runnable runnable3 = runnable;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                }
            };
            Runnable runnable3 = new Runnable() { // from class: X.10N1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    pandaCardEntriesServiceV3.LJJIZ().q.LIZIZ = false;
                }
            };
            C19415610qt c19415610qt = pandaCardEntriesServiceV3.f11806t;
            if (c19415610qt == null) {
                return false;
            }
            return c19415610qt.LIZIZ(bubbleText, anchorView, runnable2, runnable3, pandaCardEntriesServiceV3.f, j);
        }
    };
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 547));

    @Override // X.InterfaceC19410810q7
    public final void Kq() {
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final boolean LJJLIIIJ() {
        return true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC19410810q7
    public final void tJ(boolean z) {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJJIIZI();
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        AnimatorSet animatorSet = this.l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.l = null;
        CardEntriesScrollView cardEntriesScrollView = this.f;
        if (cardEntriesScrollView != null) {
            TimonTransmit.android_view_View_removeCallbacks(cardEntriesScrollView, this.o);
        }
        CardEntryManagerV2 cardEntryManagerV2 = this.j;
        if (cardEntryManagerV2 != null) {
            cardEntryManagerV2.LIZIZ();
        }
        this.j = null;
    }

    public final boolean LJJLJ() {
        boolean zCanScrollHorizontally;
        CardEntriesScrollView cardEntriesScrollView;
        CardEntriesScrollView cardEntriesScrollView2 = this.f;
        if (cardEntriesScrollView2 != null) {
            zCanScrollHorizontally = cardEntriesScrollView2.canScrollHorizontally(-1);
        } else {
            zCanScrollHorizontally = false;
        }
        if (!zCanScrollHorizontally && ((cardEntriesScrollView = this.f) == null || !cardEntriesScrollView.canScrollHorizontally(1))) {
            return false;
        }
        return true;
    }

    public final void LJJZ() {
        boolean z;
        CardEntriesScrollView cardEntriesScrollView = this.f;
        boolean z2 = false;
        if (cardEntriesScrollView != null) {
            if (cardEntriesScrollView.canScrollHorizontally(1)) {
                z = true;
            } else {
                z = false;
            }
            cardEntriesScrollView.setShowRightFuzzyEdge(z);
        }
        CardEntriesScrollView cardEntriesScrollView2 = this.f;
        if (cardEntriesScrollView2 != null) {
            if (cardEntriesScrollView2.canScrollHorizontally(-1)) {
                z2 = true;
            }
            cardEntriesScrollView2.setShowLeftFuzzyEdge(z2);
        }
    }

    public final IProfileCardEntryView LJJZZIII() {
        IProfileCardEntryView iProfileCardEntryViewLJ;
        int type = ProfileCardEntryServiceManger.CardType.COLLECT.getType();
        CardEntryManagerV2 cardEntryManagerV2 = this.j;
        if (cardEntryManagerV2 == null || (iProfileCardEntryViewLJ = cardEntryManagerV2.LJ(type)) == null) {
            int type2 = ProfileCardEntryServiceManger.CardType.MORE_CARD_ENTRY.getType();
            CardEntryManagerV2 cardEntryManagerV22 = this.j;
            if (cardEntryManagerV22 == null) {
                return null;
            }
            return cardEntryManagerV22.LJ(type2);
        }
        return iProfileCardEntryViewLJ;
    }

    public final void LJJLJLI() {
        List<CardEntry> listLJII;
        CollectTabViewModel collectTabViewModel;
        CardEntryManagerV2 cardEntryManagerV2 = this.j;
        if (cardEntryManagerV2 != null && (listLJII = cardEntryManagerV2.LJII()) != null) {
            Iterator<T> it = listLJII.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((CardEntry) next).type == ProfileCardEntryServiceManger.CardType.COLLECT.getType()) {
                    if (next != null && (collectTabViewModel = (CollectTabViewModel) this.v.getValue()) != null) {
                        collectTabViewModel.Zk1(CollectTabViewModel.CollectPosition.PROFILE);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                }
            }
        }
        CollectTabViewModel collectTabViewModel2 = (CollectTabViewModel) this.v.getValue();
        if (collectTabViewModel2 != null) {
            collectTabViewModel2.Zk1(CollectTabViewModel.CollectPosition.ALL_FUNCTION);
        }
    }

    public final void LJL(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        CardEntryManagerV2 cardEntryManagerV2 = this.j;
        if (cardEntryManagerV2 != null) {
            cardEntryManagerV2.LIZLLL(Event.INSERT_PARAMS, MapsKt__MapsKt.mapOf(TuplesKt.to("card_id", 11), TuplesKt.to("param_map", map)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTabMerged(ProfileTabMergeEvent event) {
        IProfileCardEntryView iProfileCardEntryViewLJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 16 && event.LIZIZ == ProfileTabMergeEvent.EventType.DISMISSED) {
            int type = ProfileCardEntryServiceManger.CardType.COLLECT.getType();
            CardEntryManagerV2 cardEntryManagerV2 = this.j;
            if (cardEntryManagerV2 != null && (iProfileCardEntryViewLJ = cardEntryManagerV2.LJ(type)) != null) {
                iProfileCardEntryViewLJ.LJIIIIZZ();
            }
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        List<Integer> displayCardIdList;
        ExpandCardInfo expandCardInfo;
        CardEntryManagerV2 cardEntryManagerV2;
        CardEntriesInfoV3 functionInfo;
        Intrinsics.checkNotNullParameter(user, "user");
        ExpandCardInfo expandCardInfo2 = user.cardEntriesInfoV3;
        String string = null;
        if (expandCardInfo2 != null && (functionInfo = expandCardInfo2.getFunctionInfo()) != null) {
            displayCardIdList = functionInfo.getDisplayCardIdList();
        } else {
            displayCardIdList = null;
        }
        if ((displayCardIdList == null || displayCardIdList.isEmpty()) && ((expandCardInfo = user.cardEntriesInfoV3) == null || expandCardInfo.getShowMoreCard() == null)) {
            CardEntryManagerV2 cardEntryManagerV22 = this.j;
            if (cardEntryManagerV22 != null) {
                cardEntryManagerV22.LIZIZ();
            }
            this.j = null;
            View view = this.e;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
                return;
            }
            return;
        }
        if (!user.isBlock && !user.isBlocked() && !C10W6.LJIJJ(user)) {
            View view2 = this.e;
            if (view2 != null) {
                ViewExtensionsKt.LJIIIIZZ(view2);
            }
            C19415610qt c19415610qt = this.f11806t;
            if (c19415610qt != null) {
                c19415610qt.LIZ();
            }
            CardEntryManagerV2 cardEntryManagerV23 = this.j;
            if (cardEntryManagerV23 != null) {
                cardEntryManagerV23.LJIIJJI(user);
                LJJLJLI();
                return;
            }
            CardEntryManagerV2 cardEntryManagerV24 = new CardEntryManagerV2(Page.MY_PROFILE);
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            if (fragmentActivityLJJIJIIJI != null) {
                HashMap map = new HashMap();
                C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
                JSONObject jSONObjectLJJIJLIJ = LJJIJLIJ();
                if (c19348710g6LJJJJLL != null) {
                    map.put("PARAM_AWEME", c19348710g6LJJJJLL.LIZIZ);
                    map.put("PARAM_LIVE_ROOM_ID", c19348710g6LJJJJLL.LJIIJ);
                    map.put("PARAM_ENTER_FROM", c19348710g6LJJJJLL.LJIJ);
                    map.put("PARAM_ENTER_FROM_ID", c19348710g6LJJJJLL.LJJIII);
                    map.put("PARAM_ENTER_METHOD_SECOND_CLASS", LJJIL().LIZLLL(ProfileSchemaKey.ENTER_METHOD_SECOND_CLASS));
                    map.put("PARAM_AWEME_ID", c19348710g6LJJJJLL.LIZJ);
                    map.put("PARAM_USER_ID", c19348710g6LJJJJLL.LJJIIZI);
                    map.put("PARAM_ENTER_METHOD", c19348710g6LJJJJLL.LJJIJIIJIL);
                    map.put("PARAM_METHOD_FROM", c19348710g6LJJJJLL.LJIL);
                    Bundle bundle = c19348710g6LJJJJLL.LJLILLLLZI;
                    if (bundle != null) {
                        string = bundle.getString("enter_from_merge");
                    }
                    map.put("PARAM_ENTER_FROM_MERGE", string);
                    map.put("PARAM_ECOM_EXTRA", c19348710g6LJJJJLL.LJJIZ);
                    map.put("life_trace_session_id", c19348710g6LJJJJLL.LJIILJJIL);
                    map.put("ad_params", c19348710g6LJJJJLL.LJIILLIIL);
                    Aweme aweme = c19348710g6LJJJJLL.LIZIZ;
                    if (aweme != null) {
                        map.put("PARAM_SIMPLE_PROMOTION", aweme.getPromotion());
                    }
                    if (jSONObjectLJJIJLIJ != null) {
                        map.put("PARAM_SILENT", jSONObjectLJJIJLIJ.optString("silent_param"));
                    }
                    if (map.get("PARAM_ENTER_FROM") == null) {
                        map.put("PARAM_ENTER_FROM", c19348710g6LJJJJLL.LJI);
                    }
                }
                C19290610Sf c19290610SfLJJIL = LJJIL();
                ProfileSchemaKey profileSchemaKey = ProfileSchemaKey.LIFE_PARAMS;
                String strLIZLLL = c19290610SfLJJIL.LIZLLL(profileSchemaKey);
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                if (strLIZLLL.length() > 0) {
                    map.put("PARAM_LIFE", LJJIL().LIZLLL(profileSchemaKey));
                }
                if (jSONObjectLJJIJLIJ != null) {
                    String strOptString = jSONObjectLJJIJLIJ.optString("ecom_share_track_params");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        map.put("ecom_share_track_params", strOptString);
                    }
                }
                map.put("PARAM_IS_MY_PROFILE", Boolean.valueOf(LJJJLIIL()));
                map.put("PARAM_IS_NEW_PROFILE_STYLE", Boolean.TRUE);
                map.put("param_current_page", "homepage");
                cardEntryManagerV24.LJIIIZ(user, fragmentActivityLJJIJIIJI, map);
            }
            cardEntryManagerV24.LIZ(this, Scene.FIXED_LAYOUT);
            PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = this.k;
            if (pageVisibleChangedEvent != null && pageVisibleChangedEvent.isVisible() && (cardEntryManagerV2 = this.j) != null) {
                cardEntryManagerV2.LIZLLL(Event.PAGE_VISIBLE_CHANGE, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_visible", Boolean.TRUE), TuplesKt.to("change_type", Integer.valueOf(pageVisibleChangedEvent.pageChangeBySwipOrPage))));
            }
            CardEntriesScrollView cardEntriesScrollView = this.f;
            if (cardEntriesScrollView != null) {
                cardEntriesScrollView.LIZ();
            }
            this.j = cardEntryManagerV24;
            LJJLJLI();
            return;
        }
        CardEntryManagerV2 cardEntryManagerV25 = this.j;
        if (cardEntryManagerV25 != null) {
            cardEntryManagerV25.LIZIZ();
        }
        this.j = null;
        View view3 = this.e;
        if (view3 != null) {
            ViewExtensionsKt.makeGone(view3);
        }
    }

    @Override // X.InterfaceC19410810q7
    public final void Sx(final C19409310ps visibleChangeListener, Scene scene) {
        Intrinsics.checkNotNullParameter(visibleChangeListener, "visibleChangeListener");
        Intrinsics.checkNotNullParameter(scene, "scene");
        CardEntriesScrollView cardEntriesScrollView = this.f;
        if (cardEntriesScrollView != null) {
            cardEntriesScrollView.setOnScrollChangeListener(new InterfaceC19415410qr() { // from class: X.10qC
                @Override // X.InterfaceC19415410qr
                public final void LIZ(C19407810pd cardEntryScrollViewStatus) {
                    Intrinsics.checkNotNullParameter(cardEntryScrollViewStatus, "cardEntryScrollViewStatus");
                    visibleChangeListener.LIZ(cardEntryScrollViewStatus.LIZ, cardEntryScrollViewStatus.LIZIZ);
                }
            });
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        CardEntriesScrollView cardEntriesScrollView;
        C10UV c10uvLJJZ;
        C10UV c10uvLJJZ2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.e = viewGroup;
        CardEntriesScrollBar cardEntriesScrollBar = null;
        if (viewGroup != null) {
            cardEntriesScrollView = (CardEntriesScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.s0u);
        } else {
            cardEntriesScrollView = null;
        }
        this.f = cardEntriesScrollView;
        if (viewGroup != null) {
            cardEntriesScrollBar = (CardEntriesScrollBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.c4s);
        }
        this.g = cardEntriesScrollBar;
        this.f11806t = new C19415610qt(activity);
        CardEntriesScrollView cardEntriesScrollView2 = this.f;
        if (cardEntriesScrollView2 != null) {
            cardEntriesScrollView2.setOnScrollChangeListener(new InterfaceC19416310r0() { // from class: X.10q6
                @Override // X.InterfaceC19416310r0
                public final void onScroll(int i) {
                    PandaCardEntriesServiceV3 pandaCardEntriesServiceV3 = this.LIZ;
                    if (!pandaCardEntriesServiceV3.n) {
                        DiamondCardEntryUtils.LIZ.getClass();
                        pandaCardEntriesServiceV3.n = DiamondCardEntryUtils.LIZJ();
                    }
                    if (i != 0 && !this.LIZ.n) {
                        DiamondCardEntryUtils.LIZ.getClass();
                        DiamondCardEntryUtils.LJ();
                    }
                    this.LIZ.LJJZ();
                }
            });
        }
        if (LJJJLIIL()) {
            PandaBaseRoot pandaBaseRoot = (PandaBaseRoot) LJJIJ(PandaMyRoot.class);
            if (pandaBaseRoot != null && (c10uvLJJZ2 = pandaBaseRoot.LJJZ()) != null) {
                c10uvLJJZ2.settCardEntriesScrollViewV3(this.f);
            }
        } else {
            PandaBaseRoot pandaBaseRoot2 = (PandaBaseRoot) LJJIJ(C10VI.class);
            if (pandaBaseRoot2 != null && (c10uvLJJZ = pandaBaseRoot2.LJJZ()) != null) {
                c10uvLJJZ.settCardEntriesScrollViewV3(this.f);
            }
        }
        CardEntriesLinearLayout cardEntriesLinearLayout = new CardEntriesLinearLayout(activity);
        this.h = cardEntriesLinearLayout;
        cardEntriesLinearLayout.setClipChildren(false);
        CardEntriesScrollView cardEntriesScrollView3 = this.f;
        if (cardEntriesScrollView3 != null) {
            cardEntriesScrollView3.addView(this.h, new ViewGroup.LayoutParams(-1, -2));
        }
        CardEntriesScrollView cardEntriesScrollView4 = this.f;
        if (cardEntriesScrollView4 != null) {
            cardEntriesScrollView4.setScrollBar(this.g);
        }
        LJJLIIJ(new AObjectS175S0100000_38(this, 156));
        LJJLIIIJILLIZJL(this);
        if (ProfileHeaderSpaceUIOptExp.LIZ()) {
            View view = this.e;
            if (view != null) {
                C1214150hak.LJIIIIZZ(view, 0);
            }
            View view2 = this.e;
            if (view2 != null) {
                C1214150hak.LJFF(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        return this.e;
    }

    @Override // X.InterfaceC19410810q7
    public final void UI(Scene scene, List views) {
        Object next;
        final AbstractC19412610qP abstractC19412610qP;
        CardEntriesLinearLayout cardEntriesLinearLayout;
        AbstractC19412610qP abstractC19412610qP2;
        C19409510pu c19409510pu;
        C19409510pu c19409510pu2;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(scene, "scene");
        CardEntriesLinearLayout cardEntriesLinearLayout2 = this.h;
        IProfileCardEntryView iProfileCardEntryView = null;
        if (cardEntriesLinearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(cardEntriesLinearLayout2);
            Iterator it = views.iterator();
            while (it.hasNext()) {
                Object second = ((Pair) it.next()).getSecond();
                if ((second instanceof AbstractC19412610qP) && (abstractC19412610qP2 = (AbstractC19412610qP) second) != null) {
                    ViewParent parent = abstractC19412610qP2.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, abstractC19412610qP2);
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                    if (ProfileHeaderSpaceUIOptExp.LIZ()) {
                        if ((abstractC19412610qP2 instanceof C19409510pu) && (c19409510pu2 = (C19409510pu) abstractC19412610qP2) != null) {
                            c19409510pu2.LIZ(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                    } else if ((abstractC19412610qP2 instanceof C19409510pu) && (c19409510pu = (C19409510pu) abstractC19412610qP2) != null) {
                        c19409510pu.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    cardEntriesLinearLayout2.addView(abstractC19412610qP2, marginLayoutParams);
                }
            }
            TimonTransmit.android_view_View_post(cardEntriesLinearLayout2, new Runnable() { // from class: X.10qG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJZ();
                }
            });
        }
        final PandaCardEntriesRichExt pandaCardEntriesRichExt = (PandaCardEntriesRichExt) LJJIJ(PandaCardEntriesRichExt.class);
        if (pandaCardEntriesRichExt != null) {
            ProfileStripePositionViewModel.Companion companion = ProfileStripePositionViewModel.Companion;
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            companion.getClass();
            ProfileStripePositionViewModel profileStripePositionViewModelLIZIZ = ProfileStripePositionViewModel.Companion.LIZIZ(fragmentActivityLJJIJIIJI);
            if (profileStripePositionViewModelLIZIZ != null) {
                profileStripePositionViewModelLIZIZ.Zk1();
            }
            if (pandaCardEntriesRichExt.LJJLJ()) {
                pandaCardEntriesRichExt.n = true;
                Iterator it2 = views.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((Number) ((Pair) next).getFirst()).intValue() == 11) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Pair pair = (Pair) next;
                if (pair != null) {
                    iProfileCardEntryView = (IProfileCardEntryView) pair.getSecond();
                }
                if ((iProfileCardEntryView instanceof AbstractC19412610qP) && (abstractC19412610qP = (AbstractC19412610qP) iProfileCardEntryView) != null && (cardEntriesLinearLayout = this.h) != null) {
                    TimonTransmit.android_view_View_post(cardEntriesLinearLayout, new Runnable() { // from class: X.10q3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (this.a.LJJLJ()) {
                                PandaCardEntriesRichExt pandaCardEntriesRichExt2 = pandaCardEntriesRichExt;
                                if (pandaCardEntriesRichExt2.l) {
                                    pandaCardEntriesRichExt2.l = false;
                                    pandaCardEntriesRichExt2.o = true;
                                }
                                pandaCardEntriesRichExt2.LJJZ(null, true);
                                return;
                            }
                            PandaCardEntriesRichExt pandaCardEntriesRichExt3 = pandaCardEntriesRichExt;
                            if (!pandaCardEntriesRichExt3.l) {
                                pandaCardEntriesRichExt3.l = true;
                                pandaCardEntriesRichExt3.o = true;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(abstractC19412610qP, new int[2]);
                            PandaCardEntriesRichExt pandaCardEntriesRichExt4 = pandaCardEntriesRichExt;
                            float width = r1[0] + (abstractC19412610qP.getWidth() / 2);
                            if (pandaCardEntriesRichExt4.k != width) {
                                pandaCardEntriesRichExt4.k = width;
                                pandaCardEntriesRichExt4.o = true;
                            }
                            pandaCardEntriesRichExt.LJJZ(null, true);
                        }
                    });
                }
            }
        }
    }

    @Override // X.InterfaceC19410810q7
    public final IProfileCardEntryView Ht(String cardId, Scene scene, int i) {
        boolean z;
        float f;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        ALambdaS26S1101000_38 aLambdaS26S1101000_38 = new ALambdaS26S1101000_38(cardId, i, this, 2);
        C19410610q5 c19410610q5 = new C19410610q5();
        aLambdaS26S1101000_38.invoke(c19410610q5);
        C19409510pu c19409510pu = new C19409510pu(c19410610q5);
        float fLIZ = C19412910qS.LIZ();
        if (fLIZ == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c19409510pu.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 67, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            c19409510pu.setMinWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return c19409510pu;
        }
        if (fLIZ == 1.15f) {
            c19409510pu.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 77, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            c19409510pu.setMinWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return c19409510pu;
        }
        if (fLIZ == 1.3f) {
            c19409510pu.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 87, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (ProfileLargeFontRefineExp.LIZ()) {
                f = 64;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 68;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            c19409510pu.setMinWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics)));
            return c19409510pu;
        }
        c19409510pu.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 63, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c19409510pu.setMinWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return c19409510pu;
    }
}
