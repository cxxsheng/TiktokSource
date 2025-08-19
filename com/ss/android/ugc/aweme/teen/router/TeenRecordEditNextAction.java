package com.ss.android.ugc.aweme.teen.router;

import X.C0R5G;
import X.C0RHL;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC685810QoS;
import X.InterfaceC687550QrG;
import X.InterfaceC692260Qyr;
import X.InterfaceC692890Qzs;
import X.InterfaceC694960R7r;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent;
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
public final class TeenRecordEditNextAction implements InterfaceC680210QfQ, C0R5G {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final Lazy h;
    public boolean i;
    public final List<InterfaceC694960R7r> j;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC687550QrG LIZJ() {
        return (InterfaceC687550QrG) this.b.getValue(this, k[0]);
    }

    public final InterfaceC692890Qzs LIZLLL() {
        return (InterfaceC692890Qzs) this.c.getValue(this, k[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TeenRecordEditNextAction.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TeenRecordEditNextAction.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TeenRecordEditNextAction.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TeenRecordEditNextAction.class, "teenRecordRootApiComponent", "getTeenRecordRootApiComponent()Lcom/ss/android/ugc/aweme/teen/TeenRecordRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TeenRecordEditNextAction.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(TeenRecordEditNextAction.class, "musicApi", "getMusicApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.C0R5G
    public final void LIZ(RecordDuetComponent.AnonymousClass8 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.j).add(interceptor);
    }

    public TeenRecordEditNextAction(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0RHL.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC692260Qyr.class);
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC685810QoS.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 931));
        this.j = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    @Override // X.C0R5G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C0R5P r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r7.i
            if (r0 == 0) goto L11
            X.0Qzs r0 = r7.LIZLLL()
            r0.HL0()
            return
        L11:
            java.util.List<X.0R7r> r0 = r7.j
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L19:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r1.next()
            X.0R7r r0 = (X.InterfaceC694960R7r) r0
            boolean r0 = r0.LIZ(r8)
            if (r0 == 0) goto L19
            return
        L2c:
            r4 = 1
            r7.i = r4
            X.0QrG r0 = r7.LIZJ()
            r0.D40()
            java.lang.System.currentTimeMillis()
            X.0QrG r0 = r7.LIZJ()
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r5 = r0.vD0()
            X.0Qzs r0 = r7.LIZLLL()
            X.0R7x r6 = r0.ro()
            if (r6 == 0) goto L67
            com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace r0 = r5.j
            java.io.File r0 = r0.sv()
            java.lang.String r3 = r0.getPath()
            java.lang.String r0 = "getPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            long r0 = r5.i
            int r2 = (int) r0
            int r1 = r5.d
            int r0 = r5.e
            java.lang.String r1 = r6.LIZ(r2, r1, r0, r3)
            if (r1 != 0) goto L69
        L67:
            java.lang.String r1 = ""
        L69:
            X.0QrG r0 = r7.LIZJ()
            X.0RcP r0 = r0.oN()
            r0.getClass()
            X.0R8v r3 = new X.0R8v
            r3.<init>()
            com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace r0 = r5.j
            java.io.File r0 = r0.sv()
            java.lang.String r0 = r0.getPath()
            r3.LIZ = r0
            com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace r0 = r5.j
            java.io.File r0 = r0.M4()
            java.lang.String r0 = r0.getPath()
            r3.LIZIZ = r0
            X.0QrG r0 = r7.LIZJ()
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r0.l0()
            com.ss.android.ugc.asve.recorder.media.IMediaController r0 = r0.getMediaController()
            r3.LJ = r0
            r2 = 0
            r3.LIZLLL = r2
            r3.LJI = r4
            r3.LJFF = r2
            r3.LIZJ = r1
            X.0R7u r1 = new X.0R7u
            r1.<init>()
            r0 = 0
            r3.LIZ(r1, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.router.TeenRecordEditNextAction.LIZIZ(X.0R5P):void");
    }
}
