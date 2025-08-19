package com.bytedance.android.shopping.anchorv3.commentv2.view;

import X.C0DGR;
import X.C0DMU;
import X.C0DU5;
import X.C0XNL;
import X.C332270Cta;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.model.response.LynxCellDataConfig;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.round.RoundFrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommentLynxCardView extends RoundFrameLayout {
    public IECLiveHybridComponent c;

    public CommentLynxCardView() {
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentLynxCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ui.base.widget.round.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.v.CommentLynxCardView", "com_bytedance_android_shopping_anchorv3_commentv2_view_CommentLynxCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C0DU5 vo) {
        String url;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Lifecycle lifecycle;
        ComponentActivity componentActivity;
        String str9;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(vo, "vo");
        if (this.c != null) {
            return;
        }
        LynxCellDataConfig config = vo.a.getConfig();
        HashMap<String, String> map = null;
        if (config != null && (url = config.getUrl()) != null && url.length() != 0) {
            HashMap map2 = new HashMap();
            map2.put("type", Integer.valueOf(vo.a.getType()));
            map2.put(MiPushMessage.KEY_CONTENT, vo.a.getContent());
            map2.put("extra_data", vo.a.getExtraData());
            HashMap map3 = new HashMap();
            Context context = getContext();
            if (context != null) {
                C332270Cta.LIZ.getClass();
                Activity activityLIZ = C332270Cta.LIZ(context);
                if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                    Object obj = ((C0DGR) ViewModelProviders.of(fragmentActivity).get(C0DGR.class)).a;
                    if (!(obj instanceof C0DMU)) {
                        obj = null;
                    }
                    C0DMU c0dmu = (C0DMU) obj;
                    if (c0dmu != null) {
                        map = c0dmu.LIZ;
                    }
                }
            }
            String str10 = "";
            if (map == null || (str = map.get("EVENT_ORIGIN_FEATURE")) == null) {
                str = "";
            }
            map3.put("EVENT_ORIGIN_FEATURE", str);
            if (map == null || (str2 = map.get("product_id")) == null) {
                str2 = "";
            }
            map3.put("product_id", str2);
            if (map == null || (str3 = map.get("page_name")) == null) {
                str3 = "";
            }
            map3.put("page_name", str3);
            if (map == null || (str4 = map.get("comment_entrance")) == null) {
                str4 = "";
            }
            map3.put("comment_entrance", str4);
            if (map == null || (str5 = map.get("carrier_source")) == null) {
                str5 = "";
            }
            map3.put("carrier_source", str5);
            if (map == null || (str6 = map.get("source_method")) == null) {
                str6 = "";
            }
            map3.put("source_method", str6);
            if (map == null || (str7 = map.get("previous_page")) == null) {
                str7 = "";
            }
            map3.put("previous_page", str7);
            if (map == null || (str8 = map.get("ecom_group_type")) == null) {
                str8 = "";
            }
            map3.put("ecom_group_type", str8);
            if (map != null && (str9 = map.get("store_type")) != null) {
                str10 = str9;
            }
            map3.put("store_type", str10);
            Map<String, String> map4 = vo.b;
            if (map4 != null) {
                map3.putAll(map4);
            }
            map2.put("track_params", map3);
            ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
            if ((context2 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context2) != null) {
                lifecycle = componentActivity.getLifecycle();
            } else {
                lifecycle = null;
            }
            this.c = ECLiveHybridUtil.createLiveHybridComponent(context2, url, map2, this, null, hybridType, lifecycle, true, false, null, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CommentLynxCardView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
    }
}
