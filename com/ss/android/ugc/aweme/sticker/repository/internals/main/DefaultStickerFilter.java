package com.ss.android.ugc.aweme.sticker.repository.internals.main;

import X.C0G6O;
import X.C0G78;
import X.C701180RVp;
import X.InterfaceC413960G4x;
import com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DefaultStickerFilter implements C0G6O {
    public final Lazy<InterfaceC413960G4x> LIZ;
    public final BehaviorSubject<List<C0G78>> LIZIZ;
    public final List<C0G78> LIZJ;

    @Override // X.C0RO1
    public final C701180RVp LIZIZ() {
        return new C701180RVp(this);
    }

    @Override // X.C0G6O
    public final Observable<List<C0G78>> LIZJ() {
        Observable<List<C0G78>> observableHide = this.LIZIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultStickerFilter(Lazy<? extends InterfaceC413960G4x> categoryProcessor) {
        Intrinsics.checkNotNullParameter(categoryProcessor, "categoryProcessor");
        this.LIZ = categoryProcessor;
        BehaviorSubject<List<C0G78>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LIZIZ = behaviorSubjectCreate;
        this.LIZJ = new ArrayList();
    }

    @Override // X.C0RO1
    public final void LIZ(String str, List<Effect> target) {
        String str2;
        Intrinsics.checkNotNullParameter(target, "target");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        List<C0G78> list = this.LIZJ;
        ICustomStickerCategory iCustomStickerCategory = this.LIZ.getValue().LIZLLL().get(str);
        if (iCustomStickerCategory != null) {
            iCustomStickerCategory.getFilters();
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) target, (Function1) new ALambdaS91S1200000_9(this, (DefaultStickerFilter) str2, (String) CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt__CollectionsKt.emptyList()), (List<? extends C0G78>) 27));
    }
}
