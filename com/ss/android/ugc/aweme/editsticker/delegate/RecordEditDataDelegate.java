package com.ss.android.ugc.aweme.editsticker.delegate;

import X.C2325508x8;
import X.C740360SuF;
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
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.property.RecordStickerEnableExp;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.ReadTextModel;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RecordEditDataDelegate implements IEditDataDelegate, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public transient MainBusinessContext i;

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final boolean LJLJJLL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737660Spt LJLJL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC738410Sr6 LJLLI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737630Spq LJLZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final Set<ReadTextModel> LL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final GlobalStickersConfig LLD() {
        return null;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final ShortVideoContext LIZ() {
        return (ShortVideoContext) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final Map<String, Map<String, String>> LJLJLJ() {
        return getShortVideoContext().getEditReportModel().getPresetTrackParamsForEvents();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC733940Sjt LJLJLLL() {
        return (InterfaceC733940Sjt) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737310SpK LJLLILLLL() {
        IEditDataDelegate.E1.getClass();
        return IEditDataDelegate.Companion.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737620Spp LJLLJ() {
        IEditDataDelegate.E1.getClass();
        return IEditDataDelegate.Companion.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC736820SoX LJLLL() {
        IEditDataDelegate.E1.getClass();
        return IEditDataDelegate.Companion.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737500Spd LJLLLL() {
        return (InterfaceC737500Spd) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC737360SpP LJZ() {
        return (InterfaceC737360SpP) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final InterfaceC738290Squ LJZL() {
        return (C740360SuF) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final CommentVideoModel getCommentVideoModel() {
        if (RecordStickerEnableExp.LIZIZ()) {
            return LIZ().s;
        }
        return null;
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
    /* renamed from: if, reason: not valid java name */
    public final MainBusinessContext mo829if() {
        MainBusinessContext mainBusinessContext = this.i;
        if (mainBusinessContext != null) {
            return mainBusinessContext;
        }
        try {
            this.i = (MainBusinessContext) C2325508x8.LIZIZ().fromJson(LIZ().V3.a, MainBusinessContext.class);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi13.del.rec39", "gmaibuscon5", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final String qf() {
        String json = LIZ().V3.a;
        if (json != null) {
            return json;
        }
        if (this.i != null) {
            try {
                json = C2325508x8.LIZIZ().toJson(this.i);
                LIZ().V3.a = json;
                Result.m1866constructorimpl(Unit.INSTANCE);
                return json;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi13.del.rec39", "gmaibusd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return json;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final void LJLLLLLL(CommentVideoModel commentVideoModel) {
        if (RecordStickerEnableExp.LIZIZ()) {
            LIZ().s = commentVideoModel;
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate
    public final void LJZI(String str) {
        if (!TextUtils.equals(LIZ().V3.a, str)) {
            LIZ().V3.a = str;
            try {
                this.i = null;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi13.del.rec39", "semaibusd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public RecordEditDataDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 95));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 93));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 94));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 90));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 91));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 92));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 89));
    }
}
