package com.tt.miniapp.titlemenu.view.contact;

import X.C0XNL;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.appstatus.PageCustomModel;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder.OnShareAppMessageApiInvokeParamBuilder;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostFlavorUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IContactView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.share.MiniAppShareContextService;
import com.tt.miniapp.titlemenu.MenuDialog;
import com.tt.miniapp.titlemenu.MenuService;
import com.tt.miniapp.util.LargeFontModeUtil;
import defpackage.v2;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS115S0101000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ContactListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final List<Object> mContactList;
    public final Set<Integer> mSelectedContactIndex;
    public int maxHeight;
    public final Function2<Integer, Boolean, Unit> selectContactListener;

    public static final class Companion {
    }

    public final class ContactViewHolder extends RecyclerView.ViewHolder {
        public final IContactView contactView;
        public final /* synthetic */ ContactListAdapter this$0;

        public final IContactView getContactView() {
            return this.contactView;
        }

        public final void bindData(final int i) {
            View view = this.itemView;
            final ContactListAdapter contactListAdapter = this.this$0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.view.contact.ContactListAdapter$ContactViewHolder$bindData$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$ContactViewHolder$bindData$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                }

                public final void com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$ContactViewHolder$bindData$1__onClick$___twin___(View view2) {
                    this.this$0.getContactView().onClick(new ALambdaS115S0101000_11(contactListAdapter, i, 2));
                }

                public static void com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$ContactViewHolder$bindData$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ContactListAdapter$ContactViewHolder$bindData$1 contactListAdapter$ContactViewHolder$bindData$1, View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$ContactViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(contactListAdapter$ContactViewHolder$bindData$1, view2);
                    } else {
                        OperateMonitor.onClick(view2, contactListAdapter$ContactViewHolder$bindData$1.getClass().getName());
                        com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$ContactViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(contactListAdapter$ContactViewHolder$bindData$1, view2);
                    }
                }

                public static void com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$ContactViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ContactListAdapter$ContactViewHolder$bindData$1 contactListAdapter$ContactViewHolder$bindData$1, View view2) {
                    String simpleName;
                    contactListAdapter$ContactViewHolder$bindData$1.com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$ContactViewHolder$bindData$1__onClick$___twin___(view2);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(contactListAdapter$ContactViewHolder$bindData$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tit2.v.con21.ContactListAdapter$ContactViewHolder$bindData$1", "com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$ContactViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            this.contactView.updateData(this.this$0.mContactList.get(i));
            this.contactView.updateSelectedStatus(this.this$0.mSelectedContactIndex.contains(Integer.valueOf(i)));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContactViewHolder(ContactListAdapter contactListAdapter, IContactView contactView) {
            super(contactView.getView());
            Intrinsics.checkNotNullParameter(contactView, "contactView");
            this.this$0 = contactListAdapter;
            this.contactView = contactView;
        }
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mContactList.size() + 1;
    }

    public final void setMaxHeight(int i) {
        this.maxHeight = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i >= this.mContactList.size()) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof ContactViewHolder) {
            ((ContactViewHolder) viewHolder).bindData(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d24fa, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(parent.context)\n   …hare_more, parent, false)");
            return new MoreContactViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        return new ContactViewHolder(this, ((BdpHostFlavorUIService) BdpManager.getInst().getService(BdpHostFlavorUIService.class)).createContactView(parent));
    }

    public final class MoreContactViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ ContactListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MoreContactViewHolder(final ContactListAdapter contactListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = contactListAdapter;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qrm);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            LargeFontModeUtil largeFontModeUtil = LargeFontModeUtil.INSTANCE;
            layoutParams.height = largeFontModeUtil.getMiddlePx(48.0f);
            layoutParams.width = largeFontModeUtil.getMiddlePx(48.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qrn)).setTextSize(1, (int) ((11 * largeFontModeUtil.getMiddleRatio()) + 0.5f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.view.contact.ContactListAdapter.MoreContactViewHolder.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$MoreContactViewHolder$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$MoreContactViewHolder$1__onClick$___twin___(View view) {
                    boolean z;
                    MenuDialog menuDialog = ((MenuService) contactListAdapter.appContext.getService(MenuService.class)).getMenuDialog();
                    if (menuDialog != null) {
                        menuDialog.dismissDirectly();
                    }
                    ((ShareService) contactListAdapter.appContext.getService(ShareService.class)).setSharePosition("friend_list");
                    MiniAppStatusService miniAppStatusService = (MiniAppStatusService) contactListAdapter.appContext.getService(MiniAppStatusService.class);
                    String currentWebViewUrl = miniAppStatusService.getCurrentWebViewUrl();
                    if (currentWebViewUrl == null) {
                        currentWebViewUrl = "";
                    }
                    PageCustomModel pageModal = miniAppStatusService.getPageModal(miniAppStatusService.getCurPage());
                    InnerEventHelper.mpShareClickEvent(contactListAdapter.appContext, "friend_list", "quick_share_more", currentWebViewUrl);
                    MiniAppShareContextService miniAppShareContextService = (MiniAppShareContextService) contactListAdapter.appContext.getService(MiniAppShareContextService.class);
                    OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate = OnShareAppMessageApiInvokeParamBuilder.create();
                    onShareAppMessageApiInvokeParamBuilderCreate.from("quick_share_more");
                    onShareAppMessageApiInvokeParamBuilderCreate.webViewUrl(currentWebViewUrl);
                    if (pageModal != null) {
                        z = pageModal.LIZIZ;
                    } else {
                        z = true;
                    }
                    onShareAppMessageApiInvokeParamBuilderCreate.LIZ.put("isDefaultShare", Boolean.valueOf(z));
                    onShareAppMessageApiInvokeParamBuilderCreate.channel("friend_list");
                    miniAppShareContextService.sendOnAppShareMessageEvent(onShareAppMessageApiInvokeParamBuilderCreate);
                    Event.Builder builder = Event.builder("mp_more_selected_btn_click", contactListAdapter.appContext, null, null);
                    builder.kv("btn_type", "quick_share_more");
                    builder.flush();
                }

                public static void com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$MoreContactViewHolder$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$MoreContactViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$MoreContactViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$MoreContactViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$MoreContactViewHolder$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tit2.v.con21.ContactListAdapter$MoreContactViewHolder$1", "com_tt_miniapp_titlemenu_view_contact_ContactListAdapter$MoreContactViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ContactListAdapter(BdpAppContext appContext, List<Object> mContactList, Set<Integer> mSelectedContactIndex, Function2<? super Integer, ? super Boolean, Unit> selectContactListener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(mContactList, "mContactList");
        Intrinsics.checkNotNullParameter(mSelectedContactIndex, "mSelectedContactIndex");
        Intrinsics.checkNotNullParameter(selectContactListener, "selectContactListener");
        this.appContext = appContext;
        this.mContactList = mContactList;
        this.mSelectedContactIndex = mSelectedContactIndex;
        this.selectContactListener = selectContactListener;
    }
}
