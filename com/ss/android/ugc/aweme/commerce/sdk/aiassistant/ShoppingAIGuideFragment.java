package com.ss.android.ugc.aweme.commerce.sdk.aiassistant;

import X.AbstractC20844716ao;
import X.C0HDW;
import X.C1641606Od;
import X.C1788870wXi;
import X.C20844916aq;
import X.C2324781FsX;
import X.C2325001Fst;
import X.C2325021Fsv;
import X.C2325121Ft5;
import X.C2325231FtG;
import X.C2326151Fuk;
import X.C2326511FvK;
import X.C2326531FvM;
import X.C2326551FvO;
import X.C374220Ef3;
import X.C439040H3j;
import X.C550160Lb9;
import X.InterfaceC20739115ys;
import X.InterfaceC2325191FtC;
import X.InterfaceC2325281FtL;
import X.InterfaceC2325711Fu2;
import X.InterfaceC2326571FvQ;
import X.InterfaceC439060H3l;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.fragment.ECShoppingGuideFragmentParams;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.presenter.CartPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.presenter.SwitchPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.input.widget.SendImageView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.input.widget.SugSuggestListView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.keyboard.AdjustKeyboardHeightView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.LLMRecyclerView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.SliceHelper;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideActivityViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.io.Serializable;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class ShoppingAIGuideFragment extends AbsFragment implements ViewModelProvider.Factory, InterfaceC20739115ys {
    public static final /* synthetic */ int L = 0;
    public View A;
    public ECSmartImageView B;
    public ECSmartImageView C;
    public ViewGroup D;
    public ViewGroup E;
    public InterfaceC2326571FvQ F;
    public final CartPresenter G = new CartPresenter();
    public final SwitchPresenter H = new SwitchPresenter();
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 163));

    /* renamed from: J, reason: collision with root package name */
    public boolean f9041J;
    public long K;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String j;
    public ECShoppingGuideFragmentParams k;
    public BehaviorAIDelegate l;

    /* renamed from: m, reason: collision with root package name */
    public SlcRenderContext f9042m;
    public ISlcTemplateLoader n;
    public LLMRecyclerView o;
    public EditText p;
    public ECSmartImageView q;
    public SendImageView r;
    public AdjustKeyboardHeightView s;

    /* renamed from: t, reason: collision with root package name */
    public View f9043t;
    public ECSmartImageView u;
    public AppCompatImageView v;
    public AppCompatImageView w;
    public LinearLayout x;
    public AppCompatImageView y;
    public AppCompatImageView z;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/aiassistant/ShoppingAIGuideFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShoppingAIGuideFragment";
    }

    @Override // X.InterfaceC20739115ys
    public final View LLLLLLL() {
        return this.o;
    }

    @Override // X.InterfaceC20739115ys
    public final View lr() {
        View view = getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wzw);
        }
        return null;
    }

    @Override // X.InterfaceC20844416al
    public final boolean onBackPressed() {
        BehaviorAIDelegate behaviorAIDelegate = this.l;
        if (behaviorAIDelegate != null) {
            behaviorAIDelegate.LJIILIIL();
            return false;
        }
        return false;
    }

    public final ShoppingGuideViewModel uV() {
        return (ShoppingGuideViewModel) this.I.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C439040H3j c439040H3j = C0HDW.LIZ;
        Context context = getContext();
        C0HDW.LIZIZ.remove(context);
        C0HDW.LIZJ(context);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        vV();
        C2324781FsX.LIZ("ShoppingGuideFragment", "onDestroy");
        Lazy lazy = SliceHelper.LIZ;
        SlcRenderContext slcRenderContext = this.f9042m;
        ISlcTemplateLoader iSlcTemplateLoader = this.n;
        if (slcRenderContext != null) {
            slcRenderContext.destroy();
        }
        if (iSlcTemplateLoader != null) {
            iSlcTemplateLoader.release();
        }
        BehaviorAIDelegate behaviorAIDelegate = this.l;
        if (behaviorAIDelegate != null) {
            behaviorAIDelegate.LJIIL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        Object value;
        ShoppingGuideViewModel shoppingGuideViewModel;
        super.onResume();
        C439040H3j c439040H3j = C0HDW.LIZ;
        Context context = getContext();
        WeakHashMap<Context, InterfaceC439060H3l> weakHashMap = C0HDW.LIZIZ;
        BehaviorAIDelegate behaviorAIDelegate = this.l;
        if (behaviorAIDelegate != null) {
            value = behaviorAIDelegate.LJJIJLIJ.getValue();
        } else {
            value = null;
        }
        weakHashMap.put(context, value);
        C0HDW.LIZIZ(context);
        CartPresenter cartPresenter = this.G;
        cartPresenter.LJ = true;
        if (cartPresenter.LIZ && (shoppingGuideViewModel = cartPresenter.LIZIZ) != null) {
            shoppingGuideViewModel.bl1();
        }
    }

    public final void vV() {
        if (this.K <= 0) {
            return;
        }
        C2326551FvO c2326551FvO = new C2326551FvO();
        c2326551FvO.LJ = C2325021Fsv.LIZIZ(uV());
        c2326551FvO.LJFF = C2325021Fsv.LJFF(uV());
        c2326551FvO.LIZLLL = Long.valueOf(SystemClock.elapsedRealtime() - this.K);
        ShoppingGuideViewModel shoppingGuideViewModelUV = uV();
        getContext();
        c2326551FvO.LIZJ(shoppingGuideViewModelUV, null, null);
        this.K = 0L;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        String str;
        AbstractC20844716ao abstractC20844716aoV1;
        super.onStart();
        this.K = SystemClock.elapsedRealtime();
        C2326531FvM c2326531FvM = new C2326531FvM();
        c2326531FvM.LIZLLL = C2325021Fsv.LIZIZ(uV());
        c2326531FvM.LJ = C2325021Fsv.LJFF(uV());
        ShoppingGuideViewModel shoppingGuideViewModelUV = uV();
        getContext();
        String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(getActivity()));
        InterfaceC2326571FvQ interfaceC2326571FvQ = this.F;
        if (interfaceC2326571FvQ == null || (abstractC20844716aoV1 = interfaceC2326571FvQ.V1()) == null || (str = abstractC20844716aoV1.LIZJ) == null) {
            str = "a1.b258041";
        }
        c2326531FvM.LIZJ(shoppingGuideViewModelUV, pageId, str);
    }

    @Override // X.InterfaceC20844416al
    public final void LLILIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("is_init", this.f9041J);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            BehaviorAIDelegate behaviorAIDelegate = this.l;
            if (behaviorAIDelegate != null) {
                behaviorAIDelegate.LJIILL();
            }
            vV();
            return;
        }
        BehaviorAIDelegate behaviorAIDelegate2 = this.l;
        if (behaviorAIDelegate2 != null) {
            behaviorAIDelegate2.LJIIJ();
        }
        this.K = SystemClock.elapsedRealtime();
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> clazz) throws IllegalAccessException, InstantiationException {
        Keva kevaF;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (Intrinsics.areEqual(clazz, ShoppingGuideViewModel.class)) {
            InterfaceC2326571FvQ interfaceC2326571FvQ = this.F;
            InterfaceC2325711Fu2 interfaceC2325711Fu2C2 = null;
            if (interfaceC2326571FvQ != null) {
                kevaF = interfaceC2326571FvQ.f();
            } else {
                kevaF = null;
            }
            InterfaceC2326571FvQ interfaceC2326571FvQ2 = this.F;
            if (interfaceC2326571FvQ2 != null) {
                interfaceC2325711Fu2C2 = interfaceC2326571FvQ2.c2();
            }
            return new ShoppingGuideViewModel(kevaF, interfaceC2325711Fu2C2);
        }
        T tNewInstance = clazz.newInstance();
        Intrinsics.checkNotNullExpressionValue(tNewInstance, "newInstance(...)");
        return tNewInstance;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        String monitorKey;
        String str;
        String str2;
        Boolean boolValueOf;
        String str3;
        String string;
        String btm;
        String strLIZ;
        Bundle arguments;
        AbstractC20844716ao abstractC20844716aoV1;
        AbstractC20844716ao abstractC20844716aoV12;
        ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams;
        Object obj;
        boolean zBooleanValue;
        Boolean bool;
        Bundle bundleKc;
        super.onCreate(bundle);
        Lazy lazy = SliceHelper.LIZ;
        Pair pairLIZ = SliceHelper.LIZ(getContext());
        if (pairLIZ != null) {
            SlcRenderContext slcRenderContext = (SlcRenderContext) pairLIZ.getFirst();
            ISlcTemplateLoader iSlcTemplateLoader = (ISlcTemplateLoader) pairLIZ.getSecond();
            this.f9042m = slcRenderContext;
            this.n = iSlcTemplateLoader;
        }
        Bundle arguments2 = getArguments();
        String sourceBtmToken = null;
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("params");
        } else {
            serializable = null;
        }
        if ((serializable instanceof ECShoppingGuideFragmentParams) && (eCShoppingGuideFragmentParams = (ECShoppingGuideFragmentParams) serializable) != null) {
            this.k = eCShoppingGuideFragmentParams;
            this.c = eCShoppingGuideFragmentParams.getEnterFrom();
            this.e = eCShoppingGuideFragmentParams.getPreviousPage();
            this.d = eCShoppingGuideFragmentParams.getTracker();
            this.f = eCShoppingGuideFragmentParams.getEnterBotMethod();
            this.g = eCShoppingGuideFragmentParams.getEnterFromSecond();
            this.h = eCShoppingGuideFragmentParams.getQueryText();
            this.j = eCShoppingGuideFragmentParams.getQueryId();
            InterfaceC2326571FvQ interfaceC2326571FvQ = this.F;
            if (interfaceC2326571FvQ != null && (bundleKc = interfaceC2326571FvQ.kc()) != null) {
                obj = bundleKc.get("is_init");
            } else {
                obj = null;
            }
            if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.f9041J = zBooleanValue;
        }
        ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams2 = this.k;
        if (eCShoppingGuideFragmentParams2 == null || (monitorKey = eCShoppingGuideFragmentParams2.getMonitorKey()) == null) {
            monitorKey = "";
        }
        C2326151Fuk c2326151Fuk = new C2326151Fuk(monitorKey);
        String str4 = this.c;
        C2325001Fst c2325001Fst = c2326151Fuk.LIZIZ;
        c2325001Fst.LIZ = str4;
        c2325001Fst.LIZIZ = this.d;
        c2325001Fst.LIZJ = this.e;
        c2325001Fst.LIZLLL = this.f;
        c2325001Fst.LJ = this.g;
        InterfaceC2326571FvQ interfaceC2326571FvQ2 = this.F;
        if (interfaceC2326571FvQ2 == null || (abstractC20844716aoV12 = interfaceC2326571FvQ2.V1()) == null || (str = abstractC20844716aoV12.LIZIZ) == null) {
            str = "shopping_guide_ai_bot";
        }
        c2326151Fuk.LIZIZ.LJFF = str;
        InterfaceC2326571FvQ interfaceC2326571FvQ3 = this.F;
        if (interfaceC2326571FvQ3 != null && (abstractC20844716aoV1 = interfaceC2326571FvQ3.V1()) != null) {
            str2 = abstractC20844716aoV1.LIZ;
        } else {
            str2 = null;
        }
        c2326151Fuk.LIZIZ.LJI = str2;
        ShoppingGuideActivityViewModel shoppingGuideActivityViewModelLIZ = C1641606Od.LIZ(getContext());
        if (shoppingGuideActivityViewModelLIZ != null) {
            boolValueOf = Boolean.valueOf(shoppingGuideActivityViewModelLIZ.b);
        } else {
            boolValueOf = null;
        }
        c2326151Fuk.LIZIZ.LJII = Boolean.valueOf(Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
        ShoppingGuideActivityViewModel shoppingGuideActivityViewModelLIZ2 = C1641606Od.LIZ(getContext());
        if (shoppingGuideActivityViewModelLIZ2 != null) {
            str3 = shoppingGuideActivityViewModelLIZ2.a;
        } else {
            str3 = null;
        }
        c2326151Fuk.LIZIZ.LJIIIIZZ = str3;
        InterfaceC2326571FvQ interfaceC2326571FvQ4 = this.F;
        if (interfaceC2326571FvQ4 != null && (arguments = interfaceC2326571FvQ4.getArguments()) != null) {
            string = arguments.getString("query_text");
        } else {
            string = null;
        }
        c2326151Fuk.LIZIZ.LJIIIZ = string;
        ShoppingGuideViewModel shoppingGuideViewModelUV = uV();
        if (shoppingGuideViewModelUV != null) {
            shoppingGuideViewModelUV.i = c2326151Fuk;
        }
        ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams3 = this.k;
        if (eCShoppingGuideFragmentParams3 != null && (btm = eCShoppingGuideFragmentParams3.getBtm()) != null && (strLIZ = C550160Lb9.LIZ(btm)) != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams4 = this.k;
            if (eCShoppingGuideFragmentParams4 != null) {
                sourceBtmToken = eCShoppingGuideFragmentParams4.getSourceBtmToken();
            }
            btmSDK.registerBtmPageOnCreate(this, strLIZ, sourceBtmToken);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        AppCompatImageView appCompatImageView;
        boolean requestBizDynamicData;
        boolean disableLoadHistoryData;
        String queryExtra;
        InterfaceC2325281FtL interfaceC2325281FtL;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC2326571FvQ interfaceC2326571FvQ = this.F;
        if (interfaceC2326571FvQ == null) {
            return;
        }
        this.p = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fpt);
        this.r = (SendImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nh3);
        this.q = (ECSmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pny);
        this.o = (LLMRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wm6);
        this.s = (AdjustKeyboardHeightView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nw8);
        this.u = (ECSmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._02c_res_0x7f0aaff0);
        this.f9043t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v4m);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a2g);
        this.v = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jg7);
        this.w = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_7_res_0x7f0a5957);
        this.x = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pt__res_0x7f0a6940);
        this.y = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gav);
        this.z = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ng7);
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oji);
        this.B = (ECSmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m91);
        this.C = (ECSmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m92);
        this.D = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_9_res_0x7f0a12cb);
        this.E = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0x__res_0x7f0aaf4a);
        int statusBarHeight = UIUtils.getStatusBarHeight(getContext());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pfu);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = statusBarHeight + marginLayoutParams.topMargin;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        }
        ShoppingGuideViewModel shoppingGuideViewModel = (ShoppingGuideViewModel) new ViewModelProvider(this, this).get(ShoppingGuideViewModel.class);
        Context context = getContext();
        EditText editText = this.p;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mqz);
        SendImageView sendImageView = this.r;
        ECSmartImageView eCSmartImageView = this.q;
        LLMRecyclerView lLMRecyclerView = this.o;
        AdjustKeyboardHeightView adjustKeyboardHeightView = this.s;
        SugSuggestListView sugSuggestListView = (SugSuggestListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zig);
        AppCompatImageView appCompatImageView2 = this.z;
        AppCompatImageView appCompatImageView3 = this.v;
        AbstractC20844716ao abstractC20844716aoV1 = interfaceC2326571FvQ.V1();
        abstractC20844716aoV1.getClass();
        if (abstractC20844716aoV1 instanceof C20844916aq) {
            appCompatImageView = this.w;
        } else {
            appCompatImageView = null;
        }
        LinearLayout linearLayout = this.x;
        AppCompatImageView appCompatImageView4 = this.y;
        ViewGroup viewGroup = this.D;
        SlcRenderContext slcRenderContext = this.f9042m;
        InterfaceC2325711Fu2 interfaceC2325711Fu2C2 = interfaceC2326571FvQ.c2();
        Keva kevaF = interfaceC2326571FvQ.f();
        C2326511FvK c2326511FvKF0 = interfaceC2326571FvQ.f0();
        int value = interfaceC2326571FvQ.V1().LJFF.getValue();
        C1788870wXi c1788870wXi = new C1788870wXi(interfaceC2326571FvQ.V1().LJI);
        C2325121Ft5 c2325121Ft5 = new C2325121Ft5(interfaceC2326571FvQ.V1().LJII, interfaceC2326571FvQ.f());
        InterfaceC2325191FtC interfaceC2325191FtCLIZJ = interfaceC2326571FvQ.V1().LIZJ();
        ViewGroup viewGroup2 = this.E;
        ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams = this.k;
        if (eCShoppingGuideFragmentParams != null) {
            requestBizDynamicData = eCShoppingGuideFragmentParams.getRequestBizDynamicData();
        } else {
            requestBizDynamicData = false;
        }
        ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams2 = this.k;
        if (eCShoppingGuideFragmentParams2 != null) {
            disableLoadHistoryData = eCShoppingGuideFragmentParams2.getDisableLoadHistoryData();
        } else {
            disableLoadHistoryData = false;
        }
        BehaviorAIDelegate behaviorAIDelegate = new BehaviorAIDelegate(context, this, editText, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, sendImageView, eCSmartImageView, lLMRecyclerView, adjustKeyboardHeightView, sugSuggestListView, appCompatImageView2, appCompatImageView3, appCompatImageView, linearLayout, appCompatImageView4, viewGroup, shoppingGuideViewModel, slcRenderContext, interfaceC2325711Fu2C2, kevaF, c2326511FvKF0, value, c1788870wXi, c2325121Ft5, interfaceC2325191FtCLIZJ, requestBizDynamicData, disableLoadHistoryData, viewGroup2);
        String str = this.h;
        String str2 = this.j;
        ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams3 = this.k;
        if (eCShoppingGuideFragmentParams3 != null) {
            queryExtra = eCShoppingGuideFragmentParams3.getQueryExtra();
        } else {
            queryExtra = null;
        }
        behaviorAIDelegate.LJIIIZ(str, str2, queryExtra, this.f9041J, new ALambdaS881S0100000_50(this, 162));
        this.l = behaviorAIDelegate;
        C374220Ef3.LIZJ(shoppingGuideViewModel, this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.ShoppingAIGuideFragment$initBg$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2325231FtG) obj).LIZ;
            }
        }, new ShoppingAIGuideFragment$initBg$2(this, view, null));
        C374220Ef3.LIZJ(shoppingGuideViewModel, this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.ShoppingAIGuideFragment$initLogo$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2325231FtG) obj).LIZIZ;
            }
        }, new ShoppingAIGuideFragment$initLogo$2(this, null));
        this.G.LIZ(view, uV(), this);
        SwitchPresenter switchPresenter = this.H;
        ECShoppingGuideFragmentParams eCShoppingGuideFragmentParams4 = this.k;
        switchPresenter.getClass();
        SwitchPresenter.LIZ(view, eCShoppingGuideFragmentParams4);
        BehaviorAIDelegate behaviorAIDelegate2 = this.l;
        if (behaviorAIDelegate2 != null && (interfaceC2325281FtL = behaviorAIDelegate2.LJJJJJ) != null) {
            interfaceC2325281FtL.LIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0745, viewGroup, false);
    }
}
