package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet;

import X.C0Y5X;
import X.C0YET;
import X.C0YEU;
import X.C1165780gKj;
import X.C1168060gOP;
import X.C1178580gfN;
import X.C1212310hXm;
import X.C1972707hK;
import X.C822300W7l;
import X.C822330W7o;
import X.C895310Yxa;
import X.InterfaceC881840Ybr;
import X.InterfaceC895150YxK;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment$attachObservers$1;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment$attachObservers$2;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS0S1800000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class KiwiBulletFragment extends AmeBaseFragment implements InterfaceC895150YxK {
    public static final /* synthetic */ int k = 0;
    public boolean c;
    public NestedScrollView.OnScrollChangeListener d;
    public CoroutineScope e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 291));
    public BulletWrapperView g;
    public KiwiBulletDelegate h;
    public Job j;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/commodity/kiwifruit/bullet/KiwiBulletFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "KiwiBulletFragment";
    }

    public void wV(InterfaceC881840Ybr view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        CoroutineScope coroutineScope = this.e;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.e = null;
    }

    public final KiwiFruitViewModel uV() {
        return (KiwiFruitViewModel) this.f.getValue();
    }

    public void M1() {
        BulletWrapperView bulletWrapperView = this.g;
        if (bulletWrapperView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletView");
            bulletWrapperView = null;
        }
        TimonTransmit.android_view_View_post(bulletWrapperView, new Runnable() { // from class: X.0LSF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Job jobLaunch$default;
                KiwiBulletFragment kiwiBulletFragment = this.a;
                Job job = kiwiBulletFragment.j;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                CoroutineScope coroutineScope = kiwiBulletFragment.e;
                if (coroutineScope == null) {
                    jobLaunch$default = null;
                } else {
                    jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new KiwiBulletFragment$attachObservers$1(kiwiBulletFragment, null), 3, null);
                }
                kiwiBulletFragment.j = jobLaunch$default;
                CoroutineScope coroutineScope2 = kiwiBulletFragment.e;
                if (coroutineScope2 == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new KiwiBulletFragment$attachObservers$2(kiwiBulletFragment, null), 3, null);
            }
        });
    }

    public static final void vV(KiwiBulletFragment kiwiBulletFragment, View view) {
        boolean zAreEqual;
        KiwiStruct kiwiStruct;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C1212310hXm kiwiState = kiwiBulletFragment.uV().getKiwiState();
        if (kiwiState != null && (kiwiStruct = kiwiState.LJFF) != null) {
            zAreEqual = Intrinsics.areEqual(kiwiStruct.isWrapHeight(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        LogPbBean logPbBean;
        String str;
        String str2;
        T map;
        boolean zAreEqual;
        int iLIZIZ;
        String str3;
        String str4;
        String strLIZ;
        C1212310hXm kiwiState;
        KiwiStruct kiwiStruct;
        KiwiStruct kiwiStruct2;
        KiwiStruct kiwiStruct3;
        Map<String, Object> logInfo;
        KiwiStruct kiwiStruct4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DynamicPatch dynamicPatch = null;
        this.e = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        BulletWrapperView bulletWrapperView = this.g;
        if (bulletWrapperView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletView");
            bulletWrapperView = null;
        }
        KiwiBulletDelegate kiwiBulletDelegate = new KiwiBulletDelegate(bulletWrapperView);
        kiwiBulletDelegate.D = this;
        this.h = kiwiBulletDelegate;
        C1212310hXm kiwiState2 = uV().getKiwiState();
        if (kiwiState2 != null && (kiwiStruct4 = kiwiState2.LJFF) != null) {
            dynamicPatch = kiwiStruct4.getDynamicPatch();
        }
        C1212310hXm kiwiState3 = uV().getKiwiState();
        if (kiwiState3 == null || (logPbBean = kiwiState3.LJIIIZ) == null) {
            logPbBean = new LogPbBean();
        }
        C1212310hXm kiwiState4 = uV().getKiwiState();
        String str5 = "";
        if (kiwiState4 == null || (str = kiwiState4.LJIIIIZZ) == null) {
            str = "";
        }
        C1212310hXm kiwiState5 = uV().getKiwiState();
        if (kiwiState5 == null || (str2 = kiwiState5.LJI) == null) {
            str2 = "";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1212310hXm kiwiState6 = uV().getKiwiState();
        if (kiwiState6 != null && (kiwiStruct3 = kiwiState6.LJFF) != null && (logInfo = kiwiStruct3.getLogInfo()) != null) {
            map = new HashMap(logInfo);
        } else {
            map = new HashMap();
        }
        objectRef.element = map;
        C1212310hXm kiwiState7 = uV().getKiwiState();
        if (kiwiState7 != null && (kiwiStruct2 = kiwiState7.LJFF) != null) {
            zAreEqual = Intrinsics.areEqual(kiwiStruct2.isWrapHeight(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_wrap_height", Boolean.valueOf(zAreEqual)));
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJIIZ(getContext())) {
            if (iSearchCommonMobParamProviderLIZ != null) {
                iLIZIZ = iSearchCommonMobParamProviderLIZ.LJJIJIIJIL();
                str4 = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZ;
                str3 = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZIZ;
            }
            str3 = "";
            str4 = "";
        } else {
            iLIZIZ = C1165780gKj.LIZIZ("goods");
            if (iSearchCommonMobParamProviderLIZ == null) {
                str3 = "";
                str4 = "";
            } else {
                str4 = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZ;
                str3 = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZIZ;
            }
        }
        String imprId = logPbBean.getImprId();
        if (imprId != null) {
            str5 = imprId;
        }
        String strLJFF = C1972707hK.LIZ.LJFF(str5);
        C0Y5X.LIZ.getClass();
        String strLIZ2 = C0YEU.LIZ(7);
        ISearchContext.LIZ.getClass();
        String strLIZ3 = C0YET.LIZ(7);
        try {
            strLIZ = C1168060gOP.LIZ(requireContext()).LIZ(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.kiw1.bul.KiwiBulletFragment", "neitmpar", "java/lang/Throwable", ProfileManager.VERSION);
            strLIZ = null;
        }
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJII = "search_result";
        itemMobParam.LIZ = false;
        itemMobParam.LJIIZILJ(str4);
        itemMobParam.LJIILJJIL = str5;
        Intrinsics.checkNotNull(strLJFF);
        itemMobParam.LJIILL(strLJFF);
        itemMobParam.LJIILL = logPbBean;
        itemMobParam.LJIJ(str3);
        itemMobParam.LIZIZ = 7;
        itemMobParam.LJJ(strLIZ2);
        itemMobParam.LJIJI(strLIZ3);
        itemMobParam.LJIL = new ALambdaS905S0100000_21(this, 40);
        itemMobParam.LJJL = strLIZ;
        vV(this, view);
        vV(this, bulletWrapperView);
        ALambdaS0S1800000_21 aLambdaS0S1800000_21 = new ALambdaS0S1800000_21(view, (View) objectRef, (Ref.ObjectRef<HashMap<String, Object>>) str2, (String) kiwiBulletDelegate, (KiwiBulletDelegate) dynamicPatch, (DynamicPatch) logPbBean, (LogPbBean) itemMobParam, (ItemMobParam) mapMapOf, (Map<String, ? extends Object>) this, (KiwiBulletFragment) 0);
        KiwiFruitViewModel.Companion companion = KiwiFruitViewModel.Companion;
        if (companion.get(getParentFragment()).getLynxContainerHeight() > 0 || ((kiwiState = uV().getKiwiState()) != null && (kiwiStruct = kiwiState.LJFF) != null && Intrinsics.areEqual(kiwiStruct.isWrapHeight(), Boolean.TRUE))) {
            ((Runnable) aLambdaS0S1800000_21.invoke(Integer.valueOf(companion.get(getParentFragment()).getLynxContainerHeight()))).run();
        } else {
            TimonTransmit.android_view_View_post(view, (Runnable) aLambdaS0S1800000_21.invoke(null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0Ybr, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment] */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Context context;
        ?? c822330W7o;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            if (this.c) {
                C822300W7l c822300W7l = new C822300W7l(context);
                NestedScrollView.OnScrollChangeListener onScrollChangeListener = this.d;
                c822330W7o = c822300W7l;
                if (onScrollChangeListener != null) {
                    c822300W7l.setOnScrollChangeListener(onScrollChangeListener);
                    c822330W7o = c822300W7l;
                }
            } else {
                c822330W7o = new C822330W7o(context);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c822330W7o, new ViewGroup.LayoutParams(-1, -1));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            BulletWrapperView bulletWrapperView = new BulletWrapperView(context, false);
            this.g = bulletWrapperView;
            c822330W7o.addView(bulletWrapperView, layoutParams);
            wV(c822330W7o);
            return c822330W7o;
        }
        return null;
    }
}
