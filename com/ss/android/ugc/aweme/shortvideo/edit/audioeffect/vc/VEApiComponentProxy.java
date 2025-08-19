package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc;

import X.C0S1H;
import X.C0SJ8;
import X.C0SJA;
import X.C2268221DjV;
import X.C2315281FdD;
import X.C715310Ruw;
import X.InterfaceC716520Rwt;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VEApiComponentProxy implements C0SJ8 {
    public static final VEApiComponentProxy a = new VEApiComponentProxy();
    public static final List<C0SJ8> b = new ArrayList();
    public static final List<C0SJ8> c = new ArrayList();

    @Override // X.C0SJ8
    public final boolean Rb() {
        return false;
    }

    @Override // X.C0SJ8
    public final boolean Sb(Effect effect) {
        return true;
    }

    @Override // X.C0SJ8
    public final void Jb() {
        Iterator it = ((ArrayList) b).iterator();
        while (it.hasNext()) {
            ((C0SJ8) it.next()).Jb();
        }
    }

    @Override // X.C0SJ8
    public final void LIZIZ() {
        Iterator<C0SJ8> it = b.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.C0SJ8
    public final void LLZLLLL() {
        Iterator<C0SJ8> it = b.iterator();
        while (it.hasNext()) {
            it.next().LLZLLLL();
        }
    }

    @Override // X.C0SJ8
    public final void Kb(Effect effect) {
        Iterator<C0SJ8> it = b.iterator();
        while (it.hasNext()) {
            it.next().Kb(effect);
        }
    }

    public final void LIZJ(C0SJ8 apiComponent) {
        Intrinsics.checkNotNullParameter(apiComponent, "apiComponent");
        ArrayList arrayList = (ArrayList) b;
        if (!arrayList.contains(apiComponent)) {
            arrayList.add(apiComponent);
        }
        if (apiComponent.Rb()) {
            ArrayList arrayList2 = (ArrayList) c;
            if (!arrayList2.contains(apiComponent)) {
                arrayList2.add(apiComponent);
                return;
            }
            return;
        }
        ArrayList arrayList3 = (ArrayList) c;
        if (!arrayList3.contains(apiComponent)) {
            return;
        }
        arrayList3.remove(apiComponent);
    }

    @Override // X.C0SJ8
    public final boolean LLZZ(Effect effect) {
        while (true) {
            boolean z = false;
            for (C0SJ8 c0sj8 : b) {
                if (c0sj8.Sb(effect)) {
                    if (z || c0sj8.LLZZ(effect)) {
                        z = true;
                    }
                }
            }
            return z;
        }
    }

    @Override // X.C0SJ8
    public final boolean Yb(Effect effect) {
        while (true) {
            boolean z = false;
            for (C0SJ8 c0sj8 : b) {
                if (c0sj8.Sb(effect)) {
                    if (z || c0sj8.Yb(effect)) {
                        z = true;
                    }
                }
            }
            return z;
        }
    }

    @Override // X.C0SJ8
    public final void Zb(Effect effectInList, String enterMethod, String tabName) {
        Intrinsics.checkNotNullParameter(effectInList, "effectInList");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        for (C0SJ8 c0sj8 : b) {
            if (c0sj8.Sb(effectInList)) {
                c0sj8.Zb(effectInList, enterMethod, tabName);
            }
        }
    }

    public final void LIZ(VideoPublishEditModel publishEditModel, InterfaceC716520Rwt editPreviewApi, Function1<? super String, Boolean> function1) {
        VEVideoEditor vEVideoEditorSA;
        C0S1H c0s1hLJIJI;
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(editPreviewApi, "editPreviewApi");
        if (Yb(null)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        File fileLIZLLL = C2268221DjV.LIZ().LJLL().LIZ(publishEditModel).LIZLLL(DraftResourceType.VOICE_CONVERSION);
        if (fileLIZLLL.exists() && fileLIZLLL.isDirectory()) {
            File[] fileArrListFiles = fileLIZLLL.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                arrayList.add(absolutePath);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        AudioEffectParam audioEffectParam = publishEditModel.veAudioEffectParam;
        if (audioEffectParam != null && audioEffectParam.m970isVoiceConversion() && (vEVideoEditorSA = editPreviewApi.sA()) != null && (c0s1hLJIJI = vEVideoEditorSA.LJIJI()) != null) {
            C715310Ruw.LIZLLL("checkToCleanVCTempFile", c0s1hLJIJI, new ALambdaS901S0100000_17(arrayList2, (List<String>) 136));
        }
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (function1.invoke(str).booleanValue()) {
                C0SJA c0sja = C0SJA.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Dont checkToCleanVCTempFile path:");
                sb.append(str);
                ToolsLogUtil.d(c0sja, StringBuilderCache.release(sb));
            } else {
                C0SJA c0sja2 = C0SJA.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkToCleanVCTempFile path:");
                sb2.append(str);
                ToolsLogUtil.d(c0sja2, StringBuilderCache.release(sb2));
                C2315281FdD.LJ(str);
            }
        }
        C0SJA c0sja3 = C0SJA.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkToCleanVCTempFile:");
        sb3.append(arrayList.size());
        ToolsLogUtil.d(c0sja3, StringBuilderCache.release(sb3));
    }

    @Override // X.C0SJ8
    public final void Mb(FragmentActivity context, Effect effect, Function1<? super Effect, Unit> function1, Function1<? super Effect, Unit> function12, Function2<? super Effect, ? super C0SJ8, Unit> onApplySucceed, Function1<? super Effect, Unit> onApplyFailed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onApplySucceed, "onApplySucceed");
        Intrinsics.checkNotNullParameter(onApplyFailed, "onApplyFailed");
        ArrayList arrayList = new ArrayList();
        List<C0SJ8> list = c;
        if (!list.isEmpty()) {
            arrayList.addAll(new ArrayList(list));
        }
        ((ArrayList) list).clear();
        for (C0SJ8 c0sj8 : b) {
            if (c0sj8.Sb(effect)) {
                ((ArrayList) c).add(c0sj8);
            }
        }
        List<C0SJ8> list2 = c;
        arrayList.removeAll(list2);
        Iterator<C0SJ8> it = list2.iterator();
        while (it.hasNext()) {
            it.next().Mb(context, effect, function1, new ALambdaS490S0200000_17((List) arrayList, (List<C0SJ8>) function12, (Function1<? super Effect, Unit>) 73), onApplySucceed, onApplyFailed);
        }
    }
}
