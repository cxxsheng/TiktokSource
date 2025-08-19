package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.IMNoticeLocalInsertUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ClickNoticePiece extends BaseNoticePiece {
    public final int action;
    public final Map<String, String> extra;
    public final String link;
    public final boolean needCheck;
    public final String text;

    public final int getAction() {
        return this.action;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getLink() {
        return this.link;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePiece
    public String getText() {
        return this.text;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public boolean isCurPieceMatch() {
        if (!this.needCheck) {
            return true;
        }
        IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil = IMNoticeLocalInsertUtil.LIZ;
        if (iMNoticeLocalInsertUtil.isPatternMatch(getText(), iMNoticeLocalInsertUtil.getCOMPILE_SPACE_MARK())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMNoticeLocalInsertUtil ClickNoticePiece 检验失败 前后有空格 ***");
            sb.append(getText());
            sb.append("*** isStart");
            sb.append(isStart());
            sb.append(" isEnd");
            sb.append(isEnd());
            IMLog.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        if (!iMNoticeLocalInsertUtil.isDigitMatchError(getText())) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMNoticeLocalInsertUtil ClickNoticePiece 检验失败 数字校验失败 ***");
        sb2.append(getText());
        sb2.append("*** isStart");
        sb2.append(isStart());
        sb2.append(" isEnd");
        sb2.append(isEnd());
        IMLog.LIZ(StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public SystemContent.Key getKey(int i) {
        SystemContent.Key key = new SystemContent.Key();
        key.key = String.valueOf(i);
        key.name = getText();
        key.action = this.action;
        key.link = this.link;
        key.extra = this.extra;
        return key;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public boolean isPrePieceMatch(BaseNoticePiece baseNoticePiece) {
        if (this.needCheck && (baseNoticePiece instanceof TextNoticePiece) && isEnd()) {
            IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil = IMNoticeLocalInsertUtil.LIZ;
            if (iMNoticeLocalInsertUtil.isPatternMatch(baseNoticePiece.getText(), iMNoticeLocalInsertUtil.getCOMPILE_PUNCTUATION_END_MARK())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMNoticeLocalInsertUtil ClickNoticePiece 检验失败 以标点结尾了 prePiece is");
                sb.append(baseNoticePiece);
                sb.append(" ***");
                sb.append(getText());
                sb.append("***  isStart");
                sb.append(isStart());
                sb.append(" isEnd");
                sb.append(isEnd());
                IMLog.LIZ(StringBuilderCache.release(sb));
                return false;
            }
        }
        return true;
    }

    public ClickNoticePiece(String text, int i, String str, Map<String, String> map, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.action = i;
        this.link = str;
        this.extra = map;
        this.needCheck = z;
    }
}
