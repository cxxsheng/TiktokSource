package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert;

import X.C14IB;
import X.C14IC;
import X.C1671410tUG;
import X.C1688430tvi;
import X.C1B63;
import X.C1B8J;
import X.C21331418Td;
import X.C502410JgK;
import Y.ASListenerS32S0100000_46;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLLocalForceInsertExp;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.jingxuan.JingXuanNewPublishOpt;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PublishInsertComponent extends C1B8J {
    public boolean b;
    public boolean c;
    public boolean d;
    public Function0<Unit> e;

    @Override // X.C1B8J
    public final void onResume() {
        final IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
        if (iAVPublishServicePublishService.isPublishing() && !this.b && ((Boolean) JingXuanNewPublishOpt.LIZ.getValue()).booleanValue()) {
            final String lastTaskId = iAVPublishServicePublishService.getLastTaskId();
            this.b = true;
            iAVPublishServicePublishService.addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.PublishInsertComponent.onResume.1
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
                    PublishInsertComponent.this.b = false;
                    iAVPublishServicePublishService.removePublishCallback(this, lastTaskId);
                    if (result instanceof C502410JgK) {
                        CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                        RecyclerView recyclerView = null;
                        if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) != null && (aweme = createAwemeResponse.aweme) != null) {
                            PublishInsertComponent publishInsertComponent = PublishInsertComponent.this;
                            if (aweme.chanFeedVideo != null && !C1671410tUG.LIZLLL(aweme)) {
                                MLLocalForceInsertExp.LIZ.getClass();
                                if (MLLocalForceInsertExp.LIZ()) {
                                    C1B63 c1b63 = publishInsertComponent.LJIILIIL().getViewContext().LIZ;
                                    if (c1b63 != null) {
                                        recyclerView = c1b63.getRecyclerView();
                                    }
                                    if (publishInsertComponent.c && recyclerView != null) {
                                        C14IB.LIZ(new C14IC(CollectionsKt__CollectionsJVMKt.listOf(aweme), InsertPosition.VISIBLE_CENTER, 0, InsertBizType.PUBLISH_VIDEO_INSERT, null, 92));
                                    } else {
                                        Iterator<Aweme> it = publishInsertComponent.LJIILIIL().getDataContext().iterator();
                                        int i = 0;
                                        while (true) {
                                            if (it.hasNext()) {
                                                Aweme next = it.next();
                                                if (C1688430tvi.LJ(next) || C1688430tvi.LIZ(next) || C1688430tvi.LIZLLL(next)) {
                                                    break;
                                                } else {
                                                    i++;
                                                }
                                            } else {
                                                i = -1;
                                                break;
                                            }
                                        }
                                        C14IB.LIZ(new C14IC(CollectionsKt__CollectionsJVMKt.listOf(aweme), InsertPosition.SPECIFIC_POSITION, i, InsertBizType.PUBLISH_VIDEO_INSERT, null, 84));
                                    }
                                } else {
                                    publishInsertComponent.getClass();
                                    publishInsertComponent.e = new ALambdaS571S0200000_46(publishInsertComponent, aweme, 81);
                                }
                                Function0<Unit> function0 = publishInsertComponent.e;
                                if (function0 != null) {
                                    publishInsertComponent.LJJIIJZLJL(function0);
                                }
                                C21331418Td.LIZIZ("publish try insert");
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
            LJJIIJZLJL(function0);
        }
    }

    public final void LJJIIJZLJL(Function0<Unit> function0) {
        C1B63 c1b63;
        RecyclerView recyclerView;
        if (LJIILIIL().getFragment().isResumed() && (c1b63 = LJIILIIL().getViewContext().LIZ) != null && (recyclerView = c1b63.getRecyclerView()) != null && recyclerView.getScrollState() == 0) {
            function0.invoke();
            this.e = null;
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(view, "view");
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView2 = c1b63.getRecyclerView()) != null) {
            recyclerView2.addOnScrollListener(new ASListenerS32S0100000_46(this, 15));
        }
        C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
        if (c1b632 != null && (recyclerView = c1b632.getRecyclerView()) != null) {
            recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.1B5i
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
