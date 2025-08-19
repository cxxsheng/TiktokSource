package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.manager;

import X.AbstractC1060450daq;
import X.C082300Ck;
import X.C1044620dBJ;
import X.C1055690dTA;
import X.C1060190daQ;
import X.C964500b65;
import X.InterfaceC1060210daS;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS110S0100000_23;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.experiment.CommentComponentCommunicateNewSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentInputNewArchPublishBtnUiFixSettings;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RightPublishBtnManager extends AbstractC1060450daq {
    public Disposable LJ;
    public BehaviorSubject<Boolean> LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RightPublishBtnManager(C1055690dTA inputContext) {
        super(inputContext);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
    }

    public final void LIZLLL(C964500b65 c964500b65) {
        InterfaceC1060210daS interfaceC1060210daS;
        if (!CommentComponentCommunicateNewSettings.LIZ()) {
            C1060190daQ c1060190daQ = InterfaceC1060210daS.d0;
            C1055690dTA c1055690dTA = this.LIZ;
            c1060190daQ.getClass();
            InterfaceC1060210daS interfaceC1060210daSLIZ = C1060190daQ.LIZ(c1055690dTA);
            if (interfaceC1060210daSLIZ != null) {
                interfaceC1060210daSLIZ.De0(c964500b65);
                return;
            }
            return;
        }
        StateViewModel<?> stateViewModel = this.LIZLLL;
        if (stateViewModel == null || (interfaceC1060210daS = (InterfaceC1060210daS) stateViewModel.al1(InterfaceC1060210daS.class)) == null) {
            return;
        }
        interfaceC1060210daS.De0(c964500b65);
    }

    @Override // X.AbstractC1060450daq
    public final void LIZJ(boolean z, boolean z2) {
        if (!z2 && C082300Ck.LIZ == 1) {
            LIZLLL(new C964500b65(z, 0L));
            return;
        }
        BehaviorSubject<Boolean> behaviorSubject = this.LJFF;
        if (behaviorSubject == null) {
            return;
        }
        behaviorSubject.onNext(Boolean.valueOf(z));
    }

    @Override // X.AbstractC1060450daq
    public final void LIZ(View rootView, StateViewModel<?> viewModel) {
        Disposable disposableSubscribe;
        Observable<Boolean> observableDebounce;
        Observable<Boolean> observableSubscribeOn;
        Observable<Boolean> observableObserveOn;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        super.LIZ(rootView, viewModel);
        this.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ebz);
        this.LIZJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ebv);
        if (((Number) CommentInputNewArchPublishBtnUiFixSettings.LIZ.getValue()).intValue() == 1) {
            ViewGroup viewGroup = this.LIZJ;
            if (viewGroup != null) {
                viewGroup.setPadding(0, 0, UnitUtils.dp2px(10), 0);
            }
            C1044620dBJ.LJJJZ(this.LIZJ, -2);
        }
        ViewGroup viewGroup2 = this.LIZJ;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS42S0100000_4(viewModel, 192));
        }
        TouchAnimationUtils.LIZIZ(0.5f, this.LIZJ);
        if (this.LIZ.f) {
            return;
        }
        ViewGroup viewGroup3 = this.LIZJ;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        BehaviorSubject<Boolean> behaviorSubjectCreate = BehaviorSubject.create();
        this.LJFF = behaviorSubjectCreate;
        if (behaviorSubjectCreate != null && (observableDebounce = behaviorSubjectCreate.debounce(150L, TimeUnit.MILLISECONDS)) != null && (observableSubscribeOn = observableDebounce.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 305), 44));
        } else {
            disposableSubscribe = null;
        }
        this.LJ = disposableSubscribe;
        TextView textView = this.LIZIZ;
        if (textView != null) {
            textView.setBackgroundResource(R.drawable.__res_0x7f0808b3);
        }
        TextView textView2 = this.LIZIZ;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.b.getResources(), R.color.ConstTextInverse));
        }
        TextView textView3 = this.LIZIZ;
        if (textView3 != null) {
            textView3.setAlpha(1.0f);
        }
    }
}
