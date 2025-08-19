package com.bytedance.ies.ugc.aweme.hangout.feed.bean;

import X.InterfaceC1331780keT;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CardListResponse extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("card_list")
    public final List<Aweme> cardList;

    @SerializedName("log_pb")
    public final LogPbBean logPb;
    public String requestId;

    public final CardListResponse copy(List<? extends Aweme> list, LogPbBean logPbBean) {
        return new CardListResponse(list, logPbBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardListResponse)) {
            return false;
        }
        CardListResponse cardListResponse = (CardListResponse) obj;
        return Intrinsics.areEqual(this.cardList, cardListResponse.cardList) && Intrinsics.areEqual(this.logPb, cardListResponse.logPb);
    }

    public int hashCode() {
        List<Aweme> list = this.cardList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        LogPbBean logPbBean = this.logPb;
        return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardListResponse(cardList=");
        sb.append(this.cardList);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getCardList() {
        return this.cardList;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public CardListResponse() {
        this(null, null);
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        String imprId;
        if (this.requestId.length() == 0) {
            LogPbBean logPbBean = this.logPb;
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            } else {
                imprId = null;
            }
            setRequestId(imprId);
        }
        return this.requestId;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        if (str == null) {
            str = "";
        }
        this.requestId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CardListResponse(List<? extends Aweme> list, LogPbBean logPbBean) {
        this.cardList = list;
        this.logPb = logPbBean;
        this.requestId = "";
    }
}
