package com.ss.android.ugc.aweme.poi.content.viewmodel;

import X.C0S5Q;
import X.C1DRD;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC693250R1c;
import X.InterfaceC719760S5b;
import Y.ACListenerS64S0101000_17;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.ImageAdjustViewModel;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.poi.content.scene.PoiImageEditingRootScene;
import com.ss.android.ugc.aweme.privewedit.PreviewImageItemScene;
import com.ss.android.ugc.aweme.privewedit.adapter.ImagesEditPagerSceneAdapter;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.List;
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
public final class ImageAdjustConfig implements InterfaceC693250R1c {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final Scene b;
    public final Lazy c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final FragmentActivity LIZ() {
        return (FragmentActivity) this.f.getValue(this, i[2]);
    }

    public final VideoPublishEditModel LIZIZ() {
        return (VideoPublishEditModel) this.d.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImageAdjustConfig.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ImageAdjustConfig.class, "imagesEditPagerSceneAdapter", "getImagesEditPagerSceneAdapter()Lcom/ss/android/ugc/aweme/privewedit/adapter/ImagesEditPagerSceneAdapter;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ImageAdjustConfig.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void LIZJ(int i2) {
        ((C0S5Q) this.h.getValue()).d11();
        ImageEditBean imageEditBean = LIZIZ().getImageAlbumData().getImageAlbumItems().get(i2);
        if (imageEditBean.getImageAdjustInfo() == null) {
            imageEditBean.setImageAdjustInfo(new ImageAdjustInfo(1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f));
        }
        ImageAdjustViewModel imageAdjustViewModel = (ImageAdjustViewModel) this.g.getValue();
        String creationId = LIZIZ().getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        String originFilePathBeforeCheck = imageEditBean.getOriginalImageInfo().getOriginFilePathBeforeCheck();
        ImageAdjustInfo imageAdjustInfo = imageEditBean.getImageAdjustInfo();
        Intrinsics.checkNotNull(imageAdjustInfo);
        imageAdjustViewModel.Zk1(i2, creationId, imageAdjustInfo, originFilePathBeforeCheck);
        ImageAdjustMobClick.LIZ(i2, LIZIZ());
    }

    @Override // X.InterfaceC693250R1c
    public final void onClick(View view) {
        PoiImageEditingRootScene poiImageEditingRootScene;
        boolean z;
        PreviewImageItemScene currentScene;
        boolean z2;
        Scene scene = this.b;
        if ((scene instanceof PoiImageEditingRootScene) && (poiImageEditingRootScene = (PoiImageEditingRootScene) scene) != null) {
            int i2 = poiImageEditingRootScene.z;
            InterfaceC719760S5b interfaceC719760S5b = (InterfaceC719760S5b) this.c.getValue();
            if (interfaceC719760S5b != null) {
                interfaceC719760S5b.pause(true);
            }
            ImagesEditPagerSceneAdapter imagesEditPagerSceneAdapter = (ImagesEditPagerSceneAdapter) this.e.getValue(this, i[1]);
            if (imagesEditPagerSceneAdapter != null && (currentScene = imagesEditPagerSceneAdapter.getCurrentScene()) != null) {
                List<BaseSticker> listLJLLI = currentScene.LLJLLL().LJLLI();
                if (listLJLLI != null && !listLJLLI.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                z = !z2;
            } else {
                z = false;
            }
            ArrayList<ImageStickerItemModel> stickers = LIZIZ().getImageAlbumData().getImageAlbumItems().get(i2).getStickerInfo().getStickers();
            if ((stickers == null || stickers.isEmpty()) && !z) {
                LIZJ(i2);
                return;
            }
            FragmentActivity fragmentActivityLIZ = LIZ();
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = LIZ().getString(R.string.__res_0x7f1107cd);
            c1drd.LIZIZ(LIZ().getString(R.string.__res_0x7f1107cb), new ACListenerS64S0101000_17(this, i2, 0));
            c1drd.LIZ(LIZ().getString(R.string.__res_0x7f1107ca), new DialogInterface.OnClickListener() { // from class: X.0S5f
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    dialogInterface.dismiss();
                }
            });
            CreativeStyleDialogFactory.LIZ(fragmentActivityLIZ, 1302, c1drd).show();
        }
    }

    public ImageAdjustConfig(ObjectContainer diContainer, Scene scene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = scene;
        this.c = GamoraAlsExtKt.LIZIZ(this, InterfaceC719760S5b.class);
        this.d = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.e = C680170QfM.LIZIZ(diContainer, ImagesEditPagerSceneAdapter.class);
        this.f = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS542S0200000_17(scene, this, 15));
        this.h = GamoraAlsExtKt.LIZ(this, C0S5Q.class);
    }
}
