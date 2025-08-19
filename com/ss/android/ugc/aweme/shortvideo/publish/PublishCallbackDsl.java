package com.ss.android.ugc.aweme.shortvideo.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallbackDsl;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PublishCallbackDsl implements PublishCallbackExtension, Serializable, Parcelable {
    public static final Parcelable.Creator<PublishCallbackDsl> CREATOR = new Parcelable.Creator<PublishCallbackDsl>() { // from class: X.0K4J
        @Override // android.os.Parcelable.Creator
        public final PublishCallbackDsl[] newArray(int i) {
            return new PublishCallbackDsl[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishCallbackDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PublishCallbackDsl();
        }
    };
    public Function2<? super EndResult, ? super PublishModel, Unit> onFinishAction;
    public Function2<? super Integer, ? super PublishModel, Unit> onProgressAction;
    public Function4<? super String, ? super State, ? super PublishModel, Object, Unit> onStageUpdateAction;
    public Function1<? super String, Unit> onStartAction;
    public String publishTag = "";

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getPublishTag() {
        return this.publishTag;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return this.publishTag;
    }

    public final void onStageUpdateAction(Function4<? super String, ? super State, ? super PublishModel, Object, Unit> function4) {
        this.onStageUpdateAction = function4;
    }

    public final void onFinishAction(Function2<? super EndResult, ? super PublishModel, Unit> onFinishAction) {
        Intrinsics.checkNotNullParameter(onFinishAction, "onFinishAction");
        this.onFinishAction = onFinishAction;
    }

    public final void onProgressAction(Function2<? super Integer, ? super PublishModel, Unit> onProgressAction) {
        Intrinsics.checkNotNullParameter(onProgressAction, "onProgressAction");
        this.onProgressAction = onProgressAction;
    }

    public final void onStartAction(Function1<? super String, Unit> onStartAction) {
        Intrinsics.checkNotNullParameter(onStartAction, "onStartAction");
        this.onStartAction = onStartAction;
    }

    public final void setPublishTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.publishTag = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallbackExtension
    public void onStart(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Function1<? super String, Unit> function1 = this.onStartAction;
        if (function1 != null) {
            function1.invoke(creationId);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, model);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String currentStage, float f) {
        Intrinsics.checkNotNullParameter(currentStage, "currentStage");
        PublishCallback.DefaultImpls.onStageUpdateV2(this, currentStage, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        Function2<? super EndResult, ? super PublishModel, Unit> function2 = this.onFinishAction;
        if (function2 != null) {
            function2.invoke(result, model);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Function2<? super Integer, ? super PublishModel, Unit> function2 = this.onProgressAction;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), model);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(model, "model");
        Function4<? super String, ? super State, ? super PublishModel, Object, Unit> function4 = this.onStageUpdateAction;
        if (function4 != null) {
            function4.invoke(stage, state, model, obj);
        }
    }
}
