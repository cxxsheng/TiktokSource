package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.annie;

import X.C0N6K;
import X.C0N6Q;
import X.C0N89;
import X.C0N8K;
import X.C0N8N;
import X.C0N94;
import X.C0N99;
import X.C0NF3;
import X.C0O4F;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.HybridContainerClass;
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
public final class MallAnnieFragment extends Fragment implements C0N8K, SceneInterface {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 864));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 865));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/categotytab/channel/annie/MallAnnieFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MallAnnieFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        vV().LIZIZ(MallPageState.ON_DESTROY, null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        vV().LIZIZ(MallPageState.ON_PAUSE, null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        vV().LIZIZ(MallPageState.ON_RESUME, null, null);
    }

    public final C0N99 uV() {
        return (C0N99) this.c.getValue();
    }

    public final C0O4F vV() {
        return (C0O4F) this.d.getValue();
    }

    static {
        BtmSDK.INSTANCE.getDepend().registerHybridContainer(new HybridContainerClass(MallAnnieFragment.class, ""));
    }

    @Override // X.C0N8K
    public final void YC(MallCategoryTab mallCategoryTab) {
        Intrinsics.checkNotNullParameter(mallCategoryTab, "mallCategoryTab");
        uV().LIZJ.setValue(mallCategoryTab);
    }

    @Override // X.C0N8K
    public final void lR(MCTFMiddleware context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof MCTFMiddleware) {
            uV().LIZ = context;
        }
    }

    @Override // X.C0N8K
    public final void zn(C0N6Q model) {
        Intrinsics.checkNotNullParameter(model, "model");
        uV().LIZIZ = model;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        uV().LJI = System.currentTimeMillis();
        super.onCreate(bundle);
        vV().LIZ(this, "MallAnnieFragment");
        vV().LIZIZ(MallPageState.ON_CREATE, bundle, null);
    }

    @Override // X.C0N8K
    public final void rD(RefreshType refreshType, Function1<? super RefreshResult, Unit> function1) {
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        uV().LJFF.setValue(refreshType);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        vV().LIZIZ(MallPageState.ON_VIEW_CREATED, bundle, null);
    }

    @Override // X.C0N8K
    public final void Rs(boolean z, C0N94 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String title = null;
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
        vV().LIZIZ(MallPageState.VISIBILITY_CHANGED, null, new C0N6K(z, source));
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MallAnnieFragment@");
        sb2.append(hashCode());
        sb2.append('_');
        MallCategoryTab value = uV().LIZJ.getValue();
        if (value != null) {
            title = value.getTitle();
        }
        sb2.append(title);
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d073c, viewGroup, false);
        C0O4F c0o4fVV = vV();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c0o4fVV.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        vV().LIZIZ(MallPageState.ON_CREATE_VIEW, bundle, null);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
