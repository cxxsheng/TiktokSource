package com.ss.android.ugc.aweme.feed.bottombtn.framework.service;

import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public interface IFeedBottomBtnAbility {
    CommonBtnBasicInfoStruct LIZ(Aweme aweme);

    void LIZIZ();

    void LIZJ(boolean z, BtnUnitType btnUnitType, Map<String, String> map);

    boolean isActivated();

    boolean isShowing();

    void showBtn(Function1<? super BtnShowResult, Unit> function1);
}
