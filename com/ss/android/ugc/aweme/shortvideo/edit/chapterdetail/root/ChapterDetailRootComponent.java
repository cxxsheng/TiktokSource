package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root;

import X.AbstractActivityC763900Tr7;
import X.C1897580zN3;
import X.C1898070zNq;
import X.C680150QfK;
import X.C680170QfM;
import X.C730490SeK;
import X.C730500SeL;
import X.C730510SeM;
import X.InterfaceC1897500zMv;
import X.InterfaceC680210QfQ;
import X.InterfaceC763930TrA;
import X.InterfaceC763980TrF;
import android.content.Intent;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterReeditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.VideoPublishChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.VideoSmartChapterType;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.ss.ugc.aweme.creative.ChapterPoint;
import com.ss.ugc.aweme.creative.ChapterToolsInfo;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterDetailRootComponent extends UISlotComponent<InterfaceC763980TrF, C730500SeL, C730490SeK, C730510SeM> implements InterfaceC680210QfQ, InterfaceC763980TrF {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final Function0<C730490SeK> i;
    public final Function0<C730510SeM> j;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C730490SeK> getDefaultStates() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C730510SeM> getSceneActions() {
        return this.j;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<C730500SeL> getSceneInstance() {
        return new ALambdaS868S0100000_37(this, 442);
    }

    @Override // X.InterfaceC763980TrF
    public final void Ss0() {
        postState(new ALambdaS901S0100000_17(this, 137));
    }

    public final AbstractActivityC763900Tr7 s0() {
        return (AbstractActivityC763900Tr7) this.b.getValue(this, k[0]);
    }

    public final IChapterEditData t0() {
        return (IChapterEditData) this.h.getValue(this, k[7]);
    }

    public final InterfaceC1897500zMv u0() {
        return (InterfaceC1897500zMv) this.c.getValue(this, k[1]);
    }

    public final C1897580zN3 x0() {
        return (C1897580zN3) this.g.getValue(this, k[6]);
    }

    public final String H40() {
        Intent intentV4 = s0().v4();
        if (intentV4 != null) {
            return intentV4.getStringExtra("entrance_text");
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterDetailRootComponent.class, "activity", "getActivity()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterDetailRootComponent.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterDetailRootComponent.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterDetailRootComponent.class, "downLoadComponent", "getDownLoadComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/reedit/ChapterReeditApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChapterDetailRootComponent.class, "chapterManagerInstance", "getChapterManagerInstance()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ChapterDetailRootComponent.class, "videoContext", "getVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ChapterDetailRootComponent.class, "videoEditChapterContext", "getVideoEditChapterContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ChapterDetailRootComponent.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl8);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // X.InterfaceC763980TrF
    public final void LLLIIIL() {
        boolean z;
        Boolean boolValueOf;
        boolean z2;
        InfiniChapterEditData infiniChapterEditData;
        ChapterReeditData chapterReeditData;
        boolean z3;
        ChapterToolsInfo chapterToolsInfo;
        List<ChapterDetail> chapterRecommendDetail;
        String chapterAbstract;
        boolean zLJIILIIL = u0().LJIILIIL();
        Chapter chapterLJIIJJI = u0().LJIIJJI();
        chapterLJIIJJI.setChapterType(Integer.valueOf(zLJIILIIL ? 1 : 0));
        t0().setDraftChapter(chapterLJIIJJI);
        if (s0().isFinishing()) {
            return;
        }
        if (chapterLJIIJJI.getChapterDetails().isEmpty() && (chapterAbstract = chapterLJIIJJI.getChapterAbstract()) != null && chapterAbstract.length() > 0) {
            ((C1897580zN3) this.f.getValue(this, k[5])).LIZLLL.LIZIZ(R.string.__res_0x7f117763);
            return;
        }
        Intent intent = new Intent();
        if ((!chapterLJIIJJI.getChapterDetails().isEmpty()) && (chapterToolsInfo = chapterLJIIJJI.getChapterToolsInfo()) != null && (chapterRecommendDetail = chapterToolsInfo.getChapterRecommendDetail()) != null && chapterRecommendDetail.isEmpty()) {
            t0().getPublishModel().setChapterRecommendSource(3);
        }
        intent.putExtra("chapter_recommend_source", t0().getPublishModel().getChapterRecommendSource());
        intent.putExtra("recommend_chapter_apply_status", t0().getPublishModel().getRecommendChapterApplyStatus());
        if (t0() instanceof VideoPublishChapterEditData) {
            IChapterEditData iChapterEditDataT0 = t0();
            Intrinsics.checkNotNull(iChapterEditDataT0, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.chapter.VideoPublishChapterEditData");
            VideoPublishEditModel model = ((VideoPublishChapterEditData) iChapterEditDataT0).getModel();
            Intrinsics.checkNotNull(model, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra("edit_model", (Serializable) model);
        } else if (t0() instanceof InfiniChapterEditData) {
            IChapterEditData iChapterEditDataT02 = t0();
            Intrinsics.checkNotNull(iChapterEditDataT02, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData");
            CreationData creationData = ((InfiniChapterEditData) iChapterEditDataT02).getCreationData();
            Intrinsics.checkNotNull(creationData, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra("edit_creation_model", (Serializable) creationData);
        }
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            AbstractActivityC763900Tr7 abstractActivityC763900Tr7S0 = s0();
            largeTransaction.getClass();
            LargeTransaction.LJII(abstractActivityC763900Tr7S0, -1, intent);
        } else {
            s0().setResult(-1, intent);
        }
        if (x0().LIZIZ) {
            x0().LIZLLL.LIZIZ(R.string.__res_0x7f1111e7);
        }
        ChapterMob chapterMob = (ChapterMob) this.d.getValue(this, k[2]);
        String strLJIILLIIL = u0().LJIILLIIL();
        List<ChapterDetail> chapterDetails = chapterLJIIJJI.getChapterDetails();
        if ((chapterDetails instanceof Collection) && chapterDetails.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = chapterDetails.iterator();
            while (it.hasNext()) {
                if (IMExtensionsKt.isNonNullOrEmpty(((ChapterDetail) it.next()).getDetail())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        String chapterAbstract2 = chapterLJIIJJI.getChapterAbstract();
        String aid = null;
        if (chapterAbstract2 != null) {
            if (chapterAbstract2.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolValueOf = Boolean.valueOf(z3);
        } else {
            boolValueOf = null;
        }
        Boolean boolValueOf3 = Boolean.valueOf(!chapterLJIIJJI.getChapterDetails().isEmpty());
        String strH40 = H40();
        List<ChapterDetail> chapterDetails2 = chapterLJIIJJI.getChapterDetails();
        if ((chapterDetails2 instanceof Collection) && chapterDetails2.isEmpty()) {
            z2 = false;
        } else {
            Iterator<T> it2 = chapterDetails2.iterator();
            while (it2.hasNext()) {
                List<ChapterPoint> points = ((ChapterDetail) it2.next()).getPoints();
                if (points != null && !points.isEmpty()) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        int size = chapterLJIIJJI.getChapterDetails().size();
        IChapterEditData iChapterEditDataT03 = t0();
        if ((iChapterEditDataT03 instanceof InfiniChapterEditData) && (infiniChapterEditData = (InfiniChapterEditData) iChapterEditDataT03) != null && (chapterReeditData = infiniChapterEditData.getChapterReeditData()) != null) {
            aid = chapterReeditData.getAid();
        }
        chapterMob.LJIILIIL(strLJIILLIIL, boolValueOf2, boolValueOf, boolValueOf3, strH40, z2, size, aid);
        postState(AFLambdaS373S0000000_17.get$arr$(37));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0152  */
    @Override // X.InterfaceC763980TrF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCancel() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root.ChapterDetailRootComponent.onCancel():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterDetailRootComponent(ChapterParentScene parent, ObjectContainer diContainer) {
        InfiniChapterEditData infiniChapterEditData;
        ChapterReeditData chapterReeditData;
        String str;
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, AbstractActivityC763900Tr7.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC1897500zMv.class);
        this.d = C680170QfM.LIZ(diContainer, ChapterMob.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC763930TrA.class);
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, VideoChapterManager.class);
        C680150QfK c680150QfKLIZ2 = C680170QfM.LIZ(diContainer, C1897580zN3.class);
        this.f = c680150QfKLIZ2;
        this.g = C680170QfM.LIZ(diContainer, C1897580zN3.class);
        this.h = C680170QfM.LIZ(diContainer, IChapterEditData.class);
        KProperty<?>[] kPropertyArr = k;
        ((VideoChapterManager) c680150QfKLIZ.getValue(this, kPropertyArr[4])).LJIJI(t0());
        IChapterEditData iChapterEditDataT0 = t0();
        if ((iChapterEditDataT0 instanceof InfiniChapterEditData) && (infiniChapterEditData = (InfiniChapterEditData) iChapterEditDataT0) != null && (chapterReeditData = infiniChapterEditData.getChapterReeditData()) != null) {
            InterfaceC1897500zMv interfaceC1897500zMvU0 = u0();
            if (chapterReeditData.isSmart()) {
                str = ProfileManager.VERSION;
            } else {
                str = "-2";
            }
            interfaceC1897500zMvU0.LJII(str);
        }
        C1897580zN3 c1897580zN3 = (C1897580zN3) c680150QfKLIZ2.getValue(this, kPropertyArr[5]);
        VideoSmartChapterType videoSmartChapterTypeLIZ = C1898070zNq.LIZ(t0());
        c1897580zN3.getClass();
        Intrinsics.checkNotNullParameter(videoSmartChapterTypeLIZ, "<set-?>");
        c1897580zN3.LJ = videoSmartChapterTypeLIZ;
        this.i = new ALambdaS848S0100000_17(this, 180);
        this.j = new ALambdaS868S0100000_37(this, 441);
    }
}
