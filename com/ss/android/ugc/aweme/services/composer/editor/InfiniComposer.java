package com.ss.android.ugc.aweme.services.composer.editor;

import X.C761940Tnx;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.editor.CtrlFirstFrameUltraBmpAction;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniComposer implements Slab, Serializable {
    public static Bitmap duetOriginMaterialCoverBitmap;
    public static Bitmap firstFrameUltraBitmap;
    public Integer albumReselectCode;
    public Audio audio;
    public String enterEditType;
    public HDRComposer hdr;
    public static final Companion Companion = new Companion();
    public static CtrlFirstFrameUltraBmpAction lastAction = CtrlFirstFrameUltraBmpAction.None.INSTANCE;
    public List<PackComposer> packs = new ArrayList();
    public String enterFrom = "";
    public long firstFrameStartTime = System.currentTimeMillis();

    public final Integer getAlbumReselectCode() {
        return this.albumReselectCode;
    }

    public final Audio getAudio() {
        return this.audio;
    }

    public final String getEnterEditType() {
        return this.enterEditType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final long getFirstFrameStartTime() {
        return this.firstFrameStartTime;
    }

    public final HDRComposer getHdr() {
        return this.hdr;
    }

    public final List<PackComposer> getPacks() {
        return this.packs;
    }

    public static final class Companion {
        public final synchronized Bitmap getDuetOriginCoverBitmap() {
            return InfiniComposer.duetOriginMaterialCoverBitmap;
        }

        public final synchronized FirstFrameUltraBmpData getFirstFrameUltraBmpData() {
            return new FirstFrameUltraBmpData(InfiniComposer.lastAction, InfiniComposer.firstFrameUltraBitmap);
        }

        public final synchronized void clearDuetOriginCoverBitmap() {
            Bitmap bitmap = InfiniComposer.duetOriginMaterialCoverBitmap;
            if (bitmap != null) {
                bitmap.recycle();
            }
            InfiniComposer.duetOriginMaterialCoverBitmap = null;
            ToolsLogUtil.i(C761940Tnx.LIZIZ, "InfiniComposer", "clearDuetOriginCoverBitmap");
        }

        public final synchronized void setDuetOriginCoverBitmap(Bitmap bitmap) {
            InfiniComposer.duetOriginMaterialCoverBitmap = bitmap;
            C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDuetOriginCoverBitmap, bitmap:");
            sb.append(bitmap);
            ToolsLogUtil.i(c761940Tnx, "InfiniComposer", StringBuilderCache.release(sb));
        }

        public final synchronized void clearFirstFrameUltraBitmap(String scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            InfiniComposer.lastAction = new CtrlFirstFrameUltraBmpAction.Clear(scene);
            InfiniComposer.firstFrameUltraBitmap = null;
            clearDuetOriginCoverBitmap();
            C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearFirstFrameUltraBitmap, scene:");
            sb.append(scene);
            ToolsLogUtil.i(c761940Tnx, "InfiniComposer", StringBuilderCache.release(sb));
        }

        public final synchronized void setFirstFrameUltraBitmap(String scene, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            InfiniComposer.lastAction = new CtrlFirstFrameUltraBmpAction.Set(scene);
            InfiniComposer.firstFrameUltraBitmap = bitmap;
            C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setFirstFrameUltraBitmap, scene:");
            sb.append(scene);
            sb.append(", bitmap:");
            sb.append(bitmap);
            ToolsLogUtil.i(c761940Tnx, "InfiniComposer", StringBuilderCache.release(sb));
        }
    }

    public final void setAlbumReselectCode(Integer num) {
        this.albumReselectCode = num;
    }

    public final void setEnterEditType(String str) {
        this.enterEditType = str;
    }

    public final void setFirstFrameStartTime(long j) {
        this.firstFrameStartTime = j;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final Audio audio(Function1<? super Audio, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Audio audio = new Audio();
        initSlab(audio, init);
        return audio;
    }

    public final HDRComposer hdr(Function1<? super HDRComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        HDRComposer hDRComposer = new HDRComposer();
        initHDR(hDRComposer, init);
        return hDRComposer;
    }

    public final PackComposer pack(Function1<? super PackComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PackComposer packComposer = new PackComposer();
        initPack(packComposer, init);
        return packComposer;
    }

    public final Audio audio(Audio audio) {
        this.audio = audio;
        if (audio == null) {
            return new Audio();
        }
        return audio;
    }

    private final <T extends HDRComposer> T initHDR(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.hdr = t2;
        return t2;
    }

    private final <T extends PackComposer> T initPack(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.packs.add(t2);
        return t2;
    }

    private final <T extends Slab> T initSlab(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        if (t2 instanceof Audio) {
            this.audio = (Audio) t2;
        }
        return t2;
    }
}
