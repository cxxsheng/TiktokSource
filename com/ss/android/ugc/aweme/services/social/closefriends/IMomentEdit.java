package com.ss.android.ugc.aweme.services.social.closefriends;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public interface IMomentEdit {

    public static final class DefaultImpls {
    }

    void destroy();

    Observable<Bitmap> getVideoCoverBitmap(String str);

    void init(Context context);

    void pause();

    void play(MomentShootInfo momentShootInfo, SurfaceView surfaceView, ViewGroup viewGroup, ImageView imageView, Function1<? super Boolean, Unit> function1);

    void replay();

    Object saveBrushToPng(String str, Continuation<? super Boolean> continuation);

    String saveToSystemAlbumFile(String str, String str2, boolean z);

    void stop();
}
