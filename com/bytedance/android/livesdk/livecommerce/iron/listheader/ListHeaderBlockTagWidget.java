package com.bytedance.android.livesdk.livecommerce.iron.listheader;

import X.C0OJO;
import X.C0OKC;
import X.C0XNL;
import X.C621410OIu;
import X.C622090OLk;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.utils.ECBlockTagUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ListHeaderBlockTagWidget extends LinearLayout {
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.lis7.ListHeaderBlockTagWidget", "com_bytedance_android_livesdk_livecommerce_iron_listheader_ListHeaderBlockTagWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListHeaderBlockTagWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int LIZ(List<C0OJO> blockTags, int i, final C622090OLk c622090OLk) {
        int iLIZJ;
        int iLIZJ2;
        final LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(blockTags, "blockTags");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        for (Object obj : blockTags) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final C0OJO c0ojo = (C0OJO) obj;
            int iLIZJ3 = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(C0OKC.LIZIZ(c0ojo)));
            if (i3 > 0) {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(4);
            } else {
                iLIZJ = 0;
            }
            if (i2 + iLIZJ3 + iLIZJ <= i) {
                arrayList.add(c0ojo);
                Lazy lazy = ECBlockTagUtils.LIZ;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewLIZIZ = ECBlockTagUtils.LIZIZ(context, c0ojo, null, null, "live", "list_header", null, null, 204);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i3 == 0) {
                    iLIZJ2 = 0;
                } else {
                    iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(4);
                }
                layoutParams.setMargins(iLIZJ2, 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZIZ, layoutParams);
                viewLIZIZ.setFocusable(true);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 16;
                addView(viewLIZIZ, layoutParams2);
                i2 += iLIZJ3 + iLIZJ;
                Map<String, String> map = c0ojo.LIZLLL;
                if (map != null) {
                    linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                    Iterator<T> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == null) {
                            value = "";
                        }
                        linkedHashMap.put(key, value);
                    }
                } else {
                    linkedHashMap = null;
                }
                C621410OIu.LIZLLL(c622090OLk, c0ojo.LIZJ, linkedHashMap, false);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZIZ, new View.OnTouchListener() { // from class: X.0OJN
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 1) {
                            C621410OIu.LIZLLL(c622090OLk, c0ojo.LIZJ, linkedHashMap, true);
                            return false;
                        }
                        return false;
                    }
                });
            }
            i3 = i4;
        }
        return i2;
    }
}
