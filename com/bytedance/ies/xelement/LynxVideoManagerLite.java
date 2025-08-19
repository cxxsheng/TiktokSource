package com.bytedance.ies.xelement;

import X.C1572330quS;
import X.C2349501GrJ;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;
import com.lynx.tasm.behavior.ui.utils.LynxBackground;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1031S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LynxVideoManagerLite extends UISimpleView<DeclarativeVideoPlayBoxViewDelegate> {
    public static final C2349501GrJ Companion = new Object() { // from class: X.1GrJ
    };

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).onPropsUpdateOnce();
        super.onPropsUpdated();
        System.out.println((Object) "LynxVideoManagerLite- onPropsUpdated");
    }

    public LynxVideoManagerLite(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxProp(name = "video-tag")
    public final void setVideoTag(String str) {
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setVideoTag(str);
    }

    @LynxUIMethod
    public final void getDuration(Callback callback) {
        int duration = ((DeclarativeVideoPlayBoxViewDelegate) this.mView).getDuration();
        if (callback != null) {
            callback.invoke(0, Integer.valueOf(duration));
        }
    }

    @LynxProp(name = "autolifecycle")
    public final void setAutoLifecycle(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- autolifecycle -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setAutoLifecycle(z);
    }

    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- autoplay -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setAutoPlay(z);
    }

    @LynxProp(name = "devicechangeaware")
    public final void setDeviceChangeAware(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- devicechangeaware -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setDeviceChangeAware(z);
    }

    @LynxProp(name = "enableplaylistener")
    public final void setEnablePlayListener(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- enableplaylistener -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setEnablePlayListener(z);
    }

    @LynxProp(name = "inittime")
    public final void setInitTime(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- inittime -> ");
        sb.append(i);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setInitTime(i);
    }

    @LynxProp(name = "loop")
    public final void setLoop(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- loop -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setLoop(z);
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- muted -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setMuted(z);
    }

    @LynxProp(name = "performanceLog")
    @Deprecated(message = "use setLogExtra")
    public final void setPerformanceLog(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- performanceLog -> ");
        sb.append(str);
        System.out.println((Object) StringBuilderCache.release(sb));
        if (str != null) {
            ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setPerformanceLog(str);
        }
    }

    @LynxProp(name = "preload")
    public final void setPreload(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- preload -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setPreload(z);
    }

    @LynxProp(name = "rate")
    public final void setRate(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- rate -> ");
        sb.append(i);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setRate(i);
    }

    public final void setResourceLoader(IXResourceLoader<XResourceLoadInfo> loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        System.out.println((Object) "LynxVideoManagerLite- setResourceLoader");
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setResourceLoader(loader);
    }

    @LynxProp(name = "singleplayer")
    public final void setSinglePlayer(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- singleplayer -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setSinglePlayer(z);
    }

    @LynxProp(name = "volume")
    public final void setVolume(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- preload -> ");
        sb.append(f);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setVolume(f);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public DeclarativeVideoPlayBoxViewDelegate createView(Context context) {
        Function1<Context, DeclarativeVideoPlayBoxViewDelegate> declarativeVideoPlayBoxViewProvider = XElementInitializerLite.Companion.getInstance().getConfig().getDeclarativeVideoPlayBoxViewProvider();
        Intrinsics.checkNotNull(declarativeVideoPlayBoxViewProvider);
        Intrinsics.checkNotNull(context);
        DeclarativeVideoPlayBoxViewDelegate declarativeVideoPlayBoxViewDelegateInvoke = declarativeVideoPlayBoxViewProvider.invoke(context);
        declarativeVideoPlayBoxViewDelegateInvoke.setStateChangeReporter(new ALambdaS1031S0100000_49(this, 2));
        return declarativeVideoPlayBoxViewDelegateInvoke;
    }

    @LynxProp(name = "log-extra")
    public final void setLogExtra(ReadableMap readableMap) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- log-extra -> ");
        sb.append(readableMap);
        System.out.println((Object) StringBuilderCache.release(sb));
        if (readableMap != null) {
            DeclarativeVideoPlayBoxViewDelegate declarativeVideoPlayBoxViewDelegate = (DeclarativeVideoPlayBoxViewDelegate) this.mView;
            HashMap<String, Object> mapAsHashMap = readableMap.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "it.asHashMap()");
            declarativeVideoPlayBoxViewDelegate.setLogExtra(mapAsHashMap);
        }
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- objectfit -> ");
        sb.append(objectFit);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setObjectFit(objectFit);
    }

    @LynxProp(name = "poster")
    public final void setPoster(Dynamic poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        ReadableType type = poster.getType();
        if (type != null && C1572330quS.LIZ[type.ordinal()] == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxVideoManagerLite- poster -> ");
            sb.append(poster.asString());
            System.out.println((Object) StringBuilderCache.release(sb));
            String strAsString = poster.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "poster.asString()");
            if (strAsString.length() > 0) {
                DeclarativeVideoPlayBoxViewDelegate declarativeVideoPlayBoxViewDelegate = (DeclarativeVideoPlayBoxViewDelegate) this.mView;
                String strAsString2 = poster.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "poster.asString()");
                declarativeVideoPlayBoxViewDelegate.setPoster(strAsString2);
            }
        }
    }

    @LynxProp(name = "src")
    public final void setSrc(Dynamic awemeStr) {
        Intrinsics.checkNotNullParameter(awemeStr, "awemeStr");
        ReadableType type = awemeStr.getType();
        if (type != null && C1572330quS.LIZ[type.ordinal()] == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxVideoManagerLite- src -> ");
            sb.append(awemeStr.asString());
            System.out.println((Object) StringBuilderCache.release(sb));
            String strAsString = awemeStr.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "awemeStr.asString()");
            if (strAsString.length() > 0) {
                DeclarativeVideoPlayBoxViewDelegate declarativeVideoPlayBoxViewDelegate = (DeclarativeVideoPlayBoxViewDelegate) this.mView;
                String strAsString2 = awemeStr.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "awemeStr.asString()");
                declarativeVideoPlayBoxViewDelegate.setSrc(strAsString2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBorderRadiusUpdated(int i) {
        BorderRadius borderRadius;
        boolean z;
        super.onBorderRadiusUpdated(i);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LynxBackground lynxBackground = getLynxBackground();
        if (lynxBackground != null && (borderRadius = lynxBackground.getBorderRadius()) != null) {
            int paddingLeft = this.mView.getPaddingLeft();
            int paddingRight = this.mView.getPaddingRight();
            int paddingTop = this.mView.getPaddingTop();
            int paddingBottom = this.mView.getPaddingBottom();
            borderRadius.updateSize(this.mView.getWidth() + paddingLeft + paddingRight, this.mView.getHeight() + paddingTop + paddingBottom);
            float[] array = borderRadius.getArray();
            T t2 = 0;
            t2 = 0;
            if (array != null) {
                int i2 = 0;
                if (array.length == 8) {
                    z = true;
                } else {
                    z = false;
                }
                if (Boolean.valueOf(z).booleanValue()) {
                    float f = paddingLeft;
                    float f2 = paddingTop;
                    float f3 = paddingRight;
                    float f4 = paddingBottom;
                    float[] fArr = {f, f2, f3, f2, f3, f4, f, f4};
                    do {
                        array[i2] = Math.max(0.0f, array[i2] - fArr[i2]);
                        i2++;
                    } while (i2 < 8);
                    t2 = array;
                }
            }
            objectRef.element = t2;
        }
        ((DeclarativeVideoPlayBoxViewDelegate) this.mView).setBorderRadius((float[]) objectRef.element);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @LynxProp(name = "__control")
    public final void setControl(String str) {
        List listSplit$default;
        DeclarativeVideoPlayBoxViewDelegate declarativeVideoPlayBoxViewDelegate;
        JSONObject jSONObject;
        DeclarativeVideoPlayBoxViewDelegate declarativeVideoPlayBoxViewDelegate2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManagerLite- __control -> ");
        sb.append(str);
        System.out.println((Object) StringBuilderCache.release(sb));
        if (str != null) {
            Companion.getClass();
            boolean z = false;
            if (LynxVideoManagerKt.isNotNullOrEmpty(str) && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_*_"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() == 3 && 1 != 0) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_*_"}, false, 0, 6, (Object) null);
                String str2 = (String) listSplit$default2.get(0);
                switch (str2.hashCode()) {
                    case -1879513255:
                        if (str2.equals("exitfullscreen")) {
                            ((DeclarativeVideoPlayBoxViewDelegate) this.mView).performZoomOut();
                            break;
                        }
                        break;
                    case -619198582:
                        if (str2.equals("requestfullscreen")) {
                            ((DeclarativeVideoPlayBoxViewDelegate) this.mView).performZoom();
                            break;
                        }
                        break;
                    case 3443508:
                        if (str2.equals("play") && (declarativeVideoPlayBoxViewDelegate2 = (DeclarativeVideoPlayBoxViewDelegate) this.mView) != null) {
                            DeclarativeVideoPlayBoxViewDelegate.playReal$default(declarativeVideoPlayBoxViewDelegate2, null, 1, null);
                            break;
                        }
                        break;
                    case 3526264:
                        if (str2.equals("seek")) {
                            try {
                                jSONObject = new JSONObject((String) listSplit$default2.get(1));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.xe.LynxVideoManagerLite", "secon10", "java/lang/Exception", ProfileManager.VERSION);
                                jSONObject = new JSONObject();
                            }
                            DeclarativeVideoPlayBoxViewDelegate declarativeVideoPlayBoxViewDelegate3 = (DeclarativeVideoPlayBoxViewDelegate) this.mView;
                            if (declarativeVideoPlayBoxViewDelegate3 != null) {
                                int iOptInt = jSONObject.optInt("position", 0);
                                if (jSONObject.optInt("play") == 1) {
                                    z = true;
                                }
                                declarativeVideoPlayBoxViewDelegate3.seek(iOptInt, z);
                                break;
                            }
                        }
                        break;
                    case 106440182:
                        if (str2.equals("pause") && (declarativeVideoPlayBoxViewDelegate = (DeclarativeVideoPlayBoxViewDelegate) this.mView) != null) {
                            declarativeVideoPlayBoxViewDelegate.pause();
                            break;
                        }
                        break;
                }
            }
        }
    }
}
