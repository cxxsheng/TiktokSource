package com.ss.android.ugc.aweme.hotspot.jxpad;

import X.InterfaceC1659530tB6;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.jingxuan.JxPadCleanModeComponent;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes12.dex */
public final class HotSpotJxPadCleanModeComponent extends JxPadCleanModeComponent {
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "HotSpotJxPadCleanModeComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotJxPadCleanModeComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 306));
    }

    @Override // com.ss.android.ugc.aweme.detail.jingxuan.JxPadCleanModeComponent
    public final void LJL(CleanModeCommand cleanModeCommand) {
        Intrinsics.checkNotNullParameter(cleanModeCommand, "cleanModeCommand");
        super.LJL(cleanModeCommand);
        HotSpotMainViewModel hotSpotMainViewModel = (HotSpotMainViewModel) this.y.getValue();
        if (hotSpotMainViewModel != null) {
            hotSpotMainViewModel.G = this.u;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.jingxuan.JxPadCleanModeComponent
    public final void LJLJJLL(List<View> views) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(views, "views");
        super.LJLJJLL(views);
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null && (viewFindViewById = nullableActivity.findViewById(R.id.yu2)) != null && viewFindViewById.getVisibility() == 0) {
            views.add(viewFindViewById);
            TypeIntrinsics.asMutableCollection(views).remove(this.r.getValue());
        }
    }
}
