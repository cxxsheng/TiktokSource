package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C0S4N;
import X.C0S4R;
import X.C0SFO;
import X.C0SZ4;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C713850Rsa;
import X.C716190RwM;
import X.C733090SiW;
import X.C733480Sj9;
import X.InterfaceC731620Sg9;
import X.InterfaceC732900SiD;
import X.InterfaceC732920SiF;
import X.InterfaceC737140Sp3;
import X.InterfaceC741680SwN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class SubtitleStickerBinding extends BaseDataBinding {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final DataBindingBizType b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final DataBindingBizType getBizType() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final EditStickerAdaptApi LIZLLL() {
        return (EditStickerAdaptApi) this.c.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SubtitleStickerBinding.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SubtitleStickerBinding.class, "subtitleApi", "getSubtitleApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SubtitleStickerBinding.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SubtitleStickerBinding.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = pack.getEditor().LJIILJJIL();
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iNLEStickerEditorRuntimeLJIILJJIL.LJFF(nLEModelLJIIIZ);
    }

    public SubtitleStickerBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_SUB_TITLE_STICKER;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
        this.c = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniSubtitleApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 479));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void GK(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        Intrinsics.checkNotNullParameter(pack, "pack");
        EditStickerAdaptApi editStickerAdaptApiLIZLLL = LIZLLL();
        if (editStickerAdaptApiLIZLLL != null && (interfaceC737140Sp3Hf0 = editStickerAdaptApiLIZLLL.hf0()) != null) {
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC731620Sg9.class, new ALambdaS240S0300000_17((List) list, (List<InfoStickerParams>) this, (SubtitleStickerBinding) pack, (InterfaceC741680SwN) 61));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void ZI0(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        Intrinsics.checkNotNullParameter(pack, "pack");
        try {
            List listLJ = LJ(pack, list);
            EditStickerAdaptApi editStickerAdaptApiLIZLLL = LIZLLL();
            if (editStickerAdaptApiLIZLLL != null && (interfaceC737140Sp3Hf0 = editStickerAdaptApiLIZLLL.hf0()) != null) {
                interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC731620Sg9.class, new ALambdaS240S0300000_17(listLJ, (List<InfoStickerParams>) this, (SubtitleStickerBinding) pack, (InterfaceC741680SwN) 60));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bin1.sub6", "oa", "java/lang/Exception", ProfileManager.VERSION);
            C716190RwM.LIZJ.LJII(e);
        }
    }

    public static void LJI(InfoStickerModel infoStickerModel, InfoStickerParams infoStickerParams) {
        Integer num;
        Integer num2;
        Integer num3;
        String str;
        String str2;
        C713850Rsa subtitleStyle;
        C713850Rsa subtitleStyle2;
        C713850Rsa subtitleStyle3;
        C713850Rsa subtitleStyle4;
        C713850Rsa subtitleStyle5;
        C713850Rsa subtitleStyle6;
        String str3 = null;
        if (infoStickerModel != null) {
            if (infoStickerParams != null && (subtitleStyle6 = infoStickerParams.getSubtitleStyle()) != null) {
                num = subtitleStyle6.LIZLLL;
            } else {
                num = null;
            }
            Intrinsics.checkNotNull(num);
            infoStickerModel.mAlign = num.intValue();
            if (infoStickerParams != null && (subtitleStyle5 = infoStickerParams.getSubtitleStyle()) != null) {
                num2 = subtitleStyle5.LIZIZ;
            } else {
                num2 = null;
            }
            Intrinsics.checkNotNull(num2);
            infoStickerModel.mColor = num2.intValue();
            if (infoStickerParams != null && (subtitleStyle4 = infoStickerParams.getSubtitleStyle()) != null) {
                num3 = subtitleStyle4.LIZJ;
            } else {
                num3 = null;
            }
            Intrinsics.checkNotNull(num3);
            infoStickerModel.mBgMode = num3.intValue();
            if (infoStickerParams != null && (subtitleStyle3 = infoStickerParams.getSubtitleStyle()) != null) {
                str = subtitleStyle3.LJ;
            } else {
                str = null;
            }
            infoStickerModel.mFontId = str;
            if (infoStickerParams != null && (subtitleStyle2 = infoStickerParams.getSubtitleStyle()) != null) {
                str2 = subtitleStyle2.LJFF;
            } else {
                str2 = null;
            }
            infoStickerModel.mFontType = str2;
            if (infoStickerParams != null && (subtitleStyle = infoStickerParams.getSubtitleStyle()) != null) {
                str3 = subtitleStyle.LJI;
            }
            infoStickerModel.mFontPath = str3;
        }
    }

    public static List LJ(InterfaceC741680SwN interfaceC741680SwN, List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((VeDiffInfo) it.next()).getSlotId());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                BaseStickerParams baseStickerParamsLJIJI = interfaceC741680SwN.getEditor().LJIILJJIL().LJIJI((String) it2.next());
                if (baseStickerParamsLJIJI != null) {
                    arrayList2.add(baseStickerParamsLJIJI);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                if (next instanceof InfoStickerParams) {
                    arrayList3.add(next);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object next2 = it4.next();
                if (((BaseStickerParams) next2).getType() == BaseStickerParams.Type.AUTO_SUBTITLE) {
                    arrayList4.add(next2);
                }
            }
            return arrayList4;
        }
        return null;
    }

    public final void LJFF(InterfaceC741680SwN interfaceC741680SwN, InfoStickerModel infoStickerModel) {
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC732900SiD editor;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732920SiF infoStickerEditApi;
        IEditPageEventsDelegate iEditPageEventsDelegateJy2;
        InterfaceC732900SiD editor2;
        long jFc1 = ((InfiniWindowsPreviewApi) this.f.getValue(this, h[3])).fc1();
        if (infoStickerModel != null) {
            List<StickerItemModel> list = infoStickerModel.stickers;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((StickerItemModel) obj).isSubtitle()) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                    EditStickerAdaptApi editStickerAdaptApiLIZLLL = LIZLLL();
                    if (editStickerAdaptApiLIZLLL != null && (iEditPageEventsDelegateJy2 = editStickerAdaptApiLIZLLL.jy()) != null && (editor2 = iEditPageEventsDelegateJy2.getEditor()) != null) {
                        String uuid = interfaceC741680SwN.getData().getUuid();
                        String uuid2 = stickerItemModel.uuid;
                        Intrinsics.checkNotNullExpressionValue(uuid2, "uuid");
                        editor2.LJJZ(uuid, uuid2);
                    }
                }
            }
            List<StickerItemModel> list2 = infoStickerModel.stickers;
            if (list2 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (((StickerItemModel) obj2).isSubtitle()) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    StickerItemModel stickerItemModel2 = (StickerItemModel) next;
                    if (stickerItemModel2.startTime <= jFc1 && jFc1 <= stickerItemModel2.endTime) {
                        if (next != null) {
                            EditStickerAdaptApi editStickerAdaptApiLIZLLL2 = LIZLLL();
                            if (editStickerAdaptApiLIZLLL2 != null && (interfaceC737140Sp3Hf0 = editStickerAdaptApiLIZLLL2.hf0()) != null && (infoStickerEditApi = interfaceC737140Sp3Hf0.getInfoStickerEditApi()) != null) {
                                infoStickerEditApi.Qg0(interfaceC741680SwN.getData().getUuid(), new C0S4N(129, Integer.valueOf(infoStickerModel.mColor), Integer.valueOf(infoStickerModel.mBgMode), Integer.valueOf(infoStickerModel.mAlign), (String) null, infoStickerModel.mFontId, infoStickerModel.mFontType, infoStickerModel.mFontPath));
                            }
                            EditStickerAdaptApi editStickerAdaptApiLIZLLL3 = LIZLLL();
                            if (editStickerAdaptApiLIZLLL3 != null && (iEditPageEventsDelegateJy = editStickerAdaptApiLIZLLL3.jy()) != null && (editor = iEditPageEventsDelegateJy.getEditor()) != null) {
                                editor.LJJJJZ(interfaceC741680SwN.getData().getUuid());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void wS(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InfoStickerParams infoStickerParams;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        C0SZ4 infoStickerApi;
        List<C733480Sj9> listB60;
        Object next;
        List<StickerItemModel> list2;
        Object next2;
        String str;
        float fFloatValue;
        Float f;
        Float f2;
        Intrinsics.checkNotNullParameter(pack, "pack");
        try {
            List listLJ = LJ(pack, list);
            if (listLJ != null) {
                infoStickerParams = (InfoStickerParams) CollectionsKt___CollectionsKt.first(listLJ);
            } else {
                infoStickerParams = null;
            }
            LJI(pack.getData().getStickerData().getInfoStickerModel(), infoStickerParams);
            LJFF(pack, pack.getData().getStickerData().getInfoStickerModel());
            InfoStickerModel infoStickerModel = pack.getData().getStickerData().getInfoStickerModel();
            if (infoStickerModel != null && (list2 = infoStickerModel.stickers) != null) {
                for (StickerItemModel stickerItemModel : list2) {
                    if (listLJ != null) {
                        Iterator it = listLJ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next2 = it.next();
                                if (Intrinsics.areEqual(stickerItemModel.uuid, ((InfoStickerParams) next2).getUuid())) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        InfoStickerParams infoStickerParams2 = (InfoStickerParams) next2;
                        if (infoStickerParams2 != null) {
                            stickerItemModel.scale = infoStickerParams2.getScale();
                            stickerItemModel.rotateAngle = infoStickerParams2.getRotation();
                            stickerItemModel.x = infoStickerParams2.getX();
                            stickerItemModel.y = infoStickerParams2.getY();
                            C713850Rsa subtitleStyle = infoStickerParams2.getSubtitleStyle();
                            if (subtitleStyle != null) {
                                str = subtitleStyle.LJII;
                            } else {
                                str = null;
                            }
                            stickerItemModel.path = str;
                            C713850Rsa subtitleStyle2 = infoStickerParams2.getSubtitleStyle();
                            float fFloatValue2 = 0.0f;
                            if (subtitleStyle2 != null && (f2 = subtitleStyle2.LJIIIIZZ) != null) {
                                fFloatValue = f2.floatValue();
                            } else {
                                fFloatValue = 0.0f;
                            }
                            stickerItemModel.initWidth = fFloatValue;
                            C713850Rsa subtitleStyle3 = infoStickerParams2.getSubtitleStyle();
                            if (subtitleStyle3 != null && (f = subtitleStyle3.LJIIIZ) != null) {
                                fFloatValue2 = f.floatValue();
                            }
                            stickerItemModel.initHeight = fFloatValue2;
                        }
                    }
                }
            }
            EditStickerAdaptApi editStickerAdaptApiLIZLLL = LIZLLL();
            if (editStickerAdaptApiLIZLLL != null && (interfaceC737140Sp3Hf0 = editStickerAdaptApiLIZLLL.hf0()) != null && (infoStickerApi = interfaceC737140Sp3Hf0.getInfoStickerApi()) != null && (listB60 = infoStickerApi.b60()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listB60) {
                    if (obj instanceof C733090SiW) {
                        arrayList.add(obj);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C733090SiW c733090SiW = (C733090SiW) it2.next();
                    for (C0SFO c0sfo : c733090SiW.W) {
                        if (listLJ != null) {
                            Iterator it3 = listLJ.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    if (Intrinsics.areEqual(c0sfo.LIZIZ.getStickerUuid(), ((InfoStickerParams) next).getUuid())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            InfoStickerParams infoStickerParams3 = (InfoStickerParams) next;
                            if (infoStickerParams3 != null) {
                                InfoStickerBizModel infoStickerBizModel = c0sfo.LIZIZ;
                                String uuid = infoStickerParams3.getUuid();
                                if (uuid == null) {
                                    uuid = "";
                                }
                                infoStickerBizModel.setStickerUuid(uuid);
                                c733090SiW.LLIIZ((int) infoStickerParams3.getStartTime(), c0sfo.LIZIZ.getStickerUuid());
                                c733090SiW.LLIILZL((int) infoStickerParams3.getEndTime(), c0sfo.LIZIZ.getStickerUuid());
                                c733090SiW.f2231O.LJJIIZ().setInnerScale(infoStickerParams3.getScale());
                                if (!C0S4R.LIZ()) {
                                    c733090SiW.f2231O.LJJIIZ().getHelpBoxView().setScale(infoStickerParams3.getScale());
                                }
                                c733090SiW.f2231O.LIZ(-infoStickerParams3.getRotation());
                                c733090SiW.f2231O.setAlpha(1.0f);
                                c733090SiW.f2231O.LJII(infoStickerParams3.getX(), infoStickerParams3.getY());
                            }
                        }
                    }
                }
            }
            InfiniSubtitleApi infiniSubtitleApi = (InfiniSubtitleApi) this.d.getValue(this, h[1]);
            if (infiniSubtitleApi != null) {
                infiniSubtitleApi.Aa();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bin1.sub6", "ou", "java/lang/Exception", ProfileManager.VERSION);
            C716190RwM.LIZJ.LJII(e);
        }
    }
}
