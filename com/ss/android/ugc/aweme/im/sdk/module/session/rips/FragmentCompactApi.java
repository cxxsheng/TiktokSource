package com.ss.android.ugc.aweme.im.sdk.module.session.rips;

import X.C1866270yYY;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public interface FragmentCompactApi extends ExposeApi {
    LiveData<C1866270yYY> getActivityResultEvent();

    LiveData<Boolean> getHiddenChangedLiveData();

    String getRealTag();

    View getRootView();

    boolean getUserVisibleHintCompat();

    LiveData<Boolean> getVisibleChangedLiveData();

    boolean hiddenByChatRoomFragment();

    boolean isInPadMode();

    void registerPadOrientationChange(Function0<Unit> function0);

    void unregisterPadOrientationChange(Function0<Unit> function0);
}
