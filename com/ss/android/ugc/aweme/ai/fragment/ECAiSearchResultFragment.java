package com.ss.android.ugc.aweme.ai.fragment;

import X.C06UG;
import X.C0Z7V;
import X.C0Z84;
import X.C1182880gmJ;
import X.C1183220gmr;
import X.C1183260gmv;
import X.C1220130hkO;
import X.C878750YSo;
import X.C879680YWd;
import X.C889920Yot;
import X.C890440Ypj;
import X.InterfaceC1174400gYd;
import X.InterfaceC2295641Emd;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ai.module.ECAiSearchInputBarModule;
import com.ss.android.ugc.aweme.ai.module.ECAiSearchResultGroupModule;
import com.ss.android.ugc.aweme.ai.module.ECAiSearchResultListModule;
import com.ss.android.ugc.aweme.ai.module.ECAiSearchTopBarModule;
import com.ss.android.ugc.aweme.ai.presenter.ECAiSearchInputBarPresenter;
import com.ss.android.ugc.aweme.ai.presenter.ECAiSearchResultListPresenter;
import com.ss.android.ugc.aweme.ai.recreate.AiSearchRecreateParam;
import com.ss.android.ugc.aweme.anniex.ICommodityAnniexService;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.AiSearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.AiSearchGradientBackgroundConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.AiSearchImageBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import com.ss.android.ugc.aweme.search.common.result.RefreshTrigger;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class ECAiSearchResultFragment extends ECAiSearchBaseFragment<C1183220gmr> implements InterfaceC1174400gYd {
    public static final /* synthetic */ int x = 0;
    public ECAiSearchResultGroupModule h;
    public final Lazy j;
    public ECAiSearchResultListPresenter k;
    public ECAiSearchInputBarPresenter l;

    /* renamed from: m, reason: collision with root package name */
    public ECSearchParam f8543m;
    public SmartImageView n;
    public View o;
    public C0Z7V p;
    public boolean q;
    public AiSearchRecreateParam r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public View f8544t;
    public final String u;
    public final ECSearchBizScene v;
    public C06UG w;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ai/fragment/ECAiSearchResultFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECAiSearchResultFragment";
    }

    public final ECSearchParam uV() {
        ECSearchParam eCSearchParam = this.f8543m;
        if (eCSearchParam != null) {
            return eCSearchParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ecSearchParam");
        return null;
    }

    public ECAiSearchResultFragment() {
        super(Reflection.getOrCreateKotlinClass(C1183220gmr.class));
        this.j = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1183260gmv.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26((Fragment) this, 19), 20), new ALambdaS857S0100000_26(this, 18));
        this.s = 1;
        this.u = "ecommerce_ai_search";
        this.v = ECSearchBizScene.EC_AI_SEARCH;
    }

    public final void wV() {
        this.q = false;
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(uV().getKeyword());
        searchResultParam.setSearchFrom(uV().getSearchFrom());
        searchResultParam.setEnterMethod(uV().getEnterMethod());
        uV().setSearchResultParam(searchResultParam);
        C1183260gmv c1183260gmv = (C1183260gmv) this.j.getValue();
        ECSearchParam param = uV();
        c1183260gmv.getClass();
        Intrinsics.checkNotNullParameter(param, "param");
        c1183260gmv.c = param;
        c1183260gmv.i.keyword = param.getKeyword();
        ((C1183260gmv) this.j.getValue()).al1(RefreshTrigger.RefreshOthers);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    @Override // com.ss.android.ugc.aweme.ai.fragment.ECAiSearchBaseFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.ai.presenter.ECAiSearchResultListPresenter r3 = r5.k
            if (r3 == 0) goto L87
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onDestroy, "
            r1.append(r0)
            X.0gmv r0 = r3.b
            java.lang.String r4 = "viewModel"
            r2 = 0
            if (r0 != 0) goto L18
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r2
        L18:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.search.common.result.LoadStatus> r0 = r0.f
            java.lang.Object r0 = r0.getValue()
            r1.append(r0)
            java.lang.String r0 = ",  "
            r1.append(r0)
            X.0gmv r0 = r3.b
            if (r0 != 0) goto L2e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r2
        L2e:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.search.common.result.LoadStatus> r0 = r0.f
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "wfd_ai_onDestroy"
            com.bytedance.common.utility.Logger.d(r0, r1)
            kotlinx.coroutines.Job r1 = r3.f8546t
            if (r1 == 0) goto L44
            r0 = 1
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r1, r2, r0, r2)
        L44:
            r3.f8546t = r2
            X.0gmv r0 = r3.b
            if (r0 != 0) goto L4e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r2
        L4e:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.search.common.result.LoadStatus> r0 = r0.f
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.search.common.result.LoadStatus r0 = com.ss.android.ugc.aweme.search.common.result.LoadStatus.InitializeSuccess
            if (r1 != r0) goto L64
            X.0gmv r0 = r3.b
            if (r0 != 0) goto L60
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r2
        L60:
            boolean r0 = r0.r
            if (r0 != 0) goto L76
        L64:
            X.0gmv r0 = r3.b
            if (r0 != 0) goto L6c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r2
        L6c:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.search.common.result.LoadStatus> r0 = r0.f
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.search.common.result.LoadStatus r0 = com.ss.android.ugc.aweme.search.common.result.LoadStatus.Initialize
            if (r1 != r0) goto L80
        L76:
            X.0gmv r0 = r3.b
            if (r0 != 0) goto L8b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        L7d:
            r2.dl1()
        L80:
            com.ss.android.ugc.aweme.search.common.list.ESCommonList r0 = r3.c
            if (r0 == 0) goto L87
            r0.onDestroy()
        L87:
            super.onDestroy()
            return
        L8b:
            r2 = r0
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment.onDestroy():void");
    }

    @Override // com.ss.android.ugc.aweme.ai.fragment.ECAiSearchBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ECSearchParam eCSearchParam;
        boolean z;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Object obj = null;
        if (arguments != null) {
            obj = arguments.get("search_key");
        }
        if ((obj instanceof ECSearchParam) && (eCSearchParam = (ECSearchParam) obj) != null) {
            this.f8543m = eCSearchParam;
            SearchResultParam searchResultParam = uV().getSearchResultParam();
            if (searchResultParam != null) {
                searchResultParam.fragmentCode = hashCode();
            }
            C1183260gmv c1183260gmv = (C1183260gmv) this.j.getValue();
            ECSearchParam eCSearchParamUV = uV();
            if (bundle != null) {
                z = true;
            } else {
                z = false;
            }
            c1183260gmv.Yk1(eCSearchParamUV, this, z);
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1.b882370", uV().getSourceBtmToken());
        }
    }

    public final void vV(AiSearchBackgroundConfig aiSearchBackgroundConfig) {
        float[] floatArray;
        List<Float> locations;
        List<String> colors;
        int iIntValue;
        String imageUrl;
        Integer fixedHeight;
        int height = 0;
        if (aiSearchBackgroundConfig == null) {
            AiSearchGradientBackgroundConfig aiSearchGradientBackgroundConfig = new AiSearchGradientBackgroundConfig();
            aiSearchGradientBackgroundConfig.setColors(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"#FFFFFFFF", "#FFFFFFFF", "#FFEBF0FA", "#FFEBF0FA"}));
            aiSearchGradientBackgroundConfig.setLocations(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.12f), Float.valueOf(0.4f), Float.valueOf(1.0f)}));
            AiSearchImageBackgroundConfig aiSearchImageBackgroundConfig = new AiSearchImageBackgroundConfig();
            aiSearchImageBackgroundConfig.setImageUrl("https://p3-ecom-search.byteimg.com/tos-cn-i-nwfy1fis1k/color_head_vibe.png~tplv-nwfy1fis1k-png.png");
            aiSearchImageBackgroundConfig.setFixedHeight(300);
            aiSearchBackgroundConfig = new AiSearchBackgroundConfig();
            aiSearchBackgroundConfig.setGradient(aiSearchGradientBackgroundConfig);
            aiSearchBackgroundConfig.setImage(aiSearchImageBackgroundConfig);
        }
        SmartImageView smartImageView = this.n;
        if (smartImageView != null) {
            AiSearchImageBackgroundConfig image = aiSearchBackgroundConfig.getImage();
            if (image != null && (fixedHeight = image.getFixedHeight()) != null) {
                iIntValue = fixedHeight.intValue();
            } else {
                iIntValue = 0;
            }
            IMExtKt.setHeight(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            AiSearchImageBackgroundConfig image2 = aiSearchBackgroundConfig.getImage();
            if (image2 == null || (imageUrl = image2.getImageUrl()) == null) {
                imageUrl = "";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imageUrl);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        ArrayList arrayList = new ArrayList();
        AiSearchGradientBackgroundConfig gradient = aiSearchBackgroundConfig.getGradient();
        if (gradient != null && (colors = gradient.getColors()) != null) {
            Iterator<T> it = colors.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next())));
            }
        }
        View view = this.o;
        if (view != null) {
            height = view.getHeight();
        }
        float f = height;
        int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
        AiSearchGradientBackgroundConfig gradient2 = aiSearchBackgroundConfig.getGradient();
        if (gradient2 != null && (locations = gradient2.getLocations()) != null) {
            floatArray = CollectionsKt___CollectionsKt.toFloatArray(locations);
        } else {
            floatArray = null;
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, f, intArray, floatArray, Shader.TileMode.CLAMP);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        shapeDrawable.getPaint().setShader(linearGradient);
        View view2 = this.o;
        if (view2 != null) {
            view2.setBackground(shapeDrawable);
        }
    }

    @Override // com.ss.android.ugc.aweme.ai.fragment.ECAiSearchBaseFragment
    public final QUIModule createRootModule(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0c56, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        ECAiSearchResultGroupModule eCAiSearchResultGroupModule = new ECAiSearchResultGroupModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        this.h = eCAiSearchResultGroupModule;
        Intrinsics.checkNotNull(eCAiSearchResultGroupModule);
        return eCAiSearchResultGroupModule;
    }

    @Override // com.ss.android.ugc.aweme.ai.fragment.ECAiSearchBaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ECAiSearchResultListPresenter eCAiSearchResultListPresenter;
        ECAiSearchInputBarPresenter eCAiSearchInputBarPresenter;
        C0Z84 vHManager;
        RecyclerView innerView;
        InterfaceC2295641Emd<SearchAggregateCommodity> asyncLoad;
        C889920Yot lynxViewTypeManager;
        ESCommonList eSCommonList;
        ESCommonList eSCommonList2;
        ESCommonList eSCommonList3;
        ESCommonList eSCommonList4;
        DynamicDocument dynamicDocumentLJJIIJ;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ECAiSearchResultGroupModule eCAiSearchResultGroupModule = this.h;
        if (eCAiSearchResultGroupModule != null) {
            ECAiSearchResultListModule eCAiSearchResultListModule = eCAiSearchResultGroupModule.e;
            if (eCAiSearchResultListModule == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(eCAiSearchResultGroupModule.b, R.id.acf);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                eCAiSearchResultListModule = new ECAiSearchResultListModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, eCAiSearchResultGroupModule.c);
                eCAiSearchResultGroupModule.e = eCAiSearchResultListModule;
            }
            eCAiSearchResultListPresenter = eCAiSearchResultListModule.c;
            if (eCAiSearchResultListPresenter == null) {
                eCAiSearchResultListPresenter = new ECAiSearchResultListPresenter(eCAiSearchResultListModule.b);
                eCAiSearchResultListModule.c = eCAiSearchResultListPresenter;
            }
        } else {
            eCAiSearchResultListPresenter = null;
        }
        this.k = eCAiSearchResultListPresenter;
        ECAiSearchResultGroupModule eCAiSearchResultGroupModule2 = this.h;
        if (eCAiSearchResultGroupModule2 != null) {
            ECAiSearchInputBarModule eCAiSearchInputBarModule = eCAiSearchResultGroupModule2.f;
            if (eCAiSearchInputBarModule == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(eCAiSearchResultGroupModule2.b, R.id._c_res_0x7f0a0654);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                eCAiSearchInputBarModule = new ECAiSearchInputBarModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, eCAiSearchResultGroupModule2.c);
                eCAiSearchResultGroupModule2.f = eCAiSearchInputBarModule;
            }
            eCAiSearchInputBarPresenter = eCAiSearchInputBarModule.c;
            if (eCAiSearchInputBarPresenter == null) {
                eCAiSearchInputBarPresenter = new ECAiSearchInputBarPresenter(eCAiSearchInputBarModule.b);
                eCAiSearchInputBarModule.c = eCAiSearchInputBarPresenter;
            }
        } else {
            eCAiSearchInputBarPresenter = null;
        }
        this.l = eCAiSearchInputBarPresenter;
        ECAiSearchResultGroupModule eCAiSearchResultGroupModule3 = this.h;
        if (eCAiSearchResultGroupModule3 != null) {
            ECAiSearchTopBarModule eCAiSearchTopBarModule = eCAiSearchResultGroupModule3.d;
            if (eCAiSearchTopBarModule == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(eCAiSearchResultGroupModule3.b, R.id.v4m);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                eCAiSearchTopBarModule = new ECAiSearchTopBarModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, eCAiSearchResultGroupModule3.c);
                eCAiSearchResultGroupModule3.d = eCAiSearchTopBarModule;
            }
            if (eCAiSearchTopBarModule.c == null) {
                eCAiSearchTopBarModule.c = new C1182880gmJ(eCAiSearchTopBarModule.b);
            }
        }
        this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bxs);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.byj);
        this.f8544t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y0c);
        int iLIZIZ = C1220130hkO.LIZIZ(getActivity());
        View view2 = this.f8544t;
        if (view2 != null) {
            IMExtKt.setHeight(view2, iLIZIZ);
        }
        vV(null);
        C890440Ypj c890440YpjLIZ = C879680YWd.LIZ(this);
        if (c890440YpjLIZ != null) {
            ICommodityAnniexService.LIZ.getClass();
            ICommodityAnniexService iCommodityAnniexServiceLIZ = C878750YSo.LIZ();
            if (iCommodityAnniexServiceLIZ != null) {
                Context context = getContext();
                String str = this.u;
                ECAiSearchResultListPresenter eCAiSearchResultListPresenter2 = this.k;
                if (eCAiSearchResultListPresenter2 != null) {
                    recyclerView = eCAiSearchResultListPresenter2.d;
                } else {
                    recyclerView = null;
                }
                dynamicDocumentLJJIIJ = iCommodityAnniexServiceLIZ.LJJIIJ(context, str, this, recyclerView);
            } else {
                dynamicDocumentLJJIIJ = null;
            }
            c890440YpjLIZ.j = dynamicDocumentLJJIIJ;
        }
        ECAiSearchResultListPresenter eCAiSearchResultListPresenter3 = this.k;
        if (eCAiSearchResultListPresenter3 != null && (eSCommonList4 = eCAiSearchResultListPresenter3.c) != null) {
            vHManager = eSCommonList4.getVHManager();
        } else {
            vHManager = null;
        }
        ECAiSearchResultListPresenter eCAiSearchResultListPresenter4 = this.k;
        if (eCAiSearchResultListPresenter4 != null && (eSCommonList3 = eCAiSearchResultListPresenter4.c) != null) {
            innerView = eSCommonList3.getInnerView();
        } else {
            innerView = null;
        }
        ECAiSearchResultListPresenter eCAiSearchResultListPresenter5 = this.k;
        if (eCAiSearchResultListPresenter5 != null && (eSCommonList2 = eCAiSearchResultListPresenter5.c) != null) {
            asyncLoad = eSCommonList2.getAsyncLoad();
        } else {
            asyncLoad = null;
        }
        ECAiSearchResultListPresenter eCAiSearchResultListPresenter6 = this.k;
        if (eCAiSearchResultListPresenter6 != null && (eSCommonList = eCAiSearchResultListPresenter6.c) != null) {
            lynxViewTypeManager = eSCommonList.getLynxViewTypeManager();
        } else {
            lynxViewTypeManager = null;
        }
        if (vHManager != null) {
            String str2 = this.u;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            Intrinsics.checkNotNull(innerView);
            Intrinsics.checkNotNull(asyncLoad);
            Intrinsics.checkNotNull(lynxViewTypeManager);
            this.p = new C0Z7V(str2, fragmentActivityRequireActivity, innerView, asyncLoad, lynxViewTypeManager, vHManager, this);
        }
        C0Z7V c0z7v = this.p;
        if (c0z7v != null) {
            c0z7v.LIZ();
        }
        ECAiSearchResultListPresenter eCAiSearchResultListPresenter7 = this.k;
        if (eCAiSearchResultListPresenter7 != null) {
            eCAiSearchResultListPresenter7.h = this.p;
        }
        C0Z7V c0z7v2 = this.p;
        if (c0z7v2 != null) {
            c0z7v2.LIZIZ(true, null);
        }
        if (this.q) {
            wV();
        }
    }

    @Override // X.InterfaceC1174400gYd
    public final void yk(String query, String str, boolean z) {
        Intrinsics.checkNotNullParameter(query, "query");
        String keyword = uV().getKeyword();
        if (keyword != null && keyword.length() != 0 && !z) {
            return;
        }
        uV().setKeyword(query);
        uV().setEnterMethod(str);
        if (!Intrinsics.areEqual(((C1183260gmv) this.j.getValue()).i.keyword, uV().getKeyword())) {
            if (this.c) {
                wV();
            } else {
                this.q = true;
            }
        }
    }
}
