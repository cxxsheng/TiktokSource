package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.IMNoticeLocalInsertUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TextNoticePiece extends BaseNoticePiece {
    public final boolean needDigitMatch;
    public final String text;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public SystemContent.Key getKey(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePiece
    public String getText() {
        return this.text;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public boolean isCurPieceMatch() {
        IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil = IMNoticeLocalInsertUtil.LIZ;
        if (iMNoticeLocalInsertUtil.isPatternMatch(getText(), iMNoticeLocalInsertUtil.getCOMPILE_SPACE_MARK())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMNoticeLocalInsertUtil TextNoticePiece 检验失败 前后有空格 text:***");
            sb.append(getText());
            sb.append("*** isStart:");
            sb.append(isStart());
            sb.append(" isEnd:");
            sb.append(isEnd());
            IMLog.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        if (this.needDigitMatch && iMNoticeLocalInsertUtil.isDigitMatchError(getText())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMNoticeLocalInsertUtil TextNoticePiece 检验失败 数字检验失败 text:***");
            sb2.append(getText());
            sb2.append("*** isStart");
            sb2.append(isStart());
            sb2.append(" isEnd");
            sb2.append(isEnd());
            IMLog.LIZ(StringBuilderCache.release(sb2));
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public boolean isPrePieceMatch(BaseNoticePiece baseNoticePiece) {
        if (baseNoticePiece != null && baseNoticePiece.isStart() && ((baseNoticePiece instanceof LinkNameNoticePiece) || (baseNoticePiece instanceof ClickNoticePiece))) {
            IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil = IMNoticeLocalInsertUtil.LIZ;
            if (iMNoticeLocalInsertUtil.isPatternMatch(getText(), iMNoticeLocalInsertUtil.getCOMPILE_PUNCTUATION_START_MARK())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMNoticeLocalInsertUtil TextNoticePiece 检验失败 当前以标点开头了 当前是");
                sb.append(this);
                sb.append(" 当前文案***");
                sb.append(getText());
                sb.append("*** 前一个是");
                sb.append(baseNoticePiece);
                sb.append(" 前一个文案***");
                sb.append(baseNoticePiece.getText());
                sb.append("*** ");
                IMLog.LIZ(StringBuilderCache.release(sb));
                return false;
            }
        }
        return true;
    }

    public TextNoticePiece(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.needDigitMatch = z;
    }
}
