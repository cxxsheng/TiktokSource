package com.tt.miniapp.video.plugin.feature.toolbar.v2.normal;

import X.C0XNL;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class NormalSelectorDialog<T> extends Dialog {
    public final Context activityContext;
    public final Function1<T, Unit> callback;
    public final List<SelectorData<T>> dataList;
    public RecyclerView mRecyclerView;
    public final T selected;

    public void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog__hide$___twin___() {
        super.hide();
    }

    public void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog__onStart$___twin___() {
        INVOKESPECIAL_com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static final class ItemViewHolder extends RecyclerView.ViewHolder {
        public TextView tvMsg;

        public final TextView getTvMsg$miniapp_basic_release() {
            return this.tvMsg;
        }

        public final void setTvMsg$miniapp_basic_release(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvMsg = textView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2iu_res_0x7f0ab96e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.…item_normal_selector_msg)");
            this.tvMsg = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
    }

    public static final class SelectorData<T> {
        public final String msg;
        public final T value;

        public final SelectorData<T> copy(T t2, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new SelectorData<>(t2, msg);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SelectorData)) {
                return false;
            }
            SelectorData selectorData = (SelectorData) obj;
            return Intrinsics.areEqual(this.value, selectorData.value) && Intrinsics.areEqual(this.msg, selectorData.msg);
        }

        public int hashCode() {
            T t2 = this.value;
            return ((t2 == null ? 0 : t2.hashCode()) * 31) + this.msg.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SelectorData(value=");
            sb.append(this.value);
            sb.append(", msg=");
            sb.append(this.msg);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getMsg() {
            return this.msg;
        }

        public final T getValue() {
            return this.value;
        }

        public SelectorData(T t2, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.value = t2;
            this.msg = msg;
        }
    }

    public static final class SelectorItemDecoration extends RecyclerView.ItemDecoration {
        public final Context context;
        public final Paint paint;

        public final Context getContext() {
            return this.context;
        }

        public SelectorItemDecoration(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            Paint paint = new Paint();
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
            paint.setStrokeWidth(DensityUtil.dip2px(context, 1.0f));
            this.paint = paint;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.onDraw(c, parent, state);
            int childCount = parent.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (i != childCount - 1) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                    int left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft();
                    int right = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight();
                    c.drawLine(left, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom(), right, DensityUtil.dip2px(this.context, 1.0f) + r2, this.paint);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.getItemOffsets(outRect, view, parent, state);
            outRect.bottom = DensityUtil.dip2px(this.context, 1.0f);
        }
    }

    public final Context getActivityContext() {
        return this.activityContext;
    }

    public final Function1<T, Unit> getCallback() {
        return this.callback;
    }

    public final List<SelectorData<T>> getDataList() {
        return this.dataList;
    }

    public final T getSelected() {
        return this.selected;
    }

    public final void safelyDismiss() {
        if (isShowing()) {
            try {
                dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.to.v2.nor.nor17", "saf1dis", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void INVOKESPECIAL_com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(NormalSelectorDialog normalSelectorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(normalSelectorDialog, false);
        }
        normalSelectorDialog.com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog__hide$___twin___();
    }

    public static void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(NormalSelectorDialog normalSelectorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(normalSelectorDialog, true);
        }
        normalSelectorDialog.com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog__onStart$___twin___();
    }

    public static void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(NormalSelectorDialog normalSelectorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(normalSelectorDialog, false);
        }
        normalSelectorDialog.com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d24d2);
        View viewFindViewById = findViewById(R.id.oef);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float fDip2px = DensityUtil.dip2px(this.activityContext, 12.0f);
        gradientDrawable.setCornerRadii(new float[]{fDip2px, fDip2px, fDip2px, fDip2px, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(-1);
        viewFindViewById.setBackground(gradientDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.oee), new View.OnClickListener(this) { // from class: com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalSelectorDialog.onCreate.2
            public final /* synthetic */ NormalSelectorDialog<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$2__onClick$___twin___(View view) {
                this.this$0.safelyDismiss();
            }

            public static void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.to.v2.nor.NormalSelectorDialog$onCreate$2", "com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewFindViewById2 = findViewById(R.id.vql);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.recycler_normal_selector)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.mRecyclerView = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.setAdapter(new RecyclerView.Adapter<ItemViewHolder>(this) { // from class: com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalSelectorDialog.onCreate.3
            public final /* synthetic */ NormalSelectorDialog<T> this$0;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return this.this$0.getDataList().size();
            }

            {
                this.this$0 = this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public ItemViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View root = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d24e0, parent, false);
                Intrinsics.checkNotNullExpressionValue(root, "root");
                return new ItemViewHolder(root);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(ItemViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                final SelectorData<T> selectorData = this.this$0.getDataList().get(i);
                holder.getTvMsg$miniapp_basic_release().setText(selectorData.getMsg());
                if (Intrinsics.areEqual(selectorData.getValue(), this.this$0.getSelected())) {
                    holder.getTvMsg$miniapp_basic_release().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.this$0.getContext().getResources(), R.color.__res_0x7f061336));
                } else {
                    holder.getTvMsg$miniapp_basic_release().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.this$0.getContext().getResources(), R.color.__res_0x7f061335));
                }
                View view = holder.itemView;
                final NormalSelectorDialog<T> normalSelectorDialog = this.this$0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalSelectorDialog$onCreate$3$onBindViewHolder$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$3$onBindViewHolder$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                    }

                    public final void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$3$onBindViewHolder$1__onClick$___twin___(View view2) {
                        normalSelectorDialog.getCallback().invoke(selectorData.getValue());
                        normalSelectorDialog.safelyDismiss();
                    }

                    public static void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$3$onBindViewHolder$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(NormalSelectorDialog$onCreate$3$onBindViewHolder$1 normalSelectorDialog$onCreate$3$onBindViewHolder$1, View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$3$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normalSelectorDialog$onCreate$3$onBindViewHolder$1, view2);
                        } else {
                            OperateMonitor.onClick(view2, normalSelectorDialog$onCreate$3$onBindViewHolder$1.getClass().getName());
                            com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$3$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normalSelectorDialog$onCreate$3$onBindViewHolder$1, view2);
                        }
                    }

                    public static void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$3$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(NormalSelectorDialog$onCreate$3$onBindViewHolder$1 normalSelectorDialog$onCreate$3$onBindViewHolder$1, View view2) {
                        String simpleName;
                        normalSelectorDialog$onCreate$3$onBindViewHolder$1.com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$3$onBindViewHolder$1__onClick$___twin___(view2);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(normalSelectorDialog$onCreate$3$onBindViewHolder$1.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.to.v2.nor.NormalSelectorDialog$onCreate$3$onBindViewHolder$1", "com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalSelectorDialog$onCreate$3$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        });
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setOverScrollMode(2);
        RecyclerView recyclerView4 = this.mRecyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView4 = null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        recyclerView4.addItemDecoration(new SelectorItemDecoration(context));
        setCanceledOnTouchOutside(true);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(80);
        }
        Window window3 = getWindow();
        if (window3 != null && (attributes = window3.getAttributes()) != null) {
            attributes.windowAnimations = R.style.__res_0x7f120979;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NormalSelectorDialog(Context activityContext, List<SelectorData<T>> dataList, T t2, Function1<? super T, Unit> callback) {
        super(activityContext, android.R.style.Theme.Panel);
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.activityContext = activityContext;
        this.dataList = dataList;
        this.selected = t2;
        this.callback = callback;
    }
}
