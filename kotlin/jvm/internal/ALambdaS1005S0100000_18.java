package kotlin.jvm.internal;

import X.C0TJI;
import X.C1098190eZi;
import android.widget.PopupWindow;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.external.IImagesAdvanceSettingsManager;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes11.dex */
public class ALambdaS1005S0100000_18 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1005S0100000_18(InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniSlideGenericTemplateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1005S0100000_18(IImagesAdvanceSettingsManager iImagesAdvanceSettingsManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = iImagesAdvanceSettingsManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1005S0100000_18(InfiniSlideEffectComponent infiniSlideEffectComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniSlideEffectComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1005S0100000_18(C0TJI c0tji, int i) {
        super(3);
        this.$t = i;
        this.l0 = c0tji;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1005S0100000_18 aLambdaS1005S0100000_18, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        PopupWindow.OnDismissListener onDismiss = (PopupWindow.OnDismissListener) obj3;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        ((C0TJI) aLambdaS1005S0100000_18.l0).Vf(new ALambdaS849S0100000_18(onDismiss, 765));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1005S0100000_18 aLambdaS1005S0100000_18, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        final PopupWindow.OnDismissListener onDismiss = (PopupWindow.OnDismissListener) obj3;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        ((IImagesAdvanceSettingsManager) aLambdaS1005S0100000_18.l0).showPanel(iIntValue, new PopupWindow.OnDismissListener() { // from class: X.0TJJ
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                onDismiss.onDismiss();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1005S0100000_18 aLambdaS1005S0100000_18, Object obj, Object obj2, Object obj3) {
        String enterMethod = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        ((InfiniSlideEffectComponent) aLambdaS1005S0100000_18.l0).c1(true);
        if (zBooleanValue) {
            ((InfiniSlideEffectComponent) aLambdaS1005S0100000_18.l0).l.LJI(CommonUiState.LOADING);
        } else {
            ((InfiniSlideEffectComponent) aLambdaS1005S0100000_18.l0).l.LJI(CommonUiState.NONE);
            BaseSlideLogicComponent.D0((InfiniSlideEffectComponent) aLambdaS1005S0100000_18.l0, false, false, enterMethod, true, 43);
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetchStickerWithTimeMill: retryFetchData:");
        sb.append(zBooleanValue);
        sb.append(", scrollInAdvance:");
        sb.append(zBooleanValue2);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1005S0100000_18 aLambdaS1005S0100000_18, Object obj, Object obj2, Object obj3) {
        String enterMethod = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        ((InfiniSlideGenericTemplateComponent) aLambdaS1005S0100000_18.l0).k1(true);
        if (zBooleanValue) {
            ((InfiniSlideGenericTemplateComponent) aLambdaS1005S0100000_18.l0).l.LJI(CommonUiState.LOADING);
        } else {
            ((InfiniSlideGenericTemplateComponent) aLambdaS1005S0100000_18.l0).l.LJI(CommonUiState.NONE);
            BaseSlideLogicComponent.D0((InfiniSlideGenericTemplateComponent) aLambdaS1005S0100000_18.l0, false, false, enterMethod, true, 43);
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetchStickerWithTimeMill: retryFetchData:");
        sb.append(zBooleanValue);
        sb.append(", scrollInAdvance:");
        sb.append(zBooleanValue2);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
