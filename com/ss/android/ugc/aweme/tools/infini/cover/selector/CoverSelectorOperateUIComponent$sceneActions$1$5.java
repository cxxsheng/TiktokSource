package com.ss.android.ugc.aweme.tools.infini.cover.selector;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverSelectorUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverSelectorOperateUIComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function0<Unit> {
    public CoverSelectorOperateUIComponent$sceneActions$1$5(Object obj) {
        super(0, obj, CoverSelectorOperateUIComponent.class, "updateAlbumDrawable", "updateAlbumDrawable()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Bitmap bitmapLIZIZ;
        CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = (CoverSelectorOperateUIComponent) this.receiver;
        String str = coverSelectorOperateUIComponent.n;
        if (str != null && (bitmapLIZIZ = CoverSelectorUtils.LIZIZ(str)) != null) {
            coverSelectorOperateUIComponent.Q0(bitmapLIZIZ, (long) (coverSelectorOperateUIComponent.o * coverSelectorOperateUIComponent.f13252m), true, new ALambdaS902S0100000_18(coverSelectorOperateUIComponent, 519));
        }
    }
}
