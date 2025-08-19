package com.ss.android.ugc.aweme.im.service;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes44.dex */
public interface INotificationManager {
    boolean LIZLLL();

    boolean LJFF();

    boolean LJI();

    boolean LJII(Activity activity);

    boolean LJIIIIZZ(Activity activity);

    boolean LJIIIZ(Activity activity);

    void LJIIJ();

    void LJIIJJI(Integer num);

    boolean LJIIL(Activity activity);

    boolean LJIILIIL(Activity activity);

    void LJIILJJIL(boolean z);

    void LJIILL(Integer num);

    void LJIILLIIL();

    boolean LJIIZILJ(Activity activity);

    void LJIJ(Integer num);

    void LJIJI(boolean z);

    void LJIJJ(boolean z);

    ViewGroup LJIJJLI(Activity activity, DialogInterface.OnDismissListener onDismissListener);

    void LJIL(Integer num);

    boolean LJJ();

    void LJJI(int i);

    boolean LJJIFFI();

    boolean LJJII(Activity activity);

    boolean LJJIII(Activity activity);

    boolean LJJIIJ();

    boolean LJJIIJZLJL();

    void LJJIIZ();

    void LJJIIZI(boolean z);

    boolean LJJIJ();

    void LJJIJIIJI(Integer num);

    void LJJIJIIJIL();

    void LJJIJIL(FragmentActivity fragmentActivity);

    int LJJIJL();

    void LJJIJLIJ(boolean z);

    boolean LJJIL(Activity activity);

    void LJJIZ(int i, FragmentActivity fragmentActivity);

    boolean LJJJ(Activity activity, Boolean bool);

    void LJJJI(Integer num);

    boolean LJJJIL();

    boolean LJJJJ(Activity activity);

    boolean LJJJJI();

    void LJJJJIZL(Integer num);

    boolean LJJJJJ(Activity activity);

    void LJJJJJL(boolean z);

    boolean LJJJJL();

    void LJJJJLI();

    boolean LJJJJLL(Activity activity);

    boolean LJJJJZ();

    boolean LJJJJZI();

    boolean LJJJLIIL();

    boolean LJJJLL(Activity activity);

    Activity getCurrentActivity();

    boolean isInRedPacket(Activity activity);

    void onActivityCreated(Activity activity, Bundle bundle);

    void onActivityPaused(Activity activity);

    void onActivityResumed(Activity activity);
}
