package com.ss.android.ugc.aweme.commentfeed.viewholder;

import X.AbstractC1035900cxF;
import X.C09DR;
import X.C0BE3;
import X.C1036530cyG;
import X.C1036850cym;
import X.C1053000dOp;
import X.C1053950dQM;
import X.C1683390tna;
import X.C862903Iq;
import X.C872460Y4j;
import X.InterfaceC1052840dOZ;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class CommentFeedVideoViewHolder extends AbstractC1035900cxF {
    public final Lazy c;
    public final InterfaceC1052840dOZ d;
    public Boolean e;

    public final QUIManager j2() {
        return (QUIManager) this.c.getValue();
    }

    @Override // X.AbstractC1035900cxF
    public final void i2() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentFeedVideo#");
        sb.append(System.identityHashCode(this));
        sb.append(": unbind release");
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        j2().unbind(DVideoContainerModule.class);
    }

    public final void k2(Aweme aweme) {
        C09DR player;
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(j2());
        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.LJJLJ(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, AFLambdaS391S0000000_33.get$arr$(75)));
        }
        C1053000dOp.LJI("CommentFeedVideo: start play");
    }

    @Override // X.AbstractC1035900cxF
    public final void h2(Aweme aweme) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentFeedVideo#");
        sb.append(System.identityHashCode(this));
        sb.append(": onBind ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        if (aweme == null) {
            return;
        }
        j2().bind(DVideoContainerModule.class, new C1683390tna(aweme));
        InterfaceC1052840dOZ interfaceC1052840dOZ = this.d;
        if (interfaceC1052840dOZ != null) {
            if (interfaceC1052840dOZ.B(new C1053950dQM("comment_board"))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CommentFeedVideo#");
                sb2.append(System.identityHashCode(this));
                sb2.append(": pause outAweme");
                C1053000dOp.LJI(StringBuilderCache.release(sb2));
                k2(aweme);
                return;
            }
            return;
        }
        k2(aweme);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedVideoViewHolder(View layout, C1036850cym c1036850cym, CommentFeedFragment fragment) {
        InterfaceC1052840dOZ interfaceC1052840dOZ;
        MutableLiveData<Lifecycle.Event> mutableLiveData;
        super(layout, c1036850cym, fragment);
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(97));
        if (c1036850cym != null) {
            interfaceC1052840dOZ = c1036850cym.d;
        } else {
            interfaceC1052840dOZ = null;
        }
        this.d = interfaceC1052840dOZ;
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.COMMENT_FEED_VIDEO);
        builderDSL.LJFF(new ALambdaS917S0100000_33(fragment, 175));
        builderDSL.LJIIIIZZ(AFLambdaS391S0000000_33.get$arr$(74));
        DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
        DVideoContainerModule dVideoContainerModule = new DVideoContainerModule(dClientConfigLIZJ, dClientConfigLIZJ.LJ, dClientConfigLIZJ.LJFF);
        QUIManager qUIManagerJ2 = j2();
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManagerJ2.init(dVideoContainerModule, contextRequireContext);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.pr2)).addView(j2().rootView());
        C1036530cyG c1036530cyGLIZ = C0BE3.LIZ(fragment);
        if (c1036530cyGLIZ != null && (mutableLiveData = c1036530cyGLIZ.f2825m) != null) {
            mutableLiveData.observe(fragment, new C862903Iq(new ALambdaS917S0100000_33(this, 174)));
        }
    }
}
