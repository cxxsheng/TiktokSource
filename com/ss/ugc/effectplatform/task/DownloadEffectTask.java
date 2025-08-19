package com.ss.ugc.effectplatform.task;

import X.C2301681EwN;
import X.C2314821FcT;
import X.C2314841FcV;
import X.C2314901Fcb;
import X.C2315211Fd6;
import X.C2315221Fd7;
import X.C2315741Fdx;
import X.C2316121FeZ;
import X.C2316131Fea;
import X.C2316701FfV;
import X.C2316831Ffi;
import X.C2317341FgX;
import X.C2317631Fh0;
import X.C2318031Fhe;
import X.InterfaceC2314811FcS;
import X.InterfaceC2315071Fcs;
import X.InterfaceC2315761Fdz;
import X.InterfaceC965670b7y;
import bytekn.foundation.concurrent.lock.AtomicBoolean;
import bytekn.foundation.task.TaskStrategyType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.DownloadEffectExtra;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.repository.EffectDownloadManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS21S0101100_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes47.dex */
public final class DownloadEffectTask extends BaseTask {
    public final Effect LJIIIZ;
    public final EffectConfig LJIIJ;
    public final String LJIIJJI;
    public final C2316831Ffi LJIIL;
    public final DownloadEffectExtra LJIILIIL;
    public TaskStrategyType LJIILJJIL;
    public final List<String> LJIILL;
    public final C2317631Fh0<C2314901Fcb<C2316131Fea>> LJIILLIIL;
    public final AtomicBoolean LJIIZILJ;
    public final String LJIJ;
    public long LJIJI;
    public long LJIJJ;
    public long LJIJJLI;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final String LJ() {
        return this.LJIJ;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final long getLevel() {
        return this.LJIJI;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final long getModifyTime() {
        return this.LJIJJ;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final TaskStrategyType getTaskType() {
        TaskStrategyType taskStrategyType = this.LJIILJJIL;
        if (taskStrategyType == null) {
            return TaskStrategyType.DOWNLOAD;
        }
        return taskStrategyType;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final void cancel() {
        C2314901Fcb<C2316131Fea> c2314901Fcb = this.LJIILLIIL.LIZ;
        if (c2314901Fcb != null) {
            c2314901Fcb.LIZ();
        }
        super.cancel();
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final void pause() {
        super.pause();
        C2314901Fcb<C2316131Fea> c2314901Fcb = this.LJIILLIIL.LIZ;
        if (c2314901Fcb != null) {
            c2314901Fcb.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        if (!this.LJI) {
            IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = this.LJIIJ.LJJJ.LIZ(this.LJIIJJI);
            if ((iEffectPlatformBaseListenerLIZ instanceof InterfaceC2315761Fdz) && iEffectPlatformBaseListenerLIZ != null) {
                iEffectPlatformBaseListenerLIZ.onFail(this.LJIIIZ, new ExceptionResult(10001, new Exception("10001")));
            }
            LJIIIIZZ(new ALambdaS881S0100000_50(this, 470));
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJI() {
        if (!this.LJI) {
            IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = this.LJIIJ.LJJJ.LIZ(this.LJIIJJI);
            if ((iEffectPlatformBaseListenerLIZ instanceof InterfaceC2315761Fdz) && iEffectPlatformBaseListenerLIZ != null) {
                iEffectPlatformBaseListenerLIZ.onFail(this.LJIIIZ, new ExceptionResult(10019, new Exception("10019")));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [V, com.ss.ugc.effectplatform.task.DownloadEffectTask$downloadEffect$2] */
    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        V vFetchEffect;
        if (this.LJIIZILJ.getValue()) {
            Effect effect = this.LJIIIZ;
            List<String> list = this.LJIILL;
            String str = this.LJIIJ.LJIIIZ;
            C2316831Ffi c2316831Ffi = this.LJIIL;
            if (c2316831Ffi == null) {
                c2316831Ffi = new C2316831Ffi();
            }
            C2301681EwN c2301681EwN = new C2301681EwN(effect, list, str, c2316831Ffi);
            this.LJIIIZ.setTaskStartWaitDuration(this.LJIJJLI);
            if (C2317341FgX.LIZ(this.LJIIJ.LJJII) == null) {
                LJIIIIZZ(new ALambdaS881S0100000_50(this, 466));
                return;
            }
            C2317631Fh0<C2314901Fcb<C2316131Fea>> c2317631Fh0 = this.LJIILLIIL;
            InterfaceC2314811FcS interfaceC2314811FcS = this.LJIIJ.LJJII.LIZ;
            if (interfaceC2314811FcS == null) {
                vFetchEffect = 0;
            } else {
                vFetchEffect = interfaceC2314811FcS.fetchEffect(c2301681EwN);
            }
            c2317631Fh0.LIZ = vFetchEffect;
            C2314901Fcb<C2316131Fea> c2314901Fcb = this.LJIILLIIL.LIZ;
            if (c2314901Fcb != null) {
                c2314901Fcb.LIZ.LIZ = new InterfaceC2315071Fcs<C2316131Fea>() { // from class: com.ss.ugc.effectplatform.task.DownloadEffectTask$downloadEffect$2
                    @Override // X.InterfaceC2315071Fcs
                    public final void LIZLLL(C2314901Fcb<C2316131Fea> syncTask) {
                        Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                    }

                    @Override // X.InterfaceC2315071Fcs
                    public final void LIZIZ(C2314901Fcb<C2316131Fea> syncTask) {
                        Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                        DownloadEffectTask downloadEffectTask = this.LIZ;
                        downloadEffectTask.LJIIIIZZ(new ALambdaS881S0100000_50(downloadEffectTask, 469));
                    }

                    @Override // X.InterfaceC2315071Fcs
                    public final void LIZ(C2314901Fcb<C2316131Fea> syncTask) {
                        Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[特效][DownloadEffectTask][回调][取消][");
                        sb.append(this.LIZ.getId());
                        sb.append(']');
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZJ("JKL", strRelease);
                        DownloadEffectTask downloadEffectTask = this.LIZ;
                        downloadEffectTask.LJIIIIZZ(new ALambdaS881S0100000_50(downloadEffectTask, 467));
                    }

                    @Override // X.InterfaceC2315071Fcs
                    public final void LJI(C2314901Fcb<C2316131Fea> syncTask) {
                        Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[特效][DownloadEffectTask][回调][暂停][");
                        sb.append(this.LIZ.getId());
                        sb.append(']');
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZJ("JKL", strRelease);
                        DownloadEffectTask downloadEffectTask = this.LIZ;
                        downloadEffectTask.LJIIIIZZ(new ALambdaS881S0100000_50(downloadEffectTask, 468));
                    }

                    @Override // X.InterfaceC2315071Fcs
                    public final void LIZJ(C2314901Fcb<C2316131Fea> syncTask, C2316131Fea c2316131Fea) {
                        C2316131Fea response = c2316131Fea;
                        Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                        Intrinsics.checkNotNullParameter(response, "response");
                        this.LIZ.LJIIIZ(true, null);
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[特效][DownloadEffectTask][回调][成功][");
                        sb.append(this.LIZ.getId());
                        sb.append(']');
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZJ("JKL", strRelease);
                        DownloadEffectTask downloadEffectTask = this.LIZ;
                        downloadEffectTask.LJIIIIZZ(new ALambdaS575S0200000_50(downloadEffectTask, response, 90));
                    }

                    @Override // X.InterfaceC2315071Fcs
                    public final void LJ(C2314901Fcb<C2316131Fea> syncTask, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                        Intrinsics.checkNotNullParameter(e, "e");
                        this.LIZ.LJIIIZ(false, e);
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[特效][DownloadEffectTask][回调][失败][");
                        sb.append(this.LIZ.getId());
                        sb.append("][错误码:");
                        sb.append(e.LIZ);
                        sb.append("][错误信息:");
                        sb.append((Object) e.LIZIZ);
                        sb.append(']');
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZJ("JKL", strRelease);
                        DownloadEffectTask downloadEffectTask = this.LIZ;
                        downloadEffectTask.LJIIIIZZ(new ALambdaS575S0200000_50(downloadEffectTask, e, 89));
                    }

                    @Override // X.InterfaceC2315071Fcs
                    public final void LJFF(C2314841FcV syncTask, int i, long j) {
                        Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                        DownloadEffectTask downloadEffectTask = this.LIZ;
                        downloadEffectTask.LJIIIIZZ(new ALambdaS21S0101100_50(downloadEffectTask, i, j, 0));
                    }
                };
            }
            C2314901Fcb<C2316131Fea> c2314901Fcb2 = this.LJIILLIIL.LIZ;
            if (c2314901Fcb2 == null) {
                return;
            }
            c2314901Fcb2.LIZIZ();
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final boolean LIZJ() {
        cancel();
        String strExpectedMd5 = EffectKt.expectedMd5(this.LJIIIZ);
        if (strExpectedMd5 == null) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[直接取消][失败][");
            sb.append(getId());
            sb.append("][MD5为空]");
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZJ("JKL", strRelease);
            return false;
        }
        if (this.LJIIZILJ.getValue()) {
            EffectDownloadManager effectDownloadManager = this.LJIIJ.LJJIZ;
            String id = getId();
            effectDownloadManager.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            C2316701FfV<String, Effect> c2316701FfV = EffectDownloadManager.LIZIZ;
            if (!c2316701FfV.containsKey(strExpectedMd5)) {
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[直接取消][失败][");
                sb2.append(id);
                sb2.append("][");
                sb2.append(strExpectedMd5);
                sb2.append("][没有正在运行]");
                String strRelease2 = StringBuilderCache.release(sb2);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZJ("JKL", strRelease2);
                return false;
            }
            C2315211Fd6<InterfaceC2315761Fdz> c2315211Fd6 = EffectDownloadManager.LIZJ.get(strExpectedMd5);
            if (c2315211Fd6 != null) {
                c2315211Fd6.clear();
            }
            c2316701FfV.remove(strExpectedMd5);
            return true;
        }
        C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[直接取消][失败][");
        sb3.append(getId());
        sb3.append("][未拿到票]");
        String strRelease3 = StringBuilderCache.release(sb3);
        c2318031Fhe3.getClass();
        C2318031Fhe.LIZJ("JKL", strRelease3);
        return false;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJII() {
        String strExpectedMd5;
        InterfaceC2315761Fdz interfaceC2315761Fdz;
        C2315741Fdx c2315741Fdx = C2316121FeZ.LIZ;
        c2315741Fdx.LIZ();
        try {
            Effect effect = this.LJIIIZ;
            effect.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
            EffectDownloadManager effectDownloadManager = this.LJIIJ.LJJIZ;
            String strExpectedMd52 = EffectKt.expectedMd5(this.LJIIIZ);
            effectDownloadManager.getClass();
            if (EffectDownloadManager.LJ(strExpectedMd52)) {
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[特效][DownloadEffectTask][已经在下载][特效ID:");
                sb.append(this.LJIIIZ.getEffect_id());
                sb.append("][");
                sb.append(getId());
                sb.append("][MD5:");
                sb.append((Object) EffectKt.expectedMd5(this.LJIIIZ));
                sb.append(']');
                String strRelease = StringBuilderCache.release(sb);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZJ("JKL", strRelease);
                IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = this.LJIIJ.LJJJ.LIZ(this.LJIIJJI);
                if ((iEffectPlatformBaseListenerLIZ instanceof InterfaceC2315761Fdz) && (interfaceC2315761Fdz = (InterfaceC2315761Fdz) iEffectPlatformBaseListenerLIZ) != null) {
                    interfaceC2315761Fdz.onStart(this.LJIIIZ);
                    this.LJIIJ.LJJIZ.LIZ(this.LJIIIZ, new C2315221Fd7(interfaceC2315761Fdz, this));
                }
                this.LJIIZILJ.setValue(false);
            } else {
                this.LJIIZILJ.setValue(true);
                EffectDownloadManager effectDownloadManager2 = this.LJIIJ.LJJIZ;
                Effect effect2 = this.LJIIIZ;
                effectDownloadManager2.getClass();
                if (effect2 != null && (strExpectedMd5 = EffectKt.expectedMd5(effect2)) != null) {
                    EffectDownloadManager.LIZIZ.put(strExpectedMd5, effect2);
                }
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[特效][DownloadEffectTask][开始下载][特效ID:");
                sb2.append(this.LJIIIZ.getEffect_id());
                sb2.append("][");
                sb2.append(getId());
                sb2.append("][MD5:");
                sb2.append((Object) EffectKt.expectedMd5(this.LJIIIZ));
                sb2.append(']');
                String strRelease2 = StringBuilderCache.release(sb2);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZJ("JKL", strRelease2);
            }
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final void LIZIZ(long j) {
        this.LJIJJLI = j;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final void setLevel(long j) {
        this.LJIJI = j;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final void setModifyTime(long j) {
        this.LJIJJ = j;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final void LIZ(TaskStrategyType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIILJJIL = value;
    }

    public final void LJIIIZ(boolean z, ExceptionResult exceptionResult) {
        DownloadEffectExtra downloadEffectExtra;
        String strStringPlus;
        String str;
        if (this.LJIIJ.LJJ.LIZ != null && (downloadEffectExtra = this.LJIILIIL) != null) {
            if (Intrinsics.areEqual("beautify", downloadEffectExtra.getPanel()) || Intrinsics.areEqual("beautifynew", this.LJIILIIL.getPanel())) {
                int i = !z ? 1 : 0;
                StringBuilder sb = new StringBuilder();
                List<String> list = this.LJIILL;
                if (list != null) {
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                InterfaceC965670b7y interfaceC965670b7y = this.LJIIJ.LJJ.LIZ;
                if (interfaceC965670b7y != null) {
                    HashMap map = new HashMap();
                    map.put("effect_id", this.LJIIIZ.getEffect_id());
                    map.put("effect_name", this.LJIIIZ.getName());
                    String str2 = this.LJIIJ.LJIILJJIL;
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    map.put(Constants.APP_ID, str2);
                    String str4 = this.LJIIJ.LIZIZ;
                    if (str4 == null) {
                        str4 = "";
                    }
                    map.put("access_key", str4);
                    map.put("download_urls", sb.toString());
                    String panel = this.LJIILIIL.getPanel();
                    if (panel == null) {
                        panel = "";
                    }
                    map.put("panel", panel);
                    if (exceptionResult == null) {
                        strStringPlus = "";
                    } else {
                        strStringPlus = Intrinsics.stringPlus("", Integer.valueOf(exceptionResult.LIZ));
                    }
                    map.put("error_code", strStringPlus);
                    if (exceptionResult != null && (str = exceptionResult.LIZIZ) != null) {
                        str3 = str;
                    }
                    map.put("error_msg", str3);
                    interfaceC965670b7y.monitorStatusRate("effect_resource_download_success_rate", i, map);
                }
            }
        }
    }

    public /* synthetic */ DownloadEffectTask(Effect effect, EffectConfig effectConfig, String str, C2316831Ffi c2316831Ffi) {
        this(effect, effectConfig, str, c2316831Ffi, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadEffectTask(Effect effect, EffectConfig effectConfig, String taskFlag, C2316831Ffi c2316831Ffi, DownloadEffectExtra downloadEffectExtra) {
        List<String> arrayList;
        super(taskFlag, null);
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIIIZ = effect;
        this.LJIIJ = effectConfig;
        this.LJIIJJI = taskFlag;
        this.LJIIL = c2316831Ffi;
        this.LJIILIIL = downloadEffectExtra;
        C2314821FcT c2314821FcT = C2314821FcT.LIZ;
        UrlModel file_url = effect.getFile_url();
        c2314821FcT.getClass();
        if (file_url != null && !C2314821FcT.LIZJ(file_url)) {
            arrayList = file_url.getUrl_list();
        } else {
            arrayList = new ArrayList<>();
        }
        this.LJIILL = arrayList;
        this.LJIILLIIL = new C2317631Fh0<>(null);
        this.LJIIZILJ = new AtomicBoolean(true);
        String strExpectedMd5 = EffectKt.expectedMd5(effect);
        this.LJIJ = strExpectedMd5 == null ? "" : strExpectedMd5;
    }
}
