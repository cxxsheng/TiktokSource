package com.ss.android.ugc.aweme.commerce.sdk.collect;

import X.AbstractC19287710Rc;
import X.C1074760dxv;
import X.C10OS;
import X.C895903Vi;
import X.InterfaceC1074770dxw;
import X.InterfaceC1324010kRw;
import X.InterfaceC357400Dt1;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.collect.CollectionChangedEvent;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.collect.container.CollectYataFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ShoppingCollectFragmentDelegate extends AbstractC19287710Rc implements C10OS {
    public Fragment l;

    /* renamed from: m, reason: collision with root package name */
    public CollectionChangedEvent f9052m;
    public boolean n;
    public final Map<String, String> o = new LinkedHashMap();
    public final boolean p;
    public final C1074760dxv q;

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC19280410Oh
    public final /* synthetic */ void LJIJJ(Aweme aweme) {
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/collect/ShoppingCollectFragmentDelegate";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShoppingCollectFragmentDelegate";
    }

    @Override // X.InterfaceC19280410Oh
    public final /* synthetic */ void yf() {
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        InterfaceC1074770dxw interfaceC1074770dxw;
        ActivityResultCaller activityResultCaller = this.l;
        if (!(activityResultCaller instanceof InterfaceC1074770dxw) || (interfaceC1074770dxw = (InterfaceC1074770dxw) activityResultCaller) == null) {
            return null;
        }
        return interfaceC1074770dxw.Wp();
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        ECLogService.INSTANCE.tag("ShoppingCollectFragmentDelegate").i("needRefresh()");
        return true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (!this.n) {
            HV();
        }
    }

    @Override // X.C10OS
    public final View LJJLIIIJJIZ() {
        InterfaceC1074770dxw interfaceC1074770dxw;
        ActivityResultCaller activityResultCaller = this.l;
        RecyclerView recyclerViewWp = null;
        if ((activityResultCaller instanceof InterfaceC1074770dxw) && (interfaceC1074770dxw = (InterfaceC1074770dxw) activityResultCaller) != null && (recyclerViewWp = interfaceC1074770dxw.Wp()) != null) {
            recyclerViewWp.setTag(this.q);
        }
        return recyclerViewWp;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ((LinkedHashMap) this.o).clear();
        this.l = null;
        EventBusWrapper.unregister(this);
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (!isHidden() && this.n) {
            HV();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0dxv] */
    public ShoppingCollectFragmentDelegate() {
        boolean booleanValue = false;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "ec_fix_dylite_personal_collect_cold_launch_issue", 31744, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ab.ECFixDylitePersonalCollectColdLaunchIssue", "gset", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.p = true ^ booleanValue;
        this.q = new InterfaceC1324010kRw() { // from class: X.0dxv
            @Override // X.InterfaceC1324010kRw
            public final boolean isTop() {
                InterfaceC1074770dxw interfaceC1074770dxw;
                ActivityResultCaller activityResultCaller = this.LIZ.l;
                if ((activityResultCaller instanceof InterfaceC1074770dxw) && (interfaceC1074770dxw = (InterfaceC1074770dxw) activityResultCaller) != null) {
                    return interfaceC1074770dxw.DT();
                }
                return true;
            }
        };
    }

    public final void HV() {
        InterfaceC1074770dxw interfaceC1074770dxw;
        CollectionChangedEvent collectionChangedEvent = this.f9052m;
        if (collectionChangedEvent != null) {
            boolean z = false;
            if (collectionChangedEvent.LIZ) {
                z = true;
            }
            if (z || this.n) {
                ActivityResultCaller activityResultCaller = this.l;
                if ((activityResultCaller instanceof InterfaceC1074770dxw) && (interfaceC1074770dxw = (InterfaceC1074770dxw) activityResultCaller) != null) {
                    interfaceC1074770dxw.IT();
                }
            }
            this.f9052m = null;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void clickCommentEvent(CollectionChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f9052m = event;
    }

    @Override // X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        InterfaceC1074770dxw interfaceC1074770dxw;
        super.onHiddenChanged(z);
        if (!z && this.n) {
            ActivityResultCaller activityResultCaller = this.l;
            if ((activityResultCaller instanceof InterfaceC1074770dxw) && (interfaceC1074770dxw = (InterfaceC1074770dxw) activityResultCaller) != null) {
                interfaceC1074770dxw.IT();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void receiveGroupBuyEvent(C895903Vi event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZIZ.optString("eventName"), "awe_favorite_goods_action")) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = event.LIZIZ.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        boolean z = true;
        if (jSONObjectOptJSONObject.optInt("action") != 1) {
            z = false;
        }
        String strOptString = jSONObjectOptJSONObject.optString("item_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.f9052m = new CollectionChangedEvent(z, strOptString);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        Context context;
        CollectYataFragment collectYataFragmentLIZ;
        InterfaceC357400Dt1 collectService;
        Set<String> setKeySet;
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (setKeySet = arguments.keySet()) != null) {
            for (String str : setKeySet) {
                Bundle arguments2 = getArguments();
                if (arguments2 != null && (string = arguments2.getString(str)) != null) {
                    this.o.put(str, string);
                }
            }
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z = arguments3.getBoolean("is_as_profile_sub_tab", false);
        } else {
            z = false;
        }
        this.n = z;
        if (z) {
            this.o.put("is_from_personal", ProfileManager.VERSION);
        } else {
            this.o.put("is_from_personal", "0");
        }
        this.o.put("collect_experiment_value", String.valueOf(ABManager.getInstance().getIntValue(true, "collect_yata_opt", 31744, 0)));
        if (!this.p && (context = getContext()) != null) {
            IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
            if (iEShoppingService != null && (collectService = iEShoppingService.getCollectService()) != null) {
                collectYataFragmentLIZ = collectService.LIZ(context, this.o);
            } else {
                collectYataFragmentLIZ = null;
            }
            this.l = collectYataFragmentLIZ;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.p) {
            ECSdk.INSTANCE.getService(IEShoppingService.class, new ALambdaS891S0100000_7(this, 518));
        } else {
            Fragment fragment = this.l;
            if (fragment != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.d57, fragment);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d07ac, viewGroup, false);
    }
}
