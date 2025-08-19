package com.ss.android.ugc.aweme.services.external.ability;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* loaded from: classes5.dex */
public interface IAVInfoService {

    public interface IFilterMedia<T> {
        boolean filter(T t2);
    }

    public interface IGetInfoCallback<T> {
        void finish(T t2);
    }

    public interface VEFrameAvailableListener {
        boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3);
    }

    void audioLegal(String str, IGetInfoCallback<Integer> iGetInfoCallback);

    void audioLegal(List<? extends MusicModel> list, IFilterMedia<Integer> iFilterMedia, IGetInfoCallback<List<MusicModel>> iGetInfoCallback);

    void audioLegal(List<String> list, IGetInfoCallback<List<Integer>> iGetInfoCallback);

    boolean checkFileExists(String str);

    boolean enableAdapterAndroidR();

    Uri getFileUri(String str);

    String getMediaFileAbsolutePath(MediaModel mediaModel);

    void getThumbnail(boolean z, long j, long j2, boolean z2, BitmapFactory.Options options, IGetInfoCallback<Bitmap> iGetInfoCallback);

    void importLegal(Context context, String str, boolean z, int i, int i2, Function3<? super String, ? super Long, ? super Boolean, Unit> function3, Function4<? super String, ? super Long, ? super Integer, ? super String, Unit> function4);

    boolean isImgType(String str);

    void mp3Legal(String str, IGetInfoCallback<Integer> iGetInfoCallback);

    int[] photoInfo(String str);

    void videoCover(AwemeDraft awemeDraft, IGetInfoCallback<Bitmap> iGetInfoCallback);

    void videoFrame(String str, int[] iArr, VEFrameAvailableListener vEFrameAvailableListener);

    void videoFrameForBitmap(String str, int i, int i2, int i3, boolean z, Function1<? super Bitmap, Unit> function1);

    void videoInfo(String str, IGetInfoCallback<IAVProcessService.VideoInfo> iGetInfoCallback);

    void videoInfo(String str, boolean z, IGetInfoCallback<int[]> iGetInfoCallback);
}
