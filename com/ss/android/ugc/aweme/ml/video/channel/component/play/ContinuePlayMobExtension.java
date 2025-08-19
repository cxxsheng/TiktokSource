package com.ss.android.ugc.aweme.ml.video.channel.component.play;

import X.C032S;
import X.C03B7;
import X.C1693400u3j;
import androidx.collection.RenamedLruCache;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOptConfigExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayDiskCacheExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.continueplay.OptAllSceneStrategy;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ContinuePlayMobExtension extends C032S {
    public static final RenamedLruCache<String, Long> LIZIZ = new RenamedLruCache<>(16);
    public static volatile ContinuePlayMobExtension LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time"});

    public static ContinuePlayMobExtension LJ() {
        if (LIZJ == null) {
            synchronized (ContinuePlayMobExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new ContinuePlayMobExtension();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (ContinuePlayTimeMobExp.LIZ() && this.LIZ.contains(eventName)) {
            return true;
        }
        return false;
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        PlayProgressStruct playProgressStruct;
        long jLongValue;
        long j;
        PlayProgressStruct playProgressStruct2;
        PlayProgressStruct playProgressStruct3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(aweme.getAid());
        String strRelease = StringBuilderCache.release(sb);
        int iHashCode = eventName.hashCode();
        long jLongValue2 = 0;
        if (iHashCode != -1877516040) {
            if (iHashCode != -1617968008) {
                if (iHashCode == 1637881591 && eventName.equals("continued_toast_show")) {
                    Long l = LIZIZ.get(strRelease);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("continued_toast_show start: ");
                    sb2.append(strRelease);
                    sb2.append(" -> ");
                    sb2.append(l);
                    Log.e("ContinuePlayMobExtension", StringBuilderCache.release(sb2));
                    if (l != null) {
                        jLongValue2 = l.longValue();
                    }
                    params.LIZJ(Long.valueOf(jLongValue2), "start_moment", false, "default");
                    return;
                }
                return;
            }
            if (!eventName.equals("video_play")) {
                return;
            }
            Long l2 = LIZIZ.get(strRelease);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("VIDEO_PLAY start: ");
            sb3.append(strRelease);
            sb3.append(" -> ");
            sb3.append(l2);
            Log.e("ContinuePlayMobExtension", StringBuilderCache.release(sb3));
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            params.LIZJ(Long.valueOf(jLongValue), "start_moment", false, "default");
            Aweme awemeById = AwemeService.LJIJI().getAwemeById(aweme.getAid());
            if (awemeById != null && (playProgressStruct3 = awemeById.playProgress) != null) {
                j = playProgressStruct3.playProgress;
            } else {
                j = 0;
            }
            params.LIZJ(Long.valueOf(j), "server_progress_moment", false, "default");
            if (awemeById != null && (playProgressStruct2 = awemeById.playProgress) != null) {
                jLongValue2 = playProgressStruct2.lastModifiedTime;
            }
            params.LIZJ(Long.valueOf(jLongValue2), "server_progress_modified_time", false, "default");
            params.LIZJ(Long.valueOf(System.currentTimeMillis() / 1000), "local_progress_modified_time", false, "default");
            if (!ContinuePlayConditionOpt.LIZ()) {
                return;
            }
            OptAllSceneStrategy.LIZ.getClass();
            if (!OptAllSceneStrategy.LIZ(aweme)) {
                return;
            }
            params.LIZJ(Integer.valueOf(ContinuePlayConditionOptConfigExp.LIZ().LIZJ), "relay_strategy", false, "default");
            params.LIZJ(Integer.valueOf(ContinuePlayDiskCacheExp.LIZIZ().LIZ()), "relay_local_record", false, "default");
            Object obj = ((LinkedHashMap) C1693400u3j.LIZ).get(aweme.getAid());
            if (obj == null) {
                obj = "other";
            }
            params.LIZJ(obj, "relay_from", false, "default");
            return;
        }
        if (!eventName.equals("play_time")) {
            return;
        }
        Aweme awemeById2 = AwemeService.LJIJI().getAwemeById(aweme.getAid());
        if (awemeById2 != null && (playProgressStruct = awemeById2.playProgress) != null) {
            jLongValue2 = playProgressStruct.playProgress;
        }
        params.LIZJ(Long.valueOf(jLongValue2), "end_moment", false, "default");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("PLAY_TIME end: ");
        sb4.append(strRelease);
        sb4.append(" -> ");
        sb4.append(jLongValue2);
        Log.e("ContinuePlayMobExtension", StringBuilderCache.release(sb4));
    }
}
