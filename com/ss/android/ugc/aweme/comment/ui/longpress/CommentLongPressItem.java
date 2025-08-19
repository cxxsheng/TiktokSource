package com.ss.android.ugc.aweme.comment.ui.longpress;

import X.AbstractC1066610dkm;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;

/* loaded from: classes18.dex */
public final class CommentLongPressItem extends ChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentLongPressItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        CommentService.LIZ.getClass();
        return CommentServiceImpl.LLLL().LLFF();
    }

    public CommentLongPressItem(int i) {
        super(i);
    }
}
