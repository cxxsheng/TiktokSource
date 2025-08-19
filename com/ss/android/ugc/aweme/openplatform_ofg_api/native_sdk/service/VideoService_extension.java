package com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service;

import X.C1349110l6Q;
import X.InterfaceC1340650ksm;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgToken;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.external.ui.IEditService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VideoService_extension {
    public static final VideoService_extension INSTANCE = new VideoService_extension();

    @JvmStatic
    public static final void startEdit(IEditService iEditService, Context context, EditConfig editConfig, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iEditService, "<this>");
        Intrinsics.checkNotNullParameter(editConfig, "editConfig");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.video.edit");
        iEditService.startEdit(context, editConfig);
    }

    @JvmStatic
    public static final void startRecord(IRecordService iRecordService, Context context, RecordConfig recordConfig, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iRecordService, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.video.record");
        iRecordService.startRecord(context, recordConfig);
    }

    @JvmStatic
    public static final void enterDetailOrCut(InterfaceC1340650ksm interfaceC1340650ksm, String id, List<String> list, int i, String shootWay, String enterFrom, Bundle extras, MpResultCallback mpResultCallback, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(interfaceC1340650ksm, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(mpResultCallback, "mpResultCallback");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.video.cutSame");
        interfaceC1340650ksm.LJFF(id, list, shootWay, extras, mpResultCallback);
    }
}
