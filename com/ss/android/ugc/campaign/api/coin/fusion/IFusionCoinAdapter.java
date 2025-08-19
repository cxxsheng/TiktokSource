package com.ss.android.ugc.campaign.api.coin.fusion;

import X.C1107600eot;
import X.C1107670ep0;
import android.content.Context;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public interface IFusionCoinAdapter {
    void activePendant(Function1<? super Boolean, Unit> function1);

    void closePendant();

    void dealCoinConf(C1107600eot c1107600eot, C1107670ep0 c1107670ep0);

    void doOriginClick(Context context);

    void doneTask(boolean z, Function1<? super FusionCoinAdapterBean, Unit> function1);

    List<String> getAvoidCountVideoList();

    Pair<Float, Float> getNowPositionXY();

    List<String> getPageList();

    void notifyPositionChange(float f, float f2);

    void openSchemaDialog(String str);

    void reportOldPendantClickEvent(boolean z, Object obj);

    void reportOldPendantShowEvent(boolean z, Object obj);

    void reportSubPendantClickEvent(String str);

    void reportSubPendantShowEvent(String str);

    void requestPendantData(Function1<? super FusionCoinAdapterBean, Unit> function1);

    void setNotActivate(boolean z);

    void updatePendantData(Object obj, Function1<? super FusionCoinAdapterBean, Unit> function1);
}
