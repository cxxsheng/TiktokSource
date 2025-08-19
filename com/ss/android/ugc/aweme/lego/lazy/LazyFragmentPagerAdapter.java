package com.ss.android.ugc.aweme.lego.lazy;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes20.dex */
public abstract class LazyFragmentPagerAdapter extends LazyPagerAdapter<Fragment> {
    public ViewGroup container;
    public FragmentTransaction mCurTransaction;
    public final FragmentManager mFragmentManager;
    public boolean shouldCheckAddBeforeDetach;
    public boolean shouldCheckAddBeforeDetachNoCallLifeCycle;
    public boolean shouldRemoveFragment;

    /* loaded from: classes7.dex */
    public interface Laziable {
    }

    public boolean callVisibleHintWhenCurrentNull() {
        return true;
    }

    public long getItemId(int i) {
        return i;
    }

    public boolean printStackTraceWhenAddFragment() {
        return false;
    }

    public void setShouldCheckAddBeforeDetach(boolean z) {
        this.shouldCheckAddBeforeDetach = z;
    }

    public void setShouldCheckAddBeforeDetachNoCallLifeCycle(boolean z) {
        this.shouldCheckAddBeforeDetachNoCallLifeCycle = z;
    }

    public void setShouldRemoveFragment(boolean z) {
        this.shouldRemoveFragment = z;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void startUpdate(ViewGroup viewGroup) {
        this.container = viewGroup;
    }

    public LazyFragmentPagerAdapter(FragmentManager fragmentManager) {
        this.mFragmentManager = fragmentManager;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(ViewGroup viewGroup) {
        if (this.mCurTransaction != null) {
            if (printStackTraceWhenAddFragment()) {
                ALog.i("LazyMainPagerAdapterDuplicateAddFragmentCheck", "finishUpdate commit frags");
            }
            this.mCurTransaction.commitAllowingStateLoss();
            this.mCurTransaction = null;
            this.mFragmentManager.executePendingTransactions();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        if (((Fragment) obj).getView() == view) {
            return true;
        }
        return false;
    }

    public static String makeFragmentName(int i, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(i);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public Fragment addLazyItem(ViewGroup viewGroup, int i) {
        Fragment fragment = (Fragment) this.mLazyItems.get(i);
        if (fragment == null) {
            return null;
        }
        String strMakeFragmentName = makeFragmentName(viewGroup.getId(), getItemId(i));
        if (this.mFragmentManager.findFragmentByTag(strMakeFragmentName) == null) {
            if (this.mCurTransaction == null) {
                this.mCurTransaction = this.mFragmentManager.beginTransaction();
            }
            if (printStackTraceWhenAddFragment()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addLazyItem add fragment: ");
                sb.append(fragment);
                sb.append(" ,position:");
                sb.append(i);
                sb.append(" ,name:");
                sb.append(strMakeFragmentName);
                ALog.e("LazyMainPagerAdapterDuplicateAddFragmentCheck", StringBuilderCache.release(sb), new RuntimeException());
            }
            this.mCurTransaction.add(viewGroup.getId(), fragment, strMakeFragmentName);
            this.mLazyItems.remove(i);
        }
        return fragment;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (this.mCurTransaction == null) {
            this.mCurTransaction = this.mFragmentManager.beginTransaction();
        }
        String strMakeFragmentName = makeFragmentName(viewGroup.getId(), getItemId(i));
        Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(strMakeFragmentName);
        if (fragmentFindFragmentByTag != null) {
            if (printStackTraceWhenAddFragment()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("instantiateItem direct attach: ");
                sb.append(fragmentFindFragmentByTag);
                sb.append(", name: ");
                sb.append(strMakeFragmentName);
                sb.append(" ,position:");
                sb.append(i);
                ALog.e("LazyMainPagerAdapterDuplicateAddFragmentCheck", StringBuilderCache.release(sb), new RuntimeException());
            }
            this.mCurTransaction.attach(fragmentFindFragmentByTag);
        } else {
            fragmentFindFragmentByTag = getItem(viewGroup, i);
            if (fragmentFindFragmentByTag instanceof Laziable) {
                if (printStackTraceWhenAddFragment()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("instantiateItem put lazy fragment: ");
                    sb2.append(fragmentFindFragmentByTag);
                    sb2.append(", name: ");
                    sb2.append(strMakeFragmentName);
                    sb2.append(" ,position:");
                    sb2.append(i);
                    ALog.e("LazyMainPagerAdapterDuplicateAddFragmentCheck", StringBuilderCache.release(sb2), new RuntimeException());
                }
                this.mLazyItems.put(i, fragmentFindFragmentByTag);
            } else {
                if (printStackTraceWhenAddFragment()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("instantiateItem add no lazy fragment: ");
                    sb3.append(fragmentFindFragmentByTag);
                    sb3.append(", name: ");
                    sb3.append(strMakeFragmentName);
                    sb3.append(" ,position:");
                    sb3.append(i);
                    ALog.e("LazyMainPagerAdapterDuplicateAddFragmentCheck", StringBuilderCache.release(sb3), new RuntimeException());
                }
                this.mCurTransaction.add(viewGroup.getId(), fragmentFindFragmentByTag, strMakeFragmentName);
            }
        }
        if ((this.mCurrentItem != 0 || callVisibleHintWhenCurrentNull()) && fragmentFindFragmentByTag != this.mCurrentItem) {
            fragmentFindFragmentByTag.setMenuVisibility(false);
            fragmentFindFragmentByTag.setUserVisibleHint(false);
        }
        return fragmentFindFragmentByTag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, androidx.fragment.app.Fragment] */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        if (isLazyItem(i)) {
            startUpdate(viewGroup);
            addLazyItem(viewGroup, i);
            finishUpdate(viewGroup);
        }
        ?? r6 = (Fragment) obj;
        T t2 = this.mCurrentItem;
        if (r6 != t2) {
            if (t2 != 0) {
                int iHashCode = 0;
                ((Fragment) t2).setMenuVisibility(false);
                ((Fragment) this.mCurrentItem).setUserVisibleHint(false);
                int iHashCode2 = ((Fragment) this.mCurrentItem).hashCode();
                if (r6 != 0) {
                    iHashCode = r6.hashCode();
                }
                EventBusWrapper.post(new MainPageTabSwitchEvent(iHashCode2, iHashCode));
            }
            if (r6 != 0) {
                r6.setMenuVisibility(true);
                r6.setUserVisibleHint(true);
            }
            this.mCurrentItem = r6;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.mCurTransaction == null) {
            this.mCurTransaction = this.mFragmentManager.beginTransaction();
        }
        String strMakeFragmentName = makeFragmentName(viewGroup.getId(), getItemId(i));
        if (this.mFragmentManager.findFragmentByTag(strMakeFragmentName) == null) {
            if (this.shouldCheckAddBeforeDetach && (obj instanceof Fragment)) {
                Fragment fragment = (Fragment) obj;
                if (!fragment.isAdded()) {
                    if (printStackTraceWhenAddFragment()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("destroyItem shouldCheckAddBeforeDetach before add: ");
                        sb.append(obj);
                        sb.append(", name: ");
                        sb.append(strMakeFragmentName);
                        sb.append(" ,position:");
                        sb.append(i);
                        ALog.e("LazyMainPagerAdapterDuplicateAddFragmentCheck", StringBuilderCache.release(sb), new RuntimeException());
                    }
                    this.mCurTransaction.add(viewGroup.getId(), fragment, strMakeFragmentName);
                }
            }
            if (this.shouldCheckAddBeforeDetachNoCallLifeCycle) {
                if (obj instanceof Fragment) {
                    Fragment fragment2 = (Fragment) obj;
                    if (fragment2.isAdded()) {
                        this.mCurTransaction.detach(fragment2);
                    }
                }
            } else {
                this.mCurTransaction.detach((Fragment) obj);
            }
        } else {
            if (printStackTraceWhenAddFragment()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("destroyItem remove lazyItem ");
                sb2.append(obj);
                sb2.append(" , position: ");
                sb2.append(i);
                sb2.append(" , name: ");
                sb2.append(strMakeFragmentName);
                sb2.append(" , shouldRemoveFragment");
                sb2.append(this.shouldRemoveFragment);
                ALog.e("LazyMainPagerAdapterDuplicateAddFragmentCheck", StringBuilderCache.release(sb2), new RuntimeException());
            }
            this.mLazyItems.remove(i);
        }
        if (this.shouldRemoveFragment) {
            this.mCurTransaction.remove((Fragment) obj);
        }
    }
}
