package com.ss.android.ugc.aweme.mix.service.p030default;

import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.service.IAddCompilationHelperService;
import com.ss.android.ugc.aweme.services.publish.AddCompilationPublishModel;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AddCompilationHelperDefaultImpl implements IAddCompilationHelperService {
    @Override // com.ss.android.ugc.aweme.mix.service.IAddCompilationHelperService
    public final void LIZ(Aweme aweme, FragmentManager fragmentManager, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IAddCompilationHelperService
    public final IAVPublishExtension<AddCompilationPublishModel> LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IAddCompilationHelperService
    public final PublishCallback LIZIZ() {
        return new PublishCallback() { // from class: com.ss.android.ugc.aweme.mix.service.default.AddCompilationHelperDefaultImpl$createAddCompilationPublishCallback$1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "DowngradePublishCallback";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult endResult, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onFinish(this, endResult, publishModel);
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
            @Deprecated(message = "请使用onStageUpdateV2")
            public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
            }
        };
    }
}
