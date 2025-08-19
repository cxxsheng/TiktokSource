package com.ss.android.ugc.aweme.memories.serviceimpl;

import X.C1387700m6f;
import X.C1776050wD2;
import X.C2268221DjV;
import X.C2397761Imx;
import X.C529260KiX;
import X.C703540Rbx;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.StringAssetMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.memories.data.model.MemoriesThemeVideoComposeInfo;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideo;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoCount;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryVideoMinSlotCount;
import com.ss.android.ugc.aweme.memories.utils.IMusicDownloadHelper$MusicDownloadStatus;
import com.ss.android.ugc.aweme.memories.utils.MemoUtils;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.memories.utils.MusicDownloadHelperImpl;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoFileInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes24.dex */
public final class MemoriesThemeVideoServiceImpl implements IMemoriesThemeVideoService {
    public static final Mutex LJIIIIZZ = MutexKt.Mutex$default(false, 1, null);
    public static final AtomicBoolean LJIIIZ = new AtomicBoolean();
    public final ConcurrentHashMap<MemoriesThemeVideoServerInfo, MemoriesThemeVideoComposeInfo> LIZ = new ConcurrentHashMap<>();
    public final HashMap<MemoriesThemeVideoServerInfo, Mutex> LIZIZ = new HashMap<>();
    public final Map<MemoriesThemeVideoServerInfo, MutableSharedFlow<Float>> LIZJ = Collections.synchronizedMap(new HashMap());
    public final Map<MemoriesThemeVideoServerInfo, List<C703540Rbx>> LIZLLL = Collections.synchronizedMap(new HashMap(5));
    public final MusicDownloadHelperImpl LJ = new MusicDownloadHelperImpl();
    public final String LJFF;
    public final AtomicBoolean LJI;
    public final byte[] LJII;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl", f = "MemoriesThemeVideoServiceImpl.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {652, 152, 659, 168}, m = "queryMemoriesThemeVideo", n = {"this", "info", "assetValid", "$this$withLock_u24default$iv", "this", "info", "assetValid", "$this$withLock_u24default$iv", "music", "this", "info", "assetValid", "$this$withLock_u24default$iv", "music", "fileName", "$this$withLock_u24default$iv", "this", "info", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "composer", "progressFlow"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$queryMemoriesThemeVideo$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432391 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public int label;
        public /* synthetic */ Object result;

        public C2432391(Continuation<? super C2432391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MemoriesThemeVideoServiceImpl.this.queryMemoriesThemeVideo(null, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final void cleanOutdatedData() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, MemoUtils.LIZ(), null, new AnonymousClass1(null), 2, null);
    }

    public MemoriesThemeVideoServiceImpl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C2268221DjV.LIZIZ()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("memories_theme_video_dir");
        sb.append(str);
        this.LJFF = StringBuilderCache.release(sb);
        this.LJI = new AtomicBoolean(false);
        this.LJII = new byte[0];
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final void prepare(LaunchConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, MemoUtils.LIZ(), null, new C2432381(config, this, null), 2, null);
    }

    public static LocalData LIZJ(LocalThemeVideoFileInfo localThemeVideoFileInfo) {
        Intrinsics.checkNotNullParameter(localThemeVideoFileInfo, "<this>");
        String string = Uri.fromFile(new File(localThemeVideoFileInfo.getFilePath())).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new LocalData(string, System.currentTimeMillis() / 1000, localThemeVideoFileInfo.getDuration(), true, localThemeVideoFileInfo.getWidth(), localThemeVideoFileInfo.getHeight(), 0.0d);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final int getAssetValidInfoSize(MemoriesThemeVideoServerInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        List<String> assetIDs = info.getAssetIDs();
        if (assetIDs == null || assetIDs.isEmpty()) {
            return 0;
        }
        List<C703540Rbx> listLIZIZ = LIZIZ(info);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZIZ) {
            if (((C703540Rbx) obj).LIZIZ) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final MutableSharedFlow<Float> getProgressFlow(MemoriesThemeVideoServerInfo info) {
        MutableSharedFlow<Float> mutableSharedFlow;
        Intrinsics.checkNotNullParameter(info, "info");
        synchronized (LJIIIZ) {
            Map<MemoriesThemeVideoServerInfo, MutableSharedFlow<Float>> compileProgress = this.LIZJ;
            Intrinsics.checkNotNullExpressionValue(compileProgress, "compileProgress");
            MutableSharedFlow<Float> mutableSharedFlowMutableSharedFlow$default = compileProgress.get(info);
            if (mutableSharedFlowMutableSharedFlow$default == null) {
                mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
                compileProgress.put(info, mutableSharedFlowMutableSharedFlow$default);
            }
            mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default;
        }
        Intrinsics.checkNotNullExpressionValue(mutableSharedFlow, "synchronized(...)");
        return mutableSharedFlow;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$queryExistedThemeVideo$2", f = "MemoriesThemeVideoServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$queryExistedThemeVideo$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ MemoriesThemeVideoComposeInfo $fromCache;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MemoriesThemeVideoComposeInfo memoriesThemeVideoComposeInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$fromCache = memoriesThemeVideoComposeInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$fromCache, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String filePath;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    LocalThemeVideoFileInfo localThemeVideoFileInfoLIZJ = this.$fromCache.LIZJ();
                    if (localThemeVideoFileInfoLIZJ != null) {
                        filePath = localThemeVideoFileInfoLIZJ.getFilePath();
                    } else {
                        filePath = null;
                    }
                    Result.m1866constructorimpl(Boxing.boxBoolean(FileUtils.LJIJI(filePath)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.ser3.MemoriesThemeVideoServiceImpl$queryExistedThemeVideo$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$queryExistedThemeVideo$3", f = "MemoriesThemeVideoServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$queryExistedThemeVideo$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ MemoriesThemeVideoComposeInfo $fromKeva;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(MemoriesThemeVideoComposeInfo memoriesThemeVideoComposeInfo, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$fromKeva = memoriesThemeVideoComposeInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$fromKeva, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String filePath;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    LocalThemeVideoFileInfo localThemeVideoFileInfoLIZJ = this.$fromKeva.LIZJ();
                    if (localThemeVideoFileInfoLIZJ != null) {
                        filePath = localThemeVideoFileInfoLIZJ.getFilePath();
                    } else {
                        filePath = null;
                    }
                    Result.m1866constructorimpl(Boxing.boxBoolean(FileUtils.LJIJI(filePath)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.ser3.MemoriesThemeVideoServiceImpl$queryExistedThemeVideo$3", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$queryMemoriesThemeVideo$3", f = "MemoriesThemeVideoServiceImpl.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$queryMemoriesThemeVideo$3, reason: invalid class name and case insensitive filesystem */
    public static final class C2432403 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ MemoriesThemeVideoServerInfo $info;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432403(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo, Continuation<? super C2432403> continuation) {
            super(2, continuation);
            this.$info = memoriesThemeVideoServerInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MemoriesThemeVideoServiceImpl.this.new C2432403(this.$info, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                if (MemoriesThemeVideoServiceImpl.this.LJ.LIZLLL(this.$info.getMusicID()) == IMusicDownloadHelper$MusicDownloadStatus.NONE) {
                    MusicDownloadHelperImpl musicDownloadHelperImpl = MemoriesThemeVideoServiceImpl.this.LJ;
                    String musicID = this.$info.getMusicID();
                    this.label = 1;
                    if (musicDownloadHelperImpl.LIZ(musicID, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final List<MemoriesThemeVideoServerInfo> preFilterServerInfo(List<MemoriesThemeVideoServerInfo> list) {
        int size;
        if (!PastMemoryThemeVideo.LIZ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo = (MemoriesThemeVideoServerInfo) obj;
                String tagID = memoriesThemeVideoServerInfo.getTagID();
                if (tagID == null) {
                    tagID = "";
                }
                if (!Intrinsics.areEqual(tagID, "location") || C2397761Imx.LIZIZ.isExifPermissionSwitchOn()) {
                    List<String> assetIDs = memoriesThemeVideoServerInfo.getAssetIDs();
                    if (assetIDs != null) {
                        size = assetIDs.size();
                    } else {
                        size = -1;
                    }
                    if (size >= ((Number) PastMemoryVideoMinSlotCount.LIZ.getValue()).intValue()) {
                        arrayList.add(obj);
                    }
                }
            }
            return CollectionsKt___CollectionsKt.take(arrayList, ((Number) PastMemoryThemeVideoCount.LIZ.getValue()).intValue());
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final InfiniComposer queryVideoComposer(MemoriesThemeVideoServerInfo info) {
        Audio audio;
        Intrinsics.checkNotNullParameter(info, "info");
        MemoriesThemeVideoComposeInfo memoriesThemeVideoComposeInfo = this.LIZ.get(info);
        if (memoriesThemeVideoComposeInfo != null) {
            return memoriesThemeVideoComposeInfo.LJ();
        }
        MemoriesThemeVideoComposeInfo memoriesThemeVideoComposeInfoLIZ = C529260KiX.LIZ(info);
        if (memoriesThemeVideoComposeInfoLIZ != null) {
            return memoriesThemeVideoComposeInfoLIZ.LJ();
        }
        List<C703540Rbx> listLIZIZ = LIZIZ(info);
        AVMusic aVMusicLIZJ = this.LJ.LIZJ(info.getMusicID());
        ArrayList arrayList = new ArrayList();
        InfiniComposer infiniComposer = (InfiniComposer) TuplesKt.to(CreationDslKt.infini(new ALambdaS239S0300000_16((List) listLIZIZ, (List<C703540Rbx>) arrayList, (ArrayList<String>) aVMusicLIZJ, (AVMusic) 58)), arrayList).getFirst();
        String musicID = info.getMusicID();
        if (musicID != null && (audio = infiniComposer.getAudio()) != null) {
            audio.setAutoLoadMusicId(musicID);
        }
        return infiniComposer;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$cleanOutdatedData$1", f = "MemoriesThemeVideoServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$cleanOutdatedData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MemoriesThemeVideoServiceImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objCreateFailure;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AtomicBoolean atomicBoolean = MemoriesThemeVideoServiceImpl.LJIIIZ;
                if (atomicBoolean.get()) {
                    return Unit.INSTANCE;
                }
                atomicBoolean.set(true);
                C1387700m6f.LJI("[MemoriesThemeVideoServiceImpl] start clean outdated video");
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLIZJ = PastMemoryThemeVideoConfig.LIZ().LIZJ();
                try {
                    Iterator<File> it = FilesKt__FileTreeWalkKt.walk$default(new File(MemoriesThemeVideoServiceImpl.this.LJFF), null, 1, null).maxDepth(2).iterator();
                    while (it.hasNext()) {
                        File next = it.next();
                        if (next.exists()) {
                            long jLastModified = next.lastModified();
                            if (jCurrentTimeMillis - jLastModified >= jLIZJ) {
                                C1387700m6f.LJI("[MemoriesThemeVideoServiceImpl] check cache lastModified:" + jLastModified + " needToClean:true name:" + next.getName());
                                if (next.isFile()) {
                                    Boxing.boxBoolean(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(next));
                                } else {
                                    FileUtils.LJIIZILJ(next);
                                }
                            }
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.ser3.MemoriesThemeVideoServiceImpl$cleanOutdatedData$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1387700m6f.LJFF(thM1869exceptionOrNullimpl);
                }
                MemoriesThemeVideoServiceImpl.LJIIIZ.set(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$prepare$1", f = "MemoriesThemeVideoServiceImpl.kt", i = {}, l = {392}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$prepare$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ LaunchConfig $config;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ MemoriesThemeVideoServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432381(LaunchConfig launchConfig, MemoriesThemeVideoServiceImpl memoriesThemeVideoServiceImpl, Continuation<? super C2432381> continuation) {
            super(2, continuation);
            this.$config = launchConfig;
            this.this$0 = memoriesThemeVideoServiceImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2432381 c2432381 = new C2432381(this.$config, this.this$0, continuation);
            c2432381.L$0 = obj;
            return c2432381;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            MemoriesThemeVideoServiceImpl memoriesThemeVideoServiceImpl;
            Iterator it;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    it = (Iterator) this.L$1;
                    memoriesThemeVideoServiceImpl = (MemoriesThemeVideoServiceImpl) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ILASDKInitializer.LIZ.LIZIZ();
                int iLJII = PastMemoryThemeVideoConfig.LIZ().LJII();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[MemoriesThemeVideoServiceImpl] start prepare video. size:");
                List<MemoriesThemeVideoServerInfo> themeVideoInfo = this.$config.getThemeVideoInfo();
                if (themeVideoInfo != null) {
                    numBoxInt = Boxing.boxInt(themeVideoInfo.size());
                } else {
                    numBoxInt = null;
                }
                sb.append(numBoxInt);
                sb.append(" preCompile size:");
                sb.append(iLJII);
                C1387700m6f.LJI(StringBuilderCache.release(sb));
                List<MemoriesThemeVideoServerInfo> themeVideoInfo2 = this.$config.getThemeVideoInfo();
                if (themeVideoInfo2 == null) {
                    themeVideoInfo2 = CollectionsKt__CollectionsKt.emptyList();
                }
                MemoriesThemeVideoServiceImpl memoriesThemeVideoServiceImpl2 = this.this$0;
                Iterator<T> it2 = themeVideoInfo2.iterator();
                while (it2.hasNext()) {
                    BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new MemoriesThemeVideoServiceImpl$prepare$1$1$1(memoriesThemeVideoServiceImpl2, (MemoriesThemeVideoServerInfo) it2.next(), null), 3, null);
                }
                List<String> listLJFF = PastMemoryThemeVideoConfig.LIZ().LJFF();
                if (listLJFF != null) {
                    MemoriesThemeVideoServiceImpl memoriesThemeVideoServiceImpl3 = this.this$0;
                    Iterator<T> it3 = listLJFF.iterator();
                    while (it3.hasNext()) {
                        BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new MemoriesThemeVideoServiceImpl$prepare$1$2$1(memoriesThemeVideoServiceImpl3, (String) it3.next(), null), 3, null);
                    }
                }
                List<MemoriesThemeVideoServerInfo> themeVideoInfo3 = this.$config.getThemeVideoInfo();
                if (themeVideoInfo3 == null) {
                    themeVideoInfo3 = CollectionsKt__CollectionsKt.emptyList();
                }
                List listTake = CollectionsKt___CollectionsKt.take(themeVideoInfo3, iLJII);
                memoriesThemeVideoServiceImpl = this.this$0;
                it = listTake.iterator();
            }
            while (it.hasNext()) {
                MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo = (MemoriesThemeVideoServerInfo) it.next();
                this.L$0 = memoriesThemeVideoServiceImpl;
                this.L$1 = it;
                this.label = 1;
                if (memoriesThemeVideoServiceImpl.prepare(memoriesThemeVideoServerInfo, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final List<C703540Rbx> LIZIZ(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo) {
        List<C703540Rbx> list = this.LIZLLL.get(memoriesThemeVideoServerInfo);
        if (list != null) {
            return list;
        }
        List<String> assetIDs = memoriesThemeVideoServerInfo.getAssetIDs();
        if (assetIDs == null) {
            assetIDs = CollectionsKt__CollectionsKt.emptyList();
        }
        if (assetIDs.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
        iLASDKImpl.getClass();
        StringVector stringVector = new StringVector();
        stringVector.addAll(assetIDs);
        StringVector stringVectorLJFF = iLASDKImpl.LJFF(stringVector, PastMemoryThemeVideoConfig.LIZ().LJIIIIZZ());
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringAssetMap stringAssetMapLJIIIIZZ = iLASDKImpl.LJIIIIZZ(stringVectorLJFF);
        if (stringAssetMapLJIIIIZZ.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getAssetValidInfo] source size:");
        sb.append(assetIDs.size());
        sb.append(" filter similarity size:");
        sb.append(stringVectorLJFF.size());
        sb.append(" final size:");
        sb.append(stringAssetMapLJIIIIZZ.size());
        sb.append(' ');
        C1387700m6f.LJII("MemoriesThemeVideoServiceImpl", StringBuilderCache.release(sb));
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        List<C703540Rbx> list2 = (List) BuildersKt__BuildersKt.runBlocking$default(null, new MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1(assetIDs, stringAssetMapLJIIIIZZ, null), 1, null);
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[getAssetValidInfo] filter similarity cost:");
        long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
        sb2.append(j);
        sb2.append(" check valid cost:");
        long j2 = jCurrentTimeMillis4 - jCurrentTimeMillis3;
        sb2.append(j2);
        C1387700m6f.LJII("MemoriesThemeVideoServiceImpl", StringBuilderCache.release(sb2));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C703540Rbx) it.next()).LIZ);
        }
        MemoriesPlayerMob.LJJIIJZLJL(j, arrayList, memoriesThemeVideoServerInfo, assetIDs.size(), j2);
        this.LIZLLL.put(memoriesThemeVideoServerInfo, list2);
        return list2;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final AVMusic getUsedMusic(MemoriesThemeVideoServerInfo info) {
        String filePath;
        String filePath2;
        Intrinsics.checkNotNullParameter(info, "info");
        MemoriesThemeVideoComposeInfo memoriesThemeVideoComposeInfo = this.LIZ.get(info);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[queryExistedThemeVideo] fromCache:");
        sb.append(memoriesThemeVideoComposeInfo);
        C1387700m6f.LIZIZ("MemoriesThemeVideoServiceImpl", StringBuilderCache.release(sb));
        String str = "";
        if (memoriesThemeVideoComposeInfo != null && memoriesThemeVideoComposeInfo.LIZ()) {
            LocalThemeVideoFileInfo localThemeVideoFileInfoLIZJ = memoriesThemeVideoComposeInfo.LIZJ();
            if (localThemeVideoFileInfoLIZJ == null || (filePath2 = localThemeVideoFileInfoLIZJ.getFilePath()) == null) {
                filePath2 = "";
            }
            if (com.ss.android.ugc.aweme.utils.FileUtils.LIZ(filePath2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[queryExistedThemeVideo] fromCache:");
                sb2.append(memoriesThemeVideoComposeInfo);
                sb2.append(" hit cache!");
                C1387700m6f.LIZIZ("MemoriesThemeVideoServiceImpl", StringBuilderCache.release(sb2));
                return memoriesThemeVideoComposeInfo.LIZLLL();
            }
        }
        MemoriesThemeVideoComposeInfo memoriesThemeVideoComposeInfoLIZ = C529260KiX.LIZ(info);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[queryExistedThemeVideo] fromKeva:");
        sb3.append(memoriesThemeVideoComposeInfoLIZ);
        C1387700m6f.LIZLLL("MemoriesThemeVideoServiceImpl", StringBuilderCache.release(sb3));
        if (memoriesThemeVideoComposeInfoLIZ != null && memoriesThemeVideoComposeInfoLIZ.LIZ()) {
            LocalThemeVideoFileInfo localThemeVideoFileInfoLIZJ2 = memoriesThemeVideoComposeInfoLIZ.LIZJ();
            if (localThemeVideoFileInfoLIZJ2 != null && (filePath = localThemeVideoFileInfoLIZJ2.getFilePath()) != null) {
                str = filePath;
            }
            if (com.ss.android.ugc.aweme.utils.FileUtils.LIZ(str)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[queryExistedThemeVideo] fromKeva:");
                sb4.append(memoriesThemeVideoComposeInfoLIZ);
                sb4.append(" hit keva cache!");
                C1387700m6f.LIZIZ("MemoriesThemeVideoServiceImpl", StringBuilderCache.release(sb4));
                return memoriesThemeVideoComposeInfoLIZ.LIZLLL();
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final LocalData queryExistedThemeVideo(MemoriesThemeVideoServerInfo info) {
        boolean z;
        Intrinsics.checkNotNullParameter(info, "info");
        List<String> assetIDs = info.getAssetIDs();
        if (assetIDs != null && !assetIDs.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        List<C703540Rbx> listLIZIZ = LIZIZ(info);
        if (!(listLIZIZ instanceof Collection) || !listLIZIZ.isEmpty()) {
            Iterator<T> it = listLIZIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!(!((C703540Rbx) it.next()).LIZIZ)) {
                    if (!listLIZIZ.isEmpty()) {
                        MemoriesThemeVideoComposeInfo memoriesThemeVideoComposeInfo = this.LIZ.get(info);
                        C1387700m6f.LIZIZ("MemoriesThemeVideoServiceImpl", "[queryExistedThemeVideo] fromCache:" + memoriesThemeVideoComposeInfo);
                        if (memoriesThemeVideoComposeInfo != null) {
                            if (memoriesThemeVideoComposeInfo.LIZ()) {
                                LocalThemeVideoFileInfo localThemeVideoFileInfoLIZJ = memoriesThemeVideoComposeInfo.LIZJ();
                                Intrinsics.checkNotNull(localThemeVideoFileInfoLIZJ);
                                if (LIZ(localThemeVideoFileInfoLIZJ, listLIZIZ) && com.ss.android.ugc.aweme.utils.FileUtils.LIZ(memoriesThemeVideoComposeInfo.LIZJ().getFilePath())) {
                                    C1387700m6f.LIZIZ("MemoriesThemeVideoServiceImpl", "[queryExistedThemeVideo] fromCache:" + memoriesThemeVideoComposeInfo + " hit cache!");
                                    return LIZJ(memoriesThemeVideoComposeInfo.LIZJ());
                                }
                            }
                            this.LIZ.remove(info);
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, MemoUtils.LIZ(), null, new AnonymousClass2(memoriesThemeVideoComposeInfo, null), 2, null);
                        }
                        MemoriesThemeVideoComposeInfo memoriesThemeVideoComposeInfoLIZ = C529260KiX.LIZ(info);
                        C1387700m6f.LIZLLL("MemoriesThemeVideoServiceImpl", "[queryExistedThemeVideo] fromKeva:" + memoriesThemeVideoComposeInfoLIZ);
                        if (memoriesThemeVideoComposeInfoLIZ != null) {
                            if (memoriesThemeVideoComposeInfoLIZ.LIZ()) {
                                LocalThemeVideoFileInfo localThemeVideoFileInfoLIZJ2 = memoriesThemeVideoComposeInfoLIZ.LIZJ();
                                Intrinsics.checkNotNull(localThemeVideoFileInfoLIZJ2);
                                if (LIZ(localThemeVideoFileInfoLIZJ2, listLIZIZ) && com.ss.android.ugc.aweme.utils.FileUtils.LIZ(memoriesThemeVideoComposeInfoLIZ.LIZJ().getFilePath())) {
                                    this.LIZ.put(info, memoriesThemeVideoComposeInfoLIZ);
                                    C1387700m6f.LIZIZ("MemoriesThemeVideoServiceImpl", "[queryExistedThemeVideo] fromKeva:" + memoriesThemeVideoComposeInfoLIZ + " hit keva cache!");
                                    return LIZJ(memoriesThemeVideoComposeInfoLIZ.LIZJ());
                                }
                            }
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, MemoUtils.LIZ(), null, new AnonymousClass3(memoriesThemeVideoComposeInfoLIZ, null), 2, null);
                            C529260KiX.LIZJ(info);
                            return null;
                        }
                        C529260KiX.LIZJ(info);
                        return null;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    public final Object prepare(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo, Continuation<? super Unit> continuation) throws Throwable {
        ILASDKInitializer.LIZ.LIZIZ();
        if (queryExistedThemeVideo(memoriesThemeVideoServerInfo) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[MemoriesThemeVideoServiceImpl:preCompile] info:");
            sb.append(memoriesThemeVideoServerInfo.getTitle());
            sb.append(" hit cache!");
            C1387700m6f.LJI(StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        if (this.LIZJ.containsKey(memoriesThemeVideoServerInfo)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[MemoriesThemeVideoServiceImpl:preCompile] info:");
            sb2.append(memoriesThemeVideoServerInfo.getTitle());
            sb2.append(" is compiling!");
            C1387700m6f.LJI(StringBuilderCache.release(sb2));
            return Unit.INSTANCE;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[MemoriesThemeVideoServiceImpl:preCompile] info:");
        sb3.append(memoriesThemeVideoServerInfo.getTitle());
        sb3.append(" start preCompile!");
        C1387700m6f.LJI(StringBuilderCache.release(sb3));
        Object objQueryMemoriesThemeVideo = queryMemoriesThemeVideo(memoriesThemeVideoServerInfo, continuation);
        if (objQueryMemoriesThemeVideo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objQueryMemoriesThemeVideo;
        }
        return Unit.INSTANCE;
    }

    public static boolean LIZ(LocalThemeVideoFileInfo localThemeVideoFileInfo, List assetValid) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(localThemeVideoFileInfo, "<this>");
        Intrinsics.checkNotNullParameter(assetValid, "assetValid");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = assetValid.iterator();
        while (it.hasNext()) {
            C703540Rbx c703540Rbx = (C703540Rbx) it.next();
            if (c703540Rbx.LIZIZ) {
                linkedHashSet.add(c703540Rbx.LIZ.getAsset_id_());
            }
        }
        StringBuilder sb = new StringBuilder("[checkUsedAssets] assetValid:");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(assetValid, 10));
        Iterator it2 = assetValid.iterator();
        while (it2.hasNext()) {
            C703540Rbx c703540Rbx2 = (C703540Rbx) it2.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c703540Rbx2.LIZ.getAsset_id_());
            sb2.append(':');
            sb2.append(c703540Rbx2.LIZIZ);
            arrayList.add(StringBuilderCache.release(sb2));
        }
        sb.append(arrayList);
        C1387700m6f.LIZLLL("MemoriesThemeVideoServiceImpl", sb.toString());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[checkUsedAssets] usedMaterials size:");
        List<String> usedMaterials = localThemeVideoFileInfo.getUsedMaterials();
        if (usedMaterials != null) {
            numValueOf = Integer.valueOf(usedMaterials.size());
        } else {
            numValueOf = null;
        }
        sb3.append(numValueOf);
        sb3.append(" assetValid size:");
        sb3.append(assetValid.size());
        C1387700m6f.LIZIZ("MemoriesThemeVideoServiceImpl", StringBuilderCache.release(sb3));
        List<String> usedMaterials2 = localThemeVideoFileInfo.getUsedMaterials();
        boolean z = false;
        if (usedMaterials2 == null || linkedHashSet.size() < usedMaterials2.size()) {
            return false;
        }
        Iterator<String> it3 = usedMaterials2.iterator();
        while (true) {
            if (it3.hasNext()) {
                if (!linkedHashSet.contains(it3.next())) {
                    break;
                }
            } else {
                z = true;
                break;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[checkUsedAssets] check result:");
        sb4.append(linkedHashSet.isEmpty());
        C1387700m6f.LIZIZ("MemoriesThemeVideoServiceImpl", StringBuilderCache.release(sb4));
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02e8 A[Catch: all -> 0x0303, TryCatch #1 {all -> 0x0303, blocks: (B:98:0x02db, B:100:0x02e8, B:102:0x02ee), top: B:123:0x02db }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0206 A[Catch: all -> 0x02ff, TryCatch #5 {all -> 0x02ff, blocks: (B:109:0x02fb, B:110:0x02fe, B:18:0x0074, B:76:0x01ff, B:77:0x0202, B:79:0x0206, B:81:0x0210, B:86:0x021b, B:87:0x0229, B:88:0x022b), top: B:131:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x025d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02cf A[Catch: all -> 0x02f8, TRY_LEAVE, TryCatch #3 {all -> 0x02f8, blocks: (B:94:0x02c2, B:95:0x02c5, B:97:0x02cf), top: B:127:0x02c2 }] */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, com.ss.android.ugc.aweme.shortvideo.AVMusic] */
    /* JADX WARN: Type inference failed for: r0v75, types: [X.1I2i] */
    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object queryMemoriesThemeVideo(com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo r19, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl.queryMemoriesThemeVideo(com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
