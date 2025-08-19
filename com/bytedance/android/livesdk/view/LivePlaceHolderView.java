package com.bytedance.android.livesdk.view;

import X.C0XNL;
import X.InterfaceC1301930jsK;
import X.LayoutInflaterFactory2C1303150juI;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.view.LivePlaceHolderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes22.dex */
public class LivePlaceHolderView extends View {
    public static final String a = LivePlaceHolderView.class.getName();

    public static LayoutInflater LIZ(LayoutInflater layoutInflater) {
        if (layoutInflater == null) {
            return null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(layoutInflater.getContext());
        if (layoutInflaterCloneInContext == null) {
            return layoutInflater;
        }
        layoutInflaterCloneInContext.setFactory2(new LayoutInflaterFactory2C1303150juI(new InterfaceC1301930jsK() { // from class: X.0kAa
            @Override // X.InterfaceC1301930jsK
            public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
                View viewCreateView = null;
                if (TextUtils.equals(LivePlaceHolderView.a, str) && context != null && attributeSet != null) {
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040ac2, R.attr.__res_0x7f040c0d}, 0, 0);
                    String string = typedArrayObtainStyledAttributes.getString(0);
                    String string2 = typedArrayObtainStyledAttributes.getString(1);
                    if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                        try {
                            IService service = ServiceManager.getService(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(string2));
                            if (service instanceof InterfaceC1313260kAb) {
                                viewCreateView = ((InterfaceC1313260kAb) service).createView(string, context, attributeSet);
                            }
                        } catch (ClassNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.v.liv581", "cv", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    typedArrayObtainStyledAttributes.recycle();
                }
                return viewCreateView;
            }
        }));
        return layoutInflaterCloneInContext;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.v.liv581", "com_bytedance_android_livesdk_view_LivePlaceHolderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LivePlaceHolderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
