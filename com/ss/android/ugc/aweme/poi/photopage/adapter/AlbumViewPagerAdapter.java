package com.ss.android.ugc.aweme.poi.photopage.adapter;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.poi.photopage.fragment.PoiAlbumFragment;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AlbumViewPagerAdapter extends LazyFragmentPagerAdapter {
    public final List<TabInfo> a;
    public final Context b;
    public final boolean c;
    public final int d;
    public final Lazy e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        int size = this.a.size();
        if (size <= 3) {
            int screenWidth = ((ScreenUtils.getScreenWidth(this.b) - UnitUtils.dp2px(32.0d)) / size) - UnitUtils.dp2px(16.0d);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a.get(i).getTabName());
            sb.append('(');
            sb.append(this.a.get(i).getTabCount());
            sb.append(')');
            String strRelease = StringBuilderCache.release(sb);
            float f = screenWidth;
            if (((Paint) this.e.getValue()).measureText(strRelease) > f) {
                String tabName = this.a.get(i).getTabName();
                if (tabName == null) {
                    return "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("...(");
                sb2.append(this.a.get(i).getTabCount());
                sb2.append(')');
                String strRelease2 = StringBuilderCache.release(sb2);
                for (int length = tabName.length(); -1 < length; length--) {
                    String strSubstring = tabName.substring(0, length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Paint paint = (Paint) this.e.getValue();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strSubstring);
                    sb3.append(strRelease2);
                    if (paint.measureText(StringBuilderCache.release(sb3)) <= f) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strSubstring);
                        sb4.append(strRelease2);
                        return StringBuilderCache.release(sb4);
                    }
                }
            } else {
                return strRelease;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(this.a.get(i).getTabName());
        sb5.append('(');
        sb5.append(this.a.get(i).getTabCount());
        sb5.append(')');
        return StringBuilderCache.release(sb5);
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment getItem(ViewGroup viewGroup, int i) {
        int i2;
        if (i == 0 && this.c) {
            i2 = this.d;
        } else {
            i2 = 0;
        }
        String tabId = this.a.get(i).getTabId();
        if (tabId == null) {
            tabId = "";
        }
        PoiAlbumFragment poiAlbumFragment = new PoiAlbumFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("tab_index", i);
        bundle.putString("tab_id", tabId);
        bundle.putInt("scroll_index", i2);
        poiAlbumFragment.setArguments(bundle);
        return poiAlbumFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumViewPagerAdapter(List<TabInfo> tabList, FragmentManager fragmentManager, Context context, boolean z, int i) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = tabList;
        this.b = context;
        this.c = z;
        this.d = i;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(382));
    }
}
