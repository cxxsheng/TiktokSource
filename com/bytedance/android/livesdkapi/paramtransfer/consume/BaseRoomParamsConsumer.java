package com.bytedance.android.livesdkapi.paramtransfer.consume;

import android.os.Bundle;
import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.android.livesdkapi.paramtransfer.model.RoomBundleParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class BaseRoomParamsConsumer implements IRoomParamsConsumer {
    public final List<IRoomParamsConsumeObserver> LIZ = new ArrayList();

    @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
    public void consume(RoomBundleParams roomBundleParams, RoomParamsConsumeStage stage, Bundle bundle, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(stage, "stage");
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
    public String getBundleKey() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
    public String getClickParam(RoomBundleParams roomBundleParams) {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
    public String getCommonParam(RoomBundleParams roomBundleParams) {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
    public String getFirstShowParam(RoomBundleParams roomBundleParams) {
        return "";
    }

    public final List<IRoomParamsConsumeObserver> getRoomParamsConsumeObservers() {
        return this.LIZ;
    }

    public final void dispatchConsumeObserver(int i, Bundle bundle, long j) {
        List<IRoomParamsConsumeObserver> list;
        if (bundle != null && (list = this.LIZ) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                IRoomParamsConsumeObserver iRoomParamsConsumeObserver = (IRoomParamsConsumeObserver) it.next();
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            iRoomParamsConsumeObserver.LIZJ();
                        }
                    } else {
                        iRoomParamsConsumeObserver.LIZ();
                    }
                } else {
                    iRoomParamsConsumeObserver.LIZIZ();
                }
            }
        }
    }
}
