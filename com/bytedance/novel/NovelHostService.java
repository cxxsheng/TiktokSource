package com.bytedance.novel;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.novelapi.NovelResourceProxy;
import com.bytedance.novel.audio.notification.session.config.INovelAudioServiceConfig;
import com.bytedance.novel.open_novel_api.service.INovelHostService;
import com.bytedance.novel.open_novel_api.service.LogLevel;
import com.bytedance.novel.setting.NovelAudioServiceSetting;
import com.bytedance.novel.setting.NovelUrlHostCommonConfig;
import com.bytedance.novel.setting.NovelUrlHostCommonSetting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class NovelHostService implements INovelHostService {
    public static volatile NovelHostService LIZ;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.nov.NovelHostService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[LogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.nov.NovelHostService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.nov.NovelHostService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            LIZ = iArr;
        }
    }

    public static NovelHostService LJ() {
        if (LIZ == null) {
            synchronized (NovelHostService.class) {
                if (LIZ == null) {
                    LIZ = new NovelHostService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHostService
    public final INovelAudioServiceConfig LIZIZ() {
        return NovelAudioServiceSetting.LIZ;
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHostService
    public final Context getAppContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHostService
    public final String LIZJ() {
        NovelUrlHostCommonSetting.LIZ.getClass();
        return ((NovelUrlHostCommonConfig) NovelUrlHostCommonSetting.LIZJ.getValue()).LIZ();
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHostService
    public final int LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return NovelResourceProxy.INSTANCE.getResourceId(name);
    }

    @Override // com.bytedance.novel.open_novel_api.service.INovelHostService
    public final void LIZLLL(LogLevel logLevel, String tag, String message) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        int i = WhenMappings.LIZ[logLevel.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ALog.i(tag, message);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ALog.d(tag, message);
            return;
        }
        ALog.e(tag, message);
    }
}
