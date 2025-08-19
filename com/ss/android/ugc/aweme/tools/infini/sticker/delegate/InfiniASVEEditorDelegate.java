package com.ss.android.ugc.aweme.tools.infini.sticker.delegate;

import O.O;
import X.C0S1P;
import X.C0S4D;
import X.C0S4L;
import X.C0S4N;
import X.C0S4O;
import X.C0S4R;
import X.C0S4U;
import X.C0S5E;
import X.C0T36;
import X.C1371380lgL;
import X.C1372400lhz;
import X.C1373030lj0;
import X.C1373060lj3;
import X.C1IBC;
import X.C418520GMl;
import X.C631960Ojn;
import X.C680150QfK;
import X.C680170QfM;
import X.C711700Rp7;
import X.C713750RsQ;
import X.C713830RsY;
import X.C713850Rsa;
import X.C713930Rsi;
import X.C713940Rsj;
import X.C713980Rsn;
import X.C714020Rsr;
import X.C718260Rzh;
import X.C725320SQl;
import X.C731470Sfu;
import X.C733290Siq;
import X.C733320Sit;
import X.C733480Sj9;
import X.C734370Ska;
import X.C734650Sl2;
import X.C743850Szs;
import X.C767150TwM;
import X.InterfaceC680210QfQ;
import X.InterfaceC730860Sev;
import X.InterfaceC732090Sgu;
import X.InterfaceC732810Si4;
import X.InterfaceC732900SiD;
import X.InterfaceC741680SwN;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEStickerRuntime;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.cutout.INLECutoutEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.ImageStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.pip.INLEPipEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipPreMvpDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VESize;
import java.io.FileReader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class InfiniASVEEditorDelegate implements InterfaceC732900SiD, InterfaceC680210QfQ {
    public static final C718260Rzh f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Map<String, C0S4O> d;
    public final Lazy e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC732900SiD
    public final InterfaceC732810Si4 LJIILL() {
        return (InterfaceC732810Si4) this.e.getValue();
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLJJLL() {
        LLIIIJ().mj(C1373060lj3.LIZIZ);
    }

    public final InfiniWindowsPreviewApi LLIIIJ() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, g[0]);
    }

    @Override // X.InterfaceC732900SiD
    public final boolean isPlaying() {
        return LLIIIJ().isPlaying();
    }

    @Override // X.InterfaceC732900SiD
    public final void pause() {
        LLIIIJ().mj(C1372400lhz.LIZIZ);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJII() {
        LLIIIJ().r5().getEditor().LJIIZILJ().beginTransaction();
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLLLLLL() {
        LLIIIJ().r5().getEditor().LJIIZILJ().endTransaction();
    }

    @Override // X.InterfaceC732900SiD
    public final int getDuration() {
        return LLIIIJ().r5().getEditor().LJIIJ().getDuration();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniASVEEditorDelegate.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniASVEEditorDelegate.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        f = new C718260Rzh();
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJLL(String str) {
        LLIIII(str).LJIJ();
    }

    @Override // X.InterfaceC732900SiD
    public final int LJIILLIIL(String str) {
        return LLIIII(str).LIZ().LIZIZ();
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJJ(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        PackEditor.LIZ(LLII(packUuid));
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLIIIJ(String str) {
        return LLII(str).LJIIJ().getDuration();
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLLI(String str) {
        return LLIIII(str).LIZ().LIZ();
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LJZL(String str) {
        return LLIIII(str).P4();
    }

    @Override // X.InterfaceC732900SiD
    public final void LLF(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        LLII(packUuid).LIZIZ();
    }

    public final PackEditorRuntime LLII(String str) {
        return LLIIIILZ(str).getEditor();
    }

    public final INLEStickerEditorRuntime LLIIII(String str) {
        return LLII(str).LJIILJJIL();
    }

    public final InterfaceC741680SwN LLIIIILZ(String str) {
        C718260Rzh c718260Rzh = f;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLLIIIJ = LLIIIJ();
        c718260Rzh.getClass();
        return C718260Rzh.LIZ(infiniWindowsPreviewApiLLIIIJ, str);
    }

    public static NLESeekFlag LLIIIL(VEEditor.SEEK_MODE seek_mode) {
        int i = C731470Sfu.LIZIZ[seek_mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek;
                }
                return NLESeekFlag.EDITOR_SEEK_FLAG_LAST_UpdateInOut;
            }
            return NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek;
        }
        return NLESeekFlag.EDITOR_SEEK_FLAG_OnGoing;
    }

    @Override // X.InterfaceC732900SiD
    public final void LIZ(int i) {
        if (i == 100) {
            LLIIIJ().rW(C1372400lhz.LIZIZ);
        } else {
            LLIIIJ().rW(C1373030lj0.LIZIZ);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final VEEditor.VEState LJJIIJZLJL(String str) {
        NLEPlayerState nLEPlayerStateState = LLII(str).LJIJJ.invoke().LJIIJ().state();
        if (nLEPlayerStateState != null) {
            return C1IBC.LJII(nLEPlayerStateState);
        }
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJJJZ(String str) {
        return LLII(str).LJIJJ.invoke().LJIIJ().T0(536870912L);
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLIIIJLJLI(String str) {
        return LLII(str).LJIJJ.invoke().LJ().LJIILL();
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLLILLLL(String str) {
        return (int) (C711700Rp7.LIZJ(LJJLIIIJ(str) * 1000, LLII(str).LIZ) / 1000);
    }

    @Override // X.InterfaceC732900SiD
    public final void LLFF(String str) {
        InterfaceC741680SwN interfaceC741680SwNLLIIIILZ;
        InfiniPackData data;
        if (str != null && (interfaceC741680SwNLLIIIILZ = LLIIIILZ(str)) != null && (data = interfaceC741680SwNLLIIIILZ.getData()) != null) {
            data.setSubtitlesTemplate(null);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LLIFFJFJJ(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(packUuid);
        NLEModel nLEModelLJIIIZ = LLII(packUuid).LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iNLEStickerEditorRuntimeLLIIII.LJFF(nLEModelLJIIIZ);
    }

    public InfiniASVEEditorDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = new LinkedHashMap();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 692));
    }

    @Override // X.InterfaceC732900SiD
    public final VESize LJIILIIL(String str) {
        Pair<Integer, Integer> pairLJII = LLII(str).LJIJJ.invoke().LJ().LJII();
        Integer first = pairLJII.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        int iIntValue = first.intValue();
        Integer second = pairLJII.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        return new VESize(iIntValue, second.intValue());
    }

    @Override // X.InterfaceC732900SiD
    public final VESize LJJIIJ(String str) {
        Pair<Integer, Integer> pairLJJ = LLII(str).LJIJJ.invoke().LJ().LJJ();
        Integer first = pairLJJ.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        int iIntValue = first.intValue();
        Integer second = pairLJJ.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        return new VESize(iIntValue, second.intValue());
    }

    @Override // X.InterfaceC732900SiD
    public final String[] LJIIJ(String str) {
        NLEModel nLEModelLJIIIZ = LLIIIILZ(str).getEditor().LIZ.LJIIIZ();
        if (nLEModelLJIIIZ == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL();
        if (arrayListLJJLIIIJL != null) {
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLIIIJ()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIJ = next.LJJLIIJ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
                    while (it2.hasNext()) {
                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) it2.next().LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast != null) {
                            arrayList.add(nLESegmentVideoDynamicCast.getAVFile().LJ());
                        }
                    }
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLLL(String str) {
        long currentPosition;
        PackEditorRuntime packEditorRuntimeLLII = LLII(str);
        if (C767150TwM.LIZ((CreationData) this.c.getValue(this, g[1]))) {
            INLEPlayer iNLEPlayerLJIIIIZZ = packEditorRuntimeLLII.LJIJJ.invoke().LJIIIIZZ();
            if (iNLEPlayerLJIIIIZZ == null) {
                return -1;
            }
            currentPosition = iNLEPlayerLJIIIIZZ.getCurrentPosition() / 1000;
        } else {
            currentPosition = packEditorRuntimeLLII.LJIJJ.invoke().LJIIJ().getCurrentPosition() / 1000;
        }
        return (int) currentPosition;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJ(HashSet excludeUuid, String str) {
        Intrinsics.checkNotNullParameter(excludeUuid, "excludeUuid");
        LLIIII(str).k5(excludeUuid);
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJIIZI(String str, String str2) {
        return LLIIII(str2).LIZ().LJI(str);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIJLLLLLLLZ(String stickerId, String str) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        LLIIII(str).d5(stickerId);
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLJL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return LLIIII(str).LJI(uuid);
    }

    @Override // X.InterfaceC732900SiD
    public final float LIZIZ(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return LLIIII(str).LIZ().LJIIIIZZ(uuid);
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LIZJ(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return LLIIII(str).LIZ().LJFF(uuid);
    }

    @Override // X.InterfaceC732900SiD
    public final Map<String, String> LIZLLL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return LLIIII(str).LIZ().LJJIIJ(uuid);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIJJI(String str, boolean z) {
        LLII(str).LJIJJ.invoke().LJFF().LJIIL(z);
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJII(int i, String str) {
        return (int) (C711700Rp7.LIZLLL(i * 1000, LLII(str).LIZ) / 1000);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJIL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BaseStickerParams baseStickerParamsLJIJI = LLIIII(str).LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            LLIIII(str).j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJ(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.setMirrorX(!baseStickerParamsLJIJI.getMirrorX());
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final NLETrackSlot LJJJJJL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        NLEModel nLEModelLJIIIZ = LLII(str).LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        return iNLEStickerEditorRuntimeLLIIII.x5(nLEModelLJIIIZ, uuid);
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLI(int i, String str) {
        return (int) (C711700Rp7.LIZIZ(i * 1000, LLII(str).LIZ) / 1000);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIJL(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LLII(str).LJIIZILJ().LJLZ(null, null, msg);
    }

    @Override // X.InterfaceC732900SiD
    public final float LJJLL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return LLIIII(str).LIZ().LJ(uuid);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJZ(String str, String slotUUID) {
        Intrinsics.checkNotNullParameter(slotUUID, "slotUUID");
        INLEStickerRuntime iNLEStickerRuntimeLJIIIZ = LLII(str).LJIJJ.invoke().LJIIIZ();
        if (iNLEStickerRuntimeLJIIIZ != null) {
            iNLEStickerRuntimeLJIIIZ.LJJLJLI(slotUUID);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final TextTemplateParams LJLI(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        TextTemplateParams textTemplateParamsLJJI = LLIIII(str).LJJI(uuid);
        if (textTemplateParamsLJJI != null) {
            return textTemplateParamsLJJI;
        }
        return null;
    }

    @Override // X.InterfaceC732900SiD
    public final String LJLJI(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return LLIIII(str).LIZ().LIZJ(uuid);
    }

    @Override // X.InterfaceC732900SiD
    public final void LL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LLII(str).LJIILJJIL().LIZ().LJIIIZ(uuid);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIJ(C733320Sit callback, String str) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC741680SwN interfaceC741680SwNLLIIIILZ = LLIIIILZ(str);
        C0S4O c0s4o = (C0S4O) ((LinkedHashMap) this.d).get(interfaceC741680SwNLLIIIILZ.getData().getUuid());
        if (c0s4o != null) {
            c0s4o.LIZ.remove(callback);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJI(String packUuid, String cutoutUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(cutoutUuid, "cutoutUuid");
        INLECutoutEditor iNLECutoutEditorLJFF = LLII(packUuid).LJFF();
        C713980Rsn c713980RsnLJLI = iNLECutoutEditorLJFF.LJLI(cutoutUuid);
        if (c713980RsnLJLI != null) {
            iNLECutoutEditorLJFF.LJJLI(cutoutUuid, c713980RsnLJLI.a, c713980RsnLJLI.b, Float.valueOf(c713980RsnLJLI.getRotation()), Float.valueOf(c713980RsnLJLI.getScale()), Boolean.valueOf(c713980RsnLJLI.getMirrorX()));
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJZI(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof InfoStickerParams) {
            ((InfoStickerParams) baseStickerParamsLJIJI).setPinFile(null);
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        } else {
            if (!(baseStickerParamsLJIJI instanceof ImageStickerParams)) {
                return;
            }
            ((ImageStickerParams) baseStickerParamsLJIJI).d = null;
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final List<Object> LJJL(String str, String stickerUuid) {
        BaseStickerParams baseStickerParamsLJIJI;
        TextTemplateParams textTemplateParams;
        InterfaceC741680SwN interfaceC741680SwNLLIIIILZ;
        PackEditorRuntime editor;
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL;
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        if (str != null && (interfaceC741680SwNLLIIIILZ = LLIIIILZ(str)) != null && (editor = interfaceC741680SwNLLIIIILZ.getEditor()) != null && (iNLEStickerEditorRuntimeLJIILJJIL = editor.LJIILJJIL()) != null) {
            baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(stickerUuid);
        } else {
            baseStickerParamsLJIJI = null;
        }
        if (!(baseStickerParamsLJIJI instanceof TextTemplateParams) || (textTemplateParams = (TextTemplateParams) baseStickerParamsLJIJI) == null) {
            return null;
        }
        return textTemplateParams.j;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJL(String str, String cutoutUuid) {
        Intrinsics.checkNotNullParameter(cutoutUuid, "cutoutUuid");
        INLECutoutEditor iNLECutoutEditorLJFF = LLII(str).LJFF();
        C713980Rsn c713980RsnLJLI = iNLECutoutEditorLJFF.LJLI(cutoutUuid);
        if (c713980RsnLJLI != null) {
            iNLECutoutEditorLJFF.LJJLI(cutoutUuid, c713980RsnLJLI.a, c713980RsnLJLI.b, Float.valueOf(c713980RsnLJLI.getRotation()), Float.valueOf(c713980RsnLJLI.getScale()), Boolean.valueOf(!c713980RsnLJLI.getMirrorX()));
        }
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LJLJLLL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BaseStickerParams baseStickerParamsLJIJI = LLIIII(str).LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof InfoStickerParams) {
            return StringExtKt.isNotNullOrEmpty(((InfoStickerParams) baseStickerParamsLJIJI).getPinFile());
        }
        if (baseStickerParamsLJIJI instanceof ImageStickerParams) {
            return StringExtKt.isNotNullOrEmpty(((ImageStickerParams) baseStickerParamsLJIJI).d);
        }
        return false;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJZ(String str, boolean z) {
        PackEditorRuntime packEditorRuntimeLLII = LLII(str);
        if (z) {
            packEditorRuntimeLLII.LJIJJ.invoke().LJ().LJJJLL(-1L);
        } else {
            packEditorRuntimeLLII.LJIJJ.invoke().LJ().LJJIJLIJ(0, false);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LLFII(String str, C0S4N c0s4n) {
        LLIIIILZ(str).getEditor().LJIILJJIL();
        LLIIII(str).c5(new C713850Rsa(null, c0s4n.LIZIZ, c0s4n.LIZJ, c0s4n.LIZLLL, c0s4n.LJ, c0s4n.LJFF, c0s4n.LJI, null, 897));
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LJJIFFI(String uuid, String packUuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        InterfaceC741680SwN interfaceC741680SwNR5 = LLIIIJ().r5();
        if (!Intrinsics.areEqual(interfaceC741680SwNR5.getData().getUuid(), packUuid)) {
            C743850Szs c743850Szs = C743850Szs.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get sticker is dynamic error! curpack:");
            sb.append(interfaceC741680SwNR5.getData().getUuid());
            sb.append(" target pack: ");
            sb.append(packUuid);
            c743850Szs.LJ(StringBuilderCache.release(sb));
            return false;
        }
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = interfaceC741680SwNR5.getEditor().LJIILJJIL();
        if (iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(uuid) == null) {
            return false;
        }
        return iNLEStickerEditorRuntimeLJIILJJIL.LIZ().LJIILJJIL(uuid);
    }

    @Override // X.InterfaceC732900SiD
    public final String LJJIJIL(String path, String curPackUuid) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(curPackUuid);
        ImageStickerParams imageStickerParams = new ImageStickerParams(0);
        imageStickerParams.a = path;
        imageStickerParams.setX(0.0f);
        imageStickerParams.setY(0.0f);
        imageStickerParams.b = 1.0f;
        imageStickerParams.c = 1.0f;
        imageStickerParams.setLayer(39999);
        imageStickerParams.setScale(1000.0f);
        imageStickerParams.setUseNewEffectProtocol(C0S4U.LIZ(LLIIIILZ(curPackUuid).getCreationData()));
        return iNLEStickerEditorRuntimeLLIIII.w5(imageStickerParams);
    }

    @Override // X.InterfaceC732900SiD
    public final float LJJJJLI(String packUuid, String pipUuid) {
        InterfaceC732090Sgu interfaceC732090SguLJJLIIJ;
        ClipPreMvpDecoration clipPreMvpDecorationLJII;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(pipUuid, "pipUuid");
        INLEPipEditorRuntime iNLEPipEditorRuntimeLJIILIIL = LLII(packUuid).LJIILIIL();
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = LLII(packUuid).LJIIJ();
        if (iNLEPipEditorRuntimeLJIILIIL.LLILZLL(pipUuid) != null) {
            C714020Rsr c714020RsrLLILZLL = iNLEPipEditorRuntimeLJIILIIL.LLILZLL(pipUuid);
            if (c714020RsrLLILZLL == null) {
                return 0.0f;
            }
            return c714020RsrLLILZLL.k;
        }
        if (iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIJ(pipUuid) == null || (interfaceC732090SguLJJLIIJ = iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIJ(pipUuid)) == null || (clipPreMvpDecorationLJII = interfaceC732090SguLJJLIIJ.LJII()) == null) {
            return 0.0f;
        }
        return clipPreMvpDecorationLJII.getPipResourceScale();
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIIJ(C733320Sit callback, String str) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str == null) {
            str = LLIIIJ().r5().getData().getUuid();
        }
        C0S4O c0s4o = (C0S4O) ((LinkedHashMap) this.d).get(str);
        if (c0s4o == null) {
            c0s4o = new C0S4O();
            this.d.put(str, c0s4o);
        }
        InterfaceC741680SwN pack = LLIIIILZ(str);
        Intrinsics.checkNotNullParameter(pack, "pack");
        C725320SQl c725320SQlInvoke = pack.getEditor().LJIJJ.invoke();
        if (c0s4o.LIZ.isEmpty()) {
            c725320SQlInvoke.LJIIJ().P0(c0s4o.LIZIZ);
        }
        C718260Rzh c718260Rzh = f;
        CopyOnWriteArrayList<VECommonCallback> list = c0s4o.LIZ;
        c718260Rzh.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<VECommonCallback> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == callback) {
                return;
            }
        }
        c0s4o.LIZ.add(callback);
    }

    @Override // X.InterfaceC732900SiD
    public final float LJJZZI(String packUuid, String pipUuid) {
        ClipPreMvpDecoration clipPreMvpDecorationLJII;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(pipUuid, "pipUuid");
        INLEPipEditorRuntime iNLEPipEditorRuntimeLJIILIIL = LLII(packUuid).LJIILIIL();
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = LLII(packUuid).LJIIJ();
        float pipResourceRotation = 0.0f;
        if (iNLEPipEditorRuntimeLJIILIIL.LLILZLL(pipUuid) != null) {
            float f2 = -1;
            C714020Rsr c714020RsrLLILZLL = iNLEPipEditorRuntimeLJIILIIL.LLILZLL(pipUuid);
            if (c714020RsrLLILZLL != null) {
                pipResourceRotation = c714020RsrLLILZLL.j;
            }
            return pipResourceRotation * f2;
        }
        if (iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIJ(pipUuid) == null) {
            return 0.0f;
        }
        float f3 = -1;
        InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIJ(pipUuid);
        if (interfaceC732090SguLJJLIIJ != null && (clipPreMvpDecorationLJII = interfaceC732090SguLJJLIIJ.LJII()) != null) {
            pipResourceRotation = clipPreMvpDecorationLJII.getPipResourceRotation();
        }
        return pipResourceRotation * f3;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLIIL(String str, List<C0S4N> list) {
        ArrayList arrayList;
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C0S4N c0s4n : list) {
                arrayList.add(new C713850Rsa(c0s4n.LIZ, c0s4n.LIZIZ, c0s4n.LIZJ, c0s4n.LIZLLL, c0s4n.LJ, c0s4n.LJFF, c0s4n.LJI, c0s4n.LJII, CameraPositionConfigMaxFrameSize.DEFAULT));
            }
        } else {
            arrayList = null;
        }
        iNLEStickerEditorRuntimeLLIIII.z5(arrayList);
    }

    @Override // X.InterfaceC732900SiD
    public final float[] LJIL(String packUuid, String pipUuid) {
        int canvasWidthOnSurface;
        float[] fArrLJIIZILJ;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(pipUuid, "pipUuid");
        InterfaceC741680SwN interfaceC741680SwNLLIIIILZ = LLIIIILZ(packUuid);
        INLEPipEditorRuntime iNLEPipEditorRuntimeLJIILIIL = LLII(packUuid).LJIILIIL();
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = LLII(packUuid).LJIIJ();
        if (InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwNLLIIIILZ.getData())) {
            canvasWidthOnSurface = interfaceC741680SwNLLIIIILZ.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
        } else {
            canvasWidthOnSurface = interfaceC741680SwNLLIIIILZ.getData().getSyntheticData().getCanvasWidthOnSurface();
        }
        Rect rectK20 = LLIIIJ().k20();
        if (iNLEPipEditorRuntimeLJIILIIL.LLILZLL(pipUuid) != null) {
            fArrLJIIZILJ = iNLEPipEditorRuntimeLJIILIIL.LLFFF(pipUuid);
        } else if (iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIJ(pipUuid) != null) {
            InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIJ(pipUuid);
            Intrinsics.checkNotNull(interfaceC732090SguLJJLIIJ);
            fArrLJIIZILJ = interfaceC732090SguLJJLIIJ.LJIIZILJ();
        } else {
            fArrLJIIZILJ = new float[]{0.5f, 0.5f, 0.5f, 0.5f};
        }
        if (rectK20.width() != canvasWidthOnSurface && canvasWidthOnSurface != 0) {
            float fWidth = (canvasWidthOnSurface - rectK20.width()) * 0.5f;
            float f2 = canvasWidthOnSurface;
            fArrLJIIZILJ[0] = ((fArrLJIIZILJ[0] * f2) - fWidth) / rectK20.width();
            fArrLJIIZILJ[2] = ((f2 * fArrLJIIZILJ[2]) - fWidth) / rectK20.width();
        }
        return fArrLJIIZILJ;
    }

    @Override // X.InterfaceC732900SiD
    public final float[] LJFF(String uuid, String str) {
        int canvasWidthOnSurface;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC741680SwN interfaceC741680SwNLLIIIILZ = LLIIIILZ(str);
        if (InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwNLLIIIILZ.getData())) {
            canvasWidthOnSurface = interfaceC741680SwNLLIIIILZ.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
        } else {
            canvasWidthOnSurface = interfaceC741680SwNLLIIIILZ.getData().getSyntheticData().getCanvasWidthOnSurface();
        }
        Rect rectK20 = LLIIIJ().k20();
        float[] fArrLIZ = C0S4L.LIZ(interfaceC741680SwNLLIIIILZ, uuid);
        if (C0S4R.LIZ()) {
            return fArrLIZ;
        }
        C0S5E c0s5e = C0S5E.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("box: ");
        sb.append(fArrLIZ[0]);
        sb.append(" ,  ");
        sb.append(fArrLIZ[1]);
        sb.append(" ,  ");
        sb.append(fArrLIZ[2]);
        sb.append(",  ");
        sb.append(fArrLIZ[3]);
        c0s5e.LIZ(StringBuilderCache.release(sb));
        if (rectK20.width() < canvasWidthOnSurface && canvasWidthOnSurface != 0) {
            float fWidth = (canvasWidthOnSurface - rectK20.width()) * 0.5f;
            float f2 = canvasWidthOnSurface;
            float f3 = fArrLIZ[0] * f2;
            fArrLIZ[0] = (f3 - fWidth) / rectK20.width();
            float f4 = fArrLIZ[2] * f2;
            fArrLIZ[2] = (f4 - fWidth) / rectK20.width();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("换算 box: ");
            sb2.append(fArrLIZ[0]);
            sb2.append(" ,  ");
            sb2.append(fArrLIZ[1]);
            sb2.append(" ,  ");
            sb2.append(fArrLIZ[2]);
            sb2.append(",  ");
            sb2.append(fArrLIZ[3]);
            c0s5e.LIZ(StringBuilderCache.release(sb2));
            C743850Szs c743850Szs = C743850Szs.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("originLeft:");
            sb3.append(f3 / f2);
            sb3.append(" originRight:");
            sb3.append(f4 / f2);
            sb3.append(" box: ");
            sb3.append(ArraysKt___ArraysKt.joinToString$default(fArrLIZ, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Float, CharSequence>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniASVEEditorDelegate$getInfoStickerBoundingBox$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Float f5) {
                    return String.valueOf(f5.floatValue());
                }
            }, 31, (Object) null));
            sb3.append(" cost:");
            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
            c743850Szs.LJIILIIL("INFASVE", "getInfoStickerBoundingBox", StringBuilderCache.release(sb3));
            return fArrLIZ;
        }
        C743850Szs c743850Szs2 = C743850Szs.LIZJ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("box: ");
        sb4.append(ArraysKt___ArraysKt.joinToString$default(fArrLIZ, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Float, CharSequence>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniASVEEditorDelegate$getInfoStickerBoundingBox$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Float f5) {
                return String.valueOf(f5.floatValue());
            }
        }, 31, (Object) null));
        sb4.append(" cost:");
        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
        c743850Szs2.LJIILIIL("INFASVE", "getInfoStickerBoundingBox", StringBuilderCache.release(sb4));
        return fArrLIZ;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLJ(List uuids, float f2, String str) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        LLIIII(str).LJIIIZ(f2, uuids);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLLLL(List uuids, float f2, String str) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        LLIIII(str).W4(f2, uuids);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIIZ(Object obj, String str, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LLIIIJ().r5().getEditor().LJIIZILJ().LJLZ(obj, str, action);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIILJJIL(String uuid, float f2, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.setAlpha(f2);
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJ(String uuid, float f2, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.setRotation(f2);
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIIZ(int i, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.setLayer(i);
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJZ(int i, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof C713830RsY) {
            ((C713830RsY) baseStickerParamsLJIJI).g = Integer.valueOf(i);
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIL(String uuid, String str, boolean z) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof C713830RsY) {
            ((C713830RsY) baseStickerParamsLJIJI).l = z;
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJZZIII(String nleAudioTrackUuid, float f2, String str) {
        Intrinsics.checkNotNullParameter(nleAudioTrackUuid, "nleAudioTrackUuid");
        INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI = LLII(str).LJIIJJI();
        AudioParams audioParams = iNLEMusicEditorRuntimeLJIIJJI.get(nleAudioTrackUuid);
        if (audioParams != null) {
            audioParams.LJIIIZ = f2;
            iNLEMusicEditorRuntimeLJIIJJI.LJLLLL(audioParams);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LLI(String uuid, float f2, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.setScale(baseStickerParamsLJIJI.getScale() * f2);
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJ(int i, String str, boolean z) {
        PackEditorRuntime packEditorRuntimeLLII = LLII(str);
        if (z) {
            packEditorRuntimeLLII.LJIJJ.invoke().LJ().LJJJLL(i);
        } else {
            packEditorRuntimeLLII.LJIJJ.invoke().LJ().LJJIJLIJ(3, true);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJL(String uuid, String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC741680SwN interfaceC741680SwNLLIIIILZ = LLIIIILZ(str);
        ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(callback, (Function1<? super float[], Unit>) 646);
        Intrinsics.checkNotNullParameter(interfaceC741680SwNLLIIIILZ, "<this>");
        interfaceC741680SwNLLIIIILZ.getEditor().LJIILJJIL().LIZ().LJIILIIL(uuid, aLambdaS901S0100000_17);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJL(NLETrackSlot segment, String str, String str2) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str2);
        iNLEStickerEditorRuntimeLLIIII.E5(segment, BaseStickerParams.Type.TEXT_TEMPLATE, str);
        NLEModel nLEModelLJIIIZ = LLII(str2).LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iNLEStickerEditorRuntimeLLIIII.LJFF(nLEModelLJIIIZ);
    }

    @Override // X.InterfaceC732900SiD
    public final String LJJJLZIJ(String uuid, String str, String str2) {
        C0S1P c0s1p;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str2);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if ((baseStickerParamsLJIJI instanceof C0S1P) && (c0s1p = (C0S1P) baseStickerParamsLJIJI) != null) {
            c0s1p.a = str;
            iNLEStickerEditorRuntimeLLIIII.j5(c0s1p);
            C743850Szs c743850Szs = C743850Szs.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update text sticker json params, jsonParams:");
            sb.append(str);
            c743850Szs.LJIIJ(StringBuilderCache.release(sb));
            return uuid;
        }
        return uuid;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIJJIZ(String nleAudioTrackUuid, String str, String str2) {
        AudioParams audioParams;
        AudioParams audioParamsLIZJ;
        Intrinsics.checkNotNullParameter(nleAudioTrackUuid, "nleAudioTrackUuid");
        INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI = LLII(str2).LJIIJJI();
        if (TextUtils.isEmpty(nleAudioTrackUuid) && str != null && (audioParamsLIZJ = iNLEMusicEditorRuntimeLJIIJJI.LIZJ(str)) != null) {
            iNLEMusicEditorRuntimeLJIIJJI.LJJJLZIJ(audioParamsLIZJ);
        }
        if (!TextUtils.isEmpty(nleAudioTrackUuid) && (audioParams = iNLEMusicEditorRuntimeLJIIJJI.get(nleAudioTrackUuid)) != null) {
            iNLEMusicEditorRuntimeLJIIJJI.LJJJLZIJ(audioParams);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLILLLLZI(String stickerUuid, String str, String str2) {
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        BaseStickerParams baseStickerParamsLJIJI = LLII(str2).LJIILJJIL().LJIJI(stickerUuid);
        if (baseStickerParamsLJIJI == null) {
            return;
        }
        String previewIconPath = baseStickerParamsLJIJI.getPreviewIconPath();
        if (previewIconPath == null || previewIconPath.length() == 0) {
            baseStickerParamsLJIJI.setPreviewIconPath(str);
            LLII(str2).LJIILJJIL().j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLZ(int i, VEEditor.SEEK_MODE flags, String str) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        return LLII(str).LJIJJ.invoke().LJIIJ().M0(i * 1000, LLIIIL(flags));
    }

    @Override // X.InterfaceC732900SiD
    public final void LJI(String uuid, String str, Function1<? super Map<String, float[]>, Unit> callback) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC741680SwN interfaceC741680SwNLLIIIILZ = LLIIIILZ(str);
        ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(callback, (Function1<? super float[], Unit>) 647);
        Intrinsics.checkNotNullParameter(interfaceC741680SwNLLIIIILZ, "<this>");
        NLEPlayerState nLEPlayerStateState = interfaceC741680SwNLLIIIILZ.getEditor().LJIJJ.invoke().LJIIJ().state();
        if (nLEPlayerStateState != null) {
            boolValueOf = Boolean.valueOf(C0S4L.LIZIZ(nLEPlayerStateState));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            interfaceC741680SwNLLIIIILZ.getEditor().LJIILJJIL().LIZ().LJIIL(uuid, aLambdaS901S0100000_17);
        } else {
            aLambdaS901S0100000_17.invoke(null);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJZI(String uuid, String str, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        PackEditorRuntime packEditorRuntimeLLII = LLII(str2);
        ByteBuffer[] byteBufferArr = new ByteBuffer[1];
        packEditorRuntimeLLII.LJIILJJIL().LIZ().LIZLLL(uuid, byteBufferArr);
        C631960Ojn.LIZIZ(str, byteBufferArr[0]);
        BaseStickerParams baseStickerParamsLJIJI = packEditorRuntimeLLII.LJIILJJIL().LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof InfoStickerParams) {
            ((InfoStickerParams) baseStickerParamsLJIJI).setPinFile(str);
            packEditorRuntimeLLII.LJIILJJIL().j5(baseStickerParamsLJIJI);
        } else {
            if (!(baseStickerParamsLJIJI instanceof ImageStickerParams)) {
                return;
            }
            ((ImageStickerParams) baseStickerParamsLJIJI).d = str;
            packEditorRuntimeLLII.LJIILJJIL().j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIL(String uuid, String str, Function1<? super float[], Unit> callback) {
        int canvasWidthOnSurface;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC741680SwN interfaceC741680SwNLLIIIILZ = LLIIIILZ(str);
        if (InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwNLLIIIILZ.getData())) {
            canvasWidthOnSurface = interfaceC741680SwNLLIIIILZ.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
        } else {
            canvasWidthOnSurface = interfaceC741680SwNLLIIIILZ.getData().getSyntheticData().getCanvasWidthOnSurface();
        }
        ALambdaS68S0201000_17 aLambdaS68S0201000_17 = new ALambdaS68S0201000_17(LLIIIJ().k20(), (Rect) canvasWidthOnSurface, (int) callback, (Function1<? super float[], Unit>) 10);
        NLEPlayerState nLEPlayerStateState = interfaceC741680SwNLLIIIILZ.getEditor().LJIJJ.invoke().LJIIJ().state();
        if (nLEPlayerStateState != null) {
            boolValueOf = Boolean.valueOf(C0S4L.LIZIZ(nLEPlayerStateState));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            if (interfaceC741680SwNLLIIIILZ.getEditor().LJIIJ().LJJLIIJ(uuid) != null) {
                InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = interfaceC741680SwNLLIIIILZ.getEditor().LJIIJ().LJJLIIJ(uuid);
                Intrinsics.checkNotNull(interfaceC732090SguLJJLIIJ);
                aLambdaS68S0201000_17.invoke(interfaceC732090SguLJJLIIJ.LJJIFFI());
                return;
            } else if (interfaceC741680SwNLLIIIILZ.getEditor().LJIILIIL().LLILZLL(uuid) != null) {
                aLambdaS68S0201000_17.invoke(interfaceC741680SwNLLIIIILZ.getEditor().LJIILIIL().LJJJZ(uuid));
                return;
            } else if (interfaceC741680SwNLLIIIILZ.getEditor().LJIILJJIL().LJIJI(uuid) != null) {
                interfaceC741680SwNLLIIIILZ.getEditor().LJIILJJIL().LIZ().LJII(uuid, aLambdaS68S0201000_17);
                return;
            } else {
                aLambdaS68S0201000_17.invoke(null);
                return;
            }
        }
        aLambdaS68S0201000_17.invoke(null);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJLIJ(String uuid, String str, Float f2, Float f3) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LLIIII(str).LJIIJJI(uuid, f2, f3);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIIIZZ(long j, long j2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        C713750RsQ c713750RsQX4 = iNLEStickerEditorRuntimeLLIIII.X4(uuid);
        if (c713750RsQX4 != null) {
            c713750RsQX4.LJI = j;
            c713750RsQX4.LJII = j2;
            iNLEStickerEditorRuntimeLLIIII.V4(c713750RsQX4);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJI(float f2, float f3, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof ImageStickerParams) {
            ImageStickerParams imageStickerParams = (ImageStickerParams) baseStickerParamsLJIJI;
            imageStickerParams.b = f2;
            imageStickerParams.c = f3;
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLJJL(int i, int i2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof TextTemplateParams) {
            baseStickerParamsLJIJI.setStartTime(i);
            baseStickerParamsLJIJI.setEndTime(i2);
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final String LJIJI(float f2, String str, String str2, C733290Siq c733290Siq) {
        C0S1P c0s1p = new C0S1P(null);
        c0s1p.setScale(f2);
        c0s1p.a = str;
        if (c733290Siq != null) {
            c0s1p.setX(c733290Siq.LIZ);
            c0s1p.setY(c733290Siq.LIZIZ);
            c0s1p.setRotation(c733290Siq.LJII);
        }
        return LLIIII(str2).R4(c0s1p);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIL(float f2, float f3, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof ImageStickerParams) {
            ImageStickerParams imageStickerParams = (ImageStickerParams) baseStickerParamsLJIJI;
            imageStickerParams.b = f2;
            imageStickerParams.c = f3;
            NLEModel nLEModelLJIIIZ = LLII(str).LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
            iNLEStickerEditorRuntimeLLIIII.S4(baseStickerParamsLJIJI, nLEModelLJIIIZ);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLIIIJILLIZJL(int i, VEEditor.SEEK_MODE flags, final InterfaceC730860Sev interfaceC730860Sev, String str) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        return LLII(str).LJIJJ.invoke().LJIIJ().R0(i * 1000, LLIIIL(flags), new INLEListenerSeek() { // from class: X.0S4S
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
            public final void LIZ(int i2) {
                InterfaceC730860Sev interfaceC730860Sev2 = interfaceC730860Sev;
                if (interfaceC730860Sev2 != null) {
                    interfaceC730860Sev2.LIZ(i2);
                }
            }
        });
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLJJI(long j, long j2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = LLIIIILZ(str).getEditor().LJIILJJIL();
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.setStartTime(j);
            baseStickerParamsLJIJI.setEndTime(j2);
            iNLEStickerEditorRuntimeLJIILJJIL.j5(baseStickerParamsLJIJI);
            iNLEStickerEditorRuntimeLJIILJJIL.LIZ().LJIILLIIL(uuid);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJIIJIL(int i, String uuid, String text, String str) {
        float f2;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(text, "text");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof TextTemplateParams) {
            TextTemplateParams textTemplateParams = (TextTemplateParams) baseStickerParamsLJIJI;
            textTemplateParams.b.put(Integer.valueOf(i), text);
            NLEStyText nLEStyText = (NLEStyText) CollectionsKt___CollectionsKt.getOrNull(textTemplateParams.j, i);
            if (nLEStyText != null && nLEStyText.LJIJJ() && nLEStyText.LIZIZ()) {
                if (StringsKt__StringsKt.isBlank(text)) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                nLEStyText.LJJIL(f2);
                nLEStyText.LJJIJIIJIL(f2);
            }
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final String LJJLIIJ(String str, UtteranceWithWords word, C0S4N style, float f2) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(style, "style");
        InfoStickerParams infoStickerParams = new InfoStickerParams(BaseStickerParams.Type.AUTO_SUBTITLE);
        infoStickerParams.setY(f2);
        infoStickerParams.setSingleTrack(true);
        infoStickerParams.setStickerId(null);
        infoStickerParams.setStartTime(word.getStartTime());
        infoStickerParams.setEndTime(word.getEndTime());
        C713850Rsa c713850Rsa = new C713850Rsa(null, null, null, null, null, null, null, null, 1023);
        float initWidth = word.getInitWidth();
        float initHeight = word.getInitHeight();
        infoStickerParams.setSubtitleStyle(C713850Rsa.LIZ(c713850Rsa, style.LIZIZ, style.LIZJ, style.LIZLLL, style.LJ, style.LJFF, style.LJI, word.getText(), Float.valueOf(initWidth), Float.valueOf(initHeight), 1));
        LLIIII(str).v5(infoStickerParams);
        return infoStickerParams.getUuid();
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJIIJI(long j, long j2, String uuid, String str) {
        InfoStickerParams infoStickerParams;
        C713850Rsa subtitleStyle;
        C713850Rsa subtitleStyle2;
        String str2;
        List<StickerItemModel> list;
        Object next;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        InfoStickerModel infoStickerModel = LLIIIILZ(str).getData().getStickerData().getInfoStickerModel();
        if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((StickerItemModel) next).uuid, uuid)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            StickerItemModel stickerItemModel = (StickerItemModel) next;
            if (stickerItemModel != null) {
                stickerItemModel.startTime = (int) j;
                stickerItemModel.endTime = (int) j2;
            }
        }
        NLEModel nLEModelLJIIIZ = LLII(str).LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        String strU5 = iNLEStickerEditorRuntimeLLIIII.u5(nLEModelLJIIIZ, uuid);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.setStartTime(j);
            baseStickerParamsLJIJI.setEndTime(j2);
            if ((baseStickerParamsLJIJI instanceof InfoStickerParams) && (((subtitleStyle = (infoStickerParams = (InfoStickerParams) baseStickerParamsLJIJI).getSubtitleStyle()) == null || (str2 = subtitleStyle.LJII) == null || str2.length() == 0) && (subtitleStyle2 = infoStickerParams.getSubtitleStyle()) != null)) {
                subtitleStyle2.LJII = strU5;
            }
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJIZL(int i, int i2, String str, String uuid, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LLIIII(str).T4(i, i2, uuid, str2);
    }

    @Override // X.InterfaceC732900SiD
    public final void LLFFF(List<String> uuids, Float f2, Float f3, String str, boolean z) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        if (z) {
            INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
            for (String str2 : uuids) {
                BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(str2);
                if (baseStickerParamsLJIJI != null) {
                    iNLEStickerEditorRuntimeLLIIII.LLIILZL(str2, f2, f3, Float.valueOf(baseStickerParamsLJIJI.getScale()), Float.valueOf(baseStickerParamsLJIJI.getRotation()), Float.valueOf(baseStickerParamsLJIJI.getAlpha()), false);
                }
            }
            return;
        }
        LLIIII(str).LJIIL(uuids, f2, f3);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIII(float f2, float f3, Float f4, Float f5, String packUuid, String cutoutUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(cutoutUuid, "cutoutUuid");
        INLECutoutEditor iNLECutoutEditorLJFF = LLII(packUuid).LJFF();
        C713980Rsn c713980RsnLJLI = iNLECutoutEditorLJFF.LJLI(cutoutUuid);
        if (c713980RsnLJLI != null) {
            iNLECutoutEditorLJFF.LJJLI(cutoutUuid, c713980RsnLJLI.a + f2, c713980RsnLJLI.b + f3, f4, f5, Boolean.valueOf(c713980RsnLJLI.getMirrorX()));
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIJJLI(int i, int i2, String uuid, String str, String text, List list) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(text, "text");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof TextTemplateParams) {
            TextTemplateParams textTemplateParams = (TextTemplateParams) baseStickerParamsLJIJI;
            textTemplateParams.b.put(0, text);
            if (list != null && (!list.isEmpty())) {
                ArrayList arrayList = new ArrayList();
                textTemplateParams.q = arrayList;
                Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Pair<kotlin.Int, kotlin.Int>>");
                arrayList.addAll(list);
            } else {
                textTemplateParams.q = CollectionsKt__CollectionsKt.emptyList();
            }
            textTemplateParams.setStartTime(i);
            textTemplateParams.setEndTime(i2);
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJLIIL(float f2, float f3, Float f4, Float f5, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        InterfaceC741680SwN interfaceC741680SwNLLIIIILZ = LLIIIILZ(str);
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        if (iNLEStickerEditorRuntimeLLIIII != null && iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid) != null) {
            Rect rectK20 = LLIIIJ().k20();
            boolean zLIZ = C767150TwM.LIZ((CreationData) this.c.getValue(this, g[1]));
            if (rectK20.width() != interfaceC741680SwNLLIIIILZ.getData().getSyntheticData().getCanvasWidthOnSurface() && interfaceC741680SwNLLIIIILZ.getData().getSyntheticData().getCanvasWidthOnSurface() != 0) {
                iNLEStickerEditorRuntimeLLIIII.LLILIL(uuid, Float.valueOf(f2), Float.valueOf(f3), f4, f5, zLIZ);
            } else {
                iNLEStickerEditorRuntimeLLIIII.LLILIL(uuid, Float.valueOf(f2), Float.valueOf(f3), f4, f5, zLIZ);
            }
        }
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLJLI(int[] timeStamps, int i, int i2, VEEditor.GET_FRAMES_FLAGS flags, final C0S4D listener, String str) {
        Intrinsics.checkNotNullParameter(timeStamps, "timeStamps");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(listener, "listener");
        INLEMediaRuntime iNLEMediaRuntimeLJ = LLII(str).LJIJJ.invoke().LJ();
        ArrayList arrayList = new ArrayList(timeStamps.length);
        for (int i3 : timeStamps) {
            arrayList.add(Long.valueOf(i3 * 1000));
        }
        return iNLEMediaRuntimeLJ.LJJLIIIJJIZ(new ArrayList<>(arrayList), i, i2, C1IBC.LIZIZ(flags), new INLEListenerGetImage() { // from class: X.0S4Q
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerGetImage
            public final int LIZ(byte[] bArr, int i4, int i5, int i6, float f2) {
                return listener.LIZ(bArr, i4, i5, i6, f2);
            }
        });
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLIIIL(float f2, float f3, float f4, float f5, String packUuid, String pipUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(pipUuid, "pipUuid");
        INLEPipEditorRuntime iNLEPipEditorRuntimeLJIILIIL = LLII(packUuid).LJIILIIL();
        C714020Rsr c714020RsrLLILZLL = iNLEPipEditorRuntimeLJIILIIL.LLILZLL(pipUuid);
        if (c714020RsrLLILZLL != null) {
            iNLEPipEditorRuntimeLJIILIIL.LJJZZIII(pipUuid, c714020RsrLLILZLL.l + f2, c714020RsrLLILZLL.f2097m + f3, -f4, f5);
        }
        InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = LLII(packUuid).LJIIJ().LJJLIIJ(pipUuid);
        if (interfaceC732090SguLJJLIIJ != null) {
            ClipPreMvpDecoration clipPreMvpDecorationLJII = interfaceC732090SguLJJLIIJ.LJII();
            interfaceC732090SguLJJLIIJ.LJIIIZ(clipPreMvpDecorationLJII.getPipResourceTransX() + f2, clipPreMvpDecorationLJII.getPipResourceTransY() + f3, f5, -f4);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LLD(float f2, float f3, float f4, float f5, String packUuid, String pipUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(pipUuid, "pipUuid");
        INLEPipEditorRuntime iNLEPipEditorRuntimeLJIILIIL = LLII(packUuid).LJIILIIL();
        C714020Rsr c714020RsrLLILZLL = iNLEPipEditorRuntimeLJIILIIL.LLILZLL(pipUuid);
        if (c714020RsrLLILZLL != null) {
            iNLEPipEditorRuntimeLJIILIIL.LJLIL(pipUuid, c714020RsrLLILZLL.l + f2, c714020RsrLLILZLL.f2097m + f3, -f4, f5);
        }
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = LLII(packUuid).LJIIJ();
        InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIJ(pipUuid);
        if (interfaceC732090SguLJJLIIJ != null) {
            ClipPreMvpDecoration clipPreMvpDecorationLJII = interfaceC732090SguLJJLIIJ.LJII();
            iNLEMainTrackEditorRuntimeLJIIJ.LLIZ(interfaceC732090SguLJJLIIJ.LJJIJIIJI(), clipPreMvpDecorationLJII.getPipResourceTransX() + f2, clipPreMvpDecorationLJII.getPipResourceTransY() + f3, f5, -f4);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIJJI(float f2, float f3, Float f4, Float f5, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        InterfaceC741680SwN interfaceC741680SwNLLIIIILZ = LLIIIILZ(str);
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = interfaceC741680SwNLLIIIILZ.getEditor().LJIILJJIL();
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(uuid);
        if (baseStickerParamsLJIJI == null) {
            return;
        }
        Rect rectK20 = LLIIIJ().k20();
        boolean zLIZ = C767150TwM.LIZ((CreationData) this.c.getValue(this, g[1]));
        if (rectK20.width() != interfaceC741680SwNLLIIIILZ.getData().getSyntheticData().getCanvasWidthOnSurface() && interfaceC741680SwNLLIIIILZ.getData().getSyntheticData().getCanvasWidthOnSurface() != 0) {
            iNLEStickerEditorRuntimeLJIILJJIL.LLIILZL(uuid, Float.valueOf(baseStickerParamsLJIJI.getX() + f2), Float.valueOf(baseStickerParamsLJIJI.getY() + f3), f4, f5, null, zLIZ);
        } else {
            iNLEStickerEditorRuntimeLJIILJJIL.LLIILZL(uuid, Float.valueOf(baseStickerParamsLJIJI.getX() + f2), Float.valueOf(baseStickerParamsLJIJI.getY() + f3), f4, f5, null, zLIZ);
        }
    }

    public static void LLIIIZ(TextTemplateParams textTemplateParams, Integer num, Integer num2, Integer num3, String str, int i) {
        String resourceId;
        NLEStyText nLEStyText = (NLEStyText) CollectionsKt___CollectionsKt.getOrNull(textTemplateParams.j, i);
        if (num2 != null && nLEStyText != null) {
            nLEStyText.LJJJJI(num2.intValue());
        }
        if (num != null) {
            int iIntValue = num.intValue();
            NLEStyText nLEStyText2 = (NLEStyText) CollectionsKt___CollectionsKt.getOrNull(textTemplateParams.j, i);
            if (nLEStyText2 != null) {
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue != 3) {
                                if (iIntValue == 4) {
                                    nLEStyText2.LJJJI(false);
                                    nLEStyText2.LJJJJ(0.0f);
                                    nLEStyText2.LJJJIL(0L);
                                    nLEStyText2.LJJIJ(true);
                                    if (num2 != null) {
                                        nLEStyText2.LJJIJIIJI(num2.intValue());
                                    }
                                    nLEStyText2.LJJIL(1.0f);
                                    nLEStyText2.LJJIJIIJIL(1.0f);
                                    nLEStyText2.LJJIJIL(false);
                                    nLEStyText2.LJJIJL(0.0f);
                                    nLEStyText2.LJJIJLIJ(0.0f);
                                    if (num2 != null) {
                                        nLEStyText2.LJJJJI(C734650Sl2.LIZLLL(num2.intValue()));
                                    }
                                }
                            } else {
                                nLEStyText2.LJJJI(true);
                                nLEStyText2.LJJJJ(0.1f);
                                if (num2 != null) {
                                    nLEStyText2.LJJJIL(C734370Ska.LIZ(num2.intValue()));
                                }
                                nLEStyText2.LJJIJ(false);
                                nLEStyText2.LJJIJIIJI(0L);
                                nLEStyText2.LJJIJIL(false);
                                nLEStyText2.LJJIJL(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                nLEStyText2.LJJIJLIJ(0.3f);
                                if (num2 != null) {
                                    nLEStyText2.LJJJJI(num2.intValue());
                                }
                            }
                        } else {
                            nLEStyText2.LJJJI(false);
                            nLEStyText2.LJJJJ(0.0f);
                            nLEStyText2.LJJJIL(0L);
                            nLEStyText2.LJJIJ(true);
                            if (num2 != null) {
                                nLEStyText2.LJJIJIIJI(TextStickerEditText.LIZIZ(num2.intValue()));
                            }
                            nLEStyText2.LJJIL(1.0f);
                            nLEStyText2.LJJIJIIJIL(1.0f);
                            nLEStyText2.LJJIJIL(true);
                            nLEStyText2.LJJIJL(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            nLEStyText2.LJJIJLIJ(0.3f);
                            if (num2 != null) {
                                nLEStyText2.LJJJJI(-1L);
                            }
                        }
                    } else {
                        nLEStyText2.LJJJI(false);
                        nLEStyText2.LJJJJ(0.0f);
                        nLEStyText2.LJJJIL(0L);
                        nLEStyText2.LJJIJ(true);
                        if (num2 != null) {
                            nLEStyText2.LJJIJIIJI(num2.intValue());
                        }
                        nLEStyText2.LJJIL(1.0f);
                        nLEStyText2.LJJIJIIJIL(1.0f);
                        nLEStyText2.LJJIJIL(true);
                        nLEStyText2.LJJIJL(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        nLEStyText2.LJJIJLIJ(0.3f);
                        if (num2 != null) {
                            nLEStyText2.LJJJJI(C734650Sl2.LIZLLL(num2.intValue()));
                        }
                    }
                } else {
                    nLEStyText2.LJJJI(false);
                    nLEStyText2.LJJJJ(0.0f);
                    nLEStyText2.LJJJIL(0L);
                    nLEStyText2.LJJIJ(false);
                    nLEStyText2.LJJIJIIJI(0L);
                    nLEStyText2.LJJIJIL(false);
                    nLEStyText2.LJJIJL(0.0f);
                    nLEStyText2.LJJIJLIJ(0.0f);
                    if (num2 != null) {
                        nLEStyText2.LJJJJI(num2.intValue());
                    }
                }
            }
        }
        if (num3 != null && nLEStyText != null) {
            nLEStyText.LJJIIZI(num3.intValue());
        }
        if (str != null) {
            C0T36.LJIIIIZZ().getClass();
            C1371380lgL c1371380lgLLJ = C0T36.LJ(str);
            if (c1371380lgLLJ != null && c1371380lgLLJ.LJIIJJI != null && nLEStyText != null) {
                NLEResourceNode nLEResourceNodeLJIIJ = nLEStyText.LJIIJ();
                if (nLEResourceNodeLJIIJ == null) {
                    nLEResourceNodeLJIIJ = new NLEResourceNode();
                    nLEResourceNodeLJIIJ.LJIJ(NLEResType.FONT);
                }
                nLEStyText.LJJIZ(nLEResourceNodeLJIIJ);
                NLEResourceNode nLEResourceNodeLJIIJ2 = nLEStyText.LJIIJ();
                if (nLEResourceNodeLJIIJ2 != null) {
                    nLEResourceNodeLJIIJ2.LJIILJJIL(c1371380lgLLJ.LJIIJJI);
                    Effect effect = c1371380lgLLJ.LJIILIIL;
                    String effectId = null;
                    if (effect != null) {
                        resourceId = effect.getResourceId();
                    } else {
                        resourceId = null;
                    }
                    nLEResourceNodeLJIIJ2.LJIILL(resourceId);
                    Effect effect2 = c1371380lgLLJ.LJIILIIL;
                    if (effect2 != null) {
                        effectId = effect2.getEffectId();
                    }
                    nLEResourceNodeLJIIJ2.LJIIL(effectId);
                    List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) textTemplateParams.h);
                    List<String> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) textTemplateParams.i);
                    if (CollectionsKt___CollectionsKt.getOrNull(mutableList, i) != null) {
                        String strLJFF = nLEResourceNodeLJIIJ2.LJFF();
                        Intrinsics.checkNotNullExpressionValue(strLJFF, "getResourceId(...)");
                        mutableList.set(i, strLJFF);
                    }
                    textTemplateParams.e.put(Integer.valueOf(i), nLEResourceNodeLJIIJ2.LJFF());
                    if (CollectionsKt___CollectionsKt.getOrNull(mutableList2, i) != null) {
                        String strLJ = nLEResourceNodeLJIIJ2.LJ();
                        Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
                        mutableList2.set(i, strLJ);
                    }
                    Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
                    textTemplateParams.h = mutableList;
                    Intrinsics.checkNotNullParameter(mutableList2, "<set-?>");
                    textTemplateParams.i = mutableList2;
                }
            }
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLLJ(int i, int i2, int i3, String uuid, String text, String str) {
        int iIntValue;
        int iIntValue2;
        Object next;
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(text, "text");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof TextTemplateParams) {
            TextTemplateParams textTemplateParams = (TextTemplateParams) baseStickerParamsLJIJI;
            textTemplateParams.b.put(Integer.valueOf(i), text);
            List list = (List) textTemplateParams.n.get(Integer.valueOf(i));
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    C713930Rsi c713930Rsi = (C713930Rsi) obj;
                    if (c713930Rsi.LIZLLL != null && c713930Rsi.LJFF != null) {
                        arrayList.add(obj);
                    }
                }
                if (i3 > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        C713930Rsi c713930Rsi2 = (C713930Rsi) next2;
                        Integer num = c713930Rsi2.LIZLLL;
                        Intrinsics.checkNotNull(num);
                        if (num.intValue() >= 0) {
                            Integer num2 = c713930Rsi2.LJFF;
                            Intrinsics.checkNotNull(num2);
                            if (num2.intValue() >= 0) {
                                arrayList2.add(next2);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            C713930Rsi c713930Rsi3 = (C713930Rsi) it2.next();
                            Integer num3 = c713930Rsi3.LIZLLL;
                            Intrinsics.checkNotNull(num3);
                            if (num3.intValue() >= i2) {
                                Integer num4 = c713930Rsi3.LIZLLL;
                                Intrinsics.checkNotNull(num4);
                                if (num4.intValue() != 0) {
                                    Integer num5 = c713930Rsi3.LIZLLL;
                                    Intrinsics.checkNotNull(num5);
                                    c713930Rsi3.LIZLLL = Integer.valueOf(num5.intValue() + i3);
                                }
                            }
                            Integer num6 = c713930Rsi3.LJFF;
                            Intrinsics.checkNotNull(num6);
                            if (num6.intValue() >= i2) {
                                Integer num7 = c713930Rsi3.LJFF;
                                Intrinsics.checkNotNull(num7);
                                c713930Rsi3.LJFF = Integer.valueOf(num7.intValue() + i3);
                            }
                        }
                    } else {
                        Iterator it3 = arrayList.iterator();
                        if (!it3.hasNext()) {
                            next = null;
                        } else {
                            next = it3.next();
                            if (it3.hasNext()) {
                                Long l = ((C713930Rsi) next).LJ;
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                do {
                                    Object next3 = it3.next();
                                    Long l2 = ((C713930Rsi) next3).LJ;
                                    if (l2 != null) {
                                        jLongValue2 = l2.longValue();
                                    } else {
                                        jLongValue2 = 0;
                                    }
                                    if (jLongValue < jLongValue2) {
                                        next = next3;
                                        jLongValue = jLongValue2;
                                    }
                                } while (it3.hasNext());
                            }
                        }
                        C713930Rsi c713930Rsi4 = (C713930Rsi) next;
                        if (c713930Rsi4 != null) {
                            c713930Rsi4.LIZLLL = Integer.valueOf(i2);
                            c713930Rsi4.LJFF = Integer.valueOf(i2 + i3);
                        }
                    }
                } else if (i3 < 0) {
                    int i4 = i2 - i3;
                    int i5 = -i3;
                    Iterator it4 = arrayList.iterator();
                    Intrinsics.checkNotNull(it4, "null cannot be cast to non-null type kotlin.collections.MutableIterator<com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.RichText>");
                    Iterator itAsMutableIterator = TypeIntrinsics.asMutableIterator(it4);
                    while (itAsMutableIterator.hasNext()) {
                        C713930Rsi c713930Rsi5 = (C713930Rsi) itAsMutableIterator.next();
                        Integer num8 = c713930Rsi5.LIZLLL;
                        Intrinsics.checkNotNull(num8);
                        int iIntValue3 = num8.intValue();
                        Integer num9 = c713930Rsi5.LJFF;
                        Intrinsics.checkNotNull(num9);
                        int iIntValue4 = num9.intValue();
                        if (iIntValue3 >= i2 && iIntValue4 <= i4) {
                            c713930Rsi5.LIZLLL = -1;
                            c713930Rsi5.LJFF = -1;
                            c713930Rsi5.LJ = Long.valueOf(System.currentTimeMillis());
                        } else {
                            if (iIntValue3 >= i4) {
                                Integer num10 = c713930Rsi5.LIZLLL;
                                Intrinsics.checkNotNull(num10);
                                iIntValue = num10.intValue() - i5;
                            } else if (iIntValue3 >= i2) {
                                iIntValue = i2;
                            } else {
                                Integer num11 = c713930Rsi5.LIZLLL;
                                Intrinsics.checkNotNull(num11);
                                iIntValue = num11.intValue();
                            }
                            if (iIntValue4 >= i4) {
                                Integer num12 = c713930Rsi5.LJFF;
                                Intrinsics.checkNotNull(num12);
                                iIntValue2 = num12.intValue() - i5;
                            } else if (iIntValue4 >= i2) {
                                iIntValue2 = i2;
                            } else {
                                Integer num13 = c713930Rsi5.LJFF;
                                Intrinsics.checkNotNull(num13);
                                iIntValue2 = num13.intValue();
                            }
                            c713930Rsi5.LIZLLL = Integer.valueOf(iIntValue);
                            c713930Rsi5.LJFF = Integer.valueOf(iIntValue2);
                            if (iIntValue > iIntValue2) {
                                itAsMutableIterator.remove();
                            }
                        }
                    }
                }
            }
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJ(String uuid, int i, Integer num, Integer num2, Integer num3, String str, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str2);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof TextTemplateParams) {
            LLIIIZ((TextTemplateParams) baseStickerParamsLJIJI, num, num2, num3, str, i);
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLIL(String uuid, Integer num, String backgroundColor, String foregroundColor, boolean z, String outlineColor, double d, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(foregroundColor, "foregroundColor");
        Intrinsics.checkNotNullParameter(outlineColor, "outlineColor");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof TextTemplateParams) {
            NLEStyText nLEStyText = (NLEStyText) CollectionsKt___CollectionsKt.getOrNull(((TextTemplateParams) baseStickerParamsLJIJI).j, 0);
            if (nLEStyText != null) {
                if (num != null) {
                    nLEStyText.LJJIIZI(num.intValue());
                }
                try {
                    CharsKt.checkRadix(16);
                    nLEStyText.LJJIJIIJI(Long.parseLong(backgroundColor, 16));
                    CharsKt.checkRadix(16);
                    nLEStyText.LJJJJI(Long.parseLong(foregroundColor, 16));
                    CharsKt.checkRadix(16);
                    nLEStyText.LJJJIL(Long.parseLong(outlineColor, 16));
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.del.inf20", "updateRecentUsedStyle", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
                nLEStyText.LJJJI(z);
                nLEStyText.LJJJJ((float) d);
            }
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final String LJJJJLL(String path, String str, String[] strArr, float f2, String curPackUuid, Pair<Integer, Integer> pair, String str2, C733480Sj9 c733480Sj9) {
        long startTime;
        long endTime;
        boolean mirrorX;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        PackEditorRuntime packEditorRuntimeLLII = LLII(curPackUuid);
        InfoStickerParams infoStickerParams = new InfoStickerParams(BaseStickerParams.Type.INFO);
        infoStickerParams.setPath(path);
        infoStickerParams.setStickerId(str);
        infoStickerParams.setParams(strArr);
        infoStickerParams.setAlpha(f2);
        if (pair != null) {
            startTime = pair.getFirst().intValue();
        } else {
            startTime = infoStickerParams.getStartTime();
        }
        infoStickerParams.setStartTime(startTime);
        if (pair != null) {
            endTime = pair.getSecond().intValue();
        } else {
            endTime = infoStickerParams.getEndTime();
        }
        infoStickerParams.setEndTime(endTime);
        infoStickerParams.setPreviewIconPath(str2);
        if (c733480Sj9 != null) {
            infoStickerParams.setX(c733480Sj9.LJIL());
            infoStickerParams.setY(c733480Sj9.LJJ());
            infoStickerParams.setRotation(-c733480Sj9.LJJJJLI());
            infoStickerParams.setStartTime(c733480Sj9.LJJJLZIJ());
            infoStickerParams.setEndTime(c733480Sj9.LJJIIZI());
            String uuid = c733480Sj9.L.LIZIZ.getStickerUuid();
            String str3 = c733480Sj9.j;
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            BaseStickerParams baseStickerParamsLJIJI = LLIIII(str3).LJIJI(uuid);
            if (baseStickerParamsLJIJI != null) {
                mirrorX = baseStickerParamsLJIJI.getMirrorX();
            } else {
                mirrorX = false;
            }
            infoStickerParams.setMirrorX(mirrorX);
        }
        infoStickerParams.setUseNewEffectProtocol(C0S4U.LIZ(LLIIIILZ(curPackUuid).getCreationData()));
        return packEditorRuntimeLLII.LJIILJJIL().n5(infoStickerParams);
    }

    @Override // X.InterfaceC732900SiD
    public final String LJLJLJ(String path, float f2, float f3, float f4, float f5, float f6, float f7, String curPackUuid, Pair<Integer, Integer> pair) {
        long startTime;
        long endTime;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NLEStickerEditorImpl.kt addInfoStickerWithBuffer], sticker compile, path=");
        sb.append(path);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(curPackUuid);
        ImageStickerParams imageStickerParams = new ImageStickerParams(0);
        imageStickerParams.a = path;
        imageStickerParams.setX(f2);
        imageStickerParams.setY(f3);
        imageStickerParams.b = f4;
        imageStickerParams.c = f5;
        imageStickerParams.setRotation(f6);
        imageStickerParams.setScale(f7);
        if (pair != null) {
            startTime = pair.getFirst().intValue();
        } else {
            startTime = imageStickerParams.getStartTime();
        }
        imageStickerParams.setStartTime(startTime);
        if (pair != null) {
            endTime = pair.getSecond().intValue();
        } else {
            endTime = imageStickerParams.getEndTime();
        }
        imageStickerParams.setEndTime(endTime);
        imageStickerParams.setPreviewIconPath(path);
        imageStickerParams.setUseNewEffectProtocol(C0S4U.LIZ(LLIIIILZ(curPackUuid).getCreationData()));
        return iNLEStickerEditorRuntimeLLIIII.w5(imageStickerParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0082 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b6 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    @Override // X.InterfaceC732900SiD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJI(java.lang.String r8, float r9, float r10, float r11, float r12, float r13, java.lang.Integer r14, java.lang.String r15, java.util.List<com.ss.android.ugc.aweme.editSticker.text.template.TextContent> r16) {
        /*
            r7 = this;
            java.lang.String r0 = "uuid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime r0 = r7.LLIIII(r15)
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams r3 = r0.LJIJI(r8)
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams
            if (r0 == 0) goto L17
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams r3 = (com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams) r3
        L13:
            r6 = 0
            if (r3 != 0) goto L19
            return r6
        L17:
            r3 = 0
            goto L13
        L19:
            java.lang.String r1 = r3.getUuid()
            if (r1 != 0) goto L20
            return r6
        L20:
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r0 = r3.getSlot()
            if (r0 != 0) goto L3a
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r7.LLII(r15)
            com.bytedance.ies.nle.editor_jni.NLEEditor r0 = r0.LIZ
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = r0.LJIIIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r0 = X.C711440Roh.LIZ(r0, r1)
            r3.setSlot(r0)
        L3a:
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r5 = r3.getSlot()
            if (r5 == 0) goto La2
            r2 = 1
            if (r14 == 0) goto Lb4
            int r1 = r5.LIZJ()
            int r0 = r14.intValue()
            if (r1 == r0) goto Lb4
            r4 = 1
        L4e:
            java.util.Map<java.lang.Integer, java.lang.String> r1 = r3.b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r1.get(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L62
            int r0 = r0.length()
            if (r0 != 0) goto Lb2
        L62:
            if (r16 == 0) goto Lb2
            boolean r0 = r16.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r2) goto Lb2
            r3 = 1
        L6d:
            r0 = 0
            int r2 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r2 != 0) goto La3
            float r1 = r5.LJIILIIL()
            r0 = 1176344576(0x461d9800, float:10086.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto Lb0
            if (r2 != 0) goto La3
        L7f:
            r2 = 0
        L80:
            if (r4 != 0) goto Lb6
            if (r3 != 0) goto Lb6
            float r1 = r5.LJIIL()
            float r0 = X.C713950Rsk.LIZ(r9)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto Lb6
            if (r2 != 0) goto Lb6
            float r0 = r5.LJIIJ()
            int r0 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r0 != 0) goto Lb6
            float r0 = r5.LJIIIZ()
            int r0 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r0 != 0) goto Lb6
        La2:
            return r6
        La3:
            float r1 = r5.LJIILIIL()
            float r0 = X.C713950Rsk.LIZIZ(r10)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto Lb0
            goto L7f
        Lb0:
            r2 = 1
            goto L80
        Lb2:
            r3 = 0
            goto L6d
        Lb4:
            r4 = 0
            goto L4e
        Lb6:
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniASVEEditorDelegate.LJJI(java.lang.String, float, float, float, float, float, java.lang.Integer, java.lang.String, java.util.List):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC732900SiD
    public final void LJIIZILJ(String uuid, int i, Integer num, Integer num2, Integer num3, String str, String str2, String str3, int i2) {
        C713930Rsi c713930Rsi;
        boolean z;
        int iLongValue;
        Long lValueOf;
        Long lValueOf2;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str3);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof TextTemplateParams) {
            TextTemplateParams textTemplateParams = (TextTemplateParams) baseStickerParamsLJIJI;
            textTemplateParams.w = num2;
            if (textTemplateParams.o.get(Integer.valueOf(i)) == 0) {
                textTemplateParams.o.put(Integer.valueOf(i), new C713940Rsj());
            }
            C713940Rsj c713940Rsj = (C713940Rsj) textTemplateParams.o.get(Integer.valueOf(i));
            if (c713940Rsj != null) {
                c713940Rsj.LIZ = num2;
            }
            Long lValueOf3 = null;
            if (num != null && num.intValue() != -1) {
                C713940Rsj c713940Rsj2 = (C713940Rsj) textTemplateParams.o.get(Integer.valueOf(i));
                if (c713940Rsj2 != null) {
                    c713940Rsj2.LIZIZ = Integer.valueOf(num.intValue() - 1);
                }
            } else {
                C713940Rsj c713940Rsj3 = (C713940Rsj) textTemplateParams.o.get(Integer.valueOf(i));
                if (c713940Rsj3 != null) {
                    c713940Rsj3.LIZIZ = null;
                }
            }
            C713940Rsj c713940Rsj4 = (C713940Rsj) textTemplateParams.o.get(Integer.valueOf(i));
            if (c713940Rsj4 != null) {
                c713940Rsj4.LIZJ = num3;
            }
            C713940Rsj c713940Rsj5 = (C713940Rsj) textTemplateParams.o.get(Integer.valueOf(i));
            if (c713940Rsj5 != null) {
                c713940Rsj5.LIZLLL = str;
            }
            if (textTemplateParams.n.get(Integer.valueOf(i)) == 0) {
                textTemplateParams.n.put(Integer.valueOf(i), new ArrayList());
            }
            List list = (List) textTemplateParams.n.get(Integer.valueOf(i));
            if (list == null || (c713930Rsi = (C713930Rsi) CollectionsKt___CollectionsKt.firstOrNull(list)) == null) {
                c713930Rsi = new C713930Rsi();
                List list2 = (List) textTemplateParams.n.get(Integer.valueOf(i));
                if (list2 != null) {
                    list2.add(c713930Rsi);
                }
            }
            if (num3 != null) {
                num3.intValue();
            }
            if (num2 != null) {
                long jIntValue = num2.intValue();
                c713930Rsi.LIZIZ = Long.valueOf(jIntValue);
                c713930Rsi.LIZJ = Long.valueOf(jIntValue);
            }
            if (str2 != null) {
                c713930Rsi.LIZ = str2;
                textTemplateParams.s = true;
            }
            if (num != null) {
                c713930Rsi.LJIILJJIL = Integer.valueOf(num.intValue());
            } else {
                new ALambdaS848S0100000_17(c713930Rsi, 693);
            }
            int iLongValue2 = 0;
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            textTemplateParams.r = z;
            Long l = c713930Rsi.LIZIZ;
            if (l == null) {
                c713930Rsi.LIZJ = null;
                c713930Rsi.LJIIJ = null;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            if (num == null) {
                                c713930Rsi.LJIIIZ = Boolean.FALSE;
                            }
                            c713930Rsi.LJIILJJIL = num;
                            if (num2 != null) {
                                lValueOf = Long.valueOf(num2.intValue());
                            } else {
                                lValueOf = null;
                            }
                            c713930Rsi.LIZIZ = lValueOf;
                            if (num2 != null) {
                                lValueOf2 = Long.valueOf(num2.intValue());
                            } else {
                                lValueOf2 = null;
                            }
                            c713930Rsi.LJIIJ = lValueOf2;
                            if (num2 != null) {
                                lValueOf3 = Long.valueOf(num2.intValue());
                            }
                            c713930Rsi.LIZJ = lValueOf3;
                            c713930Rsi.LIZ = str2;
                        }
                    } else {
                        c713930Rsi.LIZ = null;
                    }
                } else {
                    c713930Rsi.LJIILJJIL = null;
                    c713930Rsi.LIZJ = l;
                }
            } else {
                c713930Rsi.LIZIZ = null;
                c713930Rsi.LJIIJ = null;
                c713930Rsi.LIZJ = null;
            }
            Integer num4 = c713930Rsi.LJIILJJIL;
            if (num4 != null) {
                if (num4.intValue() == 1) {
                    c713930Rsi.LJI = false;
                    c713930Rsi.LJII = Float.valueOf(0.0f);
                    c713930Rsi.LJIIIIZZ = 0L;
                    c713930Rsi.LJIIIZ = Boolean.FALSE;
                    c713930Rsi.LJIIJ = 0L;
                    c713930Rsi.LJIIJJI = false;
                    c713930Rsi.LJIIL = Float.valueOf(0.0f);
                    c713930Rsi.LJIILIIL = Float.valueOf(0.0f);
                    Long l2 = c713930Rsi.LIZIZ;
                    if (l2 == null) {
                        c713930Rsi.LIZJ = -1L;
                    } else {
                        c713930Rsi.LIZJ = l2;
                    }
                } else if (num4 != null) {
                    if (num4.intValue() == 2) {
                        c713930Rsi.LJI = false;
                        c713930Rsi.LJII = Float.valueOf(0.0f);
                        c713930Rsi.LJIIIIZZ = 0L;
                        c713930Rsi.LJIIIZ = Boolean.TRUE;
                        Long l3 = c713930Rsi.LIZIZ;
                        if (l3 == null) {
                            c713930Rsi.LJIIJ = -1L;
                        } else {
                            c713930Rsi.LJIIJ = l3;
                        }
                        c713930Rsi.LJIIJJI = true;
                        c713930Rsi.LJIIL = Float.valueOf(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        c713930Rsi.LJIILIIL = Float.valueOf(0.3f);
                        Long l4 = c713930Rsi.LJIIJ;
                        if (l4 != null) {
                            iLongValue2 = (int) l4.longValue();
                        }
                        c713930Rsi.LIZJ = Long.valueOf(C734650Sl2.LIZLLL(iLongValue2));
                    } else if (num4.intValue() == 3) {
                        c713930Rsi.LJI = false;
                        c713930Rsi.LJII = Float.valueOf(0.0f);
                        c713930Rsi.LJIIIIZZ = 0L;
                        c713930Rsi.LJIIIZ = Boolean.TRUE;
                        if (c713930Rsi.LIZIZ == null) {
                            c713930Rsi.LJIIJ = Long.valueOf(TextStickerEditText.LIZIZ(-1));
                        } else {
                            c713930Rsi.LJIIJ = Long.valueOf(TextStickerEditText.LIZIZ((int) r0.longValue()));
                        }
                        c713930Rsi.LJIIJJI = true;
                        c713930Rsi.LJIIL = Float.valueOf(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        c713930Rsi.LJIILIIL = Float.valueOf(0.3f);
                        c713930Rsi.LIZJ = -1L;
                    } else if (num4.intValue() == 4) {
                        c713930Rsi.LJI = true;
                        c713930Rsi.LJII = Float.valueOf(0.1f);
                        Long l5 = c713930Rsi.LIZIZ;
                        if (l5 == null) {
                            c713930Rsi.LIZJ = -1L;
                        } else {
                            c713930Rsi.LIZJ = l5;
                        }
                        Long l6 = c713930Rsi.LIZJ;
                        if (l6 != null) {
                            iLongValue = (int) l6.longValue();
                        } else {
                            iLongValue = 0;
                        }
                        c713930Rsi.LJIIIIZZ = Long.valueOf(C734370Ska.LIZ(iLongValue));
                        c713930Rsi.LJIIIZ = Boolean.FALSE;
                        c713930Rsi.LJIIJ = 0L;
                        c713930Rsi.LJIIJJI = false;
                        c713930Rsi.LJIIL = Float.valueOf(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        c713930Rsi.LJIILIIL = Float.valueOf(0.3f);
                    } else if (num4.intValue() == 5) {
                        c713930Rsi.LJI = false;
                        c713930Rsi.LJII = Float.valueOf(0.0f);
                        c713930Rsi.LJIIIIZZ = 0L;
                        c713930Rsi.LJIIIZ = Boolean.TRUE;
                        Long l7 = c713930Rsi.LIZIZ;
                        if (l7 == null) {
                            c713930Rsi.LJIIJ = -1L;
                        } else {
                            c713930Rsi.LJIIJ = l7;
                        }
                        c713930Rsi.LJIIJJI = false;
                        c713930Rsi.LJIIL = Float.valueOf(0.0f);
                        c713930Rsi.LJIILIIL = Float.valueOf(0.0f);
                        Long l8 = c713930Rsi.LJIIJ;
                        if (l8 != null) {
                            iLongValue2 = (int) l8.longValue();
                        }
                        c713930Rsi.LIZJ = Long.valueOf(C734650Sl2.LIZLLL(iLongValue2));
                    } else if (num4.intValue() == -1) {
                        c713930Rsi.LJI = false;
                        c713930Rsi.LJII = null;
                        c713930Rsi.LJIIIIZZ = null;
                        c713930Rsi.LJIIIZ = Boolean.FALSE;
                        c713930Rsi.LJIIJ = null;
                        c713930Rsi.LJIIJJI = false;
                        c713930Rsi.LJIIL = null;
                        c713930Rsi.LJIILIIL = null;
                    }
                }
            }
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final void LLFZ(String uuid, float f2, float f3, float f4, float f5, float f6, Long l, Long l2, Integer num, String str, List<TextContent> list) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLLIIII.LJIJI(uuid);
        if (baseStickerParamsLJIJI instanceof TextTemplateParams) {
            TextTemplateParams textTemplateParams = (TextTemplateParams) baseStickerParamsLJIJI;
            textTemplateParams.setX(f2);
            textTemplateParams.setY(f3);
            textTemplateParams.setScale(f4);
            textTemplateParams.setRotation(f5);
            textTemplateParams.setAlpha(f6);
            String str2 = textTemplateParams.b.get(0);
            if ((str2 == null || str2.length() == 0) && list != null && (!list.isEmpty())) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                for (TextContent textContent : list) {
                    Pair pair = TuplesKt.to(Integer.valueOf(textContent.getIndex()), textContent.getValue());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                textTemplateParams.LIZ(MapsKt__MapsKt.toMutableMap(linkedHashMap));
            }
            if (l != null) {
                textTemplateParams.setStartTime(l.longValue());
            }
            if (l2 != null) {
                textTemplateParams.setEndTime(l2.longValue());
            }
            if (num != null) {
                textTemplateParams.setLayer(num.intValue());
            }
            iNLEStickerEditorRuntimeLLIIII.j5(baseStickerParamsLJIJI);
        }
    }

    @Override // X.InterfaceC732900SiD
    public final String LJIJJ(String path, List<String> idList, List<String> pathList, float f2, float f3, Map<Integer, String> name, int i, Map<Integer, Integer> map, Map<Integer, Integer> map2, Map<Integer, Integer> map3, Map<Integer, String> map4, String str, String str2, List<? extends NLEStyText> list, Float f4, Float f5, String str3, String tabId, Long l, Long l2) {
        long jLongValue;
        long jLongValue2;
        FileReader fileReader;
        Throwable th;
        ArrayList arrayList;
        boolean z;
        List<? extends NLEStyText> list2;
        Integer num;
        Integer num2;
        Integer num3;
        String str4;
        String asString;
        boolean z2;
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        JsonElement jsonElement;
        String asString2;
        NLEStyText nLEStyText;
        String string;
        String asString3;
        List<? extends NLEStyText> list3 = list;
        String str5 = str3;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(idList, "idList");
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str2);
        TextTemplateParams textTemplateParams = new TextTemplateParams(path);
        if (str5 == null) {
            str5 = "";
        }
        textTemplateParams.f = str5;
        textTemplateParams.h = idList;
        textTemplateParams.i = pathList;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        textTemplateParams.setStartTime(jLongValue);
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = -2;
        }
        textTemplateParams.setEndTime(jLongValue2);
        textTemplateParams.setX(f2);
        textTemplateParams.setY(f3);
        textTemplateParams.LIZ(MapsKt__MapsKt.toMutableMap(name));
        textTemplateParams.setLayer(i);
        textTemplateParams.setPresetUUIDs(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (TextTemplateParams.TextTemplateBizDataKey textTemplateBizDataKey : TextTemplateParams.TextTemplateBizDataKey.values()) {
            switch (C731470Sfu.LIZ[textTemplateBizDataKey.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    break;
                case 4:
                    linkedHashMap.put(textTemplateBizDataKey, tabId);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        textTemplateParams.z = linkedHashMap;
        if (f4 != null) {
            textTemplateParams.setScale(f4.floatValue());
        }
        if (f5 != null) {
            textTemplateParams.setRotation(f5.floatValue());
        }
        try {
            new StringBuilder();
            fileReader = new FileReader(O.C(textTemplateParams.a, "/content.json"));
            try {
                JsonArray asJsonArray = new JsonParser().parse(fileReader).getAsJsonObject().getAsJsonObject("root").getAsJsonArray("children");
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                arrayList = new ArrayList();
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    try {
                        JsonElement next = it.next();
                        JsonPrimitive asJsonPrimitive = next.getAsJsonObject().getAsJsonPrimitive("type");
                        if (asJsonPrimitive != null) {
                            asString3 = asJsonPrimitive.getAsString();
                        } else {
                            asString3 = null;
                        }
                        if (Intrinsics.areEqual(asString3, "text")) {
                            arrayList.add(next);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (list3 == null || !(!list3.isEmpty())) {
                    z = false;
                } else {
                    z = true;
                }
                list2 = list3;
            } catch (Throwable th3) {
                th = th3;
            }
            if (!z) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (true) {
                    list2 = arrayList2;
                    if (it2.hasNext()) {
                        JsonObject asJsonObject3 = ((JsonElement) it2.next()).getAsJsonObject().getAsJsonObject("text_params");
                        if (asJsonObject3 == null || (string = asJsonObject3.toString()) == null) {
                            nLEStyText = null;
                        } else {
                            try {
                                nLEStyText = new NLEStyText(string);
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                        arrayList2.add(nLEStyText);
                    }
                    th = th4;
                    th = null;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.st.del.inf20", "atetemsti", "java/lang/Throwable", ProfileManager.VERSION);
                    } catch (Throwable th5) {
                        th = th5;
                    }
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        th = th6;
                        th = th;
                        try {
                            CloseableKt.closeFinally(fileReader, th);
                            throw th;
                        } catch (Throwable th7) {
                            th = th7;
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.st.del.inf20", "atetemsti", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            textTemplateParams.setUseNewEffectProtocol(C0S4U.LIZ(LLIIIILZ(str2).getCreationData()));
                            return iNLEStickerEditorRuntimeLLIIII.D5(textTemplateParams);
                        }
                    }
                }
            }
            try {
                Intrinsics.checkNotNullParameter(list2, "<set-?>");
                textTemplateParams.j = list2;
                Iterator it3 = arrayList.iterator();
                int i2 = 0;
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    JsonElement jsonElement2 = (JsonElement) next2;
                    if (!textTemplateParams.b.containsKey(Integer.valueOf(i2)) && (asJsonObject = jsonElement2.getAsJsonObject().getAsJsonObject("text_params")) != null && (asJsonObject2 = asJsonObject.getAsJsonObject()) != null && (jsonElement = asJsonObject2.get("text")) != null && (asString2 = jsonElement.getAsString()) != null) {
                        textTemplateParams.b.put(Integer.valueOf(i2), asString2);
                    }
                    JsonElement jsonElement3 = jsonElement2.getAsJsonObject().get("font_resource_id");
                    if (jsonElement3 != null) {
                        asString = jsonElement3.getAsString();
                    } else {
                        asString = null;
                    }
                    if (asString == null || asString.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        textTemplateParams.e.put(Integer.valueOf(i2), asString);
                    }
                    i2 = i3;
                }
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    if (map != null) {
                        num = map.get(Integer.valueOf(i4));
                    } else {
                        num = null;
                    }
                    if (map2 != null) {
                        num2 = map2.get(Integer.valueOf(i4));
                    } else {
                        num2 = null;
                    }
                    if (map3 != null) {
                        num3 = map3.get(Integer.valueOf(i4));
                    } else {
                        num3 = null;
                    }
                    if (map4 == null) {
                        str4 = null;
                    } else {
                        str4 = map4.get(Integer.valueOf(i4));
                    }
                    LLIIIZ(textTemplateParams, num, num2, num3, str4, i4);
                }
            } catch (Throwable th8) {
                th = th8;
                th = null;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.st.del.inf20", "atetemsti", "java/lang/Throwable", ProfileManager.VERSION);
                throw th;
            }
        } catch (Throwable th9) {
            th = th9;
        }
        try {
            CloseableKt.closeFinally(fileReader, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th10) {
            th = th10;
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.st.del.inf20", "atetemsti", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            textTemplateParams.setUseNewEffectProtocol(C0S4U.LIZ(LLIIIILZ(str2).getCreationData()));
            return iNLEStickerEditorRuntimeLLIIII.D5(textTemplateParams);
        }
        textTemplateParams.setUseNewEffectProtocol(C0S4U.LIZ(LLIIIILZ(str2).getCreationData()));
        return iNLEStickerEditorRuntimeLLIIII.D5(textTemplateParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC732900SiD
    public final String LJJIZ(String path, List<String> idList, List<String> pathList, float f2, float f3, Map<Integer, String> name, int i, String str, Float f4, Float f5, Long l, Long l2, List<Pair<Integer, Integer>> list, String str2, String str3, String str4, Integer num, Map<Integer, Integer> map, Map<Integer, Integer> map2, Map<Integer, Integer> map3, Map<Integer, String> map4, Map<Integer, String> map5, String str5, String tabId) {
        long jLongValue;
        long duration;
        int size;
        int size2;
        int size3;
        int size4;
        int length;
        int iIntValue;
        int iIntValue2;
        Object next;
        long jLongValue2;
        long jLongValue3;
        Integer numValueOf;
        Integer num2;
        Integer num3;
        String str6;
        String str7;
        C713930Rsi c713930Rsi;
        int iLongValue;
        int iLongValue2;
        int iLongValue3;
        String str8 = str5;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(idList, "idList");
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLLIIII = LLIIII(str);
        TextTemplateParams textTemplateParams = new TextTemplateParams(path);
        if (str8 == null) {
            str8 = "";
        }
        textTemplateParams.f = str8;
        textTemplateParams.f13185m = true;
        textTemplateParams.h = idList;
        textTemplateParams.i = pathList;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        textTemplateParams.setStartTime(jLongValue);
        if (l2 != null) {
            duration = l2.longValue();
        } else {
            duration = LLII(str).LJIIJ().getDuration();
        }
        textTemplateParams.setEndTime(duration);
        textTemplateParams.setX(f2);
        textTemplateParams.setY(f3);
        textTemplateParams.LIZ(MapsKt__MapsKt.toMutableMap(name));
        textTemplateParams.setLayer(i);
        if (f4 != null) {
            textTemplateParams.setScale(f4.floatValue());
        }
        if (f5 != null) {
            textTemplateParams.setRotation(f5.floatValue());
        }
        textTemplateParams.w = num;
        textTemplateParams.q = list;
        textTemplateParams.f13186t = str2;
        textTemplateParams.u = str3;
        textTemplateParams.v = str4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (TextTemplateParams.TextTemplateBizDataKey textTemplateBizDataKey : TextTemplateParams.TextTemplateBizDataKey.values()) {
            if (C731470Sfu.LIZ[textTemplateBizDataKey.ordinal()] == 4) {
                linkedHashMap.put(textTemplateBizDataKey, tabId);
            }
        }
        textTemplateParams.z = linkedHashMap;
        if (map != null) {
            size = map.size();
        } else {
            size = 0;
        }
        int[] iArr = new int[3];
        if (map2 != null) {
            size2 = map2.size();
        } else {
            size2 = 0;
        }
        iArr[0] = size2;
        if (map3 != null) {
            size3 = map3.size();
        } else {
            size3 = 0;
        }
        iArr[1] = size3;
        if (map4 != null) {
            size4 = map4.size();
        } else {
            size4 = 0;
        }
        iArr[2] = size4;
        int iMaxOf = ComparisonsKt___ComparisonsJvmKt.maxOf(size, iArr);
        for (int i2 = 0; i2 < iMaxOf; i2++) {
            if (map != null) {
                numValueOf = map.get(Integer.valueOf(i2));
            } else {
                numValueOf = null;
            }
            if (map2 != null) {
                num2 = map2.get(Integer.valueOf(i2));
            } else {
                num2 = null;
            }
            if (map3 != null) {
                num3 = map3.get(Integer.valueOf(i2));
            } else {
                num3 = null;
            }
            if (map4 != null) {
                str6 = map4.get(Integer.valueOf(i2));
            } else {
                str6 = null;
            }
            if (map5 != null) {
                str7 = map5.get(Integer.valueOf(i2));
            } else {
                str7 = null;
            }
            textTemplateParams.w = num2;
            if (textTemplateParams.o.get(Integer.valueOf(i2)) == 0) {
                textTemplateParams.o.put(Integer.valueOf(i2), new C713940Rsj());
            }
            C713940Rsj c713940Rsj = (C713940Rsj) textTemplateParams.o.get(Integer.valueOf(i2));
            if (c713940Rsj != null) {
                c713940Rsj.LIZ = num2;
            }
            C713940Rsj c713940Rsj2 = (C713940Rsj) textTemplateParams.o.get(Integer.valueOf(i2));
            if (c713940Rsj2 != null) {
                c713940Rsj2.LIZIZ = numValueOf;
            }
            C713940Rsj c713940Rsj3 = (C713940Rsj) textTemplateParams.o.get(Integer.valueOf(i2));
            if (c713940Rsj3 != null) {
                c713940Rsj3.LIZJ = num3;
            }
            C713940Rsj c713940Rsj4 = (C713940Rsj) textTemplateParams.o.get(Integer.valueOf(i2));
            if (c713940Rsj4 != null) {
                c713940Rsj4.LIZLLL = str6;
            }
            if (textTemplateParams.n.get(Integer.valueOf(i2)) == 0) {
                textTemplateParams.n.put(Integer.valueOf(i2), new ArrayList());
            }
            List list2 = (List) textTemplateParams.n.get(Integer.valueOf(i2));
            if (list2 == null || (c713930Rsi = (C713930Rsi) CollectionsKt___CollectionsKt.firstOrNull(list2)) == null) {
                c713930Rsi = new C713930Rsi();
                List list3 = (List) textTemplateParams.n.get(Integer.valueOf(i2));
                if (list3 != null) {
                    list3.add(c713930Rsi);
                }
            }
            if (num3 != null) {
                num3.intValue();
            }
            if (num2 != null) {
                long jIntValue = num2.intValue();
                c713930Rsi.LIZIZ = Long.valueOf(jIntValue);
                c713930Rsi.LIZJ = Long.valueOf(jIntValue);
            }
            if (str7 != null) {
                c713930Rsi.LIZ = str7;
            }
            if (numValueOf != null) {
                int iIntValue3 = numValueOf.intValue();
                c713930Rsi.LJIILJJIL = Integer.valueOf(iIntValue3);
                numValueOf = Integer.valueOf(iIntValue3 + 1);
            } else {
                new ALambdaS848S0100000_17(c713930Rsi, 691);
            }
            if (c713930Rsi.LIZIZ == null) {
                c713930Rsi.LIZJ = null;
                c713930Rsi.LJIIJ = null;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 1) {
                    c713930Rsi.LJI = false;
                    c713930Rsi.LJII = Float.valueOf(0.0f);
                    c713930Rsi.LJIIIIZZ = 0L;
                    c713930Rsi.LJIIIZ = Boolean.FALSE;
                    c713930Rsi.LJIIJ = 0L;
                    c713930Rsi.LJIIJJI = false;
                    c713930Rsi.LJIIL = Float.valueOf(0.0f);
                    c713930Rsi.LJIILIIL = Float.valueOf(0.0f);
                    Long l3 = c713930Rsi.LIZIZ;
                    if (l3 == null) {
                        c713930Rsi.LIZJ = -1L;
                    } else {
                        c713930Rsi.LIZJ = l3;
                    }
                } else if (numValueOf != null) {
                    if (numValueOf.intValue() == 2) {
                        c713930Rsi.LJI = false;
                        c713930Rsi.LJII = Float.valueOf(0.0f);
                        c713930Rsi.LJIIIIZZ = 0L;
                        c713930Rsi.LJIIIZ = Boolean.TRUE;
                        Long l4 = c713930Rsi.LIZIZ;
                        if (l4 == null) {
                            c713930Rsi.LJIIJ = -1L;
                        } else {
                            c713930Rsi.LJIIJ = l4;
                        }
                        c713930Rsi.LJIIJJI = true;
                        c713930Rsi.LJIIL = Float.valueOf(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        c713930Rsi.LJIILIIL = Float.valueOf(0.3f);
                        Long l5 = c713930Rsi.LJIIJ;
                        if (l5 != null) {
                            iLongValue3 = (int) l5.longValue();
                        } else {
                            iLongValue3 = 0;
                        }
                        c713930Rsi.LIZJ = Long.valueOf(C734650Sl2.LIZLLL(iLongValue3));
                    } else if (numValueOf.intValue() == 3) {
                        c713930Rsi.LJI = false;
                        c713930Rsi.LJII = Float.valueOf(0.0f);
                        c713930Rsi.LJIIIIZZ = 0L;
                        c713930Rsi.LJIIIZ = Boolean.TRUE;
                        if (c713930Rsi.LIZIZ == null) {
                            c713930Rsi.LJIIJ = Long.valueOf(TextStickerEditText.LIZIZ(-1));
                        } else {
                            c713930Rsi.LJIIJ = Long.valueOf(TextStickerEditText.LIZIZ((int) r0.longValue()));
                        }
                        c713930Rsi.LJIIJJI = true;
                        c713930Rsi.LJIIL = Float.valueOf(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        c713930Rsi.LJIILIIL = Float.valueOf(0.3f);
                        c713930Rsi.LIZJ = -1L;
                    } else if (numValueOf.intValue() == 4) {
                        c713930Rsi.LJI = true;
                        c713930Rsi.LJII = Float.valueOf(0.1f);
                        Long l6 = c713930Rsi.LIZIZ;
                        if (l6 == null) {
                            c713930Rsi.LIZJ = -1L;
                        } else {
                            c713930Rsi.LIZJ = l6;
                        }
                        Long l7 = c713930Rsi.LIZJ;
                        if (l7 != null) {
                            iLongValue2 = (int) l7.longValue();
                        } else {
                            iLongValue2 = 0;
                        }
                        c713930Rsi.LJIIIIZZ = Long.valueOf(C734370Ska.LIZ(iLongValue2));
                        c713930Rsi.LJIIIZ = Boolean.FALSE;
                        c713930Rsi.LJIIJ = 0L;
                        c713930Rsi.LJIIJJI = false;
                        c713930Rsi.LJIIL = Float.valueOf(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        c713930Rsi.LJIILIIL = Float.valueOf(0.3f);
                    } else if (numValueOf.intValue() == 5) {
                        c713930Rsi.LJI = false;
                        c713930Rsi.LJII = Float.valueOf(0.0f);
                        c713930Rsi.LJIIIIZZ = 0L;
                        c713930Rsi.LJIIIZ = Boolean.TRUE;
                        Long l8 = c713930Rsi.LIZIZ;
                        if (l8 == null) {
                            c713930Rsi.LJIIJ = -1L;
                        } else {
                            c713930Rsi.LJIIJ = l8;
                        }
                        c713930Rsi.LJIIJJI = false;
                        c713930Rsi.LJIIL = Float.valueOf(0.0f);
                        c713930Rsi.LJIILIIL = Float.valueOf(0.0f);
                        Long l9 = c713930Rsi.LJIIJ;
                        if (l9 != null) {
                            iLongValue = (int) l9.longValue();
                        } else {
                            iLongValue = 0;
                        }
                        c713930Rsi.LIZJ = Long.valueOf(C734650Sl2.LIZLLL(iLongValue));
                    } else if (numValueOf.intValue() == -1) {
                        c713930Rsi.LJI = false;
                        c713930Rsi.LJII = null;
                        c713930Rsi.LJIIIIZZ = null;
                        c713930Rsi.LJIIIZ = Boolean.FALSE;
                        c713930Rsi.LJIIJ = null;
                        c713930Rsi.LJIIJJI = false;
                        c713930Rsi.LJIIL = null;
                        c713930Rsi.LJIILIIL = null;
                    }
                }
            }
        }
        int i3 = 0;
        for (Object obj : name.keySet()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((Number) obj).intValue();
            String str9 = name.get(Integer.valueOf(i3));
            if (str9 != null) {
                length = str9.length();
            } else {
                length = 0;
            }
            List list4 = (List) textTemplateParams.n.get(Integer.valueOf(i3));
            if (list4 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list4) {
                    C713930Rsi c713930Rsi2 = (C713930Rsi) obj2;
                    if (c713930Rsi2.LIZLLL != null && c713930Rsi2.LJFF != null) {
                        arrayList.add(obj2);
                    }
                }
                if (length > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        C713930Rsi c713930Rsi3 = (C713930Rsi) next2;
                        Integer num4 = c713930Rsi3.LIZLLL;
                        Intrinsics.checkNotNull(num4);
                        if (num4.intValue() >= 0) {
                            Integer num5 = c713930Rsi3.LJFF;
                            Intrinsics.checkNotNull(num5);
                            if (num5.intValue() >= 0) {
                                arrayList2.add(next2);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            C713930Rsi c713930Rsi4 = (C713930Rsi) it2.next();
                            Integer num6 = c713930Rsi4.LIZLLL;
                            Intrinsics.checkNotNull(num6);
                            if (num6.intValue() >= 0) {
                                Integer num7 = c713930Rsi4.LIZLLL;
                                Intrinsics.checkNotNull(num7);
                                if (num7.intValue() != 0) {
                                    Integer num8 = c713930Rsi4.LIZLLL;
                                    Intrinsics.checkNotNull(num8);
                                    c713930Rsi4.LIZLLL = Integer.valueOf(num8.intValue() + length);
                                }
                            }
                            Integer num9 = c713930Rsi4.LJFF;
                            Intrinsics.checkNotNull(num9);
                            if (num9.intValue() >= 0) {
                                Integer num10 = c713930Rsi4.LJFF;
                                Intrinsics.checkNotNull(num10);
                                c713930Rsi4.LJFF = Integer.valueOf(num10.intValue() + length);
                            }
                        }
                    } else {
                        Iterator it3 = arrayList.iterator();
                        if (!it3.hasNext()) {
                            next = null;
                        } else {
                            next = it3.next();
                            if (it3.hasNext()) {
                                Long l10 = ((C713930Rsi) next).LJ;
                                if (l10 != null) {
                                    jLongValue2 = l10.longValue();
                                } else {
                                    jLongValue2 = 0;
                                }
                                do {
                                    Object next3 = it3.next();
                                    Long l11 = ((C713930Rsi) next3).LJ;
                                    if (l11 != null) {
                                        jLongValue3 = l11.longValue();
                                    } else {
                                        jLongValue3 = 0;
                                    }
                                    if (jLongValue2 < jLongValue3) {
                                        next = next3;
                                        jLongValue2 = jLongValue3;
                                    }
                                } while (it3.hasNext());
                            }
                        }
                        C713930Rsi c713930Rsi5 = (C713930Rsi) next;
                        if (c713930Rsi5 != null) {
                            c713930Rsi5.LIZLLL = 0;
                            c713930Rsi5.LJFF = Integer.valueOf(length);
                        }
                    }
                } else if (length < 0) {
                    int i5 = -length;
                    Iterator it4 = arrayList.iterator();
                    Intrinsics.checkNotNull(it4, "null cannot be cast to non-null type kotlin.collections.MutableIterator<com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.RichText>");
                    Iterator itAsMutableIterator = TypeIntrinsics.asMutableIterator(it4);
                    while (itAsMutableIterator.hasNext()) {
                        C713930Rsi c713930Rsi6 = (C713930Rsi) itAsMutableIterator.next();
                        Integer num11 = c713930Rsi6.LIZLLL;
                        Intrinsics.checkNotNull(num11);
                        int iIntValue4 = num11.intValue();
                        Integer num12 = c713930Rsi6.LJFF;
                        Intrinsics.checkNotNull(num12);
                        int iIntValue5 = num12.intValue();
                        if (iIntValue4 >= 0 && iIntValue5 <= i5) {
                            c713930Rsi6.LIZLLL = -1;
                            c713930Rsi6.LJFF = -1;
                            c713930Rsi6.LJ = Long.valueOf(System.currentTimeMillis());
                        } else {
                            if (iIntValue4 >= i5) {
                                Integer num13 = c713930Rsi6.LIZLLL;
                                Intrinsics.checkNotNull(num13);
                                iIntValue = num13.intValue() - i5;
                            } else if (iIntValue4 >= 0) {
                                iIntValue = 0;
                            } else {
                                Integer num14 = c713930Rsi6.LIZLLL;
                                Intrinsics.checkNotNull(num14);
                                iIntValue = num14.intValue();
                            }
                            if (iIntValue5 >= i5) {
                                Integer num15 = c713930Rsi6.LJFF;
                                Intrinsics.checkNotNull(num15);
                                iIntValue2 = num15.intValue() - i5;
                            } else if (iIntValue5 >= 0) {
                                iIntValue2 = 0;
                            } else {
                                Integer num16 = c713930Rsi6.LJFF;
                                Intrinsics.checkNotNull(num16);
                                iIntValue2 = num16.intValue();
                            }
                            c713930Rsi6.LIZLLL = Integer.valueOf(iIntValue);
                            c713930Rsi6.LJFF = Integer.valueOf(iIntValue2);
                            if (iIntValue > iIntValue2) {
                                itAsMutableIterator.remove();
                            }
                        }
                    }
                }
            }
            i3 = i4;
        }
        textTemplateParams.setUseNewEffectProtocol(C0S4U.LIZ(LLIIIILZ(str).getCreationData()));
        String strD5 = iNLEStickerEditorRuntimeLLIIII.D5(textTemplateParams);
        NLEModel nLEModelLJIIIZ = LLII(str).LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iNLEStickerEditorRuntimeLLIIII.LJFF(nLEModelLJIIIZ);
        return strD5;
    }
}
