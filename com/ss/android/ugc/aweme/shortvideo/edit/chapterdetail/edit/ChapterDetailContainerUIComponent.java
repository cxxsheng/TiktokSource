package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.AbstractC2274651Dts;
import X.C1897580zN3;
import X.C1897650zNA;
import X.C1897680zND;
import X.C1897800zNP;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C730500SeL;
import X.InterfaceC1897540zMz;
import X.InterfaceC1897630zN8;
import X.InterfaceC1897660zNB;
import X.InterfaceC1897670zNC;
import X.InterfaceC1897740zNJ;
import X.InterfaceC548090LUu;
import X.InterfaceC680210QfQ;
import X.InterfaceC763980TrF;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterDetailContainerUIComponent extends UISlotComponent<InterfaceC1897740zNJ, C1897800zNP, C1897650zNA, C1897680zND> implements InterfaceC1897740zNJ, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public GenerateSmartChapterWithFlowHelper c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public ChapterDetail f12425m;
    public final Function0<C1897650zNA> n;
    public final Function0<C1897680zND> o;
    public final C694510R5y<Boolean> p;
    public final C694510R5y<Boolean> q;

    @Override // X.InterfaceC1897690zNE
    public final void VI(boolean z) {
    }

    @Override // X.InterfaceC1897690zNE
    public final void f30(InterfaceC1897540zMz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1897740zNJ
    public final C694510R5y<Boolean> Dj0() {
        return this.q;
    }

    @Override // X.InterfaceC1897740zNJ
    public final C694510R5y<Boolean> Ud0() {
        return this.p;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1897650zNA> getDefaultStates() {
        return this.n;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1897680zND> getSceneActions() {
        return this.o;
    }

    @Override // X.InterfaceC1897690zNE
    public final void sK() {
        this.q.LJI(Boolean.FALSE);
    }

    public final InterfaceC1897670zNC A0() {
        return (InterfaceC1897670zNC) this.f.getValue(this, r[2]);
    }

    @Override // X.InterfaceC1897690zNE
    public final void Ju0() {
        GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = this.c;
        if (generateSmartChapterWithFlowHelper != null) {
            generateSmartChapterWithFlowHelper.LJIILIIL(LifecycleOwnerKt.getLifecycleScope(this));
        }
    }

    public final C1897580zN3 t0() {
        return (C1897580zN3) this.l.getValue(this, r[8]);
    }

    public final InterfaceC548090LUu u0() {
        return (InterfaceC548090LUu) this.d.getValue(this, r[0]);
    }

    public final VideoChapterManager x0() {
        return (VideoChapterManager) this.j.getValue(this, r[6]);
    }

    public final ChapterMob z0() {
        return (ChapterMob) this.i.getValue(this, r[5]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterDetailContainerUIComponent.class, "chapterGenerateApiComponent", "getChapterGenerateApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/smart/ChapterGenerateApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterDetailContainerUIComponent.class, "chapterGenerateAsyncApiComponent", "getChapterGenerateAsyncApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/smart/ChapterGenerateAsyncApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterDetailContainerUIComponent.class, "chapterPlayerContainerApi", "getChapterPlayerContainerApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapterdetail/player/ChapterPlayerContainerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterDetailContainerUIComponent.class, "chapterNaviApiComponent", "getChapterNaviApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterNaviApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChapterDetailContainerUIComponent.class, "chapterUploadComponent", "getChapterUploadComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/upload/ChapterUploadApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ChapterDetailContainerUIComponent.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ChapterDetailContainerUIComponent.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ChapterDetailContainerUIComponent.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ChapterDetailContainerUIComponent.class, "chapterContext", "getChapterContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl9);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00fa  */
    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailContainerUIComponent.onCreate():void");
    }

    @Override // X.InterfaceC1897690zNE
    public final void ZE(boolean z) {
        GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = this.c;
        if (generateSmartChapterWithFlowHelper != null) {
            generateSmartChapterWithFlowHelper.LIZ(z);
        }
    }

    public final void s0(String str, List list) {
        if (((ArrayList) list).isEmpty() && str.length() == 0) {
            A0().dM0(Boolean.FALSE);
            postState(AFLambdaS395S0000000_37.get$arr$(106));
        } else {
            A0().dM0(Boolean.TRUE);
            postState(AFLambdaS395S0000000_37.get$arr$(107));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterDetailContainerUIComponent(C730500SeL parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC548090LUu.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC1897630zN8.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC1897670zNC.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC763980TrF.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC1897660zNB.class);
        this.i = C680170QfM.LIZ(diContainer, ChapterMob.class);
        this.j = C680170QfM.LIZ(diContainer, VideoChapterManager.class);
        this.k = C680170QfM.LIZ(diContainer, IChapterEditData.class);
        this.l = C680170QfM.LIZ(diContainer, C1897580zN3.class);
        this.n = new ALambdaS868S0100000_37(this, 391);
        this.o = new ALambdaS868S0100000_37(this, 392);
        this.p = new C694510R5y<>();
        this.q = new C694510R5y<>();
    }
}
