package com.bytedance.android.shopping.widget.flow;

import X.AbstractC616150NzO;
import X.C0XNL;
import X.C10813044q;
import X.C614980NxV;
import X.InterfaceC616160NzP;
import X.InterfaceC616170NzQ;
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
public class TagFlowLayout extends C10813044q {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f7294m = 0;
    public AbstractC616150NzO i;
    public int j;
    public final Set<Integer> k;
    public InterfaceC616160NzP l;

    public void setOnSelectListener(InterfaceC616170NzQ interfaceC616170NzQ) {
    }

    public AbstractC616150NzO getAdapter() {
        return this.i;
    }

    public List<List<View>> getAllViews() {
        return this.a;
    }

    public List<Integer> getLineHeight() {
        return this.b;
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

    public void setOnTagClickListener(InterfaceC616160NzP interfaceC616160NzP) {
        this.l = interfaceC616160NzP;
    }

    public final void LIZ(C614980NxV c614980NxV) {
        c614980NxV.setChecked(true);
        AbstractC616150NzO abstractC616150NzO = this.i;
        c614980NxV.getTagView();
        abstractC616150NzO.getClass();
    }

    public void setMaxSelectCount(int i) {
        if (((HashSet) this.k).size() > i) {
            ((HashSet) this.k).clear();
        }
        this.j = i;
    }

    @Override // X.C10813044q, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.w.flo.TagFlowLayout", "com_bytedance_android_shopping_widget_flow_TagFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                    C614980NxV c614980NxV = (C614980NxV) getChildAt(i);
                    if (c614980NxV != null) {
                        LIZ(c614980NxV);
                    }
                }
            }
            super.onRestoreInstanceState(bundle.getParcelable("key_default"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public void setAdapter(AbstractC616150NzO abstractC616150NzO) {
        int size;
        this.i = abstractC616150NzO;
        abstractC616150NzO.getClass();
        ((HashSet) this.k).clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        AbstractC616150NzO abstractC616150NzO2 = this.i;
        HashSet<Integer> hashSet = abstractC616150NzO2.LIZIZ;
        int i = 0;
        while (true) {
            List<T> list = abstractC616150NzO2.LIZ;
            if (list == 0) {
                size = 0;
            } else {
                size = list.size();
            }
            if (i < size) {
                View viewLIZ = abstractC616150NzO2.LIZ(this, abstractC616150NzO2.LIZ.get(i));
                C614980NxV c614980NxV = new C614980NxV(getContext());
                viewLIZ.setDuplicateParentStateEnabled(true);
                if (viewLIZ.getLayoutParams() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c614980NxV, viewLIZ.getLayoutParams());
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c614980NxV, new ViewGroup.MarginLayoutParams(-2, -2));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, new ViewGroup.LayoutParams(-1, -1));
                c614980NxV.addView(viewLIZ);
                addView(c614980NxV);
                if (hashSet.contains(Integer.valueOf(i))) {
                    LIZ(c614980NxV);
                }
                AbstractC616150NzO abstractC616150NzO3 = this.i;
                abstractC616150NzO2.LIZ.get(i);
                abstractC616150NzO3.getClass();
                viewLIZ.setClickable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c614980NxV, new ACListenerS8S0201000_14(this, c614980NxV, i, 4));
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

    @Override // X.C10813044q, android.view.View
    public final void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            C614980NxV c614980NxV = (C614980NxV) getChildAt(i3);
            if (c614980NxV.getVisibility() != 8 && c614980NxV.getTagView().getVisibility() == 8) {
                c614980NxV.setVisibility(8);
            }
        }
        super.onMeasure(i, i2);
    }
}
