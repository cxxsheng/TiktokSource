package com.ss.android.ugc.aweme.profile.service;

import X.C1292900jdl;
import X.InterfaceC1017920cUF;
import X.InterfaceC2261831DYc;
import X.InterfaceC2264051Dcm;
import X.InterfaceC540780L2r;
import android.app.Activity;
import android.content.Context;
import android.text.style.ReplacementSpan;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.profile.model.RankingInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;

/* loaded from: classes44.dex */
public interface IProfileDependentComponentService {
    Function1<Boolean, Unit> LIZ();

    InterfaceC2264051Dcm LIZIZ();

    void LIZJ(boolean z);

    void LIZLLL();

    boolean LJ(FragmentActivity fragmentActivity);

    InterfaceC2261831DYc LJI();

    Object LJII(String str, Class cls, C1292900jdl c1292900jdl, boolean z, String str2);

    RecyclerView LJIIIIZZ(RecyclerView recyclerView, InterfaceC1017920cUF interfaceC1017920cUF);

    String LJIIIZ(String str);

    boolean LJIIJ();

    boolean LJIIJJI(String str);

    void LJIIL(Context context, User user);

    ReplacementSpan LJIILIIL(RankingInfo rankingInfo);

    Function5<Activity, Fragment, Integer, String, String, Unit> LJIILJJIL();

    boolean LJIILL();

    void LJIILLIIL(AwemeRawAd awemeRawAd);

    Postprocessor LJIIZILJ(float f);

    InterfaceC540780L2r bridgeService();
}
