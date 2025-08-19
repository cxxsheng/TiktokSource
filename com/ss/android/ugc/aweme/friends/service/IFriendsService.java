package com.ss.android.ugc.aweme.friends.service;

import X.C0XMA;
import X.C10W0;
import X.C10YA;
import X.C10YY;
import X.InterfaceC19302810Wx;
import X.InterfaceC19319810bR;
import X.InterfaceC19321910bm;
import X.InterfaceC19333410dd;
import X.InterfaceC19391610n1;
import X.InterfaceC19392010n5;
import X.InterfaceC19393110nG;
import X.InterfaceC194728110h;
import X.InterfaceC381930ErU;
import X.InterfaceC398340Fcr;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.friends.AddFriendsPageParams;
import com.ss.android.ugc.aweme.friends.model.CancelFollowParams;
import com.ss.android.ugc.aweme.friends.model.RecommendReasonRevealParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendTemplateStruct;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes33.dex */
public interface IFriendsService {
    void LIZ(String str, String str2, String str3, String str4, String str5);

    int LIZIZ();

    void LIZJ(CancelFollowParams cancelFollowParams);

    Fragment LIZLLL(Bundle bundle);

    PublishCallback LJ();

    View LJFF(ViewGroup viewGroup);

    InterfaceC19333410dd LJI(FragmentActivity fragmentActivity, boolean z);

    void LJII();

    InterfaceC19321910bm LJIIIIZZ();

    Intent LJIIIZ(Context context);

    InterfaceC398340Fcr LJIIJ(ViewModelProvider viewModelProvider);

    void LJIIJJI(Function0<Unit> function0);

    InterfaceC19391610n1 LJIIL();

    InterfaceC19302810Wx LJIILIIL();

    Intent LJIILJJIL(Context context, AddFriendsPageParams addFriendsPageParams);

    View LJIILL(Context context, AttributeSet attributeSet, int i, int i2, C0XMA c0xma, boolean z);

    C10YY LJIILLIIL();

    MateObdCardInsertState LJIIZILJ(int i, Function2 function2, boolean z);

    Observable LJIJ(int i, int i2, Integer num, boolean z);

    LinearLayout LJIJI(FragmentActivity fragmentActivity, LinearLayout linearLayout, InterfaceC19333410dd interfaceC19333410dd);

    InterfaceC19319810bR LJIJJ();

    String LJIJJLI(RecommendTemplateStruct recommendTemplateStruct, String str, RecommendReasonData recommendReasonData, RecommendReasonRevealParams recommendReasonRevealParams);

    InterfaceC19392010n5 LJIL();

    int LJJ();

    InterfaceC19393110nG LJJI(User user, LifecycleOwner lifecycleOwner, Context context, View view, boolean z);

    Fragment LJJIFFI(Bundle bundle);

    void LJJII(int i, Activity activity);

    Observable<C10W0> LJJIII(String str, boolean z);

    String LJJIIJ(User user);

    InterfaceC194728110h LJJIIJZLJL();

    boolean LJJIIZ(Fragment fragment);

    InterfaceC381930ErU LJJIIZI();

    void LJJIJ(Context context, C10YA c10ya, User user);

    Fragment LJJIJIIJI();

    void LJJIJIIJIL(Fragment fragment);

    List<Object> getRouteInterceptors();
}
