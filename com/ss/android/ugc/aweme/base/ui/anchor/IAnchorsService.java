package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C16B6;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes18.dex */
public interface IAnchorsService {
    void appendAnchorParams(C16B6 c16b6, Function2<? super String, ? super String, Unit> function2);

    String appendUrlParamForMomentMemory(String str, String str2, String str3);

    LegoRequest getAnchorListRequest();

    void initVideoPlayTaskManager();

    boolean isLogin();

    void onPlayCompleted();

    void registerObserverTask(Function1<? super Long, Unit> function1);

    void registerTask(long j, Runnable runnable, Integer num, Boolean bool);

    void resetVideoPlayTaskManager();

    void setHeartBeat(long j);

    void setOtherAnchorIsPlaying();

    void tryPauseVideo(String str);

    void tryResumeVideo(String str, boolean z);
}
