package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C0SPH;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.performance.PreloadSceneConfigId;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorConsoleComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Integer, ViewGroup> {
    public ADVEditorConsoleComponent$sceneActions$1$3(Object obj) {
        super(1, obj, ADVEditorConsoleComponent.class, "onGetCacheView", "onGetCacheView(I)Landroid/view/ViewGroup;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ ViewGroup invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final ViewGroup invoke(int i) {
        ADVEditorConsoleComponent aDVEditorConsoleComponent = (ADVEditorConsoleComponent) this.receiver;
        View viewAP = ((C0SPH) aDVEditorConsoleComponent.g.getValue(aDVEditorConsoleComponent, ADVEditorConsoleComponent.k[5])).AP(PreloadSceneConfigId.ADV_CONSOLE_AREA, i);
        if (viewAP instanceof ViewGroup) {
            return (ViewGroup) viewAP;
        }
        return null;
    }
}
