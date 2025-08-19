package com.bytedance.android.shopping.anchorv3.comment.widget;

import X.C05QZ;
import X.C1391905Qc;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS696S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.Action;
import com.bytedance.android.ec.model.response.MoreActions;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommentMoreActionDialog extends BottomSheetDialog {
    public RecyclerView actionsRv;
    public final TextView cancelTv;
    public CloseReason closeReason;
    public final MoreActions moreAction;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CloseReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CloseReason[] $VALUES;
        public static final CloseReason CLICK_ACTION;
        public static final CloseReason CLICK_CANCEL;
        public static final CloseReason NONE;

        public static EnumEntries<CloseReason> getEntries() {
            return $ENTRIES;
        }

        public static CloseReason[] values() {
            return (CloseReason[]) $VALUES.clone();
        }

        static {
            CloseReason closeReason = new CloseReason("NONE", 0);
            NONE = closeReason;
            CloseReason closeReason2 = new CloseReason("CLICK_ACTION", 1);
            CLICK_ACTION = closeReason2;
            CloseReason closeReason3 = new CloseReason("CLICK_CANCEL", 2);
            CLICK_CANCEL = closeReason3;
            CloseReason[] closeReasonArr = {closeReason, closeReason2, closeReason3};
            $VALUES = closeReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(closeReasonArr);
        }

        public static CloseReason valueOf(String str) {
            return (CloseReason) Enum.valueOf(CloseReason.class, str);
        }

        public CloseReason(String str, int i) {
        }
    }

    private final void monitorPanelShow() {
        C1391905Qc c1391905Qc = new C1391905Qc("comment_action_panel_show");
        Map<String, String> trackParams = this.moreAction.getTrackParams();
        if (trackParams != null) {
            c1391905Qc.a.putAll(trackParams);
        }
        c1391905Qc.post(null, null);
    }

    public final void monitorPanelClose() {
        C1391905Qc c1391905Qc = new C1391905Qc("comment_action_panel_close");
        Map<String, String> trackParams = this.moreAction.getTrackParams();
        if (trackParams != null) {
            c1391905Qc.a.putAll(trackParams);
        }
        c1391905Qc.post(null, null);
    }

    public final void monitorActionClick(Action action) {
        C1391905Qc c1391905Qc = new C1391905Qc("comment_action_panel_click");
        Map<String, String> trackParams = this.moreAction.getTrackParams();
        if (trackParams != null) {
            c1391905Qc.a.putAll(trackParams);
        }
        Map<String, String> map = c1391905Qc.a;
        String title = action.getTitle();
        if (title == null) {
            title = "";
        }
        map.put("action", title);
        c1391905Qc.post(null, null);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.actionsRv = (RecyclerView) findViewById(R.id.u__res_0x7f0a03ae);
        C05QZ c05qz = new C05QZ(this);
        RecyclerView recyclerView = this.actionsRv;
        if (recyclerView != null) {
            recyclerView.setAdapter(c05qz);
        }
        RecyclerView recyclerView2 = this.actionsRv;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.bytedance.android.shopping.anchorv3.comment.widget.CommentMoreActionDialog.onCreate.1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }
            });
        }
        List<Action> actions = this.moreAction.getActions();
        if (actions != null) {
            ((ArrayList) c05qz.a).clear();
            ((ArrayList) c05qz.a).addAll(actions);
            c05qz.notifyDataSetChanged();
        }
        monitorPanelShow();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS696S0100000_2(this, 2));
        TextView textView = this.cancelTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 848));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentMoreActionDialog(Context context, int i, MoreActions moreAction) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moreAction, "moreAction");
        this.moreAction = moreAction;
        setContentView(R.layout.__res_0x7f0d0c80);
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
        this.cancelTv = (TextView) findViewById(R.id.bz6);
        this.closeReason = CloseReason.NONE;
    }
}
