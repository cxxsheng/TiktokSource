package com.ss.android.ugc.aweme.detail.ultra.component.extra;

import X.C08CP;
import X.C0G0Z;
import X.C0LOB;
import X.C1050920dLT;
import X.C1232390i4A;
import X.C1232420i4D;
import X.C16EO;
import X.C21621719cq;
import X.C546670LPi;
import X.C549580LaD;
import X.C556160Lkp;
import X.InterfaceC551280Lcx;
import Y.AObjectS151S0100000_13;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.context.RequestType;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class AwemeStatusComponent extends C0LOB implements InterfaceC551280Lcx {
    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        C556160Lkp.LIZ.LJIJI(C08CP.LIZ(new ALambdaS897S0100000_13(this, 122)), new AObjectS151S0100000_13(this, 26));
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Subscribe
    public final void onAwemeDeleteEvent(DeleteAwemeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C546670LPi.LIZIZ("AwemeStatusComponent", "onAwemeDeleteEvent");
        if (TextUtils.equals(C549580LaD.LIZ(LJIILL()), event.LIZIZ) && event.LIZ != null && !LJIILL().R90().isCurStoryWrappedAweme()) {
            LJIILL().Fu0().LJJIII(new ALambdaS897S0100000_13(event, BuildConfig.VERSION_CODE));
        }
    }

    @Subscribe
    public final void onBlockUserBaseEvent(C1232420i4D event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C546670LPi.LIZIZ("AwemeStatusComponent", "onBlockUserBaseEvent");
        int i = event.LIZIZ;
        if (i != 2 && i != 4) {
            return;
        }
        RepositoryComponent repositoryComponentFu0 = LJIILL().Fu0();
        RequestType requestType = RequestType.REFRESH;
        repositoryComponentFu0.LJIILIIL(requestType, MapsKt__MapsKt.emptyMap());
        if (LJIILL().getConfig().LIZIZ.LIZIZ.LIZ) {
            LJIILL().Fu0().LJIILIIL(requestType, MapsKt__MapsKt.emptyMap());
        }
    }

    public final void onBlockUserEvent(C1050920dLT c1050920dLT) {
        C546670LPi.LIZIZ("AwemeStatusComponent", "onBlockUserEvent");
        if (c1050920dLT.LIZJ == 1 && TextUtils.equals(C16EO.LIZJ(LJIILL().Iw().LJIJJ()), c1050920dLT.LIZ) && LJIILL().getConfig().LIZIZ.LIZIZ.LIZIZ) {
            LJIILL().Fu0().LJIILIIL(RequestType.REFRESH, MapsKt__MapsKt.emptyMap());
        }
    }

    @Subscribe
    public final void onDislikeUserEvent(C1232390i4A event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C546670LPi.LIZIZ("AwemeStatusComponent", "onDislikeUserEvent");
        User user = event.LIZ;
        if (user == null) {
            return;
        }
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        if (LJIILL().R90().isViewValid() && !CollectionUtils.isEmpty(LJIILL().R90().mAdapter.getItems())) {
            if (C21621719cq.LJJIII(LJIILL().R90().getCurViewHolder())) {
                LJIILL().R90().pauseCurrentPlayerWithListener();
            }
            if (LJIILL().R90().mAdapter.LJJLIL(uid)) {
                LJIILL().R90().doUnSelect();
                LJIILL().R90().handleAfterDeletion();
                LJIILL().R90().invokeSelectCallback(LJIILL().R90().getViewPager().getCurrentItem());
            }
        }
    }

    @Subscribe
    public final void onUpdateChargeSeriesEvent(C0G0Z event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<Aweme> listEmptyList = event.LJ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((!listEmptyList.isEmpty()) && LJIILL().Fu0().LJJ() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(" awemeList not null or empty");
            ALog.i("UpdateChargeSeriesEvent", StringBuilderCache.release(sb));
            int i = -1;
            for (Aweme aweme : LJIILL().Fu0().LJIJJLI()) {
                i++;
                if (!TextUtils.isEmpty(aweme.getSeriesId()) && TextUtils.equals(aweme.getSeriesId(), event.LIZ) && aweme.isNotFreeSeriesAweme()) {
                    Iterator<Aweme> it = listEmptyList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Aweme next = it.next();
                            if (TextUtils.equals(next.getAid(), aweme.getAid()) && i < LJIILL().Fu0().LJJ()) {
                                LJIILL().R90().mAdapter.getItems().set(i, next);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(this);
                                sb2.append("   set aweme");
                                ALog.i("UpdateChargeSeriesEvent", StringBuilderCache.release(sb2));
                                Fragment fragment = LJIILL().getFragment();
                                if (fragment != null && fragment.isResumed()) {
                                    AwemeService.LJIJI().LLIIIZ(next);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(this);
                                    sb3.append("  update aweme ");
                                    sb3.append(next.getAid());
                                    ALog.i("UpdateChargeSeriesEvent", StringBuilderCache.release(sb3));
                                }
                            }
                        }
                    }
                }
            }
            LJIILL().R90().mAdapter.notifyDataSetChanged();
        }
    }
}
