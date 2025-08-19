package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0ME3;
import X.C1688430tvi;
import X.C1688510tvq;
import X.C19UB;
import X.C1ANM;
import X.C1B63;
import X.C1B8J;
import X.C1B9E;
import X.C2200991AyM;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.vm.MLChannelDislikeVM;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public final class DislikeComponent extends C1B8J {
    public final boolean b = false;
    public volatile boolean c;
    public ActionPanel d;
    public Observer<BreakPointUpdate> e;

    @Override // X.C1B8J
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleDislikeEvent(final C19UB event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZIZ;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            HashMap<String, FeedDislikeParam> map = ((MLChannelDislikeVM) ViewModelProviders.of(LJIILIIL().getFragment()).get(MLChannelDislikeVM.class)).b;
            FeedDislikeParam feedDislikeParam = new FeedDislikeParam(aweme, new C1ANM() { // from class: X.1AyR
                @Override // X.C1ANM
                public final String getKey() {
                    return "button_type";
                }

                @Override // X.C1ANM
                public final int getValue() {
                    return event.LJ;
                }

                @Override // X.C1ANM
                public final String getLabel() {
                    String str = event.LIZLLL;
                    if (str == null) {
                        return "";
                    }
                    return str;
                }
            });
            String str = event.LIZJ;
            feedDislikeParam.LIZLLL = "homepage_mediumvideo";
            map.put(aid, feedDislikeParam);
            LJJIIJZLJL(aweme);
        }
    }

    public final void LJJIIJZLJL(Aweme aweme) {
        RecyclerView recyclerView;
        C1688510tvq.LIZJ(aweme, true);
        int iIndexOf = LJIILIIL().getDataContext().indexOf(aweme);
        if (iIndexOf < 0) {
            return;
        }
        if (this.b) {
            LJIILIIL().getDataContext().remove(iIndexOf);
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                new C1B9E(recyclerView);
            }
            C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
            if (c1b632 != null) {
                c1b632.LJ();
                return;
            }
            return;
        }
        if (C1688430tvi.LIZJ(aweme)) {
            LJIILIIL().getDataContext().remove(iIndexOf);
            C1B63 c1b633 = LJIILIIL().getViewContext().LIZ;
            if (c1b633 != null) {
                c1b633.LJ();
                return;
            }
            return;
        }
        C1B63 c1b634 = LJIILIIL().getViewContext().LIZ;
        if (c1b634 == null) {
            return;
        }
        c1b634.notifyItemChanged(iIndexOf);
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        LJIILIIL().y31().LJIIIZ(new ALambdaS930S0100000_46(this, 627));
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C2200991AyM.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS518S0200000_46(this, view, 137));
    }
}
