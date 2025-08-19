package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.emoji;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AppendBigEmojiMsgFactory extends AbstractC1845090y0O<BaseContent> {
    public static volatile AppendBigEmojiMsgFactory LIZIZ;

    public static AppendBigEmojiMsgFactory LJFF() {
        if (LIZIZ == null) {
            synchronized (AppendBigEmojiMsgFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AppendBigEmojiMsgFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        SharePackage sharePackage = shareContext.LIZJ;
        if (!(t2 instanceof RefContent) && sharePackage.getExtras().getSerializable("big_emoji") != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Emoji emoji;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Serializable serializable = shareContext.LIZJ.getExtras().getSerializable("big_emoji");
        if ((serializable instanceof Emoji) && (emoji = (Emoji) serializable) != null) {
            int stickerType = emoji.getStickerType();
            EmojiContent emojiContentObtain = EmojiContent.obtain(emoji);
            emojiContentObtain.emojiFrom = emoji.getEmojiFromTab();
            emojiContentObtain.stickerType = stickerType;
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            emojiContentObtain.emojiType = EmojiBusinessMobHelper.LJJIII(Integer.valueOf(stickerType));
            emojiContentObtain.searchKeyword = emoji.getSearchKeyword();
            if (emoji.getStickerInfoSource() != null) {
                emojiContentObtain.emojiSource = emoji.getStickerInfoSource();
            }
            List<BaseContent> list = input.LIZLLL;
            Intrinsics.checkNotNull(emojiContentObtain);
            list.add(emojiContentObtain);
        }
    }
}
