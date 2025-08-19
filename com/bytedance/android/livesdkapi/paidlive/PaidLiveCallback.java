package com.bytedance.android.livesdkapi.paidlive;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* loaded from: classes34.dex */
public interface PaidLiveCallback {
    void LIZ(int i, Long l, String str, boolean z);

    void LLJJ(Bundle bundle);

    void refreshStreamUrl(IRoom iRoom);
}
