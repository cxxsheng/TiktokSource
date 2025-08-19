package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import X.AbstractC2274651Dts;
import X.C03HA;
import X.C08VT;
import X.C0QNC;
import X.C0RVP;
import X.C0U7K;
import X.C0U8E;
import X.C0U93;
import X.C0UCF;
import X.C0UCR;
import X.C0UD0;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1825720xV9;
import X.C1826040xVf;
import X.C1826090xVk;
import X.C1826260xW1;
import X.C1876340yon;
import X.C2306291F9c;
import X.C2312821FYf;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C700680RTr;
import X.C731310Sfe;
import X.C736560So7;
import X.C736770SoS;
import X.C767190TwQ;
import X.C768780Tyz;
import X.C769280Tzn;
import X.C772090UAi;
import X.InterfaceC1373650lk0;
import X.InterfaceC1377290lps;
import X.InterfaceC1882870yzK;
import X.InterfaceC428450GkK;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC708950Rkg;
import X.InterfaceC726790SWc;
import X.InterfaceC732660Shp;
import X.InterfaceC740260Su5;
import X.InterfaceC740850Sv2;
import X.InterfaceC741680SwN;
import X.InterfaceC767380Twj;
import X.InterfaceC767530Twy;
import X.InterfaceC771550U8g;
import X.InterfaceC772540UCb;
import Y.AObjectS288S0100000_18;
import Y.AObjectS289S0100000_29;
import Y.AObjectS290S0100000_36;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.generic.mob.GenericEffectPanelInfoData;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelStates;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.OneClickFilmPanelScene;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelHotCategoryId;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class OneClickFilmPanelComponent extends UIStateComponent<InterfaceC740850Sv2, GenericEffectPanelStates, GenericEffectPanelActions> implements InterfaceC740850Sv2, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final C1826260xW1 L0;
    public static final /* synthetic */ KProperty<Object>[] P0;
    public static final int V0;
    public final Lazy A;
    public final String B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Function0<GenericEffectPanelStates> H0;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13342J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13343O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public final AObjectS289S0100000_29 S;
    public final C1826090xVk T;
    public C731310Sfe U;
    public C767190TwQ V;
    public final C0U8E W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f13344X;

    /* renamed from: Y, reason: collision with root package name */
    public final AObjectS288S0100000_18 f13345Y;
    public final C1826040xVf Z;
    public final AppCompatActivity a;
    public final AbstractC2274651Dts b;
    public final ObjectContainer c;
    public final int d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13346m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final Lazy r;
    public C2312821FYf s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13347t;
    public final Set<Effect> u;
    public Effect v;
    public Effect w;
    public boolean x;
    public final Lazy y;
    public boolean z;

    @Override // X.InterfaceC740850Sv2
    public final Effect PH() {
        return this.w;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<GenericEffectPanelStates> getDefaultStates() {
        return this.H0;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.B;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC740850Sv2
    public final C1826040xVf kW0() {
        return this.Z;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<GenericEffectPanelActions> getSceneActions() {
        return new ALambdaS867S0100000_36(this, 937);
    }

    public final String B0() {
        return (String) this.F.getValue();
    }

    public final InterfaceC1377290lps D0() {
        return (InterfaceC1377290lps) this.p.getValue(this, P0[13]);
    }

    public final C0UD0 E0() {
        return (C0UD0) this.j.getValue(this, P0[6]);
    }

    public final InfiniProgressBarApi F0() {
        return (InfiniProgressBarApi) this.o.getValue(this, P0[12]);
    }

    public final OneClickFilmPanelScene I0() {
        return (OneClickFilmPanelScene) this.f13343O.getValue();
    }

    @Override // X.InterfaceC740850Sv2
    public final boolean LJIIIIZZ() {
        return this.b.isShowing(I0());
    }

    @Override // X.InterfaceC740850Sv2
    public final void LJIILL() {
        setState(AFLambdaS387S0000000_29.get$arr$(320));
    }

    @Override // X.InterfaceC740850Sv2
    public final void LJJIFFI() {
        setState(AFLambdaS387S0000000_29.get$arr$(321));
    }

    public final GenericEffectPanelInfoData M31() {
        return (GenericEffectPanelInfoData) this.D.getValue();
    }

    public final InterfaceC708950Rkg N0() {
        return (InterfaceC708950Rkg) this.M.getValue();
    }

    public final InfiniWindowsPreviewApi O0() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, P0[0]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, P0[1]);
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.f13346m.getValue(this, P0[10]);
    }

    public final IGenericEffectDataManager z0() {
        return (IGenericEffectDataManager) this.f13342J.getValue();
    }

    @Override // X.InterfaceC740850Sv2
    public final void LJLJI() {
        this.f13347t = true;
        LJIILL();
        ik().xd("generic_template", false, false);
    }

    public final void x0() {
        if (ExtensionKt.LJIIJ()) {
            int i = BaseSticker.H;
            BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }

    public final void s0() {
        EditStickerAdaptApi editStickerAdaptApi;
        if (ExtensionKt.LJIIJ() && (editStickerAdaptApi = (EditStickerAdaptApi) this.l.getValue(this, P0[9])) != null) {
            C2312821FYf c2312821FYf = this.s;
            if (c2312821FYf == null) {
                editStickerAdaptApi.hf0().waitWhenReady(InterfaceC732660Shp.class, new ALambdaS491S0200000_18(this, editStickerAdaptApi, 217));
                return;
            }
            InterfaceC726790SWc interfaceC726790SWc = (InterfaceC726790SWc) this.r.getValue();
            if (interfaceC726790SWc == null) {
                return;
            }
            interfaceC726790SWc.LJ(c2312821FYf);
        }
    }

    public final void show() throws Resources.NotFoundException {
        if (!this.b.isAdded(I0())) {
            this.b.add(this.d, I0(), "OneClickFilmPanelComponent");
        } else {
            if (this.b.isShowing(I0())) {
                return;
            }
            this.b.show(I0());
        }
    }

    public final String A0() {
        ArrayList<Asset> arrayListM01;
        C0UD0 c0ud0E0 = E0();
        if (c0ud0E0 == null || (arrayListM01 = c0ud0E0.M01()) == null || arrayListM01.isEmpty()) {
            return null;
        }
        Gson instance = GsonUtils.LIZIZ.getINSTANCE();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListM01, 10));
        Iterator<Asset> it = arrayListM01.iterator();
        while (it.hasNext()) {
            C1876340yon c1876340yon = new C1876340yon(it.next());
            c1876340yon.LJFF();
            arrayList.add(c1876340yon.LIZIZ);
        }
        return GsonProtectorUtils.toJson(instance, arrayList);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y<TaskStatus> c694510R5yEO;
        super.onCreate();
        O0().Yh().observe(this, new C03HA(new ALambdaS920S0100000_36(this, 555)));
        InterfaceC740260Su5 interfaceC740260Su5 = (InterfaceC740260Su5) this.k.getValue(this, P0[7]);
        if (interfaceC740260Su5 != null && (c694510R5yEO = interfaceC740260Su5.eO()) != null) {
            c694510R5yEO.observe(this, new AObjectS290S0100000_36(this, 4));
        }
        N0().LIZIZ().observe(this, new C03HA(new ALambdaS920S0100000_36(this, 556)));
        if (this.c.LIZLLL(C0UD0.class)) {
            whenReadyOrThrowInternal(this.c, C0UD0.class, new ALambdaS920S0100000_36(this, 553));
        }
        if (this.c.LIZLLL(InterfaceC772540UCb.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC772540UCb.class, new ALambdaS902S0100000_18(this, 614));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0() {
        int iLIZ;
        float f = 284;
        float f2 = 0.0f;
        C767190TwQ c767190TwQ = new C767190TwQ(false, (int) UIUtils.dip2Px(this.a, 52.0f), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + ((int) UIUtils.dip2Px(this.a, f)), 0L, null, 0 == true ? 1 : 0, f2, 0 == true ? 1 : 0, f2, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 262136);
        this.V = C767190TwQ.LIZ(c767190TwQ, false, 0.0f, 0L, 262143);
        O0().rL(null, c767190TwQ, true, null);
        for (InfiniWindow infiniWindow : ik().Ky()) {
            C767190TwQ c767190TwQ2 = this.V;
            if (c767190TwQ2 != null) {
                C767190TwQ c767190TwQLIZ = C767190TwQ.LIZ(c767190TwQ2, false, 0.0f, 0L, 262135);
                float f3 = c767190TwQLIZ.LIZJ;
                C736560So7 fullScreenHelper = ik().FW0().getFullScreenHelper();
                if (fullScreenHelper != null) {
                    iLIZ = fullScreenHelper.LIZ();
                } else {
                    iLIZ = 0;
                }
                infiniWindow.LJIL(C767190TwQ.LIZ(c767190TwQLIZ, false, f3 - iLIZ, 0L, 262139));
            }
            if (!Intrinsics.areEqual(infiniWindow.k, ik().r5())) {
                infiniWindow.LJIIL();
            }
        }
        InterfaceC1377290lps interfaceC1377290lpsD0 = D0();
        if (interfaceC1377290lpsD0 != null) {
            interfaceC1377290lpsD0.cj1(((int) UIUtils.dip2Px(this.a, f)) + V0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cancel() {
        /*
            r4 = this;
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r4.v
            r3 = 0
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r1 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.toGenericEffectPanelModel(r0)
        L9:
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r4.z0()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r0 = r0.getCurrentEffect()
            if (r1 != 0) goto L60
            if (r0 == 0) goto L67
            r1 = r3
        L16:
            if (r0 == 0) goto L5e
            java.lang.String r0 = r0.getEffectId()
        L1c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L67
            android.content.Context r3 = X.C2274291DtI.LJFF(r4)
            X.1DRD r2 = new X.1DRD
            r2.<init>()
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.1DSc r1 = r2.LIZ
            r1.LJFF = r0
            java.lang.String r0 = "编辑效果将不被保存"
            r1.LIZIZ = r0
            r0 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            X.1DSc r0 = r2.LIZ
            r0.LJFF = r1
            Y.ACListenerS558S0100000_36 r1 = new Y.ACListenerS558S0100000_36
            r0 = 22
            r1.<init>(r4, r0)
            java.lang.String r0 = "确认退出"
            r2.LIZIZ(r0, r1)
            X.0xW2 r1 = new android.content.DialogInterface.OnClickListener() { // from class: X.0xW2
                static {
                    /*
                        X.0xW2 r0 = new X.0xW2
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0xW2) X.0xW2.a X.0xW2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC1826270xW2.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC1826270xW2.<init>():void");
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface r1, int r2) {
                    /*
                        r0 = this;
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC1826270xW2.onClick(android.content.DialogInterface, int):void");
                }
            }
            java.lang.String r0 = "继续编辑"
            r2.LIZ(r0, r1)
            r0 = 4005(0xfa5, float:5.612E-42)
            X.0Gjb r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory.LIZ(r3, r0, r2)
            r0.show()
            return
        L5e:
            r0 = r3
            goto L1c
        L60:
            java.lang.String r1 = r1.getEffectId()
            goto L16
        L65:
            r1 = r3
            goto L9
        L67:
            r4.hidePanel()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r2 = r4.getCreationData()
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r4.z0()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r0 = r0.getCurrentEffect()
            if (r0 == 0) goto L92
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.getEffect(r0)
        L7c:
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r4.z0()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel r0 = r0.getCurrentCategoryModel()
            if (r0 == 0) goto L8a
            java.lang.String r3 = r0.getName()
        L8a:
            java.lang.String r0 = r4.B0()
            com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob.LIZIZ(r1, r2, r3, r0)
            return
        L92:
            r1 = r3
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm.OneClickFilmPanelComponent.cancel():void");
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [X.0xW1] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "effectMusicConsumeApi", "getEffectMusicConsumeApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/music/EffectMusicConsumeApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "oneClickFilmSlideApi", "getOneClickFilmSlideApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/slide/OneClickFilmSlideApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "genericTemplateEditApi", "getGenericTemplateEditApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/edit/GenericTemplateEditApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "genericTemplateEntranceApi", "getGenericTemplateEntranceApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/entrance/GenericTemplateEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "progressBarApi", "getProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "oneClickFilmProgressBarApi", "getOneClickFilmProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/slide/progressbar/OneClickFilmProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(OneClickFilmPanelComponent.class, "packsClipsChangeApi", "getPacksClipsChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/packsclipschange/PacksClipsChangeApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        P0 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
        L0 = new Object() { // from class: X.0xW1
        };
        V0 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hidePanel() {
        InterfaceC726790SWc interfaceC726790SWc;
        C0U93 c0u93LIZLLL;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.h.getValue(this, P0[4]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.OneClickFilmPanel);
        }
        if (this.b.isAdded(I0())) {
            this.b.hide(I0());
        }
        z0().getNeedUpdatePanelList().clear();
        O0().xd("one_click_film_panel", false, false);
        O0().h90(this.W);
        this.U = null;
        float f = 0.0f;
        O0().rL(null, new C767190TwQ(true, f, f, 0L, null, false, f, 0 == true ? 1 : 0, f, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 262136), true, null);
        this.V = null;
        for (InfiniWindow infiniWindow : ik().Ky()) {
            infiniWindow.LJIL(null);
            InterfaceC741680SwN interfaceC741680SwN = infiniWindow.k;
            if (interfaceC741680SwN != null && !Intrinsics.areEqual(interfaceC741680SwN, ik().r5())) {
                infiniWindow.LJIIL();
            }
        }
        InterfaceC1377290lps interfaceC1377290lpsD0 = D0();
        if (interfaceC1377290lpsD0 != null) {
            interfaceC1377290lpsD0.resetState();
        }
        C680150QfK c680150QfK = this.g;
        KProperty<?>[] kPropertyArr = P0;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[3])).zo0().LIZJ((InterfaceC429660GmH) this.R.getValue());
        M31().resetData();
        if (((Boolean) this.A.getValue()).booleanValue()) {
            C2312821FYf c2312821FYf = this.s;
            if (c2312821FYf != null && (interfaceC726790SWc = (InterfaceC726790SWc) this.r.getValue()) != null) {
                interfaceC726790SWc.LIZ(c2312821FYf);
            }
            this.s = null;
            C0UCF c0ucf = (C0UCF) this.n.getValue(this, kPropertyArr[11]);
            if (c0ucf != null) {
                c0ucf.LLJJ(true);
            }
            getCreationData().getUiConfigData().setShowGenericTemplatePanel(false);
            if (ExtensionKt.LJIIJ()) {
                BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BaseSticker.H, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
        InfiniProgressBarApi infiniProgressBarApiF0 = F0();
        if (infiniProgressBarApiF0 != null) {
            infiniProgressBarApiF0.qc1(false, InfiniProgressBarApi.InterceptReason.GenericTemplate);
        }
        InfiniProgressBarApi infiniProgressBarApiF02 = F0();
        if (infiniProgressBarApiF02 != null) {
            infiniProgressBarApiF02.aA0();
        }
    }

    @Override // X.InterfaceC740850Sv2
    public final void ss0(UIAreaManagerReason uIAreaManagerReason) {
        InterfaceC767530Twy interfaceC767530Twy;
        C0U93 c0u93LIZLLL;
        this.f13347t = false;
        P0();
        if (uIAreaManagerReason != null && (interfaceC767530Twy = (InterfaceC767530Twy) this.h.getValue(this, P0[4])) != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, uIAreaManagerReason);
        }
        ik().xd("generic_template", true, false);
        LJJIFFI();
        x0();
    }

    public final void t0(HashMap<String, Object> map) {
        InterfaceC428450GkK interfaceC428450GkK = (InterfaceC428450GkK) this.c.LJIILIIL(null, InterfaceC428450GkK.class);
        if (interfaceC428450GkK != null && interfaceC428450GkK.T60()) {
            map.put("shield_template", GsonUtil.toJson(CollectionsKt__CollectionsJVMKt.listOf("aigc")));
        }
    }

    @Override // X.InterfaceC740850Sv2
    public final void yx0(C772090UAi event) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(event, "event");
        List<SlipEffect> list = event.LIZIZ;
        ArrayList arrayList2 = null;
        boolean z = true;
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if ((obj instanceof C0QNC) && !(obj instanceof SlipEffect.SlipUnusableEffect)) {
                    arrayList3.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList.add(GenericEffectPanelModelKt.toGenericEffectPanelModel(C2306291F9c.LIZ((SlipEffect) it.next())));
            }
        } else {
            arrayList = null;
        }
        if (!event.LIZ || arrayList == null || !(!arrayList.isEmpty())) {
            z = false;
        }
        IGenericEffectRepository iGenericEffectRepository = (IGenericEffectRepository) this.H.getValue();
        if (z) {
            arrayList2 = arrayList;
        }
        iGenericEffectRepository.setHotGategoryList(z, arrayList2);
        if (z) {
            C1825720xV9.LIZ(arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC740850Sv2
    public final void c9(String str) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        String name;
        MutableLiveData mutableLiveDataZm;
        InterfaceC1373650lk0 interfaceC1373650lk0;
        SlipEffect slipEffectLIZIZ;
        C0U93 c0u93LIZLLL;
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = P0;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[4]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.OneClickFilmPanel);
        }
        O0().xd("one_click_film_panel", true, false);
        O0().Q10().LIZ(this.S);
        O0().Q10().observe(this, this.S);
        O0().yT(this.W);
        O0().kP().observe(this, (Observer) this.f13344X.getValue());
        View viewFindViewById = this.b.findViewById(this.d);
        Effect effectLIZ = null;
        if (viewFindViewById != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        T value = O0().f9().getValue();
        Intrinsics.checkNotNull(value);
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ((C736770SoS) value).LIZLLL;
        z0().setEffectIconClickTime(System.currentTimeMillis());
        C0UD0 c0ud0E0 = E0();
        String str2 = "";
        if (c0ud0E0 != null && (mutableLiveDataZm = c0ud0E0.Zm()) != null && (interfaceC1373650lk0 = (InterfaceC1373650lk0) mutableLiveDataZm.getValue()) != null && (slipEffectLIZIZ = C0UCR.LIZIZ(interfaceC1373650lk0, "")) != null) {
            effectLIZ = C2306291F9c.LIZ(slipEffectLIZIZ);
        }
        this.v = effectLIZ;
        if (effectLIZ != null) {
            z0().stickerChanges().useStickerInternal(GenericEffectPanelModelKt.toGenericEffectPanelModel(effectLIZ));
        }
        show();
        ik().YR0().LIZ(this.f13345Y);
        ik().YR0().observe(this, this.f13345Y);
        P0();
        ((InterfaceC429780GmT) this.g.getValue(this, kPropertyArr[3])).zo0().LIZIZ((InterfaceC429660GmH) this.R.getValue());
        String strValueOf = String.valueOf(EditGenericEffectPanelHotCategoryId.LIZ());
        ((IGenericEffectSource) this.I.getValue()).panelListInfoData(false, strValueOf).removeObserver(this.T);
        ((IGenericEffectSource) this.I.getValue()).panelListInfoData(false, strValueOf).observe(this, this.T);
        if (((Boolean) this.A.getValue()).booleanValue()) {
            InterfaceC1377290lps interfaceC1377290lpsD0 = D0();
            if (interfaceC1377290lpsD0 != null) {
                interfaceC1377290lpsD0.xw0(true);
            }
            s0();
            C0UCF c0ucf = (C0UCF) this.n.getValue(this, kPropertyArr[11]);
            if (c0ucf != null) {
                c0ucf.LLJJ(false);
            }
            getCreationData().getUiConfigData().setShowGenericTemplatePanel(true);
            x0();
        }
        CreationData creationData = getCreationData();
        GenericEffectCategoryModel currentCategoryModel = z0().getCurrentCategoryModel();
        if (currentCategoryModel != null && (name = currentCategoryModel.getName()) != null) {
            str2 = name;
        }
        GenericEffectPanelMob.LJIIIZ(creationData, "click_more", "main_panel ", str2);
    }

    public final void u0(Effect effect, C700680RTr c700680RTr) {
        GenericEffectPanelModel genericEffectPanelModel;
        boolean z;
        int iLIZ;
        Effect effect2;
        int i;
        if (effect != null) {
            genericEffectPanelModel = GenericEffectPanelModelKt.toGenericEffectPanelModel(effect);
        } else {
            genericEffectPanelModel = null;
        }
        z0().stickerChanges().useStickerInternal(genericEffectPanelModel);
        C0UD0 c0ud0E0 = E0();
        if (c0ud0E0 != null) {
            if (effect == null) {
                effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            } else {
                effect2 = effect;
            }
            SlipEffect.SlipHotEffect slipHotEffect = new SlipEffect.SlipHotEffect(effect2, "OneClickFilmPanelComponent");
            if (c700680RTr != null) {
                i = c700680RTr.LIZIZ;
            } else {
                i = -1;
            }
            c0ud0E0.bi1(slipHotEffect, i, c700680RTr);
        }
        InfiniProgressBarApi infiniProgressBarApiF0 = F0();
        if (infiniProgressBarApiF0 != null) {
            infiniProgressBarApiF0.SI(C769280Tzn.LIZ);
        }
        if (effect == null) {
            z = true;
        } else {
            z = false;
        }
        if (getCreationData().getEditorData().getPackData().size() != 1 && z) {
            InfiniProgressBarApi infiniProgressBarApiF02 = F0();
            if (infiniProgressBarApiF02 != null) {
                infiniProgressBarApiF02.qc1(true, InfiniProgressBarApi.InterceptReason.GenericTemplate);
            }
            InfiniProgressBarApi infiniProgressBarApiF03 = F0();
            if (infiniProgressBarApiF03 != null) {
                infiniProgressBarApiF03.show();
            }
            InfiniProgressBarApi infiniProgressBarApiF04 = F0();
            if (infiniProgressBarApiF04 != null) {
                infiniProgressBarApiF04.dP0();
            }
            InterfaceC1377290lps interfaceC1377290lpsD0 = D0();
            if (interfaceC1377290lpsD0 != null) {
                interfaceC1377290lpsD0.MO(false);
            }
            InterfaceC1377290lps interfaceC1377290lpsD02 = D0();
            if (interfaceC1377290lpsD02 != null) {
                interfaceC1377290lpsD02.xw0(false);
            }
        } else {
            InfiniProgressBarApi infiniProgressBarApiF05 = F0();
            if (infiniProgressBarApiF05 != null) {
                infiniProgressBarApiF05.qc1(false, InfiniProgressBarApi.InterceptReason.GenericTemplate);
            }
            InfiniProgressBarApi infiniProgressBarApiF06 = F0();
            if (infiniProgressBarApiF06 != null) {
                infiniProgressBarApiF06.aA0();
            }
            InfiniProgressBarApi infiniProgressBarApiF07 = F0();
            if (infiniProgressBarApiF07 != null) {
                infiniProgressBarApiF07.hide();
            }
            InterfaceC1377290lps interfaceC1377290lpsD03 = D0();
            if (interfaceC1377290lpsD03 != null) {
                interfaceC1377290lpsD03.MO(true);
            }
            InterfaceC1377290lps interfaceC1377290lpsD04 = D0();
            if (interfaceC1377290lpsD04 != null) {
                interfaceC1377290lpsD04.xw0(true);
            }
        }
        if (effect == null && !this.x) {
            for (InfiniWindow infiniWindow : ik().Ky()) {
                C767190TwQ c767190TwQ = this.V;
                if (c767190TwQ != null) {
                    C767190TwQ c767190TwQLIZ = C767190TwQ.LIZ(c767190TwQ, false, 0.0f, 0L, 262135);
                    float f = c767190TwQLIZ.LIZJ;
                    C736560So7 fullScreenHelper = ik().FW0().getFullScreenHelper();
                    if (fullScreenHelper != null) {
                        iLIZ = fullScreenHelper.LIZ();
                    } else {
                        iLIZ = 0;
                    }
                    infiniWindow.LJIL(C767190TwQ.LIZ(c767190TwQLIZ, false, f - iLIZ, 0L, 262139));
                    ik().rL(infiniWindow.k, C767190TwQ.LIZ(c767190TwQLIZ, false, 0.0f, 0L, 262143), false, null);
                    if (!Intrinsics.areEqual(infiniWindow.k, ik().r5())) {
                        infiniWindow.LJIIL();
                    }
                }
            }
            this.x = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v83, types: [X.0xVk] */
    /* JADX WARN: Type inference failed for: r0v84, types: [X.0U8E] */
    /* JADX WARN: Type inference failed for: r0v88, types: [X.0xVf] */
    public OneClickFilmPanelComponent(AppCompatActivity activity, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = activity;
        this.b = parentScene;
        this.c = diContainer;
        this.d = R.id.sit;
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC771550U8g.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0UD0.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC772540UCb.class);
        this.l = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.f13346m = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.n = C680170QfM.LIZIZ(diContainer, C0UCF.class);
        this.o = C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC1377290lps.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0U7K.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 638));
        this.u = new LinkedHashSet();
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(685));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 933));
        this.B = "OneClickFilmPanelComponent";
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(817));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(818));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 984));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 932));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 930));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 471));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 472));
        this.f13342J = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 468));
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(816));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 938));
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(775));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 929));
        this.f13343O = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 936));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 939));
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 934));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 931));
        this.S = new AObjectS289S0100000_29(this, 50);
        this.T = new C08VT<LiveDataWrapper<List<? extends GenericEffectPanelModel>>>() { // from class: X.0xVk
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                List list;
                GenericEffectPanelModel genericEffectPanelModel;
                LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
                if (liveDataWrapper != null && (list = (List) liveDataWrapper.LIZ) != null && (genericEffectPanelModel = (GenericEffectPanelModel) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
                    GenericEffectPanelModelKt.getEffect(genericEffectPanelModel);
                }
            }
        };
        this.W = new InterfaceC767380Twj() { // from class: X.0U8E
            @Override // X.InterfaceC767380Twj
            public final void onPlayerEnd(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerPause(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerReleased(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerStart(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
            }

            @Override // X.InterfaceC767380Twj
            public final void onPlayerPrepared(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                C731310Sfe c731310Sfe = this.a.U;
                if (c731310Sfe != null) {
                    INLEMediaRuntime iNLEMediaRuntimeLJ = pack.getEditor().LJIJJ.invoke().LJ();
                    float f = c731310Sfe.LIZLLL;
                    iNLEMediaRuntimeLJ.LJJIIZ(f, f, 0.0f, 0, c731310Sfe.LJIIJ);
                }
            }
        };
        this.f13344X = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 935));
        this.f13345Y = new AObjectS288S0100000_18(this, 89);
        this.Z = new C0RVP() { // from class: X.0xVf
            @Override // X.C0RVP
            public final void onDownloading(Effect effect, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.N0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOADING, null, bundle), true);
            }

            @Override // X.C0RVP
            public final void onSuccess(Effect effect, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.u.remove(effect);
                this.a.N0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOAD_SUCCESS, null, bundle), true);
            }

            @Override // X.C0RVP
            public final void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.u.remove(effect);
                this.a.N0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOAD_FAILED, null, bundle), true);
            }

            @Override // X.C0RVP
            public final void onProgress(Effect effect, int i, Bundle bundle) {
                if (effect == null) {
                    return;
                }
                this.a.u.add(effect);
                this.a.N0().LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOADING, Integer.valueOf(i), bundle), true);
            }
        };
        this.H0 = AFLambdaS327S0000000_29.get$arr$(683);
    }
}
