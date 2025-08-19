package com.ss.android.ugc.aweme.mob;

import X.AbstractC20793016Ib;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class BaseLVideoPayEvent<T extends BaseLVideoPayEvent<T>> extends AbstractC20793016Ib<T> {
    public final HashMap<String, String> LJIJJ;

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIJ() {
        super.LJIJ();
        ((HashMap) this.LJIILIIL).putAll(this.LJIJJ);
    }

    public final void LJJIIJZLJL() {
        LJIL("is_landscape_status", ProfileManager.VERSION);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJJIJ() {
        LJIL("module", "");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLVideoPayEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LJIJJ = new HashMap<>();
    }

    public final void LJIJJLI(String str) {
        if (str == null) {
            str = "";
        }
        LJIL("album_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJJ(String str) {
        if (str == null) {
            str = "";
        }
        LJIL("author_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJJI(String str) {
        if (str == null) {
            str = "related_video_page";
        }
        LJIL("enter_from", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJJIFFI(String str) {
        if (str == null) {
            str = "";
        }
        LJIL("episode_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJJII(String str) {
        if (str == null) {
            str = "";
        }
        LJIL("group_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJJIIJ(String introType) {
        Intrinsics.checkNotNullParameter(introType, "introType");
        LJIL("intro_type", introType);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJJIIZ(String str) {
        if (str == null) {
            str = "";
        }
        LJIL("log_pb", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJJIJIIJI(String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        LJIL("pay_price", price);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJJIJIIJIL(String str) {
        if (str == null) {
            str = "";
        }
        LJIL("previous_page", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJJIII(Integer num) {
        String string;
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        LJIL("group_source", string);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJJIIZI(boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LJIL("login_status", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }

    public final void LJIL(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            this.LJIJJ.put(key, str);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseLVideoPayEvent");
    }
}
