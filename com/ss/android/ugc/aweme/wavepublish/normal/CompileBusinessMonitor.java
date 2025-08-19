package com.ss.android.ugc.aweme.wavepublish.normal;

import X.AbstractC745160T4t;
import X.C03I7;
import X.C0T41;
import X.C0T42;
import X.C0T4P;
import X.C0T5N;
import X.C0T6T;
import X.C0TA7;
import X.C0TEP;
import X.C503870Jig;
import X.C704590Rde;
import X.C711390Roc;
import X.C744910T3u;
import X.C744950T3y;
import X.C744960T3z;
import X.C744990T4c;
import X.C745010T4e;
import X.C745020T4f;
import X.C745140T4r;
import X.C745170T4u;
import X.InterfaceC744940T3x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLECompileLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.photo.publish.Publish;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.upload.PublishDiskMonitor;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VEUtils;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class CompileBusinessMonitor extends C0T6T {
    public InterfaceC744940T3x LJ;
    public C0T5N LJFF;
    public C745140T4r LJI;
    public PublishModel LJII;

    public CompileBusinessMonitor() {
        super(null, PublishNodeTag.COMPILE, 2);
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        InterfaceC744940T3x interfaceC744940T3x;
        Object next;
        VideoPublishEditModel videoPublishEditModel;
        Object next2;
        CreationData creationData;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            interfaceC744940T3x = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0T41) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T41)) {
            next = null;
        }
        C0T41 c0t41 = (C0T41) next;
        if (c0t41 != null) {
            videoPublishEditModel = c0t41.LIZ;
        } else {
            videoPublishEditModel = null;
        }
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C744950T3y) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C744950T3y)) {
            next2 = null;
        }
        C744950T3y c744950T3y = (C744950T3y) next2;
        if (c744950T3y != null) {
            creationData = c744950T3y.LIZ;
        } else {
            creationData = null;
        }
        this.LJ = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (next3 instanceof PublishModel) {
                if (next3 != null) {
                    this.LJII = (PublishModel) next3;
                    Iterator<T> it4 = args.LIZ.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next4 = it4.next();
                        if (next4 instanceof C0T5N) {
                            if (next4 != null) {
                                this.LJFF = (C0T5N) next4;
                                Iterator<T> it5 = args.LIZ.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    }
                                    Object next5 = it5.next();
                                    if (next5 instanceof C745140T4r) {
                                        if (next5 != null) {
                                            this.LJI = (C745140T4r) next5;
                                            PublishModel publishModel = this.LJII;
                                            if (publishModel == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("publishModel");
                                                publishModel = null;
                                            }
                                            int publishType = publishModel.getPublishType();
                                            InterfaceC744940T3x interfaceC744940T3x2 = this.LJ;
                                            if (interfaceC744940T3x2 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                                                interfaceC744940T3x2 = null;
                                            }
                                            CreativeMonitorExperiment.LJII("video_compose_start", new ALambdaS143S1100000_18(this, Publish.LIZ(publishType, interfaceC744940T3x2.Ri()), 52));
                                            PublishModel publishModel2 = this.LJII;
                                            if (publishModel2 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("publishModel");
                                                publishModel2 = null;
                                            }
                                            String creationId = publishModel2.getCreationId();
                                            InterfaceC744940T3x interfaceC744940T3x3 = this.LJ;
                                            if (interfaceC744940T3x3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                                            } else {
                                                interfaceC744940T3x = interfaceC744940T3x3;
                                            }
                                            PublishDiskMonitor.LJFF(creationId, interfaceC744940T3x.getContentType());
                                            return;
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
    }

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        WaveException waveException;
        Throwable t2;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
        C0T5N c0t5n = null;
        if (cause instanceof C745170T4u) {
            waveException = ((C745170T4u) cause).LIZ;
        } else {
            waveException = null;
        }
        if (waveException != null) {
            t2 = waveException.getT();
        } else {
            t2 = null;
        }
        C0T5N c0t5n2 = this.LJFF;
        if (c0t5n2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
        } else {
            c0t5n = c0t5n2;
        }
        LJFF(false, true, t2, null, i, c0t5n.LIZ);
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        Throwable t2 = error.getT();
        C0T5N c0t5n = this.LJFF;
        if (c0t5n == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
            c0t5n = null;
        }
        LJFF(false, false, t2, null, i, c0t5n.LIZ);
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.SynthetiseResult");
        SynthetiseResult synthetiseResult = (SynthetiseResult) obj;
        C0T5N c0t5n = this.LJFF;
        if (c0t5n == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
            c0t5n = null;
        }
        LJFF(true, false, null, synthetiseResult, i, c0t5n.LIZ);
        if (synthetiseResult.audioLength - synthetiseResult.videoLength > 3000.0f) {
            EditPreviewInfo editPreviewInfo = synthetiseResult.editPreviewInfo;
            if (editPreviewInfo != null) {
                iLIZ = (int) C711390Roc.LIZ(editPreviewInfo);
            } else {
                iLIZ = synthetiseResult.editPreviewTimeCount;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fileInfo", synthetiseResult.toString());
                jSONObject.put("duration", iLIZ);
                TerminalMonitor.monitorDuration("aweme_synthesis_lost_video_log", new JSONObject().put("duration", 0), jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.nor.com122", "rcom4speer", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        ArrayList<String> skipFrameLogList = synthetiseResult.getSkipFrameLogList();
        if (skipFrameLogList != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("fileInfo", skipFrameLogList.toString());
                TerminalMonitor.monitorDuration("aweme_synthesis_skip_frame_log", new JSONObject().put("duration", 0), jSONObject2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wa.nor.com122", "rcom4speer", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    public final void LJFF(boolean z, boolean z2, Throwable th, SynthetiseResult synthetiseResult, int i, boolean z3) {
        String str;
        String str2;
        String string;
        String strUo;
        long length;
        int keyFrameCount;
        int bitrate;
        String str3;
        VideoFileInfo videoFileInfo;
        Map map;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compile end isSuccess: ");
        sb.append(z);
        sb.append(" result:");
        sb.append(synthetiseResult);
        C03I7.LIZ(StringBuilderCache.release(sb));
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(z ? 1 : 0);
        String resolution = "";
        sb2.append("");
        eventMapBuilderNewBuilder.appendParam("status", StringBuilderCache.release(sb2));
        if (C704590Rde.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_hardcode", str);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C704590Rde.LJIIIIZZ());
        sb3.append("");
        eventMapBuilderNewBuilder.appendParam("bite_rate", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(C704590Rde.LJIIIZ());
        sb4.append("");
        eventMapBuilderNewBuilder.appendParam("video_quality", StringBuilderCache.release(sb4));
        eventMapBuilderNewBuilder.appendParam("_perf_monitor", ProfileManager.VERSION);
        InterfaceC744940T3x interfaceC744940T3x = this.LJ;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        eventMapBuilderNewBuilder.appendParam("fps", String.valueOf(interfaceC744940T3x.LJIIZILJ()));
        C745140T4r c745140T4r = this.LJI;
        if (c745140T4r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
            c745140T4r = null;
        }
        eventMapBuilderNewBuilder.appendParam("publish_id", c745140T4r.LIZ);
        PublishModel publishModel = this.LJII;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_edit_upload", C744960T3z.LIZ(publishModel.isEditPrePublish()));
        eventMapBuilderNewBuilder.appendParam("is_hd_setting", C0TA7.LIZ());
        if (z3) {
            str2 = "homepage_follow";
        } else {
            str2 = "video_post_page";
        }
        eventMapBuilderNewBuilder.appendParam("current_page", str2);
        if (th != null) {
            string = th.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("fail_info", string);
        InterfaceC744940T3x interfaceC744940T3x2 = this.LJ;
        if (interfaceC744940T3x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x2 = null;
        }
        String selectedFrom = interfaceC744940T3x2.LJJIFFI().getSelectedFrom();
        if (selectedFrom == null) {
            selectedFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("music_selected_from", selectedFrom);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJ;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        MobUtilsKt.LJI(eventMapBuilderNewBuilder, interfaceC744940T3x3);
        if (z2) {
            eventMapBuilderNewBuilder.appendParam("error_code", -66666);
        } else if (th instanceof SynthetiseException) {
            eventMapBuilderNewBuilder.appendParam("error_code", String.valueOf(((SynthetiseException) th).getCode()));
        }
        PublishModel publishModel2 = this.LJII;
        if (publishModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel2 = null;
        }
        int publishType = publishModel2.getPublishType();
        if (publishType == 0 || publishType == 7) {
            if (synthetiseResult != null && synthetiseResult.compileLevel == NLECompileLevel.NLECompileLevelUploadDirectly.ordinal()) {
                InterfaceC744940T3x interfaceC744940T3x4 = this.LJ;
                if (interfaceC744940T3x4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                    interfaceC744940T3x4 = null;
                }
                strUo = interfaceC744940T3x4.LJJIII();
            } else {
                InterfaceC744940T3x interfaceC744940T3x5 = this.LJ;
                if (interfaceC744940T3x5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                    interfaceC744940T3x5 = null;
                }
                strUo = interfaceC744940T3x5.Uo();
            }
            int codecType = -1;
            long duration = -1;
            if (FileUtils.LIZJ(strUo)) {
                length = new File(strUo).length();
                if (synthetiseResult != null && synthetiseResult.outputVideoFileInfo != null) {
                    VideoFileInfo videoFileInfo2 = synthetiseResult.outputVideoFileInfo;
                    Intrinsics.checkNotNull(videoFileInfo2);
                    bitrate = videoFileInfo2.getBitrate();
                    VideoFileInfo videoFileInfo3 = synthetiseResult.outputVideoFileInfo;
                    Intrinsics.checkNotNull(videoFileInfo3);
                    resolution = videoFileInfo3.getResolution();
                    VideoFileInfo videoFileInfo4 = synthetiseResult.outputVideoFileInfo;
                    Intrinsics.checkNotNull(videoFileInfo4);
                    duration = videoFileInfo4.getDuration();
                    VideoFileInfo videoFileInfo5 = synthetiseResult.outputVideoFileInfo;
                    Intrinsics.checkNotNull(videoFileInfo5);
                    codecType = videoFileInfo5.getCodecType();
                    VideoFileInfo videoFileInfo6 = synthetiseResult.outputVideoFileInfo;
                    Intrinsics.checkNotNull(videoFileInfo6);
                    keyFrameCount = videoFileInfo6.getKeyFrameCount();
                } else {
                    VEUtils.VEVideoFileInfo videoFileInfo7 = VEUtils.getVideoFileInfo(strUo);
                    if (videoFileInfo7 == null) {
                        bitrate = 0;
                    } else {
                        bitrate = videoFileInfo7.bitrate;
                    }
                    keyFrameCount = -1;
                }
            } else {
                length = 0;
                keyFrameCount = -1;
                bitrate = 0;
            }
            InterfaceC744940T3x interfaceC744940T3x6 = this.LJ;
            if (interfaceC744940T3x6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x6 = null;
            }
            if (interfaceC744940T3x6.rk()) {
                str3 = "hardcoding";
            } else {
                str3 = "softcoding";
            }
            eventMapBuilderNewBuilder.appendParam("compose_coding", str3);
            eventMapBuilderNewBuilder.appendParam("file_bitrate", bitrate);
            eventMapBuilderNewBuilder = eventMapBuilderNewBuilder;
            eventMapBuilderNewBuilder.appendParam("resolution", resolution);
            eventMapBuilderNewBuilder.appendParam("file_duration_ms", duration);
            eventMapBuilderNewBuilder.appendParam("codec_type", codecType);
            eventMapBuilderNewBuilder.appendParam("gop", keyFrameCount);
            Locale locale = Locale.US;
            long j = 1024;
            String str4 = String.format(locale, "%d", Arrays.copyOf(new Object[]{Long.valueOf(length / j)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            eventMapBuilderNewBuilder.appendParam("file_size", str4);
            InterfaceC744940T3x interfaceC744940T3x7 = this.LJ;
            if (interfaceC744940T3x7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x7 = null;
            }
            if (FileUtils.LIZJ(interfaceC744940T3x7.hn())) {
                InterfaceC744940T3x interfaceC744940T3x8 = this.LJ;
                if (interfaceC744940T3x8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                    interfaceC744940T3x8 = null;
                }
                length += new File(interfaceC744940T3x8.hn()).length();
            }
            InterfaceC744940T3x interfaceC744940T3x9 = this.LJ;
            if (interfaceC744940T3x9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x9 = null;
            }
            if (FileUtils.LIZJ(interfaceC744940T3x9.Bo())) {
                InterfaceC744940T3x interfaceC744940T3x10 = this.LJ;
                if (interfaceC744940T3x10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                    interfaceC744940T3x10 = null;
                }
                length += new File(interfaceC744940T3x10.Bo()).length();
            }
            PublishModel publishModel3 = this.LJII;
            if (publishModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishModel");
                publishModel3 = null;
            }
            PublishDiskMonitor.LJ(length, publishModel3.getCreationId());
            C745020T4f c745020T4f = PublishDiskMonitor.LIZ;
            if (c745020T4f != null && c745020T4f.LJII) {
                float f = c745020T4f.LIZJ;
                C745010T4e c745010T4e = new C745010T4e(f, f - c745020T4f.LJ, c745020T4f.toString());
                eventMapBuilderNewBuilder.appendParam("init_available_size_mb", (int) c745010T4e.LIZ);
                eventMapBuilderNewBuilder.appendParam("max_publish_usage_mb", (int) c745010T4e.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("available_size_detail", c745010T4e.LIZJ);
            }
            if (synthetiseResult != null) {
                C744990T4c.LIZLLL(eventMapBuilderNewBuilder, synthetiseResult);
            }
            InterfaceC744940T3x interfaceC744940T3x11 = this.LJ;
            if (interfaceC744940T3x11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x11 = null;
            }
            SynthesisSettingsResolverKt.LIZ(eventMapBuilderNewBuilder, interfaceC744940T3x11);
            InterfaceC744940T3x interfaceC744940T3x12 = this.LJ;
            if (interfaceC744940T3x12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x12 = null;
            }
            eventMapBuilderNewBuilder.appendParam("creation_id", interfaceC744940T3x12.getEditContextModel().getCreationId());
            InterfaceC744940T3x interfaceC744940T3x13 = this.LJ;
            if (interfaceC744940T3x13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x13 = null;
            }
            eventMapBuilderNewBuilder.appendParam("filter_id_list", VideoPublishEditModel.translateNullFilter(interfaceC744940T3x13.Lr()));
            InterfaceC744940T3x interfaceC744940T3x14 = this.LJ;
            if (interfaceC744940T3x14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x14 = null;
            }
            eventMapBuilderNewBuilder.appendParam("effect_list", interfaceC744940T3x14.pf());
            InterfaceC744940T3x interfaceC744940T3x15 = this.LJ;
            if (interfaceC744940T3x15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x15 = null;
            }
            eventMapBuilderNewBuilder.appendParam("info_sticker_list", interfaceC744940T3x15.getInfoStickerList());
            InterfaceC744940T3x interfaceC744940T3x16 = this.LJ;
            if (interfaceC744940T3x16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x16 = null;
            }
            eventMapBuilderNewBuilder.appendParam("is_save", Boolean.valueOf(interfaceC744940T3x16.wj()));
            InterfaceC744940T3x interfaceC744940T3x17 = this.LJ;
            if (interfaceC744940T3x17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x17 = null;
            }
            eventMapBuilderNewBuilder.appendParam("shoot_way", interfaceC744940T3x17.getEditReportModel().getShootWay());
            InterfaceC744940T3x interfaceC744940T3x18 = this.LJ;
            if (interfaceC744940T3x18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x18 = null;
            }
            eventMapBuilderNewBuilder.appendParam("prop_list", interfaceC744940T3x18.LJIIJJI());
            InterfaceC744940T3x interfaceC744940T3x19 = this.LJ;
            if (interfaceC744940T3x19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x19 = null;
            }
            eventMapBuilderNewBuilder.appendParam("beautify_used", interfaceC744940T3x19.getBeautyModel().getUseBeauty());
            eventMapBuilderNewBuilder.appendParam("beautify_info", BeautyInfoBuriedPoint.LJFF());
            C744990T4c.LIZIZ(eventMapBuilderNewBuilder);
            StringBuilder sb5 = StringBuilderCache.get();
            InterfaceC744940T3x interfaceC744940T3x20 = this.LJ;
            if (interfaceC744940T3x20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x20 = null;
            }
            sb5.append(interfaceC744940T3x20.lf());
            sb5.append('*');
            InterfaceC744940T3x interfaceC744940T3x21 = this.LJ;
            if (interfaceC744940T3x21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x21 = null;
            }
            sb5.append(interfaceC744940T3x21.LJIIIZ());
            eventMapBuilderNewBuilder.appendParam("watermark_resolution", StringBuilderCache.release(sb5));
            InterfaceC744940T3x interfaceC744940T3x22 = this.LJ;
            if (interfaceC744940T3x22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x22 = null;
            }
            eventMapBuilderNewBuilder.appendParam("content_type", interfaceC744940T3x22.getContentType());
            InterfaceC744940T3x interfaceC744940T3x23 = this.LJ;
            if (interfaceC744940T3x23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x23 = null;
            }
            eventMapBuilderNewBuilder.appendParam("is_hd_video", SynthesisSettingsResolverKt.LJFF(interfaceC744940T3x23));
            InterfaceC744940T3x interfaceC744940T3x24 = this.LJ;
            if (interfaceC744940T3x24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x24 = null;
            }
            eventMapBuilderNewBuilder.appendParam("content_source", interfaceC744940T3x24.getContentSource());
            InterfaceC744940T3x dataProvider = this.LJ;
            if (dataProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                dataProvider = null;
            }
            Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
            C744910T3u.LIZ(eventMapBuilderNewBuilder, dataProvider);
            if (synthetiseResult != null && (videoFileInfo = synthetiseResult.outputVideoFileInfo) != null) {
                eventMapBuilderNewBuilder.appendParam("compose_fps", String.valueOf(videoFileInfo.getFps()));
                eventMapBuilderNewBuilder.appendParam("compose_resolution", videoFileInfo.getResolution());
                eventMapBuilderNewBuilder.appendParam("compose_file_bitrate", videoFileInfo.getBitrate());
                if (FileUtils.LIZJ(synthetiseResult.outputFile)) {
                    String str5 = String.format(locale, "%d", Arrays.copyOf(new Object[]{Long.valueOf(new File(synthetiseResult.outputFile).length() / j)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    eventMapBuilderNewBuilder.appendParam("compose_file_size", str5);
                }
                eventMapBuilderNewBuilder.appendParam("compose_file_duration", String.valueOf(videoFileInfo.getDuration()));
                eventMapBuilderNewBuilder.appendParam("compose_bitrate", Float.valueOf(C0T4P.LIZ()));
            }
            InterfaceC744940T3x interfaceC744940T3x25 = this.LJ;
            if (interfaceC744940T3x25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x25 = null;
            }
            eventMapBuilderNewBuilder.appendParam("original_resolution", interfaceC744940T3x25.getOriginalResolution());
            InterfaceC744940T3x interfaceC744940T3x26 = this.LJ;
            if (interfaceC744940T3x26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x26 = null;
            }
            eventMapBuilderNewBuilder.appendParam("source_codec_type", interfaceC744940T3x26.ul());
        }
        InterfaceC744940T3x interfaceC744940T3x27 = this.LJ;
        if (interfaceC744940T3x27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x27 = null;
        }
        String creationId = interfaceC744940T3x27.getEditContextModel().getCreationId();
        if (creationId != null && (map = (Map) ((LinkedHashMap) C503870Jig.LIZ).get(creationId)) != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), value);
                }
            }
        }
        CreativeMonitorExperiment.LJII("video_compose_end", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.normal.CompileBusinessMonitor$onEnd$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
    }
}
