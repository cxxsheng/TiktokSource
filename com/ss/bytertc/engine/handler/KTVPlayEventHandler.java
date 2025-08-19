package com.ss.bytertc.engine.handler;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.ktv.IKTVPlayerEventHandler;
import com.ss.bytertc.ktv.data.KTVPlayerErrorCode;
import com.ss.bytertc.ktv.data.PlayState;

/* loaded from: classes48.dex */
public class KTVPlayEventHandler extends IKTVPlayerEventHandler {
    public final IKTVPlayerEventHandler mHandler;

    public KTVPlayEventHandler(IKTVPlayerEventHandler iKTVPlayerEventHandler) {
        this.mHandler = iKTVPlayerEventHandler;
    }

    @Override // com.ss.bytertc.ktv.IKTVPlayerEventHandler
    public void onPlayProgress(String str, long j) {
        LogUtil.d("KTVPlayEventHandler", "onPlayProgress...musicId: " + str + ",progress:" + j);
        try {
            IKTVPlayerEventHandler iKTVPlayerEventHandler = this.mHandler;
            if (iKTVPlayerEventHandler != null) {
                iKTVPlayerEventHandler.onPlayProgress(str, j);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.KTVPlayEventHandler", "onPlayProgress", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("KTVPlayEventHandler", "onPlayProgress callback catch exception.\n" + e.getMessage());
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVPlayerEventHandler
    public void onPlayStateChanged(String str, PlayState playState, KTVPlayerErrorCode kTVPlayerErrorCode) {
        LogUtil.d("KTVPlayEventHandler", O.C("onPlayStateChanged...musicId: ", str, ",playState:", playState.toString()));
        try {
            IKTVPlayerEventHandler iKTVPlayerEventHandler = this.mHandler;
            if (iKTVPlayerEventHandler != null) {
                iKTVPlayerEventHandler.onPlayStateChanged(str, playState, kTVPlayerErrorCode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.KTVPlayEventHandler", "onPlayStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("KTVPlayEventHandler", O.C("onPlayStateChanged callback catch exception.\n", e.getMessage()));
        }
    }
}
