package com.ss.android.ugc.closefriends.camera.ui.imcamera;

import X.C1771280w5L;
import X.C1771530w5k;
import X.C1771900w6L;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.utils.CloseUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes30.dex */
public final class ImPublishView$initBtnDeleteAction$1$1 extends Lambda implements Function1<View, Unit> {
    public final /* synthetic */ int $fromMode;
    public final /* synthetic */ View $this_run;
    public final /* synthetic */ ImPublishView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImPublishView$initBtnDeleteAction$1$1(ImPublishView imPublishView, int i, View view) {
        super(1);
        this.this$0 = imPublishView;
        this.$fromMode = i;
        this.$this_run = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        C1771280w5L c1771280w5L;
        MutableLiveData<Integer> mutableLiveData;
        FragmentActivity fragmentActivity;
        View it = view;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!this.this$0.U || this.$fromMode != 2) {
            C1771900w6L.LIZ.onEventV3("moment_post_video_delete");
        }
        ImPublishView imPublishView = this.this$0;
        if (imPublishView.T && (!imPublishView.U || this.$fromMode == 2)) {
            C1771530w5k c1771530w5k = imPublishView.P;
            if (c1771530w5k != null) {
                Animator animator = c1771530w5k.LIZ;
                if (animator != null) {
                    animator.cancel();
                }
                c1771530w5k.LIZ = null;
            }
            Context context = this.$this_run.getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                CloseUtils.LJFF(fragmentActivity, new ALambdaS866S0100000_35(this.this$0, 346));
            }
        } else {
            MomentPublishViewModel viewModel = imPublishView.getViewModel();
            if (viewModel != null) {
                viewModel.delete();
            }
            if (this.$fromMode == 3 && (c1771280w5L = this.this$0.F) != null && (mutableLiveData = c1771280w5L.a) != null) {
                mutableLiveData.setValue(4);
            }
        }
        return Unit.INSTANCE;
    }
}
