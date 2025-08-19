package com.ss.android.ugc.aweme.feed.danmaku;

import X.C0X9C;
import X.C1025120cfr;
import X.C847920X7z;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes14.dex */
public final class IDanmakuServiceDefaultImpl implements IDanmakuService {
    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void F() {
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean G(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void I(FragmentActivity fragmentActivity, Aweme aweme, String str, String str2, String str3, Function0<Unit> function0) {
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean J(String configKey, String str) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final CharSequence K(long j, Aweme aweme) {
        return "发一条友好的弹幕吧";
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean L(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean M() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean O() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final CharSequence P(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int Q() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final Map<String, Object> R(Aweme aweme, String configKey) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int S() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean T(String configKey, String str) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int U() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void V(FragmentActivity fragmentActivity, Aweme aweme, String str, String str2, String str3, String str4, Map<String, String> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean W(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void X(Aweme aweme, String configKey, String str, String str2, Map map, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void Y(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void Z(InterfaceC2232808iB danmakuInputFragment, Fragment fragment) {
        Intrinsics.checkNotNullParameter(danmakuInputFragment, "danmakuInputFragment");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int a0() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final InterfaceC831630Wd4 b0(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean c0(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void d0() {
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final QUIModule e0(DanmakuParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void f0() {
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean g0() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean h0() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean isAnyDanmakuShown(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final QUIModule j0(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void k0(String str, String str2, LifecycleOwner lifecycleOwner, FragmentManager fragmentManager, int i, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final QUIModule l0(int i, EntStyle style, View view) {
        Intrinsics.checkNotNullParameter(style, "style");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean m0() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean n0() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int o0(boolean z) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void p0(FragmentManager fragmentManager, LifecycleOwner lifecycleOwner, Function1<? super Integer, Unit> onItemSelect, Function1<? super Boolean, Unit> onDisableChange) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onItemSelect, "onItemSelect");
        Intrinsics.checkNotNullParameter(onDisableChange, "onDisableChange");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void q0(Fragment fragment, IDanmakuController controller, C847920X7z data, PointF clickPoint, String str, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(clickPoint, "clickPoint");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void r0(Object key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void s0(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean t0() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final InterfaceC2038207rt u0(C1025120cfr fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean v0(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int x0(boolean z) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final MutableStateFlow H() {
        return StateFlowKt.MutableStateFlow(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final InterfaceC2232808iB N(C0X9C params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new InterfaceC2232808iB() { // from class: X.0X94
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final InterfaceC2311808uv i0(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new InterfaceC2311808uv() { // from class: X.0X95
            @Override // X.InterfaceC2311808uv
            public final boolean OK() {
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final Single<? extends BaseResponse> w0(Aweme it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Single<? extends BaseResponse> singleNever = Single.never();
        Intrinsics.checkNotNullExpressionValue(singleNever, "never(...)");
        return singleNever;
    }
}
