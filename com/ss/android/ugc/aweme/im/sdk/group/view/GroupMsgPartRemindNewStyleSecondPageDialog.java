package com.ss.android.ugc.aweme.im.sdk.group.view;

import X.C1391605Pz;
import X.C1434505ci;
import X.C1434605cj;
import X.C1754720ved;
import X.C1854550yFe;
import X.C1866710yZG;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupMsgReinderSettingNewStyleDialog;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class GroupMsgPartRemindNewStyleSecondPageDialog extends BottomSheetDialogFragment {
    public static final C1434505ci Companion = new C1434505ci();
    public C1391605Pz adapter;
    public ImageView closeIv;
    public GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController controller;
    public DmtTextView ensureTv;
    public String enterFrom;
    public final Lazy list$delegate;
    public RecyclerView recyclerView;

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController groupMsgPartRemindController, int i, String str) {
        Companion.getClass();
        C1434505ci.LIZ(fragmentManager, groupMsgPartRemindController, i, str);
    }

    public final class InnerDialog extends BottomSheetDialog {
        public final int height;
        public final /* synthetic */ GroupMsgPartRemindNewStyleSecondPageDialog this$0;

        public final int getHeight() {
            return this.height;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent));
                viewFindViewById.getLayoutParams().height = this.height;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(GroupMsgPartRemindNewStyleSecondPageDialog groupMsgPartRemindNewStyleSecondPageDialog, Context context, int i, int i2) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = groupMsgPartRemindNewStyleSecondPageDialog;
            this.height = i2;
        }
    }

    public final List<C1434605cj> getList() {
        return (List) this.list$delegate.getValue();
    }

    public GroupMsgPartRemindNewStyleSecondPageDialog() {
        this.list$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(141));
    }

    private final void initParams() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        this.enterFrom = string;
    }

    public final void logOnEnSureBtnClick() {
        String str;
        Conversation conversation;
        String conversationId;
        Conversation conversation2;
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = getList().iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            C1434605cj c1434605cj = (C1434605cj) it.next();
            if (Intrinsics.areEqual(c1434605cj.LIZIZ, ProfileManager.VERSION)) {
                String str2 = c1434605cj.LIZ;
                int iHashCode = str2.hashCode();
                if (iHashCode != 1543740541) {
                    if (iHashCode != 1589014178) {
                        if (iHashCode == 1848736964 && str2.equals("auto_send_by_server")) {
                            str = MiPushMessage.KEY_CONTENT;
                        }
                    } else if (str2.equals("send_by_group_owner")) {
                        str = "msg_by_owner";
                    }
                } else if (str2.equals("mentioned_by_user")) {
                    str = "at_by_others";
                }
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (sb.length() > 0) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = StringsKt__StringsKt.removeRange((CharSequence) string, sb.length() - 1, sb.length()).toString();
            new C1854550yFe();
            GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController groupMsgPartRemindController = this.controller;
            if (groupMsgPartRemindController != null) {
                conversation2 = groupMsgPartRemindController.LIZLLL;
            } else {
                conversation2 = null;
            }
            String str3 = this.enterFrom;
            if (conversation2 != null) {
                HashMap map = new HashMap();
                map.put("group_type", ConversationExtKt.LJJJLZIJ(conversation2));
                map.put("conversation_id", conversation2.getConversationId());
                map.put("enter_from", str3);
                map.put("user_type", C1854550yFe.LJJIJIL(conversation2));
                map.put("notice_type", string2);
                C1866710yZG.LJFF("msg_set_essential_notice_click", map);
            }
        }
        if (ImAbNewReportV2Experiment.LIZ()) {
            GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController groupMsgPartRemindController2 = this.controller;
            if (groupMsgPartRemindController2 != null && (conversation = groupMsgPartRemindController2.LIZLLL) != null && (conversationId = conversation.getConversationId()) != null) {
                str = conversationId;
            }
            C1754720ved c1754720ved = new C1754720ved(str);
            if (Intrinsics.areEqual(c1754720ved.LIZIZ, "chat_setting")) {
                c1754720ved.LJII();
            } else if (Intrinsics.areEqual(c1754720ved.LIZIZ, "folding_box")) {
                c1754720ved.LJIIIIZZ();
            } else {
                c1754720ved.LJIIIZ();
            }
            c1754720ved.LJIIJJI(getList());
            c1754720ved.report();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int i;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("height");
        } else {
            i = 0;
        }
        return new InnerDialog(this, context, R.style.__res_0x7f1208cb, i);
    }

    public GroupMsgPartRemindNewStyleSecondPageDialog(GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController groupMsgPartRemindController) {
        List<C1434605cj> list;
        this();
        this.controller = groupMsgPartRemindController;
        if (groupMsgPartRemindController != null && (list = groupMsgPartRemindController.LIZJ) != null) {
            boolean z = false;
            for (C1434605cj c1434605cj : list) {
                C1434605cj c1434605cj2 = new C1434605cj(c1434605cj.LIZ, c1434605cj.LIZIZ);
                if (Intrinsics.areEqual(c1434605cj2.LIZIZ, ProfileManager.VERSION)) {
                    z = true;
                }
                getList().add(c1434605cj2);
            }
            if (!z) {
                for (C1434605cj c1434605cj3 : getList()) {
                    c1434605cj3.getClass();
                    c1434605cj3.LIZIZ = ProfileManager.VERSION;
                }
            }
        }
        this.adapter = new C1391605Pz(getList());
    }

    private final void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vp6);
        this.recyclerView = recyclerView;
        if (recyclerView != null) {
            C1391605Pz c1391605Pz = this.adapter;
            if (c1391605Pz == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c1391605Pz = null;
            }
            recyclerView.setAdapter(c1391605Pz);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        this.ensureTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hq2);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjk);
        this.closeIv = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2788));
        }
        DmtTextView dmtTextView = this.ensureTv;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS73S0100000_36(this, 46));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initParams();
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1afc, viewGroup, true);
    }
}
