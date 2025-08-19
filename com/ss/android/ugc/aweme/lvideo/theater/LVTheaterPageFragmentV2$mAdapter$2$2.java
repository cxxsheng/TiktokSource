package com.ss.android.ugc.aweme.lvideo.theater;

import X.C09HI;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes45.dex */
public /* synthetic */ class LVTheaterPageFragmentV2$mAdapter$2$2 extends FunctionReferenceImpl implements Function0<Map<String, ? extends Object>> {
    public LVTheaterPageFragmentV2$mAdapter$2$2(Object obj) {
        super(0, obj, C09HI.class, "buildTrackMap", "buildTrackMap()Ljava/util/Map;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Map<String, ? extends Object> invoke() {
        C09HI c09hi = (C09HI) this.receiver;
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", c09hi.g), TuplesKt.to("entrance", c09hi.a), TuplesKt.to("previous_page", c09hi.h));
        String str = c09hi.b;
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            mapMutableMapOf.put("parent_group_id", str);
        }
        String str2 = c09hi.c;
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            mapMutableMapOf.put("parent_author_id", str2);
        }
        String str3 = c09hi.d;
        if (StringUtilsKt.isNonNullOrEmpty(str3)) {
            mapMutableMapOf.put("parent_video_is_following", str3);
        }
        String str4 = c09hi.e;
        if (StringUtilsKt.isNonNullOrEmpty(str4)) {
            mapMutableMapOf.put("activity_id", str4);
        }
        return mapMutableMapOf;
    }
}
