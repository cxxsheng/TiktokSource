package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle;

import X.AbstractC1371610lgi;
import X.AbstractC2274651Dts;
import X.AbstractViewOnClickListenerC769810U1o;
import X.C0R66;
import X.C0T3C;
import X.C1323204zr;
import X.C1360230lOM;
import X.C1360240lON;
import X.C1360270lOQ;
import X.C1368605Hd;
import X.C1371290lgC;
import X.C1371380lgL;
import X.C1371430lgQ;
import X.C1371550lgc;
import X.C1CUO;
import X.C643302We;
import X.C643502Wg;
import X.C643702Wi;
import X.C643902Wk;
import X.C680150QfK;
import X.C680170QfM;
import X.C765800TuB;
import X.C769870U1u;
import X.InterfaceC1359850lNk;
import X.InterfaceC1371310lgE;
import X.InterfaceC1372180lhd;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.transition.Slide;
import android.transition.TransitionManager;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.NoScrollViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ui.ScenePageAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontDrawableConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.aweme.experiment.RecentUseExp;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextStyleScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.rectitle.RecTitleScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.model.RecentUseViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes24.dex */
public final class NewTextScene extends AbstractViewOnClickListenerC769810U1o {
    public static final /* synthetic */ KProperty<Object>[] E;
    public final Function2<RecCoverTitleBean, Boolean, Unit> A;
    public View B;
    public View C;
    public ColorSelectLayout D;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f12447t;
    public C1360230lOM u;
    public RecentUseViewModel v;
    public TextView w;
    public TextView x;
    public TextView y;
    public C1368605Hd z;

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final int LLJJIJIL() {
        return R.layout.__res_0x7f0d2d6e;
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final int LLJLLL() {
        return R.layout.__res_0x7f0d012f;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewTextScene.class, "params", "getParams()Lcom/ss/android/ugc/aweme/shortvideo/newcover/NCChooseEditActivityParams;", 0);
        Reflection.property1(propertyReference1Impl);
        E = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final void LLJLLIL() {
        super.LLJLLIL();
        View view = this.B;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.C;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    public final String LLLIILIL() {
        DuxTabLayout.Tab tabLJIIJ;
        DuxTabLayout duxTabLayout = this.g;
        if (duxTabLayout != null) {
            int selectedTabPosition = duxTabLayout.getSelectedTabPosition();
            DuxTabLayout duxTabLayout2 = this.g;
            if (duxTabLayout2 != null && (tabLJIIJ = duxTabLayout2.LJIIJ(selectedTabPosition)) != null) {
                return String.valueOf(tabLJIIJ.LIZJ);
            }
        }
        return "";
    }

    public final void LLLILZJ() {
        ViewGroup viewGroup;
        View viewLLJJJIL = LLJJJIL();
        if ((viewLLJJJIL instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLLJJJIL) != null) {
            TransitionManager.beginDelayedTransition(viewGroup, new Slide(5));
        }
    }

    public final void LLLIZZ() {
        TextTemplateEffectHelper textTemplateEffectHelperLIZLLL;
        EffectTextViewModel effectTextViewModel;
        MutableLiveData<C1360270lOQ> mutableLiveData;
        C1360270lOQ value;
        EffectTextManager effectTextManager = this.n;
        if (effectTextManager != null && (effectTextViewModel = effectTextManager.c) != null && (mutableLiveData = effectTextViewModel.i) != null && (value = mutableLiveData.getValue()) != null) {
            LLLJIL(value);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NewTextScene$requestCategoryData$1(this, null), 2, null);
        EffectTextManager effectTextManager2 = this.n;
        if (effectTextManager2 == null || (textTemplateEffectHelperLIZLLL = effectTextManager2.LIZLLL()) == null) {
            return;
        }
        textTemplateEffectHelperLIZLLL.LJII(AFLambdaS387S0000000_29.get$arr$(176), new ALambdaS893S0100000_9(this, 523));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTextScene(ObjectContainer objectContainer) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.f12447t = C680170QfM.LIZ(this.a, NCChooseEditActivityParams.class);
        this.A = new ALambdaS955S0100000_18(this, 3);
    }

    public final void LLLJIL(C1360270lOQ c1360270lOQ) {
        EffectTextViewModel effectTextViewModel;
        MutableLiveData<C1360270lOQ> mutableLiveData;
        if (c1360270lOQ == null) {
            return;
        }
        EffectTextManager effectTextManager = this.n;
        if (effectTextManager != null && (effectTextViewModel = effectTextManager.c) != null && (mutableLiveData = effectTextViewModel.i) != null) {
            mutableLiveData.setValue(c1360270lOQ);
        }
        C1360230lOM c1360230lOM = this.u;
        if (c1360230lOM != null) {
            c1360230lOM.LLLLIL(c1360270lOQ);
        }
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final void LLJZIJLIL(String content) {
        int i;
        Intrinsics.checkNotNullParameter(content, "content");
        if (content.length() == 0) {
            TextView textView = this.y;
            if (textView != null) {
                textView.setText("0/20");
            }
        } else {
            TextView textView2 = this.y;
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C769870U1u.LIZ(content));
                sb.append("/20");
                textView2.setText(StringBuilderCache.release(sb));
            }
        }
        C1368605Hd c1368605Hd = this.z;
        if (c1368605Hd != null && (i = c1368605Hd.e) != -1) {
            c1368605Hd.e = -1;
            c1368605Hd.notifyItemChanged(i);
        }
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final void LLJJJ(DuxTabLayout duxTabLayout) {
        Intrinsics.checkNotNullParameter(duxTabLayout, "duxTabLayout");
        DuxTabLayout.Tab tabLJIIJJI = duxTabLayout.LJIIJJI(-1);
        tabLJIIJJI.setTag(0);
        tabLJIIJJI.LIZIZ(R.string.__res_0x7f11719f);
        duxTabLayout.LIZJ(tabLJIIJJI, 0, true);
        DuxTabLayout.Tab tabLJIIJJI2 = duxTabLayout.LJIIJJI(-1);
        tabLJIIJJI2.setTag(1);
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            tabLJIIJJI2.LIZIZ(R.string.__res_0x7f11719c);
        } else {
            tabLJIIJJI2.LIZIZ(R.string.__res_0x7f11719d);
        }
        duxTabLayout.LIZJ(tabLJIIJJI2, 1, false);
        duxTabLayout.LIZIZ(new C1CUO() { // from class: X.0lfJ
            @Override // X.C1CUO
            public final void LIZ(DuxTabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // X.C1CUO
            public final void LIZIZ(DuxTabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // X.C1CUO
            public final void LIZJ(DuxTabLayout.Tab tab) throws Resources.NotFoundException {
                int iIntValue;
                Integer num;
                Intrinsics.checkNotNullParameter(tab, "tab");
                NoScrollViewPager noScrollViewPager = this.LIZ.c;
                if (noScrollViewPager != null) {
                    Object tag = tab.getTag();
                    if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    noScrollViewPager.setCurrentItem(iIntValue);
                }
            }
        });
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final void LLLII(String str) {
        super.LLLII(str);
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, getString(R.string.__res_0x7f1120c3))) {
            TextView textView = this.x;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C769870U1u.LIZ(str));
                sb.append("/20");
                textView.setText(StringBuilderCache.release(sb));
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                return;
            }
            return;
        }
        TextView textView3 = this.x;
        if (textView3 != null) {
            textView3.setText("0/20");
        }
        TextView textView4 = this.d;
        if (textView4 == null) {
            return;
        }
        textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#89FFFFFF"));
    }

    public final void LLLILZLLLI(PanelInfoModel panelInfoModel) {
        C1360270lOQ c1360270lOQ;
        TextTemplateEffectHelper textTemplateEffectHelperLIZLLL;
        List<Effect> list;
        List<Effect> listEmptyList;
        DuxTabLayout.Tab tabLJIIJ;
        if (RecentUseExp.LIZ()) {
            DuxTabLayout duxTabLayout = this.g;
            Object tag = null;
            if (duxTabLayout != null && (tabLJIIJ = duxTabLayout.LJIIJ(duxTabLayout.getSelectedTabPosition())) != null) {
                tag = tabLJIIJ.getTag();
            }
            if (!Intrinsics.areEqual(tag, "hot")) {
                return;
            }
        }
        List<EffectCategoryModel> categoryList = panelInfoModel.getCategoryList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categoryList, 10));
        Iterator<T> it = categoryList.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1360270lOQ((EffectCategoryModel) it.next(), new ArrayList()));
        }
        C1360270lOQ c1360270lOQ2 = (C1360270lOQ) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (c1360270lOQ2 != null && (list = c1360270lOQ2.LIZIZ) != null) {
            CategoryEffectModel categoryEffectModel = panelInfoModel.getCategoryEffectModel();
            if (categoryEffectModel == null || (listEmptyList = categoryEffectModel.getEffects()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            list.addAll(listEmptyList);
        }
        if ((!arrayList.isEmpty()) && (c1360270lOQ = (C1360270lOQ) arrayList.get(0)) != null) {
            if (c1360270lOQ.LIZIZ.isEmpty()) {
                EffectTextManager effectTextManager = this.n;
                if (effectTextManager != null && (textTemplateEffectHelperLIZLLL = effectTextManager.LIZLLL()) != null) {
                    TextTemplateEffectHelper.LJFF(textTemplateEffectHelperLIZLLL, c1360270lOQ.LIZ.getKey(), AFLambdaS387S0000000_29.get$arr$(177), new ALambdaS502S0200000_29(c1360270lOQ, this, 65));
                    return;
                }
                return;
            }
            LLLJIL(c1360270lOQ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    public final void LLLJL(PanelInfoModel panelInfoModel) {
        ?? arrayList;
        List<Effect> effects;
        List<Effect> list;
        List<Effect> listEmptyList;
        if (panelInfoModel == null) {
            return;
        }
        if (panelInfoModel.getCategoryList().isEmpty()) {
            arrayList = CollectionsKt__CollectionsJVMKt.listOf(new C1360270lOQ(new EffectCategoryModel("", "最近使用", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList()), new ArrayList()));
        } else {
            List<EffectCategoryModel> categoryList = panelInfoModel.getCategoryList();
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categoryList, 10));
            Iterator it = categoryList.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1360270lOQ((EffectCategoryModel) it.next(), new ArrayList()));
            }
        }
        C1360270lOQ c1360270lOQ = (C1360270lOQ) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (c1360270lOQ != null && (list = c1360270lOQ.LIZIZ) != null) {
            CategoryEffectModel categoryEffectModel = panelInfoModel.getCategoryEffectModel();
            if (categoryEffectModel == null || (listEmptyList = categoryEffectModel.getEffects()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            list.addAll(listEmptyList);
        }
        CategoryEffectModel categoryEffectModel2 = panelInfoModel.getCategoryEffectModel();
        if (categoryEffectModel2 != null && (effects = categoryEffectModel2.getEffects()) != null && !effects.isEmpty()) {
            C1360230lOM c1360230lOM = this.u;
            if (c1360230lOM != null) {
                c1360230lOM.LLLLIL((C1360270lOQ) arrayList.get(0));
            }
            TextView textView = this.w;
            if (textView != null) {
                ViewExtensionsKt.makeGone(textView);
                return;
            }
            return;
        }
        C1360230lOM c1360230lOM2 = this.u;
        if (c1360230lOM2 != null) {
            ((ArrayList) c1360230lOM2.e).clear();
            c1360230lOM2.notifyDataSetChanged();
        }
        TextView textView2 = this.w;
        if (textView2 == null) {
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(textView2);
    }

    public static void LLLILZ(C1371290lgC c1371290lgC, boolean z) {
        ViewGroup viewGroup;
        List<View> list;
        ViewGroup viewGroup2;
        List listTake;
        List list2;
        Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.take(new C643302We(c1371290lgC), 1)));
        View view = null;
        if ((objFirst instanceof ViewGroup) && (viewGroup2 = (ViewGroup) objFirst) != null && (listTake = CollectionsKt___CollectionsKt.take(new C643502Wg(viewGroup2), 1)) != null && (list2 = CollectionsKt___CollectionsKt.toList(listTake)) != null) {
            view = (View) CollectionsKt___CollectionsKt.first(list2);
        }
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (list = CollectionsKt___CollectionsKt.toList(new C643702Wi(viewGroup))) != null) {
            for (View view2 : list) {
                if (view2 instanceof C1371430lgQ) {
                    Object objFirst2 = CollectionsKt___CollectionsKt.first((List<? extends Object>) CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.take(new C643902Wk((ViewGroup) view2), 1)));
                    if ((objFirst2 instanceof RelativeLayout) && objFirst2 != null) {
                        view2.setEnabled(z);
                    }
                }
            }
        }
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o, com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        EffectTextViewModel effectTextViewModel;
        String strLIZIZ;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ColorSelectLayout colorSelectLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup viewGroup;
        EffectTextViewModel effectTextViewModel2;
        MutableLiveData<AbstractC1371610lgi> mutableLiveData;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Flow flowOnEach;
        EffectTextViewModel effectTextViewModel3;
        SharedFlow<C1371380lgL> sharedFlow;
        Flow flowOnEach2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        EffectTextViewModel effectTextViewModel4;
        SharedFlow<Integer> sharedFlow2;
        Flow flowOnEach3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        RecyclerView recyclerView;
        ComponentActivity componentActivity;
        EffectTextViewModel effectTextViewModel5;
        MutableLiveData<List<RecCoverTitleBean>> mutableLiveData2;
        EffectTextViewModel effectTextViewModel6;
        EffectTextViewModel effectTextViewModel7;
        String str2;
        MutableLiveData<AbstractC1371610lgi> mutableLiveData3;
        AbstractC1371610lgi value;
        NextLiveData<PanelInfoModel> nextLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ee_res_0x7f0aac16);
        if (RecentUseExp.LIZ()) {
            DuxTabLayout duxTabLayout = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z___res_0x7f0aab45);
            if (duxTabLayout != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTabLayout);
                duxTabLayout.LJIILIIL();
                DuxTabLayout.Tab tabLJIIJJI = duxTabLayout.LJIIJJI(-1);
                tabLJIIJJI.setTag("recent_use");
                tabLJIIJJI.LIZIZ(R.string.__res_0x7f1171a2);
                duxTabLayout.LIZJ(tabLJIIJJI, 0, false);
                DuxTabLayout.Tab tabLJIIJJI2 = duxTabLayout.LJIIJJI(-1);
                tabLJIIJJI2.setTag("hot");
                tabLJIIJJI2.LIZIZ(R.string.__res_0x7f1171a1);
                duxTabLayout.LIZJ(tabLJIIJJI2, 1, true);
                duxTabLayout.LIZIZ(new C1CUO() { // from class: X.0lfM
                    @Override // X.C1CUO
                    public final void LIZ(DuxTabLayout.Tab tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                    }

                    @Override // X.C1CUO
                    public final void LIZIZ(DuxTabLayout.Tab tab) {
                        Intrinsics.checkNotNullParameter(tab, "tab");
                    }

                    @Override // X.C1CUO
                    public final void LIZJ(DuxTabLayout.Tab tab) {
                        NextLiveData<PanelInfoModel> nextLiveData2;
                        PanelInfoModel value2;
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        TextView textView2 = this.LIZ.w;
                        if (textView2 != null) {
                            ViewExtensionsKt.makeGone(textView2);
                        }
                        this.LIZ.LLJLIL().LJJ(String.valueOf(tab.LIZJ), "click");
                        if (Intrinsics.areEqual(tab.getTag(), "recent_use")) {
                            RecentUseViewModel recentUseViewModel = this.LIZ.v;
                            if (recentUseViewModel != null && (nextLiveData2 = recentUseViewModel.f) != null && (value2 = nextLiveData2.getValue()) != null) {
                                this.LIZ.LLLJL(value2);
                                return;
                            }
                            C1360230lOM c1360230lOM = this.LIZ.u;
                            if (c1360230lOM == null) {
                                return;
                            }
                            ((ArrayList) c1360230lOM.e).clear();
                            int i = 0;
                            do {
                                ((ArrayList) c1360230lOM.e).add(new C1359920lNr(new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null), null, true));
                                i++;
                            } while (i < 8);
                            c1360230lOM.notifyDataSetChanged();
                            return;
                        }
                        if (!Intrinsics.areEqual(tab.getTag(), "hot")) {
                            return;
                        }
                        this.LIZ.LLLIZZ();
                    }
                });
            } else {
                duxTabLayout = null;
            }
            this.g = duxTabLayout;
            if (duxTabLayout != null) {
                duxTabLayout.setVisibility(0);
            }
            LLJLIL().LJJ(LLLIILIL(), "default");
            this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_d_res_0x7f0aab22);
            ViewGroup.LayoutParams layoutParams = recyclerView2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 61.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, layoutParams);
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            RecentUseViewModel recentUseViewModel = (RecentUseViewModel) ViewModelProviders.of((FragmentActivity) activity).get(RecentUseViewModel.class);
            this.v = recentUseViewModel;
            if (recentUseViewModel != null) {
                recentUseViewModel.Yk1();
            }
            RecentUseViewModel recentUseViewModel2 = this.v;
            if (recentUseViewModel2 != null && (nextLiveData = recentUseViewModel2.f) != null) {
                Activity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                nextLiveData.observe((androidx.core.app.ComponentActivity) activity2, new C1323204zr(new ALambdaS913S0100000_29(this, 501)), true);
            }
            str = "new_text_scene";
        } else {
            str = "";
        }
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0a7_res_0x7f0aab91);
        recyclerView2.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
        EffectTextManager effectTextManager = this.n;
        if (effectTextManager != null) {
            effectTextViewModel = effectTextManager.c;
        } else {
            effectTextViewModel = null;
        }
        C1360230lOM c1360230lOM = new C1360230lOM(effectTextViewModel, str);
        c1360230lOM.c = new InterfaceC1359850lNk() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextScene$onViewCreated$2$1$1
            @Override // X.InterfaceC1359850lNk
            public final void LIZ() {
                EffectTextManager effectTextManager2 = this.n;
                if (effectTextManager2 != null) {
                    effectTextManager2.LIZ();
                }
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlin.jvm.internal.ALambdaS502S0200000_29] */
            @Override // X.InterfaceC1359850lNk
            public final void LIZIZ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                if (NoDoubleClickUtils.LIZ(recyclerView2, 500L)) {
                    return;
                }
                if (C1360240lON.LIZ(effect)) {
                    C1360230lOM c1360230lOM2 = this.u;
                    if (c1360230lOM2 != null) {
                        c1360230lOM2.f = true;
                    }
                } else {
                    C1360230lOM c1360230lOM3 = this.u;
                    if (c1360230lOM3 != null) {
                        c1360230lOM3.f = false;
                    }
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = new ALambdaS502S0200000_29(this, effect, 64);
                NewTextScene newTextScene = this;
                EffectTextManager effectTextManager2 = newTextScene.n;
                if (effectTextManager2 != null) {
                    effectTextManager2.LJFF(newTextScene.LLLIILIL(), new ALambdaS502S0200000_29(this, (NewTextScene) objectRef, (Ref.ObjectRef<Function1<C1371550lgc, Unit>>) 63), effect);
                }
            }
        };
        EffectTextManager effectTextManager2 = this.n;
        if (effectTextManager2 != null) {
            EffectTextViewModel effectTextViewModel8 = effectTextManager2.c;
            if (effectTextViewModel8 != null && (mutableLiveData3 = effectTextViewModel8.j) != null && (value = mutableLiveData3.getValue()) != null) {
                str2 = value.LIZ;
            } else {
                str2 = null;
            }
            strLIZIZ = EffectTextManager.LIZIZ(str2);
        } else {
            strLIZIZ = null;
        }
        c1360230lOM.LLLLJI(strLIZIZ);
        this.u = c1360230lOM;
        EffectTextManager effectTextManager3 = this.n;
        if (effectTextManager3 != null && (effectTextViewModel7 = effectTextManager3.c) != null) {
            MutableLiveData<AbstractC1371610lgi> mutableLiveData4 = effectTextViewModel7.j;
            Activity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveData4.observe(C0R66.LJI(recyclerView2, (ComponentActivity) activity3), new C1323204zr(new ALambdaS913S0100000_29(this, 502)));
        }
        recyclerView2.setAdapter(this.u);
        recyclerView2.setItemViewCacheSize(5);
        recyclerView2.setRecycledViewPool(new RecyclerView.RecycledViewPool());
        recyclerView2.setHasFixedSize(true);
        LLLIZZ();
        View viewLLJJJIL = LLJJJIL();
        if (viewLLJJJIL != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJJJIL, R.id._0a7_res_0x7f0aab91);
        } else {
            textView = null;
        }
        this.y = textView;
        if (textView != null) {
            textView.setText("0/20");
        }
        View viewLLJJJIL2 = LLJJJIL();
        if (viewLLJJJIL2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJJJIL2, R.id.z_t_res_0x7f0aab32);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View viewLLJJJIL3 = LLJJJIL();
        if (viewLLJJJIL3 != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJJJIL3, R.id.vmx)) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1368605Hd c1368605Hd = new C1368605Hd(context, this.A);
            recyclerView.setAdapter(c1368605Hd);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05XV
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    Context context2 = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    outRect.left = (int) UIUtils.dip2Px(context2, 8.0f);
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null && (itemCount = adapter.getItemCount()) != 0 && childAdapterPosition == itemCount) {
                        outRect.right = C0SOF.LIZ(16);
                    }
                    outRect.top = C0SOF.LIZ(6);
                }
            });
            this.z = c1368605Hd;
            EffectTextManager effectTextManager4 = this.n;
            if (effectTextManager4 != null && (effectTextViewModel6 = effectTextManager4.c) != null) {
                c1368605Hd.f = new ALambdaS913S0100000_29(effectTextViewModel6, LivePhotoEditExperiments.DEFAULT);
            }
            Activity activity4 = getActivity();
            if ((activity4 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activity4) != null) {
                LifecycleOwner lifecycleOwnerLIZLLL = C0R66.LIZLLL(recyclerView, componentActivity);
                EffectTextManager effectTextManager5 = this.n;
                if (effectTextManager5 != null && (effectTextViewModel5 = effectTextManager5.c) != null && (mutableLiveData2 = effectTextViewModel5.f) != null) {
                    mutableLiveData2.observe(lifecycleOwnerLIZLLL, new C1323204zr(new ALambdaS502S0200000_29(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 61)));
                }
            }
        }
        View viewLLJJJIL4 = LLJJJIL();
        if (viewLLJJJIL4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJJJIL4, R.id.d8b);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewLLJJJIL5 = LLJJJIL();
        if (viewLLJJJIL5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJJJIL5, R.id.d7_)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS40S0100000_2(this, 3922));
        }
        View viewLLJJJIL6 = LLJJJIL();
        if (viewLLJJJIL6 != null) {
            colorSelectLayout = (ColorSelectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJJJIL6, R.id.d7__res_0x7f0a1f80);
        } else {
            colorSelectLayout = null;
        }
        this.D = colorSelectLayout;
        if (colorSelectLayout != null) {
            colorSelectLayout.setDefault(-1);
        }
        ColorSelectLayout colorSelectLayout2 = this.D;
        if (colorSelectLayout2 != null) {
            colorSelectLayout2.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0lfN
                @Override // X.InterfaceC1372180lhd
                public final void LIZ(int i) {
                    EffectTextViewModel effectTextViewModel9;
                    EffectTextManager effectTextManager6 = this.LIZ.n;
                    if (effectTextManager6 != null && (effectTextViewModel9 = effectTextManager6.c) != null) {
                        effectTextViewModel9.Yk1(i);
                    }
                }
            });
        }
        EffectTextManager effectTextManager6 = this.n;
        if (effectTextManager6 != null && (effectTextViewModel4 = effectTextManager6.c) != null && (sharedFlow2 = effectTextViewModel4.l) != null && (flowOnEach3 = FlowKt.onEach(sharedFlow2, new NewTextScene$initDialogContent$4(this, null))) != null) {
            FlowKt.launchIn(flowOnEach3, LifecycleOwnerKt.getLifecycleScope(this));
        }
        View viewLLJJJIL7 = LLJJJIL();
        if (viewLLJJJIL7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJJJIL7, R.id.d79)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS40S0100000_2(this, 3923));
        }
        View viewLLJJJIL8 = LLJJJIL();
        if (viewLLJJJIL8 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJJJIL8, R.id.jft);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewLLJJJIL9 = LLJJJIL();
        if (viewLLJJJIL9 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJJJIL9, R.id.jfs);
        } else {
            viewGroup = null;
        }
        C1371290lgC c1371290lgCLIZ = C1371290lgC.LIZ(3, getActivity());
        c1371290lgCLIZ.setFontUIConfig(new TextFontTypeLayoutConfig(UtilityKotlinExtentionsKt.getDpInt(64), UtilityKotlinExtentionsKt.getDpInt(28), new TextFontDrawableConfig(-1, 536870911, UtilityKotlinExtentionsKt.getDpInt(2), UtilityKotlinExtentionsKt.getDpInt(8), -1), new TextFontDrawableConfig(889192447, 536870911, 0, UtilityKotlinExtentionsKt.getDpInt(8), -1), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        EffectTextManager effectTextManager7 = this.n;
        if (effectTextManager7 != null && (effectTextViewModel3 = effectTextManager7.c) != null && (sharedFlow = effectTextViewModel3.n) != null && (flowOnEach2 = FlowKt.onEach(sharedFlow, new NewTextScene$initDialogContent$6(this, c1371290lgCLIZ, null))) != null) {
            FlowKt.launchIn(flowOnEach2, LifecycleOwnerKt.getLifecycleScope(this));
        }
        c1371290lgCLIZ.setClickFontStyleListener(new InterfaceC1371310lgE() { // from class: X.0lfW
            @Override // X.InterfaceC1371310lgE
            public final void LIZ(C1371380lgL c1371380lgL) {
                EffectTextViewModel effectTextViewModel9;
                C0T36.LJIIIIZZ().LJIJ(3, c1371380lgL.LJ);
                EffectTextManager effectTextManager8 = this.LIZ.n;
                if (effectTextManager8 != null && (effectTextViewModel9 = effectTextManager8.c) != null) {
                    Intrinsics.checkNotNull(c1371380lgL);
                    effectTextViewModel9.Zk1(c1371380lgL);
                }
            }
        });
        if (viewGroup != null) {
            viewGroup.addView(c1371290lgCLIZ);
        }
        MutableSharedFlow<Unit> mutableSharedFlow = C0T3C.LIZIZ().LIZIZ;
        if (mutableSharedFlow != null && (flowOnEach = FlowKt.onEach(mutableSharedFlow, new NewTextScene$initDialogContent$8(c1371290lgCLIZ, null))) != null) {
            FlowKt.launchIn(flowOnEach, LifecycleOwnerKt.getLifecycleScope(this));
        }
        View viewLLJJJIL10 = LLJJJIL();
        if (viewLLJJJIL10 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJJJIL10, R.id.jfp)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS40S0100000_2(this, 3924));
        }
        View viewLLJJJIL11 = LLJJJIL();
        if (viewLLJJJIL11 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLLJJJIL11, R.id.jfq)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 3921));
        }
        EffectTextManager effectTextManager8 = this.n;
        if (effectTextManager8 != null && (effectTextViewModel2 = effectTextManager8.c) != null && (mutableLiveData = effectTextViewModel2.j) != null) {
            Context context2 = getView().getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveData.observe((androidx.core.app.ComponentActivity) context2, new C1323204zr(new ALambdaS502S0200000_29(c1371290lgCLIZ, this, 62)));
        }
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final ScenePageAdapter LLLIIL(final AbstractC2274651Dts groupScene, final ICoverEditData publishEditModel, final NewCoverMob newCoverMob, final EffectTextManager effectTextManager, final C765800TuB c765800TuB) {
        Intrinsics.checkNotNullParameter(groupScene, "groupScene");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        final NCChooseEditActivityParams nCChooseEditActivityParams = (NCChooseEditActivityParams) this.f12447t.getValue(this, E[0]);
        return new ScenePageAdapter(groupScene, nCChooseEditActivityParams, publishEditModel, newCoverMob, effectTextManager, c765800TuB) { // from class: X.0lfP
            public final NCChooseEditActivityParams a;
            public final ICoverEditData b;
            public final NewCoverMob c;
            public final EffectTextManager d;
            public final C765800TuB e;
            public final Map<Integer, AbstractC2201941Azt> f;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return 2;
            }

            @Override // com.bytedance.scene.ui.ScenePageAdapter
            public final AbstractC2201941Azt getItem(int i) {
                AbstractC2201941Azt recTitleScene;
                if (this.f.containsKey(Integer.valueOf(i))) {
                    Object obj = ((LinkedHashMap) this.f).get(Integer.valueOf(i));
                    Intrinsics.checkNotNull(obj);
                    return (AbstractC2201941Azt) obj;
                }
                if (i == 0) {
                    recTitleScene = new NewTextStyleScene(this.d);
                } else {
                    recTitleScene = new RecTitleScene(this.a, this.b, this.c, this.d, this.e);
                }
                this.f.put(Integer.valueOf(i), recTitleScene);
                return recTitleScene;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(groupScene);
                Intrinsics.checkNotNullParameter(groupScene, "groupScene");
                Intrinsics.checkNotNullParameter(nCChooseEditActivityParams, "params");
                Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
                this.a = nCChooseEditActivityParams;
                this.b = publishEditModel;
                this.c = newCoverMob;
                this.d = effectTextManager;
                this.e = c765800TuB;
                this.f = new LinkedHashMap();
            }
        };
    }
}
