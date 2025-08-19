package com.bytedance.android.livesdk.livecommerce.iron.listheader;

import X.C08XV;
import X.C0OAW;
import X.C0XNL;
import X.C622090OLk;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.RitTagTrack;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ListHeaderTagWidget extends C08XV<ECDraweeView> {
    public final C0OAW a;

    @Override // X.C08XV, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.lis7.ListHeaderTagWidget", "com_bytedance_android_livesdk_livecommerce_iron_listheader_ListHeaderTagWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListHeaderTagWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C0OAW(this);
    }

    public final int LIZIZ(List<ECRitTag> list, int i, final C622090OLk c622090OLk) {
        int width;
        int iLIZJ;
        int width2;
        int iLIZJ2;
        measure(-2, -2);
        final ArrayList arrayList = new ArrayList();
        long j = 0;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ECRitTag eCRitTag = (ECRitTag) obj;
            ECUrlModel textIcon = eCRitTag.getTextIcon();
            if (textIcon != null) {
                width2 = textIcon.getWidth();
            } else {
                width2 = 0;
            }
            int iLIZJ3 = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(width2));
            if (i2 > 0) {
                iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(4);
            } else {
                iLIZJ2 = 0;
            }
            if (iLIZJ3 + j + iLIZJ2 <= i) {
                arrayList.add(eCRitTag);
                j += iLIZJ3 + iLIZJ2;
            }
            i2 = i3;
        }
        if (EComABUtils.isRitTagBuryingOptEnable()) {
            final String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via((View) this));
            AsyncTaskKt.asyncEventWithoutLibra("reportShowTags", new Runnable() { // from class: X.0OAY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<ECRitTag> list2 = arrayList;
                    if (list2 != null) {
                        C622090OLk c622090OLk2 = c622090OLk;
                        String str = pageId;
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            RitTagTrack tagTrack = ((ECRitTag) it.next()).getTagTrack();
                            if (c622090OLk2 != null && tagTrack != null) {
                                C0OP1.LIZLLL(c622090OLk2, tagTrack, null, "live_shop_entrance_cart_list", "a1.b0715.c9204.d7082", str);
                            }
                        }
                    }
                }
            });
        }
        C0OAW c0oaw = this.a;
        c0oaw.LIZ = arrayList;
        c0oaw.LIZIZ = c622090OLk;
        LIZ(arrayList.size(), this.a);
        Iterator it = arrayList.iterator();
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ECUrlModel textIcon2 = ((ECRitTag) next).getTextIcon();
            if (textIcon2 != null) {
                width = textIcon2.getWidth();
            } else {
                width = 0;
            }
            int iLIZJ4 = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(width));
            if (i5 > 0) {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(4);
            } else {
                iLIZJ = 0;
            }
            i4 += iLIZJ4 + iLIZJ;
            i5 = i6;
        }
        return i4;
    }
}
