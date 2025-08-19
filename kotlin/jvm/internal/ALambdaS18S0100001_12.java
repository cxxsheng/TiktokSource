package kotlin.jvm.internal;

import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.CustomSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.HashtagSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.MentionSticker;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.TextSticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoComposerHelperV2;
import com.ss.android.ugc.aweme.services.composer.edit.BasicConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.CustomStickerConfigDsl;
import com.ss.android.ugc.aweme.services.composer.edit.StickerDsl;
import com.ss.ugc.aweme.sticker.NormalizedSize;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS18S0100001_12 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S0100001_12 aLambdaS18S0100001_12, Object obj) {
        int i;
        int i2;
        CustomStickerConfigDsl customSticker = (CustomStickerConfigDsl) obj;
        Intrinsics.checkNotNullParameter(customSticker, "$this$customSticker");
        VideoComposerHelperV2 videoComposerHelperV2 = VideoComposerHelperV2.LIZ;
        CustomSticker customSticker2 = (CustomSticker) aLambdaS18S0100001_12.l0;
        videoComposerHelperV2.getClass();
        BasicConfigCompat basicConfigCompatBasicConfig = customSticker.basicConfig(new ALambdaS896S0100000_12(customSticker2, 582));
        CustomSticker customSticker3 = (CustomSticker) aLambdaS18S0100001_12.l0;
        float f = aLambdaS18S0100001_12.f1;
        String path = customSticker3.getPath();
        String str = "";
        if (path == null) {
            path = "";
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
        float f2 = 1.0f;
        if (options.outHeight == -1 || options.outWidth == -1) {
            try {
                ExifInterface exifInterface = new ExifInterface(path);
                int iLIZ = VideoComposerHelperV2.LIZ(exifInterface, "ImageLength");
                options.outWidth = VideoComposerHelperV2.LIZ(exifInterface, "ImageWidth");
                options.outHeight = iLIZ;
                i = options.outHeight;
                if (i != 0 && (i2 = options.outWidth) != 0) {
                    f2 = (i * 1.0f) / i2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.vi.vid250", "gimhewid1rat", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            i = options.outHeight;
            if (i != 0) {
                f2 = (i * 1.0f) / i2;
            }
        }
        basicConfigCompatBasicConfig.setNormalizedSize(new NormalizedSize(0.5f, f2 * 0.5f * f));
        customSticker.setBasic(basicConfigCompatBasicConfig);
        String[] strArr = new String[1];
        String path2 = ((CustomSticker) aLambdaS18S0100001_12.l0).getPath();
        if (path2 != null) {
            str = path2;
        }
        strArr[0] = str;
        customSticker.setImagePathList(CollectionsKt__CollectionsKt.mutableListOf(strArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S0100001_12 aLambdaS18S0100001_12, Object obj) {
        StickerDsl stickers = (StickerDsl) obj;
        Intrinsics.checkNotNullParameter(stickers, "$this$stickers");
        List<TextSticker> textStickers = ((VideoPublishInfo) aLambdaS18S0100001_12.l0).getTextStickers();
        if (textStickers != null) {
            Iterator<T> it = textStickers.iterator();
            while (it.hasNext()) {
                stickers.textSticker(new ALambdaS896S0100000_12((TextSticker) it.next(), 565));
            }
        }
        List<MentionSticker> mentionStickers = ((VideoPublishInfo) aLambdaS18S0100001_12.l0).getMentionStickers();
        if (mentionStickers != null) {
            for (MentionSticker mentionSticker : mentionStickers) {
                if (!TextUtils.isEmpty(mentionSticker.getUserId()) && !TextUtils.isEmpty(mentionSticker.getNickname())) {
                    stickers.mentionSticker(new ALambdaS896S0100000_12(mentionSticker, 567));
                }
            }
        }
        List<HashtagSticker> hashtagStickers = ((VideoPublishInfo) aLambdaS18S0100001_12.l0).getHashtagStickers();
        if (hashtagStickers != null) {
            Iterator<T> it2 = hashtagStickers.iterator();
            while (it2.hasNext()) {
                stickers.hashTagSticker(new ALambdaS896S0100000_12((HashtagSticker) it2.next(), 568));
            }
        }
        List<CustomSticker> customStickers = ((VideoPublishInfo) aLambdaS18S0100001_12.l0).getCustomStickers();
        if (customStickers != null) {
            float f = aLambdaS18S0100001_12.f1;
            Iterator<T> it3 = customStickers.iterator();
            while (it3.hasNext()) {
                stickers.customSticker(new ALambdaS18S0100001_12((CustomSticker) it3.next(), f, 0));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0100001_12(CustomSticker customSticker, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = customSticker;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0100001_12(VideoPublishInfo videoPublishInfo, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPublishInfo;
        this.f1 = f;
    }
}
