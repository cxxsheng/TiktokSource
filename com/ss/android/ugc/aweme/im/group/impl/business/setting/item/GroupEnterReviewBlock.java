package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1834280xix;
import X.C0FDZ;
import X.C0FQ7;
import X.C0FQD;
import X.C1723450uqC;
import X.C1838840xqJ;
import X.C20432514qW;
import X.C20433114qc;
import X.C20433614qh;
import X.C398730FdU;
import X.C531960Kmt;
import Y.ACListenerS45S0100000_8;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings.GroupManagerPageConfig;
import com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings.IMGroupReviewSetting;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupEnterReviewBlock extends CommonSettingSwitchBlock {
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        LJJJI(null);
        ((C398730FdU) this.y.getValue()).d.observe(this, new C0FQD(new ALambdaS897S0100000_13(this, 466)));
    }

    public final void LJJJ() throws Resources.NotFoundException {
        String entryApprovalDefaultSubTitle;
        String conversationId;
        String str;
        String entryApprovalQuestionSubTitle;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (LJJIJL().isChecked() && ConversationExtKt.LLILZ(conversationLJII) && GroupOwnerABConstantsKt.LIZIZ(conversationLJII)) {
            C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
            C531960Kmt c531960Kmt = C531960Kmt.LIZ;
            if (conversationLJII != null) {
                conversationId = conversationLJII.getConversationId();
            } else {
                conversationId = null;
            }
            if (((Boolean) c531960Kmt.LIZIZ(conversationId, GroupOwnerABConstantsKt.LJIIIIZZ)).booleanValue()) {
                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.f3733t);
                if (conversationLJII2 != null && (coreInfo = conversationLJII2.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
                    str = ext.get("a:group_audit_question");
                } else {
                    str = null;
                }
                DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
                if (IMExtensionsKt.isNonNullOrEmpty(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("问题：");
                    sb.append(str);
                    entryApprovalQuestionSubTitle = StringBuilderCache.release(sb);
                } else {
                    GroupManagerPageConfig groupManagerPageConfig = IMGroupReviewSetting.LIZ().getGroupManagerPageConfig();
                    if (groupManagerPageConfig == null || (entryApprovalQuestionSubTitle = groupManagerPageConfig.getEntryApprovalQuestionSubTitle()) == null) {
                        entryApprovalQuestionSubTitle = "可设置进群问题";
                    }
                }
                duxTextViewLJJIJLIJ.setText(entryApprovalQuestionSubTitle);
                LJJIJLIJ().setVisibility(0);
                Drawable drawable = LJIILJJIL().getContext().getResources().getDrawable(R.drawable.im_ic_pensketch);
                drawable.setBounds(0, 0, C0FDZ.LIZ(10), C0FDZ.LIZ(10));
                LJJIJLIJ().setCompoundDrawables(null, null, drawable, null);
                LJJIJLIJ().setCompoundDrawablePadding(C0FDZ.LIZ(4));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIJLIJ(), new ACListenerS45S0100000_8(this, 37));
                LJJIJLIJ().setPadding(C0FDZ.LIZ(2), C0FDZ.LIZ(4), C0FDZ.LIZ(6), C0FDZ.LIZ(4));
                return;
            }
        }
        if (ConversationExtKt.LLJJ(conversationLJII)) {
            if (((Boolean) C531960Kmt.LIZ.LIZIZ(this.f3733t, GroupOwnerABConstantsKt.LJIIJJI)).booleanValue()) {
                LJJIJLIJ().setText("开启后，需群主审批才能进群；通过二维码加群用户默认需审批");
            } else {
                LJJIJLIJ().setText("开启后，需群主审批才能进群");
            }
        } else {
            DuxTextView duxTextViewLJJIJLIJ2 = LJJIJLIJ();
            GroupManagerPageConfig groupManagerPageConfig2 = IMGroupReviewSetting.LIZ().getGroupManagerPageConfig();
            if (groupManagerPageConfig2 == null || (entryApprovalDefaultSubTitle = groupManagerPageConfig2.getEntryApprovalDefaultSubTitle()) == null) {
                entryApprovalDefaultSubTitle = "开启后，需群主或管理员审批才能进群";
            }
            duxTextViewLJJIJLIJ2.setText(entryApprovalDefaultSubTitle);
        }
        LJJIJLIJ().setCompoundDrawables(null, null, null, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIJLIJ(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupEnterReviewBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, CameraPositionSearchWaitTime.DEFAULT));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0FeW] */
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (conversationLJII != null) {
            C20432514qW c20432514qWLIZ = C20433114qc.LIZ();
            long conversationShortId = conversationLJII.getConversationShortId();
            int conversationType = conversationLJII.getConversationType();
            final String conversationId = conversationLJII.getConversationId();
            ?? r1 = new AbstractC1834280xix<Boolean>(conversationId) { // from class: X.0FeW
                @Override // X.AbstractC1834280xix
                public final C1834290xiy LIZ() {
                    String str;
                    HashMap map = new HashMap();
                    if (z) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    map.put("to_status", str);
                    return new C1834290xiy("v1/conversation/update_audit", jCurrentTimeMillis, "audit", "GroupEnterReviewBlock", map);
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    super.onFailure(iMError);
                    ((C398730FdU) this.y.getValue()).d.setValue(Boolean.valueOf(ConversationExtKt.LJIIZILJ(conversationLJII)));
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("group enter review block ");
                    sb.append(iMError);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    String str;
                    String str2;
                    super.onSuccess(obj);
                    Conversation conversation = conversationLJII;
                    if (conversation != null) {
                        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                            str2 = "true";
                        } else {
                            str2 = "false";
                        }
                        ConversationExtKt.LLLFZ(conversation, "audit_switch", str2, null);
                    }
                    ((C398730FdU) this.y.getValue()).d.setValue(Boolean.valueOf(z));
                    String conversationId2 = conversationLJII.getConversationId();
                    boolean z2 = z;
                    String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                    if (z2) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI("to_status", str);
                    c1849320y7D.LJJIFFI("conversation_id", conversationId2);
                    c1849320y7D.LJJIFFI("group_type", strLJJJLZIJ);
                    c1849320y7D.LJJIFFI("user_role", C1854550yFe.LJJIJIIJIL(-1));
                    C1866710yZG.LJFF("chat_admin_approval_click", c1849320y7D.builder());
                }
            };
            c20432514qWLIZ.getClass();
            C20433614qh.LIZLLL().n(conversationShortId, conversationType, z, r1);
        }
    }

    public final void LJJJI(Boolean bool) {
        boolean zLJIIZILJ;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        LJJIJLIJ().setVisibility(0);
        SwitchCompat switchCompatLJJIJL = LJJIJL();
        if (bool != null) {
            zLJIIZILJ = bool.booleanValue();
        } else {
            zLJIIZILJ = ConversationExtKt.LJIIZILJ(conversationLJII);
        }
        switchCompatLJJIJL.setChecked(zLJIIZILJ);
        LJJJ();
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJJ();
    }
}
