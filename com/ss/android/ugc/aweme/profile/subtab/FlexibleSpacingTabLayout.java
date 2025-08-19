package com.ss.android.ugc.aweme.profile.subtab;

import X.C0XNL;
import X.C19412510qO;
import X.C1IQ9;
import X.C2387021IPp;
import X.HandlerC19415210qp;
import X.InterfaceC19415310qq;
import android.content.Context;
import android.graphics.Rect;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.widget.nestscroll.NestedScrollOperationPanel;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollOptExp;
import com.ss.android.ugc.aweme.profile.subtab.FlexibleSpacingTabLayout;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FlexibleSpacingTabLayout extends TabLayout {
    public InterfaceC19415310qq a;
    public boolean b;
    public final Map<Integer, TabVisibility> c;
    public int d;
    public final C19412510qO e;
    public final HandlerC19415210qp f;
    public C2387021IPp g;
    public boolean h;

    public final InterfaceC19415310qq getMScrollChangeListener() {
        return this.a;
    }

    public final boolean getNeedResetTabVisibility() {
        return this.b;
    }

    @Override // com.google.android.material.tabs.TabLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g = null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TabVisibility {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TabVisibility[] $VALUES;
        public static final TabVisibility INITIAL;
        public static final TabVisibility INVISIBLE;
        public static final TabVisibility VISIBLE_FULLY;
        public static final TabVisibility VISIBLE_PARTLY;

        public static EnumEntries<TabVisibility> getEntries() {
            return $ENTRIES;
        }

        public static TabVisibility[] values() {
            return (TabVisibility[]) $VALUES.clone();
        }

        static {
            TabVisibility tabVisibility = new TabVisibility("INITIAL", 0);
            INITIAL = tabVisibility;
            TabVisibility tabVisibility2 = new TabVisibility("INVISIBLE", 1);
            INVISIBLE = tabVisibility2;
            TabVisibility tabVisibility3 = new TabVisibility("VISIBLE_PARTLY", 2);
            VISIBLE_PARTLY = tabVisibility3;
            TabVisibility tabVisibility4 = new TabVisibility("VISIBLE_FULLY", 3);
            VISIBLE_FULLY = tabVisibility4;
            TabVisibility[] tabVisibilityArr = {tabVisibility, tabVisibility2, tabVisibility3, tabVisibility4};
            $VALUES = tabVisibilityArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tabVisibilityArr);
        }

        public static TabVisibility valueOf(String str) {
            return (TabVisibility) Enum.valueOf(TabVisibility.class, str);
        }

        public TabVisibility(String str, int i) {
        }
    }

    @Override // com.google.android.material.tabs.TabLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (ProfileNestedScrollOptExp.LIZ() && this.g == null) {
            ViewGroup viewGroup = this;
            while (!Intrinsics.areEqual(viewGroup, getRootView())) {
                if (viewGroup instanceof C2387021IPp) {
                    this.g = (C2387021IPp) viewGroup;
                    return;
                }
                ViewParent parent = viewGroup.getParent();
                if (!(parent instanceof ViewGroup) || (viewGroup = (ViewGroup) parent) == null) {
                    return;
                }
            }
        }
    }

    public final void LIZ() {
        boolean z;
        View customView;
        TabVisibility tabVisibility;
        if (this.b) {
            this.b = false;
            ((LinkedHashMap) this.c).clear();
            z = true;
        } else {
            z = false;
        }
        int tabCount = getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.Tab tabAt = getTabAt(i);
            if (tabAt != null && (customView = tabAt.getCustomView()) != null) {
                Rect rect = new Rect();
                if (customView.getLocalVisibleRect(rect)) {
                    if (rect.left == 0 && rect.right == customView.getWidth()) {
                        tabVisibility = TabVisibility.VISIBLE_FULLY;
                    } else {
                        tabVisibility = TabVisibility.VISIBLE_PARTLY;
                    }
                } else {
                    tabVisibility = TabVisibility.INVISIBLE;
                }
                TabVisibility tabVisibility2 = (TabVisibility) ((LinkedHashMap) this.c).get(Integer.valueOf(i));
                if (tabVisibility2 == null) {
                    tabVisibility2 = TabVisibility.INITIAL;
                }
                if (tabVisibility != tabVisibility2) {
                    InterfaceC19415310qq interfaceC19415310qq = this.a;
                    if (interfaceC19415310qq != null) {
                        interfaceC19415310qq.LIZLLL(i, tabVisibility2, tabVisibility, z);
                    }
                    this.c.put(Integer.valueOf(i), tabVisibility);
                }
            }
        }
    }

    public final void setMScrollChangeListener(InterfaceC19415310qq interfaceC19415310qq) {
        this.a = interfaceC19415310qq;
    }

    public final void setNeedResetTabVisibility(boolean z) {
        this.b = z;
    }

    @Override // com.google.android.material.tabs.TabLayout, android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.sub2.fle5", "com_ss_android_ugc_aweme_profile_subtab_FlexibleSpacingTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        C1IQ9 userStrategy;
        C2387021IPp c2387021IPp;
        C1IQ9 userStrategy2;
        C2387021IPp c2387021IPp2;
        C1IQ9 userStrategy3;
        C2387021IPp c2387021IPp3;
        NestedScrollOperationPanel nestedScrollPanel;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 2) {
            if (!this.h && (c2387021IPp2 = this.g) != null && (userStrategy3 = c2387021IPp2.getUserStrategy()) != null && userStrategy3.LIZ && (c2387021IPp3 = this.g) != null && (nestedScrollPanel = c2387021IPp3.getNestedScrollPanel()) != null && nestedScrollPanel.LIZ() && this.d != 2) {
                this.h = true;
            }
            if (this.d == 2 && (c2387021IPp = this.g) != null && (userStrategy2 = c2387021IPp.getUserStrategy()) != null) {
                userStrategy2.LIZ = false;
            }
        } else if (action == 1 || action == 3) {
            C2387021IPp c2387021IPp4 = this.g;
            if (c2387021IPp4 != null && (userStrategy = c2387021IPp4.getUserStrategy()) != null) {
                userStrategy.LIZ = true;
            }
            this.h = false;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexibleSpacingTabLayout(Context context, AttributeSet attributeSet) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new LinkedHashMap();
        this.d = -1;
        this.e = new C19412510qO(this);
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.10qp
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 0) {
                        FlexibleSpacingTabLayout flexibleSpacingTabLayout = this.r;
                        flexibleSpacingTabLayout.d = 3;
                        InterfaceC19415310qq mScrollChangeListener = flexibleSpacingTabLayout.getMScrollChangeListener();
                        if (mScrollChangeListener != null) {
                            mScrollChangeListener.LIZ();
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "FlexibleSpacingTabLayout_<init>_cardScrollStateHandler");
        this.f = (HandlerC19415210qp) transmitHandler;
        try {
            Field declaredField = TabLayout.class.getDeclaredField("scrollableTabMinWidth");
            declaredField.setAccessible(true);
            declaredField.set(this, 24);
            setTabRippleColor(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.sub2.fle5", "inminwid1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (!this.h) {
            super.onOverScrolled(i, i2, z, z2);
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        int i5;
        List<View> children;
        View view;
        List<View> children2;
        int screenWidth;
        int paddingStart;
        int paddingEnd;
        List<View> children3;
        View view2;
        List<View> children4;
        super.onScrollChanged(i, i2, i3, i4);
        LIZ();
        InterfaceC19415310qq interfaceC19415310qq = this.a;
        if (interfaceC19415310qq != null) {
            interfaceC19415310qq.LIZJ();
            C19412510qO c19412510qO = this.e;
            HorizontalScrollView horizontalScrollView = c19412510qO.LIZ;
            int i6 = -1;
            if (horizontalScrollView != null && (children3 = ViewKt.getChildren(horizontalScrollView)) != null && (view2 = children3.get(0)) != null && (children4 = ViewKt.getChildren(view2)) != null) {
                int size = children4.size();
                i5 = 0;
                while (i5 < size) {
                    int right = children4.get(i5).getRight();
                    HorizontalScrollView horizontalScrollView2 = c19412510qO.LIZ;
                    Intrinsics.checkNotNull(horizontalScrollView2);
                    if (right >= horizontalScrollView2.getScrollX()) {
                        break;
                    } else {
                        i5++;
                    }
                }
                i5 = -1;
            } else {
                i5 = -1;
            }
            C19412510qO c19412510qO2 = this.e;
            HorizontalScrollView horizontalScrollView3 = c19412510qO2.LIZ;
            if (horizontalScrollView3 != null && (children = ViewKt.getChildren(horizontalScrollView3)) != null && (view = children.get(0)) != null && (children2 = ViewKt.getChildren(view)) != null) {
                HorizontalScrollView horizontalScrollView4 = c19412510qO2.LIZ;
                if (horizontalScrollView4 != null) {
                    screenWidth = horizontalScrollView4.getMeasuredWidth();
                } else {
                    screenWidth = ScreenUtils.getScreenWidth(null);
                }
                HorizontalScrollView horizontalScrollView5 = c19412510qO2.LIZ;
                if (horizontalScrollView5 != null) {
                    paddingStart = horizontalScrollView5.getPaddingStart();
                } else {
                    paddingStart = 0;
                }
                int i7 = screenWidth - paddingStart;
                HorizontalScrollView horizontalScrollView6 = c19412510qO2.LIZ;
                if (horizontalScrollView6 != null) {
                    paddingEnd = horizontalScrollView6.getPaddingEnd();
                } else {
                    paddingEnd = 0;
                }
                int i8 = i7 - paddingEnd;
                int size2 = children2.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    int left = children2.get(i9).getLeft();
                    HorizontalScrollView horizontalScrollView7 = c19412510qO2.LIZ;
                    Intrinsics.checkNotNull(horizontalScrollView7);
                    if (left >= horizontalScrollView7.getScrollX()) {
                        int left2 = children2.get(i9).getLeft();
                        HorizontalScrollView horizontalScrollView8 = c19412510qO2.LIZ;
                        Intrinsics.checkNotNull(horizontalScrollView8);
                        if (left2 < horizontalScrollView8.getScrollX() + i8) {
                            i6 = i9;
                        }
                    }
                }
            }
            interfaceC19415310qq.LIZIZ(i5, i6);
            if (this.d != 2) {
                interfaceC19415310qq.LIZ();
                this.d = 1;
                interfaceC19415310qq.LIZ();
                this.d = 2;
            }
            QmiHandler.removeCallbacksAndMessages2(this.f, null);
            sendEmptyMessageDelayed(0, 200L);
        }
    }
}
