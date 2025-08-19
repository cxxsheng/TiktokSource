package com.bytedance.android.shopping.api.mall.multitab.ability;

import X.InterfaceC283550AxC;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.mall.homepage.multitab.service.ECMultiTabService;

/* loaded from: classes7.dex */
public interface IMultiTabScrollAbility extends InterfaceC283550AxC {
    public static final Companion Companion = Companion.LIZ;

    void onScrolled(int i);

    void zB();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        /* JADX WARN: Multi-variable type inference failed */
        public final IMultiTabScrollAbility get(Activity activity) {
            if (!(activity instanceof LifecycleOwner) || activity == 0) {
                return null;
            }
            return (IMultiTabScrollAbility) ECMultiTabService.LIZ().get(IMultiTabScrollAbility.class, (LifecycleOwner) activity);
        }
    }
}
