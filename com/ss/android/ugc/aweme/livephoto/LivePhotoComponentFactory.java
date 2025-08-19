package com.ss.android.ugc.aweme.livephoto;

import X.C0R23;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680540Qfx;
import X.C683260QkL;
import X.C685830QoU;
import X.C689290Qu4;
import X.C691940QyL;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import X.InterfaceC694670R6o;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class LivePhotoComponentFactory implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C689290Qu4 e;
    public final C685830QoU f;
    public final C680540Qfx g;
    public final C691940QyL h;
    public final C680150QfK i;
    public final C683260QkL j;
    public final C680160QfL k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11090m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final FragmentActivity LIZIZ() {
        return (FragmentActivity) this.c.getValue(this, n[1]);
    }

    public final InterfaceC690940Qwj LIZJ() {
        return (InterfaceC690940Qwj) this.f.getValue(this, n[4]);
    }

    public final InterfaceC687550QrG LIZLLL() {
        return (InterfaceC687550QrG) this.d.getValue(this, n[2]);
    }

    public final C0R23 LJ() {
        return (C0R23) this.e.getValue(this, n[3]);
    }

    public final InterfaceC692890Qzs LJFF() {
        return (InterfaceC692890Qzs) this.i.getValue(this, n[7]);
    }

    public final RecordRatioApiComponent LJI() {
        return (RecordRatioApiComponent) this.j.getValue(this, n[8]);
    }

    public final ShortVideoContext LJII() {
        return (ShortVideoContext) this.b.getValue(this, n[0]);
    }

    public final InterfaceC688630Qt0 LJIIIIZZ() {
        return (InterfaceC688630Qt0) this.g.getValue(this, n[5]);
    }

    public final boolean LJIIIZ() {
        int iI0;
        if (LIZLLL().uK()) {
            iI0 = LIZLLL().JQ();
        } else {
            iI0 = LIZLLL().i0();
        }
        if (LIZLLL().getCameraFacing() == 1) {
            if (iI0 != 0 && (iI0 == 1 || iI0 == 2)) {
                return true;
            }
        } else if (iI0 != 0) {
            if (iI0 != 1) {
                if (iI0 == 2) {
                    return LIZLLL().UT0();
                }
            } else {
                return LIZLLL().UT0();
            }
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LivePhotoComponentFactory.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LivePhotoComponentFactory.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LivePhotoComponentFactory.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(LivePhotoComponentFactory.class, "filterApiComponent", "getFilterApiComponent()Lcom/bytedance/creativex/recorder/filter/api/FilterApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(LivePhotoComponentFactory.class, "beautyApi", "getBeautyApi()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(LivePhotoComponentFactory.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(LivePhotoComponentFactory.class, "preMusicApiComponent", "getPreMusicApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/mvtemplate/choosemedia/music/AlbumPreMusicComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(LivePhotoComponentFactory.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(LivePhotoComponentFactory.class, "recordRatioApiComponent", "getRecordRatioApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(LivePhotoComponentFactory.class, "creationXBizApi", "getCreationXBizApi()Lcom/ss/android/ugc/aweme/shortvideo/xbiz/ICreationXBizRecordApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    public LivePhotoComponentFactory(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.c = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = new C689290Qu4(diContainer);
        this.f = new C685830QoU(diContainer);
        this.g = new C680540Qfx(diContainer);
        this.h = new C691940QyL(diContainer);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.j = new C683260QkL(diContainer);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC694670R6o.class);
        this.f11090m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 357));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent LIZ(com.bytedance.objectcontainer.ObjectContainer r17, X.AbstractC2274651Dts r18) {
        /*
            r16 = this;
            java.lang.String r0 = "diContainer"
            r6 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "parentScene"
            r5 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent r4 = new com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent
            X.0QyA r10 = new X.0QyA
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.LivePhotoPreRecordDuration.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r11 = r0.intValue()
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            r8 = 1
            java.lang.String r1 = "tool_record_live_photo_max_duration"
            r7 = 31744(0x7c00, float:4.4483E-41)
            r0 = 3000(0xbb8, float:4.204E-42)
            int r12 = r2.getIntValue(r8, r1, r7, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.LivePhotoOnlyAfterRecordScore.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r9 = r0.floatValue()
            r0 = 0
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb2
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.ensureReady()
            com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService r0 = r0.benchmarkService()
            float r3 = r0.getByteBenchVideoRecordScore()
            X.0kqJ r2 = X.C1339120kqJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "livephoto onlyAfterRecord targetScore: "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = " recordSceneScore:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            int r0 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r0 > 0) goto Lb2
            r14 = 1
        L6e:
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 2000(0x7d0, float:2.803E-42)
            java.lang.String r0 = "tool_record_live_photo_extract_frame_interval"
            int r13 = r2.getIntValue(r8, r0, r7, r1)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.ToolsRecordFixLivephotoStopRecord.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r15 = r0.booleanValue()
            r10.<init>(r11, r12, r13, r14, r15)
            r4.<init>(r6, r5, r10)
            kotlin.jvm.internal.ALambdaS335S0300000_16 r1 = new kotlin.jvm.internal.ALambdaS335S0300000_16
            r0 = 0
            r2 = r16
            r1.<init>(r2, r4, r5, r0)
            r4.u1 = r1
            kotlin.jvm.internal.ALambdaS900S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS900S0100000_16
            r0 = 305(0x131, float:4.27E-43)
            r1.<init>(r2, r0)
            r4.v1 = r1
            kotlin.jvm.internal.ALambdaS847S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS847S0100000_16
            r0 = 332(0x14c, float:4.65E-43)
            r1.<init>(r2, r0)
            r4.x1 = r1
            kotlin.jvm.internal.ALambdaS847S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS847S0100000_16
            r0 = 333(0x14d, float:4.67E-43)
            r1.<init>(r2, r0)
            r4.y1 = r1
            return r4
        Lb2:
            r14 = 0
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livephoto.LivePhotoComponentFactory.LIZ(com.bytedance.objectcontainer.ObjectContainer, X.1Dts):com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent");
    }
}
