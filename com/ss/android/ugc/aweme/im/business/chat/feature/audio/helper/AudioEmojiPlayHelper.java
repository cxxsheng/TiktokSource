package com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper;

import X.C1735790vA6;
import X.C1746350vR8;
import X.C1746540vRR;
import X.C1751080vYl;
import X.C1751270vZ4;
import X.C1751290vZ6;
import X.C1751420vZJ;
import X.C1751470vZO;
import X.C1752310vak;
import X.C1752320val;
import X.C1752390vas;
import X.C1752640vbH;
import X.C1833610xhs;
import X.C470940ISb;
import X.InterfaceC1731110v2Y;
import X.InterfaceC1746370vRA;
import X.InterfaceC1751530vZU;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioEmojiPlayHelper;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class AudioEmojiPlayHelper implements InterfaceC1751530vZU {
    public final C1833610xhs LIZ;
    public Long LIZIZ;
    public C1746540vRR LIZJ;
    public C1746540vRR LIZLLL;
    public final HashMap<String, C1751290vZ6> LJ;
    public final List<InterfaceC1731110v2Y> LJFF;
    public final Lazy LJI;

    public final void LIZLLL(String str) {
        if (!TextUtils.isEmpty(str) && this.LJ.containsKey(str)) {
            TypeIntrinsics.asMutableMap(this.LJ).remove(str);
        }
    }

    public AudioEmojiPlayHelper(C1833610xhs playManager) {
        Intrinsics.checkNotNullParameter(playManager, "playManager");
        this.LIZ = playManager;
        this.LJ = new HashMap<>();
        this.LJFF = new ArrayList();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 179));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1751290vZ6 LIZJ(java.lang.String r3) {
        /*
            r2 = this;
            r1 = 0
            if (r3 != 0) goto L4
            return r1
        L4:
            X.0vRR r0 = r2.LIZJ
            if (r0 == 0) goto L2f
            java.lang.String r0 = r0.LIZLLL
        La:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L1c
            X.0vRR r0 = r2.LIZLLL
            if (r0 == 0) goto L2d
            java.lang.String r0 = r0.LIZLLL
        L16:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L31
        L1c:
            java.util.HashMap<java.lang.String, X.0vZ6> r0 = r2.LJ
            boolean r0 = r0.containsKey(r3)
            if (r0 == 0) goto L31
            java.util.HashMap<java.lang.String, X.0vZ6> r0 = r2.LJ
            java.lang.Object r0 = r0.get(r3)
            X.0vZ6 r0 = (X.C1751290vZ6) r0
            return r0
        L2d:
            r0 = r1
            goto L16
        L2f:
            r0 = r1
            goto La
        L31:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioEmojiPlayHelper.LIZJ(java.lang.String):X.0vZ6");
    }

    @Override // X.InterfaceC1751530vZU
    public final void LIZ(C1751290vZ6 c1751290vZ6) throws JSONException {
        if (c1751290vZ6 == null) {
        }
        AudioPlayStatus audioPlayStatus = c1751290vZ6.LIZJ;
        if (audioPlayStatus == AudioPlayStatus.PLAY_PREPARE_START) {
            C1752390vas.LIZLLL(true);
            C1752640vbH.LIZLLL();
        } else if (audioPlayStatus == AudioPlayStatus.PLAY_ON_COMPLETE || audioPlayStatus == AudioPlayStatus.PLAY_ON_ERROR || audioPlayStatus == AudioPlayStatus.PLAY_STOP || audioPlayStatus == AudioPlayStatus.PLAY_PAUSE) {
            C1752390vas.LIZLLL(false);
            C1752640vbH.LJ();
        }
        AudioPlayStatus audioPlayStatus2 = c1751290vZ6.LIZJ;
        String str = c1751290vZ6.LIZIZ;
        Float fValueOf = null;
        switch (C1751080vYl.LIZ[audioPlayStatus2.ordinal()]) {
            case 1:
            case 2:
                LIZIZ(str, audioPlayStatus2, null);
                break;
            case 3:
                LIZIZ(str, audioPlayStatus2, null);
                C1746540vRR c1746540vRR = this.LIZLLL;
                if (c1746540vRR == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lastDownSource == null msgId = ");
                    sb.append(c1751290vZ6.LIZIZ);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                    LIZLLL(str);
                    break;
                } else if (Intrinsics.areEqual(c1751290vZ6.LIZIZ, c1746540vRR.LIZLLL)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("play Message msgId = ");
                    sb2.append(c1751290vZ6.LIZIZ);
                    IMLog.i(StringBuilderCache.release(sb2));
                    LJ(this.LIZLLL, true);
                    this.LIZLLL = null;
                    C1752310vak.LIZ(c1751290vZ6.LIZIZ, true);
                    break;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("filePath.isNullOrEmpty() or lastDownSource == null msgId = ");
                    sb3.append(c1751290vZ6.LIZIZ);
                    IMLog.i(StringBuilderCache.release(sb3));
                    String str2 = c1751290vZ6.LIZIZ;
                    HashMap<String, C1752320val> map = C1752310vak.LIZ;
                    if (map.containsKey(str2)) {
                        TypeIntrinsics.asMutableMap(map).remove(str2);
                    }
                    LIZLLL(c1751290vZ6.LIZIZ);
                    break;
                }
            case 4:
                LIZIZ(str, audioPlayStatus2, null);
                LIZLLL(str);
                this.LIZLLL = null;
                C1752310vak.LIZIZ(c1751290vZ6.LIZIZ, c1751290vZ6.LJI);
                C1752310vak.LJFF(c1751290vZ6.LIZIZ, "audio_emoji", false);
                break;
            case 5:
            case 6:
            case 7:
            case 8:
                C1751420vZJ c1751420vZJ = c1751290vZ6.LJ;
                if (c1751420vZJ != null) {
                    fValueOf = Float.valueOf(c1751420vZJ.LIZLLL);
                }
                LIZIZ(str, audioPlayStatus2, fValueOf);
                break;
            case 9:
                LIZIZ(str, audioPlayStatus2, null);
                C1752310vak.LIZJ(c1751290vZ6.LIZIZ);
                C1752310vak.LJFF(c1751290vZ6.LIZIZ, "audio_emoji", true);
                break;
            case 10:
                LIZIZ(str, audioPlayStatus2, null);
                LIZLLL(c1751290vZ6.LIZIZ);
                this.LIZJ = null;
                break;
            case 11:
                LIZIZ(str, audioPlayStatus2, null);
                C1752310vak.LIZIZ(c1751290vZ6.LIZIZ, c1751290vZ6.LJI);
                C1752310vak.LJFF(c1751290vZ6.LIZIZ, "audio_emoji", false);
                LIZLLL(c1751290vZ6.LIZIZ);
                this.LIZJ = null;
                break;
            case 12:
                LIZIZ(str, audioPlayStatus2, null);
                LIZLLL(c1751290vZ6.LIZIZ);
                this.LIZJ = null;
                this.LIZ.LJIIJJI("onCompletion no next");
                break;
        }
    }

    public final void LJFF(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopPlay() called with: from = ");
        sb.append(from);
        sb.append(", isOnStop = ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        this.LIZLLL = null;
        this.LIZJ = null;
        this.LIZ.LJIILL(from, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0vYv] */
    public final void LJ(final C1746540vRR c1746540vRR, final boolean z) {
        if (c1746540vRR == null) {
            return;
        }
        if (!C470940ISb.LIZ()) {
            IMLog.i("not main thread switch");
            C470940ISb.LIZIZ(new Runnable() { // from class: X.0v8j
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ(c1746540vRR, z);
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start,playFrom=");
        sb.append(c1746540vRR.LJFF);
        IMLog.i(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(c1746540vRR, this.LIZJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("from=");
            sb2.append(c1746540vRR.LJFF);
            sb2.append(",uuid=");
            sb2.append(c1746540vRR.LIZLLL);
            LJFF(StringBuilderCache.release(sb2), false);
            return;
        }
        if (this.LIZ.LIZLLL()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isPlaying from=");
            sb3.append(c1746540vRR.LJFF);
            sb3.append(",uuid=");
            sb3.append(c1746540vRR.LIZLLL);
            LJFF(StringBuilderCache.release(sb3), false);
        }
        if (!z) {
            C1752310vak.LJ(c1746540vRR.LIZLLL);
        }
        String strLIZ = C1735790vA6.LIZ(c1746540vRR.LIZIZ, c1746540vRR.LIZLLL);
        if (strLIZ != null) {
            File file = new File(C1735790vA6.LIZIZ(), strLIZ);
            if (file.exists()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(c1746540vRR.LJFF);
                sb4.append("_direct");
                String strRelease = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("realPlay msgId = ");
                sb5.append(c1746540vRR.LIZLLL);
                sb5.append(" from = ");
                sb5.append(strRelease);
                IMLog.i(StringBuilderCache.release(sb5));
                C1752310vak.LIZLLL(c1746540vRR.LIZLLL);
                C1751270vZ4 c1751270vZ4 = new C1751270vZ4(C1751470vZO.LIZ, c1746540vRR.LIZLLL);
                c1751270vZ4.LIZJ().LIZ = file;
                c1751270vZ4.LIZJ().LIZIZ = c1746540vRR.LIZJ;
                c1751270vZ4.LIZJ().LIZLLL = 0.0f;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("realPlay from = ");
                sb6.append(strRelease);
                c1751270vZ4.LIZIZ(StringBuilderCache.release(sb6));
                C1751290vZ6 c1751290vZ6LIZ = c1751270vZ4.LIZ();
                String str = c1751290vZ6LIZ.LIZIZ;
                if (str != null) {
                    this.LJ.put(str, c1751290vZ6LIZ);
                }
                this.LIZ.LJIIIIZZ(c1751290vZ6LIZ);
                this.LIZJ = c1746540vRR;
                this.LIZLLL = null;
                return;
            }
        }
        this.LIZLLL = c1746540vRR;
        this.LIZJ = null;
        C1751270vZ4 c1751270vZ42 = new C1751270vZ4(C1751470vZO.LIZ, c1746540vRR.LIZLLL);
        AudioPlayStatus status = AudioPlayStatus.DOWN_START;
        Intrinsics.checkNotNullParameter(status, "status");
        C1751290vZ6 c1751290vZ6 = c1751270vZ42.LIZIZ;
        c1751290vZ6.getClass();
        c1751290vZ6.LIZJ = status;
        c1751270vZ42.LIZIZ(c1746540vRR.LJFF);
        final C1751290vZ6 c1751290vZ6LIZ2 = c1751270vZ42.LIZ();
        String str2 = c1751290vZ6LIZ2.LIZIZ;
        if (str2 != null) {
            this.LJ.put(str2, c1751290vZ6LIZ2);
        }
        LIZ(c1751290vZ6LIZ2);
        ?? r6 = new InterfaceC1746370vRA(c1751290vZ6LIZ2) { // from class: X.0vYv
            public final C1751290vZ6 a;

            @Override // X.InterfaceC1746370vRA
            public final void LIZJ(C558620Lon c558620Lon) throws JSONException {
                AudioEmojiPlayHelper audioEmojiPlayHelper = this.b;
                C1751290vZ6 c1751290vZ62 = this.a;
                if (c1751290vZ62 != null) {
                    c1751290vZ62.LIZ(AudioPlayStatus.DOWN_ERROR);
                } else {
                    c1751290vZ62 = null;
                }
                audioEmojiPlayHelper.LIZ(c1751290vZ62);
            }

            @Override // X.InterfaceC1746370vRA
            public final void LIZIZ(double d) throws JSONException {
                String str3;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("msgId = ");
                C1751290vZ6 c1751290vZ62 = this.a;
                C1751290vZ6 c1751290vZ63 = null;
                if (c1751290vZ62 != null) {
                    str3 = c1751290vZ62.LIZIZ;
                } else {
                    str3 = null;
                }
                sb7.append(str3);
                sb7.append(", percent = ");
                sb7.append(d);
                IMLog.i(StringBuilderCache.release(sb7));
                C1751290vZ6 c1751290vZ64 = this.a;
                AudioEmojiPlayHelper audioEmojiPlayHelper = this.b;
                if (c1751290vZ64 != null) {
                    c1751290vZ64.LIZ(AudioPlayStatus.DOWN_PROGRESS);
                    c1751290vZ63 = c1751290vZ64;
                }
                audioEmojiPlayHelper.LIZ(c1751290vZ63);
            }

            {
                this.a = c1751290vZ6LIZ2;
            }

            @Override // X.InterfaceC1746370vRA
            public final void onSuccess(String str3, UrlModel urlModel) throws JSONException {
                boolean z2;
                if (str3 != null && str3.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                C1751290vZ6 c1751290vZ62 = null;
                if (z2) {
                    C1751290vZ6 c1751290vZ63 = this.a;
                    if (c1751290vZ63 != null) {
                        C558610Lom c558610Lom = new C558610Lom(4);
                        c558610Lom.LIZ(-29L);
                        C558620Lon c558620Lon = c558610Lom.LIZ;
                        c558620Lon.LIZLLL = "AudioDownloadCallback";
                        c1751290vZ63.LJI = c558620Lon;
                    }
                    AudioEmojiPlayHelper audioEmojiPlayHelper = this.b;
                    C1751290vZ6 c1751290vZ64 = this.a;
                    if (c1751290vZ64 != null) {
                        c1751290vZ64.LIZ(AudioPlayStatus.DOWN_ERROR);
                        c1751290vZ62 = c1751290vZ64;
                    }
                    audioEmojiPlayHelper.LIZ(c1751290vZ62);
                    return;
                }
                AudioEmojiPlayHelper audioEmojiPlayHelper2 = this.b;
                C1751290vZ6 c1751290vZ65 = this.a;
                if (c1751290vZ65 != null) {
                    c1751290vZ65.LIZ(AudioPlayStatus.DOWN_COMPLETE);
                    c1751290vZ62 = c1751290vZ65;
                }
                audioEmojiPlayHelper2.LIZ(c1751290vZ62);
            }
        };
        String strLIZ2 = C1735790vA6.LIZ(c1746540vRR.LIZIZ, c1746540vRR.LIZLLL);
        if (strLIZ2 == null) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("resFileName is null, playSource=");
            sb7.append(c1746540vRR);
            IMLog.LIZJ(StringBuilderCache.release(sb7));
            return;
        }
        C1746350vR8.LJFF.LIZIZ(c1746540vRR.LIZ, c1746540vRR.LIZIZ, C1735790vA6.LIZIZ(), strLIZ2, c1746540vRR.LJFF, r6);
    }

    public final void LIZIZ(final String str, final AudioPlayStatus audioPlayStatus, final Float f) {
        if (!C470940ISb.LIZ()) {
            Task.call(new Callable() { // from class: X.0vZD
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    this.a.LIZIZ(str, audioPlayStatus, f);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        Iterator<InterfaceC1731110v2Y> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str, audioPlayStatus, f);
        }
    }
}
