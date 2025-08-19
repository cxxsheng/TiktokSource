package com.ss.android.ugc.gamora.editor.toolbar;

import X.C0UCM;
import X.C677770QbU;
import Y.AObjectS141S0100000_1;
import Y.AObjectS144S0100000_4;
import Y.AObjectS98S0101000_17;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class EditToolbarHelper {
    public final LifecycleOwner LIZ;
    public final EditToolbarViewModel LIZIZ;
    public final C0UCM LIZJ;
    public final CompositeDisposable LIZLLL;
    public final List<Pair<LiveData<Object>, Observer<Object>>> LJ;

    public final void LIZ() {
        this.LIZLLL.clear();
        for (Pair<LiveData<Object>, Observer<Object>> pair : this.LJ) {
            pair.getFirst().removeObserver(pair.getSecond());
        }
        ((ArrayList) this.LJ).clear();
        this.LIZIZ.Ay0(2);
    }

    public final void LIZLLL(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            LiveData liveData = (LiveData) ((Map) this.LIZIZ.D.getValue()).get(Integer.valueOf(iIntValue));
            if (liveData != null) {
                LJIIIZ(liveData, this.LIZ, new AObjectS98S0101000_17(this, iIntValue, 0));
            }
        }
    }

    public final void LJFF(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            LiveData liveData = (LiveData) ((Map) this.LIZIZ.E.getValue()).get(Integer.valueOf(iIntValue));
            if (liveData != null) {
                LJIIIZ(liveData, this.LIZ, new AObjectS98S0101000_17(this, iIntValue, 1));
            }
        }
    }

    public final void LJII(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            LiveData liveData = (LiveData) ((Map) this.LIZIZ.B.getValue()).get(Integer.valueOf(iIntValue));
            if (liveData != null) {
                LJIIIZ(liveData, this.LIZ, new AObjectS98S0101000_17(this, iIntValue, 2));
            }
        }
    }

    public final void LJ(Map<Integer, ? extends View> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            View view = (View) entry.getValue();
            LiveData liveData = (LiveData) ((Map) this.LIZIZ.D.getValue()).get(Integer.valueOf(iIntValue));
            if (liveData != null) {
                LJIIIZ(liveData, this.LIZ, new AObjectS144S0100000_4(view, 271));
            }
        }
    }

    public final void LJI(Map<Integer, ? extends View> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            View view = (View) entry.getValue();
            LiveData liveData = (LiveData) ((Map) this.LIZIZ.E.getValue()).get(Integer.valueOf(iIntValue));
            if (liveData != null) {
                LJIIIZ(liveData, this.LIZ, new AObjectS141S0100000_1(view, 72));
            }
        }
    }

    public final void LJIIIIZZ(Map<Integer, ? extends View> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            View view = (View) entry.getValue();
            LiveData liveData = (LiveData) ((Map) this.LIZIZ.B.getValue()).get(Integer.valueOf(iIntValue));
            if (liveData != null) {
                LJIIIZ(liveData, this.LIZ, new AObjectS141S0100000_1(view, 73));
            }
        }
    }

    public final void LIZIZ(BaseJediView baseJediView, C677770QbU item) {
        Intrinsics.checkNotNullParameter(baseJediView, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ViewCompat.setAccessibilityDelegate(item, new AccessibilityDelegateCompat() { // from class: X.0Lwv
            public boolean a;

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
                if (this.a && !TextUtils.isEmpty(objectRef.element)) {
                    info.setContentDescription(objectRef.element);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onInitializeAccessibilityEvent(host, event);
                if (event.getEventType() == 1) {
                    this.a = true;
                } else if (event.getEventType() == 256 || event.getEventType() == 65536) {
                    this.a = false;
                }
                if (this.a && !TextUtils.isEmpty(objectRef.element)) {
                    event.setContentDescription(objectRef.element);
                    List<CharSequence> text = event.getText();
                    if (text != null) {
                        text.add(objectRef.element);
                    }
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                if (event.getEventType() == 1) {
                    this.a = true;
                } else if (event.getEventType() == 256 || event.getEventType() == 65536) {
                    this.a = false;
                }
                if (this.a && !TextUtils.isEmpty(objectRef.element)) {
                    event.setContentDescription(objectRef.element);
                    List<CharSequence> text = event.getText();
                    if (text != null) {
                        text.add(objectRef.element);
                    }
                }
            }
        });
        item.setAccessibilityLiveRegion(0);
        baseJediView.selectNonNullSubscribe(this.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarHelper$initAutoEnhanceObserver$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getAutoEnhanceIcon();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(item, 107));
        baseJediView.selectNonNullSubscribe(this.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarHelper$initAutoEnhanceObserver$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getAutoEnhanceDescription();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(item, 108));
        baseJediView.selectNonNullSubscribe(this.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarHelper$initAutoEnhanceObserver$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getAutoEnhanceAnnouncement();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(objectRef, (Ref.ObjectRef<String>) 109));
    }

    public final void LIZJ(BaseJediView baseJediView, C677770QbU item) {
        Intrinsics.checkNotNullParameter(baseJediView, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        baseJediView.selectNonNullSubscribe(this.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarHelper$initChooseMusicObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getChooseMusicText();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(item, 110));
        baseJediView.selectNonNullSubscribe(this.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarHelper$initChooseMusicObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getChooseMusicIcon();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(item, 111));
        baseJediView.selectNonNullSubscribe(this.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarHelper$initChooseMusicObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((EditToolbarState) obj).getChooseMusicLoading());
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(item, 112));
    }

    public final <T> void LJIIIZ(LiveData<T> liveData, LifecycleOwner lifecycleOwner, Observer<T> observer) {
        liveData.observe(lifecycleOwner, observer);
        List<Pair<LiveData<Object>, Observer<Object>>> list = this.LJ;
        Intrinsics.checkNotNull(liveData, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        Intrinsics.checkNotNull(observer, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<kotlin.Any>");
        ((ArrayList) list).add(new Pair(liveData, observer));
    }

    public EditToolbarHelper(LifecycleOwner lifecycleOwner, EditToolbarViewModel editToolbarViewModel, C0UCM c0ucm) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(editToolbarViewModel, "editToolbarViewModel");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = editToolbarViewModel;
        this.LIZJ = c0ucm;
        this.LIZLLL = new CompositeDisposable();
        this.LJ = new ArrayList();
    }
}
