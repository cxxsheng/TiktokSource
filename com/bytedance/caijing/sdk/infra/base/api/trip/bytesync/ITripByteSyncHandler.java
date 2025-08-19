package com.bytedance.caijing.sdk.infra.base.api.trip.bytesync;

import com.bytedance.caijing.sdk.infra.base.api.bytesync.IByteSyncHandler;

/* loaded from: classes50.dex */
public interface ITripByteSyncHandler extends IByteSyncHandler {

    public static final class DefaultImpls {
        public static String bizTag(ITripByteSyncHandler iTripByteSyncHandler) {
            return "trip";
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.bytesync.IByteSyncHandler
    String bizTag();
}
