package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import X.C1002310c54;
import X.C1534150pus;
import X.C1534170puu;
import X.C16XT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ug.sdk.poi.model.PoiOperationType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.permission.Permissions;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes38.dex */
public final class PoiPublishExtension$requestAccessMediaLocationPermission$1 implements Permissions.Callback {
    public final /* synthetic */ PoiPublishExtension LIZ;
    public final /* synthetic */ Function0<Unit> LIZIZ;

    public PoiPublishExtension$requestAccessMediaLocationPermission$1(PoiPublishExtension poiPublishExtension, Function0<Unit> function0) {
        this.LIZ = poiPublishExtension;
        this.LIZIZ = function0;
    }

    @Override // com.ss.android.ugc.aweme.permission.Permissions.Callback
    public final void onRequestPermissionResult(String[] strArr, int[] iArr) {
        String str;
        if (iArr != null) {
            boolean z = false;
            if (iArr.length != 0) {
                if (iArr[0] == 0) {
                    z = true;
                    PoiPublishExtension poiPublishExtension = this.LIZ;
                    C16XT c16xt = poiPublishExtension.a;
                    ExtensionMisc extensionMisc = poiPublishExtension.LJIIL();
                    ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this.LIZ, 454);
                    c16xt.getClass();
                    Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
                    List<String> list = c16xt.C;
                    if (list != null) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new PoiPublishViewModel$doLoadMediaExif$1(c16xt, list, extensionMisc, aLambdaS873S0100000_42, null), 3, null);
                    }
                } else {
                    PoiPublishExtension poiPublishExtension2 = this.LIZ;
                    PoiPublishExtension.ClickSource clickSource = PoiPublishExtension.ClickSource.NORMAL;
                    poiPublishExtension2.getClass();
                    C1534150pus.LIZJ.getClass();
                    C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
                    c1534150pusLIZ.getClass();
                    c1534150pusLIZ.LIZ(PoiOperationType.OPEN_POI_LIST, "");
                    poiPublishExtension2.LJIILL(clickSource);
                    poiPublishExtension2.k.LIZJ();
                    Function0<Unit> function0 = this.LIZIZ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilderNewBuilder.appendParam("permission_granted", str);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("get_media_location_permission", mapBuilder);
            }
        }
    }
}
