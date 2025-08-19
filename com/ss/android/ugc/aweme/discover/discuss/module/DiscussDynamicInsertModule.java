package com.ss.android.ugc.aweme.discover.discuss.module;

import X.C0Z49;
import X.C0Z4H;
import X.C0ZHL;
import X.C1894850zIe;
import X.C888150Ym2;
import X.C896350YzG;
import X.C897750Z3q;
import Y.AObjectS159S0100000_21;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.ttm.player.MediaPlayer;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class DiscussDynamicInsertModule extends BaseModule {
    public static final Set<String> l = new LinkedHashSet();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 306));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 302));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 303));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 305));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 307));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 304));
    public C0Z49 j = new C0Z49(0);
    public C1894850zIe k;

    public final boolean I0(C0Z49 c0z49) {
        C0ZHL c0zhlB0;
        Fragment fragment;
        C0Z49 c0z492;
        String str;
        String strOptString;
        C896350YzG c896350YzG = this.j.LIZLLL;
        if (c896350YzG == null || !c896350YzG.LJ() || (c0zhlB0 = B0()) == null || (fragment = c0zhlB0.LIZIZ) == null || !C888150Ym2.LIZIZ(fragment) || c0z49 != (c0z492 = this.j) || c0z492.LIZJ || c0z492.LIZIZ || (str = c0z492.LIZ) == null || CollectionsKt___CollectionsKt.contains(l, str)) {
            return false;
        }
        JSONObject jSONObject = c0z49.LJ;
        if (jSONObject == null || (strOptString = jSONObject.optString("insert_comment_reply_id")) == null || strOptString.length() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        RecyclerViewAbstract recyclerViewAbstractE;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4H c0z4h = (C0Z4H) this.d.getValue();
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 146));
        }
        CachalotFeedViewModule cachalotFeedViewModule = (CachalotFeedViewModule) this.e.getValue();
        if (cachalotFeedViewModule != null && (recyclerViewAbstractE = cachalotFeedViewModule.e()) != null) {
            ((C897750Z3q) recyclerViewAbstractE).LJIILLIIL(new w() { // from class: X.0Z4C
                @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
                public final void LIZ(int i) {
                    if (i != 0) {
                        this.LIZ.j.LIZIZ = true;
                    }
                }
            });
        }
        DiscussFilterModule discussFilterModule = (DiscussFilterModule) this.g.getValue();
        if (discussFilterModule != null) {
            Fragment owner = moduleContext.LIZIZ;
            AObjectS159S0100000_21 aObjectS159S0100000_21 = new AObjectS159S0100000_21(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
            Intrinsics.checkNotNullParameter(owner, "owner");
            discussFilterModule.g.observe(owner, aObjectS159S0100000_21);
        }
    }
}
