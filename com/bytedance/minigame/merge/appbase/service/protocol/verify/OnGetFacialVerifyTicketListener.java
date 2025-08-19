package com.bytedance.minigame.merge.appbase.service.protocol.verify;

/* loaded from: classes30.dex */
public interface OnGetFacialVerifyTicketListener {
    void onGetTicketFail(int i, String str);

    void onGetTicketSuccess(AiLabParams aiLabParams);
}
