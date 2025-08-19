package com.ss.android.ugc.aweme.autoretry;

import X.C0GHI;
import X.C0T61;
import X.C0TEQ;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.InterfaceC744940T3x;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS2S2210000_18;
import kotlin.jvm.internal.ALambdaS32S0200100_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes11.dex */
public final class AutoRetryMob {
    public static final Map<String, Long> LIZ = new LinkedHashMap();

    public static Pair LIZ(C520050KKy result) {
        String string;
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(result, "result");
        Throwable th = result.LIZ.LIZLLL;
        if (th instanceof SynthetiseException) {
            iIntValue = ((SynthetiseException) th).getCode();
            string = "SN";
        } else if (th instanceof UploadException) {
            iIntValue = ((UploadException) th).getErrorCode();
            string = "UP";
        } else {
            if (th == null || (string = th.getMessage()) == null) {
                string = result.LIZ.toString();
            }
            try {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(result.LIZ.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aut4.aut30", "col1erms", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogUtil.e(C0GHI.LIZIZ, e);
            }
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = -1;
            }
        }
        return new Pair(Integer.valueOf(iIntValue), string);
    }

    public static void LJI(PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        BaseShortVideoContext editModel = publishModel.getEditModel();
        Intrinsics.checkNotNull(editModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) editModel;
        Lazy lazy = AutoRetryController.LIZ;
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        AutoRetryInfo autoRetryInfoLIZJ = AutoRetryController.LIZJ(creationId);
        if (autoRetryInfoLIZJ == null) {
            return;
        }
        LIZ.put(publishModel.getCreationId(), Long.valueOf(SystemClock.uptimeMillis()));
        CreativeMonitorExperiment.LJII("continue_uploading_start", new ALambdaS241S0300000_18(publishModel, videoPublishEditModel, autoRetryInfoLIZJ, 4));
    }

    @JvmStatic
    public static final void LIZIZ(String creationId, EventJsonBuilder paramBuilder) {
        int i;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(paramBuilder, "paramBuilder");
        if (AutoRetryController.LIZJ(creationId) == null) {
            i = 0;
        } else {
            i = 1;
        }
        paramBuilder.addValuePair("is_republish", Integer.valueOf(i));
    }

    @JvmStatic
    public static final void LIZLLL(long j, PublishModel publishModel) {
        BaseShortVideoContext editModel;
        TrackingContext trackingContextLIZ = null;
        if (publishModel != null) {
            editModel = publishModel.getEditModel();
            if (editModel != null) {
                trackingContextLIZ = C0T61.LIZ(editModel);
            }
        } else {
            editModel = null;
        }
        CreativeMonitorExperiment.LJFF("click_continue_uploading_cover", trackingContextLIZ, new ALambdaS32S0200100_18(j, editModel, publishModel, 0));
    }

    public static void LJ(C520050KKy result, EventMapBuilder builder) {
        String string;
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Throwable th = result.LIZ.LIZLLL;
        if (th instanceof SynthetiseException) {
            iIntValue = ((SynthetiseException) th).getCode();
            string = "SN";
        } else if (th instanceof UploadException) {
            iIntValue = ((UploadException) th).getErrorCode();
            string = "UP";
        } else {
            if (th == null || (string = th.getMessage()) == null) {
                string = result.LIZ.toString();
            }
            try {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(result.LIZ.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aut4.aut30", "meri", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogUtil.e(C0GHI.LIZIZ, e);
            }
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = -1;
            }
        }
        builder.appendParam("error_code", iIntValue);
        builder.appendParam("error_reason", string);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Object, java.lang.String] */
    public static void LJFF(final EndResult result, final PublishModel publishModel) {
        AwemeDraft draft;
        String strLJJIJIIJI;
        final String str;
        final long jUptimeMillis;
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        Intrinsics.checkNotNullParameter(result, "result");
        final InterfaceC744940T3x interfaceC744940T3xLIZIZ = new C0TEQ(publishModel.getEditModel()).LIZIZ(0);
        Lazy lazy = AutoRetryController.LIZ;
        String creationId = interfaceC744940T3xLIZIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        final AutoRetryInfo autoRetryInfoLIZJ = AutoRetryController.LIZJ(creationId);
        if (autoRetryInfoLIZJ != null && (draft = publishModel.getDraft()) != null && (strLJJIJIIJI = draft.LJJIJIIJI()) != null) {
            boolean z = result instanceof C519560KJb;
            if (z && PublishScheduler.getPublishingDraftKey().contains(strLJJIJIIJI)) {
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (FileUtils.LIZJ(interfaceC744940T3xLIZIZ.Uo())) {
                ?? r1 = String.format(Locale.US, "%d", Arrays.copyOf(new Object[]{Long.valueOf(new File(interfaceC744940T3xLIZIZ.Uo()).length() / 1024)}, 1));
                Intrinsics.checkNotNullExpressionValue(r1, "format(...)");
                objectRef.element = r1;
            }
            if (result instanceof C502410JgK) {
                str = "success";
            } else if (result instanceof C520050KKy) {
                str = "fail";
            } else if (z) {
                str = "cancel";
            } else {
                throw new NoWhenBranchMatchedException();
            }
            Long lRemove = LIZ.remove(publishModel.getCreationId());
            if (lRemove == null) {
                jUptimeMillis = -1;
            } else {
                jUptimeMillis = SystemClock.uptimeMillis() - lRemove.longValue();
            }
            CreativeMonitorExperiment.LJII("continue_uploading_end", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.autoretry.AutoRetryMob$tryAutoRetryEnd$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("shoot_way", publishModel.getShootWay());
                    creativeMobEvent.appendParam("creation_id", publishModel.getCreationId());
                    creativeMobEvent.appendParam("content_type", interfaceC744940T3xLIZIZ.getContentType());
                    creativeMobEvent.appendParam("content_source", interfaceC744940T3xLIZIZ.getContentSource());
                    creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLI(interfaceC744940T3xLIZIZ.Ri()));
                    creativeMobEvent.appendParam("uploading_cnt", autoRetryInfoLIZJ.getCurrentAutoRetriedCount());
                    creativeMobEvent.appendParam("file_size", objectRef.element);
                    EndResult endResult = result;
                    if (endResult instanceof C520050KKy) {
                        AutoRetryMob.LJ((C520050KKy) endResult, creativeMobEvent);
                    }
                    creativeMobEvent.appendParam("duration", jUptimeMillis);
                    creativeMobEvent.appendParam("status", str);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @JvmStatic
    public static final void LIZJ(String actionType, String str, boolean z, BaseShortVideoContext baseShortVideoContext) {
        Integer numValueOf;
        String currentPublishCreationId = str;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (currentPublishCreationId == null) {
            currentPublishCreationId = PublishScheduler.getCurrentPublishCreationId();
        }
        AutoRetryInfo autoRetryInfoLIZJ = AutoRetryController.LIZJ(currentPublishCreationId);
        TrackingContext trackingContextLIZ = null;
        if (autoRetryInfoLIZJ != null) {
            numValueOf = Integer.valueOf(autoRetryInfoLIZJ.getCurrentAutoRetriedCount());
        } else {
            numValueOf = null;
        }
        if (baseShortVideoContext != null) {
            trackingContextLIZ = C0T61.LIZ(baseShortVideoContext);
        }
        CreativeMonitorExperiment.LJFF("click_continue_uploading_sheet", trackingContextLIZ, new ALambdaS2S2210000_18(currentPublishCreationId, actionType, z, numValueOf, baseShortVideoContext, 0));
    }
}
