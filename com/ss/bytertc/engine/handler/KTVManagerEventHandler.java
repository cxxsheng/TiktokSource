package com.ss.bytertc.engine.handler;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.ktv.IKTVManagerEventHandler;
import com.ss.bytertc.ktv.data.DownloadResult;
import com.ss.bytertc.ktv.data.HotMusicInfo;
import com.ss.bytertc.ktv.data.KTVErrorCode;
import com.ss.bytertc.ktv.data.MusicInfo;

/* loaded from: classes49.dex */
public class KTVManagerEventHandler extends IKTVManagerEventHandler {
    public final IKTVManagerEventHandler mHandler;

    public IKTVManagerEventHandler getKTVHandler() {
        return this.mHandler;
    }

    public KTVManagerEventHandler(IKTVManagerEventHandler iKTVManagerEventHandler) {
        this.mHandler = iKTVManagerEventHandler;
    }

    @Override // com.ss.bytertc.ktv.IKTVManagerEventHandler
    public void onClearCacheResult(KTVErrorCode kTVErrorCode) {
        LogUtil.d("KTVManagerEventHandler", "onClearCacheResult...errorCode: " + kTVErrorCode);
        try {
            IKTVManagerEventHandler iKTVManagerEventHandler = this.mHandler;
            if (iKTVManagerEventHandler != null) {
                iKTVManagerEventHandler.onClearCacheResult(kTVErrorCode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.KTVManagerEventHandler", "onClearCacheResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("KTVManagerEventHandler", "onClearCacheResult callback catch exception.\n" + e.getMessage());
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManagerEventHandler
    public void onDownloadFailed(int i, KTVErrorCode kTVErrorCode) {
        LogUtil.d("KTVManagerEventHandler", "onDownloadFailed...downloadId: " + i + ",errorCode:" + kTVErrorCode);
        try {
            IKTVManagerEventHandler iKTVManagerEventHandler = this.mHandler;
            if (iKTVManagerEventHandler != null) {
                iKTVManagerEventHandler.onDownloadFailed(i, kTVErrorCode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.KTVManagerEventHandler", "odowfai", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("KTVManagerEventHandler", "onDownloadFailed callback catch exception.\n" + e.getMessage());
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManagerEventHandler
    public void onDownloadMusicProgress(int i, int i2) {
        LogUtil.d("KTVManagerEventHandler", "onDownloadMusicProgress...downloadId: " + i + ",downloadProgress:" + i2);
        try {
            IKTVManagerEventHandler iKTVManagerEventHandler = this.mHandler;
            if (iKTVManagerEventHandler != null) {
                iKTVManagerEventHandler.onDownloadMusicProgress(i, i2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.KTVManagerEventHandler", "onDownloadMusicProgress", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("KTVManagerEventHandler", "onDownloadMusicProgress callback catch exception.\n" + e.getMessage());
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManagerEventHandler
    public void onDownloadSuccess(int i, DownloadResult downloadResult) {
        LogUtil.d("KTVManagerEventHandler", "onDownloadSuccess...downloadId: " + i + ",result:" + downloadResult);
        try {
            IKTVManagerEventHandler iKTVManagerEventHandler = this.mHandler;
            if (iKTVManagerEventHandler != null) {
                iKTVManagerEventHandler.onDownloadSuccess(i, downloadResult);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.KTVManagerEventHandler", "odowsu", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("KTVManagerEventHandler", "onDownloadSuccess callback catch exception.\n" + e.getMessage());
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManagerEventHandler
    public void onHotMusicResult(HotMusicInfo[] hotMusicInfoArr, KTVErrorCode kTVErrorCode) {
        LogUtil.d("KTVManagerEventHandler", "onHotMusicResult...errorCode: " + kTVErrorCode + ",musicsLen:" + hotMusicInfoArr.length);
        try {
            IKTVManagerEventHandler iKTVManagerEventHandler = this.mHandler;
            if (iKTVManagerEventHandler != null) {
                iKTVManagerEventHandler.onHotMusicResult(hotMusicInfoArr, kTVErrorCode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.KTVManagerEventHandler", "onHotMusicResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("KTVManagerEventHandler", "onHotMusicResult callback catch exception.\n" + e.getMessage());
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManagerEventHandler
    public void onMusicDetailResult(MusicInfo musicInfo, KTVErrorCode kTVErrorCode) {
        LogUtil.d("KTVManagerEventHandler", "onMusicDetailResult...errorCode: " + kTVErrorCode + ",music:" + musicInfo);
        try {
            IKTVManagerEventHandler iKTVManagerEventHandler = this.mHandler;
            if (iKTVManagerEventHandler != null) {
                iKTVManagerEventHandler.onMusicDetailResult(musicInfo, kTVErrorCode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.KTVManagerEventHandler", "onMusicDetailResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("KTVManagerEventHandler", "onMusicDetailResult callback catch exception.\n" + e.getMessage());
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManagerEventHandler
    public void onMusicListResult(MusicInfo[] musicInfoArr, int i, KTVErrorCode kTVErrorCode) {
        LogUtil.d("KTVManagerEventHandler", "onMusicListResult...errorCode: " + kTVErrorCode + ",totalSize:" + i + ",musicsLen:" + musicInfoArr.length);
        try {
            IKTVManagerEventHandler iKTVManagerEventHandler = this.mHandler;
            if (iKTVManagerEventHandler != null) {
                iKTVManagerEventHandler.onMusicListResult(musicInfoArr, i, kTVErrorCode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.KTVManagerEventHandler", "onMusicListResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("KTVManagerEventHandler", "onMusicListResult callback catch exception.\n" + e.getMessage());
        }
    }

    @Override // com.ss.bytertc.ktv.IKTVManagerEventHandler
    public void onSearchMusicResult(MusicInfo[] musicInfoArr, int i, KTVErrorCode kTVErrorCode) {
        LogUtil.d("KTVManagerEventHandler", "onSearchMusicResult...errorCode: " + kTVErrorCode + ",totalSize:" + i + ",musicsLen:" + musicInfoArr.length);
        try {
            IKTVManagerEventHandler iKTVManagerEventHandler = this.mHandler;
            if (iKTVManagerEventHandler != null) {
                iKTVManagerEventHandler.onSearchMusicResult(musicInfoArr, i, kTVErrorCode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.KTVManagerEventHandler", "onSearchMusicResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("KTVManagerEventHandler", "onSearchMusicResult callback catch exception.\n" + e.getMessage());
        }
    }
}
