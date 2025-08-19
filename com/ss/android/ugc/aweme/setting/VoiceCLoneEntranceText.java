package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("voice_clone_entrance_text")
/* loaded from: classes.dex */
public final class VoiceCLoneEntranceText {

    @Group(isDefault = true)
    public static final String DEFAULT = "创建音色";
    public static final VoiceCLoneEntranceText INSTANCE = new VoiceCLoneEntranceText();
    public static final Lazy text$delegate = LazyKt__LazyJVMKt.lazy((VoiceCLoneEntranceText$text$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.VoiceCLoneEntranceText$text$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "voice_clone_entrance_text", 31744, VoiceCLoneEntranceText.DEFAULT);
            if (stringValue == null) {
                return VoiceCLoneEntranceText.DEFAULT;
            }
            return stringValue;
        }
    });

    @JvmStatic
    public static /* synthetic */ void getText$annotations() {
    }

    public static final String getText() {
        return (String) text$delegate.getValue();
    }
}
