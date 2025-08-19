package com.ss.android.ugc.aweme.homepage.tab.top;

import X.C039G;
import X.C0O4K;
import X.C1267060iy5;
import X.C1BS2;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotDelayUtil;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotManager;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MFSnapShotAlignComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_SET_USER_VISIBLE_HINT, false, "setUserVisibleHint"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFSnapShotAlignComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Integer numValueOf;
        FlippableViewPager viewPager;
        super.run(i, state, bundle, c039g, z);
        boolean z2 = false;
        if (i == 101) {
            C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
            if (iMFViewPagerAbility != null && (viewPager = iMFViewPagerAbility.getViewPager()) != null) {
                SnapShotGestureController snapShotGestureControllerLIZ = SnapShotManager.LIZ();
                snapShotGestureControllerLIZ.getClass();
                if (!snapShotGestureControllerLIZ.LIZ && SnapShotPlayer.LIZLLL && SurfaceSnapShotAB.LIZ().getPlayStrategy() != 2) {
                    snapShotGestureControllerLIZ.LJFF = viewPager;
                    if (viewPager.getBackground() instanceof ColorDrawable) {
                        Drawable background = viewPager.getBackground();
                        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                        snapShotGestureControllerLIZ.LJIIL.put(viewPager, Integer.valueOf(((ColorDrawable) background).getColor()));
                    }
                    viewPager.setBackgroundColor(0);
                    viewPager.setOnPageScrollChangeListener(snapShotGestureControllerLIZ.LJIILL);
                }
            }
            Lazy lazy = SnapShotDelayUtil.LIZ;
            SnapShotDelayUtil.STAGE stage = SnapShotDelayUtil.STAGE.MAIN_FRAGMENT_CREATED;
            Intrinsics.checkNotNullParameter(stage, "stage");
            Lazy lazy2 = SnapShotDelayUtil.LIZIZ;
            Object obj = ((ConcurrentHashMap) lazy2.getValue()).get(stage);
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(obj, bool)) {
                ((ConcurrentHashMap) lazy2.getValue()).put(stage, bool);
                List list = (List) ((ConcurrentHashMap) SnapShotDelayUtil.LIZ.getValue()).get(stage);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trigger: ");
                sb.append(stage.name());
                sb.append(", stageSize=");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C1267060iy5.LIZ(StringBuilderCache.release(sb));
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                    }
                }
                ((ConcurrentHashMap) SnapShotDelayUtil.LIZ.getValue()).remove(stage);
                return;
            }
            return;
        }
        if (i == 102) {
            if (bundle != null) {
                z2 = bundle.getBoolean("isVisibleToUser");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setUserVisibleHint isVisibleToUser: ");
            sb2.append(z2);
            C1267060iy5.LIZ(StringBuilderCache.release(sb2));
            if (!z2 && !SnapShotPlayer.LIZJ) {
                SnapShotManager.LIZ().LIZ(SnapShotGestureController.QuitAction.SNAPSHOT_NOT_PLAY);
            }
        }
    }
}
