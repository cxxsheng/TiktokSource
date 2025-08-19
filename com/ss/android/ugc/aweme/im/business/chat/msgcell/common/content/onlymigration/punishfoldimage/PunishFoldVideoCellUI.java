package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage;

import X.C0MXM;
import X.C1732430v4g;
import X.C1732570v4u;
import X.C2234501CQz;
import X.C559630LqQ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.StoryVideoPreloadHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PunishFoldVideoCellUI extends BasicPunishFoldCellUI {
    public final String TAG = "PunishFoldVideoViewHolder";

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicMediaCellUI
    public String generateCallerId() {
        return "PunishFoldVideoViewHolder";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicMediaCellUI
    public String getTAG() {
        return this.TAG;
    }

    private final boolean blockVideoPlay() {
        if (PlatformAbility.LIZIZ.getLive().isLiveTalkRoomFloatWindowShowing()) {
            UIUtils.displayToast(getContext(), R.string.__res_0x7f1143b9);
            return true;
        }
        return false;
    }

    private final void handleJumpChangeStoryDetail(View view, Message message) {
        BasicMediaCellUI.handleJumpDetailFeed$default(this, view, String.valueOf(message.getMsgId()), null, 4, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d199e, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicPunishFoldCellUI
    public void handleContentClick(View view, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Message message = getMessage();
        if (message == null) {
            return;
        }
        BaseContent content = getContent();
        if (CommonExtKt.LJJJLL(message)) {
            return;
        }
        int msgType = message.getMsgType();
        if (msgType != 8) {
            if (msgType != 30) {
                if (msgType != 77) {
                    if (msgType != 108) {
                        if (msgType != 154) {
                            if (msgType != 116) {
                                if (msgType != 117) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("unknown msgType ");
                                    sb.append(message.getMsgType());
                                    C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                    return;
                                }
                                Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent");
                                C1732430v4g.LJIIIZ((ShareLongVideoContent) content);
                                return;
                            }
                            handleJumpChangeStoryDetail(view, message);
                            return;
                        }
                    } else {
                        Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent");
                        String itemId = ((ShareCloseFriendContent) content).getItemId();
                        if (itemId != null && itemId.length() != 0) {
                            BasicMediaCellUI.handleJumpCloseFriendFeed$default(this, view, itemId, itemId, null, 8, null);
                            return;
                        }
                        return;
                    }
                }
            } else {
                if (blockVideoPlay()) {
                    return;
                }
                handleStoryVideoMessageClick(view, content);
                return;
            }
        }
        Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent");
        ShareAwemeContent shareAwemeContent = (ShareAwemeContent) content;
        handleJumpDetailFeed(view, shareAwemeContent.getItemId(), C1732570v4u.LIZ(message, shareAwemeContent));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicPunishFoldCellUI
    public void bindNormal(BasicPunishFoldState item, int i, List<? extends Object> payloads) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        BaseContent content = item.getContent();
        Message message = item.getMessage();
        if (message != null) {
            numValueOf = Integer.valueOf(message.getMsgType());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 77) {
            getDescTv().setText(R.string.__res_0x7f1146ba);
        } else {
            getDescTv().setText(R.string.__res_0x7f1146bb);
            if (numValueOf != null) {
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown msgType ");
            sb.append(numValueOf);
            C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
        }
        if (numValueOf.intValue() == 30) {
            Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent");
            Lazy<StoryVideoPreloadHelper> lazy = StoryVideoPreloadHelper.LIZJ;
            StoryVideoPreloadHelper storyVideoPreloadHelperLIZ = C0MXM.LIZ();
            Message message2 = getMessage();
            Intrinsics.checkNotNull(message2);
            storyVideoPreloadHelperLIZ.LJ(getContext(), message2, (StoryVideoContent) content);
            bindEncryptStaticPicture(getPictureIv(), item, content);
            return;
        }
        if (numValueOf.intValue() == 116) {
            Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IEncryptPictureContent");
            bindEncryptStaticPicture(getPictureIv(), item, content);
            return;
        }
        if (numValueOf.intValue() == 8 || numValueOf.intValue() == 77 || numValueOf.intValue() == 117 || numValueOf.intValue() == 108) {
            Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IPictureContent");
            bindSimplePicture(getPictureIv(), (SmartImageView) content);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unknown msgType ");
        sb2.append(numValueOf);
        C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
    }
}
