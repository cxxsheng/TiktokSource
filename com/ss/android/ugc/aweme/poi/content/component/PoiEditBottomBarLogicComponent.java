package com.ss.android.ugc.aweme.poi.content.component;

import X.C0KNM;
import X.C0KNO;
import X.C680150QfK;
import X.C680170QfM;
import X.C701690RXo;
import X.C709450RlU;
import X.InterfaceC383470Ety;
import X.InterfaceC520690KNk;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.images.ImageTextStickerParam;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS0S0600200_12;
import kotlin.jvm.internal.ALambdaS12S1110000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes5.dex */
public final class PoiEditBottomBarLogicComponent extends LogicComponent<InterfaceC520690KNk> implements InterfaceC520690KNk, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final PoiEditBottomBarLogicComponent b;
    public final C680150QfK c;
    public InterfaceC679930Qey d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PoiEditBottomBarLogicComponent.class, "poiModel", "getPoiModel()Lcom/ss/android/ugc/aweme/poi/content/model/PoiImageEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    public PoiEditBottomBarLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, C709450RlU.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC520690KNk
    public final void qS(Context ctx, final VideoPublishEditModel model, long j) {
        String str;
        boolean z;
        boolean z2;
        String strJoinToString$default;
        List<String> textList;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(model, "model");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Activity activity = (Activity) ctx;
        if (this.d == null) {
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = ctx.getString(R.string.__res_0x7f11737b);
            this.d = CreativeStyleProgressFactory.LIZ(ctx, 1228, creativeStyleProgressBuilder);
        }
        InterfaceC679930Qey interfaceC679930Qey = this.d;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.show();
        }
        final Intent intent = new Intent();
        intent.putExtra("extra_images_chosen_music", C701690RXo.LJ().LIZ);
        boolean z3 = false;
        if (model.getImageAlbumData() == null) {
            CreativeMonitorExperiment.LIZIZ(4, null, "edit finished with no image");
            InterfaceC679930Qey interfaceC679930Qey2 = this.d;
            if (interfaceC679930Qey2 != null) {
                interfaceC679930Qey2.dismiss();
            }
            activity.setResult(0, intent);
            PublishNoLandingStack publishNoLandingStack = model.getEditReportModel().getPublishNoLandingStack();
            if (publishNoLandingStack != null) {
                publishNoLandingStack.processActivityStack(true, AFLambdaS365S0000000_12.get$arr$(591));
            }
            CreativeMonitorExperiment.LJII("life_comment_image_edit_save_time", new PoiEditBottomBarLogicComponent$saveEditing$1$mobResult$1(System.currentTimeMillis() - jCurrentTimeMillis, model, false, null));
            CreativeMonitorExperiment.LJII("poi_comment_draft_pic_action", new ALambdaS12S1110000_9(false, model, (String) null, 1));
            return;
        }
        ArrayList arrayList = new ArrayList();
        String stringExtra = activity.getIntent().getStringExtra("extra_enter_edit_content_source");
        Iterator<T> it = model.getImageAlbumData().getImageAlbumItems().iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            ImageEditBean imageEditBean = (ImageEditBean) it.next();
            C0KNM c0knm = new C0KNM();
            c0knm.LIZIZ = imageEditBean.getOriginalImageInfo().getFilePath();
            c0knm.LIZLLL = Boolean.valueOf(imageEditBean.getHdrInfo().getEnableHDRNet());
            if (imageEditBean.getFilterInfo().getFilterId().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            c0knm.LJ = Boolean.valueOf(z);
            imageEditBean.hasCropped();
            if (model.getBeautyModel().getUseBeauty() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0knm.LJFF = Boolean.valueOf(z2);
            c0knm.LJII = VideoPublishEditModelExtKt.LJIJJ(model);
            ArrayList<ImageStickerItemModel> stickers = imageEditBean.getStickerInfo().getStickers();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stickers, 10));
            Iterator<ImageStickerItemModel> it2 = stickers.iterator();
            while (it2.hasNext()) {
                ImageStickerItemModel next = it2.next();
                int type = next.getType();
                String filePath = next.getFilePath();
                if (filePath == null) {
                    filePath = "";
                }
                ImageTextStickerParam textParam = next.getTextParam();
                if (textParam != null && (textList = textParam.getTextList()) != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(textList, "\n", null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default = null;
                }
                arrayList2.add(new C0KNO(type, filePath, strJoinToString$default));
            }
            c0knm.LIZJ = arrayList2;
            c0knm.LJIIIIZZ = Intrinsics.areEqual(stringExtra, "shoot");
            arrayList.add(c0knm);
            z3 = false;
        }
        VEImagePublishEditPresenter vEImagePublishEditPresenter = new VEImagePublishEditPresenter((LifecycleOwner) activity, z3, z3, 14);
        String creationId = model.getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        vEImagePublishEditPresenter.LIZ(model, str, new ALambdaS0S0600200_12(arrayList, intent, model, j, ctx, this, activity, jCurrentTimeMillis, 1), new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.poi.content.component.PoiEditBottomBarLogicComponent$saveEditing$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2) {
                num.intValue();
                String msg = str2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                InterfaceC679930Qey interfaceC679930Qey3 = this.this$0.d;
                if (interfaceC679930Qey3 != null) {
                    interfaceC679930Qey3.dismiss();
                }
                activity.setResult(0, intent);
                activity.finish();
                VideoPublishEditModel videoPublishEditModel = model;
                CreativeMonitorExperiment.LJII("life_comment_image_edit_save_time", new PoiEditBottomBarLogicComponent$saveEditing$1$mobResult$1(System.currentTimeMillis() - jCurrentTimeMillis, videoPublishEditModel, false, msg));
                CreativeMonitorExperiment.LJII("poi_comment_draft_pic_action", new ALambdaS12S1110000_9(false, videoPublishEditModel, msg, 1));
                return Unit.INSTANCE;
            }
        });
    }
}
