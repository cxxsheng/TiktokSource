package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos;

import X.AbstractC1074940dyD;
import X.C1068860doP;
import X.C1071570dsm;
import X.C1071610dsq;
import X.C1071690dsy;
import X.C1072310dty;
import X.C1074960dyF;
import X.C1074970dyG;
import X.C1074980dyH;
import X.C1075010dyK;
import X.C1075030dyM;
import X.C1076210e0G;
import X.InterfaceC1068150dnG;
import X.InterfaceC1072220dtp;
import X.InterfaceC1074910dyA;
import android.view.View;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.component.common.RootUIModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public abstract class BasePhotosVH extends AbstractC1074940dyD<C1068860doP, InterfaceC1072220dtp, C1072310dty> implements InterfaceC1074910dyA {
    public final ChainLifecycleOwner i;
    public final OwnerViewModelLazy j;
    public C1071570dsm k;
    public final PhotosVHComponentsRoot l;

    /* renamed from: m, reason: collision with root package name */
    public final C1074960dyF f7738m;
    public final C1074970dyG n;
    public final C1074980dyH o;

    public abstract int getCardType();

    @Override // X.AbstractC1078560e43, X.InterfaceC1068150dnG
    public final BasePhotosVH getOwner() {
        return this;
    }

    @Override // X.InterfaceC1074910dyA
    public final C1074980dyH getDataContext() {
        return this.o;
    }

    @Override // X.InterfaceC1074910dyA
    public final C1074970dyG getViewContext() {
        return this.n;
    }

    @Override // X.InterfaceC1074910dyA
    public final C1071570dsm LLLLLLLLLL() {
        C1071570dsm c1071570dsm = this.k;
        if (c1071570dsm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardConfig");
            return null;
        }
        return c1071570dsm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1078560e43
    public final void i2() {
        C1071610dsq c1071610dsq;
        this.l.LIZ();
        QUIManager qUIManager = this.h;
        C1072310dty c1072310dty = (C1072310dty) this.g;
        if (c1072310dty == null) {
            c1071610dsq = null;
        } else {
            c1071610dsq = new C1071610dsq(this, (C1068860doP) this.c.LIZ, c1072310dty);
            c1071610dsq.c = new C1071690dsy(c1071610dsq.b, c1072310dty, new WeakReference(getContext()));
        }
        qUIManager.bind(RootUIModule.class, c1071610dsq);
        this.l.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePhotosVH(View itemView, C1075010dyK<C1068860doP> vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.i = C1076210e0G.LIZIZ(this);
        this.j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 25), null);
        PhotosVHComponentsRoot photosVHComponentsRoot = new PhotosVHComponentsRoot(this);
        this.l = photosVHComponentsRoot;
        photosVHComponentsRoot.onViewCreated();
        this.f7738m = new C1074960dyF(this);
        this.n = new C1074970dyG(itemView, this);
        this.o = new C1074980dyH(this);
    }
}
