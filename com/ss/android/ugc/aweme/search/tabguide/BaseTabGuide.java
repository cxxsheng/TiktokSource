package com.ss.android.ugc.aweme.search.tabguide;

import X.C1176270gbe;
import X.C1180540giX;
import X.C1180610gie;
import X.C2235411CUm;
import X.InterfaceC1174880gZP;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper;
import com.ss.android.ugc.aweme.search.tabguide.model.DemotionInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.ExitInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public abstract class BaseTabGuide implements InterfaceC1174880gZP {
    public final Keva LIZ;
    public final IconInfo LIZIZ;
    public final String LIZJ;
    public final C1180540giX LIZLLL;
    public final Gson LJ;
    public WeakReference<DmtTabLayout.Tab> LJFF;
    public WeakReference<View> LJI;
    public final Lazy LJII;

    public boolean LIZJ() {
        return true;
    }

    public abstract void LJIIJ(View view);

    public abstract void LJIIJJI(View view);

    public final C1180610gie LJFF() {
        return (C1180610gie) this.LJII.getValue();
    }

    public final boolean LJIIL() {
        if (this.LIZIZ.getDemotionInfo() == null) {
            return false;
        }
        DemotionInfo demotionInfo = this.LIZIZ.getDemotionInfo();
        Intrinsics.checkNotNull(demotionInfo);
        if (demotionInfo.getShowNum() > 0) {
            int iLJII = LJFF().LJII();
            DemotionInfo demotionInfo2 = this.LIZIZ.getDemotionInfo();
            Intrinsics.checkNotNull(demotionInfo2);
            if (iLJII >= demotionInfo2.getShowNum()) {
                return true;
            }
        }
        DemotionInfo demotionInfo3 = this.LIZIZ.getDemotionInfo();
        Intrinsics.checkNotNull(demotionInfo3);
        if (demotionInfo3.getNoClickShowNum() > 0) {
            int iLJII2 = LJFF().LJII();
            DemotionInfo demotionInfo4 = this.LIZIZ.getDemotionInfo();
            Intrinsics.checkNotNull(demotionInfo4);
            if (iLJII2 >= demotionInfo4.getNoClickShowNum() && LJFF().LIZ() <= 0) {
                return true;
            }
        }
        return false;
    }

    public static String LIZLLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("frequency_control_show_times");
        sb.append('_');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static String LJ(String str) {
        if (str == null) {
            return "frequency_control_show";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("frequency_control_show");
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final void LJI(String logString) {
        Intrinsics.checkNotNullParameter(logString, "logString");
        TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
        IconInfo iconInfo = this.LIZIZ;
        String str = this.LIZJ;
        tabGuideMobHelper.getClass();
        TabGuideMobHelper.LIZIZ(iconInfo, str, "frequency_control");
    }

    public final void LJIIIIZZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva keva = this.LIZ;
        keva.storeInt(key, keva.getInt(key, 0) + 1);
    }

    public final void LJIILIIL(C1180610gie c1180610gie) {
        String json = GsonProtectorUtils.toJson(this.LJ, c1180610gie);
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tab_guide_info_");
        sb.append(c1180610gie.LIZIZ());
        keva.storeString(StringBuilderCache.release(sb), json);
    }

    public static void LJIIIZ(DmtTabLayout.Tab tab) {
        ViewGroup viewGroup;
        C2235411CUm c2235411CUm;
        C2235411CUm c2235411CUm2;
        if (tab != null && (c2235411CUm2 = tab.LJII) != null) {
            c2235411CUm2.setClipChildren(false);
            c2235411CUm2.setClipToPadding(false);
        }
        ViewParent parent = null;
        if (tab != null && (c2235411CUm = tab.LJII) != null) {
            parent = c2235411CUm.getParent();
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            viewGroup.setClipChildren(false);
        }
    }

    @Override // X.InterfaceC1174880gZP
    public final void ef(final DmtTabLayout.Tab tab) {
        View view;
        if (tab == null) {
            return;
        }
        this.LJFF = new WeakReference<>(tab);
        View customView = tab.getCustomView();
        WeakReference<View> weakReference = this.LJI;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        if (Intrinsics.areEqual(customView, view)) {
            return;
        }
        final WeakReference<View> weakReference2 = this.LJI;
        this.LJI = new WeakReference<>(tab.getCustomView());
        View customView2 = tab.getCustomView();
        if (customView2 != null) {
            TimonTransmit.android_view_View_post(customView2, new Runnable() { // from class: X.0gij
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2;
                    BaseTabGuide baseTabGuide = this.a;
                    DmtTabLayout.Tab tab2 = tab;
                    baseTabGuide.getClass();
                    BaseTabGuide.LJIIIZ(tab2);
                    BaseTabGuide baseTabGuide2 = this.a;
                    WeakReference<View> weakReference3 = weakReference2;
                    if (weakReference3 != null) {
                        view2 = weakReference3.get();
                    } else {
                        view2 = null;
                    }
                    baseTabGuide2.LJIIJ(view2);
                    this.a.LJIIJJI(tab.getCustomView());
                }
            });
        }
    }

    public boolean LJII(List<? extends TabFeedModel> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis <= this.LIZ.getLong("frequency_control_time_end", 0L)) {
            return false;
        }
        this.LIZ.storeLong("frequency_control_time_end", jCurrentTimeMillis + 86400000);
        this.LIZ.storeInt("frequency_control_show", 0);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.LIZ.storeInt(LJ(((TabFeedModel) it.next()).tabType), 0);
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC1174880gZP
    public final void cf(String str, String str2) {
        final View view;
        WeakReference<View> weakReference = this.LJI;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<View> weakReference2 = this.LJI;
            if (weakReference2 != null && (view = weakReference2.get()) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0gip
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIJ(view);
                    }
                });
            }
            TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
            IconInfo iconInfo = this.LIZIZ;
            String str3 = this.LIZJ;
            tabGuideMobHelper.getClass();
            TabGuideMobHelper.LJFF(iconInfo, str3, str);
            if (Intrinsics.areEqual(str, "click_result") && C1176270gbe.LJIIJ) {
                TabGuideMobHelper.LJ(this.LIZIZ, this.LIZJ, str2);
                C1180610gie c1180610gieLJFF = LJFF();
                c1180610gieLJFF.LJIIIIZZ(c1180610gieLJFF.LIZ() + 1);
                c1180610gieLJFF.LJIIJ(System.currentTimeMillis());
                c1180610gieLJFF.LJIIL(0);
                c1180610gieLJFF.LJIILIIL(0);
                LJIILIIL(c1180610gieLJFF);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    @Override // X.InterfaceC1174880gZP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean ff(java.util.List<? extends com.ss.android.ugc.aweme.framework.tab.TabFeedModel> r5, java.util.Set<java.lang.Integer> r6) {
        /*
            r4 = this;
            java.lang.String r0 = "currentExitIdList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0giX r0 = r4.LIZLLL
            com.ss.android.ugc.aweme.search.tabguide.model.ExitInfo r0 = r0.d
            boolean r0 = r4.LIZIZ(r0, r5)
            r3 = 0
            if (r0 == 0) goto L60
            X.0giX r0 = r4.LIZLLL
            com.ss.android.ugc.aweme.search.tabguide.model.ExitInfo r0 = r0.d
            boolean r0 = r4.LIZ(r0, r6)
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.search.tabguide.model.IconInfo r0 = r4.LIZIZ
            com.ss.android.ugc.aweme.search.tabguide.model.ExitInfo r0 = r0.getExitInfo()
            boolean r0 = r4.LIZ(r0, r6)
            if (r0 == 0) goto L60
            if (r5 == 0) goto L68
            int r1 = r5.size()
            r0 = 5
            if (r1 < r0) goto L61
            if (r5 == 0) goto L68
        L31:
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r3, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.slice(r5, r0)
            if (r0 == 0) goto L68
            java.util.Iterator r2 = r0.iterator()
        L3f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel r0 = (com.ss.android.ugc.aweme.framework.tab.TabFeedModel) r0
            java.lang.String r1 = r0.tabType
            com.ss.android.ugc.aweme.search.tabguide.model.IconInfo r0 = r4.LIZIZ
            java.lang.String r0 = r0.getTabType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3f
            boolean r0 = r4.LIZJ()
            if (r0 == 0) goto L60
            r3 = 1
        L60:
            return r3
        L61:
            if (r5 == 0) goto L68
            int r0 = r5.size()
            goto L31
        L68:
            com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper r0 = com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper.LIZ
            com.ss.android.ugc.aweme.search.tabguide.model.IconInfo r2 = r4.LIZIZ
            java.lang.String r1 = r4.LIZJ
            r0.getClass()
            java.lang.String r0 = "tab_unshown"
            com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper.LIZIZ(r2, r1, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide.ff(java.util.List, java.util.Set):boolean");
    }

    public boolean LIZIZ(ExitInfo exitInfo, List<? extends TabFeedModel> list) {
        if (exitInfo == null) {
            return true;
        }
        if (exitInfo.getOnceMaxTabNum() > 0 && this.LIZLLL.a >= exitInfo.getOnceMaxTabNum()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 12304);
            sb.append(this.LIZIZ.getId());
            sb.append("】命中频控，最多展示");
            sb.append(exitInfo.getOnceMaxTabNum());
            sb.append("个引导");
            LJI(StringBuilderCache.release(sb));
            return false;
        }
        LJII(list);
        if (exitInfo.getDailyTabTypeMaxShowNum() > 0 && this.LIZ.getInt(LJ(this.LIZIZ.getTabType()), 0) >= exitInfo.getDailyTabTypeMaxShowNum()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((char) 12304);
            sb2.append(this.LIZIZ.getId());
            sb2.append("】命中频控， 单天单tab最多展示");
            sb2.append(exitInfo.getDailyTabTypeMaxShowNum());
            sb2.append("次引导");
            LJI(StringBuilderCache.release(sb2));
            return false;
        }
        if (exitInfo.getDailyTotalTypeMaxShowNum() <= 0 || this.LIZ.getInt("frequency_control_show", 0) < exitInfo.getDailyTotalTypeMaxShowNum()) {
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append((char) 12304);
        sb3.append(this.LIZIZ.getId());
        sb3.append("】命中频控，单天所有tab最多展示");
        sb3.append(exitInfo.getDailyTotalTypeMaxShowNum());
        sb3.append("次引导");
        LJI(StringBuilderCache.release(sb3));
        return false;
    }

    public final boolean LIZ(ExitInfo exitInfo, Set<Integer> currentExitIdList) {
        long jLJFF;
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(currentExitIdList, "currentExitIdList");
        if (exitInfo == null) {
            return true;
        }
        if (exitInfo.isGlobal()) {
            jLJFF = LJFF().LJI();
            iLIZLLL = LJFF().LJ();
            if ((jLJFF > 0 || iLIZLLL > 0) && System.currentTimeMillis() > jLJFF) {
                LJFF().LJIILL(0L);
                LJFF().LJIILIIL(0);
                LJIILIIL(LJFF());
                jLJFF = 0;
                iLIZLLL = 0;
            }
        } else {
            jLJFF = LJFF().LJFF();
            iLIZLLL = LJFF().LIZLLL();
            if ((jLJFF > 0 || iLIZLLL > 0) && System.currentTimeMillis() > jLJFF) {
                LJFF().LJIILJJIL(0L);
                LJFF().LJIIL(0);
                LJIILIIL(LJFF());
                jLJFF = 0;
                iLIZLLL = 0;
            }
        }
        if ((exitInfo.getExitClickNum() > 0 && LJFF().LIZ() >= exitInfo.getExitClickNum()) || ((exitInfo.getExitShowNum() > 0 && LJFF().LJII() >= exitInfo.getExitShowNum()) || ((jLJFF > 0 && exitInfo.getNoClickShowNum() > 0 && exitInfo.getNoClickShowSecond() > 0 && iLIZLLL >= exitInfo.getNoClickShowNum() && jLJFF - LJFF().LIZJ() > exitInfo.getNoClickShowSecond() * 1000) || (exitInfo.getSingleClickNotShowSecond() > 0 && System.currentTimeMillis() - LJFF().LIZJ() <= exitInfo.getSingleClickNotShowSecond() * 1000)))) {
            TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
            IconInfo iconInfo = this.LIZIZ;
            String str = this.LIZJ;
            tabGuideMobHelper.getClass();
            TabGuideMobHelper.LIZIZ(iconInfo, str, "hit_exit");
            currentExitIdList.add(Integer.valueOf(this.LIZIZ.getId()));
            return false;
        }
        currentExitIdList.remove(Integer.valueOf(this.LIZIZ.getId()));
        return true;
    }

    @Override // X.InterfaceC1174880gZP
    public void df(Context context, final DmtTabLayout.Tab tab, final long j) {
        ExitInfo exitInfo;
        ExitInfo exitInfo2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (tab == null) {
            return;
        }
        this.LJFF = new WeakReference<>(tab);
        this.LJI = new WeakReference<>(tab.getCustomView());
        View customView = tab.getCustomView();
        if (customView != null) {
            TimonTransmit.android_view_View_post(customView, new Runnable() { // from class: X.0gih
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BaseTabGuide baseTabGuide = this.a;
                    DmtTabLayout.Tab tab2 = tab;
                    baseTabGuide.getClass();
                    BaseTabGuide.LJIIIZ(tab2);
                    this.a.LJIIJJI(tab.getCustomView());
                    TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
                    BaseTabGuide baseTabGuide2 = this.a;
                    IconInfo iconInfo = baseTabGuide2.LIZIZ;
                    String str = baseTabGuide2.LIZJ;
                    Long lValueOf = Long.valueOf(System.currentTimeMillis() - j);
                    tabGuideMobHelper.getClass();
                    TabGuideMobHelper.LIZ(iconInfo, str, lValueOf);
                }
            });
        }
        this.LIZLLL.a++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJIIIIZZ(LJ(this.LIZIZ.getTabType()));
        LJIIIIZZ("frequency_control_show");
        C1180610gie c1180610gieLJFF = LJFF();
        c1180610gieLJFF.LJIILLIIL(c1180610gieLJFF.LJII() + 1);
        C1180610gie c1180610gieLJFF2 = LJFF();
        c1180610gieLJFF2.LJIIL(c1180610gieLJFF2.LIZLLL() + 1);
        C1180610gie c1180610gieLJFF3 = LJFF();
        c1180610gieLJFF3.LJIILIIL(c1180610gieLJFF3.LJ() + 1);
        LJFF().LJIIJJI(jCurrentTimeMillis);
        if (LJFF().LIZLLL() == 1 && (exitInfo2 = this.LIZIZ.getExitInfo()) != null && exitInfo2.getNoClickShowSecond() > 0) {
            LJFF().LJIILJJIL((exitInfo2.getNoClickShowSecond() * 1000) + jCurrentTimeMillis);
        }
        if (LJFF().LJ() == 1 && (exitInfo = this.LIZLLL.d) != null && exitInfo.getNoClickShowSecond() > 0) {
            LJFF().LJIILL(jCurrentTimeMillis + (exitInfo.getNoClickShowSecond() * 1000));
        }
        LJIILIIL(LJFF());
    }

    public BaseTabGuide(Keva keva, IconInfo iconInfo, String str, C1180540giX tabGuideViewModel) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
        Intrinsics.checkNotNullParameter(tabGuideViewModel, "tabGuideViewModel");
        this.LIZ = keva;
        this.LIZIZ = iconInfo;
        this.LIZJ = str;
        this.LIZLLL = tabGuideViewModel;
        this.LJ = new Gson();
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 955));
    }
}
