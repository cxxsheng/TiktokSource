package com.ixigua.xgmediachooser.chooser.album;

import X.C1775880wCl;
import X.C2317371Fga;
import X.C542770LAi;
import X.C677870Qbe;
import android.app.Application;
import com.ixigua.xgmediachooser.other.GalleryRequest;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes5.dex */
public final class MediaChooserLoadHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static Flow LIZ() {
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = 18;
        Ref.IntRef intRef3 = new Ref.IntRef();
        Ref.IntRef intRef4 = new Ref.IntRef();
        intRef4.element = 18;
        return FlowKt.flow(new MediaChooserAlbumHelper$getAllMedia$1(application, intRef2, intRef, intRef4, intRef3, null));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.util.ArrayList] */
    public static Flow LIZIZ(GalleryRequest mediaChooserRequest) {
        Flow flowLIZ;
        Intrinsics.checkNotNullParameter(mediaChooserRequest, "mediaChooserRequest");
        int i = C542770LAi.LIZ[mediaChooserRequest.LIZJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    flowLIZ = LIZ();
                } else {
                    Application application = C2317371Fga.LIZ;
                    Intrinsics.checkNotNullExpressionValue(application, "application");
                    Ref.IntRef intRef = new Ref.IntRef();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = new ArrayList();
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    booleanRef.element = true;
                    flowLIZ = FlowKt.flow(new MediaChooserAlbumHelper$getAllImage$1(booleanRef, application, 100, intRef, objectRef, null));
                }
            } else {
                Application application2 = C2317371Fga.LIZ;
                Intrinsics.checkNotNullExpressionValue(application2, "application");
                ArrayList arrayList = new ArrayList();
                MediaQueryBusinessManager.LIZIZ.getClass();
                Iterator<MediaModel> it = C677870Qbe.LIZ().LIZIZ(application2, -1, -1, null, 7).iterator();
                while (it.hasNext()) {
                    arrayList.add(C1775880wCl.LIZLLL(application2, it.next()));
                }
                flowLIZ = FlowKt.flow(new MediaChooserAlbumHelper$getAllVideo$2(arrayList, null));
            }
        } else {
            flowLIZ = LIZ();
        }
        FlowKt.onEach(flowLIZ, new MediaChooserLoadHelper$loadAlbum$1(mediaChooserRequest, null));
        return flowLIZ;
    }
}
