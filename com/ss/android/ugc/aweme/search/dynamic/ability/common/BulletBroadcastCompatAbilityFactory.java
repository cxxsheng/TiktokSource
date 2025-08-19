package com.ss.android.ugc.aweme.search.dynamic.ability.common;

import X.AbstractC892640YtH;
import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes20.dex */
public class BulletBroadcastCompatAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile BulletBroadcastCompatAbilityFactory LIZ;

    public static BulletBroadcastCompatAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (BulletBroadcastCompatAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new BulletBroadcastCompatAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "BulletBroadcastCompatAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AbstractC892640YtH() { // from class: X.0hNa
            public final String c = "BulletBroadcastCompatAbility";
            public WeakReference<AnnieXLynxView> d;

            @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final String getName() {
                return this.c;
            }

            @Override // X.AbstractC892640YtH
            public final void LJIILIIL() {
                super.LJIILIIL();
                WeakReference<AnnieXLynxView> weakReference = this.d;
                if (weakReference != null) {
                    weakReference.clear();
                }
                EventBusWrapper.unregister(this);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onBulletBroadCastEvent(C1225040hsJ broadCastEvent) {
                AnnieXLynxView annieXLynxView;
                Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
                WeakReference<AnnieXLynxView> weakReference = this.d;
                if (weakReference != null && (annieXLynxView = weakReference.get()) != null) {
                    annieXLynxView.sendEvent(broadCastEvent.LIZ, broadCastEvent.LIZIZ, true);
                }
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                if (annieXLynxView != null) {
                    this.d = new WeakReference<>(annieXLynxView);
                }
                EventBusWrapper.register(this);
            }
        };
    }
}
