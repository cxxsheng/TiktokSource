package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C407340FrN;
import X.C409480Fup;
import X.C534330Kqi;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CKTemplateUserInfoHandler extends BasePhotoStringValueInfoHandler {
    public final String LIZ = "userInfo";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(885));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 348));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 349));

    @Override // X.InterfaceC534590Kr8
    public final String getType() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BaseStringValueInfoHandler
    public final List<C534330Kqi> LIZJ() {
        return (List) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BasePhotoStringValueInfoHandler
    public final Map<String, Function3<NPCustomSlotInfo, String, Continuation<? super String>, Object>> LJ() {
        return (Map) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BasePhotoStringValueInfoHandler
    public final C407340FrN LJFF(C409480Fup textStickerMap, String value) {
        Intrinsics.checkNotNullParameter(textStickerMap, "textStickerMap");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(textStickerMap.LIZIZ(), "n")) {
            return (C407340FrN) CollectionsKt___CollectionsKt.firstOrNull((List) textStickerMap.LIZ());
        }
        return super.LJFF(textStickerMap, value);
    }
}
