package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.videofrompreference.tag.persistence;

import X.C1322520kPX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PreferenceTagShowPersistence {
    public static final Keva LIZJ = Keva.getRepo("preference_tag_display_state");
    public final String LIZ;
    public final Lazy LIZIZ;

    public static String LIZ() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('-');
        sb.append(i2);
        sb.append('-');
        sb.append(i3);
        return StringBuilderCache.release(sb);
    }

    public final C1322520kPX LIZIZ() {
        String strLIZ = LIZ();
        C1322520kPX c1322520kPX = (C1322520kPX) ((ConcurrentHashMap) this.LIZIZ.getValue()).get(strLIZ);
        if (c1322520kPX == null) {
            Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.set(11, 0);
            calendar.set(14, 0);
            C1322520kPX c1322520kPX2 = new C1322520kPX(0, 0, calendar.getTimeInMillis());
            ((ConcurrentHashMap) this.LIZIZ.getValue()).put(strLIZ, c1322520kPX2);
            return c1322520kPX2;
        }
        return c1322520kPX;
    }

    public PreferenceTagShowPersistence(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_preference_tag_display_cache_");
        sb.append(tag);
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 238));
    }

    public final void LIZJ(ConcurrentHashMap<String, C1322520kPX> concurrentHashMap) {
        Keva sTagShowRepo = LIZJ;
        Intrinsics.checkNotNullExpressionValue(sTagShowRepo, "sTagShowRepo");
        String str = this.LIZ;
        if (concurrentHashMap == null) {
            sTagShowRepo.erase(str);
            return;
        }
        try {
            sTagShowRepo.storeString(str, GsonUtil.toJson(concurrentHashMap));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.vid209.tag.per2.pre147", "satagshis", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("KevaStoreGsonObjectError", "can not read or parse data to " + ConcurrentHashMap.class.getSimpleName() + ", content=" + concurrentHashMap, e);
        }
    }
}
