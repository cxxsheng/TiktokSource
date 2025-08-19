package com.tt.miniapp.component.nativeview.canvas;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntity;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntityBuilder;
import com.tt.miniapp.component.nativeview.api.CoverCommonParam;
import com.tt.miniapp.component.nativeview.api.CoverCommonParamBuilder;
import com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class CanvasComponent extends BaseAppComponent {
    public static final Companion Companion = new Companion();
    public Canvas canvasView;
    public AbsoluteLayout container;
    public int mLeft;
    public int mTop;

    public static final class Companion {
    }

    public static final class CanvasModel {
        public static final Companion Companion = new Companion();
        public String canvasViewId;
        public CoverCommonParam coverParam;
        public String data;
        public Boolean disableScroll;
        public boolean hasData;
        public boolean hasHeight;
        public boolean hasLeft;
        public boolean hasTop;
        public boolean hasWidth;
        public double height;
        public int left;
        public ComponentPositionEntity position;
        public int top;
        public double width;

        public final String getCanvasViewId() {
            return this.canvasViewId;
        }

        public final CoverCommonParam getCoverParam() {
            return this.coverParam;
        }

        public final String getData() {
            return this.data;
        }

        public final Boolean getDisableScroll() {
            return this.disableScroll;
        }

        public final boolean getHasData() {
            return this.hasData;
        }

        public final boolean getHasHeight() {
            return this.hasHeight;
        }

        public final boolean getHasLeft() {
            return this.hasLeft;
        }

        public final boolean getHasTop() {
            return this.hasTop;
        }

        public final boolean getHasWidth() {
            return this.hasWidth;
        }

        public final double getHeight() {
            return this.height;
        }

        public final int getLeft() {
            return this.left;
        }

        public final ComponentPositionEntity getPosition() {
            return this.position;
        }

        public final int getTop() {
            return this.top;
        }

        public final double getWidth() {
            return this.width;
        }

        public final void setCanvasViewId(String str) {
            this.canvasViewId = str;
        }

        public final void setCoverParam(CoverCommonParam coverCommonParam) {
            this.coverParam = coverCommonParam;
        }

        public final void setData(String str) {
            this.data = str;
        }

        public final void setDisableScroll(Boolean bool) {
            this.disableScroll = bool;
        }

        public final void setHasData(boolean z) {
            this.hasData = z;
        }

        public final void setHasHeight(boolean z) {
            this.hasHeight = z;
        }

        public final void setHasLeft(boolean z) {
            this.hasLeft = z;
        }

        public final void setHasTop(boolean z) {
            this.hasTop = z;
        }

        public final void setHasWidth(boolean z) {
            this.hasWidth = z;
        }

        public final void setHeight(double d) {
            this.height = d;
        }

        public final void setLeft(int i) {
            this.left = i;
        }

        public final void setPosition(ComponentPositionEntity componentPositionEntity) {
            this.position = componentPositionEntity;
        }

        public final void setTop(int i) {
            this.top = i;
        }

        public final void setWidth(double d) {
            this.width = d;
        }

        public static final class Companion {
            public final CanvasModel parse(ParamsProvider paramsProvider) {
                Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
                CanvasModel canvasModel = new CanvasModel();
                JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
                canvasModel.setCanvasViewId(jSONObjectAsJsonObj.optString("canvasViewId"));
                canvasModel.setData(jSONObjectAsJsonObj.optString("data"));
                canvasModel.setHasData(jSONObjectAsJsonObj.has("data"));
                canvasModel.setTop(jSONObjectAsJsonObj.optInt("top", 0));
                canvasModel.setHasTop(jSONObjectAsJsonObj.has("top"));
                canvasModel.setLeft(jSONObjectAsJsonObj.optInt("left", 0));
                canvasModel.setHasLeft(jSONObjectAsJsonObj.has("left"));
                canvasModel.setWidth(jSONObjectAsJsonObj.optDouble("width", 0.0d));
                canvasModel.setHasWidth(jSONObjectAsJsonObj.has("width"));
                canvasModel.setHeight(jSONObjectAsJsonObj.optDouble("height", 0.0d));
                canvasModel.setHasHeight(jSONObjectAsJsonObj.has("height"));
                if (jSONObjectAsJsonObj.has("disableScroll")) {
                    canvasModel.setDisableScroll(Boolean.valueOf(jSONObjectAsJsonObj.optBoolean("disableScroll")));
                }
                if (jSONObjectAsJsonObj.has("position")) {
                    canvasModel.setPosition(new ComponentPositionEntityBuilder(jSONObjectAsJsonObj.optJSONObject("position")).data());
                }
                canvasModel.setCoverParam(new CoverCommonParamBuilder(jSONObjectAsJsonObj).data());
                return canvasModel;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(final WebEventCallback webEventCallback) {
        Canvas canvas = this.canvasView;
        Intrinsics.checkNotNull(canvas);
        canvas.removeView(new AbsCanvasRenderer.RemoveResultListener() { // from class: com.tt.miniapp.component.nativeview.canvas.CanvasComponent.onDestroy.1
            @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.RemoveResultListener
            public void onFailed() {
                WebEventCallback webEventCallback2 = webEventCallback;
                if (webEventCallback2 != null) {
                    webEventCallback2.invokeHandler(ApiCallbackData.Builder.Companion.createFail("removeCanvas", "Canvas environment not available", 2102, 91, "F").build().toString());
                }
            }

            @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.RemoveResultListener
            public void onSuccess() {
                WebEventCallback webEventCallback2 = webEventCallback;
                if (webEventCallback2 != null) {
                    webEventCallback2.invokeHandler(ApiCallbackData.Builder.Companion.createOk("removeCanvas").build().toString());
                }
            }
        }, this);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        try {
            Canvas canvas = this.canvasView;
            Intrinsics.checkNotNull(canvas);
            AbsoluteLayout absoluteLayout = this.container;
            Intrinsics.checkNotNull(absoluteLayout);
            setupModel(canvas, absoluteLayout, CanvasModel.Companion.parse(updateProperties), false);
            if (webEventCallback != null) {
                webEventCallback.invokeHandler(ApiCallbackData.Builder.Companion.createOk("updateCanvas").build().toString());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.com3.na.can1.can8", "ouv", "java/lang/Throwable", ProfileManager.VERSION);
            if (webEventCallback != null) {
                ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
                String strGenerateThrowableExtraInfo = ApiCallResultHelper.generateThrowableExtraInfo(th);
                Intrinsics.checkNotNullExpressionValue(strGenerateThrowableExtraInfo, "generateThrowableExtraInfo(throwable)");
                webEventCallback.invokeHandler(companion.createFail("updateCanvas", strGenerateThrowableExtraInfo, 2101, 92, "F").build().toString());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003e  */
    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.content.Context r5, com.tt.miniapp.view.webcore.AbsoluteLayout r6, com.tt.miniapp.component.nativeview.ParamsProvider r7, final com.tt.option.ext.WebEventCallback r8) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "container"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "properties"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.tt.miniapp.component.nativeview.canvas.Canvas r1 = new com.tt.miniapp.component.nativeview.canvas.Canvas
            com.tt.miniapp.base.MiniAppContext r0 = r4.getMiniAppContext()
            r1.<init>(r5, r0)
            r4.canvasView = r1
            r4.container = r6
            com.tt.miniapp.component.nativeview.canvas.CanvasComponent$onCreateView$listener$1 r2 = new com.tt.miniapp.component.nativeview.canvas.CanvasComponent$onCreateView$listener$1
            r2.<init>()
            com.tt.miniapp.component.nativeview.canvas.CanvasComponent$CanvasModel$Companion r0 = com.tt.miniapp.component.nativeview.canvas.CanvasComponent.CanvasModel.Companion
            com.tt.miniapp.component.nativeview.canvas.CanvasComponent$CanvasModel r3 = r0.parse(r7)
            com.tt.miniapp.component.nativeview.canvas.Canvas r1 = r4.canvasView
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 1
            r4.setupModel(r1, r6, r3, r0)
            com.tt.miniapp.component.nativeview.NativeComponentService$RenderType r0 = r4.getRenderType()
            if (r0 == 0) goto L53
            com.tt.miniapp.component.nativeview.NativeComponentService$RenderType r1 = r4.getRenderType()
            com.tt.miniapp.component.nativeview.NativeComponentService$RenderType r0 = com.tt.miniapp.component.nativeview.NativeComponentService.RenderType.SURFACE
            if (r1 != r0) goto L69
        L3e:
            com.tt.miniapp.component.nativeview.canvas.Canvas r1 = r4.canvasView
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = r3.getCanvasViewId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.setupEmbedMode(r2, r0, r4)
        L4d:
            com.tt.miniapp.component.nativeview.canvas.Canvas r0 = r4.canvasView
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L53:
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = "^[0-9]+-[0-9]+-[0-9]+$"
            r1.<init>(r0)
            java.lang.String r0 = r3.getCanvasViewId()
            if (r0 != 0) goto L62
            java.lang.String r0 = ""
        L62:
            boolean r0 = r1.matches(r0)
            if (r0 == 0) goto L69
            goto L3e
        L69:
            com.tt.miniapp.component.nativeview.canvas.Canvas r0 = r4.canvasView
            r6.addView(r0)
            com.tt.miniapp.component.nativeview.canvas.Canvas r0 = r4.canvasView
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.setup(r2)
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.canvas.CanvasComponent.onCreateView(android.content.Context, com.tt.miniapp.view.webcore.AbsoluteLayout, com.tt.miniapp.component.nativeview.ParamsProvider, com.tt.option.ext.WebEventCallback):android.view.View");
    }

    private final void setupModel(Canvas canvas, AbsoluteLayout absoluteLayout, CanvasModel canvasModel, boolean z) {
        int iMax;
        int iMax2;
        ViewGroup.LayoutParams layoutParams = canvas.getLayoutParams();
        Boolean disableScroll = canvasModel.getDisableScroll();
        if (disableScroll != null) {
            canvas.setDisableScroll(disableScroll.booleanValue());
        }
        ComponentPositionEntity position = canvasModel.getPosition();
        int i = 0;
        if (position != null) {
            int iMax3 = position.width;
            int iMax4 = position.height;
            if (z) {
                iMax3 = Math.max(iMax3, 1);
                iMax4 = Math.max(iMax4, 1);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(canvas, new AbsoluteLayout.LayoutParams(iMax3, iMax4, position.left - absoluteLayout.getWebScrollX(), position.top - absoluteLayout.getWebScrollY()));
        } else {
            if (canvasModel.getHasWidth()) {
                iMax = NativeDimenUtil.convertRxToPx(canvasModel.getWidth());
            } else if (layoutParams != null) {
                iMax = layoutParams.width;
            } else {
                iMax = 0;
            }
            if (canvasModel.getHasHeight()) {
                iMax2 = NativeDimenUtil.convertRxToPx(canvasModel.getHeight());
            } else if (layoutParams != null) {
                iMax2 = layoutParams.height;
            } else {
                iMax2 = 0;
            }
            if (canvasModel.getHasLeft()) {
                this.mLeft = canvasModel.getLeft();
            }
            if (canvasModel.getHasTop()) {
                this.mTop = canvasModel.getTop();
            }
            if (z) {
                iMax = Math.max(iMax, 1);
                iMax2 = Math.max(iMax2, 1);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(canvas, new AbsoluteLayout.LayoutParams(iMax, iMax2, NativeDimenUtil.convertRxToPx(this.mLeft) - absoluteLayout.getWebScrollX(), NativeDimenUtil.convertRxToPx(this.mTop) - absoluteLayout.getWebScrollY()));
        }
        CoverCommonParam coverParam = canvasModel.getCoverParam();
        if (coverParam != null) {
            if (coverParam.hasZIndex) {
                ViewGroup.LayoutParams layoutParams2 = canvas.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
                ((AbsoluteLayout.LayoutParams) layoutParams2).zIndex = coverParam.zIndex;
            }
            if (coverParam.hasFixed) {
                ViewGroup.LayoutParams layoutParams3 = canvas.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
                ((AbsoluteLayout.LayoutParams) layoutParams3).isFixed = coverParam.fixed;
            }
            if (coverParam.hasHidden) {
                if (coverParam.hidden) {
                    i = 8;
                }
                canvas.setVisibility(i);
            }
        }
    }
}
