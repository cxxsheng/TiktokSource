package com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz;

import X.AbstractC762950Tpa;
import X.C1776250wDM;
import X.C1G59;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageViewExtraExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class FeedShareGestureProcessorV2 extends AbstractC762950Tpa {
    public RectF LIZLLL;
    public RectF LJ;
    public RectF LJFF;
    public String LJI;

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
        C1G59.LJII(c1776250wDM, "FeedShareGestureProcessorV2", StringBuilderCache.release(sb));
        return new PointF(rectFLJIIIZ.left, rectFLJIIIZ.bottom);
    }

    public final RectF LJIIIZ() {
        RectF rectF;
        RectF rectF2;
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
        C1G59.LJII(c1776250wDM, "FeedShareGestureProcessorV2", StringBuilderCache.release(sb));
        RectF rectF3 = this.LIZLLL;
        if (rectF3 == null || (rectF = this.LJ) == null || (rectF2 = this.LJFF) == null) {
            return null;
        }
        float fHeight = rectF3.height() / rectF2.height();
        float f = rectFLIZ.bottom;
        float f2 = rectFLIZ.top;
        float f3 = (fHeight * (f - f2)) + f2;
        float fHeight2 = rectF.height() / rectF2.height();
        float f4 = rectFLIZ.bottom;
        float f5 = rectFLIZ.top;
        return new RectF(rectFLIZ.left, rectFLIZ.top, rectFLIZ.right, Math.max(f3, (fHeight2 * (f4 - f5)) + f5));
    }

    @Override // X.AbstractC762950Tpa
    public final boolean LJI(float f, float f2) {
        RectF rectFLIZ = LIZ();
        if (rectFLIZ == null) {
            return false;
        }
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
        C1G59.LJII(c1776250wDM, "FeedShareGestureProcessorV2", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("postscriptArea : ");
        sb2.append(rectFLJIIIZ);
        sb2.append(", width: ");
        sb2.append(rectFLJIIIZ.width());
        sb2.append(", height: ");
        sb2.append(rectFLJIIIZ.height());
        C1G59.LJII(c1776250wDM, "FeedShareGestureProcessorV2", StringBuilderCache.release(sb2));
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
    public final void LJIIIIZZ(JSONObject json, Function0<Unit> onDone) {
        ShareToStoryModel shareToStoryModel;
        String animationJson;
        DynamicLayout dynamicLayout;
        String postscript;
        float fOptDouble;
        float fOptDouble2;
        float fOptDouble3;
        RectF rectF;
        RectF rectF2;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        JSONObject jSONObjectOptJSONObject = json.optJSONObject("areaList");
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("postscriptText");
            float fOptDouble4 = 0.0f;
            if (jSONObjectOptJSONObject2 != null) {
                fOptDouble = (float) jSONObjectOptJSONObject2.optDouble("left", 0.0d);
            } else {
                fOptDouble = 0.0f;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("postscriptText");
            if (jSONObjectOptJSONObject3 != null) {
                fOptDouble2 = (float) jSONObjectOptJSONObject3.optDouble("top", 0.0d);
            } else {
                fOptDouble2 = 0.0f;
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("postscriptText");
            if (jSONObjectOptJSONObject4 != null) {
                fOptDouble3 = (float) jSONObjectOptJSONObject4.optDouble("right", 0.0d);
            } else {
                fOptDouble3 = 0.0f;
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject("postscriptText");
            if (jSONObjectOptJSONObject5 != null) {
                fOptDouble4 = (float) jSONObjectOptJSONObject5.optDouble("bottom", 0.0d);
            }
            this.LIZLLL = new RectF(fOptDouble, fOptDouble2, fOptDouble3, fOptDouble4);
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject("placeholderContainer");
            if (jSONObjectOptJSONObject6 != null) {
                rectF = new RectF((float) jSONObjectOptJSONObject6.optDouble("left", 0.0d), (float) jSONObjectOptJSONObject6.optDouble("top", 0.0d), (float) jSONObjectOptJSONObject6.optDouble("right", 0.0d), (float) jSONObjectOptJSONObject6.optDouble("bottom", 0.0d));
            } else {
                rectF = null;
            }
            this.LJ = rectF;
            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject.optJSONObject("outerContainer");
            if (jSONObjectOptJSONObject7 != null) {
                rectF2 = new RectF((float) jSONObjectOptJSONObject7.optDouble("left", 0.0d), (float) jSONObjectOptJSONObject7.optDouble("top", 0.0d), (float) jSONObjectOptJSONObject7.optDouble("right", 0.0d), (float) jSONObjectOptJSONObject7.optDouble("bottom", 0.0d));
            } else {
                rectF2 = null;
            }
            this.LJFF = rectF2;
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject.optJSONObject("mainShareContent");
            if (jSONObjectOptJSONObject8 != null) {
                new RectF((float) jSONObjectOptJSONObject8.optDouble("left", 0.0d), (float) jSONObjectOptJSONObject8.optDouble("top", 0.0d), (float) jSONObjectOptJSONObject8.optDouble("right", 0.0d), (float) jSONObjectOptJSONObject8.optDouble("bottom", 0.0d));
            }
        }
        if (this.LJI == null && (shareToStoryModel = this.LIZIZ.getShareToStoryModel()) != null && (animationJson = shareToStoryModel.getAnimationJson()) != null && (dynamicLayout = SerializerUtilKt.toDynamicLayout(animationJson)) != null) {
            ImageView imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText");
            if (imageView == null || (postscript = ImageViewExtraExtKt.getPostscript(imageView)) == null) {
                postscript = "";
            }
            LJII(dynamicLayout, postscript, onDone);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareGestureProcessorV2(Context context, CreationData creationData, Pair<Integer, Integer> previewSize) {
        super(context, creationData, previewSize);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
    }

    @Override // X.AbstractC762950Tpa
    public final void LJII(DynamicLayout layout, String str, Function0<Unit> onDone) {
        String str2;
        Constraints constraints;
        Align top;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        ImageView imageView = (ImageView) DynamicLayoutExtKt.findViewById(layout, "postscriptText");
        if (imageView == null) {
            return;
        }
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        ImageViewExtraExtKt.setPostscript(imageView, str2);
        View viewFindViewById = DynamicLayoutExtKt.findViewById(layout, "placeholderContainer");
        if (viewFindViewById != null && (constraints = viewFindViewById.getConstraints()) != null && (top = constraints.getTop()) != null) {
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                fValueOf = Float.valueOf(-100.0f);
            } else {
                fValueOf = Float.valueOf(0.0f);
            }
            top.setOffset(fValueOf);
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new FeedShareGestureProcessorV2$onChangePostscript$1(layout, this, str, imageView, onDone, null), 3, null);
    }
}
