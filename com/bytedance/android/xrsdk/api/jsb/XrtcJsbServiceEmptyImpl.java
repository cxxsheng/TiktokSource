package com.bytedance.android.xrsdk.api.jsb;

import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrtcJsbServiceEmptyImpl implements IXrtcJsbService {
    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final long LIZIZ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return -1L;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final void LIZJ(AwemeCallExtraParam awemeCallExtraParam, Function2 function2) {
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final boolean LIZLLL(String roomId, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final int LJ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return 0;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final String LJFF(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return null;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final boolean LJI(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final int LJII(int i, String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return 0;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final boolean LJIIIIZZ(String roomId, String url) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(url, "url");
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final int LJIIIZ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return 0;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final boolean LJIIJ(String roomId, JsbRoomState targetState) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final boolean LJIIJJI(String roomId, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final int LJIIL(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return 0;
    }
}
