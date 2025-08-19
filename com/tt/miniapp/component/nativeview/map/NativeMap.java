package com.tt.miniapp.component.nativeview.map;

import X.C0XNL;
import android.app.Application;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntity;
import com.tt.miniapp.component.nativeview.api.CoverCommonParam;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NativeMap extends Map {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public boolean com_tt_miniapp_component_nativeview_map_NativeMap__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.component.nativeview.map.Map, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_map_NativeMap_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.component.nativeview.map.Map
    public void update(MapModel mapModel) {
        int i;
        int iConvertRxToPx;
        int iConvertRxToPx2;
        int iConvertMapWidth;
        int iConvertMapHeight;
        AbsoluteLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(mapModel, "mapModel");
        Application applicationContext = getMiniAppContext().getApplicationContext();
        if (!isRenderInBrowser()) {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
            AbsoluteLayout.LayoutParams layoutParams3 = (AbsoluteLayout.LayoutParams) layoutParams2;
            ComponentPositionEntity componentPositionEntity = mapModel.position;
            if (componentPositionEntity != null) {
                int webScrollX = componentPositionEntity.left - this.mParent.getWebScrollX();
                int webScrollY = mapModel.position.top - this.mParent.getWebScrollY();
                ComponentPositionEntity componentPositionEntity2 = mapModel.position;
                layoutParams = new AbsoluteLayout.LayoutParams(componentPositionEntity2.width, componentPositionEntity2.height, webScrollX, webScrollY);
            } else {
                if (mapModel.hasLeft) {
                    iConvertRxToPx = NativeDimenUtil.convertRxToPx(mapModel.left) - this.mParent.getWebScrollX();
                } else {
                    iConvertRxToPx = layoutParams3.x;
                }
                if (mapModel.hasTop) {
                    iConvertRxToPx2 = NativeDimenUtil.convertRxToPx(mapModel.top) - this.mParent.getWebScrollY();
                } else {
                    iConvertRxToPx2 = layoutParams3.y;
                }
                if (mapModel.hasWidth) {
                    iConvertMapWidth = convertMapWidth(applicationContext, mapModel.width);
                } else {
                    iConvertMapWidth = ((ViewGroup.LayoutParams) layoutParams3).width;
                }
                if (mapModel.hasHeight) {
                    iConvertMapHeight = convertMapHeight(applicationContext, mapModel.height);
                } else {
                    iConvertMapHeight = ((ViewGroup.LayoutParams) layoutParams3).height;
                }
                layoutParams = new AbsoluteLayout.LayoutParams(iConvertMapWidth, iConvertMapHeight, iConvertRxToPx, iConvertRxToPx2);
            }
            CoverCommonParam coverCommonParam = mapModel.coverParam;
            if (coverCommonParam != null) {
                if (coverCommonParam.hasFixed) {
                    layoutParams.isFixed = coverCommonParam.fixed;
                }
                if (coverCommonParam.hasZIndex) {
                    layoutParams.zIndex = coverCommonParam.zIndex;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        }
        CoverCommonParam coverCommonParam2 = mapModel.coverParam;
        if (coverCommonParam2 != null && coverCommonParam2.hasHidden) {
            if (coverCommonParam2.hidden) {
                i = 8;
            } else {
                i = 0;
            }
            setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeMap(AbsoluteLayout parent, MapComponent mComponent) {
        super(parent, mComponent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mComponent, "mComponent");
    }

    private final int convertMapHeight(Context context, double d) {
        return Math.min(NativeDimenUtil.convertRxToPx(d), UIUtils.getScreenHeightWithNavBar(context));
    }

    private final int convertMapWidth(Context context, double d) {
        return Math.min(NativeDimenUtil.convertRxToPx(d), UIUtils.getScreenWidthWithNavBar(context));
    }

    public static boolean com_tt_miniapp_component_nativeview_map_NativeMap_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NativeMap nativeMap, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nativeMap.com_tt_miniapp_component_nativeview_map_NativeMap__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, nativeMap);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.NativeMap", "com_tt_miniapp_component_nativeview_map_NativeMap_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.tt.miniapp.component.nativeview.map.Map
    public void initView(MapModel model, Context context) {
        AbsoluteLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        BdpLogger.i("map_NativeMap", "initNativeMap");
        addView(this.mMapView, new FrameLayout.LayoutParams(-1, -1));
        ComponentPositionEntity componentPositionEntity = model.position;
        if (componentPositionEntity != null) {
            int webScrollX = componentPositionEntity.left - this.mParent.getWebScrollX();
            int webScrollY = model.position.top - this.mParent.getWebScrollY();
            ComponentPositionEntity componentPositionEntity2 = model.position;
            layoutParams = new AbsoluteLayout.LayoutParams(componentPositionEntity2.width, componentPositionEntity2.height, webScrollX, webScrollY);
        } else {
            layoutParams = new AbsoluteLayout.LayoutParams(convertMapWidth(context, model.width), convertMapHeight(context, model.height), NativeDimenUtil.convertRxToPx(model.left) - this.mParent.getWebScrollX(), NativeDimenUtil.convertRxToPx(model.top) - this.mParent.getWebScrollY());
        }
        this.mParent.addView(this, layoutParams);
    }
}
