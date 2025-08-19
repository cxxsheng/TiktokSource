package com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea;

import X.C0UU0;
import X.C1711260uWX;
import X.C1713400uZz;
import X.C1716810ufU;
import X.C1716840ufX;
import X.C1716850ufY;
import X.C1717040ufr;
import X.C1717490uga;
import X.C1717800uh5;
import X.C1718320uhv;
import X.C1718540uiH;
import X.C1718680uiV;
import X.C568870MCs;
import X.C777120UTr;
import X.C777180UTx;
import X.C777190UTy;
import X.InterfaceC1721300umj;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMessageWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMessageWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.DrawerConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AudioWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AudioWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.CameraWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.CameraWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.GifSearchWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.GifSearchWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.InputSilentBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.InputSilentBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.InputTipsLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.InputTipsUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetUI;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.input.silent.ThreadSilentServiceManager;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS145S0110000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes29.dex */
public final class ThreadChatBottomArea extends ChatBottomRipsUI {
    public final ThreadSilentServiceManager threadSilentServiceManager;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomRipsUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean isSilent() {
        MutableLiveData<C1711260uWX> mutableLiveData;
        C1711260uWX value;
        ThreadSilentServiceManager threadSilentServiceManager = this.threadSilentServiceManager;
        if (threadSilentServiceManager == null || (mutableLiveData = threadSilentServiceManager.k) == null || (value = mutableLiveData.getValue()) == null || !value.LIZ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomRipsUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        attach(new ALambdaS145S0110000_34(isSilent(), this, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadChatBottomArea(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.threadSilentServiceManager = (ThreadSilentServiceManager) getInjectionAware().LIZ(ThreadSilentServiceManager.class, null);
    }

    public final List<InterfaceC1721300umj> configInput(DisplayTiming displayTiming) {
        ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(this, displayTiming, 10);
        C1717800uh5 c1717800uh5 = new C1717800uh5(0);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS559S0200000_34, 0);
        ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 194);
        C1717800uh5 c1717800uh52 = new C1717800uh5(1);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_34, 0);
        ALambdaS559S0200000_34 aLambdaS559S0200000_342 = new ALambdaS559S0200000_34(this, displayTiming, 11);
        C1718540uiH c1718540uiH = new C1718540uiH(0);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS559S0200000_342, 0);
        ALambdaS559S0200000_34 aLambdaS559S0200000_343 = new ALambdaS559S0200000_34(this, displayTiming, 12);
        C1718540uiH c1718540uiH2 = new C1718540uiH(1);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS559S0200000_343, 0);
        ALambdaS559S0200000_34 aLambdaS559S0200000_344 = new ALambdaS559S0200000_34(this, displayTiming, 13);
        C1718540uiH c1718540uiH3 = new C1718540uiH(2);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS559S0200000_344, 0);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new DrawerConfig[]{new DrawerConfig(aLambdaS559S0200000_34, CameraWidgetUI.class, CameraWidgetLogic.class, C777120UTr.class, c1717800uh5), new DrawerConfig(aLambdaS865S0100000_34, GifSearchWidgetUI.class, GifSearchWidgetLogic.class, C0UU0.class, c1717800uh52), new DrawerConfig(aLambdaS559S0200000_342, AudioWidgetUI.class, AudioWidgetLogic.class, C1718320uhv.class, c1718540uiH), new DrawerConfig(aLambdaS559S0200000_343, EmojiWidgetUI.class, EmojiWidgetLogic.class, C777180UTx.class, c1718540uiH2), new DrawerConfig(aLambdaS559S0200000_344, PlusPanelWidgetUI.class, PlusPanelWidgetLogic.class, C777190UTy.class, c1718540uiH3)});
    }

    public final void doBind(List<? extends InterfaceC1721300umj> list, DisplayTiming displayTiming, boolean z) {
        DisplayTiming displayTiming2;
        InterfaceC1728110uxi ripsContext = getRipsContext();
        if (!(list instanceof List)) {
            list = null;
        }
        InputDrawerUI inputDrawerUI = new InputDrawerUI(ripsContext, list, displayTiming);
        linkToParent(inputDrawerUI);
        getRipsContext().bindInternal(inputDrawerUI, R.id._45w_res_0x7f0ac9b1, InputDrawerUI.class, InputDrawerLogic.class, C1717490uga.class);
        InputTipsUI inputTipsUI = new InputTipsUI(getRipsContext());
        linkToParent(inputTipsUI);
        getRipsContext().bindInternal(inputTipsUI, R.id.lym, InputTipsUI.class, InputTipsLogic.class, C1713400uZz.class);
        InterfaceC1728110uxi ripsContext2 = getRipsContext();
        if (z) {
            displayTiming2 = DisplayTiming.WithFirstFrame;
        } else {
            displayTiming2 = DisplayTiming.Lazy;
        }
        InputSilentBarUI inputSilentBarUI = new InputSilentBarUI(ripsContext2, displayTiming2);
        linkToParent(inputSilentBarUI);
        getRipsContext().bindInternal(inputSilentBarUI, R.id.yb0, InputSilentBarUI.class, InputSilentBarLogic.class, C1718680uiV.class);
        boolean z2 = C568870MCs.LIZ;
        if (C568870MCs.LIZ) {
            RefMessageWidgetUI refMessageWidgetUI = new RefMessageWidgetUI(getRipsContext());
            linkToParent(refMessageWidgetUI);
            getRipsContext().bindInternal(refMessageWidgetUI, R.id.tgv, RefMessageWidgetUI.class, RefMessageWidgetLogic.class, C1716850ufY.class);
            EditingMessageWidgetUI editingMessageWidgetUI = new EditingMessageWidgetUI(getRipsContext());
            linkToParent(editingMessageWidgetUI);
            getRipsContext().bindInternal(editingMessageWidgetUI, R.id.hin, EditingMessageWidgetUI.class, EditingMessageWidgetLogic.class, C1716840ufX.class);
            RecommendQuestionWidgetUI recommendQuestionWidgetUI = new RecommendQuestionWidgetUI(getRipsContext());
            linkToParent(recommendQuestionWidgetUI);
            getRipsContext().bindInternal(recommendQuestionWidgetUI, R.id.vmg, RecommendQuestionWidgetUI.class, RecommendQuestionWidgetLogic.class, C1716810ufU.class);
            QuickReplyWidgetUI quickReplyWidgetUI = new QuickReplyWidgetUI(getRipsContext());
            linkToParent(quickReplyWidgetUI);
            getRipsContext().bindInternal(quickReplyWidgetUI, R.id.ia__res_0x7f0a39bd, QuickReplyWidgetUI.class, QuickReplyWidgetLogic.class, C1717040ufr.class);
        }
    }
}
