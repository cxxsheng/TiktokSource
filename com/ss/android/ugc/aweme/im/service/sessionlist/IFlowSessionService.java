package com.ss.android.ugc.aweme.im.service.sessionlist;

import X.C2249531CuS;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public interface IFlowSessionService extends IBusinessSessionProxy {
    public static final C2249531CuS Companion = new Object() { // from class: X.1CuS
    };

    boolean disableShowPush(Activity activity);

    List<BaseCellModel> getFlowCellList();

    void handleClick(String str, BaseCellModel baseCellModel, BaseCellModel.ClickActionModel clickActionModel, int i, boolean z, Function1<? super Bundle, Unit> function1);

    void setBottomSheetDialogTheme(int i);
}
