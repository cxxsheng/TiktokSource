package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C0MXR;
import X.C1704980uMP;
import X.C1708870uSg;
import X.C1722030unu;
import X.C1722910upK;
import X.C1735120v91;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.ALambdaS10S0220000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class EmojiReplyCellLogic extends AbsCellLogic<EmojiReplyState, EmojiReplyCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty gifRecomReplyApi$delegate;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final C1708870uSg replyEmojiUtil;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final boolean isLightDirectReply() {
        return C1722030unu.LIZ(getCurrentMessage());
    }

    public final GifRecomReplyApi getGifRecomReplyApi() {
        return (GifRecomReplyApi) this.gifRecomReplyApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EmojiReplyCellLogic.class, "gifRecomReplyApi", "getGifRecomReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/emojihorizontal/gifreply/GifRecomReplyApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EmojiReplyCellLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final boolean canShow() {
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = getSessionInfo();
        stateHelper.getClass();
        if (!StateHelper.LJIILL(sessionInfo)) {
            C1722910upK c1722910upK = GifRecomReplyLogic.Companion;
            Message currentMessage = getCurrentMessage();
            c1722910upK.getClass();
            if (C1722910upK.LIZ(currentMessage)) {
                C1708870uSg c1708870uSg = this.replyEmojiUtil;
                SessionInfo sessionInfo2 = getSessionInfo();
                Message currentMessage2 = getCurrentMessage();
                c1708870uSg.getClass();
                if (!C1708870uSg.LIZJ(currentMessage2, sessionInfo2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        boolean zIsLightDirectReply = isLightDirectReply();
        int i = DanmuEmojiUtil.LIZ;
        boolean zLIZJ = DanmuEmojiUtil.LIZJ(getCurrentMessage(), getSessionInfo().getConversationId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("danmuEmojiReply: ");
        sb.append(zLIZJ);
        IMLog.i(StringBuilderCache.release(sb));
        BaseInteractionMessageConf baseInteractionMessageConfLIZIZ = null;
        if (zIsLightDirectReply) {
            LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
            Message currentMessage = getCurrentMessage();
            Boolean bool = Boolean.TRUE;
            lightInteractionService.getClass();
            baseInteractionMessageConfLIZIZ = C1735120v91.LIZIZ(LightInteractionService.LJIIJJI(bool, null, currentMessage), true, null, 4);
        }
        setState(new ALambdaS10S0220000_34(this, zIsLightDirectReply, zLIZJ, baseInteractionMessageConfLIZIZ, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EmojiReplyCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.gifRecomReplyApi$delegate = getInjectionAware().LJI(this, GifRecomReplyApi.class, null);
        this.replyEmojiUtil = C1708870uSg.LIZ;
        this.listLogicApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
    }
}
