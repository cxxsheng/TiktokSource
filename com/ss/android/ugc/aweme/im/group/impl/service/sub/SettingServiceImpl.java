package com.ss.android.ugc.aweme.im.group.impl.service.sub;

import X.C0FGW;
import X.C0FGX;
import X.C0FWZ;
import X.C0FX5;
import X.C0FY6;
import X.C0FYA;
import X.C1728580uyT;
import X.C1730550v1e;
import X.C1755170vfM;
import X.C1832350xfq;
import X.C1832920xgl;
import X.C23565095c;
import X.C395890FXk;
import X.C398790Fda;
import X.C559630LqQ;
import X.C817760Vvn;
import X.InterfaceC1749770vWe;
import X.InterfaceC398820Fdd;
import X.InterfaceC398910Fdm;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Editable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImPickerGroupAbExp;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupQrCodeExpireTimeDialogController;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.GroupAnnounceConfigModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.IMGroupAnnounceSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.PublicGroupInvitePickerLauncher;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupActiveTagsRulesDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAnnouncementActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarEditBottomDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupChatProfileActivity2;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupDesEditDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupManagerSettingActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupNameEditBottomDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.util.GroupMemberRemoveHelper;
import com.ss.android.ugc.aweme.im.group.impl.common.ui.dialog.permission.GroupPermissionBottomSheetDialog;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.GroupMemberTagPageSchemaParams;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsMenuResponse;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.views.mention.MentionEditText;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public final class SettingServiceImpl implements InterfaceC1749770vWe {
    public static final SettingServiceImpl LIZ = new SettingServiceImpl();

    @Override // X.InterfaceC1749770vWe
    public final String LJ() {
        String socialGroupPermissionTip = ((GroupAnnounceConfigModel) IMGroupAnnounceSettings.LIZIZ.getValue()).getSocialGroupPermissionTip();
        if (socialGroupPermissionTip == null) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1145db);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            return strLJFF;
        }
        return socialGroupPermissionTip;
    }

    @Override // X.InterfaceC1749770vWe
    public final String LJIIJ() {
        String publicGroupEmptyNoticeTip = ((GroupAnnounceConfigModel) IMGroupAnnounceSettings.LIZIZ.getValue()).getPublicGroupEmptyNoticeTip();
        if (publicGroupEmptyNoticeTip == null) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1145fa);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            return strLJFF;
        }
        return publicGroupEmptyNoticeTip;
    }

    @Override // X.InterfaceC1749770vWe
    public final String LJIL() {
        String publicGroupPermissionTip = ((GroupAnnounceConfigModel) IMGroupAnnounceSettings.LIZIZ.getValue()).getPublicGroupPermissionTip();
        if (publicGroupPermissionTip == null) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1145da);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            return strLJFF;
        }
        return publicGroupPermissionTip;
    }

    @Override // X.InterfaceC1749770vWe
    public final String LJJI() {
        String socialGroupEmptyNoticeTip = ((GroupAnnounceConfigModel) IMGroupAnnounceSettings.LIZIZ.getValue()).getSocialGroupEmptyNoticeTip();
        if (socialGroupEmptyNoticeTip == null) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1145fe);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            return strLJFF;
        }
        return socialGroupEmptyNoticeTip;
    }

    @Override // X.InterfaceC1749770vWe
    public final boolean LJIIIZ(FragmentActivity fragmentActivity) {
        return fragmentActivity instanceof GroupManagerSettingActivity;
    }

    @Override // X.InterfaceC1749770vWe
    public final InterfaceC398910Fdm<C1755170vfM> LJIJJLI(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return C1832350xfq.LIZ(conversationId);
    }

    @Override // X.InterfaceC1749770vWe
    public final GroupDesEditDialog LJIIIIZZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        GroupDesEditDialog.Companion.getClass();
        return C0FGW.LIZ(conversationId, "msg_setting_card");
    }

    @Override // X.InterfaceC1749770vWe
    public final void LIZ(FragmentManager fragmentManager, String str) {
        GroupAvatarEditBottomDialog.Companion.getClass();
        C0FWZ.LIZ(fragmentManager, str);
    }

    @Override // X.InterfaceC1749770vWe
    public final void LIZLLL(String conversationId, String enterFrom) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        GroupMemberTagHelper.LIZ(conversationId, null, enterFrom);
    }

    @Override // X.InterfaceC1749770vWe
    public final void LJFF(FragmentActivity context, Conversation conversation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C395890FXk.LIZ(context, conversation);
    }

    @Override // X.InterfaceC1749770vWe
    public final GroupNameEditBottomDialog LJIJ(String conversationId, String enterFrom) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        GroupNameEditBottomDialog.Companion.getClass();
        return C0FGX.LIZ(conversationId, enterFrom);
    }

    @Override // X.InterfaceC1749770vWe
    public final void LJI(Conversation conversation, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intent intent = new Intent(context, (Class<?>) GroupChatProfileActivity2.class);
        Map<String, C1730550v1e> map = C1728580uyT.LIZ;
        C1728580uyT.LIZ(intent, conversation.getConversationId());
        intent.putExtra("conversation_id", conversation.getConversationId());
        intent.putExtra("enter_from", "chat");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // X.InterfaceC1749770vWe
    public final void LJII(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Intent intent = new Intent(context, (Class<?>) GroupAnnouncementActivity.class);
            intent.putExtra("conversation_id", str);
            intent.putExtra("source", "");
            intent.putExtra("live_announce_info", "");
            intent.putExtra("is_live_announce", false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.gro82", "st", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            IMLog.e(th);
        }
    }

    @Override // X.InterfaceC1749770vWe
    public final void LJIILIIL(Context context, String conversationId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intent intent = new Intent(context, (Class<?>) GroupManagerSettingActivity.class);
        intent.putExtra("conversation_id", conversationId);
        intent.putExtra("enter_from", "notice");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // X.InterfaceC1749770vWe
    public final void LJIILLIIL(FragmentActivity activity, String conversationId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ALambdaS184S1100000_8 aLambdaS184S1100000_8 = new ALambdaS184S1100000_8(conversationId, activity, 7);
        if (((Boolean) ImPickerGroupAbExp.LIZ.getValue()).booleanValue()) {
            new PublicGroupInvitePickerLauncher(conversationId).LJIIIIZZ(activity);
        } else {
            aLambdaS184S1100000_8.invoke();
        }
    }

    @Override // X.InterfaceC1749770vWe
    public final void LJIJI(FragmentActivity context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0FYA.LIZ(context, str, str2, "msg_setting_card");
    }

    @Override // X.InterfaceC1749770vWe
    public final void LJIIL(FragmentActivity activity, String conversationId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        new GroupMemberRemoveHelper(conversationId).LIZJ(activity, map);
    }

    @Override // X.InterfaceC1749770vWe
    public final GroupEnterLimitFragment LJIIZILJ(Function1 function1, InterfaceC398820Fdd interfaceC398820Fdd, FragmentActivity fragmentActivity) {
        GroupEnterLimitFragment groupEnterLimitFragment = new GroupEnterLimitFragment();
        groupEnterLimitFragment.f = function1;
        if ((interfaceC398820Fdd instanceof GroupSettingsMenuResponse) && interfaceC398820Fdd != null && fragmentActivity != null) {
            if (groupEnterLimitFragment.l == null) {
                groupEnterLimitFragment.l = (C1832920xgl) ViewModelProviders.of(fragmentActivity).get(C1832920xgl.class);
            }
            C1832920xgl c1832920xgl = groupEnterLimitFragment.l;
            if (c1832920xgl != null) {
                c1832920xgl.b.setValue(interfaceC398820Fdd);
                c1832920xgl.a.postValue(Boolean.FALSE);
            }
        }
        return groupEnterLimitFragment;
    }

    @Override // X.InterfaceC1749770vWe
    public final String LJIIJJI(int i, String conversationId, String bizScene) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        GroupMemberTagPageSchemaParams.Companion.getClass();
        C398790Fda c398790Fda = new C398790Fda();
        GroupMemberTagPageSchemaParams groupMemberTagPageSchemaParams = c398790Fda.LIZ;
        groupMemberTagPageSchemaParams.conversationId = conversationId;
        groupMemberTagPageSchemaParams.bizLine = i;
        c398790Fda.LIZ.bizScene = bizScene;
        c398790Fda.LIZ.enterFrom = "notice";
        c398790Fda.LIZ.enterMethod = "notice";
        Uri.Builder builderBuildUpon = Uri.parse("//im/group/open_schema").buildUpon();
        builderBuildUpon.appendQueryParameter("target", "group_member_tag_page");
        builderBuildUpon.appendQueryParameter("biz_line", String.valueOf(c398790Fda.LIZ.bizLine));
        builderBuildUpon.appendQueryParameter("biz_scene", c398790Fda.LIZ.bizScene);
        String str = c398790Fda.LIZ.enterFrom;
        if (str != null) {
            builderBuildUpon.appendQueryParameter("enter_from", str);
        }
        String str2 = c398790Fda.LIZ.enterMethod;
        if (str2 != null) {
            builderBuildUpon.appendQueryParameter("enter_method", str2);
        }
        Intrinsics.checkNotNull(builderBuildUpon);
        c398790Fda.LIZ(builderBuildUpon);
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.InterfaceC1749770vWe
    public final String LJIILL(int i, Editable editable, boolean z) {
        boolean z2;
        if (editable != null && editable.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && i != 0) {
            Iterator<Integer> it = RangesKt___RangesKt.until(0, i).iterator();
            Integer num = null;
            while (it.hasNext()) {
                Integer next = it.next();
                if (editable.charAt(next.intValue()) == '@') {
                    num = next;
                }
            }
            Integer num2 = num;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                MentionEditText.MentionSpan[] mentionSpanArr = (MentionEditText.MentionSpan[]) editable.getSpans(iIntValue, i, MentionEditText.MentionSpan.class);
                if (mentionSpanArr == null || mentionSpanArr.length == 0) {
                    String string = editable.subSequence(iIntValue + 1, i).toString();
                    if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) " ", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) string, '\n', false, 2, (Object) null)) {
                        if (z) {
                            string = StringsKt__StringsKt.trim((CharSequence) string).toString();
                        }
                        if (string.length() <= 24) {
                            return string;
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC1749770vWe
    public final void LIZIZ(Context context, String str, String str2, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C0FY6.LIZ(context, 1, str, str2, enterFrom);
    }

    @Override // X.InterfaceC1749770vWe
    public final void LJIILJJIL(Context context, String conversationId, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        GroupActiveTagsRulesDialog.Companion.getClass();
        C0FX5.LIZ(context, conversationId, enterFrom);
    }

    @Override // X.InterfaceC1749770vWe
    public final void LJIJJ(FragmentActivity activity, FragmentManager fragmentManager, String conversationId, Function2 function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C23565095c c23565095c = GroupPermissionBottomSheetDialog.Companion;
        GroupQrCodeExpireTimeDialogController groupQrCodeExpireTimeDialogController = new GroupQrCodeExpireTimeDialogController(activity, conversationId, "qrcode_panel", function2);
        c23565095c.getClass();
        C23565095c.LIZ(activity, fragmentManager, groupQrCodeExpireTimeDialogController);
    }

    @Override // X.InterfaceC1749770vWe
    public final void LIZJ(Context context, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) GroupChatProfileActivity2.class);
        C1728580uyT.LIZ(intent, str);
        intent.putExtra("conversation_id", str);
        intent.putExtra("edit_group_info_notice", z);
        intent.putExtra("enter_from", str2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // X.InterfaceC1749770vWe
    public final void LJJ(Context context, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) GroupChatProfileActivity2.class);
        C1728580uyT.LIZ(intent, str);
        intent.putExtra("conversation_id", str);
        intent.putExtra("quit", str2);
        intent.putExtra("enter_from", str3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
