package com.bytedance.commerce.uikit.flowlayout;

import X.C0B4X;
import X.C0O3L;
import X.C0O3M;
import X.C0O3N;
import X.C0O3O;
import X.C0XNL;
import Y.ACListenerS4S0201000_6;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes7.dex */
public final class TagFlowLayout<T> extends FlowLayout implements C0O3M {
    public static final C0O3N Companion = new Object() { // from class: X.0O3N
    };
    public HashMap _$_findViewCache;
    public C0O3O onSelectListener;
    public int selectedMax;
    public final Set<Integer> selectedView;
    public TagAdapter<T> tagAdapter;
    public C0B4X tagClickListener;

    @Override // com.bytedance.commerce.uikit.flowlayout.FlowLayout
    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.bytedance.commerce.uikit.flowlayout.FlowLayout
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public boolean com_bytedance_commerce_uikit_flowlayout_TagFlowLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public final C0O3O getOnSelectListener() {
        return null;
    }

    @Override // com.bytedance.commerce.uikit.flowlayout.FlowLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_commerce_uikit_flowlayout_TagFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void setOnSelectListener(C0O3O c0o3o) {
    }

    public final TagAdapter<T> getTagAdapter() {
        return this.tagAdapter;
    }

    public final C0B4X getTagClickListener() {
        return this.tagClickListener;
    }

    public final Set<Integer> getSelectedList() {
        return new HashSet(this.selectedView);
    }

    @Override // X.C0O3M
    public void onChanged() {
        this.selectedView.clear();
        changeAdapter();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_default", super.onSaveInstanceState());
        StringBuilder sb = new StringBuilder();
        if (this.selectedView.size() > 0) {
            Iterator<Integer> it = this.selectedView.iterator();
            while (it.hasNext()) {
                sb.append(it.next().intValue());
                sb.append("|");
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        bundle.putString("key_choose_pos", sb.toString());
        return bundle;
    }

    private final void changeAdapter() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        TagAdapter<T> tagAdapter = this.tagAdapter;
        if (tagAdapter != null) {
            HashSet<Integer> selectedList = tagAdapter.getSelectedList();
            int count = tagAdapter.getCount();
            for (int i = 0; i < count; i++) {
                View view = tagAdapter.getView(this, i, tagAdapter.getItem(i));
                if (view != null) {
                    Context context = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    C0O3L c0o3l = new C0O3L(context);
                    view.setDuplicateParentStateEnabled(true);
                    if (view.getLayoutParams() != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0o3l, view.getLayoutParams());
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0o3l, new ViewGroup.MarginLayoutParams(-2, -2));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
                    c0o3l.addView(view);
                    addView(c0o3l);
                    if (selectedList.contains(Integer.valueOf(i))) {
                        setChildChecked(i, c0o3l);
                    }
                    if (tagAdapter.setSelected(i, tagAdapter.getItem(i))) {
                        setChildChecked(i, c0o3l);
                    }
                    view.setClickable(false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0o3l, new ACListenerS4S0201000_6(i, this, c0o3l, 3));
                }
            }
            this.selectedView.addAll(selectedList);
        }
    }

    public final void setTagClickListener(C0B4X c0b4x) {
        this.tagClickListener = c0b4x;
    }

    public TagFlowLayout(Context context) {
        this(context, null, 0);
    }

    public final void setMaxSelectCount(int i) {
        if (this.selectedView.size() > i) {
            this.selectedView.clear();
        }
        this.selectedMax = i;
    }

    public final void setTagAdapter(TagAdapter<T> tagAdapter) {
        this.tagAdapter = tagAdapter;
        if (tagAdapter != null) {
            tagAdapter.setOnDataChangedListener(this);
        }
        this.selectedView.clear();
        changeAdapter();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws NumberFormatException {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            String string = bundle.getString("key_choose_pos");
            if (string != null && string.length() != 0) {
                Object[] array = new Regex("\\|").split(string, 0).toArray(new String[0]);
                if (array != null) {
                    for (String str : (String[]) array) {
                        int i = Integer.parseInt(str);
                        this.selectedView.add(Integer.valueOf(i));
                        View childAt = getChildAt(i);
                        if (!(childAt instanceof C0O3L)) {
                            childAt = null;
                        }
                        C0O3L c0o3l = (C0O3L) childAt;
                        if (c0o3l != null) {
                            setChildChecked(i, c0o3l);
                        }
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            super.onRestoreInstanceState(bundle.getParcelable("key_default"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private final void setChildChecked(int i, C0O3L c0o3l) {
        c0o3l.setChecked(true);
        TagAdapter<T> tagAdapter = this.tagAdapter;
        if (tagAdapter != null) {
            tagAdapter.onSelected(i, c0o3l.getTagView());
        }
    }

    private final void setChildUnChecked(int i, C0O3L c0o3l) {
        c0o3l.setChecked(false);
        TagAdapter<T> tagAdapter = this.tagAdapter;
        if (tagAdapter != null) {
            tagAdapter.unSelected(i, c0o3l.getTagView());
        }
    }

    public static boolean com_bytedance_commerce_uikit_flowlayout_TagFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TagFlowLayout tagFlowLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(tagFlowLayout.com_bytedance_commerce_uikit_flowlayout_TagFlowLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, tagFlowLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com2.uik.flowlayout.TagFlowLayout", "com_bytedance_commerce_uikit_flowlayout_TagFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.commerce.uikit.flowlayout.FlowLayout, android.view.View
    public void onMeasure(int i, int i2) {
        View tagView;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (!(childAt instanceof C0O3L)) {
                childAt = null;
            }
            C0O3L c0o3l = (C0O3L) childAt;
            if (c0o3l != null && c0o3l.getVisibility() != 8 && (tagView = c0o3l.getTagView()) != null && tagView.getVisibility() == 8) {
                c0o3l.setVisibility(8);
            }
        }
        super.onMeasure(i, i2);
    }

    public final void doSelect(C0O3L c0o3l, int i) {
        if (!c0o3l.a) {
            if (this.selectedMax == 1 && this.selectedView.size() == 1) {
                int iIntValue = this.selectedView.iterator().next().intValue();
                View childAt = getChildAt(iIntValue);
                if (childAt != null) {
                    setChildUnChecked(iIntValue, (C0O3L) childAt);
                    setChildChecked(i, c0o3l);
                    this.selectedView.remove(Integer.valueOf(iIntValue));
                    this.selectedView.add(Integer.valueOf(i));
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.commerce.uikit.flowlayout.TagView");
            }
            if (this.selectedMax > 0 && this.selectedView.size() >= this.selectedMax) {
                return;
            }
            setChildChecked(i, c0o3l);
            this.selectedView.add(Integer.valueOf(i));
            return;
        }
        setChildUnChecked(i, c0o3l);
        this.selectedView.remove(Integer.valueOf(i));
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.selectedView = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04032d, R.attr.__res_0x7f04032e, R.attr.__res_0x7f0403d5, R.attr.__res_0x7f0403ed, R.attr.__res_0x7f0403ee});
        this.selectedMax = typedArrayObtainStyledAttributes.getInt(2, -1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
