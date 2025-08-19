package com.ss.android.ugc.aweme.profile.tab;

import X.AbstractC19287710Rc;
import X.C098S;
import X.C0EZV;
import X.C0G0D;
import X.C10M4;
import X.C10N5;
import X.C10P5;
import X.C10RV;
import X.C10T0;
import X.C10TZ;
import X.C10UV;
import X.C14HE;
import X.C16EO;
import X.C19280210Of;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290510Se;
import X.C19290610Sf;
import X.C19292310Sw;
import X.C19348710g6;
import X.C19358210hd;
import X.C788130Up6;
import X.C920003bv;
import X.InterfaceC19280110Oe;
import X.InterfaceC19288210Rh;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.music.OriginalMusician;
import com.ss.android.ugc.aweme.music.model.MusicCardData;
import com.ss.android.ugc.aweme.profile.model.EnterpriseTab;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.TabSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop;
import com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabScrollView;
import com.ss.android.ugc.aweme.profile.tab.lynx.AnnieXTabView;
import com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment;
import com.ss.android.ugc.aweme.profile.tab.lynx.HunterTabView;
import com.ss.android.ugc.aweme.profile.tab.lynx.LynxTabBulletView;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IFireFoxTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.profile.util.TabStayDurationMobHelper;
import com.ss.android.ugc.aweme.recuserbiz.profile.RecommendUserParams;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class ProfileTabManager extends C10M4 {
    public final C10TZ LIZIZ;
    public final BasePandaFragment LIZJ;
    public final String LIZLLL;
    public int LJ;
    public Aweme LJFF;
    public C19348710g6 LJI;
    public User LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;
    public JSONObject LJIIJ;
    public String LJIIJJI;
    public C10UV LJIIL;
    public PagerAdapter LJIILIIL;
    public InterfaceC19288210Rh LJIILJJIL;
    public final List<AbstractC19287710Rc> LJIILL;
    public final List<Integer> LJIILLIIL;
    public final Lazy LJIIZILJ;
    public boolean LJIJ;
    public int LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public int LJIL;
    public boolean LJJ;

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager
    public final User getTabUser() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager
    public final boolean isMyProfile() {
        return this.LJIIIIZZ;
    }

    public final void LIZIZ() {
        for (AbstractC19287710Rc abstractC19287710Rc : this.LJIILL) {
            if ((abstractC19287710Rc instanceof InterfaceC19280110Oe) && abstractC19287710Rc != null) {
                abstractC19287710Rc.clearData();
            }
        }
    }

    public final int LJIIIIZZ() {
        if (!LJJIFFI(this.LJ)) {
            return -1;
        }
        return ((Number) ((ArrayList) this.LJIILLIIL).get(this.LJ)).intValue();
    }

    public final C19290610Sf LJIIL() {
        if (this.LJIIIIZZ) {
            return C19287610Rb.LIZJ(LJIIIZ());
        }
        return C19288310Ri.LIZ(LJIIIZ());
    }

    public final TabStayDurationMobHelper LJIILJJIL() {
        if (this.LJIIIIZZ) {
            C19290610Sf c19290610SfLIZJ = C19287610Rb.LIZJ(LJIIIZ());
            if (c19290610SfLIZJ != null) {
                return c19290610SfLIZJ.LJIJJLI;
            }
            return null;
        }
        C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(LJIIIZ());
        if (c19290610SfLIZ != null) {
            return c19290610SfLIZ.LJIJJLI;
        }
        return null;
    }

    public final void LJIJ() {
        for (AbstractC19287710Rc abstractC19287710Rc : this.LJIILL) {
            if ((abstractC19287710Rc instanceof InterfaceC19280110Oe) && abstractC19287710Rc != null) {
                abstractC19287710Rc.Od();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager
    public final boolean useMergedMusicCardStylePage() {
        OriginalMusician originalMusician;
        MusicCardData musicCardData;
        User user = this.LJII;
        if (user == null || (originalMusician = user.getOriginalMusician()) == null || (musicCardData = originalMusician.getMusicCardData()) == null || !musicCardData.useMergedMusicCardTab()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager
    public final boolean useMusicCardStylePage() {
        OriginalMusician originalMusician;
        MusicCardData musicCardData;
        User user = this.LJII;
        if (user == null || (originalMusician = user.getOriginalMusician()) == null || (musicCardData = originalMusician.getMusicCardData()) == null || !musicCardData.useMusicCardTab()) {
            return false;
        }
        return true;
    }

    public final AbstractC19287710Rc LJIIIZ() {
        if (!LJJIFFI(this.LJ)) {
            return null;
        }
        AbstractC19287710Rc abstractC19287710RcLJFF = LJFF(((Number) ((ArrayList) this.LJIILLIIL).get(this.LJ)).intValue());
        if (abstractC19287710RcLJFF == null) {
            return (AbstractC19287710Rc) ((ArrayList) this.LJIILL).get(this.LJ);
        }
        return abstractC19287710RcLJFF;
    }

    public final String LJIILLIIL() {
        String curUserId;
        if (this.LJIIIIZZ) {
            User user = this.LJII;
            if (user == null || (curUserId = C16EO.LJJIJL(user)) == null) {
                curUserId = "";
            }
            if (curUserId.length() == 0) {
                curUserId = AccountProxyService.userService().getCurUserId();
            }
            return curUserId;
        }
        C19348710g6 c19348710g6 = this.LJI;
        if (c19348710g6 != null) {
            curUserId = c19348710g6.LJJIIZI;
        }
        return "";
        if (curUserId == null) {
            return "";
        }
        return curUserId;
    }

    public final int LJIIJJI(int i) {
        return this.LJIILLIIL.indexOf(Integer.valueOf(i));
    }

    public final boolean LJJIFFI(int i) {
        if (i >= 0 && i < this.LJIILL.size()) {
            return true;
        }
        return false;
    }

    public final AbstractC19287710Rc LIZJ(int i) {
        AbstractC19287710Rc abstractC19287710RcCreateFragment;
        AbstractC19287710Rc abstractC19287710RcLJFF = LJFF(i);
        if (abstractC19287710RcLJFF != null) {
            LJIIZILJ(i, abstractC19287710RcLJFF, false);
            return abstractC19287710RcLJFF;
        }
        IProfileTab profileTab = getProfileTab(i);
        if (profileTab != null && (abstractC19287710RcCreateFragment = profileTab.createFragment(this)) != null) {
            LJIIZILJ(i, abstractC19287710RcCreateFragment, true);
            return abstractC19287710RcCreateFragment;
        }
        return null;
    }

    public final AbstractC19287710Rc LJII(Integer num) {
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Integer>) this.LJIILLIIL, num);
        if (iIndexOf != -1 && iIndexOf < this.LJIILL.size()) {
            return this.LJIILL.get(iIndexOf);
        }
        return null;
    }

    public final AbstractC19287710Rc LJIIJ(int i) {
        if (LJJIFFI(i)) {
            return (AbstractC19287710Rc) ((ArrayList) this.LJIILL).get(i);
        }
        return null;
    }

    public final int LJIILL(int i) {
        if (LJJIFFI(i)) {
            return this.LJIILLIIL.get(i).intValue();
        }
        return -1;
    }

    public final boolean LJIJI(int i) {
        if (this.LJ == this.LJIILLIIL.indexOf(Integer.valueOf(i))) {
            return true;
        }
        return false;
    }

    public final void LJIJJ(User user) {
        for (AbstractC19287710Rc abstractC19287710Rc : this.LJIILL) {
            if ((abstractC19287710Rc instanceof InterfaceC19280110Oe) && abstractC19287710Rc != null) {
                abstractC19287710Rc.W(user);
            }
        }
    }

    public final <T extends IAbility> T LJ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator it = ((ArrayList) this.LJIILL).iterator();
        while (true) {
            t2 = null;
            if (!it.hasNext()) {
                break;
            }
            Fragment fragment = (Fragment) it.next();
            if (fragment != null) {
                C788130Up6.LIZ.getClass();
                t2 = (T) C788130Up6.LJFF(clazz, fragment);
                if (t2 != null) {
                    break;
                }
            }
        }
        return t2;
    }

    public final AbstractC19287710Rc LJFF(int i) {
        if (!this.LIZJ.isAdded()) {
            return null;
        }
        FragmentManager childFragmentManager = this.LIZJ.getChildFragmentManager();
        int i2 = this.LJIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(i2);
        sb.append(':');
        sb.append(i);
        return (AbstractC19287710Rc) childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
    }

    public final AbstractC19287710Rc LJI(int i) {
        if (((ArrayList) this.LJIILLIIL).contains(Integer.valueOf(i))) {
            return (AbstractC19287710Rc) ((ArrayList) this.LJIILL).get(((ArrayList) this.LJIILLIIL).indexOf(Integer.valueOf(i)));
        }
        return null;
    }

    public final String LJIILIIL(int i) {
        User user;
        String strLIZJ;
        if (i < 0 || i >= ((ArrayList) this.LJIILLIIL).size() || (user = this.LJII) == null || (strLIZJ = C19292310Sw.LIZJ(((Number) ((ArrayList) this.LJIILLIIL).get(i)).intValue(), user)) == null) {
            return "";
        }
        return strLIZJ;
    }

    public final void LJIL(C19290510Se c19290510Se) {
        if (LJIIIZ() == null) {
            this.LJIJ = false;
        }
        Iterator it = ((ArrayList) this.LJIILL).iterator();
        while (it.hasNext()) {
            AbstractC19287710Rc abstractC19287710Rc = (AbstractC19287710Rc) it.next();
            if ((abstractC19287710Rc instanceof InterfaceC19280110Oe) && abstractC19287710Rc != null) {
                abstractC19287710Rc.fe(c19290510Se);
            }
        }
    }

    public final void LJJII(int i) {
        if (((ArrayList) this.LJIILLIIL).contains(Integer.valueOf(i))) {
            int iIndexOf = ((ArrayList) this.LJIILLIIL).indexOf(Integer.valueOf(i));
            ((ArrayList) this.LJIILLIIL).remove(iIndexOf);
            ((ArrayList) this.LJIILL).remove(iIndexOf);
        }
    }

    public final void LJJIIJ(String str) {
        BaseLynxTabFragment baseLynxTabFragment;
        if (str != null) {
            this.LJIJJ = str;
        }
        this.LJIJJLI = str;
        if (str != null) {
            for (AbstractC19287710Rc abstractC19287710Rc : this.LJIILL) {
                if ((abstractC19287710Rc instanceof BaseLynxTabFragment) && (baseLynxTabFragment = (BaseLynxTabFragment) abstractC19287710Rc) != null) {
                    baseLynxTabFragment.v = str;
                }
            }
        }
    }

    public ProfileTabManager(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZIZ = pandaZoo;
        BasePandaFragment basePandaFragmentLJIIL = pandaZoo.LJIIL();
        this.LIZJ = basePandaFragmentLJIIL;
        this.LIZLLL = "ProfileTabManager";
        this.LJIILL = new ArrayList();
        this.LJIILLIIL = new ArrayList();
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy((ProfileTabManager$userDumb$2) new Function0<User>() { // from class: com.ss.android.ugc.aweme.profile.tab.ProfileTabManager$userDumb$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ User invoke() {
                return new User();
            }
        });
        this.LJIJI = -1;
        this.LJIJJ = "default";
        basePandaFragmentLJIIL.getChildFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.10RS
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
                C10TZ c10tz;
                MoleQuickTop moleQuickTopLJIIIZ;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentViewDestroyed(fm, f);
                UserPandaFragment userPandaFragmentLIZIZ = C19288310Ri.LIZIZ(f);
                if (userPandaFragmentLIZIZ != null && (c10tz = userPandaFragmentLIZIZ.f) != null && (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) != null) {
                    moleQuickTopLJIIIZ.LJIL(f);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                C10TZ c10tz;
                MoleQuickTop moleQuickTopLJIIIZ;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, bundle);
                UserPandaFragment userPandaFragmentLIZIZ = C19288310Ri.LIZIZ(f);
                if (userPandaFragmentLIZIZ != null && (c10tz = userPandaFragmentLIZIZ.f) != null && (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) != null) {
                    moleQuickTopLJIIIZ.LJIJJLI(f);
                }
            }
        }, false);
    }

    public static void LIZLLL(View view) {
        View viewLIZ;
        if (view == null) {
            return;
        }
        try {
            if (view instanceof RecyclerView) {
                ((RecyclerView) view).scrollToPosition(0);
                return;
            }
            if (view instanceof ListView) {
                ((ListView) view).smoothScrollToPosition(0);
                return;
            }
            if (view instanceof LynxTabBulletView) {
                ((LynxTabBulletView) view).onEvent(new C19280210Of());
                return;
            }
            if (view instanceof HunterTabView) {
                ((HunterTabView) view).LJIIZILJ("profileTabScrollToTop", new JSONObject());
                return;
            }
            if (view instanceof AnnieXTabView) {
                AnnieXLynxView annieXLynxView = ((AnnieXTabView) view).a;
                if (annieXLynxView != null) {
                    annieXLynxView.sendEvent("profileTabScrollToTop", null, true);
                    return;
                }
                return;
            }
            if (view instanceof ProfileSubTabScrollView) {
                ((ProfileSubTabScrollView) view).scrollTo(0, 0);
                C10RV subTabScrollViewProvider = ((ProfileSubTabScrollView) view).getSubTabScrollViewProvider();
                if (subTabScrollViewProvider != null) {
                    viewLIZ = subTabScrollViewProvider.LIZ();
                } else {
                    viewLIZ = null;
                }
                LIZLLL(viewLIZ);
                return;
            }
            view.scrollTo(0, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.pro84", "doscr1ttop", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public final void LJJI(boolean z) {
        C10TZ c10tz;
        MoleQuickTop moleQuickTopLJIIIZ;
        int size = ((ArrayList) this.LJIILL).size();
        int i = 0;
        while (true) {
            View viewLJJI = null;
            if (i >= size) {
                break;
            }
            AbstractC19287710Rc abstractC19287710Rc = (AbstractC19287710Rc) ((ArrayList) this.LJIILL).get(i);
            if (abstractC19287710Rc != null) {
                abstractC19287710Rc.zV(Boolean.valueOf(z));
            }
            if (i != this.LJ) {
                AbstractC19287710Rc abstractC19287710Rc2 = (AbstractC19287710Rc) ((ArrayList) this.LJIILL).get(i);
                if (abstractC19287710Rc2 != null) {
                    viewLJJI = abstractC19287710Rc2.LJJI();
                }
                LIZLLL(viewLJJI);
            }
            i++;
        }
        UserPandaFragment userPandaFragmentLIZIZ = C19288310Ri.LIZIZ(this.LIZJ);
        if (userPandaFragmentLIZIZ != null && (c10tz = userPandaFragmentLIZIZ.f) != null && (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) != null) {
            C10N5 c10n5 = moleQuickTopLJIIIZ.f;
            if (c10n5 != null) {
                ((LinkedHashMap) c10n5.LIZIZ).clear();
            }
            moleQuickTopLJIIIZ.LJIJJ(null, false);
        }
    }

    public final List<Integer> LJJIIZ(User user) {
        boolean z;
        List<ProfileTabItem> profileTabList;
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        List<Integer> listTabsFromSetting = tabsFromSetting(uid);
        ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
        if (profileTabInfoStruct != null && (profileTabList = profileTabInfoStruct.getProfileTabList()) != null) {
            listTabsFromSetting.clear();
            Iterator<T> it = profileTabList.iterator();
            while (it.hasNext()) {
                listTabsFromSetting.add(Integer.valueOf(((ProfileTabItem) it.next()).getId()));
            }
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId()) && z) {
            return new ArrayList(listTabsFromSetting);
        }
        Iterator<Integer> it2 = listTabsFromSetting.iterator();
        while (it2.hasNext()) {
            if (!shouldAddWhenInit(user, it2.next().intValue())) {
                it2.remove();
            }
        }
        if (!z) {
            if (user.getTabSetting() != null) {
                TabSetting tabSetting = user.getTabSetting();
                Integer numValueOf = null;
                if (tabSetting != null && tabSetting.getEnterpriseTab() != null) {
                    TabSetting tabSetting2 = user.getTabSetting();
                    Intrinsics.checkNotNull(tabSetting2);
                    EnterpriseTab enterpriseTab = tabSetting2.getEnterpriseTab();
                    if (enterpriseTab != null) {
                        numValueOf = Integer.valueOf(enterpriseTab.getShowTabStyle());
                    }
                    if (C0G0D.LJI(numValueOf) == 2) {
                        listTabsFromSetting = LJJIIJZLJL(5, listTabsFromSetting);
                    }
                }
            }
            User user2 = this.LJII;
            if (user2 == null) {
                user2 = (User) this.LJIIZILJ.getValue();
            }
            if (C0G0D.LIZLLL(user2.isSeriesUser) && user2.getVerificationType() == 4) {
                listTabsFromSetting = LJJIIJZLJL(17, listTabsFromSetting);
            }
        }
        return new ArrayList(listTabsFromSetting);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(int r14) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.ProfileTabManager.LJJ(int):void");
    }

    public final void LJJIIZI(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        if (LJIIIZ() == null) {
            this.LJIJ = false;
        } else {
            LJJIJ(this.LJ, z, changeType);
        }
    }

    public static List LJJIIJZLJL(int i, List list) {
        if (list.contains(Integer.valueOf(i))) {
            list.remove(list.indexOf(Integer.valueOf(i)));
            list.add(list.indexOf(0) + 1, Integer.valueOf(i));
        }
        return new ArrayList(list);
    }

    public final void LIZ(AbstractC19287710Rc abstractC19287710Rc, int i) {
        String str = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFragment tabType:");
        sb.append(i);
        ALog.i(str, StringBuilderCache.release(sb));
        LJJII(i);
        ((ArrayList) this.LJIILL).add(abstractC19287710Rc);
        ((ArrayList) this.LJIILLIIL).add(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager
    public final void replaceFragment(int i, int i2) {
        int iLJIIJJI = LJIIJJI(i);
        if (iLJIIJJI >= 0) {
            String str = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replaceFragment fromTabType:");
            sb.append(i);
            sb.append(" toTabType:");
            sb.append(i2);
            ALog.i(str, StringBuilderCache.release(sb));
            LJJII(i);
            AbstractC19287710Rc abstractC19287710RcLIZJ = LIZJ(i2);
            if (abstractC19287710RcLIZJ != null) {
                String str2 = this.LIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addFragment tabType:");
                sb2.append(i2);
                sb2.append(" index:");
                sb2.append(iLJIIJJI);
                ALog.i(str2, StringBuilderCache.release(sb2));
                LJJII(i2);
                ((ArrayList) this.LJIILL).add(iLJIIJJI, abstractC19287710RcLIZJ);
                ((ArrayList) this.LJIILLIIL).add(iLJIIJJI, Integer.valueOf(i2));
            }
            PagerAdapter pagerAdapter = this.LJIILIIL;
            if (pagerAdapter != null) {
                pagerAdapter.notifyDataSetChanged();
            }
        }
    }

    public final void LJJIII(User user, List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.LJIILL);
        ((ArrayList) this.LJIILL).clear();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.LJIILLIIL);
        ((ArrayList) this.LJIILLIIL).clear();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            String str = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replaceFragments tabType:");
            sb.append(iIntValue);
            ALog.i(str, StringBuilderCache.release(sb));
            if (arrayList2.contains(Integer.valueOf(iIntValue))) {
                int iIndexOf = arrayList2.indexOf(Integer.valueOf(iIntValue));
                LIZ((AbstractC19287710Rc) arrayList.get(iIndexOf), ((Number) arrayList2.get(iIndexOf)).intValue());
            } else {
                AbstractC19287710Rc abstractC19287710RcLJFF = LJFF(iIntValue);
                if (abstractC19287710RcLJFF != null) {
                    LJIIZILJ(iIntValue, abstractC19287710RcLJFF, false);
                } else {
                    IProfileTab profileTab = getProfileTab(user, iIntValue);
                    if (profileTab != null && (abstractC19287710RcLJFF = profileTab.createFragment(this)) != null) {
                        LJIIZILJ(iIntValue, abstractC19287710RcLJFF, true);
                    }
                }
                LIZ(abstractC19287710RcLJFF, iIntValue);
            }
        }
        PagerAdapter pagerAdapter = this.LJIILIIL;
        if (pagerAdapter != null) {
            pagerAdapter.notifyDataSetChanged();
        }
    }

    public final void LJJIJ(int i, boolean z, IProfileTabVisibleListener.VisibleChangeType visibleChangeType) {
        IProfileTabVisibleListener iProfileTabVisibleListener;
        if (!LJJIFFI(i)) {
            return;
        }
        if (z) {
            int iLJIILL = LJIILL(i);
            TabStayDurationMobHelper tabStayDurationMobHelperLJIILJJIL = LJIILJJIL();
            if (tabStayDurationMobHelperLJIILJJIL != null) {
                tabStayDurationMobHelperLJIILJJIL.LIZLLL(iLJIILL);
            }
            TabStayDurationMobHelper tabStayDurationMobHelperLJIILJJIL2 = LJIILJJIL();
            if (tabStayDurationMobHelperLJIILJJIL2 != null && iLJIILL >= 0 && iLJIILL == tabStayDurationMobHelperLJIILJJIL2.LJI && tabStayDurationMobHelperLJIILJJIL2.LIZJ == -1) {
                tabStayDurationMobHelperLJIILJJIL2.LIZJ = System.currentTimeMillis();
            }
        } else {
            TabStayDurationMobHelper tabStayDurationMobHelperLJIILJJIL3 = LJIILJJIL();
            if (tabStayDurationMobHelperLJIILJJIL3 != null) {
                tabStayDurationMobHelperLJIILJJIL3.LJ();
            }
        }
        Object obj = ((ArrayList) this.LJIILL).get(i);
        if ((obj instanceof IProfileTabVisibleListener) && (iProfileTabVisibleListener = (IProfileTabVisibleListener) obj) != null) {
            iProfileTabVisibleListener.V0(z, visibleChangeType);
        }
    }

    public final void LJIIZILJ(int i, AbstractC19287710Rc abstractC19287710Rc, boolean z) throws JSONException {
        Aweme aweme;
        String str;
        String str2;
        int iLJFF;
        int i2;
        String str3;
        String str4;
        String str5;
        String str6;
        Boolean boolValueOf;
        IFireFoxTab iFireFoxTab;
        PandaProfileUserPager pandaProfileUserPager;
        C19348710g6 c19348710g6;
        C19348710g6 c19348710g62;
        String str7 = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initFragment tabType:");
        sb.append(i);
        sb.append(" firstCreate:");
        sb.append(z);
        ALog.i(str7, StringBuilderCache.release(sb));
        InterfaceC19288210Rh interfaceC19288210Rh = this.LJIILJJIL;
        if (interfaceC19288210Rh != null) {
            interfaceC19288210Rh.LIZJ(abstractC19287710Rc);
        }
        abstractC19287710Rc.k = new WeakReference<>(this.LIZJ);
        C10P5 c10p5 = new C10P5();
        boolean z2 = this.LJIIIIZZ;
        c10p5.LIZ = z2;
        User user = this.LJII;
        c10p5.LIZIZ = user;
        C0EZV fireFoxTabConfig = null;
        if (z2) {
            aweme = this.LJFF;
        } else {
            C19348710g6 c19348710g63 = this.LJI;
            if (c19348710g63 != null) {
                aweme = c19348710g63.LIZIZ;
            } else {
                aweme = null;
            }
        }
        c10p5.LIZJ = aweme;
        if (user != null) {
            c10p5.LIZLLL = C19292310Sw.LIZJ(i, user);
        }
        ((ArrayList) this.LJIILLIIL).indexOf(Integer.valueOf(i));
        c10p5.LJ = true;
        abstractC19287710Rc.kc1();
        User user2 = this.LJII;
        Bundle arguments = this.LIZJ.getArguments();
        Aweme aweme2 = c10p5.LIZJ;
        C19348710g6 c19348710g64 = this.LJI;
        if (c19348710g64 != null) {
            str = c19348710g64.LJFF;
            str2 = c19348710g64.LJIL;
        } else {
            str = null;
            str2 = null;
        }
        String strLIZLLL = this.LIZJ.n.LIZLLL(ProfileSchemaKey.ENTER_METHOD_SECOND_CLASS);
        JSONObject jSONObjectLIZIZ = C10T0.LIZIZ(user2, arguments, aweme2);
        jSONObjectLIZIZ.put(Scene.SCENE_SERVICE, "enterprise_tab");
        jSONObjectLIZIZ.put("personal_enter_page", str);
        jSONObjectLIZIZ.put("personal_enter_method", str2);
        jSONObjectLIZIZ.put("enter_method_second_class", strLIZLLL);
        c10p5.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
        c10p5.LJI = this.LIZJ.getArguments();
        FragmentActivity activity = this.LIZJ.getActivity();
        boolean zLJLLILLLL = false;
        if (this.LJIIIIZZ) {
            int i3 = C14HE.LJIIL;
            C920003bv.LIZ.getClass();
            iLJFF = C14HE.LJFF(activity);
        } else {
            iLJFF = 0;
        }
        c10p5.LJII = iLJFF;
        String str8 = this.LJIIIZ;
        String str9 = "";
        if (str8 == null) {
            str8 = "";
        }
        c10p5.LJIIIIZZ = str8;
        c10p5.LJIIIZ = this.LJIIJ;
        boolean z3 = this.LJIIIIZZ;
        if (!z3 && (c19348710g62 = this.LJI) != null) {
            i2 = c19348710g62.LJIJI;
        } else {
            i2 = 0;
        }
        c10p5.LJIIJ = i2;
        if (z3 || (c19348710g6 = this.LJI) == null || (str3 = c19348710g6.LJFF) == null) {
            str3 = "";
        }
        c10p5.LJIIJJI = str3;
        if (!TextUtils.isEmpty(this.LJIIJJI)) {
            str4 = this.LJIIJJI;
        } else {
            C19348710g6 c19348710g65 = this.LJI;
            if (c19348710g65 != null) {
                str4 = c19348710g65.LJIJ;
            } else {
                str4 = null;
            }
        }
        c10p5.LJIIL = str4;
        C19348710g6 c19348710g66 = this.LJI;
        if (c19348710g66 != null) {
            str5 = c19348710g66.LJFF;
        } else {
            str5 = null;
        }
        c10p5.LJIILIIL = str5;
        if (c19348710g66 != null) {
            str6 = c19348710g66.LJIL;
        } else {
            str6 = null;
        }
        c10p5.LJIILJJIL = str6;
        c10p5.LJIIZILJ = c19348710g66;
        if (i == 8) {
            if (c19348710g66 != null) {
                String str10 = c19348710g66.LJJIIZI;
                if (str10 == null) {
                    str10 = "";
                }
                String str11 = c19348710g66.LJJIJ;
                if (str11 != null) {
                    str9 = str11;
                }
                c10p5.LJIILLIIL = new RecommendUserParams(str10, str9, c19348710g66.LJII, c19348710g66.LJI);
            }
            BasePandaFragment basePandaFragment = this.LIZJ;
            if ((basePandaFragment instanceof UserPandaFragment) && basePandaFragment != null) {
                User user3 = this.LJII;
                C10TZ c10tz = basePandaFragment.f;
                if (c10tz != null && (pandaProfileUserPager = (PandaProfileUserPager) c10tz.LIZLLL(PandaProfileUserPager.class)) != null) {
                    zLJLLILLLL = pandaProfileUserPager.LJLLILLLL(user3);
                }
                c10p5.LJIILL = zLJLLILLLL;
            }
        }
        c10p5.LJIJ = this.LJIIL;
        c10p5.LJIJI = this.LJIILJJIL;
        c10p5.LJIJJ = this;
        c10p5.LJIJJLI = C19358210hd.LIZ(this.LJI);
        IProfileTab iProfileTab = (IProfileTab) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i));
        if (iProfileTab != null) {
            boolValueOf = Boolean.valueOf(iProfileTab.isProfileTabV3());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            Object obj = ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i));
            if ((obj instanceof IFireFoxTab) && (iFireFoxTab = (IFireFoxTab) obj) != null) {
                fireFoxTabConfig = iFireFoxTab.getFireFoxTabConfig();
            }
            c10p5.LJIL = fireFoxTabConfig;
        }
        abstractC19287710Rc.vV(c10p5, z, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:264:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(int r29, java.lang.String r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 1193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.ProfileTabManager.LJIJJLI(int, java.lang.String, boolean):void");
    }
}
