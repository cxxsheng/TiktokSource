package com.bytedance.ies.uikit.tabhost;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {
    public boolean mAttached;
    public int mContainerId;
    public Context mContext;
    public FragmentManager mFragmentManager;
    public boolean mHideWhenTabChanged;
    public TabInfo mLastTab;
    public boolean mOnTabChangeCalled;
    public TabHost.OnTabChangeListener mOnTabChangeListener;
    public FrameLayout mRealTabContent;
    public OnTabSwitchInterceptListener mTabSwitchInterceptListener;
    public OnTabSwitchListener mTabSwitchListener;
    public final ArrayList<TabInfo> mTabs;
    public boolean mToAll;

    public interface OnTabSwitchInterceptListener {
        boolean dispatchTabChangedBefore();

        boolean interceptLoading(String str, Fragment fragment, Fragment fragment2);
    }

    /* loaded from: classes22.dex */
    public interface OnTabSwitchListener {
        void onTabSwitched(String str, Fragment fragment, Fragment fragment2);
    }

    public static void android_widget_FrameLayout_fork_by_sceneContext_setId(FrameLayout frameLayout, int i) {
        frameLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.ies.uikit.tabhost.FragmentTabHost.onFinishInflate()");
    }

    public static void android_widget_TabWidget_fork_by_sceneContext_setId(TabWidget tabWidget, int i) {
        tabWidget.setId(i);
        SceneContextHookUtil.setViewInvokePoint(tabWidget, "com.bytedance.ies.uikit.tabhost.FragmentTabHost.onFinishInflate()");
    }

    public static void com_bytedance_ies_uikit_tabhost_FragmentTabHost_fork_by_sceneContext_setId(FragmentTabHost fragmentTabHost, int i) {
        fragmentTabHost.setId(i);
        SceneContextHookUtil.setViewInvokePoint(fragmentTabHost, "com.bytedance.ies.uikit.tabhost.FragmentTabHost.setup()");
    }

    public View com_bytedance_ies_uikit_tabhost_FragmentTabHost__getChildAt$___twin___(int i) {
        return super.getChildAt(i);
    }

    public boolean com_bytedance_ies_uikit_tabhost_FragmentTabHost__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public View getChildAt(int i) {
        return com_bytedance_ies_uikit_tabhost_FragmentTabHost_com_ss_android_ugc_aweme_lancet_FixFragmentTabHostLancet_getChildAt(this, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        com_bytedance_ies_uikit_tabhost_FragmentTabHost_com_ss_android_ugc_aweme_lancet_FixFragmentTabHostLancet_onAttachedToWindow(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_tabhost_FragmentTabHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean getDispatchWindowFocusChangedToAllTab() {
        return this.mToAll;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mAttached = false;
    }

    @Override // android.widget.TabHost
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    public Fragment getCurrentFragment() {
        TabInfo tabInfo = this.mLastTab;
        if (tabInfo != null) {
            return tabInfo.fragment;
        }
        return null;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.curTab = getCurrentTabTag();
        return savedState;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.bytedance.ies.uikit.tabhost.FragmentTabHost.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        };
        public String curTab;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FragmentTabHost.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" curTab=");
            sb.append(this.curTab);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.curTab = parcel.readString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.curTab);
        }
    }

    private void ensureContent() {
        if (this.mRealTabContent == null) {
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, this.mContainerId);
            this.mRealTabContent = frameLayout;
            if (frameLayout == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No tab content FrameLayout found for id ");
                sb.append(this.mContainerId);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
    }

    public void com_bytedance_ies_uikit_tabhost_FragmentTabHost__onAttachedToWindow$___twin___() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        FragmentTransaction fragmentTransactionBeginTransaction = null;
        for (int i = 0; i < this.mTabs.size(); i++) {
            TabInfo tabInfo = this.mTabs.get(i);
            Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(tabInfo.tag);
            tabInfo.fragment = fragmentFindFragmentByTag;
            if (fragmentFindFragmentByTag != null && !fragmentFindFragmentByTag.isDetached()) {
                if (tabInfo.tag.equals(currentTabTag)) {
                    this.mLastTab = tabInfo;
                } else {
                    if (fragmentTransactionBeginTransaction == null) {
                        fragmentTransactionBeginTransaction = this.mFragmentManager.beginTransaction();
                    }
                    fragmentTransactionBeginTransaction.detach(tabInfo.fragment);
                }
            }
        }
        this.mAttached = true;
        FragmentTransaction fragmentTransactionDoTabChanged = doTabChanged(currentTabTag, fragmentTransactionBeginTransaction);
        if (fragmentTransactionDoTabChanged != null) {
            fragmentTransactionDoTabChanged.commitAllowingStateLoss();
            this.mFragmentManager.executePendingTransactions();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        Context context = getContext();
        if (context != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tabs) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            android_widget_TabWidget_fork_by_sceneContext_setId(tabWidget, R.id.tabs);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            android_widget_FrameLayout_fork_by_sceneContext_setId(frameLayout, R.id.tabcontent);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.mRealTabContent = frameLayout2;
            android_widget_FrameLayout_fork_by_sceneContext_setId(frameLayout2, this.mContainerId);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    public static final class TabInfo {
        public Bundle args;
        public final Class<?> clss;
        public Fragment fragment;
        public final String tag;

        public void updateArgs(Bundle bundle) {
            this.args = bundle;
        }

        public TabInfo(String str, Class<?> cls, Bundle bundle) {
            this.tag = str;
            this.clss = cls;
            this.args = bundle;
        }
    }

    public void setDispatchWindowFocusChangedToAllTab(boolean z) {
        this.mToAll = z;
    }

    @Override // android.widget.TabHost
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.mOnTabChangeListener = onTabChangeListener;
    }

    public void setOnTabSwitchListener(OnTabSwitchListener onTabSwitchListener) {
        this.mTabSwitchListener = onTabSwitchListener;
    }

    public void setSuperOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        super.setOnTabChangedListener(onTabChangeListener);
    }

    public void setTabSwitchInterceptListener(OnTabSwitchInterceptListener onTabSwitchInterceptListener) {
        this.mTabSwitchInterceptListener = onTabSwitchInterceptListener;
    }

    public static class DummyTabFactory implements TabHost.TabContentFactory {
        public final Context mContext;

        public DummyTabFactory(Context context) {
            this.mContext = context;
        }

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String str) {
            View view = new View(this.mContext);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    public void setHideWhenTabChanged(boolean z) {
        if (!this.mOnTabChangeCalled) {
            this.mHideWhenTabChanged = z;
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.curTab);
    }

    public FragmentTabHost(Context context) {
        super(context, null);
        this.mTabs = new ArrayList<>();
        this.mHideWhenTabChanged = false;
        this.mOnTabChangeCalled = false;
        initFragmentTabHost(context, null);
    }

    public static void com_bytedance_ies_uikit_tabhost_FragmentTabHost_com_ss_android_ugc_aweme_lancet_FixFragmentTabHostLancet_onAttachedToWindow(FragmentTabHost fragmentTabHost) {
        try {
            fragmentTabHost.com_bytedance_ies_uikit_tabhost_FragmentTabHost__onAttachedToWindow$___twin___();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uik.tabhost.FragmentTabHost", "com_bytedance_ies_uikit_tabhost_FragmentTabHost_com_ss_android_ugc_aweme_lancet_FixFragmentTabHostLancet_onAttachedToWindow", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // android.widget.TabHost, android.view.ViewGroup, android.view.View
    public void dispatchWindowFocusChanged(boolean z) {
        if (this.mToAll) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).dispatchWindowFocusChanged(z);
            }
            return;
        }
        super.dispatchWindowFocusChanged(z);
    }

    public void removeFragment(Class<?> cls) {
        ArrayList<TabInfo> arrayList = this.mTabs;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<TabInfo> it = this.mTabs.iterator();
            while (it.hasNext()) {
                TabInfo next = it.next();
                if (next != null && next.clss == cls) {
                    if (next.fragment != null) {
                        FragmentTransaction fragmentTransactionBeginTransaction = this.mFragmentManager.beginTransaction();
                        fragmentTransactionBeginTransaction.remove(next.fragment);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        this.mFragmentManager.executePendingTransactions();
                        next.fragment = null;
                        return;
                    }
                    return;
                }
            }
        }
    }

    public void removeTabInfo(Class<?> cls) {
        ArrayList<TabInfo> arrayList = this.mTabs;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<TabInfo> it = this.mTabs.iterator();
            while (it.hasNext()) {
                TabInfo next = it.next();
                if (next != null && next.clss == cls) {
                    if (next.fragment != null) {
                        FragmentTransaction fragmentTransactionBeginTransaction = this.mFragmentManager.beginTransaction();
                        fragmentTransactionBeginTransaction.remove(next.fragment);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        this.mFragmentManager.executePendingTransactions();
                        next.fragment = null;
                    }
                    it.remove();
                    return;
                }
            }
        }
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(final String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        final Fragment fragment;
        Fragment fragment2 = null;
        if (this.mAttached) {
            TabInfo tabInfo = this.mLastTab;
            if (tabInfo != null) {
                fragment = tabInfo.fragment;
            } else {
                fragment = null;
            }
            final FragmentTransaction fragmentTransactionDoTabChanged = doTabChanged(str, null);
            if (fragmentTransactionDoTabChanged != null) {
                if (this.mTabSwitchInterceptListener != null && !this.mLastTab.fragment.isAdded() && this.mTabSwitchInterceptListener.interceptLoading(str, fragment, this.mLastTab.fragment)) {
                    Handler handler = getHandler();
                    if (handler != null) {
                        if (this.mTabSwitchInterceptListener.dispatchTabChangedBefore()) {
                            dispatchTabSwitched(str, fragment);
                        }
                        handler.post(new Runnable() { // from class: com.bytedance.ies.uikit.tabhost.FragmentTabHost.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                if (FragmentTabHost.this.mFragmentManager.isDestroyed()) {
                                    return;
                                }
                                fragmentTransactionDoTabChanged.commitAllowingStateLoss();
                                FragmentTabHost.this.mFragmentManager.executePendingTransactions();
                                if (!FragmentTabHost.this.mTabSwitchInterceptListener.dispatchTabChangedBefore()) {
                                    FragmentTabHost.this.dispatchTabSwitched(str, fragment);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                fragmentTransactionDoTabChanged.commitAllowingStateLoss();
                this.mFragmentManager.executePendingTransactions();
            }
            fragment2 = fragment;
        }
        dispatchTabSwitched(str, fragment2);
    }

    public void setup(Context context, FragmentManager fragmentManager) {
        super.setup();
        this.mContext = context;
        this.mFragmentManager = fragmentManager;
        ensureContent();
    }

    public static View com_bytedance_ies_uikit_tabhost_FragmentTabHost_com_ss_android_ugc_aweme_lancet_FixFragmentTabHostLancet_getChildAt(FragmentTabHost fragmentTabHost, int i) {
        View viewCom_bytedance_ies_uikit_tabhost_FragmentTabHost__getChildAt$___twin___ = fragmentTabHost.com_bytedance_ies_uikit_tabhost_FragmentTabHost__getChildAt$___twin___(i);
        if (viewCom_bytedance_ies_uikit_tabhost_FragmentTabHost__getChildAt$___twin___ == null) {
            FrameLayout frameLayout = new FrameLayout(fragmentTabHost.getContext());
            frameLayout.setVisibility(8);
            return frameLayout;
        }
        return viewCom_bytedance_ies_uikit_tabhost_FragmentTabHost__getChildAt$___twin___;
    }

    private void initFragmentTabHost(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.inflatedId}, 0, 0);
        this.mContainerId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    public void dispatchTabSwitched(String str, Fragment fragment) {
        Fragment fragment2;
        TabHost.OnTabChangeListener onTabChangeListener = this.mOnTabChangeListener;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
        OnTabSwitchListener onTabSwitchListener = this.mTabSwitchListener;
        if (onTabSwitchListener != null) {
            TabInfo tabInfo = this.mLastTab;
            if (tabInfo != null) {
                fragment2 = tabInfo.fragment;
            } else {
                fragment2 = null;
            }
            if (fragment2 != fragment) {
                onTabSwitchListener.onTabSwitched(str, fragment2, fragment);
            }
        }
    }

    public void updateTabFragmentArgs(String str, Bundle bundle) {
        Iterator<TabInfo> it = this.mTabs.iterator();
        while (it.hasNext()) {
            TabInfo next = it.next();
            if (next != null && TextUtils.equals(next.tag, str)) {
                next.updateArgs(bundle);
                return;
            }
        }
    }

    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTabs = new ArrayList<>();
        this.mHideWhenTabChanged = false;
        this.mOnTabChangeCalled = false;
        initFragmentTabHost(context, attributeSet);
    }

    public static boolean com_bytedance_ies_uikit_tabhost_FragmentTabHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FragmentTabHost fragmentTabHost, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(fragmentTabHost.com_bytedance_ies_uikit_tabhost_FragmentTabHost__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, fragmentTabHost);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.tabhost.FragmentTabHost", "com_bytedance_ies_uikit_tabhost_FragmentTabHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private FragmentTransaction doTabChanged(String str, FragmentTransaction fragmentTransaction) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Fragment fragment;
        this.mOnTabChangeCalled = true;
        TabInfo tabInfo = null;
        for (int i = 0; i < this.mTabs.size(); i++) {
            TabInfo tabInfo2 = this.mTabs.get(i);
            if (tabInfo2.tag.equals(str)) {
                tabInfo = tabInfo2;
            }
        }
        if (tabInfo == null) {
            return null;
        }
        if (this.mLastTab != tabInfo) {
            if (fragmentTransaction == null) {
                fragmentTransaction = this.mFragmentManager.beginTransaction();
            }
            TabInfo tabInfo3 = this.mLastTab;
            if (tabInfo3 != null && (fragment = tabInfo3.fragment) != null) {
                if (this.mHideWhenTabChanged) {
                    fragmentTransaction.hide(fragment);
                } else {
                    fragmentTransaction.detach(fragment);
                }
            }
            Fragment fragment2 = tabInfo.fragment;
            if (fragment2 == null) {
                Fragment fragmentInstantiate = Fragment.instantiate(this.mContext, tabInfo.clss.getName(), tabInfo.args);
                tabInfo.fragment = fragmentInstantiate;
                fragmentTransaction.add(this.mContainerId, fragmentInstantiate, tabInfo.tag);
            } else if (this.mHideWhenTabChanged) {
                if (fragment2.isDetached()) {
                    fragmentTransaction.attach(tabInfo.fragment);
                }
                fragmentTransaction.show(tabInfo.fragment);
            } else {
                fragmentTransaction.attach(fragment2);
            }
            this.mLastTab = tabInfo;
        }
        return fragmentTransaction;
    }

    public void setup(Context context, FragmentManager fragmentManager, int i) {
        super.setup();
        this.mContext = context;
        this.mFragmentManager = fragmentManager;
        this.mContainerId = i;
        ensureContent();
        android_widget_FrameLayout_fork_by_sceneContext_setId(this.mRealTabContent, i);
        if (getId() == -1) {
            com_bytedance_ies_uikit_tabhost_FragmentTabHost_fork_by_sceneContext_setId(this, R.id.tabhost);
        }
    }

    public void addTab(TabHost.TabSpec tabSpec, Class<?> cls, Bundle bundle) {
        tabSpec.setContent(new DummyTabFactory(this.mContext));
        String tag = tabSpec.getTag();
        TabInfo tabInfo = new TabInfo(tag, cls, bundle);
        if (this.mAttached) {
            Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(tag);
            tabInfo.fragment = fragmentFindFragmentByTag;
            if (fragmentFindFragmentByTag != null && !fragmentFindFragmentByTag.isDetached()) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.mFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.detach(tabInfo.fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        this.mTabs.add(tabInfo);
        addTab(tabSpec);
    }
}
