package com.bytedance.android.livesdkapi.linkmic;

import androidx.lifecycle.LiveData;

/* loaded from: classes12.dex */
public interface ILinkmicInfo {
    LiveData<Integer> getLinkmicUILayout();

    LiveData<Boolean> getPkLastBattleResultState();
}
