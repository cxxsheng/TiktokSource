package com.ss.android.ugc.aweme.closefriends.moment3.page.view;

import X.AbstractC1404100mX7;
import X.C0XNL;
import X.C1404080mX5;
import X.InterfaceC1404090mX6;
import X.InterfaceC1404160mXD;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.moment3.page.view.SyncRecyclerView;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class SyncRecyclerView extends FrameLayout {
    public final Map<Object, AbstractC1404100mX7<Object>> a;
    public InterfaceC1404160mXD<Object> b;
    public Object c;
    public final C1404080mX5 d;

    public final <T> InterfaceC1404090mX6<T> getController() {
        C1404080mX5 c1404080mX5 = this.d;
        Intrinsics.checkNotNull(c1404080mX5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.closefriends.moment3.page.view.SyncRecyclerView.IController<T of com.ss.android.ugc.aweme.closefriends.moment3.page.view.SyncRecyclerView.getController>");
        return c1404080mX5;
    }

    public final <T> AbstractC1404100mX7<T> getCurrentShowHolder() {
        Object obj = ((LinkedHashMap) this.a).get(this.c);
        if (obj instanceof AbstractC1404100mX7) {
            return (AbstractC1404100mX7) obj;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.pag.v.SyncRecyclerView", "com_ss_android_ugc_aweme_closefriends_moment3_page_view_SyncRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0mX5] */
    public SyncRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.d = new InterfaceC1404090mX6<Object>() { // from class: X.0mX5
            @Override // X.InterfaceC1404090mX6
            public final void reset() {
                Iterator it = ((LinkedHashMap) this.LIZ.a).entrySet().iterator();
                while (it.hasNext()) {
                    ((AbstractC1404100mX7) ((Map.Entry) it.next()).getValue()).LIZJ();
                }
                ((LinkedHashMap) this.LIZ.a).clear();
                SyncRecyclerView syncRecyclerView = this.LIZ;
                syncRecyclerView.c = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(syncRecyclerView);
            }

            @Override // X.InterfaceC1404090mX6
            public final void LIZJ(C1404070mX4 adapter) {
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                this.LIZ.b = adapter;
            }

            @Override // X.InterfaceC1404090mX6
            public final void LJFF(Object obj) {
                AbstractC1404100mX7 abstractC1404100mX7;
                View viewLIZIZ;
                if (obj != null && (abstractC1404100mX7 = (AbstractC1404100mX7) ((LinkedHashMap) this.LIZ.a).get(obj)) != null && (viewLIZIZ = abstractC1404100mX7.LIZIZ()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, viewLIZIZ);
                }
            }

            @Override // X.InterfaceC1404090mX6
            public final void LJ(Object obj) {
                SyncRecyclerView syncRecyclerView;
                InterfaceC1404160mXD<Object> interfaceC1404160mXD;
                if (obj == null || (interfaceC1404160mXD = (syncRecyclerView = this.LIZ).b) == null) {
                    return;
                }
                Map<Object, AbstractC1404100mX7<Object>> map = syncRecyclerView.a;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(syncRecyclerView.getContext());
                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                C1401470mSs c1401470mSsLIZ = interfaceC1404160mXD.LIZ(syncRecyclerView, layoutInflaterFrom, obj);
                if (c1401470mSsLIZ != null) {
                    SyncRecyclerView syncRecyclerView2 = this.LIZ;
                    syncRecyclerView2.getClass();
                    ViewExtensionsKt.makeGone(c1401470mSsLIZ.LIZIZ);
                    syncRecyclerView2.addView(c1401470mSsLIZ.LIZIZ);
                    map.put(obj, c1401470mSsLIZ);
                }
            }

            @Override // X.InterfaceC1404090mX6
            public final void LIZ(Object obj) {
                if (Intrinsics.areEqual(this.LIZ.c, obj)) {
                    return;
                }
                SyncRecyclerView syncRecyclerView = this.LIZ;
                AbstractC1404100mX7 abstractC1404100mX7 = (AbstractC1404100mX7) ((LinkedHashMap) syncRecyclerView.a).get(syncRecyclerView.c);
                if (abstractC1404100mX7 != null) {
                    this.LIZ.getClass();
                    ViewExtensionsKt.makeGone(abstractC1404100mX7.LIZIZ());
                }
                SyncRecyclerView syncRecyclerView2 = this.LIZ;
                syncRecyclerView2.c = obj;
                AbstractC1404100mX7 abstractC1404100mX72 = (AbstractC1404100mX7) ((LinkedHashMap) syncRecyclerView2.a).get(obj);
                if (abstractC1404100mX72 != null) {
                    this.LIZ.getClass();
                    ViewExtensionsKt.LJIIIIZZ(abstractC1404100mX72.LIZIZ());
                }
                final SyncRecyclerView syncRecyclerView3 = this.LIZ;
                TimonTransmit.android_view_View_post(syncRecyclerView3, new Runnable() { // from class: X.0mXG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        syncRecyclerView3.requestLayout();
                    }
                });
            }

            @Override // X.InterfaceC1404090mX6
            public final void LIZLLL(Object obj) {
                View viewLIZIZ;
                if (obj == null) {
                    return;
                }
                if (!this.LIZ.a.containsKey(obj)) {
                    LJ(obj);
                }
                AbstractC1404100mX7 abstractC1404100mX7 = (AbstractC1404100mX7) ((LinkedHashMap) this.LIZ.a).get(obj);
                if (abstractC1404100mX7 != null && (viewLIZIZ = abstractC1404100mX7.LIZIZ()) != null) {
                    if (!Intrinsics.areEqual(viewLIZIZ.getParent(), this.LIZ)) {
                        ViewParent parent = viewLIZIZ.getParent();
                        if (!(parent instanceof ViewGroup)) {
                            parent = null;
                        }
                        ViewGroup viewGroup = (ViewGroup) parent;
                        if (viewGroup != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZIZ);
                        }
                        this.LIZ.addView(viewLIZIZ);
                    }
                    AbstractC1404100mX7 abstractC1404100mX72 = (AbstractC1404100mX7) ((LinkedHashMap) this.LIZ.a).get(obj);
                    if (abstractC1404100mX72 != null) {
                        abstractC1404100mX72.LIZ(obj);
                    }
                }
            }

            @Override // X.InterfaceC1404090mX6
            public final void LIZIZ(float f, VideoItemParams videoItemParams, VideoItemParams videoItemParams2) {
                if (f <= 0.5f) {
                    AbstractC1404100mX7 abstractC1404100mX7 = (AbstractC1404100mX7) ((LinkedHashMap) this.LIZ.a).get(videoItemParams);
                    if (abstractC1404100mX7 != null) {
                        this.LIZ.getClass();
                        ViewExtensionsKt.LJIIIIZZ(abstractC1404100mX7.LIZIZ());
                    }
                    AbstractC1404100mX7 abstractC1404100mX72 = (AbstractC1404100mX7) ((LinkedHashMap) this.LIZ.a).get(videoItemParams2);
                    if (abstractC1404100mX72 != null) {
                        this.LIZ.getClass();
                        ViewExtensionsKt.makeGone(abstractC1404100mX72.LIZIZ());
                        return;
                    }
                    return;
                }
                AbstractC1404100mX7 abstractC1404100mX73 = (AbstractC1404100mX7) ((LinkedHashMap) this.LIZ.a).get(videoItemParams);
                if (abstractC1404100mX73 != null) {
                    this.LIZ.getClass();
                    ViewExtensionsKt.makeGone(abstractC1404100mX73.LIZIZ());
                }
                AbstractC1404100mX7 abstractC1404100mX74 = (AbstractC1404100mX7) ((LinkedHashMap) this.LIZ.a).get(videoItemParams2);
                if (abstractC1404100mX74 == null) {
                    return;
                }
                this.LIZ.getClass();
                ViewExtensionsKt.LJIIIIZZ(abstractC1404100mX74.LIZIZ());
            }
        };
    }
}
