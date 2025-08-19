package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage;

import X.C0MGX;
import X.C1724700usD;
import X.C2234501CQz;
import X.C559630LqQ;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IThirdShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PunishFoldImageCellUI extends BasicPunishFoldCellUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicMediaCellUI
    public String generateCallerId() {
        return "PunishFoldImageViewHolder";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicMediaCellUI
    public String getTAG() {
        return "PunishFoldImageViewHolder";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicPunishFoldCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        getDescTv().setText(R.string.__res_0x7f1146b9);
    }

    private final void handleJumpChangeStoryDetail(View view, Message message) {
        String string;
        if (message != null) {
            string = Long.valueOf(message.getMsgId()).toString();
        } else {
            string = null;
        }
        BasicMediaCellUI.handleJumpDetailFeed$default(this, view, string, null, 4, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d199e, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicPunishFoldCellUI
    public void handleContentClick(View view, SessionInfo sessionInfo) {
        Integer numValueOf;
        ShareCloseFriendContent shareCloseFriendContent;
        String itemId;
        ShareAwemeContent shareAwemeContent;
        IThirdShareContent iThirdShareContent;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Message message = getMessage();
        if (message != null && CommonExtKt.LJJJLL(message)) {
            return;
        }
        Message message2 = getMessage();
        Integer numValueOf2 = null;
        sDKClientKey = null;
        String sDKClientKey = null;
        itemId = null;
        String itemId2 = null;
        if (message2 != null && (numValueOf = Integer.valueOf(message2.getMsgType())) != null) {
            if (numValueOf.intValue() == 27) {
                handlePicMessageClick(view, getContent());
                if (getContent() instanceof IThirdShareContent) {
                    BaseContent content = getContent();
                    if ((content instanceof IThirdShareContent) && (iThirdShareContent = (IThirdShareContent) content) != null) {
                        sDKClientKey = iThirdShareContent.getSDKClientKey();
                    }
                    if (!TextUtils.isEmpty(sDKClientKey)) {
                        C1724700usD.LJIIJ(getMessage());
                        return;
                    }
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 2) {
                handlePicMessageClick(view, getContent());
                return;
            }
            if (numValueOf.intValue() == 111) {
                handleJumpChangeStoryDetail(view, getMessage());
                return;
            }
            if (numValueOf.intValue() == 12) {
                BaseContent content2 = getContent();
                if ((content2 instanceof SharePictureContent) && (shareAwemeContent = (ShareAwemeContent) content2) != null) {
                    itemId2 = shareAwemeContent.getItemId();
                }
                BasicMediaCellUI.handleJumpDetailFeed$default(this, view, itemId2, null, 4, null);
                return;
            }
            if (numValueOf.intValue() == 108) {
                BaseContent content3 = getContent();
                if ((content3 instanceof ShareCloseFriendContent) && (shareCloseFriendContent = (ShareCloseFriendContent) content3) != null && (itemId = shareCloseFriendContent.getItemId()) != null && itemId.length() != 0) {
                    BasicMediaCellUI.handleJumpCloseFriendFeed$default(this, view, itemId, itemId, null, 8, null);
                    return;
                }
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown msgType ");
        Message message3 = getMessage();
        if (message3 != null) {
            numValueOf2 = Integer.valueOf(message3.getMsgType());
        }
        sb.append(numValueOf2);
        C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicPunishFoldCellUI
    public void bindNormal(BasicPunishFoldState item, int i, List<? extends Object> payloads) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        BaseContent content = item.getContent();
        Message message = item.getMessage();
        Integer numValueOf2 = null;
        if (message != null && (numValueOf = Integer.valueOf(message.getMsgType())) != null) {
            if (numValueOf.intValue() != 27 && numValueOf.intValue() != 111) {
                if (numValueOf.intValue() != 12 && numValueOf.intValue() != 108) {
                    if (numValueOf.intValue() == 2) {
                        Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent");
                        OnlyPictureContent onlyPictureContent = (OnlyPictureContent) content;
                        bindSimplePicture(getPictureIv(), C0MGX.LJ(onlyPictureContent.getUrl(), onlyPictureContent.getPicturePath()));
                        return;
                    }
                } else {
                    Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IPictureContent");
                    bindSimplePicture(getPictureIv(), (SmartImageView) content);
                    return;
                }
            } else {
                Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IEncryptPictureContent");
                bindEncryptStaticPicture(getPictureIv(), item, content);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown msgType ");
        Message message2 = item.getMessage();
        if (message2 != null) {
            numValueOf2 = Integer.valueOf(message2.getMsgType());
        }
        sb.append(numValueOf2);
        C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
    }
}
