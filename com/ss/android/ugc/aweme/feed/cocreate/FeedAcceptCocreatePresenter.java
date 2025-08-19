package com.ss.android.ugc.aweme.feed.cocreate;

import X.AbstractC1079860e69;
import X.C14F0;
import X.C14F1;
import X.C21619819cX;
import X.C21620319cc;
import X.C23571095i;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS57S0100000_20;
import Y.AObjectS157S0100000_19;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.BtnUnit;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class FeedAcceptCocreatePresenter extends AbstractC1079860e69 implements IFeedBottomBtnPresenter {
    public final IFeedBottomBtnAbility a;
    public DuxButton c;
    public DuxButton d;
    public boolean e;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 108));
    public final AObjectS157S0100000_19 f = new AObjectS157S0100000_19(this, 53);

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        return IFeedBottomBtnPresenter.DefaultImpls.provideShowTrackParams(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    public FeedAcceptCocreatePresenter(IFeedBottomBtnAbility iFeedBottomBtnAbility) {
        this.a = iFeedBottomBtnAbility;
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        return U(aweme, videoItemParams);
    }

    public static boolean T(Aweme aweme) {
        List<CommonBtnInfoStruct> list;
        String str;
        CommonBtnStruct commonBtnStruct = aweme.commonButton;
        if (commonBtnStruct != null && (list = commonBtnStruct.buttonList) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = ((CommonBtnInfoStruct) it.next()).basicInfo;
                if (commonBtnBasicInfoStruct != null) {
                    str = commonBtnBasicInfoStruct.btnName;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "accept_cocreate")) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Subscribe
    public final void onCoCreatorActionResultEvent(C23571095i event) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!hasBind()) {
            return;
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(event.LIZ.getAid(), aid) && event.LIZJ) {
            IFeedBottomBtnAbility iFeedBottomBtnAbility = this.a;
            if (iFeedBottomBtnAbility == null) {
                getQContext().getUiManager().setVisibility(FeedAcceptCocreateModule.class, 8);
            } else {
                iFeedBottomBtnAbility.LIZIZ();
            }
        }
    }

    @Override // X.AbstractC1079860e69
    public final void bind(VideoItemParams videoItemParams) {
        Aweme aweme;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        FeedBottomBtnTemplateView feedBottomBtnTemplateView;
        List<BtnUnit> list;
        Object next;
        C14F1 c14f1LIZ;
        List<BtnUnit> list2;
        C14F1 c14f1LIZ2;
        super.bind(videoItemParams);
        if (this.a != null && videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (commonBtnBasicInfoStructLIZ = this.a.LIZ(aweme)) != null) {
            View view = getView();
            Object obj = null;
            if ((view instanceof FeedBottomBtnTemplateView) && (feedBottomBtnTemplateView = (FeedBottomBtnTemplateView) view) != null && (list = commonBtnBasicInfoStructLIZ.buttons) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((BtnUnit) next).position == 1) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                BtnUnit btnUnit = (BtnUnit) next;
                if (btnUnit != null && (c14f1LIZ = C14F0.LIZ(btnUnit)) != null && (list2 = commonBtnBasicInfoStructLIZ.buttons) != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (((BtnUnit) next2).position == 2) {
                            obj = next2;
                            break;
                        }
                    }
                    BtnUnit btnUnit2 = (BtnUnit) obj;
                    if (btnUnit2 != null && (c14f1LIZ2 = C14F0.LIZ(btnUnit2)) != null) {
                        feedBottomBtnTemplateView.LIZJ(c14f1LIZ, new ACListenerS57S0100000_20(this, 95), c14f1LIZ2, new ACListenerS57S0100000_20(this, 96));
                        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.cocreate.FeedAcceptCocreatePresenter.bind.3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Handler handlerMain = QExecutor.INSTANCE.main();
                                final FeedAcceptCocreatePresenter feedAcceptCocreatePresenter = FeedAcceptCocreatePresenter.this;
                                handlerMain.post(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.cocreate.FeedAcceptCocreatePresenter.bind.3.1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        feedAcceptCocreatePresenter.a.showBtn(AFLambdaS398S0000000_40.get$arr$(43));
                                    }
                                });
                            }
                        });
                    }
                }
            }
        }
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        if (this.a != null) {
            EventBusWrapper.register(this);
            return;
        }
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() == null || videoItemParams.getAweme().getAid() == null) {
                return;
            }
            DuxButton duxButton = (DuxButton) getQuery().find(R.id.cd9).view();
            this.c = duxButton;
            DuxButton duxButton2 = null;
            if (duxButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("acceptButton");
                duxButton = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS33S0200000_20(this, duxButton, 37));
            DuxButton duxButton3 = (DuxButton) getQuery().find(R.id.cm0).view();
            this.d = duxButton3;
            if (duxButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rejectButton");
                duxButton3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS33S0200000_20(this, duxButton3, 38));
            if (C21620319cc.LIZIZ.LIZJ().LIZIZ() != null) {
                DuxButton duxButton4 = this.c;
                if (duxButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acceptButton");
                    duxButton4 = null;
                }
                duxButton4.setTextSize(1, r2.LIZ);
                DuxButton duxButton5 = this.d;
                if (duxButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rejectButton");
                    duxButton5 = null;
                }
                duxButton5.setTextSize(1, r2.LIZ);
                DuxButton duxButton6 = this.c;
                if (duxButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acceptButton");
                    duxButton6 = null;
                }
                float f = 8;
                duxButton6.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                DuxButton duxButton7 = this.d;
                if (duxButton7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rejectButton");
                } else {
                    duxButton2 = duxButton7;
                }
                duxButton2.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else if (C21619819cX.LIZ()) {
                int iLIZJ = C21619819cX.LIZJ(14, false);
                DuxButton duxButton8 = this.c;
                if (duxButton8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acceptButton");
                    duxButton8 = null;
                }
                float f2 = iLIZJ;
                duxButton8.setTextSize(0, f2);
                DuxButton duxButton9 = this.d;
                if (duxButton9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rejectButton");
                    duxButton9 = null;
                }
                duxButton9.setTextSize(0, f2);
                DuxButton duxButton10 = this.c;
                if (duxButton10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acceptButton");
                    duxButton10 = null;
                }
                float f3 = 8;
                duxButton10.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                DuxButton duxButton11 = this.d;
                if (duxButton11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rejectButton");
                } else {
                    duxButton2 = duxButton11;
                }
                duxButton2.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            EventBusWrapper.register(this);
            tryShowModule(videoItemParams);
        }
    }

    public final boolean U(Aweme aweme, VideoItemParams videoItemParams) {
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        if (BottomActionReverseConfig.LIZIZ(aweme, getDelegate().LIZ(videoItemParams), videoItemParams.getEventType(), null)) {
            return false;
        }
        if ((this.a == null && T(aweme)) || !CoCreatorUtils.LJFF(aweme) || (cooperationInfoStruct = aweme.cooperationInfo) == null || (list = cooperationInfoStruct.coCreators) == null) {
            return false;
        }
        for (CoCreatorStruct coCreatorStruct : list) {
            if (TextUtils.equals(coCreatorStruct.uid, AccountProxyService.userService().getCurUserId()) && coCreatorStruct.inviteStatus == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    @Override // X.AbstractC1079860e69, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mustBind(com.ss.android.ugc.aweme.kiwi.model.QModel r9, com.ss.android.ugc.aweme.kiwi.ui.QUIManager r10) {
        /*
            r8 = this;
            super.mustBind(r9, r10)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.videoItemParams
            if (r0 != 0) goto L8
            return
        L8:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r6 = 1
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
            java.lang.String r0 = "getAweme(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = T(r1)
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility r0 = r8.a
            if (r0 == 0) goto L2f
        L24:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.videoItemParams
            X.0cfr r7 = r0.feedItemFragment
            if (r7 != 0) goto L30
            return
        L2b:
            com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility r0 = r8.a
            if (r0 == 0) goto L24
        L2f:
            return
        L30:
            boolean r0 = r8.e
            if (r0 == 0) goto L35
            return
        L35:
            r5 = 0
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7, r5)     // Catch: java.lang.Throwable -> L4a
            java.lang.Class<com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM> r0 = com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L4a
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = (com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM) r0     // Catch: java.lang.Throwable -> L4a
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r5 = r0.b     // Catch: java.lang.Throwable -> L4a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4a
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4a
            goto L5d
        L4a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.coc.fee202"
            java.lang.String r2 = "musbi"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L5d:
            if (r5 == 0) goto L66
            Y.AObjectS157S0100000_19 r0 = r8.f
            r5.observe(r7, r0)
            r8.e = r6
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cocreate.FeedAcceptCocreatePresenter.mustBind(com.ss.android.ugc.aweme.kiwi.model.QModel, com.ss.android.ugc.aweme.kiwi.ui.QUIManager):void");
    }
}
