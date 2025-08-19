package com.ss.android.ugc.aweme.publish;

import X.C03I7;
import X.C0TLM;
import X.C502410JgK;
import X.C520050KKy;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.IPublishRetryService;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishAweme;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS164S0101000_20;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PublishProgressPresenter implements QIPresenter {
    public final PublishProgressModule a;
    public Activity b;
    public boolean c;
    public PublishAweme d;
    public long e;
    public final Lazy f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasBind ");
        sb.append(this.c);
        C03I7.LIZ(StringBuilderCache.release(sb));
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbind ");
        sb.append(this.c);
        C03I7.LIZ(StringBuilderCache.release(sb));
        if (!this.c) {
            return;
        }
        this.c = false;
    }

    public PublishProgressPresenter(PublishProgressModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.a = module;
        this.e = System.currentTimeMillis();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(545));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        final InterfaceC1659530tB6 interfaceC1659530tB6;
        Aweme aweme;
        PublishAweme publishAweme;
        String publishId;
        Intrinsics.checkNotNullParameter(view, "view");
        IPublishRetryService iPublishRetryService = (IPublishRetryService) this.f.getValue();
        if (iPublishRetryService != null) {
            PublishAweme publishAweme2 = this.d;
            if (publishAweme2 == null || (publishId = publishAweme2.getPublishId()) == null) {
                publishId = "";
            }
            iPublishRetryService.reset(publishId);
        }
        this.e = System.currentTimeMillis();
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            interfaceC1659530tB6.getFragmentP();
            this.b = interfaceC1659530tB6.getActivityP();
            interfaceC1659530tB6.feedPlayerContext();
            IFeedViewHolder currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                aweme = currentViewHolderP.getAweme();
            } else {
                aweme = null;
            }
            if (aweme instanceof PublishAweme) {
                publishAweme = (PublishAweme) aweme;
            } else {
                publishAweme = null;
            }
            this.d = publishAweme;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bind current aweme: ");
            sb.append(this.d);
            C03I7.LIZ(StringBuilderCache.release(sb));
            final PublishAweme publishAweme3 = this.d;
            if (publishAweme3 != null) {
                if (!publishAweme3.publishedSuccess) {
                    PublishProgressModule publishProgressModule = this.a;
                    TextView textView = publishProgressModule.d;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
                        textView = null;
                    }
                    textView.setVisibility(0);
                    ProgressBar progressBar = publishProgressModule.c;
                    if (progressBar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressbar");
                        progressBar = null;
                    }
                    progressBar.setVisibility(0);
                    ImageView imageView = publishProgressModule.e;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivSetting");
                        imageView = null;
                    }
                    imageView.setVisibility(0);
                    MapModeKtxKt.runOnUiThread(publishProgressModule, 0L, new ALambdaS164S0101000_20(publishProgressModule, 0, 3));
                } else {
                    PublishProgressModule publishProgressModule2 = this.a;
                    TextView textView2 = publishProgressModule2.d;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
                        textView2 = null;
                    }
                    textView2.setVisibility(8);
                    ProgressBar progressBar2 = publishProgressModule2.c;
                    if (progressBar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressbar");
                        progressBar2 = null;
                    }
                    progressBar2.setVisibility(8);
                    ImageView imageView2 = publishProgressModule2.e;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivSetting");
                        imageView2 = null;
                    }
                    imageView2.setVisibility(8);
                }
                if (!publishAweme3.getCompileDone()) {
                    PublishProgressModule publishProgressModule3 = this.a;
                    publishProgressModule3.getClass();
                    MapModeKtxKt.runOnUiThread(publishProgressModule3, 0L, new ALambdaS879S0100000_48(publishProgressModule3, 503));
                }
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.publish.PublishProgressPresenter$bind$1$1$1
                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public String getTag() {
                        return "preview_callback";
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public void onNoClickProgress(int i, PublishModel publishModel) {
                        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public void onStageUpdateV2(String str, float f) {
                        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public void onFinish(EndResult result, PublishModel model) {
                        String publishId2;
                        String publishId3;
                        Intrinsics.checkNotNullParameter(result, "result");
                        Intrinsics.checkNotNullParameter(model, "model");
                        IPublishRetryService iPublishRetryService2 = (IPublishRetryService) this.this$0.f.getValue();
                        String str = "";
                        if (iPublishRetryService2 != null) {
                            PublishAweme publishAweme4 = this.this$0.d;
                            if (publishAweme4 == null || (publishId3 = publishAweme4.getPublishId()) == null) {
                                publishId3 = "";
                            }
                            iPublishRetryService2.dismiss(publishId3);
                        }
                        IPublishRetryService iPublishRetryService3 = (IPublishRetryService) this.this$0.f.getValue();
                        if (iPublishRetryService3 != null) {
                            PublishAweme publishAweme5 = this.this$0.d;
                            if (publishAweme5 != null && (publishId2 = publishAweme5.getPublishId()) != null) {
                                str = publishId2;
                            }
                            iPublishRetryService3.reset(str);
                        }
                        if (!(result instanceof C502410JgK) && (result instanceof C520050KKy)) {
                            PublishProgressPresenter publishProgressPresenter = this.this$0;
                            IFeedDataContext context = interfaceC1659530tB6.feedDataContext();
                            publishProgressPresenter.getClass();
                            Intrinsics.checkNotNullParameter(context, "context");
                            MapModeKtxKt.runOnUiThread(publishProgressPresenter, 0L, new ALambdaS565S0200000_40(publishProgressPresenter, context, 23));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public void onProgress(int i, PublishModel model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("progress: ========>  ");
                        sb2.append(i);
                        C03I7.LIZ(StringBuilderCache.release(sb2));
                        PublishProgressModule publishProgressModule4 = this.this$0.a;
                        publishProgressModule4.getClass();
                        MapModeKtxKt.runOnUiThread(publishProgressModule4, 0L, new ALambdaS164S0101000_20(publishProgressModule4, i, 3));
                        if (publishAweme3.getCompileDone()) {
                            PublishProgressModule publishProgressModule5 = this.this$0.a;
                            publishProgressModule5.getClass();
                            MapModeKtxKt.runOnUiThread(publishProgressModule5, 0L, new ALambdaS879S0100000_48(publishProgressModule5, 502));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                    public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
                        Intrinsics.checkNotNullParameter(stage, "stage");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Intrinsics.checkNotNullParameter(model, "model");
                        if (Intrinsics.areEqual("publish_cancel_finish", stage) && (state instanceof C0TLM)) {
                            PublishProgressPresenter publishProgressPresenter = this.this$0;
                            IFeedDataContext context = interfaceC1659530tB6.feedDataContext();
                            publishProgressPresenter.getClass();
                            Intrinsics.checkNotNullParameter(context, "context");
                            MapModeKtxKt.runOnUiThread(publishProgressPresenter, 0L, new ALambdaS565S0200000_40(publishProgressPresenter, context, 23));
                        }
                    }
                }, publishAweme3.getPublishId());
            }
        }
        this.c = true;
    }
}
