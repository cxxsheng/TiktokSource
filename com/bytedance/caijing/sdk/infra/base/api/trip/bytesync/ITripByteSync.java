package com.bytedance.caijing.sdk.infra.base.api.trip.bytesync;

import com.bytedance.caijing.sdk.infra.base.api.trip.bytesync.ITripByteSyncHandler;

/* loaded from: classes50.dex */
public interface ITripByteSync extends ITripByteSyncHandler {

    public static final class DefaultImpls {
        public static String bizTag(ITripByteSync iTripByteSync) {
            return ITripByteSyncHandler.DefaultImpls.bizTag(iTripByteSync);
        }
    }
}
