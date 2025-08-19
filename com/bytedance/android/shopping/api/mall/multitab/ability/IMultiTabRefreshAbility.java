package com.bytedance.android.shopping.api.mall.multitab.ability;

import X.InterfaceC283550AxC;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.android.shopping.mall.homepage.multitab.service.ECMultiTabService;

/* loaded from: classes7.dex */
public interface IMultiTabRefreshAbility extends InterfaceC283550AxC {
    public static final Companion Companion = Companion.LIZ;

    void Tz(String str);

    boolean Za(String str, RefreshType refreshType);

    void onFinishRefresh(String str);

    void setRefreshEnable(String str, boolean z);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        /* JADX WARN: Multi-variable type inference failed */
        public final IMultiTabRefreshAbility get(Activity activity) {
            if (!(activity instanceof LifecycleOwner) || activity == 0) {
                return null;
            }
            return (IMultiTabRefreshAbility) ECMultiTabService.LIZ().get(IMultiTabRefreshAbility.class, (LifecycleOwner) activity);
        }
    }
}
