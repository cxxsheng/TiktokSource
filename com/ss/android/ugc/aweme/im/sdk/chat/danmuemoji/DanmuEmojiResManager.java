package com.ss.android.ugc.aweme.im.sdk.chat.danmuemoji;

import X.C1730050v0q;
import X.C1737470vCo;
import X.C1737480vCp;
import X.C20433714qi;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadDepend;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.emoji.bean.AnimateBackground;
import com.ss.android.ugc.aweme.emoji.bean.BackgroundImage;
import com.ss.android.ugc.aweme.emoji.bean.CommerceSetting;
import com.ss.android.ugc.aweme.emoji.bean.DanmuEmoji;
import com.ss.android.ugc.aweme.emoji.bean.ImageStruct;
import com.ss.android.ugc.aweme.emoji.bean.StretchImage;
import com.ss.android.ugc.aweme.im.service.experiment.FeedLiveSpringSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class DanmuEmojiResManager {
    public static final DanmuEmojiResManager LIZ = new DanmuEmojiResManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(610));

    public static long LIZJ() {
        long jLongValue;
        FeedLiveSpringSetting.INSTANCE.getClass();
        if ((((Number) FeedLiveSpringSetting.LIZ.getValue()).intValue() & 4) > 0) {
            return PlatformAbility.LIZIZ.getSpecAct().getServerTime();
        }
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        return (System.currentTimeMillis() + jLongValue) / 1000;
    }

    public static String LIZ(String str) {
        Object objCreateFailure;
        if (str == null) {
            return str;
        }
        Object obj = null;
        try {
            String encodedPath = Uri.parse(str).getEncodedPath();
            if (encodedPath != null) {
                objCreateFailure = StringsKt__StringsJVMKt.replace$default(encodedPath, '/', '_', false, 4, (Object) null);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.dan2.dan13", "fina", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            IMLog2.LJFF(IMModuleTag.MANGO_DANMU, thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static String LIZIZ(String str) {
        String strLIZ;
        if (str != null && (strLIZ = LIZ(str)) != null && strLIZ.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) LIZIZ.getValue());
            sb.append('/');
            sb.append(strLIZ);
            String strRelease = StringBuilderCache.release(sb);
            if (new File(strRelease).exists()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("file://");
                sb2.append(strRelease);
                return StringBuilderCache.release(sb2);
            }
            return str;
        }
        return str;
    }

    public static void LJ(DanmuEmoji danmuEmoji) {
        String url;
        String url2;
        String url3;
        String commerceMiddleUrl;
        String commerceTailUrl;
        String url4;
        StretchImage middle;
        if (danmuEmoji == null) {
            IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "tryLoadResources, danmakuEmoji is null", null);
            return;
        }
        LIZLLL(Long.valueOf(danmuEmoji.getEndTime()), danmuEmoji.getFavoriteIcon());
        List<BackgroundImage> backgroundImageList = danmuEmoji.getBackgroundImageList();
        int i = 0;
        if (backgroundImageList != null) {
            int i2 = 0;
            for (Object obj : backgroundImageList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                BackgroundImage backgroundImage = (BackgroundImage) obj;
                DanmuEmojiResManager danmuEmojiResManager = LIZ;
                ImageStruct previewImage = backgroundImage.getPreviewImage();
                if (previewImage != null) {
                    url2 = previewImage.getUrl();
                } else {
                    url2 = null;
                }
                Long lValueOf = Long.valueOf(danmuEmoji.getEndTime());
                danmuEmojiResManager.getClass();
                LIZLLL(lValueOf, url2);
                AnimateBackground animateBackground = backgroundImage.getAnimateBackground();
                if (animateBackground != null && (middle = animateBackground.getMiddle()) != null) {
                    url3 = middle.getUrl();
                } else {
                    url3 = null;
                }
                LIZLLL(Long.valueOf(danmuEmoji.getEndTime()), url3);
                AnimateBackground animateBackground2 = backgroundImage.getAnimateBackground();
                if (animateBackground2 != null) {
                    commerceMiddleUrl = animateBackground2.getCommerceMiddleUrl();
                } else {
                    commerceMiddleUrl = null;
                }
                LIZLLL(Long.valueOf(danmuEmoji.getEndTime()), commerceMiddleUrl);
                AnimateBackground animateBackground3 = backgroundImage.getAnimateBackground();
                if (animateBackground3 != null) {
                    commerceTailUrl = animateBackground3.getCommerceTailUrl();
                } else {
                    commerceTailUrl = null;
                }
                LIZLLL(Long.valueOf(danmuEmoji.getEndTime()), commerceTailUrl);
                StretchImage staticBackground = backgroundImage.getStaticBackground();
                if (staticBackground != null) {
                    url4 = staticBackground.getUrl();
                } else {
                    url4 = null;
                }
                LIZLLL(Long.valueOf(danmuEmoji.getEndTime()), url4);
                List<ImageStruct> decorationList = backgroundImage.getDecorationList();
                if (decorationList != null) {
                    int i4 = 0;
                    for (Object obj2 : decorationList) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        DanmuEmojiResManager danmuEmojiResManager2 = LIZ;
                        String url5 = ((ImageStruct) obj2).getUrl();
                        Long lValueOf2 = Long.valueOf(danmuEmoji.getEndTime());
                        danmuEmojiResManager2.getClass();
                        LIZLLL(lValueOf2, url5);
                        i4 = i5;
                    }
                }
                i2 = i3;
            }
        }
        List<CommerceSetting> commerceImageList = danmuEmoji.getCommerceImageList();
        if (commerceImageList != null) {
            for (Object obj3 : commerceImageList) {
                int i6 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                CommerceSetting commerceSetting = (CommerceSetting) obj3;
                DanmuEmojiResManager danmuEmojiResManager3 = LIZ;
                String headUrl = commerceSetting.getHeadUrl();
                Long lValueOf3 = Long.valueOf(commerceSetting.getEndTime());
                danmuEmojiResManager3.getClass();
                LIZLLL(lValueOf3, headUrl);
                i = i6;
            }
        }
        StretchImage backgroundImage2 = danmuEmoji.getBackgroundImage();
        if (backgroundImage2 != null) {
            url = backgroundImage2.getUrl();
        } else {
            url = null;
        }
        LIZLLL(Long.valueOf(danmuEmoji.getEndTime()), url);
        Long lValueOf4 = Long.valueOf(danmuEmoji.getEndTime());
        if (lValueOf4 != null) {
            lValueOf4.longValue();
            if (LIZJ() < lValueOf4.longValue() + 86400) {
                IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "not endTime, not delete", null);
                return;
            }
            IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "endTime, tryDeleteExpireResource", null);
            try {
                Result.m1866constructorimpl(Boolean.valueOf(FilesKt__UtilsKt.deleteRecursively(new File((String) LIZIZ.getValue()))));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.dan2.dan13", "trdelexp10res2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LIZLLL(Long l, String str) {
        String strLIZ;
        if (l != null) {
            l.longValue();
            if (LIZJ() >= l.longValue() + 86400) {
                IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "endTime， return", null);
                return;
            }
            if (str != null && (strLIZ = LIZ(str)) != null && strLIZ.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                Lazy lazy = LIZIZ;
                sb.append((String) lazy.getValue());
                sb.append('/');
                sb.append(strLIZ);
                if (new File(StringBuilderCache.release(sb)).exists()) {
                    return;
                }
                C1737480vCp c1737480vCp = new C1737480vCp();
                c1737480vCp.LIZIZ = str;
                LIZ.getClass();
                c1737480vCp.LIZJ = (String) lazy.getValue();
                c1737480vCp.LIZLLL = strLIZ;
                c1737480vCp.LJIIIZ = new IDownloadDepend() { // from class: X.0vNu
                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadDepend
                    public final void monitorLogSend(DownloadInfo downloadInfo, BaseException baseException, int i) {
                    }
                };
                c1737480vCp.LJII = new AbsDownloadListener() { // from class: X.0KC9
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onCanceled(DownloadInfo downloadInfo) {
                        super.onCanceled(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        super.onSuccessed(downloadInfo);
                        IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "tryDownloadFile onSuccessed", null);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        String message;
                        super.onFailed(downloadInfo, baseException);
                        IMModuleTag iMModuleTag = IMModuleTag.MANGO_DANMU;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tryDownloadFile failed: ");
                        if (baseException != null) {
                            message = baseException.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    }
                };
                IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "startDownload danmu_emoji_resource", null);
                C1737470vCo.LIZ(c1737480vCp, "danmu_emoji_resource");
            }
        }
    }
}
