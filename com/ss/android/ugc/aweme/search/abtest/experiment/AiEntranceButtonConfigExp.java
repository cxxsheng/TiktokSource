package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("ai_entrance_button_config")
/* loaded from: classes20.dex */
public final class AiEntranceButtonConfigExp {

    @Group(isDefault = true, value = "对照组")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(466));
    public static final boolean LIZJ;

    public static final class Config implements Serializable {

        @SerializedName("ai_entrance_button_gradient_dark")
        public final List<String> gradientDarkList;

        @SerializedName("ai_entrance_button_gradient")
        public final List<String> gradientList;

        @SerializedName("new_interaction_enable")
        public final boolean newInteractionEnable;

        @SerializedName("mid_keyboard_entrance_state")
        public final String midKeyboardEntranceState = "";

        @SerializedName("mid_bottom_entrance_state")
        public final String midBottomEntranceState = "";

        @SerializedName("sug_keyboard_entrance_state")
        public final String sugKeyboardEntranceState = "";

        @SerializedName("sug_bottom_entrance_state")
        public final String sugBottomEntranceState = "";

        @SerializedName("ai_entrance_text_enable")
        public final boolean textEnable = true;

        @SerializedName("ai_entrance_button_text")
        public final String title = "";

        @SerializedName("ai_entrance_button_icon")
        public final String iconUrl = "";

        @SerializedName("ai_entrance_button_icon_dark")
        public final String iconDarkUrl = "";

        @SerializedName("ai_entrance_button_alpha")
        public final float aiEntranceButtonAlpha = 1.0f;

        public final float getAiEntranceButtonAlpha() {
            return this.aiEntranceButtonAlpha;
        }

        public final List<String> getGradientDarkList() {
            return this.gradientDarkList;
        }

        public final List<String> getGradientList() {
            return this.gradientList;
        }

        public final String getIconDarkUrl() {
            return this.iconDarkUrl;
        }

        public final String getIconUrl() {
            return this.iconUrl;
        }

        public final String getMidBottomEntranceState() {
            return this.midBottomEntranceState;
        }

        public final String getMidKeyboardEntranceState() {
            return this.midKeyboardEntranceState;
        }

        public final boolean getNewInteractionEnable() {
            return this.newInteractionEnable;
        }

        public final String getSugBottomEntranceState() {
            return this.sugBottomEntranceState;
        }

        public final String getSugKeyboardEntranceState() {
            return this.sugKeyboardEntranceState;
        }

        public final boolean getTextEnable() {
            return this.textEnable;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    static {
        /*
            com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp r0 = new com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp
            com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp$Config r0 = new com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp$Config
            r0.<init>()
            com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp.LIZ = r0
            r0 = 466(0x1d2, float:6.53E-43)
            kotlin.jvm.internal.AFLambdaS324S0000000_26 r0 = kotlin.jvm.internal.AFLambdaS324S0000000_26.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS324S0000000_26 r0 = (kotlin.jvm.internal.AFLambdaS324S0000000_26) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp.LIZIZ = r0
            com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp$Config r0 = LIZ()
            if (r0 == 0) goto L27
            boolean r1 = r0.getNewInteractionEnable()
            r0 = 1
            if (r1 != r0) goto L27
        L24:
            com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp.LIZJ = r0
            return
        L27:
            r0 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp.<clinit>():void");
    }
}
