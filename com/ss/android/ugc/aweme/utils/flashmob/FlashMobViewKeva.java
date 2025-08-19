package com.ss.android.ugc.aweme.utils.flashmob;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FlashMobViewKeva {
    public static final FlashMobViewKeva INSTANCE = new FlashMobViewKeva();
    public static final Keva LIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("flash_mob_cache_view", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public final void clearReCreateStruct(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("record_is_re_create");
        sb.append(creationId);
        keva.storeString(StringBuilderCache.release(sb), null);
    }

    public final InteractStickerStruct getReCreateStruct(String creationId) {
        boolean z;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        String string = LIZ.getString(O.C("record_is_re_create", creationId), "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (InteractStickerStruct) GsonUtil.fromJson(string, InteractStickerStruct.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fla1.fla35", "grecstr5", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void storeReCreateStruct(String creationId, InteractStickerStruct struct) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(struct, "struct");
        String json = GsonUtil.toJson(struct);
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("record_is_re_create");
        sb.append(creationId);
        keva.storeString(StringBuilderCache.release(sb), json);
    }
}
