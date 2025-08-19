package com.bytedance.ies.nle.mediapublic.nlesession;

import X.C1114500f01;
import X.C1766520vxf;
import X.C767410Twm;
import X.InterfaceC2395541IjN;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapterObserver;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.mediapublic.DefaultNLEMultiEditorPlayer;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMultiEditorMediaSessionPublic;
import com.bytedance.ies.nle.mediapublic.util.NLEMediaSessionArrayDiffUtil;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class NLEMultiEditorMediaSessionPublic extends INLEMultiEditorMediaSession {
    public INLEMediaSessionDataSourceAdapter LIZ;
    public Pair<NLEEditor, C1114500f01>[] LIZIZ;
    public final Object LIZJ;
    public final Lazy LIZLLL;

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final InterfaceC2395541IjN LIZIZ() {
        return LJIIL().LJIIIZ();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final int LJFF() {
        return LJIIL().LJFF();
    }

    public final DefaultNLEMultiEditorPlayer LJIIL() {
        return (DefaultNLEMultiEditorPlayer) this.LIZLLL.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void destroy() {
        INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter = this.LIZ;
        if (iNLEMediaSessionDataSourceAdapter != null) {
            iNLEMediaSessionDataSourceAdapter.LIZ = null;
        }
        LJIIL().destroy();
    }

    public NLEMultiEditorMediaSessionPublic() {
        C1766520vxf.LIZ.LIZ();
        this.LIZIZ = new Pair[0];
        this.LIZJ = new Object();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(93));
    }

    public final void LJIILIIL() {
        DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayerLJIIL = LJIIL();
        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = defaultNLEMultiEditorPlayerLJIIL.LIZ;
        if (iNLEMultiEditorDataSourceAdapter == null) {
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "should set adapater first");
                return;
            }
            return;
        }
        int i = defaultNLEMultiEditorPlayerLJIIL.LIZJ.get();
        if (!defaultNLEMultiEditorPlayerLJIIL.LIZLLL.contains(Integer.valueOf(i))) {
            return;
        }
        INLEPlayer iNLEPlayerLIZ = iNLEMultiEditorDataSourceAdapter.LIZ(i);
        synchronized (iNLEPlayerLIZ) {
            NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
            if (nLELoggerListener2 != null) {
                nLELoggerListener2.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic: stop ", Integer.valueOf(i)));
            }
            INLEPurePlayer.INLEPurePlayerInfoListener iNLEPurePlayerInfoListener = defaultNLEMultiEditorPlayerLJIIL.LJII.get(Integer.valueOf(i));
            if (iNLEPurePlayerInfoListener != null) {
                iNLEPlayerLIZ.LLILZIL(iNLEPurePlayerInfoListener);
            }
            iNLEPlayerLIZ.stop();
            defaultNLEMultiEditorPlayerLJIIL.LJFF.set(false);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZ(int i) {
        LJIIL().LIZ(i);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJI(boolean z) {
        LJIIL().LJI(z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJII(boolean z) {
        LJIIL().LJII(z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZJ(C767410Twm listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayerLJIIL = LJIIL();
        defaultNLEMultiEditorPlayerLJIIL.getClass();
        defaultNLEMultiEditorPlayerLJIIL.LIZIZ = listener;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LIZLLL(INLEMultiEditorPlayer.LoopMode loopMode) {
        Intrinsics.checkNotNullParameter(loopMode, "loopMode");
        DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayerLJIIL = LJIIL();
        defaultNLEMultiEditorPlayerLJIIL.getClass();
        defaultNLEMultiEditorPlayerLJIIL.LJIIIIZZ = loopMode;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession
    public final void LJIIJ(final INLEMediaSessionDataSourceAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (Intrinsics.areEqual(this.LIZ, adapter)) {
            return;
        }
        INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter = this.LIZ;
        if (iNLEMediaSessionDataSourceAdapter != null) {
            iNLEMediaSessionDataSourceAdapter.LIZ = null;
        }
        this.LIZ = adapter;
        adapter.LIZ = new INLEMultiEditorDataSourceAdapterObserver.AdapterDataSourceObserver(this) { // from class: X.1IjH
            public final /* synthetic */ NLEMultiEditorMediaSessionPublic LIZ;

            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapterObserver.AdapterDataSourceObserver
            public final void LIZ(int i, boolean z) {
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapterObserver.AdapterDataSourceObserver
            public final void LIZIZ() {
                NLELoggerListener nLELoggerListener;
                INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter2 = this.LIZ.LIZ;
                if (iNLEMediaSessionDataSourceAdapter2 == null) {
                    NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                    if (nLELoggerListener2 != null) {
                        nLELoggerListener2.onLog(LogLevel.LEVEL_ERROR, "NLEVEPublic: conDataSourceChanged error. should set media session datasource adapter first");
                        return;
                    }
                    return;
                }
                NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
                if (nLELoggerListener3 != null) {
                    nLELoggerListener3.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic: onDataSourceChanged. rebuild mediaSession map. stop editor first");
                }
                this.LIZ.LJIILIIL();
                int length = this.LIZ.LIZIZ.length;
                int i = 0;
                if (length == iNLEMediaSessionDataSourceAdapter2.LIZLLL()) {
                    int i2 = 0;
                    while (i2 < length) {
                        int i3 = i2 + 1;
                        Pair<NLEEditor, C1114500f01> pair = this.LIZ.LIZIZ[i2];
                        if (pair == null) {
                            NLELoggerListener nLELoggerListener4 = NLE.LIZIZ;
                            if (nLELoggerListener4 != null) {
                                LogLevel logLevel = LogLevel.LEVEL_INFO;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onDataSourceChanged. has not initialized pos ");
                                sb.append(i2);
                                sb.append(", skip");
                                nLELoggerListener4.onLog(logLevel, StringBuilderCache.release(sb));
                            }
                        } else {
                            NLEEditor nLEEditorLIZIZ = iNLEMediaSessionDataSourceAdapter2.LIZIZ(i2);
                            NLELoggerListener nLELoggerListener5 = NLE.LIZIZ;
                            if (nLELoggerListener5 != null) {
                                nLELoggerListener5.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic: rebindMediaSession. pos: ", Integer.valueOf(i2)));
                            }
                            Pair<NLEEditor, C1114500f01> pairLIZJ = LIZJ(pair, nLEEditorLIZIZ, i2, false);
                            NLEMultiEditorMediaSessionPublic nLEMultiEditorMediaSessionPublic = this.LIZ;
                            synchronized (nLEMultiEditorMediaSessionPublic.LIZJ) {
                                nLEMultiEditorMediaSessionPublic.LIZIZ[i2] = pairLIZJ;
                            }
                        }
                        i2 = i3;
                    }
                    return;
                }
                Pair<NLEEditor, C1114500f01>[] pairArr = new Pair[iNLEMediaSessionDataSourceAdapter2.LIZLLL()];
                ArrayList arrayList = new ArrayList();
                int iLIZLLL = iNLEMediaSessionDataSourceAdapter2.LIZLLL();
                for (int i4 = 0; i4 < iLIZLLL; i4++) {
                    arrayList.add(iNLEMediaSessionDataSourceAdapter2.LIZIZ(i4));
                }
                ArrayList arrayList2 = new ArrayList();
                int length2 = this.LIZ.LIZIZ.length;
                int i5 = 0;
                while (true) {
                    NLEEditor first = null;
                    if (i5 >= length2) {
                        break;
                    }
                    int i6 = i5 + 1;
                    Pair<NLEEditor, C1114500f01> pair2 = this.LIZ.LIZIZ[i5];
                    if (pair2 != null) {
                        first = pair2.getFirst();
                    }
                    arrayList2.add(first);
                    i5 = i6;
                }
                ArrayList arrayList3 = new ArrayList();
                if (arrayList2.size() == arrayList.size()) {
                    NLELoggerListener nLELoggerListener6 = NLE.LIZIZ;
                    if (nLELoggerListener6 != null) {
                        nLELoggerListener6.onLog(LogLevel.LEVEL_ERROR, "only support different size!");
                    }
                } else {
                    NLELoggerListener nLELoggerListener7 = NLE.LIZIZ;
                    if (nLELoggerListener7 != null) {
                        nLELoggerListener7.onLog(LogLevel.LEVEL_INFO, "NLEVEPublic: onDataSourceChanged. diffMediaSessionArrayWithDifferentSize");
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        Object obj = arrayList2.get(i7);
                        int size2 = arrayList.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size2) {
                                int i10 = i9 + 1;
                                if (Intrinsics.areEqual(arrayList.get(i9), obj)) {
                                    arrayList3.add(new C2335071GLu(NLEMediaSessionArrayDiffUtil.ChangeType.CHANGE, i7, i9));
                                    arrayList4.add(Integer.valueOf(i9));
                                    break;
                                }
                                i9 = i10;
                            } else {
                                arrayList3.add(new C2335071GLu(NLEMediaSessionArrayDiffUtil.ChangeType.DELETE, i7, i7));
                                break;
                            }
                        }
                        i7 = i8;
                        i = 0;
                    }
                    int size3 = arrayList.size();
                    while (i < size3) {
                        int i11 = i + 1;
                        if (!arrayList4.contains(Integer.valueOf(i))) {
                            arrayList3.add(new C2335071GLu(NLEMediaSessionArrayDiffUtil.ChangeType.ADD, i, i));
                        }
                        i = i11;
                    }
                }
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    C2335071GLu c2335071GLu = (C2335071GLu) it.next();
                    NLEMediaSessionArrayDiffUtil.ChangeType changeType = c2335071GLu.LIZ;
                    if (changeType == NLEMediaSessionArrayDiffUtil.ChangeType.DELETE) {
                        Pair<NLEEditor, C1114500f01> pair3 = this.LIZ.LIZIZ[c2335071GLu.LIZIZ];
                        if (pair3 == null) {
                            NLELoggerListener nLELoggerListener8 = NLE.LIZIZ;
                            if (nLELoggerListener8 != null) {
                                LogLevel logLevel2 = LogLevel.LEVEL_INFO;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("NLEVEPublic: onDataSourceChanged. delete pos ");
                                sb2.append(c2335071GLu.LIZIZ);
                                sb2.append(". has not initialized pos ");
                                sb2.append(c2335071GLu.LIZIZ);
                                sb2.append(", skip");
                                nLELoggerListener8.onLog(logLevel2, StringBuilderCache.release(sb2));
                            }
                        } else {
                            NLELoggerListener nLELoggerListener9 = NLE.LIZIZ;
                            if (nLELoggerListener9 != null) {
                                LogLevel logLevel3 = LogLevel.LEVEL_INFO;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("NLEVEPublic: onDataSourceChanged. delete pos ");
                                sb3.append(c2335071GLu.LIZIZ);
                                sb3.append('.');
                                nLELoggerListener9.onLog(logLevel3, StringBuilderCache.release(sb3));
                            }
                            NLEEditorListener nLEEditorListener = pair3.getSecond().LIZIZ;
                            if (nLEEditorListener != null) {
                                pair3.getFirst().removeConsumer(nLEEditorListener);
                            }
                            pair3.getSecond().LIZIZ = null;
                            this.LIZ.LJIIL().LIZ(c2335071GLu.LIZIZ);
                        }
                    } else if (changeType == NLEMediaSessionArrayDiffUtil.ChangeType.CHANGE) {
                        NLELoggerListener nLELoggerListener10 = NLE.LIZIZ;
                        if (nLELoggerListener10 != null) {
                            LogLevel logLevel4 = LogLevel.LEVEL_INFO;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("NLEVEPublic: onDataSourceChanged. change pos ");
                            sb4.append(c2335071GLu.LIZIZ);
                            sb4.append(" to ");
                            sb4.append(c2335071GLu.LIZJ);
                            sb4.append('.');
                            nLELoggerListener10.onLog(logLevel4, StringBuilderCache.release(sb4));
                        }
                        Pair<NLEEditor, C1114500f01> pair4 = this.LIZ.LIZIZ[c2335071GLu.LIZIZ];
                        if (pair4 == null) {
                            NLELoggerListener nLELoggerListener11 = NLE.LIZIZ;
                            if (nLELoggerListener11 != null) {
                                LogLevel logLevel5 = LogLevel.LEVEL_INFO;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("NLEVEPublic: onDataSourceChanged. has not initialized pos ");
                                sb5.append(c2335071GLu.LIZIZ);
                                sb5.append(", skip");
                                nLELoggerListener11.onLog(logLevel5, StringBuilderCache.release(sb5));
                            }
                        } else {
                            pairArr[c2335071GLu.LIZJ] = LIZJ(pair4, iNLEMediaSessionDataSourceAdapter2.LIZIZ(c2335071GLu.LIZJ), c2335071GLu.LIZJ, true);
                        }
                    } else if (changeType == NLEMediaSessionArrayDiffUtil.ChangeType.ADD && (nLELoggerListener = NLE.LIZIZ) != null) {
                        LogLevel logLevel6 = LogLevel.LEVEL_INFO;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("NLEVEPublic: onDataSourceChanged. new pos ");
                        sb6.append(c2335071GLu.LIZJ);
                        sb6.append(", need not initialize now. skip");
                        nLELoggerListener.onLog(logLevel6, StringBuilderCache.release(sb6));
                    }
                }
                NLEMultiEditorMediaSessionPublic nLEMultiEditorMediaSessionPublic2 = this.LIZ;
                synchronized (nLEMultiEditorMediaSessionPublic2.LIZJ) {
                    nLEMultiEditorMediaSessionPublic2.LIZIZ = pairArr;
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "this$0");
                this.LIZ = this;
            }

            public final Pair LIZJ(Pair pair, final NLEEditor nLEEditor, int i, boolean z) {
                NLEEditor nLEEditor2 = (NLEEditor) pair.getFirst();
                final C1114500f01 c1114500f01 = (C1114500f01) pair.getSecond();
                if (!Intrinsics.areEqual(nLEEditor2, nLEEditor)) {
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic: real rebindMediaSession2, pos: ", Integer.valueOf(i)));
                    }
                    if (!z) {
                        int length = this.LIZ.LIZIZ.length;
                        int i2 = 0;
                        while (i2 < length) {
                            int i3 = i2 + 1;
                            Pair<NLEEditor, C1114500f01> pair2 = this.LIZ.LIZIZ[i2];
                            if (pair2 != null && Intrinsics.areEqual(pair2.getFirst(), nLEEditor)) {
                                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                                if (nLELoggerListener2 != null) {
                                    LogLevel logLevel = LogLevel.LEVEL_INFO;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("NLEVEPublic: real rebindMediaSession2, newEditor already exists in array, just swap: ");
                                    sb.append(i);
                                    sb.append(" and ");
                                    sb.append(i2);
                                    nLELoggerListener2.onLog(logLevel, StringBuilderCache.release(sb));
                                }
                                NLEMultiEditorMediaSessionPublic nLEMultiEditorMediaSessionPublic = this.LIZ;
                                synchronized (nLEMultiEditorMediaSessionPublic.LIZJ) {
                                    Pair<NLEEditor, C1114500f01>[] pairArr = nLEMultiEditorMediaSessionPublic.LIZIZ;
                                    pairArr[i2] = pairArr[i];
                                    pairArr[i] = pair2;
                                }
                                return pair2;
                            }
                            i2 = i3;
                        }
                    }
                    NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
                    if (nLELoggerListener3 != null) {
                        LogLevel logLevel2 = LogLevel.LEVEL_INFO;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("NLEVEPublic: real rebindMediaSession2, replace pos: ");
                        sb2.append(i);
                        sb2.append(" dataSource");
                        nLELoggerListener3.onLog(logLevel2, StringBuilderCache.release(sb2));
                    }
                    NLEEditorListener nLEEditorListener = c1114500f01.LIZIZ;
                    if (nLEEditorListener != null) {
                        nLEEditor2.removeConsumer(nLEEditorListener);
                    }
                    NLEEditorListener nLEEditorListener2 = new NLEEditorListener() { // from class: X.0f0b
                        @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
                        public final void onChanged() {
                            c1114500f01.LJIIIZ(nLEEditor.LJIIIZ());
                        }
                    };
                    ((CopyOnWriteArrayList) ((NLEPlayerPublic) c1114500f01.LJIIIIZZ()).LJIIIZ).clear();
                    c1114500f01.LIZIZ = nLEEditorListener2;
                    nLEEditor.addConsumer(nLEEditorListener2);
                    c1114500f01.LJIIIIZZ().LLILLJJLI(NLESurfaceFlag.PREVIEW_DEFAULT);
                    c1114500f01.LJIIIIZZ().LLILIL(NLESurfaceFlag.PREVIEW_EXTERNAL);
                    c1114500f01.LJIIIZ(nLEEditor.LJIIIZ());
                    DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayerLJIIL = this.LIZ.LJIIL();
                    if (i >= 0) {
                        if (i < defaultNLEMultiEditorPlayerLJIIL.LJII.size() && defaultNLEMultiEditorPlayerLJIIL.LJII.contains(Integer.valueOf(i))) {
                            NLELoggerListener nLELoggerListener4 = NLE.LIZIZ;
                            if (nLELoggerListener4 != null) {
                                LogLevel logLevel3 = LogLevel.LEVEL_DEBUG;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("DefaultNLEMultiEditorPlayer#getPlayerInfoListener pos(");
                                sb3.append(i);
                                sb3.append(") success");
                                nLELoggerListener4.onLog(logLevel3, StringBuilderCache.release(sb3));
                            }
                            INLEPurePlayer.INLEPurePlayerInfoListener iNLEPurePlayerInfoListener = defaultNLEMultiEditorPlayerLJIIL.LJII.get(Integer.valueOf(i));
                            if (iNLEPurePlayerInfoListener != null) {
                                iNLEPurePlayerInfoListener.onPrepared();
                            }
                        }
                        return new Pair(nLEEditor, c1114500f01);
                    }
                    defaultNLEMultiEditorPlayerLJIIL.getClass();
                    NLELoggerListener nLELoggerListener5 = NLE.LIZIZ;
                    if (nLELoggerListener5 != null) {
                        LogLevel logLevel4 = LogLevel.LEVEL_ERROR;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("DefaultNLEMultiEditorPlayer#getPlayerInfoListener pos(");
                        sb4.append(i);
                        sb4.append(") error");
                        nLELoggerListener5.onLog(logLevel4, StringBuilderCache.release(sb4));
                    }
                    return new Pair(nLEEditor, c1114500f01);
                }
                c1114500f01.LJIIIZ(nLEEditor.LJIIIZ());
                return pair;
            }
        };
        this.LIZIZ = new Pair[adapter.LIZLLL()];
        INLEMultiEditorDataSourceAdapter iNLEMultiEditorDataSourceAdapter = new INLEMultiEditorDataSourceAdapter(adapter, this) { // from class: X.1IjK
            public final INLEMediaSessionDataSourceAdapter LIZIZ;
            public final INLEMultiEditorMediaSession LIZJ;

            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter
            public final int LIZIZ() {
                return this.LIZIZ.LIZLLL();
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorDataSourceAdapter
            public final INLEPlayer LIZ(int i) {
                INLEMediaSession iNLEMediaSessionLJIIIZ = this.LIZJ.LJIIIZ(i);
                if (iNLEMediaSessionLJIIIZ != null) {
                    return iNLEMediaSessionLJIIIZ.LJIIIIZZ();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid pos: ");
                sb.append(i);
                sb.append(", session runtimeapi is null!");
                throw new RuntimeException(StringBuilderCache.release(sb));
            }

            {
                Intrinsics.checkNotNullParameter(adapter, "mediaSessionAdapter");
                Intrinsics.checkNotNullParameter(this, "session");
                this.LIZIZ = adapter;
                this.LIZJ = this;
            }
        };
        DefaultNLEMultiEditorPlayer defaultNLEMultiEditorPlayerLJIIL = LJIIL();
        defaultNLEMultiEditorPlayerLJIIL.getClass();
        defaultNLEMultiEditorPlayerLJIIL.LIZ = iNLEMultiEditorDataSourceAdapter;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession
    public final INLEMediaSession LJIIIZ(int i) {
        C1114500f01 second;
        INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter = this.LIZ;
        if (iNLEMediaSessionDataSourceAdapter == null) {
            NLE nle = NLE.LIZ;
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "getPlayerApi error. should set media session datasource adapter first");
            }
            return null;
        }
        if (i == -1) {
            NLE nle2 = NLE.LIZ;
            NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
            if (nLELoggerListener2 != null) {
                nLELoggerListener2.onLog(LogLevel.LEVEL_DEBUG, "pos is -1, get default");
            }
            return LJIIIZ(LJIIL().LJFF());
        }
        int length = this.LIZIZ.length;
        if (length <= 0) {
            NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
            if (nLELoggerListener3 != null) {
                nLELoggerListener3.onLog(LogLevel.LEVEL_ERROR, Intrinsics.stringPlus("adapter's item count invalid: ", Integer.valueOf(length)));
            }
        } else {
            if (i >= 0 && i < length) {
                synchronized (this.LIZJ) {
                    Pair<NLEEditor, C1114500f01> pairLJIIJJI = this.LIZIZ[i];
                    if (pairLJIIJJI == null) {
                        pairLJIIJJI = LJIIJJI(i, iNLEMediaSessionDataSourceAdapter);
                    }
                    second = pairLJIIJJI.getSecond();
                }
                return second;
            }
            NLELoggerListener nLELoggerListener4 = NLE.LIZIZ;
            if (nLELoggerListener4 != null) {
                nLELoggerListener4.onLog(LogLevel.LEVEL_ERROR, Intrinsics.stringPlus("invalid pos. ", Integer.valueOf(i)));
                return null;
            }
        }
        return null;
    }

    public final Pair<NLEEditor, C1114500f01> LJIIJJI(int i, INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter) {
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_INFO, Intrinsics.stringPlus("NLEVEPublic: create new session: ", Integer.valueOf(i)));
        }
        NLEMediaConfig nLEMediaConfigLIZ = iNLEMediaSessionDataSourceAdapter.LIZ();
        final NLEEditor nLEEditorLIZIZ = iNLEMediaSessionDataSourceAdapter.LIZIZ(i);
        final NLEMediaSessionPublicWrapper nLEMediaSessionPublicWrapper = new NLEMediaSessionPublicWrapper(nLEMediaConfigLIZ, nLEEditorLIZIZ);
        NLEEditorListener nLEEditorListener = new NLEEditorListener() { // from class: X.0f0J
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                nLEMediaSessionPublicWrapper.LIZIZ().LJ(nLEEditorLIZIZ.LJIIIZ());
            }
        };
        nLEEditorLIZIZ.addConsumer(nLEEditorListener);
        nLEMediaSessionPublicWrapper.LIZIZ().LJ(nLEEditorLIZIZ.LJIIIZ());
        Pair<NLEEditor, C1114500f01> pair = new Pair<>(nLEEditorLIZIZ, new C1114500f01(nLEMediaSessionPublicWrapper, nLEEditorListener));
        this.LIZIZ[i] = pair;
        return pair;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJ(SurfaceView surfaceView, NLESurfaceFlag surfaceViewFlag, TextureView textureView, NLESurfaceFlag textureViewFlag) {
        Intrinsics.checkNotNullParameter(surfaceViewFlag, "surfaceViewFlag");
        Intrinsics.checkNotNullParameter(textureViewFlag, "textureViewFlag");
        LJIIL().LJ(surfaceView, surfaceViewFlag, textureView, textureViewFlag);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorPlayer
    public final void LJIIIIZZ(int i, SurfaceView surfaceView, boolean z, Boolean bool, Function0<Unit> function0, NLESurfaceFlag surfaceViewFlag, TextureView textureView, NLESurfaceFlag textureViewFlag) {
        Intrinsics.checkNotNullParameter(surfaceViewFlag, "surfaceViewFlag");
        Intrinsics.checkNotNullParameter(textureViewFlag, "textureViewFlag");
        LJIIL().LJIILIIL(i, surfaceView, z, surfaceViewFlag, textureView, textureViewFlag);
    }
}
