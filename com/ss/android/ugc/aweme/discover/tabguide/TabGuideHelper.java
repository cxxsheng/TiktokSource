package com.ss.android.ugc.aweme.discover.tabguide;

import X.C1163990gHq;
import X.C1178320gex;
import X.C1180540giX;
import X.C1180560giZ;
import X.C1180570gia;
import X.InterfaceC1174880gZP;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.tabguide.ImageGuide;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper;
import com.ss.android.ugc.aweme.search.tabguide.model.DemotionInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.ExitInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.TabGuideType;
import com.ss.android.ugc.aweme.widget.SearchTabWithTagView;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONArray;

/* loaded from: classes20.dex */
public final class TabGuideHelper {
    public static final Set<Integer> LIZ = Collections.synchronizedSet(new LinkedHashSet());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(225));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(222));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(224));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(223));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(221));

    public static Keva LIZLLL(boolean z) {
        if (z) {
            Keva keva = (Keva) LJFF.getValue();
            Intrinsics.checkNotNull(keva);
            return keva;
        }
        Keva keva2 = (Keva) LJ.getValue();
        Intrinsics.checkNotNull(keva2);
        return keva2;
    }

    public static JSONArray LIZIZ(boolean z) {
        try {
            LIZ.clear();
            Iterator it = LIZJ(z).iterator();
            while (it.hasNext()) {
                LIZ.add(Integer.valueOf((int) ((Number) it.next()).doubleValue()));
            }
            return new JSONArray((Collection) LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.tab6.tab15", "gexiidli", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONArray();
        }
    }

    public static List LIZJ(boolean z) {
        try {
            String string = LIZLLL(z).getString("exit_id_list", "");
            if (Intrinsics.areEqual(string, "")) {
                return new ArrayList();
            }
            Gson gson = (Gson) LIZJ.getValue();
            Intrinsics.checkNotNull(string);
            Object objFromJson = gson.fromJson(string, List.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.tab6.tab15", "gexiidliinn", "java/lang/Exception", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static void LJI(C1180540giX c1180540giX) {
        if (c1180540giX == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(c1180540giX.g, "<get-currentShowGuide>(...)");
        if (!r0.isEmpty()) {
            Map<String, List<InterfaceC1174880gZP>> map = c1180540giX.g;
            Intrinsics.checkNotNullExpressionValue(map, "<get-currentShowGuide>(...)");
            Iterator<Map.Entry<String, List<InterfaceC1174880gZP>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                List<InterfaceC1174880gZP> value = it.next().getValue();
                Intrinsics.checkNotNull(value);
                Iterator<T> it2 = value.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1174880gZP) it2.next()).cf("research", null);
                }
            }
            c1180540giX.g.clear();
            TabGuideMobHelper.LIZ.getClass();
            TabGuideMobHelper.LJII();
        }
    }

    public static C1180570gia LJIIJ(C1180540giX tabGuideViewModel) {
        Intrinsics.checkNotNullParameter(tabGuideViewModel, "tabGuideViewModel");
        Map<String, List<InterfaceC1174880gZP>> map = tabGuideViewModel.g;
        Intrinsics.checkNotNullExpressionValue(map, "<get-currentShowGuide>(...)");
        Iterator<Map.Entry<String, List<InterfaceC1174880gZP>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            List<InterfaceC1174880gZP> value = it.next().getValue();
            Intrinsics.checkNotNull(value);
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (obj instanceof C1180570gia) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                C1180570gia c1180570gia = (C1180570gia) it2.next();
                value.remove(c1180570gia);
                return c1180570gia;
            }
        }
        return null;
    }

    public static boolean LJ(String tabType, C1180540giX tabGuideViewModel) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(tabGuideViewModel, "tabGuideViewModel");
        if (tabGuideViewModel.g.get(tabType) != null) {
            List<InterfaceC1174880gZP> list = tabGuideViewModel.g.get(tabType);
            Intrinsics.checkNotNull(list);
            if (list.size() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJFF(Integer num, boolean z) {
        ImageGuide.ImageType imageType;
        SearchTabWithTagView searchTabWithTagView;
        ImageView imageViewLIZ;
        ImageGuide.ImageType imageType2;
        TabImageViewModel tabImageViewModelLIZIZ = C1180560giZ.LIZIZ();
        if (tabImageViewModelLIZIZ == null) {
            return;
        }
        if (z && num != null && num.intValue() == 1) {
            imageType = ImageGuide.ImageType.COLOR;
        } else {
            imageType = ImageGuide.ImageType.NORMAL;
        }
        for (ImageGuide imageGuide : tabImageViewModelLIZIZ.b.values()) {
            imageGuide.getClass();
            Intrinsics.checkNotNullParameter(imageType, "imageType");
            WeakReference<SearchTabWithTagView> weakReference = imageGuide.LJI;
            if (weakReference != null && (searchTabWithTagView = weakReference.get()) != null && (imageViewLIZ = searchTabWithTagView.LIZ()) != null && imageViewLIZ.getVisibility() == 0) {
                if (imageType == ImageGuide.ImageType.COLOR && imageGuide.LJIIIIZZ) {
                    imageType2 = ImageGuide.ImageType.COLOR_SELECTED;
                } else {
                    imageType2 = imageType;
                }
                if (imageGuide.LJII != imageType2) {
                    imageGuide.LJII = imageType2;
                    String strLIZIZ = imageGuide.LIZIZ(imageType2);
                    if (strLIZIZ != null) {
                        imageGuide.LIZ(strLIZIZ, new ALambdaS910S0100000_26(imageGuide, 69));
                    }
                }
            }
        }
    }

    public static void LJIIIIZZ(FragmentActivity activity, DmtTabLayout tabLayout) {
        SearchTabWithTagView searchTabWithTagView;
        SearchTabWithTagView searchTabWithTagView2;
        SearchTabWithTagView searchTabWithTagView3;
        SearchTabWithTagView searchTabWithTagView4;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(activity);
        C1180540giX c1180540giX = (C1180540giX) ViewModelProviders.of(activity).get(C1180540giX.class);
        TabImageViewModel tabImageViewModelLIZ = C1180560giZ.LIZ(activity);
        if (!tabImageViewModelLIZ.b.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, ImageGuide> entry : tabImageViewModelLIZ.b.entrySet()) {
                String key = entry.getKey();
                ImageGuide value = entry.getValue();
                SearchTabWithTagView searchTabWithTagView5 = null;
                if (tabFeedManagerLIZ.z80(key) == -1) {
                    value.LJI(null);
                    arrayList.add(key);
                } else {
                    DmtTabLayout.Tab tabAt = tabLayout.getTabAt(tabFeedManagerLIZ.z80(key));
                    if (tabAt != null) {
                        value.getClass();
                        if (tabAt.getCustomView() != null) {
                            View customView = tabAt.getCustomView();
                            WeakReference<SearchTabWithTagView> weakReference = value.LJI;
                            if (weakReference != null) {
                                searchTabWithTagView5 = weakReference.get();
                            }
                            if (Intrinsics.areEqual(customView, searchTabWithTagView5)) {
                                View customView2 = tabAt.getCustomView();
                                if ((customView2 instanceof SearchTabWithTagView) && (searchTabWithTagView2 = (SearchTabWithTagView) customView2) != null && searchTabWithTagView2.LIZ().getVisibility() == 0 && Intrinsics.areEqual(searchTabWithTagView2.LIZ().getTag(), Integer.valueOf(value.hashCode()))) {
                                    searchTabWithTagView2.LIZIZ().setVisibility(8);
                                }
                            } else {
                                WeakReference<SearchTabWithTagView> weakReference2 = value.LJI;
                                View customView3 = tabAt.getCustomView();
                                if ((customView3 instanceof SearchTabWithTagView) && (searchTabWithTagView3 = (SearchTabWithTagView) customView3) != null && weakReference2 != null && (searchTabWithTagView4 = weakReference2.get()) != null && (strLIZIZ = value.LIZIZ(value.LJII)) != null) {
                                    value.LIZ(strLIZIZ, new ALambdaS249S0300000_26(value, searchTabWithTagView3, searchTabWithTagView4, 5));
                                }
                            }
                        }
                    }
                    WeakReference<SearchTabWithTagView> weakReference3 = value.LJI;
                    if (weakReference3 != null && (searchTabWithTagView = weakReference3.get()) != null) {
                        value.LIZLLL(searchTabWithTagView);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                tabImageViewModelLIZ.b.remove(it.next());
            }
        }
        if (c1180540giX.g.isEmpty()) {
            return;
        }
        Map<String, List<InterfaceC1174880gZP>> map = c1180540giX.g;
        Intrinsics.checkNotNullExpressionValue(map, "<get-currentShowGuide>(...)");
        for (Map.Entry<String, List<InterfaceC1174880gZP>> entry2 : map.entrySet()) {
            String key2 = entry2.getKey();
            List<InterfaceC1174880gZP> value2 = entry2.getValue();
            Intrinsics.checkNotNull(key2);
            DmtTabLayout.Tab tabAt2 = tabLayout.getTabAt(tabFeedManagerLIZ.z80(key2));
            Intrinsics.checkNotNull(value2);
            Iterator<T> it2 = value2.iterator();
            while (it2.hasNext()) {
                ((InterfaceC1174880gZP) it2.next()).ef(tabAt2);
            }
        }
    }

    public static void LJII(GuideIconInfo guideIconInfo, String str, C1180540giX c1180540giX, String returnType) {
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        if (c1180540giX != null && guideIconInfo != null) {
            ExitInfo globalExitInfo = guideIconInfo.getGlobalExitInfo();
            if (globalExitInfo != null) {
                globalExitInfo.setGlobal(true);
                c1180540giX.d = globalExitInfo;
            } else {
                c1180540giX.d = null;
            }
            c1180540giX.c = guideIconInfo.getBubbleStyleType();
            c1180540giX.b = System.currentTimeMillis();
            c1180540giX.a = 0;
            TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
            List<IconInfo> iconList = guideIconInfo.getIconList();
            tabGuideMobHelper.getClass();
            TabGuideMobHelper.LJI(str, returnType, iconList);
        }
    }

    public static BaseTabGuide LIZ(final IconInfo iconInfo, final String str, FragmentActivity fragmentActivity, final C1180540giX c1180540giX) {
        final Keva kevaLIZLLL = LIZLLL(iconInfo.getFromCommodityCenter());
        int type = iconInfo.getType();
        if (type == TabGuideType.NORMAL_DOT.getValue()) {
            return new BaseTabGuide(kevaLIZLLL, iconInfo, str, c1180540giX) { // from class: X.0gil
                @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
                public final void LJIIJ(View view) {
                    ImageView imageView;
                    if (view != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_9_res_0x7f0a78f7)) != null) {
                        imageView.setVisibility(8);
                    }
                }

                @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
                public final void LJIIJJI(View view) {
                    ImageView imageView;
                    if (view != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_9_res_0x7f0a78f7)) != null) {
                        imageView.setVisibility(0);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(kevaLIZLLL, iconInfo, str, c1180540giX);
                    Intrinsics.checkNotNullParameter(kevaLIZLLL, "keva");
                    Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
                    Intrinsics.checkNotNullParameter(c1180540giX, "tabGuideViewModel");
                }
            };
        }
        if (type == TabGuideType.NUMBER_DOT.getValue()) {
            return new BaseTabGuide(kevaLIZLLL, iconInfo, str, c1180540giX) { // from class: X.0gid
                @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
                public final boolean LIZJ() {
                    String text = this.LIZIZ.getText();
                    if (text == null || text.length() != 0) {
                        return true;
                    }
                    TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
                    IconInfo iconInfo2 = this.LIZIZ;
                    String str2 = this.LIZJ;
                    tabGuideMobHelper.getClass();
                    TabGuideMobHelper.LIZIZ(iconInfo2, str2, "invalid_params");
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
                public final void LJIIJ(View view) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0c__res_0x7f0aabe8)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                }

                @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
                public final void LJIIJJI(View view) {
                    TextView textView;
                    if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0c__res_0x7f0aabe8)) != null) {
                        textView.setEllipsize(null);
                        String text = this.LIZIZ.getText();
                        Intrinsics.checkNotNull(text);
                        try {
                            if (Integer.parseInt(text) > 99) {
                                text = "99+";
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.tab6.num3", "prnum", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        textView.setText(text);
                        textView.setVisibility(0);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(kevaLIZLLL, iconInfo, str, c1180540giX);
                    Intrinsics.checkNotNullParameter(kevaLIZLLL, "keva");
                    Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
                    Intrinsics.checkNotNullParameter(c1180540giX, "tabGuideViewModel");
                }
            };
        }
        if (type == TabGuideType.TEXT_DOT.getValue()) {
            return new BaseTabGuide(kevaLIZLLL, iconInfo, str, c1180540giX) { // from class: X.0gib
                @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
                public final boolean LIZJ() {
                    String text = this.LIZIZ.getText();
                    if (text == null || text.length() != 0) {
                        return true;
                    }
                    TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
                    IconInfo iconInfo2 = this.LIZIZ;
                    String str2 = this.LIZJ;
                    tabGuideMobHelper.getClass();
                    TabGuideMobHelper.LIZIZ(iconInfo2, str2, "invalid_params");
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
                public final void LJIIJ(View view) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0c__res_0x7f0aabe8)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                }

                @Override // com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide
                public final void LJIIJJI(View view) {
                    TextView textView;
                    if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0c__res_0x7f0aabe8)) != null) {
                        textView.setText(this.LIZIZ.getText());
                        textView.setVisibility(0);
                        if (Intrinsics.areEqual(textView.getTag(), "commodity") && LargeFontModeService.LIZ().isLargeFontMode()) {
                            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(kevaLIZLLL, iconInfo, str, c1180540giX);
                    Intrinsics.checkNotNullParameter(kevaLIZLLL, "keva");
                    Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
                    Intrinsics.checkNotNullParameter(c1180540giX, "tabGuideViewModel");
                }
            };
        }
        if (type == TabGuideType.BUBBLE.getValue()) {
            return new C1180570gia(kevaLIZLLL, iconInfo, str, c1180540giX, fragmentActivity);
        }
        return null;
    }

    public static void LJIIIZ(IconInfo iconInfo, String str, DmtTabLayout.Tab tab, FragmentActivity fragmentActivity) {
        IconInfo iconInfoClone;
        if (tab == null || iconInfo == null || fragmentActivity == null || iconInfo.getTabType() == null) {
            return;
        }
        C1180540giX c1180540giX = (C1180540giX) ViewModelProviders.of(fragmentActivity).get(C1180540giX.class);
        C1178320gex c1178320gex = (C1178320gex) ViewModelProviders.of(fragmentActivity).get(C1178320gex.class);
        List<TabFeedModel> listM9 = C1163990gHq.LIZ(fragmentActivity).m9();
        BaseTabGuide baseTabGuideLIZ = LIZ(iconInfo, str, fragmentActivity, c1180540giX);
        if (baseTabGuideLIZ == null) {
            return;
        }
        DemotionInfo demotionInfo = iconInfo.getDemotionInfo();
        if (baseTabGuideLIZ.LJIIL() && demotionInfo != null) {
            iconInfoClone = iconInfo.clone();
            iconInfoClone.setType(demotionInfo.getType());
            iconInfoClone.setText(demotionInfo.getText());
            iconInfoClone.setIconUrl(demotionInfo.getIconUrl());
            iconInfoClone.setClickable(demotionInfo.getClickable());
            baseTabGuideLIZ = LIZ(iconInfoClone, str, fragmentActivity, c1180540giX);
            if (baseTabGuideLIZ == null) {
                return;
            }
        } else {
            iconInfoClone = iconInfo;
        }
        Set<Integer> currentExitIdList = LIZ;
        Intrinsics.checkNotNullExpressionValue(currentExitIdList, "currentExitIdList");
        if (!baseTabGuideLIZ.ff(listM9, currentExitIdList)) {
            LIZLLL(iconInfo.getFromCommodityCenter()).storeString("exit_id_list", GsonProtectorUtils.toJson((Gson) LIZJ.getValue(), currentExitIdList));
            return;
        }
        c1178320gex.Yk1(iconInfoClone);
        if (c1180540giX.g.get(iconInfo.getTabType()) == null) {
            Map<String, List<InterfaceC1174880gZP>> map = c1180540giX.g;
            Intrinsics.checkNotNullExpressionValue(map, "<get-currentShowGuide>(...)");
            map.put(iconInfo.getTabType(), Collections.synchronizedList(new ArrayList()));
        }
        baseTabGuideLIZ.df(fragmentActivity, tab, c1180540giX.b);
        List<InterfaceC1174880gZP> list = c1180540giX.g.get(iconInfo.getTabType());
        if (list != null) {
            list.add(baseTabGuideLIZ);
        }
    }
}
