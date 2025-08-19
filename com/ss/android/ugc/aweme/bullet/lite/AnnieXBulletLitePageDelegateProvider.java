package com.ss.android.ugc.aweme.bullet.lite;

import X.C1535950pxm;
import X.InterfaceC1535520px5;
import android.view.View;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.lite.base.IAnnieXLitePageDelegateProvider;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXBulletLitePageDelegateProvider implements IAnnieXLitePageDelegateProvider {
    @Override // com.bytedance.android.anniex.lite.base.IAnnieXLitePageDelegateProvider
    public final InterfaceC1535520px5 LJJIIJZLJL() {
        return new C1535950pxm() { // from class: X.0pxt
            public WeakReference<IContainer> c;

            @Override // X.C1535950pxm, X.InterfaceC1535520px5
            public final void onRelease() {
                super.onRelease();
                WeakReference<IContainer> weakReference = this.c;
                if (weakReference != null) {
                    weakReference.clear();
                }
                EventBusWrapper.unregister(this);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onBulletBroadCastEvent(final C1225040hsJ broadCastEvent) {
                IContainer iContainer;
                Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
                WeakReference<IContainer> weakReference = this.c;
                if (weakReference != null && (iContainer = weakReference.get()) != null) {
                    iContainer.sendEvent(new IEvent(broadCastEvent) { // from class: X.0pxu
                        public final String LIZ;
                        public final JSONObject LIZIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZIZ;
                        }

                        {
                            this.LIZ = broadCastEvent.LIZ;
                            this.LIZIZ = broadCastEvent.LIZIZ;
                        }
                    });
                }
            }

            @Override // X.C1535950pxm, X.InterfaceC1535520px5
            public final void LIZLLL(View rootView, IContainer iContainer, C1528280plP annieXContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(iContainer, "iContainer");
                Intrinsics.checkNotNullParameter(annieXContext, "annieXContext");
                super.LIZLLL(rootView, iContainer, annieXContext);
                this.c = new WeakReference<>(iContainer);
                EventBusWrapper.register(this);
                View kitView = iContainer.getKitView();
                if (kitView != null) {
                    C19K6.LIZ(kitView);
                }
            }
        };
    }
}
