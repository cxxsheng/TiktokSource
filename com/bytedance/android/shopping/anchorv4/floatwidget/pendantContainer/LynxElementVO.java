package com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer;

import X.C319930CZg;
import X.C329250Coi;
import X.C333090Cuu;
import X.C357840Dtj;
import com.bytedance.android.shopping.anchorv4.dto.ConfigModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.State;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LynxElementVO implements Serializable {
    public final Integer bottomMargin;
    public final ConfigModel config;
    public final PendantGravity gravity;
    public final C319930CZg height;
    public final Integer leftMargin;
    public final Map<String, Object> location;
    public final String lynxId;
    public final String megaData;
    public final Map<String, Object> queryData;
    public int reactBottomMargin;
    public int reactLeftMargin;
    public int reactRightMargin;
    public int reactTopMargin;
    public final Integer rightMarin;
    public final String schema;
    public State state;
    public final Integer topMargin;
    public final C319930CZg width;

    public final LynxElementVO copy(String str, String str2, Map<String, ? extends Object> map, C319930CZg c319930CZg, C319930CZg c319930CZg2, String str3, Integer num, Integer num2, Integer num3, Integer num4, Map<String, ? extends Object> map2, PendantGravity pendantGravity, ConfigModel configModel, int i, int i2, int i3, int i4, State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new LynxElementVO(str, str2, map, c319930CZg, c319930CZg2, str3, num, num2, num3, num4, map2, pendantGravity, configModel, i, i2, i3, i4, state);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxElementVO)) {
            return false;
        }
        LynxElementVO lynxElementVO = (LynxElementVO) obj;
        return Intrinsics.areEqual(this.schema, lynxElementVO.schema) && Intrinsics.areEqual(this.megaData, lynxElementVO.megaData) && Intrinsics.areEqual(this.queryData, lynxElementVO.queryData) && Intrinsics.areEqual(this.width, lynxElementVO.width) && Intrinsics.areEqual(this.height, lynxElementVO.height) && Intrinsics.areEqual(this.lynxId, lynxElementVO.lynxId) && Intrinsics.areEqual(this.bottomMargin, lynxElementVO.bottomMargin) && Intrinsics.areEqual(this.leftMargin, lynxElementVO.leftMargin) && Intrinsics.areEqual(this.rightMarin, lynxElementVO.rightMarin) && Intrinsics.areEqual(this.topMargin, lynxElementVO.topMargin) && Intrinsics.areEqual(this.location, lynxElementVO.location) && this.gravity == lynxElementVO.gravity && Intrinsics.areEqual(this.config, lynxElementVO.config) && this.reactBottomMargin == lynxElementVO.reactBottomMargin && this.reactLeftMargin == lynxElementVO.reactLeftMargin && this.reactRightMargin == lynxElementVO.reactRightMargin && this.reactTopMargin == lynxElementVO.reactTopMargin && this.state == lynxElementVO.state;
    }

    public int hashCode() {
        String str = this.schema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.megaData;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.queryData;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        C319930CZg c319930CZg = this.width;
        int iHashCode4 = (iHashCode3 + (c319930CZg == null ? 0 : c319930CZg.hashCode())) * 31;
        C319930CZg c319930CZg2 = this.height;
        int iHashCode5 = (iHashCode4 + (c319930CZg2 == null ? 0 : c319930CZg2.hashCode())) * 31;
        String str3 = this.lynxId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.bottomMargin;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.leftMargin;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.rightMarin;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.topMargin;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Map<String, Object> map2 = this.location;
        int iHashCode11 = (iHashCode10 + (map2 == null ? 0 : map2.hashCode())) * 31;
        PendantGravity pendantGravity = this.gravity;
        int iHashCode12 = (iHashCode11 + (pendantGravity == null ? 0 : pendantGravity.hashCode())) * 31;
        ConfigModel configModel = this.config;
        return ((((((((((iHashCode12 + (configModel != null ? configModel.hashCode() : 0)) * 31) + this.reactBottomMargin) * 31) + this.reactLeftMargin) * 31) + this.reactRightMargin) * 31) + this.reactTopMargin) * 31) + this.state.hashCode();
    }

    public String toString() {
        return "LynxElementVO(schema=" + this.schema + ", megaData=" + this.megaData + ", queryData=" + this.queryData + ", width=" + this.width + ", height=" + this.height + ", lynxId=" + this.lynxId + ", bottomMargin=" + this.bottomMargin + ", leftMargin=" + this.leftMargin + ", rightMarin=" + this.rightMarin + ", topMargin=" + this.topMargin + ", location=" + this.location + ", gravity=" + this.gravity + ", config=" + this.config + ", reactBottomMargin=" + this.reactBottomMargin + ", reactLeftMargin=" + this.reactLeftMargin + ", reactRightMargin=" + this.reactRightMargin + ", reactTopMargin=" + this.reactTopMargin + ", state=" + this.state + ')';
    }

    public final ConfigModel getConfig() {
        return this.config;
    }

    public final PendantGravity getGravity() {
        return this.gravity;
    }

    public final C319930CZg getHeight() {
        return this.height;
    }

    public final Map<String, Object> getLocation() {
        return this.location;
    }

    public final String getLynxId() {
        return this.lynxId;
    }

    public final String getMegaData() {
        return this.megaData;
    }

    public final Map<String, Object> getQueryData() {
        return this.queryData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final State getState() {
        return this.state;
    }

    public final C319930CZg getWidth() {
        return this.width;
    }

    public final int getUseBottomMargin() {
        int iLIZIZ;
        Integer num = this.bottomMargin;
        if (num != null) {
            iLIZIZ = C357840Dtj.LIZIZ(num);
        } else {
            iLIZIZ = 0;
        }
        return iLIZIZ + this.reactBottomMargin;
    }

    public final int getUseLeftMargin() {
        int iLIZIZ;
        Integer num = this.leftMargin;
        if (num != null) {
            iLIZIZ = C357840Dtj.LIZIZ(num);
        } else {
            iLIZIZ = 0;
        }
        return iLIZIZ + this.reactLeftMargin;
    }

    public final int getUseRightMargin() {
        int iLIZIZ;
        Integer num = this.rightMarin;
        if (num != null) {
            iLIZIZ = C357840Dtj.LIZIZ(num);
        } else {
            iLIZIZ = 0;
        }
        return iLIZIZ + this.reactRightMargin;
    }

    public final int getUseTopMargin() {
        int iLIZIZ;
        Integer num = this.topMargin;
        if (num != null) {
            iLIZIZ = C357840Dtj.LIZIZ(num);
        } else {
            iLIZIZ = 0;
        }
        return iLIZIZ + this.reactTopMargin;
    }

    public LynxElementVO() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, State.NORMAL);
    }

    public final void setState(State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.state = state;
    }

    public final void updateReactMargin(C333090Cuu rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        PendantGravity pendantGravity = this.gravity;
        if (pendantGravity != null) {
            int i = C329250Coi.LIZ[pendantGravity.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.reactTopMargin = (int) rect.LIZ;
                            this.reactLeftMargin = (int) rect.LIZJ;
                            return;
                        }
                        return;
                    }
                    this.reactBottomMargin = (int) rect.LIZIZ;
                    this.reactRightMargin = (int) rect.LIZLLL;
                    return;
                }
                this.reactTopMargin = (int) rect.LIZ;
                this.reactRightMargin = (int) rect.LIZLLL;
                return;
            }
            this.reactBottomMargin = (int) rect.LIZIZ;
            this.reactLeftMargin = (int) rect.LIZJ;
        }
    }

    public LynxElementVO(String str, String str2, Map<String, ? extends Object> map, C319930CZg c319930CZg, C319930CZg c319930CZg2, String str3, Integer num, Integer num2, Integer num3, Integer num4, Map<String, ? extends Object> map2, PendantGravity pendantGravity, ConfigModel configModel, int i, int i2, int i3, int i4, State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.schema = str;
        this.megaData = str2;
        this.queryData = map;
        this.width = c319930CZg;
        this.height = c319930CZg2;
        this.lynxId = str3;
        this.bottomMargin = num;
        this.leftMargin = num2;
        this.rightMarin = num3;
        this.topMargin = num4;
        this.location = map2;
        this.gravity = pendantGravity;
        this.config = configModel;
        this.reactBottomMargin = i;
        this.reactLeftMargin = i2;
        this.reactRightMargin = i3;
        this.reactTopMargin = i4;
        this.state = state;
    }
}
