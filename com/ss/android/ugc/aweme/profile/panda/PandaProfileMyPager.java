package com.ss.android.ugc.aweme.profile.panda;

import X.AbstractC19287710Rc;
import X.C03CY;
import X.C08RA;
import X.C098S;
import X.C0W0G;
import X.C0W2J;
import X.C1062803yx;
import X.C10HR;
import X.C10M3;
import X.C10O3;
import X.C10OK;
import X.C10PI;
import X.C10RI;
import X.C10S2;
import X.C10S3;
import X.C10S4;
import X.C10S8;
import X.C10S9;
import X.C10T0;
import X.C10T1;
import X.C10TV;
import X.C10UV;
import X.C10W6;
import X.C1281520jLP;
import X.C14HE;
import X.C16EO;
import X.C192373107s;
import X.C192374107t;
import X.C19269610Kd;
import X.C19274310Ly;
import X.C19274410Lz;
import X.C19279610Nz;
import X.C19287110Qw;
import X.C19289410Rt;
import X.C19292310Sw;
import X.C19295010Tx;
import X.C19295410Ub;
import X.C19297110Us;
import X.C19305310Xw;
import X.C1D09;
import X.C207300kG;
import X.C2082307z0;
import X.C2209211BRs;
import X.C221500mY;
import X.C2387021IPp;
import X.C2387041IPr;
import X.C818910Vxe;
import X.C895903Vi;
import X.C920003bv;
import X.C931260aET;
import X.InterfaceC1214170ham;
import X.InterfaceC1323950kRq;
import X.InterfaceC19280110Oe;
import X.InterfaceC19289810Rx;
import Y.ACallableS5S0101100_38;
import Y.AObjectS175S0100000_38;
import Y.AObserverS268S0100000_38;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.nestscroll.NestedScrollOperationPanel;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ChildNestScrollLayout;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.utils.ProfileCollectGuideHelper;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollOptExp;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.tab.entertainment.EntertainmentTabKevaUtil;
import com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment;
import com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseTabFragment;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabSettings;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PandaProfileMyPager extends C10TV implements ViewPager.OnPageChangeListener, InterfaceC1214170ham, DmtTabLayout.OnTabSelectedListener, ByteXGenericLifecycleObserver {
    public boolean A;
    public float B;
    public int D;
    public int E;
    public boolean G;
    public int H;
    public Aweme h;
    public C1062803yx i;
    public int j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11815m;
    public boolean o;
    public boolean r;
    public boolean s;
    public boolean u;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public final String d = "PandaProfileMyPager";
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 557));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 559));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 556));
    public boolean n = true;
    public final C10S3 p = new C10S3();
    public long q = -1;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11816t = true;
    public boolean v = true;
    public int C = -1;
    public final C19289410Rt F = new C10O3() { // from class: X.10Rt
        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final void LIZJ(AbstractC19287710Rc profileListFragment) {
            Intrinsics.checkNotNullParameter(profileListFragment, "profileListFragment");
        }

        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final void LIZLLL() {
        }

        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final boolean LIZIZ() {
            C10TZ c10tzLJJIZ = this.LIZ.LJJIZ();
            if (c10tzLJJIZ != null) {
                return c10tzLJJIZ.LJJI();
            }
            return false;
        }

        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final void LJI(int i) {
            if (i == 0) {
                this.LIZ.u = true;
            }
        }

        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final void LJFF(User user) {
            if (user == null) {
                return;
            }
            user.setAwemeCount(0);
            PandaTabLayout pandaTabLayoutLJLL = this.LIZ.LJLL();
            if (pandaTabLayoutLJLL != null) {
                pandaTabLayoutLJLL.LLFZ();
            }
        }

        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final void LIZ(User user, List list) {
            long diggCount;
            if (list != null && !list.isEmpty() && user != null && list.size() < user.getTotalFavoritedCorrectionThreshold()) {
                Iterator it = list.iterator();
                long j = 0;
                while (it.hasNext()) {
                    AwemeStatistics statistics = ((Aweme) it.next()).getStatistics();
                    if (statistics != null) {
                        diggCount = statistics.getDiggCount();
                    } else {
                        diggCount = 0;
                    }
                    j += diggCount;
                }
                C10TZ c10tzLJJIZ = this.LIZ.LJJIZ();
                if (c10tzLJJIZ != null) {
                    c10tzLJJIZ.LJJIJIL(j);
                }
            }
        }

        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final void LJII(int i, boolean z) throws Resources.NotFoundException {
            if (z) {
                if (i == 10) {
                    this.LIZ.LJLLJ(true);
                    return;
                }
                PandaProfileMyPager pandaProfileMyPager = this.LIZ;
                if (pandaProfileMyPager.LJLLI() == null) {
                    return;
                }
                int iLJIIJJI = pandaProfileMyPager.LJLJJLL().LJIIJJI(i);
                DmtTabLayout dmtTabLayoutLJLLI = pandaProfileMyPager.LJLLI();
                Intrinsics.checkNotNull(dmtTabLayoutLJLLI);
                DmtTabLayout.Tab tabAt = dmtTabLayoutLJLLI.getTabAt(iLJIIJJI);
                if (tabAt == null) {
                    return;
                }
                this.LIZ.LIZ(tabAt);
                return;
            }
            C10TZ c10tzLJJIZ = this.LIZ.LJJIZ();
            c10tzLJJIZ.getClass();
            PandaTabLayout pandaTabLayout = (PandaTabLayout) c10tzLJJIZ.LIZLLL(PandaTabLayout.class);
            if (pandaTabLayout == null) {
                return;
            }
            pandaTabLayout.LJZI(i);
        }

        @Override // X.C10O3, X.InterfaceC19288210Rh
        public final void LJ(int i, int i2, boolean z) {
            if (!this.LIZ.isViewValid()) {
                return;
            }
            int iLJLI = this.LIZ.LJLI(i);
            int i3 = this.LIZ.LJLJJLL().LJ;
            if (i == 0) {
                if (i2 == 4) {
                    this.LIZ.f11816t = z;
                    return;
                }
                PandaProfileMyPager pandaProfileMyPager = this.LIZ;
                pandaProfileMyPager.u = z;
                ProfileViewModel profileViewModelLJIILL = pandaProfileMyPager.LJJIZ().LJIILL();
                if (profileViewModelLJIILL != null) {
                    profileViewModelLJIILL.jl1(z);
                }
                if (i3 != iLJLI) {
                    return;
                }
                this.LIZ.LJLIIL().setCanScrollUp(!z);
                return;
            }
            if (i == 2) {
                if (i3 != iLJLI) {
                    return;
                }
                this.LIZ.LJLIIL().setCanScrollUp(!z);
            } else {
                if (i != 10 || i3 != iLJLI) {
                    return;
                }
                this.LIZ.LJLIIL().setCanScrollUp(!z);
            }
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

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Subscribe
    public final void onPrivacySettingChange(C10S9 c10s9) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws Resources.NotFoundException {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
            return;
        }
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabReselected(DmtTabLayout.Tab tab) {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.i;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LJZ();
        LJLLLLLL();
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        LJJIL().LJIJJLI.LIZIZ();
    }

    public final int LJL() {
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        c14he.getClass();
        return C14HE.LJ(fragmentActivityLJJIJIIJI);
    }

    public final C10OK LJLIIIL() {
        return (C10OK) this.g.getValue();
    }

    public final C10UV LJLIIL() {
        return (C10UV) this.e.getValue();
    }

    public final ProfileTabManager LJLJJLL() {
        return (ProfileTabManager) this.f.getValue();
    }

    public final PandaTabLayout LJLL() {
        return (PandaTabLayout) LJJIJ(PandaTabLayout.class);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJJIL().LJIJJLI.LIZIZ();
    }

    public final User LJLIL() {
        User user = C10HR.LIZ;
        User user2 = C10HR.LIZ;
        if (user2 == null) {
            User curUser = AccountProxyService.userService().getCurUser();
            Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
            return curUser;
        }
        return user2;
    }

    public final DmtTabLayout LJLLI() {
        if (LJJIZ() == null) {
            return null;
        }
        return LJJIZ().LJIJ();
    }

    public final int LJLLILLLL() {
        int top;
        C2387041IPr c2387041IPr;
        NestedScrollOperationPanel nestedScrollPanel;
        ChildNestScrollLayout childNestScrollLayout;
        int top2 = 0;
        if (ProfileNestedScrollOptExp.LIZ()) {
            Object objLJLIIL = LJLIIL();
            if ((objLJLIIL instanceof C2387021IPp) && (c2387041IPr = (C2387041IPr) objLJLIIL) != null && (nestedScrollPanel = c2387041IPr.getNestedScrollPanel()) != null && (childNestScrollLayout = nestedScrollPanel.LIZJ) != null) {
                top = childNestScrollLayout.getTop();
            } else {
                top = 0;
            }
            C1062803yx c1062803yx = this.i;
            if (c1062803yx != null) {
                top2 = c1062803yx.getTop();
            }
            return top2 + top;
        }
        C1062803yx c1062803yx2 = this.i;
        if (c1062803yx2 == null) {
            return 0;
        }
        return c1062803yx2.getTop();
    }

    public final void LJLLLLLL() {
        DmtTabLayout dmtTabLayoutLJLLI;
        int selectedTabPosition;
        Fragment item;
        if (LJLLI() != null && (dmtTabLayoutLJLLI = LJLLI()) != null && (selectedTabPosition = dmtTabLayoutLJLLI.getSelectedTabPosition()) >= 0) {
            C10OK c10okLJLIIIL = LJLIIIL();
            if (c10okLJLIIIL != null) {
                item = c10okLJLIIIL.getItem(selectedTabPosition);
            } else {
                item = null;
            }
            if (item instanceof EnterpriseTabFragment) {
                ((EnterpriseTabFragment) item).IV();
            }
        }
    }

    public final void LJZ() {
        if (this.q > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.q;
            if (jCurrentTimeMillis > 0) {
                Task.call(new ACallableS5S0101100_38(jCurrentTimeMillis, this, LJLJJLL().LJ, 1), MobClickHelper.getExecutorService());
            }
            this.q = -1L;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        Iterator it = ((ArrayList) LJLJJLL().LJIILL).iterator();
        while (it.hasNext()) {
            AbstractC19287710Rc abstractC19287710Rc = (AbstractC19287710Rc) it.next();
            if ((abstractC19287710Rc instanceof InterfaceC19280110Oe) && abstractC19287710Rc != null) {
                abstractC19287710Rc.cN();
            }
        }
    }

    public final int XP0() {
        List<Integer> listLJJIIZ;
        int i;
        ProfileTabManager profileTabManagerLJLJJLL = LJLJJLL();
        User userLJLIL = LJLIL();
        if (!((ArrayList) profileTabManagerLJLJJLL.LJIILLIIL).isEmpty()) {
            return ((Number) ((ArrayList) profileTabManagerLJLJJLL.LJIILLIIL).get(profileTabManagerLJLJJLL.LJ)).intValue();
        }
        if (userLJLIL != null && (listLJJIIZ = profileTabManagerLJLJJLL.LJJIIZ(userLJLIL)) != null && !listLJJIIZ.isEmpty() && (i = profileTabManagerLJLJJLL.LJ) >= 0 && i < listLJJIIZ.size()) {
            return listLJJIIZ.get(profileTabManagerLJLJJLL.LJ).intValue();
        }
        return -1;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        String stringExtra;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intent intent;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        String str = "";
        if (fragmentActivityLJJIJIIJI == null || (intent = fragmentActivityLJJIJIIJI.getIntent()) == null || (stringExtra = intent.getStringExtra(ProfileSchemaKey.TARGET_LANDING_TAB.getKeyStr())) == null) {
            stringExtra = "";
        }
        String str2 = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate,landingTab:");
        sb.append(stringExtra);
        PandaLog.LIZLLL(str2, StringBuilderCache.release(sb));
        C10S3 c10s3 = this.p;
        FragmentActivity fragmentActivityLJJIJIIJI2 = LJJIJIIJI();
        BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
        c10s3.getClass();
        if ((fragmentActivityLJJIJIIJI2 instanceof FragmentActivity) && basePandaFragmentLJJJIL != null) {
            C2209211BRs.LIZ(fragmentActivityLJJIJIIJI2).c.LIZIZ(basePandaFragmentLJJJIL, new AObserverS268S0100000_38(c10s3, 6));
        }
        LJLJJLL().LJIIJ = LJJIJLIJ();
        ProfileTabManager profileTabManagerLJLJJLL = LJLJJLL();
        JSONObject jSONObjectLJJIJLIJ = LJJIJLIJ();
        if (jSONObjectLJJIJLIJ != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIJLIJ)) != null) {
            str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        profileTabManagerLJLJJLL.LJIIIZ = str;
        SimpleLocationHelper.Companion.isLocationEnabled();
        ProfileCollectGuideHelper.LIZ.getClass();
        ProfileCollectGuideHelper.LIZJ();
    }

    public final void LJZL() {
        FragmentActivity fragmentActivityLJJIJIIJI;
        int iCl1;
        boolean z;
        String string;
        PandaTabLayout pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
        if (pandaTabLayout != null && (fragmentActivityLJJIJIIJI = pandaTabLayout.LJJIJIIJI()) != null) {
            ProfileTabViewModel profileTabViewModel = pandaTabLayout.j;
            if (profileTabViewModel != null) {
                iCl1 = profileTabViewModel.cl1(2);
            } else {
                iCl1 = -1;
            }
            Integer cache = C818910Vxe.LIZ.LJIILLIIL().getCache();
            boolean z2 = true;
            if (cache != null && cache.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            int favoritingCount = AccountProxyService.userService().getCurUser().getFavoritingCount();
            String string2 = fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f11509a, Integer.valueOf(Math.max(favoritingCount, 0)));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (pandaTabLayout.LJJLJ(iCl1, string2) && SettingsManager.getInstance().getBooleanValue("is_my_profile_tab_count_visible", false)) {
                string = fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f11509a, Integer.valueOf(Math.max(favoritingCount, 0)));
                Intrinsics.checkNotNull(string);
            } else {
                string = fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f1150c1);
                Intrinsics.checkNotNull(string);
            }
            boolean zLJLLI = pandaTabLayout.LJLLI(2);
            if (pandaTabLayout.LJJJLIIL()) {
                if (zLJLLI) {
                    ProfileTabViewModel profileTabViewModel2 = pandaTabLayout.j;
                    if (profileTabViewModel2 != null) {
                        ProfileTabViewModel.il1(profileTabViewModel2, iCl1, string, Boolean.valueOf(!z));
                        return;
                    }
                    return;
                }
                ProfileTabViewModel profileTabViewModel3 = pandaTabLayout.j;
                if (profileTabViewModel3 == null) {
                    return;
                }
                profileTabViewModel3.kl1(iCl1, string);
                return;
            }
            z2 = zLJLLI ? false : false;
            ProfileTabViewModel profileTabViewModel4 = pandaTabLayout.j;
            if (profileTabViewModel4 == null) {
                return;
            }
            ProfileTabViewModel.il1(profileTabViewModel4, iCl1, string, Boolean.valueOf(z2));
        }
    }

    public final void oc1() {
        View view;
        View viewLJJJJZ;
        AbstractC19287710Rc abstractC19287710RcLJIIIZ = LJLJJLL().LJIIIZ();
        View viewLJJI = null;
        if (abstractC19287710RcLJIIIZ != null) {
            viewLJJI = abstractC19287710RcLJIIIZ.LJJI();
        }
        int height = 0;
        if (viewLJJI instanceof RecyclerView) {
            Intrinsics.checkNotNull(abstractC19287710RcLJIIIZ);
            if (abstractC19287710RcLJIIIZ.f == 0 && !this.f11816t && this.u) {
                C10UV c10uvLJLIIL = LJLIIL();
                int height2 = viewLJJI.getHeight();
                C10TV c10tvLJJIJ = LJJIJ(C19295410Ub.class);
                if (c10tvLJJIJ != null && (viewLJJJJZ = c10tvLJJIJ.LJJJJZ()) != null) {
                    height = viewLJJJJZ.getBottom();
                }
                c10uvLJLIIL.setMaxScrollHeight((((height2 + height) + LJL()) - UIUtils.getScreenHeight(LJJIJIIJI())) + ((int) UIUtils.dip2Px(LJJIJIIJI(), 120.0f)) + abstractC19287710RcLJIIIZ.j7());
                return;
            }
            if (((ViewGroup) viewLJJI).getChildCount() == 0) {
                LJLIIL().setMaxScrollHeight(LJLJI(true));
                return;
            } else {
                LJLIIL().setMaxScrollHeight(LJLJI(false));
                return;
            }
        }
        if (!(viewLJJI instanceof InterfaceC1323950kRq)) {
            return;
        }
        if (viewLJJI.getHeight() == 0) {
            if (abstractC19287710RcLJIIIZ != null && (view = abstractC19287710RcLJIIIZ.getView()) != null) {
                height = view.getMeasuredHeight();
            }
        } else {
            height = viewLJJI.getHeight();
        }
        LJLIIL().setMaxScrollHeight(((height + LJLLILLLL()) + LJL()) - UIUtils.getScreenHeight(LJJIJIIJI()));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLL() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager.LJLLL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    @androidx.lifecycle.OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_RESUME)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager.onResume():void");
    }

    public final void LJLLLL() {
        int tabCount;
        List<ProfileTabItem> listEmptyList;
        Boolean boolValueOf;
        ProfileTabItem profileTabItemPrevious;
        String tabComponentType;
        Boolean boolValueOf2;
        String str;
        Boolean boolValueOf3;
        String str2;
        Boolean boolValueOf4;
        boolean z;
        int itemId;
        String strValueOf;
        String tabShowName;
        if (LJLLI() != null) {
            DmtTabLayout dmtTabLayoutLJLLI = LJLLI();
            char c = 0;
            if (dmtTabLayoutLJLLI != null) {
                dmtTabLayoutLJLLI.LJIJJ(0, 0);
            }
            DmtTabLayout dmtTabLayoutLJLLI2 = LJLLI();
            if (dmtTabLayoutLJLLI2 != null) {
                tabCount = dmtTabLayoutLJLLI2.getTabCount();
            } else {
                tabCount = 0;
            }
            ProfileTabInfoStruct profileTabInfoStruct = LJLIL().getProfileTabInfoStruct();
            if (profileTabInfoStruct == null || (listEmptyList = profileTabInfoStruct.getProfileTabList()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String str3 = "";
            int i = 0;
            String str4 = "";
            String str5 = "";
            String str6 = "";
            while (true) {
                boolValueOf = null;
                ProfileTabItem profileTabItem = null;
                boolValueOf4 = null;
                if (i >= tabCount) {
                    break;
                }
                String strLJLJL = LJLJL(i);
                C10OK c10okLJLIIIL = LJLIIIL();
                if (c10okLJLIIIL != null) {
                    itemId = (int) c10okLJLIIIL.getItemId(i);
                } else {
                    itemId = 0;
                }
                Object[] objArr = new Object[1];
                objArr[c] = Integer.valueOf(itemId);
                String str7 = String.format("%05d", Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                if (strLJLJL != null && strLJLJL.length() != 0) {
                    strValueOf = strLJLJL;
                } else {
                    strValueOf = null;
                }
                ListIterator<ProfileTabItem> listIterator = listEmptyList.listIterator(listEmptyList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    ProfileTabItem profileTabItemPrevious2 = listIterator.previous();
                    if (profileTabItemPrevious2.getId() == itemId) {
                        profileTabItem = profileTabItemPrevious2;
                        break;
                    }
                }
                ProfileTabItem profileTabItem2 = profileTabItem;
                if (profileTabItem2 != null && (tabShowName = profileTabItem2.getTabShowName()) != null) {
                    strValueOf = tabShowName;
                } else if (strValueOf == null) {
                    strValueOf = String.valueOf(itemId);
                }
                str4 = str4 + ',' + str7;
                str5 = str5 + ',' + strLJLJL;
                str6 = str6 + ',' + strValueOf;
                i++;
                c = 0;
            }
            String strRemovePrefix = StringsKt__StringsKt.removePrefix(str4, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
            String strRemovePrefix2 = StringsKt__StringsKt.removePrefix(str5, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
            String strRemovePrefix3 = StringsKt__StringsKt.removePrefix(str6, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
            ListIterator<ProfileTabItem> listIterator2 = listEmptyList.listIterator(listEmptyList.size());
            while (true) {
                if (listIterator2.hasPrevious()) {
                    profileTabItemPrevious = listIterator2.previous();
                    if (profileTabItemPrevious.getId() == 29) {
                        break;
                    }
                } else {
                    profileTabItemPrevious = null;
                    break;
                }
            }
            ProfileTabItem profileTabItem3 = profileTabItemPrevious;
            if (profileTabItem3 == null || (tabComponentType = profileTabItem3.getTabComponentType()) == null) {
                tabComponentType = "";
            }
            Integer numLJ = C10RI.LJ(C192373107s.LIZ(LJLIL()));
            C10PI.LIZ.getClass();
            DuxPopover duxPopover = C10PI.LIZIZ;
            if (duxPopover != null) {
                boolValueOf2 = Boolean.valueOf(duxPopover.isShowing());
            } else {
                boolValueOf2 = null;
            }
            boolean zLIZIZ = C098S.LIZIZ(boolValueOf2);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            eventMapBuilderNewBuilder.appendParam("tab_id_list", strRemovePrefix);
            if (!zLIZIZ) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_collection_bubble", str);
            DuxPopover duxPopover2 = C10PI.LIZIZ;
            if (duxPopover2 != null) {
                boolValueOf3 = Boolean.valueOf(duxPopover2.isShowing());
            } else {
                boolValueOf3 = null;
            }
            boolean zLIZIZ2 = C098S.LIZIZ(boolValueOf3);
            PandaTabLayout pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
            if (pandaTabLayout != null) {
                DuxBadgeView duxBadgeViewLJLIL = pandaTabLayout.LJLIL();
                if (duxBadgeViewLJLIL != null) {
                    if (duxBadgeViewLJLIL.getVisibility() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolValueOf4 = Boolean.valueOf(z);
                }
                boolValueOf = Boolean.valueOf(C098S.LIZIZ(boolValueOf4));
            }
            if (zLIZIZ2) {
                str2 = "bubble";
            } else if (!C098S.LIZIZ(boolValueOf)) {
                str2 = "";
            } else {
                str2 = "label";
            }
            eventMapBuilderNewBuilder.appendParam("collection_tab_hint_type", str2);
            eventMapBuilderNewBuilder.appendParam("tab_name_list", strRemovePrefix2);
            eventMapBuilderNewBuilder.appendParam("tab_show_name_list", strRemovePrefix3);
            String uid = LJLIL().getUid();
            if (uid == null) {
                uid = "";
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            String profileRoleId = LJLIL().getProfileRoleId();
            if (profileRoleId == null) {
                profileRoleId = "";
            }
            eventMapBuilderNewBuilder.appendParam("role_id", profileRoleId);
            eventMapBuilderNewBuilder.appendParam("tab_component_type", tabComponentType);
            eventMapBuilderNewBuilder.appendParam("homepage_type", C19287110Qw.LIZIZ(LJLIL()));
            eventMapBuilderNewBuilder.appendParam("is_friends", "0");
            if (numLJ != null && (numLJ.intValue() == 1 || numLJ.intValue() == 0)) {
                eventMapBuilderNewBuilder.appendParam("life_homepage_type", numLJ.intValue());
                String strLJJIJL = C16EO.LJJIJL(LJLIL());
                if (strLJJIJL == null) {
                    strLJJIJL = "";
                }
                if (strLJJIJL.length() != 0 || (strLJJIJL = AccountProxyService.userService().getCurUserId()) != null) {
                    str3 = strLJJIJL;
                }
                eventMapBuilderNewBuilder.appendParam("pro_user_id", str3);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_profile_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager", "com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager", "mobShowProfileTab", "()V", "0");
            if (C10M3.LIZIZ(listEmptyList)) {
                C10M3.LIZLLL(LJLIL(), LJJIL().LJIIIZ, LJJJLIIL());
            }
        }
    }

    public final int LJLI(int i) {
        return LJLJJLL().LJIIJJI(i);
    }

    @Subscribe
    public final void onMyEnterpriseProfileEvent(C10S8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        this.f11815m = true;
    }

    public final String LJLJL(int i) {
        return C19292310Sw.LIZJ(LJLJJLL().LJIILL(i), LJLIL());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void changeTabEvent(C2082307z0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isViewValid()) {
            return;
        }
        LJII(event.LIZ, true);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabUnselected(DmtTabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        AbstractC19287710Rc abstractC19287710RcLJIIIZ = LJLJJLL().LJIIIZ();
        if (abstractC19287710RcLJIIIZ != null) {
            tab.getPosition();
            abstractC19287710RcLJIIIZ.xV();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateWhoCanSeeMyLikeListModeEvent(C0W2J c0w2j) {
        StringsKt__StringsJVMKt.equals$default(LJLJL(LJLJJLL().LJIIJJI(2)), LJLJL(LJLJJLL().LJ), false, 2, null);
        LJZL();
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) throws Resources.NotFoundException {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(user, "user");
        LJLJJLL().LJII = user;
        C1062803yx c1062803yx = this.i;
        if (c1062803yx != null) {
            boolValueOf = Boolean.valueOf(c1062803yx.isInLayout());
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            C1062803yx c1062803yx2 = this.i;
            if (c1062803yx2 != null) {
                TimonTransmit.android_view_View_removeCallbacks(c1062803yx2, new Runnable() { // from class: X.10Rz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        this.a.LJLLL();
                    }
                });
            }
            C1062803yx c1062803yx3 = this.i;
            if (c1062803yx3 != null) {
                TimonTransmit.android_view_View_post(c1062803yx3, new Runnable() { // from class: X.10S0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        this.a.LJLLL();
                    }
                });
                return;
            }
            return;
        }
        LJLLL();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (this.H == 1 && i == 2) {
            LJLJJLL().LJJIIJ("slide");
        }
        AbstractC19287710Rc abstractC19287710RcLJIIIZ = LJLJJLL().LJIIIZ();
        if (abstractC19287710RcLJIIIZ != null) {
            abstractC19287710RcLJIIIZ.wV(this.H, i);
        }
        this.H = i;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateEntertainmentTabStatusEvent(C0W0G c0w0g) {
        ProfileTabViewModel profileTabViewModel;
        PandaTabLayout pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
        if (pandaTabLayout != null) {
            boolean z = !EntertainmentTabKevaUtil.LIZ();
            if ((pandaTabLayout.LJLLI(37) || !pandaTabLayout.LJJJLIIL()) && (profileTabViewModel = pandaTabLayout.j) != null) {
                profileTabViewModel.ml1(profileTabViewModel.cl1(37), z);
            }
        }
    }

    public final void LJJLJLI(int i) {
        int count;
        Integer numValueOf;
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeDefaultShowTab tabPosition:");
        sb.append(i);
        PandaLog.LIZLLL(str, StringBuilderCache.release(sb));
        if (i < 0) {
            i = 0;
        }
        C10OK c10okLJLIIIL = LJLIIIL();
        if (c10okLJLIIIL != null) {
            count = c10okLJLIIIL.getCount();
        } else {
            count = 0;
        }
        int iMin = Math.min(count - 1, i);
        if (iMin < 0) {
            iMin = 0;
        }
        C1062803yx c1062803yx = this.i;
        if (c1062803yx == null || c1062803yx.getCurrentItem() != iMin) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("changeDefaultShowTab to ");
            sb2.append(iMin);
            sb2.append(", current tab is ");
            C1062803yx c1062803yx2 = this.i;
            if (c1062803yx2 != null) {
                numValueOf = Integer.valueOf(c1062803yx2.getCurrentItem());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            C10S4.LIZ(StringBuilderCache.release(sb2));
            C1062803yx c1062803yx3 = this.i;
            if (c1062803yx3 != null) {
                c1062803yx3.setCurrentItem(iMin, false);
            }
        }
        onPageSelected(iMin);
    }

    public final void LJLLJ(boolean z) throws Resources.NotFoundException {
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleLandingToPrivateTab:");
        sb.append(z);
        PandaLog.LIZLLL(str, StringBuilderCache.release(sb));
        if (z) {
            if (LJLLI() != null) {
                int iLJIIJJI = LJLJJLL().LJIIJJI(10);
                DmtTabLayout dmtTabLayoutLJLLI = LJLLI();
                Intrinsics.checkNotNull(dmtTabLayoutLJLLI);
                DmtTabLayout.Tab tabAt = dmtTabLayoutLJLLI.getTabAt(iLJIIJJI);
                if (tabAt != null) {
                    LIZ(tabAt);
                    return;
                }
                return;
            }
            return;
        }
        C1062803yx c1062803yx = this.i;
        if (c1062803yx == null) {
            return;
        }
        c1062803yx.setCurrentItem(LJLJJLL().LJIIJJI(10));
    }

    public final void LJZI(float f) {
        C1062803yx c1062803yx;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return;
        }
        if ((this.z || this.A) && (c1062803yx = this.i) != null) {
            int iLJ = C19297110Us.LJ(LJLIL());
            int i = R.color.__res_0x7f060004;
            if (iLJ != 0) {
                int alphaComponent = ColorUtils.setAlphaComponent(C19297110Us.LJ(LJLIL()), (int) ((1 - f) * 255));
                if (!ProfileDarkBgExp.LIZIZ) {
                    i = R.color.BGPrimary;
                }
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ColorUtils.compositeColors(alphaComponent, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, i));
            } else {
                if (!ProfileDarkBgExp.LIZIZ) {
                    i = R.color.BGPrimary;
                }
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, i);
            }
            c1062803yx.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCollectOpenEvent(C19279610Nz bean) {
        CollectTabParentFragment collectTabParentFragment;
        PandaTabLayout pandaTabLayout;
        Intrinsics.checkNotNullParameter(bean, "bean");
        if (bean.LIZ == 16) {
            if (bean.LIZJ && (pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class)) != null) {
                pandaTabLayout.LLFII(C19269610Kd.LIZJ());
            }
            if (bean.LIZIZ) {
                AbstractC19287710Rc abstractC19287710RcLJFF = null;
                if (isViewValid()) {
                    abstractC19287710RcLJFF = LJLJJLL().LJFF((int) 16);
                }
                if ((abstractC19287710RcLJFF instanceof CollectTabParentFragment) && (collectTabParentFragment = (CollectTabParentFragment) abstractC19287710RcLJFF) != null) {
                    collectTabParentFragment.TV();
                }
            }
        }
    }

    public final void LJJZZIII(User user) {
        if (user != null) {
            ProfileTabManager profileTabManagerLJLJJLL = LJLJJLL();
            profileTabManagerLJLJJLL.getClass();
            profileTabManagerLJLJJLL.LJJIII(user, profileTabManagerLJLJJLL.LJJIIZ(user));
        }
        C10OK c10okLJLIIIL = LJLIIIL();
        if (!(c10okLJLIIIL instanceof LazyFragmentPagerAdapter)) {
            c10okLJLIIIL = null;
        }
        boolean z = true;
        if (c10okLJLIIIL != null) {
            c10okLJLIIIL.setShouldCheckAddBeforeDetach(true);
            c10okLJLIIIL.setShouldRemoveFragment(C207300kG.LIZ());
        }
        PandaTabLayout pandaTabLayoutLJLL = LJLL();
        if (pandaTabLayoutLJLL != null) {
            pandaTabLayoutLJLL.LJZL(this.i);
        }
        PandaTabLayout pandaTabLayout = (PandaTabLayout) LJJIJ(PandaTabLayout.class);
        if (pandaTabLayout != null) {
            pandaTabLayout.LLIFFJFJJ(user);
        }
        boolean z2 = LJLJJLL().LJII(14) instanceof C931260aET;
        if (LJLJJLL().LJII(16) == null) {
            z = false;
        }
        this.s = z;
        LJLJJLL().LJIJ();
        if (this.s) {
            InterfaceC19289810Rx interfaceC19289810Rx = (InterfaceC19289810Rx) LJLJJLL().LJ(InterfaceC19289810Rx.class);
            if (interfaceC19289810Rx != null) {
                interfaceC19289810Rx.r10();
            }
            EventBusWrapper.postSticky(new Object() { // from class: X.10S7
            });
        }
    }

    public final int LJLJI(boolean z) {
        View viewLJJI;
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        View childAt;
        int bottom;
        View viewLJJJJZ;
        View viewLJJI2 = null;
        int iDp2px = 0;
        if (z) {
            if (LJLJJLL().LJIIIZ() != null) {
                C10TV c10tvLJJIJ = LJJIJ(C19295410Ub.class);
                if (c10tvLJJIJ != null && (viewLJJJJZ = c10tvLJJIJ.LJJJJZ()) != null) {
                    bottom = viewLJJJJZ.getBottom();
                } else {
                    bottom = 0;
                }
                int iLJL = ((bottom + LJL()) - UIUtils.getScreenHeight(LJJIJIIJI())) + ((int) UIUtils.dip2Px(LJJIJIIJI(), 120.0f));
                AbstractC19287710Rc abstractC19287710RcLJIIIZ = LJLJJLL().LJIIIZ();
                if (abstractC19287710RcLJIIIZ != null) {
                    iDp2px = abstractC19287710RcLJIIIZ.j7();
                }
                return iLJL + iDp2px;
            }
        } else {
            AbstractC19287710Rc abstractC19287710RcLJIIIZ2 = LJLJJLL().LJIIIZ();
            if (abstractC19287710RcLJIIIZ2 != null) {
                viewLJJI = abstractC19287710RcLJIIIZ2.LJJI();
            } else {
                viewLJJI = null;
            }
            if (viewLJJI instanceof RecyclerView) {
                AbstractC19287710Rc abstractC19287710RcLJIIIZ3 = LJLJJLL().LJIIIZ();
                if (abstractC19287710RcLJIIIZ3 != null) {
                    viewLJJI2 = abstractC19287710RcLJIIIZ3.LJJI();
                }
                if ((viewLJJI2 instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJI2) != null && (layoutManager = recyclerView.getLayoutManager()) != null && (childAt = layoutManager.getChildAt(recyclerView.getChildCount() - 1)) != null) {
                    int screenHeight = UIUtils.getScreenHeight(LJJIJIIJI());
                    if (LJLJJLL().LJIJI(38)) {
                        C1D09.LIZIZ.LIZ().LJIIIZ();
                        iDp2px = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, StoryTabSettings.LIZ().LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else if (LJLJJLL().LJIJI(16)) {
                        iDp2px = DuxUnitExtensionKt.dp2px(CameraPositionSearchWaitTime.DEFAULT);
                    }
                    return (((childAt.getBottom() + LJLLILLLL()) + LJL()) - screenHeight) + iDp2px;
                }
            }
        }
        return 0;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMsgFromRnAndH5(C895903Vi broadCastEvent) {
        AbstractC19287710Rc abstractC19287710Rc;
        String curUserId;
        boolean z;
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        JSONObject jSONObject = broadCastEvent.LIZIZ;
        if (jSONObject != null && TextUtils.equals(jSONObject.optString("eventName"), "mp_refresh_profile_page")) {
            JSONObject jSONObjectOptJSONObject = broadCastEvent.LIZIZ.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                curUserId = jSONObjectOptJSONObject.optString("userId");
            } else {
                curUserId = null;
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("fixed_tab")) {
                z = true;
            } else {
                z = false;
            }
            if (TextUtils.isEmpty(curUserId)) {
                curUserId = AccountProxyService.userService().getCurUserId();
            }
            if (TextUtils.equals(curUserId, LJLIL().getUid())) {
                this.v = !z;
                this.w = true;
            }
        }
        JSONObject jSONObject2 = broadCastEvent.LIZIZ;
        if (jSONObject2 != null && TextUtils.equals(jSONObject2.optString("eventName"), "talent_video_status_changed")) {
            ProfileTabManager profileTabManagerLJLJJLL = LJLJJLL();
            if (profileTabManagerLJLJJLL.LJJIFFI(0) && (abstractC19287710Rc = (AbstractC19287710Rc) ((ArrayList) profileTabManagerLJLJJLL.LJIILL).get(0)) != null) {
                abstractC19287710Rc.LJIILLIIL();
                return;
            }
            return;
        }
        C10S2 c10s2 = (C10S2) LJLJJLL().LJ(C10S2.class);
        if (c10s2 == null) {
            return;
        }
        c10s2.yR0(broadCastEvent, new ALambdaS869S0100000_38(this, 558));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0121  */
    @Override // X.InterfaceC1214170ham
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.Tab r14) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager.LIZ(com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab):void");
    }

    public final void LJJZ(User u) {
        ProfileTabInfoStruct profileTabInfoStruct;
        List<ProfileTabItem> profileTabList;
        Aweme aweme;
        int tabType;
        Intrinsics.checkNotNullParameter(u, "u");
        PandaLog.LIZLLL(this.d, "changeDefaultShowTab");
        if (C03CY.LIZ(this.C, u)) {
            return;
        }
        if (this.l) {
            u.setTabType(2);
        } else {
            if (this.o) {
                u.setTabType(10);
                this.o = false;
                LJJLJLI(LJLJJLL().LJIIJJI(u.getTabType()));
                return;
            }
            C10S3 c10s3 = this.p;
            int i = c10s3.LIZIZ;
            if (i == 38 && c10s3.LIZJ < c10s3.LIZ) {
                u.setTabType(i);
                int iLJIIJJI = LJLJJLL().LJIIJJI(u.getTabType());
                if (iLJIIJJI >= 0) {
                    C10S3 c10s32 = this.p;
                    c10s32.getClass();
                    c10s32.LIZJ++;
                    LJJLJLI(iLJIIJJI);
                    return;
                }
                return;
            }
            if (this.G) {
                u.setTabType(16);
                this.G = false;
                LJJLJLI(LJLJJLL().LJIIJJI(u.getTabType()));
                return;
            }
        }
        if (this.j != 0) {
            if (u.getProfileTabInfoStruct() != null) {
                ProfileTabInfoStruct profileTabInfoStruct2 = u.getProfileTabInfoStruct();
                Intrinsics.checkNotNull(profileTabInfoStruct2);
                tabType = profileTabInfoStruct2.getProfileLandingTab();
            } else {
                tabType = u.getTabType();
            }
            if (tabType == 0) {
                u.setTabType(this.j);
                ProfileTabInfoStruct profileTabInfoStruct3 = u.getProfileTabInfoStruct();
                if (profileTabInfoStruct3 != null) {
                    profileTabInfoStruct3.setProfileLandingTab(this.j);
                }
            }
            if (C19274310Ly.LIZ() && C19274410Lz.LIZ() == 1 && this.j == 16) {
                C1281520jLP.LIZ(LJJIJIIJI(), new ALambdaS922S0100000_38(this, 702));
            }
            this.j = 0;
        }
        int iLJJIIZ = C19295010Tx.LJJIIZ(u);
        if (iLJJIIZ == 0 && !C10W6.LJIJJ(u) && LJJJLIIL() && (profileTabInfoStruct = u.getProfileTabInfoStruct()) != null && (profileTabList = profileTabInfoStruct.getProfileTabList()) != null && (!(profileTabList instanceof Collection) || !profileTabList.isEmpty())) {
            Iterator<T> it = profileTabList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ProfileTabItem) it.next()).getId() == 24) {
                    if (TextUtils.equals(LJLJJLL().LJIIJJI, "close_friends_moment") || TextUtils.equals(LJJIL().LIZLLL(ProfileSchemaKey.PREVIOUS_PAGE), "moment_feed_page") || ((aweme = this.h) != null && aweme.getAwemeType() == 122)) {
                        iLJJIIZ = 24;
                    }
                }
            }
        }
        int iLJLI = LJLI(iLJJIIZ);
        LJLJJLL().LJJIIJ("auto");
        LJJLJLI(iLJLI);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007b A[PHI: r1
      0x007b: PHI (r1v13 androidx.recyclerview.widget.RecyclerView) = (r1v6 androidx.recyclerview.widget.RecyclerView), (r1v19 androidx.recyclerview.widget.RecyclerView) binds: [B:57:0x00fd, B:30:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r8) {
        /*
            r7 = this;
            java.lang.String r1 = r7.LJLJL(r8)
            r0 = 16
            java.lang.String r0 = X.C19292310Sw.LIZIZ(r0)
            kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            com.ss.android.ugc.aweme.profile.tab.ProfileTabManager r0 = r7.LJLJJLL()
            r0.LJJ(r8)
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.LJLIL()
            boolean r0 = X.C10RI.LJIILL(r0)
            r1 = 0
            if (r0 == 0) goto L26
            r0 = 3
            int r0 = r7.LJLI(r0)
            if (r8 == r0) goto L3a
        L26:
            int r0 = r7.LJLI(r1)
            if (r8 == r0) goto L3a
            androidx.fragment.app.FragmentActivity r0 = r7.LJJIJIIJI()
            java.lang.String r1 = "slide_right"
            java.lang.String r2 = "personal_homepage"
            r3 = 0
            r5 = r3
            com.ss.android.ugc.aweme.common.MobClickHelper.onEvent(r0, r1, r2, r3, r5)
        L3a:
            X.10OK r0 = r7.LJLIIIL()
            if (r0 == 0) goto L67
            int r4 = r0.getCount()
        L44:
            r3 = 0
        L45:
            r1 = 0
            r2 = 1
            if (r3 >= r4) goto L69
            X.10OK r0 = r7.LJLIIIL()
            if (r0 == 0) goto L53
            androidx.fragment.app.Fragment r1 = r0.getItem(r3)
        L53:
            boolean r0 = r1 instanceof X.AbstractC19287710Rc
            if (r0 == 0) goto L64
            X.10Rc r1 = (X.AbstractC19287710Rc) r1
            if (r1 == 0) goto L64
            if (r3 == r8) goto L5e
            r2 = 0
        L5e:
            r1.setUserVisibleHint(r2)
            r1.LLLLZLL()
        L64:
            int r3 = r3 + 1
            goto L45
        L67:
            r4 = 0
            goto L44
        L69:
            com.ss.android.ugc.aweme.profile.tab.ProfileTabManager r0 = r7.LJLJJLL()
            X.10Rc r1 = r0.LJIIIZ()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment
            if (r0 == 0) goto Le6
            com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment r1 = (com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment) r1
            com.ss.android.ugc.aweme.views.FpsRecyclerView r1 = r1.A
        L79:
            if (r1 == 0) goto Lb1
        L7b:
            int r0 = r1.getChildCount()
            if (r0 == 0) goto Lb1
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r1.getLayoutManager()
            if (r3 == 0) goto Lb1
            int r0 = r1.getChildCount()
            int r0 = r0 + (-1)
            android.view.View r1 = r3.getChildAt(r0)
            if (r1 == 0) goto Lb1
            androidx.fragment.app.FragmentActivity r0 = r7.LJJIJIIJI()
            int r3 = com.bytedance.common.utility.UIUtils.getScreenHeight(r0)
            int r1 = r1.getBottom()
            int r0 = r7.LJLLILLLL()
            int r1 = r1 + r0
            int r0 = r7.LJL()
            int r1 = r1 + r0
            int r1 = r1 - r3
            X.10UV r0 = r7.LJLIIL()
            r0.setMaxScrollHeight(r1)
        Lb1:
            X.10TZ r0 = r7.LJJIZ()
            com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel r1 = r0.LJIILL()
            if (r1 == 0) goto Lc6
            com.ss.android.ugc.aweme.profile.tab.ProfileTabManager r0 = r7.LJLJJLL()
            int r0 = r0.LJIIIIZZ()
            r1.al1(r0)
        Lc6:
            com.ss.android.ugc.aweme.profile.tab.ProfileTabManager r1 = r7.LJLJJLL()
            boolean r0 = r1.LJJIFFI(r8)
            if (r0 == 0) goto Le5
            java.util.List<X.10Rc> r0 = r1.LJIILL
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r1 = r0.get(r8)
            X.10Rc r1 = (X.AbstractC19287710Rc) r1
            if (r1 == 0) goto Le5
            boolean r0 = r1.LJJJZ()
            if (r0 != r2) goto Le5
            r1.LJIILLIIL()
        Le5:
            return
        Le6:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.music.luna.LunaOriginMusicListFragment
            if (r0 == 0) goto Lef
            com.ss.android.ugc.aweme.music.luna.LunaOriginMusicListFragment r1 = (com.ss.android.ugc.aweme.music.luna.LunaOriginMusicListFragment) r1
            com.ss.android.ugc.aweme.views.FpsRecyclerView r1 = r1.l
            goto L79
        Lef:
            boolean r0 = r1 instanceof X.InterfaceC1324000kRv
            if (r0 == 0) goto Lb1
            android.view.View r1 = r1.LJJI()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto Lb1
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            if (r1 == 0) goto Lb1
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager.onPageSelected(int):void");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabSelected(DmtTabLayout.Tab tab) {
        FragmentActivity fragmentActivityLJJIJIIJI;
        Intent intent;
        ProfileViewModel profileViewModelLJIILL;
        Intrinsics.checkNotNullParameter(tab, "tab");
        int position = tab.getPosition();
        if (!LJJJLIIL()) {
            Intrinsics.areEqual(LJLJL(LJLJJLL().LJIIJJI(2)), LJLJL(position));
            LJZL();
        }
        if (this.r) {
            this.r = false;
        } else {
            String strLJLJL = LJLJL(position);
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", "personal_homepage");
            String str = this.k;
            if (str == null) {
                str = "slide";
            }
            eventMapBuilder.appendParam("enter_method", str);
            eventMapBuilder.appendParam("to_user_id", LJLIL().getUid());
            eventMapBuilder.appendParam("tab_name", strLJLJL);
            eventMapBuilder.appendParam("is_self", C10W6.LJIL(LJLIL()) ? 1 : 0);
            eventMapBuilder.appendParam("is_enterprise", C192374107t.LIZJ(LJLIL()) ? 1 : 0);
            eventMapBuilder.appendParam("enterprise_tab_type", C10T1.LIZJ(LJLIL()));
            eventMapBuilder.appendParam("enterprise_tab_name", C10T1.LIZ(LJLIL()));
            eventMapBuilder.appendParam("vs_app_theme", C19305310Xw.LIZ());
            eventMapBuilder.appendParam("is_vs", C10W6.LJJI(LJLIL()) ? 1 : 0);
            Intrinsics.checkNotNull(eventMapBuilder);
            LJJLJ(tab, strLJLJL, eventMapBuilder);
            if (Intrinsics.areEqual("collection", strLJLJL) && (fragmentActivityLJJIJIIJI = LJJIJIIJI()) != null && (intent = fragmentActivityLJJIJIIJI.getIntent()) != null) {
                eventMapBuilder.appendParam("pinch_zoom", intent.getIntExtra("pinch_zoom", 0));
            }
            this.k = null;
            if (Intrinsics.areEqual("collection", strLJLJL)) {
                eventMapBuilder.appendParam("default_content", UGCMonitor.TYPE_VIDEO);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("change_profile_tab", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager", "com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager", "onTabSelected", "(Lcom/bytedance/ies/dmt/ui/widget/tablayout/DmtTabLayout$Tab;)V", "0");
            C10T0.LIZJ("slide", LJLJL(position), LJLIL(), LJJIJIIJIL(), this.h);
            int iLJIILL = LJLJJLL().LJIILL(position);
            if (C10M3.LIZ(iLJIILL)) {
                C10M3.LIZJ(iLJIILL, LJJIL().LJIIIZ, LJJJLIIL(), LJLIL());
            }
        }
        if ((position != LJLI(2) || this.E > 1) && (profileViewModelLJIILL = LJJIZ().LJIILL()) != null) {
            profileViewModelLJIILL.nl1();
        }
        LJZ();
        this.q = System.currentTimeMillis();
        AbstractC19287710Rc abstractC19287710RcLJIIIZ = LJLJJLL().LJIIIZ();
        if (abstractC19287710RcLJIIIZ != null) {
            abstractC19287710RcLJIIIZ.LLZZZZ(tab.getPosition());
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity context) throws Resources.NotFoundException {
        int i;
        int i2;
        DmtTabLayout dmtTabLayout;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundleLJJIJIIJIL = LJJIJIIJIL();
        if (bundleLJJIJIIJIL != null) {
            i = bundleLJJIJIIJIL.getInt("tab_type", 0);
        } else {
            i = 0;
        }
        this.j = i;
        String strLJJIJL = null;
        if (i != 0) {
            Bundle bundleLJJIJIIJIL2 = LJJIJIIJIL();
            if (bundleLJJIJIIJIL2 != null) {
                string = bundleLJJIJIIJIL2.getString("enter_method", null);
            } else {
                string = null;
            }
            this.k = string;
        }
        C1062803yx c1062803yx = new C1062803yx(context, null);
        this.i = c1062803yx;
        c1062803yx.setAdapter(LJLIIIL());
        LJLJJLL().LJIILIIL = LJLIIIL();
        C1062803yx c1062803yx2 = this.i;
        if (c1062803yx2 != null) {
            c1062803yx2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
        }
        Lazy lazy = ProfileDarkBgExp.LIZ;
        ProfileDarkBgExp.LIZ(this.i);
        C1062803yx c1062803yx3 = this.i;
        if (c1062803yx3 != null) {
            c1062803yx3.setImportantForAccessibility(2);
        }
        C1062803yx c1062803yx4 = this.i;
        if (c1062803yx4 != null) {
            c1062803yx4.setId(R.id.wzl);
            SceneContextHookUtil.setViewInvokePoint(c1062803yx4, "com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager.initView()");
        }
        LJLJJLL().LJIL = R.id.wzl;
        C1062803yx c1062803yx5 = this.i;
        if (c1062803yx5 != null) {
            c1062803yx5.setOffscreenPageLimit(C221500mY.LIZ);
        }
        LJLJJLL().LJIIIIZZ = true;
        LJLJJLL().LJIILJJIL = this.F;
        User curUser = AccountProxyService.userService().getCurUser();
        LJLJJLL().LJII = AccountProxyService.userService().getCurUser();
        Bundle bundleLJJIJIIJIL3 = LJJIJIIJIL();
        if (bundleLJJIJIIJIL3 != null) {
            strLJJIJL = bundleLJJIJIIJIL3.getString("enter_from");
        }
        if (TextUtils.isEmpty(strLJJIJL)) {
            strLJJIJL = LJJIJL();
        }
        LJLJJLL().LJIIJJI = strLJJIJL;
        ProfileTabManager profileTabManagerLJLJJLL = LJLJJLL();
        Bundle bundleLJJIJIIJIL4 = LJJIJIIJIL();
        if (bundleLJJIJIIJIL4 != null) {
            i2 = bundleLJJIJIIJIL4.getInt("profile_cur_pos", 0);
        } else {
            i2 = 0;
        }
        profileTabManagerLJLJJLL.LJ = i2;
        LJJZZIII(curUser);
        LJJLIIIJILLIZJL(this);
        LJJLIIJ(new AObjectS175S0100000_38(this, 154));
        LJJLIIIJLLLLLLLZ(new AObjectS175S0100000_38(this, 155));
        DmtTabLayout dmtTabLayoutLJLLI = LJLLI();
        if (dmtTabLayoutLJLLI != null) {
            dmtTabLayoutLJLLI.LJIIIIZZ();
            PandaTabLayout pandaTabLayoutLJLL = LJLL();
            if (pandaTabLayoutLJLL != null) {
                pandaTabLayoutLJLL.LJZL(this.i);
            }
            dmtTabLayoutLJLLI.setOnTabClickListener(this);
            dmtTabLayoutLJLLI.addOnTabSelectedListener(this);
            dmtTabLayoutLJLLI.LJIJJ(0, 0);
        }
        PandaTabLayout pandaTabLayoutLJLL2 = LJLL();
        if (pandaTabLayoutLJLL2 != null && (dmtTabLayout = pandaTabLayoutLJLL2.e) != null) {
            dmtTabLayout.addOnTabSelectedListener(pandaTabLayoutLJLL2.k);
        }
        C1062803yx c1062803yx6 = this.i;
        if (c1062803yx6 != null) {
            c1062803yx6.addOnPageChangeListener(this);
        }
        C1062803yx c1062803yx7 = this.i;
        if (c1062803yx7 != null) {
            TimonTransmit.android_view_View_post(c1062803yx7, new Runnable() { // from class: X.10Ru
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    PandaProfileMyPager pandaProfileMyPager = this.a;
                    C1062803yx c1062803yx8 = pandaProfileMyPager.i;
                    if (c1062803yx8 != null) {
                        c1062803yx8.setCurrentItem(pandaProfileMyPager.LJLJJLL().LJ);
                    }
                    if (this.a.LJLJJLL().LJIILL(this.a.LJLJJLL().LJ) == 38) {
                        PandaProfileMyPager pandaProfileMyPager2 = this.a;
                        pandaProfileMyPager2.onPageSelected(pandaProfileMyPager2.LJLJJLL().LJ);
                        return;
                    }
                    PandaProfileMyPager pandaProfileMyPager3 = this.a;
                    Bundle bundleLJJIJIIJIL5 = pandaProfileMyPager3.LJJIJIIJIL();
                    int i3 = 0;
                    if (bundleLJJIJIIJIL5 != null) {
                        i3 = bundleLJJIJIIJIL5.getInt("profile_cur_pos", 0);
                    }
                    pandaProfileMyPager3.onPageSelected(i3);
                }
            });
        }
        return this.i;
    }

    public static void LJJLJ(DmtTabLayout.Tab tab, String str, EventMapBuilder eventMapBuilder) {
        String str2;
        int i;
        if (!TextUtils.equals(str, "device_album")) {
            return;
        }
        int i2 = 0;
        if (tab.getCustomView() != null) {
            View customView = tab.getCustomView();
            Intrinsics.checkNotNull(customView);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._5e6_res_0x7f0acbc8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                eventMapBuilder.appendParam("is_album_tab_notice", i);
            }
        }
        if (Build.VERSION.SDK_INT >= 34) {
            str2 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED";
        } else if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            str2 = "android.permission.READ_MEDIA_IMAGES";
        } else {
            str2 = "android.permission.READ_EXTERNAL_STORAGE";
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (ContextCompat.checkSelfPermission(appContextManager.getApplicationContext(), str2) == 0 && ContextCompat.checkSelfPermission(appContextManager.getApplicationContext(), "android.permission.CAMERA") == 0 && Keva.getRepo("keva_repo_profile_component").getBoolean(C08RA.LIZ("profile_has_granted_local_album_app_permission"), false)) {
            Keva repo = Keva.getRepo("keva_repo_profile_component");
            if (!repo.getBoolean(C08RA.LIZ("profile_local_album_has_manually_disabled_show_in_profile"), false) || repo.getBoolean(C08RA.LIZ("profile_local_album_can_show_in_profile"), false)) {
                i2 = 1;
            }
        }
        eventMapBuilder.appendParam("is_permitted", i2);
    }
}
