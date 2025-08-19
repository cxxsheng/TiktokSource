package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C0T53;
import X.C0T54;
import X.C0TEN;
import X.C0TMB;
import X.C0TRM;
import X.C0TSP;
import X.C16YZ;
import X.C2325508x8;
import X.C718210Rzc;
import X.C718420Rzx;
import X.InterfaceC746230T8w;
import X.InterfaceC748370THc;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.IAVMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.recommend.RecommendFrameResult;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class PublishExtensionComponent implements AVPublishExtensionComponent, C16YZ {
    public final Context a;
    public final Lifecycle b;
    public final PublishData c;
    public final C0TMB d;
    public final InterfaceC746230T8w e;
    public final ExtensionDataRepo f;
    public final InterfaceC748370THc g;
    public final Lazy h;

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final C16YZ dataContainer() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final Context getComponentContext() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final void mobPoiLoadEnd() {
        InterfaceC748370THc interfaceC748370THc = this.g;
        if (interfaceC748370THc != null) {
            interfaceC748370THc.mobPoiLoadEnd();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final void mobPoiLoadStart() {
        InterfaceC748370THc interfaceC748370THc = this.g;
        if (interfaceC748370THc != null) {
            interfaceC748370THc.mobPoiLoadStart();
        }
    }

    @Override // X.C16YZ
    public final BaseShortVideoContext sE() {
        return C718210Rzc.LIZ(this.c);
    }

    @Override // X.C16YZ
    public final void Eq() {
        this.c.getMobData().getEditReportModel().setNonCommerceAnchor(null);
    }

    @Override // X.C16YZ
    public final void GK() {
        this.c.getMicroAppData().setMicroAppModel(null);
    }

    @Override // X.C16YZ
    public final CommerceModel getCommerceModel() {
        return C0TRM.LIZIZ(C718210Rzc.LIZ(this.c));
    }

    @Override // X.C16YZ
    public final String getContentText() {
        C0TMB c0tmb = this.d;
        if (c0tmb != null) {
            return c0tmb.ZC();
        }
        return null;
    }

    @Override // X.C16YZ
    public final String getTitleText() {
        String titleText;
        C0TMB c0tmb = this.d;
        if (c0tmb == null || (titleText = c0tmb.getTitleText()) == null) {
            return "";
        }
        return titleText;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final IAVMentionEditText mentionEditText() {
        C0TMB c0tmb = this.d;
        if (c0tmb != null) {
            return c0tmb.Gw0();
        }
        return null;
    }

    @Override // X.C16YZ
    public final List<PoiStruct> Ne() {
        PublishData publishData = this.c;
        C0T4E businessType = publishData.getBusinessType();
        if (businessType instanceof C0T52) {
            publishData.getBusinessType().getClass();
            return LIZIZ();
        }
        if (businessType instanceof C0T4G) {
            publishData.getBusinessType().getClass();
            return LIZIZ();
        }
        if (businessType instanceof C0T53) {
            publishData.getBusinessType().getClass();
            return LIZIZ();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.C16YZ
    public final String getContributionHotSpot() {
        PublishData publishData = this.c;
        C0T4E businessType = publishData.getBusinessType();
        if (businessType instanceof C0T52) {
            publishData.getBusinessType().getClass();
            return null;
        }
        if (businessType instanceof C0T4G) {
            publishData.getBusinessType().getClass();
            return this.c.getHotSpotData().getContributionHotSpot();
        }
        if (businessType instanceof C0T53) {
            publishData.getBusinessType().getClass();
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.C16YZ
    public final boolean yB() {
        if (!TextUtils.isEmpty(this.c.getMicroAppData().getMicroAppId()) || this.c.getMicroAppData().getMicroAppModel() != null) {
            if (!C0T54.LJ(this.c) || this.c.getPositionData().getPoiIndirect() == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C16YZ
    public final String yI() throws UnsupportedBranchException {
        PublishData publishData = this.c;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                RecommendFrameResult recommendFrameResult = ((CreationDataPublishData) publishData).getCreationData().getEditorData().getRecommendFrameResult();
                if (recommendFrameResult != null) {
                    return recommendFrameResult.getServerAlgorithmUri();
                }
                return null;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // X.C16YZ
    public final Triple<String, Integer, Integer> getPublishCover() throws UnsupportedBranchException {
        String coverUrl;
        String coverImagePath = this.c.getPublishModel().getCoverImagePath();
        Pair pairLIZ = LIZ(coverImagePath);
        if (pairLIZ != null) {
            return new Triple<>(coverImagePath, pairLIZ.getFirst(), pairLIZ.getSecond());
        }
        PublishData publishData = this.c;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData());
                if (infiniPackData != null) {
                    coverUrl = infiniPackData.getCoverUrl();
                } else {
                    coverUrl = null;
                }
                Pair pairLIZ2 = LIZ(coverUrl);
                if (pairLIZ2 == null) {
                    return null;
                }
                return new Triple<>(coverUrl, pairLIZ2.getFirst(), pairLIZ2.getSecond());
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    public final List<PoiStruct> LIZIZ() throws UnsupportedBranchException {
        List<InteractStickerStruct> pluginStickerStructs;
        if (this.f.getUpdateAnchor().getValue() != null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        PublishData publishData = this.c;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                Iterator<T> it = ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData().iterator();
                while (it.hasNext()) {
                    InteractStickerData interactStickerData = ((InfiniPackData) it.next()).getStickerData().getInteractStickerData();
                    if (interactStickerData != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : pluginStickerStructs) {
                            if (((InteractStickerStruct) obj).getType() == 1) {
                                arrayList2.add(obj);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (((InteractStickerStruct) next).getPoiStruct() != null) {
                                arrayList3.add(next);
                            }
                        }
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            PoiStruct poiStruct = ((InteractStickerStruct) it3.next()).getPoiStruct();
                            if (poiStruct != null) {
                                arrayList.add(C2325508x8.LIZ(C2325508x8.LIZJ(poiStruct), PoiStruct.class));
                            }
                        }
                    }
                }
                List<PoiStruct> listSubList = arrayList.subList(0, Math.min(arrayList.size(), 3));
                Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                return listSubList;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    @Override // X.C16YZ
    public final List<List<String>> Qp() throws UnsupportedBranchException {
        ?? EmptyList;
        List<StickerItemModel> list;
        String str;
        ArrayList arrayList = new ArrayList();
        PublishData publishData = this.c;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                Iterator it = ((CreationDataPublishData) publishData).getCreationData().getEditorData().getPackData().iterator();
                while (it.hasNext()) {
                    InfoStickerModel infoStickerModel = ((InfiniPackData) it.next()).getStickerData().getInfoStickerModel();
                    if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : list) {
                            StickerItemModel stickerItemModel = (StickerItemModel) obj;
                            if (stickerItemModel.isSubtitle() && (str = stickerItemModel.path) != null && !StringsKt__StringsKt.isBlank(str)) {
                                arrayList2.add(obj);
                            }
                        }
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            EmptyList.add(((StickerItemModel) it2.next()).path);
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    arrayList.add(EmptyList);
                }
                return arrayList;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // X.C16YZ
    public final VideoBindMaterial getVideoBindMaterial() {
        HashTagMentionEditText hashTagMentionEditTextGw0;
        HashTagMentionEditText hashTagMentionEditTextGw02;
        HashTagMentionEditText hashTagMentionEditTextGw03;
        HashTagMentionEditText hashTagMentionEditTextGw04;
        HashTagMentionEditText hashTagMentionEditText = null;
        if (this.c.getBusinessType().LIZIZ) {
            PublishData publishData = this.c;
            if (publishData instanceof EditModelPublishData) {
                VideoPublishEditModel editModel = ((EditModelPublishData) publishData).getEditModel();
                C0TMB c0tmb = this.d;
                if (c0tmb != null) {
                    hashTagMentionEditTextGw04 = c0tmb.Gw0();
                } else {
                    hashTagMentionEditTextGw04 = null;
                }
                if (hashTagMentionEditTextGw04 instanceof HashTagMentionEditText) {
                    hashTagMentionEditText = hashTagMentionEditTextGw04;
                }
                return C0TSP.LIZIZ(editModel, hashTagMentionEditText);
            }
            if (publishData instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                C0TMB c0tmb2 = this.d;
                if (c0tmb2 != null) {
                    hashTagMentionEditTextGw03 = c0tmb2.Gw0();
                } else {
                    hashTagMentionEditTextGw03 = null;
                }
                if (hashTagMentionEditTextGw03 instanceof HashTagMentionEditText) {
                    hashTagMentionEditText = hashTagMentionEditTextGw03;
                }
                return C0TSP.LIZJ(creationData, hashTagMentionEditText);
            }
            throw new IllegalStateException();
        }
        PublishData publishData2 = this.c;
        C0T4E businessType = publishData2.getBusinessType();
        if (businessType instanceof C0T52) {
            publishData2.getBusinessType().getClass();
            return null;
        }
        if (businessType instanceof C0T4G) {
            publishData2.getBusinessType().getClass();
            PublishData publishData3 = this.c;
            if (publishData3 instanceof EditModelPublishData) {
                VideoPublishEditModel editModel2 = ((EditModelPublishData) publishData3).getEditModel();
                C0TMB c0tmb3 = this.d;
                if (c0tmb3 != null) {
                    hashTagMentionEditTextGw02 = c0tmb3.Gw0();
                } else {
                    hashTagMentionEditTextGw02 = null;
                }
                if (hashTagMentionEditTextGw02 instanceof HashTagMentionEditText) {
                    hashTagMentionEditText = hashTagMentionEditTextGw02;
                }
                return C0TSP.LIZIZ(editModel2, hashTagMentionEditText);
            }
            if (publishData3 instanceof CreationDataPublishData) {
                CreationData creationData2 = ((CreationDataPublishData) publishData3).getCreationData();
                C0TMB c0tmb4 = this.d;
                if (c0tmb4 != null) {
                    hashTagMentionEditTextGw0 = c0tmb4.Gw0();
                } else {
                    hashTagMentionEditTextGw0 = null;
                }
                if (hashTagMentionEditTextGw0 instanceof HashTagMentionEditText) {
                    hashTagMentionEditText = hashTagMentionEditTextGw0;
                }
                return C0TSP.LIZJ(creationData2, hashTagMentionEditText);
            }
            throw new IllegalStateException();
        }
        if (businessType instanceof C0T53) {
            publishData2.getBusinessType().getClass();
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.C16YZ
    public final String xb() {
        String strLIZIZ;
        String strLIZIZ2;
        if (this.c.getBusinessType().LIZIZ) {
            PublishData publishData = this.c;
            if (publishData instanceof EditModelPublishData) {
                strLIZIZ2 = C718420Rzx.LIZ(((EditModelPublishData) publishData).getEditModel());
            } else if (publishData instanceof CreationDataPublishData) {
                strLIZIZ2 = C718420Rzx.LIZIZ(((CreationDataPublishData) publishData).getCreationData());
            } else {
                throw new IllegalStateException();
            }
            Intrinsics.checkNotNull(strLIZIZ2);
            return strLIZIZ2;
        }
        PublishData publishData2 = this.c;
        C0T4E businessType = publishData2.getBusinessType();
        if (businessType instanceof C0T52) {
            publishData2.getBusinessType().getClass();
            return "";
        }
        if (businessType instanceof C0T4G) {
            publishData2.getBusinessType().getClass();
            PublishData publishData3 = this.c;
            if (publishData3 instanceof EditModelPublishData) {
                strLIZIZ = C718420Rzx.LIZ(((EditModelPublishData) publishData3).getEditModel());
            } else if (publishData3 instanceof CreationDataPublishData) {
                strLIZIZ = C718420Rzx.LIZIZ(((CreationDataPublishData) publishData3).getCreationData());
            } else {
                throw new IllegalStateException();
            }
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "whenDataBranch(...)");
            return strLIZIZ;
        }
        if (businessType instanceof C0T53) {
            publishData2.getBusinessType().getClass();
            return "";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static Pair LIZ(String str) {
        if (str != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            int i = options.outWidth;
            if (i > 0 && options.outHeight > 0) {
                return new Pair(Integer.valueOf(i), Integer.valueOf(options.outHeight));
            }
            return null;
        }
        return null;
    }

    @Override // X.C16YZ
    public final void setCommerceModel(CommerceModel commerceModel) {
        CommerceModel commerceModel2 = commerceModel;
        PublishData publishData = this.c;
        if (commerceModel2 == null) {
            commerceModel2 = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        publishData.setCommerceModel(commerceModel2);
        C0TEN.LIZ(this.c, AnchorStage.ON_PUBLISH, "mixCommerce", null);
        C0TMB c0tmb = this.d;
        if (c0tmb != null) {
            c0tmb.ws();
        }
        InterfaceC746230T8w interfaceC746230T8w = this.e;
        if (interfaceC746230T8w != null) {
            interfaceC746230T8w.pJ0((String) this.h.getValue());
        }
    }

    public PublishExtensionComponent(Context context, Lifecycle _lifecycle, PublishData publishData, C0TMB c0tmb, InterfaceC746230T8w interfaceC746230T8w, ExtensionDataRepo extensionDataRepo, InterfaceC748370THc interfaceC748370THc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        this.a = context;
        this.b = _lifecycle;
        this.c = publishData;
        this.d = c0tmb;
        this.e = interfaceC746230T8w;
        this.f = extensionDataRepo;
        this.g = interfaceC748370THc;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 290));
    }
}
