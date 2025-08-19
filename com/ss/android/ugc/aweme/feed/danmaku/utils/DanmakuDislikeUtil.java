package com.ss.android.ugc.aweme.feed.danmaku.utils;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes14.dex */
public final class DanmakuDislikeUtil {
    public static final DanmakuDislikeUtil LIZ = new DanmakuDislikeUtil();
    public static final Keva LIZIZ;
    public static String LIZJ;
    public static int LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DislikeResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DislikeResult[] $VALUES;
        public static final DislikeResult GO_BLOCKING_WORDS;
        public static final DislikeResult NOP;
        public static final DislikeResult REVOKE;

        public static EnumEntries<DislikeResult> getEntries() {
            return $ENTRIES;
        }

        public static DislikeResult[] values() {
            return (DislikeResult[]) $VALUES.clone();
        }

        static {
            DislikeResult dislikeResult = new DislikeResult("NOP", 0);
            NOP = dislikeResult;
            DislikeResult dislikeResult2 = new DislikeResult("REVOKE", 1);
            REVOKE = dislikeResult2;
            DislikeResult dislikeResult3 = new DislikeResult("GO_BLOCKING_WORDS", 2);
            GO_BLOCKING_WORDS = dislikeResult3;
            DislikeResult[] dislikeResultArr = {dislikeResult, dislikeResult2, dislikeResult3};
            $VALUES = dislikeResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dislikeResultArr);
        }

        public static DislikeResult valueOf(String str) {
            return (DislikeResult) Enum.valueOf(DislikeResult.class, str);
        }

        public DislikeResult(String str, int i) {
        }
    }

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_dislike", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static Object LIZ(Aweme aweme, FragmentActivity fragmentActivity, boolean z, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new DanmakuDislikeUtil$showDislikePopup$2(aweme, fragmentActivity, z, null), continuation);
    }
}
