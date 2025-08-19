package com.ss.android.ugc.aweme.im.sdk.chat.model;

/* loaded from: classes6.dex */
public final class ExchangeMediaContentKt {
    public static final boolean isGroupPFPType(ExchangeMediaContent exchangeMediaContent) {
        if (exchangeMediaContent != null) {
            int i = exchangeMediaContent.type;
            if (i == 11602 || i == 11105 || i == 11104) {
                return true;
            }
            return false;
        }
        return false;
    }
}
