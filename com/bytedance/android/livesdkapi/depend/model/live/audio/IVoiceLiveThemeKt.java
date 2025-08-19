package com.bytedance.android.livesdkapi.depend.model.live.audio;

import X.C0QAD;
import X.C0QAF;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.common.utility.Lists;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class IVoiceLiveThemeKt {
    public static final boolean LIZ(IImageModel iImageModel) {
        if (iImageModel != null && !Lists.isEmpty(iImageModel.getUrls())) {
            return true;
        }
        return false;
    }

    public static final boolean isAddImage(IVoiceLiveTheme iVoiceLiveTheme) {
        Intrinsics.checkNotNullParameter(iVoiceLiveTheme, "<this>");
        if (iVoiceLiveTheme.getImageType() == -1) {
            return true;
        }
        return false;
    }

    public static final boolean isConfig(IVoiceLiveTheme iVoiceLiveTheme) {
        Intrinsics.checkNotNullParameter(iVoiceLiveTheme, "<this>");
        if (iVoiceLiveTheme.getImageType() == 2) {
            return true;
        }
        return false;
    }

    public static final boolean isLocalUgcTheme(IVoiceLiveTheme iVoiceLiveTheme) {
        Intrinsics.checkNotNullParameter(iVoiceLiveTheme, "<this>");
        if (iVoiceLiveTheme.isUgcImage() && iVoiceLiveTheme.getStaticBackground() == null && !TextUtils.isEmpty(iVoiceLiveTheme.getLocalPath())) {
            return true;
        }
        return false;
    }

    public static final boolean isUgcVideoTheme(IVoiceLiveTheme iVoiceLiveTheme) {
        IAnimatedBgInfo animatedBgInfo;
        IImageModel animatedBg;
        Intrinsics.checkNotNullParameter(iVoiceLiveTheme, "<this>");
        if (iVoiceLiveTheme.getImageType() == 1 && iVoiceLiveTheme.getAnimatedBgInfo() != null) {
            IAnimatedBgInfo animatedBgInfo2 = iVoiceLiveTheme.getAnimatedBgInfo();
            String fileFormat = null;
            if (animatedBgInfo2 != null && animatedBgInfo2.getAnimatedBg() != null && (animatedBgInfo = iVoiceLiveTheme.getAnimatedBgInfo()) != null && (animatedBg = animatedBgInfo.getAnimatedBg()) != null && animatedBg.getUri() != null) {
                IAnimatedBgInfo animatedBgInfo3 = iVoiceLiveTheme.getAnimatedBgInfo();
                if (animatedBgInfo3 != null) {
                    fileFormat = animatedBgInfo3.getFileFormat();
                }
                if (Intrinsics.areEqual("mp4", fileFormat)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean isValid(IVoiceLiveTheme iVoiceLiveTheme) {
        IAnimatedBgInfo animatedBgInfo;
        IImageModel animatedBg;
        List<String> urls;
        List<String> urls2;
        if (iVoiceLiveTheme != null) {
            List<String> urls3 = null;
            if (iVoiceLiveTheme.getStaticBackground() != null) {
                IImageModel staticBackground = iVoiceLiveTheme.getStaticBackground();
                if (staticBackground != null) {
                    urls2 = staticBackground.getUrls();
                } else {
                    urls2 = null;
                }
                if (!Lists.isEmpty(urls2)) {
                    return true;
                }
            }
            if (iVoiceLiveTheme.getSingleStaticBackground() != null) {
                IImageModel singleStaticBackground = iVoiceLiveTheme.getSingleStaticBackground();
                if (singleStaticBackground != null) {
                    urls = singleStaticBackground.getUrls();
                } else {
                    urls = null;
                }
                if (!Lists.isEmpty(urls)) {
                    return true;
                }
            }
            if (iVoiceLiveTheme.getAnimatedBgInfo() != null && (animatedBgInfo = iVoiceLiveTheme.getAnimatedBgInfo()) != null && animatedBgInfo.getAnimatedBg() != null) {
                IAnimatedBgInfo animatedBgInfo2 = iVoiceLiveTheme.getAnimatedBgInfo();
                if (animatedBgInfo2 != null && (animatedBg = animatedBgInfo2.getAnimatedBg()) != null) {
                    urls3 = animatedBg.getUrls();
                }
                if (!Lists.isEmpty(urls3)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean isVoiceAnimInvalid(IVoiceLiveTheme iVoiceLiveTheme) {
        IAudioSpeakingImageList speakImageList;
        Intrinsics.checkNotNullParameter(iVoiceLiveTheme, "<this>");
        if (iVoiceLiveTheme.getSpeakImageList() != null && (speakImageList = iVoiceLiveTheme.getSpeakImageList()) != null && speakImageList.getMaleImage() != null && C0QAF.LIZ(speakImageList.getMaleImage()) && speakImageList.getFemaleImage() != null && C0QAF.LIZ(speakImageList.getFemaleImage()) && speakImageList.getUnknownImage() != null && C0QAF.LIZ(speakImageList.getUnknownImage())) {
            return true;
        }
        if (iVoiceLiveTheme.getSpeakImageListV2() != null && C0QAD.LIZJ(iVoiceLiveTheme.getSpeakImageListV2())) {
            return true;
        }
        return false;
    }

    public static final boolean isImageModelValid(IVoiceLiveTheme iVoiceLiveTheme, IImageModel iImageModel) {
        if (iImageModel != null && !Lists.isEmpty(iImageModel.getUrls())) {
            return true;
        }
        return false;
    }

    public static final boolean isSourceEqual(IVoiceLiveTheme iVoiceLiveTheme, IVoiceLiveTheme theme) {
        IAnimatedBgInfo animatedBgInfo;
        IAnimatedBgInfo animatedBgInfo2;
        IImageModel animatedBg;
        IAnimatedBgInfo animatedBgInfo3;
        IImageModel animatedBg2;
        String uri;
        IImageModel animatedBg3;
        IImageModel animatedBg4;
        Intrinsics.checkNotNullParameter(iVoiceLiveTheme, "<this>");
        Intrinsics.checkNotNullParameter(theme, "theme");
        if (isLocalUgcTheme(iVoiceLiveTheme) && Intrinsics.areEqual(iVoiceLiveTheme.getLocalPath(), theme.getLocalPath())) {
            return true;
        }
        if (iVoiceLiveTheme.getImageUri() != null && Intrinsics.areEqual(iVoiceLiveTheme.getImageUri(), theme.getImageUri()) && iVoiceLiveTheme.getBgStatus() == theme.getBgStatus()) {
            return true;
        }
        if (iVoiceLiveTheme.getAnimatedBgInfo() != null && theme.getAnimatedBgInfo() != null) {
            IAnimatedBgInfo animatedBgInfo4 = iVoiceLiveTheme.getAnimatedBgInfo();
            String uri2 = null;
            if (animatedBgInfo4 != null && animatedBgInfo4.getAnimatedBg() != null && (animatedBgInfo = theme.getAnimatedBgInfo()) != null && animatedBgInfo.getAnimatedBg() != null && (animatedBgInfo2 = iVoiceLiveTheme.getAnimatedBgInfo()) != null && (animatedBg = animatedBgInfo2.getAnimatedBg()) != null && animatedBg.getUri() != null && (animatedBgInfo3 = theme.getAnimatedBgInfo()) != null && (animatedBg2 = animatedBgInfo3.getAnimatedBg()) != null && animatedBg2.getUri() != null) {
                IAnimatedBgInfo animatedBgInfo5 = iVoiceLiveTheme.getAnimatedBgInfo();
                if (animatedBgInfo5 != null && (animatedBg4 = animatedBgInfo5.getAnimatedBg()) != null) {
                    uri = animatedBg4.getUri();
                } else {
                    uri = null;
                }
                IAnimatedBgInfo animatedBgInfo6 = theme.getAnimatedBgInfo();
                if (animatedBgInfo6 != null && (animatedBg3 = animatedBgInfo6.getAnimatedBg()) != null) {
                    uri2 = animatedBg3.getUri();
                }
                if (Intrinsics.areEqual(uri, uri2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.live.api.IImageModel getVolumeAnim(com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme r6, int r7, int r8, int r9, int r10, boolean r11) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.android.live.api.IImageModel r0 = r6.getEffectAvatarTalk()
            r5 = 1
            r3 = 2
            r4 = 0
            if (r10 == r5) goto L94
            if (r10 == r3) goto L6c
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r1 = r6.getSpeakImageList()
            if (r1 != 0) goto L17
            return r0
        L17:
            if (r7 == r5) goto L63
            if (r7 == r3) goto L59
            r1 = 3
            if (r7 != r1) goto L36
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r2 = r6.getSpeakImageList()
            if (r9 != r5) goto L37
            if (r2 == 0) goto Ld6
            com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage r0 = r2.getMaleImage()
        L2a:
            if (r0 == 0) goto Ld6
            if (r8 == r5) goto L54
            if (r8 == r3) goto L4f
            if (r8 != r1) goto Ld6
            com.bytedance.android.live.api.IImageModel r0 = r0.getHigh()
        L36:
            return r0
        L37:
            if (r9 != r3) goto L40
            if (r2 == 0) goto Ld6
            com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage r0 = r2.getFemaleImage()
            goto L2a
        L40:
            if (r2 == 0) goto Ld6
            com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage r0 = r2.getUnknownImage()
            if (r0 == 0) goto Ld6
            if (r2 == 0) goto Ld6
            com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage r0 = r2.getUnknownImage()
            goto L2a
        L4f:
            com.bytedance.android.live.api.IImageModel r0 = r0.getMedium()
            return r0
        L54:
            com.bytedance.android.live.api.IImageModel r0 = r0.getLow()
            return r0
        L59:
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r1 = r6.getSpeakImageList()
            r0 = 0
            com.bytedance.android.live.api.IImageModel r0 = X.C0QAD.LIZ(r1, r9, r0)
            return r0
        L63:
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r0 = r6.getSpeakImageList()
            com.bytedance.android.live.api.IImageModel r0 = X.C0QAD.LIZIZ(r0, r8)
            return r0
        L6c:
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r1 = r6.getSpeakImageListV2()
            if (r1 == 0) goto L85
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r1 = r6.getSpeakImageListV2()
            boolean r1 = X.C0QAD.LIZJ(r1)
            if (r1 == 0) goto L85
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r0 = r6.getSpeakImageListV2()
            com.bytedance.android.live.api.IImageModel r0 = X.C0QAD.LIZ(r0, r9, r11)
            return r0
        L85:
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r1 = r6.getSpeakImageList()
            if (r1 == 0) goto L93
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r0 = r6.getSpeakImageList()
            com.bytedance.android.live.api.IImageModel r0 = X.C0QAD.LIZ(r0, r9, r11)
        L93:
            return r0
        L94:
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r1 = r6.getSpeakImageListV2()
            if (r1 == 0) goto Ld7
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r1 = r6.getSpeakImageListV2()
            if (r1 == 0) goto Ld7
            com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage r1 = r1.getUnknownImage()
            if (r1 == 0) goto Ld7
            if (r11 == 0) goto Lc5
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r0 = r6.getSpeakImageListV2()
            if (r0 == 0) goto Lc5
            com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage r0 = r0.getAudioStageSpeakingImage()
            if (r0 == 0) goto Lc5
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r0 = r6.getSpeakImageListV2()
            if (r0 == 0) goto Ld6
            com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage r0 = r0.getAudioStageSpeakingImage()
            if (r0 == 0) goto Ld6
            com.bytedance.android.live.api.IImageModel r0 = r0.getMedium()
            return r0
        Lc5:
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r0 = r6.getSpeakImageListV2()
            if (r0 == 0) goto Ld6
            com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage r0 = r0.getUnknownImage()
            if (r0 == 0) goto Ld6
            com.bytedance.android.live.api.IImageModel r0 = r0.getMedium()
            return r0
        Ld6:
            return r4
        Ld7:
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r1 = r6.getSpeakImageList()
            if (r1 == 0) goto Le5
            com.bytedance.android.livesdkapi.depend.model.live.audio.IAudioSpeakingImageList r0 = r6.getSpeakImageList()
            com.bytedance.android.live.api.IImageModel r0 = X.C0QAD.LIZIZ(r0, r3)
        Le5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveThemeKt.getVolumeAnim(com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme, int, int, int, int, boolean):com.bytedance.android.live.api.IImageModel");
    }
}
