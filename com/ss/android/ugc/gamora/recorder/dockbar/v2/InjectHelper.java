package com.ss.android.ugc.gamora.recorder.dockbar.v2;

import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C681620Qhh;
import X.C681630Qhi;
import X.C681640Qhj;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC682730QjU;
import X.InterfaceC683350QkU;
import X.InterfaceC684500QmL;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC689590QuY;
import X.InterfaceC730710Seg;
import android.content.Intent;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class InjectHelper implements InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13985m;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C681640Qhj f;
    public final C681620Qhh g;
    public final C681630Qhi h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC687550QrG LIZ() {
        return (InterfaceC687550QrG) this.d.getValue(this, f13985m[2]);
    }

    public final ShortVideoContext LIZIZ() {
        return (ShortVideoContext) this.b.getValue(this, f13985m[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InjectHelper.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InjectHelper.class, "intent", "getIntent()Landroid/content/Intent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InjectHelper.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InjectHelper.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InjectHelper.class, "avAlbumApiComponent", "getAvAlbumApiComponent()Lcom/ss/android/ugc/aweme/album/als/AlbumApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InjectHelper.class, "editLiveNoticeStickerApi", "getEditLiveNoticeStickerApi()Lcom/ss/android/ugc/aweme/livenoticesticker/main/EditLiveNoticeStickerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InjectHelper.class, "commentStickerComponent", "getCommentStickerComponent()Lcom/ss/android/ugc/aweme/commentsticker/CommentStickerComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InjectHelper.class, "recordPermissionApi", "getRecordPermissionApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InjectHelper.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InjectHelper.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InjectHelper.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InjectHelper.class, "exitApiComponent", "getExitApiComponent()Lcom/ss/android/ugc/gamora/recorder/exit/ExitApiComponent;", 0);
        Reflection.property1(propertyReference1Impl12);
        f13985m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public InjectHelper(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.c = C680170QfM.LIZ(diContainer, Intent.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.f = new C681640Qhj(diContainer);
        this.g = new C681620Qhh(diContainer);
        this.h = new C681630Qhi(diContainer);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC682730QjU.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC683350QkU.class);
    }

    public final <T extends InterfaceC383470Ety> void LIZJ(Class<T> calzz, Function1<? super T, Unit> onReady) {
        Intrinsics.checkNotNullParameter(calzz, "calzz");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        ObjectContainerExtensionsKt.LIZIZ(this.a, calzz, new ALambdaS893S0100000_9((Function1) onReady, 1120));
    }
}
