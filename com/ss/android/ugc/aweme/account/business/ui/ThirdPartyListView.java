package com.ss.android.ugc.aweme.account.business.ui;

import X.C0XNL;
import X.InterfaceC1068803zv;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ThirdPartyListView extends ConstraintLayout {
    public Map<Integer, View> a;
    public List<? extends View> b;

    public int E1() {
        return R.layout.__res_0x7f0d03fe;
    }

    public final List<View> getPlatformViews() {
        List list = this.b;
        if (list == null) {
            return null;
        }
        return list;
    }

    public final List<String> getShowPlatform() {
        ArrayList arrayList = new ArrayList();
        List<? extends View> list = this.b;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("platformList");
            list = null;
        }
        for (View view : list) {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
            if (view.getVisibility() == 0) {
                arrayList.add(tag);
            }
        }
        return arrayList;
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.ThirdPartyListView", "com_ss_android_ugc_aweme_account_business_ui_ThirdPartyListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setThirdPartyVisibleController(InterfaceC1068803zv controller) {
        int i;
        Intrinsics.checkNotNullParameter(controller, "controller");
        List<? extends View> list = this.b;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("platformList");
            list = null;
        }
        for (View view : list) {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
            if (controller.LIZ((String) tag)) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ThirdPartyListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(E1(), this);
        this.b = CollectionsKt__CollectionsKt.listOf((Object[]) new ImageView[]{D1(R.id.llj), D1(R.id.lll), D1(R.id.llk), D1(R.id.lln), D1(R.id.llm)});
    }
}
