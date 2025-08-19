package com.ss.android.ugc.aweme.social.at;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.view.CommentTextView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommonTextExtraFilter implements CommentTextView.ITextExtraStructFilter {
    public final boolean LIZ;

    public CommonTextExtraFilter(boolean z) {
        this.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.view.CommentTextView.ITextExtraStructFilter
    public final boolean LIZ(TextExtraStruct textExtraStruct) {
        if (!this.LIZ) {
            Intrinsics.checkNotNull(textExtraStruct);
            if (textExtraStruct.getType() != 1) {
            }
            return true;
        }
        if (textExtraStruct == null) {
            return false;
        }
        if (textExtraStruct.getType() == 65282 || textExtraStruct.getType() == 3) {
            return true;
        }
        return false;
    }
}
