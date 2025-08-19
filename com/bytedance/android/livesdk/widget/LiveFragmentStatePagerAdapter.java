package com.bytedance.android.livesdk.widget;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes52.dex */
public abstract class LiveFragmentStatePagerAdapter extends PagerAdapter {
    public final FragmentManager a;
    public FragmentTransaction b;
    public Fragment c;

    public abstract Fragment getItem(int i);

    public String getItemStreamData(int i) {
        return "";
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Parcelable saveState() {
        return null;
    }

    public LiveFragmentStatePagerAdapter(FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    public String LJJ(int i) {
        return String.valueOf(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewPager with adapter ");
        sb.append(this);
        sb.append(" requires a view id");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.b;
        if (fragmentTransaction != null) {
            try {
                try {
                    try {
                        try {
                            fragmentTransaction.commitNowAllowingStateLoss();
                            this.a.executePendingTransactions();
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.w.liv100", "fin1u", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            ALogger.e("FragmentStatePagerAdapt", e);
                        }
                    } catch (IllegalStateException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.w.liv100", "fin1u", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        ALogger.e("FragmentStatePagerAdapt", e2);
                    }
                } catch (NullPointerException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.li.w.liv100", "fin1u", "java/lang/NullPointerException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    ALogger.e("FragmentStatePagerAdapt", e3);
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.li.w.liv100", "fin1u", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("FragmentStatePagerAdapt", e4);
                }
            } finally {
                this.b = null;
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        if (((Fragment) obj).getView() == view) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (this.b == null) {
            this.b = this.a.beginTransaction();
        }
        String strLJJ = LJJ(i);
        int id = viewGroup.getId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(id);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(strLJJ);
        Fragment fragmentFindFragmentByTag = this.a.findFragmentByTag(StringBuilderCache.release(sb));
        if (fragmentFindFragmentByTag != null) {
            this.b.attach(fragmentFindFragmentByTag);
        } else {
            fragmentFindFragmentByTag = getItem(i);
            FragmentTransaction fragmentTransaction = this.b;
            int id2 = viewGroup.getId();
            int id3 = viewGroup.getId();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("android:switcher:");
            sb2.append(id3);
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(strLJJ);
            fragmentTransaction.add(id2, fragmentFindFragmentByTag, StringBuilderCache.release(sb2));
        }
        if (fragmentFindFragmentByTag != this.c) {
            fragmentFindFragmentByTag.setMenuVisibility(false);
            fragmentFindFragmentByTag.setUserVisibleHint(false);
        }
        return fragmentFindFragmentByTag;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.b == null) {
            this.b = this.a.beginTransaction();
        }
        this.b.remove((Fragment) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.c;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.c.setUserVisibleHint(false);
            }
            if (fragment != null) {
                fragment.setMenuVisibility(true);
                fragment.setUserVisibleHint(true);
            }
            this.c = fragment;
        }
    }
}
