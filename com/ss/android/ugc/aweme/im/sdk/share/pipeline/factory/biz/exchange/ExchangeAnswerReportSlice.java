package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.exchange;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C579520MhP;
import android.os.Bundle;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ExchangeAnswerReportSlice extends AbstractC1845090y0O<ExchangeAnswerContent> {
    public static volatile ExchangeAnswerReportSlice LIZIZ;

    public static ExchangeAnswerReportSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (ExchangeAnswerReportSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ExchangeAnswerReportSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return input.LIZ instanceof ExchangeAnswerContent;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<ExchangeAnswerContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        shareContext.LJFF.add(new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.exchange.ExchangeAnswerReportSlice$effect$1
            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
                Intrinsics.checkNotNullParameter(contractList, "contractList");
                Bundle extras = sharePackage.getExtras();
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("to_user_id", extras.getString("exchange_answer_to_user_id"));
                c1849320y7D.LJJIFFI("entrance", extras.getString("exchange_answer_entrance"));
                c1849320y7D.LJJIFFI("enter_from", extras.getString("exchange_answer_enter_from"));
                c1849320y7D.LJJIFFI("enter_method", extras.getString("exchange_answer_enter_method"));
                c1849320y7D.LJJIFFI("card_color", extras.getString("card_color"));
                c1849320y7D.LJJIFFI("card_background", extras.getString("card_background"));
                c1849320y7D.LJJIFFI("exchange_answer_type", extras.getString("exchange_answer_type"));
                c1849320y7D.LJJIFFI("exchange_question", extras.getString("exchange_question"));
                c1849320y7D.LJJIFFI("conversation_id", extras.getString("conversation_id"));
                c1849320y7D.LJIL(extras.getInt("answer_word_cnt", 0), "answer_word_cnt");
                c1849320y7D.LJIL(extras.getInt("random_tims", 0), "random_tims");
                c1849320y7D.LJJIFFI("chat_type", "private");
                C1866710yZG.LJFF("im_exchange_answer_publish", c1849320y7D.builder());
            }
        });
    }
}
