package com.ss.android.ugc.aweme.im.sdk.chat.model;

/* loaded from: classes29.dex */
public final class EffectInfoKt {
    public static final EffectInfo getSocialEffectInfo(BaseContent baseContent) {
        if (baseContent instanceof StoryPictureContent) {
            return ((StoryPictureContent) baseContent).effectInfo;
        }
        if (baseContent instanceof StoryVideoContent) {
            return ((StoryVideoContent) baseContent).getEffectInfo();
        }
        return null;
    }

    public static final EffectInfo convert(com.ss.android.ugc.aweme.im.camera.EffectInfo effectInfo) {
        if (effectInfo != null) {
            EffectInfo effectInfo2 = new EffectInfo(0, -1, 0, null, null);
            effectInfo2.setEffectCategory(effectInfo.getEffectCategory());
            effectInfo2.setEffectType(effectInfo.getEffectType());
            effectInfo2.setDuetRole(effectInfo.getDuetRole());
            effectInfo2.setDuetLayout(effectInfo.getDuetLayout());
            effectInfo2.setDuetType(effectInfo.getDuetType());
            return effectInfo2;
        }
        return null;
    }
}
