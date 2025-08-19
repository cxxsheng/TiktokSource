package com.ss.android.ugc.aweme.im.sdk.group.ai.invite;

import X.C1321204zX;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1750380vXd;
import X.C1831510xeU;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2239311Cdy;
import X.C2239371Ce4;
import X.C398040FcN;
import X.InterfaceC1512505pI;
import X.InterfaceC2239331Ce0;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.tag.DuxTagNew;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.im.infra.utils.LayoutParamsExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAiConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.ai.invite.GroupInviteAiViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.invite.Bot;
import com.ss.android.ugc.aweme.im.sdk.group.invite.GroupInviteAiResponse;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupDuxTagsLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class GroupInviteAiPanelDialog extends BaseBottomShareDialog {
    public C2239371Ce4 adapter;
    public final Lazy contentLayout$delegate;
    public String conversationId;
    public String enterFrom;
    public String enterMethod;
    public final Lazy inviteBtn$delegate;
    public final Lazy recyclerView$delegate;
    public final Lazy statusView$delegate;
    public final Lazy viewModel$delegate;
    public final Lazy warningLayout$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d189c;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final DuxTextView getInviteBtn() {
        return (DuxTextView) this.inviteBtn$delegate.getValue();
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    private final LinearLayout getWarningLayout() {
        return (LinearLayout) this.warningLayout$delegate.getValue();
    }

    public final LinearLayout getContentLayout() {
        return (LinearLayout) this.contentLayout$delegate.getValue();
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.statusView$delegate.getValue();
    }

    public final C2239311Cdy getViewModel() {
        return (C2239311Cdy) this.viewModel$delegate.getValue();
    }

    private final void initListener() {
        DuxTextView inviteBtn = getInviteBtn();
        if (inviteBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inviteBtn, new ACListenerS40S0100000_2(this, 2738));
        }
        LinearLayout warningLayout = getWarningLayout();
        if (warningLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(warningLayout, new View.OnClickListener() { // from class: X.0Lvo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC562970Lvo.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC562970Lvo viewOnClickListenerC562970Lvo, View view) {
                    String simpleName;
                    viewOnClickListenerC562970Lvo.getClass();
                    if (!C1373505Ja.LIZIZ(view, 1200)) {
                        Intrinsics.checkNotNull(view);
                        C1726060uuP.LIZIZ(ImAiConfigSetting.LIZ().LIZ(), "ai_protocol_page");
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC562970Lvo.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.ai.inv.GroupInviteAiPanelDialog$initListener$$inlined$setNoDoubleClickListener$2", "com_ss_android_ugc_aweme_im_sdk_group_ai_invite_GroupInviteAiPanelDialog$initListener$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void showGroupInviteBotsReviewTips() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activityLJ);
            duxAlertDialogBuilder.title(R.string.__res_0x7f11411c);
            duxAlertDialogBuilder.message(R.string.__res_0x7f11411b);
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f114284, AFLambdaS417S0000000_4.get$arr$(73));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.LIZ());
        }
    }

    public final void fetch() {
        if (PlatformAbility.LIZIZ.getNetwork().LJIIJJI(getContext())) {
            DuxTextView inviteBtn = getInviteBtn();
            if (inviteBtn != null) {
                inviteBtn.setVisibility(0);
            }
            final C2239311Cdy viewModel = getViewModel();
            viewModel.e.setValue(0);
            C1831510xeU.LIZJ(C1750380vXd.LIZ.getGroupInviteAiListResponse(0L), new ApiObserver<GroupInviteAiResponse>() { // from class: X.1Cdw
                @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    viewModel.e.setValue(2);
                }

                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                public final void LIZJ(GroupInviteAiResponse groupInviteAiResponse) {
                    long jLongValue;
                    List<Bot> listLJJLIIIJLJLI;
                    Boolean hasMore;
                    Long nextCursor;
                    GroupInviteAiResponse groupInviteAiResponse2 = groupInviteAiResponse;
                    boolean zBooleanValue = false;
                    if (groupInviteAiResponse2 != null && groupInviteAiResponse2.status_code == 0) {
                        C2239311Cdy c2239311Cdy = viewModel;
                        if (groupInviteAiResponse2 != null && (nextCursor = groupInviteAiResponse2.getNextCursor()) != null) {
                            jLongValue = nextCursor.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        c2239311Cdy.g = jLongValue;
                        C2239311Cdy c2239311Cdy2 = viewModel;
                        if (groupInviteAiResponse2 != null && (hasMore = groupInviteAiResponse2.getHasMore()) != null) {
                            zBooleanValue = hasMore.booleanValue();
                        }
                        c2239311Cdy2.f = zBooleanValue;
                        viewModel.e.setValue(1);
                        MutableLiveData<List<Bot>> mutableLiveData = viewModel.a;
                        if (groupInviteAiResponse2 != null) {
                            listLJJLIIIJLJLI = groupInviteAiResponse2.LJJLIIIJLJLI();
                        } else {
                            listLJJLIIIJLJLI = null;
                        }
                        mutableLiveData.setValue(listLJJLIIIJLJLI);
                        return;
                    }
                    viewModel.e.setValue(2);
                }
            }, null);
            return;
        }
        DuxTextView inviteBtn2 = getInviteBtn();
        if (inviteBtn2 != null) {
            inviteBtn2.setVisibility(4);
        }
        DmtStatusView statusView = getStatusView();
        if (statusView == null) {
            return;
        }
        statusView.showError();
    }

    private final void initViewModel() {
        List<ChatBot> chatBots;
        String string;
        C2239311Cdy viewModel = getViewModel();
        String str = this.conversationId;
        if (str == null) {
            str = "";
        }
        InterfaceC2239331Ce0 interfaceC2239331Ce0 = new InterfaceC2239331Ce0() { // from class: X.1Ce2
            @Override // X.InterfaceC2239331Ce0
            public final void update() {
                this.LIZ.updateInviteBtn();
            }
        };
        viewModel.getClass();
        ArrayList arrayList = null;
        viewModel.a.setValue(null);
        viewModel.b = null;
        viewModel.c.setValue(null);
        int size = 0;
        viewModel.f = false;
        viewModel.g = 0L;
        viewModel.d = str;
        viewModel.i = interfaceC2239331Ce0;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(viewModel.d);
        if (conversationLJII != null && (chatBots = conversationLJII.getChatBots()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(chatBots, 10));
            Iterator<T> it = chatBots.iterator();
            while (it.hasNext()) {
                Long uid = ((ChatBot) it.next()).getUid();
                if (uid == null || (string = uid.toString()) == null) {
                    string = "";
                }
                arrayList.add(string);
            }
        }
        viewModel.b = arrayList;
        int iLJJJ = ConversationExtKt.LJJJ(conversationLJII);
        List<String> list = viewModel.b;
        if (list != null) {
            size = list.size();
        }
        viewModel.h = iLJJJ - size;
        getViewModel().a.observe(getMLifecycleOwner(), new C1321204zX(new ALambdaS932S0100000_48(this, 211)));
        getViewModel().e.observe(getMLifecycleOwner(), new C1321204zX(new ALambdaS932S0100000_48(this, 212)));
        C2239371Ce4 c2239371Ce4 = this.adapter;
        if (c2239371Ce4 != null) {
            c2239371Ce4.o = new InterfaceC1512505pI() { // from class: X.1Cdx
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    final C2239311Cdy viewModel2 = this.a.getViewModel();
                    viewModel2.e.setValue(3);
                    C1831510xeU.LIZJ(C1750380vXd.LIZ.getGroupInviteAiListResponse(Long.valueOf(viewModel2.g)), new ApiObserver<GroupInviteAiResponse>() { // from class: X.1Cdv
                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            super.onError(e);
                            viewModel2.e.setValue(5);
                        }

                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                        public final void LIZJ(GroupInviteAiResponse groupInviteAiResponse) {
                            long jLongValue;
                            List<Bot> arrayList2;
                            Boolean hasMore;
                            Long nextCursor;
                            GroupInviteAiResponse groupInviteAiResponse2 = groupInviteAiResponse;
                            boolean zBooleanValue = false;
                            if (groupInviteAiResponse2 != null && groupInviteAiResponse2.status_code == 0) {
                                C2239311Cdy c2239311Cdy = viewModel2;
                                if (groupInviteAiResponse2 != null && (nextCursor = groupInviteAiResponse2.getNextCursor()) != null) {
                                    jLongValue = nextCursor.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                c2239311Cdy.g = jLongValue;
                                C2239311Cdy c2239311Cdy2 = viewModel2;
                                if (groupInviteAiResponse2 != null && (hasMore = groupInviteAiResponse2.getHasMore()) != null) {
                                    zBooleanValue = hasMore.booleanValue();
                                }
                                c2239311Cdy2.f = zBooleanValue;
                                viewModel2.e.setValue(4);
                                List<Bot> value = viewModel2.a.getValue();
                                if (value == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
                                    arrayList2 = new ArrayList<>();
                                }
                                List<Bot> listLJJLIIIJLJLI = groupInviteAiResponse2.LJJLIIIJLJLI();
                                if (listLJJLIIIJLJLI != null) {
                                    arrayList2.addAll(listLJJLIIIJLJLI);
                                }
                                viewModel2.a.setValue(arrayList2);
                                return;
                            }
                            viewModel2.e.setValue(5);
                        }
                    }, null);
                }
            };
        }
        fetch();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Ce4, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter] */
    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        ?? r0 = new BaseAdapter<Bot>() { // from class: X.1Ce4
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = GroupInviteAiViewHolder.i;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d189a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new GroupInviteAiViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                GroupInviteAiViewHolder groupInviteAiViewHolder;
                boolean z;
                int iIntValue;
                MaterialButton materialButton;
                int measuredWidth;
                if ((viewHolder instanceof GroupInviteAiViewHolder) && (groupInviteAiViewHolder = (GroupInviteAiViewHolder) viewHolder) != null) {
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    Bot bot = (Bot) obj;
                    Intrinsics.checkNotNullParameter(bot, "bot");
                    groupInviteAiViewHolder.h = bot;
                    ImFrescoHelper.LIZ(groupInviteAiViewHolder.b, bot.getAvatar(), "GroupInviteAiViewHolder");
                    groupInviteAiViewHolder.c.setText(bot.getName());
                    String des = bot.getDes();
                    boolean z2 = true;
                    if (des != null && des.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        groupInviteAiViewHolder.d.setVisibility(8);
                    } else {
                        groupInviteAiViewHolder.d.setVisibility(0);
                        groupInviteAiViewHolder.d.setText(bot.getDes());
                    }
                    if (bot.getTagList() != null && (!r0.isEmpty())) {
                        groupInviteAiViewHolder.e.setVisibility(0);
                        LinkedList linkedList = new LinkedList();
                        List<String> tagList = bot.getTagList();
                        if (tagList != null) {
                            Iterator<T> it = tagList.iterator();
                            while (it.hasNext()) {
                                linkedList.add(new C2239381Ce5((String) it.next(), Integer.valueOf(R.layout.__res_0x7f0d189b)));
                            }
                        }
                        GroupDuxTagsLayout groupDuxTagsLayout = groupInviteAiViewHolder.e;
                        int iDip2Px = (int) UIUtils.dip2Px(groupInviteAiViewHolder.itemView.getContext(), 200.0f);
                        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(groupInviteAiViewHolder, 2742);
                        groupDuxTagsLayout.getClass();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(groupDuxTagsLayout);
                        Iterator it2 = linkedList.iterator();
                        while (it2.hasNext()) {
                            C2239381Ce5 c2239381Ce5 = (C2239381Ce5) it2.next();
                            String tagString = c2239381Ce5.LIZ;
                            Integer num = c2239381Ce5.LIZIZ;
                            Integer num2 = c2239381Ce5.LIZJ;
                            Intrinsics.checkNotNullParameter(tagString, "tagString");
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else {
                                iIntValue = R.layout.__res_0x7f0d1766;
                            }
                            View viewInflate = LayoutInflater.from(groupDuxTagsLayout.getContext()).inflate(iIntValue, (ViewGroup) null);
                            if (viewInflate instanceof DuxTagNew) {
                                materialButton = (MaterialButton) viewInflate;
                                if (materialButton != null) {
                                    materialButton.setFocusable(false);
                                    materialButton.setImportantForAccessibility(2);
                                    LayoutParamsExtKt.setLayoutGravity(materialButton, 21);
                                }
                            } else {
                                materialButton = null;
                            }
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            if (!z2) {
                                layoutParams.setMarginStart(groupDuxTagsLayout.a);
                            }
                            if (materialButton != null) {
                                materialButton.setText(tagString);
                            }
                            if (num != null) {
                                if (materialButton != null) {
                                    materialButton.setIconResource(num.intValue());
                                    materialButton.setIconSize(UExKt.LIZIZ(12));
                                    materialButton.measure(0, 0);
                                    measuredWidth = materialButton.getMeasuredWidth();
                                }
                                measuredWidth = 0;
                            } else if (materialButton != null) {
                                materialButton.measure(0, 0);
                                measuredWidth = materialButton.getMeasuredWidth();
                            } else {
                                measuredWidth = 0;
                            }
                            int marginStart = measuredWidth + layoutParams.getMarginStart();
                            if (materialButton != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(materialButton, new ACListenerS40S0100000_2(aCListenerS40S0100000_2, 2799));
                            }
                            if (marginStart < iDip2Px) {
                                groupDuxTagsLayout.addView(materialButton, layoutParams);
                            } else {
                                marginStart = 0;
                            }
                            iDip2Px -= marginStart;
                            z2 = false;
                        }
                    } else {
                        groupInviteAiViewHolder.e.setVisibility(8);
                    }
                    groupInviteAiViewHolder.i2();
                }
            }
        };
        this.adapter = r0;
        r0.setShowFooter(true);
        C2239371Ce4 c2239371Ce4 = this.adapter;
        if (c2239371Ce4 != null) {
            c2239371Ce4.setShowFooter(false);
        }
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        RecyclerView recyclerView3 = getRecyclerView();
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05ST
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount() - 1;
                    } else {
                        itemCount = -1;
                    }
                    if (childAdapterPosition == itemCount) {
                        outRect.bottom = UnitUtils.dp2px(40.0d);
                    }
                }
            });
        }
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        dmtDefaultView.onColorModeChange(1);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.placeHolderDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840bf));
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2739));
        dmtDefaultView.setStatus(builder.build());
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
            builder2.LIZLLL(R.drawable.__res_0x7f0840be);
            builder2.title(R.string.__res_0x7f114379);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder2.build());
            builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
            statusView.setBuilder(builderCreateDefaultBuilder);
        }
        DmtStatusView statusView2 = getStatusView();
        if (statusView2 != null) {
            statusView2.setForceLightTheme(Boolean.TRUE);
        }
        LinearLayout contentLayout = getContentLayout();
        if (contentLayout != null) {
            contentLayout.setVisibility(0);
        }
    }

    public final void inviteGroupBots() {
        int size;
        ArrayList arrayList;
        long j;
        String str = C1848800y6N.LIZ;
        String str2 = this.conversationId;
        String str3 = this.enterFrom;
        String str4 = this.enterMethod;
        List<String> value = getViewModel().c.getValue();
        if (value != null) {
            size = value.size();
        } else {
            size = 0;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str2);
        c1849320y7D.LJJIFFI("enter_from", str3);
        c1849320y7D.LJJIFFI("enter_method", str4);
        c1849320y7D.LJIL(size, "invite_cnt");
        C1866710yZG.LJFF("click_invite_group_ai", c1849320y7D.builder());
        getViewModel().e.setValue(6);
        List<String> value2 = getViewModel().c.getValue();
        if (value2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value2, 10));
            Iterator<T> it = value2.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
            }
        } else {
            arrayList = null;
        }
        String str5 = this.conversationId;
        if (str5 != null) {
            j = Long.parseLong(str5);
        } else {
            j = 0;
        }
        C398040FcN.LIZ(str5, Long.valueOf(j), arrayList, new IRequestListener2<List<? extends ChatBot>>() { // from class: X.1Ce3
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFailure(com.bytedance.im.core.model.IMError r6) {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.im.sdk.group.ai.invite.GroupInviteAiPanelDialog r0 = r5.a
                    X.1Cdy r0 = r0.getViewModel()
                    androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r0.e
                    r0 = 7
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r1.setValue(r0)
                    r1 = 0
                    if (r6 == 0) goto L17
                    java.lang.String r1 = r6.getCheckMsg()     // Catch: java.lang.Exception -> L3a
                L17:
                    java.lang.Class<com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo> r0 = com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo.class
                    java.lang.Object r2 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r0, r1)     // Catch: java.lang.Exception -> L3a
                    com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo r2 = (com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo) r2     // Catch: java.lang.Exception -> L3a
                    if (r2 == 0) goto L46
                    java.lang.Integer r0 = r2.getStatusCode()
                    if (r0 == 0) goto L54
                    int r1 = r0.intValue()
                    r0 = 7703(0x1e17, float:1.0794E-41)
                    if (r1 != r0) goto L54
                    com.ss.android.ugc.aweme.im.sdk.group.ai.invite.GroupInviteAiPanelDialog r0 = r5.a
                    r0.showGroupInviteBotsReviewTips()
                    com.ss.android.ugc.aweme.im.sdk.group.ai.invite.GroupInviteAiPanelDialog r0 = r5.a
                    r0.dismiss()
                    return
                L3a:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.i.sd.gr.ai.inv.GroupInviteAiPanelDialog$inviteGroupBots$1"
                    java.lang.String r0 = "ofai1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L46:
                    com.ss.android.ugc.aweme.im.sdk.group.ai.invite.GroupInviteAiPanelDialog r0 = r5.a
                    android.content.Context r1 = r0.getContext()
                    r0 = 2131838448(0x7f1145f0, float:1.931012E38)
                    java.lang.String r1 = r1.getString(r0)
                    goto L64
                L54:
                    java.lang.String r0 = r2.getStatusMsg()
                    if (r0 == 0) goto L46
                    int r0 = r0.length()
                    if (r0 <= 0) goto L46
                    java.lang.String r1 = r2.getStatusMsg()
                L64:
                    com.ss.android.ugc.aweme.im.sdk.group.ai.invite.GroupInviteAiPanelDialog r0 = r5.a
                    android.content.Context r0 = r0.getContext()
                    com.bytedance.dux.toast.DuxToast.showText(r0, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2239361Ce3.onFailure(com.bytedance.im.core.model.IMError):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
            @Override // com.bytedance.im.core.client.callback.IRequestListener2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccessWithInfo(java.util.List<? extends com.bytedance.im.core.model.ChatBot> r10, com.bytedance.im.core.model.IMError r11) {
                /*
                    Method dump skipped, instructions count: 260
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2239361Ce3.onSuccessWithInfo(java.lang.Object, com.bytedance.im.core.model.IMError):void");
            }
        }, null);
    }

    public final void updateInviteBtn() {
        int size;
        String string;
        boolean z;
        List<String> value = getViewModel().c.getValue();
        if (value != null) {
            size = value.size();
        } else {
            size = 0;
        }
        DuxTextView inviteBtn = getInviteBtn();
        if (inviteBtn != null) {
            if (size >= 1) {
                z = true;
            } else {
                z = false;
            }
            inviteBtn.setEnabled(z);
        }
        DuxTextView inviteBtn2 = getInviteBtn();
        if (inviteBtn2 != null && inviteBtn2.isEnabled()) {
            DuxTextView inviteBtn3 = getInviteBtn();
            if (inviteBtn3 != null) {
                inviteBtn3.setBackgroundResource(R.drawable.im_group_invite_enable_btn_bg_light);
            }
            DuxTextView inviteBtn4 = getInviteBtn();
            if (inviteBtn4 != null) {
                inviteBtn4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
            }
        } else {
            DuxTextView inviteBtn5 = getInviteBtn();
            if (inviteBtn5 != null) {
                inviteBtn5.setBackgroundResource(R.drawable.im_group_invite_unenable_btn_bg_light);
            }
            DuxTextView inviteBtn6 = getInviteBtn();
            if (inviteBtn6 != null) {
                inviteBtn6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ea8));
            }
        }
        DuxTextView inviteBtn7 = getInviteBtn();
        if (inviteBtn7 != null) {
            if (size >= 1) {
                string = getContext().getString(R.string.__res_0x7f11433e, Integer.valueOf(size));
            } else {
                string = getContext().getString(R.string.__res_0x7f11433d);
            }
            inviteBtn7.setText(string);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupInviteAiPanelDialog(Context context) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        this.contentLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 232));
        this.warningLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 237));
        this.recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 234));
        this.inviteBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 233));
        this.statusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 235));
        this.viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(context, 236));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BottomSheetBehavior.from(getBottomSheetView()).setPeekHeight(ScreenUtils.getScreenHeight(getContext()));
        initViewModel();
        initListener();
        updateInviteBtn();
        String str = C1848800y6N.LIZ;
        String str2 = this.conversationId;
        String str3 = this.enterFrom;
        String str4 = this.enterMethod;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str2);
        c1849320y7D.LJJIFFI("enter_from", str3);
        c1849320y7D.LJJIFFI("enter_method", str4);
        C1866710yZG.LJFF("enter_invite_group_ai_list", c1849320y7D.builder());
    }

    public final void initData(String str, String str2, String str3) {
        if (str == null) {
            str = "";
        }
        this.conversationId = str;
        this.enterFrom = str2;
        if (str3 == null) {
            str3 = "";
        }
        this.enterMethod = str3;
    }
}
