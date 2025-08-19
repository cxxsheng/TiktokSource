package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.title;

import X.C1230250i0i;
import X.C1231890i3M;
import X.C2205211BCi;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TitleViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(143));

    public final void Yk1(C2CardContext ctx) {
        String strLIZJ;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Aweme aweme = ctx.l;
        if (aweme != null && (strLIZJ = C1231890i3M.LIZJ(aweme)) != null && ((Set) this.a.getValue()).add(strLIZJ)) {
            C2205211BCi c2205211BCi = (C2205211BCi) ctx.LJII(C2205211BCi.class);
            if (c2205211BCi == null) {
                c2205211BCi = new C2205211BCi(0, 0, false, false, false);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("title_line", c2205211BCi.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("title_word", c2205211BCi.LIZ);
            boolean z = c2205211BCi.LIZJ;
            String str3 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("hashtag_involved", str);
            if (!c2205211BCi.LIZLLL) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("at_involved", str2);
            if (!c2205211BCi.LJ) {
                str3 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_processed", str3);
            C1230250i0i.LIZ(eventMapBuilderNewBuilder, ctx);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_card_title_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.title.TitleViewModel", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.title.TitleViewModel", "mobTitleShow", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/card/base/C2CardContext;)V", "0");
        }
    }
}
