package com.ss.android.ugc.aweme.closefriends.moment3.container.route;

import X.C1406090maK;
import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentParamsProviderImp {
    public static final /* synthetic */ int LIZIZ = 0;
    public MomentFeedPageParam LIZ;

    public final void LIZ(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        MomentFeedPageParam momentFeedPageParamLIZ = (MomentFeedPageParam) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) activity, "key_moment_feed_param", 10)).getValue();
        if (momentFeedPageParamLIZ == null) {
            momentFeedPageParamLIZ = C1406090maK.LIZ(activity.getIntent(), AFLambdaS327S0000000_29.get$arr$(205));
        } else {
            Intent intent = activity.getIntent();
            if (intent != null) {
                intent.putExtra("enter_from", momentFeedPageParamLIZ.getEnterFrom());
                intent.putExtra("my_notes_cell_publish", momentFeedPageParamLIZ.isMyNotesCellPublish());
            }
        }
        this.LIZ = momentFeedPageParamLIZ;
    }
}
