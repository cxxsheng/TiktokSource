package com.bytedance.minigame.merge.app.miniapp.core;

import X.C482810Ipo;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameInitMgr {
    public static final MiniGameInitMgr INSTANCE = new MiniGameInitMgr();

    public final long getInitEndTimeStamp() {
        return MiniAppIniter.INSTANCE.getInitEndTime();
    }

    public final String getInitFrom() {
        return MiniAppIniter.INSTANCE.getInitFrom();
    }

    public final long getInitStartTimestamp() {
        return MiniAppIniter.INSTANCE.getInitStartTime();
    }

    public final boolean sdkInitFromOutCallInitMiniGame() {
        if (C482810Ipo.LJI()) {
            BdpLogger.i("MiniGameInitMgr", "sdkInitFromOutCallInitMiniGame error cause ad mismatch");
            return false;
        }
        MiniAppIniter miniAppIniter = MiniAppIniter.INSTANCE;
        if (miniAppIniter.isInited()) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sdkInitFromOutCallInitMiniGame from: ");
        sb.append("minigame_init");
        BdpLogger.i("MiniGameInitMgr", StringBuilderCache.release(sb));
        PreloadEntryType.OuterInit outerInit = new PreloadEntryType.OuterInit("minigame_init");
        return miniAppIniter.init(new MiniAppInitParam(outerInit, BdpPreloadTimelineUtil.createPreloadId(outerInit), -1L, 0, -1));
    }

    public final void sdkInitFromOuter(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C482810Ipo.LJI()) {
            BdpLogger.i("MiniGameInitMgr", "sdkInitFromOuter error cause ad mismatch");
            return;
        }
        MiniAppIniter miniAppIniter = MiniAppIniter.INSTANCE;
        if (!miniAppIniter.isInited()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sdkInitFromOuter from: ");
            sb.append(from);
            BdpLogger.i("MiniGameInitMgr", StringBuilderCache.release(sb));
            if (TextUtils.isEmpty(from)) {
                from = "unknown";
            }
            PreloadEntryType.OuterInit outerInit = new PreloadEntryType.OuterInit(from);
            miniAppIniter.init(new MiniAppInitParam(outerInit, BdpPreloadTimelineUtil.createPreloadId(outerInit), -1L, 0, -1));
        }
    }

    public final boolean sdkInitFromPreload(PreloadEntryType from, BdpStartUpParam bdpStartUpParam, SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C482810Ipo.LJI()) {
            BdpLogger.i("MiniGameInitMgr", "sdkInitFromPreload error cause ad mismatch");
            return false;
        }
        MiniAppIniter miniAppIniter = MiniAppIniter.INSTANCE;
        if (miniAppIniter.isInited()) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sdkinitFromPreload from: ");
        sb.append(from.name);
        BdpLogger.i("MiniGameInitMgr", StringBuilderCache.release(sb));
        MiniAppInitParam miniAppInitParam = new MiniAppInitParam(from, BdpPreloadTimelineUtil.createPreloadId(from), -1L, 0, -1);
        miniAppInitParam.mSchemaInfo = schemaInfo;
        miniAppInitParam.mStartUpParam = bdpStartUpParam;
        return miniAppIniter.init(miniAppInitParam);
    }

    public final void sdkInitFromService(Intent intent, PreloadEntryType preloadEntryType, int i) {
        PreloadEntryType preloadEntryTypeFrom;
        PreloadEntryType defaultEntryType = preloadEntryType;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(defaultEntryType, "defaultEntryType");
        if (C482810Ipo.LJI()) {
            BdpLogger.i("MiniGameInitMgr", "sdkInitFromService error cause ad mismatch");
            return;
        }
        String stringExtra = intent.getStringExtra(StartProcessKey.EntryType.key);
        if (stringExtra != null && (preloadEntryTypeFrom = PreloadEntryType.Companion.from(stringExtra)) != null) {
            defaultEntryType = preloadEntryTypeFrom;
        }
        String stringExtra2 = intent.getStringExtra(StartProcessKey.PreloadId.key);
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        long longExtra = intent.getLongExtra(StartProcessKey.StartTime.key, 0L);
        int intExtra = intent.getIntExtra(StartProcessKey.TriggerProcessId.key, 0);
        MiniAppIniter miniAppIniter = MiniAppIniter.INSTANCE;
        if (!miniAppIniter.isInited()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sdkInitFromService from: ");
            sb.append(defaultEntryType.name);
            BdpLogger.i("MiniGameInitMgr", StringBuilderCache.release(sb));
            miniAppIniter.init(new MiniAppInitParam(defaultEntryType, stringExtra2, longExtra, intExtra, i));
        }
    }

    public final boolean sdkInitFromActivity(PreloadEntryType from, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C482810Ipo.LJI()) {
            BdpLogger.i("MiniGameInitMgr", "sdkInitFromActivity error cause ad mismatch");
            return false;
        }
        MiniAppIniter miniAppIniter = MiniAppIniter.INSTANCE;
        if (miniAppIniter.isInited()) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sdkInitFromActivity from: ");
        sb.append(from.name);
        BdpLogger.i("MiniGameInitMgr", StringBuilderCache.release(sb));
        return miniAppIniter.init(new MiniAppInitParam(from, "", j, i, i2));
    }
}
