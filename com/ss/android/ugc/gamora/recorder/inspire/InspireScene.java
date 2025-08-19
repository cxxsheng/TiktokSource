package com.ss.android.ugc.gamora.recorder.inspire;

import X.C0A26;
import X.C0GHO;
import X.C0GIK;
import X.C0GO7;
import X.C0GR3;
import X.C0GT8;
import X.C0GWO;
import X.C0GX3;
import X.C0GZU;
import X.C0TIK;
import X.C1364305Fm;
import X.C1373670lk2;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C420340GTl;
import X.C420370GTo;
import X.C423810Gcq;
import X.C423820Gcr;
import X.C423870Gcw;
import X.C676260QXt;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC420390GTq;
import X.InterfaceC680210QfQ;
import X.InterfaceC688550Qss;
import X.InterfaceC744600T2p;
import Y.ACListenerS22S0200000_9;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionUseServerMarkPoint;
import com.ss.android.ugc.aweme.aigc.InspireBottomFusionCreateSwitchComponent;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireTabName;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.rv.CategoryPagerAdapter;
import com.ss.android.ugc.aweme.setting.AigcUgcFusionInspireCardUiOptimize;
import com.ss.android.ugc.aweme.setting.InspirationTabAllMaterialsSupportCollection;
import com.ss.android.ugc.aweme.setting.InspirationTabSupportSearch;
import com.ss.android.ugc.aweme.setting.InspireTabDynamicCoverOptimize;
import com.ss.android.ugc.aweme.setting.RecordInspireFirstLineText;
import com.ss.android.ugc.aweme.setting.RecordInspireOneClickFilmIconType;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayoutOnPageChangeInterceptorListener;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.template.ToolsTemplateServiceImpl;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder;
import com.ss.android.ugc.gamora.recorder.inspire.InspireScene;
import com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS63S0201000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class InspireScene extends UIScene<C0GT8, C420340GTl> implements InterfaceC680210QfQ {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f14002X;
    public SmartCircleImageView A;
    public SmartCircleImageView B;
    public TextView C;
    public TextView D;
    public TextView E;
    public ImageView F;
    public TextView G;
    public ImageView H;
    public ImageView I;

    /* renamed from: J, reason: collision with root package name */
    public ImageView f14003J;
    public LinearLayout K;
    public DmtStatusView L;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> f14004O;
    public final Lazy P;
    public final Function0<InspireCategory> Q;
    public final Function1<Class<? extends InterfaceC383470Ety>, InterfaceC383470Ety> R;
    public final C420370GTo S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public final Lazy W;
    public final ObjectContainer a;
    public final InspireRVFetcher b;
    public final C0GWO c;
    public final C680150QfK d;
    public final C680150QfK e;
    public boolean f;
    public boolean g;
    public final List<Integer> h;
    public Pair<InspireCategory, Long> i;
    public final C680150QfK j;
    public ConstraintLayout k;
    public ViewPager l;

    /* renamed from: m, reason: collision with root package name */
    public StyleTabLayout f14005m;
    public View n;
    public DuxTextView o;
    public View p;
    public SmartCircleImageView q;
    public DuxTextView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public StyleTextView f14006t;
    public DuxTextView u;
    public StyleTextView v;
    public View w;
    public ImageView x;
    public View y;
    public AppBarLayout z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public static boolean LLLIIL() {
        return AigcUgcFusionMainConfig.LIZ();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TabDataStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TabDataStatus[] $VALUES;
        public static final TabDataStatus FAILURE;
        public static final TabDataStatus LOADING;
        public static final TabDataStatus RESET;
        public static final TabDataStatus SUCCESS;

        public static EnumEntries<TabDataStatus> getEntries() {
            return $ENTRIES;
        }

        public static TabDataStatus[] values() {
            return (TabDataStatus[]) $VALUES.clone();
        }

        static {
            TabDataStatus tabDataStatus = new TabDataStatus("LOADING", 0);
            LOADING = tabDataStatus;
            TabDataStatus tabDataStatus2 = new TabDataStatus("SUCCESS", 1);
            SUCCESS = tabDataStatus2;
            TabDataStatus tabDataStatus3 = new TabDataStatus("FAILURE", 2);
            FAILURE = tabDataStatus3;
            TabDataStatus tabDataStatus4 = new TabDataStatus("RESET", 3);
            RESET = tabDataStatus4;
            TabDataStatus[] tabDataStatusArr = {tabDataStatus, tabDataStatus2, tabDataStatus3, tabDataStatus4};
            $VALUES = tabDataStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tabDataStatusArr);
        }

        public static TabDataStatus valueOf(String str) {
            return (TabDataStatus) Enum.valueOf(TabDataStatus.class, str);
        }

        public TabDataStatus(String str, int i) {
        }
    }

    public final InterfaceC420390GTq LLJJL() {
        return (InterfaceC420390GTq) this.j.getValue(this, f14002X[2]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.d.getValue(this, f14002X[0]);
    }

    public final List<InspireCategory> LLJJJIL() {
        return (List) ((Pair) getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireScene$getCategoryList$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GT8) obj).LIZIZ;
            }
        }).getValue()).getSecond();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InspireScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InspireScene.class, "intent", "getIntent()Landroid/content/Intent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InspireScene.class, "inspireLogicApi", "getInspireLogicApi()Lcom/ss/android/ugc/gamora/recorder/inspire/InspireLogicComponentApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        f14002X = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter = this.f14004O;
        if (categoryPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            categoryPagerAdapter = null;
        }
        Iterator it = categoryPagerAdapter.getHolderMap().entrySet().iterator();
        while (it.hasNext()) {
            InspireVideoCoverController inspireVideoCoverController = (InspireVideoCoverController) ((InspirePageItemViewHolder) ((Map.Entry) it.next()).getValue()).LJIILIIL.getValue();
            if (inspireVideoCoverController != null) {
                inspireVideoCoverController.LJI();
            }
        }
        AppBarLayout appBarLayout = this.z;
        if (appBarLayout != null) {
            appBarLayout.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.W.getValue());
        }
    }

    public final void LLJJJ() {
        int size;
        int iIntValue;
        List<String> list = getUiStates().getState().LJI.LIZIZ;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        Integer num = getUiStates().getState().LJI.LIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (size <= 0 && iIntValue <= 0) {
            ImageView imageView = this.F;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView = this.G;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        String string = "";
        if (size > 0) {
            TextView textView2 = this.G;
            if (textView2 != null) {
                if (!AigcUgcFusionUseServerMarkPoint.LIZ()) {
                    string = requireActivity().getString(R.string.__res_0x7f1103d3, Integer.valueOf(size));
                } else {
                    String str = getUiStates().getState().LJI.LIZ;
                    if (str != null) {
                        string = str;
                    }
                }
                textView2.setText(string);
            }
            ImageView imageView2 = this.F;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        } else {
            TextView textView3 = this.G;
            if (textView3 != null) {
                if (!AigcUgcFusionUseServerMarkPoint.LIZ()) {
                    string = requireActivity().getString(R.string.__res_0x7f1103d4);
                } else {
                    String str2 = getUiStates().getState().LJI.LIZ;
                    if (str2 != null) {
                        string = str2;
                    }
                }
                textView3.setText(string);
            }
            ImageView imageView3 = this.F;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        TextView textView4 = this.G;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(0);
    }

    public final void LLJLLIL() {
        AiPortraitModelListResponse aiPortraitModelListResponse = getUiStates().getState().LJFF;
        if (aiPortraitModelListResponse != null && aiPortraitModelListResponse.getStatusCodeImpl() == 0) {
            getUiActions().LJIIJ.invoke();
            return;
        }
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = requireActivity().getString(R.string.__res_0x7f11b48a);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activityRequireActivity, c677850Qbc).show();
        Integer numValueOf = null;
        if (NetworkStateManager.getInstance().LIZ()) {
            LLJJL().Zv0(FetchPortraitScene.InspireTab, null);
        }
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAigcView, multi portrait model is null, status code is ");
        if (aiPortraitModelListResponse != null) {
            numValueOf = Integer.valueOf(aiPortraitModelListResponse.getStatusCodeImpl());
        }
        sb.append(numValueOf);
        ToolsLogUtil.e(c0gik, "InspireScene", StringBuilderCache.release(sb));
    }

    public final void LLJLLL() {
        AiPortraitModelStruct aiPortraitModelStructLIZIZ;
        boolean z;
        AiPortraitUserModelStruct modelInfoImpl;
        List<String> urlListImpl;
        if (LLLIIL()) {
            return;
        }
        AiPortraitModelListResponse aiPortraitModelListResponse = getUiStates().getState().LJFF;
        SmartCircleImageView smartCircleImageView = null;
        if (aiPortraitModelListResponse != null) {
            aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(aiPortraitModelListResponse);
        } else {
            aiPortraitModelStructLIZIZ = null;
        }
        if (aiPortraitModelStructLIZIZ != null && aiPortraitModelStructLIZIZ.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            UrlStruct coverImpl = aiPortraitModelStructLIZIZ.getCoverImpl();
            if (coverImpl != null) {
                urlListImpl = coverImpl.getUrlListImpl();
            } else {
                urlListImpl = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlListImpl));
            SmartCircleImageView smartCircleImageView2 = this.q;
            if (smartCircleImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aigcTopRightView");
                smartCircleImageView2 = null;
            }
            lightenImageRequestBuilderLoad.with(smartCircleImageView2.getContext());
            lightenImageRequestBuilderLoad.callerId("InspireRVAdapter");
            SmartCircleImageView smartCircleImageView3 = this.q;
            if (smartCircleImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aigcTopRightView");
            } else {
                smartCircleImageView = smartCircleImageView3;
            }
            lightenImageRequestBuilderLoad.into(smartCircleImageView);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        if (aiPortraitModelStructLIZIZ != null && aiPortraitModelStructLIZIZ.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitRunning.getValue()) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C0GHO.LIZLLL(Integer.valueOf(aiPortraitModelStructLIZIZ.getModelUserTypeImpl())));
            SmartCircleImageView smartCircleImageView4 = this.q;
            if (smartCircleImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aigcTopRightView");
                smartCircleImageView4 = null;
            }
            lightenImageRequestBuilderLoad2.with(smartCircleImageView4.getContext());
            lightenImageRequestBuilderLoad2.callerId("InspireRVAdapter");
            SmartCircleImageView smartCircleImageView5 = this.q;
            if (smartCircleImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aigcTopRightView");
            } else {
                smartCircleImageView = smartCircleImageView5;
            }
            lightenImageRequestBuilderLoad2.into(smartCircleImageView);
            lightenImageRequestBuilderLoad2.display();
            return;
        }
        AiPortraitModelListResponse aiPortraitModelListResponse2 = getUiStates().getState().LJFF;
        if (aiPortraitModelListResponse2 == null || (modelInfoImpl = aiPortraitModelListResponse2.getModelInfoImpl()) == null || !Intrinsics.areEqual(modelInfoImpl.getHasCreatedModelImpl(), Boolean.TRUE)) {
            return;
        }
        SmartCircleImageView smartCircleImageView6 = this.q;
        if (smartCircleImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aigcTopRightView");
        } else {
            smartCircleImageView = smartCircleImageView6;
        }
        smartCircleImageView.setImageResource(R.drawable.__res_0x7f0804d3);
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        InspireCategory inspireCategory;
        int i;
        InspireVideoCoverController inspireVideoCoverController;
        super.onPause();
        List<InspireCategory> second = getUiStates().getState().LIZIZ.getSecond();
        CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter = null;
        if (second != null) {
            StyleTabLayout styleTabLayout = this.f14005m;
            if (styleTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout = null;
            }
            inspireCategory = (InspireCategory) CollectionsKt___CollectionsKt.getOrNull(second, styleTabLayout.getSelectedTabPosition());
        } else {
            inspireCategory = null;
        }
        if (inspireCategory != null) {
            if (getUiActions().LIZJ.invoke().booleanValue()) {
                i = 2;
            } else if (getUiActions().LIZLLL.invoke().booleanValue()) {
                i = 1;
            } else {
                i = 0;
            }
            LLLIIIIL(inspireCategory, i);
            this.i = TuplesKt.to(null, 0L);
            CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter2 = this.f14004O;
            if (categoryPagerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                categoryPagerAdapter2 = null;
            }
            InspirePageItemViewHolder inspirePageItemViewHolder = (InspirePageItemViewHolder) categoryPagerAdapter2.getHolderMap().get(inspireCategory);
            if (inspirePageItemViewHolder != null && (inspireVideoCoverController = (InspireVideoCoverController) inspirePageItemViewHolder.LJIILIIL.getValue()) != null) {
                inspireVideoCoverController.LIZLLL("scene on_pause");
            }
        }
        if (!InspireTabDynamicCoverOptimize.INSTANCE.getValue()) {
            CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter3 = this.f14004O;
            if (categoryPagerAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            } else {
                categoryPagerAdapter = categoryPagerAdapter3;
            }
            Iterator it = categoryPagerAdapter.getHolderMap().entrySet().iterator();
            while (it.hasNext()) {
                ((InspirePageItemViewHolder) ((Map.Entry) it.next()).getValue()).tryStopCoverAnimation();
            }
        }
        if (LLLIIL()) {
            getUiActions().LJIIIZ.invoke();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        Object orNull;
        super.onStop();
        List<InspireCategory> second = getUiStates().getState().LIZIZ.getSecond();
        if (second != null) {
            StyleTabLayout styleTabLayout = this.f14005m;
            if (styleTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout = null;
            }
            orNull = CollectionsKt___CollectionsKt.getOrNull(second, styleTabLayout.getSelectedTabPosition());
        } else {
            orNull = null;
        }
        if (orNull != null) {
            CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter = this.f14004O;
            if (categoryPagerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                categoryPagerAdapter = null;
            }
            InspirePageItemViewHolder inspirePageItemViewHolder = (InspirePageItemViewHolder) categoryPagerAdapter.getHolderMap().get(orNull);
            if (inspirePageItemViewHolder != null) {
                inspirePageItemViewHolder.clearShownCards();
                InspireVideoCoverController inspireVideoCoverController = (InspireVideoCoverController) inspirePageItemViewHolder.LJIILIIL.getValue();
                if (inspireVideoCoverController != null) {
                    inspireVideoCoverController.LIZLLL("scene on_stop");
                }
            }
        }
        List<InspireCategory> listLLJJJIL = LLJJJIL();
        if (listLLJJJIL != null) {
            for (Object obj : listLLJJJIL) {
                CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter2 = this.f14004O;
                if (categoryPagerAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                    categoryPagerAdapter2 = null;
                }
                InspirePageItemViewHolder inspirePageItemViewHolder2 = (InspirePageItemViewHolder) categoryPagerAdapter2.getHolderMap().get(obj);
                if (inspirePageItemViewHolder2 != null) {
                    inspirePageItemViewHolder2.LJI.getClass();
                }
            }
        }
    }

    public final void LLJZIJLIL() {
        AiPortraitModelStruct aiPortraitModelStructLIZIZ;
        String string;
        AiPortraitModelListResponse aiPortraitModelListResponse = getUiStates().getState().LJFF;
        List<String> urlListImpl = null;
        if (aiPortraitModelListResponse != null) {
            aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(aiPortraitModelListResponse);
        } else {
            aiPortraitModelStructLIZIZ = null;
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (aiPortraitModelStructLIZIZ != null) {
            if (aiPortraitModelStructLIZIZ.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
                TextView textView = this.D;
                if (textView != null) {
                    textView.setText(requireActivity().getString(R.string.__res_0x7f1103d9));
                }
                TextView textView2 = this.E;
                if (textView2 != null) {
                    textView2.setText(requireActivity().getString(R.string.__res_0x7f1103d6));
                }
                ImageView imageView2 = this.f14003J;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                ImageView imageView3 = this.I;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                TextView textView3 = this.C;
                if (textView3 != null) {
                    textView3.setText(requireActivity().getString(R.string.__res_0x7f1103d9));
                }
                UrlStruct coverImpl = aiPortraitModelStructLIZIZ.getCoverImpl();
                if (coverImpl != null) {
                    urlListImpl = coverImpl.getUrlListImpl();
                }
                BaseImageUrlModel baseImageUrlModel = new BaseImageUrlModel(urlListImpl);
                C423870Gcw.LIZIZ(new ALambdaS534S0200000_9(this, baseImageUrlModel, 113), new ALambdaS534S0200000_9(this, baseImageUrlModel, 114), true);
            } else if (aiPortraitModelStructLIZIZ.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitRunning.getValue()) {
                TextView textView4 = this.D;
                if (textView4 != null) {
                    textView4.setText(requireActivity().getString(R.string.__res_0x7f1103da));
                }
                TextView textView5 = this.E;
                if (textView5 != null) {
                    Activity activityRequireActivity = requireActivity();
                    Object[] objArr = new Object[1];
                    Integer numValueOf = Integer.valueOf(aiPortraitModelStructLIZIZ.getWaitingMinutesImpl());
                    if (numValueOf == null) {
                        string = "1 小时";
                    } else {
                        int iIntValue = numValueOf.intValue() % 60;
                        int iIntValue2 = (numValueOf.intValue() / 60) % 24;
                        int iIntValue3 = numValueOf.intValue() / 1440;
                        StringBuilder sb = new StringBuilder();
                        if (iIntValue3 > 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(iIntValue3);
                            sb2.append(" 天 ");
                            sb2.append(iIntValue2);
                            sb2.append(" 小时");
                            sb.append(StringBuilderCache.release(sb2));
                        } else if (iIntValue2 > 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(iIntValue2);
                            sb3.append(" 小时");
                            sb.append(StringBuilderCache.release(sb3));
                        } else if (iIntValue > 0) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(iIntValue);
                            sb4.append(" 分钟");
                            sb.append(StringBuilderCache.release(sb4));
                        }
                        string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    }
                    objArr[0] = string;
                    textView5.setText(activityRequireActivity.getString(R.string.__res_0x7f1103d7, objArr));
                }
                ImageView imageView4 = this.f14003J;
                if (imageView4 != null) {
                    imageView4.setVisibility(0);
                }
                ImageView imageView5 = this.I;
                if (imageView5 != null) {
                    imageView5.setVisibility(0);
                }
                TextView textView6 = this.C;
                if (textView6 != null) {
                    textView6.setText(requireActivity().getString(R.string.__res_0x7f1103da));
                }
                int iLIZLLL = C0GHO.LIZLLL(Integer.valueOf(aiPortraitModelStructLIZIZ.getModelUserTypeImpl()));
                LLJJIJIL(this.B, null, Integer.valueOf(iLIZLLL), false);
                LLJJIJIL(this.A, null, Integer.valueOf(iLIZLLL), false);
            }
        } else {
            C423870Gcw.LIZIZ(new ALambdaS840S0100000_9(this, 579), new ALambdaS840S0100000_9(this, 580), true);
            ImageView imageView6 = this.f14003J;
            if (imageView6 != null) {
                imageView6.setVisibility(8);
            }
            ImageView imageView7 = this.I;
            if (imageView7 != null) {
                imageView7.setVisibility(8);
            }
            TextView textView7 = this.D;
            if (textView7 != null) {
                textView7.setText(requireActivity().getString(R.string.__res_0x7f1103d9));
            }
            TextView textView8 = this.E;
            if (textView8 != null) {
                textView8.setText(requireActivity().getString(R.string.__res_0x7f1103d6));
            }
            TextView textView9 = this.C;
            if (textView9 != null) {
                textView9.setText(requireActivity().getString(R.string.__res_0x7f1103d9));
            }
        }
        LLJJJ();
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        InterfaceC420390GTq interfaceC420390GTqInvoke;
        Function1<? super Integer, Unit> function1;
        InspireCategory inspireCategory;
        super.onResume();
        if (LLLIIL()) {
            getUiActions().LJIIIIZZ.invoke();
        }
        CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter = null;
        if (this.f && !this.g) {
            List<InspireCategory> second = getUiStates().getState().LIZIZ.getSecond();
            if (second != null) {
                StyleTabLayout styleTabLayout = this.f14005m;
                if (styleTabLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    styleTabLayout = null;
                }
                inspireCategory = (InspireCategory) CollectionsKt___CollectionsKt.getOrNull(second, styleTabLayout.getSelectedTabPosition());
            } else {
                inspireCategory = null;
            }
            LLJLIL(inspireCategory);
            if (inspireCategory != null) {
                CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter2 = this.f14004O;
                if (categoryPagerAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                    categoryPagerAdapter2 = null;
                }
                final InspirePageItemViewHolder inspirePageItemViewHolder = (InspirePageItemViewHolder) categoryPagerAdapter2.getHolderMap().get(inspireCategory);
                if (inspirePageItemViewHolder != null) {
                    inspirePageItemViewHolder.triggerMob();
                    RecyclerView recyclerView = inspirePageItemViewHolder.LJFF;
                    if (recyclerView != null) {
                        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0Gcy
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                inspirePageItemViewHolder.LJ("on_resume");
                            }
                        }, 300L);
                    }
                }
            }
        }
        if (this.g) {
            this.g = false;
        }
        boolean zLJJIJIIJIL = C2268221DjV.LIZ().LJJJJLI().LJJIJIIJIL();
        List<InspireCategory> listLLJJJIL = LLJJJIL();
        if (listLLJJJIL != null) {
            for (Object obj : listLLJJJIL) {
                CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter3 = this.f14004O;
                if (categoryPagerAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                    categoryPagerAdapter3 = null;
                }
                InspirePageItemViewHolder inspirePageItemViewHolder2 = (InspirePageItemViewHolder) categoryPagerAdapter3.getHolderMap().get(obj);
                if (inspirePageItemViewHolder2 != null) {
                    InspireRVAdapter inspireRVAdapter = inspirePageItemViewHolder2.LJI;
                    if (inspireRVAdapter.l) {
                        inspireRVAdapter.l = false;
                        int currentDetailItemPosition = ToolsTemplateServiceImpl.LIZ().getCurrentDetailItemPosition();
                        if (currentDetailItemPosition >= 0 && currentDetailItemPosition < inspireRVAdapter.r.LIZJ() && (function1 = inspireRVAdapter.k) != null) {
                            function1.invoke(Integer.valueOf(currentDetailItemPosition));
                        }
                    }
                    if (C2268221DjV.LIZ().LJJJJLI().isCollectionChanged() && (interfaceC420390GTqInvoke = inspireRVAdapter.d.LJIILL.invoke()) != null) {
                        interfaceC420390GTqInvoke.MQ0();
                    }
                    if (InspirationTabAllMaterialsSupportCollection.getEnable() && zLJJIJIIJIL) {
                        inspireRVAdapter.notifyDataSetChanged();
                    }
                }
            }
        }
        C2268221DjV.LIZ().LJJJJLI().LJJIIZI();
        if (!InspireTabDynamicCoverOptimize.INSTANCE.getValue()) {
            CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter4 = this.f14004O;
            if (categoryPagerAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            } else {
                categoryPagerAdapter = categoryPagerAdapter4;
            }
            Iterator it = categoryPagerAdapter.getHolderMap().entrySet().iterator();
            while (it.hasNext()) {
                ((InspirePageItemViewHolder) ((Map.Entry) it.next()).getValue()).tryStartCoverAnimation();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0172  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJIJIIJIL() {
        /*
            Method dump skipped, instructions count: 906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireScene.LLJJIJIIJIL():void");
    }

    public final void LLJLIL(InspireCategory inspireCategory) {
        if (inspireCategory == null) {
            return;
        }
        getUiActions().LJII.invoke(inspireCategory);
        CreativeMonitorExperiment.LJII("enter_inspiration_tab", new ALambdaS482S0200000_9(this, inspireCategory, 274));
        LLLIIIIL(inspireCategory, 3);
    }

    public final void LLL(boolean z) {
        DuxTextView duxTextView = this.r;
        if (duxTextView != null) {
            if (InspirationTabSupportSearch.enable() && z) {
                duxTextView.setVisibility(0);
            } else {
                duxTextView.setVisibility(8);
            }
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0GX3 c0gx3;
        C0GX3 c0gx32;
        super.onActivityCreated(bundle);
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx32 = (C0GX3) componentCallbacks2RequireActivity) != null) {
                c0gx32.LJJLIL(this.S);
                return;
            }
            return;
        }
        Object objLJII = this.a.LJII(null, InterfaceC688550Qss.class);
        if (!(objLJII instanceof C0GX3) || (c0gx3 = (C0GX3) objLJII) == null) {
            return;
        }
        c0gx3.LJJLIL(this.S);
    }

    public final void LLLFF(boolean z) {
        DmtStatusView dmtStatusView = null;
        if (z) {
            StyleTabLayout styleTabLayout = this.f14005m;
            if (styleTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout = null;
            }
            styleTabLayout.setVisibility(8);
            ViewPager viewPager = this.l;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            viewPager.setVisibility(8);
            DmtStatusView dmtStatusView2 = this.L;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showLoading();
            return;
        }
        StyleTabLayout styleTabLayout2 = this.f14005m;
        if (styleTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout2 = null;
        }
        styleTabLayout2.setVisibility(0);
        ViewPager viewPager2 = this.l;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setVisibility(0);
        DmtStatusView dmtStatusView3 = this.L;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView3;
        }
        dmtStatusView.reset(true);
    }

    public final void LLLII(boolean z) {
        DmtStatusView dmtStatusView = null;
        if (z) {
            StyleTabLayout styleTabLayout = this.f14005m;
            if (styleTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout = null;
            }
            styleTabLayout.setVisibility(8);
            ViewPager viewPager = this.l;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            viewPager.setVisibility(8);
            DmtStatusView dmtStatusView2 = this.L;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView2 = null;
            }
            dmtStatusView2.reset(false);
            DmtStatusView dmtStatusView3 = this.L;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView3;
            }
            dmtStatusView.showError(true);
            return;
        }
        StyleTabLayout styleTabLayout2 = this.f14005m;
        if (styleTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout2 = null;
        }
        styleTabLayout2.setVisibility(0);
        ViewPager viewPager2 = this.l;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setVisibility(0);
        DmtStatusView dmtStatusView4 = this.L;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView4;
        }
        dmtStatusView.reset(true);
    }

    public final void LLLIIIIL(InspireCategory inspireCategory, int i) {
        InspireCategory first;
        if ((i != 3 || (first = this.i.getFirst()) == null || inspireCategory.getId() != first.getId()) && this.i.getSecond().longValue() > 0) {
            CreativeMonitorExperiment.LJII("record_inspiration_tab_standing_time", new ALambdaS63S0201000_9(this, inspireCategory, i, 17));
        }
        this.i = TuplesKt.to(inspireCategory, Long.valueOf(SystemClock.uptimeMillis()));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LinearLayout linearLayout;
        ConstraintLayout.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        int i;
        ImageView imageView;
        String value;
        String nickname;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LayoutInflater layoutInflater = (LayoutInflater) this.N.getValue();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "<get-pagerInflater>(...)");
        this.f14004O = new CategoryPagerAdapter<>(layoutInflater, R.layout.__res_0x7f0d2c47, (C423820Gcr) this.P.getValue());
        View viewRequireViewById = requireViewById(R.id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        ViewPager viewPager = (ViewPager) viewRequireViewById;
        this.l = viewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setOffscreenPageLimit(1);
        ViewPager viewPager2 = this.l;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter = this.f14004O;
        if (categoryPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            categoryPagerAdapter = null;
        }
        viewPager2.setAdapter(categoryPagerAdapter);
        View viewRequireViewById2 = requireViewById(R.id.vm7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.f14005m = (StyleTabLayout) viewRequireViewById2;
        C423870Gcw.LIZ(new ALambdaS840S0100000_9(this, 573));
        ViewPager viewPager3 = this.l;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        final StyleTabLayout styleTabLayout = this.f14005m;
        if (styleTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout = null;
        }
        viewPager3.addOnPageChangeListener(new TabLayoutOnPageChangeInterceptorListener(styleTabLayout) { // from class: X.0Gd4
            @Override // com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayoutOnPageChangeInterceptorListener
            public final void LIZIZ(int i2) {
                final InspireCategory inspireCategory;
                List<InspireCategory> second = this.h.getUiStates().getState().LIZIZ.getSecond();
                ViewPager viewPager4 = null;
                if (second != null && (inspireCategory = (InspireCategory) CollectionsKt___CollectionsKt.getOrNull(second, i2)) != null && Integer.valueOf(inspireCategory.getId()) != null) {
                    if (!((ArrayList) this.h.h).contains(Integer.valueOf(inspireCategory.getId()))) {
                        ViewPager viewPager5 = this.h.l;
                        if (viewPager5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                        } else {
                            viewPager4 = viewPager5;
                        }
                        final InspireScene inspireScene = this.h;
                        TimonTransmit.android_view_View_postDelayed(viewPager4, new Runnable() { // from class: X.0Gd2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView recyclerView;
                                CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter2 = inspireScene.f14004O;
                                if (categoryPagerAdapter2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                                    categoryPagerAdapter2 = null;
                                }
                                final InspirePageItemViewHolder inspirePageItemViewHolder = (InspirePageItemViewHolder) categoryPagerAdapter2.getHolderMap().get(inspireCategory);
                                if (inspirePageItemViewHolder != null && (recyclerView = inspirePageItemViewHolder.LJFF) != null) {
                                    final InspireScene inspireScene2 = inspireScene;
                                    final InspireCategory inspireCategory2 = inspireCategory;
                                    TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0Gd1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            inspirePageItemViewHolder.triggerMob();
                                            ((ArrayList) inspireScene2.h).add(Integer.valueOf(inspireCategory2.getId()));
                                        }
                                    }, 300L);
                                }
                            }
                        }, 300L);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayoutOnPageChangeInterceptorListener
            public final boolean LIZ(int i2) throws Resources.NotFoundException {
                InspireCategory inspireCategory;
                boolean zIsLogin;
                Integer numValueOf;
                Integer numValueOf2;
                InterfaceC497690JWy accountService;
                List<InspireCategory> second = this.h.getUiStates().getState().LIZIZ.getSecond();
                StyleTabLayout styleTabLayout2 = null;
                if (second != null) {
                    inspireCategory = (InspireCategory) CollectionsKt___CollectionsKt.getOrNull(second, i2);
                } else {
                    inspireCategory = null;
                }
                InspireScene inspireScene = this.h;
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                if (!zIsLogin) {
                    if (inspireCategory != null) {
                        numValueOf = Integer.valueOf(inspireCategory.getId());
                    } else {
                        numValueOf = null;
                    }
                    C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
                    if (c424380GdlLIZ != null) {
                        numValueOf2 = Integer.valueOf(c424380GdlLIZ.LIZJ());
                    } else {
                        numValueOf2 = null;
                    }
                    if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                        CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(inspireScene.getActivity(), "video_shoot_page", "inspiration_tab", 8));
                        ViewPager viewPager4 = inspireScene.l;
                        if (viewPager4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                            viewPager4 = null;
                        }
                        StyleTabLayout styleTabLayout3 = inspireScene.f14005m;
                        if (styleTabLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        } else {
                            styleTabLayout2 = styleTabLayout3;
                        }
                        viewPager4.setCurrentItem(styleTabLayout2.getSelectedTabPosition());
                        return true;
                    }
                }
                return false;
            }
        });
        if (AigcUgcFusionInspireCardUiOptimize.INSTANCE.enableOptimize()) {
            ViewPager viewPager4 = this.l;
            if (viewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager4 = null;
            }
            ViewPager viewPager5 = this.l;
            if (viewPager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager5 = null;
            }
            int paddingTop = viewPager5.getPaddingTop();
            ViewPager viewPager6 = this.l;
            if (viewPager6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager6 = null;
            }
            viewPager4.setPadding(0, paddingTop, 0, viewPager6.getPaddingBottom());
        }
        View viewRequireViewById3 = requireViewById(R.id.wg5);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.k = (ConstraintLayout) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        C1373670lk2.LJ(viewRequireViewById4, 300, new ALambdaS840S0100000_9(this, 572));
        View viewRequireViewById5 = requireViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        ((TextView) viewRequireViewById5).setText((String) RecordInspireTabName.LIZ.getValue());
        View viewRequireViewById6 = requireViewById(R.id.png);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.n = viewRequireViewById6;
        C1373670lk2.LJ(viewRequireViewById6, 300, new ALambdaS840S0100000_9(this, 569));
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode()) {
            View viewRequireViewById7 = requireViewById(R.id._3gq_res_0x7f0abf66);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
            ((AppCompatTextView) viewRequireViewById7).setTextSize(1, 16.0f);
        }
        View viewRequireViewById8 = requireViewById(R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewRequireViewById8;
        this.L = dmtStatusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        C1364305Fm c1364305Fm = new C1364305Fm(contextRequireSceneContext);
        Context contextRequireSceneContext2 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
        c1364305Fm.setImageResource(C423870Gcw.LIZLLL(R.attr.__res_0x7f040726, contextRequireSceneContext2));
        String string = getString(R.string.__res_0x7f114eb4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1364305Fm.setPrimaryText(string);
        String string2 = getString(R.string.__res_0x7f114eb3);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c1364305Fm.setSecondaryText(string2);
        String string3 = getString(R.string.__res_0x7f114eb2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        c1364305Fm.setActionButtonText(string3);
        c1364305Fm.setActionButtonClickListener(new ACListenerS40S0100000_2(this, 4441));
        builderCreateDefaultBuilder.setErrorView(c1364305Fm);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        if (!LLLIIL()) {
            this.p = requireViewById(R.id.pck);
            this.r = (DuxTextView) requireViewById(R.id._1ns_res_0x7f0ab3eb);
        }
        View viewRequireViewById9 = requireViewById(R.id.l0w);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.q = (SmartCircleImageView) viewRequireViewById9;
        LLJLLL();
        ALambdaS840S0100000_9 aLambdaS840S0100000_9 = new ALambdaS840S0100000_9(this, 568);
        if (InspirationTabSupportSearch.enable()) {
            View view2 = this.p;
            if (view2 != null) {
                C1373670lk2.LJ(view2, 300, new ALambdaS840S0100000_9(aLambdaS840S0100000_9, (Function0<? extends ArrayList<C0A26>>) 566));
            }
        } else {
            SmartCircleImageView smartCircleImageView = this.q;
            if (smartCircleImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aigcTopRightView");
                smartCircleImageView = null;
            }
            C1373670lk2.LJ(smartCircleImageView, 300, new ALambdaS840S0100000_9(aLambdaS840S0100000_9, (Function0<? extends ArrayList<C0A26>>) 567));
        }
        StyleTabLayout styleTabLayout2 = this.f14005m;
        if (styleTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout2 = null;
        }
        InterfaceC744600T2p interfaceC744600T2p = new InterfaceC744600T2p() { // from class: X.0Gcs
            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw tab) {
                TextView textView;
                Intrinsics.checkNotNullParameter(tab, "tab");
                C2235331CUe c2235331CUe = tab.LJII;
                if (c2235331CUe != null && (textView = c2235331CUe.getTextView()) != null) {
                    C0X0R.LJFF(textView, "PingFangSC-Medium");
                }
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw tab) {
                InspireCategory inspireCategory;
                InspireVideoCoverController inspireVideoCoverController;
                Intrinsics.checkNotNullParameter(tab, "tab");
                List<InspireCategory> listLLJJJIL = this.LIZ.LLJJJIL();
                CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter2 = null;
                if (listLLJJJIL != null && (inspireCategory = (InspireCategory) CollectionsKt___CollectionsKt.getOrNull(listLLJJJIL, tab.LIZLLL)) != null && Integer.valueOf(inspireCategory.getId()) != null) {
                    CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter3 = this.LIZ.f14004O;
                    if (categoryPagerAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                    } else {
                        categoryPagerAdapter2 = categoryPagerAdapter3;
                    }
                    InspirePageItemViewHolder inspirePageItemViewHolder = (InspirePageItemViewHolder) categoryPagerAdapter2.getHolderMap().get(inspireCategory);
                    if (inspirePageItemViewHolder != null && (inspireVideoCoverController = (InspireVideoCoverController) inspirePageItemViewHolder.LJIILIIL.getValue()) != null) {
                        inspireVideoCoverController.LIZLLL("tab_unselected");
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:105:0x01de  */
            /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0102  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0157  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x019e  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x01a1  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x01bd  */
            @Override // X.InterfaceC744600T2p
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C1374850llw r9, boolean r10) throws android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 485
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C423830Gcs.LIZ(X.0llw, boolean):void");
            }
        };
        styleTabLayout2.getClass();
        styleTabLayout2.a = interfaceC744600T2p;
        if (((Pair) getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireScene$initTabLayout$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GT8) obj).LIZIZ;
            }
        }).getValue()).getFirst() != TabDataStatus.SUCCESS) {
            getUiActions().LIZIZ.invoke();
        }
        LLLFF(true);
        if (LLLIIL()) {
            AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.a04);
            if (appBarLayout != null) {
                appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.W.getValue());
            } else {
                appBarLayout = null;
            }
            this.z = appBarLayout;
            StyleTextView styleTextView = (StyleTextView) findViewById(R.id._0y9_res_0x7f0aaf71);
            if (styleTextView != null) {
                C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
                if (currentUser != null && (nickname = currentUser.getNickname()) != null && nickname.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(RecordInspireFirstLineText.INSTANCE.getValue());
                    sb.append(' ');
                    sb.append(nickname);
                    value = StringBuilderCache.release(sb);
                } else {
                    value = RecordInspireFirstLineText.INSTANCE.getValue();
                }
                styleTextView.setText(value);
            } else {
                styleTextView = null;
            }
            this.v = styleTextView;
            if (RecordInspireOneClickFilmIconType.INSTANCE.getValue() == 1 && (imageView = (ImageView) requireViewById(R.id.pnh)) != null) {
                imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF7629")));
            }
            View viewFindViewById = findViewById(R.id.yx_);
            if (viewFindViewById != null) {
                if (((Boolean) InspireBottomFusionCreateSwitchComponent.LIZ.getValue()).booleanValue()) {
                    i = 8;
                } else {
                    i = 0;
                }
                viewFindViewById.setVisibility(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS22S0200000_9(viewFindViewById, this, 38));
            } else {
                viewFindViewById = null;
            }
            this.w = viewFindViewById;
            this.x = (ImageView) findViewById(R.id.yx__res_0x7f0aa29a);
            C423870Gcw.LIZ(new ALambdaS840S0100000_9(this, 565));
            findViewById(R.id._f_res_0x7f0a0680);
            View viewFindViewById2 = findViewById(R.id._j_res_0x7f0a0684);
            if (viewFindViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 4439));
            } else {
                viewFindViewById2 = null;
            }
            this.y = viewFindViewById2;
            View viewFindViewById3 = findViewById(R.id._d_res_0x7f0a067e);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setBackground((Drawable) this.V.getValue());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 4440));
            }
            this.A = (SmartCircleImageView) findViewById(R.id.l0s);
            this.D = (TextView) findViewById(R.id.l0t);
            this.E = (TextView) findViewById(R.id.l0o);
            this.F = (ImageView) findViewById(R.id.vtj);
            this.G = (TextView) findViewById(R.id.lum);
            this.H = (ImageView) findViewById(R.id.v_2_res_0x7f0a91a3);
            this.I = (ImageView) findViewById(R.id.bog);
            this.B = (SmartCircleImageView) findViewById(R.id._k_res_0x7f0a0685);
            this.f14003J = (ImageView) findViewById(R.id.boh);
            this.C = (TextView) findViewById(R.id._l_res_0x7f0a0686);
            LLJZIJLIL();
        }
        View viewRequireViewById10 = requireViewById(R.id.ds9);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.s = viewRequireViewById10;
        View viewRequireViewById11 = requireViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        this.f14006t = (StyleTextView) viewRequireViewById11;
        View viewRequireViewById12 = requireViewById(R.id._3gq_res_0x7f0abf66);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById12, "requireViewById(...)");
        this.o = (DuxTextView) viewRequireViewById12;
        if (InspirationTabSupportSearch.enable()) {
            if (LLLIIL()) {
                LinearLayout linearLayout2 = (LinearLayout) requireViewById(R.id.s0f);
                this.K = linearLayout2;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                LinearLayout linearLayout3 = this.K;
                if (linearLayout3 != null) {
                    C1373670lk2.LJ(linearLayout3, 300, new ALambdaS840S0100000_9(this, 570));
                }
            } else {
                View viewRequireViewById13 = requireViewById(R.id.x9v);
                Intrinsics.checkNotNullExpressionValue(viewRequireViewById13, "requireViewById(...)");
                this.u = (DuxTextView) viewRequireViewById13;
                View view3 = this.s;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topBarView");
                    view3 = null;
                }
                View view4 = this.s;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topBarView");
                    view4 = null;
                }
                ViewGroup.LayoutParams layoutParams3 = view4.getLayoutParams();
                if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.topMargin = 0;
                } else {
                    marginLayoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                StyleTextView styleTextView2 = this.f14006t;
                if (styleTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleView");
                    styleTextView2 = null;
                }
                styleTextView2.setVisibility(8);
                DuxTextView duxTextView = this.u;
                if (duxTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                    duxTextView = null;
                }
                duxTextView.setVisibility(0);
                Context context = duxTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Drawable drawableLIZLLL = C423870Gcw.LIZLLL(R.attr.__res_0x7f040736, context);
                if (drawableLIZLLL != null) {
                    float f = 16;
                    drawableLIZLLL.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                duxTextView.setCompoundDrawables(drawableLIZLLL, null, null, null);
                duxTextView.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                C1373670lk2.LJ(duxTextView, 300, new ALambdaS840S0100000_9(this, 571));
                View view5 = this.n;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("oneKeyView");
                    view5 = null;
                }
                if (view5 instanceof LinearLayout) {
                    linearLayout = (LinearLayout) view5;
                } else {
                    linearLayout = null;
                }
                if (linearLayout != null) {
                    ViewGroup.LayoutParams layoutParams4 = linearLayout.getLayoutParams();
                    if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                        ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
                        layoutParams2.startToEnd = R.id.x9v;
                        layoutParams2.horizontalBias = 0.5f;
                        layoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        layoutParams2 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
                    linearLayout.setGravity(17);
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, 0, 0, 0);
                    linearLayout.setBackground(null);
                }
                DuxTextView duxTextView2 = this.o;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("oneKeyText");
                    duxTextView2 = null;
                }
                ViewExKt.LIZIZ(0, duxTextView2);
                ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), duxTextView2);
                duxTextView2.setTextSize(2, 11.0f);
                duxTextView2.setTextColor(-1056964609);
                View view6 = this.p;
                if (view6 != null) {
                    ViewGroup.LayoutParams layoutParams5 = view6.getLayoutParams();
                    if ((layoutParams5 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams5) != null) {
                        layoutParams.startToEnd = R.id.x9v;
                        layoutParams.horizontalBias = 0.5f;
                        layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        layoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams);
                }
                SmartCircleImageView smartCircleImageView2 = this.q;
                if (smartCircleImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("aigcTopRightView");
                    smartCircleImageView2 = null;
                }
                SmartCircleImageView smartCircleImageView3 = this.q;
                if (smartCircleImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("aigcTopRightView");
                    smartCircleImageView3 = null;
                }
                ViewGroup.LayoutParams layoutParams6 = smartCircleImageView3.getLayoutParams();
                float f2 = 20;
                layoutParams6.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams6.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartCircleImageView2, layoutParams6);
            }
        }
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0GT8) obj).LIZ);
            }
        }), new ALambdaS893S0100000_9(this, 1135));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireScene$initObservers$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GT8) obj).LIZIZ;
            }
        }), new ALambdaS893S0100000_9(this, 1136));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireScene$initObservers$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0GT8) obj).LIZLLL);
            }
        }), new ALambdaS893S0100000_9(this, 1137));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireScene$initObservers$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GT8) obj).LJI;
            }
        }), new ALambdaS893S0100000_9(this, 1138));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireScene$initObservers$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GT8) obj).LIZJ;
            }
        }), new ALambdaS893S0100000_9(this, 1133));
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(C0GO7.class, new ALambdaS893S0100000_9(this, 1132));
        LLJJL().gO0().observe(this, new C0GZU(new ALambdaS893S0100000_9(this, 1134)));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C423870Gcw.LIZIZ(new ALambdaS840S0100000_9(this, 575), new ALambdaS840S0100000_9(this, 576), true);
        if (LLLIIL()) {
            i = R.layout.__res_0x7f0d2e41;
        } else {
            i = R.layout.__res_0x7f0d2e40;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0GTo] */
    public InspireScene(ObjectContainer diContainer, InspireRVFetcher fetcher, C0GWO delegate) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = diContainer;
        this.b = fetcher;
        this.c = delegate;
        this.d = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.e = C680170QfM.LIZ(diContainer, Intent.class);
        this.g = true;
        this.h = new ArrayList();
        this.i = new Pair<>(null, 0L);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC420390GTq.class);
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(869));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 577));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 578));
        this.Q = new ALambdaS840S0100000_9(this, 564);
        this.R = new ALambdaS893S0100000_9(this, 1131);
        this.S = new C0GR3() { // from class: X.0GTo
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4 && this.a.isVisible()) {
                    this.a.getUiActions().LIZ.invoke(Boolean.TRUE);
                    return true;
                }
                return false;
            }
        };
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 574));
        this.U = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(868));
        this.V = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(867));
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 563));
    }

    public static void LLJJIJIL(SmartCircleImageView smartCircleImageView, BaseImageUrlModel baseImageUrlModel, Integer num, boolean z) {
        if (smartCircleImageView == null) {
            return;
        }
        if (baseImageUrlModel != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(baseImageUrlModel);
            lightenImageRequestBuilderLoad.with(smartCircleImageView.getContext());
            if (z) {
                CircleOptions.Builder builder = new CircleOptions.Builder();
                builder.roundAsCircle(true);
                builder.LIZIZ = C423810Gcq.LIZ(0.5d);
                builder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14161823");
                lightenImageRequestBuilderLoad.circle(builder.build());
            }
            lightenImageRequestBuilderLoad.callerId("InspireRVAdapter");
            lightenImageRequestBuilderLoad.into(smartCircleImageView);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0Gcx
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                }
            });
            return;
        }
        if (num == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(num.intValue());
        lightenImageRequestBuilderLoad2.with(smartCircleImageView.getContext());
        lightenImageRequestBuilderLoad2.callerId("InspireRVAdapter");
        CircleOptions.Builder builder2 = new CircleOptions.Builder();
        builder2.roundAsCircle(true);
        lightenImageRequestBuilderLoad2.circle(builder2.build());
        lightenImageRequestBuilderLoad2.into(smartCircleImageView);
        lightenImageRequestBuilderLoad2.display();
    }
}
