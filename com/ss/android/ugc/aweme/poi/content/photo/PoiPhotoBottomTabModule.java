package com.ss.android.ugc.aweme.poi.content.photo;

import X.AbstractC687310Qqs;
import X.C0R23;
import X.C0R66;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C686190Qp4;
import X.C687410Qr2;
import X.C688270QsQ;
import X.C691930QyK;
import X.InterfaceC428000Gjb;
import X.InterfaceC680210QfQ;
import X.InterfaceC681980QiH;
import X.InterfaceC684500QmL;
import X.InterfaceC687450Qr6;
import X.InterfaceC687550QrG;
import X.InterfaceC688260QsP;
import X.InterfaceC690730QwO;
import X.InterfaceC690800QwV;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import X.InterfaceC693800R3f;
import Y.AObjectS286S0100000_16;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.content.photo.PoiPhotoBottomTabModule;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS16S1100100_17;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class PoiPhotoBottomTabModule implements InterfaceC687450Qr6, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final ObjectContainer e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f11682m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680160QfL p;
    public InterfaceC428000Gjb q;
    public C691930QyK r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11683t;

    @Override // X.InterfaceC687330Qqu
    public final AbstractC687310Qqs LIZ() {
        return null;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.e;
    }

    public final FragmentActivity LIZJ() {
        return (FragmentActivity) this.g.getValue(this, u[2]);
    }

    public final InterfaceC687550QrG LIZLLL() {
        return (InterfaceC687550QrG) this.j.getValue(this, u[5]);
    }

    public final InterfaceC681980QiH LJ() {
        return (InterfaceC681980QiH) this.p.getValue(this, u[11]);
    }

    public final ShortVideoContext LJFF() {
        return (ShortVideoContext) this.f11682m.getValue(this, u[8]);
    }

    @Override // X.InterfaceC687330Qqu
    public final C687410Qr2 LIZIZ() {
        C687410Qr2 c687410Qr2 = new C687410Qr2(this.a, this.b, this.c, this.d, new TabItemListener() { // from class: com.ss.android.ugc.aweme.poi.content.photo.PoiPhotoBottomTabModule$createBottomTabItem$1
            public boolean LIZ;

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                return true;
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public boolean blockSelected() {
                return TabItemListener.DefaultImpls.blockSelected(this);
            }

            {
                this.LIZ = this.LIZIZ.d;
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                boolean z;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                PoiPhotoBottomTabModule poiPhotoBottomTabModule = this.LIZIZ;
                C680160QfL c680160QfL = poiPhotoBottomTabModule.h;
                KProperty<?>[] kPropertyArr = PoiPhotoBottomTabModule.u;
                InterfaceC690940Qwj interfaceC690940Qwj = (InterfaceC690940Qwj) c680160QfL.getValue(poiPhotoBottomTabModule, kPropertyArr[3]);
                if (interfaceC690940Qwj != null) {
                    interfaceC690940Qwj.VZ("record");
                }
                PoiPhotoBottomTabModule poiPhotoBottomTabModule2 = this.LIZIZ;
                ((InterfaceC684500QmL) poiPhotoBottomTabModule2.i.getValue(poiPhotoBottomTabModule2, kPropertyArr[4])).Yj0(true);
                this.LIZIZ.LIZLLL().NM0(0);
                PoiPhotoBottomTabModule poiPhotoBottomTabModule3 = this.LIZIZ;
                ((InterfaceC690730QwO) poiPhotoBottomTabModule3.k.getValue(poiPhotoBottomTabModule3, kPropertyArr[6])).R7(1, true);
                PoiPhotoBottomTabModule poiPhotoBottomTabModule4 = this.LIZIZ;
                ((InterfaceC690730QwO) poiPhotoBottomTabModule4.k.getValue(poiPhotoBottomTabModule4, kPropertyArr[6])).s9(false);
                if (this.LIZ) {
                    this.LIZ = false;
                } else {
                    InterfaceC681980QiH interfaceC681980QiHLJ = this.LIZIZ.LJ();
                    if (interfaceC681980QiHLJ != null && interfaceC681980QiHLJ.YD()) {
                        InterfaceC681980QiH interfaceC681980QiHLJ2 = this.LIZIZ.LJ();
                        if (interfaceC681980QiHLJ2 != null) {
                            interfaceC681980QiHLJ2.OU(false);
                        }
                        this.LIZIZ.LJI(model.LIZIZ);
                    } else {
                        PoiPhotoBottomTabModule poiPhotoBottomTabModule5 = this.LIZIZ;
                        if (poiPhotoBottomTabModule5.f11683t) {
                            String str = model.LIZIZ;
                            boolean z2 = poiPhotoBottomTabModule5.d;
                            CreativeMonitorExperiment.LJII("shoot", new ALambdaS896S0100000_12(poiPhotoBottomTabModule5, 711));
                            if (poiPhotoBottomTabModule5.s && z2) {
                                z = true;
                                poiPhotoBottomTabModule5.LJI(str);
                            } else {
                                z = false;
                            }
                            C688270QsQ.LIZ = "comment_album_panel";
                            C688270QsQ.LIZIZ = "click_shoot_tab";
                            C688270QsQ.LJ = "click_bar";
                            InterfaceC681980QiH interfaceC681980QiHLJ3 = poiPhotoBottomTabModule5.LJ();
                            if (interfaceC681980QiHLJ3 != null) {
                                interfaceC681980QiHLJ3.OU(false);
                            }
                            if (!z) {
                                poiPhotoBottomTabModule5.LJI(str);
                            }
                        }
                    }
                }
                PoiPhotoBottomTabModule poiPhotoBottomTabModule6 = this.LIZIZ;
                InterfaceC688260QsP interfaceC688260QsP = (InterfaceC688260QsP) poiPhotoBottomTabModule6.o.getValue(poiPhotoBottomTabModule6, kPropertyArr[10]);
                if (interfaceC688260QsP != null) {
                    interfaceC688260QsP.Cn0();
                }
                return true;
            }
        });
        c687410Qr2.LJFF = new Pair<>(16, 13);
        return c687410Qr2;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Qy6] */
    @Override // X.InterfaceC687330Qqu
    public final void initialize() {
        this.r = new C691930QyK(LJFF(), LIZLLL().l0().getMediaController(), new InterfaceC693800R3f() { // from class: X.0Qy6
            @Override // X.InterfaceC693800R3f
            public final void LIZ(C0R8G c0r8g) {
                String str;
                this.LIZ.LJFF().b.B = ((C705360Ret) this.LIZ.LIZLLL().Ep()).LJIIZILJ;
                PoiPhotoBottomTabModule poiPhotoBottomTabModule = this.LIZ;
                ((InterfaceC692890Qzs) poiPhotoBottomTabModule.f.getValue(poiPhotoBottomTabModule, PoiPhotoBottomTabModule.u[0])).dr0();
                PoiPhotoBottomTabModule poiPhotoBottomTabModule2 = this.LIZ;
                if (c0r8g != null) {
                    str = c0r8g.LIZJ;
                } else {
                    str = null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                poiPhotoBottomTabModule2.getClass();
                ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS16S1100100_17(poiPhotoBottomTabModule2, str, jCurrentTimeMillis, 1));
            }
        });
        ((InterfaceC692890Qzs) this.f.getValue(this, u[0])).wH().observe(C0R66.LJIIIIZZ(this.e, LIZJ()), new AObjectS286S0100000_16(this, 130));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "cameraFlowControlApi", "getCameraFlowControlApi()Lcom/ss/android/ugc/aweme/shortvideo/flowcontrol/api/AwemeRecordFlowControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "beautyApi", "getBeautyApi()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "filterApiComponent", "getFilterApiComponent()Lcom/bytedance/creativex/recorder/filter/api/FilterApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "poiCreation", "getPoiCreation()Lcom/ss/android/ugc/aweme/services/external/poi/content/PoiCreation;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "recordDockBarComponent", "getRecordDockBarComponent()Lcom/ss/android/ugc/aweme/poi/content/component/PoiRecordDockBarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(PoiPhotoBottomTabModule.class, "poiRecordMobComponent", "getPoiRecordMobComponent()Lcom/ss/android/ugc/aweme/poi/content/component/PoiRecordMobApiComponent;", 0);
        Reflection.property1(propertyReference1Impl12);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public final void LJI(String str) {
        this.s = false;
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS137S1100000_12(str, this, 74));
    }

    @Override // X.InterfaceC687450Qr6
    public final void onResume(String currTag) {
        Intrinsics.checkNotNullParameter(currTag, "currTag");
        this.f11683t = true;
        if (Intrinsics.areEqual(currTag, this.b)) {
            LJI(this.b);
        }
    }

    public PoiPhotoBottomTabModule(String text, String tag, boolean z, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = text;
        this.b = tag;
        this.c = UGCMonitor.TYPE_PHOTO;
        this.d = z;
        this.e = diContainer;
        this.f = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC690800QwV.class);
        this.g = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC690940Qwj.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0R23.class);
        this.f11682m = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.n = C680170QfM.LIZ(diContainer, PoiCreation.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC688260QsP.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC681980QiH.class);
        this.s = true;
    }
}
