package com.ss.android.ugc.aweme.memories.serviceimpl;

import X.C2268221DjV;
import X.C524350Kac;
import X.C535270KsE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoriesRequest;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.RemoteFlashbackEntranceInfo;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class MemoriesPrivateServiceImpl implements IMemoriesPrivateService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(314));

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService
    public final String getPastMemoryTitle() {
        return "往日回忆";
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService
    public final void recordDenyPermission() {
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C524350Kac.LIZIZ());
        sb.append("_is_permission_denied");
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService
    public final boolean needHidePromotePrivateFlashbackEntrance() {
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C524350Kac.LIZIZ());
        sb.append("_show_times");
        if (keva.getInt(StringBuilderCache.release(sb), 0) < 5) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C524350Kac.LIZIZ());
            sb2.append("_is_permission_denied");
            if (!keva.getBoolean(StringBuilderCache.release(sb2), false)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService
    public final void recordPrivateFlashEntranceShow() {
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C524350Kac.LIZIZ());
        sb.append("_show_times");
        int i = keva.getInt(StringBuilderCache.release(sb), 0) + 1;
        if (i <= 5) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C524350Kac.LIZIZ());
            sb2.append("_show_times");
            keva.storeInt(StringBuilderCache.release(sb2), i);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService
    public final RemoteFlashbackEntranceInfo getRemotePrivateFlashEntrance() throws ExecutionException, InterruptedException {
        String schema;
        String coverUrl;
        try {
            ListenableFuture<RemoteFlashbackEntranceInfo> pastMemoryEntranceInfo = ((PastMemoriesRequest) this.LIZ.getValue()).getPastMemoryEntranceInfo();
            if (pastMemoryEntranceInfo != null) {
                RemoteFlashbackEntranceInfo remoteFlashbackEntranceInfo = pastMemoryEntranceInfo.get();
                if (remoteFlashbackEntranceInfo != null && remoteFlashbackEntranceInfo.status_code == 0 && (schema = remoteFlashbackEntranceInfo.getSchema()) != null && !StringsKt__StringsKt.isBlank(schema) && (coverUrl = remoteFlashbackEntranceInfo.getCoverUrl()) != null && !StringsKt__StringsKt.isBlank(coverUrl)) {
                    String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), remoteFlashbackEntranceInfo);
                    Keva keva = C535270KsE.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C524350Kac.LIZIZ());
                    sb.append("_entrance_info");
                    keva.storeString(StringBuilderCache.release(sb), json);
                    return remoteFlashbackEntranceInfo;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ser3.mem16", "senrem1re", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService
    public final void recordLandingPrivateTab() {
        String str = C535270KsE.LIZ.format(new Date());
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C524350Kac.LIZIZ());
        sb.append("_daily_landing");
        keva.storeString(StringBuilderCache.release(sb), str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C524350Kac.LIZIZ());
        sb2.append("_landing_date_set");
        Set<String> stringSet = keva.getStringSet(StringBuilderCache.release(sb2), new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sorted(stringSet));
        mutableList.add(String.valueOf(System.currentTimeMillis()));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C524350Kac.LIZIZ());
        sb3.append("_landing_date_set");
        keva.storeStringSet(StringBuilderCache.release(sb3), CollectionsKt___CollectionsKt.toHashSet(mutableList));
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService
    public final int getEntranceClickCount(int i) {
        return C524350Kac.LIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService
    public final void recordEntranceClick(int i) {
        int iLIZ = C524350Kac.LIZ(i) + 1;
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C524350Kac.LIZIZ());
        sb2.append("_click_cnt_of_today");
        sb.append(StringBuilderCache.release(sb2));
        sb.append('_');
        sb.append(i);
        keva.storeInt(StringBuilderCache.release(sb), iLIZ);
    }
}
