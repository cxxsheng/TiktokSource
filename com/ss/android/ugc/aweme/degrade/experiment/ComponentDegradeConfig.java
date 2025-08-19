package com.ss.android.ugc.aweme.degrade.experiment;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ComponentDegradeConfig {

    @SerializedName("delay_to_focus_list")
    public String[] delayToWindowFocusList = new String[0];

    @SerializedName("delay_to_first_frame_list")
    public String[] delayToRenderFirstFrameList = new String[0];

    @SerializedName("delay_to_windowfocus_method_list")
    public String[] delayToWindowFocusComponentMethodList = new String[0];

    @SerializedName("degrade_component_method_list")
    public String[] degradeComponentMethodList = new String[0];

    @SerializedName("spread_run_method_list")
    public String[] spreadRunMethodList = new String[0];

    @SerializedName("spread_type")
    public int spreadType = 2;

    public final String[] getDegradeComponentMethodList() {
        return this.degradeComponentMethodList;
    }

    public final String[] getDelayToRenderFirstFrameList() {
        return this.delayToRenderFirstFrameList;
    }

    public final String[] getDelayToWindowFocusComponentMethodList() {
        return this.delayToWindowFocusComponentMethodList;
    }

    public final String[] getDelayToWindowFocusList() {
        return this.delayToWindowFocusList;
    }

    public final String[] getSpreadRunMethodList() {
        return this.spreadRunMethodList;
    }

    public final int getSpreadType() {
        return this.spreadType;
    }

    public final void setSpreadType(int i) {
        this.spreadType = i;
    }

    public final void setDegradeComponentMethodList(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.degradeComponentMethodList = strArr;
    }

    public final void setDelayToRenderFirstFrameList(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.delayToRenderFirstFrameList = strArr;
    }

    public final void setDelayToWindowFocusComponentMethodList(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.delayToWindowFocusComponentMethodList = strArr;
    }

    public final void setDelayToWindowFocusList(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.delayToWindowFocusList = strArr;
    }

    public final void setSpreadRunMethodList(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.spreadRunMethodList = strArr;
    }
}
