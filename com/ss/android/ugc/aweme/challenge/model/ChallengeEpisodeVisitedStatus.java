package com.ss.android.ugc.aweme.challenge.model;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ChallengeEpisodeVisitedStatus {
    public final Keva keva;

    public ChallengeEpisodeVisitedStatus() {
        Keva repo = Keva.getRepo("challenge_episode");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.keva = repo;
    }

    public final String LIZ(Integer num, String str) {
        boolean z;
        int iIntValue = 1;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        Keva keva = this.keva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        if (num != null) {
            iIntValue = num.intValue();
        }
        sb.append(iIntValue);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void LIZIZ(Integer num, String id, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        int iIntValue = 1;
        if (id.length() > 0 && str != null && str.length() != 0) {
            Keva keva = this.keva;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(id);
            if (num != null) {
                iIntValue = num.intValue();
            }
            sb.append(iIntValue);
            keva.storeString(StringBuilderCache.release(sb), str);
        }
    }
}
