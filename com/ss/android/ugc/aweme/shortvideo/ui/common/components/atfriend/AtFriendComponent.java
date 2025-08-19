package com.ss.android.ugc.aweme.shortvideo.ui.common.components.atfriend;

import X.AbstractC769930U2a;
import X.C0T54;
import X.C0T62;
import X.C0TEC;
import X.C0TMB;
import X.C0U2R;
import X.C20844016ah;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2311141FRt;
import X.C2317371Fga;
import X.C2335081GLv;
import X.C420420GTt;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C758940Tj7;
import X.C759580Tk9;
import X.InterfaceC1882870yzK;
import X.InterfaceC20847716bI;
import X.InterfaceC383470Ety;
import X.InterfaceC497690JWy;
import X.InterfaceC680210QfQ;
import X.InterfaceC747040TBz;
import X.InterfaceC747680TEl;
import X.InterfaceC748890TJc;
import X.InterfaceC758860Tiz;
import X.InterfaceC758930Tj6;
import X.InterfaceC763410TqK;
import X.InterfaceC763420TqL;
import X.InterfaceC765020Tsv;
import Y.AObjectS288S0100000_18;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.property.ImagePublishOptimizeUIExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.FloatManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child.StableFloatChild;
import com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpPublishBugfixAtFriendInvalidSearchSwitch;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class AtFriendComponent extends LogicComponent<InterfaceC758860Tiz> implements InterfaceC758860Tiz, InterfaceC680210QfQ, InterfaceC1882870yzK, TextWatcher, InterfaceC20847716bI, InterfaceC758930Tj6 {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public C0U2R j;
    public StableFloatChild k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final StringBuilder f12593m;
    public final Lazy n;
    public final String o;
    public final C692300Qyv<Boolean> p;

    @Override // X.InterfaceC20847716bI
    public final void LLJI() {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC758860Tiz
    public final C692300Qyv DJ0() {
        return this.p;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.o;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    public final PublishPageParams A0() {
        return (PublishPageParams) this.d.getValue(this, q[2]);
    }

    public final C0TMB B0() {
        return (C0TMB) this.e.getValue(this, q[3]);
    }

    public final void t0() {
        StableFloatChild stableFloatChild = this.k;
        if (stableFloatChild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendFloatContainer");
            stableFloatChild = null;
        }
        stableFloatChild.LIZ();
    }

    public final FloatManager u0() {
        return (FloatManager) this.b.getValue(this, q[0]);
    }

    public final C758940Tj7 x0() {
        return (C758940Tj7) this.c.getValue(this, q[1]);
    }

    public final IMentionHintHelper z0() {
        return (IMentionHintHelper) this.n.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        FloatManager floatManagerU0 = u0();
        StableFloatChild stableFloatChild = this.k;
        if (stableFloatChild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendFloatContainer");
            stableFloatChild = null;
        }
        floatManagerU0.LIZIZ(stableFloatChild);
        x0().LIZJ(this);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        C759580Tk9 c759580Tk9C21;
        super.onStart();
        C0TMB c0tmbB0 = B0();
        if (c0tmbB0 != null && (c759580Tk9C21 = c0tmbB0.C21()) != null) {
            c759580Tk9C21.LIZ.addTextChangedListener(this);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        C759580Tk9 c759580Tk9C21;
        super.onStop();
        C0TMB c0tmbB0 = B0();
        if (c0tmbB0 != null && (c759580Tk9C21 = c0tmbB0.C21()) != null) {
            c759580Tk9C21.LIZ.removeTextChangedListener(this);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AtFriendComponent.class, "floatManager", "getFloatManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/floatmanager/FloatManager;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AtFriendComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AtFriendComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AtFriendComponent.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AtFriendComponent.class, "recommendHashTagApi", "getRecommendHashTagApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/recommendhashtag/RecommendHashTagApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AtFriendComponent.class, "horizontalHashTagApi", "getHorizontalHashTagApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/horizontalhashtag/HorizontalHashTagApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AtFriendComponent.class, "baseCoverApi", "getBaseCoverApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/cover/BaseCoverApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AtFriendComponent.class, "actionBarApi", "getActionBarApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/actionbar/ActionBarApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C2335081GLv s0() {
        int statusBarHeight;
        int iIntValue;
        InterfaceC748890TJc interfaceC748890TJc;
        C0TMB c0tmbB0 = B0();
        if (c0tmbB0 == null) {
            return C2335081GLv.LJ;
        }
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = q;
        InterfaceC748890TJc interfaceC748890TJc2 = (InterfaceC748890TJc) c680160QfL.getValue(this, kPropertyArr[6]);
        if (interfaceC748890TJc2 != null && interfaceC748890TJc2.wh1()) {
            statusBarHeight = c0tmbB0.getConfigs().LIZJ;
            C0T62 c0t62 = (C0T62) this.i.getValue(this, kPropertyArr[7]);
            if (c0t62 != null) {
                statusBarHeight += c0t62.TJ0();
            }
        } else {
            C0TEC.LIZ(A0().a);
            int[] iArrCB0 = c0tmbB0.cB0();
            statusBarHeight = iArrCB0[1] - ScreenUtils.getStatusBarHeight();
            iArrCB0[1] = statusBarHeight;
        }
        if (((Boolean) c0tmbB0.i01().getValue()).booleanValue() || ((interfaceC748890TJc = (InterfaceC748890TJc) this.h.getValue(this, kPropertyArr[6])) != null && interfaceC748890TJc.wh1())) {
            iIntValue = c0tmbB0.getConfigs().LIZIZ;
        } else if (ImagePublishOptimizeUIExperiment.LIZ() && (C0T54.LIZIZ(A0().a) || C0T54.LIZJ(A0().a))) {
            iIntValue = c0tmbB0.getConfigs().LIZIZ;
        } else {
            iIntValue = c0tmbB0.k91().getSecond().intValue();
        }
        int i = statusBarHeight + iIntValue;
        InterfaceC747680TEl interfaceC747680TEl = (InterfaceC747680TEl) this.g.getValue(this, kPropertyArr[5]);
        if (interfaceC747680TEl != null && !((Boolean) c0tmbB0.i01().getValue()).booleanValue()) {
            interfaceC747680TEl.WJ();
        }
        return new C2335081GLv(0, i, u0().getClippedWidth(), (u0().getClippedHeight() - i) - x0().LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0U2X] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0U2Q] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, kotlin.Unit] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvRf0;
        C692300Qyv c692300QyvIG;
        C0TMB c0tmbB0;
        LiveState liveStateI01;
        super.onCreate();
        x0().LIZ(this);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            InterfaceC748890TJc interfaceC748890TJc = (InterfaceC748890TJc) this.h.getValue(this, q[6]);
            if ((interfaceC748890TJc == null || !interfaceC748890TJc.wh1()) && (c0tmbB0 = B0()) != null && (liveStateI01 = c0tmbB0.i01()) != null) {
                liveStateI01.observe(this, new AObjectS288S0100000_18(this, 1));
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C0TMB c0tmbB02 = B0();
        if (c0tmbB02 != null && (c692300QyvIG = c0tmbB02.IG()) != null) {
            c692300QyvIG.observe(this, new AObjectS288S0100000_18(this, 2));
        }
        InterfaceC747040TBz interfaceC747040TBz = (InterfaceC747040TBz) this.f.getValue(this, q[4]);
        if (interfaceC747040TBz != null && (c692300QyvRf0 = interfaceC747040TBz.rf0()) != null) {
            c692300QyvRf0.observe(this, new AObjectS288S0100000_18(this, 3));
        }
        C0U2R c0u2rLIZ = ((C20844016ah) C2317371Fga.LJIILLIIL).LIZ(C2274291DtI.LJFF(this), this);
        Intrinsics.checkNotNullExpressionValue(c0u2rLIZ, "getAtFriendView(...)");
        this.j = c0u2rLIZ;
        Context contextLJFF = C2274291DtI.LJFF(this);
        Object obj = this.j;
        C0U2R c0u2r = null;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
            obj = null;
        }
        this.k = new StableFloatChild(contextLJFF, (View) obj);
        FloatManager floatManagerU0 = u0();
        StableFloatChild stableFloatChild = this.k;
        if (stableFloatChild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendFloatContainer");
            stableFloatChild = null;
        }
        floatManagerU0.LIZ(stableFloatChild, new AbstractC769930U2a() { // from class: X.0U2W
            @Override // X.InterfaceC2347761GoV
            public final void LIZ() {
                this.LIZ.p.LJFF(Boolean.TRUE);
            }

            @Override // X.InterfaceC2347761GoV
            public final void LIZIZ() {
                this.LIZ.p.LJFF(Boolean.FALSE);
            }
        });
        if (FixCameraPerformanceStatistic.LIZ()) {
            C0U2R c0u2r2 = this.j;
            if (c0u2r2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
            } else {
                c0u2r = c0u2r2;
            }
            c0u2r.LIZLLL(C2311141FRt.LIZIZ("publish_at_friend", "scroll-changed", "scroll_stop", null, new ALambdaS849S0100000_18(this, 164)));
        }
        IMentionHintHelper iMentionHintHelperZ0 = z0();
        if (iMentionHintHelperZ0 != null && iMentionHintHelperZ0.isEnabled() && !C2317371Fga.LJIJI.isChildrenMode()) {
            C0TMB c0tmbB03 = B0();
            if (c0tmbB03 != 0) {
                c0tmbB03.mr0(new InterfaceC763410TqK() { // from class: X.0U2Q
                    @Override // X.InterfaceC763410TqK
                    public final void LIZ(int i, int i2) {
                        IMentionHintHelper iMentionHintHelperZ02;
                        if (this.LIZ.x0().LIZIZ() && (iMentionHintHelperZ02 = this.LIZ.z0()) != null) {
                            iMentionHintHelperZ02.handleOnSelectionChanged(i, i2);
                        }
                    }
                });
            }
            C0TMB c0tmbB04 = B0();
            if (c0tmbB04 != 0) {
                c0tmbB04.mj1(new InterfaceC763420TqL() { // from class: X.0U2X
                    @Override // X.InterfaceC763420TqL
                    public final void LIZ() {
                        IMentionHintHelper iMentionHintHelperZ02 = this.LIZ.z0();
                        if (iMentionHintHelperZ02 != null) {
                            iMentionHintHelperZ02.hideMentionHint();
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC758950Tj8
    public final void LJII(int i) {
        t0();
        IMentionHintHelper iMentionHintHelperZ0 = z0();
        if (iMentionHintHelperZ0 != null) {
            iMentionHintHelperZ0.hideMentionHint();
        }
    }

    @Override // X.InterfaceC20847716bI
    public final void LJJJJ(User user) {
        t0();
        C0TMB c0tmbB0 = B0();
        if (c0tmbB0 == null || user == null) {
            return;
        }
        c0tmbB0.pk0(user);
    }

    @Override // X.InterfaceC758930Tj6
    public final void LJIIJJI(int i) {
        StableFloatChild stableFloatChild = this.k;
        if (stableFloatChild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendFloatContainer");
            stableFloatChild = null;
        }
        stableFloatChild.LIZJ(s0());
    }

    @Override // X.InterfaceC758950Tj8
    public final void onKeyboardShow(int i) {
        Pair<Integer, Integer> pairXT;
        IMentionHintHelper iMentionHintHelperZ0;
        StableFloatChild stableFloatChild = this.k;
        if (stableFloatChild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atFriendFloatContainer");
            stableFloatChild = null;
        }
        stableFloatChild.LIZJ(s0());
        C0TMB c0tmbB0 = B0();
        if (c0tmbB0 != null && (pairXT = c0tmbB0.xT()) != null && (iMentionHintHelperZ0 = z0()) != null) {
            iMentionHintHelperZ0.handleOnSelectionChanged(pairXT.getFirst().intValue(), pairXT.getSecond().intValue());
        }
    }

    public AtFriendComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, FloatManager.class);
        this.c = C680170QfM.LIZ(diContainer, C758940Tj7.class);
        this.d = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0TMB.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC747040TBz.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC747680TEl.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC748890TJc.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0T62.class);
        this.f12593m = new StringBuilder();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 165));
        this.o = "AtFriendComponent";
        this.p = new C692300Qyv<>(Boolean.FALSE);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(editable, "editable");
        if (!C2317371Fga.LJIJI.isChildrenMode() && this.l) {
            IMentionHintHelper iMentionHintHelperZ0 = z0();
            boolean z = true;
            if (iMentionHintHelperZ0 != null && iMentionHintHelperZ0.checkIsHandlingMentionHint()) {
                return;
            }
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            new C420420GTt(zIsLogin);
            if (!zIsLogin) {
                return;
            }
            StableFloatChild stableFloatChild = null;
            if (this.l) {
                if (this.f12593m.length() != 0) {
                    z = false;
                }
                if (z) {
                    C0U2R c0u2r = this.j;
                    if (c0u2r == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
                        c0u2r = null;
                    }
                    c0u2r.LIZIZ();
                    C0U2R c0u2r2 = this.j;
                    if (c0u2r2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
                        c0u2r2 = null;
                    }
                    if (c0u2r2.LJ() > 0) {
                        StableFloatChild stableFloatChild2 = this.k;
                        if (stableFloatChild2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("atFriendFloatContainer");
                        } else {
                            stableFloatChild = stableFloatChild2;
                        }
                        stableFloatChild.LIZIZ(s0());
                        return;
                    }
                    t0();
                    return;
                }
                C0U2R c0u2r3 = this.j;
                if (c0u2r3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("atFriendView");
                    c0u2r3 = null;
                }
                c0u2r3.LIZ(this.f12593m.toString());
                StableFloatChild stableFloatChild3 = this.k;
                if (stableFloatChild3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("atFriendFloatContainer");
                } else {
                    stableFloatChild = stableFloatChild3;
                }
                stableFloatChild.LIZIZ(s0());
                return;
            }
            t0();
            return;
        }
        t0();
    }

    public static boolean D0(String str, String str2) {
        if (str != null && str.equals(str2)) {
            return true;
        }
        return false;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int iLastIndexOf$default;
        String string;
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        if (charSequence.length() == 0 || i2 == i3) {
            this.l = false;
            StringsKt.clear(this.f12593m);
            if (((Boolean) TmpPublishBugfixAtFriendInvalidSearchSwitch.LIZ.getValue()).booleanValue()) {
                return;
            }
        }
        IMentionHintHelper iMentionHintHelperZ0 = z0();
        if (iMentionHintHelperZ0 != null && iMentionHintHelperZ0.checkIsHandlingMentionHint()) {
            return;
        }
        if (i3 > 0) {
            if (i < charSequence.length()) {
                string = charSequence.subSequence(i, i + i3).toString();
            } else {
                string = null;
            }
            if (i3 == 1) {
                if (D0(string, "#")) {
                    this.l = false;
                    StringsKt.clear(this.f12593m);
                    return;
                } else if (D0(string, "@")) {
                    this.l = true;
                } else if (D0(string, "\n") || D0(string, " ")) {
                    this.l = false;
                }
            } else if (string != null && StringsKt__StringsKt.contains$default((CharSequence) string, '\n', false, 2, (Object) null)) {
                this.l = false;
            }
            if (this.l && !D0(string, "@")) {
                if (string != null) {
                    this.f12593m.append(string);
                }
            } else {
                StringsKt.clear(this.f12593m);
            }
        }
        if (i2 > 0) {
            StringsKt.clear(this.f12593m);
            this.l = false;
            CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
            if (!StringsKt__StringsKt.endsWith$default(charSequenceSubSequence, (CharSequence) "#", false, 2, (Object) null) && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default(charSequenceSubSequence, "@", 0, false, 6, (Object) null)) != -1) {
                String string2 = charSequenceSubSequence.subSequence(iLastIndexOf$default + 1, charSequenceSubSequence.length()).toString();
                if (!StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "\n", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) " ", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "#", false, 2, (Object) null)) {
                    this.f12593m.append(string2);
                    this.l = true;
                }
            }
        }
    }
}
