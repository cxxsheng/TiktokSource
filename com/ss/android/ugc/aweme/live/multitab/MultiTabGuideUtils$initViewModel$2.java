package com.ss.android.ugc.aweme.live.multitab;

import X.C1EWD;
import Y.AConsumerS107S0100000_20;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS124S0101000_20;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final /* synthetic */ class MultiTabGuideUtils$initViewModel$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public MultiTabGuideUtils$initViewModel$2(Object obj) {
        super(1, obj, MultiTabGuideUtils.class, "onGuideReady", "onGuideReady(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        MultiTabGuideUtils multiTabGuideUtils = (MultiTabGuideUtils) this.receiver;
        Boolean value = multiTabGuideUtils.LIZIZ().a.getValue();
        if (z && !Intrinsics.areEqual(value, Boolean.TRUE) && !MultiTabGuideUtils.LJIIIIZZ && !multiTabGuideUtils.LIZIZ().k) {
            int i = 1;
            MultiTabGuideUtils.LJIIIIZZ = true;
            if (!(!SharedPrefHelper.LIZIZ(multiTabGuideUtils.LIZ).LJ("live.pref.SHOW_SCROLL_TIPS", true))) {
                C1EWD.LIZJ(3, "MultiTabGuideUtils", "上下滑引导还没展示");
                return;
            }
            if (!MultiTabGuideUtils.LIZ().getBoolean("key_slide_guide", false)) {
                MultiTabGuideUtils.LIZ().storeBoolean("key_slide_guide", true);
                if (((Boolean) multiTabGuideUtils.LJ.getValue()).booleanValue()) {
                    i = 2;
                }
            } else {
                if (MultiTabGuideUtils.LIZ().getBoolean("key_clear_screen", false) || !((Boolean) multiTabGuideUtils.LJFF.getValue()).booleanValue()) {
                    return;
                }
                MultiTabGuideUtils.LIZ().storeBoolean("key_clear_screen", true);
                i = 3;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postShowGuide, guideType(");
            sb.append(i);
            sb.append(')');
            C1EWD.LIZJ(4, "MultiTabGuideUtils", StringBuilderCache.release(sb));
            Disposable disposable = multiTabGuideUtils.LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            multiTabGuideUtils.LJI = Observable.just(multiTabGuideUtils).delay(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS124S0101000_20(multiTabGuideUtils, i, 5), 39));
        }
    }
}
