package com.ss.android.ugc.aweme.fund.redpacket.utils;

import X.C0UMO;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadConfig;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadKeys;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RedPacketUploadManager {
    public static RedPacketCoverUploadConfig LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UploadType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UploadType[] $VALUES;
        public static final UploadType TYPE_IMAGE;
        public static final UploadType TYPE_VIDEO;

        public static EnumEntries<UploadType> getEntries() {
            return $ENTRIES;
        }

        public static UploadType[] values() {
            return (UploadType[]) $VALUES.clone();
        }

        static {
            UploadType uploadType = new UploadType("TYPE_IMAGE", 0);
            TYPE_IMAGE = uploadType;
            UploadType uploadType2 = new UploadType("TYPE_VIDEO", 1);
            TYPE_VIDEO = uploadType2;
            UploadType[] uploadTypeArr = {uploadType, uploadType2};
            $VALUES = uploadTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(uploadTypeArr);
        }

        public static UploadType valueOf(String str) {
            return (UploadType) Enum.valueOf(UploadType.class, str);
        }

        public UploadType(String str, int i) {
        }
    }

    public static boolean LIZ(UploadType uploadType, RedPacketCoverUploadConfig config) {
        Long expireTime;
        Long expireTime2;
        Intrinsics.checkNotNullParameter(uploadType, "uploadType");
        Intrinsics.checkNotNullParameter(config, "config");
        int i = C0UMO.LIZ[uploadType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                RedPacketCoverUploadKeys videoConfig = config.getVideoConfig();
                if (videoConfig != null && (expireTime2 = videoConfig.getExpireTime()) != null) {
                    if (System.currentTimeMillis() > expireTime2.longValue() * 1000) {
                        return true;
                    }
                    return false;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            RedPacketCoverUploadKeys imageConfig = config.getImageConfig();
            if (imageConfig != null && (expireTime = imageConfig.getExpireTime()) != null) {
                if (System.currentTimeMillis() > expireTime.longValue() * 1000) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}
