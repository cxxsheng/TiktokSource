package com.ss.android.ugc.aweme.api.popview;

import X.C2243481Ckh;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import java.util.Map;

/* loaded from: classes21.dex */
public interface IDynamicPopViewHandler {
    Map<String, String> LLIIZ();

    boolean LLIL(DynamicPopViewDialogStyle dynamicPopViewDialogStyle, C2243481Ckh c2243481Ckh);

    void LLILII(C2243481Ckh c2243481Ckh);

    boolean LLILIL(C2243481Ckh c2243481Ckh);

    void LLILL(C2243481Ckh c2243481Ckh);

    void LLILLIZIL(C2243481Ckh c2243481Ckh, PopViewCloseType popViewCloseType);

    void LLILLJJLI(C2243481Ckh c2243481Ckh);

    void LLILLL(C2243481Ckh c2243481Ckh);

    String getBusinessId();

    Map<String, String> getExtraMobParams();
}
