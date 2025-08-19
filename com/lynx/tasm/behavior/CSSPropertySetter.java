package com.lynx.tasm.behavior;

import X.C2292391EhO;
import X.C2292401EhP;
import X.InterfaceC2292051Egq;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.mapbuffer.MapBuffer;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.list.AbsLynxList;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ttm.player.MediaPlayer;

/* loaded from: classes46.dex */
public class CSSPropertySetter {

    public static class UIPaintStyles {
        public ReadableArray mBackgroundClip;
        public int mBackgroundColor;
        public ReadableArray mBackgroundImage;
        public ReadableArray mBackgroundOrigin;
        public ReadableArray mBackgroundPosition;
        public ReadableArray mBackgroundRepeat;
        public ReadableArray mBackgroundSize;
        public Integer mBorderBottomColor;
        public ReadableArray mBorderBottomLeftRadius;
        public ReadableArray mBorderBottomRightRadius;
        public int mBorderBottomWidth;
        public Integer mBorderColor;
        public Integer mBorderLeftColor;
        public int mBorderLeftWidth;
        public ReadableArray mBorderRadius;
        public Integer mBorderRightColor;
        public int mBorderRightWidth;
        public Integer mBorderTopColor;
        public ReadableArray mBorderTopLeftRadius;
        public ReadableArray mBorderTopRightRadius;
        public int mBorderTopWidth;
        public int mBorderWidth;
        public ReadableArray mBoxShadow;
        public ReadableArray mClipPath;
        public ReadableArray mFilter;
        public float mFontSize;
        public int mImageRendering;
        public double mLayoutAnimationCreateDelay;
        public double mLayoutAnimationCreateDuration;
        public int mLayoutAnimationCreateProperty;
        public ReadableArray mLayoutAnimationCreateTimingFunction;
        public double mLayoutAnimationDeleteDelay;
        public double mLayoutAnimationDeleteDuration;
        public int mLayoutAnimationDeleteProperty;
        public ReadableArray mLayoutAnimationDeleteTimingFunction;
        public double mLayoutAnimationUpdateDelay;
        public double mLayoutAnimationUpdateDuration;
        public ReadableArray mLayoutAnimationUpdateTimingFunction;
        public ReadableArray mMaskClip;
        public ReadableArray mMaskImage;
        public ReadableArray mMaskOrigin;
        public ReadableArray mMaskPosition;
        public ReadableArray mMaskRepeat;
        public ReadableArray mMaskSize;
        public float mOpacity;
        public int mOutlineStyle;
        public float mOutlineWidth;
        public Integer mOverflow;
        public Integer mOverflowX;
        public Integer mOverflowY;
        public ReadableArray mPerspective;
        public ReadableArray mTransform;
        public ReadableArray mTransformOrigin;
        public int mVisibility;
        public int mBorderStyle = -1;
        public int mBorderLeftStyle = -1;
        public int mBorderRightStyle = -1;
        public int mBorderTopStyle = -1;
        public int mBorderBottomStyle = -1;
        public int mOutlineColor = ViewCompat.MEASURED_STATE_MASK;
        public int mDirection = 3;
    }

    public static <T extends ShadowNode> void updateStyles(T t2, MapBuffer mapBuffer) {
        if (mapBuffer != null && (t2 instanceof BaseTextShadowNode)) {
            BaseTextShadowNode baseTextShadowNode = (BaseTextShadowNode) t2;
            for (InterfaceC2292051Egq interfaceC2292051Egq : mapBuffer) {
                int key = interfaceC2292051Egq.getKey();
                if (key != 22) {
                    if (key != 73) {
                        if (key != 122) {
                            if (key != 130) {
                                if (key != 192) {
                                    if (key != 61) {
                                        if (key != 62) {
                                            if (key != 96) {
                                                if (key != 97) {
                                                    if (key != 195) {
                                                        if (key != 196) {
                                                            switch (key) {
                                                                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                                                    baseTextShadowNode.setWhiteSpace(interfaceC2292051Egq.LIZ());
                                                                    break;
                                                                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                                                    baseTextShadowNode.setLetterSpacing((float) interfaceC2292051Egq.LIZJ());
                                                                    break;
                                                                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                                                    baseTextShadowNode.setTextAlign(interfaceC2292051Egq.LIZ());
                                                                    break;
                                                                case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                                                                    baseTextShadowNode.setLineHeight((float) interfaceC2292051Egq.LIZJ());
                                                                    break;
                                                                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                                                                    baseTextShadowNode.setTextOverflow(interfaceC2292051Egq.LIZ());
                                                                    break;
                                                                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                                                    baseTextShadowNode.setFontSize((float) interfaceC2292051Egq.LIZJ());
                                                                    break;
                                                                case 48:
                                                                    baseTextShadowNode.setFontWeight(interfaceC2292051Egq.LIZ());
                                                                    break;
                                                            }
                                                        } else {
                                                            baseTextShadowNode.setTextStrokeColor(new C2292401EhP(new C2292391EhO(mapBuffer), 196));
                                                        }
                                                    } else {
                                                        baseTextShadowNode.setTextStrokeWidth((float) interfaceC2292051Egq.LIZJ());
                                                    }
                                                } else {
                                                    baseTextShadowNode.setTextShadow(new C2292391EhO(interfaceC2292051Egq.LIZLLL()));
                                                }
                                            } else {
                                                baseTextShadowNode.setTextDecoration(new C2292391EhO(interfaceC2292051Egq.LIZLLL()));
                                            }
                                        } else {
                                            baseTextShadowNode.setFontStyle(interfaceC2292051Egq.LIZ());
                                        }
                                    } else {
                                        baseTextShadowNode.setFontFamily(interfaceC2292051Egq.getString());
                                    }
                                } else {
                                    baseTextShadowNode.setTextIndent(new C2292391EhO(interfaceC2292051Egq.LIZLLL()));
                                }
                            } else {
                                baseTextShadowNode.setDirection(interfaceC2292051Egq.LIZ());
                            }
                        } else {
                            baseTextShadowNode.setWordBreakStrategy(interfaceC2292051Egq.LIZ());
                        }
                    } else {
                        baseTextShadowNode.setLineSpacing((float) interfaceC2292051Egq.LIZJ());
                    }
                } else {
                    baseTextShadowNode.setColor(new C2292401EhP(new C2292391EhO(mapBuffer), 22));
                }
            }
        }
    }

    public static void updateUIPaintStyle(LynxBaseUI lynxBaseUI, UIPaintStyles uIPaintStyles) {
        if (lynxBaseUI != null && uIPaintStyles != null) {
            lynxBaseUI.setBackgroundClip(uIPaintStyles.mBackgroundClip);
            lynxBaseUI.setBackgroundColor(uIPaintStyles.mBackgroundColor);
            lynxBaseUI.setBackgroundImage(uIPaintStyles.mBackgroundImage);
            lynxBaseUI.setBackgroundOrigin(uIPaintStyles.mBackgroundOrigin);
            lynxBaseUI.setBackgroundPosition(uIPaintStyles.mBackgroundPosition);
            lynxBaseUI.setBackgroundRepeat(uIPaintStyles.mBackgroundRepeat);
            lynxBaseUI.setBackgroundSize(uIPaintStyles.mBackgroundSize);
            lynxBaseUI.setMaskImage(uIPaintStyles.mMaskImage);
            lynxBaseUI.setMaskOrigin(uIPaintStyles.mMaskOrigin);
            lynxBaseUI.setMaskRepeat(uIPaintStyles.mMaskRepeat);
            lynxBaseUI.setMaskSize(uIPaintStyles.mMaskSize);
            lynxBaseUI.setMaskPosition(uIPaintStyles.mMaskPosition);
            lynxBaseUI.setMaskClip(uIPaintStyles.mMaskClip);
            lynxBaseUI.setBorderRadius(0, uIPaintStyles.mBorderRadius);
            lynxBaseUI.setBorderRadius(1, uIPaintStyles.mBorderTopLeftRadius);
            lynxBaseUI.setBorderRadius(2, uIPaintStyles.mBorderTopRightRadius);
            lynxBaseUI.setBorderRadius(3, uIPaintStyles.mBorderBottomRightRadius);
            lynxBaseUI.setBorderRadius(4, uIPaintStyles.mBorderBottomLeftRadius);
            lynxBaseUI.setOverflow(uIPaintStyles.mOverflow);
            lynxBaseUI.setOverflowX(uIPaintStyles.mOverflowX);
            lynxBaseUI.setOverflowY(uIPaintStyles.mOverflowY);
            lynxBaseUI.setBorderStyle(0, uIPaintStyles.mBorderStyle);
            lynxBaseUI.setBorderStyle(1, uIPaintStyles.mBorderLeftStyle);
            lynxBaseUI.setBorderStyle(2, uIPaintStyles.mBorderRightStyle);
            lynxBaseUI.setBorderStyle(3, uIPaintStyles.mBorderTopStyle);
            lynxBaseUI.setBorderStyle(4, uIPaintStyles.mBorderBottomStyle);
            lynxBaseUI.setBorderWidth(0, uIPaintStyles.mBorderWidth);
            lynxBaseUI.setBorderWidth(1, uIPaintStyles.mBorderLeftWidth);
            lynxBaseUI.setBorderWidth(2, uIPaintStyles.mBorderRightWidth);
            lynxBaseUI.setBorderWidth(3, uIPaintStyles.mBorderTopWidth);
            lynxBaseUI.setBorderWidth(4, uIPaintStyles.mBorderBottomWidth);
            lynxBaseUI.setBorderColor(0, uIPaintStyles.mBorderLeftColor);
            lynxBaseUI.setBorderColor(1, uIPaintStyles.mBorderRightColor);
            lynxBaseUI.setBorderColor(2, uIPaintStyles.mBorderTopColor);
            lynxBaseUI.setBorderColor(3, uIPaintStyles.mBorderBottomColor);
            lynxBaseUI.setOutlineColor(uIPaintStyles.mOutlineColor);
            lynxBaseUI.setOutlineWidth(uIPaintStyles.mOutlineWidth);
            lynxBaseUI.setOutlineStyle(uIPaintStyles.mOutlineStyle);
            lynxBaseUI.setFontSize(uIPaintStyles.mFontSize);
            lynxBaseUI.setLynxDirection(uIPaintStyles.mDirection);
            lynxBaseUI.setTransformOrigin(uIPaintStyles.mTransformOrigin);
            lynxBaseUI.setPerspective(uIPaintStyles.mPerspective);
            lynxBaseUI.setBoxShadow(uIPaintStyles.mBoxShadow);
            lynxBaseUI.setImageRendering(uIPaintStyles.mImageRendering);
            if (lynxBaseUI instanceof LynxUI) {
                LynxUI lynxUI = (LynxUI) lynxBaseUI;
                lynxUI.setClipPath(uIPaintStyles.mClipPath);
                lynxUI.setFilter(uIPaintStyles.mFilter);
                lynxUI.setLayoutAnimationCreateDelay(uIPaintStyles.mLayoutAnimationCreateDelay);
                lynxUI.setLayoutAnimationCreateDuration(uIPaintStyles.mLayoutAnimationCreateDuration);
                lynxUI.setLayoutAnimationCreateProperty(uIPaintStyles.mLayoutAnimationCreateProperty);
                lynxUI.setLayoutAnimationCreateTimingFunc(uIPaintStyles.mLayoutAnimationCreateTimingFunction);
                lynxUI.setLayoutAnimationDeleteDelay(uIPaintStyles.mLayoutAnimationDeleteDelay);
                lynxUI.setLayoutAnimationDeleteDuration(uIPaintStyles.mLayoutAnimationDeleteDuration);
                lynxUI.setLayoutAnimationDeleteProperty(uIPaintStyles.mLayoutAnimationDeleteProperty);
                lynxUI.setLayoutAnimationDeleteTimingFunc(uIPaintStyles.mLayoutAnimationDeleteTimingFunction);
                lynxUI.setLayoutAnimationUpdateDelay(uIPaintStyles.mLayoutAnimationUpdateDelay);
                lynxUI.setLayoutAnimationUpdateDuration(uIPaintStyles.mLayoutAnimationUpdateDuration);
                lynxUI.setLayoutAnimationUpdateTimingFunc(uIPaintStyles.mLayoutAnimationUpdateTimingFunction);
                lynxUI.setAlpha(uIPaintStyles.mOpacity);
                lynxUI.setVisibility(uIPaintStyles.mVisibility);
                lynxUI.setTransform(uIPaintStyles.mTransform);
            }
        }
    }

    public static void updateStyles(LynxBaseUI lynxBaseUI, MapBuffer mapBuffer) {
        UIPaintStyles orCreateUIPaintStyles;
        if (mapBuffer == null || (orCreateUIPaintStyles = lynxBaseUI.getOrCreateUIPaintStyles()) == null) {
            return;
        }
        for (InterfaceC2292051Egq interfaceC2292051Egq : mapBuffer) {
            int key = interfaceC2292051Egq.getKey();
            if (key != 5) {
                if (key != 7) {
                    if (key != 76) {
                        if (key != 77) {
                            if (key != 120) {
                                if (key != 121) {
                                    if (key != 129) {
                                        if (key != 130) {
                                            if (key != 142) {
                                                if (key != 143) {
                                                    switch (key) {
                                                        case 7:
                                                            break;
                                                        case 8:
                                                            int iLIZ = interfaceC2292051Egq.LIZ();
                                                            lynxBaseUI.setBorderColor(0, Integer.valueOf(iLIZ));
                                                            orCreateUIPaintStyles.mBorderLeftColor = Integer.valueOf(iLIZ);
                                                            continue;
                                                        case 9:
                                                            int iLIZ2 = interfaceC2292051Egq.LIZ();
                                                            lynxBaseUI.setBorderColor(1, Integer.valueOf(iLIZ2));
                                                            orCreateUIPaintStyles.mBorderRightColor = Integer.valueOf(iLIZ2);
                                                            continue;
                                                        case 10:
                                                            int iLIZ3 = interfaceC2292051Egq.LIZ();
                                                            lynxBaseUI.setBorderColor(2, Integer.valueOf(iLIZ3));
                                                            orCreateUIPaintStyles.mBorderTopColor = Integer.valueOf(iLIZ3);
                                                            continue;
                                                        case 11:
                                                            int iLIZ4 = interfaceC2292051Egq.LIZ();
                                                            lynxBaseUI.setBorderColor(3, Integer.valueOf(iLIZ4));
                                                            orCreateUIPaintStyles.mBorderBottomColor = Integer.valueOf(iLIZ4);
                                                            continue;
                                                        case 12:
                                                            C2292391EhO c2292391EhO = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                            lynxBaseUI.setBorderRadius(0, c2292391EhO);
                                                            orCreateUIPaintStyles.mBorderRadius = c2292391EhO;
                                                            continue;
                                                        case 13:
                                                            C2292391EhO c2292391EhO2 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                            lynxBaseUI.setBorderRadius(1, c2292391EhO2);
                                                            orCreateUIPaintStyles.mBorderTopLeftRadius = c2292391EhO2;
                                                            continue;
                                                        case 14:
                                                            C2292391EhO c2292391EhO3 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                            lynxBaseUI.setBorderRadius(4, c2292391EhO3);
                                                            orCreateUIPaintStyles.mBorderBottomLeftRadius = c2292391EhO3;
                                                            continue;
                                                        case 15:
                                                            C2292391EhO c2292391EhO4 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                            lynxBaseUI.setBorderRadius(2, c2292391EhO4);
                                                            orCreateUIPaintStyles.mBorderTopRightRadius = c2292391EhO4;
                                                            continue;
                                                        case 16:
                                                            C2292391EhO c2292391EhO5 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                            lynxBaseUI.setBorderRadius(3, c2292391EhO5);
                                                            orCreateUIPaintStyles.mBorderBottomRightRadius = c2292391EhO5;
                                                            continue;
                                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                            int iLIZJ = (int) interfaceC2292051Egq.LIZJ();
                                                            lynxBaseUI.setBorderWidth(0, iLIZJ);
                                                            orCreateUIPaintStyles.mBorderWidth = iLIZJ;
                                                            continue;
                                                        case 18:
                                                            int iLIZJ2 = (int) interfaceC2292051Egq.LIZJ();
                                                            lynxBaseUI.setBorderWidth(1, iLIZJ2);
                                                            orCreateUIPaintStyles.mBorderLeftWidth = iLIZJ2;
                                                            continue;
                                                        case 19:
                                                            int iLIZJ3 = (int) interfaceC2292051Egq.LIZJ();
                                                            lynxBaseUI.setBorderWidth(2, iLIZJ3);
                                                            orCreateUIPaintStyles.mBorderRightWidth = iLIZJ3;
                                                            continue;
                                                        case 20:
                                                            int iLIZJ4 = (int) interfaceC2292051Egq.LIZJ();
                                                            lynxBaseUI.setBorderWidth(3, iLIZJ4);
                                                            orCreateUIPaintStyles.mBorderTopWidth = iLIZJ4;
                                                            continue;
                                                        case 21:
                                                            int iLIZJ5 = (int) interfaceC2292051Egq.LIZJ();
                                                            lynxBaseUI.setBorderWidth(4, iLIZJ5);
                                                            orCreateUIPaintStyles.mBorderBottomWidth = iLIZJ5;
                                                            continue;
                                                        default:
                                                            switch (key) {
                                                                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                        float fLIZ = interfaceC2292051Egq.LIZ();
                                                                        ((LynxUI) lynxBaseUI).setAlpha(fLIZ);
                                                                        orCreateUIPaintStyles.mOpacity = fLIZ;
                                                                        break;
                                                                    } else {
                                                                        continue;
                                                                    }
                                                                case MotionEventCompat.AXIS_TILT /* 25 */:
                                                                    int iLIZ5 = interfaceC2292051Egq.LIZ();
                                                                    lynxBaseUI.setOverflow(iLIZ5);
                                                                    orCreateUIPaintStyles.mOverflow = Integer.valueOf(iLIZ5);
                                                                    break;
                                                                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                                                    float fLIZ2 = interfaceC2292051Egq.LIZ();
                                                                    lynxBaseUI.setFontSize(fLIZ2);
                                                                    orCreateUIPaintStyles.mFontSize = fLIZ2;
                                                                    break;
                                                                case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                        C2292391EhO c2292391EhO6 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                        lynxBaseUI.setTransform(c2292391EhO6);
                                                                        orCreateUIPaintStyles.mTransform = c2292391EhO6;
                                                                        break;
                                                                    } else {
                                                                        break;
                                                                    }
                                                                case 74:
                                                                    int iLIZ6 = interfaceC2292051Egq.LIZ();
                                                                    lynxBaseUI.setBorderStyle(0, iLIZ6);
                                                                    orCreateUIPaintStyles.mBorderStyle = iLIZ6;
                                                                    break;
                                                                case 104:
                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                        int iLIZ7 = interfaceC2292051Egq.LIZ();
                                                                        ((LynxUI) lynxBaseUI).setVisibility(iLIZ7);
                                                                        orCreateUIPaintStyles.mVisibility = iLIZ7;
                                                                        break;
                                                                    } else {
                                                                        break;
                                                                    }
                                                                case 123:
                                                                    C2292391EhO c2292391EhO7 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                    lynxBaseUI.setBackgroundClip(c2292391EhO7);
                                                                    orCreateUIPaintStyles.mBackgroundClip = c2292391EhO7;
                                                                    break;
                                                                case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                                                                    if (lynxBaseUI instanceof UIComponent) {
                                                                        ((UIComponent) lynxBaseUI).setZIndex(interfaceC2292051Egq.LIZ());
                                                                        break;
                                                                    } else {
                                                                        break;
                                                                    }
                                                                case 170:
                                                                    C2292391EhO c2292391EhO8 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                    lynxBaseUI.setMaskImage(c2292391EhO8);
                                                                    orCreateUIPaintStyles.mMaskImage = c2292391EhO8;
                                                                    break;
                                                                case BuildConfig.VERSION_CODE /* 190 */:
                                                                    C2292391EhO c2292391EhO9 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                    lynxBaseUI.setPerspective(c2292391EhO9);
                                                                    orCreateUIPaintStyles.mPerspective = c2292391EhO9;
                                                                    break;
                                                                case 193:
                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                        C2292391EhO c2292391EhO10 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                        ((LynxUI) lynxBaseUI).setClipPath(c2292391EhO10);
                                                                        orCreateUIPaintStyles.mClipPath = c2292391EhO10;
                                                                        break;
                                                                    } else {
                                                                        break;
                                                                    }
                                                                case 208:
                                                                    int iLIZ8 = interfaceC2292051Egq.LIZ();
                                                                    lynxBaseUI.setImageRendering(iLIZ8);
                                                                    orCreateUIPaintStyles.mImageRendering = iLIZ8;
                                                                    break;
                                                                default:
                                                                    switch (key) {
                                                                        case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                                                                            C2292391EhO c2292391EhO11 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                            lynxBaseUI.setMaskRepeat(c2292391EhO11);
                                                                            orCreateUIPaintStyles.mMaskRepeat = c2292391EhO11;
                                                                            break;
                                                                        case 201:
                                                                            C2292391EhO c2292391EhO12 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                            lynxBaseUI.setMaskPosition(c2292391EhO12);
                                                                            orCreateUIPaintStyles.mMaskPosition = c2292391EhO12;
                                                                            break;
                                                                        case 202:
                                                                            C2292391EhO c2292391EhO13 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                            lynxBaseUI.setMaskClip(c2292391EhO13);
                                                                            orCreateUIPaintStyles.mMaskClip = c2292391EhO13;
                                                                            break;
                                                                        case 203:
                                                                            C2292391EhO c2292391EhO14 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                            lynxBaseUI.setMaskOrigin(c2292391EhO14);
                                                                            orCreateUIPaintStyles.mMaskOrigin = c2292391EhO14;
                                                                            break;
                                                                        case 204:
                                                                            C2292391EhO c2292391EhO15 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                            lynxBaseUI.setMaskSize(c2292391EhO15);
                                                                            orCreateUIPaintStyles.mMaskSize = c2292391EhO15;
                                                                            break;
                                                                        default:
                                                                            switch (key) {
                                                                                case 83:
                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                        double dLIZJ = interfaceC2292051Egq.LIZJ();
                                                                                        ((LynxUI) lynxBaseUI).setLayoutAnimationCreateDuration(dLIZJ);
                                                                                        orCreateUIPaintStyles.mLayoutAnimationCreateDuration = dLIZJ;
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                case 84:
                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                        C2292391EhO c2292391EhO16 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                                        ((LynxUI) lynxBaseUI).setLayoutAnimationCreateTimingFunc(c2292391EhO16);
                                                                                        orCreateUIPaintStyles.mLayoutAnimationCreateTimingFunction = c2292391EhO16;
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                case 85:
                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                        double dLIZJ2 = interfaceC2292051Egq.LIZJ();
                                                                                        ((LynxUI) lynxBaseUI).setLayoutAnimationCreateDelay(dLIZJ2);
                                                                                        orCreateUIPaintStyles.mLayoutAnimationCreateDelay = dLIZJ2;
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                case 86:
                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                        int iLIZ9 = interfaceC2292051Egq.LIZ();
                                                                                        ((LynxUI) lynxBaseUI).setLayoutAnimationCreateProperty(iLIZ9);
                                                                                        orCreateUIPaintStyles.mLayoutAnimationCreateProperty = iLIZ9;
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                case 87:
                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                        double dLIZJ3 = interfaceC2292051Egq.LIZJ();
                                                                                        ((LynxUI) lynxBaseUI).setLayoutAnimationDeleteDuration(dLIZJ3);
                                                                                        orCreateUIPaintStyles.mLayoutAnimationDeleteDuration = dLIZJ3;
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                case 88:
                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                        C2292391EhO c2292391EhO17 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                                        ((LynxUI) lynxBaseUI).setLayoutAnimationDeleteTimingFunc(c2292391EhO17);
                                                                                        orCreateUIPaintStyles.mLayoutAnimationDeleteTimingFunction = c2292391EhO17;
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                case 89:
                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                        double dLIZJ4 = interfaceC2292051Egq.LIZJ();
                                                                                        ((LynxUI) lynxBaseUI).setLayoutAnimationDeleteDelay(dLIZJ4);
                                                                                        orCreateUIPaintStyles.mLayoutAnimationDeleteDelay = dLIZJ4;
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                case 90:
                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                        int iLIZ10 = interfaceC2292051Egq.LIZ();
                                                                                        ((LynxUI) lynxBaseUI).setLayoutAnimationDeleteProperty(iLIZ10);
                                                                                        orCreateUIPaintStyles.mLayoutAnimationDeleteProperty = iLIZ10;
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                case 91:
                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                        double dLIZJ5 = interfaceC2292051Egq.LIZJ();
                                                                                        ((LynxUI) lynxBaseUI).setLayoutAnimationUpdateDuration(dLIZJ5);
                                                                                        orCreateUIPaintStyles.mLayoutAnimationUpdateDuration = dLIZJ5;
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                case 92:
                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                        C2292391EhO c2292391EhO18 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                                        ((LynxUI) lynxBaseUI).setLayoutAnimationUpdateTimingFunc(c2292391EhO18);
                                                                                        orCreateUIPaintStyles.mLayoutAnimationUpdateTimingFunction = c2292391EhO18;
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                case 93:
                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                        double dLIZJ6 = interfaceC2292051Egq.LIZJ();
                                                                                        ((LynxUI) lynxBaseUI).setLayoutAnimationUpdateDelay(dLIZJ6);
                                                                                        orCreateUIPaintStyles.mLayoutAnimationUpdateDelay = dLIZJ6;
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                default:
                                                                                    switch (key) {
                                                                                        case 98:
                                                                                            C2292391EhO c2292391EhO19 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                                            lynxBaseUI.setBackgroundImage(c2292391EhO19);
                                                                                            orCreateUIPaintStyles.mBackgroundImage = c2292391EhO19;
                                                                                            break;
                                                                                        case 99:
                                                                                            C2292391EhO c2292391EhO20 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                                            lynxBaseUI.setBackgroundPosition(c2292391EhO20);
                                                                                            orCreateUIPaintStyles.mBackgroundPosition = c2292391EhO20;
                                                                                            break;
                                                                                        case 100:
                                                                                            C2292391EhO c2292391EhO21 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                                            lynxBaseUI.setBackgroundOrigin(c2292391EhO21);
                                                                                            orCreateUIPaintStyles.mBackgroundOrigin = c2292391EhO21;
                                                                                            break;
                                                                                        case 101:
                                                                                            C2292391EhO c2292391EhO22 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                                            lynxBaseUI.setBackgroundRepeat(c2292391EhO22);
                                                                                            orCreateUIPaintStyles.mBackgroundRepeat = c2292391EhO22;
                                                                                            break;
                                                                                        case 102:
                                                                                            C2292391EhO c2292391EhO23 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                                            lynxBaseUI.setBackgroundSize(c2292391EhO23);
                                                                                            orCreateUIPaintStyles.mBackgroundSize = c2292391EhO23;
                                                                                            break;
                                                                                        default:
                                                                                            switch (key) {
                                                                                                case 115:
                                                                                                    int iLIZ11 = interfaceC2292051Egq.LIZ();
                                                                                                    lynxBaseUI.setBorderStyle(1, iLIZ11);
                                                                                                    orCreateUIPaintStyles.mBorderLeftStyle = iLIZ11;
                                                                                                    break;
                                                                                                case 116:
                                                                                                    int iLIZ12 = interfaceC2292051Egq.LIZ();
                                                                                                    lynxBaseUI.setBorderStyle(2, iLIZ12);
                                                                                                    orCreateUIPaintStyles.mBorderRightStyle = iLIZ12;
                                                                                                    break;
                                                                                                case 117:
                                                                                                    int iLIZ13 = interfaceC2292051Egq.LIZ();
                                                                                                    lynxBaseUI.setBorderStyle(3, iLIZ13);
                                                                                                    orCreateUIPaintStyles.mBorderTopStyle = iLIZ13;
                                                                                                    break;
                                                                                                case 118:
                                                                                                    int iLIZ14 = interfaceC2292051Egq.LIZ();
                                                                                                    lynxBaseUI.setBorderStyle(4, iLIZ14);
                                                                                                    orCreateUIPaintStyles.mBorderBottomStyle = iLIZ14;
                                                                                                    break;
                                                                                                default:
                                                                                                    switch (key) {
                                                                                                        case 125:
                                                                                                            int iLIZ15 = interfaceC2292051Egq.LIZ();
                                                                                                            lynxBaseUI.setOutlineColor(interfaceC2292051Egq.LIZ());
                                                                                                            orCreateUIPaintStyles.mOutlineColor = iLIZ15;
                                                                                                            break;
                                                                                                        case 126:
                                                                                                            int iLIZ16 = interfaceC2292051Egq.LIZ();
                                                                                                            lynxBaseUI.setOutlineStyle(iLIZ16);
                                                                                                            orCreateUIPaintStyles.mOutlineStyle = iLIZ16;
                                                                                                            break;
                                                                                                        case NitaOptAB.OPEN_ALL /* 127 */:
                                                                                                            float fLIZJ = (float) interfaceC2292051Egq.LIZJ();
                                                                                                            lynxBaseUI.setOutlineWidth(fLIZJ);
                                                                                                            orCreateUIPaintStyles.mOutlineWidth = fLIZJ;
                                                                                                            break;
                                                                                                        default:
                                                                                                            switch (key) {
                                                                                                                case 186:
                                                                                                                    if (lynxBaseUI instanceof LynxUI) {
                                                                                                                        C2292391EhO c2292391EhO24 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                                                                                                                        ((LynxUI) lynxBaseUI).setFilter(c2292391EhO24);
                                                                                                                        orCreateUIPaintStyles.mFilter = c2292391EhO24;
                                                                                                                        break;
                                                                                                                    } else {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                case 187:
                                                                                                                    if (lynxBaseUI instanceof AbsLynxList) {
                                                                                                                        ((AbsLynxList) lynxBaseUI).setMainAxisGap((float) interfaceC2292051Egq.LIZJ());
                                                                                                                        break;
                                                                                                                    } else {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                case 188:
                                                                                                                    if (lynxBaseUI instanceof AbsLynxList) {
                                                                                                                        ((AbsLynxList) lynxBaseUI).setCrossAxisGap((float) interfaceC2292051Egq.LIZJ());
                                                                                                                        break;
                                                                                                                    } else {
                                                                                                                        break;
                                                                                                                    }
                                                                                                            }
                                                                                                    }
                                                                                            }
                                                                                    }
                                                                            }
                                                                    }
                                                            }
                                                    }
                                                } else if (lynxBaseUI instanceof LynxUI) {
                                                    ((LynxUI) lynxBaseUI).setExitTransitionName(new C2292391EhO(interfaceC2292051Egq.LIZLLL()));
                                                }
                                            } else if (lynxBaseUI instanceof LynxUI) {
                                                ((LynxUI) lynxBaseUI).setEnterTransitionName(new C2292391EhO(interfaceC2292051Egq.LIZLLL()));
                                            }
                                        } else {
                                            int iLIZ17 = interfaceC2292051Egq.LIZ();
                                            lynxBaseUI.setLynxDirection(iLIZ17);
                                            orCreateUIPaintStyles.mDirection = iLIZ17;
                                        }
                                    } else {
                                        lynxBaseUI.setCaretColor(interfaceC2292051Egq.getString());
                                    }
                                } else {
                                    int iLIZ18 = interfaceC2292051Egq.LIZ();
                                    lynxBaseUI.setOverflowY(Integer.valueOf(iLIZ18));
                                    orCreateUIPaintStyles.mOverflowY = Integer.valueOf(iLIZ18);
                                }
                            } else {
                                int iLIZ19 = interfaceC2292051Egq.LIZ();
                                lynxBaseUI.setOverflowX(Integer.valueOf(iLIZ19));
                                orCreateUIPaintStyles.mOverflowX = Integer.valueOf(iLIZ19);
                            }
                        } else {
                            C2292391EhO c2292391EhO25 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                            lynxBaseUI.setTransformOrigin(c2292391EhO25);
                            orCreateUIPaintStyles.mTransformOrigin = c2292391EhO25;
                        }
                    } else {
                        C2292391EhO c2292391EhO26 = new C2292391EhO(interfaceC2292051Egq.LIZLLL());
                        lynxBaseUI.setBoxShadow(c2292391EhO26);
                        orCreateUIPaintStyles.mBoxShadow = c2292391EhO26;
                    }
                }
                int iLIZ20 = interfaceC2292051Egq.LIZ();
                lynxBaseUI.setBackgroundColor(iLIZ20);
                orCreateUIPaintStyles.mBackgroundColor = iLIZ20;
            } else {
                lynxBaseUI.setCSSPosition(interfaceC2292051Egq.LIZ());
            }
        }
    }
}
