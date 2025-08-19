package com.bytedance.android.shopping.store.tabkit.view;

import X.C048J;
import X.C0B4Z;
import X.C0XNL;
import X.C337470D4s;
import X.C357840Dtj;
import X.C603810NfU;
import X.C603830NfW;
import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RightItemView extends LinearLayout {
    public final AttributeSet a;
    public final ArrayList<C603810NfU> b;
    public final ArrayList<View> c;
    public C0B4Z d;

    public final AttributeSet getAttrs() {
        return this.a;
    }

    public final C0B4Z getOnItemClickListener() {
        return this.d;
    }

    private final TextView getTextView() {
        KeyEvent.Callback next;
        Iterator<View> it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof TextView) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        KeyEvent.Callback textView = (View) next;
        if (textView == null) {
            textView = new TextView(getContext());
        } else {
            this.c.remove(textView);
        }
        return (TextView) textView;
    }

    private final ECDraweeView getECDraweeView() {
        View next;
        Iterator<View> it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof ECDraweeView) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        View eCDraweeView = next;
        if (eCDraweeView == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            eCDraweeView = new ECDraweeView(context, null, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new ViewGroup.LayoutParams(C357840Dtj.LIZIZ(24), C357840Dtj.LIZIZ(24)));
        } else {
            this.c.remove(eCDraweeView);
        }
        return (ECDraweeView) eCDraweeView;
    }

    public final void setOnItemClickListener(C0B4Z c0b4z) {
        this.d = c0b4z;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.v.rig5", "com_bytedance_android_shopping_store_tabkit_view_RightItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RightItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = attributeSet;
        this.b = new ArrayList<>();
        this.c = new ArrayList<>();
    }

    public final void LIZ(List<C603810NfU> list, C603830NfW c603830NfW) {
        int iLIZIZ;
        int iIntValue;
        String strLJI;
        Integer numLIZIZ;
        Integer numLIZ;
        Integer numLJFF;
        this.b.clear();
        if (list != null) {
            this.b.addAll(list);
        }
        this.c.addAll(ViewKt.getChildren(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        int i = 0;
        if (c603830NfW != null && (numLJFF = c603830NfW.LJFF()) != null) {
            iLIZIZ = C357840Dtj.LIZIZ(numLJFF);
        } else {
            iLIZIZ = 0;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.getPaint().setColor(0);
        setShowDividers(2);
        shapeDrawable.setIntrinsicWidth(iLIZIZ);
        setDividerDrawable(shapeDrawable);
        Iterator<C603810NfU> it = this.b.iterator();
        while (it.hasNext()) {
            C603810NfU next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C603810NfU c603810NfU = next;
            if (c603810NfU.LIZJ() != null) {
                ECDraweeView eCDraweeView = getECDraweeView();
                ExtensionsKt.LIZJ(c603830NfW, eCDraweeView);
                ExtensionsKt.LJ(ImageHelper.INSTANCE, eCDraweeView, c603810NfU.LIZJ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCDraweeView, new ACListenerS19S0200000_6(this, i, c603810NfU, 55));
                addView(eCDraweeView);
            } else if (c603810NfU.LJ() != null) {
                TextView textView = getTextView();
                if (c603830NfW != null && (numLIZ = c603830NfW.LIZ()) != null) {
                    C337470D4s.LJIIIIZZ(numLIZ.intValue(), textView);
                }
                textView.setText(c603810NfU.LJ());
                if (c603830NfW != null && (numLIZIZ = c603830NfW.LIZIZ()) != null) {
                    iIntValue = numLIZIZ.intValue();
                } else {
                    iIntValue = 400;
                }
                C048J.LIZJ(textView, Integer.valueOf(iIntValue));
                if (c603830NfW == null || (strLJI = c603830NfW.LJI()) == null) {
                    strLJI = "#FFFFFFFF";
                }
                try {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJI));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.v.rig5", "uite", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS19S0200000_6(this, i, c603810NfU, 56));
                addView(textView);
            }
            i = i2;
        }
    }
}
