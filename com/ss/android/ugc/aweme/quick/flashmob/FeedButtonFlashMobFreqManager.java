package com.ss.android.ugc.aweme.quick.flashmob;

import X.C1338600kpT;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FeedButtonFlashMobFreqManager {
    public final int LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 636));

    public final Keva LIZJ() {
        return (Keva) this.LIZIZ.getValue();
    }

    public static String LIZIZ() {
        String str = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(Calendar.getInstance().getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public FeedButtonFlashMobFreqManager(int i) {
        this.LIZ = i;
    }

    public final boolean LIZ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Keva kevaLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flash_mob_feed_btn_text");
        sb.append(LIZIZ());
        if (kevaLIZJ.getStringSet(StringBuilderCache.release(sb), SetsKt__SetsKt.emptySet()).contains(data)) {
            return false;
        }
        Keva kevaLIZJ2 = LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("flash_mob_feed_btn_show_time");
        sb2.append(LIZIZ());
        String[] stringArray = kevaLIZJ2.getStringArray(StringBuilderCache.release(sb2), new String[0]);
        Keva kevaLIZJ3 = LIZJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("flash_mob_feed_btn_click_time");
        sb3.append(LIZIZ());
        if (stringArray.length - kevaLIZJ3.getStringArray(StringBuilderCache.release(sb3), new String[0]).length >= ABManager.getInstance().getIntValue(true, "flash_mob_feed_bottom_button_not_click_num", 31744, 2)) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(Aweme aweme) {
        String str = "";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flash_mob_feed_btn_click_time");
        sb.append(LIZIZ());
        String strRelease = StringBuilderCache.release(sb);
        String[] stringArray = LIZJ().getStringArray(strRelease, new String[0]);
        Intrinsics.checkNotNull(stringArray);
        LIZJ().storeStringArray(strRelease, (String[]) ArraysKt___ArraysJvmKt.plus(stringArray, String.valueOf(System.currentTimeMillis())));
        int i = this.LIZ;
        if (i != 0) {
            if (i == 1) {
                str = "join_flash_mob";
            }
        } else {
            str = "join_flash_mob_sticker";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_type", str);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1338600kpT.LIZ(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("button_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobMobHelper", "com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobMobHelper", "mobButtonEntranceClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(Aweme aweme, Object data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flash_mob_feed_btn_text");
        sb.append(LIZIZ());
        String strRelease = StringBuilderCache.release(sb);
        Set<String> stringSet = LIZJ().getStringSet(strRelease, SetsKt__SetsKt.emptySet());
        stringSet.add(data);
        LIZJ().storeStringSet(strRelease, stringSet);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("flash_mob_feed_btn_show_time");
        sb2.append(LIZIZ());
        String strRelease2 = StringBuilderCache.release(sb2);
        String[] stringArray = LIZJ().getStringArray(strRelease2, new String[0]);
        Intrinsics.checkNotNull(stringArray);
        LIZJ().storeStringArray(strRelease2, (String[]) ArraysKt___ArraysJvmKt.plus(stringArray, String.valueOf(System.currentTimeMillis())));
        int i = this.LIZ;
        if (i != 0) {
            if (i != 1) {
                str = "";
            } else {
                str = "join_flash_mob";
            }
        } else {
            str = "join_flash_mob_sticker";
        }
        int length = stringArray.length + 1;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_type", str);
        eventMapBuilderNewBuilder.appendParam("show_num", length);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1338600kpT.LIZ(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("button_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobMobHelper", "com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobMobHelper", "mobButtonEntranceShow", "(Ljava/lang/String;ILcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }
}
