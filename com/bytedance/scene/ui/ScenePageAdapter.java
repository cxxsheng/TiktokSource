package com.bytedance.scene.ui;

import X.AbstractC2201941Azt;
import X.AbstractC2274651Dts;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;

/* loaded from: classes9.dex */
public abstract class ScenePageAdapter extends PagerAdapter {
    public AbstractC2201941Azt mCurrentScene;
    public AbstractC2274651Dts mGroupScene;

    public abstract AbstractC2201941Azt getItem(int i);

    public long getItemId(int i) {
        return i;
    }

    public AbstractC2201941Azt getCurrentScene() {
        return this.mCurrentScene;
    }

    public ScenePageAdapter(AbstractC2274651Dts abstractC2274651Dts) {
        this.mGroupScene = abstractC2274651Dts;
    }

    public static String makeFragmentName(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        if (((Scene) obj).getView() == view) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        int id = viewGroup.getId();
        if (id != -1) {
            String strMakeFragmentName = makeFragmentName(getItemId(i));
            ViewPager viewPager = (ViewPager) viewGroup;
            AbstractC2201941Azt abstractC2201941Azt = (AbstractC2201941Azt) this.mGroupScene.findSceneByTag(strMakeFragmentName);
            if (abstractC2201941Azt != null) {
                configSceneUserVisibleHint(viewPager, abstractC2201941Azt, i);
                this.mGroupScene.show(abstractC2201941Azt);
                return abstractC2201941Azt;
            }
            AbstractC2201941Azt item = getItem(i);
            configSceneUserVisibleHint(viewPager, item, i);
            this.mGroupScene.add(id, item, strMakeFragmentName);
            return item;
        }
        throw new IllegalArgumentException("ViewPager should have view id before use ScenePageAdapter");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        this.mGroupScene.remove((Scene) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
        AbstractC2201941Azt abstractC2201941Azt = (AbstractC2201941Azt) obj;
        AbstractC2201941Azt abstractC2201941Azt2 = this.mCurrentScene;
        if (abstractC2201941Azt != abstractC2201941Azt2) {
            if (abstractC2201941Azt2 != null) {
                abstractC2201941Azt2.setUserVisibleHint(false);
            }
            if (abstractC2201941Azt != null) {
                abstractC2201941Azt.setUserVisibleHint(true);
            }
            this.mCurrentScene = abstractC2201941Azt;
        }
    }

    private void configSceneUserVisibleHint(ViewPager viewPager, AbstractC2201941Azt abstractC2201941Azt, int i) {
        if (this.mCurrentScene == null && viewPager.getCurrentItem() == i) {
            this.mCurrentScene = abstractC2201941Azt;
        }
        if (abstractC2201941Azt == this.mCurrentScene) {
            if (abstractC2201941Azt.getUserVisibleHint()) {
                abstractC2201941Azt.setUserVisibleHint(false);
            }
            abstractC2201941Azt.setUserVisibleHint(true);
        } else {
            if (!abstractC2201941Azt.getUserVisibleHint()) {
                return;
            }
            abstractC2201941Azt.setUserVisibleHint(false);
        }
    }
}
