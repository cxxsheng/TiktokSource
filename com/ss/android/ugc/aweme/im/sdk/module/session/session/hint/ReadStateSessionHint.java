package com.ss.android.ugc.aweme.im.sdk.module.session.session.hint;

import X.AbstractC1859050yMu;
import X.AbstractC1859420yNV;
import X.C1859450yNY;
import X.C539450Kyy;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.CirclePieChartView;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.widget.SessionStatusImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ReadStateSessionHint extends AbstractC1859420yNV {
    public final AbstractC1859050yMu LJ;
    public final C1859450yNY LJFF;
    public final boolean LJI;

    @Override // X.AbstractC1859420yNV
    public final int LJ() {
        return 11;
    }

    @Override // X.AbstractC1859420yNV
    public final void LJFF() {
        TextView textView;
        CirclePieChartView circlePieChartView;
        SessionStatusImageView sessionStatusImageView;
        super.LJFF();
        C1859450yNY c1859450yNY = this.LJFF;
        if (c1859450yNY != null && (sessionStatusImageView = c1859450yNY.LIZLLL) != null) {
            sessionStatusImageView.setVisibility(8);
        }
        C1859450yNY c1859450yNY2 = this.LJFF;
        if (c1859450yNY2 != null && (circlePieChartView = c1859450yNY2.LJ) != null) {
            circlePieChartView.setVisibility(8);
        }
        C1859450yNY c1859450yNY3 = this.LJFF;
        if (c1859450yNY3 != null && (textView = c1859450yNY3.LJFF) != null) {
            textView.setVisibility(8);
        }
    }

    public static int LJIIIIZZ(IMBaseSession iMBaseSession) {
        Message messageLJJLIIIIJ = iMBaseSession.LJJLIIIIJ();
        if (messageLJJLIIIIJ != null && C539450Kyy.LIZLLL(messageLJJLIIIIJ) && !C539450Kyy.LIZJ(messageLJJLIIIIJ)) {
            return IMOnceViewMsgHelper.LIZLLL(messageLJJLIIIIJ);
        }
        return iMBaseSession.LJJLI();
    }

    public final void LJIIIZ(IMBaseSession iMBaseSession) {
        SessionStatusImageView sessionStatusImageView;
        CirclePieChartView circlePieChartView;
        SessionStatusImageView sessionStatusImageView2;
        SessionStatusImageView sessionStatusImageView3;
        Context context;
        Drawable drawable = null;
        if (iMBaseSession.LJJLIIIJL()) {
            C1859450yNY c1859450yNY = this.LJFF;
            if (c1859450yNY != null && (sessionStatusImageView3 = c1859450yNY.LIZLLL) != null && (context = sessionStatusImageView3.getContext()) != null) {
                drawable = ContextCompat.getDrawable(context, R.drawable.im_ic_msg_sent);
            }
            C1859450yNY c1859450yNY2 = this.LJFF;
            if (c1859450yNY2 != null && (sessionStatusImageView2 = c1859450yNY2.LIZLLL) != null) {
                sessionStatusImageView2.setImageDrawable(drawable);
            }
        } else {
            C1859450yNY c1859450yNY3 = this.LJFF;
            if (c1859450yNY3 != null && (sessionStatusImageView = c1859450yNY3.LIZLLL) != null) {
                sessionStatusImageView.setImageDrawable(null);
            }
        }
        C1859450yNY c1859450yNY4 = this.LJFF;
        if (c1859450yNY4 != null && (circlePieChartView = c1859450yNY4.LJ) != null) {
            circlePieChartView.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    @Override // X.AbstractC1859420yNV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r9, kotlin.jvm.functions.Function1<? super java.lang.CharSequence, kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.ReadStateSessionHint.LIZIZ(int, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadStateSessionHint(Context context, AbstractC1859050yMu session, C1859450yNY c1859450yNY) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        this.LJ = session;
        this.LJFF = c1859450yNY;
        this.LJI = ConversationExtKt.LLJJIII(session.LJIIZILJ());
    }
}
