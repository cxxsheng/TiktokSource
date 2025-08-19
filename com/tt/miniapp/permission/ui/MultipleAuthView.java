package com.tt.miniapp.permission.ui;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.permission.ui.MultipleAuthView;
import com.tt.miniapp.permission.ui.view.CheckItemView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MultipleAuthView extends BaseNativeAuthView {
    public final LinkedHashSet<PermissionInfoEntity> chosenPermissionSet;
    public BaseAdapter mAdapter;
    public LinearLayout mContainerView;
    public ListView mListView;
    public final List<PermissionInfoEntity> mRequestPermissions;
    public TouchPosition mTouchPosition;

    /* loaded from: classes23.dex */
    public static final class TouchPosition {
        public final int x;
        public final int y;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.x), Integer.valueOf(this.y)};
        }

        public final TouchPosition copy(int i, int i2) {
            return new TouchPosition(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TouchPosition) {
                return CheckNpe.checkEqual(((TouchPosition) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("MultipleAuthView$TouchPosition:%s,%s", getObjects());
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        public TouchPosition(int i, int i2) {
            this.x = i;
            this.y = i2;
        }
    }

    private final ListView initListView() {
        final Activity activity = this.activity;
        ListView listView = new ListView(activity) { // from class: com.tt.miniapp.permission.ui.MultipleAuthView$initListView$listView$1
            public boolean com_tt_miniapp_permission_ui_MultipleAuthView$initListView$listView$1__onTouchEvent$___twin___(MotionEvent motionEvent) {
                return super.onTouchEvent(motionEvent);
            }

            @Override // android.widget.AbsListView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                return com_tt_miniapp_permission_ui_MultipleAuthView$initListView$listView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
            }

            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent ev) {
                Intrinsics.checkNotNullParameter(ev, "ev");
                int actionMasked = ev.getActionMasked();
                if (actionMasked == 0) {
                    this.this$0.mTouchPosition = new MultipleAuthView.TouchPosition((int) ev.getX(), (int) ev.getY());
                    return super.dispatchTouchEvent(ev);
                }
                if (actionMasked != 2) {
                    if (actionMasked == 1) {
                        if (Intrinsics.areEqual(new MultipleAuthView.TouchPosition((int) ev.getX(), (int) ev.getY()), this.this$0.mTouchPosition)) {
                            return super.dispatchTouchEvent(ev);
                        }
                        setPressed(false);
                        invalidate();
                        return true;
                    }
                    return super.dispatchTouchEvent(ev);
                }
                return true;
            }

            @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
            public void onMeasure(int i, int i2) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
            }

            public static boolean com_tt_miniapp_permission_ui_MultipleAuthView$initListView$listView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MultipleAuthView$initListView$listView$1 multipleAuthView$initListView$listView$1, MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(multipleAuthView$initListView$listView$1.com_tt_miniapp_permission_ui_MultipleAuthView$initListView$listView$1__onTouchEvent$___twin___(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, multipleAuthView$initListView$listView$1);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.MultipleAuthView$initListView$listView$1", "com_tt_miniapp_permission_ui_MultipleAuthView$initListView$listView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        BaseAdapter baseAdapter = new BaseAdapter() { // from class: com.tt.miniapp.permission.ui.MultipleAuthView.initListView.1
            @Override // android.widget.Adapter
            public long getItemId(int i) {
                return i;
            }

            @Override // android.widget.Adapter
            public int getCount() {
                return MultipleAuthView.this.mRequestPermissions.size();
            }

            @Override // android.widget.Adapter
            public Object getItem(int i) {
                return MultipleAuthView.this.mRequestPermissions.get(i);
            }

            @Override // android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                return MultipleAuthView.this.getItemView(i, view);
            }
        };
        this.mAdapter = baseAdapter;
        listView.setAdapter((ListAdapter) baseAdapter);
        listView.setDividerHeight((int) UIUtils.dip2Px(this.activity, 12.0f));
        return listView;
    }

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public void onAllowButtonClick() {
        ArrayList arrayList = new ArrayList();
        for (PermissionInfoEntity permissionInfoEntity : this.mRequestPermissions) {
            arrayList.add(new AppAuthResultListener.PermissionEntity(permissionInfoEntity.permissionKey, this.chosenPermissionSet.contains(permissionInfoEntity)));
        }
        AppAuthResultListener mResultListener = getMResultListener();
        if (mResultListener != null) {
            mResultListener.onGranted(arrayList, null);
        }
    }

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public void onCancelButtonClick() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.mRequestPermissions.iterator();
        while (it.hasNext()) {
            arrayList.add(new AppAuthResultListener.PermissionEntity(((PermissionInfoEntity) it.next()).permissionKey, false));
        }
        AppAuthResultListener mResultListener = getMResultListener();
        if (mResultListener != null) {
            mResultListener.onDenied(arrayList, null);
        }
    }

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public View renderContentView(LayoutInflater layoutInflater) {
        boolean z;
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        BaseAdapter baseAdapter = null;
        View view = layoutInflater.inflate(R.layout.__res_0x7f0d056f, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.br9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.bdp_auth_multi_container)");
        this.mContainerView = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mListView = initListView();
        LinearLayout linearLayout = this.mContainerView;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainerView");
            linearLayout = null;
        }
        ListView listView = this.mListView;
        if (listView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListView");
            listView = null;
        }
        linearLayout.addView(listView);
        if (!this.property.permissionInfo.isEmpty()) {
            this.mRequestPermissions.clear();
            List<PermissionInfoEntity> list = this.mRequestPermissions;
            List<PermissionInfoEntity> list2 = this.property.permissionInfo;
            Intrinsics.checkNotNullExpressionValue(list2, "property.permissionInfo");
            list.addAll(list2);
            for (PermissionInfoEntity permissionInfoEntity : this.mRequestPermissions) {
                PermissionInfoEntity.PermissionType permissionType = permissionInfoEntity.permissionType;
                if (permissionType == PermissionInfoEntity.PermissionType.DEFAULT_CHOSEN || permissionType == PermissionInfoEntity.PermissionType.REQUIRED) {
                    this.chosenPermissionSet.add(permissionInfoEntity);
                }
            }
            BaseAdapter baseAdapter2 = this.mAdapter;
            if (baseAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                baseAdapter = baseAdapter2;
            }
            baseAdapter.notifyDataSetChanged();
            TextView mAllowButton = getMAllowButton();
            if (this.chosenPermissionSet.size() != 0) {
                z = true;
            } else {
                z = false;
            }
            mAllowButton.setEnabled(z);
            Intrinsics.checkNotNullExpressionValue(view, "view");
            return view;
        }
        throw new RuntimeException("permission info is null");
    }

    public final View getItemView(int i, View view) {
        String strRelease;
        final boolean z;
        final PermissionInfoEntity permissionInfoEntity = this.mRequestPermissions.get(i);
        ListView listView = this.mListView;
        if (listView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListView");
            listView = null;
        }
        Context context = listView.getContext();
        CheckItemView checkItemView = (CheckItemView) view;
        if (checkItemView == null) {
            checkItemView = new CheckItemView(context);
        }
        if (TextUtils.isEmpty(permissionInfoEntity.permissionSuffix)) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 65288);
            sb.append(permissionInfoEntity.permissionSuffix);
            sb.append((char) 65289);
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(permissionInfoEntity.permissionName);
        sb2.append(strRelease);
        checkItemView.setItemName(StringBuilderCache.release(sb2));
        if (permissionInfoEntity.permissionType == PermissionInfoEntity.PermissionType.REQUIRED) {
            z = true;
        } else {
            z = false;
        }
        checkItemView.setOnCheckedChangeListener(new CheckItemView.OnCheckedChangedListener() { // from class: com.tt.miniapp.permission.ui.MultipleAuthView.getItemView.1
            @Override // com.tt.miniapp.permission.ui.view.CheckItemView.OnCheckedChangedListener
            public final void onCheckedChanged(CheckItemView checkItemView2, boolean z2) {
                if (!z) {
                    if (z2) {
                        this.chosenPermissionSet.add(permissionInfoEntity);
                    } else {
                        this.chosenPermissionSet.remove(permissionInfoEntity);
                    }
                }
                this.getMAllowButton().setEnabled(!this.chosenPermissionSet.isEmpty());
            }
        });
        if (z) {
            checkItemView.setCheckboxRequired(true);
            return checkItemView;
        }
        checkItemView.setChecked(this.chosenPermissionSet.contains(permissionInfoEntity));
        return checkItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipleAuthView(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        super(appContext, activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        this.mRequestPermissions = new ArrayList();
        this.chosenPermissionSet = new LinkedHashSet<>();
    }
}
