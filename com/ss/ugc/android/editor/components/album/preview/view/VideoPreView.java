package com.ss.ugc.android.editor.components.album.preview.view;

import X.C0LW1;
import X.C0LW2;
import X.C0SV7;
import X.C1AT8;
import X.C1ATB;
import X.C2183891ASi;
import X.C2308371FHc;
import X.C723210SIi;
import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import com.ss.ugc.android.editor.components.album.preview.view.VideoPreView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VideoPreView extends C1AT8 {
    public C2308371FHc LJII;
    public TextureView LJIIIIZZ;
    public Surface LJIIIZ;
    public ImageView LJIIJ;
    public boolean LJIIJJI;
    public final VideoPreView$lifecycleObserver$1 LJIIL;

    @Override // X.C1AT8
    public final LifecycleObserver LIZJ() {
        return this.LJIIL;
    }

    public final ViewGroup LJIIJ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d0f4f, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.C1AT8
    public final void LIZ() {
        if (this.LJIIJJI) {
            return;
        }
        this.LJIIJJI = true;
        C2308371FHc c2308371FHc = this.LJII;
        if (c2308371FHc != null) {
            Message messageObtain = Message.obtain(c2308371FHc.LJFF);
            messageObtain.what = 3;
            messageObtain.sendToTarget();
        }
        C2308371FHc c2308371FHc2 = this.LJII;
        if (c2308371FHc2 != null) {
            Message messageObtain2 = Message.obtain(c2308371FHc2.LJFF);
            messageObtain2.what = 4;
            messageObtain2.sendToTarget();
        }
        Surface surface = this.LJIIIZ;
        if (surface != null) {
            surface.release();
        }
    }

    public final void LJII() {
        ViewGroup viewGroupLJIIJ = LJIIJ();
        Intrinsics.checkNotNullParameter(viewGroupLJIIJ, "<set-?>");
        this.LIZLLL = viewGroupLJIIJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id._4j5_res_0x7f0ac640);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIIZZ = (TextureView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.ntw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIJ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    public final void LJIIIZ() {
        C2308371FHc c2308371FHc;
        if (!this.LJIIJJI && (c2308371FHc = this.LJII) != null) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.al.pre2.pla10.vid29", "ispla2", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!c2308371FHc.LIZ.isPlaying()) {
                if (c2308371FHc.LJI) {
                    Message messageObtain = Message.obtain(c2308371FHc.LJFF);
                    messageObtain.what = 1;
                    messageObtain.sendToTarget();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1AT7] */
    @Override // X.C1AT8
    public final void LJFF() {
        C0LW2 c0lw2;
        MediaItem mediaItem = this.LJ;
        if (mediaItem != null) {
            ImageView imageView = this.LJIIJ;
            if (imageView != null) {
                imageView.setVisibility(0);
                Uri uri = mediaItem.d;
                int measuredWidth = imageView.getMeasuredWidth();
                int measuredHeight = imageView.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    int iMin = Math.min(imageView.getMeasuredWidth(), measuredWidth);
                    int iMin2 = Math.min(imageView.getMeasuredHeight(), measuredHeight);
                    C0LW1 c0lw1 = new C0LW1();
                    c0lw1.LIZIZ(iMin);
                    c0lw1.LIZ(iMin2);
                    c0lw2 = new C0LW2(c0lw1);
                } else {
                    C0LW1 c0lw12 = new C0LW1();
                    c0lw12.LIZIZ(imageView.getMeasuredWidth());
                    c0lw12.LIZ(imageView.getMeasuredHeight());
                    c0lw2 = new C0LW2(c0lw12);
                }
                Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
                C0SV7 c0sv7LIZIZ = C723210SIi.LIZ().LIZIZ();
                if (c0sv7LIZIZ != null) {
                    Context context = imageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    c0sv7LIZIZ.LIZLLL(context, string, imageView, c0lw2);
                }
            }
            C2308371FHc c2308371FHc = new C2308371FHc();
            this.LJII = c2308371FHc;
            String str = mediaItem.c;
            c2308371FHc.LJ();
            c2308371FHc.LIZLLL(str);
            c2308371FHc.LJFF(new C1ATB() { // from class: X.1AT7
                @Override // X.C1ATB, X.C1FHV
                public final void onError() {
                    super.onError();
                    this.LIZ.getClass();
                }

                @Override // X.C1ATB, X.C1FHV
                public final void onRenderStart() {
                    ImageView imageView2 = this.LIZ.LJIIJ;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                }

                @Override // X.C1ATB, X.C1FHV
                public final void LIZIZ(C2308371FHc player) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    this.LIZ.getClass();
                    VideoPreView videoPreView = this.LIZ;
                    if (videoPreView.LIZJ.b.getValue() != videoPreView.LJ) {
                        player.LIZJ();
                    }
                    VideoPreView videoPreView2 = this.LIZ;
                    int iLIZIZ = player.LIZIZ();
                    int iLIZ = player.LIZ();
                    videoPreView2.getClass();
                    if (iLIZIZ > 0 && iLIZ > 0) {
                        WindowManager windowManager = (WindowManager) videoPreView2.LIZ.getSystemService("window");
                        Point point = new Point();
                        windowManager.getDefaultDisplay().getRealSize(point);
                        int i = point.y;
                        WindowManager windowManager2 = (WindowManager) videoPreView2.LIZ.getSystemService("window");
                        Point point2 = new Point();
                        windowManager2.getDefaultDisplay().getRealSize(point2);
                        int i2 = point2.x;
                        WindowManager windowManager3 = (WindowManager) videoPreView2.LIZ.getSystemService("window");
                        windowManager3.getDefaultDisplay().getRealSize(new Point());
                        float f = iLIZ;
                        float f2 = iLIZIZ;
                        float f3 = (r1.x * f) / f2;
                        float f4 = i;
                        if (f3 >= f4) {
                            i2 = (int) ((f4 * f2) / f);
                        } else {
                            i = (int) f3;
                        }
                        TextureView textureView = videoPreView2.LJIIIIZZ;
                        TextureView textureView2 = null;
                        if (textureView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textureView");
                            textureView = null;
                        }
                        ViewGroup.LayoutParams layoutParams = textureView.getLayoutParams();
                        if (layoutParams != null) {
                            if (layoutParams.width != i2 || layoutParams.height != i) {
                                layoutParams.width = i2;
                                layoutParams.height = i;
                                TextureView textureView3 = videoPreView2.LJIIIIZZ;
                                if (textureView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("textureView");
                                } else {
                                    textureView2 = textureView3;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textureView2, layoutParams);
                            }
                        }
                    }
                }
            });
            TextureView textureView = this.LJIIIIZZ;
            if (textureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureView");
                textureView = null;
            }
            textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.1ATA
                @Override // android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture texture, int i, int i2) {
                    Intrinsics.checkNotNullParameter(texture, "texture");
                    VideoPreView videoPreView = this.a;
                    final C2308371FHc c2308371FHc2 = videoPreView.LJII;
                    if (c2308371FHc2 != null) {
                        final Surface surface = new Surface(texture);
                        videoPreView.LJIIIZ = surface;
                        c2308371FHc2.LJFF.post(new Runnable() { // from class: X.18iI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    if (!surface.isValid()) {
                                        return;
                                    }
                                    c2308371FHc2.LIZ.setSurface(surface);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.al.pre2.pla10.VideoPlayer$setSurface$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // X.C1AT8
    public final void LIZLLL(MediaItem mediaItem) {
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        if (Intrinsics.areEqual(mediaItem, this.LJ)) {
            LJIIIZ();
        } else {
            LJIIIIZZ(true);
        }
    }

    @Override // X.C1AT8
    public final void LJ(boolean z) {
        if (z && this.LIZJ.b.getValue() == this.LJ) {
            LJIIIZ();
        } else {
            LJIIIIZZ(false);
        }
    }

    public final void LJIIIIZZ(boolean z) {
        C2308371FHc c2308371FHc;
        if (!this.LJIIJJI && (c2308371FHc = this.LJII) != null) {
            try {
                if (c2308371FHc.LIZ.isPlaying()) {
                    c2308371FHc.LIZJ();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.al.pre2.pla10.vid29", "ispla2", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (c2308371FHc.LJII && z) {
                Message messageObtain = Message.obtain(c2308371FHc.LJFF);
                messageObtain.what = 6;
                messageObtain.obj = 0;
                messageObtain.sendToTarget();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.ugc.android.editor.components.album.preview.view.VideoPreView$lifecycleObserver$1] */
    public VideoPreView(Context context, LifecycleOwner lifecycleOwner, C2183891ASi materialPreViewModel) {
        super(context, lifecycleOwner, materialPreViewModel);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(materialPreViewModel, "materialPreViewModel");
        this.LJIIL = new ByteXGenericLifecycleObserver() { // from class: com.ss.ugc.android.editor.components.album.preview.view.VideoPreView$lifecycleObserver$1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.LJIIIIZZ(false);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                VideoPreView videoPreView = this.a;
                if (videoPreView.LIZJ.b.getValue() == videoPreView.LJ) {
                    this.a.LJIIIZ();
                } else {
                    this.a.LJIIIIZZ(false);
                }
            }
        };
    }
}
