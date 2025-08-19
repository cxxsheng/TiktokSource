package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager;

import X.C776380UQv;
import X.InterfaceC1864000yUt;
import X.InterfaceC778660UZp;
import androidx.viewpager2.widget.ViewPager2;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.RipsViewPagerApi;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes31.dex */
public interface MultiTabPagerApi extends ExposeApi, RipsViewPagerApi, InterfaceC778660UZp {
    void activePage(RipsUI<?, ?> ripsUI, int i);

    /* synthetic */ void addTabChangedObserver(InterfaceC1864000yUt interfaceC1864000yUt);

    void changeViewPagerToChatPage();

    @Override // X.InterfaceC778660UZp
    /* synthetic */ List<C776380UQv> getAllPagesSource();

    C776380UQv getCurrentPageSource();

    /* synthetic */ int getCurrentTag();

    RipsUI<?, ?> getCurrentUI();

    /* synthetic */ int getFragmentPosByTag(int i);

    @Override // X.InterfaceC778660UZp
    /* synthetic */ int getTag(int i);

    /* synthetic */ boolean hasTag(int i);

    void inactivePage(RipsUI<?, ?> ripsUI, int i);

    @Deprecated(message = "若无必要不要依赖这个方法")
    ViewPager2 optViewPager();

    /* synthetic */ void removeTabChangedObserver(InterfaceC1864000yUt interfaceC1864000yUt);

    void setCurrentUI(RipsUI<?, ?> ripsUI, boolean z);

    void setUserInputEnabled(boolean z);
}
