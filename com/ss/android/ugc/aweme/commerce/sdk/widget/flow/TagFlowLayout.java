package com.ss.android.ugc.aweme.commerce.sdk.widget.flow;

import X.AbstractC614950NxS;
import X.C0XNL;
import X.C10812044p;
import X.C614940NxR;
import X.InterfaceC614960NxT;
import X.InterfaceC614970NxU;
import Y.ACListenerS8S0201000_14;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public class TagFlowLayout extends C10812044p {
    public static final /* synthetic */ int l = 0;
    public AbstractC614950NxS i;
    public int j;
    public final Set<Integer> k;

    public void setOnSelectListener(InterfaceC614960NxT interfaceC614960NxT) {
    }

    public void setOnTagClickListener(InterfaceC614970NxU interfaceC614970NxU) {
    }

    public AbstractC614950NxS getAdapter() {
        return this.i;
    }

    public Set<Integer> getSelectedList() {
        return new HashSet(this.k);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_default", super.onSaveInstanceState());
        StringBuilder sb = new StringBuilder();
        if (((HashSet) this.k).size() > 0) {
            Iterator it = ((HashSet) this.k).iterator();
            while (it.hasNext()) {
                sb.append(((Integer) it.next()).intValue());
                sb.append("|");
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        bundle.putString("key_choose_pos", sb.toString());
        return bundle;
    }

    public final void LIZ(C614940NxR c614940NxR) {
        c614940NxR.setChecked(true);
        AbstractC614950NxS abstractC614950NxS = this.i;
        c614940NxR.getTagView();
        abstractC614950NxS.getClass();
    }

    public void setMaxSelectCount(int i) {
        if (((HashSet) this.k).size() > i) {
            ((HashSet) this.k).clear();
        }
        this.j = i;
    }

    @Override // X.C10812044p, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.flo.TagFlowLayout", "com_ss_android_ugc_aweme_commerce_sdk_widget_flow_TagFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws NumberFormatException {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            String string = bundle.getString("key_choose_pos");
            if (!TextUtils.isEmpty(string)) {
                for (String str : string.split("\\|")) {
                    int i = Integer.parseInt(str);
                    ((HashSet) this.k).add(Integer.valueOf(i));
                    C614940NxR c614940NxR = (C614940NxR) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                    if (c614940NxR != null) {
                        LIZ(c614940NxR);
                    }
                }
            }
            super.onRestoreInstanceState(bundle.getParcelable("key_default"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public void setAdapter(AbstractC614950NxS abstractC614950NxS) {
        int size;
        this.i = abstractC614950NxS;
        abstractC614950NxS.getClass();
        ((HashSet) this.k).clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        AbstractC614950NxS abstractC614950NxS2 = this.i;
        HashSet<Integer> hashSet = abstractC614950NxS2.LIZIZ;
        int i = 0;
        while (true) {
            List<T> list = abstractC614950NxS2.LIZ;
            if (list == 0) {
                size = 0;
            } else {
                size = list.size();
            }
            if (i < size) {
                View viewLIZ = abstractC614950NxS2.LIZ(abstractC614950NxS2.LIZ.get(i));
                C614940NxR c614940NxR = new C614940NxR(getContext());
                viewLIZ.setDuplicateParentStateEnabled(true);
                if (viewLIZ.getLayoutParams() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c614940NxR, viewLIZ.getLayoutParams());
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c614940NxR, new ViewGroup.MarginLayoutParams(-2, -2));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, new ViewGroup.LayoutParams(-1, -1));
                c614940NxR.addView(viewLIZ);
                addView(c614940NxR);
                if (hashSet.contains(Integer.valueOf(i))) {
                    LIZ(c614940NxR);
                }
                AbstractC614950NxS abstractC614950NxS3 = this.i;
                abstractC614950NxS2.LIZ.get(i);
                abstractC614950NxS3.getClass();
                viewLIZ.setClickable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c614940NxR, new ACListenerS8S0201000_14(this, c614940NxR, i, 5));
                i++;
            } else {
                this.k.addAll(hashSet);
                return;
            }
        }
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.k = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408f0, R.attr.__res_0x7f040d5e, R.attr.__res_0x7f040d62, R.attr.__res_0x7f040d65, R.attr.__res_0x7f040d68});
        this.j = typedArrayObtainStyledAttributes.getInt(0, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // X.C10812044p, android.view.View
    public final void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            C614940NxR c614940NxR = (C614940NxR) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            if (c614940NxR.getVisibility() != 8 && c614940NxR.getTagView().getVisibility() == 8) {
                c614940NxR.setVisibility(8);
            }
        }
        super.onMeasure(i, i2);
    }
}
