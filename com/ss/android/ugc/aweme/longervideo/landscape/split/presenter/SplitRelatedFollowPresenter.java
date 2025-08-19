package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import X.AbstractC2295308sG;
import X.C10K4;
import X.C2227308hI;
import X.C2295208sF;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.ml.video.ui.FollowUserIconButton;
import com.ss.android.ugc.aweme.ml.video.ui.FollowUserWithTextButton;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes45.dex */
public final class SplitRelatedFollowPresenter extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;
    public FollowUserWithTextButton c;
    public C2295208sF d;
    public final Lazy e;
    public final Lazy f;

    public final LandscapeActivityVM T() {
        return (LandscapeActivityVM) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C2295208sF c2295208sF = this.d;
        if (c2295208sF != null) {
            c2295208sF.getClass();
            EventBusWrapper.unregister(c2295208sF);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitRelatedFollowPresenter$onBind$1", f = "SplitRelatedFollowPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitRelatedFollowPresenter$onBind$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public /* synthetic */ boolean Z$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SplitRelatedFollowPresenter.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.Z$0) {
                    SplitRelatedFollowPresenter.this.getView().setVisibility(8);
                } else {
                    SplitRelatedFollowPresenter.this.getView().setVisibility(0);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public SplitRelatedFollowPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 447));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 448));
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [X.08sF, X.08sG] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        String nickname;
        User author;
        int i;
        final String str;
        int i2;
        String str2;
        SharedFlow<Boolean> sharedFlow;
        Flow flowOnEach;
        UrlModel avatarThumb;
        User author2;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.b = landscapeFeedItem;
            SmartImageView smartImageView = (SmartImageView) getQuery().find(R.id.kj8).viewNullable();
            if (smartImageView != null) {
                LandscapeFeedItem landscapeFeedItem2 = this.b;
                if (landscapeFeedItem2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem2 = null;
                }
                CoCreatorStruct coCreatorModel = landscapeFeedItem2.getCoCreatorModel();
                if (coCreatorModel == null || (avatarThumb = coCreatorModel.avatarThumb) == null) {
                    LandscapeFeedItem landscapeFeedItem3 = this.b;
                    if (landscapeFeedItem3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem3 = null;
                    }
                    Aweme aweme = landscapeFeedItem3.getAweme();
                    if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                        avatarThumb = author2.getAvatarThumb();
                    } else {
                        avatarThumb = null;
                    }
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
                lightenImageRequestBuilderLoad.LJJIZ = true;
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
            LandscapeFeedItem landscapeFeedItem4 = this.b;
            if (landscapeFeedItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem4 = null;
            }
            CoCreatorStruct coCreatorModel2 = landscapeFeedItem4.getCoCreatorModel();
            if (coCreatorModel2 == null || (nickname = coCreatorModel2.nickname) == null) {
                LandscapeFeedItem landscapeFeedItem5 = this.b;
                if (landscapeFeedItem5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem5 = null;
                }
                Aweme aweme2 = landscapeFeedItem5.getAweme();
                if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
            }
            getQuery().find(R.id._w_res_0x7f0a0691).text(nickname);
            Query queryFind = getQuery().find(R.id._5bl_res_0x7f0acb3b);
            LandscapeFeedItem landscapeFeedItem6 = this.b;
            if (landscapeFeedItem6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem6 = null;
            }
            int i3 = 0;
            if (landscapeFeedItem6.isFromXiGua()) {
                i = 0;
            } else {
                i = 8;
            }
            queryFind.visibility(i);
            getQuery().find(R.id._0sd_res_0x7f0aae5c).clickListener(new ACListenerS42S0100000_4(this, 405));
            this.c = (FollowUserWithTextButton) getQuery().find(R.id.jbq).viewNullable();
            LandscapeFeedItem landscapeFeedItem7 = this.b;
            if (landscapeFeedItem7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem7 = null;
            }
            if (landscapeFeedItem7.isFromXiGua()) {
                FollowUserWithTextButton followUserWithTextButton = this.c;
                if (followUserWithTextButton != null) {
                    ViewExtensionsKt.makeGone(followUserWithTextButton);
                }
            } else {
                final FollowUserWithTextButton followUserWithTextButton2 = this.c;
                if (followUserWithTextButton2 != null) {
                    Integer numValueOf = Integer.valueOf(R.style.__res_0x7f120378);
                    Integer numValueOf2 = Integer.valueOf(R.style.__res_0x7f12094a);
                    Map<Integer, Integer> map = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, numValueOf), TuplesKt.to(1, numValueOf2), TuplesKt.to(2, numValueOf2), TuplesKt.to(4, numValueOf2), TuplesKt.to(5, numValueOf));
                    Intrinsics.checkNotNullParameter(map, "map");
                    followUserWithTextButton2.z = map;
                    final Context context = getQContext().context();
                    LandscapeActivityVM landscapeActivityVMT = T();
                    final String str3 = "";
                    if (landscapeActivityVMT == null || (str = landscapeActivityVMT.g1) == null) {
                        str = "";
                    }
                    LandscapeFeedItem landscapeFeedItem8 = this.b;
                    if (landscapeFeedItem8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem8 = null;
                    }
                    final Integer numValueOf3 = Integer.valueOf(landscapeFeedItem8.isFirst() ? 1 : 0);
                    final AFLambdaS300S0000000_4 aFLambdaS300S0000000_4 = AFLambdaS300S0000000_4.get$arr$(696);
                    LandscapeActivityVM landscapeActivityVMT2 = T();
                    if (landscapeActivityVMT2 != null) {
                        i3 = landscapeActivityVMT2.V1;
                    }
                    LandscapeActivityVM landscapeActivityVMT3 = T();
                    if (landscapeActivityVMT3 != null) {
                        i2 = landscapeActivityVMT3.g2;
                    } else {
                        i2 = -1;
                    }
                    LandscapeActivityVM landscapeActivityVMT4 = T();
                    if (landscapeActivityVMT4 != null && (str2 = landscapeActivityVMT4.p1) != null) {
                        str3 = str2;
                    }
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("is_from_more_page", ProfileManager.VERSION);
                    final int i4 = i3;
                    final int i5 = i2;
                    ?? r12 = new AbstractC2295308sG(context, str, followUserWithTextButton2, numValueOf3, aFLambdaS300S0000000_4, i4, i5, str3, linkedHashMap) { // from class: X.08sF
                        public final FollowUserIconButton o;

                        @Override // X.AbstractC2295308sG, X.InterfaceC19359610hr
                        public final void onFollowSuccess(FollowStatus followStatus) {
                            super.onFollowSuccess(followStatus);
                        }

                        @Override // X.AbstractC2295308sG
                        public final void LIZLLL(int i6) {
                            this.o.setFollowStatus(i6);
                        }

                        @Override // X.AbstractC2295308sG
                        public final void LJ(int i6) {
                            this.o.setFollowStatus(i6);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, str, "follow_button", followUserWithTextButton2, numValueOf3, aFLambdaS300S0000000_4, i4, i5, str3, linkedHashMap);
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(str, "mEventType");
                            Intrinsics.checkNotNullParameter(followUserWithTextButton2, "containerView");
                            Intrinsics.checkNotNullParameter(aFLambdaS300S0000000_4, "onFollow");
                            Intrinsics.checkNotNullParameter(str3, "fromPage");
                            Intrinsics.checkNotNullParameter(linkedHashMap, "extra");
                            this.o = followUserWithTextButton2;
                        }
                    };
                    this.d = r12;
                    LandscapeFeedItem landscapeFeedItem9 = this.b;
                    if (landscapeFeedItem9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem9 = null;
                    }
                    Aweme aweme3 = landscapeFeedItem9.getAweme();
                    LandscapeFeedItem landscapeFeedItem10 = this.b;
                    if (landscapeFeedItem10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem10 = null;
                    }
                    r12.LIZ(aweme3, landscapeFeedItem10.getCoCreatorModel());
                    C2295208sF c2295208sF = this.d;
                    if (c2295208sF == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followHelper");
                        c2295208sF = null;
                    }
                    AccountProxyService.OnLoginCallback onLoginCallback = new AccountProxyService.OnLoginCallback() { // from class: X.08rh
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            followUserWithTextButton2.callOnClick();
                        }
                    };
                    c2295208sF.getClass();
                    c2295208sF.n = onLoginCallback;
                }
            }
            LandscapeFeedItem landscapeFeedItem11 = this.b;
            if (landscapeFeedItem11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem11 = null;
            }
            if (CoCreatorUtils.LJ(landscapeFeedItem11.getAweme())) {
                getView().setVisibility(8);
            }
            LandscapeActivityVM landscapeActivityVMT5 = T();
            if (landscapeActivityVMT5 != null && (sharedFlow = landscapeActivityVMT5.x) != null && (flowOnEach = FlowKt.onEach(sharedFlow, new AnonymousClass1(null))) != null) {
                FlowKt.launchIn(flowOnEach, LifecycleOwnerKt.getLifecycleScope(this.a));
            }
        }
    }
}
