package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.performance.PreloadSceneConfigId;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTrackPanelComponent$sceneActions$1$13 extends FunctionReferenceImpl implements Function1<Integer, ViewGroup> {
    public ADVEditorTrackPanelComponent$sceneActions$1$13(Object obj) {
        super(1, obj, ADVEditorTrackPanelComponent.class, "onGetCacheView", "onGetCacheView(I)Landroid/view/ViewGroup;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ ViewGroup invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final ViewGroup invoke(int i) {
        View viewAP = ((ADVEditorTrackPanelComponent) this.receiver).D0().AP(PreloadSceneConfigId.ADV_TRACK_CONTAINER, i);
        if (viewAP instanceof ViewGroup) {
            return (ViewGroup) viewAP;
        }
        return null;
    }
}
