package com.bytedance.android.livesdkapi.service.gamecp;

import X.C1018170cUe;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import java.util.HashMap;

/* loaded from: classes35.dex */
public interface ILiveFloatViewService {
    void LIZ();

    void LIZIZ();

    void LIZJ(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener);

    void LIZLLL(Context context, long j, boolean z, boolean z2, RelativeLayout.LayoutParams layoutParams);

    void LJ(C1018170cUe c1018170cUe);

    String getCurResolution();

    boolean isFloatViewShowing();

    void pauseLiveStream();

    void setResolution(String str);

    void showFloatViewNow(Context context, Long l, boolean z, boolean z2, HashMap<String, String> map, HashMap<String, String> map2);

    void showFloatViewNow(DialogFragment dialogFragment, FrameLayout frameLayout, Long l, boolean z, boolean z2, HashMap<String, String> map, HashMap<String, String> map2);

    void stopFloatView();

    void toggleLiveAudio(boolean z);
}
