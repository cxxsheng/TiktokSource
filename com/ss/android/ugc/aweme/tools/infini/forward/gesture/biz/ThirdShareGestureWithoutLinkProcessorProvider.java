package com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz;

import X.AbstractC762950Tpa;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.Style;
import com.ss.android.ugc.aweme.services.share_story.layout.TextView;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class ThirdShareGestureWithoutLinkProcessorProvider implements IBaseGestureProcessorProvider {
    public static ThirdShareGestureWithoutLinkProcessorProvider LIZJ() {
        return new ThirdShareGestureWithoutLinkProcessorProvider();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider
    public final boolean LIZIZ(String layoutTag) {
        Intrinsics.checkNotNullParameter(layoutTag, "layoutTag");
        return Intrinsics.areEqual(layoutTag, "thirdShareWithoutLink");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider
    public final AbstractC762950Tpa LIZ(final Context context, final CreationData creationData, final Pair<Integer, Integer> previewSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        return new AbstractC762950Tpa(context, creationData, previewSize) { // from class: X.0Tq1
            public RectF LIZLLL;
            public float LJ;
            public RectF LJFF;

            @Override // X.AbstractC762950Tpa
            public final RectF LIZJ() {
                return this.LJFF;
            }

            @Override // X.AbstractC762950Tpa
            public final PointF LJFF() {
                RectF rectFLJIIIZ = LJIIIZ();
                if (rectFLJIIIZ == null) {
                    return null;
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("x: ");
                sb.append(rectFLJIIIZ.left);
                sb.append(", y: ");
                sb.append(rectFLJIIIZ.bottom);
                C1G59.LJII(c1776250wDM, "ThirdShareWithoutLinkGestureProcessor", StringBuilderCache.release(sb));
                return new PointF(rectFLJIIIZ.left, rectFLJIIIZ.bottom);
            }

            public final RectF LJIIIZ() {
                RectF rectF;
                RectF rectFLIZ = LIZ();
                if (rectFLIZ == null) {
                    return null;
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realMainArea : ");
                sb.append(rectFLIZ);
                sb.append(", width: ");
                sb.append(rectFLIZ.width());
                sb.append(", height: ");
                sb.append(rectFLIZ.height());
                C1G59.LJII(c1776250wDM, "ThirdShareWithoutLinkGestureProcessor", StringBuilderCache.release(sb));
                RectF rectF2 = this.LJFF;
                if (rectF2 == null || (rectF = this.LIZLLL) == null) {
                    return null;
                }
                RectF rectF3 = new RectF(rectF2.left, rectF2.top, rectF2.right, rectF.top);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("postscriptArea : ");
                sb2.append(rectF3);
                sb2.append(", width: ");
                sb2.append(rectF3.width());
                sb2.append(", height: ");
                sb2.append(rectF3.height());
                C1G59.LJII(c1776250wDM, "ThirdShareWithoutLinkGestureProcessor", StringBuilderCache.release(sb2));
                float fHeight = rectF3.height() / rectF2.height();
                float f = rectFLIZ.bottom;
                float f2 = rectFLIZ.top;
                return new RectF(rectFLIZ.left, rectFLIZ.top, rectFLIZ.right, (fHeight * (f - f2)) + f2);
            }

            @Override // X.AbstractC762950Tpa
            public final boolean LIZIZ(float f, float f2) {
                RectF rectFLJIIIZ = LJIIIZ();
                if (rectFLJIIIZ == null) {
                    return false;
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("touch : ");
                sb.append(f);
                sb.append(", ");
                sb.append(f2);
                C1G59.LJII(c1776250wDM, "ThirdShareWithoutLinkGestureProcessor", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("postscriptArea : ");
                sb2.append(rectFLJIIIZ);
                sb2.append(", width: ");
                sb2.append(rectFLJIIIZ.width());
                sb2.append(", height: ");
                sb2.append(rectFLJIIIZ.height());
                C1G59.LJII(c1776250wDM, "ThirdShareWithoutLinkGestureProcessor", StringBuilderCache.release(sb2));
                float f3 = rectFLJIIIZ.left;
                if (f > rectFLJIIIZ.right || f3 > f) {
                    return false;
                }
                float f4 = rectFLJIIIZ.top;
                if (f2 > rectFLJIIIZ.bottom || f4 > f2) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC762950Tpa
            public final boolean LJI(float f, float f2) {
                RectF rectFLIZ = LIZ();
                if (rectFLIZ == null) {
                    return false;
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isTouchShareContentArea. touch pointer.  ");
                sb.append(f);
                sb.append(", ");
                sb.append(f2);
                C1G59.LJIILJJIL(c1776250wDM, "ThirdShareWithoutLinkGestureProcessor", StringBuilderCache.release(sb));
                float f3 = rectFLIZ.left;
                if (f > rectFLIZ.right || f3 > f) {
                    return false;
                }
                float f4 = rectFLIZ.top;
                if (f2 > rectFLIZ.bottom || f4 > f2) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC762950Tpa
            public final void LJIIIIZZ(JSONObject json, Function0<Unit> onDone) {
                String animationJson;
                DynamicLayout dynamicLayout;
                float f;
                View viewFindViewById;
                Style style;
                float fFloatValue;
                float fOptDouble;
                float fOptDouble2;
                float fOptDouble3;
                float fOptDouble4;
                float fOptDouble5;
                float fOptDouble6;
                float fOptDouble7;
                float fOptDouble8;
                RectF rectF;
                Intrinsics.checkNotNullParameter(json, "json");
                Intrinsics.checkNotNullParameter(onDone, "onDone");
                JSONObject jSONObjectOptJSONObject = json.optJSONObject("areaList");
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("mainShareContent");
                    if (jSONObjectOptJSONObject2 != null) {
                        fOptDouble = (float) jSONObjectOptJSONObject2.optDouble("left", 0.0d);
                    } else {
                        fOptDouble = 0.0f;
                    }
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("mainShareContent");
                    if (jSONObjectOptJSONObject3 != null) {
                        fOptDouble2 = (float) jSONObjectOptJSONObject3.optDouble("top", 0.0d);
                    } else {
                        fOptDouble2 = 0.0f;
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("mainShareContent");
                    if (jSONObjectOptJSONObject4 != null) {
                        fOptDouble3 = (float) jSONObjectOptJSONObject4.optDouble("right", 0.0d);
                    } else {
                        fOptDouble3 = 0.0f;
                    }
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject("mainShareContent");
                    if (jSONObjectOptJSONObject5 != null) {
                        fOptDouble4 = (float) jSONObjectOptJSONObject5.optDouble("bottom", 0.0d);
                    } else {
                        fOptDouble4 = 0.0f;
                    }
                    this.LIZLLL = new RectF(fOptDouble, fOptDouble2, fOptDouble3, fOptDouble4);
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject("postscriptText");
                    if (jSONObjectOptJSONObject6 != null) {
                        fOptDouble5 = (float) jSONObjectOptJSONObject6.optDouble("left", 0.0d);
                    } else {
                        fOptDouble5 = 0.0f;
                    }
                    JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject.optJSONObject("postscriptText");
                    if (jSONObjectOptJSONObject7 != null) {
                        fOptDouble6 = (float) jSONObjectOptJSONObject7.optDouble("top", 0.0d);
                    } else {
                        fOptDouble6 = 0.0f;
                    }
                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject.optJSONObject("postscriptText");
                    if (jSONObjectOptJSONObject8 != null) {
                        fOptDouble7 = (float) jSONObjectOptJSONObject8.optDouble("right", 0.0d);
                    } else {
                        fOptDouble7 = 0.0f;
                    }
                    JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject.optJSONObject("postscriptText");
                    if (jSONObjectOptJSONObject9 != null) {
                        fOptDouble8 = (float) jSONObjectOptJSONObject9.optDouble("bottom", 0.0d);
                    } else {
                        fOptDouble8 = 0.0f;
                    }
                    new RectF(fOptDouble5, fOptDouble6, fOptDouble7, fOptDouble8);
                    JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject.optJSONObject("placeholderContainer");
                    if (jSONObjectOptJSONObject10 != null) {
                        new RectF((float) jSONObjectOptJSONObject10.optDouble("left", 0.0d), (float) jSONObjectOptJSONObject10.optDouble("top", 0.0d), (float) jSONObjectOptJSONObject10.optDouble("right", 0.0d), (float) jSONObjectOptJSONObject10.optDouble("bottom", 0.0d));
                    }
                    JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject.optJSONObject("outerContainer");
                    if (jSONObjectOptJSONObject11 != null) {
                        rectF = new RectF((float) jSONObjectOptJSONObject11.optDouble("left", 0.0d), (float) jSONObjectOptJSONObject11.optDouble("top", 0.0d), (float) jSONObjectOptJSONObject11.optDouble("right", 0.0d), (float) jSONObjectOptJSONObject11.optDouble("bottom", 0.0d));
                    } else {
                        rectF = null;
                    }
                    this.LJFF = rectF;
                }
                Integer numValueOf = Integer.valueOf(json.optInt("textLines", -1));
                if (numValueOf.intValue() >= 0) {
                    int iIntValue = numValueOf.intValue();
                    ShareToStoryModel shareToStoryModel = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel != null && (animationJson = shareToStoryModel.getAnimationJson()) != null && (dynamicLayout = SerializerUtilKt.toDynamicLayout(animationJson)) != null) {
                        if (iIntValue > 1) {
                            f = 0.75f;
                        } else {
                            f = 0.5625f;
                        }
                        float f2 = this.LJ;
                        if (f2 > 0.0f && f != f2 && (viewFindViewById = DynamicLayoutExtKt.findViewById(dynamicLayout, "mainShareContent")) != null && (style = viewFindViewById.getStyle()) != null) {
                            Float originalWidth = style.getOriginalWidth();
                            if (originalWidth != null) {
                                float fFloatValue2 = originalWidth.floatValue();
                                Float originalHeight = style.getOriginalHeight();
                                if (originalHeight != null) {
                                    float f3 = fFloatValue2 * 9.0f;
                                    float fCoerceAtMost = (RangesKt___RangesKt.coerceAtMost(originalHeight.floatValue() * 16.0f, f3 / f) * 0.5625f) / f3;
                                    Constraints constraints = viewFindViewById.getConstraints();
                                    if (constraints != null) {
                                        Float width = constraints.getWidth();
                                        if (width != null) {
                                            fFloatValue = width.floatValue();
                                        } else {
                                            fFloatValue = 0.0f;
                                        }
                                        constraints.setHeight(Float.valueOf(fFloatValue * fCoerceAtMost));
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        this.LJ = f;
                        ShareToStoryModel shareToStoryModel2 = this.LIZIZ.getShareToStoryModel();
                        if (shareToStoryModel2 != null) {
                            shareToStoryModel2.setAnimationJson(SerializerUtilKt.serialize(dynamicLayout));
                        }
                        onDone.invoke();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, creationData, previewSize);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(previewSize, "previewSize");
                this.LJ = -1.0f;
            }

            @Override // X.AbstractC762950Tpa
            public final void LJII(DynamicLayout layout, String str, Function0<Unit> onDone) {
                Constraints constraints;
                Align top;
                Float fValueOf;
                Intrinsics.checkNotNullParameter(layout, "layout");
                Intrinsics.checkNotNullParameter(onDone, "onDone");
                TextView textView = (TextView) DynamicLayoutExtKt.findViewById(layout, "postscriptText");
                if (textView == null) {
                    return;
                }
                if (str == null) {
                    str = "";
                }
                textView.setContent(str);
                View viewFindViewById = DynamicLayoutExtKt.findViewById(layout, "placeholderContainer");
                if (viewFindViewById != null && (constraints = viewFindViewById.getConstraints()) != null && (top = constraints.getTop()) != null) {
                    if (textView.getContent().length() == 0) {
                        fValueOf = Float.valueOf(0.0f);
                    } else {
                        fValueOf = Float.valueOf(-100.0f);
                    }
                    top.setOffset(fValueOf);
                }
                onDone.invoke();
            }
        };
    }
}
