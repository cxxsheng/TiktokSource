package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchLiveStruct implements Serializable {
    public transient List commodityList = new ArrayList();
    public int dataSource;

    @SerializedName("lives")
    public Aweme liveAweme;
    public LogPbBean logPbBean;
    public transient int rank;

    @SerializedName("replay")
    public Aweme replayAweme;
    public transient String resultSource;
    public transient String rid;
    public transient Object searchExtraInAweme;

    @SerializedName("user")
    public SearchLiveUserStruct searchLiveUserStruct;
    public transient String title;

    @SerializedName("type")
    public int type;

    @SerializedName("ui_control_info")
    public SearchLiveUiConfig uiControlInfo;

    public int getDataSource() {
        return this.dataSource;
    }

    public Aweme getLiveAweme() {
        return this.liveAweme;
    }

    public LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public Aweme getReplayAweme() {
        return this.replayAweme;
    }

    public SearchLiveUserStruct getSearchLiveUserStruct() {
        return this.searchLiveUserStruct;
    }

    public int getType() {
        return this.type;
    }

    public SearchLiveUiConfig getUiControlInfo() {
        return this.uiControlInfo;
    }

    public boolean isSearchLiveCrad() {
        int i = this.type;
        if (i == 1 || i == 7 || i == 8) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.type * 31;
        Aweme aweme = this.liveAweme;
        int iHashCode5 = 0;
        if (aweme != null) {
            iHashCode = aweme.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 31;
        Aweme aweme2 = this.replayAweme;
        if (aweme2 != null) {
            iHashCode2 = aweme2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (((i2 + iHashCode2) * 31) + this.dataSource) * 31;
        String str = this.title;
        if (str != null) {
            iHashCode3 = str.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i4 = (i3 + iHashCode3) * 31;
        List list = this.commodityList;
        if (list != null) {
            iHashCode4 = list.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i5 = (i4 + iHashCode4) * 31;
        SearchLiveUserStruct searchLiveUserStruct = this.searchLiveUserStruct;
        if (searchLiveUserStruct != null) {
            iHashCode5 = searchLiveUserStruct.hashCode();
        }
        return i5 + iHashCode5;
    }

    public void setDataSource(int i) {
        this.dataSource = i;
    }

    public void setLiveAweme(Aweme aweme) {
        this.liveAweme = aweme;
    }

    public void setLogPbBean(LogPbBean logPbBean) {
        this.logPbBean = logPbBean;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUiControlInfo(SearchLiveUiConfig searchLiveUiConfig) {
        this.uiControlInfo = searchLiveUiConfig;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchLiveStruct)) {
            return false;
        }
        SearchLiveStruct searchLiveStruct = (SearchLiveStruct) obj;
        if (equals(Integer.valueOf(this.type), Integer.valueOf(searchLiveStruct.type)) && equals(Integer.valueOf(this.dataSource), Integer.valueOf(searchLiveStruct.dataSource)) && equals(this.liveAweme, searchLiveStruct.liveAweme) && equals(this.replayAweme, searchLiveStruct.replayAweme) && equals(this.searchLiveUserStruct, searchLiveStruct.searchLiveUserStruct) && equals(this.title, searchLiveStruct.title) && equals(this.commodityList, searchLiveStruct.commodityList)) {
            return true;
        }
        return false;
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
