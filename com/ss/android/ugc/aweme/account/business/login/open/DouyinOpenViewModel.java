package com.ss.android.ugc.aweme.account.business.login.open;

import X.C0V2E;
import X.C0VKZ;
import X.C793650Uy0;
import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.LifecycleHelpersKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lite.douyinapi.DouyinOpenCallbackManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DouyinOpenViewModel extends AndroidViewModel {
    public static final /* synthetic */ int l = 0;
    public C0VKZ a;
    public BaseAccountFlowFragment b;
    public boolean c;
    public final MutableLiveData<Boolean> d;
    public String e;
    public boolean f;
    public int g;
    public long h;
    public HashMap<String, String> i;
    public HashMap<String, String> j;
    public final Lazy k;

    public final void al1() {
        if (this.h <= 0) {
            return;
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZIZ(System.currentTimeMillis() - this.h, "duration");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_auth_call_back_duration", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.login.open.DouyinOpenViewModel", "com.ss.android.ugc.aweme.account.business.login.open.DouyinOpenViewModel", "mobOpenAuthDuration", "()V", "0");
        this.h = 0L;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        BaseAccountFlowFragment baseAccountFlowFragment = this.b;
        if (baseAccountFlowFragment != null) {
            Lazy lazy = DouyinOpenCallbackManager.LIZ;
            Object callback = this.k.getValue();
            Intrinsics.checkNotNullParameter(callback, "callback");
            Object obj = DouyinOpenCallbackManager.LIZ().get(baseAccountFlowFragment);
            if (obj == null) {
                obj = null;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) obj;
            if (copyOnWriteArrayList == null) {
                DouyinOpenCallbackManager.LIZ().remove(baseAccountFlowFragment);
            } else {
                copyOnWriteArrayList.remove(callback);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DouyinOpenViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.d = new MutableLiveData<>();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 140));
    }

    public final void Zk1(int i, String str) {
        boolean z;
        String str2;
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("normal_verify_type", "jump"), TuplesKt.to("error_code", String.valueOf(i)), TuplesKt.to("fail_info", str), TuplesKt.to("is_intermediate_process", "0"));
        HashMap<String, String> map = this.i;
        if (map != null && map.containsKey("login_method")) {
            z = true;
        } else {
            z = false;
        }
        BaseAccountFlowFragment baseAccountFlowFragment = null;
        if (z) {
            HashMap<String, String> map2 = this.i;
            if (map2 != null) {
                str2 = map2.get("login_method");
            } else {
                str2 = null;
            }
            mapHashMapOf.put("login_method", str2);
        } else {
            mapHashMapOf.put("login_method", AccountMobHelper.LIZIZ(this.g));
        }
        HashMap<String, String> map3 = this.i;
        if (map3 != null) {
            mapHashMapOf.putAll(map3);
        }
        HashMap<String, String> map4 = this.j;
        if (map4 != null) {
            mapHashMapOf.putAll(map4);
        }
        mapHashMapOf.putAll(MapsKt__MapsKt.hashMapOf(TuplesKt.to("normal_share_login_error_code", String.valueOf(i)), TuplesKt.to("normal_share_login_fail_info", str)));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment2 = this.b;
        if (baseAccountFlowFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
        } else {
            baseAccountFlowFragment = baseAccountFlowFragment2;
        }
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, mapHashMapOf);
        Map<String, String> map5 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map5, "builder(...)");
        C0V2E.LIZJ(1, map5);
    }

    public static void Yk1(DouyinOpenViewModel douyinOpenViewModel, FragmentActivity activity, final BaseAccountFlowFragment fragment) {
        douyinOpenViewModel.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        douyinOpenViewModel.b = fragment;
        douyinOpenViewModel.a = new C0VKZ(activity);
        douyinOpenViewModel.f = false;
        Lazy lazy = DouyinOpenCallbackManager.LIZ;
        Object callback = douyinOpenViewModel.k.getValue();
        Intrinsics.checkNotNullParameter(callback, "callback");
        LinkedHashMap linkedHashMapLIZ = DouyinOpenCallbackManager.LIZ();
        Object copyOnWriteArrayList = linkedHashMapLIZ.get(fragment);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            linkedHashMapLIZ.put(fragment, copyOnWriteArrayList);
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) copyOnWriteArrayList;
        if (copyOnWriteArrayList2.isEmpty()) {
            LifecycleHelpersKt.LIZ(fragment, new ByteXGenericLifecycleObserver() { // from class: X.0VIU
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    DouyinOpenCallbackManager.LIZ().remove(fragment);
                }
            });
        }
        copyOnWriteArrayList2.addIfAbsent(callback);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02d2 A[Catch: Exception -> 0x02f5, TryCatch #1 {Exception -> 0x02f5, blocks: (B:69:0x02ca, B:71:0x02d2, B:72:0x02dc), top: B:99:0x02ca }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02dc A[Catch: Exception -> 0x02f5, TryCatch #1 {Exception -> 0x02f5, blocks: (B:69:0x02ca, B:71:0x02d2, B:72:0x02dc), top: B:99:0x02ca }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x036c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean bl1(final java.lang.String r31, boolean r32, final boolean r33, java.util.HashMap<java.lang.String, java.lang.String> r34, java.util.HashMap<java.lang.String, java.lang.String> r35, final kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, java.lang.String>, kotlin.Unit> r36) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.login.open.DouyinOpenViewModel.bl1(java.lang.String, boolean, boolean, java.util.HashMap, java.util.HashMap, kotlin.jvm.functions.Function1):boolean");
    }
}
