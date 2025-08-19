package com.ss.android.ugc.aweme.partshow;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public interface SearchPartShowService {
    boolean canMoveToNext();

    Bundle getPartShowParam(JumpEntranceInfo jumpEntranceInfo, String str);

    Bundle getPartShowParam(JumpEntranceInfo jumpEntranceInfo, JSONObject jSONObject);

    Bundle getPartShowParam(JumpEntranceInfo jumpEntranceInfo, boolean z);

    boolean isPartShowExperimentEnable();

    boolean isSearchPartShowFinished(FragmentActivity fragmentActivity);

    void setWhenPlay(Context context, Object obj);
}
