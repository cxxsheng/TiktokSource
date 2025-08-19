package com.bytedance.android.livesdkapi.replay;

import X.C073G;
import X.C2362191HSc;
import X.C942900aXF;
import X.InterfaceC1750906me;
import android.content.Context;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.entity.PlayEntity;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes16.dex */
public interface IReplayPlayerHelper extends InterfaceC1750906me {
    void LLIFFJFJJ(Function0<Unit> function0);

    void LLII(String str, String str2, long j, long j2, long j3, String str3, PlayEntity playEntity, String str4, Map<String, String> map, boolean z);

    void LLIIII(String str, int i, ImageView.ScaleType scaleType);

    MutableLiveData<Integer> LLIIIILZ();

    void LLIIIJ(Context context, C942900aXF c942900aXF);

    void LLIIIL(Context context, IVideoPlayListener iVideoPlayListener);

    void LLIIIZ(Context context, IVideoPlayListener iVideoPlayListener);

    void LLIIJI(Episode episode, ImageView.ScaleType scaleType);

    void LLIIJLIL(Context context, C942900aXF c942900aXF);

    void LLIIL(String str, String str2, long j, long j2, String str3, PlayEntity playEntity, ReplayPaidInfo replayPaidInfo, Map map, boolean z);

    MutableLiveData<Long> getReplayPaidCountDown();

    /* synthetic */ C2362191HSc getVideoSnapshotInfo();

    void hideCover();

    @Override // X.InterfaceC1750906me
    /* synthetic */ boolean isPlaying();

    @Override // X.InterfaceC1750906me
    /* synthetic */ void pause();

    @Override // X.InterfaceC1750906me
    /* synthetic */ void release();

    /* synthetic */ void resolutionDegrade();

    @Override // X.InterfaceC1750906me
    /* synthetic */ void resume();

    /* synthetic */ void seek(long j);

    /* synthetic */ void setLoop(boolean z);

    /* synthetic */ void setMute(boolean z);

    /* synthetic */ void setPlayerConfiger(C073G c073g);

    /* synthetic */ void setReleaseEnable(boolean z);

    /* synthetic */ void setTag(String str, String str2);

    void showCover();
}
