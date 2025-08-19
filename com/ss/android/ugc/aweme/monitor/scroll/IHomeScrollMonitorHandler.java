package com.ss.android.ugc.aweme.monitor.scroll;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.ScrollLogScene;
import com.ss.android.ugc.aweme.ability.UploadReason;

/* loaded from: classes40.dex */
public interface IHomeScrollMonitorHandler {
    String LIZ(UploadReason uploadReason, FragmentActivity fragmentActivity);

    void LIZIZ(String str, ScrollLogScene scrollLogScene);

    void LIZJ(Context context);

    boolean isEnable();

    void onDestroy();
}
