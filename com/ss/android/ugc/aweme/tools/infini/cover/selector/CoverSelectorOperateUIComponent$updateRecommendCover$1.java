package com.ss.android.ugc.aweme.tools.infini.cover.selector;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverSelectorUpdateType;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverSelectorUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes11.dex */
public final class CoverSelectorOperateUIComponent$updateRecommendCover$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ boolean $isFirstRender;
    public final /* synthetic */ String $path;
    public final /* synthetic */ float $percent;
    public final /* synthetic */ CoverSelectorOperateUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverSelectorOperateUIComponent$updateRecommendCover$1(String str, CoverSelectorOperateUIComponent coverSelectorOperateUIComponent, float f, boolean z) {
        super(0);
        this.$path = str;
        this.this$0 = coverSelectorOperateUIComponent;
        this.$percent = f;
        this.$isFirstRender = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        Bitmap bitmapLIZIZ = CoverSelectorUtils.LIZIZ(this.$path);
        if (bitmapLIZIZ != null) {
            CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = this.this$0;
            float f = this.$percent;
            boolean z = this.$isFirstRender;
            String str = this.$path;
            coverSelectorOperateUIComponent.D0(bitmapLIZIZ, f, true);
            if (!z) {
                coverSelectorOperateUIComponent.E0(f, CoverSelectorUpdateType.SCROLL, str);
                coverSelectorOperateUIComponent.u0().LJIIL();
            }
        }
        return Unit.INSTANCE;
    }
}
