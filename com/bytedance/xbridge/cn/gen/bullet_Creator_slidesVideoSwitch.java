package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class bullet_Creator_slidesVideoSwitch {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0tNU
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "slidesVideoSwitch";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Fragment fragmentLIZLLL;
                IFeedSlidesPhotosVM feedSlidesPhotosVM;
                int currentItem;
                ICommonHorizonView iCommonHorizonView;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
                int iOptInt = params.optInt("index");
                if (c1569040qp9 != null && (fragmentLIZLLL = c1569040qp9.LIZLLL()) != null && (feedSlidesPhotosVM = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragmentLIZLLL)) != null) {
                    C1657820t8L c1657820t8LBh0 = feedSlidesPhotosVM.bh0();
                    if (c1657820t8LBh0 != null && (iCommonHorizonView = (ICommonHorizonView) c1657820t8LBh0.getValue()) != null) {
                        currentItem = iCommonHorizonView.getCurrentItem() - C0G0D.LJI(Integer.valueOf(iCommonHorizonView.getCurrentPosition()));
                    } else {
                        currentItem = 0;
                    }
                    int i = iOptInt + currentItem;
                    if (feedSlidesPhotosVM != null) {
                        feedSlidesPhotosVM.K70(true, true);
                        feedSlidesPhotosVM.ET(i);
                    }
                }
            }
        };
    }
}
