package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow;

import X.C0N6K;
import X.C0N6L;
import X.C0N6Q;
import X.C0N89;
import X.C0N8K;
import X.C0N8N;
import X.C0N94;
import X.C0NF3;
import X.C0O4F;
import X.C592730N6m;
import X.InterfaceC592800N6t;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.FragmentPageInstance;
import com.bytedance.android.btm.api.HybridContainerClass;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.multitab.RefreshResult;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallFollowFragment extends Fragment implements C0N8K, SceneInterface {
    public final MallFollowContext c = new MallFollowContext(this);
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 867));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 866));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/categotytab/channel/follow/MallFollowFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MallFollowFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        uV().LIZIZ(MallPageState.ON_DESTROY, null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        uV().LIZIZ(MallPageState.ON_PAUSE, null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        uV().LIZIZ(MallPageState.ON_RESUME, null, null);
    }

    public final C0O4F uV() {
        return (C0O4F) this.e.getValue();
    }

    static {
        BtmSDK.INSTANCE.getDepend().registerHybridContainer(new HybridContainerClass(MallFollowFragment.class, ""));
    }

    @Override // X.C0N8K
    public final void YC(MallCategoryTab mallCategoryTab) {
        Intrinsics.checkNotNullParameter(mallCategoryTab, "mallCategoryTab");
        this.c.LJII.setValue(mallCategoryTab);
    }

    @Override // X.C0N8K
    public final void zn(C0N6Q model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.c.LJI = model;
    }

    @Override // X.C0N8K
    public final void lR(MCTFMiddleware context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof MCTFMiddleware) {
            MallFollowContext mallFollowContext = this.c;
            mallFollowContext.LIZJ = context;
            Object obj = context.LIZ.l.get("enter_from");
            if (obj != null && (string = obj.toString()) != null && string.length() != 0) {
                mallFollowContext.LJFF = string;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String btmCode;
        this.c.LIZIZ = System.currentTimeMillis();
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.");
        MallCategoryTab value = this.c.LJII.getValue();
        if (value != null) {
            btmCode = value.getBtmCode();
        } else {
            btmCode = null;
        }
        sb.append(btmCode);
        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(new FragmentPageInstance(this, StringBuilderCache.release(sb), true, false, true, null));
        BcmSDK bcmSDK = BcmSDK.LIZIZ;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("tab_position", "bottom");
        bcmSDK.getClass();
        BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
        uV().LIZ(this, "MallFollowFragment");
        uV().LIZIZ(MallPageState.ON_CREATE, bundle, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        uV().LIZIZ(MallPageState.ON_VIEW_CREATED, bundle, null);
    }

    @Override // X.C0N8K
    public final void rD(RefreshType refreshType, Function1<? super RefreshResult, Unit> function1) {
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        if (isAdded() && !isDetached() && refreshType == RefreshType.BOTTOM_TAP) {
            MutableLiveData<InterfaceC592800N6t> mutableLiveData = ((C0N6L) this.d.getValue()).h;
            C592730N6m c592730N6m = C592730N6m.LIZ;
            mutableLiveData.setValue(C592730N6m.LIZIZ);
        }
    }

    @Override // X.C0N8K
    public final void Rs(boolean z, C0N94 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if ((source instanceof C0N89) || (source instanceof C0N8N)) {
            if (z) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageShowParams pageShowParams = new PageShowParams();
                pageShowParams.setReuse(true);
                btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
            } else {
                BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
            }
        }
        uV().LIZIZ(MallPageState.VISIBILITY_CHANGED, null, new C0N6K(z, source));
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MallFollowFragment@");
        sb2.append(hashCode());
        sb.append(StringBuilderCache.release(sb2));
        sb.append("#onTabVisibilityChanged, visible=");
        sb.append(z);
        sb.append(", source=");
        sb.append(source.getType());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d073d, viewGroup, false);
        C0O4F c0o4fUV = uV();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c0o4fUV.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        uV().LIZIZ(MallPageState.ON_CREATE_VIEW, bundle, null);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
