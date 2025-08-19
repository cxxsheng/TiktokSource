package com.ss.android.ugc.aweme.profile.pad;

import X.AbstractC1331410kds;
import X.AbstractC874340YBp;
import X.C10VI;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290810Sh;
import X.C19291410Sn;
import Y.AConsumerS125S0100000_38;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.pad_api.profile.IPadProfileMobService;
import com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadProfileMobService implements IPadProfileMobService {
    public static volatile PadProfileMobService LIZLLL;
    public final Set<String> LIZIZ = new LinkedHashSet();
    public boolean LIZJ;

    public static PadProfileMobService LIZLLL() {
        if (LIZLLL == null) {
            synchronized (PadProfileMobService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PadProfileMobService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadProfileMobService
    public final void LIZ() {
        if (this.LIZJ) {
            this.LIZJ = false;
            return;
        }
        Set<String> set = this.LIZIZ;
        if (set != null) {
            set.clear();
        }
    }

    public PadProfileMobService() {
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 684), 112));
    }

    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadProfileMobService
    public final void LIZIZ(EventMapBuilder paramsBuilder) {
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_homepage_tab_stay_time", paramsBuilder.builder(), "com.ss.android.ugc.aweme.profile.pad.PadProfileMobService", "com.ss.android.ugc.aweme.profile.pad.PadProfileMobService", "mobTabStayTime", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.pad_api.profile.IPadProfileMobService
    public final void LIZJ(String tabName, RecyclerView.ViewHolder viewHolder, Fragment fragment, boolean z) {
        String aid;
        int adapterPosition;
        Video video;
        PandaBaseRoot pandaBaseRoot;
        EventMapBuilder eventMapBuilderLJLIIIL;
        PandaBaseRoot pandaBaseRoot2;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Aweme aweme = null;
        if (viewHolder instanceof AbstractC874340YBp) {
            aweme = (Aweme) ((AbstractC1331410kds) viewHolder).a;
        } else if (viewHolder instanceof ProfileAwemeHolder) {
            aweme = ((ProfileAwemeHolder) viewHolder).e;
        }
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (this.LIZIZ.contains(aid)) {
            return;
        }
        this.LIZIZ.add(aid);
        if (viewHolder != null && (adapterPosition = viewHolder.getAdapterPosition()) != -1 && aweme != null && (video = aweme.getVideo()) != null) {
            int duration = video.getDuration();
            if (z) {
                C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(fragment);
                if (c19290810ShLIZIZ != null && (pandaBaseRoot2 = (PandaBaseRoot) c19290810ShLIZIZ.LIZIZ(PandaMyRoot.class)) != null) {
                    eventMapBuilderLJLIIIL = pandaBaseRoot2.LJLIIIL();
                } else {
                    return;
                }
            } else {
                C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(fragment);
                if (c19291410SnLIZLLL != null && (pandaBaseRoot = (PandaBaseRoot) c19291410SnLIZLLL.LIZIZ(C10VI.class)) != null) {
                    eventMapBuilderLJLIIIL = pandaBaseRoot.LJLIIIL();
                } else {
                    return;
                }
            }
            if (eventMapBuilderLJLIIIL != null) {
                String authorUid = aweme.getAuthorUid();
                if (authorUid != null) {
                    str = authorUid;
                }
                eventMapBuilderLJLIIIL.appendParam("tab_name", tabName);
                eventMapBuilderLJLIIIL.appendParam("group_id", aid);
                eventMapBuilderLJLIIIL.appendParam("author_id", str);
                eventMapBuilderLJLIIIL.appendParam("item_duration", duration);
                eventMapBuilderLJLIIIL.appendParam("order", adapterPosition);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_homepage_client_show", eventMapBuilderLJLIIIL.builder(), "com.ss.android.ugc.aweme.profile.pad.PadProfileMobService", "com.ss.android.ugc.aweme.profile.pad.PadProfileMobService", "mobShowHolder", "(Ljava/lang/String;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/fragment/app/Fragment;Z)V", "0");
            }
        }
    }
}
