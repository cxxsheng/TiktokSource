package com.bytedance.android.livesdkapi.linkmic;

import X.InterfaceC1721506hu;
import android.content.Context;
import androidx.lifecycle.LiveData;
import com.bytedance.android.livesdkapi.livereplay.ILiveRoomInfo;

/* loaded from: classes46.dex */
public interface IECLiveLinkmicService {
    InterfaceC1721506hu createECLinkmicExplainCardWidget(Context context, ILiveRoomInfo iLiveRoomInfo, ILinkmicInfo iLinkmicInfo);

    LiveData<Boolean> getECLinkmicExplainCardState(String str);
}
