package com.bytedance.minigame.merge.app.minigame.business.social.share.record;

import X.C484670Iso;
import X.InterfaceC1793130wea;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordImpl;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.RecordStateCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StartCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StopCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.GameRecordVideoService;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.IOException;

/* loaded from: classes30.dex */
public class GameRecordManager extends ContextService<C484670Iso> implements InterfaceC1793130wea {
    public IMglGameEngineAbility mGameEngine;
    public GameRecordImpl mGameRecordImpl;
    public boolean mNeedAutoResumeRecordWhenEnterForeground;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public long getRecordDuration() {
        GameRecordImpl gameRecordImpl = this.mGameRecordImpl;
        if (gameRecordImpl != null) {
            return gameRecordImpl.getRecordDuration();
        }
        return 0L;
    }

    public void onEnterBackground() {
        AppBrandLogger.i("GameRecordManager", "[onEnterBackground]:");
        GameRecordImpl gameRecordImpl = this.mGameRecordImpl;
        if (gameRecordImpl != null && gameRecordImpl.isRecording()) {
            this.mNeedAutoResumeRecordWhenEnterForeground = true;
            this.mGameRecordImpl.pauseRecord();
        }
    }

    public void onEnterForeground() {
        AppBrandLogger.i("GameRecordManager", "[onEnterForeground]:");
        GameRecordImpl gameRecordImpl = this.mGameRecordImpl;
        if (gameRecordImpl != null && this.mNeedAutoResumeRecordWhenEnterForeground) {
            this.mNeedAutoResumeRecordWhenEnterForeground = false;
            gameRecordImpl.resumeRecord();
        }
    }

    public GameRecordManager(C484670Iso c484670Iso) {
        super(c484670Iso);
    }

    public void setGameEngine(IMglGameEngineAbility iMglGameEngineAbility) {
        this.mGameEngine = iMglGameEngineAbility;
    }

    @Override // X.InterfaceC1793130wea
    public void deleteVideo(String str) {
        File file = new File(str);
        if (file.exists()) {
            IOUtils.delete(file);
        }
    }

    public synchronized void stopRecord(GameRecordImpl.IRecord iRecord) {
        GameRecordImpl gameRecordImpl = this.mGameRecordImpl;
        if (gameRecordImpl != null && gameRecordImpl.isRecordStarted()) {
            this.mGameRecordImpl.stop(iRecord);
        } else {
            if (iRecord != null) {
                iRecord.stopResult(StopCallback.CallbackType.NOT_START_RECORD, null);
            }
        }
    }

    public void toggleRecordState(boolean z) {
        AppBrandLogger.i("GameRecordManager", "[toggleRecordState]:", Boolean.valueOf(z));
        GameRecordImpl gameRecordImpl = this.mGameRecordImpl;
        if (gameRecordImpl != null) {
            if (z) {
                gameRecordImpl.pauseRecord();
            } else {
                gameRecordImpl.resumeRecord();
            }
        }
    }

    public synchronized void startRecord(GameRecordImpl.IRecord iRecord, long j, int i, MarkArgEntity markArgEntity, String str, RecordStateCallback recordStateCallback) {
        if (this.mGameRecordImpl == null) {
            this.mGameRecordImpl = new GameRecordImpl(getAppContext(), this.mGameEngine, recordStateCallback);
        }
        if (!this.mGameRecordImpl.isRecordStop()) {
            if (iRecord != null) {
                iRecord.startResult(StartCallback.CallbackType.HAS_START_RECORD, null);
            }
            return;
        }
        if (((SwitchManager) getAppContext().getService(SwitchManager.class)).isInAutoRecordWhiteList() && str != null && !str.isEmpty()) {
            String strRelease = "";
            try {
                File currentContextTempDir = ((PathService) getAppContext().getService(PathService.class)).getCurrentContextTempDir();
                if (currentContextTempDir != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(currentContextTempDir.getCanonicalPath());
                    sb.append(File.separator);
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.gam111", "strec", "java/io/IOException", ProfileManager.VERSION);
                AppBrandLogger.e("GameRecordManager", e);
            }
            this.mGameRecordImpl.setVideoFilePath(strRelease);
        } else {
            this.mGameRecordImpl.setVideoFilePath(((GameRecordVideoService) getAppContext().getService(GameRecordVideoService.class)).getVideoFilePath());
        }
        this.mGameRecordImpl.start(iRecord, j, i, markArgEntity);
    }
}
