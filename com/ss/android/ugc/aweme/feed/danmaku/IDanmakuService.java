package com.ss.android.ugc.aweme.feed.danmaku;

import X.C0X9C;
import X.C1025120cfr;
import X.C847920X7z;
import X.C849410XDs;
import X.InterfaceC2038207rt;
import X.InterfaceC2232808iB;
import X.InterfaceC2311808uv;
import X.InterfaceC831630Wd4;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import io.reactivex.Single;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes14.dex */
public interface IDanmakuService {
    public static final Companion LIZ = Companion.$$INSTANCE;

    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static IDanmakuService getInstance() {
            return IDanmakuService.LIZ.getInstance();
        }
    }

    void F();

    boolean G(Aweme aweme);

    MutableStateFlow H();

    void I(FragmentActivity fragmentActivity, Aweme aweme, String str, String str2, String str3, Function0<Unit> function0);

    boolean J(String str, String str2);

    CharSequence K(long j, Aweme aweme);

    boolean L(String str);

    boolean M();

    InterfaceC2232808iB N(C0X9C c0x9c);

    boolean O();

    CharSequence P(Aweme aweme);

    int Q();

    Map<String, Object> R(Aweme aweme, String str);

    int S();

    boolean T(String str, String str2);

    int U();

    void V(FragmentActivity fragmentActivity, Aweme aweme, String str, String str2, String str3, String str4, Map<String, String> map);

    boolean W(Aweme aweme);

    void X(Aweme aweme, String str, String str2, String str3, Map map, boolean z, boolean z2);

    void Y(Context context, Aweme aweme);

    void Z(InterfaceC2232808iB interfaceC2232808iB, Fragment fragment);

    int a0();

    InterfaceC831630Wd4 b0(String str);

    boolean c0(Aweme aweme);

    void d0();

    QUIModule e0(DanmakuParams danmakuParams);

    void f0();

    boolean g0();

    boolean h0();

    InterfaceC2311808uv i0(FragmentActivity fragmentActivity);

    boolean isAnyDanmakuShown(String str);

    QUIModule j0(int i);

    void k0(String str, String str2, LifecycleOwner lifecycleOwner, FragmentManager fragmentManager, int i, boolean z);

    QUIModule l0(int i, EntStyle entStyle, View view);

    boolean m0();

    boolean n0();

    int o0(boolean z);

    void p0(FragmentManager fragmentManager, LifecycleOwner lifecycleOwner, Function1<? super Integer, Unit> function1, Function1<? super Boolean, Unit> function12);

    void q0(Fragment fragment, IDanmakuController iDanmakuController, C847920X7z c847920X7z, PointF pointF, String str, boolean z, String str2);

    void r0(Object obj, boolean z);

    void s0(Aweme aweme, String str);

    boolean t0();

    InterfaceC2038207rt u0(C1025120cfr c1025120cfr);

    boolean v0(Aweme aweme);

    Single<? extends BaseResponse> w0(Aweme aweme);

    int x0(boolean z);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final C849410XDs getConstants() {
            return new Object() { // from class: X.0XDs
            };
        }

        @JvmStatic
        public final IDanmakuService getInstance() {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            return iDanmakuServiceLIZ;
        }
    }
}
