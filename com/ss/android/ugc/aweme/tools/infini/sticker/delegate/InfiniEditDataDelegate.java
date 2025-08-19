package com.ss.android.ugc.aweme.tools.infini.sticker.delegate;

import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC733940Sjt;
import X.InterfaceC736820SoX;
import X.InterfaceC737310SpK;
import X.InterfaceC737360SpP;
import X.InterfaceC737500Spd;
import X.InterfaceC737620Spp;
import X.InterfaceC737630Spq;
import X.InterfaceC737660Spt;
import X.InterfaceC737870SqE;
import X.InterfaceC738130Sqe;
import X.InterfaceC738290Squ;
import X.InterfaceC738410Sr6;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.ReadTextModel;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniEditDataDelegate implements IEditDataDelegate, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13472m;
    public final Lazy n;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZ() {
        return (CreationData) this.b.getValue(this, o[0]);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final boolean LJIIIIZZ() {
        return CreationReviewerExtKt.LLLIIL(LIZ());
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final boolean LJLJJLL() {
        return CreationReviewerExtKt.LLLZ(LIZ());
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737660Spt LJLJL() {
        return (InterfaceC737660Spt) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final Map<String, Map<String, String>> LJLJLJ() {
        return LIZ().getEditReportModel().getPresetTrackParamsForEvents();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC733940Sjt LJLJLLL() {
        return (InterfaceC733940Sjt) this.f13472m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC738410Sr6 LJLLI() {
        return (InterfaceC738410Sr6) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737310SpK LJLLILLLL() {
        return (InterfaceC737310SpK) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737620Spp LJLLJ() {
        return (InterfaceC737620Spp) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC736820SoX LJLLL() {
        return (InterfaceC736820SoX) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737500Spd LJLLLL() {
        return (InterfaceC737500Spd) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737630Spq LJLZ() {
        return (InterfaceC737630Spq) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737360SpP LJZ() {
        return (InterfaceC737360SpP) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC738290Squ LJZL() {
        return (InterfaceC738290Squ) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final CommentVideoModel getCommentVideoModel() {
        return LIZ().getCommentVideoModel();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC738130Sqe getMobData() {
        return (InterfaceC738130Sqe) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737870SqE getShortVideoContext() {
        return (InterfaceC737870SqE) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    /* renamed from: if */
    public final MainBusinessContext mo829if() {
        return LIZ().getMainBusinessContext();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final String qf() {
        return LIZ().getMainBusinessData();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniEditDataDelegate.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        o = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final Set<ReadTextModel> LL() {
        return LIZ().getEditorData().getProjectStickerData().getTextTemplateReadSet();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final GlobalStickersConfig LLD() {
        EditorComposer infiniEditor;
        Creation creation = LIZ().getCreation();
        if (creation != null && (infiniEditor = creation.getInfiniEditor()) != null) {
            return infiniEditor.getGlobalStickers();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final void LJLLLLLL(CommentVideoModel commentVideoModel) {
        LIZ().setCommentVideoModel(commentVideoModel);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final void LJZI(String str) {
        LIZ().setMainBusinessData(str);
    }

    public InfiniEditDataDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 705));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 706));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 699));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 700));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 695));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 701));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 697));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 703));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 698));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 704));
        this.f13472m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 696));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 702));
    }
}
