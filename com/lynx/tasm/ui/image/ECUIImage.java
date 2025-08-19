package com.lynx.tasm.ui.image;

import X.C1886380z4z;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.ScrollStateChangeListener;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.event.LynxInternalEvent;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes32.dex */
public final class ECUIImage extends UIImage<ECFrescoImageView> {
    public final String EVENT_ERROR;
    public final String EVENT_LOAD;
    public final String TAG;
    public String ecSource;
    public int mImageDstHeight;
    public int mImageDstWidth;
    public boolean mIsNoSubSampleMode;
    public boolean mPendingLoad;
    public int mScrollState;
    public ScrollStateChangeListener mScrollStateChangeListener;
    public boolean mSuspendable;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Boolean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void reloadImage() {
        if (this.mSuspendable && this.mScrollState != 0) {
            this.mPendingLoad = true;
        } else {
            ((FrescoImageView) this.mView).maybeUpdateView();
        }
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        if ((this.mImageDstWidth < getWidth() || this.mImageDstHeight < getHeight()) && !hasAnimationRunning()) {
            ((FrescoImageView) this.mView).markDirty();
        }
    }

    public ECUIImage(LynxContext lynxContext) {
        super(lynxContext);
        this.EVENT_ERROR = "error";
        this.EVENT_LOAD = TrackLoadSettingsAtom.TYPE;
        this.TAG = "ECUIImage";
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBorderRadiusUpdated(int i) {
        super.onBorderRadiusUpdated(i);
        ((ECFrescoImageView) this.mView).recordUseRadiusBitmap(getHasRadius());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "fade-duration")
    public final void setFadeDuration(int i) {
        if (getView() != 0) {
            ((FrescoImageView) getView()).setFadeDuration(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "pierced-src")
    public final void setPiercedSrc(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ((ECFrescoImageView) getView()).setPiercedSrc(url);
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.image.AbsUIImage
    public void setSource(String str) {
        super.setSource(str);
        String str2 = this.ecSource;
        if (str2 != null && !Intrinsics.areEqual(str2, str)) {
            this.mImageDstWidth = 0;
            this.mImageDstHeight = 0;
        }
        this.mImageDstWidth = 0;
        this.mImageDstHeight = 0;
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxUI
    public ECFrescoImageView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        ECFrescoImageView eCFrescoImageView = new ECFrescoImageView(context, this.mDraweeControllerBuilder, null, ImageExtensionsKt.LIZIZ(null), this);
        eCFrescoImageView.setNoSubSampleMode(this.mIsNoSubSampleMode);
        eCFrescoImageView.setImageLoaderCallback(new ImageLoaderCallback() { // from class: com.lynx.tasm.ui.image.ECUIImage.createView.1
            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public boolean isPendingLoad() {
                return ECUIImage.this.mPendingLoad;
            }

            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public void onImageDstSize(int i, int i2) {
                ECUIImage eCUIImage = ECUIImage.this;
                eCUIImage.mImageDstWidth = i;
                eCUIImage.mImageDstHeight = i2;
            }

            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public void onImageLoadSuccess(int i, int i2) {
                ECUIImage eCUIImage = ECUIImage.this;
                Map<String, EventsListener> map = eCUIImage.mEvents;
                if (map != null && map.containsKey(eCUIImage.EVENT_LOAD)) {
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(ECUIImage.this.getSign(), ECUIImage.this.EVENT_LOAD);
                    lynxDetailEvent.addDetail("height", Integer.valueOf(i2));
                    lynxDetailEvent.addDetail("width", Integer.valueOf(i));
                    ECUIImage.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                }
            }

            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public void onImageLoadFailed(LynxError lynxError, int i, int i2) {
                if (lynxError == null) {
                    return;
                }
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(ECUIImage.this.getSign(), ECUIImage.this.EVENT_ERROR);
                lynxDetailEvent.addDetail(BgAudioManagerClient.API_CALLBACK_ERRMSG, lynxError.getSummaryMessage());
                lynxDetailEvent.addDetail("lynx_categorized_code", Integer.valueOf(i));
                lynxDetailEvent.addDetail("error_code", Integer.valueOf(i2));
                ECUIImage.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                ECUIImage.this.getLynxContext().getEventEmitter().onInternalEvent(new LynxInternalEvent(ECUIImage.this.getSign(), 0));
                lynxError.addCustomInfo("image_categorized_code", String.valueOf(i));
                ECUIImage.this.getLynxContext().reportResourceError(ECUIImage.this.ecSource, "image", lynxError);
            }
        });
        eCFrescoImageView.setImageRedirectListener(new ImageAsyncRedirectListener() { // from class: com.lynx.tasm.ui.image.ECUIImage.createView.2
            @Override // com.lynx.tasm.ui.image.ImageAsyncRedirectListener
            public final void onAsyncRedirectFinish() {
                ECUIImage.this.reloadImage();
            }
        });
        return eCFrescoImageView;
    }

    @LynxProp(name = "monitor-info")
    public final void setMonitorInfo(ReadableMap source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String[] strArr = new String[2];
        int i = 0;
        do {
            strArr[i] = "";
            i++;
        } while (i < 2);
        String string = source.getString("bizTag");
        if (string != null) {
            strArr[0] = string;
        }
        String string2 = source.getString("sceneTag");
        if (string2 != null) {
            strArr[1] = string2;
        }
        setMonitorTag(strArr);
    }

    public final void setMonitorParams(Map<String, ? extends Object> params) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(params, "params");
        for (String str : params.keySet()) {
            Object obj = params.get(str);
            if (obj != null) {
                ECFrescoImageView eCFrescoImageView = (ECFrescoImageView) this.mView;
                Object ecCallerContext = null;
                if (eCFrescoImageView != null) {
                    ecCallerContext = eCFrescoImageView.getEcCallerContext();
                }
                if ((ecCallerContext instanceof C1886380z4z) && (c1886380z4z = (C1886380z4z) ecCallerContext) != null) {
                    c1886380z4z.recordBizCategory(str, obj);
                }
            }
        }
    }

    public final void setMonitorTag(String[] monitor) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        if (monitor.length != 2) {
            return;
        }
        String str = monitor[0];
        String str2 = monitor[1];
        ECFrescoImageView eCFrescoImageView = (ECFrescoImageView) this.mView;
        Object ecCallerContext = null;
        if (eCFrescoImageView != null) {
            ecCallerContext = eCFrescoImageView.getEcCallerContext();
        }
        if ((ecCallerContext instanceof C1886380z4z) && (c1886380z4z = (C1886380z4z) ecCallerContext) != null) {
            c1886380z4z.LJII(str, str2);
        }
    }

    @Override // com.lynx.tasm.ui.image.UIImage
    @LynxProp(name = "subsample")
    public void setSubSample(String str) {
        if (str != null && (StringsKt__StringsJVMKt.equals(str, "false", true) || StringsKt__StringsJVMKt.equals(str, "no", true))) {
            this.mIsNoSubSampleMode = true;
        } else {
            this.mIsNoSubSampleMode = false;
        }
        T t2 = this.mView;
        if (t2 != 0) {
            ((FrescoImageView) t2).setNoSubSampleMode(this.mIsNoSubSampleMode);
        }
    }

    @Override // com.lynx.tasm.ui.image.UIImage
    @LynxProp(name = "suspendable")
    public void setSuspendable(Dynamic dynamic) {
        ReadableType type;
        this.mSuspendable = false;
        if (dynamic != null && (type = dynamic.getType()) != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.mSuspendable = TextUtils.equals("true", dynamic.asString());
                }
            } else {
                this.mSuspendable = dynamic.asBoolean();
            }
        }
        if (!this.mSuspendable) {
            unRegisterScrollStateListener(this.mScrollStateChangeListener);
            return;
        }
        if (this.mScrollStateChangeListener == null) {
            this.mScrollStateChangeListener = new ScrollStateChangeListener() { // from class: com.lynx.tasm.ui.image.ECUIImage.setSuspendable.1
                @Override // com.lynx.tasm.behavior.ui.ScrollStateChangeListener
                public final void onScrollStateChanged(int i2) {
                    ECUIImage eCUIImage = ECUIImage.this;
                    eCUIImage.mScrollState = i2;
                    if (eCUIImage.mPendingLoad && i2 == 0) {
                        eCUIImage.mPendingLoad = false;
                        eCUIImage.reloadImage();
                    }
                }
            };
        }
        registerScrollStateListener(this.mScrollStateChangeListener);
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBeforeAnimation(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 > this.mImageDstWidth || i4 > this.mImageDstHeight) {
            ((FrescoImageView) this.mView).tryFetchImage(i3, i4, i5, i6, i7, i8);
        }
    }
}
