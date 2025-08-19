package com.ss.android.ugc.aweme.profile.cardentry;

import X.AbstractC19412610qP;
import X.C108Q;
import X.C1561810qdU;
import X.C19352110ge;
import X.C19398210o5;
import X.C19408110pg;
import X.C19408410pj;
import X.C19818112Zc;
import X.C853780XUn;
import X.InterfaceC19408910po;
import X.InterfaceC19411810qH;
import Y.ACListenerS5S0401000_24;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.model.CardEntiesInfo;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class CardEntryManager implements C108Q {
    public final IProfileCardEntryView.CardAppearance a;
    public ProfileBubbleManager b;
    public final SparseArray<IProfileCardEntryView> c;
    public final List<CardEntry> d;
    public FragmentActivity e;
    public final List<Integer> f;
    public final UserPresenter g;
    public Integer h;
    public boolean i;
    public boolean j;
    public final HashSet<Integer> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<IProfileCardEntryView, Boolean> f11792m;
    public final HashMap<IProfileCardEntryView, Boolean> n;
    public final HashMap<IProfileCardEntryView, InterfaceC19408910po> o;
    public final HashMap<IProfileCardEntryView, C19408410pj> p;
    public final HashMap<CardEntry, Boolean> q;
    public final HashMap<IProfileCardEntryView, Boolean> r;
    public User s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11793t;
    public List<Integer> u;

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
    }

    public final void LIZ() {
        IProfileCardEntryView cardEntryViewImplA;
        AbstractC19412610qP abstractC19412610qP;
        int size = ((ArrayList) this.d).size();
        for (int i = 0; i < size; i++) {
            CardEntry cardEntry = (CardEntry) ((ArrayList) this.d).get(i);
            int i2 = cardEntry.type;
            InterfaceC19408910po interfaceC19408910po = this.o.get(this.c.get(i2));
            if (interfaceC19408910po != null) {
                LIZIZ(i2);
                IProfileCardEntryView iProfileCardEntryView = this.c.get(cardEntry.type);
                if (!(iProfileCardEntryView instanceof AbstractC19412610qP) || (abstractC19412610qP = (AbstractC19412610qP) iProfileCardEntryView) == null || (cardEntryViewImplA = abstractC19412610qP.getCardEntryViewImplA()) == null) {
                    cardEntryViewImplA = this.c.get(cardEntry.type);
                }
                interfaceC19408910po.LJIIJ(cardEntryViewImplA);
            }
            IProfileCardEntryView iProfileCardEntryViewLIZJ = LIZJ(i2);
            if (iProfileCardEntryViewLIZJ instanceof C19408110pg) {
                ((C19408110pg) iProfileCardEntryViewLIZJ).LJJIFFI();
            }
        }
        ((ArrayList) this.d).clear();
        this.o.clear();
        this.p.clear();
        this.c.clear();
    }

    public final C19408410pj LIZIZ(int i) {
        return this.p.get(LIZJ(i));
    }

    public final IProfileCardEntryView LIZJ(int i) {
        return this.c.get(i);
    }

    public final int LJ(int i) {
        CardEntry cardEntry = (CardEntry) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (cardEntry != null) {
            return cardEntry.type;
        }
        return -1;
    }

    public final boolean LIZLLL(int i) {
        Boolean bool;
        if (LIZJ(i) == null || (bool = this.f11792m.get(LIZJ(i))) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void LJIIJ(User user) {
        boolean z;
        Intrinsics.checkNotNullParameter(user, "user");
        CardEntiesInfo cardEntiesInfo = user.cardEntriesInfo;
        boolean z2 = true;
        if (cardEntiesInfo != null && cardEntiesInfo.reportData == 1) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        if (cardEntiesInfo == null || cardEntiesInfo.showAutoSortUi != 1) {
            z2 = false;
        }
        this.j = z2;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDotUpdateEvent(C19352110ge event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        String str = event.LIZ;
        User user = this.s;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        profileDotManager.LIZLLL(new C853780XUn(str, 0, null, null, new C19398210o5(uid, event.LIZIZ), 30), "card_entry", true);
    }

    public CardEntryManager(IProfileCardEntryView.CardAppearance appearance) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        this.a = appearance;
        this.c = new SparseArray<>();
        this.d = new ArrayList();
        this.f = new ArrayList();
        this.g = new UserPresenter();
        this.k = new HashSet<>();
        this.l = true;
        this.f11792m = new HashMap<>();
        this.n = new HashMap<>();
        this.o = new HashMap<>();
        this.p = new HashMap<>();
        this.q = new HashMap<>();
        this.r = new HashMap<>();
        this.f11793t = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 527));
        this.u = new ArrayList();
    }

    public static void LJI(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        InterfaceC19411810qH interfaceC19411810qH = c19408410pj.LJFF;
        if (interfaceC19411810qH != null) {
            interfaceC19411810qH.LIZ(iProfileCardEntryView, c19408410pj);
        }
        IHunterPreActiveService.LIZ.getClass();
        C1561810qdU.LIZIZ.LIZ("homepage_function_show", String.valueOf(c19408410pj.LIZLLL.type), new ArrayList());
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        FragmentActivity fragmentActivity = this.e;
        if (fragmentActivity != null) {
            if (exc instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) exc;
                if (apiServerException.getErrorCode() == 3299) {
                    DuxToast.showText(fragmentActivity, R.string.__res_0x7f116d71);
                    return;
                }
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg != null && errorMsg.length() != 0) {
                    DuxToast.showText(fragmentActivity, apiServerException.getErrorMsg());
                    return;
                } else {
                    DuxToast.showText(fragmentActivity, R.string.__res_0x7f116fc7);
                    return;
                }
            }
            DuxToast.showText(fragmentActivity, R.string.__res_0x7f116fc7);
        }
    }

    public final void LJII(int i, boolean z) {
        C19408410pj c19408410pj;
        IProfileCardEntryView cardEntryViewImplA;
        AbstractC19412610qP abstractC19412610qP;
        IProfileCardEntryView iProfileCardEntryView = this.c.get(i);
        if (iProfileCardEntryView == null) {
            return;
        }
        if (z != LIZLLL(i)) {
            this.f11792m.put(iProfileCardEntryView, Boolean.valueOf(z));
            InterfaceC19408910po interfaceC19408910po = this.o.get(iProfileCardEntryView);
            if (interfaceC19408910po != null) {
                C19408410pj c19408410pjLIZIZ = LIZIZ(i);
                if (!(iProfileCardEntryView instanceof AbstractC19412610qP) || (abstractC19412610qP = (AbstractC19412610qP) iProfileCardEntryView) == null || (cardEntryViewImplA = abstractC19412610qP.getCardEntryViewImplA()) == null) {
                    cardEntryViewImplA = iProfileCardEntryView;
                }
                interfaceC19408910po.LJII(c19408410pjLIZIZ, cardEntryViewImplA, z);
            }
            IProfileCardEntryView.CardAppearance.CardShowingPage cardShowingPage = this.a.LIZ;
            if (cardShowingPage != null && cardShowingPage.equals(IProfileCardEntryView.CardAppearance.CardShowingPage.USER_PROFILE) && z) {
                Boolean bool = this.r.get(iProfileCardEntryView);
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool, bool2) && (c19408410pj = this.p.get(iProfileCardEntryView)) != null) {
                    LJI(iProfileCardEntryView, c19408410pj);
                    this.r.put(iProfileCardEntryView, bool2);
                }
            }
        }
        if (!LIZLLL(i)) {
            this.n.put(iProfileCardEntryView, Boolean.FALSE);
        }
        IProfileCardEntryView.CardAppearance.CardShowingPage cardShowingPage2 = this.a.LIZ;
        if (cardShowingPage2 != null && cardShowingPage2.equals(IProfileCardEntryView.CardAppearance.CardShowingPage.MY_PROFILE)) {
            Boolean bool3 = this.n.get(iProfileCardEntryView);
            Boolean bool4 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool3, bool4) && LIZLLL(i) && !Intrinsics.areEqual(this.r.get(iProfileCardEntryView), bool4)) {
                C19408410pj c19408410pj2 = this.p.get(iProfileCardEntryView);
                if (c19408410pj2 != null) {
                    LJI(iProfileCardEntryView, c19408410pj2);
                }
                this.n.put(iProfileCardEntryView, bool4);
                this.r.put(iProfileCardEntryView, bool4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager.LJIIIIZZ(int, boolean):void");
    }

    public final void LJFF(String str, String str2, Map map) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Object obj = map.get("PARAM_AWEME");
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isSoftAdAddClickEvent()) {
            C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("homepage_ad", "click", AwemeRawAdExtensions.LIZIZ(aweme), str);
            c19818112ZcOnAdEventWithRefer.LIZJ(str2, "link_type");
            c19818112ZcOnAdEventWithRefer.LIZJ(map.get("PARAM_ENTER_FROM"), "enter_from");
            c19818112ZcOnAdEventWithRefer.LJIIIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ(final int i, final CardEntry cardEntry, IProfileCardEntryView iProfileCardEntryView, final FragmentActivity fragmentActivity) {
        if ((iProfileCardEntryView instanceof AbstractC19412610qP) && iProfileCardEntryView != 0) {
            IProfileCardEntryView.CardAppearance cardAppearance = this.a;
            if (cardAppearance.LIZ == IProfileCardEntryView.CardAppearance.CardShowingPage.MY_PROFILE && cardAppearance.LIZIZ == IProfileCardEntryView.CardAppearance.CardShowingArea.SERVICE) {
                if (cardEntry.type == 120) {
                    View view = (View) iProfileCardEntryView;
                    view.setHapticFeedbackEnabled(false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.050p
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view2);
                            }
                            OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC13256050p.class.getName());
                            return LIZ(this, view2);
                        }

                        public static boolean LIZ(ViewOnLongClickListenerC13256050p viewOnLongClickListenerC13256050p, View view2) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(viewOnLongClickListenerC13256050p.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.CardEntryManager$setCardLongClickListenerReal$1", "com_ss_android_ugc_aweme_profile_cardentry_CardEntryManager$setCardLongClickListenerReal$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            viewOnLongClickListenerC13256050p.getClass();
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener((View) iProfileCardEntryView, new View.OnLongClickListener() { // from class: X.0cxO
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view2);
                        }
                        OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC1035990cxO.class.getName());
                        return LIZ(this, view2);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC1035990cxO viewOnLongClickListenerC1035990cxO, View view2) {
                        CardEntry cardEntry2;
                        EditPageInfoStruct editPageInfoStruct;
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC1035990cxO.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.CardEntryManager$setCardLongClickListenerReal$2", "com_ss_android_ugc_aweme_profile_cardentry_CardEntryManager$setCardLongClickListenerReal$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        CardEntryManager cardEntryManager = viewOnLongClickListenerC1035990cxO.a;
                        cardEntryManager.e = fragmentActivity;
                        Intrinsics.checkNotNull(view2);
                        int i2 = i;
                        CardEntry cardEntry3 = cardEntry;
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        if (cardEntry3.type != 120) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("service_name", cardEntry3.title);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(((ArrayList) cardEntryManager.d).size());
                            sb2.append('-');
                            sb2.append(i2 + 1);
                            eventMapBuilderNewBuilder.appendParam("service_index", StringBuilderCache.release(sb2));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_long_press_expand_area", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager", "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager", "showLongClickToast", "(Landroid/view/View;ILcom/ss/android/ugc/aweme/profile/model/CardEntry;Landroid/app/Activity;)V", "0");
                            int iPx2dp = UnitUtils.px2dp(ScreenUtils.getScreenWidth(view2.getContext()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, new int[2]);
                            if ((UnitUtils.px2dp(view2.getWidth()) + UnitUtils.px2dp(r11[0])) - 20 >= 56 && iPx2dp - UnitUtils.px2dp(r11[0]) >= 56) {
                                view2.setHapticFeedbackEnabled(true);
                                final View viewInflate = View.inflate(view2.getContext(), R.layout.__res_0x7f0d2b98, null);
                                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ypa);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vzk);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.divide_line);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                                List<CardEntry> list = cardEntryManager.d;
                                ArrayList arrayList = new ArrayList();
                                Iterator it = ((ArrayList) list).iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    if (((CardEntry) next).type != 120) {
                                        arrayList.add(next);
                                    }
                                }
                                if (arrayList.size() == 1) {
                                    if (arrayList.size() == 1 && (cardEntry2 = (CardEntry) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0)) != null && (editPageInfoStruct = cardEntry2.editPageInfo) != null && editPageInfoStruct.showOnEditPage == 2) {
                                        DuxToast.showText(fragmentActivity2, fragmentActivity2.getString(R.string.__res_0x7f116f27));
                                    } else {
                                        ViewUtils.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                        ViewUtils.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                                        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity2);
                                        builder.setBgColor(-13026492);
                                        builder.setUseDefaultView(false);
                                        builder.setView(viewInflate);
                                        builder.setNeedArrow(true);
                                        builder.setAutoDismissDelayMillis(0L);
                                        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.08rd
                                            @Override // X.InterfaceC1036180cxh
                                            public final void bubbleShow() {
                                                final View view3 = viewInflate;
                                                TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: X.08rc
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        ViewGroup viewGroup;
                                                        Sequence<View> children;
                                                        View view4 = view3;
                                                        if ((view4 instanceof ViewGroup) && (viewGroup = (ViewGroup) view4) != null && (children = ViewGroupKt.getChildren(viewGroup)) != null && (r2 = children.iterator()) != null) {
                                                            for (View view5 : children) {
                                                                if (view5.getVisibility() == 0) {
                                                                    view5.sendAccessibilityEvent(128);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }, 500L);
                                            }
                                        };
                                        builder.getClass();
                                        builder.LJIJJLI = interfaceC1036180cxh;
                                        DuxPopover duxPopoverBuild = builder.build();
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS5S0401000_24(cardEntry3, cardEntryManager, fragmentActivity2, duxPopoverBuild, i2, 1));
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS5S0401000_24(cardEntry3, cardEntryManager, fragmentActivity2, duxPopoverBuild, i2, 2));
                                        C1222390ho2.LIZJ(duxPopoverBuild, view2, UnitUtils.px2dp(duxPopoverBuild.getBubbledWidth()));
                                    }
                                } else {
                                    EditPageInfoStruct editPageInfoStruct2 = cardEntry3.editPageInfo;
                                    if (editPageInfoStruct2 != null && editPageInfoStruct2.showOnEditPage == 2) {
                                        ViewUtils.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                                        ViewUtils.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                                    }
                                    if (cardEntryManager.j) {
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 8) {
                                            DuxToast.showText(fragmentActivity2, fragmentActivity2.getString(R.string.__res_0x7f116f27));
                                        } else {
                                            ViewUtils.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                            ViewUtils.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                                            DuxPopover.Builder builder2 = new DuxPopover.Builder(fragmentActivity2);
                                            builder2.setBgColor(-13026492);
                                            builder2.setUseDefaultView(false);
                                            builder2.setView(viewInflate);
                                            builder2.setNeedArrow(true);
                                            builder2.setAutoDismissDelayMillis(0L);
                                            InterfaceC1036180cxh interfaceC1036180cxh2 = new InterfaceC1036180cxh() { // from class: X.08rd
                                                @Override // X.InterfaceC1036180cxh
                                                public final void bubbleShow() {
                                                    final View view3 = viewInflate;
                                                    TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: X.08rc
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ViewGroup viewGroup;
                                                            Sequence<View> children;
                                                            View view4 = view3;
                                                            if ((view4 instanceof ViewGroup) && (viewGroup = (ViewGroup) view4) != null && (children = ViewGroupKt.getChildren(viewGroup)) != null && (r2 = children.iterator()) != null) {
                                                                for (View view5 : children) {
                                                                    if (view5.getVisibility() == 0) {
                                                                        view5.sendAccessibilityEvent(128);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }, 500L);
                                                }
                                            };
                                            builder2.getClass();
                                            builder2.LJIJJLI = interfaceC1036180cxh2;
                                            DuxPopover duxPopoverBuild2 = builder2.build();
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS5S0401000_24(cardEntry3, cardEntryManager, fragmentActivity2, duxPopoverBuild2, i2, 1));
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS5S0401000_24(cardEntry3, cardEntryManager, fragmentActivity2, duxPopoverBuild2, i2, 2));
                                            C1222390ho2.LIZJ(duxPopoverBuild2, view2, UnitUtils.px2dp(duxPopoverBuild2.getBubbledWidth()));
                                        }
                                    } else {
                                        DuxPopover.Builder builder22 = new DuxPopover.Builder(fragmentActivity2);
                                        builder22.setBgColor(-13026492);
                                        builder22.setUseDefaultView(false);
                                        builder22.setView(viewInflate);
                                        builder22.setNeedArrow(true);
                                        builder22.setAutoDismissDelayMillis(0L);
                                        InterfaceC1036180cxh interfaceC1036180cxh22 = new InterfaceC1036180cxh() { // from class: X.08rd
                                            @Override // X.InterfaceC1036180cxh
                                            public final void bubbleShow() {
                                                final View view3 = viewInflate;
                                                TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: X.08rc
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        ViewGroup viewGroup;
                                                        Sequence<View> children;
                                                        View view4 = view3;
                                                        if ((view4 instanceof ViewGroup) && (viewGroup = (ViewGroup) view4) != null && (children = ViewGroupKt.getChildren(viewGroup)) != null && (r2 = children.iterator()) != null) {
                                                            for (View view5 : children) {
                                                                if (view5.getVisibility() == 0) {
                                                                    view5.sendAccessibilityEvent(128);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }, 500L);
                                            }
                                        };
                                        builder22.getClass();
                                        builder22.LJIJJLI = interfaceC1036180cxh22;
                                        DuxPopover duxPopoverBuild22 = builder22.build();
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS5S0401000_24(cardEntry3, cardEntryManager, fragmentActivity2, duxPopoverBuild22, i2, 1));
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS5S0401000_24(cardEntry3, cardEntryManager, fragmentActivity2, duxPopoverBuild22, i2, 2));
                                        C1222390ho2.LIZJ(duxPopoverBuild22, view2, UnitUtils.px2dp(duxPopoverBuild22.getBubbledWidth()));
                                    }
                                }
                            } else {
                                view2.setHapticFeedbackEnabled(false);
                            }
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
        }
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        List<Integer> list;
        int iIntValue;
        Intrinsics.checkNotNullParameter(toast, "toast");
        Integer num = this.h;
        if (num != null && (iIntValue = num.intValue()) >= 0 && iIntValue < ((ArrayList) this.d).size()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("service_name", ((CardEntry) ((ArrayList) this.d).get(iIntValue)).title);
            StringBuilder sb = new StringBuilder();
            sb.append(((ArrayList) this.d).size());
            sb.append('-');
            sb.append(iIntValue + 1);
            eventMapBuilderNewBuilder.appendParam("service_index", sb.toString());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("succ_remove_homepage_expand_service", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager", "com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager", "onCardUpdateSuccess", "()V", "0");
        }
        FragmentActivity fragmentActivity = this.e;
        if (fragmentActivity != null) {
            Drawable drawable = ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f082b8f);
            Intrinsics.checkNotNull(drawable);
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f060096));
            DuxToast.showToast(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f111485), drawableMutate);
        }
        User curUser = AccountProxyService.userService().getCurUser();
        CardEntiesInfo cardEntiesInfo = curUser.cardEntriesInfo;
        if (cardEntiesInfo != null && (list = cardEntiesInfo.displayCardIds) != null) {
            list.clear();
            list.addAll(this.f);
        }
        AccountProxyService.userService().updateCurUser(curUser, "profile_card_update");
    }
}
