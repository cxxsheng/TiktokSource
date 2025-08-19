package com.ss.android.ugc.aweme.im.business.group.fansgroup.view;

import X.C0FEA;
import X.C0FF8;
import X.C1320204zN;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1753330vcO;
import X.C1753410vcW;
import X.C1831510xeU;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20550915My;
import X.C20848916bU;
import X.C2294691El6;
import X.C553540Lgb;
import X.C559630LqQ;
import X.C574510MYk;
import X.InterfaceC2294701El7;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import Y.ATListenerS647S0100000_42;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.im.infra.view.SmartAvatarBorderView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMBlueLinkExp;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.view.GroupAnnouncementDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.api.LiveAdvancedNoticeApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.SubscribeInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.WebcastAnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveAdvancedNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.model.GroupAnnouncementExtra;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import defpackage.v2;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GroupAnnouncementDialog extends BaseBottomShareDialog implements InterfaceC2294701El7 {
    public static final C1753410vcW Companion = new Object() { // from class: X.0vcW
    };
    public RichTextSpanInterceptNoTextView announcementContent;
    public ImageView close;
    public ImageView confirmIv;
    public LinearLayout confirmLayout;
    public DuxTextView confirmTv;
    public FrameLayout contentLayout;
    public final String conversationId;
    public final int dialogType;
    public final Lazy groupAnnouncementViewModel$delegate;
    public boolean isShowPopWindow;
    public boolean isSupportIMText;
    public WebcastAnnouncementInfo liveInfo;
    public TextSelectHelper mTextSelectHelper;
    public AvatarImageView publisherAvatar;
    public DuxTextView publisherName;
    public ConstraintLayout rootLayout;
    public LinearLayout scrollCcontentLinearLayout;
    public BottomSheetScrollView scrollView;
    public final Lazy selectableTextViewModel$delegate;
    public DuxTextView settingTime;
    public String showContent;
    public ConstraintLayout subscriberAvatarList;
    public DuxTextView subscriberCount;
    public ConstraintLayout subscriberLayout;
    public DuxTextView titleTv;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1885;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final int getDialogType() {
        return this.dialogType;
    }

    /* renamed from: com.ss.android.ugc.aweme.im.business.group.fansgroup.view.GroupAnnouncementDialog$initView$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass2(Object obj) {
            super(0, obj, GroupAnnouncementDialog.class, "canVerticalScroll", "canVerticalScroll()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((GroupAnnouncementDialog) this.receiver).canVerticalScroll());
        }
    }

    private final C1753330vcO getGroupAnnouncementViewModel() {
        return (C1753330vcO) this.groupAnnouncementViewModel$delegate.getValue();
    }

    private final String getPushOpenType() {
        return PlatformAbility.LIZIZ.getLive().LJIIIIZZ();
    }

    public final SelectableTextViewModel getSelectableTextViewModel() {
        return (SelectableTextViewModel) this.selectableTextViewModel$delegate.getValue();
    }

    public final boolean canVerticalScroll() {
        int measuredHeight;
        int measuredHeight2;
        LinearLayout linearLayout = this.scrollCcontentLinearLayout;
        if (linearLayout != null) {
            measuredHeight = linearLayout.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        BottomSheetScrollView bottomSheetScrollView = this.scrollView;
        if (bottomSheetScrollView != null) {
            measuredHeight2 = bottomSheetScrollView.getMeasuredHeight();
        } else {
            measuredHeight2 = 0;
        }
        if (measuredHeight <= measuredHeight2) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        WebcastAnnouncementInfo webcastAnnouncementInfo = this.liveInfo;
        if (webcastAnnouncementInfo != null && webcastAnnouncementInfo.getMsgId() != 0 && this.dialogType == 1) {
            EventBusWrapper.post(new C20550915My(webcastAnnouncementInfo));
        }
        if (this.dialogType == 1) {
            getGroupAnnouncementViewModel().Zk1();
        }
    }

    @Override // X.InterfaceC2294701El7
    public C2294691El6 getPositionLimit() {
        int[] iArr = new int[2];
        DuxTextView duxTextView = this.titleTv;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(duxTextView, iArr);
        }
        int iDp2px = iArr[1] + UnitUtils.dp2px(50.0d);
        LinearLayout linearLayout = this.confirmLayout;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(linearLayout, iArr);
        }
        return new C2294691El6(iDp2px, iArr[1] - UnitUtils.dp2px(20.0d));
    }

    private final void initLiveAnnouncementView() {
        String string;
        ConversationCoreInfo coreInfo;
        this.liveInfo = getGroupAnnouncementViewModel().c;
        DuxTextView duxTextView = this.titleTv;
        if (duxTextView != null) {
            duxTextView.setText(C0FEA.LIZ(R.string.__res_0x7f1143bd));
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        C0FF8 c0ff8 = new C0FF8();
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            string = Long.valueOf(coreInfo.getOwner()).toString();
        } else {
            string = null;
        }
        c0ff8.LIZ.LIZ = string;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "GroupAnnouncementDialog-initLiveAnnouncementView";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS926S0100000_42(this, 251));
        DuxTextView duxTextView2 = this.settingTime;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
        ImageView imageView = this.confirmIv;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        DuxTextView duxTextView3 = this.confirmTv;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(0);
        }
        updateLiveAnnouncementInfo(this.liveInfo);
        LinearLayout linearLayout = this.confirmLayout;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS45S0100000_8(this, 20));
        }
    }

    private final void logShowBanner() {
        Long lValueOf;
        String str;
        ConversationCoreInfo coreInfo;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            lValueOf = Long.valueOf(coreInfo.getOwner());
        } else {
            lValueOf = null;
        }
        String ownerId = String.valueOf(lValueOf);
        String conversationId = this.conversationId;
        String groupType = ConversationExtKt.LJJJLZIJ(conversationLJII);
        if (this.dialogType == 0) {
            str = "group_notice";
        } else {
            str = "live_notice";
        }
        String str2 = C1848800y6N.LIZ;
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("owner_id", ownerId);
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("group_type", groupType);
        c1849320y7D.LJJIFFI("type", str);
        C1866710yZG.LJFF("show_group_notice_banner_dialog", c1849320y7D.builder());
    }

    private final void initGroupAnnouncementView() {
        ConversationCoreInfo coreInfo;
        Pair pair;
        DuxTextView duxTextView = this.titleTv;
        if (duxTextView != null) {
            duxTextView.setText(C0FEA.LIZ(R.string.__res_0x7f113cb9));
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            CommonLinkCardContent commonLinkCardContentLJJIZ = ConversationExtKt.LJJIZ(conversationLJII);
            if (IMBlueLinkExp.LIZ()) {
                pair = TuplesKt.to(Integer.valueOf(R.color.__res_0x7f060f02), Boolean.FALSE);
            } else {
                pair = TuplesKt.to(Integer.valueOf(R.color.TextPrimary), Boolean.TRUE);
            }
            int iIntValue = ((Number) pair.getFirst()).intValue();
            boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
            if (commonLinkCardContentLJJIZ != null) {
                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.announcementContent;
                if (richTextSpanInterceptNoTextView != null) {
                    C574510MYk.LIZ(richTextSpanInterceptNoTextView, commonLinkCardContentLJJIZ, null, zBooleanValue, iIntValue);
                }
            } else {
                setText(C20848916bU.LJIIJ(new TextView(getContext()), coreInfo.getNotice(), coreInfo.getConversationId(), iIntValue, zBooleanValue));
            }
            GroupAnnouncementExtra groupAnnouncementExtraLIZIZ = C553540Lgb.LIZIZ(conversationLJII);
            if (groupAnnouncementExtraLIZIZ != null && groupAnnouncementExtraLIZIZ.isValid()) {
                updatePublishTime(String.valueOf(groupAnnouncementExtraLIZIZ.getUpdateTime()));
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = groupAnnouncementExtraLIZIZ.getUpdateUserId();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "GroupAnnouncementDialog-initGroupAnnouncementView";
                IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS926S0100000_42(this, 250));
            } else {
                updatePublisherUserInfo(null);
            }
        }
        ConstraintLayout constraintLayout = this.subscriberLayout;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ImageView imageView = this.confirmIv;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        DuxTextView duxTextView2 = this.confirmTv;
        if (duxTextView2 != null) {
            duxTextView2.setText(C0FEA.LIZ(R.string.__res_0x7f111305));
        }
        DuxTextView duxTextView3 = this.confirmTv;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(0);
        }
        LinearLayout linearLayout = this.confirmLayout;
        if (linearLayout != null) {
            linearLayout.setBackground(ResUtilKt.getDrawable(R.drawable.im_bg_group_announcement_button_comfirm));
        }
        LinearLayout linearLayout2 = this.confirmLayout;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS40S0100000_2(this, 2485));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        this.rootLayout = (ConstraintLayout) findViewById(R.id.root_layout);
        this.titleTv = (DuxTextView) findViewById(R.id.title);
        this.close = (ImageView) findViewById(R.id.close);
        this.scrollView = (BottomSheetScrollView) findViewById(R.id.content_layout);
        this.scrollCcontentLinearLayout = (LinearLayout) findViewById(R.id.e4z);
        this.publisherAvatar = (AvatarImageView) findViewById(R.id.u7n);
        this.publisherName = (DuxTextView) findViewById(R.id.u7p);
        this.settingTime = (DuxTextView) findViewById(R.id.xy__res_0x7f0a9c73);
        this.announcementContent = (RichTextSpanInterceptNoTextView) findViewById(R.id.content);
        this.contentLayout = (FrameLayout) findViewById(R.id.a0j);
        this.subscriberLayout = (ConstraintLayout) findViewById(R.id.ze__res_0x7f0aa5ec);
        this.subscriberAvatarList = (ConstraintLayout) findViewById(R.id.ze__res_0x7f0aa5ed);
        this.subscriberCount = (DuxTextView) findViewById(R.id.ze_);
        this.confirmLayout = (LinearLayout) findViewById(R.id.ew0);
        this.confirmIv = (ImageView) findViewById(R.id.ewz);
        this.confirmTv = (DuxTextView) findViewById(R.id.edp);
        ImageView imageView = this.close;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2486));
        }
        BottomSheetScrollView bottomSheetScrollView = this.scrollView;
        if (bottomSheetScrollView != null) {
            bottomSheetScrollView.setListener(new AnonymousClass2(this));
        }
        BottomSheetScrollView bottomSheetScrollView2 = this.scrollView;
        if (bottomSheetScrollView2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(bottomSheetScrollView2, new ATListenerS647S0100000_42(this, 4));
        }
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.announcementContent;
        if (richTextSpanInterceptNoTextView != null) {
            richTextSpanInterceptNoTextView.setTextSize(14.0f);
        }
        FrameLayout frameLayout = this.contentLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new ATListenerS647S0100000_42(this, 5));
        }
        FrameLayout frameLayout2 = this.contentLayout;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(frameLayout2, new View.OnLongClickListener() { // from class: X.16bz
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC20852016bz.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC20852016bz viewOnLongClickListenerC20852016bz, View view) {
                    CharSequence text;
                    int i;
                    WindowManager.LayoutParams attributes;
                    String simpleName;
                    String string = null;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC20852016bz.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.gr.fan.v.GroupAnnouncementDialog$initView$6", "com_ss_android_ugc_aweme_im_business_group_fansgroup_view_GroupAnnouncementDialog$initView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    GroupAnnouncementDialog groupAnnouncementDialog = viewOnLongClickListenerC20852016bz.a;
                    if (groupAnnouncementDialog.mTextSelectHelper == null) {
                        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = groupAnnouncementDialog.announcementContent;
                        if (richTextSpanInterceptNoTextView2 != null) {
                            TextSelectHelper.Builder builder = new TextSelectHelper.Builder(richTextSpanInterceptNoTextView2);
                            builder.setCursorHandleSize(UnitUtils.dp2px(15.0d));
                            builder.setCursorHandleColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(richTextSpanInterceptNoTextView2.getContext(), R.color.__res_0x7f061101));
                            builder.setSelectedColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(richTextSpanInterceptNoTextView2.getContext(), R.color.__res_0x7f060f38));
                            int screenHeight = UIUtils.getScreenHeight(richTextSpanInterceptNoTextView2.getContext());
                            Window window = groupAnnouncementDialog.getWindow();
                            if (window != null && (attributes = window.getAttributes()) != null) {
                                i = attributes.height;
                            } else {
                                i = 0;
                            }
                            builder.LJ = (screenHeight - i) + UIUtils.getStatusBarHeight(richTextSpanInterceptNoTextView2.getContext());
                            groupAnnouncementDialog.mTextSelectHelper = builder.apply();
                        }
                        final GroupAnnouncementDialog groupAnnouncementDialog2 = viewOnLongClickListenerC20852016bz.a;
                        TextSelectHelper textSelectHelper = groupAnnouncementDialog2.mTextSelectHelper;
                        if (textSelectHelper != null) {
                            textSelectHelper.setSelectListener(new TextSelectHelper.OnSelectListener() { // from class: X.16c0
                                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper.OnSelectListener
                                public final void onSelectCancel() {
                                    groupAnnouncementDialog2.getSelectableTextViewModel().hideSelection();
                                }

                                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper.OnSelectListener
                                public final void onTextSelected(TextSelectHelper.SelectedTextInfo selectedTextInfo, int i2, int i3) {
                                    Intrinsics.checkNotNullParameter(selectedTextInfo, "selectedTextInfo");
                                    GroupAnnouncementDialog groupAnnouncementDialog3 = groupAnnouncementDialog2;
                                    DuxTextView duxTextView = groupAnnouncementDialog3.titleTv;
                                    if (duxTextView != null) {
                                        groupAnnouncementDialog3.show(duxTextView, selectedTextInfo.subSequence.toString(), true, i2, i3);
                                    }
                                }
                            });
                        }
                        GroupAnnouncementDialog groupAnnouncementDialog3 = viewOnLongClickListenerC20852016bz.a;
                        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = groupAnnouncementDialog3.announcementContent;
                        if (richTextSpanInterceptNoTextView3 != null) {
                            TextSelectHelper textSelectHelper2 = groupAnnouncementDialog3.mTextSelectHelper;
                            if (richTextSpanInterceptNoTextView3.d == null) {
                                richTextSpanInterceptNoTextView3.d = new C2234771CSa(richTextSpanInterceptNoTextView3, textSelectHelper2);
                            }
                        }
                    }
                    GroupAnnouncementDialog groupAnnouncementDialog4 = viewOnLongClickListenerC20852016bz.a;
                    TextSelectHelper textSelectHelper3 = groupAnnouncementDialog4.mTextSelectHelper;
                    if (textSelectHelper3 != null) {
                        textSelectHelper3.LJIIJJI = groupAnnouncementDialog4;
                        textSelectHelper3.show();
                    }
                    GroupAnnouncementDialog groupAnnouncementDialog5 = viewOnLongClickListenerC20852016bz.a;
                    Intrinsics.checkNotNull(view);
                    RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView4 = viewOnLongClickListenerC20852016bz.a.announcementContent;
                    if (richTextSpanInterceptNoTextView4 != null && (text = richTextSpanInterceptNoTextView4.getText()) != null) {
                        string = text.toString();
                    }
                    groupAnnouncementDialog5.show(view, string, true, 0, 0);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        getSelectableTextViewModel().getHideSelectionLiveData().observe(getMLifecycleOwner(), new C1320204zN(new ALambdaS926S0100000_42(this, 252)));
        getSelectableTextViewModel().b.observe(getMLifecycleOwner(), new C1320204zN(new ALambdaS926S0100000_42(this, 253)));
        if (this.dialogType == 0) {
            initGroupAnnouncementView();
        } else {
            initLiveAnnouncementView();
        }
        logShowBanner();
        mobLiveAnnounceCardEvent("livesdk_live_announce_card_show");
    }

    private final void setText(SpannableString spannableString) {
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.announcementContent;
        if (richTextSpanInterceptNoTextView != null) {
            richTextSpanInterceptNoTextView.setText(spannableString);
        }
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.announcementContent;
        if (richTextSpanInterceptNoTextView2 != null) {
            richTextSpanInterceptNoTextView2.requestLayout();
        }
    }

    private final String addTimeZero(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public final void logClickBanner(String str) {
        Long lValueOf;
        String str2;
        ConversationCoreInfo coreInfo;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            lValueOf = Long.valueOf(coreInfo.getOwner());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        String str3 = this.conversationId;
        String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
        if (this.dialogType == 0) {
            str2 = "group_notice";
        } else {
            str2 = "live_notice";
        }
        C1848800y6N.LJJI(strValueOf, str3, strLJJJLZIJ, str2, str);
    }

    public final void updatePublisherUserInfo(IMUser iMUser) {
        if (iMUser != null) {
            ImFrescoHelper.LIZ(this.publisherAvatar, iMUser.getAvatarThumb(), "GroupAnnouncementDialog");
            DuxTextView duxTextView = this.publisherName;
            if (duxTextView != null) {
                duxTextView.setText(C1729700v0H.LJIILIIL(iMUser));
            }
        }
        DuxTextView duxTextView2 = this.publisherName;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
        AvatarImageView avatarImageView = this.publisherAvatar;
        if (avatarImageView != null) {
            avatarImageView.setVisibility(0);
        }
    }

    private final void updatePublishTime(String str) {
        if (str != null) {
            try {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(Long.parseLong(str) * 1000);
                DuxTextView duxTextView = this.settingTime;
                if (duxTextView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(calendar.get(1));
                    sb.append((char) 24180);
                    sb.append(calendar.get(2) + 1);
                    sb.append((char) 26376);
                    sb.append(calendar.get(5));
                    sb.append("日 ");
                    sb.append(calendar.get(11));
                    sb.append(':');
                    sb.append(addTimeZero(calendar.get(12)));
                    duxTextView.setText(StringBuilderCache.release(sb));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.gr.fan.v.gro16", "upubti", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        DuxTextView duxTextView2 = this.settingTime;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
    }

    public final void requestSubscribeLiving(final boolean z) throws NumberFormatException {
        String str;
        long jLongValue;
        WebcastAnnouncementInfo webcastAnnouncementInfo;
        Long announcementId;
        if (z) {
            str = "reserve";
        } else {
            str = "cancel";
        }
        logClickBanner(str);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII == null) {
            return;
        }
        LiveAdvancedNoticeApi.LIZ.getClass();
        long msgId = 0;
        if (LiveAdvancedNoticeApi.Companion.LIZIZ() && (webcastAnnouncementInfo = this.liveInfo) != null && (announcementId = webcastAnnouncementInfo.getAnnouncementId()) != null) {
            jLongValue = announcementId.longValue();
        } else {
            jLongValue = 0;
        }
        LiveAdvancedNoticeApi liveAdvancedNoticeApiLIZ = LiveAdvancedNoticeApi.Companion.LIZ();
        long j = Long.parseLong(this.conversationId);
        WebcastAnnouncementInfo webcastAnnouncementInfo2 = this.liveInfo;
        if (webcastAnnouncementInfo2 != null) {
            msgId = webcastAnnouncementInfo2.getMsgId();
        }
        C1831510xeU.LIZJ(liveAdvancedNoticeApiLIZ.subscribeLive(j, z ? 1 : 0, msgId, conversationLJII.getConversationShortId(), jLongValue), new ApiObserver<BaseResponse>() { // from class: X.16bu
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                C1745020vOz.LJIIIIZZ(this.d.getContext(), this.d.getContext().getString(R.string.__res_0x7f114529), 0, 12);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestSubscribeLiving onError:");
                sb.append(e);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(BaseResponse baseResponse) {
                String strLIZ;
                Unit unit;
                int iIntValue;
                Integer subscribeCount;
                int iIntValue2;
                Integer subscribeCount2;
                BaseResponse baseResponse2 = baseResponse;
                if (baseResponse2 != null && baseResponse2.status_code == 0 && 1 != 0) {
                    boolean z2 = z;
                    GroupAnnouncementDialog groupAnnouncementDialog = this.d;
                    if (z2) {
                        C1745020vOz.LJII(groupAnnouncementDialog.getContext(), R.string.__res_0x7f1143ed, 0, 12);
                        WebcastAnnouncementInfo webcastAnnouncementInfo3 = groupAnnouncementDialog.liveInfo;
                        if (webcastAnnouncementInfo3 != null) {
                            SubscribeInfo subscribeInfo = webcastAnnouncementInfo3.getSubscribeInfo();
                            if (subscribeInfo != null) {
                                subscribeInfo.setSubscribeStatus(1);
                            }
                            SubscribeInfo subscribeInfo2 = webcastAnnouncementInfo3.getSubscribeInfo();
                            if (subscribeInfo2 != null) {
                                SubscribeInfo subscribeInfo3 = webcastAnnouncementInfo3.getSubscribeInfo();
                                if (subscribeInfo3 != null && (subscribeCount2 = subscribeInfo3.getSubscribeCount()) != null) {
                                    iIntValue2 = subscribeCount2.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                subscribeInfo2.setSubscribeCount(Integer.valueOf(iIntValue2 + 1));
                            }
                            C20847116bC.LIZJ(webcastAnnouncementInfo3.getSubscribeInfo());
                            groupAnnouncementDialog.updateLiveAnnouncementInfo(webcastAnnouncementInfo3);
                        }
                        groupAnnouncementDialog.mobLiveAnnounceCardEvent("livesdk_live_announce_card_click_success");
                        unit = Unit.INSTANCE;
                    } else {
                        WebcastAnnouncementInfo webcastAnnouncementInfo4 = groupAnnouncementDialog.liveInfo;
                        if (webcastAnnouncementInfo4 != null) {
                            SubscribeInfo subscribeInfo4 = webcastAnnouncementInfo4.getSubscribeInfo();
                            if (subscribeInfo4 != null) {
                                subscribeInfo4.setSubscribeStatus(0);
                            }
                            SubscribeInfo subscribeInfo5 = webcastAnnouncementInfo4.getSubscribeInfo();
                            if (subscribeInfo5 != null) {
                                SubscribeInfo subscribeInfo6 = webcastAnnouncementInfo4.getSubscribeInfo();
                                if (subscribeInfo6 != null && (subscribeCount = subscribeInfo6.getSubscribeCount()) != null) {
                                    iIntValue = subscribeCount.intValue();
                                } else {
                                    iIntValue = 1;
                                }
                                subscribeInfo5.setSubscribeCount(Integer.valueOf(iIntValue - 1));
                            }
                            C20847116bC.LIZIZ(webcastAnnouncementInfo4.getSubscribeInfo());
                            groupAnnouncementDialog.updateLiveAnnouncementInfo(webcastAnnouncementInfo4);
                            unit = Unit.INSTANCE;
                        }
                    }
                    if (unit != null) {
                        return;
                    }
                }
                GroupAnnouncementDialog groupAnnouncementDialog2 = this.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestSubscribeLiving:");
                sb.append(baseResponse2);
                IMLog.i(StringBuilderCache.release(sb));
                Context context = groupAnnouncementDialog2.getContext();
                if (baseResponse2 == null || (strLIZ = baseResponse2.status_msg) == null) {
                    strLIZ = C0FEA.LIZ(R.string.__res_0x7f114529);
                }
                C1745020vOz.LJIIIIZZ(context, strLIZ, 0, 12);
            }
        }, null);
    }

    private final void updateSubscriberButtonStatus(boolean z) {
        DuxTextView duxTextView = this.confirmTv;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
            LinearLayout linearLayout = this.confirmLayout;
            if (linearLayout != null) {
                linearLayout.setSelected(z);
            }
        }
        if (z) {
            LinearLayout linearLayout2 = this.confirmLayout;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(ResUtilKt.getDrawable(R.drawable.im_bg_group_announcement_button_comfirm));
            }
            DuxTextView duxTextView2 = this.confirmTv;
            if (duxTextView2 != null) {
                duxTextView2.setText(C0FEA.LIZ(R.string.__res_0x7f114285));
            }
            DuxTextView duxTextView3 = this.confirmTv;
            if (duxTextView3 != null) {
                duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.ConstTextInverse));
            }
            ImageView imageView = this.confirmIv;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.im_icon_group_announcement_like_confirm);
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = this.confirmLayout;
        if (linearLayout3 != null) {
            linearLayout3.setBackground(ResUtilKt.getDrawable(R.drawable.im_bg_group_announcement_button_already));
        }
        DuxTextView duxTextView4 = this.confirmTv;
        if (duxTextView4 != null) {
            duxTextView4.setText(C0FEA.LIZ(R.string.__res_0x7f114283));
        }
        DuxTextView duxTextView5 = this.confirmTv;
        if (duxTextView5 != null) {
            duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060187));
        }
        ImageView imageView2 = this.confirmIv;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImageResource(R.drawable.im_ic_already_want_to_see);
    }

    public final void mobLiveAnnounceCardEvent(String str) {
        long owner;
        String str2;
        Long announcementId;
        SubscribeInfo subscribeInfo;
        Integer subscribeStatus;
        ConversationCoreInfo coreInfo;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            owner = coreInfo.getOwner();
        } else {
            owner = 0;
        }
        String str3 = "0";
        if (!TextUtils.equals(PlatformAbility.LIZIZ.getAccount().getCurUserId(), String.valueOf(owner))) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        WebcastAnnouncementInfo webcastAnnouncementInfo = this.liveInfo;
        if (webcastAnnouncementInfo != null && (subscribeInfo = webcastAnnouncementInfo.getSubscribeInfo()) != null && (subscribeStatus = subscribeInfo.getSubscribeStatus()) != null && subscribeStatus.intValue() == 0) {
            str3 = ProfileManager.VERSION;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("anchor_id", String.valueOf(owner));
        c1849320y7D.LJJIFFI("enter_from_merge", "chat");
        c1849320y7D.LJJIFFI("enter_method", "fans_group");
        WebcastAnnouncementInfo webcastAnnouncementInfo2 = this.liveInfo;
        if (webcastAnnouncementInfo2 != null) {
            announcementId = webcastAnnouncementInfo2.getAnnouncementId();
        } else {
            announcementId = null;
        }
        c1849320y7D.LJI(announcementId, "appointment_id");
        c1849320y7D.LJJIFFI("push_open_type", getPushOpenType());
        c1849320y7D.LJJIFFI("is_anchor", str2);
        c1849320y7D.LJJIFFI("is_able_click", str3);
        try {
            c1849320y7D.LJJIFFI("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("event_author_id", owner)))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.gr.fan.v.gro16", "mlivann1care", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    public final void updateLiveAnnouncementInfo(WebcastAnnouncementInfo webcastAnnouncementInfo) {
        Pair pair;
        Integer subscribeStatus;
        if (webcastAnnouncementInfo != null) {
            boolean z = false;
            if (IMBlueLinkExp.LIZ()) {
                pair = TuplesKt.to(Integer.valueOf(R.color.__res_0x7f060f02), Boolean.FALSE);
            } else {
                pair = TuplesKt.to(0, Boolean.TRUE);
            }
            SpannableString spannableStringLJIIJ = C20848916bU.LJIIJ(new TextView(getContext()), webcastAnnouncementInfo.getContent(), this.conversationId, ((Number) pair.getFirst()).intValue(), ((Boolean) pair.getSecond()).booleanValue());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("直播时间：");
            sb.append(LiveAdvancedNoticeContent.Companion.toDisplayTime(webcastAnnouncementInfo.getScheduleTime()));
            sb.append('\n');
            sb.append((Object) spannableStringLJIIJ);
            setText(new SpannableString(StringBuilderCache.release(sb)));
            updateSubscriberInfo(webcastAnnouncementInfo.getSubscribeInfo());
            SubscribeInfo subscribeInfo = webcastAnnouncementInfo.getSubscribeInfo();
            if (subscribeInfo != null && (subscribeStatus = subscribeInfo.getSubscribeStatus()) != null && subscribeStatus.intValue() == 0) {
                z = true;
            }
            updateSubscriberButtonStatus(z);
        }
    }

    private final void updateSubscriberInfo(SubscribeInfo subscribeInfo) {
        boolean z;
        int size;
        int size2;
        List listReversed;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        int iIntValue;
        if (subscribeInfo == null) {
            return;
        }
        DuxTextView duxTextView = this.subscriberCount;
        if (duxTextView != null) {
            StringBuilder sb = StringBuilderCache.get();
            Integer subscribeCount = subscribeInfo.getSubscribeCount();
            if (subscribeCount != null) {
                iIntValue = subscribeCount.intValue();
            } else {
                iIntValue = 0;
            }
            sb.append(iIntValue);
            sb.append(" 人想看");
            duxTextView.setText(StringBuilderCache.release(sb));
        }
        Integer subscribeCount2 = subscribeInfo.getSubscribeCount();
        if (subscribeCount2 != null && subscribeCount2.intValue() == 0) {
            IMViewExtKt.LIZJ(this.subscriberCount, 0);
        } else {
            IMViewExtKt.LIZJ(this.subscriberCount, UExKt.LIZIZ(6));
        }
        List<String> localAvatarUrl = subscribeInfo.getLocalAvatarUrl();
        if (localAvatarUrl != null && !localAvatarUrl.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ConstraintLayout constraintLayout = this.subscriberAvatarList;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = this.subscriberAvatarList;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.subscriberAvatarList;
        if (constraintLayout3 == null) {
            return;
        }
        Intrinsics.checkNotNull(constraintLayout3);
        int childCount = constraintLayout3.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ConstraintLayout constraintLayout4 = this.subscriberAvatarList;
            if (constraintLayout4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(constraintLayout4, i)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
            }
        }
        List<String> localAvatarUrl2 = subscribeInfo.getLocalAvatarUrl();
        if (localAvatarUrl2 == null) {
            return;
        }
        List<String> localAvatarUrl3 = subscribeInfo.getLocalAvatarUrl();
        if (localAvatarUrl3 != null) {
            size = localAvatarUrl3.size();
        } else {
            size = 0;
        }
        ConstraintLayout constraintLayout5 = this.subscriberAvatarList;
        Intrinsics.checkNotNull(constraintLayout5);
        if (size >= constraintLayout5.getChildCount()) {
            ConstraintLayout constraintLayout6 = this.subscriberAvatarList;
            Intrinsics.checkNotNull(constraintLayout6);
            size2 = constraintLayout6.getChildCount();
        } else {
            List<String> localAvatarUrl4 = subscribeInfo.getLocalAvatarUrl();
            if (localAvatarUrl4 != null) {
                size2 = localAvatarUrl4.size();
            } else {
                size2 = 0;
            }
        }
        List<String> listSubList = localAvatarUrl2.subList(0, size2);
        if (listSubList == null || (listReversed = CollectionsKt___CollectionsKt.reversed(listSubList)) == null) {
            return;
        }
        int i2 = 0;
        for (Object obj : listReversed) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            ConstraintLayout constraintLayout7 = this.subscriberAvatarList;
            SmartAvatarBorderView smartAvatarBorderView = null;
            if (constraintLayout7 != null) {
                callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(constraintLayout7, i2);
            } else {
                callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            if ((callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof SmartAvatarBorderView) && (smartAvatarBorderView = (SmartAvatarBorderView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                smartAvatarBorderView.setVisibility(0);
                smartAvatarBorderView.setBorderWidth(2);
                smartAvatarBorderView.setBorderColor(R.color.__res_0x7f060114);
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartAvatarBorderView);
            frescoLoadParams.LIZLLL = str;
            frescoLoadParams.setCallerId("cause_GroupAnnouncementDialog");
            ImFrescoHelper.loadFresco(frescoLoadParams);
            i2 = i3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAnnouncementDialog(Context context, String conversationId, int i) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.conversationId = conversationId;
        this.dialogType = i;
        this.groupAnnouncementViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(context, 693));
        this.selectableTextViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(context, 451));
        this.showContent = "";
    }

    public final void show(View view, String str, boolean z, int i, int i2) {
        int measuredWidth;
        int measuredHeight;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        Intrinsics.checkNotNullParameter(view, "view");
        if (isShowing() && !this.isShowPopWindow) {
            PopupWindow popupWindowLIZIZ = Options.LIZIZ(view, str, "GroupAnnouncementDialog");
            this.isShowPopWindow = true;
            popupWindowLIZIZ.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.16bv
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    this.a.isShowPopWindow = false;
                }
            });
            int[] iArr = new int[2];
            DuxTextView duxTextView = this.titleTv;
            if (duxTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(duxTextView, iArr);
            }
            View contentView = popupWindowLIZIZ.getContentView();
            if (contentView != null) {
                contentView.requestLayout();
            }
            int i3 = iArr[0];
            DuxTextView duxTextView2 = this.titleTv;
            if (duxTextView2 != null) {
                measuredWidth = duxTextView2.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            int iDp2px = (i3 + (measuredWidth / 2)) - (UnitUtils.dp2px(60.0d) / 2);
            float f = iArr[1];
            DuxTextView duxTextView3 = this.titleTv;
            if (duxTextView3 != null) {
                measuredHeight = duxTextView3.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            float f2 = f + ((measuredHeight / 24.0f) * 98);
            BottomSheetScrollView bottomSheetScrollView = this.scrollView;
            if (bottomSheetScrollView != null) {
                iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(bottomSheetScrollView);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
            }
            int iMin = (int) ((f2 - Math.min(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, UnitUtils.dp2px(48.0d))) - UnitUtils.dp2px(75.0d));
            int[] iArr2 = new int[2];
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.announcementContent;
            if (richTextSpanInterceptNoTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(richTextSpanInterceptNoTextView, iArr2);
            }
            if (z && iArr2[1] + i > UnitUtils.dp2px(75.0d) + iMin) {
                iMin = ((i + iArr2[1]) - UnitUtils.dp2px(75.0d)) - UnitUtils.dp2px(10.0d);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindowLIZIZ, this.announcementContent, 0, iDp2px, iMin);
        }
    }
}
