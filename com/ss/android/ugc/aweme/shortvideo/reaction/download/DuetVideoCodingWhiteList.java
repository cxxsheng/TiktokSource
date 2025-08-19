package com.ss.android.ugc.aweme.shortvideo.reaction.download;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@ABKey("duet_video_coding_white_list_1")
/* loaded from: classes.dex */
public final class DuetVideoCodingWhiteList {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DuetVideoCodingWhiteList$value$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetVideoCodingWhiteList$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            List<? extends String> listSplit$default;
            try {
                String stringValue = ABManager.getInstance().getStringValue(true, "duet_video_coding_white_list_1", 31744, "0,1,2");
                if (stringValue == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stringValue, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return listSplit$default;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rea16.do.DuetVideoCodingWhiteList$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
    });
}
