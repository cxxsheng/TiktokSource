package com.ss.android.ugc.aweme.feed.mensa.core;

import X.C19SE;
import X.C19SR;
import X.C19TB;
import X.C21581319Rg;
import X.C547420LSf;
import X.InterfaceC21581719Rk;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz.PlatformDescEventListener;
import com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.PlatformDescObserver;
import com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TailContainerBehaviorObserver;
import com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TailToggleBehaviorObserver;
import com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.ml.video.player.experiment.MLPlayerPublishTimeShowConfigExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MensaObserverForwarder {
    public final ArrayList<C19TB> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public MensaObserverForwarder(String str, List<? extends InterfaceC21581719Rk> extendEvents) {
        Object objCreateFailure;
        T t2;
        Intrinsics.checkNotNullParameter(extendEvents, "extendEvents");
        C19TB[] c19tbArr = new C19TB[6];
        c19tbArr[0] = PlatformDescObserver.LIZ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (((Number) MLPlayerPublishTimeShowConfigExp.LIZ.getValue()).intValue() == 2 && Intrinsics.areEqual(str, "homepage_mediumvideo")) {
                t2 = C19SE.LIZ;
            } else {
                ILongVideoPlusService.LIZ.getClass();
                if (ILongVideoPlusService.Companion.LIZ().LJ().LIZJ()) {
                    t2 = TailContainerBehaviorObserver.LIZ;
                } else {
                    t2 = TailToggleBehaviorObserver.LIZ;
                }
            }
            callResult.value = t2;
        }
        c19tbArr[1] = callScope.getCallResult().value;
        c19tbArr[2] = C19SR.LIZ;
        c19tbArr[3] = new C19TB() { // from class: X.19Ru
            @Override // X.C19TB
            public final void LJIIJJI(MensaContext mContext) {
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                final MensaParams mParams = mContext.getMParams();
                ScrollMentionTextView scrollMentionTextView = C19RT.LJFF(mContext).LIZ;
                if (scrollMentionTextView == null) {
                    return;
                }
                final FragmentActivity fragmentActivityLIZJ = C19RT.LIZJ(mContext);
                scrollMentionTextView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.19TG
                    @Override // android.view.View.AccessibilityDelegate
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        info.removeAction(32);
                        info.setLongClickable(false);
                        if (mParams.LJIJJLI) {
                            info.addAction(16);
                            info.setClickable(true);
                            if (Build.VERSION.SDK_INT >= 28) {
                                info.setTooltipText(fragmentActivityLIZJ.getResources().getString(R.string.__res_0x7f1176e2));
                                return;
                            } else {
                                info.setContentDescription(fragmentActivityLIZJ.getResources().getString(R.string.__res_0x7f1176e2));
                                return;
                            }
                        }
                        info.removeAction(16);
                        info.setClickable(false);
                    }

                    @Override // android.view.View.AccessibilityDelegate
                    public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                        ViewGroup viewGroup;
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(event, "event");
                        super.onPopulateAccessibilityEvent(host, event);
                        Object systemService = fragmentActivityLIZJ.getSystemService("accessibility");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && event.getEventType() == 1 && host.isAccessibilityFocused() && (viewGroup = mParams.LIZIZ.LIZLLL) != null) {
                            viewGroup.performClick();
                        }
                    }
                });
            }
        };
        c19tbArr[4] = new C19TB() { // from class: X.19Rp
            @Override // X.C19TB
            public final void LJI(MensaContext mContext) {
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                ILongVideoPlusService.LIZ.getClass();
                if (ILongVideoPlusService.Companion.LIZ().LJJ(mContext.getMParams().LIZ) && ILongVideoPlusService.Companion.LIZ().LJ().LIZIZ()) {
                    mContext.getMParams().LJJ = false;
                    ViewGroup viewGroup = C19RT.LJFF(mContext).LJII;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                }
            }

            @Override // X.C19TB
            public final void LJIIJ(final MensaContext mContext) {
                C1318760kJT dataCenter;
                Boolean bool;
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                MensaParams mParams = mContext.getMParams();
                ILongVideoPlusService.LIZ.getClass();
                if (ILongVideoPlusService.Companion.LIZ().LJJ(mParams.LIZ) && ILongVideoPlusService.Companion.LIZ().LJ().LIZIZ() && (dataCenter = mContext.getDataCenter()) != null && (bool = (Boolean) dataCenter.get("is_lvideo_cover_hid")) != null && bool.booleanValue()) {
                    C1318760kJT dataCenter2 = mContext.getDataCenter();
                    if (dataCenter2 != null) {
                        dataCenter2.bl1(Boolean.FALSE, "is_lvideo_cover_hid");
                    }
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.19Ry
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final MensaContext mensaContext = mContext;
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.19Rx
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    final MensaContext mensaContext2 = mensaContext;
                                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.19Rt
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            PlatformDescEventListener.LIZ.LIZJ(C19S2.LIZIZ, mensaContext2);
                                            ILongVideoPlusService.LIZ.getClass();
                                            ILongVideoPlusService.Companion.LIZ().LJIIJJI(mensaContext2.getFeedItemFragment());
                                        }
                                    });
                                }
                            });
                        }
                    });
                }
            }
        };
        c19tbArr[5] = new TrackerDescObserver();
        ArrayList<C19TB> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c19tbArr);
        List listLIZ = C547420LSf.LIZ(extendEvents, MensaObserverForwarder$observers$1$1.INSTANCE, C21581319Rg.LIZJ);
        ArrayList arrayList = new ArrayList();
        Iterator it = listLIZ.iterator();
        while (it.hasNext()) {
            try {
                objCreateFailure = ((InterfaceC21581719Rk) it.next()).provideObserver();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.co.men14", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                arrayList.add(objCreateFailure);
            }
        }
        arrayListArrayListOf.addAll(CollectionsKt__IterablesKt.flatten(arrayList));
        this.LIZ = arrayListArrayListOf;
    }
}
