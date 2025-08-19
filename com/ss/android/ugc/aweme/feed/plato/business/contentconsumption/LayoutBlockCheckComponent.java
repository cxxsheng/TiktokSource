package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption;

import X.InterfaceC1659530tB6;
import X.RunnableC938000aPL;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class LayoutBlockCheckComponent extends AbsFeedComponent {
    public final RunnableC938000aPL j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LayoutBlockCheckComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0aPL] */
    public LayoutBlockCheckComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new Runnable() { // from class: X.0aPL
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws android.content.res.Resources.NotFoundException {
                /*
                    r11 = this;
                    com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.LayoutBlockCheckComponent r0 = r11.a
                    com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r0.getCurrentViewHolder()
                    if (r0 == 0) goto Lc9
                    X.08c8 r0 = r0.getFeedUGView()
                    if (r0 == 0) goto Lc9
                    android.view.View r1 = r0.getRootView()
                    if (r1 == 0) goto Lc9
                    com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.LayoutBlockCheckComponent r6 = r11.a
                    r0 = 2131389087(0x7f0a6a9f, float:1.8398707E38)
                    android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                    if (r3 == 0) goto Lc9
                    r6.getClass()
                    android.view.ViewParent r2 = r3.getParent()
                    r1 = 0
                    r7 = 0
                    r5 = 0
                L29:
                    if (r2 == 0) goto L57
                    boolean r0 = r3.isLayoutRequested()
                    if (r0 == 0) goto L47
                    boolean r0 = r2.isLayoutRequested()
                    if (r0 != 0) goto L47
                    if (r1 != 0) goto L3b
                    r1 = 1
                    r7 = r3
                L3b:
                    boolean r0 = r2 instanceof android.view.View
                    if (r0 == 0) goto L53
                    int r5 = r5 + 1
                    r0 = r2
                    android.view.View r0 = (android.view.View) r0
                    r0.forceLayout()
                L47:
                    boolean r0 = r2 instanceof android.view.View
                    if (r0 == 0) goto L4e
                    r3 = r2
                    android.view.View r3 = (android.view.View) r3
                L4e:
                    android.view.ViewParent r2 = r2.getParent()
                    goto L29
                L53:
                    r2.requestLayout()
                    goto L47
                L57:
                    if (r1 == 0) goto Lc9
                    if (r7 == 0) goto Lc9
                    int r0 = r7.getId()
                    if (r0 <= 0) goto L89
                    X.0tB6 r0 = r6.a     // Catch: android.content.res.Resources.NotFoundException -> L7a
                    android.content.Context r0 = r0.getContextP()     // Catch: android.content.res.Resources.NotFoundException -> L7a
                    if (r0 == 0) goto L89
                    android.content.res.Resources r1 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L7a
                    if (r1 == 0) goto L89
                    int r0 = r7.getId()     // Catch: android.content.res.Resources.NotFoundException -> L7a
                    java.lang.String r3 = r1.getResourceName(r0)     // Catch: android.content.res.Resources.NotFoundException -> L7a
                    if (r3 != 0) goto L8b
                    goto L89
                L7a:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.f.pla1.bu.con6.lay15"
                    java.lang.String r2 = "chandfixlaybl"
                    java.lang.String r1 = "android/content/res/Resources$NotFoundException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4)
                L89:
                    java.lang.String r3 = ""
                L8b:
                    java.lang.String r4 = "layout_blocked"
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                    java.lang.String r1 = r6.getEventType()
                    java.lang.String r0 = "enter_from"
                    r2.appendParam(r0, r1)
                    java.lang.String r0 = "view_id"
                    r2.appendParam(r0, r3)
                    java.lang.String r0 = "depth"
                    r2.appendParam(r0, r5)
                    java.lang.String r1 = "type"
                    java.lang.String r0 = "feed"
                    r2.appendParam(r1, r0)
                    java.lang.Class r0 = r7.getClass()
                    java.lang.String r1 = r0.getCanonicalName()
                    java.lang.String r0 = "blocked_view_class"
                    r2.appendParam(r0, r1)
                    java.util.Map r5 = r2.builder()
                    java.lang.String r6 = "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.LayoutBlockCheckComponent"
                    java.lang.String r7 = "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.LayoutBlockCheckComponent"
                    java.lang.String r8 = "checkAndFixLayoutBlock"
                    java.lang.String r9 = "(Landroid/view/View;)V"
                    java.lang.String r10 = "0"
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
                Lc9:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC938000aPL.run():void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        View view;
        Fragment fragment = getFragment();
        if (fragment != null && (view = fragment.getView()) != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.j);
            TimonTransmit.android_view_View_postDelayed(view, this.j, 500L);
        }
    }
}
