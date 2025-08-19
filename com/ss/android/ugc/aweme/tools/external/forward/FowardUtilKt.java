package com.ss.android.ugc.aweme.tools.external.forward;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Text;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.sticker.StickerOffsetFromCanvas;
import com.ss.ugc.aweme.sticker.TextStickerConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FowardUtilKt {
    public static final float LJFF() {
        if (ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext()) < 2436) {
            return 1.12f;
        }
        return ABManager.getInstance().getFloatValue(true, "share_to_story_scale_factor", 31744, 1.12f);
    }

    public static final Integer LIZIZ(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            return Integer.valueOf(Color.argb(178, Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
        return null;
    }

    public static final String LIZLLL(Aweme aweme) {
        String nickname;
        UrlModel avatarThumb;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        User author = aweme.getAuthor();
        if (author != null && (avatarThumb = author.getAvatarThumb()) != null) {
            avatarThumb.getUri();
        }
        User author2 = aweme.getAuthor();
        if (author2 == null || (nickname = author2.getNickname()) == null) {
            nickname = "";
        }
        return FormatExtensionKtKt.toJSONString(new Punishment(new RelatedReviewContent[]{new RelatedReviewContent("5", nickname)}));
    }

    public static final boolean LJI(TextStickerConfig textStickerConfig) {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(textStickerConfig, "<this>");
        StickerOffsetFromCanvas stickeroffsetfromcanvas = textStickerConfig.getBasic().getStickeroffsetfromcanvas();
        Float fValueOf2 = null;
        if (stickeroffsetfromcanvas != null) {
            fValueOf = Float.valueOf(stickeroffsetfromcanvas.getX());
        } else {
            fValueOf = null;
        }
        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
            if (stickeroffsetfromcanvas != null) {
                fValueOf2 = Float.valueOf(stickeroffsetfromcanvas.getY());
            }
            if (Intrinsics.areEqual(fValueOf2, 0.0f)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final Float LJ(Pair<Integer, Integer> pair) {
        if (pair != null && pair.getFirst().intValue() > 0 && pair.getSecond().intValue() > 0) {
            if (pair.getFirst().intValue() > pair.getSecond().intValue()) {
                return Float.valueOf(ABManager.getInstance().getFloatValue(true, "share_to_story_landscape_scale_factor", 31744, 0.75f));
            }
            return Float.valueOf(ABManager.getInstance().getFloatValue(true, "share_to_story_portrait_scale_factor", 31744, 0.65f));
        }
        return null;
    }

    public static final String LIZJ(Context context, String coverUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context.getApplicationContext()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("picture/memory_cache");
        String strRelease = StringBuilderCache.release(sb);
        FileUtils.LIZJ(strRelease, false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str);
        sb2.append(Md5Utils.hexDigest(coverUrl));
        return StringBuilderCache.release(sb2);
    }

    public static final boolean LJII(Bitmap bitmap, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap == null || bitmap.isRecycled() || FileUtils.LIZJ(str, true) == null) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
                if (0 != 0) {
                }
                throw th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ext.for1.fow", "sabit", "java/io/IOException", ProfileManager.VERSION);
                return true;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.for1.fow", "sabit", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof IOException) {
                StorageManagerService.LIZ().showStorageFullDialog();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                    return false;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.ext.for1.fow", "sabit", "java/io/IOException", ProfileManager.VERSION);
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            try {
                fileOutputStream.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.ext.for1.fow", "sabit", "java/io/IOException", ProfileManager.VERSION);
                throw th;
            }
        }
    }

    public static final void LIZ(String str, List<? extends TextExtra> list, Text text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (str != null && str.length() != 0 && list != null && !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                text.mentionMarker(new ALambdaS896S0100000_12((TextExtra) it.next(), 1011));
            }
        }
    }
}
