package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0TMB;
import X.C1FTD;
import X.C701690RXo;
import X.InterfaceC746870TBi;
import androidx.lifecycle.LiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.services.publish.PoiPublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS431S0000000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ExitPublishHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ObjectContainer diContainer) {
        LiveData<Pair<PermissionWrapper, C1FTD>> liveDataLq0;
        Pair<PermissionWrapper, C1FTD> value;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Object objLJII = diContainer.LJII(null, PublishPageParams.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        C0TMB c0tmb = (C0TMB) diContainer.LJIILIIL(null, C0TMB.class);
        InterfaceC746870TBi interfaceC746870TBi = (InterfaceC746870TBi) diContainer.LJIILIIL(null, InterfaceC746870TBi.class);
        PublishData publishData = ((PublishPageParams) objLJII).a;
        if (c0tmb != null) {
            c0tmb.xx(publishData.getPublishModel(), AFLambdaS431S0000000_18.get$arr$(5));
        }
        if (interfaceC746870TBi != null && (liveDataLq0 = interfaceC746870TBi.Lq0()) != null && (value = liveDataLq0.getValue()) != null) {
            publishData.getEditPermissionModel().update(value.getFirst(), value.getSecond());
        }
        C701690RXo.LJ().LJ = null;
        if (interfaceC746870TBi != null) {
            interfaceC746870TBi.hG0(PoiPublishModel.class, new ALambdaS902S0100000_18(publishData, 372));
        }
    }
}
