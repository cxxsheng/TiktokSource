package com.ss.android.ugc.aweme.openplatform.share.handler;

import X.C0LEE;
import X.C535900KtF;
import X.C543140LBt;
import X.C543630LDq;
import X.C543640LDr;
import X.C543650LDs;
import X.C543680LDv;
import X.C543690LDw;
import X.C543700LDx;
import X.C543710LDy;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.openplatform.settings.NewShareConfig;
import com.ss.android.ugc.aweme.openplatform.settings.ShareConfigBean;
import com.ss.android.ugc.aweme.openplatform.settings.StickerConfig;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.services.composer.edit.StickerDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.ToastTypeAfterPublish;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InfiniShareHelperKt {
    public static final boolean LJFF(C543690LDw quickFlashSticker) {
        boolean z;
        StickerConfig stickerConfig;
        Intrinsics.checkNotNullParameter(quickFlashSticker, "quickFlashSticker");
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = C0LEE.LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        NewShareConfig newShareConfig = shareConfigBean.getNewShareConfig();
        if (newShareConfig != null && newShareConfig.getOpen() == 1 && (stickerConfig = shareConfigBean.getNewShareConfig().getStickerConfig()) != null && stickerConfig.getOpen() == 1 && shareConfigBean.getNewShareConfig().getStickerConfig().getQuickFlashStickerOpen() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!quickFlashSticker.LIZ() || !z) {
            return false;
        }
        return true;
    }

    public static final String LJI(C543690LDw c543690LDw) {
        int length;
        int quickFlashStickerTitleMaxLength;
        StickerConfig stickerConfig;
        Intrinsics.checkNotNullParameter(c543690LDw, "<this>");
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareConfigBean shareConfigBean = C0LEE.LIZ;
        ShareConfigBean shareConfigBean2 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean);
        if (shareConfigBean2 != null) {
            shareConfigBean = shareConfigBean2;
        }
        String str = c543690LDw.LJIIJ;
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        NewShareConfig newShareConfig = shareConfigBean.getNewShareConfig();
        if (newShareConfig != null && (stickerConfig = newShareConfig.getStickerConfig()) != null) {
            quickFlashStickerTitleMaxLength = stickerConfig.getQuickFlashStickerTitleMaxLength();
        } else {
            quickFlashStickerTitleMaxLength = 20;
        }
        if (length > quickFlashStickerTitleMaxLength) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("QuickFlashSticker textInfo length=");
            sb.append(length);
            sb.append(" > ");
            sb.append(quickFlashStickerTitleMaxLength);
            C535900KtF.LIZJ("InfiniShareHelper", StringBuilderCache.release(sb), null);
            String str2 = c543690LDw.LJIIJ;
            if (str2 == null) {
                return null;
            }
            String strSubstring = str2.substring(0, quickFlashStickerTitleMaxLength);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return c543690LDw.LJIIJ;
    }

    public static final void LIZLLL(StickerDsl stickerDsl, ShareDataWrapService shareDataWrapService) {
        C543680LDv c543680LDv;
        C543710LDy c543710LDy = shareDataWrapService.LIZIZ.LJJJI;
        if (c543710LDy != null && (c543680LDv = c543710LDy.LIZLLL) != null && c543680LDv.LIZIZ()) {
            stickerDsl.poiSticker(new ALambdaS896S0100000_12(c543680LDv, 634));
        }
    }

    public static final void LJIIIIZZ(VideoComposer videoComposer, C543140LBt c543140LBt) {
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        if (c543140LBt != null) {
            videoComposer.publishConfig(new ALambdaS896S0100000_12(c543140LBt, 637));
        }
    }

    public static final void LJIIIZ(PublishComposerDsl publishDsl, ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(publishDsl, "publishDsl");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        publishDsl.permission(new ALambdaS896S0100000_12(wrap, 638));
        publishDsl.publishSetting(new ALambdaS896S0100000_12(wrap, 639));
    }

    public static final void LJ(PublishComposerDsl publishDsl, ShareDataWrapService wrap) {
        C543700LDx c543700LDx;
        Intrinsics.checkNotNullParameter(publishDsl, "publishDsl");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        if (C0LEE.LJIIJJI() && (c543700LDx = wrap.LIZIZ.LJJJ) != null) {
            String str = c543700LDx.LIZIZ;
            if (str == null) {
                str = "";
            }
            publishDsl.text(new ALambdaS137S1100000_12(c543700LDx, str, 62));
        }
    }

    public static final void LJII(PublishComposer publishComposer, C543140LBt c543140LBt) {
        ToastTypeAfterPublish toastTypeAfterPublish;
        Intrinsics.checkNotNullParameter(publishComposer, "publishComposer");
        if (c543140LBt != null) {
            LandingStrategy landingStrategy = new LandingStrategy(false, null, null);
            landingStrategy.setNoLanding(c543140LBt.LIZ);
            ToastTypeAfterPublish[] toastTypeAfterPublishArrValues = ToastTypeAfterPublish.values();
            int length = toastTypeAfterPublishArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    toastTypeAfterPublish = toastTypeAfterPublishArrValues[i];
                    com.ss.android.ugc.aweme.openplatform.openentity.publish.ToastTypeAfterPublish toastTypeAfterPublish2 = c543140LBt.LIZIZ;
                    if (toastTypeAfterPublish2 != null && toastTypeAfterPublish.getValue() == toastTypeAfterPublish2.getValue()) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    toastTypeAfterPublish = null;
                    break;
                }
            }
            landingStrategy.setToastTypeAfterPublish(toastTypeAfterPublish);
            publishComposer.setLandingStrategy(landingStrategy);
        }
    }

    public static final void LIZ(StickerDsl stickerDsl, ShareDataWrapService shareDataWrapService) {
        ArrayList<C543640LDr> arrayList;
        if (!C0LEE.LIZIZ()) {
            C535900KtF.LJ("ShareHandler", "OpenPlatformShareSetting.customStickerOpen = false");
            return;
        }
        C543710LDy c543710LDy = shareDataWrapService.LIZIZ.LJJJI;
        if (c543710LDy == null || (arrayList = c543710LDy.LIZJ) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<C543640LDr> it = arrayList.iterator();
        while (it.hasNext()) {
            C543640LDr next = it.next();
            if (next.LIZIZ()) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            stickerDsl.customSticker(new ALambdaS896S0100000_12((C543640LDr) it2.next(), 625));
        }
    }

    public static final void LIZIZ(StickerDsl stickerDsl, ShareDataWrapService shareDataWrapService) {
        ArrayList<C543650LDs> arrayList;
        if (!C0LEE.LJ()) {
            C535900KtF.LJ("ShareHandler", "OpenPlatformShareSetting.hashTagStickerOpen = false");
            return;
        }
        C543710LDy c543710LDy = shareDataWrapService.LIZIZ.LJJJI;
        if (c543710LDy == null || (arrayList = c543710LDy.LIZ) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<C543650LDs> it = arrayList.iterator();
        while (it.hasNext()) {
            C543650LDs next = it.next();
            if (next.LIZIZ()) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            stickerDsl.hashTagSticker(new ALambdaS896S0100000_12((C543650LDs) it2.next(), 628));
        }
    }

    public static final void LIZJ(StickerDsl stickerDsl, ShareDataWrapService shareDataWrapService) {
        ArrayList<C543630LDq> arrayList;
        if (!C0LEE.LJFF()) {
            C535900KtF.LJ("ShareHandler", "OpenPlatformShareSetting.mentionStickerOpen =false");
            return;
        }
        C543710LDy c543710LDy = shareDataWrapService.LIZIZ.LJJJI;
        if (c543710LDy == null || (arrayList = c543710LDy.LIZIZ) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<C543630LDq> it = arrayList.iterator();
        while (it.hasNext()) {
            C543630LDq next = it.next();
            if (next.LIZIZ()) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            stickerDsl.mentionSticker(new ALambdaS896S0100000_12((C543630LDq) it2.next(), 631));
        }
    }
}
