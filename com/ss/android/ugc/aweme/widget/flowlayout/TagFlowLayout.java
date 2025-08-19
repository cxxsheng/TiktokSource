package com.ss.android.ugc.aweme.widget.flowlayout;

import X.C0O6E;
import X.C0O6F;
import X.C0O6G;
import X.C0O6H;
import X.C0O6I;
import X.C0XNL;
import X.C616060NzF;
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
public class TagFlowLayout extends FlowLayout implements C0O6I {
    public static final /* synthetic */ int p = 0;
    public C0O6E k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<Integer> f13717m;
    public C0O6F n;
    public C0O6G o;

    public void setOnSelectStateChangeListener(C0O6H c0o6h) {
    }

    public C0O6E getAdapter() {
        return this.k;
    }

    public Set<Integer> getSelectedList() {
        return new HashSet(this.f13717m);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_default", super.onSaveInstanceState());
        StringBuilder sb = new StringBuilder();
        if (((HashSet) this.f13717m).size() > 0) {
            Iterator it = ((HashSet) this.f13717m).iterator();
            while (it.hasNext()) {
                sb.append(((Integer) it.next()).intValue());
                sb.append("|");
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        bundle.putString("key_choose_pos", sb.toString());
        return bundle;
    }

    public final void LIZ() {
        int size;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        C0O6E c0o6e = this.k;
        if (c0o6e == null) {
            return;
        }
        HashSet<Integer> hashSet = c0o6e.LIZLLL;
        int i = 0;
        while (true) {
            List<T> list = c0o6e.LIZ;
            if (list == 0) {
                size = 0;
            } else {
                size = list.size();
            }
            if (i < size) {
                View viewLIZ = c0o6e.LIZ(this, i, c0o6e.LIZ.get(i));
                C616060NzF c616060NzF = new C616060NzF(getContext());
                c0o6e.LIZIZ.append(i, c616060NzF);
                c616060NzF.setAllowSelect(true);
                viewLIZ.setDuplicateParentStateEnabled(true);
                if (viewLIZ.getLayoutParams() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c616060NzF, viewLIZ.getLayoutParams());
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c616060NzF, new ViewGroup.MarginLayoutParams(-2, -2));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, new ViewGroup.LayoutParams(-1, -1));
                c616060NzF.addView(viewLIZ);
                addView(c616060NzF);
                if (hashSet.contains(Integer.valueOf(i))) {
                    LIZJ(c616060NzF);
                }
                C0O6E c0o6e2 = this.k;
                c0o6e.LIZ.get(i);
                c0o6e2.getClass();
                viewLIZ.setClickable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c616060NzF, new ACListenerS8S0201000_14(this, c616060NzF, i, 3));
                i++;
            } else {
                this.f13717m.addAll(hashSet);
                return;
            }
        }
    }

    public void setOnSelectListener(C0O6F c0o6f) {
        this.n = c0o6f;
    }

    public void setOnTagClickListener(C0O6G c0o6g) {
        this.o = c0o6g;
    }

    public final void LIZJ(C616060NzF c616060NzF) {
        c616060NzF.setChecked(true);
        if (this.k != null) {
            c616060NzF.getTagView();
        }
    }

    public void setAdapter(C0O6E c0o6e) {
        this.k = c0o6e;
        c0o6e.LIZJ = this;
        ((HashSet) this.f13717m).clear();
        LIZ();
    }

    public void setMaxSelectCount(int i) {
        if (((HashSet) this.f13717m).size() > i) {
            ((HashSet) this.f13717m).clear();
        }
        this.l = i;
    }

    @Override // com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.flowlayout.TagFlowLayout", "com_ss_android_ugc_aweme_widget_flowlayout_TagFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                    ((HashSet) this.f13717m).add(Integer.valueOf(i));
                    C616060NzF c616060NzF = (C616060NzF) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                    if (c616060NzF != null) {
                        LIZJ(c616060NzF);
                    }
                }
            }
            super.onRestoreInstanceState(bundle.getParcelable("key_default"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public static int LIZIZ(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.l = -1;
        this.f13717m = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408ef, R.attr.__res_0x7f040d5c, R.attr.__res_0x7f040d5d, R.attr.__res_0x7f040d60, R.attr.__res_0x7f040d61, R.attr.__res_0x7f040d64, R.attr.__res_0x7f040d67});
        this.l = typedArrayObtainStyledAttributes.getInt(0, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            C616060NzF c616060NzF = (C616060NzF) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            if (c616060NzF.getVisibility() != 8 && c616060NzF.getTagView().getVisibility() == 8) {
                c616060NzF.setVisibility(8);
            }
        }
        super.onMeasure(i, i2);
    }
}
