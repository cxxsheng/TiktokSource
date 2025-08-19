package com.ss.android.pull.constants;

import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;

/* loaded from: classes3.dex */
public enum PullVersion {
    V0("v0"),
    V1("v1"),
    V2("v2"),
    V3("v3");

    public String version;

    public static PullVersion parseFromPullApiStrategy(int i) {
        if ((i & 3) != 3 && (i & 48) != 48 && (i & CameraPositionConfigMaxFrameSize.DEFAULT) != 768 && (i & MessageConstant.CommandId.COMMAND_BASE) != 12288) {
            if ((i & 2) != 2 && (i & 32) != 32 && (i & 512) != 512 && (i & 8192) != 8192) {
                if ((i & 1) != 1 && (i & 16) != 16 && (i & 256) != 256 && (i & 4096) != 4096) {
                    return V0;
                }
                return V1;
            }
            return V2;
        }
        return V3;
    }

    PullVersion(String str) {
        this.version = str;
    }
}
