package kotlin.jvm.internal;

import X.C1722910upK;
import X.C1735270v9G;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiDataRepository;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiFetchStatus;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.EmojiReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.EmojiReplyState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS10S0220000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0220000_34 aLambdaS10S0220000_34, Object obj) {
        Triple triple = (Triple) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchDataFromCache onSuccess: ");
        sb.append(((List) triple.getFirst()).size());
        sb.append(" isLoadMore=");
        sb.append(aLambdaS10S0220000_34.z2);
        IMLog.LIZ(StringBuilderCache.release(sb));
        ((C1735270v9G) aLambdaS10S0220000_34.l0).LJ = (List) triple.getFirst();
        if (aLambdaS10S0220000_34.z3) {
            C1735270v9G c1735270v9G = (C1735270v9G) aLambdaS10S0220000_34.l0;
            triple.getSecond().getClass();
            c1735270v9G.getClass();
        }
        C1735270v9G c1735270v9G2 = (C1735270v9G) aLambdaS10S0220000_34.l0;
        AutoEmojiFetchStatus autoEmojiFetchStatus = AutoEmojiFetchStatus.FETCH_SUCCESS;
        c1735270v9G2.getClass();
        Intrinsics.checkNotNullParameter(autoEmojiFetchStatus, "<set-?>");
        c1735270v9G2.LIZIZ = autoEmojiFetchStatus;
        ((AutoEmojiDataRepository) aLambdaS10S0220000_34.l1).al1((C1735270v9G) aLambdaS10S0220000_34.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0220000_34 aLambdaS10S0220000_34, Object obj) {
        EmojiContent emojiContent;
        EmojiReplyState setState = (EmojiReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message currentMessage = ((EmojiReplyCellLogic) aLambdaS10S0220000_34.l1).getCurrentMessage();
        SessionInfo sessionInfo = ((EmojiReplyCellLogic) aLambdaS10S0220000_34.l1).getSessionInfo();
        T t2 = ((EmojiReplyCellLogic) aLambdaS10S0220000_34.l1).getSplitData().LIZIZ;
        if (t2 instanceof EmojiContent) {
            emojiContent = (EmojiContent) t2;
        } else {
            emojiContent = null;
        }
        C1722910upK c1722910upK = GifRecomReplyLogic.Companion;
        Message currentMessage2 = ((EmojiReplyCellLogic) aLambdaS10S0220000_34.l1).getCurrentMessage();
        c1722910upK.getClass();
        return setState.copy(currentMessage, sessionInfo, emojiContent, C1722910upK.LIZ(currentMessage2), aLambdaS10S0220000_34.z3, aLambdaS10S0220000_34.z2, (BaseInteractionMessageConf) aLambdaS10S0220000_34.l0, false, Integer.valueOf(R.drawable.im_bg_back_quick_reply_icon_wallpaper), Integer.valueOf(R.drawable.im_bg_back_quick_reply_icon), ((EmojiReplyCellLogic) aLambdaS10S0220000_34.l1).canShow(), ((EmojiReplyCellLogic) aLambdaS10S0220000_34.l1).getGifRecomReplyApi());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0220000_34(boolean z, C1735270v9G c1735270v9G, boolean z2, AutoEmojiDataRepository autoEmojiDataRepository, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l0 = c1735270v9G;
        this.z3 = z2;
        this.l1 = autoEmojiDataRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0220000_34(EmojiReplyCellLogic emojiReplyCellLogic, boolean z, boolean z2, BaseInteractionMessageConf baseInteractionMessageConf, int i) {
        super(1);
        this.$t = i;
        this.l1 = emojiReplyCellLogic;
        this.z3 = z;
        this.z2 = z2;
        this.l0 = baseInteractionMessageConf;
    }
}
