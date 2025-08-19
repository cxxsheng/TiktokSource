package com.ss.android.ugc.gamora.editor.toolbar.optimize.config;

import X.AbstractC2274651Dts;
import X.C0RDW;
import X.C0S4I;
import X.C1776250wDM;
import X.C1G59;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC719760S5b;
import X.InterfaceC719780S5d;
import X.InterfaceC719890S5o;
import android.content.Context;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.ImageAdjustViewModel;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ImageAdjustConfig extends AbsToolbarItemConfiguration {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13908t;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13909m;
    public final C680150QfK n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final C680160QfL r;
    public final Lazy s;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083310;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.IMAGE_ADJUST;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13909m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return LJJJJI().isImageEditMode();
    }

    public final C0S4I LJJJJ() {
        return (C0S4I) this.r.getValue(this, f13908t[1]);
    }

    public final VideoPublishEditModel LJJJJI() {
        return (VideoPublishEditModel) this.n.getValue(this, f13908t[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImageAdjustConfig.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ImageAdjustConfig.class, "imageSceneAdapter", "getImageSceneAdapter()Lcom/ss/android/ugc/aweme/privewedit/adapter/IImageEditItemSceneAdapter;", 0);
        Reflection.property1(propertyReference1Impl2);
        f13908t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r10) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ImageAdjustConfig.onClick(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIIJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getString(R.string.__res_0x7f1107c9);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getString(R.string.__res_0x7f1107bc);
    }

    public ImageAdjustConfig(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f13909m = diContainer;
        this.n = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.o = GamoraAlsExtKt.LIZIZ(this, InterfaceC719760S5b.class);
        this.p = GamoraAlsExtKt.LIZIZ(this, InterfaceC719780S5d.class);
        this.q = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS542S0200000_17(parentScene, this, 122));
        this.r = C680170QfM.LIZIZ(diContainer, C0S4I.class);
        this.s = GamoraAlsExtKt.LIZIZ(this, InterfaceC719890S5o.class);
    }

    public final void LJJJJIZL(boolean z, boolean z2) {
        int iIntValue;
        Integer currentPosition;
        C0S4I c0s4iLJJJJ = LJJJJ();
        if (c0s4iLJJJJ != null && (currentPosition = c0s4iLJJJJ.getCurrentPosition()) != null) {
            iIntValue = currentPosition.intValue();
        } else {
            iIntValue = 0;
        }
        ImageEditBean imageEditBean = LJJJJI().getImageAlbumData().getImageAlbumItems().get(iIntValue);
        if (imageEditBean.getImageAdjustInfo() == null) {
            C1G59.LJIILIIL(C1776250wDM.LIZIZ, "ImageAdjust: showPanel imageAdjustInfo is null generate new instance");
            imageEditBean.setImageAdjustInfo(new ImageAdjustInfo(1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f));
        }
        if (z) {
            LJJJJI().setCoverPublishModel(new CoverPublishModel(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, null, false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false));
        }
        ImageAdjustViewModel imageAdjustViewModel = (ImageAdjustViewModel) this.q.getValue();
        String creationId = LJJJJI().getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        String originFilePathBeforeCheck = imageEditBean.getOriginalImageInfo().getOriginFilePathBeforeCheck();
        ImageAdjustInfo imageAdjustInfo = imageEditBean.getImageAdjustInfo();
        Intrinsics.checkNotNull(imageAdjustInfo);
        imageAdjustViewModel.Zk1(iIntValue, creationId, imageAdjustInfo, originFilePathBeforeCheck);
        C0S4I c0s4iLJJJJ2 = LJJJJ();
        if (c0s4iLJJJJ2 != null) {
            c0s4iLJJJJ2.LJJJJLL();
        }
        if (z2) {
            ImageAdjustMobClick.LIZ(iIntValue, LJJJJI());
        }
    }
}
