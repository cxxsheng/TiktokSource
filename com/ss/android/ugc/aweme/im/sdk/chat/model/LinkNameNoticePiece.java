package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.IMNoticeLocalInsertUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LinkNameNoticePiece extends NormalNameNoticePiece {
    public final String text;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.NormalNameNoticePiece, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public boolean isCurPieceMatch() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.NormalNameNoticePiece, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePiece
    public String getText() {
        return this.text;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.NormalNameNoticePiece, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public SystemContent.Key getKey(int i) {
        SystemContent.Key key = new SystemContent.Key();
        key.action = 12;
        key.extra = MapsKt__MapsKt.mapOf(TuplesKt.to("uid", String.valueOf(getUid())), TuplesKt.to("sec_uid", String.valueOf(getSecUid())));
        key.key = String.valueOf(i);
        return key;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.NormalNameNoticePiece, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public boolean isPrePieceMatch(BaseNoticePiece baseNoticePiece) {
        if ((baseNoticePiece instanceof TextNoticePiece) && isEnd()) {
            IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil = IMNoticeLocalInsertUtil.LIZ;
            if (iMNoticeLocalInsertUtil.isPatternMatch(baseNoticePiece.getText(), iMNoticeLocalInsertUtil.getCOMPILE_PUNCTUATION_END_MARK())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMNoticeLocalInsertUtil LinkNameNoticePiece 检验失败 以标点结尾了 当前是");
                sb.append(this);
                sb.append(" 当前文案***");
                sb.append(getText());
                sb.append("*** 前一个是");
                sb.append(baseNoticePiece);
                sb.append(" 前一个文案***");
                sb.append(baseNoticePiece.getText());
                sb.append("***");
                IMLog.LIZ(StringBuilderCache.release(sb));
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkNameNoticePiece(String text, String str, String str2) {
        super(text, str, str2);
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
    }
}
