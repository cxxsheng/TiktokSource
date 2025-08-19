package com.ss.android.ugc.aweme.bullet.transcode.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_web_novel_transcode_page_html")
/* loaded from: classes.dex */
public final class NovelTranscodeTemplate {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NovelTranscodeTemplate$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeTemplate$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("search_web_novel_transcode_page_html", "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"/><meta http-equiv=\"X-UA-Compatible\"content=\"IE=edge\"/><meta name=\"viewport\"content=\"width=device-width, initial-scale=1.0\"/><title>抖音</title></head><body></body></html>");
            if (stringValue == null) {
                Lazy lazy = NovelTranscodeTemplate.LIZ;
                return "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"/><meta http-equiv=\"X-UA-Compatible\"content=\"IE=edge\"/><meta name=\"viewport\"content=\"width=device-width, initial-scale=1.0\"/><title>抖音</title></head><body></body></html>";
            }
            return stringValue;
        }
    });
}
