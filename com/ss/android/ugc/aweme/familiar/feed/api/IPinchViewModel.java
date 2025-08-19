package com.ss.android.ugc.aweme.familiar.feed.api;

import X.C1363840lUB;
import X.C1655700t4v;
import X.C854520XXj;
import Y.AObjectS144S0100000_4;
import Y.AObjectS170S0100000_33;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pinch.bgplay.PinchBgPlayComponent;
import kotlin.Pair;
import kotlin.Triple;

/* loaded from: classes28.dex */
public interface IPinchViewModel {
    String Al();

    void B90(Aweme aweme);

    void Bg0(ChainLifecycleOwner chainLifecycleOwner, AObjectS170S0100000_33 aObjectS170S0100000_33);

    void CM0(Fragment fragment, Observer observer);

    void DB0(boolean z);

    void Da0(Fragment fragment, Observer observer);

    boolean Do0();

    void E80(int i, Aweme aweme);

    boolean EQ();

    void EX0(float f, Integer num);

    boolean Eg1();

    void FC0(LifecycleOwner lifecycleOwner, AObjectS170S0100000_33 aObjectS170S0100000_33);

    void FP();

    void Fg0();

    boolean G70();

    boolean GJ0();

    boolean HU0();

    void Hx();

    void IS(LifecycleOwner lifecycleOwner, Observer<Pair<Integer, Integer>> observer);

    void Ig1(C1655700t4v c1655700t4v);

    void Is();

    void JI0(String str);

    boolean JK(FragmentActivity fragmentActivity, Aweme aweme, String str, String str2);

    void JT0(String str);

    void Jg0(LifecycleOwner lifecycleOwner, Observer<Boolean> observer);

    void Jp();

    void KC(Fragment fragment, Observer observer);

    void KV0(PinchBgPlayComponent pinchBgPlayComponent);

    void L61(boolean z);

    boolean LC0(String str);

    void LM(boolean z);

    boolean MI();

    void MP(boolean z);

    void Md0(Observer<C1655700t4v> observer);

    void N01(boolean z);

    void NB(AObjectS144S0100000_4 aObjectS144S0100000_4);

    void NR(String str, boolean z);

    void Nj(Fragment fragment, AObjectS170S0100000_33 aObjectS170S0100000_33);

    void No0(boolean z);

    C1363840lUB OC0();

    void OG(boolean z);

    boolean OX();

    void PT0(Observer<C1655700t4v> observer);

    void QM(boolean z);

    void Qw();

    Pair<Integer, Integer> Rs0();

    String Ru();

    boolean Sf0();

    boolean Su(String str);

    void T81();

    void TI0(LifecycleOwner lifecycleOwner, Observer<Triple<Integer, Boolean, Float>> observer);

    void TM(Observer<Triple<Integer, Boolean, Float>> observer);

    void Th1();

    void Tx(boolean z);

    void UW(boolean z);

    void V30(LifecycleOwner lifecycleOwner, Observer<Boolean> observer);

    void VJ(boolean z);

    void Vy(float f, Integer num, boolean z);

    Bitmap We0();

    void Ws(LifecycleOwner lifecycleOwner, Observer<Boolean> observer);

    boolean XA0();

    boolean XL();

    boolean YM0();

    void Yq0(boolean z);

    void ZG0(Fragment fragment, AObjectS170S0100000_33 aObjectS170S0100000_33);

    void Zb0(boolean z);

    boolean Zj();

    void Zj1(Fragment fragment, AObjectS170S0100000_33 aObjectS170S0100000_33);

    void Zs0(Fragment fragment, AObjectS170S0100000_33 aObjectS170S0100000_33);

    Aweme bB();

    void bi0(String str, String str2, boolean z);

    boolean by0();

    void c4(Fragment fragment, Observer observer);

    boolean cB();

    void cE0(Fragment fragment, Observer observer);

    void cx(MotionEvent motionEvent);

    void fA();

    void ft0();

    void hB(boolean z);

    void hW(boolean z);

    void iE(Fragment fragment, Observer observer, boolean z);

    void iH0(C854520XXj c854520XXj);

    boolean iL();

    void io0();

    boolean isSelectedByGallery();

    void iw0();

    void kk1(LifecycleOwner lifecycleOwner, Observer<Pair<Boolean, String>> observer);

    void m20(String str);

    void mG0();

    void nE(Boolean bool);

    void oN0(Observer<Pair<Boolean, String>> observer);

    void oe1(Observer<Triple<String, String, Boolean>> observer);

    void ox0(Fragment fragment, AObjectS170S0100000_33 aObjectS170S0100000_33);

    void pI0();

    void pS(C1363840lUB c1363840lUB);

    String qX();

    void qX0(Aweme aweme);

    boolean qr();

    void r00(Integer num);

    void rM0(Pair<Integer, Integer> pair);

    boolean rU0();

    void rr0(Integer num, boolean z);

    boolean s30();

    void sV(LifecycleOwner lifecycleOwner, Observer<Boolean> observer);

    void setIsSelectedByGallery(boolean z);

    void sk0(Aweme aweme);

    void t20(boolean z);

    boolean t6();

    void tF0(Pair<Integer, Integer> pair);

    void tK(Fragment fragment, Observer observer);

    void tS(View view);

    void ta0(LifecycleOwner lifecycleOwner, Observer<Pair<String, Boolean>> observer);

    boolean tg0();

    boolean tk1();

    boolean uC();

    void uh1(boolean z);

    void vq(Pair<Boolean, String> pair);

    void vv(Observer<Pair<Boolean, String>> observer);

    void xA0(LifecycleOwner lifecycleOwner, Observer<Boolean> observer);

    boolean xJ0();

    void xe1(AObjectS170S0100000_33 aObjectS170S0100000_33);

    void y41(boolean z);

    Aweme y91();

    void yZ(String str);

    void ze1(Bitmap bitmap);
}
