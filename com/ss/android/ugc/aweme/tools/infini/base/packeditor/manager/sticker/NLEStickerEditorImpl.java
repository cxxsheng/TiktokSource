package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker;

import X.C0S1P;
import X.C418520GMl;
import X.C712020Rpd;
import X.C713370Rro;
import X.C713750RsQ;
import X.C713830RsY;
import X.C713850Rsa;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.ImageStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.fetcher.InfoStickerFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.fetcher.NativeCompileFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.AddTemplateSegmentOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.BaseStickerPositionFastOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.BaseStickerPositionFastOperation2;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.BaseStickerRotationFastOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.BaseStickerScaleFastOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.BaseStickerUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.ImageStickerAddOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.ImageStickerUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.InfoStickerAddBufferOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.InfoStickerAddOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.InfoStickerListAddBufferOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.InfoStickerListUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.InfoStickerUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.LyricStickerAddOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.LyricStickerUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.NativeCompileAddOrUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.NativeCompileRemoveOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.NativeCompileUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.NativeRemoveExcludeOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.NewTextTemplateAddOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.NewTextTemplateUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.StickerRemoveOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.SubtitleAddContentOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.SubtitleRemoveClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.SubtitleRemoveOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.SubtitleStickerContentFastOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.SubtitleStickerStyleFastOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.TextStickerAddOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.TextStickerPlaceHolderUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.TextStickerUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.TextTemplateAddOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.TextTemplateUpdateOperation;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class NLEStickerEditorImpl implements INLEStickerEditor {
    public Function1<? super BaseOperation, Unit> LIZ;
    public final HashMap<String, InfoStickerParams> LIZIZ = new HashMap<>();
    public final HashMap<String, ImageStickerParams> LIZJ = new HashMap<>();
    public final HashMap<String, C713830RsY> LIZLLL = new HashMap<>();
    public final HashMap<String, C0S1P> LJ = new HashMap<>();
    public final HashMap<String, C713370Rro> LJFF = new HashMap<>();
    public final HashMap<String, TextTemplateParams> LJI = new HashMap<>();
    public HashMap<String, C713750RsQ> LJII = new HashMap<>();

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void LJIJ() {
        LLJILJIL().invoke(new SubtitleRemoveOperation());
    }

    public final Function1<BaseOperation, Unit> LLJILJIL() {
        Function1 function1 = this.LIZ;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final boolean P4() {
        String str;
        C713850Rsa subtitleStyle;
        C713850Rsa subtitleStyle2;
        Collection<InfoStickerParams> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        InfoStickerParams infoStickerParams = (InfoStickerParams) CollectionsKt___CollectionsKt.firstOrNull(collectionValues);
        String str2 = null;
        if (infoStickerParams != null && (subtitleStyle2 = infoStickerParams.getSubtitleStyle()) != null) {
            str = subtitleStyle2.LJII;
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        Collection<InfoStickerParams> collectionValues2 = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        InfoStickerParams infoStickerParams2 = (InfoStickerParams) CollectionsKt___CollectionsKt.firstOrNull(collectionValues2);
        if (infoStickerParams2 != null && (subtitleStyle = infoStickerParams2.getSubtitleStyle()) != null) {
            str2 = subtitleStyle.LJII;
        }
        if (Intrinsics.areEqual(str2, "null")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void i5() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, InfoStickerParams> entry : this.LIZIZ.entrySet()) {
            String presetUUIDs = entry.getValue().getPresetUUIDs();
            if (presetUUIDs != null && presetUUIDs.length() != 0) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.LIZIZ.remove(it.next());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, TextTemplateParams> entry2 : this.LJI.entrySet()) {
            String presetUUIDs2 = entry2.getValue().getPresetUUIDs();
            if (presetUUIDs2 != null && presetUUIDs2.length() != 0) {
                arrayList2.add(entry2.getKey());
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            this.LJI.remove(it2.next());
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void A5(C713750RsQ nativeCompileParams) {
        Intrinsics.checkNotNullParameter(nativeCompileParams, "nativeCompileParams");
        LLJILJIL().invoke(new NativeCompileAddOrUpdateOperation(nativeCompileParams));
        HashMap<String, C713750RsQ> map = this.LJII;
        String str = nativeCompileParams.LIZJ;
        Intrinsics.checkNotNull(str);
        map.put(str, nativeCompileParams);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void U4(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LLJILJIL().invoke(new NativeCompileRemoveOperation(uuid));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void V4(C713750RsQ nativeCompileParams) {
        Intrinsics.checkNotNullParameter(nativeCompileParams, "nativeCompileParams");
        LLJILJIL().invoke(new NativeCompileUpdateOperation(nativeCompileParams));
        String str = nativeCompileParams.LIZJ;
        if (str != null) {
            this.LJII.put(str, nativeCompileParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final C713750RsQ X4(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C713750RsQ c713750RsQ = this.LJII.get(uuid);
        if (c713750RsQ != null) {
            return c713750RsQ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void d5(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LLJILJIL().invoke(new SubtitleRemoveClipOperation(uuid));
        if (LJIJI(uuid) != null) {
            this.LIZIZ.remove(uuid);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void k5(HashSet<String> excludeUuids) {
        Intrinsics.checkNotNullParameter(excludeUuids, "excludeUuids");
        LLJILJIL().invoke(new NativeRemoveExcludeOperation(excludeUuids));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void updateList(List<InfoStickerParams> stickerParams) {
        Intrinsics.checkNotNullParameter(stickerParams, "stickerParams");
        LLJILJIL().invoke(new InfoStickerListUpdateOperation(stickerParams));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void v5(InfoStickerParams infoStickerParams) {
        Intrinsics.checkNotNullParameter(infoStickerParams, "infoStickerParams");
        LLJILJIL().invoke(new SubtitleAddContentOperation(infoStickerParams));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final String D5(TextTemplateParams textTemplateParams) {
        Intrinsics.checkNotNullParameter(textTemplateParams, "textTemplateParams");
        if (textTemplateParams.f13185m) {
            LLJILJIL().invoke(new NewTextTemplateAddOperation(textTemplateParams));
        } else {
            LLJILJIL().invoke(new TextTemplateAddOperation(textTemplateParams));
        }
        if (textTemplateParams.getUuid() != null) {
            HashMap<String, TextTemplateParams> map = this.LJI;
            String uuid = textTemplateParams.getUuid();
            Intrinsics.checkNotNull(uuid);
            map.put(uuid, textTemplateParams);
            String uuid2 = textTemplateParams.getUuid();
            Intrinsics.checkNotNull(uuid2);
            return uuid2;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final int LJI(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BaseStickerParams baseStickerParamsLJIJI = LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[NLEStickerEditorImpl.kt removeInfoSticker], sticker compile, type=");
            sb.append(baseStickerParamsLJIJI.getType());
            toolsLogger.LIZ(c418520GMl, StringBuilderCache.release(sb));
            LLJILJIL().invoke(new StickerRemoveOperation(baseStickerParamsLJIJI));
            this.LIZIZ.remove(uuid);
            this.LIZJ.remove(uuid);
            this.LIZLLL.remove(uuid);
            this.LJ.remove(uuid);
            this.LJI.remove(uuid);
            this.LJFF.remove(uuid);
            return 0;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final List<String> LJIILJJIL(List<InfoStickerParams> infoStickerParamsList) {
        Intrinsics.checkNotNullParameter(infoStickerParamsList, "infoStickerParamsList");
        LLJILJIL().invoke(new InfoStickerListAddBufferOperation(infoStickerParamsList));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(infoStickerParamsList, 10));
        for (InfoStickerParams infoStickerParams : infoStickerParamsList) {
            HashMap<String, InfoStickerParams> map = this.LIZIZ;
            String uuid = infoStickerParams.getUuid();
            Intrinsics.checkNotNull(uuid);
            map.put(uuid, infoStickerParams);
            String uuid2 = infoStickerParams.getUuid();
            Intrinsics.checkNotNull(uuid2);
            arrayList.add(uuid2);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final BaseStickerParams LJIJI(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        InfoStickerParams infoStickerParams = this.LIZIZ.get(uuid);
        if (infoStickerParams != null) {
            return infoStickerParams;
        }
        ImageStickerParams imageStickerParams = this.LIZJ.get(uuid);
        if (imageStickerParams != null) {
            return imageStickerParams;
        }
        C713830RsY c713830RsY = this.LIZLLL.get(uuid);
        if (c713830RsY != null) {
            return c713830RsY;
        }
        C0S1P c0s1p = this.LJ.get(uuid);
        if (c0s1p != null) {
            return c0s1p;
        }
        TextTemplateParams textTemplateParams = this.LJI.get(uuid);
        if (textTemplateParams != null) {
            return textTemplateParams;
        }
        C713370Rro c713370Rro = this.LJFF.get(uuid);
        if (c713370Rro != null) {
            return c713370Rro;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final String Q4(C713830RsY lyricStickerParams) {
        Intrinsics.checkNotNullParameter(lyricStickerParams, "lyricStickerParams");
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NLEStickerEditorImpl.kt addImageSticker], sticker compile, type=");
        sb.append(lyricStickerParams.getType());
        sb.append(", path=");
        sb.append(lyricStickerParams.a);
        toolsLogger.LIZ(c418520GMl, StringBuilderCache.release(sb));
        LLJILJIL().invoke(new LyricStickerAddOperation(lyricStickerParams));
        HashMap<String, C713830RsY> map = this.LIZLLL;
        String uuid = lyricStickerParams.getUuid();
        Intrinsics.checkNotNull(uuid);
        map.put(uuid, lyricStickerParams);
        String uuid2 = lyricStickerParams.getUuid();
        Intrinsics.checkNotNull(uuid2);
        return uuid2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final String R4(C0S1P textStickerParams) {
        Intrinsics.checkNotNullParameter(textStickerParams, "textStickerParams");
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NLEStickerEditorImpl.kt addImageSticker], sticker compile, type=");
        sb.append(textStickerParams.getType());
        sb.append(", jsonParams=");
        sb.append(textStickerParams.a);
        toolsLogger.LIZ(c418520GMl, StringBuilderCache.release(sb));
        LLJILJIL().invoke(new TextStickerAddOperation(textStickerParams));
        HashMap<String, C0S1P> map = this.LJ;
        String uuid = textStickerParams.getUuid();
        Intrinsics.checkNotNull(uuid);
        map.put(uuid, textStickerParams);
        String uuid2 = textStickerParams.getUuid();
        Intrinsics.checkNotNull(uuid2);
        return uuid2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final String n5(InfoStickerParams infoStickerParams) {
        Intrinsics.checkNotNullParameter(infoStickerParams, "infoStickerParams");
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NLEStickerEditorImpl.kt addInfoSticker], sticker compile, type=");
        sb.append(infoStickerParams.getType());
        sb.append(", stickerId=");
        sb.append(infoStickerParams.getStickerId());
        toolsLogger.LIZ(c418520GMl, StringBuilderCache.release(sb));
        LLJILJIL().invoke(new InfoStickerAddOperation(infoStickerParams));
        HashMap<String, InfoStickerParams> map = this.LIZIZ;
        String uuid = infoStickerParams.getUuid();
        Intrinsics.checkNotNull(uuid);
        map.put(uuid, infoStickerParams);
        String uuid2 = infoStickerParams.getUuid();
        Intrinsics.checkNotNull(uuid2);
        return uuid2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final String t5(InfoStickerParams infoStickerParams) {
        Intrinsics.checkNotNullParameter(infoStickerParams, "infoStickerParams");
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NLEStickerEditorImpl.kt addInfoStickerWithBuffer], sticker compile, type=");
        sb.append(infoStickerParams.getType());
        sb.append(", stickerId=");
        sb.append(infoStickerParams.getStickerId());
        toolsLogger.LIZ(c418520GMl, StringBuilderCache.release(sb));
        infoStickerParams.setBuffer(true);
        LLJILJIL().invoke(new InfoStickerAddBufferOperation(infoStickerParams));
        HashMap<String, InfoStickerParams> map = this.LIZIZ;
        String uuid = infoStickerParams.getUuid();
        Intrinsics.checkNotNull(uuid);
        map.put(uuid, infoStickerParams);
        String uuid2 = infoStickerParams.getUuid();
        Intrinsics.checkNotNull(uuid2);
        return uuid2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final String w5(ImageStickerParams imageStickerParams) {
        Intrinsics.checkNotNullParameter(imageStickerParams, "imageStickerParams");
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NLEStickerEditorImpl.kt addImageSticker], sticker compile, type=");
        sb.append(imageStickerParams.getType());
        sb.append(", path=");
        sb.append(imageStickerParams.a);
        toolsLogger.LIZ(c418520GMl, StringBuilderCache.release(sb));
        LLJILJIL().invoke(new ImageStickerAddOperation(imageStickerParams));
        HashMap<String, ImageStickerParams> map = this.LIZJ;
        String uuid = imageStickerParams.getUuid();
        Intrinsics.checkNotNull(uuid);
        map.put(uuid, imageStickerParams);
        String uuid2 = imageStickerParams.getUuid();
        Intrinsics.checkNotNull(uuid2);
        return uuid2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void c5(C713850Rsa c713850Rsa) {
        BaseStickerParams baseStickerParamsLJIJI;
        LLJILJIL().invoke(new SubtitleStickerStyleFastOperation(c713850Rsa));
        Collection<InfoStickerParams> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((BaseStickerParams) obj).getType() == BaseStickerParams.Type.AUTO_SUBTITLE) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String uuid = ((BaseStickerParams) it.next()).getUuid();
            if (uuid != null && (baseStickerParamsLJIJI = LJIJI(uuid)) != null && (baseStickerParamsLJIJI instanceof InfoStickerParams)) {
                InfoStickerParams infoStickerParams = (InfoStickerParams) baseStickerParamsLJIJI;
                if (infoStickerParams.getSubtitleStyle() == null) {
                    infoStickerParams.setSubtitleStyle(new C713850Rsa(null, null, null, null, null, null, null, null, 1023));
                }
                C713850Rsa subtitleStyle = infoStickerParams.getSubtitleStyle();
                if (subtitleStyle != null) {
                    subtitleStyle.LJII = c713850Rsa.LJII;
                }
                C713850Rsa subtitleStyle2 = infoStickerParams.getSubtitleStyle();
                if (subtitleStyle2 != null) {
                    subtitleStyle2.LIZLLL = c713850Rsa.LIZLLL;
                }
                C713850Rsa subtitleStyle3 = infoStickerParams.getSubtitleStyle();
                if (subtitleStyle3 != null) {
                    subtitleStyle3.LIZIZ = c713850Rsa.LIZIZ;
                }
                C713850Rsa subtitleStyle4 = infoStickerParams.getSubtitleStyle();
                if (subtitleStyle4 != null) {
                    subtitleStyle4.LJ = c713850Rsa.LJ;
                }
                C713850Rsa subtitleStyle5 = infoStickerParams.getSubtitleStyle();
                if (subtitleStyle5 != null) {
                    subtitleStyle5.LJI = c713850Rsa.LJI;
                }
                C713850Rsa subtitleStyle6 = infoStickerParams.getSubtitleStyle();
                if (subtitleStyle6 != null) {
                    subtitleStyle6.LJFF = c713850Rsa.LJFF;
                }
                C713850Rsa subtitleStyle7 = infoStickerParams.getSubtitleStyle();
                if (subtitleStyle7 != null) {
                    subtitleStyle7.LIZJ = c713850Rsa.LIZJ;
                }
                C713850Rsa subtitleStyle8 = infoStickerParams.getSubtitleStyle();
                if (subtitleStyle8 != null) {
                    subtitleStyle8.LJIIIIZZ = c713850Rsa.LJIIIIZZ;
                }
                C713850Rsa subtitleStyle9 = infoStickerParams.getSubtitleStyle();
                if (subtitleStyle9 != null) {
                    subtitleStyle9.LJIIIZ = c713850Rsa.LJIIIZ;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void j5(BaseStickerParams stickerParams) {
        Intrinsics.checkNotNullParameter(stickerParams, "stickerParams");
        if (stickerParams instanceof C713830RsY) {
            LLJILJIL().invoke(new LyricStickerUpdateOperation((C713830RsY) stickerParams));
            return;
        }
        if (stickerParams instanceof InfoStickerParams) {
            LLJILJIL().invoke(new InfoStickerUpdateOperation((InfoStickerParams) stickerParams));
            return;
        }
        if (stickerParams instanceof ImageStickerParams) {
            LLJILJIL().invoke(new ImageStickerUpdateOperation((ImageStickerParams) stickerParams));
            return;
        }
        if (stickerParams instanceof C713370Rro) {
            LLJILJIL().invoke(new TextStickerPlaceHolderUpdateOperation((C713370Rro) stickerParams));
            return;
        }
        if (stickerParams instanceof C0S1P) {
            LLJILJIL().invoke(new TextStickerUpdateOperation((C0S1P) stickerParams));
            return;
        }
        if (stickerParams instanceof TextTemplateParams) {
            TextTemplateParams textTemplateParams = (TextTemplateParams) stickerParams;
            if (textTemplateParams.f13185m) {
                LLJILJIL().invoke(new NewTextTemplateUpdateOperation(textTemplateParams));
                return;
            } else {
                LLJILJIL().invoke(new TextTemplateUpdateOperation(textTemplateParams));
                return;
            }
        }
        LLJILJIL().invoke(new BaseStickerUpdateOperation(stickerParams));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void z5(List list) {
        Object next;
        if (list != null) {
            Collection<InfoStickerParams> collectionValues = this.LIZIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((BaseStickerParams) obj).getType() == BaseStickerParams.Type.AUTO_SUBTITLE) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InfoStickerParams infoStickerParams = (InfoStickerParams) it.next();
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((C713850Rsa) next).LIZ, infoStickerParams.getUuid())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C713850Rsa c713850Rsa = (C713850Rsa) next;
                if (c713850Rsa != null) {
                    if (infoStickerParams.getSubtitleStyle() == null) {
                        infoStickerParams.setSubtitleStyle(new C713850Rsa(null, null, null, null, null, null, null, null, 1023));
                    }
                    C713850Rsa subtitleStyle = infoStickerParams.getSubtitleStyle();
                    if (subtitleStyle != null) {
                        subtitleStyle.LJII = c713850Rsa.LJII;
                    }
                    C713850Rsa subtitleStyle2 = infoStickerParams.getSubtitleStyle();
                    if (subtitleStyle2 != null) {
                        subtitleStyle2.LIZLLL = c713850Rsa.LIZLLL;
                    }
                    C713850Rsa subtitleStyle3 = infoStickerParams.getSubtitleStyle();
                    if (subtitleStyle3 != null) {
                        subtitleStyle3.LIZIZ = c713850Rsa.LIZIZ;
                    }
                    C713850Rsa subtitleStyle4 = infoStickerParams.getSubtitleStyle();
                    if (subtitleStyle4 != null) {
                        subtitleStyle4.LJ = c713850Rsa.LJ;
                    }
                    C713850Rsa subtitleStyle5 = infoStickerParams.getSubtitleStyle();
                    if (subtitleStyle5 != null) {
                        subtitleStyle5.LJI = c713850Rsa.LJI;
                    }
                    C713850Rsa subtitleStyle6 = infoStickerParams.getSubtitleStyle();
                    if (subtitleStyle6 != null) {
                        subtitleStyle6.LJFF = c713850Rsa.LJFF;
                    }
                    C713850Rsa subtitleStyle7 = infoStickerParams.getSubtitleStyle();
                    if (subtitleStyle7 != null) {
                        subtitleStyle7.LIZJ = c713850Rsa.LIZJ;
                    }
                    C713850Rsa subtitleStyle8 = infoStickerParams.getSubtitleStyle();
                    if (subtitleStyle8 != null) {
                        subtitleStyle8.LJIIIIZZ = c713850Rsa.LJIIIIZZ;
                    }
                    C713850Rsa subtitleStyle9 = infoStickerParams.getSubtitleStyle();
                    if (subtitleStyle9 != null) {
                        subtitleStyle9.LJIIIZ = c713850Rsa.LJIIIZ;
                    }
                    Intrinsics.checkNotNull(infoStickerParams);
                    j5(infoStickerParams);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor
    public final void LJFF(NLEModel nleModel) {
        String strLJ;
        NLEResourceNode nLEResourceNodeLJIIJ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Iterator<BaseStickerParams> it = new InfoStickerFetcher().LIZJ(nleModel).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            BaseStickerParams next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            BaseStickerParams baseStickerParams = next;
            if (baseStickerParams instanceof InfoStickerParams) {
                HashMap<String, InfoStickerParams> map = this.LIZIZ;
                String uuid = baseStickerParams.getUuid();
                Intrinsics.checkNotNull(uuid);
                map.put(uuid, baseStickerParams);
            } else if (baseStickerParams instanceof ImageStickerParams) {
                HashMap<String, ImageStickerParams> map2 = this.LIZJ;
                String uuid2 = baseStickerParams.getUuid();
                Intrinsics.checkNotNull(uuid2);
                map2.put(uuid2, baseStickerParams);
            } else if (baseStickerParams instanceof C713830RsY) {
                HashMap<String, C713830RsY> map3 = this.LIZLLL;
                String uuid3 = baseStickerParams.getUuid();
                Intrinsics.checkNotNull(uuid3);
                map3.put(uuid3, baseStickerParams);
            } else if (baseStickerParams instanceof C0S1P) {
                HashMap<String, C0S1P> map4 = this.LJ;
                String uuid4 = baseStickerParams.getUuid();
                Intrinsics.checkNotNull(uuid4);
                map4.put(uuid4, baseStickerParams);
            } else if (baseStickerParams instanceof TextTemplateParams) {
                HashMap<String, TextTemplateParams> map5 = this.LJI;
                String uuid5 = baseStickerParams.getUuid();
                Intrinsics.checkNotNull(uuid5);
                map5.put(uuid5, baseStickerParams);
            }
        }
        new NativeCompileFetcher();
        ArrayList arrayList = new ArrayList();
        HashMap<String, C713750RsQ> map6 = new HashMap<>();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
        while (it2.hasNext()) {
            NLETrack next2 = it2.next();
            NLETrack nLETrack = next2;
            Intrinsics.checkNotNull(nLETrack);
            if (Intrinsics.areEqual(C712020Rpd.LJIIJ(nLETrack), "NATIVE_COMPILE")) {
                arrayList2.add(next2);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it3.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it4 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (true) {
                if (it4.hasNext()) {
                    NLETrackSlot next3 = it4.next();
                    if (NLESegmentImageSticker.LJIIIZ(next3.LJJLIIIJILLIZJL()) != null) {
                        if (next3 != null) {
                            arrayList.add(next3);
                        }
                    }
                }
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) it5.next();
            String uuid6 = nLETrackSlot.getUUID();
            C713750RsQ c713750RsQ = new C713750RsQ();
            c713750RsQ.LIZLLL = nLETrackSlot;
            c713750RsQ.LIZJ = nLETrackSlot.getUUID();
            NLESegmentImageSticker nLESegmentImageStickerLJIIIZ = NLESegmentImageSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentImageStickerLJIIIZ != null && (nLEResourceNodeLJIIJ = nLESegmentImageStickerLJIIIZ.LJIIJ()) != null) {
                strLJ = nLEResourceNodeLJIIJ.LJ();
            } else {
                strLJ = null;
            }
            c713750RsQ.LIZIZ = strLJ;
            c713750RsQ.LJ = nLETrackSlot.LJIIIIZZ();
            c713750RsQ.LJFF = nLETrackSlot.LJII();
            long j = 1000;
            c713750RsQ.LJI = nLETrackSlot.LJIIJJI() / j;
            c713750RsQ.LJII = nLETrackSlot.LIZIZ() / j;
            c713750RsQ.LJIIIIZZ = nLETrackSlot.LIZJ();
            HashMap map7 = new HashMap();
            ArrayList<String> extraKeys = nLETrackSlot.getExtraKeys();
            Intrinsics.checkNotNullExpressionValue(extraKeys, "getExtraKeys(...)");
            Iterator<String> it6 = extraKeys.iterator();
            while (it6.hasNext()) {
                String next4 = it6.next();
                map7.put(next4, nLETrackSlot.getExtra(next4));
            }
            c713750RsQ.LJIIIZ = map7;
            map6.put(uuid6, c713750RsQ);
        }
        this.LJII = map6;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void LJIIIZ(float f, List uuids) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        LLJILJIL().invoke(new BaseStickerScaleFastOperation(uuids, f));
        Iterator it = uuids.iterator();
        while (it.hasNext()) {
            BaseStickerParams baseStickerParamsLJIJI = LJIJI((String) it.next());
            if (baseStickerParamsLJIJI != null) {
                baseStickerParamsLJIJI.setScale(f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void S4(BaseStickerParams stickerParams, NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(stickerParams, "stickerParams");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (!(stickerParams instanceof C713830RsY) && !(stickerParams instanceof InfoStickerParams)) {
            if (stickerParams instanceof ImageStickerParams) {
                new ImageStickerUpdateOperation((ImageStickerParams) stickerParams).LIZJ(nleModel);
            } else if (!(stickerParams instanceof C713370Rro) && (stickerParams instanceof C0S1P)) {
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void W4(float f, List uuids) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        Iterator it = uuids.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            LLJILJIL().invoke(new BaseStickerRotationFastOperation(str, f));
            BaseStickerParams baseStickerParamsLJIJI = LJIJI(str);
            if (baseStickerParamsLJIJI != null) {
                baseStickerParamsLJIJI.setRotation(f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final String u5(NLEModel nleModel, String uuid) {
        NLETrackSlot nLETrackSlotLJJJJZ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        NLETrack nLETrackLJJJJI = nleModel.LJJJJI("StickerTrackType", "AUTO_SUBTITLE");
        if (nLETrackLJJJJI != null && (nLETrackSlotLJJJJZ = nLETrackLJJJJI.LJJJJZ(uuid)) != null) {
            return nLETrackSlotLJJJJZ.getExtra(MiPushMessage.KEY_CONTENT);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final NLETrackSlot x5(NLEModel nleModel, String uuid) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        new InfoStickerFetcher();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJLJ() == NLETrackType.STICKER) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrackSlot nLETrackSlotLJJJJZ = ((NLETrack) it2.next()).LJJJJZ(uuid);
            if (nLETrackSlotLJJJJZ != null) {
                return nLETrackSlotLJJJJZ;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void E5(NLETrackSlot segment, BaseStickerParams.Type type, String str) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(type, "type");
        LLJILJIL().invoke(new AddTemplateSegmentOperation(segment, type, str));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void LJIIJJI(String uuid, Float f, Float f2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LLJILJIL().invoke(new BaseStickerPositionFastOperation2(uuid, f, f2));
        BaseStickerParams baseStickerParamsLJIJI = LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            if (f != null) {
                baseStickerParamsLJIJI.setX(f.floatValue());
            }
            if (f2 != null) {
                baseStickerParamsLJIJI.setY(f2.floatValue());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void LJIIL(List<String> uuids, Float f, Float f2) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        LLJILJIL().invoke(new BaseStickerPositionFastOperation(uuids, f, f2));
        Iterator it = ((ArrayList) uuids).iterator();
        while (it.hasNext()) {
            BaseStickerParams baseStickerParamsLJIJI = LJIJI((String) it.next());
            if (baseStickerParamsLJIJI != null) {
                if (f != null) {
                    baseStickerParamsLJIJI.setX(f.floatValue());
                }
                if (f2 != null) {
                    baseStickerParamsLJIJI.setY(f2.floatValue());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor
    public final void T4(int i, int i2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LLJILJIL().invoke(new SubtitleStickerContentFastOperation(new C713850Rsa(uuid, null, null, null, null, null, null, str, 894), i, i2));
        BaseStickerParams baseStickerParamsLJIJI = LJIJI(uuid);
        if (baseStickerParamsLJIJI != null && (baseStickerParamsLJIJI instanceof InfoStickerParams)) {
            InfoStickerParams infoStickerParams = (InfoStickerParams) baseStickerParamsLJIJI;
            if (infoStickerParams.getSubtitleStyle() == null) {
                infoStickerParams.setSubtitleStyle(new C713850Rsa(null, null, null, null, null, null, null, null, 1023));
            }
            C713850Rsa subtitleStyle = infoStickerParams.getSubtitleStyle();
            if (subtitleStyle != null) {
                subtitleStyle.LJII = str;
            }
            baseStickerParamsLJIJI.setStartTime(i);
            baseStickerParamsLJIJI.setEndTime(i2);
        }
    }
}
