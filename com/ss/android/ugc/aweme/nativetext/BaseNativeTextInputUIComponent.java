package com.ss.android.ugc.aweme.nativetext;

import X.AbstractC2274651Dts;
import X.AbstractC694000R3z;
import X.C0R40;
import X.C1EHE;
import X.C1EHH;
import X.C2274291DtI;
import X.C692300Qyv;
import X.C738400Sr5;
import X.C739770StI;
import X.InterfaceC1882870yzK;
import X.InterfaceC429690GmK;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC687770Qrc;
import X.InterfaceC688480Qsl;
import X.InterfaceC740690Sum;
import android.content.res.Configuration;
import android.text.Editable;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.text.KeyboardWatcher;
import com.ss.android.ugc.aweme.text.NativeTextMobHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS7S0000001_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public abstract class BaseNativeTextInputUIComponent<API_COMPONENT extends InterfaceC687770Qrc, ACTION extends C1EHH> extends UIStateComponent<API_COMPONENT, C1EHE, ACTION> implements InterfaceC687770Qrc, InterfaceC429690GmK, InterfaceC740690Sum, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final KeyboardWatcher b;
    public boolean c;
    public boolean d;
    public final C692300Qyv<Boolean> e;
    public final Function0<C1EHE> f;
    public boolean g;
    public boolean h;
    public InterfaceC679930Qey i;
    public boolean j;

    public abstract String A0();

    public abstract TrackingContext B0();

    public abstract int D0();

    public abstract int E0();

    public abstract int F0();

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    public abstract void Q0();

    public int T0() {
        return R.drawable.__res_0x7f080dbd;
    }

    public int U0() {
        return 1;
    }

    public int V0() {
        return -197380;
    }

    public float X0() {
        return 28.0f;
    }

    public String Z0() {
        return "default";
    }

    public String a1() {
        return "";
    }

    public int b1() {
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public abstract int c1();

    public abstract void d1();

    public abstract void g1();

    public abstract String getContentSource();

    public abstract String getContentType();

    public abstract String getEnterFrom();

    public NativeStylePanelTab h1() {
        return null;
    }

    public abstract int k1();

    public UIEvent<Pair<String, List<TextExtraStruct>>> m1() {
        return null;
    }

    public abstract String n1();

    public abstract String t0();

    public abstract C738400Sr5 u0();

    public abstract AbstractC2274651Dts x0();

    public abstract BaseNativeTextInputScene<ACTION> z0();

    public TextStickerEditText.FillMode W0() {
        return BaseNativeTextInputScene.w;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1EHE> getDefaultStates() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    public void I0() {
        this.e.LJFF(Boolean.FALSE);
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return n1();
    }

    public List<NativeStylePanelTab> i1() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC687770Qrc
    public final void hideLoading() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS848S0100000_17((BaseNativeTextInputUIComponent) this, 139));
    }

    public void O0() {
        NativeTextMobHelper.LJII(getEnterFrom(), A0(), t0());
        this.g = false;
        this.h = true;
        this.j = true;
        this.e.LJFF(Boolean.TRUE);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (this.e.getValue().booleanValue()) {
            o1(true);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        EventBus.getDefault().register(this);
        if (this.a.LIZLLL(InterfaceC688480Qsl.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688480Qsl.class, new ALambdaS900S0100000_16(this, 312));
        }
        this.b.LIZ();
        KeyboardWatcher keyboardWatcher = this.b;
        keyboardWatcher.getClass();
        keyboardWatcher.LIZLLL.add(this);
    }

    /* JADX WARN: Type inference failed for: r32v0, types: [X.0StI] */
    public final C739770StI s0() {
        return new C1EHH(new BaseNativeTextInputUIComponent$getBaseActions$1(this), new BaseNativeTextInputUIComponent$getBaseActions$2(this), new BaseNativeTextInputUIComponent$getBaseActions$3(this), new BaseNativeTextInputUIComponent$getBaseActions$4(this), new BaseNativeTextInputUIComponent$getBaseActions$5(this), new BaseNativeTextInputUIComponent$getBaseActions$6(this), new BaseNativeTextInputUIComponent$getBaseActions$7(this), new BaseNativeTextInputUIComponent$getBaseActions$8(this), new BaseNativeTextInputUIComponent$getBaseActions$9(this), new BaseNativeTextInputUIComponent$getBaseActions$10(this), new BaseNativeTextInputUIComponent$getBaseActions$11(this), new BaseNativeTextInputUIComponent$getBaseActions$12(this), new BaseNativeTextInputUIComponent$getBaseActions$13(this), new BaseNativeTextInputUIComponent$getBaseActions$14(this), new BaseNativeTextInputUIComponent$getBaseActions$15(this), new BaseNativeTextInputUIComponent$getBaseActions$16(this), new BaseNativeTextInputUIComponent$getBaseActions$17(this), new BaseNativeTextInputUIComponent$getBaseActions$18(this), new BaseNativeTextInputUIComponent$getBaseActions$19(this), new BaseNativeTextInputUIComponent$getBaseActions$20(this), new BaseNativeTextInputUIComponent$getBaseActions$21(this), new BaseNativeTextInputUIComponent$getBaseActions$22(this), new BaseNativeTextInputUIComponent$getBaseActions$23(this), new BaseNativeTextInputUIComponent$getBaseActions$24(this), new BaseNativeTextInputUIComponent$getBaseActions$25(this), new BaseNativeTextInputUIComponent$getBaseActions$26(this), new BaseNativeTextInputUIComponent$getBaseActions$27(this), new BaseNativeTextInputUIComponent$getBaseActions$28(this), new ALambdaS848S0100000_17((BaseNativeTextInputUIComponent) this, 137), new ALambdaS848S0100000_17((BaseNativeTextInputUIComponent) this, 138)) { // from class: X.0StI
            public final Function1<Float, Unit> A;
            public final Function1<Integer, Unit> B;
            public final Function0<Boolean> C;
            public final Function0<Boolean> D;
            public final Function0<TrackingContext> a;
            public final Function0<String> b;
            public final Function0<String> c;
            public final Function0<String> d;
            public final Function0<String> e;
            public final Function0<String> f;
            public final Function0<C738400Sr5> g;
            public final Function0<Unit> h;
            public final Function0<Unit> i;
            public final Function4<CharSequence, Integer, Integer, Integer, Unit> j;
            public final Function4<CharSequence, Integer, Integer, Integer, Unit> k;
            public final Function1<Editable, Unit> l;

            /* renamed from: m, reason: collision with root package name */
            public final Function0<Boolean> f2250m;
            public final Function1<Boolean, Unit> n;
            public final Function0<Unit> o;
            public final Function1<String, Unit> p;
            public final Function0<Boolean> q;
            public final Function0<Unit> r;
            public final Function0<Integer> s;

            /* renamed from: t, reason: collision with root package name */
            public final Function1<User, Unit> f2251t;
            public final Function1<String, Unit> u;
            public final Function0<Boolean> v;
            public final Function0<Unit> w;
            public final Function0<Integer> x;
            public final Function1<C0U4F, Unit> y;
            public final Function1<Boolean, Unit> z;

            @Override // X.C1EHH
            public final Function4<CharSequence, Integer, Integer, Integer, Unit> LIZJ() {
                return this.k;
            }

            @Override // X.C1EHH
            public final Function0<String> LIZLLL() {
                return this.e;
            }

            @Override // X.C1EHH
            public final Function0<C738400Sr5> LJ() {
                return this.g;
            }

            @Override // X.C1EHH
            public final Function0<TrackingContext> LJI() {
                return this.a;
            }

            @Override // X.C1EHH
            public final Function0<Unit> LJII() {
                return this.i;
            }

            @Override // X.C1EHH
            public final Function0<String> LJIIIIZZ() {
                return this.c;
            }

            @Override // X.C1EHH
            public final Function4<CharSequence, Integer, Integer, Integer, Unit> LJIIJ() {
                return this.j;
            }

            @Override // X.C1EHH
            public final Function0<Unit> LJIILL() {
                return this.h;
            }

            @Override // X.C1EHH
            public final Function0<String> LJIILLIIL() {
                return this.b;
            }

            @Override // X.C1EHH
            public final Function0<String> LJIJ() {
                return this.f;
            }

            @Override // X.C1EHH
            public final Function0<String> LJIL() {
                return this.d;
            }

            @Override // X.C1EHH
            public final Function1<Float, Unit> LJJIFFI() {
                return this.A;
            }

            @Override // X.C1EHH
            public final Function1<Integer, Unit> LJJIII() {
                return this.B;
            }

            @Override // X.C1EHH
            public final Function1<Editable, Unit> LJJIIJ() {
                return this.l;
            }

            @Override // X.InterfaceC1636270sZa
            public final void LIZIZ() {
                this.o.invoke();
            }

            @Override // X.C1EHO
            public final void LJJ() {
                this.w.invoke();
            }

            @Override // X.InterfaceC1636270sZa
            public final void LJJIIZ() {
                this.r.invoke();
            }

            @Override // X.InterfaceC1385080m2R
            public final boolean LJFF() {
                return !this.D.invoke().booleanValue();
            }

            @Override // X.C0U3G
            public final boolean LJIIIZ() {
                return !this.C.invoke().booleanValue();
            }

            @Override // X.InterfaceC1636270sZa
            public final boolean LJIIL() {
                return this.f2250m.invoke().booleanValue();
            }

            @Override // X.InterfaceC1636270sZa
            public final boolean LJIILIIL() {
                return this.q.invoke().booleanValue();
            }

            @Override // X.InterfaceC1636270sZa
            public final int LJIILJJIL() {
                return this.s.invoke().intValue();
            }

            @Override // X.C1EHO
            public final boolean LJIJI() {
                return this.f2250m.invoke().booleanValue();
            }

            @Override // X.C1EHO
            public final int LJIJJ() {
                return this.x.invoke().intValue();
            }

            @Override // X.C1EHO
            public final boolean LJJI() {
                return this.v.invoke().booleanValue();
            }

            @Override // X.InterfaceC1385060m2P
            public final void LJJJJ(User user) {
                this.f2251t.invoke(user);
            }

            @Override // X.InterfaceC1636270sZa
            public final void LIZ(String searchKey) {
                Intrinsics.checkNotNullParameter(searchKey, "searchKey");
                this.p.invoke(searchKey);
            }

            @Override // X.InterfaceC1636270sZa
            public final void LJIIJJI(boolean z) {
                this.n.invoke(Boolean.valueOf(z));
            }

            @Override // X.C1EHO
            public final void LJIIZILJ(String str) {
                Function1<String, Unit> function1 = this.u;
                if (str == null) {
                    str = "";
                }
                function1.invoke(str);
            }

            @Override // X.C1EHO
            public final void LJIJJLI(boolean z) {
                this.z.invoke(Boolean.valueOf(z));
            }

            @Override // X.C0U3E
            public final void LJJII(View view, int i, C0U4F c0u4f) {
                this.y.invoke(c0u4f);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(getTrackingContext, "getTrackingContext");
                Intrinsics.checkNotNullParameter(getCreationID, "getCreationID");
                Intrinsics.checkNotNullParameter(getContentType, "getContentType");
                Intrinsics.checkNotNullParameter(getEnterFrom, "getEnterFrom");
                Intrinsics.checkNotNullParameter(getContentSource, "getContentSource");
                Intrinsics.checkNotNullParameter(getShootWay, "getShootWay");
                Intrinsics.checkNotNullParameter(getIDmtChallengeServiceParam, "getIDmtChallengeServiceParam");
                Intrinsics.checkNotNullParameter(clickMention, "clickMention");
                Intrinsics.checkNotNullParameter(clickHashTag, "clickHashTag");
                Intrinsics.checkNotNullParameter(beforeTextChange, "beforeTextChange");
                Intrinsics.checkNotNullParameter(onTextChange, "onTextChange");
                Intrinsics.checkNotNullParameter(afterTextChanged, "afterTextChanged");
                Intrinsics.checkNotNullParameter(canShowMentionOrHashTag, "canShowMentionOrHashTag");
                Intrinsics.checkNotNullParameter(onMentionTriggerOrDismiss, "onMentionTriggerOrDismiss");
                Intrinsics.checkNotNullParameter(onResetMentionList, "onResetMentionList");
                Intrinsics.checkNotNullParameter(onSearchMentionUser, "onSearchMentionUser");
                Intrinsics.checkNotNullParameter(predictIsLastMentionTriggerFromBtn, "predictIsLastMentionTriggerFromBtn");
                Intrinsics.checkNotNullParameter(cleanLastMentionTriggerFromBtnFlag, "cleanLastMentionTriggerFromBtnFlag");
                Intrinsics.checkNotNullParameter(onGetMentionStickerCount, "onGetMentionStickerCount");
                Intrinsics.checkNotNullParameter(onSelectMentionUser, "onSelectMentionUser");
                Intrinsics.checkNotNullParameter(onSearchHashtag, "onSearchHashtag");
                Intrinsics.checkNotNullParameter(predictIsLastHashtagTriggerFromBtn, "predictIsLastHashtagTriggerFromBtn");
                Intrinsics.checkNotNullParameter(cleanLastHashtagTriggerFromBtnFlag, "cleanLastHashtagTriggerFromBtnFlag");
                Intrinsics.checkNotNullParameter(onGetHashtagStickerCount, "onGetHashtagStickerCount");
                Intrinsics.checkNotNullParameter(onSelectHashtag, "onSelectHashtag");
                Intrinsics.checkNotNullParameter(onHashtagTriggerOrDismiss, "onHashtagTriggerOrDismiss");
                Intrinsics.checkNotNullParameter(onShouldChangeTextSizeByTextChange, "onShouldChangeTextSizeByTextChange");
                Intrinsics.checkNotNullParameter(onInputAreaHeightChanged, "onInputAreaHeightChanged");
                Intrinsics.checkNotNullParameter(checkHashTagShowState, "checkHashTagShowState");
                Intrinsics.checkNotNullParameter(checkMentionShowState, "checkMentionShowState");
                this.a = getTrackingContext;
                this.b = getCreationID;
                this.c = getContentType;
                this.d = getEnterFrom;
                this.e = getContentSource;
                this.f = getShootWay;
                this.g = getIDmtChallengeServiceParam;
                this.h = clickMention;
                this.i = clickHashTag;
                this.j = beforeTextChange;
                this.k = onTextChange;
                this.l = afterTextChanged;
                this.f2250m = canShowMentionOrHashTag;
                this.n = onMentionTriggerOrDismiss;
                this.o = onResetMentionList;
                this.p = onSearchMentionUser;
                this.q = predictIsLastMentionTriggerFromBtn;
                this.r = cleanLastMentionTriggerFromBtnFlag;
                this.s = onGetMentionStickerCount;
                this.f2251t = onSelectMentionUser;
                this.u = onSearchHashtag;
                this.v = predictIsLastHashtagTriggerFromBtn;
                this.w = cleanLastHashtagTriggerFromBtnFlag;
                this.x = onGetHashtagStickerCount;
                this.y = onSelectHashtag;
                this.z = onHashtagTriggerOrDismiss;
                this.A = onShouldChangeTextSizeByTextChange;
                this.B = onInputAreaHeightChanged;
                this.C = checkHashTagShowState;
                this.D = checkMentionShowState;
            }
        };
    }

    @Override // X.InterfaceC740680Sul
    public void LJII(int i) {
        setState(new ALambdaS121S0101000_17(i, (int) this, 3));
    }

    @Override // X.InterfaceC740690Sum
    public void LJIIJJI(int i) {
        setState(new ALambdaS121S0101000_17(i, (int) this, 4));
    }

    public void N0(float f) {
        setState(new ALambdaS7S0000001_17(f, 0));
    }

    public final void o1(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 3));
    }

    @Override // X.InterfaceC429690GmK
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        setState(new ALambdaS901S0100000_17(newConfig, 93));
    }

    @Override // X.InterfaceC740680Sul
    public void onKeyboardShow(int i) {
        setState(new ALambdaS121S0101000_17(this, i, 5));
    }

    @Override // X.InterfaceC687770Qrc
    public final void cD0(Function0<Unit> onCancel) {
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS542S0200000_17(this, onCancel, (Function0<Unit>) 14));
    }

    public BaseNativeTextInputUIComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new KeyboardWatcher(C2274291DtI.LJ(this));
        this.e = new C692300Qyv<>(Boolean.FALSE);
        this.f = new ALambdaS848S0100000_17((BaseNativeTextInputUIComponent) this, 136);
    }

    @Override // X.InterfaceC687770Qrc
    public final void LJJLIIIIJ(boolean z) {
        if (z) {
            if (!x0().isAdded(z0())) {
                attachStateAndAction(z0());
                x0().add(D0(), z0(), n1());
                O0();
                return;
            } else {
                x0().show(z0());
                O0();
                return;
            }
        }
        if (!x0().isAdded(z0())) {
            return;
        }
        I0();
        x0().hide(z0());
    }

    public void P0(int i, int i2, int i3, CharSequence charSequence) {
        Integer numValueOf;
        n1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTextChange: text: ");
        if (charSequence != null) {
            numValueOf = Integer.valueOf(charSequence.length());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        StringBuilderCache.release(sb);
        if (charSequence == null) {
            return;
        }
        setState(new ALambdaS901S0100000_17(charSequence, 96));
        if (StringExtKt.isNotNullOrEmpty(charSequence.toString()) && this.j) {
            NativeTextMobHelper.LJIIIZ(getEnterFrom());
            this.j = false;
        }
    }
}
