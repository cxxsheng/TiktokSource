package com.tencent.mm.opensdk.modelbiz;

import android.os.Bundle;

/* loaded from: classes49.dex */
public interface IWXChannelJumpInfo {
    boolean checkArgs();

    void serialize(Bundle bundle);

    int type();

    void unserialize(Bundle bundle);
}
