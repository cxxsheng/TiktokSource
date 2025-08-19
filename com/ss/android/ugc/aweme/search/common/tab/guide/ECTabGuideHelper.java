package com.ss.android.ugc.aweme.search.common.tab.guide;

import X.C0YNH;
import X.C1178320gex;
import X.C1180540giX;
import X.InterfaceC1174880gZP;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager;
import com.ss.android.ugc.aweme.search.tabguide.BaseTabGuide;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper;
import com.ss.android.ugc.aweme.search.tabguide.model.DemotionInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.TabGuideType;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class ECTabGuideHelper {
    public static final Set<Integer> LIZ = Collections.synchronizedSet(new LinkedHashSet());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(692));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(690));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(691));

    public static List LIZIZ() {
        try {
            String string = ((Keva) LIZLLL.getValue()).getString("exit_id_list", "");
            if (Intrinsics.areEqual(string, "")) {
                return new ArrayList();
            }
            Gson gson = (Gson) LIZJ.getValue();
            Intrinsics.checkNotNull(string);
            Object objFromJson = gson.fromJson(string, List.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.tab.gu.ect7", "gexiidliinn", "java/lang/Exception", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static boolean LIZJ(String tabType, C1180540giX tabGuideViewModel) {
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

    public static BaseTabGuide LIZ(final C1180540giX c1180540giX, final IconInfo iconInfo, final String str) {
        int type = iconInfo.getType();
        if (type == TabGuideType.NORMAL_DOT.getValue()) {
            final Keva keva = (Keva) LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(keva, "<get-keva>(...)");
            return new BaseTabGuide(keva, iconInfo, str, c1180540giX) { // from class: X.0gim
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
                    super(keva, iconInfo, str, c1180540giX);
                    Intrinsics.checkNotNullParameter(keva, "keva");
                    Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
                    Intrinsics.checkNotNullParameter(c1180540giX, "tabGuideViewModel");
                }
            };
        }
        if (type == TabGuideType.NUMBER_DOT.getValue()) {
            final Keva keva2 = (Keva) LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(keva2, "<get-keva>(...)");
            return new BaseTabGuide(keva2, iconInfo, str, c1180540giX) { // from class: X.0gim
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
                    super(keva2, iconInfo, str, c1180540giX);
                    Intrinsics.checkNotNullParameter(keva2, "keva");
                    Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
                    Intrinsics.checkNotNullParameter(c1180540giX, "tabGuideViewModel");
                }
            };
        }
        if (type == TabGuideType.TEXT_DOT.getValue()) {
            final Keva keva3 = (Keva) LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(keva3, "<get-keva>(...)");
            return new BaseTabGuide(keva3, iconInfo, str, c1180540giX) { // from class: X.0gic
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
                        if (LargeFontModeService.LIZ().isLargeFontMode()) {
                            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(keva3, iconInfo, str, c1180540giX);
                    Intrinsics.checkNotNullParameter(keva3, "keva");
                    Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
                    Intrinsics.checkNotNullParameter(c1180540giX, "tabGuideViewModel");
                }
            };
        }
        return null;
    }

    public static void LIZLLL(IconInfo iconInfo, String str, DmtTabLayout.Tab tab, FragmentActivity fragmentActivity, Fragment fragment) {
        List<TabFeedModel> listM9;
        IconInfo iconInfoClone;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (tab == null || fragmentActivity == null || iconInfo.getTabType() == null) {
            return;
        }
        C1180540giX c1180540giX = (C1180540giX) ViewModelProviders.of(fragmentActivity).get(C1180540giX.class);
        C1178320gex c1178320gex = (C1178320gex) ViewModelProviders.of(fragmentActivity).get(C1178320gex.class);
        ECTabFeedManager eCTabFeedManagerLIZ = C0YNH.LIZ(fragment);
        Integer numValueOf = null;
        if (eCTabFeedManagerLIZ != null) {
            listM9 = eCTabFeedManagerLIZ.m9();
        } else {
            listM9 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showTabGuide tabFeedList size == ");
        if (listM9 != null) {
            numValueOf = Integer.valueOf(listM9.size());
        }
        sb.append(numValueOf);
        Logger.d("ECSearchTabDot", StringBuilderCache.release(sb));
        BaseTabGuide baseTabGuideLIZ = LIZ(c1180540giX, iconInfo, str);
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
            baseTabGuideLIZ = LIZ(c1180540giX, iconInfoClone, str);
            if (baseTabGuideLIZ == null) {
                return;
            }
        } else {
            iconInfoClone = iconInfo;
        }
        Set<Integer> currentExitIdList = LIZ;
        Intrinsics.checkNotNullExpressionValue(currentExitIdList, "currentExitIdList");
        if (!baseTabGuideLIZ.ff(listM9, currentExitIdList)) {
            ((Keva) LIZLLL.getValue()).storeString("exit_id_list", GsonProtectorUtils.toJson((Gson) LIZJ.getValue(), currentExitIdList));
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
