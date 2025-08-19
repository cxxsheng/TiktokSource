package com.ss.android.ugc.aweme.ml.video.channel.utils;

import X.C13KR;
import X.C13S7;
import X.C13S9;
import X.C1699130uCy;
import X.C1HGI;
import X.C21331418Td;
import X.C2203141B4j;
import X.C2226908hE;
import X.C2227308hI;
import X.C942350aWM;
import X.InterfaceC1892800zFL;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PreloadSetting;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes42.dex */
public final class CardUIUtilsKt {
    public static final String LIZIZ(Aweme aweme) {
        long diggCount;
        AwemeStatistics statistics;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        return C1HGI.LIZIZ(diggCount);
    }

    public static final void LJFF(C13KR aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        UrlModel urlModelLJIILIIL = aweme.LJIILIIL();
        if (urlModelLJIILIIL != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJIILIIL));
            lightenImageRequestBuilderLoad.callerId("ml_video_channel");
            lightenImageRequestBuilderLoad.loadBitmap();
        }
    }

    public static final boolean LIZLLL(Aweme aweme) {
        String str;
        ChanFeedVideoStruct chanFeedVideoStruct;
        if (aweme == null || (chanFeedVideoStruct = aweme.chanFeedVideo) == null || (str = chanFeedVideoStruct.source) == null) {
            str = "";
        }
        if ((Intrinsics.areEqual(str, "") || Intrinsics.areEqual(str, "sort")) && !C942350aWM.LJ(aweme)) {
            return true;
        }
        return false;
    }

    public static final void LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (MLChannelCacheCategoryOpt.LIZ().LJJIFFI() && MLChannelCacheCategoryOpt.LIZ().LJJII()) {
            return;
        }
        C13S7.LJIIL(aweme, PreloadSetting.LIZ().LJIIZILJ() * 1024, C13S9.LIZIZ, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
    
        if (r3 != null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.TitleOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1d
            if (r3 == 0) goto L1d
            java.lang.String r0 = r3.itemTitle
            if (r0 == 0) goto L1d
            int r0 = r0.length()
            if (r0 <= 0) goto L1d
            java.lang.String r1 = r3.itemTitle
        L1c:
            return r1
        L1d:
            r2 = 0
            if (r3 == 0) goto L35
            com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r3.chanFeedVideo
            if (r0 == 0) goto L30
            java.lang.String r1 = r0.desc
            if (r1 == 0) goto L2e
            int r0 = r1.length()
            if (r0 != 0) goto L1c
        L2e:
            if (r3 == 0) goto L35
        L30:
            java.lang.String r1 = r3.getDesc()
            return r1
        L35:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public static final String LIZ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        boolean z;
        String strLJIIIZ;
        MixStruct mixInfo;
        String str;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct;
        if (aweme != null) {
            lVideoBriefStruct = aweme.lvideoBrief;
        } else {
            lVideoBriefStruct = null;
        }
        if (lVideoBriefStruct != null) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z) {
            if (aweme == null || (lVideoBriefStruct2 = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct2.albumInfo) == null || (strLJIIIZ = albumInfoStruct.title) == null) {
                return "";
            }
        } else {
            if (C1699130uCy.LJ(aweme) && CompilationDistributionStyleExperiment.LIZ()) {
                Context context = UGFileUtilsKt.getContext();
                Object[] objArr = new Object[1];
                if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && (str = mixInfo.mixName) != null) {
                    str2 = str;
                }
                objArr[0] = str2;
                String string = context.getString(R.string.__res_0x7f115dbc, objArr);
                Intrinsics.checkNotNull(string);
                return string;
            }
            strLJIIIZ = LJIIIZ(aweme);
            if (strLJIIIZ == null) {
                return "";
            }
        }
        return strLJIIIZ;
    }

    public static final void LJ(String str) {
        final String str2;
        String str3 = "";
        try {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
            lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
            lightenImageRequestBuilderLoad.LJJJJI = "ml_first_feed_cache";
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            lightenImageRequestBuilderLoad.LJJJJJ = new InterfaceC1892800zFL(str2) { // from class: X.0zG9
                public final String LIZ;
                public long LIZIZ;
                public final String LIZJ;

                @Override // X.InterfaceC1892800zFL
                public final void onRequestCancellation(String str4) {
                }

                @Override // X.InterfaceC1892800zFL
                public final void onUltimateProducerReached(String str4, String str5, boolean z) {
                }

                {
                    Intrinsics.checkNotNullParameter(str2, "uriString");
                    this.LIZ = str2;
                    this.LIZJ = "3";
                }

                @Override // X.InterfaceC1892800zFL
                public final void onRequestSuccess(Uri uri, C1892360zEd c1892360zEd, String str4, boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("down success, is_cache_aid_type :");
                    sb.append(this.LIZJ);
                    sb.append(",\n ");
                    sb.append(this.LIZ);
                    sb.append(",\n ");
                    sb.append(str4);
                    sb.append(", \n ");
                    sb.append(z);
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                    C2203141B4j.LIZJ(uri, true, System.currentTimeMillis() - this.LIZIZ, null, this.LIZJ, C21331418Td.LJ(), null, null, null, null, 968);
                }

                @Override // X.InterfaceC1892800zFL
                public final void onRequestStart(Uri uri, C1892360zEd c1892360zEd, Object obj, String str4, boolean z) {
                    this.LIZIZ = System.currentTimeMillis();
                }

                @Override // X.InterfaceC1892800zFL
                public final void onRequestFailure(Uri uri, C1892360zEd c1892360zEd, String str4, Throwable th, boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("down fail, is_cache_aid_type :");
                    sb.append(this.LIZJ);
                    sb.append(",\n ");
                    sb.append(this.LIZ);
                    sb.append(",\n ");
                    sb.append(str4);
                    sb.append(", \n ");
                    sb.append(z);
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                    C2203141B4j.LIZJ(uri, false, System.currentTimeMillis() - this.LIZIZ, th, this.LIZJ, C21331418Td.LJ(), null, null, null, null, 960);
                }
            };
            lightenImageRequestBuilderLoad.loadBitmap();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ut.car11", "lauappprecovli", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预加载 preloadCoverToBitmap, error, ");
            sb.append(th);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            if (str != null) {
                str3 = str;
            }
            try {
                C2203141B4j.LIZJ(Uri.parse(str3), false, -100L, null, "31", C21331418Td.LJ(), null, null, null, null, 968);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.vi.cha1.ut.car11", "lauappprecovli", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, com.bytedance.common.profilesdk.ProfileManager.VERSION) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto L56
            r0 = 1
        Lf:
            r2 = 0
            if (r0 != 0) goto L2a
            X.1IEu r0 = X.C2384211IEu.LIZIZ
            boolean r0 = r0.LJIIIZ()
            if (r0 == 0) goto L49
            if (r3 == 0) goto L47
            com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r3.chanFeedVideo
            if (r0 == 0) goto L47
            java.lang.String r1 = r0.type
        L22:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L49
        L2a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 64
            r1.append(r0)
            if (r3 == 0) goto L3f
            com.ss.android.ugc.aweme.profile.model.User r0 = r3.getAuthor()
            if (r0 == 0) goto L3f
            java.lang.String r2 = r0.getNickname()
        L3f:
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L46:
            return r2
        L47:
            r1 = r2
            goto L22
        L49:
            if (r3 == 0) goto L46
            com.ss.android.ugc.aweme.profile.model.User r0 = r3.getAuthor()
            if (r0 == 0) goto L46
            java.lang.String r2 = r0.getNickname()
            return r2
        L56:
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public static final void LJI(List<String> list) {
        if (list != null && !list.isEmpty()) {
            if (MLChannelCacheCategoryOpt.LIZ().LJIIZILJ() == 1) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new CardUIUtilsKt$preloadCoverToBitmap$1$1((String) it.next(), null), 3, null);
                }
                return;
            }
            if (MLChannelCacheCategoryOpt.LIZ().LJIIZILJ() == 2) {
                for (final String str : list) {
                    Lego.INSTANCE.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt$preloadCoverToBitmap$2$task$1
                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                        public final /* synthetic */ Worker.Result doWork() {
                            return LegoTask.CC.$default$doWork(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Condition getCondition() {
                            return LegoTask.CC.$default$getCondition(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ int getPriority() {
                            return LegoTask.CC.$default$getPriority(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ResourceType getResourceType() {
                            return LegoTask.CC.$default$getResourceType(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ScheduleType getScheduleType() {
                            return LegoTask.CC.$default$getScheduleType(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ int getState() {
                            return LegoTask.CC.$default$getState(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Worker getWorker() {
                            LegoComponent.CC.$default$getWorker(this);
                            return this;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final String key() {
                            return "APP_Launch_jingxuan_MLFirstFeedCache_pic_preload_LegoTask";
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ ProcessType process() {
                            return ProcessType.MAIN;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ boolean serialExecute() {
                            return LegoTask.CC.$default$serialExecute(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final /* synthetic */ int targetProcess() {
                            return LegoComponent.CC.$default$targetProcess(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final /* synthetic */ TriggerType triggerType() {
                            return TriggerType.TASK_BOOT_FINISH;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final WorkType type() {
                            return WorkType.BACKGROUND;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("00,APP启动,图片预加载,BACKGROUND: ");
                            sb.append(C21331418Td.LJ());
                            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                            CardUIUtilsKt.LJ(str);
                        }
                    });
                }
                return;
            }
            if (MLChannelCacheCategoryOpt.LIZ().LJIIZILJ() == 3) {
                for (final String str2 : list) {
                    Lego.INSTANCE.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt$preloadCoverToBitmap$3$task$1
                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                        public final /* synthetic */ Worker.Result doWork() {
                            return LegoTask.CC.$default$doWork(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Condition getCondition() {
                            return LegoTask.CC.$default$getCondition(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ int getPriority() {
                            return LegoTask.CC.$default$getPriority(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ResourceType getResourceType() {
                            return LegoTask.CC.$default$getResourceType(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ScheduleType getScheduleType() {
                            return LegoTask.CC.$default$getScheduleType(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ int getState() {
                            return LegoTask.CC.$default$getState(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Worker getWorker() {
                            LegoComponent.CC.$default$getWorker(this);
                            return this;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final String key() {
                            return "APP_Launch_jingxuan_MLFirstFeedCache_pic_preload_LegoTask";
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ ProcessType process() {
                            return ProcessType.MAIN;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ boolean serialExecute() {
                            return LegoTask.CC.$default$serialExecute(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final /* synthetic */ int targetProcess() {
                            return LegoComponent.CC.$default$targetProcess(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final /* synthetic */ TriggerType triggerType() {
                            return TriggerType.TASK_BOOT_FINISH;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final WorkType type() {
                            return WorkType.SPARSE;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("00,APP启动,图片预加载, SPARSE: ");
                            sb.append(C21331418Td.LJ());
                            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                            CardUIUtilsKt.LJ(str2);
                        }
                    });
                }
            }
        }
    }

    public static final void LIZJ(UrlModel urlModel, final Aweme aweme) {
        Object objCreateFailure;
        C2226908hE c2226908hELIZ = C2227308hI.LIZ(urlModel);
        try {
            final Uri uri = Uri.parse(c2226908hELIZ.LIZIZ.get(0));
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("ml_first_feed_cache");
            Intrinsics.checkNotNull(uri);
            imageRequestBuilderNewBuilderWithSource.setRequestListener(new BaseRequestListener(uri, aweme) { // from class: X.0zG8
                public final Aweme LIZ;
                public final Uri LIZIZ;
                public final String LIZJ;
                public long LIZLLL;

                {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    this.LIZ = aweme;
                    this.LIZIZ = uri;
                    this.LIZJ = "2";
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                    String desc;
                    super.onRequestSuccess(imageRequest, str, z);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("down success, is_cache_aid_type :");
                    sb.append(this.LIZJ);
                    sb.append(", desc:");
                    Aweme aweme2 = this.LIZ;
                    if (aweme2 != null) {
                        desc = aweme2.getDesc();
                    } else {
                        desc = null;
                    }
                    sb.append(desc);
                    sb.append(",\n ");
                    sb.append(imageRequest);
                    sb.append(",\n ");
                    sb.append(str);
                    sb.append(", \n ");
                    sb.append(z);
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                    C2203141B4j.LIZJ(this.LIZIZ, true, System.currentTimeMillis() - this.LIZLLL, null, this.LIZJ, C21331418Td.LJ(), null, null, null, null, 968);
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
                    super.onRequestStart(imageRequest, obj, str, z);
                    this.LIZLLL = System.currentTimeMillis();
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                    String desc;
                    super.onRequestFailure(imageRequest, str, th, z);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("down fail, is_cache_aid_type :");
                    sb.append(this.LIZJ);
                    sb.append(", desc:");
                    Aweme aweme2 = this.LIZ;
                    if (aweme2 != null) {
                        desc = aweme2.getDesc();
                    } else {
                        desc = null;
                    }
                    sb.append(desc);
                    sb.append(",\n ");
                    sb.append(imageRequest);
                    sb.append(",\n ");
                    sb.append(str);
                    sb.append(", \n ");
                    sb.append(z);
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                    C2203141B4j.LIZJ(this.LIZIZ, false, System.currentTimeMillis() - this.LIZLLL, th, this.LIZJ, C21331418Td.LJ(), null, null, null, null, 960);
                }
            });
            ImagePipelineFactory.getInstance().getImagePipeline().prefetchToDiskCache(imageRequestBuilderNewBuilderWithSource.build(), null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ut.car11", "dowcacovnearc", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                String str = c2226908hELIZ.LIZIZ.get(0);
                if (str == null) {
                    str = "";
                }
                C2203141B4j.LIZJ(Uri.parse(str), false, -100L, null, "21", C21331418Td.LJ(), null, null, null, null, 968);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.vi.cha1.ut.car11", "dowcacovnearc", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }
}
