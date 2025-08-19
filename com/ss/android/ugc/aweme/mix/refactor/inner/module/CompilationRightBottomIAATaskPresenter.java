package com.ss.android.ugc.aweme.mix.refactor.inner.module;

import X.C0XNL;
import X.C1345490l0a;
import X.C1693260u3V;
import X.C1694520u5X;
import X.C1697090u9g;
import X.C1699130uCy;
import X.InterfaceC1655406Tl;
import Y.AConsumerS100S0100000_13;
import Y.AUListenerS198S0100000_13;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletDetailGuideResponse;
import com.ss.android.ugc.aweme.payment.trackevent.ContentType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationRightBottomIAATaskPresenter extends DetailFeedQPresenter<CompilationPageParam> {
    public final String a;
    public Disposable b;
    public DoubleBallLoadingDialog c;
    public TextView d;
    public View e;
    public DetailAwemeQModel f;
    public ValueAnimator g;
    public ValueAnimator h;
    public boolean i;
    public boolean j;
    public final Lazy k;

    public final MixVideoParam U() {
        return ((CompilationPageParam) getDetailFeedContext().LJJIL()).getMixParam();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.c;
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.dismiss();
        }
        this.c = null;
    }

    public final void V() {
        TextView textView = this.d;
        if (textView == null) {
            return;
        }
        if (textView.getVisibility() == 8) {
            this.i = true;
            return;
        }
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        TextView textView2 = this.d;
        Intrinsics.checkNotNull(textView2);
        ValueAnimator duration = ValueAnimator.ofInt(textView2.getLayoutParams().width, 0).setDuration(500L);
        this.h = duration;
        if (duration != null) {
            duration.addUpdateListener(new AUListenerS198S0100000_13(this, 22));
        }
        ValueAnimator valueAnimator3 = this.h;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        super.onFirstBind(qModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationRightBottomIAATaskPresenter(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = "CompilationRightBottomIAAPresenter";
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 633));
    }

    public final HashMap<String, String> T(Aweme aweme) {
        String mixId;
        String aid;
        String authorUid;
        String string;
        String playletFromGroupId;
        String eventType;
        FeedParam feedParamLJJIL;
        String previousPage;
        FeedParam feedParamLJJIL2;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        HashMap<String, String> map = new HashMap<>();
        String str = "";
        if (aweme == null || (mixId = aweme.getMixId()) == null) {
            mixId = "";
        }
        map.put("ce_content_id", mixId);
        map.put("ce_content_type", ContentType.MIX.getValue());
        map.put("is_playlet_compilation", ProfileManager.VERSION);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        map.put("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        map.put("author_id", authorUid);
        if (aweme == null || (mixInfo = aweme.getMixInfo()) == null || (mixStatisStruct = mixInfo.statis) == null || (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) == null) {
            string = "0";
        }
        map.put("episode_rank", string);
        if (aweme == null || (playletFromGroupId = aweme.getPlayletFromGroupId()) == null) {
            playletFromGroupId = "";
        }
        map.put("from_group_id", playletFromGroupId);
        IDetailFeedContext<CompilationPageParam> detailFeedContext = getDetailFeedContext();
        if (detailFeedContext == null || (feedParamLJJIL2 = detailFeedContext.LJJIL()) == null || (eventType = feedParamLJJIL2.getEventType()) == null) {
            eventType = "";
        }
        map.put("enter_from", eventType);
        IDetailFeedContext<CompilationPageParam> detailFeedContext2 = getDetailFeedContext();
        if (detailFeedContext2 != null && (feedParamLJJIL = detailFeedContext2.LJJIL()) != null && (previousPage = feedParamLJJIL.getPreviousPage()) != null) {
            str = previousPage;
        }
        map.put("previous_page", str);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(final QModel qModel) {
        MixStruct mixInfo;
        Aweme aweme;
        MixStruct mixInfo2;
        String uid;
        String eventType;
        Aweme aweme2;
        Aweme aweme3;
        String str;
        FeedParam feedParamLJJIL;
        User author;
        super.onBind(qModel);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b_3_res_0x7f0a12c5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tm7);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            UtilityKotlinExtentionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false);
        }
        if (!(qModel instanceof DetailAwemeQModel)) {
            return;
        }
        DetailAwemeQModel detailAwemeQModel = (DetailAwemeQModel) qModel;
        this.f = detailAwemeQModel;
        Aweme aweme4 = detailAwemeQModel.getAweme();
        if (aweme4 != null && (mixInfo = aweme4.getMixInfo()) != null && mixInfo.isIaa == 1 && (aweme = detailAwemeQModel.getAweme()) != null && (mixInfo2 = aweme.getMixInfo()) != null && C1699130uCy.LJIJ(mixInfo2)) {
            Aweme aweme5 = detailAwemeQModel.getAweme();
            Aweme aweme6 = null;
            if (aweme5 != null && (author = aweme5.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (!Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
                View view = this.e;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJ(view, true);
                }
                IDetailFeedContext<CompilationPageParam> detailFeedContext = getDetailFeedContext();
                if (detailFeedContext == null || (feedParamLJJIL = detailFeedContext.LJJIL()) == null || (eventType = feedParamLJJIL.getEventType()) == null) {
                    eventType = "";
                }
                DetailAwemeQModel detailAwemeQModel2 = this.f;
                if (detailAwemeQModel2 != null) {
                    aweme2 = detailAwemeQModel2.getAweme();
                } else {
                    aweme2 = null;
                }
                HashMap<String, String> mapT = T(aweme2);
                C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
                DetailAwemeQModel detailAwemeQModel3 = this.f;
                if (detailAwemeQModel3 != null) {
                    aweme3 = detailAwemeQModel3.getAweme();
                } else {
                    aweme3 = null;
                }
                if (c1694520u5X.LJIIJJI(aweme3)) {
                    str = "long";
                } else {
                    str = "short";
                }
                mapT.put("button_status", str);
                DetailAwemeQModel detailAwemeQModel4 = this.f;
                if (detailAwemeQModel4 != null) {
                    aweme6 = detailAwemeQModel4.getAweme();
                }
                C1697090u9g.LJIILJJIL(eventType, "ce_iaacontent_entrance_show", mapT, aweme6, null);
                if (c1694520u5X.LJIIJJI(detailAwemeQModel.getAweme())) {
                    V();
                } else {
                    TextView textView = this.d;
                    if (textView != null && textView.getVisibility() != 0 && !this.j && !this.i) {
                        TextView textView2 = this.d;
                        if (textView2 != null) {
                            textView2.setText("免费看");
                        }
                        TextView textView3 = this.d;
                        Intrinsics.checkNotNull(textView3);
                        TextPaint paint = textView3.getPaint();
                        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                        int iMeasureText = (int) paint.measureText("免费看");
                        ValueAnimator valueAnimator = this.h;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator valueAnimator2 = this.g;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator duration = ValueAnimator.ofInt(0, iMeasureText).setDuration(500L);
                        this.g = duration;
                        if (duration != null) {
                            duration.addUpdateListener(new AUListenerS198S0100000_13(this, 23));
                        }
                        ValueAnimator valueAnimator3 = this.g;
                        if (valueAnimator3 != null) {
                            valueAnimator3.start();
                        }
                    }
                }
                View view2 = this.e;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.mix.refactor.inner.module.CompilationRightBottomIAATaskPresenter.onBind.1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            ViewEventTracker.onViewClick(view3);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view3);
                            } else {
                                OperateMonitor.onClick(view3, AnonymousClass1.class.getName());
                                LIZ(this, view3);
                            }
                        }

                        public static void LIZ(AnonymousClass1 anonymousClass1, View view3) {
                            DoubleBallLoadingDialog doubleBallLoadingDialog;
                            String eventType2;
                            Aweme aweme7;
                            Aweme aweme8;
                            String str2;
                            Aweme aweme9;
                            Aweme aweme10;
                            long j;
                            Disposable disposableSubscribe;
                            Observable<PlayletDetailGuideResponse> observableSubscribeOn;
                            Observable<PlayletDetailGuideResponse> observableObserveOn;
                            MixStatisStruct mixStatisStruct;
                            FeedParam feedParamLJJIL2;
                            String simpleName = null;
                            if ((CompilationRightBottomIAATaskPresenter.this.getView().getContext() instanceof FragmentActivity) && ((doubleBallLoadingDialog = CompilationRightBottomIAATaskPresenter.this.c) == null || !doubleBallLoadingDialog.isShowing())) {
                                CompilationRightBottomIAATaskPresenter compilationRightBottomIAATaskPresenter = CompilationRightBottomIAATaskPresenter.this;
                                IDetailFeedContext<CompilationPageParam> detailFeedContext2 = compilationRightBottomIAATaskPresenter.getDetailFeedContext();
                                if (detailFeedContext2 == null || (feedParamLJJIL2 = detailFeedContext2.LJJIL()) == null || (eventType2 = feedParamLJJIL2.getEventType()) == null) {
                                    eventType2 = "";
                                }
                                DetailAwemeQModel detailAwemeQModel5 = compilationRightBottomIAATaskPresenter.f;
                                if (detailAwemeQModel5 != null) {
                                    aweme7 = detailAwemeQModel5.getAweme();
                                } else {
                                    aweme7 = null;
                                }
                                HashMap<String, String> mapT2 = compilationRightBottomIAATaskPresenter.T(aweme7);
                                C1694520u5X c1694520u5X2 = C1694520u5X.LIZIZ;
                                DetailAwemeQModel detailAwemeQModel6 = compilationRightBottomIAATaskPresenter.f;
                                if (detailAwemeQModel6 != null) {
                                    aweme8 = detailAwemeQModel6.getAweme();
                                } else {
                                    aweme8 = null;
                                }
                                if (c1694520u5X2.LJIIJJI(aweme8)) {
                                    str2 = "long";
                                } else {
                                    str2 = "short";
                                }
                                mapT2.put("button_status", str2);
                                DetailAwemeQModel detailAwemeQModel7 = compilationRightBottomIAATaskPresenter.f;
                                if (detailAwemeQModel7 != null) {
                                    aweme9 = detailAwemeQModel7.getAweme();
                                } else {
                                    aweme9 = null;
                                }
                                C1697090u9g.LJIILJJIL(eventType2, "ce_iaacontent_entrance_click", mapT2, aweme9, null);
                                Context context = CompilationRightBottomIAATaskPresenter.this.getView().getContext();
                                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                                Activity activity = (Activity) context;
                                if (!activity.isFinishing() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(activity)) {
                                    CompilationRightBottomIAATaskPresenter compilationRightBottomIAATaskPresenter2 = CompilationRightBottomIAATaskPresenter.this;
                                    C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                                    DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                                    InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0M2G
                                        @Override // X.InterfaceC1655406Tl
                                        public final void LIZ() {
                                        }
                                    };
                                    c1345490l0a.getClass();
                                    DoubleBallLoadingDialog doubleBallLoadingDialogLIZIZ = C1345490l0a.LIZIZ(activity, cancelType, interfaceC1655406Tl);
                                    doubleBallLoadingDialogLIZIZ.setNoMessage();
                                    doubleBallLoadingDialogLIZIZ.setBackgroundEmpty();
                                    compilationRightBottomIAATaskPresenter2.c = doubleBallLoadingDialogLIZIZ;
                                }
                                DetailAwemeQModel detailAwemeQModel8 = (DetailAwemeQModel) qModel;
                                if (detailAwemeQModel8 != null && (aweme10 = detailAwemeQModel8.getAweme()) != null) {
                                    String mixId = aweme10.getMixId();
                                    String aid = aweme10.getAid();
                                    MixStruct mixInfo3 = aweme10.getMixInfo();
                                    if (mixInfo3 != null && (mixStatisStruct = mixInfo3.statis) != null) {
                                        j = mixStatisStruct.currentEpisode;
                                    } else {
                                        j = 0;
                                    }
                                    if (mixId != null && aid != null) {
                                        Disposable disposable = CompilationRightBottomIAATaskPresenter.this.b;
                                        if (disposable != null) {
                                            disposable.dispose();
                                        }
                                        CompilationRightBottomIAATaskPresenter compilationRightBottomIAATaskPresenter3 = CompilationRightBottomIAATaskPresenter.this;
                                        compilationRightBottomIAATaskPresenter3.b = null;
                                        Observable<PlayletDetailGuideResponse> playletDetailGuide = C1693260u3V.LIZIZ.getPlayletDetailGuide(mixId, aid, j, null, 0L, 0, null, 0L, 0);
                                        if (playletDetailGuide != null && (observableSubscribeOn = playletDetailGuide.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS917S0100000_33(CompilationRightBottomIAATaskPresenter.this, 424), 92), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(CompilationRightBottomIAATaskPresenter.this, 576), 92));
                                        } else {
                                            disposableSubscribe = null;
                                        }
                                        compilationRightBottomIAATaskPresenter3.b = disposableSubscribe;
                                    }
                                }
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(anonymousClass1.toString());
                                    sb.append(',');
                                    if (view3 != null) {
                                        simpleName = view3.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.inn1.mod.CompilationRightBottomIAATaskPresenter$onBind$1", "com_ss_android_ugc_aweme_mix_refactor_inner_module_CompilationRightBottomIAATaskPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }
        }
    }
}
