package com.ss.android.ugc.aweme.im.sdk.group.view;

import X.C1723450uqC;
import X.C1745020vOz;
import X.C1838840xqJ;
import X.C1859610yNo;
import X.C1859620yNp;
import X.C20433414qf;
import X.C580920Mjf;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.like.bottom.InnerDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupExitAddReportDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupExitAddReportDialog extends BottomSheetDialogFragment {
    public static final C580920Mjf Companion = new Object() { // from class: X.0Mjf
    };
    public Map<Integer, View> _$_findViewCache;
    public Conversation mConversation;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.mConversation = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public GroupExitAddReportDialog() {
        this._$_findViewCache = new LinkedHashMap();
    }

    public final void deleteGroupChat() {
        final Conversation conversation = this.mConversation;
        if (conversation != null) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            c20433414qfLIZ.LIZLLL(conversationId, new IRequestListener<String>() { // from class: X.0MI8
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(String str) {
                    C579310Mh4.LIZJ().getClass();
                    C1736950vBy.LJFF();
                    this.a.dismiss();
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GroupExitAddReportDialog delete conversation failed: ");
                    sb.append(conversation.getConversationId());
                    sb.append(", ");
                    String statusMsg = null;
                    if (iMError != null) {
                        numValueOf = Integer.valueOf(iMError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", ");
                    if (iMError != null) {
                        statusMsg = iMError.getStatusMsg();
                    }
                    sb.append(statusMsg);
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                    Context context = this.a.getContext();
                    if (context != null) {
                        C398470Fd4.LIZJ(context, iMError, true);
                    }
                }
            });
            C1859610yNo.LIZJ(new C1859620yNp("chat_delete_click", "click", "group", conversation.getConversationId(), "", "", "", false, false, 1536));
        }
    }

    public final void reportGroupChat() {
        String conversationId;
        Context context = getContext();
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        Runnable runnable = new Runnable() { // from class: X.0Mje
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String conversationId2;
                GroupExitAddReportDialog groupExitAddReportDialog = this.a;
                Conversation conversation2 = groupExitAddReportDialog.mConversation;
                if (conversation2 != null && ConversationExtKt.LLJL(conversation2, groupExitAddReportDialog.getActivity(), null, null, null)) {
                    String str = C1848800y6N.LIZ;
                    Conversation conversation3 = this.a.mConversation;
                    if (conversation3 == null || (conversationId2 = conversation3.getConversationId()) == null) {
                        conversationId2 = "";
                    }
                    C1848800y6N.LLILL(conversationId2, "group", "chat_setting", null);
                }
            }
        };
        if (conversationId != null && conversationId.length() != 0 && !C1838840xqJ.LIZIZ.LIZJ().LJIIL(conversationId)) {
            runnable.run();
        } else {
            C1745020vOz.LIZIZ(context, R.string.__res_0x7f1145f0, 0, 12);
        }
    }

    public GroupExitAddReportDialog(Conversation conversation) {
        this();
        this.mConversation = conversation;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public InnerDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new InnerDialog(context, R.style.__res_0x7f1208cc, true);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._259_res_0x7f0abd1e), new ACListenerS40S0100000_2(this, 2785));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._139_res_0x7f0ab680), new ACListenerS40S0100000_2(this, 2786));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.tv_cancel), new ACListenerS40S0100000_2(this, 2787));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1896, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
