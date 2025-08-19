package com.ss.android.ugc.aweme.wavepublish.normal;

import X.AbstractC745160T4t;
import X.C0GHI;
import X.C0T40;
import X.C0T41;
import X.C0T42;
import X.C0T4B;
import X.C0T4S;
import X.C0T4Z;
import X.C0T5N;
import X.C0T6T;
import X.C0TA7;
import X.C0TEP;
import X.C1G59;
import X.C20049013Px;
import X.C2317371Fga;
import X.C704590Rde;
import X.C719710S4w;
import X.C744910T3u;
import X.C744950T3y;
import X.C744960T3z;
import X.C744990T4c;
import X.C745140T4r;
import X.C745170T4u;
import X.InterfaceC744920T3v;
import X.InterfaceC744940T3x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.nle.editor_jni.NLECompileLevel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.smartslice.UploadCachedLog;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class UploadBusinessMonitor extends C0T6T {
    public final Object LJ;
    public InterfaceC744940T3x LJFF;
    public C0T5N LJI;
    public C745140T4r LJII;
    public PublishModel LJIIIIZZ;
    public UploadAuthKeyConfig LJIIIZ;
    public C0T40 LJIIJ;
    public long LJIIJJI;

    public /* synthetic */ UploadBusinessMonitor() {
        this(PublishNodeTag.UPLOAD);
    }

    public UploadBusinessMonitor(Object obj) {
        super(obj, CollectionsKt__CollectionsJVMKt.listOf(PublishNodeTag.COMPILE));
        this.LJ = obj;
        this.LJIIJJI = -1L;
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        CreationData creationData;
        Object next;
        Object next2;
        VideoPublishEditModel videoPublishEditModel;
        Object next3;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            creationData = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0T40)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T40)) {
            next = null;
        }
        C0T40 c0t40 = (C0T40) next;
        this.LJIIJ = c0t40;
        if (C744990T4c.LIZJ(c0t40, this.LJ)) {
            return;
        }
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0T41) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0T41)) {
            next2 = null;
        }
        C0T41 c0t41 = (C0T41) next2;
        if (c0t41 != null) {
            videoPublishEditModel = c0t41.LIZ;
        } else {
            videoPublishEditModel = null;
        }
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof C744950T3y) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C744950T3y)) {
            next3 = null;
        }
        C744950T3y c744950T3y = (C744950T3y) next3;
        if (c744950T3y != null) {
            creationData = c744950T3y.LIZ;
        }
        this.LJFF = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
        Iterator<T> it4 = args.LIZ.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next4 = it4.next();
            if (next4 instanceof PublishModel) {
                if (next4 != null) {
                    this.LJIIIIZZ = (PublishModel) next4;
                    Iterator<T> it5 = args.LIZ.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        Object next5 = it5.next();
                        if (next5 instanceof C0T5N) {
                            if (next5 != null) {
                                this.LJI = (C0T5N) next5;
                                Iterator<T> it6 = args.LIZ.iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        break;
                                    }
                                    Object next6 = it6.next();
                                    if (next6 instanceof C745140T4r) {
                                        if (next6 != null) {
                                            this.LJII = (C745140T4r) next6;
                                            Iterator<T> it7 = args.LIZ.iterator();
                                            while (true) {
                                                if (!it7.hasNext()) {
                                                    break;
                                                }
                                                Object next7 = it7.next();
                                                if (next7 instanceof UploadAuthKeyConfig) {
                                                    if (next7 != null) {
                                                        this.LJIIIZ = (UploadAuthKeyConfig) next7;
                                                        this.LJIIJJI = System.currentTimeMillis();
                                                        CreativeMonitorExperiment.LJII("video_publish_start", new ALambdaS902S0100000_18(this, 944));
                                                        return;
                                                    }
                                                }
                                            }
                                            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig");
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
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
        if (this.LJI == null) {
            return;
        }
        if (cause instanceof C745170T4u) {
            waveException = ((C745170T4u) cause).LIZ;
        } else {
            waveException = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode:");
        if (waveException != null) {
            numValueOf = Integer.valueOf(waveException.getCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        String strRelease = StringBuilderCache.release(sb);
        C0T5N c0t5n = this.LJI;
        if (c0t5n == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
            c0t5n = null;
        }
        boolean z = c0t5n.LIZ;
        UploadAuthKeyConfig uploadAuthKeyConfig = this.LJIIIZ;
        if (uploadAuthKeyConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authKeyConfig");
            uploadAuthKeyConfig = null;
        }
        LJFF(false, strRelease, "-39993", z, uploadAuthKeyConfig, i, null);
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.LJI == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode:");
        sb.append(error.getCode());
        String strRelease = StringBuilderCache.release(sb);
        String strValueOf = String.valueOf(error.getCode());
        C0T5N c0t5n = this.LJI;
        if (c0t5n == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
            c0t5n = null;
        }
        boolean z = c0t5n.LIZ;
        UploadAuthKeyConfig uploadAuthKeyConfig = this.LJIIIZ;
        if (uploadAuthKeyConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authKeyConfig");
            uploadAuthKeyConfig = null;
        }
        LJFF(false, strRelease, strValueOf, z, uploadAuthKeyConfig, i, null);
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        if (C744990T4c.LIZJ(this.LJIIJ, this.LJ)) {
            return;
        }
        UploadAuthKeyConfig uploadAuthKeyConfig = null;
        if (obj instanceof C0T4Z) {
            C0T5N c0t5n = this.LJI;
            if (c0t5n == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
                c0t5n = null;
            }
            boolean z2 = c0t5n.LIZ;
            UploadAuthKeyConfig uploadAuthKeyConfig2 = this.LJIIIZ;
            if (uploadAuthKeyConfig2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authKeyConfig");
            } else {
                uploadAuthKeyConfig = uploadAuthKeyConfig2;
            }
            LJFF(true, "", "", z2, uploadAuthKeyConfig, i, ((C0T4Z) obj).LIZIZ);
            return;
        }
        C0T5N c0t5n2 = this.LJI;
        if (c0t5n2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
            c0t5n2 = null;
        }
        boolean z3 = c0t5n2.LIZ;
        UploadAuthKeyConfig uploadAuthKeyConfig3 = this.LJIIIZ;
        if (uploadAuthKeyConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authKeyConfig");
        } else {
            uploadAuthKeyConfig = uploadAuthKeyConfig3;
        }
        LJFF(true, "", "", z3, uploadAuthKeyConfig, i, null);
    }

    public final void LJFF(boolean z, String str, String str2, boolean z2, UploadAuthKeyConfig uploadAuthKeyConfig, int i, C0T4S c0t4s) {
        String str3;
        String str4;
        String str5;
        int i2;
        long j;
        SynthetiseResult synthetiseResult;
        long j2;
        int i3;
        long j3;
        String strUo;
        String str6;
        String str7;
        String str8;
        int bitrate;
        String str9;
        int fps;
        int i4;
        String resolution;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = UploadCachedLog.LIZ;
        ((Keva) lazy.getValue()).storeLong("upload_finish_timestamp", jCurrentTimeMillis);
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str10 = "0";
        if (!z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("status", str3);
        eventMapBuilderNewBuilder.appendParam("fail_info", str);
        if (!C704590Rde.LIZIZ()) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("record_code_type", str4);
        if (!C704590Rde.LIZJ()) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("compose_code_type", str5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C704590Rde.LJIIIIZZ());
        String str11 = "";
        sb.append("");
        eventMapBuilderNewBuilder.appendParam("bite_rate", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C704590Rde.LJIIIZ());
        sb2.append("");
        eventMapBuilderNewBuilder.appendParam("video_quality", StringBuilderCache.release(sb2));
        eventMapBuilderNewBuilder.appendParam("_perf_monitor", ProfileManager.VERSION);
        C744990T4c.LIZIZ(eventMapBuilderNewBuilder);
        StringBuilder sb3 = StringBuilderCache.get();
        InterfaceC744940T3x interfaceC744940T3x = this.LJFF;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        sb3.append(interfaceC744940T3x.LJIIZILJ());
        sb3.append("");
        eventMapBuilderNewBuilder.appendParam("fps", StringBuilderCache.release(sb3));
        eventMapBuilderNewBuilder.appendParam("is_hd_setting", C0TA7.LIZ());
        InterfaceC744940T3x interfaceC744940T3x2 = this.LJFF;
        if (interfaceC744940T3x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("content_type", interfaceC744940T3x2.getContentType());
        C745140T4r c745140T4r = this.LJII;
        if (c745140T4r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
            c745140T4r = null;
        }
        eventMapBuilderNewBuilder.appendParam("publish_id", c745140T4r.LIZ);
        PublishModel publishModel = this.LJIIIIZZ;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_edit_upload", C744960T3z.LIZ(publishModel.isEditPrePublish()));
        C2317371Fga.LJIILLIIL.getClass();
        eventMapBuilderNewBuilder.appendParam("internet_speed", C20049013Px.LIZLLL());
        long j4 = -1;
        eventMapBuilderNewBuilder.appendParam("last_upload_speed", UploadCachedLog.LIZIZ(-1L));
        if (c0t4s != null) {
            i2 = c0t4s.LJFF;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("adapt_chunk_size", i2);
        if (c0t4s != null) {
            j = c0t4s.LJI;
        } else {
            j = -1;
        }
        eventMapBuilderNewBuilder.appendParam("edit_upload_duration", j);
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJFF;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("content_source", interfaceC744940T3x3.getContentSource());
        if (uploadAuthKeyConfig != null) {
            UploadVideoConfig uploadVideoConfig = uploadAuthKeyConfig.a;
            if (uploadVideoConfig != null) {
                eventMapBuilderNewBuilder.appendParam("video_https_type", uploadVideoConfig.g);
            }
            UploadImageConfig uploadImageConfig = uploadAuthKeyConfig.c;
            if (uploadImageConfig != null) {
                eventMapBuilderNewBuilder.appendParam("image_https_type", uploadImageConfig.k);
            }
            UploadImageConfig uploadImageConfig2 = uploadAuthKeyConfig.d;
            if (uploadImageConfig2 != null) {
                eventMapBuilderNewBuilder.appendParam("frame_https_type", uploadImageConfig2.k);
            }
        }
        long jLIZ = UploadCachedLog.LIZ();
        if (jLIZ != -1) {
            j4 = (this.LJIIJJI - jLIZ) / 1000;
        }
        eventMapBuilderNewBuilder.appendParam("last_time_diff", j4);
        eventMapBuilderNewBuilder.appendParam("origin_upload_dur_ms", i);
        C2317371Fga.LJIILLIIL.getClass();
        eventMapBuilderNewBuilder.appendParam("download_internet_speed_kbps", C20049013Px.LIZLLL());
        Object obj = ((LinkedHashMap) this.LIZIZ).get(PublishNodeTag.COMPILE);
        if (obj instanceof SynthetiseResult) {
            synthetiseResult = (SynthetiseResult) obj;
            if (synthetiseResult != null) {
                eventMapBuilderNewBuilder.appendParam("synthetic_dur_ms", synthetiseResult.getSyntheticEndMs() - synthetiseResult.getSyntheticStartMs());
                eventMapBuilderNewBuilder.appendParam("before_compile_cost_ms", synthetiseResult.getBeforeCompileMs() - synthetiseResult.getSyntheticStartMs());
                eventMapBuilderNewBuilder.appendParam("use_smart_compile", synthetiseResult.useSmartCompile ? 1 : 0);
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C744990T4c.LIZLLL(eventMapBuilderNewBuilder, synthetiseResult);
            }
        } else {
            synthetiseResult = null;
        }
        if (c0t4s != null) {
            j2 = c0t4s.LIZIZ;
        } else {
            j2 = -1;
        }
        eventMapBuilderNewBuilder.appendParam("upload_wait_time_ms", j2);
        if (c0t4s != null) {
            i3 = (int) c0t4s.LIZ;
        } else {
            i3 = -1;
        }
        int i5 = i - i3;
        eventMapBuilderNewBuilder.appendParam("duration", i5);
        if (i5 == 0) {
            C1G59.LJIILIIL(C0GHI.LIZIZ, "UploadBusinessMonitor onEnd durationMs is 0. WTF");
            i5 = UserPublishActiveness.INVALID_VALUE;
        }
        if (c0t4s != null) {
            j3 = c0t4s.LJ;
        } else {
            j3 = -1;
        }
        long j5 = 1000;
        long j6 = (j3 * j5) / i5;
        Locale locale = Locale.US;
        String str12 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(j6 / 1024.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
        eventMapBuilderNewBuilder.appendParam("upload_speed", str12);
        ((Keva) lazy.getValue()).storeLong("upload_speed", j6 / j5);
        if (!z) {
            eventMapBuilderNewBuilder.appendParam("error_code", str2);
        }
        if (synthetiseResult != null && synthetiseResult.compileLevel == NLECompileLevel.NLECompileLevelUploadDirectly.ordinal()) {
            InterfaceC744940T3x interfaceC744940T3x4 = this.LJFF;
            if (interfaceC744940T3x4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x4 = null;
            }
            strUo = interfaceC744940T3x4.LJJIII();
        } else {
            InterfaceC744940T3x interfaceC744940T3x5 = this.LJFF;
            if (interfaceC744940T3x5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x5 = null;
            }
            strUo = interfaceC744940T3x5.Uo();
        }
        VideoFileInfo videoFileInfoLIZ = C0T4B.LIZ(strUo);
        if (FileUtils.LIZJ(strUo)) {
            str6 = String.format(locale, "%d", Arrays.copyOf(new Object[]{Long.valueOf(new File(strUo).length() / 1024)}, 1));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
        } else {
            str6 = null;
        }
        InterfaceC744940T3x interfaceC744940T3x6 = this.LJFF;
        if (interfaceC744940T3x6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", interfaceC744940T3x6.getEditContextModel().getCreationId());
        InterfaceC744940T3x interfaceC744940T3x7 = this.LJFF;
        if (interfaceC744940T3x7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x7 = null;
        }
        eventMapBuilderNewBuilder.appendParam("filter_id_list", VideoPublishEditModel.translateNullFilter(interfaceC744940T3x7.Lr()));
        InterfaceC744940T3x interfaceC744940T3x8 = this.LJFF;
        if (interfaceC744940T3x8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x8 = null;
        }
        eventMapBuilderNewBuilder.appendParam("prop_list", interfaceC744940T3x8.LJIIJJI());
        if (!z2) {
            str7 = "0";
        } else {
            str7 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_click_publish", str7);
        InterfaceC744940T3x interfaceC744940T3x9 = this.LJFF;
        if (interfaceC744940T3x9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x9 = null;
        }
        eventMapBuilderNewBuilder.appendParam("effect_list", interfaceC744940T3x9.pf());
        InterfaceC744940T3x interfaceC744940T3x10 = this.LJFF;
        if (interfaceC744940T3x10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x10 = null;
        }
        eventMapBuilderNewBuilder.appendParam("info_sticker_list", interfaceC744940T3x10.getInfoStickerList());
        InterfaceC744940T3x interfaceC744940T3x11 = this.LJFF;
        if (interfaceC744940T3x11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x11 = null;
        }
        if (interfaceC744940T3x11.Vm().getFilter() == 0) {
            str8 = "0";
        } else {
            str8 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("video_edit_page_filter", str8);
        if (videoFileInfoLIZ != null) {
            bitrate = videoFileInfoLIZ.getBitrate();
        } else {
            bitrate = 0;
        }
        eventMapBuilderNewBuilder.appendParam("file_bitrate", bitrate);
        InterfaceC744940T3x interfaceC744940T3x12 = this.LJFF;
        if (interfaceC744940T3x12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x12 = null;
        }
        if (interfaceC744940T3x12.rk()) {
            str9 = "hardcoding";
        } else {
            str9 = "softcoding";
        }
        eventMapBuilderNewBuilder.appendParam("compose_coding", str9);
        InterfaceC744940T3x interfaceC744940T3x13 = this.LJFF;
        if (interfaceC744940T3x13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x13 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_open_foreground", interfaceC744940T3x13.Gi() ? 1 : 0);
        InterfaceC744940T3x interfaceC744940T3x14 = this.LJFF;
        if (interfaceC744940T3x14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x14 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_background_publish", interfaceC744940T3x14.yo() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("file_size", str6);
        if (videoFileInfoLIZ != null && (resolution = videoFileInfoLIZ.getResolution()) != null) {
            str11 = resolution;
        }
        eventMapBuilderNewBuilder.appendParam("resolution", str11);
        InterfaceC744940T3x interfaceC744940T3x15 = this.LJFF;
        if (interfaceC744940T3x15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x15 = null;
        }
        eventMapBuilderNewBuilder.appendParam("beautify_used", interfaceC744940T3x15.getBeautyModel().getUseBeauty());
        eventMapBuilderNewBuilder.appendParam("beautify_info", BeautyInfoBuriedPoint.LJFF());
        InterfaceC744940T3x interfaceC744940T3x16 = this.LJFF;
        if (interfaceC744940T3x16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x16 = null;
        }
        eventMapBuilderNewBuilder.appendParam("upload_probe_speed", interfaceC744940T3x16.wr().getSpeed());
        if (videoFileInfoLIZ != null) {
            fps = videoFileInfoLIZ.getFps();
        } else {
            fps = 0;
        }
        eventMapBuilderNewBuilder.appendParam("file_fps", fps);
        InterfaceC744940T3x interfaceC744940T3x17 = this.LJFF;
        if (interfaceC744940T3x17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x17 = null;
        }
        if (!interfaceC744940T3x17.fl() && interfaceC744940T3x17.Ij() == null && !Lists.notEmpty(interfaceC744940T3x17.fk()) && interfaceC744940T3x17.Vm().getFilter() == 0 && !interfaceC744940T3x17.Un()) {
            i4 = 0;
        } else {
            i4 = 1;
        }
        eventMapBuilderNewBuilder.appendParam("is_filter", i4);
        InterfaceC744940T3x interfaceC744940T3x18 = this.LJFF;
        if (interfaceC744940T3x18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x18 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_multi_video", !interfaceC744940T3x18.lj() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("sw_conf_preset", -1);
        InterfaceC744940T3x interfaceC744940T3x19 = this.LJFF;
        if (interfaceC744940T3x19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x19 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_hd_video", SynthesisSettingsResolverKt.LJFF(interfaceC744940T3x19));
        eventMapBuilderNewBuilder.appendParam("sw_conf_crf", -1);
        InterfaceC744940T3x interfaceC744940T3x20 = this.LJFF;
        if (interfaceC744940T3x20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x20 = null;
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        interfaceC744940T3x20.ym(eventMapBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x21 = this.LJFF;
        if (interfaceC744940T3x21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x21 = null;
        }
        interfaceC744940T3x21.op(eventMapBuilderNewBuilder);
        InterfaceC744940T3x interfaceC744940T3x22 = this.LJFF;
        if (interfaceC744940T3x22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x22 = null;
        }
        int iLJIIIZ = C719710S4w.LJIIIZ(interfaceC744940T3x22);
        eventMapBuilderNewBuilder.appendParam("recode_reason", iLJIIIZ);
        if (iLJIIIZ != 0) {
            str10 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_reencode", str10);
        InterfaceC744940T3x interfaceC744940T3x23 = this.LJFF;
        if (interfaceC744940T3x23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x23 = null;
        }
        eventMapBuilderNewBuilder.appendParam("original_resolution", interfaceC744940T3x23.getOriginalResolution());
        InterfaceC744940T3x interfaceC744940T3x24 = this.LJFF;
        if (interfaceC744940T3x24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x24 = null;
        }
        eventMapBuilderNewBuilder.appendParam("source_codec_type", interfaceC744940T3x24.ul());
        InterfaceC744940T3x interfaceC744940T3x25 = this.LJFF;
        if (interfaceC744940T3x25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x25 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_disk_resume_upload", C744960T3z.LIZ(interfaceC744940T3x25.uq()));
        InterfaceC744940T3x interfaceC744940T3x26 = this.LJFF;
        if (interfaceC744940T3x26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x26 = null;
        }
        InterfaceC744920T3v interfaceC744920T3vLi = interfaceC744940T3x26.Li();
        if (interfaceC744920T3vLi != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(interfaceC744920T3vLi.LJJIIJ());
            sb4.append('*');
            sb4.append(interfaceC744920T3vLi.LJJIIJZLJL());
            eventMapBuilderNewBuilder.appendParam("src_resolution", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(interfaceC744920T3vLi.LJJIIJ());
            sb5.append('*');
            sb5.append(interfaceC744920T3vLi.LJJIIJZLJL());
            eventMapBuilderNewBuilder.appendParam("pre_resolution", StringBuilderCache.release(sb5));
            eventMapBuilderNewBuilder.appendParam("src_fps", interfaceC744920T3vLi.fps());
            eventMapBuilderNewBuilder.appendParam("pre_fps", interfaceC744920T3vLi.fps());
            eventMapBuilderNewBuilder.appendParam("src_bitrate", interfaceC744920T3vLi.LJJIIZI());
            eventMapBuilderNewBuilder.appendParam("src_duration", interfaceC744920T3vLi.LJJIIZ());
        }
        InterfaceC744940T3x interfaceC744940T3x27 = this.LJFF;
        if (interfaceC744940T3x27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x27 = null;
        }
        MobUtilsKt.LJI(eventMapBuilderNewBuilder, interfaceC744940T3x27);
        InterfaceC744940T3x interfaceC744940T3x28 = this.LJFF;
        if (interfaceC744940T3x28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x28 = null;
        }
        C744910T3u.LIZ(eventMapBuilderNewBuilder, interfaceC744940T3x28);
        CreativeMonitorExperiment.LJII("video_publish_end", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.normal.UploadBusinessMonitor$onEnd$3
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
