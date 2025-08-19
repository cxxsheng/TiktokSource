package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1754990vf4;
import X.C040R;
import X.C0FQ7;
import X.C1723450uqC;
import X.C1754620veT;
import X.C1832420xfx;
import X.C399510Fek;
import X.InterfaceC1710110uUg;
import Y.ACListenerS19S0200000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupWhoCanShareBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupWhoCanShareBlock extends CommonSettingTextBlock<GroupWhoCanShareBlock> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public static final class SelectWhoCanShareDialog extends BottomSheetDialogFragment {
        public Conversation conversation;
        public final AbstractC1754990vf4 conversationModel;
        public final C1832420xfx conversationObserver;
        public boolean isRequesting;
        public final C040R[] itemViews;

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            this.conversationModel.LJIIL();
        }

        public final void clearAllCheckStatus() {
            for (C040R c040r : this.itemViews) {
                if (c040r != null) {
                    c040r.D1(false);
                }
            }
        }

        @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
        public void onStart() {
            Window window;
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
            super.onStart();
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundColor(0);
            }
        }

        public final void refreshItemViews() {
            boolean z;
            C040R[] c040rArr = this.itemViews;
            int length = c040rArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                C040R c040r = c040rArr[i];
                int i3 = i2 + 1;
                if (c040r != null) {
                    if (i2 == ConversationExtKt.LJJIIJZLJL(this.conversation)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c040r.D1(z);
                }
                i++;
                i2 = i3;
            }
        }

        @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            this.conversationModel.LJFF(this.conversationObserver);
        }

        public final void onSelectPermission(int i) {
            this.isRequesting = true;
            C399510Fek.LIZ().LIZJ(this.conversation.getConversationShortId(), Integer.parseInt("66"), String.valueOf(i), new IRequestListener<Object>() { // from class: X.0xfw
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    GroupWhoCanShareBlock.SelectWhoCanShareDialog selectWhoCanShareDialog = this.a;
                    selectWhoCanShareDialog.isRequesting = false;
                    selectWhoCanShareDialog.dismissAllowingStateLoss();
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    String string;
                    IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default;
                    GroupWhoCanShareBlock.SelectWhoCanShareDialog selectWhoCanShareDialog = this.a;
                    selectWhoCanShareDialog.isRequesting = false;
                    selectWhoCanShareDialog.refreshItemViews();
                    Context context = this.a.getContext();
                    if (context != null && (iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getResources().getText(R.string.__res_0x7f113c2e), null, null, 0, false, null, false, 252, null)) != null) {
                        iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    if (iMError == null || (string = iMError.toString()) == null) {
                        string = "update share permission failed";
                    }
                    IMLog2.LIZJ(iMModuleTag, string);
                }
            });
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.0xfx] */
        public SelectWhoCanShareDialog(Conversation conversation) {
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            this.conversation = conversation;
            this.itemViews = new C040R[3];
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            this.conversationModel = C1754620veT.LIZ(conversationId);
            this.conversationObserver = new InterfaceC1710110uUg() { // from class: X.0xfx
                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ int getSortSeq() {
                    return 0;
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onAddMembers(List list) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onCreateConversation(Conversation conversation2) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onDeleteConversation(Conversation conversation2, DeleteConversationInfo deleteConversationInfo) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onDissolveConversation(Conversation conversation2) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onLeaveConversation(Conversation conversation2) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onLoadMember2(String str, List list) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onPreloadMember(Map map) {
                    IConversationObserver.CC.$default$onPreloadMember(this, map);
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onRemoveMembers(List list) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onTopMessageUpdate(Conversation conversation2) {
                    IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation2);
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ boolean onUpdateConversation(Conversation conversation2, UpdateConversationInfo updateConversationInfo) {
                    return IConversationObserver.CC.$default$onUpdateConversation(this, conversation2, updateConversationInfo);
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation2, int i) {
                    IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation2, i);
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onUpdateMembers(List list) {
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation2, UpdateConversationInfo updateConversationInfo) {
                    IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation2, updateConversationInfo);
                }

                @Override // com.bytedance.im.core.model.IConversationObserver
                public final void onUpdateConversation(Conversation conversation2, int i) {
                    if (conversation2 == null) {
                        return;
                    }
                    GroupWhoCanShareBlock.SelectWhoCanShareDialog selectWhoCanShareDialog = this.a;
                    selectWhoCanShareDialog.conversation = conversation2;
                    selectWhoCanShareDialog.refreshItemViews();
                }
            };
        }

        private final View createDividerView(Context context) throws Resources.NotFoundException {
            int iDip2Px = (int) UIUtils.dip2Px(context, 0.5f);
            int iDip2Px2 = (int) UIUtils.dip2Px(context, 16.0f);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0600f2);
            View view = new View(context);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, iDip2Px);
            marginLayoutParams.setMarginStart(iDip2Px2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            return view;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, bundle);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jqf);
            C040R[] c040rArr = this.itemViews;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C040R c040r = new C040R(context, R.string.__res_0x7f114241);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c040r, new ACListenerS19S0200000_6(this, c040r, 95));
            c040r.setBackgroundResource(R.drawable.im_bg_select_who_can_share_top);
            viewGroup.addView(c040r);
            c040rArr[0] = c040r;
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            viewGroup.addView(createDividerView(context2));
            C040R[] c040rArr2 = this.itemViews;
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            C040R c040r2 = new C040R(context3, R.string.__res_0x7f114243);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c040r2, new ACListenerS19S0200000_6(this, c040r2, 96));
            c040r2.setBackgroundResource(R.drawable.im_bg_select_who_can_share_center);
            viewGroup.addView(c040r2);
            c040rArr2[1] = c040r2;
            Context context4 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            viewGroup.addView(createDividerView(context4));
            C040R[] c040rArr3 = this.itemViews;
            Context context5 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            C040R c040r3 = new C040R(context5, R.string.__res_0x7f114242);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c040r3, new ACListenerS19S0200000_6(this, c040r3, 97));
            c040r3.setBackgroundResource(R.drawable.im_bg_select_who_can_share_bottom);
            viewGroup.addView(c040r3);
            c040rArr3[2] = c040r3;
            refreshItemViews();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d178e, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (conversationLJII != null) {
            LJJJ(conversationLJII);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        FragmentManager fragmentManagerLJIILL = LJIILL();
        if (fragmentManagerLJIILL == null) {
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "getFragmentManager returns null");
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (conversationLJII != null) {
            new SelectWhoCanShareDialog(conversationLJII).show(fragmentManagerLJIILL, (String) null);
        } else {
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "conversation is null");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupWhoCanShareBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void LJJJ(Conversation conversation) {
        int iLJJIIJZLJL = ConversationExtKt.LJJIIJZLJL(conversation);
        if (iLJJIIJZLJL != 1) {
            if (iLJJIIJZLJL != 2) {
                DuxTextView duxTextViewLJJIL = LJJIL();
                if (duxTextViewLJJIL != null) {
                    duxTextViewLJJIL.setText(R.string.__res_0x7f114241);
                }
            } else {
                DuxTextView duxTextViewLJJIL2 = LJJIL();
                if (duxTextViewLJJIL2 != null) {
                    duxTextViewLJJIL2.setText(R.string.__res_0x7f114242);
                }
            }
        } else {
            DuxTextView duxTextViewLJJIL3 = LJJIL();
            if (duxTextViewLJJIL3 != null) {
                duxTextViewLJJIL3.setText(R.string.__res_0x7f114243);
            }
        }
        DuxTextView duxTextViewLJJIL4 = LJJIL();
        if (duxTextViewLJJIL4 != null) {
            duxTextViewLJJIL4.setVisibility(0);
        }
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJJ(conversation);
    }
}
