package com.bytedance.ug.sdk.luckycat.api.depend;

import X.C0WGM;
import X.C1144150flq;
import X.C1144160flr;
import X.C1144170fls;
import X.InterfaceC1144180flt;
import X.InterfaceC1144190flu;
import X.InterfaceC1144200flv;
import X.InterfaceC1144290fm4;
import X.InterfaceC1156830g6I;
import X.InterfaceC824670WGo;
import android.app.Activity;
import android.content.Context;

/* loaded from: classes19.dex */
public interface ILuckyCatUIConfig {
    InterfaceC1156830g6I getErrorView(Context context);

    C0WGM getInviteCodeDialog(Activity activity);

    InterfaceC1144190flu getInviteCodeRecognitionDialog(Activity activity);

    InterfaceC824670WGo getPopUpDialog(Activity activity);

    InterfaceC1144290fm4 getProfitRemindDialog(Activity activity);

    Class<?> getRedPacketActivity();

    InterfaceC1144180flt getRedPacketDialog(Activity activity);

    boolean showActionSheet(C1144160flr c1144160flr, InterfaceC1144200flv interfaceC1144200flv);

    boolean showDialog(C1144170fls c1144170fls);

    void showRewardToast(Context context, C1144150flq c1144150flq);

    void showToast(Context context, String str);
}
