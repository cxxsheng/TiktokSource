package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.AbstractC753930Tb2;
import X.C0L96;
import X.C0R8G;
import X.C0R93;
import X.C0R9E;
import X.C0RJS;
import X.C0T42;
import X.C2268221DjV;
import X.C542850LAq;
import X.C689040Qtf;
import X.C695970RBo;
import X.C697780RIn;
import X.C697790RIo;
import X.C697800RIp;
import X.C701970RYq;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC692890Qzs;
import Y.AObjectS209S0300000_16;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Parcelable;
import android.util.Size;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasGesture;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasBackground;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;
import dmt.av.video.SingleImageCoverBitmapData;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class PostAssembleIntentTask extends AbstractC753930Tb2 {
    public final FragmentActivity a;
    public final C0RJS b;
    public final Function0<InterfaceC687550QrG> c;
    public final Function0<InterfaceC692890Qzs> d;
    public final Function0<RecordRatioApiComponent> e;
    public final Function0<InterfaceC688630Qt0> f;
    public final int g;
    public final List<C689040Qtf<Boolean>> h;
    public final Lazy i;
    public String j;
    public ShortVideoContext k;
    public C695970RBo l;

    /* renamed from: m, reason: collision with root package name */
    public C697780RIn f11555m;
    public C0R93 n;
    public final C697800RIp o;

    public final Size LJFF() {
        return (Size) this.i.getValue();
    }

    public final C697780RIn LJI() {
        C697780RIn c697780RIn = this.f11555m;
        if (c697780RIn != null) {
            return c697780RIn;
        }
        Intrinsics.throwUninitializedPropertyAccessException("metaInfo");
        return null;
    }

    public final C695970RBo LJII() {
        C695970RBo c695970RBo = this.l;
        if (c695970RBo != null) {
            return c695970RBo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preloadIntentInfo");
        return null;
    }

    public final ShortVideoContext LJIIIIZZ() {
        ShortVideoContext shortVideoContext = this.k;
        if (shortVideoContext != null) {
            return shortVideoContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIJ() {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.photo.jump.tasks.PostAssembleIntentTask.LJIIJ():void");
    }

    public void LIZLLL(int i, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        VideoFileInfo videoFileInfo = new VideoFileInfo(LJFF().getWidth(), LJFF().getHeight(), i, 30, 0, -1, -1, -1, 30, false, 0, 0);
        String strLIZ = C2268221DjV.LIZ().LJLJL().LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(File.separator);
        sb.append(C542850LAq.LJII(".mp4"));
        EditPreviewInfo editPreviewInfoLIZ = new C701970RYq(LJFF().getWidth(), LJFF().getHeight(), 12).LIZ(new EditVideoSegment(StringBuilderCache.release(sb), null, videoFileInfo));
        Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
        intent.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
    }

    @Override // X.AbstractC753930Tb2
    public void LIZJ(C0T42 args, C0R93 nodeCallback) {
        String str;
        Object next;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0R9E) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next != null) {
            C0R8G c0r8g = ((C0R9E) next).LIZIZ;
            if (c0r8g != null) {
                str = c0r8g.LIZJ;
            }
            this.j = str;
            Iterator<T> it2 = args.LIZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (next2 instanceof ShortVideoContext) {
                    if (next2 != null) {
                        ShortVideoContext shortVideoContext = (ShortVideoContext) next2;
                        Intrinsics.checkNotNullParameter(shortVideoContext, "<set-?>");
                        this.k = shortVideoContext;
                        Iterator<T> it3 = args.LIZ.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            Object next3 = it3.next();
                            if (next3 instanceof C695970RBo) {
                                if (next3 != null) {
                                    C695970RBo c695970RBo = (C695970RBo) next3;
                                    Intrinsics.checkNotNullParameter(c695970RBo, "<set-?>");
                                    this.l = c695970RBo;
                                    Iterator<T> it4 = args.LIZ.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            break;
                                        }
                                        Object next4 = it4.next();
                                        if (next4 instanceof C0R9E) {
                                            if (next4 != null) {
                                                C0R8G c0r8g2 = ((C0R9E) next4).LIZ;
                                                if (c0r8g2 != null) {
                                                    this.f11555m = new C697780RIn(c0r8g2.LIZJ, c0r8g2.LIZ, c0r8g2.LIZIZ, c0r8g2.LIZLLL, c0r8g2.LJII);
                                                    Bitmap bitmap = c0r8g2.LIZLLL;
                                                    if (bitmap != null && !bitmap.isRecycled()) {
                                                        InfiniComposer.Companion.setFirstFrameUltraBitmap("post_assemble_intent_task", c0r8g2.LIZLLL);
                                                    }
                                                    this.n = nodeCallback;
                                                    LJIIJ();
                                                    return;
                                                }
                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-4000, new Throwable("effectPhotoResult is null, net stop"));
                                                return;
                                            }
                                        }
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.tasks.PhotoTakeTaskWithTwoFrames.TakePhotoResult");
                                }
                            }
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.editframe.SingleImagePreloadIntentInfo");
                    }
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.tasks.PhotoTakeTaskWithTwoFrames.TakePhotoResult");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ(SingleImageCoverBitmapData singleImageCoverBitmapData, Pair<Integer, Integer> pair) {
        PhotoCanvasBackground photoCanvasBackgroundLIZIZ;
        Intent intent = LJII().LIZ;
        intent.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
        intent.putExtra("extract_model", LJIIIIZZ().b.B);
        LivePhotoModel livePhotoModelLJIIJJI = LJIIIIZZ().LJIIJJI();
        if (livePhotoModelLJIIJJI != null) {
            intent.putExtra("extra_live_photo_model", (Parcelable) livePhotoModelLJIIJJI);
        }
        if (singleImageCoverBitmapData != null) {
            intent.putExtra("key_choose_media_item_cover_bitmap_data", (Parcelable) singleImageCoverBitmapData);
        }
        String str = LJIIIIZZ().V3.a;
        if (str != null && str.length() != 0) {
            intent.putExtra(SupportedBusiness.MAIN_BUSINESS.intentKey, LJIIIIZZ().V3.a);
        }
        int i = LJII().LIZIZ;
        LIZLLL(i, intent);
        if (pair.getFirst().intValue() == pair.getSecond().intValue()) {
            C0L96 c0l96 = PhotoCanvasBackground.Companion;
            int iIntValue = pair.getFirst().intValue();
            c0l96.getClass();
            photoCanvasBackgroundLIZIZ = C0L96.LIZ(iIntValue);
        } else {
            C0L96 c0l962 = PhotoCanvasBackground.Companion;
            int iIntValue2 = pair.getFirst().intValue();
            int iIntValue3 = pair.getSecond().intValue();
            c0l962.getClass();
            photoCanvasBackgroundLIZIZ = C0L96.LIZIZ(iIntValue2, iIntValue3);
        }
        CanvasVideoData canvasVideoData = new CanvasVideoData(CollectionsKt__CollectionsJVMKt.listOf(new CanvasSegment(LJI().LIZ, 0L, i)), photoCanvasBackgroundLIZIZ, new CanvasExtra(0, this.g, LJFF().getWidth(), LJFF().getHeight(), i, 0.25f, 10.0f, false, null, null, null, new CanvasGesture(true, true, true, true, 2), new ArrayList(), CollectionsKt__CollectionsKt.emptyList(), null), null, false, null);
        if (LJI().LIZ.length() > 0) {
            canvasVideoData.setPhotoPath(CollectionsKt__CollectionsJVMKt.listOf(LJI().LIZ));
        }
        C697780RIn c697780RInLJI = LJI();
        int width = LJFF().getWidth();
        int height = LJFF().getHeight();
        c697780RInLJI.getClass();
        float fLIZ = C697790RIo.LIZ(new PointF(c697780RInLJI.LIZIZ, c697780RInLJI.LIZJ), new PointF(width, height));
        if (fLIZ != 1.0f) {
            CanvasFilterParam canvasFilterParam = new CanvasFilterParam();
            canvasFilterParam.setScaleFactor(fLIZ);
            canvasFilterParam.setClipIndex(0);
            canvasVideoData.putTransform(canvasFilterParam);
        }
        LJIIIIZZ().C3 = canvasVideoData;
        intent.putExtra("extra_photo_canvas_data", canvasVideoData);
        InterfaceC692890Qzs interfaceC692890QzsInvoke = this.d.invoke();
        if (interfaceC692890QzsInvoke != null) {
            interfaceC692890QzsInvoke.dr0();
            if (!((Boolean) interfaceC692890QzsInvoke.d81().getValue()).booleanValue() || !((Boolean) interfaceC692890QzsInvoke.xb0().getValue()).booleanValue()) {
                LJ(new PostAssembleIntentTask$goEditActivity$1$1(interfaceC692890QzsInvoke), interfaceC692890QzsInvoke.d81(), this.a, intent);
                LJ(new PostAssembleIntentTask$goEditActivity$1$2(interfaceC692890QzsInvoke), interfaceC692890QzsInvoke.xb0(), this.a, intent);
                return;
            }
        }
        C0R93 c0r93 = this.n;
        if (c0r93 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeCallback");
            c0r93 = null;
        }
        c0r93.LIZIZ(LJII(), false);
    }

    public final void LJ(Function1<? super Boolean, Unit> function1, C689040Qtf<Boolean> c689040Qtf, FragmentActivity fragmentActivity, Intent intent) {
        if (c689040Qtf.getValue().booleanValue()) {
            return;
        }
        function1.invoke(Boolean.TRUE);
        ((ArrayList) this.h).add(c689040Qtf);
        c689040Qtf.observe(fragmentActivity, new AObjectS209S0300000_16(c689040Qtf, this, function1, fragmentActivity, intent, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PostAssembleIntentTask(FragmentActivity activity, C0RJS takePhotoService, Function0<? extends InterfaceC687550QrG> cameraApi, Function0<? extends InterfaceC692890Qzs> recordControlApi, Function0<? extends RecordRatioApiComponent> recordRatioApi, Function0<? extends InterfaceC688630Qt0> stickerApi) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(takePhotoService, "takePhotoService");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(recordRatioApi, "recordRatioApi");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        this.a = activity;
        this.b = takePhotoService;
        this.c = cameraApi;
        this.d = recordControlApi;
        this.e = recordRatioApi;
        this.f = stickerApi;
        this.g = 1;
        this.h = new ArrayList();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 389));
        this.o = new C697800RIp();
    }
}
