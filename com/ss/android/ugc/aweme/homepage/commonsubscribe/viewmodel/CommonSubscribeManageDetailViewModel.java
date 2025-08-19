package com.ss.android.ugc.aweme.homepage.commonsubscribe.viewmodel;

import X.C0FV4;
import X.C390130FBg;
import X.C394910FTq;
import X.InterfaceC390170FBk;
import X.InterfaceC394780FTd;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.PermissionControl;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.CommonSubscribeApi;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeChangeObserverManager;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.viewmodel.CommonSubscribeManageDetailViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.disposables.Disposable;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CommonSubscribeManageDetailViewModel extends ViewModel {
    public WeakReference<FragmentActivity> a;
    public String b;
    public String c;
    public String d;
    public Bundle e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(177));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(176));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(178));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(179));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(180));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(181));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(175));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10363m = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(182));
    public Disposable n;
    public int o;
    public boolean p;

    public final C394910FTq<ServiceAccount> Yk1() {
        return (C394910FTq) this.h.getValue();
    }

    public final void bl1() {
        if (this.o > 0 || !this.p) {
            return;
        }
        ServiceAccount value = Yk1().getValue();
        value.update((ServiceAccount) ((LiveData) this.i.getValue()).getValue());
        ((LiveData) this.f10363m.getValue()).setValue(value);
    }

    public final void al1() {
        FragmentActivity fragmentActivity;
        WeakReference<FragmentActivity> weakReference;
        FragmentActivity fragmentActivity2;
        FragmentActivity fragmentActivity3;
        this.p = true;
        bl1();
        WeakReference<FragmentActivity> weakReference2 = this.a;
        if (weakReference2 == null || (fragmentActivity3 = weakReference2.get()) == null || fragmentActivity3.isFinishing()) {
            Lazy lazy = CommonSubscribeChangeObserverManager.LIZ;
            ServiceAccount serviceAccount = Yk1().getValue();
            Intrinsics.checkNotNullParameter(serviceAccount, "serviceAccount");
            Iterator it = ((CopyOnWriteArrayList) CommonSubscribeChangeObserverManager.LIZJ.getValue()).iterator();
            while (it.hasNext()) {
                InterfaceC394780FTd interfaceC394780FTd = (InterfaceC394780FTd) ((SoftReference) it.next()).get();
                if (interfaceC394780FTd != null) {
                    interfaceC394780FTd.LIZ(serviceAccount);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatchServiceAccountChange: ");
            sb.append(serviceAccount);
            C0FV4.LIZIZ("CommonSubscribeChangeObserverManager", StringBuilderCache.release(sb));
        }
        Activity topActivity = ActivityStack.getTopActivity();
        WeakReference<FragmentActivity> weakReference3 = this.a;
        if (weakReference3 != null) {
            fragmentActivity = weakReference3.get();
        } else {
            fragmentActivity = null;
        }
        if (Intrinsics.areEqual(topActivity, fragmentActivity) && (weakReference = this.a) != null && (fragmentActivity2 = weakReference.get()) != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity2, fragmentActivity2.getString(R.string.__res_0x7f111d78), null, null, 0, true, null, false, 220, null);
        }
    }

    public final void Zk1(final C390130FBg request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.o <= 0) {
            this.o = 0;
            this.p = false;
        }
        this.o++;
        CommonSubscribeApi.LJ(request, new InterfaceC390170FBk<BaseResponse>() { // from class: X.0FBn
            @Override // X.InterfaceC390170FBk
            public final void onFailure(Throwable th) {
                r1.o--;
                this.LIZ.al1();
            }

            @Override // X.InterfaceC390170FBk
            public final void onSuccess(BaseResponse baseResponse) {
                Object next;
                List<SubscribeChannel> channelList;
                BaseResponse baseResponse2 = baseResponse;
                CommonSubscribeManageDetailViewModel commonSubscribeManageDetailViewModel = this.LIZ;
                commonSubscribeManageDetailViewModel.o--;
                if (baseResponse2 != null && baseResponse2.status_code == 0) {
                    C390130FBg c390130FBg = request;
                    ServiceAccount serviceAccount = (ServiceAccount) ((LiveData) commonSubscribeManageDetailViewModel.i.getValue()).getValue();
                    if (Intrinsics.areEqual(c390130FBg.LIZ, serviceAccount.getId())) {
                        Integer num = c390130FBg.LIZIZ;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            PermissionControl permissionControl = serviceAccount.getPermissionControl();
                            if (permissionControl != null) {
                                permissionControl.setSubStatus(iIntValue);
                            }
                        }
                        Integer num2 = c390130FBg.LIZJ;
                        if (num2 != null) {
                            int iIntValue2 = num2.intValue();
                            PermissionControl permissionControl2 = serviceAccount.getPermissionControl();
                            if (permissionControl2 != null) {
                                permissionControl2.setDisturbStatus(iIntValue2);
                            }
                        }
                        List<C390150FBi> list = c390130FBg.LIZLLL;
                        if (list != null) {
                            for (C390150FBi c390150FBi : list) {
                                List<Subcategory> subcategoryList = serviceAccount.getSubcategoryList();
                                Object obj = null;
                                if (subcategoryList != null) {
                                    Iterator<T> it = subcategoryList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (Intrinsics.areEqual(c390150FBi.LIZ, ((Subcategory) next).getId())) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    Subcategory subcategory = (Subcategory) next;
                                    if (subcategory != null && (channelList = subcategory.getChannelList()) != null) {
                                        Iterator<T> it2 = channelList.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                break;
                                            }
                                            Object next2 = it2.next();
                                            if (Intrinsics.areEqual(c390150FBi.LIZJ, ((SubscribeChannel) next2).getId())) {
                                                obj = next2;
                                                break;
                                            }
                                        }
                                        SubscribeChannel subscribeChannel = (SubscribeChannel) obj;
                                        if (subscribeChannel != null) {
                                            subscribeChannel.setSubStatus(c390150FBi.LIZLLL);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    commonSubscribeManageDetailViewModel.bl1();
                    return;
                }
                commonSubscribeManageDetailViewModel.al1();
            }
        });
    }
}
