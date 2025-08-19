package com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert;

import X.C1671410tUG;
import X.C1B6Z;
import X.C21331418Td;
import X.C502410JgK;
import X.InterfaceC2203521B5v;
import Y.ASListenerS32S0100000_46;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.jingxuan.JingXuanNewPublishOpt;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MLVideoPublishActionComponent extends C1B6Z {
    public boolean b;
    public boolean c;
    public boolean d;
    public Function0<Unit> e;

    @Override // X.C1B6Z
    public final void onResume() {
        final IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
        if (iAVPublishServicePublishService.isPublishing() && !this.b && ((Boolean) JingXuanNewPublishOpt.LIZ.getValue()).booleanValue()) {
            final String lastTaskId = iAVPublishServicePublishService.getLastTaskId();
            this.b = true;
            iAVPublishServicePublishService.addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.MLVideoPublishActionComponent.onResume.1
                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public String getTag() {
                    return "ml_video_channel";
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onNoClickProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdateV2(String str, float f) {
                    PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onFinish(EndResult result, PublishModel model) {
                    CreateAwemeResponse createAwemeResponse;
                    Aweme aweme;
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(model, "model");
                    PublishCallback.DefaultImpls.onFinish(this, result, model);
                    MLVideoPublishActionComponent.this.b = false;
                    iAVPublishServicePublishService.removePublishCallback(this, lastTaskId);
                    if (result instanceof C502410JgK) {
                        CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                        if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) != null && (aweme = createAwemeResponse.aweme) != null) {
                            MLVideoPublishActionComponent mLVideoPublishActionComponent = MLVideoPublishActionComponent.this;
                            if (aweme.chanFeedVideo != null && !C1671410tUG.LIZLLL(aweme)) {
                                ALambdaS571S0200000_46 aLambdaS571S0200000_46 = new ALambdaS571S0200000_46(mLVideoPublishActionComponent, aweme, 78);
                                mLVideoPublishActionComponent.e = aLambdaS571S0200000_46;
                                mLVideoPublishActionComponent.LJJ(aLambdaS571S0200000_46);
                                return;
                            }
                            C21331418Td.LIZIZ("publish aweme not valid, not insert");
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                @Deprecated(message = "请使用onStageUpdateV2")
                public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                    PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
                }
            }, lastTaskId);
        }
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            LJJ(function0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoPublishActionComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJJ(Function0<Unit> function0) {
        C2Feed c2FeedLIZLLL;
        RecyclerView recyclerView;
        if (LJ().isResumed() && (c2FeedLIZLLL = LIZLLL()) != null && (recyclerView = c2FeedLIZLLL.getRecyclerView()) != null && recyclerView.getScrollState() == 0) {
            function0.invoke();
            this.e = null;
        }
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(view, "view");
        C2Feed c2FeedLIZLLL = LIZLLL();
        if (c2FeedLIZLLL != null && (recyclerView2 = c2FeedLIZLLL.getRecyclerView()) != null) {
            recyclerView2.addOnScrollListener(new ASListenerS32S0100000_46(this, 11));
        }
        C2Feed c2FeedLIZLLL2 = LIZLLL();
        if (c2FeedLIZLLL2 != null && (recyclerView = c2FeedLIZLLL2.getRecyclerView()) != null) {
            recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.1B5h
                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onRequestDisallowInterceptTouchEvent(boolean z) {
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (e.getAction() == 0) {
                        this.a.d = true;
                    } else if (e.getAction() == 1 || e.getAction() == 3) {
                        this.a.d = false;
                        return false;
                    }
                    return false;
                }
            });
        }
    }
}
