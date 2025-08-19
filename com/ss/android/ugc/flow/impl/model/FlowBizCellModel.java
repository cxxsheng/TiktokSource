package com.ss.android.ugc.flow.impl.model;

import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class FlowBizCellModel extends BaseCellModel implements Serializable {
    public FlowBizCellModel() {
        this(0, "", "", null, null);
    }

    public FlowBizCellModel(Integer num, String str, String str2, Long l, BaseCellModel.ABSItemObserver aBSItemObserver) {
        super(num, str, str2, l, aBSItemObserver);
    }
}
