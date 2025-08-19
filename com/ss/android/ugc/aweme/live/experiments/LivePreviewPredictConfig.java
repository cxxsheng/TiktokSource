package com.ss.android.ugc.aweme.live.experiments;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes16.dex */
public final class LivePreviewPredictConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_bind_predict")
    public boolean enableBindPredict;

    @SerializedName("enable_loadmore_predict")
    public boolean enableLoadmorePredict;

    @SerializedName("enable_prepage_selected_predict")
    public boolean enablePrepageSelectedPredict;

    @SerializedName("loadmore_predict_enable_enter_from_list")
    public List<String> enableTabNameListForLoadmore = CollectionsKt__CollectionsJVMKt.listOf("homepage_hot");

    @SerializedName("bind_enable_enter_from_list")
    public List<String> enableTabNameListForBind = CollectionsKt__CollectionsJVMKt.listOf("homepage_hot");

    @SerializedName("prepage_selected_predict_enable_enter_from_list")
    public List<String> enableTabNameListForPrepageSelected = CollectionsKt__CollectionsJVMKt.listOf("homepage_hot");

    @SerializedName("check_position")
    public int checkPosition = 3;

    public final int getCheckPosition() {
        return this.checkPosition;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableBindPredict() {
        return this.enableBindPredict;
    }

    public final boolean getEnableLoadmorePredict() {
        return this.enableLoadmorePredict;
    }

    public final boolean getEnablePrepageSelectedPredict() {
        return this.enablePrepageSelectedPredict;
    }

    public final List<String> getEnableTabNameListForBind() {
        return this.enableTabNameListForBind;
    }

    public final List<String> getEnableTabNameListForLoadmore() {
        return this.enableTabNameListForLoadmore;
    }

    public final List<String> getEnableTabNameListForPrepageSelected() {
        return this.enableTabNameListForPrepageSelected;
    }

    public final void setCheckPosition(int i) {
        this.checkPosition = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableBindPredict(boolean z) {
        this.enableBindPredict = z;
    }

    public final void setEnableLoadmorePredict(boolean z) {
        this.enableLoadmorePredict = z;
    }

    public final void setEnablePrepageSelectedPredict(boolean z) {
        this.enablePrepageSelectedPredict = z;
    }

    public final void setEnableTabNameListForBind(List<String> list) {
        this.enableTabNameListForBind = list;
    }

    public final void setEnableTabNameListForLoadmore(List<String> list) {
        this.enableTabNameListForLoadmore = list;
    }

    public final void setEnableTabNameListForPrepageSelected(List<String> list) {
        this.enableTabNameListForPrepageSelected = list;
    }
}
