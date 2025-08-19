package com.ss.android.ugc.aweme.miniapp.anchor;

import androidx.core.util.Pair;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.star.StarAtlasPublishExtension;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.anchor.task.publish.GroupExtensionStateModel;
import com.ss.android.ugc.aweme.poi.anchor.task.publish.PoiTaskPublishExtension;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.services.DefaultMainFlavorService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.GroupPublishModel;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PoiPublishModel;
import com.ss.android.ugc.aweme.services.publish.PoiTaskPublishModel;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.settings.PoiExtensionPaasTargetControlSetting;
import com.ss.android.ugc.aweme.shortvideo.model.StarAtlasPublishModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AnchorExtensionUtils {
    public static final AnchorExtensionUtils LIZ = new AnchorExtensionUtils();

    /* loaded from: classes11.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[AVPublishContentType.values().length];
            try {
                iArr[AVPublishContentType.NewStory.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.AnchorExtensionUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AVPublishContentType.Video.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.an.AnchorExtensionUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AVPublishContentType.FastPublishVideo.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.m.an.AnchorExtensionUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AVPublishContentType.Photo.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.m.an.AnchorExtensionUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AVPublishContentType.Image.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.m.an.AnchorExtensionUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AVPublishContentType.SLIDES.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.m.an.AnchorExtensionUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AVPublishContentType.EditAweme.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.m.an.AnchorExtensionUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            LIZ = iArr;
        }
    }

    public static void LIZ(ArrayList extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        if (((Boolean) PoiExtensionPaasTargetControlSetting.LIZ.getValue()).booleanValue() && !DefaultMainFlavorService.createIMainFlavorServicebyMonsterPlugin(false).enablePoiPublishExtension()) {
            return;
        }
        PoiPublishExtension poiPublishExtensionLJJIII = PoiCreateInstanceImpl.LJJJJIZL().LJJIII();
        if (poiPublishExtensionLJJIII instanceof IAVPublishExtension) {
            extensions.add(Pair.create(PoiPublishModel.class, poiPublishExtensionLJJIII));
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    public static void LIZIZ(ArrayList arrayList, boolean z) {
        IAVPublishService iAVPublishServicePublishService;
        GroupExtensionStateModel groupExtensionStateModelLJIILJJIL;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        IGroupPublishExtension iGroupPublishExtensionCreateGroupExtension = null;
        if (orNull != null) {
            iAVPublishServicePublishService = orNull.publishService();
        } else {
            iAVPublishServicePublishService = null;
        }
        IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
        if (iPoiCreateInstanceServiceLJJJJIZL != null && (groupExtensionStateModelLJIILJJIL = iPoiCreateInstanceServiceLJJJJIZL.LJIILJJIL()) != null && iAVPublishServicePublishService != null) {
            iGroupPublishExtensionCreateGroupExtension = iAVPublishServicePublishService.createGroupExtension(groupExtensionStateModelLJIILJJIL);
        }
        if (iGroupPublishExtensionCreateGroupExtension instanceof IAVPublishExtension) {
            if (z) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    iGroupPublishExtensionCreateGroupExtension.registerExtension(StarAtlasPublishModel.class, new StarAtlasPublishExtension());
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
            PoiTaskPublishExtension poiTaskPublishExtensionLJJIIZI = iPoiCreateInstanceServiceLJJJJIZL.LJJIIZI();
            if (poiTaskPublishExtensionLJJIIZI != null) {
                iGroupPublishExtensionCreateGroupExtension.registerExtension(PoiTaskPublishModel.class, poiTaskPublishExtensionLJJIIZI);
            }
            iGroupPublishExtensionCreateGroupExtension.setDialogTitle(ResUtilKt.getString(R.string.__res_0x7f116ad7));
            arrayList.add(Pair.create(GroupPublishModel.class, iGroupPublishExtensionCreateGroupExtension));
            return;
        }
        throw new IllegalArgumentException("group extension must implements IAVPublishExtension");
    }
}
