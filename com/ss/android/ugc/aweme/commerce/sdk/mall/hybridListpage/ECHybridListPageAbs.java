package com.ss.android.ugc.aweme.commerce.sdk.mall.hybridListpage;

import X.C0N9H;
import X.C0NF3;
import X.C0NG4;
import X.C0O4F;
import X.C11J8;
import X.C2236081CXb;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.FragmentPageInstance;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.opt.doframe.DoFrameBalancer;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallBoostAB;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHFMiddleware;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class ECHybridListPageAbs extends Fragment {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 891));
    public C0O4F d;

    public final MHFMiddleware uV() {
        return (MHFMiddleware) this.c.getValue();
    }

    public final String getLogTag() {
        String title;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallHomeFragment@");
        sb.append(hashCode());
        sb.append('_');
        MallCategoryTab value = uV().LJII.getValue();
        if (value != null) {
            title = value.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        return StringBuilderCache.release(sb);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_DESTROY, null, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onDestroy()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_PAUSE, null, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onPause()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        C0NG4.LJIIIIZZ("MallHomeFragment");
        super.onResume();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_RESUME, null, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onResume()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        C0NG4.LJII("MallHomeFragment");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_START, null, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onStart()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_STOP, null, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onStop()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_DESTROY_VIEW, null, null);
        }
        if (MallBoostAB.LIZ() && ((Boolean) MallBoostAB.LJIIIIZZ.getValue()).booleanValue()) {
            DoFrameBalancer.LJ("mall_home_enter");
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onDestroyView()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String btmCode;
        C0NG4.LJ("MallHomeFragment");
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.");
        MallCategoryTab value = uV().LJII.getValue();
        if (value == null || (btmCode = value.getBtmCode()) == null) {
            btmCode = "b250658";
        }
        sb.append(btmCode);
        String strRelease = StringBuilderCache.release(sb);
        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(new FragmentPageInstance(this, strRelease, true, false, true, null));
        BcmSDK bcmSDK = BcmSDK.LIZIZ;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("tab_position", "bottom");
        bcmSDK.getClass();
        boolean z = false;
        BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
        C0O4F c0o4f = new C0O4F(CollectionsKt__CollectionsKt.mutableListOf(new C0N9H(this, uV())));
        this.d = c0o4f;
        c0o4f.LIZ(this, getLogTag());
        C0O4F c0o4f2 = this.d;
        if (c0o4f2 != null) {
            c0o4f2.LIZIZ(MallPageState.ON_CREATE, bundle, null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        uV().LJIILJJIL = SystemClock.elapsedRealtime();
        uV().getClass();
        uV().LJIILL.put("initPageTime", Long.valueOf(jCurrentTimeMillis));
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getLogTag());
        sb2.append("#onCreate(), btm=");
        sb2.append(strRelease);
        sb2.append(", has savedInstanceState=");
        if (bundle != null) {
            z = true;
        }
        sb2.append(z);
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb2));
        C0NG4.LIZLLL("MallHomeFragment");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0NG4.LJIIJ("MallHomeFragment");
        super.onViewCreated(view, bundle);
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.ON_VIEW_CREATED, bundle, null);
        }
        IECNativeDataEngine iECNativeDataEngine = uV().LJIIJ;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJ(System.currentTimeMillis());
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onViewCreated()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        C0NG4.LJIIIZ("MallHomeFragment");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C11J8.LIZ();
        C0NG4.LJI("MallHomeFragment");
        IECNativeDataEngine iECNativeDataEngine = uV().LJIIJ;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJIIJ(System.currentTimeMillis());
        }
        View viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(R.layout.__res_0x7f0d073b, getContext(), "homepage_mall");
        if (viewLJIIIZ == null) {
            viewLJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d073b, viewGroup, false);
        }
        C0O4F c0o4f = this.d;
        if (c0o4f != null) {
            Intrinsics.checkNotNull(viewLJIIIZ);
            c0o4f.LIZLLL(viewLJIIIZ);
        }
        C0O4F c0o4f2 = this.d;
        if (c0o4f2 != null) {
            c0o4f2.LIZIZ(MallPageState.ON_CREATE_VIEW, bundle, null);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getLogTag());
        sb.append("#onCreateView()");
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        C0NG4.LJFF("MallHomeFragment");
        return viewLJIIIZ;
    }
}
