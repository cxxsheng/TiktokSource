package com.bytedance.android.xr.floating;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrFloatingWindowParam {
    public List<String> activityBlackList;
    public AdsorptionMode adsorptionMode;
    public int bottomMargin;
    public boolean canUseDialogFragment;
    public FloatWindowScene floatWindowScene;
    public boolean foldWhenFirstShow;
    public List<XrForbiddenRegion> forbiddenRegions;
    public int leftMargin;
    public Function0<Boolean> needUpdateForbiddenRegion;
    public boolean resetSizeWhenShow;
    public boolean resetToStartWhenShow;
    public int rightMargin;
    public int startPointX;
    public int startPointY;
    public boolean supportAdsorption;
    public boolean supportFold;
    public boolean supportZoom;
    public int topMargin;
    public int windowHeight;
    public int windowWidth;
    public float zoomMaxScale;
    public float zoomMinScale;

    public static final class Builder {
        public int LIZ;
        public int LIZIZ;
        public int LIZJ;
        public int LIZLLL;
        public int LJ;
        public int LJFF;
        public boolean LJI;
        public boolean LJIIIZ;
        public boolean LJIIJ;
        public boolean LJIILLIIL;
        public boolean LJIIZILJ;
        public boolean LJIJ;
        public float LJII = 1.0f;
        public float LJIIIIZZ = 1.0f;
        public AdsorptionMode LJIIJJI = AdsorptionMode.BOTH_SIDES;
        public FloatWindowScene LJIIL = FloatWindowScene.XR_VOIP;
        public List<String> LJIILIIL = new ArrayList();
        public List<XrForbiddenRegion> LJIILJJIL = new ArrayList();
        public Function0<Boolean> LJIILL = AFLambdaS334S0000000_36.get$arr$(112);
    }

    public final List<String> getActivityBlackList() {
        return this.activityBlackList;
    }

    public final AdsorptionMode getAdsorptionMode() {
        return this.adsorptionMode;
    }

    public final int getBottomMargin() {
        return this.bottomMargin;
    }

    public final boolean getCanUseDialogFragment() {
        return this.canUseDialogFragment;
    }

    public final FloatWindowScene getFloatWindowScene() {
        return this.floatWindowScene;
    }

    public final boolean getFoldWhenFirstShow() {
        return this.foldWhenFirstShow;
    }

    public final List<XrForbiddenRegion> getForbiddenRegions() {
        return this.forbiddenRegions;
    }

    public final int getLeftMargin() {
        return this.leftMargin;
    }

    public final Function0<Boolean> getNeedUpdateForbiddenRegion() {
        return this.needUpdateForbiddenRegion;
    }

    public final boolean getResetSizeWhenShow() {
        return this.resetSizeWhenShow;
    }

    public final boolean getResetToStartWhenShow() {
        return this.resetToStartWhenShow;
    }

    public final int getRightMargin() {
        return this.rightMargin;
    }

    public final int getStartPointX() {
        return this.startPointX;
    }

    public final int getStartPointY() {
        return this.startPointY;
    }

    public final boolean getSupportAdsorption() {
        return this.supportAdsorption;
    }

    public final boolean getSupportFold() {
        return this.supportFold;
    }

    public final boolean getSupportZoom() {
        return this.supportZoom;
    }

    public final int getTopMargin() {
        return this.topMargin;
    }

    public final int getWindowHeight() {
        return this.windowHeight;
    }

    public final int getWindowWidth() {
        return this.windowWidth;
    }

    public final float getZoomMaxScale() {
        return this.zoomMaxScale;
    }

    public final float getZoomMinScale() {
        return this.zoomMinScale;
    }

    public final void setBottomMargin(int i) {
        this.bottomMargin = i;
    }

    public final void setCanUseDialogFragment(boolean z) {
        this.canUseDialogFragment = z;
    }

    public final void setFoldWhenFirstShow(boolean z) {
        this.foldWhenFirstShow = z;
    }

    public final void setForbiddenRegions(List<XrForbiddenRegion> list) {
        this.forbiddenRegions = list;
    }

    public final void setLeftMargin(int i) {
        this.leftMargin = i;
    }

    public final void setResetSizeWhenShow(boolean z) {
        this.resetSizeWhenShow = z;
    }

    public final void setResetToStartWhenShow(boolean z) {
        this.resetToStartWhenShow = z;
    }

    public final void setRightMargin(int i) {
        this.rightMargin = i;
    }

    public final void setStartPointX(int i) {
        this.startPointX = i;
    }

    public final void setStartPointY(int i) {
        this.startPointY = i;
    }

    public final void setSupportAdsorption(boolean z) {
        this.supportAdsorption = z;
    }

    public final void setSupportFold(boolean z) {
        this.supportFold = z;
    }

    public final void setSupportZoom(boolean z) {
        this.supportZoom = z;
    }

    public final void setTopMargin(int i) {
        this.topMargin = i;
    }

    public final void setWindowHeight(int i) {
        this.windowHeight = i;
    }

    public final void setWindowWidth(int i) {
        this.windowWidth = i;
    }

    public final void setZoomMaxScale(float f) {
        this.zoomMaxScale = f;
    }

    public final void setZoomMinScale(float f) {
        this.zoomMinScale = f;
    }

    public final void setActivityBlackList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.activityBlackList = list;
    }

    public final void setAdsorptionMode(AdsorptionMode adsorptionMode) {
        Intrinsics.checkNotNullParameter(adsorptionMode, "<set-?>");
        this.adsorptionMode = adsorptionMode;
    }

    public final void setFloatWindowScene(FloatWindowScene floatWindowScene) {
        Intrinsics.checkNotNullParameter(floatWindowScene, "<set-?>");
        this.floatWindowScene = floatWindowScene;
    }

    public final void setNeedUpdateForbiddenRegion(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.needUpdateForbiddenRegion = function0;
    }

    public XrFloatingWindowParam(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.zoomMinScale = 1.0f;
        this.zoomMaxScale = 1.0f;
        this.supportAdsorption = true;
        this.adsorptionMode = AdsorptionMode.BOTH_SIDES;
        this.floatWindowScene = FloatWindowScene.XR_VOIP;
        this.activityBlackList = new ArrayList();
        this.forbiddenRegions = new ArrayList();
        this.needUpdateForbiddenRegion = AFLambdaS334S0000000_36.get$arr$(113);
        this.startPointX = builder.LIZ;
        this.startPointY = builder.LIZIZ;
        this.windowWidth = builder.LIZJ;
        this.windowHeight = builder.LIZLLL;
        this.leftMargin = builder.LJ;
        this.rightMargin = builder.LJFF;
        this.topMargin = 0;
        this.bottomMargin = 0;
        this.supportZoom = builder.LJI;
        this.zoomMinScale = builder.LJII;
        this.zoomMaxScale = builder.LJIIIIZZ;
        this.resetSizeWhenShow = builder.LJIIIZ;
        this.resetToStartWhenShow = builder.LJIIJ;
        this.supportAdsorption = true;
        this.adsorptionMode = builder.LJIIJJI;
        this.floatWindowScene = builder.LJIIL;
        this.activityBlackList = builder.LJIILIIL;
        this.forbiddenRegions = builder.LJIILJJIL;
        this.canUseDialogFragment = builder.LJIILLIIL;
        this.needUpdateForbiddenRegion = builder.LJIILL;
        this.supportFold = builder.LJIIZILJ;
        this.foldWhenFirstShow = builder.LJIJ;
    }
}
