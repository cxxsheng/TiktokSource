package com.ss.android.ugc.aweme.profile.panda;

import X.C08KB;
import X.C098S;
import X.C0URL;
import X.C10M8;
import X.C10P8;
import X.C10RI;
import X.C10RQ;
import X.C10SE;
import X.C10SJ;
import X.C10SK;
import X.C10SM;
import X.C10SN;
import X.C10SP;
import X.C10SR;
import X.C10SS;
import X.C10SX;
import X.C10TV;
import X.C10UV;
import X.C10VI;
import X.C1678270tfK;
import X.C19281010On;
import X.C19282510Pc;
import X.C19282710Pe;
import X.C19289310Rs;
import X.C19347610fv;
import X.C19512111Fk;
import X.C2008807n9;
import X.C2201871Azm;
import X.C2235431CUo;
import X.C2308708uQ;
import X.C2339408zN;
import X.C2339508zO;
import X.C373950Eec;
import X.C415230G9u;
import X.C554760LiZ;
import X.C853780XUn;
import X.InterfaceC1036180cxh;
import X.InterfaceC854850XYq;
import Y.AObjectS164S0100000_26;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ProfileHotFilterExperiment;
import com.ss.android.ugc.aweme.experiment.ProfileTabSpaceUIOptExp;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxPostTabLayoutStyleExp;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.aweme.profile.PostSerialType;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.model.PostTabFragmentViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.profile.panda.bubble.ProfilePostTabFilterGuideBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.ProfileEnterPersonalTabMobFix;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabDismissAnimationConfigSettings;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabDismissManager;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.tab.entertainment.EntertainmentTabKevaUtil;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectDotDataCenter;
import com.ss.android.ugc.aweme.profile.tab2.tab_layout.DiffType;
import com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel;
import com.ss.android.ugc.aweme.profile.ui.ProfileTabView;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileSlideUserViewPreloadExp;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileUserActivityViewPreloadExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PandaTabLayout extends C10TV implements Observer<PandaEventViewModel.PageVisibleChangedEvent>, ByteXGenericLifecycleObserver {
    public DmtTabLayout e;
    public User f;
    public View g;
    public DuxPopover h;
    public DuxPopover i;
    public ProfileTabViewModel j;
    public DuxPopover l;
    public Job n;
    public Job o;
    public Keva p;
    public boolean q;

    /* renamed from: t, reason: collision with root package name */
    public C2235431CUo f11821t;
    public ViewPager u;
    public C10SP x;
    public PagerAdapter y;
    public final String d = "PandaTabLayout";
    public final C19289310Rs k = new DmtTabLayout.OnTabSelectedListener() { // from class: X.10Rs
        @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
        public final void onTabReselected(DmtTabLayout.Tab tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
        }

        @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
        public final void onTabUnselected(DmtTabLayout.Tab tab) {
            Integer numValueOf;
            ProfileTabViewModel profileTabViewModel;
            ProfileTabViewModel profileTabViewModel2;
            Intrinsics.checkNotNullParameter(tab, "tab");
            ProfileTabViewModel profileTabViewModel3 = this.a.j;
            if (profileTabViewModel3 != null && (numValueOf = Integer.valueOf(profileTabViewModel3.dl1(tab))) != null) {
                if (numValueOf.intValue() == 0) {
                    ProfileTabViewModel profileTabViewModel4 = this.a.j;
                    if (profileTabViewModel4 != null) {
                        profileTabViewModel4.nl1(tab.getPosition(), false);
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() != 10 && numValueOf.intValue() != 16 && numValueOf.intValue() != 2 && numValueOf.intValue() != 37) {
                    if (numValueOf.intValue() != 38 || this.a.LJJJLIIL() || (profileTabViewModel2 = this.a.j) == null) {
                        return;
                    }
                    profileTabViewModel2.ml1(profileTabViewModel2.cl1(numValueOf.intValue()), false);
                    return;
                }
                if (!this.a.LJJJLIIL() || (profileTabViewModel = this.a.j) == null) {
                    return;
                }
                profileTabViewModel.ml1(profileTabViewModel.cl1(numValueOf.intValue()), false);
            }
        }

        @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
        public final void onTabSelected(DmtTabLayout.Tab tab) {
            Integer numValueOf;
            ProfileTabViewModel profileTabViewModel;
            Boolean boolValueOf;
            int i;
            C19282510Pc c19282510Pc;
            Boolean boolValueOf2;
            ProfileTabViewModel profileTabViewModel2;
            C10SE c10se;
            C1678270tfK c1678270tfKLIZ;
            ProfileTabViewModel profileTabViewModel3;
            Intrinsics.checkNotNullParameter(tab, "tab");
            ProfileTabViewModel profileTabViewModel4 = this.a.j;
            Object obj = null;
            if (profileTabViewModel4 != null && (numValueOf = Integer.valueOf(profileTabViewModel4.dl1(tab))) != null) {
                if (numValueOf.intValue() == 0) {
                    this.a.LLI(tab);
                    return;
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 10) {
                        if (this.a.LJJJLIIL() && (profileTabViewModel3 = this.a.j) != null) {
                            profileTabViewModel3.ml1(profileTabViewModel3.cl1(10), true);
                        }
                        if (!this.a.LJJJLIIL() || (c10se = (C10SE) this.a.LJJIZ().q.LJIILIIL.getValue()) == null || (c1678270tfKLIZ = c10se.LIZ()) == null || !c1678270tfKLIZ.Yk1()) {
                            return;
                        }
                        c1678270tfKLIZ.b.setValue(Boolean.FALSE);
                        C430801fD.LIZ().storeBoolean("exit", true);
                        return;
                    }
                    boolean z = false;
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == 16) {
                            if (this.a.LJJJLIIL() && (profileTabViewModel2 = this.a.j) != null) {
                                profileTabViewModel2.ml1(profileTabViewModel2.cl1(16), C19269610Kd.LIZJ());
                            }
                            PandaTabLayout pandaTabLayout = this.a;
                            pandaTabLayout.getClass();
                            C415230G9u.LIZ("收藏tab被选中，标记子tab可以尝试展示红点");
                            pandaTabLayout.LJJIL().LIZLLL.LIZJ = true;
                            DuxBadgeView duxBadgeViewLJLIL = pandaTabLayout.LJLIL();
                            if (duxBadgeViewLJLIL != null) {
                                if (duxBadgeViewLJLIL.getVisibility() == 0) {
                                    z = true;
                                }
                                boolValueOf = Boolean.valueOf(z);
                            } else {
                                boolValueOf = null;
                            }
                            if (!C098S.LIZIZ(boolValueOf)) {
                                C10PI.LIZ.getClass();
                                DuxPopover duxPopover = C10PI.LIZIZ;
                                if (duxPopover != null) {
                                    boolValueOf2 = Boolean.valueOf(duxPopover.isShowing());
                                } else {
                                    boolValueOf2 = null;
                                }
                                if (!C098S.LIZIZ(boolValueOf2)) {
                                    return;
                                }
                            }
                            DuxBadgeView duxBadgeViewLJLIL2 = pandaTabLayout.LJLIL();
                            if (duxBadgeViewLJLIL2 != null) {
                                duxBadgeViewLJLIL2.hide();
                            }
                            C10PI.LIZ.getClass();
                            DuxPopover duxPopover2 = C10PI.LIZIZ;
                            if (duxPopover2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                            }
                            pandaTabLayout.LJJIL().LIZLLL.LJ = true;
                            C19280010Od c19280010Od = pandaTabLayout.LJJIL().LIZLLL;
                            C853780XUn c853780XUn = pandaTabLayout.r.LIZ;
                            if (c853780XUn != null) {
                                obj = c853780XUn.LJFF;
                            }
                            if ((obj instanceof C19282510Pc) && (c19282510Pc = (C19282510Pc) obj) != null) {
                                i = c19282510Pc.LIZ;
                            } else {
                                i = -1;
                            }
                            c19280010Od.LIZ = i;
                            return;
                        }
                        if (numValueOf.intValue() == 2) {
                            if (!this.a.LJJJLIIL()) {
                                return;
                            }
                            Integer cache = C818910Vxe.LIZ.LJIILLIIL().getCache();
                            if (cache != null && cache.intValue() == 0) {
                                z = true;
                            }
                            boolean z2 = true ^ z;
                            ProfileTabViewModel profileTabViewModel5 = this.a.j;
                            if (profileTabViewModel5 == null) {
                                return;
                            }
                            profileTabViewModel5.ml1(profileTabViewModel5.cl1(2), z2);
                            return;
                        }
                        if (numValueOf.intValue() == 37) {
                            if (!this.a.LJJJLIIL()) {
                                return;
                            }
                            boolean zLIZ = true ^ EntertainmentTabKevaUtil.LIZ();
                            ProfileTabViewModel profileTabViewModel6 = this.a.j;
                            if (profileTabViewModel6 == null) {
                                return;
                            }
                            profileTabViewModel6.ml1(profileTabViewModel6.cl1(37), zLIZ);
                            return;
                        }
                        if (numValueOf.intValue() == 38) {
                            PandaTabLayout pandaTabLayout2 = this.a;
                            if (pandaTabLayout2.LJJJLIIL() || (profileTabViewModel = pandaTabLayout2.j) == null) {
                                return;
                            }
                            profileTabViewModel.ml1(profileTabViewModel.cl1(38), C1D09.LIZIZ.LIZ().LIZ(pandaTabLayout2.f));
                            return;
                        }
                    }
                }
            }
            ((ProfilePostTabFilterGuideBubbleManager) this.a.LJJIZ().q.LJII.getValue()).LIZ();
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final C10M8 f11820m = new JsEventSubscriber() { // from class: X.10M8
        /* JADX WARN: Removed duplicated region for block: B:61:0x00f7  */
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r11) {
            /*
                r10 = this;
                java.lang.String r0 = "jsEvent"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                java.lang.String r1 = r11.getEventName()
                java.lang.String r0 = "profile_js_change_tab_name_event"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto Lf4
                com.bytedance.ies.xbridge.XReadableMap r1 = r11.getParams()
                if (r1 == 0) goto Lf4
                java.lang.String r0 = "tab_id"
                int r5 = r1.getInt(r0)
                com.bytedance.ies.xbridge.XReadableMap r1 = r11.getParams()
                if (r1 == 0) goto Lf4
                java.lang.String r0 = "to_tab_name"
                java.lang.String r4 = r1.getString(r0)
                if (r4 == 0) goto Lf4
                com.bytedance.ies.xbridge.XReadableMap r1 = r11.getParams()
                r6 = 0
                if (r1 == 0) goto Lfa
                java.lang.String r0 = "biz_id"
                int r0 = r1.getInt(r0)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            L3c:
                com.ss.android.ugc.aweme.profile.panda.PandaTabLayout r0 = r10.a
                boolean r0 = r0.LJJJLIIL()
                if (r0 == 0) goto Lf4
                com.ss.android.ugc.aweme.profile.panda.PandaTabLayout r2 = r10.a
                java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
                if (r9 == 0) goto Lf7
                r2.getClass()
                int r1 = r9.intValue()
                r0 = 29
                if (r1 != r0) goto Lf7
                int r0 = r2.C40(r0)
            L5b:
                X.10SN r0 = r2.LJLJJLL(r0)
                if (r0 == 0) goto Lab
                r0.setText(r4)
                com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                com.ss.android.ugc.aweme.profile.model.User r8 = r0.getCurUser()
                if (r8 == 0) goto Lab
                com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r8.getProfileTabInfoStruct()
                if (r0 == 0) goto La2
                java.util.List r1 = r0.getProfileTabList()
                if (r1 == 0) goto La2
                int r0 = r1.size()
                java.util.ListIterator r7 = r1.listIterator(r0)
            L82:
                boolean r0 = r7.hasPrevious()
                if (r0 == 0) goto Lf5
                java.lang.Object r2 = r7.previous()
                r0 = r2
                com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r0
                int r1 = r0.getId()
                if (r9 == 0) goto L82
                int r0 = r9.intValue()
                if (r1 != r0) goto L82
            L9b:
                com.ss.android.ugc.aweme.profile.model.ProfileTabItem r2 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r2
                if (r2 == 0) goto La2
                r2.setTabShowName(r4)
            La2:
                com.ss.android.ugc.aweme.account.service.IAccountUserService r1 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                java.lang.String r0 = "profile_tab_name_update"
                r1.updateCurUser(r8, r0)
            Lab:
                if (r3 == 0) goto Lf4
                r3.intValue()
                com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                if (r0 == 0) goto Lf4
                com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r0.getProfileTabInfoStruct()
                if (r0 == 0) goto Lf4
                com.ss.android.ugc.aweme.profile.model.LandingSwitchEditInfo r0 = r0.getLandingSwitchEditInfo()
                if (r0 == 0) goto Lf4
                java.util.List r0 = r0.getLandingItems()
                if (r0 == 0) goto Lf4
                java.util.Iterator r2 = r0.iterator()
            Ld0:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto Lea
                java.lang.Object r1 = r2.next()
                r0 = r1
                com.ss.android.ugc.aweme.profile.model.LandingSwitchEditItem r0 = (com.ss.android.ugc.aweme.profile.model.LandingSwitchEditItem) r0
                java.lang.Integer r0 = r0.getTabId()
                if (r0 == 0) goto Ld0
                int r0 = r0.intValue()
                if (r0 != r5) goto Ld0
                r6 = r1
            Lea:
                com.ss.android.ugc.aweme.profile.model.LandingSwitchEditItem r6 = (com.ss.android.ugc.aweme.profile.model.LandingSwitchEditItem) r6
                if (r6 == 0) goto Lf4
                r6.setBizId(r3)
                r6.setName(r4)
            Lf4:
                return
            Lf5:
                r2 = r6
                goto L9b
            Lf7:
                r0 = -1
                goto L5b
            Lfa:
                r3 = r6
                goto L3c
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C10M8.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
        }
    };
    public final C10P8 r = new C10P8(this);
    public final C19281010On s = new InterfaceC854850XYq() { // from class: X.10On
        public final /* synthetic */ C10P8 LIZ;
        public C853780XUn LIZIZ;

        @Override // X.InterfaceC854850XYq
        public final boolean LJ() {
            return this.LIZ.LJ();
        }

        {
            this.LIZ = this.LIZJ.r;
        }

        @Override // X.InterfaceC854850XYq
        public final void LIZJ(C0XTT result) {
            int i;
            C19282510Pc c19282510Pc;
            Intrinsics.checkNotNullParameter(result, "result");
            this.LIZJ.r.LIZJ(result);
            if (Intrinsics.areEqual(this.LIZIZ, result.LIZIZ)) {
                return;
            }
            C853780XUn c853780XUn = result.LIZIZ;
            this.LIZIZ = c853780XUn;
            Lazy lazy = CollectDotDataCenter.LIZ;
            Object obj = null;
            if (c853780XUn != null) {
                obj = c853780XUn.LJFF;
            }
            if ((obj instanceof C19282510Pc) && (c19282510Pc = (C19282510Pc) obj) != null) {
                i = c19282510Pc.LIZ;
            } else {
                i = -1;
            }
            JSONObject jSONObject = (JSONObject) CollectDotDataCenter.LIZ(i);
            if (jSONObject == null) {
                return;
            }
            String strOptString = jSONObject.optString("old_bubble_id");
            String strOptString2 = jSONObject.optString("old_object_svr_data");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                Intrinsics.checkNotNull(strOptString2);
                if (strOptString2.length() > 0) {
                    C2401111IsM.LIZIZ.LLLLII(C984150bbm.LIZ(new ImpressionData(ImpressionData.Type.AUTO_DISAPPEAR, "nearby#bubble#profile#collect#profile", "", strOptString2), 7));
                }
            }
        }
    };
    public final C10SR v = new ViewPager.OnAdapterChangeListener() { // from class: X.10SR
        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        public final void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
            Intrinsics.checkNotNullParameter(viewPager, "<unused var>");
            this.a.LJZ(pagerAdapter2);
        }
    };
    public final C10SS w = new DataSetObserver() { // from class: X.10SS
        @Override // android.database.DataSetObserver
        public final void onChanged() {
            PandaTabLayout pandaTabLayout = this.LIZ;
            pandaTabLayout.LJLLL(pandaTabLayout.y);
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            PandaTabLayout pandaTabLayout = this.LIZ;
            pandaTabLayout.LJLLL(pandaTabLayout.y);
        }
    };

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

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    public final int LJLJL() {
        DmtTabLayout dmtTabLayout = this.e;
        if (dmtTabLayout != null) {
            return dmtTabLayout.getTabCount();
        }
        return 0;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        if (!LJJJLIIL()) {
            PandaViewUtils.LJIIIZ(this.e);
            PandaViewUtils.LJIIIZ(this.g);
        } else {
            DmtTabLayout dmtTabLayout = this.e;
            Intrinsics.checkNotNull(dmtTabLayout);
            dmtTabLayout.setVisibility(0);
        }
    }

    public final Fragment LJLJI() {
        ProfileTabManager profileTabManagerLJIILJJIL = LJJIZ().LJIILJJIL();
        if (profileTabManagerLJIILJJIL != null) {
            return profileTabManagerLJIILJJIL.LJFF(0);
        }
        return null;
    }

    public final boolean LJLL() {
        int iCl1;
        int selectedTabPosition;
        ProfileTabViewModel profileTabViewModel = this.j;
        if (profileTabViewModel != null) {
            iCl1 = profileTabViewModel.cl1(16);
        } else {
            iCl1 = -1;
        }
        DmtTabLayout dmtTabLayout = this.e;
        if (dmtTabLayout != null) {
            selectedTabPosition = dmtTabLayout.getSelectedTabPosition();
        } else {
            selectedTabPosition = -1;
        }
        if (iCl1 == selectedTabPosition && iCl1 != -1) {
            return true;
        }
        return false;
    }

    public final void LLFZ() {
        int iCl1;
        DmtTabLayout.Tab tabAt;
        ProfileTabViewModel profileTabViewModel = this.j;
        if (profileTabViewModel != null) {
            iCl1 = profileTabViewModel.cl1(0);
        } else {
            iCl1 = -1;
        }
        DmtTabLayout dmtTabLayout = this.e;
        if (dmtTabLayout != null) {
            tabAt = dmtTabLayout.getTabAt(iCl1);
        } else {
            tabAt = null;
        }
        LLI(tabAt);
    }

    public final DuxBadgeView LJLIL() {
        int iCl1;
        DmtTabLayout dmtTabLayout;
        DmtTabLayout dmtTabLayout2;
        DmtTabLayout.Tab tabAt;
        View customView;
        ProfileTabViewModel profileTabViewModel = this.j;
        if (profileTabViewModel != null && (iCl1 = profileTabViewModel.cl1(16)) >= 0 && (dmtTabLayout = this.e) != null && iCl1 < dmtTabLayout.getTabCount() && (dmtTabLayout2 = this.e) != null && (tabAt = dmtTabLayout2.getTabAt(iCl1)) != null && (customView = tabAt.getCustomView()) != null) {
            return (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.gau);
        }
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Job job = this.n;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.o;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        EventCenter.unregisterJsEventSubscriber("profile_js_change_tab_name_event", this.f11820m);
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        profileDotManager.LJJII("collect_tab_node", ProfileDotBusiness.COLLECT_TAB, this.r);
        profileDotManager.LJJII("collect_compilation", ProfileDotBusiness.COMPILATION_TAB, this.r);
        profileDotManager.LJJII("collect_tab_node", ProfileDotBusiness.COLLECT_POI_TAB, this.s);
        profileDotManager.LJJII("collect_tab_node", ProfileDotBusiness.COLLECT_GROUPON_TAB, this.s);
    }

    public final void LLD() {
        View view;
        C1678270tfK c1678270tfKLIZ;
        QArchLiveData<Boolean> qArchLiveData;
        if (!LJJJLIIL()) {
            return;
        }
        Object objLJLJJLL = LJLJJLL(C40(10));
        if (!(objLJLJJLL instanceof View) || (view = (View) objLJLJJLL) == null || LJJIZ().LJ()) {
            return;
        }
        ProfileBubbleManager profileBubbleManager = LJJIZ().q;
        profileBubbleManager.getClass();
        C10SE c10se = (C10SE) profileBubbleManager.LJIILIIL.getValue();
        if (!c10se.LIZIZ && (c1678270tfKLIZ = c10se.LIZ()) != null && (qArchLiveData = c1678270tfKLIZ.b) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE) && !C10SE.LJFF) {
            c10se.LIZIZ = true;
            c10se.LIZLLL = view;
            TimonTransmit.android_view_View_post(view, c10se.LJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLILLLL() {
        /*
            r12 = this;
            com.bytedance.dux.badge.DuxBadgeView r0 = r12.LJLIL()
            r2 = 0
            if (r0 == 0) goto Lbb
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Lb8
            r0 = 1
        Le:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L12:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 == 0) goto L7d
            com.bytedance.dux.badge.DuxBadgeView r0 = r12.LJLIL()
            if (r0 == 0) goto Lb4
            int r1 = r0.getMode()
            r0 = 3
            if (r1 != r0) goto Lb4
            java.lang.String r4 = "badge_text"
        L27:
            X.10P8 r0 = r12.r
            X.0XUn r0 = r0.LIZ
            if (r0 == 0) goto Lb1
            java.lang.Object r1 = r0.LJFF
        L2f:
            boolean r0 = r1 instanceof X.C19282510Pc
            if (r0 == 0) goto L3d
            X.10Pc r1 = (X.C19282510Pc) r1
            if (r1 == 0) goto L3d
            int r0 = r1.LIZ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L3d:
            com.ss.android.ugc.aweme.profile.api.CollectionType r0 = com.ss.android.ugc.aweme.profile.api.CollectionType.FavoriteFollowedCollectionType
            int r1 = r0.getClientType()
            if (r2 == 0) goto L7e
            int r0 = r2.intValue()
            if (r0 != r1) goto L7e
            java.lang.String r3 = "favourite"
        L4d:
            java.lang.String r5 = "personal_homepage_red_dot_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
            r2.<init>()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "personal_homepage"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "dot_type"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "biz_id"
            r2.appendParam(r0, r3)
            java.lang.String r1 = "component_id"
            java.lang.String r0 = "favourite_tab"
            r2.appendParam(r1, r0)
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout"
            java.lang.String r8 = "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout"
            java.lang.String r9 = "mobRedDotShow"
            java.lang.String r10 = "()V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
        L7d:
            return
        L7e:
            com.ss.android.ugc.aweme.profile.api.CollectionType r0 = com.ss.android.ugc.aweme.profile.api.CollectionType.MixCollectionType
            int r1 = r0.getClientType()
            if (r2 == 0) goto L8f
            int r0 = r2.intValue()
            if (r0 != r1) goto L8f
            java.lang.String r3 = "compilation_favourite_update"
            goto L4d
        L8f:
            com.ss.android.ugc.aweme.profile.api.CollectionType r0 = com.ss.android.ugc.aweme.profile.api.CollectionType.PoiCollectionType
            int r1 = r0.getClientType()
            if (r2 == 0) goto L9d
            int r0 = r2.intValue()
            if (r0 == r1) goto Lab
        L9d:
            com.ss.android.ugc.aweme.profile.api.CollectionType r0 = com.ss.android.ugc.aweme.profile.api.CollectionType.GrouponCollectionType
            int r1 = r0.getClientType()
            if (r2 == 0) goto Lae
            int r0 = r2.intValue()
            if (r0 != r1) goto Lae
        Lab:
            java.lang.String r3 = "life_favourite"
            goto L4d
        Lae:
            java.lang.String r3 = ""
            goto L4d
        Lb1:
            r1 = r2
            goto L2f
        Lb4:
            java.lang.String r4 = "badge_dot_default"
            goto L27
        Lb8:
            r0 = 0
            goto Le
        Lbb:
            r0 = r2
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.LJLLILLLL():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJLLJ() {
        String str;
        ProfileTabManager profileTabManagerLJIILJJIL;
        User curUser = this.f;
        if (LJJJLIIL()) {
            curUser = AccountProxyService.userService().getCurUser();
        }
        if (curUser == null) {
            return;
        }
        int iC40 = C40(0);
        C10SN c10snLJLJJLL = LJLJJLL(iC40);
        if (c10snLJLJJLL != 0) {
            try {
                if (((View) c10snLJLJJLL).isSelected()) {
                    ImageView sortIcon = c10snLJLJJLL.getSortIcon();
                    Lazy lazy = PandaViewUtils.LIZ;
                    if (sortIcon != null && sortIcon.getVisibility() == 0) {
                        DuxPopover duxPopover = this.h;
                        if (duxPopover != null) {
                            Intrinsics.checkNotNull(duxPopover);
                            if (duxPopover.isShowing()) {
                                DuxPopover duxPopover2 = this.h;
                                Intrinsics.checkNotNull(duxPopover2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                                return;
                            }
                        }
                        DuxPopover duxPopover3 = this.i;
                        if (duxPopover3 != null && duxPopover3.isShowing()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover3);
                            return;
                        }
                        c10snLJLJJLL.LLJJLIIIJLLLLLLLZ();
                        boolean zIsStaggerLayoutSupported = C19512111Fk.LIZIZ.getPostCacheSerialType().isStaggerLayoutSupported();
                        if (!LJJJLIIL() || !zIsStaggerLayoutSupported || JxPostTabLayoutStyleExp.LIZ()) {
                            LL(c10snLJLJJLL);
                        } else {
                            LLF(c10snLJLJJLL);
                        }
                        if (LJJJLIIL()) {
                            str = "personal_homepage";
                        } else {
                            str = "others_homepage";
                        }
                        String uid = curUser.getUid();
                        Intrinsics.checkNotNull(uid);
                        C10SK.LIZIZ(curUser.getFollowStatus(), curUser.getFansCount(), str, uid, false);
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.pan13", "oopfilbubiccl", "java/lang/Exception", ProfileManager.VERSION);
                C10RI.LIZIZ(e);
                return;
            }
        }
        DmtTabLayout dmtTabLayout = this.e;
        if (dmtTabLayout != null) {
            Intrinsics.checkNotNull(dmtTabLayout);
            DmtTabLayout.Tab tabAt = dmtTabLayout.getTabAt(iC40);
            if (((Boolean) ProfileEnterPersonalTabMobFix.LIZ.getValue()).booleanValue() && !LJLLI(0) && (profileTabManagerLJIILJJIL = LJJIZ().LJIILJJIL()) != null) {
                profileTabManagerLJIILJJIL.LJJIIJ("click");
            }
            if (tabAt != null) {
                tabAt.LIZIZ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIL() {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.LJLIIL():void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2008807n9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJLIIIL(event.LIZ);
    }

    public final int C40(int i) {
        ProfileTabManager profileTabManagerLJIILJJIL = LJJIZ().LJIILJJIL();
        if (profileTabManagerLJIILJJIL != null) {
            return profileTabManagerLJIILJJIL.LJIIJJI(i);
        }
        throw new RuntimeException("PandaTabLayout needs profileTabManager");
    }

    public final C10SN LJLJJLL(int i) {
        View customView;
        DmtTabLayout.Tab tabAt;
        DmtTabLayout dmtTabLayout = this.e;
        if (dmtTabLayout != null && (tabAt = dmtTabLayout.getTabAt(i)) != null) {
            customView = tabAt.getCustomView();
        } else {
            customView = null;
        }
        if (!(customView instanceof C10SN)) {
            return null;
        }
        return (C10SN) customView;
    }

    public final boolean LJLLI(int i) {
        Integer numValueOf;
        ProfileTabViewModel profileTabViewModel = this.j;
        Integer numValueOf2 = null;
        if (profileTabViewModel != null) {
            numValueOf = Integer.valueOf(profileTabViewModel.cl1(i));
        } else {
            numValueOf = null;
        }
        DmtTabLayout dmtTabLayout = this.e;
        if (dmtTabLayout != null) {
            numValueOf2 = Integer.valueOf(dmtTabLayout.getSelectedTabPosition());
        }
        return Intrinsics.areEqual(numValueOf2, numValueOf);
    }

    public final void LJZ(PagerAdapter pagerAdapter) {
        PagerAdapter pagerAdapter2 = this.y;
        if (pagerAdapter2 != null) {
            pagerAdapter2.unregisterDataSetObserver(this.w);
        }
        this.y = pagerAdapter;
        if (pagerAdapter != null) {
            pagerAdapter.registerDataSetObserver(this.w);
        }
        LJLLL(this.y);
    }

    public final void LLFII(boolean z) {
        ProfileTabViewModel profileTabViewModel;
        if ((LJLLI(16) || !LJJJLIIL()) && (profileTabViewModel = this.j) != null) {
            profileTabViewModel.ml1(profileTabViewModel.cl1(16), z);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0URL event) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 39) {
            LJJZZIII(event.LIZIZ, this.f);
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!LJJJLIIL()) {
            if (C10RI.LJJIIJ(user)) {
                DmtTabLayout dmtTabLayout = this.e;
                Intrinsics.checkNotNull(dmtTabLayout);
                dmtTabLayout.setVisibility(8);
            } else {
                DmtTabLayout dmtTabLayout2 = this.e;
                Intrinsics.checkNotNull(dmtTabLayout2);
                dmtTabLayout2.setVisibility(0);
            }
        }
        if (LJJJLL()) {
            LLD();
        }
    }

    public final void LJLLL(PagerAdapter pagerAdapter) {
        DmtTabLayout dmtTabLayout;
        ProfileTabViewModel profileTabViewModel = this.j;
        if (profileTabViewModel != null) {
            profileTabViewModel.gl1(pagerAdapter);
        }
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            ViewPager viewPager = this.u;
            if (viewPager != null && count > 0) {
                int tabCount = 0;
                int currentItem = viewPager.getCurrentItem();
                DmtTabLayout dmtTabLayout2 = this.e;
                if (dmtTabLayout2 != null && currentItem == dmtTabLayout2.getSelectedTabPosition()) {
                    return;
                }
                DmtTabLayout dmtTabLayout3 = this.e;
                if (dmtTabLayout3 != null) {
                    tabCount = dmtTabLayout3.getTabCount();
                }
                if (currentItem >= tabCount || (dmtTabLayout = this.e) == null) {
                    return;
                }
                dmtTabLayout.LJIIZILJ(dmtTabLayout.getTabAt(currentItem), true);
            }
        }
    }

    public final void LJZI(int i) {
        int iCl1;
        DmtTabLayout dmtTabLayout;
        DmtTabLayout dmtTabLayout2;
        DmtTabLayout.Tab tabAt;
        ProfileTabViewModel profileTabViewModel = this.j;
        if (profileTabViewModel != null && (iCl1 = profileTabViewModel.cl1(i)) >= 0 && (dmtTabLayout = this.e) != null && iCl1 < dmtTabLayout.getTabCount() && (dmtTabLayout2 = this.e) != null && (tabAt = dmtTabLayout2.getTabAt(iCl1)) != null) {
            tabAt.LIZIZ();
        }
    }

    public final void LJLI(int i) {
        FragmentActivity fragmentActivityLJJIJIIJI;
        int iCl1;
        ProfileTabViewModel profileTabViewModel;
        if (LJJJLIIL() || (fragmentActivityLJJIJIIJI = LJJIJIIJI()) == null) {
            return;
        }
        Locale locale = Locale.getDefault();
        String string = fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f116f9e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(Math.max(i, 0))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ProfileTabViewModel profileTabViewModel2 = this.j;
        if (profileTabViewModel2 != null) {
            iCl1 = profileTabViewModel2.cl1(23);
        } else {
            iCl1 = -1;
        }
        if (LJJLJ(iCl1, str) && (profileTabViewModel = this.j) != null) {
            profileTabViewModel.ll1(23, str);
        }
    }

    public final void LJLIIIL(int i) {
        FragmentActivity fragmentActivityLJJIJIIJI;
        int iCl1;
        if (LJJJLIIL() || (fragmentActivityLJJIJIIJI = LJJIJIIJI()) == null) {
            return;
        }
        ProfileTabViewModel profileTabViewModel = this.j;
        if (profileTabViewModel != null) {
            iCl1 = profileTabViewModel.cl1(17);
        } else {
            iCl1 = -1;
        }
        Locale locale = Locale.getDefault();
        String string = fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f116fff);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(Math.max(i, 0))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (LJJLJ(iCl1, str)) {
            ProfileTabViewModel profileTabViewModel2 = this.j;
            if (profileTabViewModel2 != null) {
                profileTabViewModel2.ll1(17, str);
            }
            ProfileTabViewModel profileTabViewModel3 = this.j;
            if (profileTabViewModel3 != null) {
                profileTabViewModel3.ll1(41, str);
            }
        }
    }

    public final void LJZL(ViewPager viewPager) {
        ViewPager viewPager2;
        DmtTabLayout dmtTabLayout = this.e;
        if (dmtTabLayout == null) {
            return;
        }
        C2235431CUo c2235431CUo = this.f11821t;
        if (c2235431CUo != null && (viewPager2 = this.u) != null) {
            viewPager2.removeOnPageChangeListener(c2235431CUo);
        }
        ViewPager viewPager3 = this.u;
        if (viewPager3 != null) {
            viewPager3.removeOnAdapterChangeListener(this.v);
        }
        C10SP c10sp = this.x;
        if (c10sp != null) {
            dmtTabLayout.y.remove(c10sp);
        }
        this.x = null;
        if (viewPager != null) {
            this.u = viewPager;
            if (this.f11821t == null) {
                this.f11821t = new C2235431CUo(dmtTabLayout);
            }
            C2235431CUo c2235431CUo2 = this.f11821t;
            if (c2235431CUo2 != null) {
                c2235431CUo2.b = 0;
                c2235431CUo2.c = 0;
                viewPager.addOnPageChangeListener(c2235431CUo2);
            }
            C10SP c10sp2 = new C10SP(viewPager);
            dmtTabLayout.addOnTabSelectedListener(c10sp2);
            this.x = c10sp2;
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                LJZ(adapter);
            }
            viewPager.addOnAdapterChangeListener(this.v);
            dmtTabLayout.LJIJI(viewPager.getCurrentItem(), 0.0f, true, true);
            return;
        }
        this.u = null;
        LJZ(null);
    }

    public final void LJJLJLI(int i) {
        C373950Eec c373950Eec;
        C10SM c10sm;
        int iC40 = C40(i);
        if (iC40 < 0) {
            return;
        }
        ProfileTabViewModel profileTabViewModel = this.j;
        if (profileTabViewModel != null && (c373950Eec = profileTabViewModel.b) != null) {
            List list = CollectionsKt___CollectionsKt.toList(RangesKt___RangesKt.until(0, c373950Eec.a.size()));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                C10SJ c10sj = (C10SJ) CollectionsKt___CollectionsKt.getOrNull(c373950Eec.a, iIntValue);
                if (iIntValue == iC40) {
                    c10sm = new C10SM(DiffType.Deleted, null);
                } else {
                    c10sm = new C10SM(DiffType.UnChanged, c10sj);
                }
                arrayList.add(c10sm);
            }
            LJLLLL(arrayList);
            ArrayList arrayList2 = new ArrayList();
            int i2 = 0;
            for (Object obj : c373950Eec.a) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                } else {
                    if (i2 != iC40) {
                    }
                    i2 = i3;
                }
                arrayList2.add(obj);
                i2 = i3;
            }
            ProfileTabViewModel profileTabViewModel2 = this.j;
            if (profileTabViewModel2 != null) {
                profileTabViewModel2.b = new C373950Eec(arrayList2);
            }
        }
        ProfileTabManager profileTabManagerLJIILJJIL = LJJIZ().LJIILJJIL();
        if (profileTabManagerLJIILJJIL != null) {
            profileTabManagerLJIILJJIL.LJJII(i);
        }
        ConcurrentHashMap<String, Set<Integer>> concurrentHashMap = ProfileTabDismissManager.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId != null) {
            Set<Integer> set = ProfileTabDismissManager.LIZ.get(curUserId);
            if (set != null) {
                set.remove(Integer.valueOf(i));
            }
            String[] stringArray = ProfileTabDismissManager.LJFF().getStringArray(ProfileTabDismissManager.LJI(curUserId), new String[0]);
            if (stringArray == null) {
                stringArray = new String[0];
            }
            Set mutableSet = ArraysKt___ArraysKt.toMutableSet(stringArray);
            mutableSet.add(String.valueOf(i));
            ProfileTabDismissManager.LJFF().storeStringArray(ProfileTabDismissManager.LJI(curUserId), (String[]) mutableSet.toArray(new String[0]));
        }
        PagerAdapter pagerAdapter = this.y;
        if (pagerAdapter != null) {
            pagerAdapter.notifyDataSetChanged();
        }
        LJLIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL(int r10) {
        /*
            r9 = this;
            androidx.fragment.app.FragmentActivity r6 = r9.LJJIJIIJI()
            if (r6 == 0) goto L44
            com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel r0 = r9.j
            r2 = 2
            if (r0 == 0) goto L44
            int r3 = r0.cl1(r2)
            if (r3 < 0) goto L44
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.f
            r8 = 0
            if (r0 == 0) goto L29
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isBlock
            if (r0 != 0) goto L28
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isBlocked()
            if (r0 == 0) goto L29
        L28:
            r10 = 0
        L29:
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.f
            boolean r0 = X.C10W6.LJIJJ(r0)
            r5 = 2131841217(0x7f1150c1, float:1.9315736E38)
            java.lang.String r4 = "getString(...)"
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel r1 = r9.j
            if (r1 == 0) goto L44
            java.lang.String r0 = r6.getString(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r1.ll1(r2, r0)
        L44:
            return
        L45:
            java.util.Locale r7 = java.util.Locale.getDefault()
            r0 = 2131841179(0x7f11509b, float:1.9315659E38)
            java.lang.String r2 = r6.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            r4 = 1
            java.lang.Object[] r1 = new java.lang.Object[r4]
            if (r10 >= 0) goto L94
            r0 = 0
        L59:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r8] = r0
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String r2 = java.lang.String.format(r7, r2, r0)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            boolean r0 = r9.LJJLJ(r3, r2)
            if (r0 == 0) goto L8c
            if (r10 < 0) goto L8c
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.f
            if (r0 == 0) goto L8c
            boolean r0 = r0.isShowFavoriteList()
            if (r0 != r4) goto L8c
        L7e:
            boolean r0 = r9.LJJJLIIL()
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel r0 = r9.j
            if (r0 == 0) goto L44
            r0.kl1(r3, r2)
            return
        L8c:
            java.lang.String r2 = r6.getString(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            goto L7e
        L94:
            r0 = r10
            goto L59
        L96:
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.f
            if (r0 == 0) goto La1
            boolean r0 = r0.isShowFavoriteList()
            if (r0 != 0) goto La1
            r8 = 1
        La1:
            com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel r1 = r9.j
            if (r1 == 0) goto L44
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel.il1(r1, r3, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.LJL(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLF(final C10SN c10sn) {
        boolean z;
        float screenWidth;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return;
        }
        PostTabFragmentViewModel.Companion companion = PostTabFragmentViewModel.Companion;
        Fragment fragmentLJLJI = LJLJI();
        companion.getClass();
        PostTabFragmentViewModel postTabFragmentViewModelLIZ = PostTabFragmentViewModel.Companion.LIZ(fragmentLJLJI);
        if (C19512111Fk.LIZIZ.getPostCacheSerialType() == PostSerialType.STAGGER_LAYOUT) {
            z = true;
        } else {
            z = false;
        }
        C2339408zN c2339408zN = new C2339408zN(fragmentActivityLJJIJIIJI);
        c2339408zN.LIZIZ.add(new C2339508zO(fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f1170c3), null, z, new ALambdaS249S0300000_26(this, postTabFragmentViewModelLIZ, fragmentActivityLJJIJIIJI, 15), fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f1170c2), null));
        final C08KB c08kbLIZ = c2339408zN.LIZ();
        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLJJIJIIJI);
        builder.setUseDefaultView(false);
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, R.color.__res_0x7f06012a));
        builder.setAutoDismissDelayMillis(0L);
        builder.setNeedShadow(true);
        builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000");
        builder.LJJIIJZLJL = true;
        builder.setView(c08kbLIZ);
        builder.LJJIJLIJ = true;
        builder.LIZIZ = true;
        builder.LJJIZ = true;
        builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.08uP
            @Override // X.InterfaceC1036180cxh
            public final void bubbleShow() {
                this.LIZ.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_video_switch_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout", "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout", "mobSerialSwitchShow", "()V", "0");
                final C08KB c08kb = c08kbLIZ;
                TimonTransmit.android_view_View_postDelayed(c08kb, new Runnable() { // from class: X.08uO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c08kb, 0);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.zpm)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.sendAccessibilityEvent(128);
                        }
                    }
                }, 500L);
            }
        };
        builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.10SV
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
            public final void bubbleDismiss() {
                c10sn.LJLJJLL();
            }
        });
        builder.LJJIII = 2.0f;
        DuxPopover duxPopoverBuild = builder.build();
        this.i = duxPopoverBuild;
        if (duxPopoverBuild != null) {
            Intrinsics.checkNotNull(c10sn, "null cannot be cast to non-null type android.view.View");
            View view = (View) c10sn;
            Rect rect = new Rect();
            duxPopoverBuild.LJII(view, 80, true, rect);
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - DuxPopoverLayout.C;
            int i = rect.left;
            if (i < iRoundToInt) {
                screenWidth = iRoundToInt - i;
            } else {
                screenWidth = 0.0f;
            }
            if (rect.right > UIUtils.getScreenWidth(fragmentActivityLJJIJIIJI) - iRoundToInt) {
                screenWidth = (UIUtils.getScreenWidth(fragmentActivityLJJIJIIJI) - iRoundToInt) - rect.right;
            }
            duxPopoverBuild.show(view, 80, true, 0.0f - screenWidth, (int) screenWidth, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public final void LLI(DmtTabLayout.Tab tab) {
        User curUser = this.f;
        if (LJJJLIIL()) {
            curUser = AccountProxyService.userService().getCurUser();
        }
        if (tab != null && curUser != null) {
            if (tab.LIZ() && curUser.getAwemeCount() > 0) {
                if (LJJJLIIL()) {
                    if (C19512111Fk.LIZIZ.getPostCacheSerialType().isStaggerLayoutSupported() && !JxPostTabLayoutStyleExp.LIZ()) {
                        ProfileTabViewModel profileTabViewModel = this.j;
                        if (profileTabViewModel != null) {
                            profileTabViewModel.nl1(tab.getPosition(), true);
                            return;
                        }
                        return;
                    }
                    ProfileTabViewModel profileTabViewModel2 = this.j;
                    if (profileTabViewModel2 == null) {
                        return;
                    }
                    profileTabViewModel2.nl1(tab.getPosition(), false);
                    return;
                }
                if (ProfileHotFilterExperiment.LIZ() && C10RQ.LIZ(curUser, false)) {
                    ProfileTabViewModel profileTabViewModel3 = this.j;
                    if (profileTabViewModel3 == null) {
                        return;
                    }
                    profileTabViewModel3.nl1(tab.getPosition(), false);
                    return;
                }
                ProfileTabViewModel profileTabViewModel4 = this.j;
                if (profileTabViewModel4 != null) {
                    profileTabViewModel4.nl1(tab.getPosition(), true);
                }
                ProfileTabViewModel profileTabViewModel5 = this.j;
                if (profileTabViewModel5 == null) {
                    return;
                }
                profileTabViewModel5.jl1("当前作品按最新发布排序");
                return;
            }
            ProfileTabViewModel profileTabViewModel6 = this.j;
            if (profileTabViewModel6 != null) {
                profileTabViewModel6.nl1(tab.getPosition(), false);
            }
            ProfileTabViewModel profileTabViewModel7 = this.j;
            if (profileTabViewModel7 == null) {
                return;
            }
            profileTabViewModel7.jl1("");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZ(int r15) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.LJJZ(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLL(java.util.List<X.C10SM> r13) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.LJLLLL(java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LL(final X.C10SN r18) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.LL(X.10SN):void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Set<Integer> set;
        List<Integer> list;
        boolean z;
        Object obj2;
        Boolean boolValueOf;
        Object obj3;
        Boolean boolValueOf2;
        int iCl1;
        DmtTabLayout dmtTabLayout;
        DmtTabLayout dmtTabLayout2;
        DmtTabLayout.Tab tabAt;
        View customView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z2;
        C19282510Pc c19282510Pc;
        C19282510Pc c19282510Pc2;
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = (PandaEventViewModel.PageVisibleChangedEvent) obj;
        Intrinsics.checkNotNullParameter(pageVisibleChangedEvent, "pageVisibleChangedEvent");
        Boolean boolValueOf3 = null;
        if (!pageVisibleChangedEvent.isVisible()) {
            ((ProfilePostTabFilterGuideBubbleManager) LJJIZ().q.LJII.getValue()).LIZ();
            DuxPopover duxPopover = this.h;
            if (duxPopover != null) {
                Intrinsics.checkNotNull(duxPopover);
                if (duxPopover.isShowing()) {
                    DuxPopover duxPopover2 = this.h;
                    Intrinsics.checkNotNull(duxPopover2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                }
            }
            DuxPopover duxPopover3 = this.i;
            if (duxPopover3 != null && duxPopover3.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover3);
            }
        } else {
            LLFZ();
            if (LJJJLL() && LJJJLIIL()) {
                LJLLILLLL();
            }
            if (LJJJLIIL()) {
                ConcurrentHashMap<String, Set<Integer>> concurrentHashMap = ProfileTabDismissManager.LIZ;
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (curUserId != null && (set = ProfileTabDismissManager.LIZ.get(curUserId)) != null) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        final int iIntValue = ((Number) it.next()).intValue();
                        ProfileTabManager profileTabManagerLJIILJJIL = LJJIZ().LJIILJJIL();
                        if (profileTabManagerLJIILJJIL != null && (list = profileTabManagerLJIILJJIL.LJIILLIIL) != null) {
                            if (!((ArrayList) list).contains(Integer.valueOf(iIntValue))) {
                                break;
                            }
                            LJZI(0);
                            ConcurrentHashMap<String, Set<Integer>> concurrentHashMap2 = ProfileTabDismissManager.LIZ;
                            if (((ProfileTabDismissAnimationConfigSettings.DismissAnimationConfig) ProfileTabDismissAnimationConfigSettings.LIZIZ.getValue()).isAnimEnable()) {
                                DmtTabLayout dmtTabLayout3 = this.e;
                                if (dmtTabLayout3 != null) {
                                    TimonTransmit.android_view_View_postDelayed(dmtTabLayout3, new Runnable() { // from class: X.10TP
                                        public CallbackRunnable _d_p;

                                        /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
                                        @Override // java.lang.Runnable
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                            To view partially-correct add '--show-bad-code' argument
                                        */
                                        public final void run() {
                                            /*
                                                Method dump skipped, instructions count: 291
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.C10TP.run():void");
                                        }
                                    }, ((ProfileTabDismissAnimationConfigSettings.DismissAnimationConfig) r1.getValue()).getBackDelayTime());
                                }
                            } else {
                                LJJLJLI(iIntValue);
                            }
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PandaTabLayout#onChanged  visible=");
        sb.append(pageVisibleChangedEvent.isVisible());
        sb.append("  event=");
        sb.append(pageVisibleChangedEvent.pageChangeBySwipOrPage);
        C415230G9u.LIZ(StringBuilderCache.release(sb));
        if (pageVisibleChangedEvent.isVisible() && pageVisibleChangedEvent.pageChangeBySwipOrPage == 0) {
            if (!LJJJLIIL()) {
                C415230G9u.LIZ("不是主态，一级收藏tab红点展示失败");
                return;
            }
            if (!C098S.LIZIZ(Boolean.valueOf(LJJIZ().LJJI()))) {
                C415230G9u.LIZ("尝试展示一级收藏tab红点，不是右下角的“我”，判定失败");
                return;
            }
            C10P8 c10p8 = this.r;
            c10p8.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("数据为空=");
            if (c10p8.LIZ == null) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            sb2.append(" 数据判断是否能展示=");
            C853780XUn c853780XUn = c10p8.LIZ;
            if (c853780XUn != null) {
                obj2 = c853780XUn.LJFF;
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof C19282510Pc) && (c19282510Pc2 = (C19282510Pc) obj2) != null) {
                boolValueOf = Boolean.valueOf(c19282510Pc2.LIZIZ);
            } else {
                boolValueOf = null;
            }
            sb2.append(boolValueOf);
            sb2.append(" }");
            C415230G9u.LIZ(StringBuilderCache.release(sb2));
            C853780XUn c853780XUn2 = c10p8.LIZ;
            if (c853780XUn2 != null) {
                obj3 = c853780XUn2.LJFF;
            } else {
                obj3 = null;
            }
            if ((obj3 instanceof C19282510Pc) && (c19282510Pc = (C19282510Pc) obj3) != null) {
                boolValueOf2 = Boolean.valueOf(c19282510Pc.LIZIZ);
            } else {
                boolValueOf2 = null;
            }
            if (C098S.LIZIZ(boolValueOf2) && C19282710Pe.LIZIZ(c10p8.LIZ)) {
                DuxBadgeView duxBadgeViewLJLIL = LJLIL();
                if (duxBadgeViewLJLIL != null) {
                    if (duxBadgeViewLJLIL.getVisibility() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolValueOf3 = Boolean.valueOf(z2);
                }
                if (C098S.LIZIZ(boolValueOf3)) {
                    C415230G9u.LIZ("尝试展示一级收藏tab红点，已经在展示了，展示失败");
                    return;
                }
                C415230G9u.LIZ("开始尝试展示一级收藏tab红点");
                ProfileTabViewModel profileTabViewModel = this.j;
                if (profileTabViewModel == null || (iCl1 = profileTabViewModel.cl1(16)) < 0 || (dmtTabLayout = this.e) == null || iCl1 >= dmtTabLayout.getTabCount() || (dmtTabLayout2 = this.e) == null || (tabAt = dmtTabLayout2.getTabAt(iCl1)) == null || (customView = tabAt.getCustomView()) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, android.R.id.text1)) == null) {
                    return;
                }
                OneShotPreDrawListener.Companion.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS312S0300000_38(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 10));
                return;
            }
            C415230G9u.LIZ("尝试展示一级收藏tab红点，【频控 or 数据为空】导致失败");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIFFJFJJ(com.ss.android.ugc.aweme.profile.model.User r19) {
        /*
            Method dump skipped, instructions count: 1208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.LLIFFJFJJ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLJ(int r6, java.lang.String r7) {
        /*
            r5 = this;
            int r1 = r5.LJLJL()
            r0 = 2
            r3 = 1
            if (r1 > r0) goto L9
            return r3
        L9:
            int r2 = r5.LJLJL()
            r1 = 4
            r0 = 0
            if (r2 < r1) goto L12
            return r0
        L12:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ProfileTabNumberUIOptExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r3) goto L77
            if (r6 < 0) goto L77
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r5.e
            r2 = 0
            if (r0 == 0) goto L7d
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab r0 = r0.getTabAt(r6)
            if (r0 == 0) goto L7d
            android.view.View r1 = r0.getCustomView()
            if (r1 == 0) goto L7d
            r0 = 16908308(0x1020014, float:2.3877285E-38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L7e
            float r0 = r1.getTextSize()
        L47:
            r4.setTextSize(r0)
            if (r1 == 0) goto L50
            android.graphics.Typeface r2 = r1.getTypeface()
        L50:
            r4.setTypeface(r2)
            float r2 = r4.measureText(r7)
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r5.e
            if (r0 == 0) goto L7b
            int r1 = r0.getWidth()
        L5f:
            int r0 = r5.LJLJL()
            int r1 = r1 / r0
            boolean r0 = com.ss.android.ugc.aweme.experiment.ProfileTabSpaceUIOptExp.LIZ()
            if (r0 == 0) goto L78
            r0 = 1094713344(0x41400000, float:12.0)
        L6c:
            int r0 = com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils.LJIIL(r0)
            int r1 = r1 - r0
            float r0 = (float) r1
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L77
            r3 = 0
        L77:
            return r3
        L78:
            r0 = 1103101952(0x41c00000, float:24.0)
            goto L6c
        L7b:
            r1 = 0
            goto L5f
        L7d:
            r1 = r2
        L7e:
            r0 = 0
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.LJJLJ(int, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZZIII(int r6, com.ss.android.ugc.aweme.profile.model.User r7) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            boolean r0 = r5.LJJJLIIL()
            if (r0 == 0) goto L7
            return
        L7:
            if (r7 == 0) goto La3
            com.ss.android.ugc.aweme.profile.model.EntShowProfile r0 = r7.entShowProfile
            if (r0 == 0) goto La3
            if (r6 >= 0) goto L13
            int r6 = r0.showCount
            if (r6 < 0) goto La3
        L13:
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.f
            if (r0 == 0) goto L2a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isBlock
            if (r0 != 0) goto L29
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isBlocked()
            if (r0 == 0) goto L2a
        L29:
            r6 = 0
        L2a:
            com.ss.android.ugc.aweme.profile.model.User r1 = r5.f
            r3 = 39
            r4 = 0
            if (r1 == 0) goto L6e
            com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r1.getProfileTabInfoStruct()
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r1.getProfileTabInfoStruct()
            java.util.List r0 = r0.getProfileTabList()
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r1.getProfileTabInfoStruct()
            java.util.List r0 = r0.getProfileTabList()
            java.util.Iterator r2 = r0.iterator()
        L4d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r1 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r1
            int r0 = r1.getId()
            if (r0 != r3) goto L4d
            java.lang.String r0 = r1.getName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4d
            java.lang.String r4 = r1.getName()
            goto L4d
        L6e:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L7f
            android.content.res.Resources r1 = X.C817760Vvn.LJ()
            r0 = 2131867667(0x7f11b813, float:1.9369383E38)
            java.lang.String r4 = r1.getString(r0)
        L7f:
            if (r6 == 0) goto La0
            java.lang.String r2 = java.lang.String.valueOf(r6)
        L85:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r0 = 32
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel r0 = r5.j
            if (r0 == 0) goto La3
            r0.ll1(r3, r1)
            return
        La0:
            java.lang.String r2 = ""
            goto L85
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.LJJZZIII(int, com.ss.android.ugc.aweme.profile.model.User):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLLLL(com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.Tab r6, X.C10SJ r7) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout.LJLLLLLL(com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab, X.10SJ):void");
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        PandaBaseRoot pandaBaseRoot;
        C19347610fv c19347610fv;
        MutableLiveData<Boolean> mutableLiveData;
        C10UV c10uvLJJZ;
        ProfileTabViewModel profileTabViewModel;
        Job jobEl1;
        C373950Eec c373950Eec;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null) {
            EventCenter.registerJsEventSubscriber("profile_js_change_tab_name_event", this.f11820m);
            Job jobFl1 = null;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return null;
            }
            this.e = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wn6);
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ztx);
            if (ProfileTabSpaceUIOptExp.LIZ()) {
                DmtTabLayout dmtTabLayout = this.e;
                if (dmtTabLayout != null) {
                    dmtTabLayout.setTabPaddingStart(PandaViewUtils.LJIIL(6.0f));
                }
                DmtTabLayout dmtTabLayout2 = this.e;
                if (dmtTabLayout2 != null) {
                    dmtTabLayout2.setTabPaddingEnd(PandaViewUtils.LJIIL(6.0f));
                }
            }
            DmtTabLayout dmtTabLayout3 = this.e;
            if (dmtTabLayout3 != null) {
                dmtTabLayout3.setVisibility(0);
            }
            DmtTabLayout dmtTabLayout4 = this.e;
            if (dmtTabLayout4 != null) {
                Intrinsics.checkNotNull(dmtTabLayout4);
                int i = PandaViewUtils.LJII;
                dmtTabLayout4.LJIJJ(i, i);
                DmtTabLayout dmtTabLayout5 = this.e;
                Intrinsics.checkNotNull(dmtTabLayout5);
                dmtTabLayout5.setTabMode(0);
                DmtTabLayout dmtTabLayout6 = this.e;
                Intrinsics.checkNotNull(dmtTabLayout6);
                dmtTabLayout6.setAutoFillWhenScrollable(true);
                DmtTabLayout dmtTabLayout7 = this.e;
                Intrinsics.checkNotNull(dmtTabLayout7);
                dmtTabLayout7.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.Primary2));
                DmtTabLayout dmtTabLayout8 = this.e;
                Intrinsics.checkNotNull(dmtTabLayout8);
                dmtTabLayout8.setSelectedTabIndicatorHeight(PandaViewUtils.LJIIL(2.0f));
                if (LJJJLIIL()) {
                    DmtTabLayout dmtTabLayout9 = this.e;
                    Intrinsics.checkNotNull(dmtTabLayout9);
                    dmtTabLayout9.LJIIJ(5);
                    DmtTabLayout dmtTabLayout10 = this.e;
                    Intrinsics.checkNotNull(dmtTabLayout10);
                    dmtTabLayout10.f7588J = true;
                    DmtTabLayout dmtTabLayout11 = this.e;
                    Intrinsics.checkNotNull(dmtTabLayout11);
                    dmtTabLayout11.setCustomViewInflate(new C10SX() { // from class: X.10SO
                        @Override // X.C10SX
                        public final View LIZ(int i2) {
                            View viewLJII = PandaViewUtils.LJII(this.LIZ.LJJIJIIJI(), i2, this.LIZ.LJJJLIIL());
                            if (viewLJII instanceof ProfileTabView) {
                                ((ProfileTabView) viewLJII).setMyProfile(this.LIZ.LJJJLIIL());
                            }
                            Intrinsics.checkNotNull(viewLJII);
                            return viewLJII;
                        }
                    });
                } else if (ProfileUserActivityViewPreloadExp.LIZ() || ProfileSlideUserViewPreloadExp.LIZ()) {
                    DmtTabLayout dmtTabLayout12 = this.e;
                    Intrinsics.checkNotNull(dmtTabLayout12);
                    dmtTabLayout12.setCustomViewInflate(new C10SX() { // from class: X.10SO
                        @Override // X.C10SX
                        public final View LIZ(int i2) {
                            View viewLJII = PandaViewUtils.LJII(this.LIZ.LJJIJIIJI(), i2, this.LIZ.LJJJLIIL());
                            if (viewLJII instanceof ProfileTabView) {
                                ((ProfileTabView) viewLJII).setMyProfile(this.LIZ.LJJJLIIL());
                            }
                            Intrinsics.checkNotNull(viewLJII);
                            return viewLJII;
                        }
                    });
                }
            }
            BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
            if (basePandaFragmentLJJJIL != null) {
                if (basePandaFragmentLJJJIL.isAdded()) {
                    C554760LiZ c554760LiZ = (C554760LiZ) new ViewModelProvider(basePandaFragmentLJJJIL).get(C554760LiZ.class);
                    c554760LiZ.b.observe(basePandaFragmentLJJJIL, new C2308708uQ(new ALambdaS922S0100000_38(this, 703)));
                    c554760LiZ.a.observe(basePandaFragmentLJJJIL, new C2308708uQ(new ALambdaS922S0100000_38(this, 704)));
                }
                DmtTabLayout dmtTabLayout13 = this.e;
                if (dmtTabLayout13 != null) {
                    dmtTabLayout13.setSplitWidthEvenly(true);
                }
                BasePandaFragment basePandaFragmentLJJJIL2 = LJJJIL();
                if (basePandaFragmentLJJJIL2 != null) {
                    profileTabViewModel = (ProfileTabViewModel) ViewModelProviders.of(basePandaFragmentLJJJIL2).get(ProfileTabViewModel.class);
                } else {
                    profileTabViewModel = null;
                }
                this.j = profileTabViewModel;
                if (profileTabViewModel != null && (c373950Eec = profileTabViewModel.b) != null) {
                    LJLLLL(ProfileTabViewModel.bl1(null, c373950Eec));
                }
                ProfileTabViewModel profileTabViewModel2 = this.j;
                if (profileTabViewModel2 != null) {
                    jobEl1 = profileTabViewModel2.el1(new PandaTabLayout$initView$2$5(this, null));
                } else {
                    jobEl1 = null;
                }
                this.n = jobEl1;
                ProfileTabViewModel profileTabViewModel3 = this.j;
                if (profileTabViewModel3 != null) {
                    jobFl1 = ProfileTabViewModel.fl1(profileTabViewModel3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout$initView$2$6
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return Integer.valueOf(((C10SJ) obj).LIZ);
                        }
                    }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.panda.PandaTabLayout$initView$2$7
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return Boolean.valueOf(((C10SJ) obj).LJ);
                        }
                    }, new PandaTabLayout$initView$2$8(this, null));
                }
                this.o = jobFl1;
            }
            if (!LJJJLIIL()) {
                PandaViewUtils.LJIIIZ(this.e);
                PandaViewUtils.LJIIIZ(this.g);
            }
            LJJLIIJ(this);
            LJJLIIIJILLIZJL(this);
            LJJLIIIJJI(new AObjectS164S0100000_26(this, 101));
            if (LJJJLIIL()) {
                pandaBaseRoot = (PandaBaseRoot) LJJIJ(PandaMyRoot.class);
            } else {
                pandaBaseRoot = (PandaBaseRoot) LJJIJ(C10VI.class);
            }
            if (pandaBaseRoot != null && (c10uvLJJZ = pandaBaseRoot.LJJZ()) != null) {
                c10uvLJJZ.QE(this.e);
            }
            BasePandaFragment basePandaFragmentLJJJIL3 = LJJJIL();
            if (basePandaFragmentLJJJIL3 != null && basePandaFragmentLJJJIL3.isAdded() && !basePandaFragmentLJJJIL3.isDetached() && (c19347610fv = (C19347610fv) ViewModelProviders.of(basePandaFragmentLJJJIL3).get(C19347610fv.class)) != null && (mutableLiveData = c19347610fv.c) != null) {
                mutableLiveData.observe(basePandaFragmentLJJJIL3, new C2308708uQ(new ALambdaS922S0100000_38(this, 705)));
            }
            BasePandaFragment basePandaFragmentLJJJIL4 = LJJJIL();
            if (basePandaFragmentLJJJIL4 != null) {
                ((C2201871Azm) ViewModelProviders.of(basePandaFragmentLJJJIL4).get(C2201871Azm.class)).a.observe(basePandaFragmentLJJJIL4, new C2308708uQ(new ALambdaS904S0100000_20(basePandaFragmentLJJJIL4, 272)));
            }
            return this.e;
        }
        "rootView must not null".toString();
        throw new IllegalArgumentException("rootView must not null");
    }
}
