package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import X.C410370FwG;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes20.dex */
public class PoiClassFilterOptionStruct implements Serializable {

    @SerializedName("default_index")
    public int defaultIndex;

    @SerializedName("search_nil_text")
    public PoiFilterOptionLessTipStruct emptyTipText;

    @SerializedName("filter_style")
    public int filterStyle;

    @SerializedName("search_less_text")
    public PoiFilterOptionLessTipStruct lessTipText;

    @SerializedName("items")
    public List<PoiOptionStruct> optionStructList;
    public boolean singleSelected;
    public String subTitle;

    @SerializedName("name")
    public String name = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("log_name")
    public String logName = "";

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isSingleSelected() {
        return this.singleSelected;
    }

    public PoiClassFilterOptionStruct copySelf() {
        PoiClassFilterOptionStruct poiClassFilterOptionStruct = new PoiClassFilterOptionStruct();
        poiClassFilterOptionStruct.name = this.name;
        poiClassFilterOptionStruct.subTitle = this.subTitle;
        poiClassFilterOptionStruct.defaultIndex = this.defaultIndex;
        poiClassFilterOptionStruct.title = this.title;
        poiClassFilterOptionStruct.logName = this.logName;
        poiClassFilterOptionStruct.filterStyle = this.filterStyle;
        poiClassFilterOptionStruct.emptyTipText = this.emptyTipText;
        poiClassFilterOptionStruct.lessTipText = this.lessTipText;
        if (!C410370FwG.LIZ(this.optionStructList)) {
            poiClassFilterOptionStruct.optionStructList = new ArrayList(this.optionStructList.size());
            for (int i = 0; i < this.optionStructList.size(); i++) {
                poiClassFilterOptionStruct.optionStructList.add(i, this.optionStructList.get(i).copySelf());
            }
        }
        return poiClassFilterOptionStruct;
    }

    public void setSingleSelected(boolean z) {
        this.singleSelected = z;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
