package com.ss.android.ugc.aweme.editsticker.delegate;

import X.C0L8U;
import X.C741030SvK;
import X.InterfaceC680210QfQ;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.property.RecordStickerEnableExp;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RecordStickerData extends C741030SvK implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C741030SvK, X.InterfaceC737360SpP
    public final EditInfoStickerConfigure LIZIZ() {
        return (EditInfoStickerConfigure) this.c.getValue();
    }

    public final ShortVideoContext LJIILLIIL() {
        return (ShortVideoContext) this.b.getValue();
    }

    @Override // X.C741030SvK
    public final boolean LJIILIIL() {
        if (!C0L8U.LIZ() && LJIILLIIL().LJIIIZ() == null) {
            return false;
        }
        return true;
    }

    @Override // X.C741030SvK
    public final QuestionInfoModel LJIILL() {
        if (((ArrayList) RecordStickerEnableExp.LIZIZ.getValue()).contains(26)) {
            return LJIILLIIL().f12359t;
        }
        return null;
    }

    @Override // X.C741030SvK, X.InterfaceC737360SpP
    public final List<InteractStickerStruct> LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public RecordStickerData(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 104));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 103));
    }
}
