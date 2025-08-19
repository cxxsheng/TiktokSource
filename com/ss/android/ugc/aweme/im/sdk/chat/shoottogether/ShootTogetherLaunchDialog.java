package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether;

import X.C0IOC;
import X.C0MG7;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2321691FnY;
import X.C558030Lnq;
import X.C558040Lnr;
import X.C559020LpR;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.ASListenerS0S0201000_13;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupPhotoModel;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootTogetherSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.PhotoDetailContentConfigModel;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.exview.AIPortraitView;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class ShootTogetherLaunchDialog extends BaseBottomDialogFragment implements C0IOC {
    public static final C558040Lnr Companion = new Object() { // from class: X.0Lnr
    };
    public final double PANEL_MAX_HEIGHT;
    public DuxTextView agreeTextView;
    public String aiPortraitModelId;
    public ImageView closeIv;
    public int convMemberCount;
    public RecyclerView effectList;
    public ShootTogetherPanelParam enterPanelParam;
    public boolean hasStartTogetherPage;
    public DuxButton invitePeopleBtn;
    public AIPortraitView loraPortraitView;
    public Conversation mConversation;
    public LinearLayout measureLayout;
    public int membercount;
    public ViewGroup rewardContainer;
    public C2321691FnY rewardTipView;
    public View rootView;
    public DuxTextView titleTv;
    public DuxButton uploadPhotoBtn;
    public EffectListAdapter effectListAdapter = new EffectListAdapter();
    public int recycleSpanCount = 2;

    private final int getRecyclerViewSpan() {
        return 2;
    }

    @Override // X.C0IOC
    public void handleMessage(Message message) {
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d184a;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        updateLoraAvatarView();
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void onBackPress() {
        super.onBackPress();
        mobEvent("click", "close", null, null, null);
    }

    public ShootTogetherLaunchDialog() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.PANEL_MAX_HEIGHT = (UIUtils.getScreenHeight(appContextManager.getApplicationContext()) + UIUtils.getStatusBarHeight(appContextManager.getApplicationContext())) * 0.9d;
    }

    private final void adaptTextSize() {
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            DuxButton duxButton = this.uploadPhotoBtn;
            DuxButton duxButton2 = null;
            if (duxButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadPhotoBtn");
                duxButton = null;
            }
            duxButton.setTextSize(12.0f);
            DuxButton duxButton3 = this.invitePeopleBtn;
            if (duxButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("invitePeopleBtn");
            } else {
                duxButton2 = duxButton3;
            }
            duxButton2.setTextSize(12.0f);
        }
    }

    private final void initRewardView() {
        String enterFrom;
        long conversationShortId;
        if (this.mConversation == null) {
            return;
        }
        ViewGroup viewGroup = this.rewardContainer;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardContainer");
            viewGroup = null;
        }
        ShootTogetherPanelParam shootTogetherPanelParam = this.enterPanelParam;
        if (shootTogetherPanelParam == null || (enterFrom = shootTogetherPanelParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        C2321691FnY c2321691FnY = new C2321691FnY(viewGroup, "group_photo", enterFrom);
        this.rewardTipView = c2321691FnY;
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            conversationShortId = conversation.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        c2321691FnY.LIZ(conversationShortId, null);
    }

    private final void setClickListener() {
        ImageView imageView = this.closeIv;
        DuxButton duxButton = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIv");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2678));
        DuxButton duxButton2 = this.uploadPhotoBtn;
        if (duxButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadPhotoBtn");
            duxButton2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS50S0100000_13(this, 181));
        DuxButton duxButton3 = this.invitePeopleBtn;
        if (duxButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invitePeopleBtn");
        } else {
            duxButton = duxButton3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS26S0200000_13(duxButton, this, 55));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        String str;
        String str2;
        super.onStop();
        if (this.hasStartTogetherPage) {
            dismissAllowingStateLoss();
        }
        RecyclerView recyclerView = this.effectList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectList");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iFindLastVisibleItemPosition = (linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) + 1;
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            if (conversation.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            if (this.hasStartTogetherPage) {
                str2 = "button";
            } else {
                str2 = "direct_exit";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJJIFFI("exit_method", str2);
            c1849320y7D.LJIL(iFindLastVisibleItemPosition, "show_cnt");
            C1866710yZG.LJFF("chat_group_photo_initiate_panel_close", c1849320y7D.builder());
        }
    }

    private final void updateLoraAvatarView() {
        boolean zIsGroupChat;
        String noAiAvatarContent;
        String hasAiAvatarContent;
        String enterFrom;
        String enterMethod;
        AIPortraitView aIPortraitView = null;
        this.aiPortraitModelId = null;
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            zIsGroupChat = conversation.isGroupChat();
        } else {
            zIsGroupChat = false;
        }
        if (!C0MG7.LIZJ(zIsGroupChat).getShowAIModelEntrance()) {
            AIPortraitView aIPortraitView2 = this.loraPortraitView;
            if (aIPortraitView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loraPortraitView");
            } else {
                aIPortraitView = aIPortraitView2;
            }
            C1707880uR5.LIZLLL(aIPortraitView);
            return;
        }
        PhotoDetailContentConfigModel photoDetailContentConfigModelLJ = ImShootTogetherSetting.LIZIZ().LJ();
        if (photoDetailContentConfigModelLJ == null || (noAiAvatarContent = photoDetailContentConfigModelLJ.getNoAiAvatarContent()) == null) {
            noAiAvatarContent = "部分风格需要使用 AI 数字形象";
        }
        PhotoDetailContentConfigModel photoDetailContentConfigModelLJ2 = ImShootTogetherSetting.LIZIZ().LJ();
        if (photoDetailContentConfigModelLJ2 == null || (hasAiAvatarContent = photoDetailContentConfigModelLJ2.getHasAiAvatarContent()) == null) {
            hasAiAvatarContent = "我的 AI 形象";
        }
        AIPortraitView aIPortraitView3 = this.loraPortraitView;
        if (aIPortraitView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loraPortraitView");
            aIPortraitView3 = null;
        }
        if (!aIPortraitView3.LIZ()) {
            AIPortraitView aIPortraitView4 = this.loraPortraitView;
            if (aIPortraitView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loraPortraitView");
                aIPortraitView4 = null;
            }
            ShootTogetherPanelParam shootTogetherPanelParam = this.enterPanelParam;
            String str = "";
            if (shootTogetherPanelParam == null || (enterFrom = shootTogetherPanelParam.getEnterFrom()) == null) {
                enterFrom = "";
            }
            ShootTogetherPanelParam shootTogetherPanelParam2 = this.enterPanelParam;
            if (shootTogetherPanelParam2 != null && (enterMethod = shootTogetherPanelParam2.getEnterMethod()) != null) {
                str = enterMethod;
            }
            aIPortraitView4.LIZLLL(noAiAvatarContent, hasAiAvatarContent, enterFrom, str, AFLambdaS310S0000000_13.get$arr$(323), true);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(hasAiAvatarContent, noAiAvatarContent, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initData() {
        GridLayoutManager gridLayoutManager;
        boolean zIsGroupChat;
        ShootTogetherPanelParam shootTogetherPanelParam = this.enterPanelParam;
        if (shootTogetherPanelParam == null) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(shootTogetherPanelParam.getConvId());
        this.mConversation = conversationLJII;
        if (conversationLJII == null) {
            dismissAllowingStateLoss();
        }
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            AIGroupPhotoModel aIGroupPhotoModelLIZJ = C0MG7.LIZJ(conversation.isGroupChat());
            DuxTextView duxTextView = this.titleTv;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                duxTextView = null;
            }
            duxTextView.setText(aIGroupPhotoModelLIZJ.getTitle());
            DuxTextView duxTextView2 = this.agreeTextView;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("agreeTextView");
                duxTextView2 = null;
            }
            duxTextView2.setText(aIGroupPhotoModelLIZJ.getDescribe());
            DuxButton duxButton = this.uploadPhotoBtn;
            if (duxButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadPhotoBtn");
                duxButton = null;
            }
            duxButton.setText(aIGroupPhotoModelLIZJ.getPositiveText());
            DuxButton duxButton2 = this.invitePeopleBtn;
            if (duxButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("invitePeopleBtn");
                duxButton2 = null;
            }
            duxButton2.setText(aIGroupPhotoModelLIZJ.getNegativeText());
            this.convMemberCount = conversation.getMemberCount();
            if (conversation.isSingleChat()) {
                this.membercount = 2;
            } else {
                this.membercount = 3;
            }
            EffectListAdapter effectListAdapter = this.effectListAdapter;
            RecyclerView recyclerView = this.effectList;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectList");
                recyclerView = null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) layoutManager;
            } else {
                gridLayoutManager = null;
            }
            effectListAdapter.d = gridLayoutManager;
            EffectListAdapter effectListAdapter2 = this.effectListAdapter;
            Conversation conversation2 = this.mConversation;
            if (conversation2 != null) {
                zIsGroupChat = conversation2.isGroupChat();
            } else {
                zIsGroupChat = false;
            }
            ArrayList<AIGroupItem> list = C0MG7.LIZJ(zIsGroupChat).getTemplateList();
            effectListAdapter2.getClass();
            Intrinsics.checkNotNullParameter(list, "list");
            ((List) effectListAdapter2.a.getValue()).clear();
            ((List) effectListAdapter2.a.getValue()).addAll(list);
            this.effectListAdapter.notifyDataSetChanged();
            ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
            ShootTogetherHelper.LJIJI(String.valueOf(conversation.getConversationShortId()), true);
            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shootTogetherLaunchDialog init template data size = ");
            sb.append(this.effectListAdapter.getItemCount());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        initRewardView();
        adaptTextSize();
        mobEvent("show", "", null, null, null);
    }

    public final void setParams(ShootTogetherPanelParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.enterPanelParam = param;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        PlatformAbility.LIZIZ.getPad().LJIILL(this);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        mobEvent("click", "close", null, null, null);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
            ShootTogetherHelper.LJIJI(String.valueOf(conversation.getConversationShortId()), false);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C558030Lnq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Conversation conversation = this.mConversation;
        if (conversation != null && Intrinsics.areEqual(event.LIZ, conversation.getConversationId())) {
            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shootTogetherLaunchDialog dismissAllowingStateLoss, event=");
            sb.append(event);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            dismissAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(final View rootView) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setPeekHeight((int) this.PANEL_MAX_HEIGHT);
            }
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.height = (int) this.PANEL_MAX_HEIGHT;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        }
        this.rootView = rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.pl3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.measureLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cjk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.closeIv = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.titleTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hjt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.effectList = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectList");
            recyclerView = null;
        }
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TK
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                int iDip2Px = (int) UIUtils.dip2Px(rootView.getContext(), 4.0f);
                if (childAdapterPosition < 2) {
                    iDip2Px = 0;
                }
                outRect.top = iDip2Px;
            }
        });
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), getRecyclerViewSpan(), 1, false));
        recyclerView.setAdapter(this.effectListAdapter);
        recyclerView.addOnScrollListener(new ASListenerS0S0201000_13(this, recyclerView, 1));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._92_res_0x7f0a05f5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.agreeTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3x__res_0x7f0ac231);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.uploadPhotoBtn = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.l7y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.invitePeopleBtn = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._m_res_0x7f0a0687);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.loraPortraitView = (AIPortraitView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.v8h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.rewardContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        setClickListener();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.ShootTogetherLaunchDialog$updateLoraAvatarView$2", f = "ShootTogetherLaunchDialog.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.ShootTogetherLaunchDialog$updateLoraAvatarView$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $hasAvatarContent;
        public final /* synthetic */ String $noAvatarContent;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$hasAvatarContent = str;
            this.$noAvatarContent = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShootTogetherLaunchDialog.this.new AnonymousClass2(this.$hasAvatarContent, this.$noAvatarContent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00f9  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x015f  */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v2, types: [com.ss.android.ugc.aweme.base.model.UrlModel, java.lang.Object, java.lang.String, kotlin.jvm.functions.Function0] */
        /* JADX WARN: Type inference failed for: r11v4, types: [java.util.Map] */
        /* JADX WARN: Type inference failed for: r11v5 */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instructions count: 521
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.ShootTogetherLaunchDialog.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void mobEvent(String actionType, String clickType, Integer num, Integer num2, String str) {
        String enterFrom;
        String enterMethod;
        Integer numValueOf;
        boolean zIsGroupChat;
        String conversationId;
        ShootTogetherPanelParam shootTogetherPanelParam = this.enterPanelParam;
        String str2 = "";
        if (shootTogetherPanelParam == null || (enterFrom = shootTogetherPanelParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        ShootTogetherPanelParam shootTogetherPanelParam2 = this.enterPanelParam;
        if (shootTogetherPanelParam2 == null || (enterMethod = shootTogetherPanelParam2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        ShootTogetherPanelParam shootTogetherPanelParam3 = this.enterPanelParam;
        String conversationId2 = null;
        if (shootTogetherPanelParam3 != null) {
            numValueOf = Integer.valueOf(shootTogetherPanelParam3.getFromHistoryPanel());
        } else {
            numValueOf = null;
        }
        Conversation conversation = this.mConversation;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("enter_method", enterMethod);
        c1849320y7D.LJJIFFI("from_panel", String.valueOf(numValueOf));
        if (conversation != null) {
            conversationId2 = conversation.getConversationId();
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId2);
        c1849320y7D.LJJIFFI("action_type", actionType);
        c1849320y7D.LJJIFFI("click_type", clickType);
        if (conversation != null) {
            zIsGroupChat = conversation.isGroupChat();
        } else {
            zIsGroupChat = false;
        }
        C559020LpR.LIZ(c1849320y7D, zIsGroupChat);
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            str2 = conversationId;
        }
        C559020LpR.LIZIZ(c1849320y7D, str2);
        if (num != null) {
            c1849320y7D.LJIL(num.intValue(), "initiate_complete_cnt");
        }
        if (num2 != null) {
            c1849320y7D.LJIL(num2.intValue(), "style_index");
        }
        if (str != null) {
            c1849320y7D.LJJIFFI("style_id", str);
        }
        C1866710yZG.LJFF("chat_group_photo_initiate_panel", c1849320y7D.builder());
    }
}
