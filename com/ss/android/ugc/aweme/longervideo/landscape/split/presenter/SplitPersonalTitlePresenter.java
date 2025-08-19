package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import X.C0HHR;
import X.C10K4;
import X.C2227308hI;
import Y.ACListenerS42S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CoCreatorStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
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
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class SplitPersonalTitlePresenter extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;
    public SmartCircleImageView c;
    public final Lazy d;
    public final Lazy e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitPersonalTitlePresenter$onBind$1", f = "SplitPersonalTitlePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitPersonalTitlePresenter$onBind$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public /* synthetic */ boolean Z$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SplitPersonalTitlePresenter.this.new AnonymousClass1(continuation);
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
                    SplitPersonalTitlePresenter.this.getView().setVisibility(8);
                } else {
                    SplitPersonalTitlePresenter.this.getView().setVisibility(0);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public SplitPersonalTitlePresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 445));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 446));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        UrlModel avatarThumb;
        User author;
        int i;
        String nickname;
        User author2;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.b = landscapeFeedItem;
            this.c = (SmartCircleImageView) getQuery().find(R.id.kj8).view();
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
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    avatarThumb = author.getAvatarThumb();
                } else {
                    avatarThumb = null;
                }
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
            lightenImageRequestBuilderLoad.LJJIZ = true;
            SmartCircleImageView smartCircleImageView = this.c;
            if (smartCircleImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarIv");
                smartCircleImageView = null;
            }
            lightenImageRequestBuilderLoad.into(smartCircleImageView);
            lightenImageRequestBuilderLoad.display();
            Query queryFind = getQuery().find(R.id._5bl_res_0x7f0acb3b);
            LandscapeFeedItem landscapeFeedItem4 = this.b;
            if (landscapeFeedItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem4 = null;
            }
            if (landscapeFeedItem4.isFromXiGua()) {
                i = 0;
            } else {
                i = 8;
            }
            queryFind.visibility(i);
            LandscapeFeedItem landscapeFeedItem5 = this.b;
            if (landscapeFeedItem5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem5 = null;
            }
            CoCreatorStruct coCreatorModel2 = landscapeFeedItem5.getCoCreatorModel();
            if (coCreatorModel2 == null || (nickname = coCreatorModel2.nickname) == null) {
                LandscapeFeedItem landscapeFeedItem6 = this.b;
                if (landscapeFeedItem6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    landscapeFeedItem6 = null;
                }
                Aweme aweme2 = landscapeFeedItem6.getAweme();
                if (aweme2 != null && (author2 = aweme2.getAuthor()) != null) {
                    nickname = author2.getNickname();
                } else {
                    nickname = null;
                }
            }
            getQuery().find(R.id._w_res_0x7f0a0691).text(nickname);
            getQuery().find(R.id.a7l).backgroundColorId(R.color.__res_0x7f06009d);
            Query queryFind2 = getQuery().find(R.id._0sd_res_0x7f0aae5c);
            queryFind2.clickListener(new ACListenerS42S0100000_4(this, 404));
            C0HHR.LIZ(queryFind2.viewNullable(), nickname);
            LandscapeFeedItem landscapeFeedItem7 = this.b;
            if (landscapeFeedItem7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem7 = null;
            }
            if (CoCreatorUtils.LJ(landscapeFeedItem7.getAweme())) {
                getView().setVisibility(8);
            }
            FlowKt.launchIn(FlowKt.onEach(((LandscapeActivityVM) this.d.getValue()).x, new AnonymousClass1(null)), LifecycleOwnerKt.getLifecycleScope(this.a));
        }
    }
}
