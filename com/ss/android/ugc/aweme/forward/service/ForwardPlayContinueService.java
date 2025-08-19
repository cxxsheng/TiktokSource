package com.ss.android.ugc.aweme.forward.service;

import bolts.Task;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.continueplay.IContinuePlayService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes12.dex */
public final class ForwardPlayContinueService implements IForwardPlayContinueService, IContinuePlayService {
    public static final Map<String, Long> LIZIZ = new LinkedHashMap();
    public static final ForwardPlayContinueService LIZJ = new ForwardPlayContinueService();
    public static volatile ForwardPlayContinueService LIZLLL;
    public final Set<String> LIZ = new LinkedHashSet();

    public static ForwardPlayContinueService LIZJ() {
        if (LIZLLL == null) {
            synchronized (ForwardPlayContinueService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ForwardPlayContinueService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final void LIZ(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardPlayContinueService
    public final void removeRecord(String str) {
        if (str == null) {
            return;
        }
        LIZIZ.remove(str);
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardPlayContinueService
    public final void tryPreloadIfNotCached(final String str) {
        if (str != null && str.length() != 0 && AwemeService.LJIJI().getAwemeById(str) == null) {
            Task.callInBackground(new Callable() { // from class: X.025J
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return AwemeService.LJIJI().LLIIIZ(DetailFeedManager.LIZLLL(str, "forward_continue_play"));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardPlayContinueService
    public final void removePlayRecord(Aweme aweme) {
        String str;
        if (aweme == null) {
            return;
        }
        removeRecord(aweme.getAid());
        List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
        if (interactStickerStructs != null) {
            for (InteractStickerStruct interactStickerStruct : interactStickerStructs) {
                VideoShareInfoStruct videoShareInfoStruct = interactStickerStruct.videoShareInfo;
                String str2 = null;
                if (videoShareInfoStruct != null) {
                    str = videoShareInfoStruct.awemeId;
                } else {
                    str = null;
                }
                removeRecord(str);
                VideoShareInfoStruct videoShareInfoStruct2 = interactStickerStruct.postShareInfo;
                if (videoShareInfoStruct2 != null) {
                    str2 = videoShareInfoStruct2.shareFromKey;
                }
                removeRecord(str2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardPlayContinueService
    public final void trySaveRecord(String str, long j) {
        if (str != null && j >= 0) {
            LIZIZ.put(str, Long.valueOf(j));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    @Override // com.ss.android.ugc.aweme.forward.service.IForwardPlayContinueService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isContinuePlayEnable(com.ss.android.ugc.aweme.feed.model.Aweme r4, com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r3 = this;
            r2 = 1
            if (r4 == 0) goto L1e
            java.lang.String r1 = r4.getAid()
            if (r1 == 0) goto L18
            int r0 = r1.length()
            if (r0 <= 0) goto L18
            java.util.Set<java.lang.String> r0 = r3.LIZ
            boolean r0 = r0.contains(r1)
            if (r0 != r2) goto L18
            return r2
        L18:
            int r1 = r4.videoShareEditStatus
            r0 = 2
            if (r1 != r0) goto L1e
            goto L4b
        L1e:
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "same_duration_work_sync_progress"
            boolean r0 = r1.getBooleanValue(r0, r2)
            if (r0 == 0) goto L5f
            if (r4 == 0) goto L5d
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L5d
            int r1 = r0.getDuration()
        L36:
            if (r5 == 0) goto L5b
            com.ss.android.ugc.aweme.feed.model.Video r0 = r5.getVideo()
            if (r0 == 0) goto L5b
            int r0 = r0.getDuration()
        L42:
            int r1 = r1 - r0
            int r1 = java.lang.Math.abs(r1)
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r1 > r0) goto L5f
        L4b:
            java.util.Set<java.lang.String> r1 = r3.LIZ
            if (r4 == 0) goto L55
            java.lang.String r0 = r4.getAid()
            if (r0 != 0) goto L57
        L55:
            java.lang.String r0 = ""
        L57:
            r1.add(r0)
            return r2
        L5b:
            r0 = 0
            goto L42
        L5d:
            r1 = 0
            goto L36
        L5f:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.forward.service.ForwardPlayContinueService.isContinuePlayEnable(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final long LIZIZ(Aweme aweme, String str, String str2) {
        String aid;
        Long l;
        if (aweme != null && (aid = aweme.getAid()) != null && (l = (Long) ((LinkedHashMap) LIZIZ).get(aid)) != null) {
            return l.longValue();
        }
        return -1L;
    }
}
