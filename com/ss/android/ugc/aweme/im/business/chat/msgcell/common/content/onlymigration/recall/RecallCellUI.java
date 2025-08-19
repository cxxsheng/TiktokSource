package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recall;

import X.C05I4;
import X.C0FQE;
import X.C1729600v07;
import X.C1754270vdu;
import X.C559610LqO;
import X.C577340Mdt;
import X.C577350Mdu;
import X.InterfaceC581950MlK;
import Y.AObserverS243S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.editrecallmsg.RecallTextRewriteViewModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.IMAbRecallNoticeNotDeleteExperiment;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.TextRecallRewriteExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class RecallCellUI extends SystemCellUI {
    public final Observer<Map<String, Boolean>> observerRefreshRecalledMsg = new AObserverS243S0100000_13(this, 6);
    public RecallTextRewriteViewModel recallTextRewriteViewModel;
    public TextView textView;

    private final void updateMsgTimeLine() {
        StateHelper stateHelper = StateHelper.LIZ;
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        stateHelper.getClass();
        StateHelper.LJJ(mHolderContext, 14);
    }

    public final TextView getTextView() {
        TextView textView = this.textView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("textView");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        RecallTextRewriteViewModel recallTextRewriteViewModel;
        LiveData liveData;
        super.onDetachedFromWindow();
        if (TextRecallRewriteExperiment.LIZ() && (recallTextRewriteViewModel = this.recallTextRewriteViewModel) != null && (liveData = (LiveData) recallTextRewriteViewModel.b.getValue()) != null) {
            liveData.removeObserver(this.observerRefreshRecalledMsg);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() throws JSONException {
        RecallTextRewriteViewModel recallTextRewriteViewModel;
        LiveData liveData;
        super.onAttachedToWindow();
        if (TextRecallRewriteExperiment.LIZ() && (recallTextRewriteViewModel = this.recallTextRewriteViewModel) != null && (liveData = (LiveData) recallTextRewriteViewModel.b.getValue()) != null) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            liveData.observe((ComponentActivity) context, this.observerRefreshRecalledMsg);
        }
    }

    private final void setTextViewPadding() {
        float f = 8;
        boolean z = true;
        float f2 = 2;
        getTextView().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        TextView textView = getTextView();
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ == null || !cellInteractLIZ.isWallpaperFinalSet()) {
            z = false;
        }
        MessageViewHelper.LJIILL(getItemView().getContext(), textView, z);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI, androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((ChatRoomState) obj);
    }

    public final void setTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.textView = textView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        C1754270vdu.LJFF().LJJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI
    public void onChanged(ChatRoomState t2) {
        InterceptTouchLinearLayout interceptTouchLinearLayout;
        boolean z;
        Intrinsics.checkNotNullParameter(t2, "t");
        View mMyView = getMMyView();
        if ((mMyView instanceof InterceptTouchLinearLayout) && (interceptTouchLinearLayout = (InterceptTouchLinearLayout) mMyView) != null) {
            if (t2 != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.rm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setTextView((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (TextRecallRewriteExperiment.LIZ()) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.recallTextRewriteViewModel = C577350Mdu.LIZ((FragmentActivity) context);
        }
    }

    private final void bindTips(Message message) {
        NoticeCellLogic noticeCellLogic;
        NoticeCellLogic noticeCellLogic2;
        NoticeCellLogic noticeCellLogic3;
        Object objLJII = GsonUtil.LJII(TextContent.class, message.getContent());
        DefaultFlavorService.LIZIZ().LJJIJ();
        if (PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ()) && message.isSelf() && objLJII != null) {
            if (C1729600v07.LJIILL(message) != null) {
                CellInteract cellInteractLIZ = getMHolderContext().LIZ();
                if (cellInteractLIZ != null && (noticeCellLogic3 = (NoticeCellLogic) cellInteractLIZ.LJIJI(NoticeCellLogic.class)) != null) {
                    noticeCellLogic3.setTipsForRecall();
                    return;
                }
                return;
            }
            CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
            if (cellInteractLIZ2 == null || (noticeCellLogic2 = (NoticeCellLogic) cellInteractLIZ2.LJIJI(NoticeCellLogic.class)) == null) {
                return;
            }
            noticeCellLogic2.hideNotice();
            return;
        }
        CellInteract cellInteractLIZ3 = getMHolderContext().LIZ();
        if (cellInteractLIZ3 != null && (noticeCellLogic = (NoticeCellLogic) cellInteractLIZ3.LJIJI(NoticeCellLogic.class)) != null) {
            noticeCellLogic.hideNotice();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((SystemState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI
    public void onBindState(SystemState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState(state, i, payloads);
        Message message = state.getMessage();
        if (message == null) {
            return;
        }
        if (!TextRecallRewriteExperiment.LIZ()) {
            getTextView().setText(C577340Mdt.LIZIZ(message));
        }
        bindTips(message);
        RecallTextRewriteViewModel recallTextRewriteViewModel = this.recallTextRewriteViewModel;
        if (recallTextRewriteViewModel != null) {
            recallTextRewriteViewModel.Zk1(message);
        }
        if (!((Boolean) IMAbRecallNoticeNotDeleteExperiment.LIZ.getValue()).booleanValue()) {
            C559610LqO.LIZJ(message);
        }
        setTextViewPadding();
        updateMsgTimeLine();
    }
}
