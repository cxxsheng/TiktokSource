package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble;

import X.C05I4;
import X.C0FXG;
import X.C1751100vYn;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.RefCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textonceview.TextOnceViewCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AbsTextCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextCellLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public class DressUpCellUI extends StubCellUI<DressUpState> {
    public C1751100vYn audioHelper;
    public Message currentMessage;
    public final Lazy dressBubbleServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 325));
    public final Observer<Boolean> dressUpButtonShow = new AObjectS151S0100000_13(this, 59);

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.e5k;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1ba5;
    }

    private final void hideBtn() {
        setDressUpBtnVisibility(8);
    }

    public final View getContainerView() {
        return getMMyView();
    }

    public final DressBubbleServiceLogic getDressBubbleServiceLogic() {
        return (DressBubbleServiceLogic) this.dressBubbleServiceLogic$delegate.getValue();
    }

    public final void requestShowDressUpBtn() {
        if (canShowDressUpBtn()) {
            inflate();
            showBtn();
        } else {
            hideBtn();
            fixContentViewMaxWidth(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        MutableLiveData<Boolean> mutableLiveData;
        super.unBind();
        DressBubbleServiceLogic dressBubbleServiceLogic = getDressBubbleServiceLogic();
        if (dressBubbleServiceLogic != null && (mutableLiveData = dressBubbleServiceLogic.g) != null) {
            mutableLiveData.removeObserver(this.dressUpButtonShow);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean canShowDressUpBtn() {
        C1751100vYn c1751100vYn;
        DressUpState dressUpState = (DressUpState) getMState();
        if (dressUpState == null || !dressUpState.getShow() || (c1751100vYn = this.audioHelper) == null) {
            return false;
        }
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        if (c1751100vYn.LIZJ(message)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showBtn() {
        boolean zIsWallpaperFinalSet;
        Message message;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            zIsWallpaperFinalSet = cellInteractLIZ.isWallpaperFinalSet();
        } else {
            zIsWallpaperFinalSet = false;
        }
        adaptWallpaperBg(zIsWallpaperFinalSet);
        setDressUpBtnVisibility(0);
        DressBubbleServiceLogic dressBubbleServiceLogic = getDressBubbleServiceLogic();
        if (dressBubbleServiceLogic != null) {
            DressUpState dressUpState = (DressUpState) getMState();
            if (dressUpState != null) {
                message = dressUpState.getMessage();
            } else {
                message = null;
            }
            dressBubbleServiceLogic.LJIJJLI(message);
        }
        fixContentViewMaxWidth(true);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMMyView(), new ACListenerS40S0100000_2(this, 2405));
        if (!(this instanceof ContentDressBubbleCellUI)) {
            IMViewExtKt.LIZJ(getMMyView(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public final void setDressUpBtnVisibility(int i) {
        if (getMMyView().getVisibility() != i) {
            getMMyView().setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void adaptWallpaperBg(boolean z) {
        Integer commonBgRes;
        Integer wallPaperBgRes;
        View mMyView = getMMyView();
        Drawable drawable = null;
        if (z) {
            DressUpState dressUpState = (DressUpState) getMState();
            if (dressUpState != null && (wallPaperBgRes = dressUpState.getWallPaperBgRes()) != null) {
                drawable = ContextCompat.getDrawable(getMHolderContext().getContext(), wallPaperBgRes.intValue());
            }
        } else {
            DressUpState dressUpState2 = (DressUpState) getMState();
            if (dressUpState2 != null && (commonBgRes = dressUpState2.getCommonBgRes()) != null) {
                drawable = ContextCompat.getDrawable(getMHolderContext().getContext(), commonBgRes.intValue());
            }
        }
        mMyView.setBackground(drawable);
    }

    private final void fixContentViewMaxWidth(boolean z) {
        AbsTextCellLogic absTextCellLogic;
        RefCellLogic refCellLogic;
        AbsTextCellLogic absTextCellLogic2;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absTextCellLogic2 = (AbsTextCellLogic) cellInteractLIZ.LJIJI(TextCellLogic.class)) != null) {
            absTextCellLogic2.updateTextMaxWidth(z);
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 != null && (refCellLogic = (RefCellLogic) cellInteractLIZ2.LJIJI(RefCellLogic.class)) != null) {
            refCellLogic.setIsLimitedWidth(z);
        }
        CellInteract cellInteractLIZ3 = getMHolderContext().LIZ();
        if (cellInteractLIZ3 != null && (absTextCellLogic = (AbsTextCellLogic) cellInteractLIZ3.LJIJI(TextOnceViewCellLogic.class)) != null) {
            absTextCellLogic.updateTextMaxWidth(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((DressUpState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(DressUpState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        hideBtn();
        if (this.audioHelper == null) {
            this.audioHelper = (C1751100vYn) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "audio_helper");
        }
        Message message = state.getMessage();
        if (message == null) {
            return;
        }
        this.currentMessage = message;
        if (state.getMessage().isSelf()) {
            return;
        }
        try {
            DressBubbleServiceLogic dressBubbleServiceLogic = getDressBubbleServiceLogic();
            if (dressBubbleServiceLogic != null) {
                Context context = getMMyView().getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C0FXG.LIZLLL(dressBubbleServiceLogic.g, CommonExtKt.LJIIIZ((FragmentActivity) context), this.dressUpButtonShow);
                requestShowDressUpBtn();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.dressbubble.DressUpCellUI", "obista1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.CHAT_BUBBLE, "observe ShowDressBtn error");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
