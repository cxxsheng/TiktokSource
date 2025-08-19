package com.bytedance.android.shopping.api.host;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.shopping.api.video.IECVideoPlayerPoolManager;
import com.bytedance.android.shopping.api.video.IECVideoViewHelper;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public interface IECVideoHostService {

    public static final class DefaultImpls {
    }

    void cacheAweme(String str, String str2);

    void changeAwemeSource(String str, String str2);

    void checkAndInsureVideoSurface(Context context, String str, String str2);

    void detachVideo(String str, ViewGroup viewGroup);

    void endVideo(String str);

    void enterDetail(Context context, String str, String str2, String str3, String str4, ViewGroup viewGroup, LifecycleOwner lifecycleOwner, Function0<Unit> function0);

    void enterDetailWithAwemeList(Context context, List<String> list, String str, String str2, String str3, ViewGroup viewGroup, LifecycleOwner lifecycleOwner, String str4, Function1<? super String, Unit> function1);

    int getAwemeVideoScaleType(String str);

    Long getDuration(String str);

    IECVideoPlayer getECVideoPlayer(SimPlayerStrategyConfig simPlayerStrategyConfig);

    IECVideoPlayerPoolManager getECVideoPlayerPoolManager();

    IECVideoViewHelper getECVideoViewHelper(ViewGroup viewGroup);

    Observable<Boolean> getVideoDataToCacheByIds(List<String> list);

    boolean hasVideoDataInCache(String str);

    void muteVideo(String str, boolean z);

    void pauseVideo(String str);

    boolean playVideo(Context context, String str, String str2, ViewGroup viewGroup, boolean z, boolean z2, boolean z3, Function1<? super Long, Unit> function1, Function0<Unit> function0, AVScene aVScene);

    void replayAwemeSource(String str, String str2);

    void resumeVideo(String str);

    void setAutoAudioFocusEnable(boolean z);
}
