package com.ss.android.ugc.aweme.national_task_api;

import X.C19E6;
import X.C19X2;
import X.C20283214Hz;
import X.C21595219Wp;
import X.C21595619Wt;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.ss.android.ugc.aweme.national_task_impl.flybox.FlyBoxFloatView;
import com.ss.android.ugc.aweme.national_task_impl.presenter.MissionVideoVisitPresenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes22.dex */
public interface ICommerceNationalTaskService {
    void LIZ();

    void LIZIZ(String str, HashMap<String, String> map);

    boolean LIZJ(String str);

    Pair<String, String> LIZLLL();

    FlyBoxFloatView LJ(Context context, String str, String str2);

    void LJFF(C19E6 c19e6, C20283214Hz c20283214Hz);

    void LJI(String str);

    void LJII(String str);

    C21595619Wt LJIIIIZZ(String str, String str2);

    C21595219Wp LJIIIZ(String str, String str2);

    boolean LJIIJ(String str);

    void LJIIJJI(Pair<String, String> pair);

    void LJIIL(Map<String, String> map);

    void LJIILIIL(LifecycleObserver lifecycleObserver);

    String LJIILJJIL();

    void LJIILL();

    boolean LJIILLIIL(String str);

    MissionVideoVisitPresenter LJIIZILJ(String str, String str2, boolean z);

    String LJIJ(int i);

    void LJIJI(FragmentActivity fragmentActivity);

    C21595619Wt LJIJJ(Bundle bundle, Lifecycle lifecycle);

    void LJIJJLI();

    boolean LJIL();

    void LJJ();

    void LJJI(int i, Intent intent, FragmentActivity fragmentActivity);

    void LJJIFFI();

    void LJJII();

    void LJJIII();

    void LJJIIJ(String str);

    void checkLongLinkTask();

    void onDispatchTouchEvent(C19X2 c19x2, MotionEvent motionEvent);

    void setPageType(Integer num, String str);
}
