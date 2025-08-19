package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn;

import X.AbstractC1673650tXs;
import X.C0G0D;
import X.C146D;
import X.C14IO;
import X.C1566690qlM;
import X.C1567830qnC;
import X.C1567840qnD;
import X.C1569170qpM;
import X.C1572140qu9;
import X.C1572910qvO;
import X.C1573440qwF;
import X.C1673100tWz;
import X.C1673720tXz;
import X.C1673740tY1;
import X.C1673790tY6;
import X.C1673830tYA;
import X.C1678560tfn;
import X.C191Z;
import X.C192F;
import X.C193I;
import X.C193J;
import X.C194K;
import X.C194T;
import X.C194X;
import X.C195J;
import X.C19818112Zc;
import X.C2128408Fj;
import X.C21401518iQ;
import X.C21403418ij;
import X.C215209194a;
import X.C215289197c;
import X.C951690alQ;
import X.C951810alc;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import X.InterfaceC537170KvI;
import X.InterfaceC951730alU;
import Y.AObjectS160S0100000_22;
import Y.AObjectS168S0100000_31;
import Y.AObjectS170S0100000_33;
import Y.AObjectS181S0100000_44;
import Y.AUListenerS227S0100000_44;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.tasm.LynxEnv;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.component.show.ComponentShowManager;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.ab.LynxBtnToLokiExp;
import com.ss.android.ugc.aweme.commercialize.ab.SlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.experiment.FeedAdLokiComponentLynxBtnFontScaleEnable;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.component.AdFeedUIControlComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeNationalTask;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public abstract class AbsLynxBtnMigratorController extends AbstractC1673650tXs {
    public final AObjectS170S0100000_33 A;
    public final AObjectS160S0100000_22 B;
    public final AObjectS181S0100000_44 C;
    public final AObjectS170S0100000_33 D;
    public final AObjectS181S0100000_44 E;
    public final AObjectS181S0100000_44 F;
    public final AObjectS181S0100000_44 G;
    public final AObjectS181S0100000_44 H;
    public final Lazy H0;
    public final AObjectS168S0100000_31 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS170S0100000_33 f9157J;
    public final AObjectS181S0100000_44 K;
    public long L;
    public boolean L0;
    public float M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f9158O;
    public boolean P;
    public final Lazy P0;
    public boolean Q;
    public boolean R;
    public C1567830qnC S;
    public C1673720tXz T;
    public C1567840qnD U;
    public C1572910qvO V;
    public C195J W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f9159X;

    /* renamed from: Y, reason: collision with root package name */
    public Runnable f9160Y;
    public int Z;
    public final ComponentShowManager y;
    public final C194K z;

    @Override // X.AbstractC1673700tXx
    public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return true;
    }

    public void LJJLIIIJL(C194T clickModel) {
        Intrinsics.checkNotNullParameter(clickModel, "clickModel");
    }

    public JSONObject LJJLIIJ() {
        return null;
    }

    public void LJJLIL(C215209194a model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public abstract void LJJZZIII(C1566690qlM c1566690qlM);

    public final Aweme LJJLIIIJLJLI() {
        return this.a.getAweme();
    }

    public final LinearLayout LJJLJ() {
        Object value = this.H0.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public String LJJLL() {
        AwemeRawAd awemeRawAdLJJZ = LJJZ();
        if (awemeRawAdLJJZ != null) {
            return awemeRawAdLJJZ.getLynxRawData();
        }
        return null;
    }

    public String LJJZZI() {
        AwemeRawAd awemeRawAdLJJZ = LJJZ();
        if (awemeRawAdLJJZ != null) {
            return awemeRawAdLJJZ.getLynxButtonUrl();
        }
        return null;
    }

    public boolean LJLIIL() {
        C14IO c14io = C14IO.LIZ;
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        c14io.getClass();
        return C14IO.LIZ(awemeLJJLIIIJLJLI);
    }

    public final IComponentView LJJLIIIJLLLLLLLZ() {
        InterfaceC21510018zv interfaceC21510018zvLIZLLL;
        C191Z c191zLIZIZ = this.x.LIZIZ();
        if (c191zLIZIZ != null && (interfaceC21510018zvLIZLLL = c191zLIZIZ.LIZLLL("loki_migrator_lynx_btn")) != null) {
            return interfaceC21510018zvLIZLLL.LJIIJ();
        }
        return null;
    }

    public final AwemeRawAd LJJZ() {
        Aweme awemeLJJLIIIJLJLI;
        AwemeNationalTask awemeNationalTask;
        Aweme awemeLJJLIIIJLJLI2 = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI2 != null && AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI2) != null) {
            Aweme awemeLJJLIIIJLJLI3 = LJJLIIIJLJLI();
            if (awemeLJJLIIIJLJLI3 == null) {
                return null;
            }
            return AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI3);
        }
        if (!this.z.LJIIIIZZ() || (awemeLJJLIIIJLJLI = LJJLIIIJLJLI()) == null || (awemeNationalTask = awemeLJJLIIIJLJLI.getAwemeNationalTask()) == null) {
            return null;
        }
        return awemeNationalTask.getLiveAppointment();
    }

    public final boolean LJLIIIL() {
        AwemeRawAd awemeRawAdLIZIZ;
        ILokiBus iLokiBusLIZ;
        Lazy lazy = ComponentTraceHelper.LIZ;
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
        } else {
            awemeRawAdLIZIZ = null;
        }
        ComponentTraceHelper.LJIIIZ(awemeRawAdLIZIZ, "Loki-Lynx_button", "5", null);
        C191Z c191zLIZIZ = this.x.LIZIZ();
        if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
            iLokiBusLIZ.LIZ("feedButtonStartUnfold", "loki_migrator_lynx_btn", null);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJJL() {
        View viewRealView;
        AdFeedUIControlComponent adFeedUIControlComponent;
        IComponentView iComponentViewLJJLIIIJLLLLLLLZ;
        C193J c193j = C193J.LIZIZ;
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        c193j.getClass();
        if (!C193J.LIZLLL(awemeLJJLIIIJLJLI) && this.z.LJ() > 0 && (iComponentViewLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ()) != null) {
            iComponentViewLJJLIIIJLLLLLLLZ.setVisible(false);
        }
        if (!LJLIIL()) {
            return;
        }
        IComponentView iComponentViewLJJLIIIJLLLLLLLZ2 = LJJLIIIJLLLLLLLZ();
        if (iComponentViewLJJLIIIJLLLLLLLZ2 != null && (viewRealView = iComponentViewLJJLIIIJLLLLLLLZ2.realView()) != null) {
            viewRealView.setTranslationX(0.0f);
            viewRealView.setAlpha(1.0f);
            BaseAdFeedComponent baseAdFeedComponentLJI = this.a.LJI(CommonFeedComponentEnum.FeedUIControlCenter);
            if ((baseAdFeedComponentLJI instanceof AdFeedUIControlComponent) && (adFeedUIControlComponent = (AdFeedUIControlComponent) baseAdFeedComponentLJI) != null) {
                adFeedUIControlComponent.A.put("loki_migrator_lynx_btn", new WeakReference<>(viewRealView));
            }
        }
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJLI() {
        AdFeedUIControlComponent adFeedUIControlComponent;
        this.Z = 1;
        this.Q = false;
        this.f9158O = false;
        this.P = false;
        this.L0 = false;
        AwemeRawAd awemeRawAdLJJZ = LJJZ();
        if (awemeRawAdLJJZ != null && awemeRawAdLJJZ.canShowLynxBtn2CardAnim()) {
            LJLILLLLZI(0.0f, 1.0f, 200L);
        }
        EventBusWrapper.unregister(this);
        C1573440qwF c1573440qwF = (C1573440qwF) this.P0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZJ();
        }
        BaseAdFeedComponent baseAdFeedComponentLJI = this.a.LJI(CommonFeedComponentEnum.FeedUIControlCenter);
        if ((baseAdFeedComponentLJI instanceof AdFeedUIControlComponent) && (adFeedUIControlComponent = (AdFeedUIControlComponent) baseAdFeedComponentLJI) != null) {
            adFeedUIControlComponent.A.remove("loki_migrator_lynx_btn");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    @Override // X.InterfaceC21423018lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Set<X.InterfaceC21422818lr> LJJ() {
        /*
            r7 = this;
            X.194K r0 = r7.z
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto Ld
            java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()
            return r0
        Ld:
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            kotlin.jvm.internal.ALambdaS875S0100000_44 r1 = new kotlin.jvm.internal.ALambdaS875S0100000_44
            r0 = 239(0xef, float:3.35E-43)
            r1.<init>(r7, r0)
            kotlin.Lazy r6 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            X.18in r3 = new X.18in
            r3.<init>()
            r0 = 323(0x143, float:4.53E-43)
            kotlin.jvm.internal.AFLambdaS342S0000000_44 r0 = kotlin.jvm.internal.AFLambdaS342S0000000_44.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS342S0000000_44 r0 = (kotlin.jvm.internal.AFLambdaS342S0000000_44) r0
            kotlin.Lazy r5 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            X.193J r0 = X.C193J.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r7.LJJLIIIJLJLI()
            r0.getClass()
            r4 = 1
            if (r1 == 0) goto L55
            boolean r0 = r1.isAd()
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.feed.model.IndicatorData r0 = r0.getIndicatorData()
            if (r0 == 0) goto L55
        L4d:
            java.lang.Object r0 = r5.getValue()
            r2.add(r0)
            return r2
        L55:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LJJLIIIJLJLI()
            boolean r0 = X.C193J.LJII(r0)
            if (r0 != 0) goto L4d
            X.194K r0 = r7.z
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.LIZIZ()
            X.146D r0 = r0.LIZ
            java.lang.String r0 = r0.getEventType()
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJLIIL(r1, r0)
            r4 = r4 ^ r0
            if (r4 == 0) goto L4d
            X.194K r0 = r7.z
            int r0 = r0.LJ()
            if (r0 > 0) goto L81
            java.lang.Object r0 = r6.getValue()
            r2.add(r0)
        L81:
            X.194K r1 = r7.z
            X.146D r0 = r7.a
            X.19bm r0 = r0.LIZLLL()
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto L9d
            kotlin.jvm.internal.ALambdaS875S0100000_44 r1 = new kotlin.jvm.internal.ALambdaS875S0100000_44
            r0 = 238(0xee, float:3.34E-43)
            r1.<init>(r7, r0)
            X.18Tc r0 = X.C21405218j1.LIZ(r1)
            r2.add(r0)
        L9d:
            X.146D r0 = r7.a
            java.lang.String r1 = r0.getEventType()
            java.lang.String r0 = "general_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4d
            X.194K r1 = r7.z
            X.146D r0 = r7.a
            X.19bm r0 = r0.LIZLLL()
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto L4d
            r2.add(r3)
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController.LJJ():java.util.Set");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJL() {
        C1673830tYA<C192F> c1673830tYA;
        QArchLiveData<C1673100tWz> qArchLiveData;
        C1673830tYA<String> c1673830tYA2;
        C1673830tYA<C215209194a> c1673830tYA3;
        C1673830tYA<C194T> c1673830tYA4;
        C1673830tYA<Object> c1673830tYA5;
        C1673830tYA<C1569170qpM> c1673830tYA6;
        C1673830tYA<Integer> c1673830tYA7;
        C1673830tYA<C194X> c1673830tYA8;
        C1673830tYA<JSONObject> c1673830tYA9;
        C1673830tYA<Boolean> c1673830tYA10;
        this.y.LIZIZ();
        C1567830qnC c1567830qnC = this.S;
        if (c1567830qnC != null && (c1673830tYA10 = c1567830qnC.d) != null) {
            c1673830tYA10.removeObserver(this.A);
        }
        C1567830qnC c1567830qnC2 = this.S;
        if (c1567830qnC2 != null && (c1673830tYA9 = c1567830qnC2.e) != null) {
            c1673830tYA9.removeObserver(this.B);
        }
        C1567830qnC c1567830qnC3 = this.S;
        if (c1567830qnC3 != null && (c1673830tYA8 = c1567830qnC3.f) != null) {
            c1673830tYA8.removeObserver(this.C);
        }
        C1567830qnC c1567830qnC4 = this.S;
        if (c1567830qnC4 != null && (c1673830tYA7 = c1567830qnC4.g) != null) {
            c1673830tYA7.removeObserver(this.D);
        }
        C1567830qnC c1567830qnC5 = this.S;
        if (c1567830qnC5 != null && (c1673830tYA6 = c1567830qnC5.h) != null) {
            c1673830tYA6.removeObserver(this.E);
        }
        C1567830qnC c1567830qnC6 = this.S;
        if (c1567830qnC6 != null && (c1673830tYA5 = c1567830qnC6.i) != null) {
            c1673830tYA5.removeObserver(this.F);
        }
        C1567830qnC c1567830qnC7 = this.S;
        if (c1567830qnC7 != null && (c1673830tYA4 = c1567830qnC7.j) != null) {
            c1673830tYA4.removeObserver(this.G);
        }
        C1567830qnC c1567830qnC8 = this.S;
        if (c1567830qnC8 != null && (c1673830tYA3 = c1567830qnC8.k) != null) {
            c1673830tYA3.removeObserver(this.H);
        }
        C1673720tXz c1673720tXz = this.T;
        if (c1673720tXz != null && (c1673830tYA2 = c1673720tXz.b) != null) {
            c1673830tYA2.removeObserver(this.f9157J);
        }
        C1572910qvO c1572910qvO = this.V;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.x) != null) {
            qArchLiveData.removeObserver(this.I);
        }
        C195J c195j = this.W;
        if (c195j != null && (c1673830tYA = c195j.a) != null) {
            c1673830tYA.removeObserver(this.K);
        }
        this.f9158O = false;
        this.P = false;
        this.L0 = false;
        this.Q = false;
        this.R = false;
    }

    public final void LJLI() throws JSONException {
        ILokiBus iLokiBusLIZ;
        User author;
        if (!this.Q && this.L0) {
            Lazy lazy = ComponentTraceHelper.LIZ;
            ComponentTraceHelper.LJIIIZ(AwemeRawAdExtensions.LIZIZ(LJJLIIIJLJLI()), "Loki-Lynx_button", "4", null);
            String strLJJLL = LJJLL();
            if (strLJJLL == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strLJJLL);
            C193J c193j = C193J.LIZIZ;
            Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
            c193j.getClass();
            if (C193J.LJFF(awemeLJJLIIIJLJLI)) {
                jSONObject.putOpt("is_live", Boolean.valueOf(C193J.LJI(LJJLIIIJLJLI())));
            }
            Aweme awemeLJJLIIIJLJLI2 = LJJLIIIJLJLI();
            if (awemeLJJLIIIJLJLI2 != null && (author = awemeLJJLIIIJLJLI2.getAuthor()) != null && author.isLive()) {
                jSONObject.put("is_live", true);
            }
            JSONObject jSONObjectLJJLIIJ = LJJLIIJ();
            if (jSONObjectLJJLIIJ != null) {
                Iterator<String> itKeys = jSONObjectLJJLIIJ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectLJJLIIJ.opt(next));
                }
            }
            C191Z c191zLIZIZ = this.x.LIZIZ();
            if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
                iLokiBusLIZ.LIZ("feedButtonDataUpdate", "loki_migrator_lynx_btn", jSONObject);
            }
            this.Q = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJIJLIJ() {
        C1567830qnC c1567830qnC;
        C1673720tXz c1673720tXz;
        C1567840qnD c1567840qnD;
        C1572910qvO c1572910qvO;
        C1673830tYA<C192F> c1673830tYA;
        QArchLiveData<C1673100tWz> qArchLiveData;
        C1673830tYA<String> c1673830tYA2;
        C1673830tYA<C215209194a> c1673830tYA3;
        C1673830tYA<C194T> c1673830tYA4;
        C1673830tYA<Object> c1673830tYA5;
        C1673830tYA<C1569170qpM> c1673830tYA6;
        C1673830tYA<Integer> c1673830tYA7;
        C1673830tYA<C194X> c1673830tYA8;
        C1673830tYA<JSONObject> c1673830tYA9;
        C1673830tYA<Boolean> c1673830tYA10;
        Lazy lazy = ComponentTraceHelper.LIZ;
        C195J c195j = null;
        ComponentTraceHelper.LJIIIZ(AwemeRawAdExtensions.LIZIZ(LJJLIIIJLJLI()), "Loki-Lynx_button", "2", null);
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1567830qnC = (C1567830qnC) viewModelProviderLIZ.get(C1567830qnC.class);
            } else {
                c1567830qnC = null;
            }
            this.S = c1567830qnC;
            if (c1567830qnC != null && (c1673830tYA10 = c1567830qnC.d) != null) {
                c1673830tYA10.observe(fragment, this.A, false);
            }
            C1567830qnC c1567830qnC2 = this.S;
            if (c1567830qnC2 != null && (c1673830tYA9 = c1567830qnC2.e) != null) {
                c1673830tYA9.observe(fragment, this.B, false);
            }
            C1567830qnC c1567830qnC3 = this.S;
            if (c1567830qnC3 != null && (c1673830tYA8 = c1567830qnC3.f) != null) {
                c1673830tYA8.observe(fragment, this.C, false);
            }
            C1567830qnC c1567830qnC4 = this.S;
            if (c1567830qnC4 != null && (c1673830tYA7 = c1567830qnC4.g) != null) {
                c1673830tYA7.observe(fragment, this.D, false);
            }
            C1567830qnC c1567830qnC5 = this.S;
            if (c1567830qnC5 != null && (c1673830tYA6 = c1567830qnC5.h) != null) {
                c1673830tYA6.observe(fragment, this.E, false);
            }
            C1567830qnC c1567830qnC6 = this.S;
            if (c1567830qnC6 != null && (c1673830tYA5 = c1567830qnC6.i) != null) {
                c1673830tYA5.observe(fragment, this.F, false);
            }
            C1567830qnC c1567830qnC7 = this.S;
            if (c1567830qnC7 != null && (c1673830tYA4 = c1567830qnC7.j) != null) {
                c1673830tYA4.observe(fragment, this.G, false);
            }
            C1567830qnC c1567830qnC8 = this.S;
            if (c1567830qnC8 != null && (c1673830tYA3 = c1567830qnC8.k) != null) {
                c1673830tYA3.observe(fragment, this.H, false);
            }
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null) {
                c1673720tXz = (C1673720tXz) viewModelProviderLIZ2.get(C1673720tXz.class);
            } else {
                c1673720tXz = null;
            }
            this.T = c1673720tXz;
            if (c1673720tXz != null && (c1673830tYA2 = c1673720tXz.b) != null) {
                c1673830tYA2.observe(fragment, this.f9157J, false);
            }
            ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ3 != null) {
                c1567840qnD = (C1567840qnD) viewModelProviderLIZ3.get(C1567840qnD.class);
            } else {
                c1567840qnD = null;
            }
            this.U = c1567840qnD;
            ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ4 != null) {
                c1572910qvO = (C1572910qvO) viewModelProviderLIZ4.get(C1572910qvO.class);
            } else {
                c1572910qvO = null;
            }
            this.V = c1572910qvO;
            if (c1572910qvO != null && (qArchLiveData = c1572910qvO.x) != null) {
                qArchLiveData.observe(fragment, this.I);
            }
            ViewModelProvider viewModelProviderLIZ5 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ5 != null) {
                c195j = (C195J) viewModelProviderLIZ5.get(C195J.class);
            }
            this.W = c195j;
            if (c195j != null && (c1673830tYA = c195j.a) != null) {
                c1673830tYA.observe(fragment, this.K, false);
            }
        }
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null) {
            this.a.LIZLLL().LIZJ(this.a.getContext(), awemeLJJLIIIJLJLI);
        }
        this.y.LIZ();
    }

    public final List<String> LJJLJLI() {
        boolean booleanQueryParameter;
        Integer num;
        int iIntValue;
        Lazy lazy = LynxBtnToLokiExp.LIZIZ;
        Boolean boolLIZ = ((C1572140qu9) lazy.getValue()).LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool) && !Intrinsics.areEqual(((C1572140qu9) lazy.getValue()).LIZIZ(), bool)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        String strLJJZZI = LJJZZI();
        if (strLJJZZI == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Gson gson = GsonUtil.getGson();
        if (gson == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        LokiComponentData lokiComponentData = new LokiComponentData();
        lokiComponentData.setComponentId("loki_migrator_lynx_btn");
        this.z.getClass();
        try {
            booleanQueryParameter = Uri.parse(strLJJZZI).getBooleanQueryParameter("auto_width", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.con2.mig4.lynxbtn.LynxBtnHelper", "useautwid1con4", "java/lang/Exception", ProfileManager.VERSION);
            booleanQueryParameter = false;
        }
        Integer numValueOf = null;
        if (booleanQueryParameter) {
            num = null;
        } else {
            num = 260;
        }
        lokiComponentData.setLayout(new LokiLayoutParams("default", num, null, Boolean.FALSE, null, null, "left_container", null, null, null, null, null, 12, null, null, -7, 0, 0, "", null, null));
        lokiComponentData.setTemplateUrl(strLJJZZI);
        if (((Boolean) FeedAdLokiComponentLynxBtnFontScaleEnable.LIZ.getValue()).booleanValue()) {
            if (C193I.LJIIJJI(this.a.getEventType())) {
                C194K c194k = this.z;
                String strLJJLL = LJJLL();
                c194k.getClass();
                if (strLJJLL != null) {
                    try {
                        numValueOf = Integer.valueOf(new JSONObject(strLJJLL).optInt("font_scale_type"));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.f.lok.con2.mig4.lynxbtn.LynxBtnHelper", "getFontScaleType", "java/lang/Exception", ProfileManager.VERSION);
                        numValueOf = 0;
                    }
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
            } else {
                iIntValue = 1;
            }
            lokiComponentData.setHostData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("font_scale_type", Integer.valueOf(iIntValue))));
        }
        return CollectionsKt__CollectionsJVMKt.listOf(GsonProtectorUtils.toJson(gson, lokiComponentData));
    }

    public final void LJL() throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        String str;
        AwemeRawAd awemeRawAdLIZIZ2;
        boolean z;
        C1673830tYA<Long> c1673830tYA;
        AwemeRawAd awemeRawAdLIZIZ3;
        Long l;
        String aid;
        Lazy lazy = ComponentTraceHelper.LIZ;
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
        } else {
            awemeRawAdLIZIZ = null;
        }
        ComponentTraceHelper.LJIIIZ(awemeRawAdLIZIZ, "Loki-Lynx_button", "7", null);
        Aweme awemeLJJLIIIJLJLI2 = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI2 != null && awemeLJJLIIIJLJLI2.isAd()) {
            if (this.z.LJII()) {
                str = "follow_module";
            } else {
                str = "button";
            }
            if (this.z.LJI()) {
                str = "live_appoint";
            }
            HashMap map = new HashMap();
            Aweme awemeLJJLIIIJLJLI3 = LJJLIIIJLJLI();
            if (awemeLJJLIIIJLJLI3 != null && (aid = awemeLJJLIIIJLJLI3.getAid()) != null) {
                C21403418ij.LIZIZ(aid, map);
            }
            map.put("is_scroll_back", Boolean.valueOf(SlideBackExperiment.LIZ(this.a, true)));
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme awemeLJJLIIIJLJLI4 = LJJLIIIJLJLI();
            if (awemeLJJLIIIJLJLI4 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI4);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ2, "othershow_fail", null);
            c19818112ZcLJ.LIZLLL(str, "refer");
            c19818112ZcLJ.LIZJ("loki_migrator_lynx_btn", "loki_component_id");
            C194K c194k = this.z;
            c194k.getClass();
            AwemeRawAd awemeRawAdLIZLLL = c194k.LIZLLL();
            if (awemeRawAdLIZLLL != null && awemeRawAdLIZLLL.canShowLynxBtn2CardAnim()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                c19818112ZcLJ.LIZJ("button_lynx_optimization", "sub_refer");
            } else {
                c19818112ZcLJ.LIZJ("button_lynx", "sub_refer");
            }
            C193J c193j = C193J.LIZIZ;
            Aweme awemeLJJLIIIJLJLI5 = LJJLIIIJLJLI();
            c193j.getClass();
            if (C193J.LJFF(awemeLJJLIIIJLJLI5)) {
                Aweme awemeLJJLIIIJLJLI6 = LJJLIIIJLJLI();
                if (awemeLJJLIIIJLJLI6 != null) {
                    l = awemeLJJLIIIJLJLI6.authorUserId;
                } else {
                    l = null;
                }
                c19818112ZcLJ.LIZJ(String.valueOf(l), "anchor_id");
            }
            if (C193J.LIZLLL(LJJLIIIJLJLI())) {
                c19818112ZcLJ.LIZJ("load_fail", "fail_reason");
            }
            c19818112ZcLJ.LIZ(map);
            c19818112ZcLJ.LJIIIZ();
            C194K c194k2 = this.z;
            c194k2.getClass();
            AwemeRawAd awemeRawAdLIZLLL2 = c194k2.LIZLLL();
            if (awemeRawAdLIZLLL2 != null && awemeRawAdLIZLLL2.canShowLynxBtn2CardAnim()) {
                IAdLogService iAdLogServiceLJI2 = AdLogService.LJI();
                Aweme awemeLJJLIIIJLJLI7 = LJJLIIIJLJLI();
                if (awemeLJJLIIIJLJLI7 != null) {
                    awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI7);
                } else {
                    awemeRawAdLIZIZ3 = null;
                }
                C19818112Zc c19818112ZcLJ2 = iAdLogServiceLJI2.LJ("draw_ad", awemeRawAdLIZIZ3, "othershow_fail", null);
                c19818112ZcLJ2.LIZLLL("card", "refer");
                c19818112ZcLJ2.LIZJ("card_lynx_optimization", "sub_refer");
                c19818112ZcLJ2.LIZJ("data_load_fail", "fail_reason");
                c19818112ZcLJ2.LIZ(map);
                c19818112ZcLJ2.LJIIIZ();
            }
            long j = this.L + 0;
            this.f9158O = true;
            C1567830qnC c1567830qnC = this.S;
            if (c1567830qnC != null && (c1673830tYA = c1567830qnC.b) != null) {
                c1673830tYA.postValue(Long.valueOf(j));
                return;
            }
            return;
        }
        if (!this.z.LJIIIIZZ() || LJJLL() == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C194K c194k3 = this.z;
        String strLJJLL = LJJLL();
        c194k3.getClass();
        eventMapBuilderNewBuilder.appendParam("live_appoint_groupid", C194K.LIZJ(strLJJLL));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dm_liveappoint_showfailed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController", "com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController", "showLynxFailInner", "(I)V", "0");
        try {
            JSONObject jSONObject = new JSONObject();
            C194K c194k4 = this.z;
            String strLJJLL2 = LJJLL();
            c194k4.getClass();
            jSONObject.put("live_group_id", C194K.LIZJ(strLJJLL2));
            TerminalMonitor.monitorStatusRate("aweme_live_lynx_show_error_rate", 0, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.con2.mig4.lynxbtn.AbsLynxBtnMigratorController", "climo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC1673700tXx
    public final boolean LJJLIIIIJ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        IComponentView iComponentViewLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        if (this.P && (iComponentViewLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ()) != null) {
            iComponentViewLJJLIIIJLLLLLLLZ.setVisible(!command.LIZ);
        }
        C1573440qwF c1573440qwF = (C1573440qwF) this.P0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZ(command);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        ILokiBus iLokiBusLIZ;
        C193J c193j = C193J.LIZIZ;
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        c193j.getClass();
        if (C193J.LIZLLL(awemeLJJLIIIJLJLI)) {
            this.Q = false;
        }
        C191Z c191zLIZIZ = this.x.LIZIZ();
        if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
            iLokiBusLIZ.LJ("viewDisappear", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJI(C951810alc params) throws JSONException {
        ILokiBus iLokiBusLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.LIZJ && this.P) {
            JSONObject jSONObject = new JSONObject();
            int i = this.Z + 1;
            this.Z = i;
            jSONObject.put("number", i);
            C191Z c191zLIZIZ = this.x.LIZIZ();
            if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
                iLokiBusLIZ.LJ("feedVideoPlay", jSONObject);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) throws JSONException {
        ILokiBus iLokiBusLIZ;
        C191Z c191zLIZIZ = this.x.LIZIZ();
        if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
            iLokiBusLIZ.LIZ("viewAppear", "loki_migrator_lynx_btn", null);
        }
        C193J c193j = C193J.LIZIZ;
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        c193j.getClass();
        if (C193J.LIZLLL(awemeLJJLIIIJLJLI)) {
            this.Q = false;
            LJLI();
        }
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLIIIJ(InterfaceC21510018zv lokiComponent) throws JSONException {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        this.L0 = true;
        if (!this.R) {
            C193J c193j = C193J.LIZIZ;
            Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
            c193j.getClass();
            if (!C193J.LIZLLL(awemeLJJLIIIJLJLI)) {
                LJLI();
                return;
            }
        }
        LJIIZILJ(null);
        this.R = false;
    }

    @Override // X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        C1673830tYA<Integer> c1673830tYA;
        C1673830tYA<Long> c1673830tYA2;
        if (!this.L0) {
            this.R = true;
        } else if (this.f && !this.f9158O && !this.P) {
            Lazy lazy = ComponentTraceHelper.LIZ;
            Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
            if (awemeLJJLIIIJLJLI != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
            } else {
                awemeRawAdLIZIZ = null;
            }
            ComponentTraceHelper.LJIIIZ(awemeRawAdLIZIZ, "Loki-Lynx_button", "3", null);
            if (!this.z.LJFF()) {
                if (!LJLIIL()) {
                    long j = this.L;
                    this.f9158O = true;
                    C1567830qnC c1567830qnC = this.S;
                    if (c1567830qnC != null && (c1673830tYA2 = c1567830qnC.b) != null) {
                        c1673830tYA2.postValue(Long.valueOf(j));
                    }
                } else {
                    LJLI();
                    C1567830qnC c1567830qnC2 = this.S;
                    if (c1567830qnC2 != null && (c1673830tYA = c1567830qnC2.a) != null) {
                        c1673830tYA.setValue(0);
                    }
                    if (!LJLIIIL()) {
                        LJL();
                    }
                }
            }
        }
        C1573440qwF c1573440qwF = (C1573440qwF) this.P0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onFeedElementStatusEvent(Object iReturn) {
        int iAreEqual;
        int iAreEqual2;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (iReturn instanceof InterfaceC537170KvI) {
            JSONObject jSONObject = new JSONObject();
            C1673740tY1 c1673740tY1 = this.b;
            int iAreEqual3 = 0;
            iAreEqual3 = 0;
            if (c1673740tY1 != null && (c1673830tYA3 = c1673740tY1.q) != null) {
                iAreEqual = Intrinsics.areEqual(c1673830tYA3.getValue(), Boolean.TRUE);
            } else {
                iAreEqual = 0;
            }
            jSONObject.put("sharePanel", iAreEqual);
            C1673740tY1 c1673740tY12 = this.b;
            if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.q) != null) {
                iAreEqual2 = Intrinsics.areEqual(c1673830tYA2.getValue(), Boolean.TRUE);
            } else {
                iAreEqual2 = 0;
            }
            jSONObject.put("commentPanel", iAreEqual2);
            C1567840qnD c1567840qnD = this.U;
            if (c1567840qnD != null && (c1673830tYA = c1567840qnD.a) != null) {
                iAreEqual3 = Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE);
            }
            jSONObject.put("lightLanding", iAreEqual3);
            jSONObject.put("buttonOffset", UIUtils.px2dip(this.a.getContext(), LJJLJ().getMeasuredHeight()));
            ((InterfaceC537170KvI) iReturn).onSuccess(jSONObject);
        }
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLIIIJJI(InterfaceC21510018zv lokiComponent) {
        List<String> urlList;
        Map<String, ? extends Object> mapEmptyMap;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        AwemeRawAd awemeRawAdLJJZ = LJJZ();
        if (awemeRawAdLJJZ == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        } else {
            HashMap map = new HashMap();
            map.put("ad_id", Long.valueOf(C0G0D.LJII(awemeRawAdLJJZ.getCreativeId())));
            map.put("aweme_group_id", String.valueOf(C0G0D.LJII(awemeRawAdLJJZ.getGroupId())));
            UrlModel clickTrackUrlList = awemeRawAdLJJZ.getClickTrackUrlList();
            if (clickTrackUrlList != null && (urlList = clickTrackUrlList.getUrlList()) != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = urlList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                map.put("track_url_list", jSONArray.toString());
            }
            String logExtra = awemeRawAdLJJZ.getLogExtra();
            if (logExtra == null) {
                logExtra = "";
            }
            map.put("bundle_download_app_log_extra", logExtra);
            C194K c194k = this.z;
            String strLJJZZI = LJJZZI();
            c194k.getClass();
            if (strLJJZZI != null) {
                try {
                    if (Uri.parse(strLJJZZI).getBooleanQueryParameter("auto_width", false)) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(C215289197c.LIZ(this.a.getContext()) - ((int) UIUtils.dip2Px(this.a.getContext(), 100.0f)), Integer.MIN_VALUE);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
                        map.put("lynx_preset_width_spec", Integer.valueOf(iMakeMeasureSpec));
                        map.put("lynx_preset_height_spec", Integer.valueOf(iMakeMeasureSpec2));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.con2.mig4.lynxbtn.LynxBtnHelper", "useautwid1con4", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            map.put("ad_type", Integer.valueOf(AwemeRawAdExtensions.LJIIJ(LJJLIIIJLJLI()) ? 1 : 0));
            map.put("appVersion", AppContextManager.INSTANCE.getBussinessVersionName());
            map.put("os", "android");
            map.put("lynxSdkVersion", LynxEnv.inst().getLynxVersion());
            map.put("deviceId", TeaAgent.getServerDeviceId());
            mapEmptyMap = map;
        }
        lokiComponent.setGlobalProps(mapEmptyMap);
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [T, kotlin.Unit] */
    public void LJLIL(C194X animationParams) {
        final View viewRealView;
        C1673740tY1 c1673740tY1;
        IComponentView iComponentViewLJJLIIIJLLLLLLLZ;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<C21401518iQ> c1673830tYA2;
        C21401518iQ value;
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        Long l;
        AwemeRawAd awemeRawAdLIZIZ2;
        List<AdQpons> adQpons;
        String aid;
        long millis;
        Intrinsics.checkNotNullParameter(animationParams, "animationParams");
        final int iDip2Px = (int) UIUtils.dip2Px(this.a.getContext(), 12.0f);
        this.M = UIUtils.dip2Px(this.a.getContext(), animationParams.LIZIZ());
        IComponentView iComponentViewLJJLIIIJLLLLLLLZ2 = LJJLIIIJLLLLLLLZ();
        if (iComponentViewLJJLIIIJLLLLLLLZ2 != null && (viewRealView = iComponentViewLJJLIIIJLLLLLLLZ2.realView()) != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iDip2Px, (int) this.M);
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
            valueAnimatorOfInt.setDuration(animationParams.LIZ());
            viewRealView.setPivotY(this.M);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0tY9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    IFeedViewHolder iFeedViewHolder;
                    VideoItemParams videoItemParams;
                    C1318760kJT c1318760kJT;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) animatedValue).intValue();
                    AbsLynxBtnMigratorController absLynxBtnMigratorController = this.a;
                    View view = viewRealView;
                    float f = iIntValue / absLynxBtnMigratorController.M;
                    if (Build.VERSION.SDK_INT >= 28) {
                        if (f <= Float.MAX_VALUE && view != null) {
                            view.setScaleY(f);
                        }
                    } else if (view != null) {
                        view.setScaleY(f);
                    }
                    Object objLIZIZ = this.a.a.LIZIZ();
                    if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
                        c1318760kJT.bl1(Boolean.TRUE, "lynx_button_layout_change");
                    }
                    viewRealView.setAlpha((iIntValue - r3) / (this.a.M - iDip2Px));
                    if (Intrinsics.areEqual(this.a.N, "full_screen_container")) {
                        viewRealView.requestLayout();
                    }
                }
            });
            C194K c194k = this.z;
            if (!CommonAdDataBaseUtils.LJLIIL(c194k.LIZIZ(), c194k.LIZ.getEventType())) {
                Runnable runnable = new Runnable() { // from class: X.0tY8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ILokiBus iLokiBusLIZ;
                        C191Z c191zLIZIZ = this.a.x.LIZIZ();
                        if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
                            iLokiBusLIZ.LJ("feedButtonStartFlash", null);
                        }
                    }
                };
                this.f9160Y = runnable;
                Handler handlerLJIIIIZZ = this.a.LJIIIIZZ(0, null);
                if (this.z.LIZLLL() != null) {
                    millis = TimeUnit.SECONDS.toMillis(r0.getShowButtonColorSeconds() - r0.getShowButtonSeconds());
                } else {
                    millis = 0;
                }
                handlerLJIIIIZZ.postDelayed(runnable, millis);
            }
            C193J c193j = C193J.LIZIZ;
            Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
            c193j.getClass();
            if (C193J.LIZLLL(awemeLJJLIIIJLJLI)) {
                IComponentView iComponentViewLJJLIIIJLLLLLLLZ3 = LJJLIIIJLLLLLLLZ();
                if (iComponentViewLJJLIIIJLLLLLLLZ3 != null) {
                    iComponentViewLJJLIIIJLLLLLLLZ3.setVisible(true);
                }
            } else {
                if (this.z.LJ() > 0) {
                    valueAnimatorOfInt.start();
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    AdFeedUIControlVM adFeedUIControlVM = this.c;
                    if ((adFeedUIControlVM == null || (c1673830tYA2 = adFeedUIControlVM.f) == null || (value = c1673830tYA2.getValue()) == null || !value.LIZ) && (((c1673740tY1 = this.b) == null || (c1673830tYA = c1673740tY1.l) == null || !Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE)) && (iComponentViewLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ()) != null)) {
                        iComponentViewLJJLIIIJLLLLLLLZ.setVisible(true);
                    }
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
            this.P = true;
            C194K c194k2 = this.z;
            String strLIZJ = animationParams.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            c194k2.getClass();
            if (TextUtils.isEmpty(strLIZJ)) {
                if (c194k2.LJI()) {
                    strLIZJ = "live_appoint";
                } else if (c194k2.LJII()) {
                    strLIZJ = "follow_module";
                } else {
                    strLIZJ = "button";
                }
            }
            C194K c194k3 = this.z;
            String strLJJLL = LJJLL();
            c194k3.getClass();
            Aweme awemeLIZIZ = c194k3.LIZIZ();
            if (awemeLIZIZ != null && awemeLIZIZ.isAd()) {
                HashMap map = new HashMap();
                Aweme awemeLIZIZ2 = c194k3.LIZIZ();
                if (awemeLIZIZ2 != null && (aid = awemeLIZIZ2.getAid()) != null) {
                    C21403418ij.LIZIZ(aid, map);
                }
                C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", c194k3.LIZLLL(), "othershow", null);
                c19818112ZcLJ.LIZLLL(strLIZJ, "refer");
                c19818112ZcLJ.LIZJ("loki_migrator_lynx_btn", "loki_component_id");
                AwemeRawAd awemeRawAdLIZLLL = c194k3.LIZLLL();
                if (awemeRawAdLIZLLL != null && awemeRawAdLIZLLL.canShowLynxBtn2CardAnim()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    c19818112ZcLJ.LIZJ("button_lynx_optimization", "sub_refer");
                } else {
                    c19818112ZcLJ.LIZJ("button_lynx", "sub_refer");
                }
                c19818112ZcLJ.LIZJ(1, "is_from_component");
                Aweme awemeLIZIZ3 = c194k3.LIZIZ();
                if (awemeLIZIZ3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ3)) != null && (adQpons = awemeRawAdLIZIZ2.getAdQpons()) != null && CollectionsKt___CollectionsKt.firstOrNull((List) adQpons) != null) {
                    c19818112ZcLJ.LIZJ("bonus", "click_type");
                }
                if (CommonAdDataBaseUtils.LJJLJ(c194k3.LIZIZ())) {
                    Aweme awemeLIZIZ4 = c194k3.LIZIZ();
                    if (awemeLIZIZ4 != null) {
                        l = awemeLIZIZ4.authorUserId;
                    } else {
                        l = null;
                    }
                    c19818112ZcLJ.LIZJ(String.valueOf(l), "anchor_id");
                }
                Aweme awemeLIZIZ5 = c194k3.LIZIZ();
                if (awemeLIZIZ5 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ5)) != null && Intrinsics.areEqual(awemeRawAdLIZIZ.getShouldMigrateNative(), Boolean.FALSE)) {
                    c19818112ZcLJ.LIZJ("native_btn_exp", "render_type");
                }
                c19818112ZcLJ.LIZJ(Boolean.valueOf(SlideBackExperiment.LIZ(c194k3.LIZ, true)), "is_scroll_back");
                c19818112ZcLJ.LIZ(map);
                c19818112ZcLJ.LJIIIZ();
                C1678560tfn.LIZ("mp_show", c194k3.LIZIZ(), c194k3.LIZ.getEventType(), null);
                return;
            }
            if (!c194k3.LJIIIIZZ() || strLJJLL == null) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("live_appoint_groupid", C194K.LIZJ(strLJJLL));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dm_liveappoint_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.LynxBtnHelper", "com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.LynxBtnHelper", "logButtonShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
        super.LJJLI(lokiComponent, error);
        Lazy lazy = ComponentTraceHelper.LIZ;
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
        } else {
            awemeRawAdLIZIZ = null;
        }
        ComponentTraceHelper.LJIIIZ(awemeRawAdLIZIZ, "Loki-Lynx_button", "8", null);
        LJL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsLynxBtnMigratorController(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.y = new ComponentShowManager(provider, this, CommonFeedComponentEnum.LokiComponent);
        this.z = new C194K(provider, new ALambdaS875S0100000_44(this, 241));
        this.A = new AObjectS170S0100000_33(lokiProvider, 99);
        this.B = new AObjectS160S0100000_22(this, 218);
        this.C = new AObjectS181S0100000_44(this, 110);
        this.D = new AObjectS170S0100000_33(this, 100);
        this.E = new AObjectS181S0100000_44(this, 109);
        this.F = new AObjectS181S0100000_44(this, 112);
        this.G = new AObjectS181S0100000_44(this, 113);
        this.H = new AObjectS181S0100000_44(this, 114);
        this.I = new AObjectS168S0100000_31(lokiProvider, 45);
        this.f9157J = new AObjectS170S0100000_33(this, 101);
        this.K = new AObjectS181S0100000_44(this, 111);
        this.N = "";
        this.f9159X = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(provider, 631));
        this.Z = 1;
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, ReportExperiment.MASK_REPORT));
        this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS569S0200000_44(this, provider, 19));
    }

    public final void LJLILLLLZI(float f, float f2, long j) {
        LJJLJ().setPivotY(LJJLJ().getMeasuredHeight());
        C2128408Fj.LIZIZ(LJJLJ(), j, LJJLJ().getAlpha(), f2);
        LinearLayout linearLayoutLJJLJ = LJJLJ();
        float[] fArr = new float[2];
        fArr[0] = LJJLJ().getScaleY();
        float f3 = 0.0f;
        if (f <= 0.0f) {
            f3 = 1.0f;
        }
        fArr[1] = f3;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayoutLJJLJ, "scaleY", fArr);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS227S0100000_44(this, 3));
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setAutoCancel(true);
        objectAnimatorOfFloat.start();
    }
}
