package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("comment_block_keywords")
/* loaded from: classes.dex */
public final class CommentBlockUrlSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommentBlockUrlSetting$schema$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.ab.CommentBlockUrlSetting$schema$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = "aweme://lynxview?surl=https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/comment_block_keywords/pages/keywords/template.js&channel=comment_block_keywords&bundle=pages/keywords/template.js&use_bdx=1&dynamic=1&title=%E5%B1%8F%E8%94%BD%E5%85%B3%E9%94%AE%E8%AF%8D";
            try {
                stringValue = SettingsManager.getInstance().getStringValue("comment_block_keywords", "aweme://lynxview?surl=https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/comment_block_keywords/pages/keywords/template.js&channel=comment_block_keywords&bundle=pages/keywords/template.js&use_bdx=1&dynamic=1&title=%E5%B1%8F%E8%94%BD%E5%85%B3%E9%94%AE%E8%AF%8D");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ab.CommentBlockUrlSetting$schema$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = CommentBlockUrlSetting.LIZ;
            }
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        }
    });
}
