package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player;

import X.AbstractC1071590dso;
import X.C1071660dsv;
import X.C1072200dtn;
import X.C1075030dyM;
import X.InterfaceC1068150dnG;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public abstract class BasePlayPresenter extends AbstractC1071590dso {
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS855S0100000_24(this, 68), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 69), null);
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 67), null);
    public final OwnerViewModelLazy l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 66), null);

    /* renamed from: m, reason: collision with root package name */
    public Boolean f7752m;

    public abstract boolean LJJJJL(String str);

    public abstract boolean LJJJJLI(String str);

    public final C1075030dyM LJJJJ() {
        return (C1075030dyM) this.j.getValue();
    }

    public final C1071660dsv LJJJJI() {
        return (C1071660dsv) this.k.getValue();
    }

    public final C1072200dtn LJJJJIZL() {
        return (C1072200dtn) this.i.getValue();
    }

    public final boolean LJJJJJL() {
        if (Intrinsics.areEqual(this.f7752m, Boolean.FALSE)) {
            return true;
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LLIIIZ(getContext())) {
            return true;
        }
        return false;
    }
}
