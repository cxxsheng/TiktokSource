package com.ss.android.ugc.aweme.pinch.component;

import X.InterfaceC1659530tB6;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.pinch.independency.ui.PinchDetailActivity;
import com.ss.android.ugc.aweme.resume.AppFakeColdStartService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PinchFakeColdStartImpl implements AppFakeColdStartService {
    public static volatile PinchFakeColdStartImpl LIZ;

    public static PinchFakeColdStartImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (PinchFakeColdStartImpl.class) {
                if (LIZ == null) {
                    LIZ = new PinchFakeColdStartImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.resume.AppFakeColdStartService
    public final void LIZ(InterfaceC1659530tB6 feedContext) {
        FragmentActivity activity;
        FragmentActivity activity2;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
        while (it.hasNext()) {
            Activity activity3 = (Activity) it.next();
            if (activity3 instanceof PinchDetailActivity) {
                ((PinchDetailActivity) activity3).finish();
                return;
            }
        }
        Fragment fragmentP = feedContext.getFragmentP();
        if (fragmentP != null && (activity2 = fragmentP.getActivity()) != null) {
            CleanModeService.INSTANCE.toggleCleanMode(activity2, feedContext.getFeedParamP().getEventType(), new CleanModeCommand(false, "familiar_pinch"));
        }
        Fragment fragmentP2 = feedContext.getFragmentP();
        if (fragmentP2 != null && (activity = fragmentP2.getActivity()) != null) {
            CleanModeService.INSTANCE.toggleCleanMode(activity, feedContext.getFeedParamP().getEventType(), new CleanModeCommand(false, "VideoScaling"));
        }
    }
}
