package com.ss.android.ugc.aweme.hotsoon.flame.api;

import X.C1070850drc;
import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.hotsoon.flame.module.LuckyMoneyModel;

/* loaded from: classes18.dex */
public interface IFlameProvideService {
    void requestViewAccessibilityEvent(View view, String str);

    void setFlamPendantBubbleStruct(C1070850drc c1070850drc);

    Dialog showFlameDialog(FragmentActivity fragmentActivity, LuckyMoneyModel luckyMoneyModel);
}
