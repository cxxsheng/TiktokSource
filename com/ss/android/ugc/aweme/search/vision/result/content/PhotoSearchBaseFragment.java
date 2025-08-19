package com.ss.android.ugc.aweme.search.vision.result.content;

import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public abstract class PhotoSearchBaseFragment extends AmeBaseFragment {
    public SearchPhotoRequest c;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/content/PhotoSearchBaseFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PhotoSearchBaseFragment";
    }

    public void uV(int i) {
    }

    public void vV(boolean z) {
    }

    public void wV(JSONObject jSONObject) {
    }
}
