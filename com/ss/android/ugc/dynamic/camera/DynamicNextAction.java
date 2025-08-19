package com.ss.android.ugc.dynamic.camera;

import X.C0R5G;
import X.C1764500vuP;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import X.InterfaceC694960R7r;
import X.InterfaceC697230RGk;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent;
import com.ss.android.ugc.aweme.shortvideo.record.ASRecorderWorkspaceProvider;
import com.ss.android.vesdk.VERecordData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class DynamicNextAction implements InterfaceC680210QfQ, C0R5G {
    public static final /* synthetic */ KProperty<Object>[] j;
    public static final C694510R5y<VERecordData> k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final Lazy e;
    public final C680150QfK f;
    public boolean g;
    public final List<InterfaceC694960R7r> h;
    public C1764500vuP i;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final AppCompatActivity LIZJ() {
        return (AppCompatActivity) this.f.getValue(this, j[3]);
    }

    public final InterfaceC687550QrG LIZLLL() {
        return (InterfaceC687550QrG) this.b.getValue(this, j[0]);
    }

    public final InterfaceC692890Qzs LJ() {
        return (InterfaceC692890Qzs) this.c.getValue(this, j[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DynamicNextAction.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DynamicNextAction.class, "recordControlCoreComponent", "getRecordControlCoreComponent()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DynamicNextAction.class, "stickerCoreApiComponent", "getStickerCoreApiComponent()Lcom/bytedance/creativex/recorder/sticker/api/StickerCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(DynamicNextAction.class, "activity", "getActivity()Landroidx/appcompat/app/AppCompatActivity;", 0);
        Reflection.property1(propertyReference1Impl4);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        k = new C694510R5y<>();
    }

    @Override // X.C0R5G
    public final void LIZ(RecordDuetComponent.AnonymousClass8 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.h).add(interceptor);
    }

    public DynamicNextAction(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC697230RGk.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1109));
        this.f = C680170QfM.LIZ(diContainer, AppCompatActivity.class);
        this.h = new ArrayList();
    }

    public final VERecordData LJFF(CameraComponentModel cameraComponentModel) throws IOException {
        boolean z;
        Workspace mWorkspace = cameraComponentModel.j;
        Intrinsics.checkNotNullExpressionValue(mWorkspace, "mWorkspace");
        C1764500vuP c1764500vuP = this.i;
        if (c1764500vuP == null) {
            c1764500vuP = new C1764500vuP(new ASRecorderWorkspaceProvider(mWorkspace));
            this.i = c1764500vuP;
        }
        if (cameraComponentModel.getMusicPath() != null) {
            z = true;
        } else {
            z = false;
        }
        VERecordData vERecordDataCreate = VERecordData.create(c1764500vuP, z);
        if (vERecordDataCreate == null) {
            return null;
        }
        vERecordDataCreate.concatVideo = cameraComponentModel.j.sv().getAbsolutePath();
        vERecordDataCreate.concatAudio = cameraComponentModel.j.M4().getAbsolutePath();
        return vERecordDataCreate;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
    @Override // X.C0R5G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C0R5P r11) {
        /*
            r10 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = r10.g
            if (r0 == 0) goto L11
            X.0Qzs r0 = r10.LJ()
            r0.HL0()
            return
        L11:
            X.0QrG r0 = r10.LIZLLL()
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r0.vD0()
            long r3 = r0.LIZJ()
            long r1 = r0.c
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r4 = 1
            r1 = 0
            if (r0 >= 0) goto L37
            androidx.appcompat.app.AppCompatActivity r1 = r10.LIZJ()
            r0 = 2131867512(0x7f11b778, float:1.9369068E38)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r0, r1)
            X.0Qzs r0 = r10.LJ()
            r0.HL0()
            return
        L37:
            java.util.List<X.0R7r> r0 = r10.h
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L3f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r2.next()
            X.0R7r r0 = (X.InterfaceC694960R7r) r0
            boolean r0 = r0.LIZ(r11)
            if (r0 == 0) goto L3f
            return
        L52:
            r10.g = r4
            X.0QrG r0 = r10.LIZLLL()
            r0.D40()
            java.lang.System.currentTimeMillis()
            X.0QrG r0 = r10.LIZLLL()
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r6 = r0.vD0()
            X.0Qzs r0 = r10.LJ()
            X.0R7x r9 = r0.ro()
            if (r9 == 0) goto L8c
            com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace r0 = r6.j
            java.io.File r0 = r0.sv()
            java.lang.String r5 = r0.getPath()
            java.lang.String r0 = "getPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            long r7 = r6.i
            int r3 = (int) r7
            int r2 = r6.d
            int r0 = r6.e
            java.lang.String r2 = r9.LIZ(r3, r2, r0, r5)
            if (r2 != 0) goto L8e
        L8c:
            java.lang.String r2 = ""
        L8e:
            X.0QrG r0 = r10.LIZLLL()
            X.0RcP r0 = r0.oN()
            r0.getClass()
            X.0R8v r5 = new X.0R8v
            r5.<init>()
            com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace r0 = r6.j
            java.io.File r0 = r0.sv()
            java.lang.String r0 = r0.getPath()
            r5.LIZ = r0
            com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace r0 = r6.j
            java.io.File r0 = r0.M4()
            java.lang.String r0 = r0.getPath()
            r5.LIZIZ = r0
            X.0QrG r0 = r10.LIZLLL()
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r0.l0()
            com.ss.android.ugc.asve.recorder.media.IMediaController r0 = r0.getMediaController()
            r5.LJ = r0
            r5.LIZLLL = r1
            r5.LJI = r4
            r5.LJFF = r1
            r5.LIZJ = r2
            X.0R81 r3 = new X.0R81
            r3.<init>()
            com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace r2 = r6.j
            java.lang.String r0 = "mWorkspace"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            X.0vuP r1 = r10.i
            if (r1 != 0) goto Le8
            X.0vuP r1 = new X.0vuP
            com.ss.android.ugc.aweme.shortvideo.record.ASRecorderWorkspaceProvider r0 = new com.ss.android.ugc.aweme.shortvideo.record.ASRecorderWorkspaceProvider
            r0.<init>(r2)
            r1.<init>(r0)
            r10.i = r1
        Le8:
            java.lang.String r0 = r6.getMusicPath()
            if (r0 != 0) goto Lef
            r4 = 0
        Lef:
            r5.LIZ(r3, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.dynamic.camera.DynamicNextAction.LIZIZ(X.0R5P):void");
    }
}
