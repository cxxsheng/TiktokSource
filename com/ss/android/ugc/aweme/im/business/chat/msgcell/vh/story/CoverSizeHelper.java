package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story;

import X.C0MZH;
import X.C580980Mjl;
import X.C582100MlZ;
import X.C582110Mla;
import X.C582120Mlb;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class CoverSizeHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Container {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Container[] $VALUES;
        public static final Container Large;
        public static final Container Medium;
        public static final Container Thumb;
        public final int height;
        public final int width;

        public static EnumEntries<Container> getEntries() {
            return $ENTRIES;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public static Container[] values() {
            return (Container[]) $VALUES.clone();
        }

        static {
            Container container = new Container("Thumb", 0, 150, 260);
            Thumb = container;
            Container container2 = new Container("Medium", 1, 320, 568);
            Medium = container2;
            Container container3 = new Container("Large", 2, 576, 1024);
            Large = container3;
            Container[] containerArr = {container, container2, container3};
            $VALUES = containerArr;
            $ENTRIES = EnumEntriesKt.enumEntries(containerArr);
        }

        public static Container valueOf(String str) {
            return (Container) Enum.valueOf(Container.class, str);
        }

        public Container(String str, int i, int i2, int i3) {
            this.width = i2;
            this.height = i3;
        }
    }

    public static int LJFF(Context context) {
        int screenWidth;
        ChatScreenSizeLogic chatScreenSizeLogic = (ChatScreenSizeLogic) RipsDslKt.getRipsService(context, ChatScreenSizeLogic.class, RipsScene.ChatRoom);
        if (chatScreenSizeLogic != null) {
            screenWidth = chatScreenSizeLogic.LJIJI();
        } else {
            screenWidth = UIUtils.getScreenWidth(context);
        }
        return RangesKt___RangesKt.coerceAtMost(screenWidth, ZoomUtils.LJI(context, ((C582100MlZ) SettingsMediaMessageCoverConfig.LIZ.getValue()).LIZIZ()));
    }

    public static boolean LJII(Message message, BaseContent baseContent) {
        if (message != null) {
            if (CommonExtKt.LJJJLL(message) || !C580980Mjl.LIZ(message, baseContent)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static C0MZH LJ(Context context, BaseContent baseContent) {
        int i;
        int i2;
        boolean z = baseContent instanceof StoryPictureContent;
        Resources resources = context.getResources();
        if (z) {
            i = R.dimen.__res_0x7f070654;
        } else {
            i = R.dimen.__res_0x7f070656;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(resources.getDimension(i));
        Resources resources2 = context.getResources();
        if (z) {
            i2 = R.dimen.__res_0x7f070653;
        } else {
            i2 = R.dimen.__res_0x7f070655;
        }
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(resources2.getDimension(i2));
        ScalingUtils.ScaleType CENTER = ScalingUtils.ScaleType.CENTER;
        Intrinsics.checkNotNullExpressionValue(CENTER, "CENTER");
        return new C0MZH(iRoundToInt, iRoundToInt2, "medium", CENTER, new PointF());
    }

    public static Pair LJI(int i, int i2, Container container) {
        float f = i / i2;
        if (f > container.getWidth() / container.getHeight()) {
            return new Pair(Integer.valueOf(container.getWidth()), Integer.valueOf(MathKt__MathJVMKt.roundToInt(container.getWidth() / f)));
        }
        return new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(container.getHeight() * f)), Integer.valueOf(container.getHeight()));
    }

    public static C0MZH LIZIZ(Context context, Message message, StoryVideoContent storyVideoContent) {
        Object next;
        float fLIZ;
        if (!((C582120Mlb) ABMediaMessageCoverOpt.LIZIZ.getValue()).LIZJ() || context == null || storyVideoContent == null) {
            return null;
        }
        if (LJII(message, storyVideoContent)) {
            return LJ(context, storyVideoContent);
        }
        int iLJFF = LJFF(context);
        float width = storyVideoContent.getWidth() / storyVideoContent.getHeight();
        Iterator<T> it = ((C582100MlZ) SettingsMediaMessageCoverConfig.LIZ.getValue()).LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C582110Mla c582110Mla = (C582110Mla) next;
                float fLIZLLL = c582110Mla.LIZLLL();
                float fLIZIZ = c582110Mla.LIZIZ();
                if (fLIZIZ < 0.0f) {
                    fLIZIZ = Float.MAX_VALUE;
                }
                if (width <= fLIZIZ && fLIZLLL <= width) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C582110Mla c582110Mla2 = (C582110Mla) next;
        if (c582110Mla2 == null) {
            return null;
        }
        float f = iLJFF;
        float fLJFF = c582110Mla2.LJFF() * f;
        float f2 = fLJFF / width;
        if (f2 < c582110Mla2.LIZJ() * f) {
            fLIZ = c582110Mla2.LIZJ();
        } else {
            if (f2 > c582110Mla2.LIZ() * f) {
                fLIZ = c582110Mla2.LIZ();
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(fLJFF);
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(f2);
            ScalingUtils.ScaleType CENTER_CROP = ScalingUtils.ScaleType.CENTER_CROP;
            Intrinsics.checkNotNullExpressionValue(CENTER_CROP, "CENTER_CROP");
            return new C0MZH(iRoundToInt, iRoundToInt2, "medium", CENTER_CROP, new PointF());
        }
        f2 = fLIZ * f;
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(fLJFF);
        int iRoundToInt22 = MathKt__MathJVMKt.roundToInt(f2);
        ScalingUtils.ScaleType CENTER_CROP2 = ScalingUtils.ScaleType.CENTER_CROP;
        Intrinsics.checkNotNullExpressionValue(CENTER_CROP2, "CENTER_CROP");
        return new C0MZH(iRoundToInt3, iRoundToInt22, "medium", CENTER_CROP2, new PointF());
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0MZH LIZ(android.content.Context r12, com.bytedance.im.core.model.Message r13, com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r14) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.CoverSizeHelper.LIZ(android.content.Context, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent):X.0MZH");
    }

    public static C0MZH LIZLLL(Context context, Message message, StoryVideoContent storyVideoContent) {
        Pair pair;
        if (context != null && storyVideoContent != null) {
            if (LJII(message, storyVideoContent)) {
                return LJ(context, storyVideoContent);
            }
            int iLJI = ZoomUtils.LJI(context, 56);
            int iLJI2 = ZoomUtils.LJI(context, 140);
            float width = storyVideoContent.getWidth() / storyVideoContent.getHeight();
            if (width > 1.0f) {
                if (storyVideoContent.getWidth() > iLJI2) {
                    float f = iLJI2;
                    float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(f / width, iLJI);
                    pair = new Pair(Float.valueOf(RangesKt___RangesKt.coerceAtMost(width * fCoerceAtLeast, f)), Float.valueOf(fCoerceAtLeast));
                } else if (storyVideoContent.getWidth() < iLJI) {
                    float f2 = iLJI;
                    pair = new Pair(Float.valueOf(RangesKt___RangesKt.coerceAtMost(width * f2, iLJI2)), Float.valueOf(f2));
                } else {
                    float fCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(storyVideoContent.getHeight(), iLJI);
                    pair = new Pair(Float.valueOf(RangesKt___RangesKt.coerceAtMost(width * fCoerceAtLeast2, iLJI2)), Float.valueOf(fCoerceAtLeast2));
                }
            } else if (storyVideoContent.getHeight() > iLJI2) {
                float f3 = iLJI2;
                float fCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(f3 * width, iLJI);
                pair = new Pair(Float.valueOf(fCoerceAtLeast3), Float.valueOf(RangesKt___RangesKt.coerceAtMost(fCoerceAtLeast3 / width, f3)));
            } else if (storyVideoContent.getHeight() < iLJI) {
                float f4 = iLJI;
                pair = new Pair(Float.valueOf(f4), Float.valueOf(RangesKt___RangesKt.coerceAtMost(f4 / width, iLJI2)));
            } else {
                float fCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast(storyVideoContent.getWidth(), iLJI);
                pair = new Pair(Float.valueOf(fCoerceAtLeast4), Float.valueOf(RangesKt___RangesKt.coerceAtMost(fCoerceAtLeast4 / width, iLJI2)));
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(((Number) pair.getFirst()).floatValue());
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(((Number) pair.getSecond()).floatValue());
            ScalingUtils.ScaleType CENTER_CROP = ScalingUtils.ScaleType.CENTER_CROP;
            Intrinsics.checkNotNullExpressionValue(CENTER_CROP, "CENTER_CROP");
            return new C0MZH(iRoundToInt, iRoundToInt2, "medium", CENTER_CROP, new PointF());
        }
        return null;
    }

    public static C0MZH LIZJ(Context context, Message message, StoryPictureContent storyPictureContent) {
        Pair pair;
        Pair pair2;
        boolean z;
        String str;
        ScalingUtils.ScaleType scaleType;
        if (context == null || storyPictureContent == null || storyPictureContent.getType() == 2703) {
            return null;
        }
        if (LJII(message, storyPictureContent)) {
            return LJ(context, storyPictureContent);
        }
        StoryPictureContent.MicroGameData microGameData = storyPictureContent.getMicroGameData();
        if (microGameData != null && Intrinsics.areEqual(microGameData.validAnchorType(), Boolean.TRUE)) {
            int iLJI = ZoomUtils.LJI(context, 168);
            int iLJI2 = ZoomUtils.LJI(context, 264);
            ScalingUtils.ScaleType CENTER_CROP = ScalingUtils.ScaleType.CENTER_CROP;
            Intrinsics.checkNotNullExpressionValue(CENTER_CROP, "CENTER_CROP");
            return new C0MZH(iLJI, iLJI2, "large", CENTER_CROP, new PointF());
        }
        int iLJI3 = ZoomUtils.LJI(context, 56);
        int iLJI4 = ZoomUtils.LJI(context, 140);
        float width = storyPictureContent.getWidth() / storyPictureContent.getHeight();
        PointF pointF = new PointF();
        if (width > 1.0f) {
            if (storyPictureContent.getWidth() > iLJI4) {
                float f = iLJI4;
                float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(f / width, iLJI3);
                float f2 = width * fCoerceAtLeast;
                pair = new Pair(Float.valueOf(RangesKt___RangesKt.coerceAtMost(f2, f)), Float.valueOf(fCoerceAtLeast));
                pair2 = new Pair(Float.valueOf(f2), Float.valueOf(fCoerceAtLeast));
            } else if (storyPictureContent.getWidth() < iLJI3) {
                float f3 = iLJI3;
                float f4 = width * f3;
                pair = new Pair(Float.valueOf(RangesKt___RangesKt.coerceAtMost(f4, iLJI4)), Float.valueOf(f3));
                pair2 = new Pair(Float.valueOf(f4), Float.valueOf(f3));
            } else {
                float fCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(storyPictureContent.getHeight(), iLJI3);
                float f5 = width * fCoerceAtLeast2;
                pair = new Pair(Float.valueOf(RangesKt___RangesKt.coerceAtMost(f5, iLJI4)), Float.valueOf(fCoerceAtLeast2));
                pair2 = new Pair(Float.valueOf(f5), Float.valueOf(fCoerceAtLeast2));
            }
        } else if (storyPictureContent.getHeight() > iLJI4) {
            float f6 = iLJI4;
            float fCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(f6 * width, iLJI3);
            float f7 = fCoerceAtLeast3 / width;
            pair = new Pair(Float.valueOf(fCoerceAtLeast3), Float.valueOf(RangesKt___RangesKt.coerceAtMost(f7, f6)));
            pair2 = new Pair(Float.valueOf(fCoerceAtLeast3), Float.valueOf(f7));
        } else if (storyPictureContent.getHeight() < iLJI3) {
            float f8 = iLJI3;
            float f9 = f8 / width;
            pair = new Pair(Float.valueOf(f8), Float.valueOf(RangesKt___RangesKt.coerceAtMost(f9, iLJI4)));
            pair2 = new Pair(Float.valueOf(f8), Float.valueOf(f9));
        } else {
            float fCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast(storyPictureContent.getWidth(), iLJI3);
            float f10 = fCoerceAtLeast4 / width;
            pair = new Pair(Float.valueOf(fCoerceAtLeast4), Float.valueOf(RangesKt___RangesKt.coerceAtMost(f10, iLJI4)));
            pair2 = new Pair(Float.valueOf(fCoerceAtLeast4), Float.valueOf(f10));
        }
        Lazy lazy = ImLongCoverRatioExperiment.LIZ;
        boolean zLIZ = ImLongCoverRatioExperiment.LIZ(storyPictureContent.getWidth(), storyPictureContent.getHeight());
        boolean zLIZIZ = ImLongCoverRatioExperiment.LIZIZ(storyPictureContent.getWidth(), storyPictureContent.getHeight());
        if (!zLIZ && !zLIZIZ) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (zLIZ) {
                pointF = new PointF(0.5f, 0.0f);
            } else if (zLIZIZ) {
                pointF = new PointF(0.0f, 0.5f);
            }
            str = "long";
            scaleType = ScalingUtils.ScaleType.FOCUS_CROP;
        } else {
            Pair pairLJI = LJI(storyPictureContent.getWidth(), storyPictureContent.getHeight(), Container.Medium);
            if (((Number) pair2.getFirst()).floatValue() * ((Number) pair2.getSecond()).floatValue() <= ((Number) pairLJI.getFirst()).intValue() * ((Number) pairLJI.getSecond()).intValue() * ((C582100MlZ) SettingsMediaMessageCoverConfig.LIZ.getValue()).LIZLLL()) {
                str = "medium";
            } else {
                str = "large";
            }
            scaleType = ScalingUtils.ScaleType.CENTER_CROP;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(((Number) pair.getFirst()).floatValue());
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(((Number) pair.getSecond()).floatValue());
        EncryptUrlModel originUrl = storyPictureContent.getOriginUrl();
        if (originUrl == null || !originUrl.hasUrlList(str)) {
            str = "medium";
        }
        Intrinsics.checkNotNull(scaleType);
        return new C0MZH(iRoundToInt, iRoundToInt2, str, scaleType, pointF);
    }
}
