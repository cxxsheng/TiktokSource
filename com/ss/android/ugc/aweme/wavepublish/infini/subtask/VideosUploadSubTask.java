package com.ss.android.ugc.aweme.wavepublish.infini.subtask;

import X.AbstractC745160T4t;
import X.AbstractC753760Tal;
import X.C0T42;
import X.C0T5N;
import X.C0T85;
import X.C0TGL;
import X.C0TZP;
import X.C0TZV;
import X.C0TZX;
import X.C21442218oz;
import X.C744950T3y;
import X.C751810TUi;
import X.C753070TZe;
import X.C753320Ta3;
import X.C753410TaC;
import X.C753740Taj;
import X.InterfaceC753430TaE;
import X.InterfaceC753490TaK;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.huawei.multiwindow.multiwindowkit.BuildConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.property.ToolsVqMultiVideoUploadMediaData;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.smartslice.InfiniNetworkSmartSliceController;
import com.ss.android.ugc.aweme.smartslice.NetworkSmartSliceConfiguration;
import com.ss.android.ugc.aweme.wavepublish.infini.subtask.VideosUploadSubTask;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.MaterialUploadEmptyCheck;
import com.ss.bduploader.BDMultiExternalFileReader;
import com.ss.bduploader.BDUploadUtil;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideosUploadSubTask extends AbstractC753760Tal {
    public final List<C0T85<InfiniPackData, InfiniPackSyntheticData>> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final C0T5N LJ;
    public volatile BDVideoUploader LJFF;
    public volatile InterfaceC753430TaE LJI;
    public volatile C0TZV LJII;
    public final float[] LJIIIIZZ;
    public final AtomicBoolean LJIIIZ;
    public final C751810TUi LJIIJ;

    public final void LJ(BDVideoInfo bDVideoInfo) {
        if (bDVideoInfo.mErrorCode == 0) {
            bDVideoInfo.mErrorCode = 1000001L;
        }
        if (TextUtils.isEmpty(bDVideoInfo.mErrorMsg)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bDVideoInfo.mFileIndex);
            sb.append(',');
            sb.append(this.LIZIZ.size());
            bDVideoInfo.mErrorMsg = StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC753760Tal
    public final void LIZIZ(final C753740Taj callback) {
        Object next;
        Integer numValueOf;
        Integer num;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C751810TUi c751810TUi = this.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("run(isPreUpload=");
        sb.append(this.LIZJ);
        sb.append(",enableUploadingWhileCompile=");
        sb.append(this.LIZLLL);
        sb.append(')');
        c751810TUi.LIZIZ(StringBuilderCache.release(sb));
        Iterator<T> it = this.LIZ.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            if (next2 instanceof C744950T3y) {
                if (next2 != null) {
                    final CreationData creationData = ((C744950T3y) next2).LIZ;
                    Iterator<T> it2 = this.LIZ.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next3 = it2.next();
                        if (next3 instanceof C753070TZe) {
                            if (next3 != null) {
                                final UploadAuthKeyConfig uploadAuthKeyConfig = ((C753070TZe) next3).LIZ;
                                Intrinsics.checkNotNull(uploadAuthKeyConfig);
                                Iterator<T> it3 = this.LIZ.LIZ.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        next = it3.next();
                                        if (next instanceof C0TZX) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                if (!(next instanceof C0TZX)) {
                                    next = null;
                                }
                                C0TZX c0tzx = (C0TZX) next;
                                Iterator<T> it4 = this.LIZIZ.iterator();
                                while (it4.hasNext()) {
                                    C0TGL.LIZJ((InfiniPackData) ((C0T85) it4.next()).LIZIZ).setVideoId("");
                                }
                                this.LJFF = C21442218oz.LJFF(uploadAuthKeyConfig);
                                C751810TUi c751810TUi2 = this.LJIIJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("EnableNativeLog:");
                                sb2.append(BDUploadUtil.mEnableNativeLog);
                                c751810TUi2.LIZIZ(StringBuilderCache.release(sb2));
                                BDVideoUploader bDVideoUploader = this.LJFF;
                                if (bDVideoUploader != null) {
                                    if (c0tzx != null && (num = c0tzx.LJIIIZ) != null) {
                                        bDVideoUploader.setMaxConcurrentFileNum(num.intValue());
                                    }
                                    bDVideoUploader.setPoster(0.0f);
                                    bDVideoUploader.setScenesTag("INFINI_VIDEOS_PUBLISH");
                                    bDVideoUploader.setTraceId(creationData.getEditContextModel().getCreationId());
                                    if (NetworkSmartSliceConfiguration.LIZIZ() != null) {
                                        Lazy<InfiniNetworkSmartSliceController> lazy = InfiniNetworkSmartSliceController.LIZ;
                                        C753410TaC c753410TaC = (C753410TaC) CollectionsKt___CollectionsKt.getOrNull(C753320Ta3.LIZ(creationData), 0);
                                        if (c753410TaC != null && (numValueOf = Integer.valueOf(c753410TaC.LIZ * 1024)) != null) {
                                            bDVideoUploader.setSliceSize(numValueOf.intValue());
                                        }
                                    }
                                    bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.0TaO
                                        @Override // com.ss.bduploader.BDVideoUploaderListener
                                        public final void onLog(int i, int i2, String str) {
                                        }

                                        @Override // com.ss.bduploader.BDVideoUploaderListener
                                        public final void onUploadVideoStage(int i, long j) {
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // com.ss.bduploader.BDVideoUploaderListener
                                        public final String getStringFromExtern(int i) {
                                            if (((Boolean) ToolsVqMultiVideoUploadMediaData.LIZ.getValue()).booleanValue()) {
                                                try {
                                                    ArrayList arrayList = new ArrayList();
                                                    List<C0T85<InfiniPackData, InfiniPackSyntheticData>> list = this.LIZ.LIZIZ;
                                                    CreationData creationData2 = creationData;
                                                    Iterator<T> it5 = list.iterator();
                                                    while (it5.hasNext()) {
                                                        C0T85 c0t85 = (C0T85) it5.next();
                                                        arrayList.add(C0TRC.LIZJ((InfiniPackData) c0t85.LIZIZ, new C749120TJz(creationData2, (InfiniPackData) c0t85.LIZIZ)));
                                                    }
                                                    String strLIZJ = C2325508x8.LIZJ(arrayList);
                                                    Intrinsics.checkNotNull(strLIZJ);
                                                    return strLIZJ;
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.subtask.VideosUploadSubTask$setListener$1", "getStringFromExtern", "java/lang/Exception", ProfileManager.VERSION);
                                                    return "";
                                                }
                                            }
                                            return "";
                                        }

                                        @Override // com.ss.bduploader.BDVideoUploaderListener
                                        public final int videoUploadCheckNetState(int i, int i2) {
                                            return C532740Ko9.LIZ(uploadAuthKeyConfig.a, "VideosUploadSubTask");
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // com.ss.bduploader.BDVideoUploaderListener
                                        public final void onNotify(int i, long j, BDVideoInfo bDVideoInfo) {
                                            Long lValueOf;
                                            int i2 = 0;
                                            if (i != 1) {
                                                String str = null;
                                                if (i != 3 && i != 121) {
                                                    if (i != 8) {
                                                        if (i == 9) {
                                                            C751810TUi c751810TUi3 = this.LIZ.LJIIJ;
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append("handle message fail ");
                                                            sb3.append(i);
                                                            c751810TUi3.LIZIZ(StringBuilderCache.release(sb3));
                                                            this.LIZ.LIZJ(callback, bDVideoInfo);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    C751810TUi c751810TUi4 = this.LIZ.LJIIJ;
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append("handle message single video upload success(fileIndex=");
                                                    if (bDVideoInfo != null) {
                                                        lValueOf = Long.valueOf(bDVideoInfo.mFileIndex);
                                                    } else {
                                                        lValueOf = null;
                                                    }
                                                    sb4.append(lValueOf);
                                                    sb4.append(", videoId=");
                                                    if (bDVideoInfo != null) {
                                                        str = bDVideoInfo.mVideoId;
                                                    }
                                                    sb4.append(str);
                                                    sb4.append(")！");
                                                    c751810TUi4.LIZIZ(StringBuilderCache.release(sb4));
                                                    if (bDVideoInfo != null) {
                                                        int i3 = (int) bDVideoInfo.mFileIndex;
                                                        if (i3 >= 0 && i3 < this.LIZ.LIZIZ.size()) {
                                                            UploadData.Video videoLIZJ = C0TGL.LIZJ(this.LIZ.LIZIZ.get((int) bDVideoInfo.mFileIndex).LIZIZ);
                                                            String mVideoId = bDVideoInfo.mVideoId;
                                                            Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
                                                            videoLIZJ.setVideoId(mVideoId);
                                                            MaterialUploadEmptyCheck.LIZ("VideosUploadSubTask", bDVideoInfo.mVideoId);
                                                            List<C0T85<InfiniPackData, InfiniPackSyntheticData>> list = this.LIZ.LIZIZ;
                                                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                                                Iterator<T> it5 = list.iterator();
                                                                while (it5.hasNext()) {
                                                                    if (!(!TextUtils.isEmpty(C0TGL.LIZJ((InfiniPackData) ((C0T85) it5.next()).LIZIZ).getVideoId()))) {
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                            VideosUploadSubTask videosUploadSubTask = this.LIZ;
                                                            C0TZP c0tzp = callback;
                                                            BDVideoUploader bDVideoUploader2 = videosUploadSubTask.LJFF;
                                                            if (bDVideoUploader2 != null) {
                                                                bDVideoUploader2.close();
                                                            }
                                                            C0TZV c0tzv = videosUploadSubTask.LJII;
                                                            if (c0tzv != null) {
                                                                videosUploadSubTask.LIZLLL(c0tzv, AFLambdaS375S0000000_18.get$arr$(343));
                                                            }
                                                            c0tzp.onSuccess();
                                                            return;
                                                        }
                                                        this.LIZ.LJ(bDVideoInfo);
                                                        this.LIZ.LIZJ(callback, bDVideoInfo);
                                                        return;
                                                    }
                                                    this.LIZ.LIZJ(callback, bDVideoInfo);
                                                    return;
                                                }
                                                C751810TUi c751810TUi5 = this.LIZ.LJIIJ;
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("handle message cancel ");
                                                sb5.append(i);
                                                c751810TUi5.LIZIZ(StringBuilderCache.release(sb5));
                                                BDVideoUploader bDVideoUploader3 = this.LIZ.LJFF;
                                                if (bDVideoUploader3 != null) {
                                                    bDVideoUploader3.close();
                                                }
                                                InterfaceC753430TaE interfaceC753430TaE = this.LIZ.LJI;
                                                if (interfaceC753430TaE == null) {
                                                    return;
                                                }
                                                interfaceC753430TaE.LIZ(null);
                                                return;
                                            }
                                            if (bDVideoInfo == null || ((i2 = (int) bDVideoInfo.mFileIndex) >= 0 && i2 < this.LIZ.LJIIIIZZ.length)) {
                                                float[] fArr = this.LIZ.LJIIIIZZ;
                                                fArr[i2] = j / 100;
                                                callback.LIZIZ(new C753040TZb((ArraysKt___ArraysKt.sum(fArr) / this.LIZ.LJIIIIZZ.length) * 0.5f));
                                            } else {
                                                this.LIZ.LJ(bDVideoInfo);
                                                this.LIZ.LIZJ(callback, bDVideoInfo);
                                            }
                                        }
                                    });
                                    LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
                                    if (localTestApi != null && localTestApi.enablePpe()) {
                                        TreeMap<String, Object> treeMap = new TreeMap<>();
                                        treeMap.put("X-TT-ENV", localTestApi.getPpeLane());
                                        treeMap.put("X-USE-PPE", ProfileManager.VERSION);
                                        C751810TUi c751810TUi3 = this.LJIIJ;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("custom_http_headers:");
                                        sb3.append(treeMap);
                                        c751810TUi3.LIZIZ(StringBuilderCache.release(sb3));
                                        bDVideoUploader.setCustomHttpHeaders(treeMap);
                                    }
                                    if (this.LIZLLL) {
                                        Iterator<T> it5 = this.LIZ.LIZ.iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                break;
                                            }
                                            Object next4 = it5.next();
                                            if (next4 instanceof C0TZV) {
                                                if (next4 != null) {
                                                    this.LJII = (C0TZV) next4;
                                                    final C0TZV c0tzv = this.LJII;
                                                    Intrinsics.checkNotNull(c0tzv);
                                                    bDVideoUploader.setExternFileReader(new BDMultiExternalFileReader() { // from class: X.0TaN
                                                        @Override // com.ss.bduploader.BDMultiExternalFileReader
                                                        public final int openFileWithIndex(int i) {
                                                            return 0;
                                                        }

                                                        @Override // com.ss.bduploader.BDMultiExternalFileReader
                                                        public final void closeFileWithIndex(int i) {
                                                            c0tzv.LIZ(this.LIZIZ.get(i).LIZIZ).LJ(true);
                                                        }

                                                        @Override // com.ss.bduploader.BDMultiExternalFileReader
                                                        public final long multiGetValue(int i, int i2) {
                                                            boolean zAreEqual;
                                                            int headerSize;
                                                            InfiniPackData infiniPackData = this.LIZIZ.get(i).LIZIZ;
                                                            InterfaceC753490TaK interfaceC753490TaKLIZ = c0tzv.LIZ(infiniPackData);
                                                            C0INE c0ineLJIIIIZZ = interfaceC753490TaKLIZ.LJIIIIZZ();
                                                            if (c0ineLJIIIIZZ != null) {
                                                                zAreEqual = Intrinsics.areEqual(c0ineLJIIIIZZ.LIZIZ(), Boolean.FALSE);
                                                            } else {
                                                                zAreEqual = false;
                                                            }
                                                            if (zAreEqual) {
                                                                this.LIZJ(callback, VideosUploadSubTask.LJFF(interfaceC753490TaKLIZ, BuildConfig.VERSION_CODE));
                                                                return -1L;
                                                            }
                                                            if (i2 == 0) {
                                                                if (interfaceC753490TaKLIZ.LJFF()) {
                                                                    return new File(infiniPackData.getSyntheticData().getParallelUploadOutputFile()).length();
                                                                }
                                                            } else if (i2 == 2) {
                                                                try {
                                                                    headerSize = interfaceC753490TaKLIZ.getHeaderSize();
                                                                } catch (Exception e) {
                                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.subtask.VideosUploadSubTask$setExternFileReader$1", "multiGetValue", "java/lang/Exception", ProfileManager.VERSION);
                                                                    this.LIZJ(callback, VideosUploadSubTask.LJFF(interfaceC753490TaKLIZ, -23303));
                                                                    headerSize = -1;
                                                                }
                                                                return headerSize;
                                                            }
                                                            return -1L;
                                                        }

                                                        @Override // com.ss.bduploader.BDMultiExternalFileReader
                                                        public final int readSliceByOffset(long j, byte[] bArr, int i, int i2, int i3) {
                                                            boolean zAreEqual;
                                                            InterfaceC753490TaK interfaceC753490TaKLIZ = c0tzv.LIZ(this.LIZIZ.get(i).LIZIZ);
                                                            C0INE c0ineLJIIIIZZ = interfaceC753490TaKLIZ.LJIIIIZZ();
                                                            if (c0ineLJIIIIZZ != null) {
                                                                zAreEqual = Intrinsics.areEqual(c0ineLJIIIIZZ.LIZIZ(), Boolean.FALSE);
                                                            } else {
                                                                zAreEqual = false;
                                                            }
                                                            int iLJIIJ = -1;
                                                            if (zAreEqual) {
                                                                this.LIZJ(callback, VideosUploadSubTask.LJFF(interfaceC753490TaKLIZ, BuildConfig.VERSION_CODE));
                                                                return -1;
                                                            }
                                                            try {
                                                                iLJIIJ = interfaceC753490TaKLIZ.LJIIJ(i2, j, bArr, i3);
                                                                return iLJIIJ;
                                                            } catch (Exception e) {
                                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.subtask.VideosUploadSubTask$setExternFileReader$1", "readSliceByOffset", "java/lang/Exception", ProfileManager.VERSION);
                                                                this.LIZJ(callback, VideosUploadSubTask.LJFF(interfaceC753490TaKLIZ, -23301));
                                                                return iLJIIJ;
                                                            }
                                                        }
                                                    }, this.LIZIZ.size());
                                                }
                                            }
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.utils.ConcurrentUploadStrategyPool");
                                    }
                                    int size = this.LIZIZ.size();
                                    List<C0T85<InfiniPackData, InfiniPackSyntheticData>> list = this.LIZIZ;
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                    Iterator<T> it6 = list.iterator();
                                    while (it6.hasNext()) {
                                        arrayList.add(C0TGL.LIZJ((InfiniPackData) ((C0T85) it6.next()).LIZIZ).getOutputPath());
                                    }
                                    bDVideoUploader.setFilePath(size, (String[]) arrayList.toArray(new String[0]));
                                    if (this.LIZJ) {
                                        if (c0tzx != null && c0tzx.LIZIZ > 0) {
                                            bDVideoUploader.setPreUploadEncryptionMode(c0tzx.LIZIZ);
                                            C0TZV c0tzv2 = this.LJII;
                                            if (c0tzv2 != null) {
                                                LIZLLL(c0tzv2, new ALambdaS902S0100000_18(this, 936));
                                            }
                                            this.LJ.LIZIZ(new ALambdaS543S0200000_18(this, bDVideoUploader, 111));
                                        } else {
                                            "Check failed.".toString();
                                            throw new IllegalStateException("Check failed.");
                                        }
                                    } else {
                                        bDVideoUploader.allowMergeUpload();
                                    }
                                    bDVideoUploader.start();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.UploadAuthKeyConfigContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
    }

    public static final BDVideoInfo LJFF(InterfaceC753490TaK interfaceC753490TaK, int i) {
        long j;
        if (interfaceC753490TaK.LIZ() == -1) {
            j = -6666601;
        } else {
            j = i;
        }
        return new BDVideoInfo("", "", j, "", "", "", "");
    }

    public final void LIZJ(C0TZP c0tzp, BDVideoInfo bDVideoInfo) {
        if (!this.LJIIIZ.compareAndSet(false, true)) {
            return;
        }
        ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS292S0300000_18(this, bDVideoInfo, c0tzp, 76), 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(C0TZV c0tzv, Function1<? super InterfaceC753490TaK, Unit> function1) {
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            function1.invoke(c0tzv.LIZ((InfiniPackData) ((C0T85) it.next()).LIZIZ));
        }
    }

    @Override // X.AbstractC753760Tal
    public final void LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0TZV c0tzv = this.LJII;
        if (c0tzv != null) {
            LIZLLL(c0tzv, new ALambdaS902S0100000_18(cause, 935));
        }
        this.LJI = callback;
        BDVideoUploader bDVideoUploader = this.LJFF;
        if (bDVideoUploader != null) {
            bDVideoUploader.cancelUpload();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideosUploadSubTask(C0T42 args, List<C0T85<InfiniPackData, InfiniPackSyntheticData>> materialDataList, boolean z, boolean z2) {
        super(args);
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(materialDataList, "materialDataList");
        this.LIZIZ = materialDataList;
        this.LIZJ = z;
        this.LIZLLL = z2;
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0T5N) {
                if (next != null) {
                    this.LJ = (C0T5N) next;
                    this.LJIIIIZZ = new float[this.LIZIZ.size()];
                    this.LJIIIZ = new AtomicBoolean(false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("---VideosUploadSubTask(");
                    sb.append(this.LIZIZ.size());
                    sb.append(')');
                    this.LJIIJ = new C751810TUi(StringBuilderCache.release(sb));
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
    }
}
