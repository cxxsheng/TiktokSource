package com.ss.android.ugc.aweme.feed.llm.assist;

import X.C19315110ag;
import Y.ACListenerS16S0200000_2;
import Y.ADListenerS712S0100000_28;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.llm.assist.IRecommendLlmAssistantService;
import com.ss.android.ugc.aweme.feed.llm.assist.RecommendAssistantChatDialog;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class RecommendAssistantService implements IRecommendLlmAssistantService {
    public static volatile RecommendAssistantService LIZ;

    public static RecommendAssistantService LIZIZ() {
        if (LIZ == null) {
            synchronized (RecommendAssistantService.class) {
                if (LIZ == null) {
                    LIZ = new RecommendAssistantService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.llm.assist.IRecommendLlmAssistantService
    public final void LIZ(final FragmentActivity activity, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C19315110ag c19315110ag = RecommendAssistantChatDialog.Companion;
        IRecommendLlmAssistantService.EnterParams enterParams = new IRecommendLlmAssistantService.EnterParams(enterFrom, enterMethod, 9L);
        c19315110ag.getClass();
        DialogShowingManager.Companion companion = DialogShowingManager.Companion;
        if (!companion.getInstance(activity).isRecommendLlmAssistantPanelShowing(true)) {
            RecommendAssistantChatDialog recommendAssistantChatDialog = new RecommendAssistantChatDialog();
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            builder.LJ = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d0925, (ViewGroup) null);
            builder.LJIIIZ = true;
            RecommendAssistantChatDialog.RAPanelHeader rAPanelHeader = new RecommendAssistantChatDialog.RAPanelHeader(activity);
            rAPanelHeader.setForceSupportSwipeToClose(false);
            Object value = rAPanelHeader.LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ViewExtensionsKt.expandTouchArea((View) value, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            Object value2 = rAPanelHeader.LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            View view = (View) value2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, recommendAssistantChatDialog, 527));
            builder.LIZLLL = rAPanelHeader;
            builder.LJIILL = true;
            builder.LJIJJLI = true;
            builder.LIZJ = false;
            builder.LJJIII = true;
            recommendAssistantChatDialog.setPanelConfig(builder);
            recommendAssistantChatDialog.setPanelHeader(builder.LIZLLL);
            recommendAssistantChatDialog.setClipTopCorner(builder.LJIIIZ);
            recommendAssistantChatDialog.setRemoveMinHeight(builder.LJIILL);
            recommendAssistantChatDialog.setFixedPanelHeight(builder.LJIJJLI);
            recommendAssistantChatDialog.setExpandable(builder.LIZJ);
            recommendAssistantChatDialog.setDisableAutoAdaptHeight(builder.LJJIII);
            recommendAssistantChatDialog.setOnDismissListener(new ADListenerS712S0100000_28(activity, 6));
            recommendAssistantChatDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0jkz
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    DialogShowingManager.Companion.getInstance(activity).setRecommendLlmAsistantPanelState(false);
                }
            });
            Bundle bundle = new Bundle();
            bundle.putParcelable("enter_params", enterParams);
            recommendAssistantChatDialog.setArguments(bundle);
            recommendAssistantChatDialog.show(activity.getSupportFragmentManager(), "recommend_assistant_chat_fragment_tag");
            companion.getInstance(activity).setRecommendLlmAsistantPanelState(true);
        }
    }
}
