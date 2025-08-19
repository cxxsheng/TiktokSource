package com.ss.android.ugc.aweme.account.service;

import X.C0VL0;
import X.C0VQK;
import X.C0VU8;
import X.C0VU9;
import X.C14NY;
import X.C19927412rF;
import X.C801390VPa;
import X.C801500VPl;
import X.C801630VPy;
import X.C809310ViA;
import X.InterfaceC801350VOw;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.account.callback.OnCountryCodeChangeListener;
import com.ss.android.ugc.aweme.account.model.SubAccountCallbackType;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler;
import com.ss.android.ugc.aweme.im.PushType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public interface ILoginService {
    void LIZ(String str, String str2);

    void LIZIZ(Context context, C801500VPl c801500VPl, Bundle bundle, C0VQK c0vqk);

    void LIZJ(IAccountService.LoginParam loginParam);

    void LIZLLL(String str, FragmentActivity fragmentActivity, WeakHandler weakHandler);

    void LJ(URI uri, long j);

    List<C801390VPa> LJFF();

    void LJI(Activity activity, List<String> list, OnCountryCodeChangeListener onCountryCodeChangeListener);

    void LJII(String str, String str2);

    void LJIIIIZZ(LifecycleOwner lifecycleOwner, IAccountSwitchRestartHandler.SwitchFrom switchFrom, IAccountSwitchRestartHandler iAccountSwitchRestartHandler);

    void LJIIIZ(Activity activity, C809310ViA c809310ViA, C0VQK c0vqk);

    InterfaceC801350VOw LJIIJ();

    void LJIIJJI(Activity activity, boolean z, List<String> list, String str, Function2<SubAccountCallbackType, Map<String, Object>, Unit> function2);

    void LJIIL(PushType pushType);

    void LJIILIIL();

    List LJIILJJIL();

    void LJIILL(Uri uri);

    void LJIILLIIL(String str, String str2, C0VU8 c0vu8);

    boolean LJIIZILJ(Uri uri, PushType pushType);

    boolean LJIJ(Context context);

    void LJIJI(String str);

    String LJIJJ(boolean z);

    boolean LJIJJLI(String str);

    void LJIL(C801500VPl c801500VPl, Bundle bundle, C19927412rF c19927412rF);

    void LJJ(Context context, String str, ArrayList<Pair<String, String>> arrayList, C801630VPy c801630VPy);

    void LJJI(String str);

    void LJJIFFI(Activity activity, String str, String str2);

    void LJJII(String str, Function1<Boolean, Unit> function1);

    void LJJIII(User user, String str);

    void LJJIIJ(Context context, JSONObject jSONObject);

    List<JSONObject> LJJIIJZLJL();

    String LJJIIZ();

    void LJJIIZI(String str, String str2, String str3);

    boolean LJJIJ();

    void LJJIJIIJI(boolean z);

    void LJJIJIIJIL(String str, C0VU9 c0vu9);

    void LJJIJIL(C0VL0 c0vl0);

    void LJJIJL(FragmentActivity fragmentActivity, String str);

    void LJJIJLIJ(IAccountService.LoginParam loginParam, C801390VPa c801390VPa);

    void LJJIL(String str, Pair<Float, Float> pair, Bitmap bitmap);

    BaseLoginService LJJIZ();

    void LJJJ(Context context, JSONObject jSONObject);

    boolean LJJJI(Activity activity);

    boolean LJJJIL(Uri uri);

    String LJJJJ(String str);

    String LJJJJI();

    void LJJJJIZL(int i);

    void LJJJJJ(C0VL0 c0vl0);

    void LJJJJJL(Context context);

    void LJJJJL(JSONObject jSONObject, C14NY c14ny);

    void LJJJJLI(Bundle bundle);

    boolean LJJJJLL();

    void LJJJJZ();

    void logout(String str, String str2);

    void showLoginAndRegisterView(IAccountService.LoginParam loginParam);
}
