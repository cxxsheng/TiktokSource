package com.bytedance.ies.xbridge.ui.model;

import X.C1501590p4M;
import com.bytedance.ies.xbridge.model.results.XBaseResultModel;

/* loaded from: classes26.dex */
public final class XShowActionSheetResultModel extends XBaseResultModel {
    public static final /* synthetic */ int LIZJ = 0;
    public ResultAction LIZ;
    public C1501590p4M LIZIZ;

    public enum ResultAction {
        SELECT("select"),
        DISMISS("dismiss");

        public final String action;

        public final String getAction() {
            return this.action;
        }

        ResultAction(String str) {
            this.action = str;
        }
    }
}
