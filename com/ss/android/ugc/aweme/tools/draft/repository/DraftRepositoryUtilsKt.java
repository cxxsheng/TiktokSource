package com.ss.android.ugc.aweme.tools.draft.repository;

import X.C1FEY;
import X.C2268221DjV;
import X.C426320Ggt;
import X.C426470Gh8;
import X.C429080GlL;
import X.C429090GlM;
import X.InterfaceC426440Gh5;
import X.InterfaceC429060GlJ;
import X.InterfaceC429180GlV;
import Y.AActionS575S0100000_9;
import Y.AConsumerS97S0100000_9;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftLoadFailException;
import com.ss.android.ugc.aweme.setting.MockAvailableSizeForDraftSettings;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0100010_4;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftRepositoryUtilsKt {
    public static final String LIZJ(List<String> list) {
        if (list != null && !list.isEmpty()) {
            String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), list);
            Intrinsics.checkNotNull(json);
            return json;
        }
        return Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    }

    public static final Single<List<C426470Gh8<InterfaceC426440Gh5>>> LIZIZ(Single<List<C426470Gh8<InterfaceC426440Gh5>>> single, C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft);
        Single<List<C426470Gh8<InterfaceC426440Gh5>>> singleDoOnSuccess = single.doOnSuccess(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9((InterfaceC429180GlV) C2268221DjV.LIZ().LJLL().LJ(awemeDraft.LJJIII()), (InterfaceC429180GlV) params, (C426320Ggt<VideoPublishEditModel>) 153), 80));
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
        return singleDoOnSuccess;
    }

    public static final void LIZ(List<C426470Gh8<InterfaceC429060GlJ>> list, C429080GlL params) throws DraftLoadFailException {
        String string;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        String sDir = C1FEY.LIZ;
        Intrinsics.checkNotNullExpressionValue(sDir, "sDir");
        if (!LIZLLL(list, sDir, new ALambdaS893S0100000_9(params, 721))) {
            Context context = params.LIZJ.get();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f112680);
            } else {
                string = null;
            }
            throw new DraftLoadFailException(new C429090GlM(-601, string, null, false, 5, null, 48));
        }
    }

    public static final <T> boolean LIZLLL(Collection<? extends T> handlers, String rootDir, Function1<? super T, ? extends Set<String>> getFilesFromHandler) {
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        Intrinsics.checkNotNullParameter(getFilesFromHandler, "getFilesFromHandler");
        HashSet hashSet = new HashSet();
        Iterator<T> it = handlers.iterator();
        while (it.hasNext()) {
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(getFilesFromHandler.invoke(it.next()));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
            Iterator<T> it2 = listFilterNotNull.iterator();
            while (it2.hasNext()) {
                arrayList.add(new File((String) it2.next()));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                if (((File) next).exists()) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((File) it4.next()).getCanonicalPath());
            }
            hashSet.addAll(arrayList3);
        }
        Iterator it5 = hashSet.iterator();
        long j = 0;
        while (it5.hasNext()) {
            String str = (String) it5.next();
            long fileSize = IOUtils.getFileSize(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[hasEnoughSpace]: ");
            sb.append(str);
            sb.append(", size = ");
            sb.append(fileSize);
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            j += fileSize;
        }
        if (!FileUtils.LIZJ(rootDir)) {
            FileHelper.LIZJ(rootDir, false);
        }
        long jMin = Math.min(IOUtils.getAvailableBytes(rootDir), MockAvailableSizeForDraftSettings.getValue());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[hasEnoughSpace]: before clean tmp available size = ");
        sb2.append(jMin);
        sb2.append(" total size = ");
        sb2.append(j);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[hasEnoughSpace]: after tmp available size = ");
        sb3.append(jMin);
        sb3.append(" total size = ");
        sb3.append(j);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
        if (jMin < j) {
            DraftMonitorLog.LIZIZ("[hasEnoughSpace]: not enough space after clean!!!");
            return false;
        }
        return true;
    }

    public static final Disposable LJ(Function1<? super Integer, Unit> progressCallback, long j, double d, final Function0<Unit> onTimeExceed) {
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        Intrinsics.checkNotNullParameter(onTimeExceed, "onTimeExceed");
        Disposable disposableSubscribe = Observable.interval(1L, TimeUnit.SECONDS).take(j).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS0S0100010_4(progressCallback, d, 1), 80), new AConsumerS97S0100000_9((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt$mockProgress$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                onTimeExceed.invoke();
                return Unit.INSTANCE;
            }
        }, 80), new AActionS575S0100000_9(onTimeExceed, 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
