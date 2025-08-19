package com.bytedance.ies.bullet.service.popup;

import X.C1534950pwA;
import X.C1540130q4W;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.ies.bullet.base.core.common.PadAdapterStyle;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.PopupTriggerType;
import com.bytedance.ies.bullet.service.sdk.param.PopupType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PopupFragmentConfig {
    public static final C1540130q4W Companion = new Object() { // from class: X.0q4W
    };
    public boolean allowClosed;
    public int baseHeight;
    public final BulletContext bulletContext;
    public final Bundle bundle;
    public boolean clickThroughMask;
    public boolean closeByGesture;
    public boolean closeByMask;
    public boolean compatCoordinateLayoutScollView;
    public boolean disableImmersive;
    public boolean dragBack;
    public boolean dragByGesture;
    public int dragDownCloseThreshold;
    public int dragDownThreshold;
    public boolean dragFollowGesture;
    public int dragHeight;
    public int dragUpThreshold;
    public Integer dragUppingThreshold;
    public final Bundle extraBundle;
    public int height;
    public int heightPercent;
    public boolean hideNavBar;
    public boolean hideStatusBar;
    public boolean ignoreKeyboardPadding;
    public boolean isAdjustPan;
    public boolean keyboardAdjust;
    public boolean listenKeyboard;
    public boolean maskCloseUntilLoaded;
    public int maskColor;
    public Integer navBarColor;
    public String originContainerId;
    public int peekDownCloseThreshold;
    public int radius;
    public int resizeDuration;
    public final Uri schema;
    public int screenHeight;
    public int screenWidth;
    public final String sessionId;
    public String title;
    public Integer titleColor;
    public int touchLimit;
    public PopupTriggerType triggerOrigin;
    public PopupType type;
    public boolean uniformStyleAdapter;
    public int width;

    public final boolean getAllowClosed() {
        return this.allowClosed;
    }

    public final BulletContext getBulletContext() {
        return this.bulletContext;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final boolean getClickThroughMask() {
        return this.clickThroughMask;
    }

    public final boolean getCloseByGesture() {
        return this.closeByGesture;
    }

    public final boolean getCloseByMask() {
        return this.closeByMask;
    }

    public final boolean getCompatCoordinateLayoutScollView() {
        return this.compatCoordinateLayoutScollView;
    }

    public final boolean getDisableImmersive() {
        return this.disableImmersive;
    }

    public final boolean getDragBack() {
        return this.dragBack;
    }

    public final boolean getDragByGesture() {
        return this.dragByGesture;
    }

    public final int getDragDownCloseThreshold() {
        return this.dragDownCloseThreshold;
    }

    public final int getDragDownThreshold() {
        return this.dragDownThreshold;
    }

    public final boolean getDragFollowGesture() {
        return this.dragFollowGesture;
    }

    public final int getDragHeight() {
        return this.dragHeight;
    }

    public final int getDragUpThreshold() {
        return this.dragUpThreshold;
    }

    public final Integer getDragUppingThreshold() {
        return this.dragUppingThreshold;
    }

    public final Bundle getExtraBundle() {
        return this.extraBundle;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getHeightPercent() {
        return this.heightPercent;
    }

    public final boolean getHideNavBar() {
        return this.hideNavBar;
    }

    public final boolean getHideStatusBar() {
        return this.hideStatusBar;
    }

    public final boolean getIgnoreKeyboardPadding() {
        return this.ignoreKeyboardPadding;
    }

    public final boolean getKeyboardAdjust() {
        return this.keyboardAdjust;
    }

    public final boolean getListenKeyboard() {
        return this.listenKeyboard;
    }

    public final boolean getMaskCloseUntilLoaded() {
        return this.maskCloseUntilLoaded;
    }

    public final int getMaskColor() {
        return this.maskColor;
    }

    public final Integer getNavBarColor() {
        return this.navBarColor;
    }

    public final String getOriginContainerId() {
        return this.originContainerId;
    }

    public final int getPeekDownCloseThreshold() {
        return this.peekDownCloseThreshold;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final int getResizeDuration() {
        return this.resizeDuration;
    }

    public final Uri getSchema() {
        return this.schema;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getTitleColor() {
        return this.titleColor;
    }

    public final int getTouchLimit() {
        return this.touchLimit;
    }

    public final PopupTriggerType getTriggerOrigin() {
        return this.triggerOrigin;
    }

    public final PopupType getType() {
        return this.type;
    }

    public final boolean getUniformStyleAdapter() {
        return this.uniformStyleAdapter;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isAdjustPan() {
        return this.isAdjustPan;
    }

    private final int getBaseHeight() {
        int i;
        if (this.uniformStyleAdapter && (i = this.baseHeight) > 0) {
            return i;
        }
        return this.screenHeight;
    }

    public final boolean isFullScreen() {
        if (this.width <= 0 && this.height <= 0) {
            return true;
        }
        return false;
    }

    public final boolean isDelayOpen() {
        return Intrinsics.areEqual(new BooleanParam(this.bulletContext.getSchemaModelUnion().LIZ, "delay_open", null).getValue(), Boolean.TRUE);
    }

    public final boolean isScanOpen() {
        return Intrinsics.areEqual(new BooleanParam(this.bulletContext.getSchemaModelUnion().LIZ, "scan_open", null).getValue(), Boolean.TRUE);
    }

    public final boolean showOnSuccess() {
        return Intrinsics.areEqual(new BooleanParam(this.bulletContext.getSchemaModelUnion().LIZ, "show_on_success", Boolean.FALSE).getValue(), Boolean.TRUE);
    }

    public final boolean useBridge3() {
        return Intrinsics.areEqual(new BooleanParam(this.bulletContext.getSchemaModelUnion().LIZ, "use_xbridge3", Boolean.FALSE).getValue(), Boolean.TRUE);
    }

    public final void setAdjustPan(boolean z) {
        this.isAdjustPan = z;
    }

    public final void setAllowClosed(boolean z) {
        this.allowClosed = z;
    }

    public final void setClickThroughMask(boolean z) {
        this.clickThroughMask = z;
    }

    public final void setCloseByGesture(boolean z) {
        this.closeByGesture = z;
    }

    public final void setCloseByMask(boolean z) {
        this.closeByMask = z;
    }

    public final void setCompatCoordinateLayoutScollView(boolean z) {
        this.compatCoordinateLayoutScollView = z;
    }

    public final void setDisableImmersive(boolean z) {
        this.disableImmersive = z;
    }

    public final void setDragBack(boolean z) {
        this.dragBack = z;
    }

    public final void setDragByGesture(boolean z) {
        this.dragByGesture = z;
    }

    public final void setDragDownCloseThreshold(int i) {
        this.dragDownCloseThreshold = i;
    }

    public final void setDragDownThreshold(int i) {
        this.dragDownThreshold = i;
    }

    public final void setDragFollowGesture(boolean z) {
        this.dragFollowGesture = z;
    }

    public final void setDragHeight(int i) {
        this.dragHeight = i;
    }

    public final void setDragUpThreshold(int i) {
        this.dragUpThreshold = i;
    }

    public final void setDragUppingThreshold(Integer num) {
        this.dragUppingThreshold = num;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setHeightPercent(int i) {
        this.heightPercent = i;
    }

    public final void setHideNavBar(boolean z) {
        this.hideNavBar = z;
    }

    public final void setHideStatusBar(boolean z) {
        this.hideStatusBar = z;
    }

    public final void setIgnoreKeyboardPadding(boolean z) {
        this.ignoreKeyboardPadding = z;
    }

    public final void setKeyboardAdjust(boolean z) {
        this.keyboardAdjust = z;
    }

    public final void setListenKeyboard(boolean z) {
        this.listenKeyboard = z;
    }

    public final void setMaskCloseUntilLoaded(boolean z) {
        this.maskCloseUntilLoaded = z;
    }

    public final void setMaskColor(int i) {
        this.maskColor = i;
    }

    public final void setNavBarColor(Integer num) {
        this.navBarColor = num;
    }

    public final void setPeekDownCloseThreshold(int i) {
        this.peekDownCloseThreshold = i;
    }

    public final void setRadius(int i) {
        this.radius = i;
    }

    public final void setResizeDuration(int i) {
        this.resizeDuration = i;
    }

    public final void setScreenHeight(int i) {
        this.screenHeight = i;
    }

    public final void setScreenWidth(int i) {
        this.screenWidth = i;
    }

    public final void setTitleColor(Integer num) {
        this.titleColor = num;
    }

    public final void setTouchLimit(int i) {
        this.touchLimit = i;
    }

    public final void setUniformStyleAdapter(boolean z) {
        this.uniformStyleAdapter = z;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setOriginContainerId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originContainerId = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setTriggerOrigin(PopupTriggerType popupTriggerType) {
        Intrinsics.checkNotNullParameter(popupTriggerType, "<set-?>");
        this.triggerOrigin = popupTriggerType;
    }

    public final void setType(PopupType popupType) {
        Intrinsics.checkNotNullParameter(popupType, "<set-?>");
        this.type = popupType;
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02f3 A[PHI: r7
      0x02f3: PHI (r7v8 com.bytedance.ies.bullet.service.sdk.param.PopupType) = 
      (r7v0 com.bytedance.ies.bullet.service.sdk.param.PopupType)
      (r7v14 com.bytedance.ies.bullet.service.sdk.param.PopupType)
     binds: [B:225:0x02f1, B:223:0x02ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0317 A[PHI: r2
      0x0317: PHI (r2v26 java.lang.Double) = (r2v5 java.lang.Double), (r2v28 java.lang.Double) binds: [B:350:0x04e0, B:238:0x0311] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0321 A[PHI: r1 r2
      0x0321: PHI (r1v15 java.lang.Integer) = (r1v1 java.lang.Integer), (r1v17 java.lang.Integer) binds: [B:354:0x04ea, B:241:0x031b] A[DONT_GENERATE, DONT_INLINE]
      0x0321: PHI (r2v25 java.lang.Double) = (r2v6 java.lang.Double), (r2v26 java.lang.Double) binds: [B:354:0x04ea, B:241:0x031b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x032b A[PHI: r1 r2 r5
      0x032b: PHI (r1v14 java.lang.Integer) = (r1v2 java.lang.Integer), (r1v15 java.lang.Integer) binds: [B:358:0x04f4, B:244:0x0325] A[DONT_GENERATE, DONT_INLINE]
      0x032b: PHI (r2v24 java.lang.Double) = (r2v7 java.lang.Double), (r2v25 java.lang.Double) binds: [B:358:0x04f4, B:244:0x0325] A[DONT_GENERATE, DONT_INLINE]
      0x032b: PHI (r5v3 java.lang.Double) = (r5v0 java.lang.Double), (r5v5 java.lang.Double) binds: [B:358:0x04f4, B:244:0x0325] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0374 A[PHI: r15
      0x0374: PHI (r15v7 int) = (r15v2 int), (r15v8 int) binds: [B:336:0x0492, B:264:0x036b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0391 A[PHI: r14 r15
      0x0391: PHI (r14v5 int) = (r14v2 int), (r14v6 int) binds: [B:340:0x04a6, B:271:0x0388] A[DONT_GENERATE, DONT_INLINE]
      0x0391: PHI (r15v6 int) = (r15v3 int), (r15v7 int) binds: [B:340:0x04a6, B:271:0x0388] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x049b A[PHI: r15
      0x049b: PHI (r15v3 int) = (r15v2 int), (r15v7 int), (r15v7 int), (r15v7 int) binds: [B:336:0x0492, B:338:0x0496, B:268:0x037e, B:270:0x0386] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x04af A[PHI: r14 r15
      0x04af: PHI (r14v3 int) = (r14v2 int), (r14v5 int), (r14v5 int), (r14v5 int) binds: [B:340:0x04a6, B:342:0x04aa, B:275:0x039b, B:277:0x03a3] A[DONT_GENERATE, DONT_INLINE]
      0x04af: PHI (r15v4 int) = (r15v3 int), (r15v6 int), (r15v6 int), (r15v6 int) binds: [B:340:0x04a6, B:342:0x04aa, B:275:0x039b, B:277:0x03a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x04e9 A[PHI: r2
      0x04e9: PHI (r2v6 java.lang.Double) = (r2v5 java.lang.Double), (r2v26 java.lang.Double) binds: [B:350:0x04e0, B:352:0x04e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x04f3 A[PHI: r1 r2
      0x04f3: PHI (r1v2 java.lang.Integer) = (r1v1 java.lang.Integer), (r1v15 java.lang.Integer) binds: [B:354:0x04ea, B:356:0x04ee] A[DONT_GENERATE, DONT_INLINE]
      0x04f3: PHI (r2v7 java.lang.Double) = (r2v6 java.lang.Double), (r2v25 java.lang.Double) binds: [B:354:0x04ea, B:356:0x04ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x04fd A[PHI: r1 r2 r5
      0x04fd: PHI (r1v3 java.lang.Integer) = (r1v2 java.lang.Integer), (r1v14 java.lang.Integer) binds: [B:358:0x04f4, B:360:0x04f8] A[DONT_GENERATE, DONT_INLINE]
      0x04fd: PHI (r2v8 java.lang.Double) = (r2v7 java.lang.Double), (r2v24 java.lang.Double) binds: [B:358:0x04f4, B:360:0x04f8] A[DONT_GENERATE, DONT_INLINE]
      0x04fd: PHI (r5v1 java.lang.Double) = (r5v0 java.lang.Double), (r5v3 java.lang.Double) binds: [B:358:0x04f4, B:360:0x04f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0617  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateWithContext(android.content.Context r22) {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.popup.PopupFragmentConfig.updateWithContext(android.content.Context):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e A[PHI: r2
      0x006e: PHI (r2v1 int) = (r2v0 int), (r2v3 int) binds: [B:35:0x0089, B:27:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int initRadius(X.C1540060q4P r6, android.content.Context r7) {
        /*
            r5 = this;
            android.app.Activity r0 = X.C1226520huh.LIZ(r7)
            if (r0 == 0) goto L92
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L92
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            if (r0 == 0) goto L92
            int r0 = r0.getWidth()
            int r1 = com.bytedance.ies.bullet.core.device.UIUtils.LJFF(r0, r7)
        L1a:
            boolean r0 = r5.uniformStyleAdapter
            r3 = 0
            if (r0 == 0) goto L5b
            r0 = 480(0x1e0, float:6.73E-43)
            if (r1 < r0) goto L5b
            if (r6 == 0) goto L2f
            com.bytedance.ies.bullet.service.sdk.param.DoubleParam r0 = r6.LJI
            if (r0 == 0) goto L55
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L5b
        L2f:
            r0 = 20
            int r2 = com.bytedance.ies.bullet.core.device.UIUtils.LIZIZ(r0, r7)
        L35:
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r4 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "initRadius: 弹窗圆角 = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "px"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PopupLog"
            r4.getClass()
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger.LIZIZ(r0, r1, r3, r3)
            return r2
        L55:
            java.lang.String r0 = "schemaRadius"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L2f
        L5b:
            if (r6 == 0) goto L88
            com.bytedance.ies.bullet.service.sdk.param.DoubleParam r0 = r6.LJFF
            if (r0 == 0) goto L83
            java.lang.Object r0 = r0.getValue()
            java.lang.Double r0 = (java.lang.Double) r0
            if (r0 == 0) goto L88
            double r0 = r0.doubleValue()
            int r2 = (int) r0
        L6e:
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r6.LJJJJJL
            if (r0 == 0) goto L8c
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L35
            int r2 = com.bytedance.ies.bullet.core.device.UIUtils.LIZIZ(r2, r7)
            goto L35
        L83:
            java.lang.String r0 = "radius"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L88:
            r2 = 0
            if (r6 == 0) goto L35
            goto L6e
        L8c:
            java.lang.String r0 = "radiusUseDp"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L35
        L92:
            r1 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.popup.PopupFragmentConfig.initRadius(X.0q4P, android.content.Context):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031 A[PHI: r8
      0x0031: PHI (r8v3 java.lang.Integer) = (r8v0 java.lang.Integer), (r8v4 java.lang.Integer) binds: [B:42:0x00f4, B:17:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fd A[PHI: r8
      0x00fd: PHI (r8v1 java.lang.Integer) = (r8v0 java.lang.Integer), (r8v3 java.lang.Integer) binds: [B:42:0x00f4, B:44:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int initWidth(X.C1540060q4P r11, android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.popup.PopupFragmentConfig.initWidth(X.0q4P, android.content.Context):int");
    }

    public PopupFragmentConfig(String bid, Uri url, Bundle bundle, Context context) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(context, "context");
        this.schema = url;
        this.bundle = bundle;
        this.allowClosed = true;
        this.dragDownCloseThreshold = -1;
        this.dragDownThreshold = -1;
        this.dragFollowGesture = true;
        this.dragHeight = -1;
        this.dragUpThreshold = -1;
        this.height = -1;
        this.hideNavBar = true;
        this.isAdjustPan = true;
        this.originContainerId = "";
        this.peekDownCloseThreshold = -1;
        this.resizeDuration = 300;
        this.screenHeight = -1;
        this.screenWidth = -1;
        this.title = "";
        this.triggerOrigin = PopupTriggerType.FINISH;
        this.type = PopupType.CENTER;
        this.width = -1;
        this.heightPercent = -1;
        this.baseHeight = -1;
        BulletContext orCreateContext = BulletContextManager.Companion.getInstance().getOrCreateContext(bid, url, bundle, false, null);
        this.bulletContext = orCreateContext;
        this.sessionId = orCreateContext.getSessionId();
        this.uniformStyleAdapter = (AnnieXRuntime.LIZIZ().LJFF() || AnnieXRuntime.LIZIZ().LJ()) && C1534950pwA.LJI(orCreateContext.getSchemaModelUnion().LIZ) == PadAdapterStyle.UNIFORM_STYLE;
        if (context instanceof Activity) {
            updateWithContext(context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0073 A[PHI: r1
      0x0073: PHI (r1v10 java.lang.Integer) = (r1v1 java.lang.Integer), (r1v11 java.lang.Integer) binds: [B:76:0x01bb, B:18:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d A[PHI: r1 r6
      0x007d: PHI (r1v9 java.lang.Integer) = (r1v2 java.lang.Integer), (r1v10 java.lang.Integer) binds: [B:80:0x01c5, B:21:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r6v4 java.lang.Integer) = (r6v1 java.lang.Integer), (r6v6 java.lang.Integer) binds: [B:80:0x01c5, B:21:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c4 A[PHI: r1
      0x01c4: PHI (r1v2 java.lang.Integer) = (r1v1 java.lang.Integer), (r1v10 java.lang.Integer) binds: [B:76:0x01bb, B:78:0x01bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ce A[PHI: r1 r6
      0x01ce: PHI (r1v3 java.lang.Integer) = (r1v2 java.lang.Integer), (r1v9 java.lang.Integer) binds: [B:80:0x01c5, B:82:0x01c9] A[DONT_GENERATE, DONT_INLINE]
      0x01ce: PHI (r6v2 java.lang.Integer) = (r6v1 java.lang.Integer), (r6v4 java.lang.Integer) binds: [B:80:0x01c5, B:82:0x01c9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int initHeight(X.C1540060q4P r13, android.content.Context r14, int r15, int r16) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.popup.PopupFragmentConfig.initHeight(X.0q4P, android.content.Context, int, int):int");
    }
}
