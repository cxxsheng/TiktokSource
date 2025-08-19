package com.ss.android.ugc.gamora.editor.share;

import X.AbstractC2274651Dts;
import X.C0S3S;
import X.C0TQX;
import X.C1776250wDM;
import X.C1G59;
import X.C2274291DtI;
import X.C513490JyC;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC716480Rwp;
import X.InterfaceC716500Rwr;
import X.InterfaceC719760S5b;
import X.InterfaceC719860S5l;
import Y.AObjectS287S0100000_17;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class EditShareComponent extends LogicComponent<InterfaceC716500Rwr> implements InterfaceC716500Rwr, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final EditShareComponent c;
    public final Lazy d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final Lazy h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13857m;
    public String n;
    public final AObjectS287S0100000_17 o;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CopyOnWriteArrayList<String> s0() {
        return (CopyOnWriteArrayList) this.d.getValue();
    }

    public final VideoPublishEditModel t0() {
        return (VideoPublishEditModel) this.e.getValue(this, p[0]);
    }

    public final InterfaceC716300RwX u0() {
        return (InterfaceC716300RwX) this.f.getValue(this, p[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC719860S5l) this.h.getValue()).sb0().observe(this.b, this.o);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InterfaceC719860S5l) this.h.getValue()).sb0().removeObserver(this.o);
    }

    @Override // X.InterfaceC716500Rwr
    public final boolean eK0() {
        VideoPublishEditModel videoPublishEditModelT0 = t0();
        int iIntValue = ((Number) this.l.getValue()).intValue();
        Object value = this.f13857m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return C0TQX.LIZLLL(videoPublishEditModelT0, iIntValue, (IFamiliarToolsServiceProxy) value);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditShareComponent.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditShareComponent.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditShareComponent.class, "imagesProgressBarApi", "getImagesProgressBarApi()Lcom/ss/android/ugc/aweme/image/ImagesProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EditShareComponent.class, "editNextApi", "getEditNextApi()Lcom/ss/android/ugc/gamora/editor/story/EditNextApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EditShareComponent.class, "diffComponent", "getDiffComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/differ/EditAwemeDifferApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(EditShareComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC716500Rwr
    public final void LLIILII(boolean z) {
        String str;
        if (z) {
            str = "click_download_icon";
        } else {
            str = "click_share_icon";
        }
        CreativeMonitorExperiment.LJII("edit_page_share_btn", new ALambdaS142S1100000_17(this, str, 62));
        x0(z);
    }

    public final void x0(boolean z) {
        String str;
        if (z) {
            str = "click_download_icon";
        } else {
            str = "click_share_icon";
        }
        this.n = str;
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        builder.LJJJZ();
        builder.LJJJLL();
        builder.LJJLIIIIJ(!z);
        builder.LJJLI(true);
        Boolean bool = Boolean.TRUE;
        builder.LJJL(bool);
        builder.needShieldPublishPrivateCell(bool);
        builder.LJJLIIIJ(z);
        builder.LJJLIL(u0().JF());
        builder.LJJJJLL();
        builder.LJJJJL();
        builder.LJIIIZ(DuxUnitExtensionKt.dp2px(95));
        builder.LJIIIIZZ("edit_share_btn");
        builder.LJII("camera");
        builder.LJJLIIIJJIZ(this.n);
        builder.LJJLIIIJILLIZJL(new ALambdaS954S0100000_17(this, 119));
        try {
            CommonFeedServiceImpl.LJJJ().LJJIJIIJIL(C2274291DtI.LJ(this), new LongPressDialogConfig(builder));
            InterfaceC719760S5b interfaceC719760S5b = (InterfaceC719760S5b) this.g.getValue(this, p[2]);
            if (interfaceC719760S5b != null) {
                interfaceC719760S5b.stop();
            }
            u0().tc(false, false, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.sha.edi23", "slonpre9di", "java/lang/Exception", ProfileManager.VERSION);
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), "打开面板失败");
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StoryEditBottomBarScene >>> showLongPressDialog error : ");
            sb.append(e.getMessage());
            C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
        }
    }

    public EditShareComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = this;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(478));
        this.e = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC719760S5b.class);
        this.h = GamoraAlsExtKt.LIZ(this, InterfaceC719860S5l.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC716480Rwp.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0S3S.class);
        this.j = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1146));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1009));
        this.f13857m = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS309S0000000_12.get$arr$(549));
        this.n = "";
        u0().cH0().observe(this, new C513490JyC(new ALambdaS901S0100000_17(this, 843)));
        this.o = new AObjectS287S0100000_17(this, 161);
    }
}
