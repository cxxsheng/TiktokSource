package com.bytedance.android.shopping.anchorv4.voavhs.detailhead;

import X.C0CU3;
import X.C0CU4;
import X.C0CU5;
import X.C0CU6;
import X.C0XNL;
import X.C357840Dtj;
import X.InterfaceC318050CSa;
import X.InterfaceC318490CTs;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.utils.LargeFontModeUtil;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ExpandableLinearLayoutV4 extends LinearLayout implements View.OnClickListener {
    public static final int j;
    public final int a;
    public boolean b;
    public View c;
    public TextView d;
    public ImageView e;
    public C0CU3 f;
    public InterfaceC318490CTs g;
    public InterfaceC318050CSa h;
    public boolean i;

    public final int getMaxItemCount() {
        return this.a;
    }

    public final InterfaceC318050CSa getOnBottomViewAttachListener() {
        return this.h;
    }

    public final InterfaceC318490CTs getStateChangeListener() {
        return this.g;
    }

    static {
        new Object() { // from class: X.0CR0
        };
        j = 5;
    }

    public final void LIZIZ() {
        List<View> children = ViewKt.getChildren(this);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) it.next(), R.id.tv_title);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((View) it2.next()).getMeasuredWidth()));
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable) arrayList2);
        if (num != null) {
            int iIntValue = num.intValue();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                View view = (View) it3.next();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
        int childCount = getChildCount() - 1;
        for (int i = this.a; i < childCount; i++) {
            getChildAt(i).setVisibility(8);
        }
    }

    public final void setOnBottomViewAttachListener(InterfaceC318050CSa interfaceC318050CSa) {
        this.h = interfaceC318050CSa;
    }

    public final void setStateChangeListener(InterfaceC318490CTs interfaceC318490CTs) {
        this.g = interfaceC318490CTs;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 0) {
            super.setOrientation(i);
            return;
        }
        throw new IllegalStateException("ExpandableLinearLayout only supports vertical orientation ");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(view, this);
        } else {
            OperateMonitor.onClick(view, ExpandableLinearLayoutV4.class.getName());
            LIZJ(view, this);
        }
    }

    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.b) {
            addView(view);
        } else {
            addView(view, getChildCount() - 1);
        }
        int childCount = getChildCount();
        int i = this.a;
        if (childCount > i && childCount - i == 1 && childCount > i && !this.b) {
            addView(LIZLLL(this.i));
            this.b = true;
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.det20.ExpandableLinearLayoutV4", "com_bytedance_android_shopping_anchorv4_voavhs_detailhead_ExpandableLinearLayoutV4_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final View LIZLLL(boolean z) {
        TextView textView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.c;
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0ca2, this, false);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ImageView imageView = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3f__res_0x7f0abf52);
        } else {
            textView = null;
        }
        this.d = textView;
        View view2 = this.c;
        if (view2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.mkr);
        }
        this.e = imageView;
        View view3 = this.c;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, this);
        }
        final View view4 = this.c;
        if (view4 != null) {
            if (ViewCompat.isAttachedToWindow(view4)) {
                InterfaceC318050CSa onBottomViewAttachListener = getOnBottomViewAttachListener();
                if (onBottomViewAttachListener != null) {
                    onBottomViewAttachListener.LIZ();
                }
            } else {
                view4.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Ce9
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view5) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view5) {
                        view4.removeOnAttachStateChangeListener(this);
                        InterfaceC318050CSa onBottomViewAttachListener2 = this.getOnBottomViewAttachListener();
                        if (onBottomViewAttachListener2 != null) {
                            onBottomViewAttachListener2.LIZ();
                        }
                    }
                });
            }
        }
        if (z) {
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setTextSize(14.0f);
            }
            View view5 = this.c;
            if (view5 != null) {
                ViewGroup.LayoutParams layoutParams = view5.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = C357840Dtj.LIZIZ(5);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, marginLayoutParams);
                }
            }
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f081a47);
            }
        }
        if (LargeFontModeUtil.LIZ() > 1.0f) {
            TextView textView3 = this.d;
            if (((Number) LargeFontModeUtil.LIZ.getValue()).floatValue() > 1.0d && textView3 != null) {
                textView3.getTextSize();
                textView3.setTextSize(1, (float) (14.0f * 1.15d));
            }
        }
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableLinearLayoutV4(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new C0CU6(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408dc});
        this.a = typedArrayObtainStyledAttributes.getInt(0, j);
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
    }

    public static void LIZJ(View view, ExpandableLinearLayoutV4 expandableLinearLayoutV4) {
        String simpleName;
        C0CU3 c0cu5 = expandableLinearLayoutV4.f;
        if (c0cu5 instanceof C0CU5) {
            int childCount = expandableLinearLayoutV4.getChildCount() - 1;
            for (int i = expandableLinearLayoutV4.a; i < childCount; i++) {
                expandableLinearLayoutV4.getChildAt(i).setVisibility(8);
            }
            c0cu5 = new C0CU4(0);
        } else if (c0cu5 instanceof C0CU4) {
            int childCount2 = expandableLinearLayoutV4.getChildCount();
            for (int i2 = expandableLinearLayoutV4.a; i2 < childCount2; i2++) {
                expandableLinearLayoutV4.getChildAt(i2).setVisibility(0);
            }
            c0cu5 = new C0CU5(0);
        } else if (!(c0cu5 instanceof C0CU6)) {
            throw new NoWhenBranchMatchedException();
        }
        expandableLinearLayoutV4.f = c0cu5;
        if (!(c0cu5 instanceof C0CU6)) {
            TextView textView = expandableLinearLayoutV4.d;
            if (textView != null) {
                textView.setText(c0cu5.LIZ);
            }
            ImageView imageView = expandableLinearLayoutV4.e;
            if (imageView != null) {
                imageView.setImageResource(c0cu5.LIZIZ);
            }
        }
        InterfaceC318490CTs interfaceC318490CTs = expandableLinearLayoutV4.g;
        if (interfaceC318490CTs != null) {
            interfaceC318490CTs.LIZ(expandableLinearLayoutV4.f);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(expandableLinearLayoutV4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.det20.ExpandableLinearLayoutV4", "com_bytedance_android_shopping_anchorv4_voavhs_detailhead_ExpandableLinearLayoutV4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (getChildCount() > this.a && !this.b) {
            addView(LIZLLL(this.i));
            this.b = true;
        }
    }
}
