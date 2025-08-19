package com.ss.android.ugc.aweme.aicreation.lora;

import X.C0HQ8;
import X.C1898770zOy;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCreationToolThemeStyleColorEnable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AICreationRemoteImageHelper {
    public static final ConcurrentHashMap<AICreationRemoteImageInfo, String> LIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unexpected branching in enum static init block */
    public static final class AICreationRemoteImageInfo {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AICreationRemoteImageInfo[] $VALUES;
        public static final AICreationRemoteImageInfo AIGC_PORTRAIT_EMPTY;
        public static final AICreationRemoteImageInfo FUSION_TOOLS_EDITOR_HELPER_GENERATE_ANIM;
        public static final AICreationRemoteImageInfo FUSION_TOOLS_INSPIRE_PAGE_PROMPT_BUBBLE;
        public final String url;

        public static EnumEntries<AICreationRemoteImageInfo> getEntries() {
            return $ENTRIES;
        }

        public final String getUrl() {
            return this.url;
        }

        public static AICreationRemoteImageInfo[] values() {
            return (AICreationRemoteImageInfo[]) $VALUES.clone();
        }

        static {
            String str;
            if (AigcUgcFusionCreationToolThemeStyleColorEnable.LIZ()) {
                str = "https://lf3-static.bytednsdoc.com/obj/eden-cn/teeh7plwupsnuhd/ai_creation/aigc_ugc_fusion/aigc_ugc_fusion_tools_editor_helper_generate_anim_3520.webp";
            } else {
                str = "https://lf3-static.bytednsdoc.com/obj/eden-cn/lbfvhpenuvpe/creative_tools/aigc/aigc_ugc_fusion_tools_editor_helper_generate_anim.webp";
            }
            AICreationRemoteImageInfo aICreationRemoteImageInfo = new AICreationRemoteImageInfo("FUSION_TOOLS_EDITOR_HELPER_GENERATE_ANIM", 0, str);
            FUSION_TOOLS_EDITOR_HELPER_GENERATE_ANIM = aICreationRemoteImageInfo;
            AICreationRemoteImageInfo aICreationRemoteImageInfo2 = new AICreationRemoteImageInfo("FUSION_TOOLS_INSPIRE_PAGE_PROMPT_BUBBLE", 1, "https://lf3-static.bytednsdoc.com/obj/eden-cn/lbfvhpenuvpe/creative_tools/aigc/ai_ugc_fusion_inspire_page_prompt_bubble.png");
            FUSION_TOOLS_INSPIRE_PAGE_PROMPT_BUBBLE = aICreationRemoteImageInfo2;
            AICreationRemoteImageInfo aICreationRemoteImageInfo3 = new AICreationRemoteImageInfo("AIGC_PORTRAIT_EMPTY", 2, "https://lf3-static.bytednsdoc.com/obj/eden-cn/lbfvhpenuvpe/creative_tools/aigc/aigc_portrait_empty.png");
            AIGC_PORTRAIT_EMPTY = aICreationRemoteImageInfo3;
            AICreationRemoteImageInfo[] aICreationRemoteImageInfoArr = {aICreationRemoteImageInfo, aICreationRemoteImageInfo2, aICreationRemoteImageInfo3};
            $VALUES = aICreationRemoteImageInfoArr;
            $ENTRIES = EnumEntriesKt.enumEntries(aICreationRemoteImageInfoArr);
        }

        public static AICreationRemoteImageInfo valueOf(String str) {
            return (AICreationRemoteImageInfo) Enum.valueOf(AICreationRemoteImageInfo.class, str);
        }

        public AICreationRemoteImageInfo(String str, int i, String str2) {
            this.url = str2;
        }
    }

    static {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AICreationRemoteImageHelper$downloadRemoteImage$1(null), 3, null);
    }

    public static LightenImageRequestBuilder LIZ(AICreationRemoteImageInfo imageInfo) {
        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
        String str = LIZ.get(imageInfo);
        if (str == null) {
            str = "";
        }
        if (str.length() > 0 && C0HQ8.LJIILL(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C1898770zOy.LIZ(str, false));
            Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
            return lightenImageRequestBuilderLoad;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(imageInfo.getUrl());
        Intrinsics.checkNotNull(lightenImageRequestBuilderLoad2);
        return lightenImageRequestBuilderLoad2;
    }
}
