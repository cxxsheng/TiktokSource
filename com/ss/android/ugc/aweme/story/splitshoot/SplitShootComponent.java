package com.ss.android.ugc.aweme.story.splitshoot;

import X.AbstractC2274651Dts;
import X.C0R03;
import X.C0R57;
import X.C0RXV;
import X.C0T61;
import X.C0T70;
import X.C0TRM;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C682670QjO;
import X.C683750Ql8;
import X.C686140Qoz;
import X.C686190Qp4;
import X.C686210Qp6;
import X.C686970QqK;
import X.C687430Qr4;
import X.C687760Qrb;
import X.C692300Qyv;
import X.C692320Qyx;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC682730QjU;
import X.InterfaceC682780QjZ;
import X.InterfaceC682880Qjj;
import X.InterfaceC684500QmL;
import X.InterfaceC685010QnA;
import X.InterfaceC685240QnX;
import X.InterfaceC686150Qp0;
import X.InterfaceC686230Qp8;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688950QtW;
import X.InterfaceC690730QwO;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import X.InterfaceC730710Seg;
import Y.AObjectS286S0100000_16;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.camera.CameraRecordMode;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import com.ss.android.ugc.aweme.sticker.root.StickerRootComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class SplitShootComponent extends LogicComponent<InterfaceC686150Qp0> implements InterfaceC686150Qp0, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C682670QjO d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final SplitShootComponent l;

    /* renamed from: m, reason: collision with root package name */
    public final C692300Qyv<Integer> f12879m;
    public final C692300Qyv<Unit> n;
    public final C694510R5y<C686210Qp6> o;
    public boolean p;
    public boolean q;
    public String r;
    public C686190Qp4 s;

    /* renamed from: t, reason: collision with root package name */
    public final C686140Qoz f12880t;
    public C686970QqK u;

    @Override // X.InterfaceC686150Qp0
    public final void LLILZLL() {
        this.p = true;
    }

    @Override // X.InterfaceC686150Qp0
    public final C694510R5y<C686210Qp6> NP() {
        return this.o;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.l;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC686150Qp0
    public final boolean SC0() {
        C686970QqK c686970QqK = this.u;
        if (c686970QqK != null) {
            return c686970QqK.isVisible();
        }
        return false;
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.g.getValue(this, v[4]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.h.getValue(this, v[5]);
    }

    public final InterfaceC686230Qp8 s0() {
        return (InterfaceC686230Qp8) this.f.getValue(this, v[3]);
    }

    public final C0R03 t0() {
        return (C0R03) this.f12880t.getValue(this, v[9]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (C683750Ql8.LJ(this.a.getActivity()) && !this.q) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 925));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (!C683750Ql8.LJ(this.a.getActivity())) {
            u0();
        }
        if (this.b.LIZLLL(InterfaceC684500QmL.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 909));
        }
        whenReady(this, InterfaceC682880Qjj.class, new ALambdaS900S0100000_16(this, 911));
        this.o.observe(this, new AObjectS286S0100000_16(this, 482));
        whenReady(this, C0R03.class, new ALambdaS900S0100000_16(this, 912));
        if (this.b.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 910));
        }
        whenReady(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 913));
        whenReady(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 914));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SplitShootComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SplitShootComponent.class, "quickUploadApiComponent", "getQuickUploadApiComponent()Lcom/ss/android/ugc/aweme/familiar/quickupload/QuickUploadApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SplitShootComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SplitShootComponent.class, "bottomTabApiComponent", "getBottomTabApiComponent()Lcom/ss/android/ugc/gamora/recorder/bottom/BottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SplitShootComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SplitShootComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(SplitShootComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(SplitShootComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(SplitShootComponent.class, "recordPermissionComponentV2", "getRecordPermissionComponentV2()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(SplitShootComponent.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0() {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.story.splitshoot.SplitShootComponent.u0():void");
    }

    @Override // X.InterfaceC686150Qp0
    public final void ke(boolean z) {
        int i;
        this.p = z;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        A0(i);
    }

    public final void B0(boolean z) {
        if (!this.p) {
            return;
        }
        if (z && getShortVideoContext().LJII() <= 0) {
            if (!getShortVideoContext().b.k) {
                A0(0);
                return;
            }
            return;
        }
        A0(8);
    }

    @Override // X.InterfaceC686150Qp0
    public final void MI0(C686190Qp4 extraInfo) {
        int i;
        Object obj;
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.s = extraInfo;
        String str = this.r;
        C686210Qp6 c686210Qp6 = extraInfo.LIZIZ;
        if (c686210Qp6 != null) {
            i = c686210Qp6.LIZ;
        } else {
            i = 0;
        }
        String str2 = null;
        if (c686210Qp6 != null) {
            obj = c686210Qp6.LJFF;
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str2 = (String) obj;
        }
        x0(i, str, str2, true);
        this.n.LJFF(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0(int i) {
        C694510R5y c694510R5yU7;
        Boolean bool;
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688630Qt0.class);
        InterfaceC682880Qjj interfaceC682880Qjj = (InterfaceC682880Qjj) this.d.getValue(this, v[1]);
        if (interfaceC682880Qjj != null) {
            interfaceC682880Qjj.jM0();
        }
        if (interfaceC688630Qt0 != null && (interfaceC688630Qt0.x9() || (interfaceC688630Qt0 != null && (c694510R5yU7 = interfaceC688630Qt0.U7()) != null && (bool = (Boolean) c694510R5yU7.LIZLLL()) != null && bool.booleanValue()))) {
            this.f12879m.LJFF(8);
        } else {
            this.f12879m.LJFF(Integer.valueOf(i));
        }
    }

    public final void z0(String tabName) {
        C686970QqK c686970QqK = this.u;
        TabHost tabHost = null;
        if (c686970QqK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitShootScene");
            c686970QqK = null;
        }
        c686970QqK.getClass();
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        TabHost tabHost2 = c686970QqK.g;
        if (tabHost2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost2 = null;
        }
        if (tabHost2.e != null) {
            for (int i = 0; i < tabHost2.e.getChildCount(); i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tabHost2.e, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && tabName.equals(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag())) {
                    if (i >= 0) {
                        TabHost tabHost3 = c686970QqK.g;
                        if (tabHost3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                            tabHost3 = null;
                        }
                        if (i < tabHost3.getTabCount()) {
                            TabHost tabHost4 = c686970QqK.g;
                            if (tabHost4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                                tabHost4 = null;
                            }
                            if (tabHost4.getCurrentIndex() != i) {
                                TabHost tabHost5 = c686970QqK.g;
                                if (tabHost5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                                } else {
                                    tabHost = tabHost5;
                                }
                                tabHost.LJFF(i, 0, true, false);
                                return;
                            }
                            c686970QqK.c.LJI(new C686210Qp6(tabName, tabName, 0, null));
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public SplitShootComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.d = new C682670QjO(diContainer);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC686230Qp8.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.h = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.j = C680170QfM.LIZIZ(diContainer, StickerRootComponent.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC682730QjU.class);
        this.l = this;
        this.f12879m = new C692300Qyv<>(8);
        C694510R5y<C686210Qp6> c694510R5y = new C694510R5y<>();
        this.n = new C692300Qyv<>(Unit.INSTANCE);
        this.o = c694510R5y;
        this.r = C687760Qrb.LIZ;
        this.f12880t = new C686140Qoz(diContainer);
    }

    /* JADX WARN: Type inference failed for: r0v57, types: [T, java.lang.String] */
    public final void x0(int i, String str, String str2, final boolean z) {
        boolean zAreEqual;
        boolean z2;
        CameraRecordMode cameraRecordMode;
        C686210Qp6 c686210Qp6;
        final String str3;
        final String str4;
        InterfaceC685010QnA interfaceC685010QnACl0;
        C694510R5y c694510R5yU7;
        this.r = str;
        EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
        FamiliarRecordPageUtil.LIZJ.getClass();
        editReportModel.setCurRecordTab(FamiliarRecordPageUtil.LJIILLIIL(str));
        int iLIZ = C687760Qrb.LIZ(str);
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC690940Qwj interfaceC690940Qwj = (InterfaceC690940Qwj) ((InterfaceC419010GOi) objLJII).B41(InterfaceC690940Qwj.class);
        if (interfaceC690940Qwj != null) {
            interfaceC690940Qwj.VZ("record");
        }
        getShortVideoContext().x2 = iLIZ;
        Object objLJII2 = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC688630Qt0.class);
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = v;
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[0]);
        if (interfaceC688630Qt0 != null && (c694510R5yU7 = interfaceC688630Qt0.U7()) != null) {
            zAreEqual = Intrinsics.areEqual(c694510R5yU7.LIZLLL(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        interfaceC684500QmL.Yj0(!zAreEqual);
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.i.getValue(this, kPropertyArr[6]);
        interfaceC690730QwO.Lg();
        interfaceC690730QwO.R7(3, false);
        getCameraApiComponent().O31(getCameraApiComponent().JQ());
        ((InterfaceC690730QwO) this.i.getValue(this, kPropertyArr[6])).s9(true);
        if (C2268221DjV.LIZ().LJIJJLI().getSpeedPanelOpen(false)) {
            whenReady(this, InterfaceC685240QnX.class, AFLambdaS371S0000000_16.get$arr$(403));
        }
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (z) {
            C686190Qp4 c686190Qp4 = this.s;
            if (c686190Qp4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extraInfo");
                c686190Qp4 = null;
            }
            z2 = c686190Qp4.LIZ;
        } else {
            z2 = false;
        }
        if ((C687760Qrb.LIZJ(str) || Intrinsics.areEqual(C687760Qrb.LIZ, str)) && !shortVideoContext.LJLLLL()) {
            C0R57 c0r57 = new C0R57(!C687760Qrb.LIZJ(str));
            c0r57.LIZJ = z2;
            c0r57.LIZIZ = 2;
            s0().LLZZZIL(c0r57);
        }
        C0RXV.LJIIJ(iLIZ);
        if (getShortVideoContext().b.g.isEmpty()) {
            whenReady(this, InterfaceC688950QtW.class, new ALambdaS900S0100000_16(this, 915));
            whenReady(this, InterfaceC730710Seg.class, new ALambdaS900S0100000_16(this, 916));
        }
        ShortVideoSegments shortVideoSegmentsLJI = getShortVideoContext().LJI();
        if (shortVideoSegmentsLJI != null && !shortVideoSegmentsLJI.isEmpty() && getShortVideoContext().LJII() != 0 && (interfaceC685010QnACl0 = ((InterfaceC690730QwO) this.i.getValue(this, kPropertyArr[6])).Cl0()) != null) {
            interfaceC685010QnACl0.ui();
        }
        ICameraController cameraController = getCameraApiComponent().l0().getCameraController();
        if (getShortVideoContext().LJLLLL()) {
            cameraRecordMode = CameraRecordMode.DUET;
        } else {
            cameraRecordMode = CameraRecordMode.SPLIT_SHOOT;
        }
        cameraController.LLJJL(cameraRecordMode);
        C686190Qp4 c686190Qp42 = this.s;
        if (c686190Qp42 != null && (c686210Qp6 = c686190Qp42.LIZIZ) != null && !c686210Qp6.LIZJ && c686210Qp6.LJFF != null) {
            if (Intrinsics.areEqual(this.r, C687760Qrb.LIZ)) {
                str3 = "video_15";
            } else if (C0RXV.LIZIZ() == 14) {
                str3 = "video_180";
            } else {
                str3 = "video_60";
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            str4 = "";
                        } else {
                            str4 = "cross";
                        }
                    } else {
                        str4 = "full_slide";
                    }
                } else {
                    str4 = "tab_bar_slide";
                }
            } else {
                str4 = "tab_bar_click";
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            if (str2 != null) {
                Iterator it = ((ArrayList) s0().fp().d).iterator();
                while (it.hasNext()) {
                    C687430Qr4 c687430Qr4 = (C687430Qr4) it.next();
                    if (Intrinsics.areEqual(str2, c687430Qr4.LIZ.LIZIZ)) {
                        objectRef.element = c687430Qr4.LIZ.LIZJ;
                    }
                }
            }
            CreativeMonitorExperiment.LJFF("change_record_mode", C0T61.LIZIZ(getShortVideoContext()), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.story.splitshoot.SplitShootComponent$mobTabChangeEvent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String str5;
                    String activityMobJson;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("creation_id", this.this$0.getShortVideoContext().F);
                    creativeMobEvent.appendParam("shoot_way", this.this$0.getShortVideoContext().getEditReportModel().getShootWay());
                    creativeMobEvent.appendParam("draft_id", this.this$0.getShortVideoContext().getEditReportModel().getDraftId());
                    creativeMobEvent.appendParam("enter_from", "video_shoot_page");
                    creativeMobEvent.appendParam("to_status", str3);
                    creativeMobEvent.appendParam("from_status", objectRef.element);
                    if (z) {
                        str5 = "outer";
                    } else {
                        str5 = "inner";
                    }
                    creativeMobEvent.appendParam("change_type", str5);
                    creativeMobEvent.appendParam("change_method", str4);
                    SplitShootComponent splitShootComponent = this.this$0;
                    InterfaceC682780QjZ interfaceC682780QjZ = (InterfaceC682780QjZ) splitShootComponent.k.getValue(splitShootComponent, SplitShootComponent.v[8]);
                    int i2 = 1;
                    if (interfaceC682780QjZ == null || !interfaceC682780QjZ.Ey0()) {
                        i2 = 2;
                    }
                    creativeMobEvent.appendParam("is_layer_permission_page_show", i2);
                    C0T70.LIZIZ(creativeMobEvent, "is_teen_mode", ProfileManager.VERSION, C692320Qyx.LIZ());
                    EditReportModel editReportModel2 = this.this$0.getShortVideoContext().getEditReportModel();
                    if (editReportModel2 != null) {
                        activityMobJson = editReportModel2.getActivityMobJson();
                    } else {
                        activityMobJson = null;
                    }
                    C0TRM.LJIILJJIL(activityMobJson, creativeMobEvent);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
