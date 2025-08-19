package com.ss.android.ugc.aweme.sticker.delegate.impl;

import X.C0S4D;
import X.C0S4N;
import X.C733290Siq;
import X.C733320Sit;
import X.C733480Sj9;
import X.InterfaceC730860Sev;
import X.InterfaceC732810Si4;
import X.InterfaceC732900SiD;
import android.view.ViewGroup;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VESize;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DefaultASVEEditorDelegate implements InterfaceC732900SiD {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(162));

    @Override // X.InterfaceC732900SiD
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC732900SiD
    public final float LIZIZ(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return 0.0f;
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LIZJ(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return false;
    }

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
    public final String[] LJIIJ(String str) {
        return new String[0];
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIJJI(String str, boolean z) {
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIILJJIL(String uuid, float f, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final int LJIILLIIL(String str) {
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIZILJ(String uuid, int i, Integer num, Integer num2, Integer num3, String str, String str2, String str3, int i2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIJ(C733320Sit callback, String str) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC732900SiD
    public final String LJIJI(float f, String str, String str2, C733290Siq c733290Siq) {
        return "";
    }

    @Override // X.InterfaceC732900SiD
    public final String LJIJJ(String path, List<String> idList, List<String> pathList, float f, float f2, Map<Integer, String> name, int i, Map<Integer, Integer> map, Map<Integer, Integer> map2, Map<Integer, Integer> map3, Map<Integer, String> map4, String str, String str2, List<? extends NLEStyText> list, Float f3, Float f4, String str3, String tabId, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(idList, "idList");
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return "";
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIJJLI(int i, int i2, String uuid, String str, String text, List list) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJ(String uuid, float f, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LJJI(String uuid, float f, float f2, float f3, float f4, float f5, Integer num, String str, List<TextContent> list) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return true;
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LJJIFFI(String uuid, String packUuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        return false;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJII(int i, String str) {
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIII(float f, float f2, Float f3, Float f4, String packUuid, String cutoutUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(cutoutUuid, "cutoutUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIIZ(int i, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJIIZI(String str, String str2) {
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJ(int i, String str, boolean z) {
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJIIJI(long j, long j2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJIIJIL(int i, String uuid, String text, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC732900SiD
    public final String LJJIJIL(String path, String curPackUuid) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return "";
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJL(String uuid, String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJIJLIJ(String uuid, String str, Float f, Float f2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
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
    public final void LJJJI(float f, float f2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJIL(String uuid, String str) {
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
    public final String LJJJJLL(String path, String str, String[] strArr, float f, String curPackUuid, Pair<Integer, Integer> pair, String str2, C733480Sj9 c733480Sj9) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return "";
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJJJZ(String str) {
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJZI(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJLIIL(float f, float f2, Float f3, Float f4, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJLL(String str) {
    }

    @Override // X.InterfaceC732900SiD
    public final String LJJJLZIJ(String uuid, String str, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return "";
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJZ(int i, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLI(int i, String str) {
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIIJ(C733320Sit callback, String str) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLIIIJ(String str) {
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLIIIJILLIZJL(int i, VEEditor.SEEK_MODE flags, InterfaceC730860Sev interfaceC730860Sev, String str) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIJJI(float f, float f2, Float f3, Float f4, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIJJIZ(String nleAudioTrackUuid, String str, String str2) {
        Intrinsics.checkNotNullParameter(nleAudioTrackUuid, "nleAudioTrackUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJLIIIJL(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLIIIJLJLI(String str) {
        return 0;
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
    public final void LJJLJ(List uuids, float f, String str) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
    }

    @Override // X.InterfaceC732900SiD
    public final int LJJLJLI(int[] timeStamps, int i, int i2, VEEditor.GET_FRAMES_FLAGS flags, C0S4D listener, String str) {
        Intrinsics.checkNotNullParameter(timeStamps, "timeStamps");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final float LJJLL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return 0.0f;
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
    public final void LJJZZIII(String nleAudioTrackUuid, float f, String str) {
        Intrinsics.checkNotNullParameter(nleAudioTrackUuid, "nleAudioTrackUuid");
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
    public final void LJLILLLLZI(String stickerUuid, String str, String str2) {
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final String LJLJI(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return "";
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLJJI(long j, long j2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLJJL(int i, int i2, String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLJJLL() {
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLJL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final String LJLJLJ(String path, float f, float f2, float f3, float f4, float f5, float f6, String curPackUuid, Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return "";
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LJLJLLL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return false;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLLI(String str) {
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLLILLLL(String str) {
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLLJ(int i, int i2, int i3, String uuid, String text, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLLL(String str) {
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLLLL(List uuids, float f, String str) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLLLLLL() {
    }

    @Override // X.InterfaceC732900SiD
    public final int LJLZ(int i, VEEditor.SEEK_MODE flags, String str) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final void LJZ(String str, boolean z) {
    }

    @Override // X.InterfaceC732900SiD
    public final void LJZI(String uuid, String str, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final boolean LJZL(String str) {
        return false;
    }

    @Override // X.InterfaceC732900SiD
    public final void LL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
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
    public final void LLFFF(List<String> uuids, Float f, Float f2, String str, boolean z) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
    }

    @Override // X.InterfaceC732900SiD
    public final void LLFII(String str, C0S4N c0s4n) {
    }

    @Override // X.InterfaceC732900SiD
    public final void LLFZ(String uuid, float f, float f2, float f3, float f4, float f5, Long l, Long l2, Integer num, String str, List<TextContent> list) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LLI(String uuid, float f, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LLIFFJFJJ(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC732900SiD
    public final int getDuration() {
        return 0;
    }

    @Override // X.InterfaceC732900SiD
    public final boolean isPlaying() {
        return false;
    }

    @Override // X.InterfaceC732900SiD
    public final void pause() {
    }

    @Override // X.InterfaceC732900SiD
    public final InterfaceC732810Si4 LJIILL() {
        return (InterfaceC732810Si4) this.a.getValue();
    }

    @Override // X.InterfaceC732900SiD
    public final VEEditor.VEState LJJIIJZLJL(String str) {
        return VEEditor.VEState.STARTED;
    }

    @Override // X.InterfaceC732900SiD
    public final VESize LJIILIIL(String str) {
        ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI = AVScreenAdaptPresenter.LIZ.LJIIJJI(9, 16, null, null, true);
        return new VESize(marginLayoutParamsLJIIJJI.width, marginLayoutParamsLJIIJJI.height);
    }

    @Override // X.InterfaceC732900SiD
    public final VESize LJJIIJ(String str) {
        ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI = AVScreenAdaptPresenter.LIZ.LJIIJJI(9, 16, null, null, true);
        return new VESize(marginLayoutParamsLJIIJJI.width, marginLayoutParamsLJIIJJI.height);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJJ(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final List<Object> LJJL(String str, String stickerUuid) {
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC732900SiD
    public final float[] LJFF(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // X.InterfaceC732900SiD
    public final float[] LJIL(String packUuid, String pipUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(pipUuid, "pipUuid");
        return new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // X.InterfaceC732900SiD
    public final void LJI(String uuid, String str, Function1<? super Map<String, float[]>, Unit> callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(null);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJIIL(String uuid, String str, Function1<? super float[], Unit> callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(null);
    }

    @Override // X.InterfaceC732900SiD
    public final void LJJJ(String uuid, int i, Integer num, Integer num2, Integer num3, String str, String str2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC732900SiD
    public final void LJLIL(String uuid, Integer num, String backgroundColor, String foregroundColor, boolean z, String outlineColor, double d, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(foregroundColor, "foregroundColor");
        Intrinsics.checkNotNullParameter(outlineColor, "outlineColor");
    }
}
