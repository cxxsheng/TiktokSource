package com.ss.android.ugc.aweme.im.business.readedpage.hades.view;

import X.C0G8G;
import X.C0XNL;
import X.C1707120uPr;
import X.C1707240uQ3;
import X.C1707250uQ4;
import X.InterfaceC1707270uQ6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes29.dex */
public final class ImHadesGroupViewOptCache extends C1707240uQ3 {
    public final C0G8G h;
    public final boolean i;

    public final C0G8G getItemViewModel() {
        return this.h;
    }

    @Override // X.C1707240uQ3
    public boolean getUseCache() {
        return this.i;
    }

    @Override // X.C1707240uQ3
    public final void LIZIZ() {
        getItemViewsMap().clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    @Override // X.C1707240uQ3, com.ss.android.ugc.aweme.im.business.readedpage.hades.view.ImAutoLayerTabLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.readedpage.had.v.ImHadesGroupViewOptCache", "com_ss_android_ugc_aweme_im_business_readedpage_hades_view_ImHadesGroupViewOptCache_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        InterfaceC1707270uQ6 interfaceC1707270uQ6;
        C0G8G c0g8g;
        super.onViewRemoved(view);
        if ((view instanceof InterfaceC1707270uQ6) && (interfaceC1707270uQ6 = (InterfaceC1707270uQ6) view) != null && (c0g8g = this.h) != null) {
            String type = interfaceC1707270uQ6.type();
            Intrinsics.checkNotNullParameter(type, "type");
            if (((ArrayList) c0g8g.a).size() < c0g8g.b) {
                interfaceC1707270uQ6.LIZJ();
                ((ArrayList) c0g8g.a).add(interfaceC1707270uQ6);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImHadesGroupViewOptCache(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = C1707250uQ4.LIZ(context);
        this.i = true;
    }

    @Override // X.C1707240uQ3
    public final InterfaceC1707270uQ6 LIZ(String key, List<C1707120uPr> items) {
        String str;
        Object next;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(items, "items");
        C0G8G c0g8g = this.h;
        if (c0g8g != null) {
            if (Intrinsics.areEqual(key, "im_fast_guide")) {
                str = "guide";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            if (!((ArrayList) c0g8g.a).isEmpty()) {
                Iterator it = ((ArrayList) c0g8g.a).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((InterfaceC1707270uQ6) next).type(), str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InterfaceC1707270uQ6 interfaceC1707270uQ6 = (InterfaceC1707270uQ6) next;
                TypeIntrinsics.asMutableCollection(c0g8g.a).remove(interfaceC1707270uQ6);
                if (interfaceC1707270uQ6 != null) {
                    interfaceC1707270uQ6.LIZIZ(true);
                    interfaceC1707270uQ6.LJ(getItemOperator());
                    return interfaceC1707270uQ6;
                }
            }
        }
        return super.LIZ(key, items);
    }
}
