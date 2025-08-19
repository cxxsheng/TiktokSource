package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel;

import X.C0FEA;
import X.C0M5S;
import X.C0M5Z;
import X.C0M7I;
import X.C0M7L;
import X.C0M7T;
import X.C0M7W;
import X.C1711880uXX;
import X.C1735850vAC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1900090zR6;
import X.C439630H5q;
import X.C445600HSp;
import X.C566880M5b;
import X.C566920M5f;
import X.C567150M6c;
import X.InterfaceC1735860vAD;
import Y.ACallableS110S0200000_13;
import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.util.LongSparseArray;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.abtest.IMAlbumSupportScrollMultiChooseSetting;
import com.ss.android.ugc.aweme.im.abtest.ImCountOfMediaChooseExperiment;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAlbumSendLimitExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGifLimitSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImVideoLimitSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.ImConversationParam;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS91S0400000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public class MediaChooseViewModel2 extends ListViewModel<MediaModel> {
    public static final int z;
    public final StringBuilder e = new StringBuilder();
    public MediaChooseParameters f;
    public final NextLiveData<Cursor> g;
    public boolean h;
    public boolean i;
    public int j;
    public final NextLiveData<C567150M6c> k;
    public final NextLiveData<Cursor> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10535m;
    public final Lazy n;
    public final Lazy o;
    public final C1735850vAC<String, C566880M5b> p;
    public final NextLiveData<Boolean> q;
    public final NextLiveData<Boolean> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Set<MediaModel> f10536t;
    public final NextLiveData<Boolean> u;
    public final LongSparseArray<Object> v;
    public Cursor w;
    public final Lazy x;
    public final Function1<? super Cursor, ? extends MediaModel> y;

    public final boolean sl1() {
        return ((Boolean) this.x.getValue()).booleanValue();
    }

    public final NextLiveData<MediaAlbum2> tl1() {
        return (NextLiveData) this.o.getValue();
    }

    public final NextLiveData<List<MediaModel>> ul1() {
        return (NextLiveData) this.n.getValue();
    }

    static {
        int iIntValue;
        Lazy lazy = ImCountOfMediaChooseExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() <= 0) {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        } else {
            iIntValue = ((Number) lazy.getValue()).intValue();
        }
        z = iIntValue;
    }

    public int ql1() {
        if (Intrinsics.areEqual(this.f.getExtraParam("enterFrom"), "life_service")) {
            return 9;
        }
        return RangesKt___RangesKt.coerceAtMost(z, this.f.getMaxSelectCnt());
    }

    public final void Al1() {
        Iterator<Map.Entry<String, C566880M5b>> it = this.p.snapshot().entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ = false;
        }
    }

    public final float vl1() {
        List<MediaModel> value = ul1().getValue();
        double dLJIIJJI = 0.0d;
        if (C1748690vUu.LIZIZ(value) && value != null) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                dLJIIJJI += C1900090zR6.LJIIJJI(((MediaModel) it.next()).getFilePath());
            }
        }
        return (float) (dLJIIJJI / 1024);
    }

    public final Cursor yl1() {
        Cursor cursor = this.w;
        if (cursor != null && !cursor.isClosed()) {
            Intrinsics.checkNotNull(cursor);
            if (cursor.getCount() > 0) {
                MediaChooseHelper.LIZIZ("obtainAllAlbumCursor isValid");
                return this.w;
            }
        }
        MediaChooseHelper.LIZIZ("obtainAllAlbumCursor !isValid");
        return null;
    }

    public final void zl1() {
        Iterator<Map.Entry<String, C566880M5b>> it = this.p.snapshot().entrySet().iterator();
        while (it.hasNext()) {
            Cursor cursor = it.next().getValue().LIZJ;
            if (!cursor.isClosed()) {
                cursor.close();
            }
        }
    }

    public MediaChooseViewModel2() {
        MediaChooseParameters.Companion.getClass();
        this.f = MediaChooseParameters.DEFAULT;
        this.g = new NextLiveData<>();
        this.i = true;
        this.k = new NextLiveData<>();
        this.l = new NextLiveData<>();
        this.f10535m = true;
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(248));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(247));
        C1735850vAC<String, C566880M5b> c1735850vAC = new C1735850vAC<>(3);
        this.p = c1735850vAC;
        this.q = new NextLiveData<>();
        this.r = new NextLiveData<>();
        this.f10536t = new LinkedHashSet();
        this.u = new NextLiveData<>();
        this.v = new LongSparseArray<>();
        c1735850vAC.LIZ = new InterfaceC1735860vAD<String, C566880M5b>() { // from class: X.0M5a
            @Override // X.InterfaceC1735860vAD
            public final void LIZ(String key, C566880M5b c566880M5b, C566880M5b c566880M5b2) {
                Cursor cursor;
                C566880M5b c566880M5b3 = c566880M5b;
                Intrinsics.checkNotNullParameter(key, "key");
                if (c566880M5b3 != null && (cursor = c566880M5b3.LIZJ) != null && !cursor.isClosed()) {
                    if (Intrinsics.areEqual(this.LIZ.w, c566880M5b3.LIZJ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onRemoved don't close cursor ");
                        sb.append(cursor);
                        MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb));
                        return;
                    }
                    cursor.close();
                }
            }
        };
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 463));
        this.y = new ALambdaS897S0100000_13(this, 435);
    }

    public final int ml1(MediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        List<MediaModel> value = ul1().getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        if (!value.contains(mediaModel) && value.size() >= ql1()) {
            return -1;
        }
        if (xl1(mediaModel)) {
            return -2;
        }
        return 0;
    }

    public final boolean wl1(MediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        if (ul1().getValue() == null) {
            ul1().setValue(new ArrayList());
        }
        List<MediaModel> value = ul1().getValue();
        Intrinsics.checkNotNull(value);
        return value.contains(mediaModel);
    }

    public static void Cl1(Context context) {
        if (ImAlbumSendLimitExp.LIZ()) {
            String strLIZ = C445600HSp.LIZ(ImVideoLimitSettings.LIZ().LIZIZ());
            String strLIZJ = ImVideoLimitSettings.LIZ().LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String str = String.format(strLIZJ, Arrays.copyOf(new Object[]{strLIZ}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            C1745020vOz.LJIIIIZZ(context, str, 0, 12);
            return;
        }
        String str2 = String.format(C0FEA.LIZ(R.string.__res_0x7f113d00), Arrays.copyOf(new Object[]{Long.valueOf(ImVideoLimitSettings.LIZ().LIZ() / 60000), Long.valueOf(ImVideoLimitSettings.LIZ().LIZIZ() / 1048576)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        C1745020vOz.LJIIIIZZ(context, str2, 0, 12);
    }

    public static boolean xl1(MediaModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.isVideo()) {
            return false;
        }
        if (ImAlbumSendLimitExp.LIZ()) {
            if (data.getFileSize() <= ImVideoLimitSettings.LIZ().LIZIZ()) {
                return false;
            }
        } else if (data.getFileSize() <= ImVideoLimitSettings.LIZ().LIZIZ() && data.getDuration() <= ImVideoLimitSettings.LIZ().LIZ()) {
            return false;
        }
        return true;
    }

    public final MediaModel pl1(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        MediaModel.Companion.getClass();
        MediaModel mediaModelLIZJ = C0M7L.LIZJ(cursor);
        Object obj = this.v.get(mediaModelLIZJ.getId());
        if (obj == null) {
            obj = new Object();
        }
        if (obj instanceof PhotoParam) {
            PhotoParam photoParam = (PhotoParam) obj;
            mediaModelLIZJ.setWidth(photoParam.getWidth());
            mediaModelLIZJ.setHeight(photoParam.getHeight());
            mediaModelLIZJ.setFilePath(photoParam.getPath());
            mediaModelLIZJ.setRelativePath(photoParam.getRelativePath());
            mediaModelLIZJ.setThumbnail(photoParam.getPath());
            mediaModelLIZJ.setEdited(true);
        } else if (obj instanceof VideoParam) {
            VideoParam videoParam = (VideoParam) obj;
            mediaModelLIZJ.setWidth(videoParam.getWidth());
            mediaModelLIZJ.setHeight(videoParam.getHeight());
            mediaModelLIZJ.setRelativePath(videoParam.getRelativePath());
            mediaModelLIZJ.setFilePath(videoParam.getVideoPath());
            mediaModelLIZJ.setThumbnail(videoParam.getThumbnailPath());
            mediaModelLIZJ.setDuration(videoParam.getDuration());
            mediaModelLIZJ.setEdited(true);
            return mediaModelLIZJ;
        }
        return mediaModelLIZJ;
    }

    public final List<MediaModel> rl1(Mode tabMode) {
        List<MediaModel> listEmptyList;
        Intrinsics.checkNotNullParameter(tabMode, "tabMode");
        MediaAlbum2 value = tl1().getValue();
        if (value == null) {
            String str = MediaAlbum2.h;
            value = C439630H5q.LIZIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTabMediaList selectedAlbum album name: ");
        sb.append(value.e);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        QueryMediaType queryMediaTypeLJ = ExtentionsKt.LJ(this.f);
        C567150M6c value2 = this.k.getValue();
        if (value2 == null || (listEmptyList = value2.LJ(queryMediaTypeLJ, value)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<MediaModel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
        if (mutableList.isEmpty()) {
            C0M7W c0m7w = C0M7T.LIZ;
            mutableList = C0M7T.LIZIZ(queryMediaTypeLJ, value).LJ(queryMediaTypeLJ, value);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getTabMediaList getDataFromCache size ");
            sb2.append(mutableList.size());
            C566920M5f.LIZ(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getTabMediaList size ");
        sb3.append(mutableList.size());
        sb3.append(" filterMediaList size ");
        sb3.append(C0M5S.LIZ(mutableList, tabMode).size());
        sb3.append(" tabMode ");
        sb3.append(tabMode);
        C566920M5f.LIZ(StringBuilderCache.release(sb3));
        List<MediaModel> listLIZ = C0M5S.LIZ(mutableList, tabMode);
        if (sl1() && C1748690vUu.LIZIZ(listLIZ) && this.s) {
            C566920M5f.LIZ("addPartPermissionGuideData start");
            MediaModel.Companion.getClass();
            listLIZ.add(0, new MediaModel(MediaModel.HEADER_PART_PERMISSION_ID));
        }
        return listLIZ;
    }

    public final void kl1(final Activity activity, String from) {
        String conversationId;
        Intrinsics.checkNotNullParameter(from, "from");
        ImConversationParam imConversationParam = this.f.getImConversationParam();
        if (imConversationParam != null && (conversationId = imConversationParam.getConversationId()) != null) {
            new C1711880uXX("album_add_more_btn_click", conversationId, from).report();
        }
        if (activity != null || (activity = ActivityStack.getTopActivity()) != null) {
            PhotoPermissionChecker.newInstance().LIZJ(activity, "bpea-im_open_album", new Callback() { // from class: X.0M5W
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    this.LIZ.ul1().setValue(new ArrayList());
                    boolean zLIZIZ = C683590Qks.LIZIZ(activity);
                    IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("albumPartPermissionClick start partialMediaAccess ");
                    sb.append(zLIZIZ);
                    sb.append(" checkReadPermission ");
                    sb.append(obj);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    this.LIZ.getClass();
                    MediaChooseViewModel2 mediaChooseViewModel2 = this.LIZ;
                    mediaChooseViewModel2.s = zLIZIZ;
                    mediaChooseViewModel2.r.postValue(Boolean.valueOf(zLIZIZ));
                }
            });
        }
    }

    public static boolean ll1(MediaModel data, Context context) {
        Intrinsics.checkNotNullParameter(data, "data");
        if ((!data.isImage() && !data.isGif()) || (!ImAlbumSendLimitExp.LIZ() ? !data.isGif() || data.getFileSize() <= ImGifLimitSetting.LIZ().LIZIZ() : data.getFileSize() <= ImGifLimitSetting.LIZ().LIZIZ())) {
            return false;
        }
        if (ImAlbumSendLimitExp.LIZ()) {
            String strLIZ = C445600HSp.LIZ(ImGifLimitSetting.LIZ().LIZIZ());
            String strLIZJ = ImGifLimitSetting.LIZ().LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String str = String.format(strLIZJ, Arrays.copyOf(new Object[]{strLIZ}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            C1745020vOz.LJIIIIZZ(context, str, 0, 12);
            return true;
        }
        C1745020vOz.LJIIIIZZ(context, "图片过大，无法发送", 0, 12);
        return true;
    }

    public final void Dl1(long j, Object param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.v.put(j, param);
        List<MediaModel> value = ul1().getValue();
        if (value != null) {
            for (MediaModel mediaModel : value) {
                if (mediaModel.getId() == j) {
                    if (param instanceof PhotoParam) {
                        PhotoParam photoParam = (PhotoParam) param;
                        mediaModel.setWidth(photoParam.getWidth());
                        mediaModel.setHeight(photoParam.getHeight());
                        mediaModel.setFilePath(photoParam.getPath());
                        mediaModel.setRelativePath(photoParam.getPath());
                        mediaModel.setThumbnail(photoParam.getPath());
                        mediaModel.setEdited(true);
                        return;
                    }
                    if (!(param instanceof VideoParam)) {
                        return;
                    }
                    VideoParam videoParam = (VideoParam) param;
                    mediaModel.setWidth(videoParam.getWidth());
                    mediaModel.setHeight(videoParam.getHeight());
                    mediaModel.setFilePath(videoParam.getVideoPath());
                    mediaModel.setRelativePath(videoParam.getVideoPath());
                    mediaModel.setThumbnail(videoParam.getThumbnailPath());
                    mediaModel.setDuration(videoParam.getDuration());
                    mediaModel.setEdited(true);
                    C0M7I.LIZ(mediaModel, videoParam);
                    return;
                }
            }
        }
    }

    public final boolean nl1(MediaModel mediaModel, Context context, Function1<? super Integer, Unit> function1) {
        int iMl1 = ml1(mediaModel);
        if (iMl1 != -2) {
            if (iMl1 != -1) {
                return true;
            }
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1112e9, Integer.valueOf(ql1()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1745020vOz.LIZJ(context, string, 12);
            function1.invoke(-1);
            return false;
        }
        Cl1(context);
        function1.invoke(-1);
        return false;
    }

    public final Cursor ol1(int i, int i2, String str) {
        Cursor cursor;
        if (str == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(i2);
        String key = StringBuilderCache.release(sb);
        C566880M5b c566880M5b = this.p.get(key);
        if (c566880M5b == null || !c566880M5b.LIZ || (cursor = c566880M5b.LIZJ) == null || cursor.isClosed()) {
            return null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        C566880M5b c566880M5b2 = this.p.get(key);
        if (c566880M5b2 != null && !c566880M5b2.LIZJ.isClosed()) {
            Map<Integer, Integer> map = C0M5Z.LIZ;
            Integer num = map.get(Integer.valueOf(i));
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            Integer num2 = map.get(Integer.valueOf(c566880M5b2.LIZIZ));
            Intrinsics.checkNotNull(num2);
            if (iIntValue <= num2.intValue()) {
                return cursor;
            }
        }
        return null;
    }

    public final void Bl1(MediaModel mediaModel, boolean z2, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!z2) {
            List<MediaModel> value = ul1().getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            value.remove(mediaModel);
            ul1().setValue(value);
            callback.invoke(-1);
            this.f10536t.add(mediaModel);
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selectMedia !select ");
            sb.append(mediaModel.getRelativePath());
            sb.append(' ');
            sb.append(mediaModel.getFilePath());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (mediaModel.isVideo() && !this.f.getSupportVideo()) {
            C1745020vOz.LIZIZ(contextLIZJ, R.string.__res_0x7f114568, 0, 12);
            callback.invoke(-1);
            return;
        }
        if (ll1(mediaModel, contextLIZJ) || !nl1(mediaModel, contextLIZJ, callback)) {
            return;
        }
        ArrayList<Integer> arrayList = IMAlbumSupportScrollMultiChooseSetting.LIZ;
        boolean zLIZ = IMAlbumSupportScrollMultiChooseSetting.LIZ(Integer.valueOf(this.f.getScene()));
        final ALambdaS91S0400000_13 aLambdaS91S0400000_13 = new ALambdaS91S0400000_13(this, (MediaChooseViewModel2) mediaModel, (MediaModel) contextLIZJ, (Context) callback, (Function1<? super Integer, Unit>) 6);
        if (mediaModel.isResized()) {
            aLambdaS91S0400000_13.invoke(Boolean.TRUE);
            return;
        }
        if (zLIZ) {
            aLambdaS91S0400000_13.invoke(Boolean.TRUE);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            ImTask.callInBackground("MediaLegalityCheckHelper_checkMediaTask", new ACallableS110S0200000_13(taskCompletionSource, mediaModel, 12));
            Task task = taskCompletionSource.getTask();
            Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
            task.continueWith((Continuation) new Continuation() { // from class: X.0HF0
                @Override // bolts.Continuation
                public final /* bridge */ /* synthetic */ Object then(Task task2) {
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        ImTask.callInBackground("MediaLegalityCheckHelper_checkMediaTask", new ACallableS110S0200000_13(taskCompletionSource2, mediaModel, 12));
        Task task2 = taskCompletionSource2.getTask();
        Intrinsics.checkNotNullExpressionValue(task2, "getTask(...)");
        task2.continueWith(new Continuation() { // from class: X.02eE
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task3) {
                Function1<Boolean, Unit> function1 = aLambdaS91S0400000_13;
                Object result = task3.getResult();
                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                function1.invoke(result);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
