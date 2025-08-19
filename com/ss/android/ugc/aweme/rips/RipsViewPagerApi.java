package com.ss.android.ugc.aweme.rips;

import androidx.lifecycle.LiveData;
import androidx.viewpager2.widget.ViewPager2;
import java.util.List;

/* loaded from: classes31.dex */
public interface RipsViewPagerApi extends ExposeApi {
    List<RipsUI<?, ?>> getPageList();

    LiveData<Object> getPageUpdateLiveData();

    void registerOnPageChangeCallback(ViewPager2.OnPageChangeCallback onPageChangeCallback);

    void unregisterOnPageChangeCallback(ViewPager2.OnPageChangeCallback onPageChangeCallback);

    void updatePageList(List<? extends RipsUI<?, ?>> list);
}
