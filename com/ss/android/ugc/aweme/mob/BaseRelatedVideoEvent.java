package com.ss.android.ugc.aweme.mob;

import X.AbstractC20793016Ib;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class BaseRelatedVideoEvent<T extends BaseRelatedVideoEvent<T>> extends AbstractC20793016Ib<T> {
    public final HashMap<String, String> LJIJJ;
    public boolean LJIJJLI;

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIJ() {
        String string;
        super.LJIJ();
        if (this.LJIJJLI) {
            Integer num = 0;
            if (num == null || (string = num.toString()) == null) {
                string = "0";
            }
            LJIL("is_landscape_status", string);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
            this.LJIJJ.put("is_related_video_page", ProfileManager.VERSION);
        }
        ((HashMap) this.LJIILIIL).putAll(this.LJIJJ);
    }

    public final void LJIJJLI(String str) {
        if (str == null) {
            str = "";
        }
        LJIL("album_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }

    public final void LJJ(String authorId) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        LJIL("author_id", authorId);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }

    public final void LJJI(String str) {
        if (str == null) {
            str = "";
        }
        LJIL("block_title", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }

    public final void LJJIFFI(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LJIL("enter_from", enterFrom);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }

    public final void LJJII(String str) {
        if (str == null) {
            str = "";
        }
        LJIL("episode_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }

    public final void LJJIIJ(String str) {
        if (str == null) {
            str = "";
        }
        LJIL("group_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }

    public final void LJJIIZI(String logPb) {
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        LJIL("log_pb", logPb);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }

    public final void LJJIJ(String previousPage) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        LJIL("previous_page", previousPage);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRelatedVideoEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LJIJJ = new HashMap<>();
        this.LJIJJLI = true;
    }

    public final void LJJIII(Long l) {
        String string;
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        LJIL("episode_type", string);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }

    public final void LJJIIJZLJL(Integer num) {
        String string;
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        LJIL("group_source", string);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }

    public final void LJJIIZ(Integer num) {
        String string;
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        LJIL("is_medium", string);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }

    public final void LJIL(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            this.LJIJJ.put(key, str);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
    }
}
