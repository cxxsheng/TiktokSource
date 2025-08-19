package com.ss.android.ugc.aweme.tools.infini.cover.selector;

import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverUpdateSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverSelectorOperateUIComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public CoverSelectorOperateUIComponent$sceneActions$1$6(Object obj) {
        super(1, obj, CoverSelectorOperateUIComponent.class, "deleteAlbumDrawable", "deleteAlbumDrawable(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = (CoverSelectorOperateUIComponent) this.receiver;
        if (z) {
            float f = coverSelectorOperateUIComponent.o;
            if (f >= 0.0f) {
                coverSelectorOperateUIComponent.N0(f, CoverUpdateSource.ON_RESTORE_COVER_SELECTOR_STATUS);
                return;
            }
            coverSelectorOperateUIComponent.N0(0.0f, CoverUpdateSource.ON_TOUCH_CLICK_UP);
            coverSelectorOperateUIComponent.setState(AFLambdaS375S0000000_18.get$arr$(206));
            coverSelectorOperateUIComponent.setState(AFLambdaS375S0000000_18.get$arr$(207));
            return;
        }
        coverSelectorOperateUIComponent.getClass();
    }
}
