package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C0S11;
import X.C0S1H;
import X.C0S1N;
import X.C0S1O;
import X.C0S4D;
import X.C0S4N;
import X.C1114490f00;
import X.C631960Ojn;
import X.C680150QfK;
import X.C680170QfM;
import X.C712410RqG;
import X.C713220RrZ;
import X.C713810RsW;
import X.C713820RsX;
import X.C713840RsZ;
import X.C733290Siq;
import X.C733320Sit;
import X.C733480Sj9;
import X.C737430SpW;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC730860Sev;
import X.InterfaceC732810Si4;
import X.InterfaceC732900SiD;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VESize;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ASVEEditorDelegate implements InterfaceC732900SiD, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Lazy c;

    @Override // X.InterfaceC732900SiD
    public final Map<String, String> LIZLLL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJ(HashSet excludeUuid, String str) {
        Intrinsics.checkNotNullParameter(excludeUuid, "excludeUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJII() {
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIIIZZ(long j, long j2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIIZ(Object obj, String str, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIJJLI(int i, int i2, String uuid, String str, String text, List list) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LJJI(String uuid, float f, float f2, float f3, float f4, float f5, Integer num, String str, List<TextContent> list) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return true;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIII(float f, float f2, Float f3, Float f4, String packUuid, String cutoutUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(cutoutUuid, "cutoutUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJ(int i, String str, boolean z) {
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJL(String uuid, String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIL(float f, float f2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final String LJJIZ(String path, List<String> idList, List<String> pathList, float f, float f2, Map<Integer, String> name, int i, String str, Float f3, Float f4, Long l, Long l2, List<Pair<Integer, Integer>> list, String str2, String str3, String str4, Integer num, Map<Integer, Integer> map, Map<Integer, Integer> map2, Map<Integer, Integer> map3, Map<Integer, String> map4, Map<Integer, String> map5, String str5, String tabId) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(idList, "idList");
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return "";
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJ(String uuid, int i, Integer num, Integer num2, Integer num3, String str, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJI(float f, float f2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJI(String packUuid, String cutoutUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(cutoutUuid, "cutoutUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJIZL(int i, int i2, String str, String uuid, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJJ(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final NLETrackSlot LJJJJJL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJL(NLETrackSlot segment, String str, String str2) {
        Intrinsics.checkNotNullParameter(segment, "segment");
    }

    @Override // X.InterfaceC732900SiD
    public final float LJJJJLI(String packUuid, String pipUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(pipUuid, "pipUuid");
        return 1.0f;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJLIIL(float f, float f2, Float f3, Float f4, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIJL(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIJLLLLLLLZ(String stickerId, String str) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
    }

    @Override // X.InterfaceC732900SiD
    public final String LJJLIIJ(String str, UtteranceWithWords word, C0S4N style, float f) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(style, "style");
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIL(String uuid, String str, boolean z) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJZ(String str, String slotUUID) {
        Intrinsics.checkNotNullParameter(slotUUID, "slotUUID");
    }

    @Override // X.InterfaceC732900SiD
    public final float LJJZZI(String packUuid, String pipUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(pipUuid, "pipUuid");
        return 0.0f;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJL(String str, String cutoutUuid) {
        Intrinsics.checkNotNullParameter(cutoutUuid, "cutoutUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final TextTemplateParams LJLI(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLIIIL(float f, float f2, float f3, float f4, String packUuid, String pipUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(pipUuid, "pipUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLIIL(String str, List<C0S4N> list) {
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLIL(String uuid, Integer num, String backgroundColor, String foregroundColor, boolean z, String outlineColor, double d2, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(foregroundColor, "foregroundColor");
        Intrinsics.checkNotNullParameter(outlineColor, "outlineColor");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLILLLLZI(String stickerUuid, String str, String str2) {
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLJJL(int i, int i2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LJLJLLL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return false;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLLJ(int i, int i2, int i3, String uuid, String text, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLLLLLL() {
    }

    @Override // X.InterfaceC732900SiD
    public final void LJZ(String str, boolean z) {
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LJZL(String str) {
        return false;
    }

    @Override // X.InterfaceC732900SiD
    public final void LLD(float f, float f2, float f3, float f4, String packUuid, String pipUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(pipUuid, "pipUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LLF(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LLFF(String str) {
    }

    @Override // X.InterfaceC732900SiD
    public final void LLFII(String str, C0S4N c0s4n) {
    }

    @Override // X.InterfaceC732900SiD
    public final void LLIFFJFJJ(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final boolean isPlaying() {
        return true;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC732900SiD
    public final InterfaceC732810Si4 LJIILL() {
        return (InterfaceC732810Si4) this.c.getValue();
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLJJLL() {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            c0s1hLLII.pause();
        }
    }

    @Override // X.InterfaceC732900SiD
    public final int getDuration() {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.getDuration();
        }
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final void pause() {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            c0s1hLLII.pause();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ASVEEditorDelegate.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public final C0S1H LLII() {
        return (C0S1H) ((InterfaceC716520Rwt) this.b.getValue(this, d[0])).Ll().getValue();
    }

    public final C712410RqG LLIIII() {
        C1114490f00 c1114490f00;
        C0S1H c0s1hLLII = LLII();
        if (!(c0s1hLLII instanceof C1114490f00) || (c1114490f00 = (C1114490f00) c0s1hLLII) == null) {
            return null;
        }
        return c1114490f00.LLJJIJI();
    }

    @Override // X.InterfaceC732900SiD
    public final void LIZ(int i) {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            c0s1hLLII.play();
        }
    }

    @Override // X.InterfaceC732900SiD
    public final String[] LJIIJ(String str) {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.getVideoPaths();
        }
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final VEEditor.VEState LJJIIJZLJL(String str) {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.getState();
        }
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJJJZ(String str) {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.LLIL();
        }
        return -1;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJLL(String str) {
        C0S11 c0s11LJII;
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            c0s11LJII.LJIJ();
        }
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLIIIJ(String str) {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.getDuration();
        }
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLIIIJLJLI(String str) {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.LJIILL();
        }
        return -1;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLLILLLL(String str) {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.LJJJJI();
        }
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLLL(String str) {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.getCurPosition();
        }
        return 0;
    }

    public ASVEEditorDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1103));
    }

    @Override // X.InterfaceC732900SiD
    public final VESize LJIILIIL(String str) {
        VESize vESizeLJII;
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII == null || (vESizeLJII = c0s1hLLII.LJII()) == null) {
            return new VESize(0, 0);
        }
        return vESizeLJII;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJIILLIIL(String str) {
        C0S11 c0s11LJII;
        C0S1N c0s1nLIZ;
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null && (c0s1nLIZ = c0s11LJII.LIZ()) != null) {
            return c0s1nLIZ.LIZIZ();
        }
        return -1;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLLI(String str) {
        C0S11 c0s11LJII;
        C0S1N c0s1nLIZ;
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null && (c0s1nLIZ = c0s11LJII.LIZ()) != null) {
            return c0s1nLIZ.LIZ();
        }
        return -1;
    }

    @Override // X.InterfaceC732900SiD
    public final VESize LJJIIJ(String str) {
        VESize vESizeLJJ;
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII == null || (vESizeLJJ = c0s1hLLII.LJJ()) == null) {
            C680150QfK c680150QfK = this.b;
            KProperty<?>[] kPropertyArr = d;
            return new VESize(((InterfaceC716520Rwt) c680150QfK.getValue(this, kPropertyArr[0])).G61(), ((InterfaceC716520Rwt) this.b.getValue(this, kPropertyArr[0])).RF());
        }
        return vESizeLJJ;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJ(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIJJI(String str, boolean z) {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            c0s1hLLII.LJIIL(z);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIJ(C733320Sit callback, String str) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            c0s1hLLII.LLIIIZ(callback);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJII(int i, String str) {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.LJJJJLI(i);
        }
        return -1;
    }

    @Override // X.InterfaceC732900SiD
    public final List<Object> LJJL(String str, String stickerUuid) {
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLI(int i, String str) {
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.LJJIJL(i);
        }
        return -1;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIIJ(C733320Sit callback, String str) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            c0s1hLLII.LJJJI(callback);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final float LIZIZ(String uuid, String str) {
        C0S11 c0s11LJII;
        C0S1N c0s1nLIZ;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null && (c0s1nLIZ = c0s11LJII.LIZ()) != null) {
            return c0s1nLIZ.LJIIIIZZ(uuid);
        }
        return 1.0f;
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LIZJ(String uuid, String str) {
        C0S11 c0s11LJII;
        C0S1N c0s1nLIZ;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null && (c0s1nLIZ = c0s11LJII.LIZ()) != null) {
            return c0s1nLIZ.LJFF(uuid);
        }
        return false;
    }

    @Override // X.InterfaceC732900SiD
    public final float[] LJIL(String packUuid, String pipUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(pipUuid, "pipUuid");
        return new float[]{0.0f, 1.0f, 1.0f, 0.0f};
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJIIZI(String str, String str2) {
        C0S11 c0s11LJII;
        C0S1N c0s1nLIZ;
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null && (c0s1nLIZ = c0s11LJII.LIZ()) != null) {
            return c0s1nLIZ.LJI(str);
        }
        return -1;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJIL(String uuid, String str) {
        C0S11 c0s11LJII;
        BaseStickerParams baseStickerParamsLJIJI;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null && (baseStickerParamsLJIJI = c0s11LJII.LJIJI(uuid)) != null) {
            c0s11LJII.LJIJJLI(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final float LJJLL(String uuid, String str) {
        C0S11 c0s11LJII;
        C0S1N c0s1nLIZ;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null && (c0s1nLIZ = c0s11LJII.LIZ()) != null) {
            return c0s1nLIZ.LJ(uuid);
        }
        return 0.0f;
    }

    @Override // X.InterfaceC732900SiD
    public final String LJLJI(String uuid, String str) {
        C0S11 c0s11LJII;
        C0S1N c0s1nLIZ;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null && (c0s1nLIZ = c0s11LJII.LIZ()) != null) {
            return c0s1nLIZ.LIZJ(uuid);
        }
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLJL(String uuid, String str) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            return c0s11LJII.LJI(uuid);
        }
        return -1;
    }

    @Override // X.InterfaceC732900SiD
    public final void LL(String uuid, String str) {
        C0S11 c0s11LJII;
        C0S1N c0s1nLIZ;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null && (c0s1nLIZ = c0s11LJII.LIZ()) != null) {
            c0s1nLIZ.LJIIIZ(uuid);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final float[] LJFF(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII == null) {
            return new float[]{0.0f, 1.0f, 1.0f, 0.0f};
        }
        return c712410RqGLLIIII.LJII().LIZ().LJIIJ(uuid);
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LJJIFFI(String uuid, String packUuid) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            return c0s11LJII.LIZ().LJIILJJIL(uuid);
        }
        return false;
    }

    @Override // X.InterfaceC732900SiD
    public final String LJJIJIL(String path, String curPackUuid) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            C713840RsZ c713840RsZ = new C713840RsZ(0);
            c713840RsZ.LJIIJJI = path;
            c713840RsZ.LJFF = 0.0f;
            c713840RsZ.LJI = 0.0f;
            c713840RsZ.LJIIL = 1.0f;
            c713840RsZ.LJIILIIL = 1.0f;
            c713840RsZ.LJIIIZ = 1000.0f;
            c713840RsZ.LIZJ = 39999;
            return c0s11LJII.LJJJIL(c713840RsZ);
        }
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJZI(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null) {
            BaseStickerParams baseStickerParamsLJIJI = c712410RqGLLIIII.LJII().LJIJI(uuid);
            if (baseStickerParamsLJIJI instanceof C713810RsW) {
                ((C713810RsW) baseStickerParamsLJIJI).LJIILLIIL = null;
                c712410RqGLLIIII.LJII().LJIJJLI(baseStickerParamsLJIJI);
            } else {
                if (!(baseStickerParamsLJIJI instanceof C713840RsZ)) {
                    return;
                }
                ((C713840RsZ) baseStickerParamsLJIJI).LJIILJJIL = null;
                c712410RqGLLIIII.LJII().LJIJJLI(baseStickerParamsLJIJI);
            }
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJI(String uuid, String str, Function1<? super Map<String, float[]>, Unit> callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(null);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLJ(List uuids, float f, String str) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            c0s11LJII.LJIIIZ(f, uuids);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJZZIII(String nleAudioTrackUuid, float f, String str) {
        AudioParams audioParams;
        Intrinsics.checkNotNullParameter(nleAudioTrackUuid, "nleAudioTrackUuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (audioParams = c712410RqGLLIIII.LJFF().get(nleAudioTrackUuid)) != null) {
            audioParams.LJII = f;
            c712410RqGLLIIII.LJFF().LJJ(audioParams);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLZ(int i, VEEditor.SEEK_MODE flags, String str) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.LJJJJZ(i, flags);
        }
        return -1;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIL(String uuid, String str, Function1<? super float[], Unit> callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII == null) {
            callback.invoke(null);
        } else {
            c712410RqGLLIIII.LJII().LIZ().LJII(uuid, callback);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIILJJIL(String uuid, float f, String str) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            BaseStickerParams baseStickerParamsLJIJI = c0s11LJII.LJIJI(uuid);
            if (baseStickerParamsLJIJI != null) {
                baseStickerParamsLJIJI.LJIIIIZZ = f;
                c0s11LJII.LJIJJLI(baseStickerParamsLJIJI);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[InfoStickerEditorVEImpl:alpha] error: ");
            sb.append(uuid);
            sb.append(", ");
            sb.append(baseStickerParamsLJIJI);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJ(String uuid, float f, String str) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            BaseStickerParams baseStickerParamsLJIJI = c0s11LJII.LJIJI(uuid);
            if (baseStickerParamsLJIJI != null) {
                baseStickerParamsLJIJI.LJII = f;
                c0s11LJII.LJIJJLI(baseStickerParamsLJIJI);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[InfoStickerEditorVEImpl:rotateSticker] error: ");
            sb.append(uuid);
            sb.append(", ");
            sb.append(baseStickerParamsLJIJI);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIIZ(int i, String uuid, String str) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            BaseStickerParams baseStickerParamsLJIJI = c0s11LJII.LJIJI(uuid);
            if (baseStickerParamsLJIJI != null) {
                baseStickerParamsLJIJI.LIZJ = i;
                c0s11LJII.LJIJJLI(baseStickerParamsLJIJI);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[InfoStickerEditorVEImpl:updateStickerLayer] error: ");
            sb.append(uuid);
            sb.append(", ");
            sb.append(baseStickerParamsLJIJI);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC732900SiD
    public final String LJJJLZIJ(String uuid, String str, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null) {
            BaseStickerParams baseStickerParamsLJIJI = c712410RqGLLIIII.LJII().LJIJI(uuid);
            if (baseStickerParamsLJIJI instanceof C0S1O) {
                ((C0S1O) baseStickerParamsLJIJI).LJIIJJI = str;
                c712410RqGLLIIII.LJII().LJIJJLI(baseStickerParamsLJIJI);
            }
        }
        return uuid;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJZ(int i, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null) {
            BaseStickerParams baseStickerParamsLJIJI = c712410RqGLLIIII.LJII().LJIJI(uuid);
            if (baseStickerParamsLJIJI instanceof C713820RsX) {
                ((C713820RsX) baseStickerParamsLJIJI).LJIIZILJ = Integer.valueOf(i);
                c712410RqGLLIIII.LJII().LJIJJLI(baseStickerParamsLJIJI);
            }
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIJJIZ(String nleAudioTrackUuid, String str, String str2) {
        AudioParams audioParams;
        AudioParams audioParamsLIZJ;
        Intrinsics.checkNotNullParameter(nleAudioTrackUuid, "nleAudioTrackUuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null) {
            if (TextUtils.isEmpty(nleAudioTrackUuid) && str != null && (audioParamsLIZJ = c712410RqGLLIIII.LJFF().LIZJ(str)) != null) {
                c712410RqGLLIIII.LJFF().LJJLIIIIJ(audioParamsLIZJ);
            }
            if (!TextUtils.isEmpty(nleAudioTrackUuid) && (audioParams = c712410RqGLLIIII.LJFF().get(nleAudioTrackUuid)) != null) {
                c712410RqGLLIIII.LJFF().LJJLIIIIJ(audioParams);
            }
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLLLL(List uuids, float f, String str) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        Iterator it = uuids.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            C712410RqG c712410RqGLLIIII = LLIIII();
            if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
                c0s11LJII.LJJIJ(f, str2);
            }
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LLI(String uuid, float f, String str) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            BaseStickerParams baseStickerParamsLJIJI = c0s11LJII.LJIJI(uuid);
            if (baseStickerParamsLJIJI != null) {
                baseStickerParamsLJIJI.LJIIIZ *= f;
                c0s11LJII.LJIJJLI(baseStickerParamsLJIJI);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[InfoStickerEditorVEImpl:scaleSticker] error: ");
            sb.append(uuid);
            sb.append(", ");
            sb.append(baseStickerParamsLJIJI);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJZI(String uuid, String str, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        ByteBuffer[] byteBufferArr = new ByteBuffer[1];
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null) {
            c712410RqGLLIIII.LJII().LIZ().LIZLLL(uuid, byteBufferArr);
            C631960Ojn.LIZIZ(str, byteBufferArr[0]);
            BaseStickerParams baseStickerParamsLJIJI = c712410RqGLLIIII.LJII().LJIJI(uuid);
            if (baseStickerParamsLJIJI instanceof C713810RsW) {
                ((C713810RsW) baseStickerParamsLJIJI).LJIILLIIL = str;
                c712410RqGLLIIII.LJII().LJIJJLI(baseStickerParamsLJIJI);
            } else {
                if (!(baseStickerParamsLJIJI instanceof C713840RsZ)) {
                    return;
                }
                ((C713840RsZ) baseStickerParamsLJIJI).LJIILJJIL = str;
                c712410RqGLLIIII.LJII().LJIJJLI(baseStickerParamsLJIJI);
            }
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJIIJI(long j, long j2, String uuid, String str) {
        C0S11 c0s11LJII;
        BaseStickerParams baseStickerParamsLJIJI;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null && (baseStickerParamsLJIJI = c0s11LJII.LJIJI(uuid)) != null) {
            baseStickerParamsLJIJI.LIZLLL = j;
            baseStickerParamsLJIJI.LJ = j2;
            c0s11LJII.LJIJJLI(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJLIJ(String uuid, String str, Float f, Float f2) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            c0s11LJII.LJIIJJI(uuid, f, f2);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLIIIJILLIZJL(int i, VEEditor.SEEK_MODE flags, InterfaceC730860Sev interfaceC730860Sev, String str) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.LLIZLLLIL(i, flags, interfaceC730860Sev);
        }
        return -1;
    }

    @Override // X.InterfaceC732900SiD
    public final String LJIJI(float f, String str, String str2, C733290Siq c733290Siq) {
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null) {
            C0S1O c0s1o = new C0S1O(null);
            if (c733290Siq != null) {
                c0s1o.LJFF = c733290Siq.LIZ;
                c0s1o.LJI = c733290Siq.LIZIZ;
            }
            c0s1o.LJIIIZ = f;
            c0s1o.LJIIJJI = str;
            return c712410RqGLLIIII.LJII().LJJJJZ(c0s1o);
        }
        return "";
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJIIJIL(int i, String uuid, String text, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(text, "text");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null) {
            BaseStickerParams baseStickerParamsLJIJI = c712410RqGLLIIII.LJII().LJIJI(uuid);
            if (baseStickerParamsLJIJI instanceof C713220RrZ) {
                ((C713220RrZ) baseStickerParamsLJIJI).LJIIL = text;
                c712410RqGLLIIII.LJII().LJIJJLI(baseStickerParamsLJIJI);
            }
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLJJI(long j, long j2, String uuid, String str) {
        BaseStickerParams baseStickerParamsLJIJI;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (baseStickerParamsLJIJI = c712410RqGLLIIII.LJII().LJIJI(uuid)) != null) {
            baseStickerParamsLJIJI.LIZLLL = j;
            baseStickerParamsLJIJI.LJ = j2;
            c712410RqGLLIIII.LJII().LJIJJLI(baseStickerParamsLJIJI);
            c712410RqGLLIIII.LJII().LIZ().LJIILLIIL(uuid);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LLFFF(List<String> uuids, Float f, Float f2, String str, boolean z) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            c0s11LJII.LJIIL(uuids, f, f2);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLJLI(int[] timeStamps, int i, int i2, VEEditor.GET_FRAMES_FLAGS flags, C0S4D listener, String str) {
        Intrinsics.checkNotNullParameter(timeStamps, "timeStamps");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0S1H c0s1hLLII = LLII();
        if (c0s1hLLII != null) {
            return c0s1hLLII.LJLJJL(timeStamps, i, i2, flags, listener);
        }
        return -1;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIJJI(float f, float f2, Float f3, Float f4, String uuid, String str) {
        BaseStickerParams baseStickerParamsLJIJI;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (baseStickerParamsLJIJI = c712410RqGLLIIII.LJII().LJIJI(uuid)) != null) {
            c712410RqGLLIIII.LJII().LJIIJJI(uuid, Float.valueOf(baseStickerParamsLJIJI.LJFF + f), Float.valueOf(baseStickerParamsLJIJI.LJI + f2));
            if (f3 != null) {
                baseStickerParamsLJIJI.LJIIIZ = f3.floatValue();
            }
            if (f4 != null) {
                baseStickerParamsLJIJI.LJII = f4.floatValue();
            }
            if (f3 != null || f4 != null) {
                c712410RqGLLIIII.LJII().LJIJJLI(baseStickerParamsLJIJI);
            }
        }
    }

    @Override // X.InterfaceC732900SiD
    public final String LJJJJLL(String path, String str, String[] strArr, float f, String curPackUuid, Pair<Integer, Integer> pair, String str2, C733480Sj9 c733480Sj9) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            C713810RsW c713810RsW = new C713810RsW(0);
            c713810RsW.LJIIJJI = path;
            c713810RsW.LJIILJJIL = str;
            c713810RsW.LJIIL = strArr;
            c713810RsW.LJIIIIZZ = f;
            return c0s11LJII.LJJIJLIJ(c713810RsW);
        }
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIZILJ(String uuid, int i, Integer num, Integer num2, Integer num3, String str, String str2, String str3, int i2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final String LJLJLJ(String path, float f, float f2, float f3, float f4, float f5, float f6, String curPackUuid, Pair<Integer, Integer> pair) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null && (c0s11LJII = c712410RqGLLIIII.LJII()) != null) {
            C713840RsZ c713840RsZ = new C713840RsZ(0);
            c713840RsZ.LJIIJJI = path;
            c713840RsZ.LJFF = f;
            c713840RsZ.LJI = f2;
            c713840RsZ.LJIIL = f3;
            c713840RsZ.LJIILIIL = f4;
            return c0s11LJII.LJJJIL(c713840RsZ);
        }
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final void LLFZ(String uuid, float f, float f2, float f3, float f4, float f5, Long l, Long l2, Integer num, String str, List<TextContent> list) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null) {
            BaseStickerParams baseStickerParamsLJIJI = c712410RqGLLIIII.LJII().LJIJI(uuid);
            if (baseStickerParamsLJIJI instanceof C713220RrZ) {
                baseStickerParamsLJIJI.LJFF = f;
                baseStickerParamsLJIJI.LJI = f2;
                baseStickerParamsLJIJI.LJIIIZ = f3;
                baseStickerParamsLJIJI.LJII = f4;
                if (l != null) {
                    baseStickerParamsLJIJI.LIZLLL = l.longValue();
                }
                if (l2 != null) {
                    baseStickerParamsLJIJI.LJ = l2.longValue();
                }
                if (num != null) {
                    baseStickerParamsLJIJI.LIZJ = num.intValue();
                }
                c712410RqGLLIIII.LJII().LJIJJLI(baseStickerParamsLJIJI);
            }
        }
    }

    @Override // X.InterfaceC732900SiD
    public final String LJIJJ(String path, List<String> idList, List<String> pathList, float f, float f2, Map<Integer, String> name, int i, Map<Integer, Integer> map, Map<Integer, Integer> map2, Map<Integer, Integer> map3, Map<Integer, String> map4, String str, String str2, List<? extends NLEStyText> list, Float f3, Float f4, String str3, String tabId, Long l, Long l2) {
        long jLongValue;
        long jLongValue2;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(idList, "idList");
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C712410RqG c712410RqGLLIIII = LLIIII();
        if (c712410RqGLLIIII != null) {
            C713220RrZ c713220RrZ = new C713220RrZ(path);
            c713220RrZ.LJIILIIL = idList;
            c713220RrZ.LJIILJJIL = pathList;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            c713220RrZ.LIZLLL = jLongValue;
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                if (LLII() != null && (lValueOf = Long.valueOf(r0.getDuration())) != null) {
                    jLongValue2 = lValueOf.longValue();
                } else {
                    jLongValue2 = -2;
                }
            }
            c713220RrZ.LJ = jLongValue2;
            c713220RrZ.LJFF = f;
            c713220RrZ.LJI = f2;
            c713220RrZ.LJIIL = name.get(0);
            c713220RrZ.LIZJ = i;
            String strLJJIIJ = c712410RqGLLIIII.LJII().LJJIIJ(c713220RrZ);
            if (strLJJIIJ != null) {
                return strLJJIIJ;
            }
        }
        return "";
    }
}
