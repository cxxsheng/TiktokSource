package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("tools_ai_creation_lora_agreement_link")
/* loaded from: classes.dex */
public final class AICreationLoraAgreementLink {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AICreationLoraAgreementLink$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.property.AICreationLoraAgreementLink$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("tools_ai_creation_lora_agreement_link", "aweme://webview?url=https%3A%2F%2Fsf3-cdn-tos.douyinstatic.com%2Fobj%2Fies-hotsoon-draft%2Fdouyin_agreement%2F56612299-feee-4eb9-b71f-cf7d4bfe360b.html&container_bg_color=%23ffffff&loading_bg_color=%23ffffff&awe_falcon=sh&loading_duration=1000&_pia_=1&appType=douyin&magic_page_no=1&status_font_mode=dark&hide_nav_bar=1");
        }
    });
}
