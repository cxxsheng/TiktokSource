package com.ss.android.ugc.aweme.homepage.ui;

import X.C1BRI;
import X.C1BRO;
import X.C1BRP;
import X.C1BRQ;
import X.C1BTA;
import X.C1BTG;
import X.C2209211BRs;
import X.C2209381BSj;
import X.C2209401BSl;
import X.C2210701BXl;
import X.C782350Ufm;
import X.C8327037a;
import X.InterfaceC1090940eO1;
import X.InterfaceC1109440err;
import X.InterfaceC1146560fpj;
import X.InterfaceC21632419eZ;
import X.InterfaceC2209201BRr;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.ui.lazy.LazyAdapterOptExperiment;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.HomeTopTabFragLoadDelay;
import com.ss.android.ugc.aweme.experiment.HpNoNewFragmentAfterDestroy;
import com.ss.android.ugc.aweme.homepage.api.constant.Quadruple;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabFragmentDuplicateAddCheck;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.lego.lazy.MainPageTabSwitchEvent;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class LazyMainPagerAdapter extends LazyFragmentPagerAdapter implements InterfaceC2209201BRr {
    public final FragmentManager a;
    public final C1BRP b;
    public final String c;
    public String[] d;
    public int[] e;
    public String[] f;
    public String[] g;
    public final AbsFragment h;
    public List<String> i;
    public final SparseArray<Fragment> j;
    public final SparseArray<C1BRI> k;
    public final SparseArray<String> l;

    /* renamed from: m, reason: collision with root package name */
    public long f10400m;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.d.length;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
    public final boolean callVisibleHintWhenCurrentNull() {
        return !LazyAdapterOptExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
    public final boolean printStackTraceWhenAddFragment() {
        return HpTabFragmentDuplicateAddCheck.LIZ();
    }

    public final List<Fragment> LJJI() {
        ArrayList arrayList = new ArrayList();
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            Fragment fragmentValueAt = this.j.valueAt(i);
            if (fragmentValueAt != null) {
                arrayList.add(fragmentValueAt);
            }
        }
        return arrayList;
    }

    public final String LJJII() {
        StringBuilder sb = new StringBuilder();
        int size = this.mLazyItems.size();
        for (int i = 0; i < size; i++) {
            Object obj = this.mLazyItems.get(i);
            Object objValueAt = this.mLazyItems.valueAt(i);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(i);
            sb2.append("] key=");
            sb2.append(obj);
            sb2.append(", fragment=");
            sb2.append(objValueAt);
            sb2.append("-----");
            sb.append(StringBuilderCache.release(sb2));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.InterfaceC2209201BRr
    public final void Jd(long j) {
        this.f10400m = j;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
    public final long getItemId(int i) {
        return this.e[i];
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.d[i];
    }

    @Override // X.InterfaceC2209201BRr
    public final Fragment getFragment(int i) {
        return this.j.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return super.getItemPosition(fragment);
    }

    @Override // X.InterfaceC2209201BRr
    public final int getPageType(int i) {
        if (i >= 0) {
            int[] iArr = this.e;
            if (i < iArr.length) {
                return iArr[i];
            }
            return -1;
        }
        return -1;
    }

    @Override // X.InterfaceC2209201BRr
    public final Fragment Cd(int i) {
        String str = this.l.get(i);
        if (str == null) {
            return null;
        }
        return this.a.findFragmentByTag(str);
    }

    @Override // X.InterfaceC2209201BRr
    public final String Ed(int i) {
        String[] strArr = this.g;
        if (strArr != null && i >= 0) {
            Intrinsics.checkNotNull(strArr);
            if (i < strArr.length) {
                String[] strArr2 = this.g;
                Intrinsics.checkNotNull(strArr2);
                return strArr2[i];
            }
            return "";
        }
        return "";
    }

    @Override // X.InterfaceC2209201BRr
    public final String Fd(Fragment fragment) {
        int iIndexOfValue;
        if (fragment == null || (iIndexOfValue = this.j.indexOfValue(fragment)) < 0 || iIndexOfValue > this.j.size() - 1) {
            return null;
        }
        return (String) ArraysKt___ArraysKt.getOrNull(this.g, this.j.keyAt(iIndexOfValue));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2209201BRr
    public final Fragment Hd(int i) {
        Fragment currentFragment;
        Fragment fragmentLJJLIL;
        Fragment fragment = this.j.get(i);
        if (fragment instanceof InterfaceC1090940eO1) {
            currentFragment = ((InterfaceC1090940eO1) fragment).LJJLIL();
        } else if (fragment instanceof InterfaceC21632419eZ) {
            Fragment fragmentLJJLIL2 = ((InterfaceC21632419eZ) fragment).LJJLIL();
            currentFragment = fragment;
            if (fragmentLJJLIL2 != null) {
                currentFragment = fragmentLJJLIL2;
            }
        } else {
            boolean z = fragment instanceof InterfaceC1109440err;
            currentFragment = fragment;
            if (z) {
                currentFragment = ((InterfaceC1109440err) fragment).getCurrentFragment();
            }
        }
        if ((currentFragment instanceof InterfaceC1146560fpj) && (fragmentLJJLIL = ((InterfaceC1146560fpj) currentFragment).LJJLIL()) != null) {
            return fragmentLJJLIL;
        }
        return currentFragment;
    }

    @Override // X.InterfaceC2209201BRr
    public final boolean Id(int i) {
        C1BRI c1bri;
        if (i < 0) {
            return true;
        }
        String[] strArr = this.g;
        if (i >= strArr.length) {
            return true;
        }
        String str = strArr[i];
        if (TextUtils.isEmpty(str) || !HomeTopTabFragLoadDelay.LIZIZ(str)) {
            return true;
        }
        if (this.mLazyItems.get(i) == null && ((c1bri = this.k.get(i)) == null || !c1bri.f)) {
            return true;
        }
        return false;
    }

    public final void LJJIII(String str) throws JSONException {
        long jUptimeMillis;
        if (this.f10400m == 0) {
            jUptimeMillis = 0;
        } else {
            jUptimeMillis = SystemClock.uptimeMillis() - this.f10400m;
            this.f10400m = 0L;
        }
        C2210701BXl c2210701BXl = C2210701BXl.LIZJ;
        c2210701BXl.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tabid", str);
        if (jUptimeMillis > 0) {
            jSONObject.put("drag_to_fragment_add_time", jUptimeMillis);
        }
        c2210701BXl.LIZIZ(0, "top_tab_fragment_add", jSONObject);
    }

    public final void LJJIIJ(int i) {
        final C1BRI c1bri = this.k.get(i);
        if (c1bri != null) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onClear, targetPosition:");
            sb.append(c1bri.a);
            c1btg.LIZLLL("DummyPlaceHolder", StringBuilderCache.release(sb));
            c1bri.h = true;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BRM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1BRI c1bri2 = c1bri;
                    FlippableViewPager flippableViewPager = c1bri2.k;
                    if (flippableViewPager != null) {
                        flippableViewPager.LJJIJLIJ(c1bri2);
                    }
                }
            });
            this.k.remove(i);
        }
    }

    public final void LJJ(Integer num) {
        C782350Ufm viewModel;
        boolean z;
        FragmentActivity activity = this.h.getActivity();
        if (activity == null) {
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNull(topActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            activity = (FragmentActivity) topActivity;
        }
        C2209381BSj c2209381BSj = C2209211BRs.LIZ(activity).g;
        c2209381BSj.getClass();
        C2209401BSl c2209401BSlLIZIZ = c2209381BSj.LIZIZ.LIZIZ("HOME");
        if (c2209401BSlLIZIZ != null) {
            c2209401BSlLIZIZ.LJFF = null;
            c2209401BSlLIZIZ.LJIIIZ = null;
            ((ArrayList) c2209401BSlLIZIZ.LJ).clear();
        }
        for (int i : this.e) {
            String strLIZ = C1BRO.LIZ(i);
            if (num != null && i == num.intValue()) {
                z = true;
            } else {
                z = false;
            }
            c2209381BSj.LIZIZ(-1, "HOME", strLIZ, true, z);
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) viewModel.e;
            Object mutableLiveData = linkedHashMap.get("HOME");
            if (mutableLiveData == null) {
                mutableLiveData = new MutableLiveData();
                linkedHashMap.put("HOME", mutableLiveData);
            }
            LiveData liveData = (LiveData) mutableLiveData;
            if (liveData.getValue() == null) {
                liveData.setValue(0);
                return;
            }
            Object value = liveData.getValue();
            Intrinsics.checkNotNull(value);
            liveData.setValue(Integer.valueOf(((Number) value).intValue() + 1));
        }
    }

    @Override // X.InterfaceC2209201BRr
    public final Pair<Boolean, Boolean> Gd(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        int iIndexOf = ArraysKt___ArraysKt.indexOf(this.g, tabId);
        if (iIndexOf >= 0 && iIndexOf < this.g.length && this.container != null) {
            if (this.j.get(iIndexOf) != null) {
                this.j.remove(iIndexOf);
                C1BRP c1brp = this.b;
                if (c1brp != null) {
                    c1brp.LIZ(this.j);
                }
            }
            String strMakeFragmentName = LazyFragmentPagerAdapter.makeFragmentName(this.container.getId(), this.e[iIndexOf]);
            if (HpTabFragmentDuplicateAddCheck.LIZ()) {
                String str = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("destroyItemFragment, name: ");
                sb.append(strMakeFragmentName);
                sb.append(", position:");
                sb.append(iIndexOf);
                ALog.e(str, StringBuilderCache.release(sb), new RuntimeException());
                C1BTG c1btg = C1BTG.LIZIZ;
                String str2 = this.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("destroyItemFragment, name: ");
                sb2.append(strMakeFragmentName);
                sb2.append(", position:");
                sb2.append(iIndexOf);
                c1btg.LIZIZ(str2, StringBuilderCache.release(sb2), new RuntimeException());
            }
            Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(strMakeFragmentName);
            if (fragmentFindFragmentByTag != null) {
                C1BTG c1btg2 = C1BTG.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("destroyItemFragment:");
                sb3.append(tabId);
                c1btg2.LIZLLL("LazyMainPagerAdapter", StringBuilderCache.release(sb3));
                if (this.mCurTransaction == null) {
                    this.mCurTransaction = this.mFragmentManager.beginTransaction();
                }
                this.mCurTransaction.remove(fragmentFindFragmentByTag);
                this.mCurTransaction.commitAllowingStateLoss();
                this.mCurTransaction = null;
                this.mFragmentManager.executePendingTransactions();
                if (!((Boolean) HpNoNewFragmentAfterDestroy.LIZ.getValue()).booleanValue()) {
                    ViewGroup container = this.container;
                    Intrinsics.checkNotNullExpressionValue(container, "container");
                    Fragment item = getItem(iIndexOf, container);
                    if (item instanceof LazyFragmentPagerAdapter.Laziable) {
                        this.mLazyItems.put(iIndexOf, item);
                        C8327037a c8327037a = HomeTopTabFragLoadDelay.LIZ;
                        if (HomeTopTabFragLoadDelay.LIZIZ(this.g[iIndexOf])) {
                            LJJIIJ(iIndexOf);
                            this.k.put(iIndexOf, new C1BRI(iIndexOf));
                        }
                    }
                }
                notifyDataSetChanged();
            }
            Boolean bool = Boolean.TRUE;
            return TuplesKt.to(bool, bool);
        }
        Boolean bool2 = Boolean.FALSE;
        return TuplesKt.to(bool2, bool2);
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final /* bridge */ /* synthetic */ Fragment addLazyItem(ViewGroup viewGroup, int i) {
        return addLazyItem(viewGroup, i);
    }

    @Override // X.InterfaceC2209201BRr
    public final void Kd(int i, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (i >= 0) {
            String[] strArr = this.g;
            if (i < strArr.length) {
                Dd(strArr[i], block);
                return;
            }
        }
        block.invoke();
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public final Fragment getItem(int i, ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C1BTA c1bta = C1BTA.LIZIZ;
        Context context = container.getContext();
        Intrinsics.checkNotNull(context);
        return c1bta.getFragment(context, this.g[i], this.f[i]);
    }

    @Override // X.InterfaceC2209201BRr
    public final void Dd(String str, Function0<Unit> block) {
        C1BRI c1bri;
        Intrinsics.checkNotNullParameter(block, "block");
        if (!TextUtils.isEmpty(str) && HomeTopTabFragLoadDelay.LIZIZ(str)) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                if (str == null) {
                    str = "";
                }
                int tabPosition = topTabAbility.getTabPosition(str);
                if (tabPosition >= 0 && (c1bri = this.k.get(tabPosition)) != null && c1bri.f) {
                    c1bri.getClass();
                    if (!c1bri.h && c1bri.f) {
                        ((ArrayList) c1bri.j).add(block);
                        return;
                    }
                    return;
                }
            }
            block.invoke();
            return;
        }
        block.invoke();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011e  */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment addLazyItem(final android.view.ViewGroup r13, final int r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.ui.LazyMainPagerAdapter.addLazyItem(android.view.ViewGroup, int):androidx.fragment.app.Fragment");
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        C1BRI c1bri;
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.mCurTransaction == null) {
            this.mCurTransaction = this.mFragmentManager.beginTransaction();
        }
        String strMakeFragmentName = LazyFragmentPagerAdapter.makeFragmentName(container.getId(), this.e[i]);
        Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(strMakeFragmentName);
        if (fragmentFindFragmentByTag != null) {
            if (HpTabFragmentDuplicateAddCheck.LIZ()) {
                String str = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("instantiateItem direct attach: ");
                sb.append(fragmentFindFragmentByTag);
                sb.append(", name: ");
                sb.append(strMakeFragmentName);
                sb.append(", position:");
                sb.append(i);
                ALog.e(str, StringBuilderCache.release(sb), new RuntimeException());
            }
            FragmentTransaction fragmentTransaction = this.mCurTransaction;
            fragmentTransaction.attach(fragmentFindFragmentByTag);
            Intrinsics.checkNotNull(fragmentTransaction);
        } else {
            fragmentFindFragmentByTag = getItem(i, container);
            if (fragmentFindFragmentByTag instanceof LazyFragmentPagerAdapter.Laziable) {
                if (HpTabFragmentDuplicateAddCheck.LIZ()) {
                    String str2 = this.c;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("instantiateItem put lazy fragment: ");
                    sb2.append(fragmentFindFragmentByTag);
                    sb2.append(", name: ");
                    sb2.append(strMakeFragmentName);
                    sb2.append(" ,position:");
                    sb2.append(i);
                    ALog.e(str2, StringBuilderCache.release(sb2), new RuntimeException());
                }
                this.mLazyItems.put(i, fragmentFindFragmentByTag);
                C8327037a c8327037a = HomeTopTabFragLoadDelay.LIZ;
                if (HomeTopTabFragLoadDelay.LIZIZ(this.g[i])) {
                    LJJIIJ(i);
                    this.k.put(i, new C1BRI(i));
                }
                if (HpTabFragmentDuplicateAddCheck.LIZ()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("instantiateItem put lazy item position: ");
                    sb3.append(i);
                    sb3.append(", tabId: ");
                    sb3.append(this.g[i]);
                    sb3.append(", fragment: ");
                    sb3.append(fragmentFindFragmentByTag);
                    sb3.append(" DelayTabEnable: ");
                    sb3.append(HomeTopTabFragLoadDelay.LIZIZ(this.g[i]));
                    sb3.append(", mLazyItems: ");
                    sb3.append(LJJII());
                    String strRelease = StringBuilderCache.release(sb3);
                    ALog.e(this.c, strRelease, new RuntimeException());
                    C1BTG.LIZIZ.LIZIZ(this.c, strRelease, new RuntimeException());
                    String str3 = this.c;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(this.c);
                    sb4.append("-instantiateItem1");
                    Ensure.ensureNotReachHereWithLogType(str3, new RuntimeException(StringBuilderCache.release(sb4)), strRelease);
                }
            } else {
                if (HpTabFragmentDuplicateAddCheck.LIZ()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("instantiateItem add no lazy fragment: ");
                    sb5.append(fragmentFindFragmentByTag);
                    sb5.append(", name: ");
                    sb5.append(strMakeFragmentName);
                    sb5.append(", position:");
                    sb5.append(i);
                    String strRelease2 = StringBuilderCache.release(sb5);
                    ALog.e(this.c, strRelease2, new RuntimeException());
                    C1BTG.LIZIZ.LIZIZ(this.c, strRelease2, new RuntimeException());
                    String str4 = this.c;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(this.c);
                    sb6.append("-instantiateItem2");
                    Ensure.ensureNotReachHereWithLogType(str4, new RuntimeException(StringBuilderCache.release(sb6)), strRelease2);
                }
                FragmentTransaction fragmentTransaction2 = this.mCurTransaction;
                fragmentTransaction2.add(container.getId(), fragmentFindFragmentByTag, strMakeFragmentName);
                Intrinsics.checkNotNull(fragmentTransaction2);
            }
        }
        if ((this.mCurrentItem != 0 || callVisibleHintWhenCurrentNull()) && fragmentFindFragmentByTag != this.mCurrentItem) {
            fragmentFindFragmentByTag.setMenuVisibility(false);
            fragmentFindFragmentByTag.setUserVisibleHint(false);
            C8327037a c8327037a2 = HomeTopTabFragLoadDelay.LIZ;
            if (HomeTopTabFragLoadDelay.LIZIZ(this.g[i]) && (c1bri = this.k.get(i)) != null) {
                c1bri.d = false;
            }
        }
        this.j.put(i, fragmentFindFragmentByTag);
        C1BRP c1brp = this.b;
        if (c1brp != null) {
            c1brp.LIZ(this.j);
        }
        String tag = fragmentFindFragmentByTag.getTag();
        if (tag != null) {
            this.l.put(this.e[i], tag);
        }
        return fragmentFindFragmentByTag;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int i, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        super.destroyItem(container, i, item);
        String strMakeFragmentName = LazyFragmentPagerAdapter.makeFragmentName(container.getId(), this.e[i]);
        if (printStackTraceWhenAddFragment()) {
            String str = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("destroyItem, name: ");
            sb.append(strMakeFragmentName);
            sb.append(", position:");
            sb.append(i);
            ALog.e(str, StringBuilderCache.release(sb), new RuntimeException());
            C1BTG c1btg = C1BTG.LIZIZ;
            String str2 = this.c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("destroyItem, name: ");
            sb2.append(strMakeFragmentName);
            sb2.append(", position:");
            sb2.append(i);
            c1btg.LIZIZ(str2, StringBuilderCache.release(sb2), new RuntimeException());
        }
        if (this.mFragmentManager.findFragmentByTag(strMakeFragmentName) != null) {
            LJJIIJ(i);
        }
        if (item instanceof Fragment) {
            this.j.remove(i);
            C1BRP c1brp = this.b;
            if (c1brp != null) {
                c1brp.LIZ(this.j);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, androidx.fragment.app.Fragment] */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        C8327037a c8327037a = HomeTopTabFragLoadDelay.LIZ;
        if (!HomeTopTabFragLoadDelay.LIZIZ(this.g[i])) {
            super.setPrimaryItem(container, i, object);
            return;
        }
        if (isLazyItem(i)) {
            startUpdate(container);
            addLazyItem(container, i);
            finishUpdate(container);
        }
        ?? r6 = (Fragment) object;
        T t2 = this.mCurrentItem;
        if (r6 != t2) {
            if (t2 != 0) {
                ((Fragment) t2).setMenuVisibility(false);
                ((Fragment) this.mCurrentItem).setUserVisibleHint(false);
                EventBusWrapper.post(new MainPageTabSwitchEvent(((Fragment) this.mCurrentItem).hashCode(), r6.hashCode()));
            }
            if (this.k.get(i) == null) {
                r6.setMenuVisibility(true);
                r6.setUserVisibleHint(true);
            } else {
                C1BRI c1bri = this.k.get(i);
                if (c1bri != null) {
                    c1bri.d = true;
                }
            }
            this.mCurrentItem = r6;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyMainPagerAdapter(AbsFragment mainFragment, Context context, FragmentManager fm, C1BRQ c1brq) {
        Object systemService;
        super(fm);
        Intrinsics.checkNotNullParameter(mainFragment, "mainFragment");
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = fm;
        this.b = c1brq;
        this.c = "LazyMainPagerAdapterDuplicateAddFragmentCheck";
        this.h = mainFragment;
        this.j = new SparseArray<>();
        this.k = new SparseArray<>();
        this.l = new SparseArray<>();
        if (context != null) {
            systemService = context.getSystemService("vibrator");
        } else {
            systemService = null;
        }
        boolean z = systemService instanceof Vibrator;
        Quadruple<String[], int[], String[], String[]> contentForMainFragment = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getContentForMainFragment();
        this.d = contentForMainFragment.getFirst();
        int[] second = contentForMainFragment.getSecond();
        this.e = second;
        ArrayList arrayList = new ArrayList(second.length);
        int length = second.length;
        for (int i = 0; i < length; i++) {
            arrayList.add("");
        }
        this.i = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        this.f = contentForMainFragment.getThird();
        this.g = contentForMainFragment.getForth();
        LJJ(-1);
        C1BRP c1brp = this.b;
        if (c1brp != null) {
            c1brp.LIZ(this.j);
        }
    }
}
