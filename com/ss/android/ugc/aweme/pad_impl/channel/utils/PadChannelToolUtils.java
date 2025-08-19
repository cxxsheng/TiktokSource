package com.ss.android.ugc.aweme.pad_impl.channel.utils;

import X.C19244810Ap;
import X.C2226908hE;
import X.C2227308hI;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.bean.episode.EpisodeInfo;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.SeriesStructV2;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadChannelToolUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static UrlModel LJ(ImageModel imageModel) {
        UrlModel urlModel = new UrlModel();
        if (imageModel != null) {
            urlModel.setUrlList(imageModel.getUrls());
            urlModel.setHeight(Integer.valueOf(imageModel.getHeight()));
            urlModel.setWidth(Integer.valueOf(imageModel.getWidth()));
            urlModel.setUri(imageModel.getUri());
        }
        return urlModel;
    }

    public static boolean LJFF(C19244810Ap card) {
        Intrinsics.checkNotNullParameter(card, "card");
        int iLJII = card.LJII();
        if (iLJII != PadChannelCardDataType.EPISODE.getValue() && iLJII != PadChannelCardDataType.AWEME.getValue() && iLJII != PadChannelCardDataType.SERIES.getValue() && iLJII != PadChannelCardDataType.LONG_VIDEO.getValue()) {
            return false;
        }
        return true;
    }

    public static Bitmap LIZ(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        float f = height;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f / 2, 0, ViewCompat.MEASURED_STATE_MASK, Shader.TileMode.CLAMP));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawRect(0.0f, 0.0f, width, f, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static String LIZIZ(long j) {
        int i;
        int i2;
        int i3;
        String str;
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(0, "本周一"), TuplesKt.to(1, "本周二"), TuplesKt.to(2, "本周三"), TuplesKt.to(3, "本周四"), TuplesKt.to(4, "本周五"), TuplesKt.to(5, "本周六"), TuplesKt.to(6, "本周日"));
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(j));
        int i4 = calendar2.get(1);
        if (i4 % 400 == 0 || (i4 % 4 == 0 && i4 % 100 != 0)) {
            i = 366;
        } else {
            i = 365;
        }
        int i5 = calendar.get(7);
        if (i5 == 1) {
            i2 = 7;
        } else {
            i2 = i5 - 1;
        }
        if (calendar2.get(6) < calendar.get(6)) {
            i3 = (calendar2.get(6) - calendar.get(6)) + i2 + i;
        } else {
            i3 = (calendar2.get(6) - calendar.get(6)) + i2;
        }
        int i6 = i3 - i2;
        if (i6 == 0) {
            str = "今日";
        } else if (i6 == 1) {
            str = "明日";
        } else if (i6 <= 7 - i2) {
            str = (String) mapMapOf.get(Integer.valueOf(i3 - 1));
        } else {
            str = new SimpleDateFormat("M月d日", Locale.CHINA).format(new Date(j));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(new SimpleDateFormat("HH:mm", Locale.CHINA).format(new Date(j)));
        return StringBuilderCache.release(sb);
    }

    public static Pair LIZJ(C19244810Ap card) {
        Room room;
        ImageModel avatarThumb;
        SeriesStructV2 seriesStructV2;
        Aweme aweme;
        UrlModel avatarThumb2;
        Episode episode;
        ImageModel imageModel;
        IImageModel avatarThumb3;
        Intrinsics.checkNotNullParameter(card, "card");
        int iLJII = card.LJII();
        String nickName = null;
        String nickName2 = null;
        String nickname = null;
        UrlModel avatarThumb4 = null;
        if (iLJII == PadChannelCardDataType.EPISODE.getValue()) {
            Object objLIZJ = card.LIZJ();
            if ((objLIZJ instanceof EpisodeInfo) && (episode = (Episode) objLIZJ) != null) {
                IBaseUser owner = episode.getOwner();
                if (owner != null && (avatarThumb3 = owner.getAvatarThumb()) != null) {
                    imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, avatarThumb3);
                } else {
                    imageModel = null;
                }
                C2226908hE c2226908hELIZ = C2227308hI.LIZ(LJ(imageModel));
                IBaseUser owner2 = episode.getOwner();
                if (owner2 != null) {
                    nickName2 = owner2.getNickName();
                }
                return new Pair(c2226908hELIZ, nickName2);
            }
        } else if (iLJII == PadChannelCardDataType.AWEME.getValue()) {
            Object objLIZJ2 = card.LIZJ();
            if ((objLIZJ2 instanceof Aweme) && (aweme = (Aweme) objLIZJ2) != null) {
                User author = aweme.getAuthor();
                if (author != null) {
                    avatarThumb2 = author.getAvatarThumb();
                } else {
                    avatarThumb2 = null;
                }
                C2226908hE c2226908hELIZ2 = C2227308hI.LIZ(avatarThumb2);
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    nickname = author2.getNickname();
                }
                return new Pair(c2226908hELIZ2, nickname);
            }
        } else if (iLJII == PadChannelCardDataType.SERIES.getValue()) {
            Object objLIZJ3 = card.LIZJ();
            if ((objLIZJ3 instanceof SeriesStructV2) && (seriesStructV2 = (SeriesStructV2) objLIZJ3) != null) {
                User user = seriesStructV2.author;
                if (user != null) {
                    avatarThumb4 = user.getAvatarThumb();
                }
                return new Pair(C2227308hI.LIZ(avatarThumb4), seriesStructV2.author.getNickname());
            }
        } else if (iLJII == PadChannelCardDataType.LIVE_ROOM.getValue()) {
            Object objLIZJ4 = card.LIZJ();
            if ((objLIZJ4 instanceof Room) && (room = (Room) objLIZJ4) != null) {
                com.bytedance.android.live.base.model.user.User owner3 = room.getOwner();
                if (owner3 != null) {
                    avatarThumb = owner3.getAvatarThumb();
                } else {
                    avatarThumb = null;
                }
                C2226908hE c2226908hELIZ3 = C2227308hI.LIZ(LJ(avatarThumb));
                com.bytedance.android.live.base.model.user.User owner4 = room.getOwner();
                if (owner4 != null) {
                    nickName = owner4.getNickName();
                }
                return new Pair(c2226908hELIZ3, nickName);
            }
        }
        return null;
    }

    public static int LIZLLL(float f, int i) {
        return Color.argb((int) (f * 255), Color.red(i), Color.green(i), Color.blue(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(com.bytedance.dux.image.DuxImageView r9, X.C192426109t r10, X.C19244810Ap r11, X.C192424109r r12, com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoCollectRepository r13, java.lang.String r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.utils.PadChannelToolUtils.LJI(com.bytedance.dux.image.DuxImageView, X.109t, X.10Ap, X.109r, com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoCollectRepository, java.lang.String, android.view.View):void");
    }
}
