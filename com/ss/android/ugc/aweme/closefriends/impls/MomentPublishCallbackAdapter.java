package com.ss.android.ugc.aweme.closefriends.impls;

import X.C0LB0;
import X.C0LB1;
import X.C0LB2;
import X.C0LB5;
import X.C0LC6;
import X.C1773420w8n;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.InterfaceC1773400w8l;
import X.InterfaceC542940LAz;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class MomentPublishCallbackAdapter implements PublishCallback {
    public final InterfaceC542940LAz delegate;
    public final String publishId;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        this.delegate.getTag();
        return "Moment";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    public MomentPublishCallbackAdapter(InterfaceC542940LAz delegate, String publishId) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        this.delegate = delegate;
        this.publishId = publishId;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onProgress(this, i, model);
        this.delegate.LIZIZ(new C0LB5(model));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0LB3] */
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        C0LB0 c0lb1;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        InterfaceC542940LAz interfaceC542940LAz = this.delegate;
        if (Intrinsics.areEqual(result, C519560KJb.LIZ)) {
            c0lb1 = new C0LB0() { // from class: X.0LB4
            };
        } else if (result instanceof C520050KKy) {
            final C0LC6 c0lc6 = ((C520050KKy) result).LIZ;
            c0lb1 = new C0LB2(new InterfaceC1773400w8l(c0lc6) { // from class: X.0LB3
                public final C0LC6 LIZ;

                @Override // X.InterfaceC1773400w8l
                public final String getErrorCode() {
                    return this.LIZ.LIZ;
                }

                @Override // X.InterfaceC1773400w8l
                public final String getStage() {
                    return this.LIZ.LIZJ;
                }

                {
                    Intrinsics.checkNotNullParameter(c0lc6, "origin");
                    this.LIZ = c0lc6;
                }
            });
        } else if (result instanceof C502410JgK) {
            c0lb1 = new C0LB1(new C1773420w8n(((C502410JgK) result).LIZ));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        new C0LB5(model);
        interfaceC542940LAz.LIZ(c0lb1);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
