package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.AbstractC1868520ycB;
import X.C1868310ybq;
import X.C1868320ybr;
import X.C1868540ycD;
import X.C1868950ycs;
import X.C1870710yfi;
import X.InterfaceC1868340ybt;
import X.InterfaceC1868350ybu;
import X.InterfaceC1868460yc5;
import X.InterfaceC1868470yc6;
import X.InterfaceC1868480yc7;
import X.InterfaceC1868490yc8;
import X.InterfaceC1868500yc9;
import X.InterfaceC1868510ycA;
import X.InterfaceC1868530ycC;
import X.InterfaceC1870790yfq;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.TempoExperiment;
import com.bytedance.ies.ugc.aweme.evil.node.EvilProtoNode;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.yoga.ext.TempoUnit;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaDisplay;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaWrap;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS16S0600000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class BuildViewTreeTaskKt {
    public static final void LJFF(LogMonitor logMonitor, String str, Object obj, Exception exc) {
        String strRelease;
        int i;
        String message;
        if (logMonitor != null) {
            String str2 = "";
            if (exc == null) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(": ");
                sb.append(exc.getMessage());
                strRelease = StringBuilderCache.release(sb);
            }
            if (Intrinsics.areEqual(str, "style")) {
                i = -505;
            } else {
                i = -506;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("名称为[");
            sb2.append(obj);
            sb2.append("]的");
            sb2.append(str);
            sb2.append("对应的IValueSetCallBack处理失败");
            sb2.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb2);
            Pair<String, String>[] pairArr = new Pair[2];
            pairArr[0] = new Pair<>("name", obj.toString());
            if (exc != null && (message = exc.getMessage()) != null) {
                str2 = message;
            }
            pairArr[1] = new Pair<>(MiPushCommandMessage.KEY_REASON, str2);
            logMonitor.logLoadWarn(i, strRelease2, pairArr);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00e4. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.Map] */
    public static final void LIZ(Card card, EvilStretchNode evilStretchNode, NodeHolder currentNodeHolder, NodeHolder nodeHolder) {
        YogaNode yogaNode;
        ?? styleMap;
        YogaDisplay yogaDisplay;
        YogaPositionType yogaPositionType;
        YogaFlexDirection yogaFlexDirection;
        YogaAlign yogaAlign;
        YogaJustify yogaJustify;
        TempoUnit styleWithUnit;
        YogaAlign yogaAlign2;
        YogaWrap yogaWrap;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(currentNodeHolder, "currentNodeHolder");
        if (evilStretchNode != null) {
            C1868540ycD c1868540ycD = card.LJIIJ;
            AbstractC1868520ycB abstractC1868520ycBLJ = c1868540ycD.LJFF.LJ(evilStretchNode.getTagName());
            if (abstractC1868520ycBLJ != null) {
                currentNodeHolder.LIZJ(c1868540ycD);
                currentNodeHolder.LJIILJJIL(c1868540ycD, evilStretchNode, card);
                if (nodeHolder == null) {
                    View viewLJIL = currentNodeHolder.LJIL();
                    if (viewLJIL != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIL, new FrameLayout.LayoutParams(-2, -2));
                    }
                } else {
                    nodeHolder.LJIIL(currentNodeHolder, evilStretchNode);
                }
                if (!abstractC1868520ycBLJ.LJ()) {
                    EvilProtoNode protoNode = evilStretchNode.getProtoNode();
                    if (!currentNodeHolder.LJIIIIZZ() && (yogaNode = currentNodeHolder.LIZJ) != null) {
                        Map<String, Object> styleMap2 = evilStretchNode.getStyleMap();
                        Intrinsics.checkNotNullParameter(styleMap2, "styleMap");
                        styleMap = new LinkedHashMap();
                        for (Map.Entry<String, Object> entry : styleMap2.entrySet()) {
                            String attribute = entry.getKey();
                            Object value = entry.getValue();
                            Intrinsics.checkNotNullParameter(attribute, "attribute");
                            switch (attribute.hashCode()) {
                                case -1802976921:
                                    if (!attribute.equals("flex-grow")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        yogaNode.setFlexGrow(C1870710yfi.LIZLLL(value).LIZ);
                                        break;
                                    }
                                case -1802500706:
                                    if (!attribute.equals("flex-wrap")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(value, "wrap")) {
                                            yogaWrap = YogaWrap.WRAP;
                                        } else if (Intrinsics.areEqual(value, "wrap-reverse")) {
                                            yogaWrap = YogaWrap.WRAP_REVERSE;
                                        } else if (Intrinsics.areEqual(value, "nowrap")) {
                                            yogaWrap = YogaWrap.NO_WRAP;
                                        } else {
                                            yogaWrap = YogaWrap.NO_WRAP;
                                        }
                                        yogaNode.setWrap(yogaWrap);
                                        break;
                                    }
                                case -1662432227:
                                    if (!attribute.equals("max-width")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        TempoUnit styleWithUnit2 = evilStretchNode.getStyleWithUnit(attribute);
                                        if (styleWithUnit2.LIZIZ == TempoUnit.Unit.PERCENTAGE) {
                                            yogaNode.setMaxWidthPercent(styleWithUnit2.LIZ);
                                            break;
                                        } else {
                                            yogaNode.setMaxWidth(C1868950ycs.LIZJ(Float.valueOf(styleWithUnit2.LIZ)));
                                            break;
                                        }
                                    }
                                case -1502084711:
                                    if (!attribute.equals("padding-top")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZIZ(yogaNode, YogaEdge.TOP, evilStretchNode.getStyleWithUnit(attribute));
                                        break;
                                    }
                                case -1454606755:
                                    if (!attribute.equals("flex-shrink")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        yogaNode.setFlexShrink(C1870710yfi.LIZLLL(value).LIZ);
                                        break;
                                    }
                                case -1383228885:
                                    if (!attribute.equals("bottom")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZJ(yogaNode, YogaEdge.BOTTOM, evilStretchNode.getStyleWithUnit(attribute));
                                        break;
                                    }
                                case -1221029593:
                                    if (!attribute.equals("height")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else if (Intrinsics.areEqual(value, "auto")) {
                                        yogaNode.setHeightAuto();
                                        break;
                                    } else {
                                        TempoUnit styleWithUnit3 = evilStretchNode.getStyleWithUnit(attribute);
                                        if (styleWithUnit3.LIZIZ == TempoUnit.Unit.PERCENTAGE) {
                                            yogaNode.setHeightPercent(styleWithUnit3.LIZ);
                                            break;
                                        } else {
                                            yogaNode.setHeight(C1868950ycs.LIZJ(Float.valueOf(styleWithUnit3.LIZ)));
                                            break;
                                        }
                                    }
                                case -1089145580:
                                    if (!attribute.equals("align-self")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(value, "baseline")) {
                                            yogaAlign2 = YogaAlign.BASELINE;
                                        } else if (Intrinsics.areEqual(value, "flex-start")) {
                                            yogaAlign2 = YogaAlign.FLEX_START;
                                        } else if (Intrinsics.areEqual(value, "flex-end")) {
                                            yogaAlign2 = YogaAlign.FLEX_END;
                                        } else if (Intrinsics.areEqual(value, "center")) {
                                            yogaAlign2 = YogaAlign.CENTER;
                                        } else if (Intrinsics.areEqual(value, "auto")) {
                                            yogaAlign2 = YogaAlign.AUTO;
                                        } else {
                                            yogaAlign2 = YogaAlign.STRETCH;
                                        }
                                        yogaNode.setAlignSelf(yogaAlign2);
                                        break;
                                    }
                                case -1081309778:
                                    if (!attribute.equals("margin")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZ(yogaNode, YogaEdge.ALL, evilStretchNode, attribute);
                                        break;
                                    }
                                case -889953653:
                                    if (!attribute.equals("min-width")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        TempoUnit styleWithUnit4 = evilStretchNode.getStyleWithUnit(attribute);
                                        if (styleWithUnit4.LIZIZ == TempoUnit.Unit.PERCENTAGE) {
                                            yogaNode.setMinWidthPercent(styleWithUnit4.LIZ);
                                            break;
                                        } else {
                                            yogaNode.setMinWidth(C1868950ycs.LIZJ(Float.valueOf(styleWithUnit4.LIZ)));
                                            break;
                                        }
                                    }
                                case -887955139:
                                    if (!attribute.equals("margin-right")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZ(yogaNode, YogaEdge.RIGHT, evilStretchNode, attribute);
                                        break;
                                    }
                                case -806339567:
                                    if (!attribute.equals("padding")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZIZ(yogaNode, YogaEdge.ALL, evilStretchNode.getStyleWithUnit(attribute));
                                        break;
                                    }
                                case -428786256:
                                    if (!attribute.equals("max-height")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        TempoUnit styleWithUnit5 = evilStretchNode.getStyleWithUnit(attribute);
                                        if (styleWithUnit5.LIZIZ == TempoUnit.Unit.PERCENTAGE) {
                                            yogaNode.setMaxHeightPercent(styleWithUnit5.LIZ);
                                            break;
                                        } else {
                                            yogaNode.setMaxHeight(C1868950ycs.LIZJ(Float.valueOf(styleWithUnit5.LIZ)));
                                            break;
                                        }
                                    }
                                case -396426912:
                                    if (!attribute.equals("padding-right")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZIZ(yogaNode, YogaEdge.RIGHT, evilStretchNode.getStyleWithUnit(attribute));
                                        break;
                                    }
                                case -62830230:
                                    if (!attribute.equals("flex-basis") || (styleWithUnit = evilStretchNode.getStyleWithUnit(attribute)) == null) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else if (styleWithUnit.LIZIZ == TempoUnit.Unit.PERCENTAGE) {
                                        yogaNode.setFlexBasisPercent(styleWithUnit.LIZ);
                                        break;
                                    } else {
                                        yogaNode.setFlexBasis(C1868950ycs.LIZJ(Float.valueOf(styleWithUnit.LIZ)));
                                        break;
                                    }
                                    break;
                                case 115029:
                                    if (!attribute.equals("top")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZJ(yogaNode, YogaEdge.TOP, evilStretchNode.getStyleWithUnit(attribute));
                                        break;
                                    }
                                case 3317767:
                                    if (!attribute.equals("left")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZJ(yogaNode, YogaEdge.LEFT, evilStretchNode.getStyleWithUnit(attribute));
                                        break;
                                    }
                                case 108511772:
                                    if (!attribute.equals("right")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZJ(yogaNode, YogaEdge.RIGHT, evilStretchNode.getStyleWithUnit(attribute));
                                        break;
                                    }
                                case 113126854:
                                    if (!attribute.equals("width")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else if (Intrinsics.areEqual(value, "auto")) {
                                        yogaNode.setWidthAuto();
                                        break;
                                    } else {
                                        TempoUnit styleWithUnit6 = evilStretchNode.getStyleWithUnit(attribute);
                                        if (styleWithUnit6.LIZIZ == TempoUnit.Unit.PERCENTAGE) {
                                            yogaNode.setWidthPercent(styleWithUnit6.LIZ);
                                            break;
                                        } else {
                                            yogaNode.setWidth(C1868950ycs.LIZJ(Float.valueOf(styleWithUnit6.LIZ)));
                                            break;
                                        }
                                    }
                                case 122090044:
                                    if (!attribute.equals("justify-content")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(value, "flex-start")) {
                                            yogaJustify = YogaJustify.FLEX_START;
                                        } else if (Intrinsics.areEqual(value, "flex-end")) {
                                            yogaJustify = YogaJustify.FLEX_END;
                                        } else if (Intrinsics.areEqual(value, "center")) {
                                            yogaJustify = YogaJustify.CENTER;
                                        } else if (Intrinsics.areEqual(value, "space-between")) {
                                            yogaJustify = YogaJustify.SPACE_BETWEEN;
                                        } else if (Intrinsics.areEqual(value, "space-around")) {
                                            yogaJustify = YogaJustify.SPACE_AROUND;
                                        } else if (Intrinsics.areEqual(value, "space-evenly")) {
                                            yogaJustify = YogaJustify.SPACE_EVENLY;
                                        } else {
                                            yogaJustify = YogaJustify.FLEX_START;
                                        }
                                        yogaNode.setJustifyContent(yogaJustify);
                                        break;
                                    }
                                case 143541095:
                                    if (!attribute.equals("padding-bottom")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZIZ(yogaNode, YogaEdge.BOTTOM, evilStretchNode.getStyleWithUnit(attribute));
                                        break;
                                    }
                                case 587430648:
                                    if (!attribute.equals("align-items")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(value, "baseline")) {
                                            yogaAlign = YogaAlign.BASELINE;
                                        } else if (Intrinsics.areEqual(value, "flex-start")) {
                                            yogaAlign = YogaAlign.FLEX_START;
                                        } else if (Intrinsics.areEqual(value, "flex-end")) {
                                            yogaAlign = YogaAlign.FLEX_END;
                                        } else if (Intrinsics.areEqual(value, "center")) {
                                            yogaAlign = YogaAlign.CENTER;
                                        } else {
                                            yogaAlign = YogaAlign.STRETCH;
                                        }
                                        yogaNode.setAlignItems(yogaAlign);
                                        break;
                                    }
                                case 679766083:
                                    if (!attribute.equals("padding-left")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZIZ(yogaNode, YogaEdge.LEFT, evilStretchNode.getStyleWithUnit(attribute));
                                        break;
                                    }
                                case 695731883:
                                    if (!attribute.equals("flex-direction")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(value, "row")) {
                                            yogaFlexDirection = YogaFlexDirection.ROW;
                                        } else if (Intrinsics.areEqual(value, "row-reverse")) {
                                            yogaFlexDirection = YogaFlexDirection.ROW_REVERSE;
                                        } else if (Intrinsics.areEqual(value, "column")) {
                                            yogaFlexDirection = YogaFlexDirection.COLUMN;
                                        } else if (Intrinsics.areEqual(value, "column-reverse")) {
                                            yogaFlexDirection = YogaFlexDirection.COLUMN_REVERSE;
                                        } else {
                                            yogaFlexDirection = YogaFlexDirection.ROW;
                                        }
                                        yogaNode.setFlexDirection(yogaFlexDirection);
                                        break;
                                    }
                                case 747804969:
                                    if (!attribute.equals("position")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        if (!Intrinsics.areEqual(value, "relative") && Intrinsics.areEqual(value, "absolute")) {
                                            yogaPositionType = YogaPositionType.ABSOLUTE;
                                        } else {
                                            yogaPositionType = YogaPositionType.RELATIVE;
                                        }
                                        yogaNode.setPositionType(yogaPositionType);
                                        break;
                                    }
                                case 941004998:
                                    if (!attribute.equals("margin-left")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZ(yogaNode, YogaEdge.LEFT, evilStretchNode, attribute);
                                        break;
                                    }
                                case 1671764162:
                                    if (!attribute.equals("display")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        if (Intrinsics.areEqual(value, "none")) {
                                            yogaDisplay = YogaDisplay.NONE;
                                        } else if (Intrinsics.areEqual(value, "flex")) {
                                            yogaDisplay = YogaDisplay.FLEX;
                                        } else {
                                            yogaDisplay = YogaDisplay.FLEX;
                                        }
                                        yogaNode.setDisplay(yogaDisplay);
                                        break;
                                    }
                                case 1970025654:
                                    if (!attribute.equals("margin-top")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZ(yogaNode, YogaEdge.TOP, evilStretchNode, attribute);
                                        break;
                                    }
                                case 2043213058:
                                    if (!attribute.equals("min-height")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        TempoUnit styleWithUnit7 = evilStretchNode.getStyleWithUnit(attribute);
                                        if (styleWithUnit7.LIZIZ == TempoUnit.Unit.PERCENTAGE) {
                                            yogaNode.setMinHeightPercent(styleWithUnit7.LIZ);
                                            break;
                                        } else {
                                            yogaNode.setMinHeight(C1868950ycs.LIZJ(Float.valueOf(styleWithUnit7.LIZ)));
                                            break;
                                        }
                                    }
                                case 2086035242:
                                    if (!attribute.equals("margin-bottom")) {
                                        styleMap.put(attribute, value);
                                        break;
                                    } else {
                                        C1870710yfi.LIZ(yogaNode, YogaEdge.BOTTOM, evilStretchNode, attribute);
                                        break;
                                    }
                                default:
                                    styleMap.put(attribute, value);
                                    break;
                            }
                        }
                    } else {
                        styleMap = evilStretchNode.getStyleMap();
                    }
                    LJ("style", protoNode, styleMap, abstractC1868520ycBLJ.LIZ, currentNodeHolder);
                    LJ("attribute", protoNode, evilStretchNode.getAttributeMap(), abstractC1868520ycBLJ.LIZIZ, currentNodeHolder);
                    if (!c1868540ycD.LJIILL) {
                        for (Map.Entry<String, Object> entry2 : evilStretchNode.getEventMap().entrySet()) {
                            InterfaceC1868530ycC interfaceC1868530ycC = abstractC1868520ycBLJ.LIZJ.get(entry2.getKey());
                            if (interfaceC1868530ycC != null) {
                                interfaceC1868530ycC.LIZ(currentNodeHolder, new ALambdaS16S0600000_37(entry2, abstractC1868520ycBLJ, currentNodeHolder, card, evilStretchNode, c1868540ycD, 0));
                            }
                        }
                    }
                }
                if (nodeHolder != null) {
                    nodeHolder.LJIIIZ(currentNodeHolder);
                    nodeHolder.LIZIZ(currentNodeHolder);
                    nodeHolder.LIZ(currentNodeHolder);
                }
                currentNodeHolder.LJ();
            }
        }
    }

    public static final void LJ(String str, EvilProtoNode evilProtoNode, Map<String, ? extends Object> map, C1868310ybq c1868310ybq, NodeHolder nodeHolder) {
        int i;
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            c1868310ybq.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            C1868320ybr c1868320ybr = c1868310ybq.LIZIZ.get(key);
            if (c1868320ybr == null) {
                LogMonitor logMonitor = nodeHolder.LJFF().LJIIL;
                if (Intrinsics.areEqual(str, "style")) {
                    i = -501;
                } else {
                    i = -502;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("展开树中存在不支持的");
                sb.append(str);
                sb.append('[');
                sb.append(entry.getKey());
                sb.append(']');
                logMonitor.logLoadWarn(i, StringBuilderCache.release(sb), new Pair<>("name", entry.getKey()));
            } else {
                Object obj = c1868320ybr.LIZ;
                if (!CollectionsKt___CollectionsKt.contains(hashSet, obj)) {
                    if (TempoExperiment.LIZ()) {
                        if (nodeHolder.LJ.get(c1868320ybr.LIZJ) != NodeHolder.MethodType.STATIC) {
                            LIZJ(evilProtoNode, nodeHolder, str, obj, c1868320ybr, hashSet, map);
                            nodeHolder.LJFF().LJIIIZ.LJII++;
                        } else {
                            nodeHolder.LJFF().LJIIIZ.LJI++;
                        }
                    } else {
                        LIZJ(evilProtoNode, nodeHolder, str, obj, c1868320ybr, hashSet, map);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0170 A[PHI: r24
      0x0170: PHI (r24v4 'context' android.content.Context) = (r24v3 'context' android.content.Context), (r24v6 'context' android.content.Context) binds: [B:46:0x0144, B:50:0x0160] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder> LIZIZ(android.content.Context r24, com.bytedance.ies.ugc.aweme.evil.Card r25, com.bytedance.ies.ugc.aweme.evil.Card r26, java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder> r27, java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder> r28) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.pipeline.task.BuildViewTreeTaskKt.LIZIZ(android.content.Context, com.bytedance.ies.ugc.aweme.evil.Card, com.bytedance.ies.ugc.aweme.evil.Card, java.util.concurrent.ConcurrentHashMap, java.util.concurrent.ConcurrentHashMap):java.util.concurrent.ConcurrentHashMap");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028 A[PHI: r0
      0x0028: PHI (r0v10 com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder) = 
      (r0v7 com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder)
      (r0v9 com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder)
      (r0v14 com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder)
     binds: [B:24:0x0063, B:21:0x0057, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder LIZLLL(X.C1868540ycD r4, java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder> r5, java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder> r6, com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode r7, X.AbstractC1868520ycB r8, android.content.Context r9, kotlin.jvm.functions.Function1<? super com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateFrom, kotlin.Unit> r10) {
        /*
            java.lang.String r2 = r7.getId()
            java.lang.Object r3 = r5.get(r2)
            if (r3 != 0) goto L2f
            r3 = 0
            if (r6 == 0) goto L34
            com.bytedance.ies.ugc.aweme.evil.node.EvilProtoNode r0 = r7.getProtoNode()
            if (r0 == 0) goto L32
            java.lang.String r1 = r0.getId()
        L17:
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r6)
            java.lang.Object r0 = r0.remove(r1)
            com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder r0 = (com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder) r0
            if (r0 == 0) goto L34
            com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateFrom r1 = com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateFrom.STATIC_ATTRS
            r10.invoke(r1)
        L28:
            java.lang.Object r3 = r5.putIfAbsent(r2, r0)
            if (r3 != 0) goto L2f
            r3 = r0
        L2f:
            com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder r3 = (com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder) r3
            return r3
        L32:
            r1 = r3
            goto L17
        L34:
            com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine r1 = r4.LJFF
            r1.getClass()
            java.lang.String r0 = "widget"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.ies.ugc.aweme.evil.cache.CacheController r0 = r1.LIZ
            r0.getClass()
            java.lang.String r1 = r8.LJFF
            java.util.Map<java.lang.String, java.util.concurrent.ConcurrentLinkedQueue<com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder>> r0 = r0.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            java.util.concurrent.ConcurrentLinkedQueue r0 = (java.util.concurrent.ConcurrentLinkedQueue) r0
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r0.poll()
            com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder r0 = (com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder) r0
            if (r0 == 0) goto L5a
            goto L28
        L5a:
            com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateFrom r0 = com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateFrom.CREATE
            r10.invoke(r0)
            com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder r0 = r8.LIZ(r9)
            if (r0 == 0) goto L2f
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.pipeline.task.BuildViewTreeTaskKt.LIZLLL(X.0ycD, java.util.concurrent.ConcurrentHashMap, java.util.concurrent.ConcurrentHashMap, com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode, X.0ycB, android.content.Context, kotlin.jvm.functions.Function1):com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder");
    }

    public static final void LIZJ(EvilProtoNode evilProtoNode, NodeHolder viewHolder, String type, Object key, C1868320ybr node, HashSet<String> set, Map<String, ? extends Object> map) {
        int i;
        Map<String, Object> attributeMap;
        NodeHolder.MethodType methodType;
        Map<String, Object> attributeMap2;
        NodeHolder.MethodType methodType2;
        Map<String, Object> attributeMap3;
        NodeHolder.MethodType methodType3;
        Object obj;
        NodeHolder.MethodType methodType4;
        Object obj2;
        NodeHolder.MethodType methodType5;
        Object obj3;
        NodeHolder.MethodType methodType6;
        Object obj4;
        NodeHolder.MethodType methodType7;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(set, "set");
        Intrinsics.checkNotNullParameter(map, "map");
        Object obj5 = map.get(key);
        InterfaceC1870790yfq<? extends Object> interfaceC1870790yfq = node.LIZJ;
        if (interfaceC1870790yfq instanceof InterfaceC1868350ybu) {
            C1868540ycD c1868540ycDLJFF = viewHolder.LJFF();
            if (obj5 != null && !(obj5 instanceof Integer)) {
                LJFF(c1868540ycDLJFF.LJIIL, type, key, null);
                return;
            }
            try {
                interfaceC1870790yfq.LIZ(obj5, viewHolder);
                if (!TempoExperiment.LIZ() || viewHolder.LJ.get(interfaceC1870790yfq) != null || evilProtoNode == null) {
                    return;
                }
                if (Intrinsics.areEqual(type, "style")) {
                    obj4 = evilProtoNode.getStyleMap().get(key);
                } else {
                    obj4 = evilProtoNode.getAttributeMap().get(key);
                }
                HashMap<InterfaceC1870790yfq<?>, NodeHolder.MethodType> map2 = viewHolder.LJ;
                if (StaticPropertiesTaskKt.LIZIZ(interfaceC1870790yfq, obj4, null, null)) {
                    methodType7 = NodeHolder.MethodType.DYNAMIC;
                } else {
                    methodType7 = NodeHolder.MethodType.STATIC;
                }
                map2.put(interfaceC1870790yfq, methodType7);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.pip1.ta.BuildViewTreeTaskKt", "callAttrMethod", "java/lang/Exception", ProfileManager.VERSION);
                LJFF(c1868540ycDLJFF.LJIIL, type, key, e);
                return;
            }
        }
        if (interfaceC1870790yfq instanceof InterfaceC1868470yc6) {
            C1868540ycD c1868540ycDLJFF2 = viewHolder.LJFF();
            if (obj5 != null && !(obj5 instanceof Double)) {
                LJFF(c1868540ycDLJFF2.LJIIL, type, key, null);
                return;
            }
            try {
                interfaceC1870790yfq.LIZ(obj5, viewHolder);
                if (!TempoExperiment.LIZ() || viewHolder.LJ.get(interfaceC1870790yfq) != null || evilProtoNode == null) {
                    return;
                }
                if (Intrinsics.areEqual(type, "style")) {
                    obj3 = evilProtoNode.getStyleMap().get(key);
                } else {
                    obj3 = evilProtoNode.getAttributeMap().get(key);
                }
                HashMap<InterfaceC1870790yfq<?>, NodeHolder.MethodType> map3 = viewHolder.LJ;
                if (StaticPropertiesTaskKt.LIZIZ(interfaceC1870790yfq, obj3, null, null)) {
                    methodType6 = NodeHolder.MethodType.DYNAMIC;
                } else {
                    methodType6 = NodeHolder.MethodType.STATIC;
                }
                map3.put(interfaceC1870790yfq, methodType6);
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.evi.pip1.ta.BuildViewTreeTaskKt", "callAttrMethod", "java/lang/Exception", ProfileManager.VERSION);
                LJFF(c1868540ycDLJFF2.LJIIL, type, key, e2);
                return;
            }
        }
        if (interfaceC1870790yfq instanceof InterfaceC1868480yc7) {
            C1868540ycD c1868540ycDLJFF3 = viewHolder.LJFF();
            if (obj5 != null && !(obj5 instanceof String)) {
                LJFF(c1868540ycDLJFF3.LJIIL, type, key, null);
                return;
            }
            try {
                interfaceC1870790yfq.LIZ(obj5, viewHolder);
                if (!TempoExperiment.LIZ() || viewHolder.LJ.get(interfaceC1870790yfq) != null || evilProtoNode == null) {
                    return;
                }
                if (Intrinsics.areEqual(type, "style")) {
                    obj2 = evilProtoNode.getStyleMap().get(key);
                } else {
                    obj2 = evilProtoNode.getAttributeMap().get(key);
                }
                HashMap<InterfaceC1870790yfq<?>, NodeHolder.MethodType> map4 = viewHolder.LJ;
                if (StaticPropertiesTaskKt.LIZIZ(interfaceC1870790yfq, obj2, null, null)) {
                    methodType5 = NodeHolder.MethodType.DYNAMIC;
                } else {
                    methodType5 = NodeHolder.MethodType.STATIC;
                }
                map4.put(interfaceC1870790yfq, methodType5);
                return;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.evi.pip1.ta.BuildViewTreeTaskKt", "callAttrMethod", "java/lang/Exception", ProfileManager.VERSION);
                LJFF(c1868540ycDLJFF3.LJIIL, type, key, e3);
                return;
            }
        }
        if (interfaceC1870790yfq instanceof InterfaceC1868460yc5) {
            C1868540ycD c1868540ycDLJFF4 = viewHolder.LJFF();
            if (obj5 != null && !(obj5 instanceof Boolean)) {
                LJFF(c1868540ycDLJFF4.LJIIL, type, key, null);
                return;
            }
            try {
                interfaceC1870790yfq.LIZ(obj5, viewHolder);
                if (!TempoExperiment.LIZ() || viewHolder.LJ.get(interfaceC1870790yfq) != null || evilProtoNode == null) {
                    return;
                }
                if (Intrinsics.areEqual(type, "style")) {
                    obj = evilProtoNode.getStyleMap().get(key);
                } else {
                    obj = evilProtoNode.getAttributeMap().get(key);
                }
                HashMap<InterfaceC1870790yfq<?>, NodeHolder.MethodType> map5 = viewHolder.LJ;
                if (StaticPropertiesTaskKt.LIZIZ(interfaceC1870790yfq, obj, null, null)) {
                    methodType4 = NodeHolder.MethodType.DYNAMIC;
                } else {
                    methodType4 = NodeHolder.MethodType.STATIC;
                }
                map5.put(interfaceC1870790yfq, methodType4);
                return;
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.evi.pip1.ta.BuildViewTreeTaskKt", "callAttrMethod", "java/lang/Exception", ProfileManager.VERSION);
                LJFF(c1868540ycDLJFF4.LJIIL, type, key, e4);
                return;
            }
        }
        if (interfaceC1870790yfq instanceof InterfaceC1868490yc8) {
            C1868540ycD c1868540ycDLJFF5 = viewHolder.LJFF();
            Object obj6 = node.LIZIZ;
            if (!(obj6 instanceof String[])) {
                obj6 = null;
            }
            String[] strArr = (String[]) obj6;
            if (strArr != null) {
                ArrayList arrayList = new ArrayList(strArr.length);
                for (String str : strArr) {
                    set.add(str);
                    Object obj7 = map.get(str);
                    if (!(obj7 instanceof Double)) {
                        obj7 = null;
                    }
                    arrayList.add(new kotlin.Pair(obj7, Boolean.valueOf(!map.containsKey(str))));
                }
                try {
                    ((InterfaceC1868340ybt) interfaceC1870790yfq).LIZ(arrayList, viewHolder);
                    if (!TempoExperiment.LIZ() || viewHolder.LJ.get((InterfaceC1868340ybt) interfaceC1870790yfq) != null || evilProtoNode == null) {
                        return;
                    }
                    if (Intrinsics.areEqual(type, "style")) {
                        attributeMap3 = evilProtoNode.getStyleMap();
                    } else {
                        attributeMap3 = evilProtoNode.getAttributeMap();
                    }
                    HashMap<InterfaceC1870790yfq<?>, NodeHolder.MethodType> map6 = viewHolder.LJ;
                    InterfaceC1868340ybt interfaceC1868340ybt = (InterfaceC1868340ybt) interfaceC1870790yfq;
                    if (StaticPropertiesTaskKt.LIZIZ((InterfaceC1868340ybt) interfaceC1870790yfq, null, attributeMap3, node)) {
                        methodType3 = NodeHolder.MethodType.DYNAMIC;
                    } else {
                        methodType3 = NodeHolder.MethodType.STATIC;
                    }
                    map6.put(interfaceC1868340ybt, methodType3);
                    return;
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.ie.u.aw.evi.pip1.ta.BuildViewTreeTaskKt", "callAttrMethod", "java/lang/Exception", ProfileManager.VERSION);
                    LJFF(c1868540ycDLJFF5.LJIIL, type, ArraysKt___ArraysKt.joinToString$default(strArr, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), e5);
                    return;
                }
            }
            LJFF(c1868540ycDLJFF5.LJIIL, type, key, null);
            return;
        }
        if (interfaceC1870790yfq instanceof InterfaceC1868500yc9) {
            C1868540ycD c1868540ycDLJFF6 = viewHolder.LJFF();
            Object obj8 = node.LIZIZ;
            if (!(obj8 instanceof String[])) {
                obj8 = null;
            }
            String[] strArr2 = (String[]) obj8;
            if (strArr2 != null) {
                ArrayList arrayList2 = new ArrayList(strArr2.length);
                for (String str2 : strArr2) {
                    set.add(str2);
                    Object obj9 = map.get(str2);
                    if (!(obj9 instanceof String)) {
                        obj9 = null;
                    }
                    arrayList2.add(new kotlin.Pair(obj9, Boolean.valueOf(!map.containsKey(str2))));
                }
                try {
                    ((InterfaceC1868340ybt) interfaceC1870790yfq).LIZ(arrayList2, viewHolder);
                    if (!TempoExperiment.LIZ() || viewHolder.LJ.get((InterfaceC1868340ybt) interfaceC1870790yfq) != null || evilProtoNode == null) {
                        return;
                    }
                    if (Intrinsics.areEqual(type, "style")) {
                        attributeMap2 = evilProtoNode.getStyleMap();
                    } else {
                        attributeMap2 = evilProtoNode.getAttributeMap();
                    }
                    HashMap<InterfaceC1870790yfq<?>, NodeHolder.MethodType> map7 = viewHolder.LJ;
                    InterfaceC1868340ybt interfaceC1868340ybt2 = (InterfaceC1868340ybt) interfaceC1870790yfq;
                    if (StaticPropertiesTaskKt.LIZIZ((InterfaceC1868340ybt) interfaceC1870790yfq, null, attributeMap2, node)) {
                        methodType2 = NodeHolder.MethodType.DYNAMIC;
                    } else {
                        methodType2 = NodeHolder.MethodType.STATIC;
                    }
                    map7.put(interfaceC1868340ybt2, methodType2);
                    return;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.ie.u.aw.evi.pip1.ta.BuildViewTreeTaskKt", "callAttrMethod", "java/lang/Exception", ProfileManager.VERSION);
                    LJFF(c1868540ycDLJFF6.LJIIL, type, ArraysKt___ArraysKt.joinToString$default(strArr2, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), e6);
                    return;
                }
            }
            LJFF(c1868540ycDLJFF6.LJIIL, type, key, null);
            return;
        }
        if (interfaceC1870790yfq instanceof InterfaceC1868510ycA) {
            C1868540ycD c1868540ycDLJFF7 = viewHolder.LJFF();
            Object obj10 = node.LIZIZ;
            if (!(obj10 instanceof String[])) {
                obj10 = null;
            }
            String[] strArr3 = (String[]) obj10;
            if (strArr3 != null) {
                ArrayList arrayList3 = new ArrayList(strArr3.length);
                for (String str3 : strArr3) {
                    set.add(str3);
                    Object obj11 = map.get(str3);
                    if (!(obj11 instanceof Object)) {
                        obj11 = null;
                    }
                    arrayList3.add(new kotlin.Pair(obj11, Boolean.valueOf(!map.containsKey(str3))));
                }
                try {
                    ((InterfaceC1868340ybt) interfaceC1870790yfq).LIZ(arrayList3, viewHolder);
                    if (!TempoExperiment.LIZ() || viewHolder.LJ.get((InterfaceC1868340ybt) interfaceC1870790yfq) != null || evilProtoNode == null) {
                        return;
                    }
                    if (Intrinsics.areEqual(type, "style")) {
                        attributeMap = evilProtoNode.getStyleMap();
                    } else {
                        attributeMap = evilProtoNode.getAttributeMap();
                    }
                    HashMap<InterfaceC1870790yfq<?>, NodeHolder.MethodType> map8 = viewHolder.LJ;
                    InterfaceC1868340ybt interfaceC1868340ybt3 = (InterfaceC1868340ybt) interfaceC1870790yfq;
                    if (StaticPropertiesTaskKt.LIZIZ((InterfaceC1868340ybt) interfaceC1870790yfq, null, attributeMap, node)) {
                        methodType = NodeHolder.MethodType.DYNAMIC;
                    } else {
                        methodType = NodeHolder.MethodType.STATIC;
                    }
                    map8.put(interfaceC1868340ybt3, methodType);
                    return;
                } catch (Exception e7) {
                    CatcherTrace.reportThrowable(e7, "c.b.ie.u.aw.evi.pip1.ta.BuildViewTreeTaskKt", "callAttrMethod", "java/lang/Exception", ProfileManager.VERSION);
                    LJFF(c1868540ycDLJFF7.LJIIL, type, ArraysKt___ArraysKt.joinToString$default(strArr3, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), e7);
                    return;
                }
            }
            LJFF(c1868540ycDLJFF7.LJIIL, type, key, null);
            return;
        }
        LogMonitor logMonitor = viewHolder.LJFF().LJIIL;
        if (Intrinsics.areEqual(type, "style")) {
            i = -503;
        } else {
            i = -504;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("名称为[");
        sb.append(key);
        sb.append("]的");
        sb.append(type);
        sb.append("未找到对应的IValueSetCallBack");
        logMonitor.logLoadWarn(i, StringBuilderCache.release(sb), new Pair<>("name", key.toString()));
    }
}
