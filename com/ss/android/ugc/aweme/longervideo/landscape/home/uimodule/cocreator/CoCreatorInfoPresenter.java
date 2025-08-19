package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator;

import X.C0HHR;
import X.C10K4;
import X.C1214150hak;
import X.C2227308hI;
import X.C2296908sW;
import X.C2298608sn;
import X.C2307808uH;
import X.C817760Vvn;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes45.dex */
public class CoCreatorInfoPresenter extends LandscapeFragmentBasePresenter {
    public final ArrayList<C2298608sn> u;

    public Query LLLILZJ() {
        return getQuery().find(R.id.d1a);
    }

    public Query LLLIZZ() {
        return getQuery().find(R.id._30x_res_0x7f0ac29a);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onUnBind() {
        super.onUnBind();
        Iterator<C2298608sn> it = this.u.iterator();
        while (it.hasNext()) {
            C2298608sn next = it.next();
            next.getClass();
            EventBusWrapper.unregister(next);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreatorInfoPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = new ArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        C2296908sW value;
        List<CoCreatorStruct> list;
        CoCreatorStruct coCreatorStruct;
        LandscapeFeedItem landscapeFeedItem;
        if (z && (value = LLJZIJLIL().T2.getValue()) != null && (list = value.LIZJ) != null && (coCreatorStruct = (CoCreatorStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (landscapeFeedItem = this.l) != null) {
            landscapeFeedItem.setCoCreatorModel(coCreatorStruct);
        }
    }

    public final void LLLJIL(boolean z) {
        int i;
        if (LLJZ().y4 != 0 || LLJZIJLIL().Yk1()) {
            return;
        }
        LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
        if (z) {
            i = 2;
        } else {
            i = 5;
        }
        landscapeActivityVMLLJZ.Ol1(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LLLILZ(com.ss.ugc.aweme.CoCreatorStruct r14) {
        /*
            r13 = this;
            java.lang.String r0 = "coCreator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r13.getQuery()
            r0 = 2131411610(0x7f0ac29a, float:1.844439E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r4 = r0.view()
            com.ss.android.ugc.aweme.base.ui.AnimationImageView r4 = (com.ss.android.ugc.aweme.base.ui.AnimationImageView) r4
            java.lang.String r1 = r14.uid
            if (r1 != 0) goto L1c
            java.lang.String r1 = ""
        L1c:
            int r0 = r14.followStatus
            LLLJ(r1, r0, r4)
            X.08sn r2 = new X.08sn
            android.view.View r0 = r13.getView()
            android.content.Context r3 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            android.view.View r5 = r13.getView()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r13.LLJZ()
            java.lang.String r6 = r0.g1
            java.lang.String r7 = "follow_button"
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r13.l
            if (r0 == 0) goto L89
            boolean r1 = r0.isFirst()
            r0 = 1
            if (r1 != r0) goto L89
        L4e:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            r0 = 693(0x2b5, float:9.71E-43)
            kotlin.jvm.internal.AFLambdaS300S0000000_4 r9 = kotlin.jvm.internal.AFLambdaS300S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS300S0000000_4 r9 = (kotlin.jvm.internal.AFLambdaS300S0000000_4) r9
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r13.LLJZ()
            int r10 = r0.V1
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r13.LLJZ()
            int r11 = r0.g2
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r13.LLJZ()
            java.lang.String r12 = r0.p1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            java.util.ArrayList<X.08sn> r0 = r13.u
            r0.add(r2)
            com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter$bindFollowView$2$1 r0 = new com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter$bindFollowView$2$1
            r0.<init>()
            r2.n = r0
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r13.l
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L88
            r2.LIZ(r0, r14)
        L88:
            return
        L89:
            r0 = 0
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter.LLLILZ(com.ss.ugc.aweme.CoCreatorStruct):void");
    }

    public static void LLLIILIL(SmartAvatarImageView view, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
        lightenImageRequestBuilderLoad.LJJIZ = true;
        lightenImageRequestBuilderLoad.into(view);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            if (CoCreatorUtils.LJ(aweme)) {
                MutableStateFlow<C2296908sW> mutableStateFlow = LLJZIJLIL().T2;
                String str = LLJZ().y;
                if (str == null) {
                    str = "";
                }
                mutableStateFlow.setValue(new C2296908sW(str, aweme));
            }
            CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(FlowKt.filterNotNull(LLJZIJLIL().T2), new CoCreatorInfoPresenter$init$1(this, null)), LifecycleOwnerKt.getLifecycleScope(getFragment()));
            C2307808uH.LIZ(LLLILZJ(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            C2307808uH.LIZ(LLLIZZ(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public static void LLLJ(String str, int i, AnimationImageView animationImageView) {
        if (i != 1 && i != 2 && !TextUtils.equals(str, AccountProxyService.userService().getCurUserId())) {
            animationImageView.setVisibility(0);
        } else {
            animationImageView.setVisibility(8);
        }
    }

    public void LLLIL(List<CoCreatorStruct> coCreators, CoCreatorStruct coCreator, DuxTextView userName) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(coCreators, "coCreators");
        Intrinsics.checkNotNullParameter(coCreator, "coCreator");
        Intrinsics.checkNotNullParameter(userName, "userName");
        final AnimationImageView animationImageView = (AnimationImageView) getQuery().find(R.id.d1a).view();
        int i = 1;
        if (coCreators.size() > 1) {
            animationImageView.setVisibility(8);
            return;
        }
        animationImageView.setVisibility(0);
        AhaUtil.Companion.getClass();
        C0HHR.LIZ(animationImageView, C817760Vvn.LJFF(R.string.__res_0x7f115533));
        String str = coCreator.uid;
        if (str == null) {
            str = "";
        }
        LLLJ(str, coCreator.followStatus, animationImageView);
        if (animationImageView.getVisibility() == 8) {
            C1214150hak.LJII(userName, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        Context context = getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        String str2 = LLJZ().g1;
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem == null || !landscapeFeedItem.isFirst()) {
            i = 0;
        }
        C2298608sn c2298608sn = new C2298608sn(context, animationImageView, constraintLayout, str2, "follow_button", Integer.valueOf(i), new ALambdaS835S0100000_4(userName, 430), LLJZ().V1, LLJZ().g2, LLJZ().p1);
        this.u.add(c2298608sn);
        c2298608sn.n = new AccountProxyService.OnLoginCallback() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter$bindCoFollowView$2$1
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                LifecycleOwnerKt.getLifecycleScope(this.a.getFragment()).launchWhenResumed(new AnonymousClass1(animationImageView, null));
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter$bindCoFollowView$2$1$1", f = "CoCreatorInfoPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter$bindCoFollowView$2$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ AnimationImageView $followBtn;
                public int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(AnimationImageView animationImageView, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$followBtn = animationImageView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.$followBtn, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.$followBtn.performClick();
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        };
        LandscapeFeedItem landscapeFeedItem2 = this.l;
        if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null) {
            c2298608sn.LIZ(aweme, coCreator);
        }
    }
}
