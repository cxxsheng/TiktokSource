package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk;

import X.C1430405c3;
import X.C1430705c6;
import X.C1430805c7;
import X.C1754620veT;
import X.C1866710yZG;
import X.InterfaceC1430505c4;
import Y.ACListenerS40S0100000_2;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendLogic;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class InputFaqRecommendDialog extends BaseBottomDialogFragment {
    public static final C1430805c7 Companion = new Object() { // from class: X.05c7
    };
    public final C1430405c3 adapter;
    public View closeBtn;
    public String conversationId;
    public final List<String> data = new ArrayList();
    public final C1430705c6 itemCallback;
    public long oppoUid;
    public RecyclerView recyclerView;

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d1aca;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void onBackPress() {
        super.onBackPress();
        mobClose("panel_mask");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.05c6] */
    public InputFaqRecommendDialog() {
        ?? r1 = new InterfaceC1430505c4() { // from class: X.05c6
            @Override // X.InterfaceC1430505c4
            public final void LIZ(String question) {
                Intrinsics.checkNotNullParameter(question, "question");
                C1712750uYw c1712750uYw = InputFaqRecommendLogic.Companion;
                String str = this.LIZ.conversationId;
                c1712750uYw.getClass();
                C1712750uYw.LIZIZ(question, str, "panel");
                this.LIZ.dismiss();
                InputFaqRecommendDialog inputFaqRecommendDialog = this.LIZ;
                inputFaqRecommendDialog.mobItemClick(inputFaqRecommendDialog.data.indexOf(question) + 1);
            }
        };
        this.itemCallback = r1;
        this.adapter = new C1430405c3(r1);
    }

    private final boolean isDataValid() {
        String str;
        if ((!this.data.isEmpty()) && (str = this.conversationId) != null && str.length() != 0) {
            return true;
        }
        return false;
    }

    private final void mobShow() {
        C1866710yZG.LJFF("im_suggested_questions_show", MapsKt__MapsKt.mapOf(TuplesKt.to("question_count", String.valueOf(this.data.size())), TuplesKt.to("enterprise_uid", String.valueOf(this.oppoUid)), TuplesKt.to("enter_from", "panel")));
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initData() {
        if (!isDataValid()) {
            dismiss();
            return;
        }
        C1430405c3 c1430405c3 = this.adapter;
        List<String> newData = this.data;
        c1430405c3.getClass();
        Intrinsics.checkNotNullParameter(newData, "newData");
        ((ArrayList) c1430405c3.b).clear();
        ((ArrayList) c1430405c3.b).addAll(newData);
        c1430405c3.notifyDataSetChanged();
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.05c5
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                RecyclerView recyclerView2 = this.a.recyclerView;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView2 = null;
                }
                int height = recyclerView2.getHeight();
                if (height > 0) {
                    int screenHeight = (int) (UIUtils.getScreenHeight(this.a.getContext()) * 0.55f);
                    if (height > screenHeight) {
                        recyclerView2.getLayoutParams().height = screenHeight;
                        recyclerView2.requestLayout();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(recyclerView2.getViewTreeObserver(), this);
                }
            }
        });
        mobShow();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        mobClose("panel_mask");
    }

    public final void mobClose(String str) {
        C1866710yZG.LJFF("im_suggested_questions_close", MapsKt__MapsKt.mapOf(TuplesKt.to("question_count", String.valueOf(this.data.size())), TuplesKt.to("enterprise_uid", String.valueOf(this.oppoUid)), TuplesKt.to("enter_from", str)));
    }

    public final void mobItemClick(int i) {
        C1866710yZG.LJFF("im_suggested_questions_click", MapsKt__MapsKt.mapOf(TuplesKt.to("question_index", String.valueOf(i)), TuplesKt.to("enterprise_uid", String.valueOf(this.oppoUid)), TuplesKt.to("enter_from", "panel")));
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.closeBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.recyclerView = recyclerView;
        View view = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.adapter);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(rootView.getContext()));
        View view2 = this.closeBtn;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2365));
    }

    public final void setData(String conversationId, List<String> data) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.conversationId = conversationId;
        this.oppoUid = C1754620veT.LJ(conversationId);
        this.data.addAll(data);
    }
}
