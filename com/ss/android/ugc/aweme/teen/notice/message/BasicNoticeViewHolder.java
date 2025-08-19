package com.ss.android.ugc.aweme.teen.notice.message;

import X.C205137158q;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class BasicNoticeViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicNoticeViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = UiExtKt.LJJI(new ALambdaS843S0100000_12(itemView, 331));
    }

    public static boolean h2(BaseNotice baseNotice) {
        String strLJIILIIL;
        C205137158q generalNoticeStruct;
        Integer numValueOf;
        C205137158q generalNoticeStruct2 = baseNotice.getGeneralNoticeStruct();
        if (generalNoticeStruct2 != null && (strLJIILIIL = generalNoticeStruct2.LJIILIIL()) != null && StringUtilsKt.isNonNullOrEmpty(strLJIILIIL) && (generalNoticeStruct = baseNotice.getGeneralNoticeStruct()) != null && (numValueOf = Integer.valueOf(generalNoticeStruct.LJIIZILJ())) != null) {
            if (numValueOf.intValue() == 0 || numValueOf.intValue() == 2 || numValueOf.intValue() == 11) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r9) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.notice.message.BasicNoticeViewHolder.i2(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice):void");
    }
}
