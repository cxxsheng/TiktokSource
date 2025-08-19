package com.bytedance.ies.ugc.aweme.hunter.view.regionimg;

import X.InterfaceC1804360wwh;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.image.ImageErrorCodeUtils;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LynxRegionImageView extends LynxUI<RegionImageView> {
    public final LynxContext a;

    public LynxRegionImageView(LynxContext lynxContext) {
        super(lynxContext);
        this.a = lynxContext;
    }

    @LynxProp(name = "placeholder")
    public final void setPlaceholder(String placeholder) {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        getView().setPlaceHolder(placeholder);
    }

    @LynxProp(name = "image-info")
    public final void setImageInfo(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        try {
            String string = readableMap.getString("src");
            Rect rect = new Rect(readableMap.getInt("left"), readableMap.getInt("top"), readableMap.getInt("right"), readableMap.getInt("bottom"));
            RegionImageView view = getView();
            Intrinsics.checkNotNull(string);
            view.LIZJ(string, rect);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.v.reg11.lyn65", "seimi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        RegionImageView regionImageView = new RegionImageView(context);
        regionImageView.setImageLoaderCallback(new InterfaceC1804360wwh() { // from class: X.0wwg
            @Override // X.InterfaceC1804360wwh
            public final void onLoadSuccess() {
            }

            @Override // X.InterfaceC1804360wwh
            public final void LIZ(String src, Rect region, Throwable th) {
                String message;
                EventEmitter eventEmitter;
                Intrinsics.checkNotNullParameter(src, "src");
                Intrinsics.checkNotNullParameter(region, "region");
                int iCheckImageException = ImageErrorCodeUtils.checkImageException(th);
                int iCheckImageExceptionCategory = ImageErrorCodeUtils.checkImageExceptionCategory(iCheckImageException);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Android region-image loading failed, the url is ");
                sb.append(src);
                sb.append(", target decode region is ");
                sb.append(region);
                sb.append(". the error msg is ");
                if (th == null || (message = th.getMessage()) == null) {
                    message = "null";
                }
                sb.append(message);
                String strRelease = StringBuilderCache.release(sb);
                HashMap map = new HashMap();
                map.put("eventName", "binderror");
                map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, strRelease);
                map.put("error_code", Integer.valueOf(iCheckImageException));
                map.put("lynx_categorized_code", Integer.valueOf(iCheckImageExceptionCategory));
                LynxContext lynxContext = this.LIZ.a;
                if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
                    eventEmitter.sendCustomEvent(new LynxCustomEvent(this.LIZ.getSign(), "notification", map));
                }
            }
        });
        return regionImageView;
    }
}
