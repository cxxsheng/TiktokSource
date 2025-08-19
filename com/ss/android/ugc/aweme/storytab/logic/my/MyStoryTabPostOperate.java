package com.ss.android.ugc.aweme.storytab.logic.my;

import X.C0FWQ;
import X.C1672530tW4;
import X.C1D01;
import X.C1D0C;
import X.C21629419e5;
import X.C21629519e6;
import X.C2253271D1e;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.recentdelete.RestoreWorkType;
import com.ss.android.ugc.aweme.storytab.listdata.StoryTabPostDataManager;
import com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class MyStoryTabPostOperate {
    public final StoryTabPostDataManager LIZ;
    public Function0<Unit> LIZIZ;
    public final Lazy LIZJ;

    @Subscribe
    public final void onRecentDeleteRestoreEvent(C0FWQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ.contains(Integer.valueOf(RestoreWorkType.STORY.getValue()))) {
            this.LIZ.LJIIJJI();
        }
    }

    public MyStoryTabPostOperate(StoryTabPostDataManager dataManager) {
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        this.LIZ = dataManager;
        this.LIZIZ = AFLambdaS346S0000000_48.get$arr$(666);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(556));
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onPrivateModelEvent(C1672530tW4 privateModelEvent) {
        Intrinsics.checkNotNullParameter(privateModelEvent, "privateModelEvent");
        Aweme aweme = privateModelEvent.LIZIZ;
        if (aweme == null) {
            return;
        }
        boolean zLJJJZ = C21629519e6.LJJJZ(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storyTab, onPrivateModelEvent, is24Story:");
        sb.append(zLJJJZ);
        sb.append(", private:");
        sb.append(PrivacyPermissionService.LIZIZ.LIZLLL(aweme));
        C2253271D1e.LJ("post_operate", StringBuilderCache.release(sb));
        if (zLJJJZ) {
            if (C1D01.LJ(aweme)) {
                if (true ^ this.LIZ.LJFF(new C1D0C(aweme, null), true)) {
                    this.LIZIZ.invoke();
                    return;
                }
                return;
            }
            this.LIZ.LIZ(aweme);
            return;
        }
        this.LIZ.LIZ(aweme);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i != 2) {
            if (i == 15 && !StoryTabPublishManager.LIZJ()) {
                Object obj = event.LIZIZ;
                if (obj instanceof Aweme) {
                    aweme = (Aweme) obj;
                } else {
                    aweme = null;
                }
                LIZ(aweme, true);
                return;
            }
            return;
        }
        Object obj2 = event.LIZIZ;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storyTab,onVideoEvent->delete, ");
        sb.append(str);
        C2253271D1e.LJ("post_operate", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Aweme awemeLJIIJJI = C21629519e6.LJIIJJI(str);
        StoryTabPostDataManager storyTabPostDataManager = this.LIZ;
        Intrinsics.checkNotNull(awemeLJIIJJI);
        storyTabPostDataManager.LIZ(awemeLJIIJJI);
    }

    public final void LIZ(Aweme aweme, boolean z) {
        String aid;
        if (aweme == null) {
            return;
        }
        Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storyTab,onPublishEvent, aid:");
        if (awemeLLIIIZ != null) {
            aid = awemeLLIIIZ.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C2253271D1e.LJ("post_operate", StringBuilderCache.release(sb));
        if (awemeLLIIIZ == null) {
            return;
        }
        if (!C21629519e6.LJJJZ(awemeLLIIIZ)) {
            C2253271D1e.LJ("post_operate", "storyTab,onPublishEvent, not new story");
        } else if (PrivacyPermissionService.LIZIZ.LIZ(awemeLLIIIZ) && !C1D01.LJFF()) {
            C2253271D1e.LJ("post_operate", "storyTab,onPublishEvent, to private tab");
        } else {
            this.LIZ.LJFF(new C1D0C(awemeLLIIIZ, null), z);
        }
    }
}
