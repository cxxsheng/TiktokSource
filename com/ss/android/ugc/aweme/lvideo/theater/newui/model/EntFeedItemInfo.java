package com.ss.android.ugc.aweme.lvideo.theater.newui.model;

import X.C09G7;
import X.C2323521FqV;
import X.C2323531FqW;
import X.C2383509Fm;
import X.C2383909Fq;
import X.InterfaceC2383809Fp;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.lvideo.theater.model.LynxCardSchema;
import com.ss.android.ugc.aweme.lvideo.theater.model.LynxInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.TopicCardAppointStruct;

/* loaded from: classes45.dex */
public final class EntFeedItemInfo implements InterfaceC2383809Fp {

    @SerializedName("type")
    public Integer _type;

    @SerializedName("appoint_info")
    public TopicCardAppointStruct appointInfo;

    @SerializedName("aweme_info")
    public Aweme aweme;

    @SerializedName("lynx_info")
    public LynxInfo lynxInfo;

    public final TopicCardAppointStruct getAppointInfo() {
        return this.appointInfo;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final LynxInfo getLynxInfo() {
        return this.lynxInfo;
    }

    public final EntFeedItemType getType() {
        C09G7 c09g7 = EntFeedItemType.Companion;
        Integer num = this._type;
        c09g7.getClass();
        if (num == null) {
            return EntFeedItemType.UNKNOWN;
        }
        EntFeedItemType entFeedItemType = EntFeedItemType.map.get(num);
        if (entFeedItemType != null) {
            return entFeedItemType;
        }
        return EntFeedItemType.UNKNOWN;
    }

    public final void setAppointInfo(TopicCardAppointStruct topicCardAppointStruct) {
        this.appointInfo = topicCardAppointStruct;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setLynxInfo(LynxInfo lynxInfo) {
        this.lynxInfo = lynxInfo;
    }

    public final InterfaceC2383809Fp convertTo(LogPbBean logPbBean) {
        int i = C2383909Fq.LIZ[getType().ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                LynxInfo lynxInfo = this.lynxInfo;
                if (lynxInfo != null && lynxInfo.getSchemaType() == LynxCardSchema.ANNIEX.getType()) {
                    return new C2323531FqW(this.lynxInfo);
                }
                return new C2323521FqV(this.lynxInfo);
            }
            return new C2383509Fm(getType(), this.aweme, this.appointInfo, logPbBean);
        }
        return new C2383509Fm(getType(), this.aweme, null, logPbBean, 4);
    }
}
