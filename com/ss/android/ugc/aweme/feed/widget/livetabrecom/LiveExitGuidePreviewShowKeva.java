package com.ss.android.ugc.aweme.feed.widget.livetabrecom;

import X.C23611096w;
import X.C460350Hug;
import X.C925070a4U;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveExitGuidePreviewShowKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(884));

    public static boolean LIZ(String enterFromMerge) {
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        if (Intrinsics.areEqual(enterFromMerge, "homepage_hot") && !C460350Hug.LIZ(AppContextManager.INSTANCE.getApplicationContext())) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(int i, String roomId, final Function1 function1) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = LIZ;
        long j = jCurrentTimeMillis - ((Keva) lazy.getValue()).getLong("exit_guide_preview_tab_enter_time", 0L);
        if (((Keva) lazy.getValue()).getLong("exit_guide_preview_tab_enter_time", 0L) != 0 && j < UnitUtils.day2Mill(i)) {
            function1.invoke(Boolean.FALSE);
        } else {
            C925070a4U.LIZIZ.LIZIZ(new C23611096w(roomId), new Function2<Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.feed.widget.livetabrecom.LiveExitGuidePreviewShowKeva$checkFrequency$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                    boolean z;
                    boolean zBooleanValue = bool.booleanValue();
                    boolean zBooleanValue2 = bool2.booleanValue();
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        if (zBooleanValue && zBooleanValue2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        function12.invoke(Boolean.valueOf(z));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
