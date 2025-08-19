package com.ss.ugc.android.editor.base.functions;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes10.dex */
public class FuncBarSettingsModel {

    @SerializedName("function_item_tree")
    public FunctionItemModel functionItemTree;

    @SerializedName("is_settings_enable")
    public boolean isSettingsEnable;

    public final FunctionItemModel getFunctionItemTree() {
        return this.functionItemTree;
    }

    public final boolean isSettingsEnable() {
        return this.isSettingsEnable;
    }

    public final void setFunctionItemTree(FunctionItemModel functionItemModel) {
        this.functionItemTree = functionItemModel;
    }

    public final void setSettingsEnable(boolean z) {
        this.isSettingsEnable = z;
    }
}
