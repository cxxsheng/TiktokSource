package com.ss.android.ugc.aweme.ad.log;

import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C1068600dnz;
import X.C1068860doP;
import X.C21629519e6;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SlidesDetailPlaytimeTrackExtension implements IExtendTrackExtension {
    public static volatile SlidesDetailPlaytimeTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"graphic_playtime", "multi_photo_slide", "enter_graphic_detail", "graphic_detail_playtime", "graphic_detail_playtime_pic", "graphic_detail_playtime_text", "graphic_detail_playtime_comment"});

    public static SlidesDetailPlaytimeTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (SlidesDetailPlaytimeTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SlidesDetailPlaytimeTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C1068600dnz c1068600dnz = (C1068600dnz) contextGetter.get(C1068600dnz.class);
        if (c1068600dnz != null) {
            C1068860doP c1068860doP = c1068600dnz.LIZ;
            if (c1068860doP != null) {
                aweme = c1068860doP.LIZIZ;
            } else {
                aweme = null;
            }
            if (C21629519e6.LJJJIL(aweme)) {
                params.LIZJ(AdAppendLogUtils.LJIIIIZZ().LJFF(aweme), "clue_is_biz_account", false, "default");
                return;
            }
        }
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        if (c03cw != null) {
            Aweme aweme2 = c03cw.LIZ;
            if (C21629519e6.LJJJIL(aweme2)) {
                params.LIZJ(AdAppendLogUtils.LJIIIIZZ().LJFF(aweme2), "clue_is_biz_account", false, "default");
            }
        }
    }
}
