package com.bytedance.locallife.aweme.groupon.container.impl;

import X.C788130Up6;
import X.C981140bWv;
import X.C982080bYR;
import X.C984540bcP;
import X.C989130bjo;
import X.C990460blx;
import X.InterfaceC973680bKt;
import X.InterfaceC980900bWX;
import X.InterfaceC981130bWu;
import X.InterfaceC982040bYN;
import X.InterfaceC983710bb4;
import X.InterfaceC988390bic;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.container.api.INearbyC2FeedService;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedService implements INearbyC2FeedService {
    public static volatile NearbyFeedService LIZ;

    public static NearbyFeedService LIZLLL() {
        if (LIZ == null) {
            synchronized (NearbyFeedService.class) {
                if (LIZ == null) {
                    LIZ = new NearbyFeedService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyC2FeedService
    public final InterfaceC980900bWX LIZ(InterfaceC973680bKt c2Context) {
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx lifecycleOwner = c2Context.getLifecycleOwner();
        c788130Up6.getClass();
        return (InterfaceC980900bWX) C788130Up6.LJFF(InterfaceC980900bWX.class, lifecycleOwner);
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyC2FeedService
    public final InterfaceC980900bWX LIZIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        return (InterfaceC980900bWX) C788130Up6.LJFF(InterfaceC980900bWX.class, lifecycleOwner);
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyC2FeedService
    public final NearbyC2Feed LIZJ(C981140bWv c2Context, InterfaceC981130bWu c2Container, InterfaceC988390bic interfaceC988390bic, C989130bjo c989130bjo, NearbyC2DialogHelper halfDialogHelper, C982080bYR fullPageClickRecognition) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(c2Container, "c2Container");
        Intrinsics.checkNotNullParameter(halfDialogHelper, "halfDialogHelper");
        Intrinsics.checkNotNullParameter(fullPageClickRecognition, "fullPageClickRecognition");
        NearbyC2Feed nearbyC2Feed = new NearbyC2Feed(c2Context, c2Container, interfaceC988390bic, c989130bjo, halfDialogHelper, fullPageClickRecognition);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx lifecycleOwner = c2Context.getLifecycleOwner();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC980900bWX.class, nearbyC2Feed, lifecycleOwner);
        C990460blx lifecycleOwner2 = c2Context.getLifecycleOwner();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC983710bb4.class, nearbyC2Feed, lifecycleOwner2);
        nearbyC2Feed.LJJIIZI();
        InterfaceC982040bYN interfaceC982040bYN = (InterfaceC982040bYN) C788130Up6.LJFF(InterfaceC982040bYN.class, c2Context.getLifecycleOwner());
        if (interfaceC982040bYN != null) {
            interfaceC982040bYN.bB0(new C984540bcP(nearbyC2Feed));
        }
        return nearbyC2Feed;
    }
}
