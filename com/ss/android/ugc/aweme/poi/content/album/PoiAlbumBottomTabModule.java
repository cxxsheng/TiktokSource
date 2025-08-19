package com.ss.android.ugc.aweme.poi.content.album;

import X.AbstractC687310Qqs;
import X.C0R1H;
import X.C0R66;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C686190Qp4;
import X.C687410Qr2;
import X.C688270QsQ;
import X.C690170QvU;
import X.HandlerC285110Azi;
import X.InterfaceC680210QfQ;
import X.InterfaceC681350QhG;
import X.InterfaceC681980QiH;
import X.InterfaceC684500QmL;
import X.InterfaceC687450Qr6;
import X.InterfaceC687550QrG;
import X.InterfaceC688240QsN;
import X.InterfaceC688250QsO;
import X.InterfaceC690940Qwj;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.content.album.PoiAlbumBottomTabModule;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class PoiAlbumBottomTabModule implements InterfaceC687450Qr6, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final String a;
    public final String b;
    public final boolean c;
    public final ObjectContainer d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public Drawable l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11679m;

    @Override // X.InterfaceC687330Qqu
    public final AbstractC687310Qqs LIZ() {
        return null;
    }

    @Override // X.InterfaceC687330Qqu
    public final void initialize() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    public final ShortVideoContext LIZJ() {
        return (ShortVideoContext) this.f.getValue(this, n[1]);
    }

    @Override // X.InterfaceC687330Qqu
    public final C687410Qr2 LIZIZ() {
        C687410Qr2 c687410Qr2 = new C687410Qr2(this.a, this.b, "multi_photo", this.c, new TabItemListener() { // from class: com.ss.android.ugc.aweme.poi.content.album.PoiAlbumBottomTabModule$createBottomTabItem$1
            public boolean LIZ;

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public boolean blockSelected() {
                return TabItemListener.DefaultImpls.blockSelected(this);
            }

            {
                this.LIZ = this.LIZIZ.c;
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                C690170QvU.LJ(this.LIZIZ, InterfaceC690940Qwj.class, new ALambdaS900S0100000_16(extraInfo, 326));
                PoiAlbumBottomTabModule poiAlbumBottomTabModule = this.LIZIZ;
                HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(C0R66.LJIIIIZZ(poiAlbumBottomTabModule.d, (ComponentActivity) poiAlbumBottomTabModule.e.getValue(poiAlbumBottomTabModule, PoiAlbumBottomTabModule.n[0])));
                QmiHandler.setName2(handlerC285110Azi, "PoiAlbumBottomTabModule$createBottomTabItem$1_onTabUnselected");
                final PoiAlbumBottomTabModule poiAlbumBottomTabModule2 = this.LIZIZ;
                handlerC285110Azi.post(new Runnable() { // from class: X.0QsM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PoiAlbumBottomTabModule poiAlbumBottomTabModule3 = poiAlbumBottomTabModule2;
                        ((InterfaceC684500QmL) poiAlbumBottomTabModule3.g.getValue(poiAlbumBottomTabModule3, PoiAlbumBottomTabModule.n[2])).Iw0(poiAlbumBottomTabModule2.l);
                        poiAlbumBottomTabModule2.l = null;
                    }
                });
                PoiAlbumBottomTabModule poiAlbumBottomTabModule3 = this.LIZIZ;
                C690170QvU.LJ(poiAlbumBottomTabModule3, InterfaceC688240QsN.class, new ALambdaS900S0100000_16(poiAlbumBottomTabModule3, 327));
                return false;
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                PoiAlbumBottomTabModule poiAlbumBottomTabModule = this.LIZIZ;
                C680150QfK c680150QfK = poiAlbumBottomTabModule.g;
                KProperty<?>[] kPropertyArr = PoiAlbumBottomTabModule.n;
                ((InterfaceC684500QmL) c680150QfK.getValue(poiAlbumBottomTabModule, kPropertyArr[2])).Yj0(false);
                PoiAlbumBottomTabModule poiAlbumBottomTabModule2 = this.LIZIZ;
                ((C0R1H) poiAlbumBottomTabModule2.h.getValue(poiAlbumBottomTabModule2, kPropertyArr[3])).NM0(0);
                this.LIZIZ.LIZJ().x2 = 23;
                PoiAlbumBottomTabModule poiAlbumBottomTabModule3 = this.LIZIZ;
                HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(C0R66.LJIIIIZZ(poiAlbumBottomTabModule3.d, (ComponentActivity) poiAlbumBottomTabModule3.e.getValue(poiAlbumBottomTabModule3, kPropertyArr[0])));
                QmiHandler.setName2(handlerC285110Azi, "PoiAlbumBottomTabModule$createBottomTabItem$1_onTabSelected");
                final PoiAlbumBottomTabModule poiAlbumBottomTabModule4 = this.LIZIZ;
                handlerC285110Azi.post(new Runnable() { // from class: X.0QsL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PoiAlbumBottomTabModule poiAlbumBottomTabModule5 = poiAlbumBottomTabModule4;
                        C680150QfK c680150QfK2 = poiAlbumBottomTabModule5.g;
                        KProperty<?>[] kPropertyArr2 = PoiAlbumBottomTabModule.n;
                        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) c680150QfK2.getValue(poiAlbumBottomTabModule5, kPropertyArr2[2]);
                        PoiAlbumBottomTabModule poiAlbumBottomTabModule6 = poiAlbumBottomTabModule4;
                        poiAlbumBottomTabModule5.l = interfaceC684500QmL.Iw0(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) poiAlbumBottomTabModule6.e.getValue(poiAlbumBottomTabModule6, kPropertyArr2[0]), R.color.__res_0x7f0603d9)));
                    }
                });
                PoiAlbumBottomTabModule poiAlbumBottomTabModule5 = this.LIZIZ;
                C690170QvU.LJ(poiAlbumBottomTabModule5, InterfaceC688240QsN.class, new ALambdaS900S0100000_16(poiAlbumBottomTabModule5, 325));
                if (this.LIZ) {
                    this.LIZ = false;
                } else {
                    PoiAlbumBottomTabModule poiAlbumBottomTabModule6 = this.LIZIZ;
                    InterfaceC681980QiH interfaceC681980QiH = (InterfaceC681980QiH) poiAlbumBottomTabModule6.j.getValue(poiAlbumBottomTabModule6, kPropertyArr[5]);
                    boolean z = true;
                    if (interfaceC681980QiH != null && interfaceC681980QiH.YD()) {
                        PoiAlbumBottomTabModule poiAlbumBottomTabModule7 = this.LIZIZ;
                        InterfaceC681980QiH interfaceC681980QiH2 = (InterfaceC681980QiH) poiAlbumBottomTabModule7.j.getValue(poiAlbumBottomTabModule7, kPropertyArr[5]);
                        if (interfaceC681980QiH2 != null) {
                            interfaceC681980QiH2.OU(false);
                        }
                        this.LIZIZ.LIZLLL(model.LIZIZ);
                        return false;
                    }
                    PoiAlbumBottomTabModule poiAlbumBottomTabModule8 = this.LIZIZ;
                    String str = model.LIZIZ;
                    boolean z2 = poiAlbumBottomTabModule8.c;
                    CreativeMonitorExperiment.LJII("click_upload_entrance", new ALambdaS900S0100000_16(poiAlbumBottomTabModule8, 328));
                    if (poiAlbumBottomTabModule8.f11679m && z2) {
                        poiAlbumBottomTabModule8.LIZLLL(str);
                    } else {
                        z = false;
                    }
                    C688270QsQ.LIZ = "comment_shoot_page";
                    C688270QsQ.LIZIZ = "click_upload_entrance";
                    C688270QsQ.LJ = "click_bar";
                    InterfaceC681980QiH interfaceC681980QiH3 = (InterfaceC681980QiH) poiAlbumBottomTabModule8.j.getValue(poiAlbumBottomTabModule8, kPropertyArr[5]);
                    if (interfaceC681980QiH3 != null) {
                        interfaceC681980QiH3.OU(false);
                    }
                    if (!z) {
                        poiAlbumBottomTabModule8.LIZLLL(str);
                        return false;
                    }
                }
                return false;
            }
        });
        c687410Qr2.LJFF = new Pair<>(16, 13);
        return c687410Qr2;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PoiAlbumBottomTabModule.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PoiAlbumBottomTabModule.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PoiAlbumBottomTabModule.class, "mRecordUIApiComponent", "getMRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PoiAlbumBottomTabModule.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PoiAlbumBottomTabModule.class, "mMaskApiComponent", "getMMaskApiComponent()Lcom/ss/android/ugc/gamora/recorder/mask/MaskApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PoiAlbumBottomTabModule.class, "poiRecordMobComponent", "getPoiRecordMobComponent()Lcom/ss/android/ugc/aweme/poi/content/component/PoiRecordMobApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(PoiAlbumBottomTabModule.class, "poiAlbumBottomTabApiComponent", "getPoiAlbumBottomTabApiComponent()Lcom/ss/android/ugc/aweme/album/poi/content/PoiAlbumBottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // X.InterfaceC687450Qr6
    public final void onResume(String currTag) {
        Intrinsics.checkNotNullParameter(currTag, "currTag");
        if (Intrinsics.areEqual(currTag, this.b)) {
            LIZLLL(this.b);
        }
    }

    public final void LIZLLL(String str) {
        this.f11679m = false;
        InterfaceC688250QsO interfaceC688250QsO = (InterfaceC688250QsO) this.k.getValue(this, n[6]);
        if (interfaceC688250QsO != null) {
            interfaceC688250QsO.mobEnterAlbumPage();
        }
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS137S1100000_12(str, this, 73));
    }

    public PoiAlbumBottomTabModule(String text, String tag, boolean z, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = text;
        this.b = tag;
        this.c = z;
        this.d = diContainer;
        this.e = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC681350QhG.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC681980QiH.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC688250QsO.class);
        this.f11679m = true;
    }
}
