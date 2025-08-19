package com.ss.android.ugc.aweme.bullet.transcode.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("video_transcode_template")
/* loaded from: classes.dex */
public final class VideoTranscodeTemplate {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((VideoTranscodeTemplate$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeTemplate$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "video_transcode_template", 31744, "<!doctype html><html lang=\"en\"><head><meta charset=\"UTF-8\"/><meta http-equiv=\"X-UA-Compatible\"content=\"IE=edge\"/><meta name=\"viewport\"content=\"width=device-width,initial-scale=1\"/><title>Document</title><style>html,body,h1,h2,h3,h4{margin:0;padding:0;font-weight:400}</style><script>window.__douyinVideoData={};if(location.search.includes('darkmode=1')){document.querySelector('html').classList.add('tt-darkmode-general')}</script></head><body></body></html>");
        }
    });
}
