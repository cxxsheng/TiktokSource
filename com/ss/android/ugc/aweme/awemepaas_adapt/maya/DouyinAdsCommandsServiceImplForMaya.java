package com.ss.android.ugc.aweme.awemepaas_adapt.maya;

import X.AbstractC1270940j4L;
import android.app.Activity;
import android.net.Uri;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IDouyinAdsCommandsService;
import com.ss.android.ugc.aweme.im.service.IMGuideToMayaServiceImpl;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DouyinAdsCommandsServiceImplForMaya implements IDouyinAdsCommandsService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IDouyinAdsCommandsService
    public List<AbstractC1270940j4L> getCommandList() {
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1270940j4L() { // from class: X.0jGB
            @Override // X.AbstractC1270940j4L
            public final String name() {
                return "GuideToMayaCommand";
            }

            @Override // X.AbstractC1270940j4L
            public final boolean isAsyncHandleUri() {
                return IMGuideToMayaServiceImpl.LJFF().LIZIZ();
            }

            @Override // X.AbstractC1270940j4L
            public final boolean match(String host, String path) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(path, "path");
                return Intrinsics.areEqual(host, "guide_to_duoshan");
            }

            @Override // X.AbstractC1270940j4L
            public final void handleUri(Activity activity, Uri uri, boolean z) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(uri, "uri");
                IMGuideToMayaServiceImpl.LJFF().LIZ(uri);
                setTarget("guide_to_duoshan");
            }
        });
    }
}
