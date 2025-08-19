package com.ss.android.ugc.aweme.playable.interactive.module;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.playable.Step;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableTransformBarView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes40.dex */
public final /* synthetic */ class InteractivePlayablePresenter$renderFirstFrameObserver$1$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public InteractivePlayablePresenter$renderFirstFrameObserver$1$1(Object obj) {
        super(1, obj, InteractivePlayablePresenter.class, "onTick", "onTick(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        Video video;
        int size;
        List<Step> list;
        Step step;
        String time;
        Float floatOrNull;
        PlayableTransformBarView playableTransformBarView;
        InteractivePlayablePresenter interactivePlayablePresenter = (InteractivePlayablePresenter) this.receiver;
        Aweme aweme = interactivePlayablePresenter.c;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            long duration = video.getDuration() - j;
            int i = interactivePlayablePresenter.A;
            List<Step> list2 = interactivePlayablePresenter.z;
            if (list2 != null) {
                size = list2.size();
            } else {
                size = 0;
            }
            if (i < size && (list = interactivePlayablePresenter.z) != null && (step = list.get(interactivePlayablePresenter.A)) != null && (time = step.getTime()) != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(time)) != null && floatOrNull.floatValue() * 1000 < duration) {
                interactivePlayablePresenter.A++;
                String action = step.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1511073817) {
                        if (iHashCode != 3739) {
                            if (iHashCode == 3089570 && action.equals("down")) {
                                interactivePlayablePresenter.W().setZ(100.0f);
                                return;
                            }
                            return;
                        }
                        if (!action.equals("up")) {
                            return;
                        }
                        interactivePlayablePresenter.W().setZ(0.0f);
                        return;
                    }
                    if (!action.equals("button_highlight")) {
                        return;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(interactivePlayablePresenter.W(), 0);
                    if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof PlayableTransformBarView) || (playableTransformBarView = (PlayableTransformBarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) == null) {
                        return;
                    }
                    playableTransformBarView.I1(interactivePlayablePresenter.h);
                }
            }
        }
    }
}
