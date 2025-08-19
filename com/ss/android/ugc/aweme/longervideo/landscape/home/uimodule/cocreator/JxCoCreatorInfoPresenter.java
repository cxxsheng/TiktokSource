package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator;

import X.C0HHR;
import X.C1214150hak;
import X.C2298308sk;
import X.C817760Vvn;
import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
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

/* loaded from: classes45.dex */
public final class JxCoCreatorInfoPresenter extends CoCreatorInfoPresenter {
    public final ArrayList<C2298308sk> v;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter
    public final Query LLLILZJ() {
        return getQuery().find(R.id.nv__res_0x7f0a5cf8);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter
    public final Query LLLIZZ() {
        return getQuery().find(R.id.nwf);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter, com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        Iterator<C2298308sk> it = this.v.iterator();
        while (it.hasNext()) {
            C2298308sk next = it.next();
            next.getClass();
            EventBusWrapper.unregister(next);
            AnimatorSet animatorSet = next.s;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JxCoCreatorInfoPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = new ArrayList<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLILZ(com.ss.ugc.aweme.CoCreatorStruct r13) {
        /*
            r12 = this;
            java.lang.String r0 = "coCreator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r12.getQuery()
            r0 = 2131385599(0x7f0a5cff, float:1.8391633E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r4 = r0.view()
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            java.lang.String r1 = r13.uid
            if (r1 != 0) goto L1c
            java.lang.String r1 = ""
        L1c:
            int r0 = r13.followStatus
            LLLJL(r1, r0, r4)
            X.08sk r2 = new X.08sk
            android.view.View r0 = r12.getView()
            android.content.Context r3 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r12.LLJZ()
            java.lang.String r5 = r0.g1
            java.lang.String r6 = "follow_button"
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r12.l
            if (r0 == 0) goto L7e
            boolean r1 = r0.isFirst()
            r0 = 1
            if (r1 != r0) goto L7e
        L43:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r0 = 694(0x2b6, float:9.73E-43)
            kotlin.jvm.internal.AFLambdaS300S0000000_4 r8 = kotlin.jvm.internal.AFLambdaS300S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS300S0000000_4 r8 = (kotlin.jvm.internal.AFLambdaS300S0000000_4) r8
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r12.LLJZ()
            int r9 = r0.V1
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r12.LLJZ()
            int r10 = r0.g2
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r12.LLJZ()
            java.lang.String r11 = r0.p1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.util.ArrayList<X.08sk> r0 = r12.v
            r0.add(r2)
            com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.JxCoCreatorInfoPresenter$bindFollowView$2$1 r0 = new com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.JxCoCreatorInfoPresenter$bindFollowView$2$1
            r0.<init>()
            r2.n = r0
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r12.l
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L7d
            r2.LIZ(r0, r13)
        L7d:
            return
        L7e:
            r0 = 0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.JxCoCreatorInfoPresenter.LLLILZ(com.ss.ugc.aweme.CoCreatorStruct):void");
    }

    public static void LLLJL(String str, int i, FrameLayout frameLayout) {
        if (i != 1 && i != 2 && !TextUtils.equals(str, AccountProxyService.userService().getCurUserId())) {
            frameLayout.setVisibility(0);
        } else {
            frameLayout.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter
    public final void LLLIL(List<CoCreatorStruct> coCreators, CoCreatorStruct coCreator, DuxTextView userName) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(coCreators, "coCreators");
        Intrinsics.checkNotNullParameter(coCreator, "coCreator");
        Intrinsics.checkNotNullParameter(userName, "userName");
        final FrameLayout frameLayout = (FrameLayout) getQuery().find(R.id.nv__res_0x7f0a5cf8).view();
        int i = 1;
        if (coCreators.size() > 1) {
            frameLayout.setVisibility(8);
            return;
        }
        frameLayout.setVisibility(0);
        AhaUtil.Companion.getClass();
        C0HHR.LIZ(frameLayout, C817760Vvn.LJFF(R.string.__res_0x7f115533));
        String str = coCreator.uid;
        if (str == null) {
            str = "";
        }
        LLLJL(str, coCreator.followStatus, frameLayout);
        if (frameLayout.getVisibility() == 8) {
            C1214150hak.LJII(userName, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        Context context = getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str2 = LLJZ().g1;
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem == null || !landscapeFeedItem.isFirst()) {
            i = 0;
        }
        C2298308sk c2298308sk = new C2298308sk(context, frameLayout, str2, "follow_button", Integer.valueOf(i), new ALambdaS835S0100000_4(userName, 431), LLJZ().V1, LLJZ().g2, LLJZ().p1);
        this.v.add(c2298308sk);
        c2298308sk.n = new AccountProxyService.OnLoginCallback() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.JxCoCreatorInfoPresenter$bindCoFollowView$2$1
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                LifecycleOwnerKt.getLifecycleScope(this.a.getFragment()).launchWhenResumed(new AnonymousClass1(frameLayout, null));
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.JxCoCreatorInfoPresenter$bindCoFollowView$2$1$1", f = "JxCoCreatorInfoModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.JxCoCreatorInfoPresenter$bindCoFollowView$2$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ FrameLayout $followBtn;
                public int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(FrameLayout frameLayout, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$followBtn = frameLayout;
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
            c2298308sk.LIZ(aweme, coCreator);
        }
    }
}
