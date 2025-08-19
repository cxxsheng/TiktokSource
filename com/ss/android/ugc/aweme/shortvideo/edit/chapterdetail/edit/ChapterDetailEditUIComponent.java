package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.C1883060yzd;
import X.C1897580zN3;
import X.C1897830zNS;
import X.C678260QcH;
import X.C680150QfK;
import X.C680170QfM;
import X.C730500SeL;
import X.C765500Tth;
import X.InterfaceC1897670zNC;
import X.InterfaceC1897700zNF;
import X.InterfaceC1897740zNJ;
import X.InterfaceC680210QfQ;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS35S0000100_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterDetailEditUIComponent extends UISlotComponent<InterfaceC1897700zNF, ChapterDetailEditScene, C1897830zNS, C678260QcH> implements InterfaceC1897700zNF, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public boolean f;
    public final C680150QfK g;
    public final C680150QfK h;
    public boolean i;
    public final Function0<C1897830zNS> j;
    public final Function0<C678260QcH> k;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1897830zNS> getDefaultStates() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C678260QcH> getSceneActions() {
        return this.k;
    }

    public final VideoChapterManager t0() {
        return (VideoChapterManager) this.b.getValue(this, l[0]);
    }

    public final ChapterMob u0() {
        return (ChapterMob) this.c.getValue(this, l[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterDetailEditUIComponent.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterDetailEditUIComponent.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterDetailEditUIComponent.class, "chapterContext", "getChapterContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterDetailEditUIComponent.class, "chapterContainerApi", "getChapterContainerApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapterdetail/player/ChapterPlayerContainerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChapterDetailEditUIComponent.class, "detailContainerApi", "getDetailContainerApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapterdetail/edit/ChapterDetailContainerApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ChapterDetailEditUIComponent.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl6);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void s0(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        setState(new ALambdaS88S1000000_37(content, 37));
        t0().h.pause();
        ((InterfaceC1897740zNJ) this.g.getValue(this, l[4])).Ud0().LJI(Boolean.TRUE);
    }

    @Override // X.InterfaceC1897700zNF
    public final void BL0(long j) {
        this.i = true;
        if (((ArrayList) t0().g).size() == 20) {
            C1883060yzd c1883060yzd = ((C1897580zN3) this.d.getValue(this, l[2])).LIZLLL;
            String string = C765500Tth.LIZIZ().getString(R.string.__res_0x7f1111d0, 20);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1883060yzd.getClass();
            CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), string);
            u0().LJIILL("chapter_number");
            return;
        }
        if (!t0().LJIIJ(t0().h.LIZLLL())) {
            ((C1897580zN3) this.d.getValue(this, l[2])).LIZLLL.LIZIZ(R.string.__res_0x7f1111d2);
            u0().LJIILL("time_interval");
            return;
        }
        this.f = true;
        t0().h.pause();
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = l;
        InterfaceC1897670zNC interfaceC1897670zNC = (InterfaceC1897670zNC) c680150QfK.getValue(this, kPropertyArr[3]);
        Boolean bool = Boolean.TRUE;
        interfaceC1897670zNC.dM0(bool);
        setState(new ALambdaS35S0000100_37(j, 2));
        ((InterfaceC1897740zNJ) this.g.getValue(this, kPropertyArr[4])).Ud0().LJI(bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterDetailEditUIComponent(C730500SeL parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, VideoChapterManager.class);
        this.c = C680170QfM.LIZ(diContainer, ChapterMob.class);
        this.d = C680170QfM.LIZ(diContainer, C1897580zN3.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC1897670zNC.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC1897740zNJ.class);
        this.h = C680170QfM.LIZ(diContainer, IChapterEditData.class);
        this.j = AFLambdaS335S0000000_37.get$arr$(660);
        this.k = new ALambdaS868S0100000_37(this, 395);
    }
}
