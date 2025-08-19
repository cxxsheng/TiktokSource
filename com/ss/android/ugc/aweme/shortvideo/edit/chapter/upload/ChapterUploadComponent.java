package com.ss.android.ugc.aweme.shortvideo.edit.chapter.upload;

import X.AbstractActivityC763900Tr7;
import X.AbstractC2274651Dts;
import X.C1897580zN3;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1897500zMv;
import X.InterfaceC1897660zNB;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import android.view.ViewGroup;
import com.bytedance.als.LogicComponent;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterReeditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.ChapterBarColorInfo;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.ss.ugc.aweme.creative.ChapterPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS613S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterUploadComponent extends LogicComponent<InterfaceC1897660zNB> implements InterfaceC680210QfQ, InterfaceC1897660zNB {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final ViewGroup g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC1897500zMv s0() {
        return (InterfaceC1897500zMv) this.c.getValue(this, h[1]);
    }

    public final C1897580zN3 t0() {
        return (C1897580zN3) this.f.getValue(this, h[4]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterUploadComponent.class, "activity", "getActivity()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterUploadComponent.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterUploadComponent.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterUploadComponent.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChapterUploadComponent.class, "videoEditChapterContext", "getVideoEditChapterContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC1897660zNB
    public final void Qa() {
        boolean z;
        Boolean boolValueOf;
        boolean z2;
        int iIntValue;
        InfiniChapterEditData infiniChapterEditData;
        ChapterReeditData chapterReeditData;
        boolean z3;
        List<ChapterDetail> listLJIIIZ = s0().LJIIIZ();
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = h;
        IChapterEditData iChapterEditData = (IChapterEditData) c680150QfK.getValue(this, kPropertyArr[2]);
        Intrinsics.checkNotNull(iChapterEditData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData");
        ChapterReeditData chapterReeditData2 = ((InfiniChapterEditData) iChapterEditData).getChapterReeditData();
        String aid = null;
        if (chapterReeditData2 != null) {
            ChapterReeditData chapterReeditDataCopy = chapterReeditData2.copy(chapterReeditData2.aid, chapterReeditData2.videoDownloadUrl, chapterReeditData2.coverDownloadUrl, chapterReeditData2.paymentReeditData, chapterReeditData2.chapterList, s0().LJIIIIZZ(), chapterReeditData2.chapterType, chapterReeditData2.chapterBarColor, chapterReeditData2.isSmart, chapterReeditData2.isReEdit, chapterReeditData2.chapterSource);
            if (chapterReeditDataCopy != null) {
                IChapterEditData iChapterEditData2 = (IChapterEditData) this.d.getValue(this, kPropertyArr[2]);
                Intrinsics.checkNotNull(iChapterEditData2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData");
                ((InfiniChapterEditData) iChapterEditData2).setChapterReeditData(chapterReeditDataCopy);
                if (listLJIIIZ.isEmpty()) {
                    t0().LIZLLL.LIZIZ(R.string.__res_0x7f1111a2);
                    return;
                }
                ChapterMob chapterMob = (ChapterMob) this.e.getValue(this, kPropertyArr[3]);
                String strLJIILLIIL = s0().LJIILLIIL();
                boolean z4 = listLJIIIZ instanceof Collection;
                if (z4 && listLJIIIZ.isEmpty()) {
                    z = false;
                } else {
                    Iterator<T> it = listLJIIIZ.iterator();
                    while (it.hasNext()) {
                        if (IMExtensionsKt.isNonNullOrEmpty(((ChapterDetail) it.next()).getDetail())) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z);
                String chapterAbstract = s0().LJIIJJI().getChapterAbstract();
                if (chapterAbstract != null) {
                    if (chapterAbstract.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolValueOf = Boolean.valueOf(z3);
                } else {
                    boolValueOf = null;
                }
                Boolean boolValueOf3 = Boolean.valueOf(!listLJIIIZ.isEmpty());
                if (z4 && listLJIIIZ.isEmpty()) {
                    z2 = false;
                } else {
                    Iterator<T> it2 = listLJIIIZ.iterator();
                    while (it2.hasNext()) {
                        List<ChapterPoint> points = ((ChapterDetail) it2.next()).getPoints();
                        if (points != null && !points.isEmpty()) {
                            z2 = true;
                            break;
                        }
                    }
                    z2 = false;
                }
                int size = listLJIIIZ.size();
                IChapterEditData iChapterEditData3 = (IChapterEditData) this.d.getValue(this, h[2]);
                if ((iChapterEditData3 instanceof InfiniChapterEditData) && (infiniChapterEditData = (InfiniChapterEditData) iChapterEditData3) != null && (chapterReeditData = infiniChapterEditData.getChapterReeditData()) != null) {
                    aid = chapterReeditData.getAid();
                }
                chapterMob.LJIILIIL(strLJIILLIIL, boolValueOf2, boolValueOf, boolValueOf3, null, z2, size, aid);
                List<ChapterBarColorModel> chapterBarColor = s0().LJIIJJI().getChapterBarColor();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(chapterBarColor, 10));
                for (ChapterBarColorModel chapterBarColorModel : chapterBarColor) {
                    ChapterBarColorInfo chapterBarColorInfo = new ChapterBarColorInfo();
                    chapterBarColorInfo.timestamp = (int) chapterBarColorModel.getTimestamp();
                    chapterBarColorInfo.color = chapterBarColorModel.getColor();
                    arrayList.add(chapterBarColorInfo);
                }
                chapterReeditDataCopy.setChapterBarColor(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
                Integer chapterType = s0().LJIIJJI().getChapterType();
                if (chapterType != null) {
                    chapterReeditDataCopy.setChapterType(chapterType.intValue());
                }
                List<ChapterInfo> chapterList = chapterReeditDataCopy.getChapterList();
                chapterList.clear();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
                for (ChapterDetail chapterDetail : listLJIIIZ) {
                    Intrinsics.checkNotNullParameter(chapterDetail, "<this>");
                    ChapterInfo chapterInfo = new ChapterInfo();
                    chapterInfo.desc = chapterDetail.getDesc();
                    chapterInfo.timestamp = (int) chapterDetail.getTimestamp();
                    chapterInfo.detail = chapterDetail.getDetail();
                    chapterInfo.points = new ArrayList();
                    for (ChapterPoint chapterPoint : chapterDetail.getPoints()) {
                        com.ss.ugc.aweme.ChapterPoint chapterPoint2 = new com.ss.ugc.aweme.ChapterPoint();
                        chapterPoint2.desc = chapterPoint.getDesc();
                        chapterPoint2.detail = chapterPoint.getDetail();
                        Integer type = chapterPoint.getType();
                        if (type != null) {
                            iIntValue = type.intValue();
                        } else {
                            iIntValue = 1;
                        }
                        chapterPoint2.type = iIntValue;
                        List<com.ss.ugc.aweme.ChapterPoint> list = chapterInfo.points;
                        if (list != null) {
                            list.add(chapterPoint2);
                        }
                    }
                    arrayList2.add(chapterInfo);
                }
                chapterList.addAll(arrayList2);
                ChapterService chapterService = ChapterService.Companion.get();
                String aid2 = chapterReeditDataCopy.getAid();
                List<? extends ChapterInfo> list2 = CollectionsKt___CollectionsKt.toList(chapterList);
                String strLJIIIIZZ = s0().LJIIIIZZ();
                Integer chapterType2 = s0().LJIIJJI().getChapterType();
                String json = GsonUtil.toJson(s0().LJIILL());
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                chapterService.LJ(aid2, list2, strLJIIIIZZ, chapterType2, json, new ALambdaS613S0200000_37(this, chapterReeditDataCopy, 7));
                ViewGroup viewGroup = this.g;
                if (viewGroup != null) {
                    ViewExtensionsKt.LJIIIIZZ(viewGroup);
                }
            }
        }
    }

    public ChapterUploadComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, AbstractActivityC763900Tr7.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC1897500zMv.class);
        this.d = C680170QfM.LIZ(diContainer, IChapterEditData.class);
        this.e = C680170QfM.LIZ(diContainer, ChapterMob.class);
        this.f = C680170QfM.LIZ(diContainer, C1897580zN3.class);
        this.g = (ViewGroup) parent.findViewById(R.id.wa2);
    }
}
