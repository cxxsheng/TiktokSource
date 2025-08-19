package com.ss.android.ugc.dynamic.ui;

import X.C1388880m8Z;
import X.C1FHE;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.dynamic.ui.PublishState;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DynamicPublishActivity$PublishController$addPublishCallback$1 implements PublishCallback {
    public final /* synthetic */ DynamicPublishActivity this$0;
    public final /* synthetic */ C1FHE this$1;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "dynamic_record";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    public DynamicPublishActivity$PublishController$addPublishCallback$1(DynamicPublishActivity dynamicPublishActivity, C1FHE c1fhe) {
        this.this$0 = dynamicPublishActivity;
        this.this$1 = c1fhe;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onProgress(this, i, model);
        float f = i;
        C1388880m8Z.LJII(this.this$0.l, 1, f / 100);
        this.this$0.j4().setProgress(f);
        this.this$0.k4().setProgress(f);
        this.this$0.l4().setText(this.this$0.getString(R.string.__res_0x7f1129b0, Integer.valueOf(i)));
        this.this$0.n4().setText(this.this$0.getString(R.string.__res_0x7f1129b0, Integer.valueOf(i)));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        this.this$1.getClass();
        if (result instanceof C502410JgK) {
            if (this.this$0.getLifecycle().getCurrentState().compareTo(Lifecycle.State.RESUMED) < 0) {
                DynamicPublishActivity dynamicPublishActivity = this.this$0;
                CreativeStyleToastFactory.LIZJ(dynamicPublishActivity, dynamicPublishActivity.getString(R.string.__res_0x7f1126ff));
            }
            DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) this.this$0.q.getValue();
            PublishState.Success success = PublishState.Success.a;
            dynamicRecordContext.getClass();
            Intrinsics.checkNotNullParameter(success, "<set-?>");
            dynamicRecordContext.o = success;
            C1388880m8Z.LJII(this.this$0.l, 2, 1.0f);
            DynamicPublishActivity dynamicPublishActivity2 = this.this$0;
            if (!dynamicPublishActivity2.s) {
                dynamicPublishActivity2.q4(success);
            }
        } else if (result instanceof C520050KKy) {
            if (this.this$0.getLifecycle().getCurrentState().compareTo(Lifecycle.State.RESUMED) < 0) {
                DynamicPublishActivity dynamicPublishActivity3 = this.this$0;
                CreativeStyleToastFactory.LIZJ(dynamicPublishActivity3, dynamicPublishActivity3.getString(R.string.__res_0x7f1126fe));
            }
            DynamicRecordContext dynamicRecordContext2 = (DynamicRecordContext) this.this$0.q.getValue();
            PublishState.Failure failure = PublishState.Failure.a;
            dynamicRecordContext2.getClass();
            Intrinsics.checkNotNullParameter(failure, "<set-?>");
            dynamicRecordContext2.o = failure;
            C1388880m8Z.LJII(this.this$0.l, 3, 0.0f);
            DynamicPublishActivity dynamicPublishActivity4 = this.this$0;
            if (!dynamicPublishActivity4.s) {
                dynamicPublishActivity4.q4(failure);
            }
        } else if (!(result instanceof C519560KJb)) {
            throw new NoWhenBranchMatchedException();
        }
        this.this$1.LIZIZ = model.getDraft();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
