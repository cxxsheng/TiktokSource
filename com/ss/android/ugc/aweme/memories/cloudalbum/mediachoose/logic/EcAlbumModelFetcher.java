package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic;

import X.C501180JeL;
import X.C694510R5y;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumModel;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class EcAlbumModelFetcher {
    public final int LIZ;
    public ICloudAlbumService LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public LoadStatus LJ;
    public final C694510R5y<List<EcAlbumModel>> LJFF;
    public final C694510R5y LJI;
    public final C694510R5y<List<EcAlbumModel>> LJII;
    public final C694510R5y<List<EcAlbumModel>> LJIIIIZZ;
    public final C694510R5y<LoadStatus> LJIIIZ;
    public final C694510R5y LJIIJ;
    public final MutableLiveData<Boolean> LJIIJJI;
    public final MutableLiveData LJIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadStatus[] $VALUES;
        public static final LoadStatus LOADING;
        public static final LoadStatus LOADING_MORE;
        public static final LoadStatus LOAD_FAILED;
        public static final LoadStatus LOAD_MORE_FAILED;
        public static final LoadStatus LOAD_MORE_SUCCESS;
        public static final LoadStatus LOAD_SUCCESS;
        public static final LoadStatus UNKNOWN;
        public final int flag;

        public static EnumEntries<LoadStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getFlag() {
            return this.flag;
        }

        public static LoadStatus[] values() {
            return (LoadStatus[]) $VALUES.clone();
        }

        static {
            LoadStatus loadStatus = new LoadStatus("UNKNOWN", 0, 0);
            UNKNOWN = loadStatus;
            LoadStatus loadStatus2 = new LoadStatus("LOADING", 1, 1);
            LOADING = loadStatus2;
            LoadStatus loadStatus3 = new LoadStatus("LOAD_FAILED", 2, 2);
            LOAD_FAILED = loadStatus3;
            LoadStatus loadStatus4 = new LoadStatus("LOAD_SUCCESS", 3, 3);
            LOAD_SUCCESS = loadStatus4;
            LoadStatus loadStatus5 = new LoadStatus("LOADING_MORE", 4, 4);
            LOADING_MORE = loadStatus5;
            LoadStatus loadStatus6 = new LoadStatus("LOAD_MORE_SUCCESS", 5, 5);
            LOAD_MORE_SUCCESS = loadStatus6;
            LoadStatus loadStatus7 = new LoadStatus("LOAD_MORE_FAILED", 6, 6);
            LOAD_MORE_FAILED = loadStatus7;
            LoadStatus[] loadStatusArr = {loadStatus, loadStatus2, loadStatus3, loadStatus4, loadStatus5, loadStatus6, loadStatus7};
            $VALUES = loadStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadStatusArr);
        }

        public static LoadStatus valueOf(String str) {
            return (LoadStatus) Enum.valueOf(LoadStatus.class, str);
        }

        public LoadStatus(String str, int i, int i2) {
            this.flag = i2;
        }
    }

    public EcAlbumModelFetcher() {
        this(20);
    }

    public final void LIZIZ() {
        LoadStatus loadStatus;
        LoadStatus loadStatus2;
        if (this.LIZJ && (loadStatus = this.LJ) != (loadStatus2 = LoadStatus.LOADING_MORE) && loadStatus != LoadStatus.LOADING) {
            LIZJ(loadStatus2);
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EcAlbumModelFetcher$loadMore$1(this, null), 2, null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAlbumModelFetcher try loadMore, but hasMore: ");
        sb.append(this.LIZJ);
        sb.append(", curStatus: ");
        sb.append(this.LJ.getFlag());
        C501180JeL.LIZ(StringBuilderCache.release(sb));
    }

    public final void LIZJ(LoadStatus loadStatus) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        this.LJ = loadStatus;
        this.LJIIIZ.LJI(loadStatus);
    }

    public EcAlbumModelFetcher(int i) {
        this.LIZ = i;
        this.LIZJ = true;
        this.LJ = LoadStatus.UNKNOWN;
        C694510R5y<List<EcAlbumModel>> c694510R5y = new C694510R5y<>();
        this.LJFF = c694510R5y;
        this.LJI = c694510R5y;
        C694510R5y<List<EcAlbumModel>> c694510R5y2 = new C694510R5y<>();
        this.LJII = c694510R5y2;
        this.LJIIIIZZ = c694510R5y2;
        C694510R5y<LoadStatus> c694510R5y3 = new C694510R5y<>();
        this.LJIIIZ = c694510R5y3;
        this.LJIIJ = c694510R5y3;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.LJIIJJI = mutableLiveData;
        this.LJIIL = mutableLiveData;
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS913S0100000_29(this, 396));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.jvm.functions.Function0 r9, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher$fetchDataInner$1
            if (r0 == 0) goto L6c
            r7 = r11
            com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher$fetchDataInner$1 r7 = (com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher$fetchDataInner$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6c
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 2
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L29
            if (r0 == r4) goto L41
            if (r0 != r5) goto L72
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService r2 = r8.LIZIZ
            if (r2 == 0) goto L55
            java.lang.String r1 = r8.LIZLLL
            int r0 = r8.LIZ
            r7.L$0 = r10
            r7.L$1 = r9
            r7.label = r4
            java.lang.Object r1 = r2.getAlbums(r1, r0, r7)
            if (r1 != r6) goto L4c
            return r6
        L41:
            java.lang.Object r9 = r7.L$1
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            java.lang.Object r10 = r7.L$0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            kotlin.ResultKt.throwOnFailure(r1)
        L4c:
            com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumData r1 = (com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumData) r1
            if (r1 == 0) goto L55
            com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumResult r2 = r1.getEcAlbumResult()
            goto L56
        L55:
            r2 = r3
        L56:
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher$fetchDataInner$2 r0 = new com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher$fetchDataInner$2
            r0.<init>(r2, r9, r10, r3)
            r7.L$0 = r3
            r7.L$1 = r3
            r7.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)
            if (r0 != r6) goto L26
            return r6
        L6c:
            com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher$fetchDataInner$1 r7 = new com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher$fetchDataInner$1
            r7.<init>(r8, r11)
            goto L12
        L72:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher.LIZ(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
