package com.ss.android.ugc.aweme.poi.dou.ui;

import X.C16DD;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public abstract class PoiInnerListModalViewDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public Function0<Unit> dismissFun;
    public boolean isViewReady;
    public Function1<? super Integer, Boolean> itemViewClickToVideoPlay;
    public C16DD mPoiInnerListConfig;

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/dou/ui/PoiInnerListModalViewDialogFragment";
    }

    public String getSceneSimpleName() {
        return "PoiInnerListModalViewDialogFragment";
    }

    public abstract void setBackGroundImage(String str);

    public abstract void updateFloatIcon(PoiRankFeedResStruct poiRankFeedResStruct);

    public abstract void updateTitle(String str);

    public final Function0<Unit> getDismissFun() {
        return this.dismissFun;
    }

    public final Function1<Integer, Boolean> getItemViewClickToVideoPlay() {
        return this.itemViewClickToVideoPlay;
    }

    public final C16DD getMPoiInnerListConfig() {
        return this.mPoiInnerListConfig;
    }

    public final boolean isViewReady() {
        return this.isViewReady;
    }

    public final void setDismissFun(Function0<Unit> function0) {
        this.dismissFun = function0;
    }

    public final void setItemViewClickToVideoPlay(Function1<? super Integer, Boolean> function1) {
        this.itemViewClickToVideoPlay = function1;
    }

    public final void setMPoiInnerListConfig(C16DD c16dd) {
        this.mPoiInnerListConfig = c16dd;
    }

    public final void setViewReady(boolean z) {
        this.isViewReady = z;
    }
}
