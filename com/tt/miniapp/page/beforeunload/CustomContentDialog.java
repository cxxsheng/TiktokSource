package com.tt.miniapp.page.beforeunload;

import X.C0XNL;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogBeforeUnloadConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogContentData;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes4.dex */
public final class CustomContentDialog implements CustomDialogBeforeUnloadConfig.ContentDataChangeListener {
    public static final Companion Companion = new Companion();
    public final Lazy animator$delegate;
    public final CustomDialogBeforeUnloadConfig config;
    public final Lazy contentAdapter$delegate;
    public final Lazy contentRootView$delegate;
    public final Context context;
    public DialogInterface dialog;
    public final Lazy dp12$delegate;
    public final Lazy dp24$delegate;
    public final Lazy dp8$delegate;
    public boolean isDataLoading;
    public final Lazy layoutManager$delegate;
    public Function2<? super DialogInterface, ? super Integer, Unit> onCancelClickListener;
    public Function0<Unit> onChangeClickListener;
    public Function2<? super DialogInterface, ? super Integer, Unit> onConfirmClickListener;
    public Function2<? super DialogInterface, ? super CustomDialogContentData, Unit> onItemClickListener;
    public final Lazy oneLineLayout$delegate;
    public final Lazy recyclerView$delegate;

    public static final class Companion {
    }

    public static final class ContentAdapter extends RecyclerView.Adapter<ContentViewHolder> {
        public final Context context;
        public final List<CustomDialogContentData> data;
        public Function1<? super CustomDialogContentData, Unit> onItemClickListener;

        public final Function1<CustomDialogContentData, Unit> getOnItemClickListener() {
            return this.onItemClickListener;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.data.size();
        }

        public final void setOnItemClickListener(Function1<? super CustomDialogContentData, Unit> function1) {
            this.onItemClickListener = function1;
        }

        public final void setData(List<CustomDialogContentData> newData) {
            Intrinsics.checkNotNullParameter(newData, "newData");
            this.data.clear();
            this.data.addAll(newData);
            notifyDataSetChanged();
        }

        public ContentAdapter(Context context, List<CustomDialogContentData> data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            this.context = context;
            this.data = data;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ContentViewHolder holder, int i) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            CustomDialogContentData customDialogContentData = this.data.get(i);
            holder.setOnItemClickListener(this.onItemClickListener);
            holder.onBindViewHolder(this.context, holder, customDialogContentData);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ContentViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d24cc, parent, false);
            Intrinsics.checkNotNullExpressionValue(view, "view");
            return new ContentViewHolder(view);
        }
    }

    public static final class ContentViewHolder extends RecyclerView.ViewHolder {
        public final TextView desc;
        public final Lazy dp8$delegate;
        public final ImageView icon;
        public Function1<? super CustomDialogContentData, Unit> onItemClickListener;

        public final TextView getDesc() {
            return this.desc;
        }

        public final ImageView getIcon() {
            return this.icon;
        }

        public final Function1<CustomDialogContentData, Unit> getOnItemClickListener() {
            return this.onItemClickListener;
        }

        private final long getDp8() {
            return ((Number) this.dp8$delegate.getValue()).longValue();
        }

        public final void setOnItemClickListener(Function1<? super CustomDialogContentData, Unit> function1) {
            this.onItemClickListener = function1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_z_res_0x7f0a5301);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.id.item_icon)");
            this.icon = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_g);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.findViewById(R.id.item_description)");
            this.desc = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.dp8$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 562));
        }

        public final void onBindViewHolder(Context context, final ContentViewHolder holder, final CustomDialogContentData contentData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(contentData, "contentData");
            holder.desc.setText(contentData.getDesc());
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(contentData.getIcon());
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.tt.miniapp.page.beforeunload.CustomContentDialog$ContentViewHolder$onBindViewHolder$options$1
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public void onFail(Exception exc) {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public void onSuccess() {
                    this.$holder.getIcon().setImageDrawable(this.$holder.getIcon().getDrawable());
                }
            });
            bdpLoadImageOptions.fitXY();
            bdpLoadImageOptions.concors(getDp8(), getDp8(), getDp8(), getDp8());
            bdpLoadImageOptions.into(holder.icon);
            bdpLoadImageOptions.placeholder(R.drawable.__res_0x7f084653);
            bdpLoadImageOptions.error(R.drawable.__res_0x7f084654);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(context, bdpLoadImageOptions);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: com.tt.miniapp.page.beforeunload.CustomContentDialog$ContentViewHolder$onBindViewHolder$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_page_beforeunload_CustomContentDialog$ContentViewHolder$onBindViewHolder$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_page_beforeunload_CustomContentDialog$ContentViewHolder$onBindViewHolder$1__onClick$___twin___(View view) {
                    Function1<CustomDialogContentData, Unit> onItemClickListener = this.this$0.getOnItemClickListener();
                    if (onItemClickListener != null) {
                        onItemClickListener.invoke(contentData);
                    }
                }

                public static void com_tt_miniapp_page_beforeunload_CustomContentDialog$ContentViewHolder$onBindViewHolder$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(CustomContentDialog$ContentViewHolder$onBindViewHolder$1 customContentDialog$ContentViewHolder$onBindViewHolder$1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_page_beforeunload_CustomContentDialog$ContentViewHolder$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(customContentDialog$ContentViewHolder$onBindViewHolder$1, view);
                    } else {
                        OperateMonitor.onClick(view, customContentDialog$ContentViewHolder$onBindViewHolder$1.getClass().getName());
                        com_tt_miniapp_page_beforeunload_CustomContentDialog$ContentViewHolder$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(customContentDialog$ContentViewHolder$onBindViewHolder$1, view);
                    }
                }

                public static void com_tt_miniapp_page_beforeunload_CustomContentDialog$ContentViewHolder$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(CustomContentDialog$ContentViewHolder$onBindViewHolder$1 customContentDialog$ContentViewHolder$onBindViewHolder$1, View view) {
                    String simpleName;
                    customContentDialog$ContentViewHolder$onBindViewHolder$1.com_tt_miniapp_page_beforeunload_CustomContentDialog$ContentViewHolder$onBindViewHolder$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(customContentDialog$ContentViewHolder$onBindViewHolder$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.pag.bef.CustomContentDialog$ContentViewHolder$onBindViewHolder$1", "com_tt_miniapp_page_beforeunload_CustomContentDialog$ContentViewHolder$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final CustomDialogBeforeUnloadConfig getConfig() {
        return this.config;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Function2<DialogInterface, Integer, Unit> getOnCancelClickListener() {
        return this.onCancelClickListener;
    }

    public final Function0<Unit> getOnChangeClickListener() {
        return this.onChangeClickListener;
    }

    public final Function2<DialogInterface, Integer, Unit> getOnConfirmClickListener() {
        return this.onConfirmClickListener;
    }

    public final Function2<DialogInterface, CustomDialogContentData, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    private final ObjectAnimator getAnimator() {
        return (ObjectAnimator) this.animator$delegate.getValue();
    }

    private final ContentAdapter getContentAdapter() {
        return (ContentAdapter) this.contentAdapter$delegate.getValue();
    }

    private final float getDp12() {
        return ((Number) this.dp12$delegate.getValue()).floatValue();
    }

    private final int getDp24() {
        return ((Number) this.dp24$delegate.getValue()).intValue();
    }

    private final long getDp8() {
        return ((Number) this.dp8$delegate.getValue()).longValue();
    }

    private final GridLayoutManager getLayoutManager() {
        return (GridLayoutManager) this.layoutManager$delegate.getValue();
    }

    private final LinearLayout getOneLineLayout() {
        return (LinearLayout) this.oneLineLayout$delegate.getValue();
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    public final View getContentRootView() {
        return (View) this.contentRootView$delegate.getValue();
    }

    public final void startLoadingAnimation() {
        getAnimator().setDuration(1000L);
        getAnimator().setRepeatCount(-1);
        getAnimator().setRepeatMode(1);
        getAnimator().start();
    }

    public final void stopLoadingAnimation() {
        try {
            getAnimator().cancel();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pag.bef.cus41", "stoloaani", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CustomContentDialog", "stopLoadingAnimation", e);
        }
    }

    public final Dialog showDialog() {
        View viewFindViewById;
        FrameLayout.LayoutParams layoutParams;
        View contentRootView = getContentRootView();
        Intrinsics.checkNotNullExpressionValue(contentRootView, "contentRootView");
        initContentView(contentRootView);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.context);
        duxAlertDialogBuilder.title(this.config.getTitle());
        duxAlertDialogBuilder.body(new StyleController() { // from class: com.tt.miniapp.page.beforeunload.CustomContentDialog$showDialog$duxDialog$1
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public void attachToParent(Context context, FrameLayout parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                parent.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                parent.addView(this.this$0.getContentRootView());
            }
        });
        String confirmText = this.config.getConfirmText();
        String str = "";
        if (confirmText == null) {
            confirmText = "";
        }
        duxAlertDialogBuilder.positiveButton(confirmText, new ALambdaS948S0100000_11(this, 596));
        String cancelText = this.config.getCancelText();
        if (cancelText != null) {
            str = cancelText;
        }
        duxAlertDialogBuilder.negativeButton(str, new ALambdaS948S0100000_11(this, 597));
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        duxAlertDialogBuild.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
        this.config.registerDataChangeListener(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(duxAlertDialogBuild, new DialogInterface.OnDismissListener() { // from class: com.tt.miniapp.page.beforeunload.CustomContentDialog.showDialog.1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                CustomContentDialog.this.getConfig().unregisterDataChangeListener(CustomContentDialog.this);
                CustomContentDialog.this.stopLoadingAnimation();
            }
        });
        Window window = duxAlertDialogBuild.getWindow();
        if (window != null && (viewFindViewById = duxAlertDialogBuild.findViewById(R.id.root_view)) != null) {
            float fDip2Px = UIUtils.dip2Px(window.getContext(), 326.0f);
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = (int) fDip2Px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = (int) fDip2Px;
            window.setAttributes(attributes);
        }
        this.dialog = duxAlertDialogBuild;
        return duxAlertDialogBuild;
    }

    public final void setOnCancelClickListener(Function2<? super DialogInterface, ? super Integer, Unit> function2) {
        this.onCancelClickListener = function2;
    }

    public final void setOnChangeClickListener(Function0<Unit> function0) {
        this.onChangeClickListener = function0;
    }

    public final void setOnConfirmClickListener(Function2<? super DialogInterface, ? super Integer, Unit> function2) {
        this.onConfirmClickListener = function2;
    }

    public final void setOnItemClickListener(Function2<? super DialogInterface, ? super CustomDialogContentData, Unit> function2) {
        this.onItemClickListener = function2;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogBeforeUnloadConfig.ContentDataChangeListener
    public void onContentDataChange(CustomDialogBeforeUnloadConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        BdpPool.postMain(new ALambdaS536S0200000_11(this, config, 139));
    }

    private final void initContentView(View view) {
        getRecyclerView().setLayoutManager(getLayoutManager());
        getRecyclerView().setAdapter(getContentAdapter());
        getContentAdapter().setOnItemClickListener(new ALambdaS895S0100000_11(this, 137));
        getRecyclerView().addItemDecoration(new GridSpaceItemDecoration(3, (int) getDp12(), (int) getDp8(), true));
        updateContentData(this.config);
        updateBottomView(view, this.config.getHasMore());
    }

    public final void updateContentData(CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig) {
        List<CustomDialogContentData> listSubList;
        if (customDialogBeforeUnloadConfig.getContentData().size() <= 3) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(customDialogBeforeUnloadConfig.getContentData());
            listSubList = arrayList;
        } else if (customDialogBeforeUnloadConfig.getContentData().size() < 6) {
            listSubList = customDialogBeforeUnloadConfig.getContentData().subList(0, 3);
        } else {
            listSubList = customDialogBeforeUnloadConfig.getContentData().subList(0, 6);
        }
        if (listSubList.size() >= 3) {
            getRecyclerView().setVisibility(0);
            getOneLineLayout().setVisibility(8);
            getLayoutManager().setSpanCount(3);
            getLayoutManager().setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.tt.miniapp.page.beforeunload.CustomContentDialog.updateContentData.1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    return 1;
                }
            });
        } else {
            getOneLineLayout().setVisibility(0);
            getRecyclerView().setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getOneLineLayout());
            getOneLineLayout().setGravity(17);
            int i = 0;
            for (Object obj : listSubList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                CustomDialogContentData customDialogContentData = (CustomDialogContentData) obj;
                View itemView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.context), R.layout.__res_0x7f0d24cc, getOneLineLayout(), false);
                if (listSubList.size() > 1 && i != listSubList.size() - 1) {
                    ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).rightMargin = (int) getDp8();
                }
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ContentViewHolder contentViewHolder = new ContentViewHolder(itemView);
                contentViewHolder.onBindViewHolder(this.context, contentViewHolder, customDialogContentData);
                contentViewHolder.setOnItemClickListener(new ALambdaS895S0100000_11(this, 138));
                getOneLineLayout().addView(itemView);
                i = i2;
            }
        }
        getContentAdapter().setData(listSubList);
    }

    public final void updateBottomView(View view, boolean z) {
        if (!z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_layout).setVisibility(8);
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dbe);
        Drawable drawable = ContextCompat.getDrawable(this.context, R.drawable.__res_0x7f08461c);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "wrap(it).mutate()");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
            imageView.setImageDrawable(drawableMutate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.db0);
        int iDip2Px = (int) UIUtils.dip2Px(this.context, 4.0f);
        UIUtils.expandClickRegion(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, getDp24(), iDip2Px, iDip2Px, iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.page.beforeunload.CustomContentDialog.updateBottomView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_tt_miniapp_page_beforeunload_CustomContentDialog$updateBottomView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public final void com_tt_miniapp_page_beforeunload_CustomContentDialog$updateBottomView$2__onClick$___twin___(View view2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeTV click isDataLoading=");
                sb.append(CustomContentDialog.this.isDataLoading);
                BdpLogger.d("CustomContentDialog", StringBuilderCache.release(sb));
                CustomContentDialog customContentDialog = CustomContentDialog.this;
                if (customContentDialog.isDataLoading) {
                    return;
                }
                customContentDialog.isDataLoading = true;
                customContentDialog.startLoadingAnimation();
                Function0<Unit> onChangeClickListener = CustomContentDialog.this.getOnChangeClickListener();
                if (onChangeClickListener != null) {
                    onChangeClickListener.invoke();
                }
            }

            public static void com_tt_miniapp_page_beforeunload_CustomContentDialog$updateBottomView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_page_beforeunload_CustomContentDialog$updateBottomView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass2.getClass().getName());
                    com_tt_miniapp_page_beforeunload_CustomContentDialog$updateBottomView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                }
            }

            public static void com_tt_miniapp_page_beforeunload_CustomContentDialog$updateBottomView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view2) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_page_beforeunload_CustomContentDialog$updateBottomView$2__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.pag.bef.CustomContentDialog$updateBottomView$2", "com_tt_miniapp_page_beforeunload_CustomContentDialog$updateBottomView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public CustomContentDialog(Context context, CustomDialogBeforeUnloadConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.context = context;
        this.config = config;
        this.dp24$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 621));
        this.dp12$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 620));
        this.dp8$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 622));
        this.contentRootView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 619));
        this.contentAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 618));
        this.layoutManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 623));
        this.recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 625));
        this.oneLineLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 624));
        this.animator$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 509));
    }
}
