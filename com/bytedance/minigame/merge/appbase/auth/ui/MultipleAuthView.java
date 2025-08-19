package com.bytedance.minigame.merge.appbase.auth.ui;

import X.C0XNL;
import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewStyle;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MultipleAuthView extends BasePermissionView {
    public final LinkedHashSet<PermissionInfoEntity> chosenPermissionSet;
    public final LinkedHashSet<PermissionInfoEntity> expandPermissionSet;
    public BaseAdapter mAdapter;
    public ListView mListView;
    public final List<PermissionInfoEntity> mRequestPermissions;
    public int permissionInfoContainerFlWidth;

    public final int getPermissionInfoContainerFlWidth() {
        return this.permissionInfoContainerFlWidth;
    }

    private final ListView initListView() {
        ListView listView = new ListView(this.activity);
        this.mListView = listView;
        listView.setHorizontalScrollBarEnabled(false);
        ListView listView2 = this.mListView;
        if (listView2 != null) {
            listView2.setVerticalScrollBarEnabled(false);
        }
        ListView listView3 = this.mListView;
        if (listView3 != null) {
            listView3.setDividerHeight(0);
        }
        View view = new View(this.activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new AbsListView.LayoutParams(-1, (int) UIUtils.dip2Px(this.activity, 0.5f)));
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.activity.getResources(), R.color.__res_0x7f0613c9));
        ListView listView4 = this.mListView;
        if (listView4 != null) {
            listView4.addFooterView(view);
        }
        this.mAdapter = new BaseAdapter() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.MultipleAuthView.initListView.1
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
            public View getView(int i, View view2, ViewGroup viewGroup) {
                return MultipleAuthView.this.getItemView(i, view2, viewGroup);
            }
        };
        ListView listView5 = this.mListView;
        Intrinsics.checkNotNull(listView5);
        listView5.setAdapter((ListAdapter) this.mAdapter);
        ListView listView6 = this.mListView;
        Intrinsics.checkNotNull(listView6);
        return listView6;
    }

    public final void setPermissionInfoContainerFlWidth(int i) {
        this.permissionInfoContainerFlWidth = i;
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.ui.BaseView
    public void updateMultiItemWidth(int i) {
        if (this.permissionInfoContainerFlWidth == i) {
            return;
        }
        this.permissionInfoContainerFlWidth = i;
        BaseAdapter baseAdapter = this.mAdapter;
        if (baseAdapter != null) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView
    public View renderSub(LayoutInflater layoutInflater) {
        boolean z;
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        if (this.property.permissionInfo != null) {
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
            TextView mAllowButton = getMAllowButton();
            if (this.chosenPermissionSet.size() != 0) {
                z = true;
            } else {
                z = false;
            }
            mAllowButton.setEnabled(z);
            ListView listViewInitListView = initListView();
            BaseAdapter baseAdapter = this.mAdapter;
            if (baseAdapter != null) {
                baseAdapter.notifyDataSetChanged();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMAllowButton(), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.MultipleAuthView.renderSub.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$2__onClick$___twin___(View view) {
                    ArrayList arrayList = new ArrayList();
                    MultipleAuthView multipleAuthView = MultipleAuthView.this;
                    for (PermissionInfoEntity permissionInfoEntity2 : multipleAuthView.mRequestPermissions) {
                        arrayList.add(new AppAuthResultListener.PermissionEntity(permissionInfoEntity2.permissionKey, multipleAuthView.chosenPermissionSet.contains(permissionInfoEntity2)));
                    }
                    AppAuthResultListener mResultListener = MultipleAuthView.this.getMResultListener();
                    if (mResultListener != null) {
                        mResultListener.onGranted(arrayList, null);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2429362 viewOnClickListenerC2429362, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429362, view);
                    } else {
                        OperateMonitor.onClick(view, viewOnClickListenerC2429362.getClass().getName());
                        com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429362, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2429362 viewOnClickListenerC2429362, View view) {
                    String simpleName;
                    viewOnClickListenerC2429362.com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$2__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2429362.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.MultipleAuthView$renderSub$2", "com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCancelButton(), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.MultipleAuthView.renderSub.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$3__onClick$___twin___(View view) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = MultipleAuthView.this.mRequestPermissions.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new AppAuthResultListener.PermissionEntity(((PermissionInfoEntity) it.next()).permissionKey, false));
                    }
                    AppAuthResultListener mResultListener = MultipleAuthView.this.getMResultListener();
                    if (mResultListener != null) {
                        mResultListener.onDenied(arrayList, null);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2429373 viewOnClickListenerC2429373, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429373, view);
                    } else {
                        OperateMonitor.onClick(view, viewOnClickListenerC2429373.getClass().getName());
                        com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429373, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2429373 viewOnClickListenerC2429373, View view) {
                    String simpleName;
                    viewOnClickListenerC2429373.com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$3__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2429373.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.MultipleAuthView$renderSub$3", "com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$renderSub$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return listViewInitListView;
        }
        throw new RuntimeException("permission info is null");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipleAuthView(Activity activity, AuthViewProperty property) {
        super(activity, property);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        this.mRequestPermissions = new ArrayList();
        this.chosenPermissionSet = new LinkedHashSet<>();
        this.expandPermissionSet = new LinkedHashSet<>();
    }

    public final View getItemView(int i, View view, ViewGroup viewGroup) {
        float measuredWidth;
        float measuredWidth2;
        String strRelease;
        boolean z;
        View resultView = view;
        final PermissionInfoEntity permissionInfoEntity = this.mRequestPermissions.get(i);
        if (resultView == null) {
            resultView = LayoutInflater.from(this.activity).inflate(R.layout.__res_0x7f0d254f, (ViewGroup) null);
        }
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(resultView, R.id.ra_);
        final ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(resultView, R.id.rbo);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(resultView, R.id.rbp);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(resultView, R.id.ra__res_0x7f0a72d1);
        final CheckBox checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(resultView, R.id.ra9);
        final TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(resultView, R.id.rb3);
        float fDip2Px = UIUtils.dip2Px(this.activity, 1.0f);
        AuthViewStyle.Color color = getMStyle().color;
        Intrinsics.checkNotNullExpressionValue(color, "mStyle.color");
        if (permissionInfoEntity.permissionType == PermissionInfoEntity.PermissionType.REQUIRED) {
            imageView.setVisibility(0);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(color.requiredCheckBoxColor);
            gradientDrawable.setStroke((int) fDip2Px, color.transparentColor);
            checkBox.setBackground(gradientDrawable);
            textView.setTextColor(color.getBlackColor(4));
        } else {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(color.positiveColor);
            int i2 = (int) fDip2Px;
            gradientDrawable2.setStroke(i2, color.transparentColor);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(1);
            gradientDrawable3.setColor(color.negativeCheckBoxColor);
            gradientDrawable3.setStroke(i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E8E8E8"));
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable2);
            stateListDrawable.addState(new int[]{-16842912}, gradientDrawable3);
            checkBox.setBackground(stateListDrawable);
            textView.setTextColor(color.getBlackColor(1));
        }
        String str = permissionInfoEntity.permissionName;
        String str2 = permissionInfoEntity.permissionSuffix;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        float fDip2Px2 = UIUtils.dip2Px(this.activity, 23.0f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth() == 0) {
            measuredWidth = UIUtils.dip2Px(this.activity, 24.0f);
        } else {
            measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth();
        }
        if (imageView2.getMeasuredWidth() == 0) {
            measuredWidth2 = UIUtils.dip2Px(this.activity, 24.0f);
        } else {
            measuredWidth2 = imageView2.getMeasuredWidth();
        }
        if (zIsEmpty) {
            strRelease = str;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append((char) 65288);
            sb.append(str2);
            sb.append((char) 65289);
            strRelease = StringBuilderCache.release(sb);
        }
        if (this.permissionInfoContainerFlWidth != 0 && !zIsEmpty && textView.getPaint().measureText(strRelease) > (this.permissionInfoContainerFlWidth - ((int) measuredWidth)) - fDip2Px2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            textView.setMaxWidth(this.permissionInfoContainerFlWidth - ((int) (measuredWidth + measuredWidth2)));
            textView.setText(str);
            textView2.setText(str2);
            imageView2.setVisibility(0);
            if (this.expandPermissionSet.contains(permissionInfoEntity)) {
                imageView2.setRotation(180.0f);
                textView2.setVisibility(0);
            } else {
                imageView2.setRotation(0.0f);
                textView2.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.MultipleAuthView.getItemView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                }

                public final void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$1__onClick$___twin___(View view2) {
                    if (textView2.getVisibility() == 0) {
                        textView2.setVisibility(8);
                        imageView2.setRotation(0.0f);
                        this.expandPermissionSet.remove(permissionInfoEntity);
                    } else {
                        textView2.setVisibility(0);
                        imageView2.setRotation(180.0f);
                        this.expandPermissionSet.add(permissionInfoEntity);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view2);
                    } else {
                        OperateMonitor.onClick(view2, anonymousClass1.getClass().getName());
                        com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view2);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view2) {
                    String simpleName;
                    anonymousClass1.com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$1__onClick$___twin___(view2);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(anonymousClass1.toString());
                            sb2.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.MultipleAuthView$getItemView$1", "com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            textView.setMaxWidth(this.permissionInfoContainerFlWidth - ((int) measuredWidth));
            imageView2.setVisibility(8);
            textView2.setVisibility(8);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.activity.getResources(), R.color.__res_0x7f0613c6)), str.length(), strRelease.length(), 33);
            textView.setText(spannableStringBuilder);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.MultipleAuthView.getItemView.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                if (z2) {
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                }
            }
        });
        checkBox.setClickable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(resultView, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.MultipleAuthView.getItemView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public final void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$3__onClick$___twin___(View view2) {
                if (permissionInfoEntity.permissionType == PermissionInfoEntity.PermissionType.REQUIRED) {
                    return;
                }
                boolean z2 = true;
                checkBox.setChecked(!r1.isChecked());
                if (checkBox.isChecked()) {
                    this.chosenPermissionSet.add(permissionInfoEntity);
                } else {
                    this.chosenPermissionSet.remove(permissionInfoEntity);
                }
                TextView mAllowButton = this.getMAllowButton();
                if (this.chosenPermissionSet.size() == 0) {
                    z2 = false;
                }
                mAllowButton.setEnabled(z2);
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass3.getClass().getName());
                    com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                String simpleName;
                anonymousClass3.com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$3__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass3.toString());
                        sb2.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.MultipleAuthView$getItemView$3", "com_bytedance_minigame_merge_appbase_auth_ui_MultipleAuthView$getItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        checkBox.setChecked(this.chosenPermissionSet.contains(permissionInfoEntity));
        Intrinsics.checkNotNullExpressionValue(resultView, "resultView");
        return resultView;
    }
}
