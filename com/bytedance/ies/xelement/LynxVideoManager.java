package com.bytedance.ies.xelement;

import X.AbstractC2349481GrH;
import X.C1558930qYq;
import X.C1572320quR;
import X.C2349491GrI;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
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
public class LynxVideoManager extends UISimpleView<AbstractC2349481GrH> {
    public static final C2349491GrI Companion = new Object() { // from class: X.1GrI
    };

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        ((AbstractC2349481GrH) this.mView).destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        ((AbstractC2349481GrH) this.mView).LIZ();
        super.onPropsUpdated();
        System.out.println((Object) "LynxVideoManager- onPropsUpdated");
    }

    public LynxVideoManager(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxUIMethod
    public final void getDuration(Callback callback) {
        int duration = ((AbstractC2349481GrH) this.mView).getDuration();
        if (callback != null) {
            callback.invoke(0, Integer.valueOf(duration));
        }
    }

    @LynxProp(name = "autolifecycle")
    public final void setAutoLifecycle(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- autolifecycle -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setAutoLifecycle(z);
    }

    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- autoplay -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setAutoPlay(z);
    }

    @LynxProp(name = "devicechangeaware")
    public final void setDeviceChangeAware(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- devicechangeaware -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setDeviceChangeAware(z);
    }

    @LynxProp(name = "inittime")
    public final void setInitTime(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- inittime -> ");
        sb.append(i);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setInitTime(i);
    }

    @LynxProp(name = "loop")
    public final void setLoop(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- loop -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setLoop(z);
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- muted -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setMuted(z);
    }

    @LynxProp(name = "performanceLog")
    @Deprecated(message = "use setLogExtra")
    public final void setPerformanceLog(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- performanceLog -> ");
        sb.append(str);
        System.out.println((Object) StringBuilderCache.release(sb));
        if (str != null) {
            ((AbstractC2349481GrH) this.mView).setPerformanceLog(str);
        }
    }

    @LynxProp(name = "preload")
    public final void setPreload(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- preload -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setPreload(z);
    }

    @LynxProp(name = "rate")
    public final void setRate(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- rate -> ");
        sb.append(i);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setRate(i);
    }

    @LynxProp(name = "singleplayer")
    public final void setSinglePlayer(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- singleplayer -> ");
        sb.append(z);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setSinglePlayer(z);
    }

    @LynxProp(name = "videoheight")
    public final void setVideoHeight(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- videoheight -> ");
        sb.append(i);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setVideoHeight(i);
    }

    @LynxProp(name = "videowidth")
    public final void setVideoWidth(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- videowidth -> ");
        sb.append(i);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setVideoWidth(i);
    }

    @LynxProp(name = "volume")
    public final void setVolume(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- preload -> ");
        sb.append(f);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setVolume(f);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AbstractC2349481GrH createView(Context context) {
        C1558930qYq c1558930qYq = XElementInitializer.LIZIZ.getValue().LIZ;
        if (c1558930qYq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localConfig");
            c1558930qYq = null;
        }
        Function1<Context, AbstractC2349481GrH> function1 = c1558930qYq.LIZ;
        Intrinsics.checkNotNull(function1);
        Intrinsics.checkNotNull(context);
        AbstractC2349481GrH abstractC2349481GrHInvoke = function1.invoke(context);
        abstractC2349481GrHInvoke.setStateChangeReporter(new ALambdaS1031S0100000_49(this, 1));
        return abstractC2349481GrHInvoke;
    }

    @LynxProp(name = "log-extra")
    public final void setLogExtra(ReadableMap readableMap) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- log-extra -> ");
        sb.append(readableMap);
        System.out.println((Object) StringBuilderCache.release(sb));
        if (readableMap != null) {
            AbstractC2349481GrH abstractC2349481GrH = (AbstractC2349481GrH) this.mView;
            HashMap<String, Object> mapAsHashMap = readableMap.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "it.asHashMap()");
            abstractC2349481GrH.setLogExtra(mapAsHashMap);
        }
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- objectfit -> ");
        sb.append(objectFit);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setObjectFit(objectFit);
    }

    @LynxProp(name = "singleplayerscene")
    public final void setSinglePlayerScene(String singlePlayerScene) {
        Intrinsics.checkNotNullParameter(singlePlayerScene, "singlePlayerScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- singleplayerscene -> ");
        sb.append(singlePlayerScene);
        System.out.println((Object) StringBuilderCache.release(sb));
        ((AbstractC2349481GrH) this.mView).setSinglePlayerScene(singlePlayerScene);
    }

    @LynxProp(name = "poster")
    public final void setPoster(Dynamic poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        ReadableType type = poster.getType();
        if (type != null && C1572320quR.LIZ[type.ordinal()] == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxVideoManager- poster -> ");
            sb.append(poster.asString());
            System.out.println((Object) StringBuilderCache.release(sb));
            String strAsString = poster.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "poster.asString()");
            if (strAsString.length() > 0) {
                AbstractC2349481GrH abstractC2349481GrH = (AbstractC2349481GrH) this.mView;
                String strAsString2 = poster.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "poster.asString()");
                abstractC2349481GrH.setPoster(strAsString2);
            }
        }
    }

    @LynxProp(name = "src")
    public final void setSrc(Dynamic awemeStr) {
        Intrinsics.checkNotNullParameter(awemeStr, "awemeStr");
        ReadableType type = awemeStr.getType();
        if (type != null && C1572320quR.LIZ[type.ordinal()] == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxVideoManager- src -> ");
            sb.append(awemeStr.asString());
            System.out.println((Object) StringBuilderCache.release(sb));
            String strAsString = awemeStr.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "awemeStr.asString()");
            if (strAsString.length() > 0) {
                AbstractC2349481GrH abstractC2349481GrH = (AbstractC2349481GrH) this.mView;
                String strAsString2 = awemeStr.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "awemeStr.asString()");
                abstractC2349481GrH.setSrc(strAsString2);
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
        ((AbstractC2349481GrH) this.mView).setBorderRadius((float[]) objectRef.element);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @LynxProp(name = "__control")
    public final void setControl(String str) {
        List listSplit$default;
        AbstractC2349481GrH abstractC2349481GrH;
        JSONObject jSONObject;
        AbstractC2349481GrH abstractC2349481GrH2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxVideoManager- __control -> ");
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
                            ((AbstractC2349481GrH) this.mView).LJ();
                            break;
                        }
                        break;
                    case -619198582:
                        if (str2.equals("requestfullscreen")) {
                            ((AbstractC2349481GrH) this.mView).LIZJ();
                            break;
                        }
                        break;
                    case 3443508:
                        if (str2.equals("play") && (abstractC2349481GrH2 = (AbstractC2349481GrH) this.mView) != null) {
                            abstractC2349481GrH2.LJFF(null);
                            break;
                        }
                        break;
                    case 3526264:
                        if (str2.equals("seek")) {
                            try {
                                jSONObject = new JSONObject((String) listSplit$default2.get(1));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.xe.LynxVideoManager", "secon10", "java/lang/Exception", ProfileManager.VERSION);
                                jSONObject = new JSONObject();
                            }
                            AbstractC2349481GrH abstractC2349481GrH3 = (AbstractC2349481GrH) this.mView;
                            if (abstractC2349481GrH3 != null) {
                                int iOptInt = jSONObject.optInt("position", 0);
                                if (jSONObject.optInt("play") == 1) {
                                    z = true;
                                }
                                abstractC2349481GrH3.LJI(iOptInt, z);
                                break;
                            }
                        }
                        break;
                    case 106440182:
                        if (str2.equals("pause") && (abstractC2349481GrH = (AbstractC2349481GrH) this.mView) != null) {
                            abstractC2349481GrH.LIZIZ();
                            break;
                        }
                        break;
                }
            }
        }
    }
}
