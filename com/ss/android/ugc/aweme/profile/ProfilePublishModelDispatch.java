package com.ss.android.ugc.aweme.profile;

import X.C502410JgK;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfilePublishModelDispatch {
    public static final PublishSubject<PublishModel> LIZ;
    public static final Observable<PublishModel> LIZIZ;
    public static final PublishSubject<Pair<Integer, PublishModel>> LIZJ;
    public static final PublishSubject<Pair<EndResult, PublishModel>> LIZLLL;

    static {
        PublishSubject<PublishModel> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
        Observable<PublishModel> observableHide = publishSubjectCreate.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        LIZIZ = observableHide;
        PublishSubject<Pair<Integer, PublishModel>> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        LIZJ = publishSubjectCreate2;
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2.hide(), "hide(...)");
        PublishSubject<Pair<EndResult, PublishModel>> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        LIZLLL = publishSubjectCreate3;
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3.hide(), "hide(...)");
    }

    /* loaded from: classes38.dex */
    public static final class ProfilePublishCallback implements PublishCallback {
        public boolean startedPublish;

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public String getTag() {
            return "Profile";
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
        public void onProgress(int i, PublishModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            if (!this.startedPublish) {
                ProfilePublishModelDispatch.LIZ.onNext(model);
                this.startedPublish = true;
            }
            ProfilePublishModelDispatch.LIZJ.onNext(new Pair<>(Integer.valueOf(i), model));
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onFinish(EndResult result, PublishModel model) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(model, "model");
            if (!this.startedPublish && (result instanceof C502410JgK)) {
                ProfilePublishModelDispatch.LIZ.onNext(model);
                this.startedPublish = true;
            }
            ProfilePublishModelDispatch.LIZLLL.onNext(new Pair<>(result, model));
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        @Deprecated(message = "请使用onStageUpdateV2")
        public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
            PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
        }
    }
}
