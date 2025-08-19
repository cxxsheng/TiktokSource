package com.ss.android.ugc.aweme.ml.video.channel.component;

import X.C1AUL;
import X.C1B6Z;
import X.InterfaceC2203521B5v;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory;
import com.ss.android.ugc.aweme.ml.video.channel.component.base.MLVideoChannelComponentScope;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.vm.MLChannelDislikeVM;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class DislikeComponentFactory implements IMLVideoChannelComponentFactory {
    public static DislikeComponentFactory LIZJ() {
        return new DislikeComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final MLVideoChannelComponentScope[] scope() {
        return C1AUL.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final C1B6Z LIZIZ(final InterfaceC2203521B5v context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1B6Z(context) { // from class: X.1AyO
            public final InterfaceC2203521B5v b;

            @Override // X.C1B6Z
            public final void LJIILL() {
                EventBusWrapper.unregister(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "mlContext");
                this.b = context;
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void handleDislikeEvent(final C19UB event) {
                String aid;
                QArchLiveData<List<Aweme>> qArchLiveData;
                List<Aweme> value;
                Intrinsics.checkNotNullParameter(event, "event");
                Aweme aweme = event.LIZIZ;
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    HashMap<String, FeedDislikeParam> map = ((MLChannelDislikeVM) ViewModelProviders.of(this.b.getFragment()).get(MLChannelDislikeVM.class)).b;
                    FeedDislikeParam feedDislikeParam = new FeedDislikeParam(aweme, new C1ANM() { // from class: X.1AyP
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
                    C1686390tsQ c1686390tsQLIZJ = LIZJ();
                    if (c1686390tsQLIZJ != null && (qArchLiveData = c1686390tsQLIZJ.j) != null && (value = qArchLiveData.getValue()) != null) {
                        value.add(aweme);
                    }
                    this.b.getViewModel().wM(new C0M4M(this.b.getFragment(), aid, true));
                }
            }

            @Override // X.C1B6Z
            public final void LJIJJLI(View view, Bundle bundle) {
                Intrinsics.checkNotNullParameter(view, "view");
                EventBusWrapper.register(this);
            }
        };
    }
}
