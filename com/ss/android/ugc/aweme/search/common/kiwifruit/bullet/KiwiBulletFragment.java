package com.ss.android.ugc.aweme.search.common.kiwifruit.bullet;

import X.C0LX6;
import X.C0Y5X;
import X.C0YET;
import X.C0YEU;
import X.C1212300hXl;
import X.C1972707hK;
import X.C383750EuQ;
import X.C822310W7m;
import X.C822320W7n;
import X.C877770YOu;
import X.InterfaceC882480Yct;
import X.InterfaceC896270Yz8;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment;
import com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment$attachObservers$1;
import com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment$attachObservers$2;
import com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel;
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
public class KiwiBulletFragment extends AmeBaseFragment implements InterfaceC896270Yz8 {
    public static final /* synthetic */ int k = 0;
    public boolean c;
    public NestedScrollView.OnScrollChangeListener d;
    public CoroutineScope e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 881));
    public C0LX6 g;
    public KiwiBulletDelegate h;
    public Job j;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/kiwifruit/bullet/KiwiBulletFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "KiwiBulletFragment";
    }

    public void wV(InterfaceC882480Yct view) {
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
        C0LX6 c0lx6 = this.g;
        if (c0lx6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletView");
            c0lx6 = null;
        }
        TimonTransmit.android_view_View_post(c0lx6, new Runnable() { // from class: X.0LSH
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
        C1212300hXl c1212300hXlYk1 = kiwiBulletFragment.uV().Yk1();
        if (c1212300hXlYk1 != null && (kiwiStruct = c1212300hXlYk1.LJFF) != null) {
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
        String str3;
        String str4;
        String strLIZ;
        Boolean boolIsWrapHeight;
        C1212300hXl c1212300hXlYk1;
        KiwiStruct kiwiStruct;
        KiwiStruct kiwiStruct2;
        KiwiStruct kiwiStruct3;
        KiwiStruct kiwiStruct4;
        Map<String, Object> logInfo;
        KiwiStruct kiwiStruct5;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DynamicPatch dynamicPatch = null;
        this.e = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        C0LX6 c0lx6 = this.g;
        if (c0lx6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletView");
            c0lx6 = null;
        }
        KiwiBulletDelegate kiwiBulletDelegate = new KiwiBulletDelegate(c0lx6);
        kiwiBulletDelegate.y = this;
        this.h = kiwiBulletDelegate;
        C1212300hXl c1212300hXlYk12 = uV().Yk1();
        if (c1212300hXlYk12 != null && (kiwiStruct5 = c1212300hXlYk12.LJFF) != null) {
            dynamicPatch = kiwiStruct5.getDynamicPatch();
        }
        C1212300hXl c1212300hXlYk13 = uV().Yk1();
        if (c1212300hXlYk13 == null || (logPbBean = c1212300hXlYk13.LJIIIZ) == null) {
            logPbBean = new LogPbBean();
        }
        C1212300hXl c1212300hXlYk14 = uV().Yk1();
        String str5 = "";
        if (c1212300hXlYk14 == null || (str = c1212300hXlYk14.LJIIIIZZ) == null) {
            str = "";
        }
        C1212300hXl c1212300hXlYk15 = uV().Yk1();
        if (c1212300hXlYk15 == null || (str2 = c1212300hXlYk15.LJI) == null) {
            str2 = "";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1212300hXl c1212300hXlYk16 = uV().Yk1();
        if (c1212300hXlYk16 != null && (kiwiStruct4 = c1212300hXlYk16.LJFF) != null && (logInfo = kiwiStruct4.getLogInfo()) != null) {
            map = new HashMap(logInfo);
        } else {
            map = new HashMap();
        }
        objectRef.element = map;
        C1212300hXl c1212300hXlYk17 = uV().Yk1();
        if (c1212300hXlYk17 != null && (kiwiStruct3 = c1212300hXlYk17.LJFF) != null) {
            zAreEqual = Intrinsics.areEqual(kiwiStruct3.isWrapHeight(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_wrap_height", Boolean.valueOf(zAreEqual)));
        C1212300hXl c1212300hXlYk18 = uV().Yk1();
        if (c1212300hXlYk18 == null || (str3 = c1212300hXlYk18.LIZ) == null) {
            str3 = "";
        }
        C1212300hXl c1212300hXlYk19 = uV().Yk1();
        if (c1212300hXlYk19 == null || (str4 = c1212300hXlYk19.LIZIZ) == null) {
            str4 = "";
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
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ != null) {
            strLIZ = iCommodityBusinessServiceLIZ.LIZ(str);
        } else {
            strLIZ = null;
        }
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJII = "search_result";
        itemMobParam.LIZ = false;
        itemMobParam.LJIIL = str3;
        itemMobParam.LJIILJJIL = str5;
        Intrinsics.checkNotNull(strLJFF);
        itemMobParam.LJIILL(strLJFF);
        itemMobParam.LJIILL = logPbBean;
        itemMobParam.LJFF = str4;
        itemMobParam.LIZIZ = 7;
        itemMobParam.LJJ(strLIZ2);
        itemMobParam.LJIJI(strLIZ3);
        itemMobParam.LJIL = new ALambdaS905S0100000_21(this, 166);
        itemMobParam.LJJL = strLIZ;
        vV(this, view);
        vV(this, c0lx6);
        ALambdaS0S1800000_21 aLambdaS0S1800000_21 = new ALambdaS0S1800000_21(view, (View) objectRef, (Ref.ObjectRef<HashMap<String, Object>>) str2, (String) kiwiBulletDelegate, (KiwiBulletDelegate) dynamicPatch, (DynamicPatch) logPbBean, (LogPbBean) itemMobParam, (ItemMobParam) mapMapOf, (Map<String, ? extends Object>) this, (KiwiBulletFragment) 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynxContainerHeight = ");
        sb.append(C383750EuQ.LIZ(getParentFragment()).q);
        sb.append(", isWrapHeight = ");
        C1212300hXl c1212300hXlYk110 = uV().Yk1();
        if (c1212300hXlYk110 != null && (kiwiStruct2 = c1212300hXlYk110.LJFF) != null) {
            boolIsWrapHeight = kiwiStruct2.isWrapHeight();
        } else {
            boolIsWrapHeight = null;
        }
        sb.append(boolIsWrapHeight);
        Logger.d("KiwiFruitDebug", StringBuilderCache.release(sb));
        if (C383750EuQ.LIZ(getParentFragment()).q > 0 || ((c1212300hXlYk1 = uV().Yk1()) != null && (kiwiStruct = c1212300hXlYk1.LJFF) != null && Intrinsics.areEqual(kiwiStruct.isWrapHeight(), Boolean.TRUE))) {
            ((Runnable) aLambdaS0S1800000_21.invoke(Integer.valueOf(C383750EuQ.LIZ(getParentFragment()).q))).run();
        } else {
            TimonTransmit.android_view_View_post(view, (Runnable) aLambdaS0S1800000_21.invoke(null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Yct, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment] */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Context context;
        ?? c822320W7n;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            if (this.c) {
                C822310W7m c822310W7m = new C822310W7m(context);
                NestedScrollView.OnScrollChangeListener onScrollChangeListener = this.d;
                c822320W7n = c822310W7m;
                if (onScrollChangeListener != null) {
                    c822310W7m.setOnScrollChangeListener(onScrollChangeListener);
                    c822320W7n = c822310W7m;
                }
            } else {
                c822320W7n = new C822320W7n(context);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c822320W7n, new ViewGroup.LayoutParams(-1, -1));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            C0LX6 c0lx6 = new C0LX6(context);
            this.g = c0lx6;
            c822320W7n.addView(c0lx6, layoutParams);
            wV(c822320W7n);
            return c822320W7n;
        }
        return null;
    }
}
