package com.ss.android.ugc.aweme.poi.delivery.lynx;

import X.C835470WjG;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShoppingBounceLynxView extends UISimpleView<FrameLayout> {
    public final String TAG;
    public FrameLayout view;

    @LynxUIMethod
    public final void cancelAnim() {
        ALog.i(this.TAG, "cancelAnim");
        FrameLayout frameLayout = this.view;
        if (frameLayout != null) {
            C835470WjG.LIZ(frameLayout);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingBounceLynxView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "ShoppingBounceLynxView";
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public FrameLayout createView(Context context) {
        if (context == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.view = frameLayout;
        return frameLayout;
    }

    @LynxUIMethod
    public final void preLoadImage(ReadableMap readableMap) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preLoadImage:");
        sb.append(readableMap);
        ALog.i(str, StringBuilderCache.release(sb));
        if (readableMap != null) {
            String string = readableMap.getString("image_url");
            boolean z = readableMap.getBoolean("need_update", false);
            FrameLayout frameLayout = this.view;
            if (frameLayout != null) {
                Activity activity = ViewUtils.getActivity(frameLayout);
                Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                Intrinsics.checkNotNull(string);
                C835470WjG.LIZJ(activity, string, z);
            }
        }
    }

    @LynxUIMethod
    public final void startAnim(ReadableMap readableMap) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startAnim:");
        sb.append(readableMap);
        ALog.i(str, StringBuilderCache.release(sb));
        if (readableMap != null) {
            int i = readableMap.getInt("scale_type", 0);
            int i2 = readableMap.getInt("begin_x", 0);
            int i3 = readableMap.getInt("begin_y", 0);
            int i4 = readableMap.getInt("end_x", 0);
            int i5 = readableMap.getInt("end_y", 0);
            int i6 = readableMap.getInt("control_x", 0);
            int i7 = readableMap.getInt("control_y", 0);
            int i8 = readableMap.getInt("duration", 650);
            String string = readableMap.getString("image_url");
            int i9 = readableMap.getInt("width", 0);
            int i10 = readableMap.getInt("height", 0);
            FrameLayout frameLayout = this.view;
            if (frameLayout != null) {
                if (i == 0) {
                    Activity activity = ViewUtils.getActivity(frameLayout);
                    Point point = new Point(i2, i3);
                    Point point2 = new Point(i4, i5);
                    Point point3 = new Point(i6, i7);
                    Intrinsics.checkNotNull(string);
                    C835470WjG.LIZLLL(activity, frameLayout, point, point2, point3, string, i9, i10, i8);
                    return;
                }
                Activity activity2 = ViewUtils.getActivity(frameLayout);
                Point point4 = new Point(MapModeKtxKt.LIZ(Integer.valueOf(i2)), MapModeKtxKt.LIZ(Integer.valueOf(i3)));
                Point point5 = new Point(MapModeKtxKt.LIZ(Integer.valueOf(i4)), MapModeKtxKt.LIZ(Integer.valueOf(i5)));
                Point point6 = new Point(MapModeKtxKt.LIZ(Integer.valueOf(i6)), MapModeKtxKt.LIZ(Integer.valueOf(i7)));
                Intrinsics.checkNotNull(string);
                C835470WjG.LIZLLL(activity2, frameLayout, point4, point5, point6, string, MapModeKtxKt.LIZ(Integer.valueOf(i9)), MapModeKtxKt.LIZ(Integer.valueOf(i10)), i8);
            }
        }
    }
}
